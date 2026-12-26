package twostrangers.world;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import twostrangers.TwoStrangers;

/** Turns the city's own spelling of a block ('minecraft:oak_stairs[facing=east,...]') into the real thing, once each. */
public final class States {
	private States() {}
	public static final BlockState AIR = Blocks.AIR.defaultBlockState(), STONE = Blocks.STONE.defaultBlockState(), WATER = Blocks.WATER.defaultBlockState(),
		BEDROCK = Blocks.BEDROCK.defaultBlockState(), SAND = Blocks.SAND.defaultBlockState(), DIRT = Blocks.DIRT.defaultBlockState();
	private static final Map<String, BlockState> known = new ConcurrentHashMap<>();
	/** spelling -> what was wrong with it. The game test wants this empty. */
	public static final Map<String, String> bad = new ConcurrentHashMap<>();

	public static BlockState parse(String id) throws CommandSyntaxException {
		return BlockStateParser.parseForBlock(BuiltInRegistries.BLOCK, id, false).blockState();
	}

	public static BlockState of(String id) {
		if (id == null || id.isEmpty()) return AIR;
		BlockState s = known.get(id);
		if (s != null) return s;
		try { s = parse(id); }
		catch (Exception e) {
			int b = id.indexOf('[');
			try { s = parse(b > 0 ? id.substring(0, b) : id); } catch (Exception e2) { s = Blocks.OAK_PLANKS.defaultBlockState(); }
			if (bad.put(id, String.valueOf(e.getMessage())) == null) TwoStrangers.LOG.warn("Unknown block {}: {}", id, e.getMessage());
		}
		known.put(id, s);
		return s;
	}

	/** The same block standing in water, if it can. */
	public static BlockState wet(BlockState s) {
		return s.hasProperty(BlockStateProperties.WATERLOGGED) ? s.setValue(BlockStateProperties.WATERLOGGED, true) : s;
	}
}
