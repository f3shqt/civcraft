package twostrangers;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.RandomSource;
import twostrangers.core.Snapshot;
import twostrangers.core.World;
import twostrangers.world.Painter;

/** /strangers speed | skip | nudge | goto | new | hour | day | status */
final class StrangersCommand {
	private StrangersCommand() {}
	private static final Map<String, Double> SPEEDS = Map.of("pause", 0.0, "slow", TwoStrangers.SLOW, "mid", 1.2, "fast", 12.0);
	private static final List<String> NUDGES = List.of("lightning", "harvest", "people", "settle", "star");

	static void register(CommandDispatcher<CommandSourceStack> d) {
		var speed = literal("speed").then(argument("months", DoubleArgumentType.doubleArg(0, 120)).executes(c -> speed(c.getSource(), DoubleArgumentType.getDouble(c, "months"))));
		SPEEDS.forEach((n, v) -> speed.then(literal(n).executes(c -> speed(c.getSource(), v))));
		d.register(literal("strangers")
			.requires(s -> s.getServer() == null || s.getServer().isSingleplayer() || Commands.hasPermission(Commands.LEVEL_GAMEMASTERS).test(s))
			.executes(c -> status(c.getSource()))
			.then(literal("status").executes(c -> status(c.getSource())))
			.then(speed)
			.then(literal("skip").then(argument("years", IntegerArgumentType.integer(1, 5000)).executes(c -> skip(c.getSource(), IntegerArgumentType.getInteger(c, "years")))))
			.then(literal("nudge").then(argument("kind", StringArgumentType.word()).suggests((c, b) -> SharedSuggestionProvider.suggest(NUDGES, b)).executes(c -> nudge(c.getSource(), StringArgumentType.getString(c, "kind")))))
			.then(literal("goto").then(argument("town", StringArgumentType.greedyString()).suggests((c, b) -> {
				World w = TwoStrangers.world(c.getSource().getServer());
				Snapshot sn = w == null ? null : w.snapshot();
				return SharedSuggestionProvider.suggest(sn == null ? List.of() : sn.towns().stream().map(Snapshot.Town::name).toList(), b);
			}).executes(c -> go(c.getSource(), StringArgumentType.getString(c, "town")))))
			.then(literal("hour").then(argument("hour", DoubleArgumentType.doubleArg(0, 24)).executes(c -> { if (none(c.getSource())) return 0; Rule.hour(c.getSource().getServer(), DoubleArgumentType.getDouble(c, "hour")); return 1; })))
			.then(literal("day").then(argument("rate", DoubleArgumentType.doubleArg(0, 100)).executes(c -> { if (none(c.getSource())) return 0; Rule.day(c.getSource().getServer(), (float) DoubleArgumentType.getDouble(c, "rate")); return 1; })))
			.then(literal("new").executes(c -> anew(c.getSource(), RandomSource.create().nextInt(Integer.MAX_VALUE)))
				.then(argument("seed", IntegerArgumentType.integer(0)).executes(c -> anew(c.getSource(), IntegerArgumentType.getInteger(c, "seed"))))));
	}

	private static void say(CommandSourceStack s, String text) { s.sendSuccess(() -> Component.literal(text), false); }
	private static boolean none(CommandSourceStack s) {
		if (TwoStrangers.world(s.getServer()) != null) return false;
		s.sendFailure(Component.literal("Nobody lives in this world. Make one with the world type Two Strangers."));
		return true;
	}

	private static int status(CommandSourceStack s) {
		if (none(s)) return 0;
		Snapshot q = TwoStrangers.world(s.getServer()).snapshot();
		if (q == null) { say(s, "The world is still waking up."); return 0; }
		Painter p = TwoStrangers.painter(s.getServer());
		double[] t = p == null ? new double[4] : p.timing();
		say(s, String.format(Locale.ROOT, "Year %d. %d people in %d towns. %.1f months a second.", q.year(), q.people(), q.towns().size(), TwoStrangers.speed(s.getServer())));
		if (p != null) say(s, String.format(Locale.ROOT, "%d chunks painted, %d put right, %d still to do. Painting takes %.2f ms a tick (worst %.1f).", p.painted, p.repairs, p.behind(), t[0], t[3]));
		return q.people();
	}

	private static int speed(CommandSourceStack s, double v) {
		if (none(s)) return 0;
		Rule.speed(s.getServer(), v);
		say(s, v == 0 ? "Time has stopped. The people have not noticed." : String.format(Locale.ROOT, "A year now takes %.0f seconds.", 12 / v));
		return 1;
	}

	private static int skip(CommandSourceStack s, int years) {
		if (none(s)) return 0;
		MinecraftServer server = s.getServer();
		say(s, "Letting " + years + (years == 1 ? " year" : " years") + " go by.");
		Rule.skip(server, years, p -> {}).whenComplete((v, e) -> server.execute(() -> {
			if (e != null) { s.sendFailure(Component.literal("The years got stuck: " + e.getMessage())); return; }
			World w = TwoStrangers.world(server);
			Snapshot sn = w == null ? null : w.snapshot();
			if (sn != null) say(s, "It is year " + sn.year() + ". The builders are catching up.");
		}));
		return years;
	}

	private static int nudge(CommandSourceStack s, String kind) {
		if (none(s)) return 0;
		MinecraftServer server = s.getServer();
		int tile = Rule.tileAt(net.minecraft.core.BlockPos.containing(s.getPosition()));
		if (tile < 0) { s.sendFailure(Component.literal("There is only sea out here.")); return 0; }
		Rule.nudge(server, kind, tile).whenComplete((text, e) -> server.execute(() -> {
			if (e != null) s.sendFailure(Component.literal("Nothing happened: " + e.getMessage())); else say(s, text == null || text.isEmpty() ? "Done." : text);
		}));
		return 1;
	}

	private static int go(CommandSourceStack s, String name) throws CommandSyntaxException {
		if (none(s)) return 0;
		Snapshot.Town t = Rule.town(s.getServer(), name);
		if (t == null) { s.sendFailure(Component.literal("Nobody has heard of " + name + ".")); return 0; }
		Rule.go(s.getPlayerOrException(), t.x() * 16 + 8, t.z() * 16 + 8);
		say(s, t.name() + ", population " + t.pop() + ".");
		return 1;
	}

	private static int anew(CommandSourceStack s, int seed) {
		if (!TwoStrangers.hasHost(s.getServer())) { none(s); return 0; }
		Rule.anew(s.getServer(), seed);
		if (TwoStrangers.world(s.getServer()) == null) { s.sendFailure(Component.literal("A new history could not begin. See the log for details.")); return 0; }
		say(s, "Two strangers arrive. World " + seed + ". The old history is kept in the save folder.");
		return 1;
	}
}
