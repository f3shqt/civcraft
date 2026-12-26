package twostrangers.world;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import twostrangers.TwoStrangers;
import twostrangers.core.World;

/** Chests and barrels near a player hold what the history says is in them. Taking something out is allowed, and makes no difference. */
public final class Chests {
	private static final int REACH = 1, EVERY = 40, KEEP = 200;
	private record Got(int tile, String json, int gen) {}
	private final ServerLevel level;
	private final Map<Integer, Integer> asked = new HashMap<>();
	private final ConcurrentLinkedQueue<Got> got = new ConcurrentLinkedQueue<>();
	private int now, gen;

	public Chests(ServerLevel level) { this.level = level; }
	public void clear() { gen++; asked.clear(); got.clear(); }

	public void tick(World w) {
		now++;
		for (Got g; (g = got.poll()) != null; ) { if (g.gen != gen) continue; try { fill(g); } catch (RuntimeException e) { TwoStrangers.LOG.warn("Chests of tile {}: {}", g.tile, e.toString()); } }
		if (now % EVERY != 0) return;
		asked.values().removeIf(t -> now - t > KEEP);
		final int g = gen;
		for (ServerPlayer p : level.players()) {
			ChunkPos c = p.chunkPosition();
			for (int dz = -REACH; dz <= REACH; dz++) for (int dx = -REACH; dx <= REACH; dx++) {
				int i = Painter.tile(new ChunkPos(c.x() + dx, c.z() + dz));
				if (i < 0 || asked.containsKey(i) || containers(i).isEmpty()) continue;
				asked.put(i, now);
				w.call("Chests.at", "[" + i + "]").whenComplete((json, e) -> { if (e == null && json != null) got.add(new Got(i, json, g)); });
			}
		}
	}

	/** Straight away, waiting for the answer. For tests. */
	public void fillNow(World w, int i) { if (!containers(i).isEmpty()) fill(new Got(i, w.call("Chests.at", "[" + i + "]").join(), gen)); }

	private List<BaseContainerBlockEntity> containers(int i) {
		LevelChunk c = level.getChunkSource().getChunkNow(i % 96, i / 96);
		List<BaseContainerBlockEntity> l = new ArrayList<>();
		if (c != null) for (BlockEntity b : c.getBlockEntities().values()) if (b instanceof ChestBlockEntity || b instanceof BarrelBlockEntity) l.add((BaseContainerBlockEntity) b);
		l.sort(Comparator.comparingLong(b -> b.getBlockPos().asLong()));
		return l;
	}

	private void fill(Got g) {
		List<BaseContainerBlockEntity> l = containers(g.tile);
		if (l.isEmpty()) return;
		List<ItemStack> all = stacks(JsonParser.parseString(g.json).getAsJsonArray(), l.size() * 27);
		for (int k = 0; k < l.size(); k++) {
			BaseContainerBlockEntity b = l.get(k);
			if (b instanceof ChestBlockEntity && ChestBlockEntity.getOpenCount(level, b.getBlockPos()) > 0) continue; // somebody has their hands in it
			for (int s = 0; s < 27; s++) {
				int at = s * l.size() + k; // dealt round, so every chest gets a bit of everything
				ItemStack want = at < all.size() ? all.get(at) : ItemStack.EMPTY;
				if (!ItemStack.matches(b.getItem(s), want)) b.setItem(s, want.copy());
			}
		}
	}

	public static Item item(String id) { return BuiltInRegistries.ITEM.getOptional(Identifier.withDefaultNamespace(id)).orElse(null); }

	/** As many full stacks as there is room for. When there is too much, everything still gets at least one slot, and the big heaps share the rest. */
	static List<ItemStack> stacks(JsonArray a, int room) {
		record Heap(Item item, int count, int max, int slots) {}
		List<Heap> h = new ArrayList<>();
		int need = 0;
		for (JsonElement e : a) {
			Item it = item(e.getAsJsonArray().get(0).getAsString());
			int n = e.getAsJsonArray().get(1).getAsInt();
			if (it == null || it == Items.AIR || n <= 0) continue;
			int max = it.getDefaultMaxStackSize(), s = (n + max - 1) / max;
			h.add(new Heap(it, n, max, s)); need += s;
		}
		double squeeze = need <= room ? 1 : Math.max(0, room - h.size()) / (double) Math.max(1, need - h.size());
		List<ItemStack> out = new ArrayList<>();
		for (Heap q : h) {
			int s = 1 + (int) Math.floor((q.slots - 1) * squeeze), left = q.count;
			for (int k = 0; k < s && out.size() < room; k++) { int n = Math.min(left, q.max); out.add(new ItemStack(q.item, n)); left -= n; }
		}
		return out;
	}
}
