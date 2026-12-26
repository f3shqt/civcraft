package twostrangers.world;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.Util;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import twostrangers.TwoStrangers;

/** Draws a chunk straight from the history: chunk (x, z) is tile (x, z). Nothing vanilla grows, spawns or gets buried here. */
public final class CityGenerator extends ChunkGenerator {
	public static final MapCodec<CityGenerator> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
		BiomeSource.CODEC.fieldOf("biome_source").forGetter(g -> g.biomeSource)).apply(i, i.stable(CityGenerator::new)));

	public CityGenerator(BiomeSource biomes) { super(biomes); }

	@Override protected MapCodec<? extends ChunkGenerator> codec() { return CODEC; }

	/** Players begin where the two strangers did. */
	@Override public ChunkPos getOrigin(RandomState random) {
		int i = TwoStrangers.birthplace();
		return new ChunkPos(i % 96, i / 96);
	}

	@Override public ChunkGeneratorStructureState createState(HolderLookup<StructureSet> sets, RandomState random, long seed) {
		return ChunkGeneratorStructureState.createForFlat(random, seed, new ChunkPos(48, 48), biomeSource, Stream.empty());
	}

	@Override public CompletableFuture<ChunkAccess> createBiomes(RandomState random, Blender blender, StructureManager structures, ChunkAccess chunk) {
		if (!(biomeSource instanceof LandBiomes land)) return super.createBiomes(random, blender, structures, chunk);
		return TwoStrangers.imageForChunk(chunk.getPos().x(), chunk.getPos().z()).thenApplyAsync(m -> {
			chunk.fillBiomesFromNoise(m == null ? land : land.of(m));
			return chunk;
		}, Util.backgroundExecutor());
	}

	@Override public CompletableFuture<ChunkAccess> buildTerrain(ChunkAccess chunk, Blender blender, RandomState random, StructureManager structures, BiomeManager biomes, WorldGenRegion region, Set<Holder<Biome>> possible) {
		return TwoStrangers.imageForChunk(chunk.getPos().x(), chunk.getPos().z()).thenApplyAsync(m -> {
			fill(chunk, m == null ? Image.sea() : m);
			chunk.setAttached(TwoStrangers.PAINTED, m == null ? 0L : m.sig);
			twostrangers.core.World w = TwoStrangers.current();
			if (m != null && w != null) chunk.setAttached(TwoStrangers.LAND, w.seed());
			return chunk;
		}, Util.backgroundExecutor());
	}

	private static void fill(ChunkAccess chunk, Image m) {
		Heightmap floor = chunk.getOrCreateHeightmapUnprimed(Heightmap.Types.OCEAN_FLOOR_WG), surface = chunk.getOrCreateHeightmapUnprimed(Heightmap.Types.WORLD_SURFACE_WG);
		BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
		for (int y = 0; y < m.y1; y++) for (int z = 0; z < 16; z++) for (int x = 0; x < 16; x++) {
			BlockState s = m.at(x, y, z);
			if (s.isAir()) continue;
			chunk.setBlockState(p.set(x, y, z), s, 0);
			floor.update(x, y, z, s);
			surface.update(x, y, z, s);
		}
	}

	@Override public void applyBiomeDecoration(WorldGenLevel level, ChunkAccess chunk, StructureManager structures) {}
	@Override public void spawnOriginalMobs(WorldGenRegion region) {}
	@Override public WeightedList<MobSpawnSettings.SpawnerData> getMobsAt(Level level, StructureManager structures, MobCategory category, BlockPos pos) { return WeightedList.of(); }

	@Override public int getSpawnHeight(LevelHeightAccessor level) { return level.getMinY() - 1; } // look at the ground instead
	@Override public int getMinY() { return 0; }
	@Override public int getGenDepth() { return 256; }
	@Override public int getSeaLevel() { return Image.SEA + 1; }
	@Override public int getBaseHeight(int x, int z, Heightmap.Types type, LevelHeightAccessor level, RandomState random) { return Image.SEA + 1; }
	@Override public NoiseColumn getBaseColumn(int x, int z, LevelHeightAccessor level, RandomState random) {
		BlockState[] c = new BlockState[Image.SEA + 1];
		Arrays.fill(c, States.STONE);
		return new NoiseColumn(0, c);
	}
	@Override public void addDebugScreenInfo(List<String> out, RandomState random, BlockPos pos, SamplerContext context) {}
}
