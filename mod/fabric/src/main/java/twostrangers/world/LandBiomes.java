package twostrangers.world;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import twostrangers.TwoStrangers;
import twostrangers.core.World;

/** Biomes are only here for the colour of the grass, the water and the weather. Nothing grows or spawns because of them. */
public final class LandBiomes extends BiomeSource implements BiomeResolver {
	public static final MapCodec<LandBiomes> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
		RegistryOps.<Biome, LandBiomes>retrieveGetter(Registries.BIOME)).apply(i, i.stable(LandBiomes::new)));
	// the order of Sim.ter().type: deep, shallow, sand, grass, dry grass, rock, snow, river
	private final List<Holder<Biome>> byType;
	private final Holder<Biome> forest, meadow;

	public LandBiomes(HolderGetter<Biome> b) {
		meadow = b.getOrThrow(Biomes.MEADOW);
		byType = List.of(b.getOrThrow(Biomes.OCEAN), b.getOrThrow(Biomes.OCEAN), b.getOrThrow(Biomes.BEACH), b.getOrThrow(Biomes.PLAINS),
			b.getOrThrow(Biomes.SAVANNA), meadow, b.getOrThrow(Biomes.SNOWY_PLAINS), b.getOrThrow(Biomes.RIVER));
		forest = b.getOrThrow(Biomes.FOREST);
	}

	@Override protected MapCodec<? extends BiomeSource> codec() { return CODEC; }
	@Override protected Stream<Holder<Biome>> collectPossibleBiomes() { return Stream.concat(byType.stream(), Stream.of(forest)); }
	@Override public BiomeResolver createResolver(Climate.Sampler sampler) { return this; }

	@Override public Holder<Biome> getNoiseBiome(int qx, int qy, int qz) {
		World w = TwoStrangers.current();
		byte[] t = w == null ? null : w.terrain();
		int x = qx >> 2, z = qz >> 2;
		return byType.get(t == null || x < 0 || z < 0 || x > 95 || z > 95 ? 0 : t[x + z * 96] & 7);
	}

	/** The biomes of one chunk, four blocks at a time, from what is really on the ground there. */
	public BiomeResolver of(Image m) {
		if (m.i < 0) return (x, y, z) -> byType.get(0);
		Holder<?>[] q = new Holder<?>[16];
		World w = TwoStrangers.current();
		byte[] ter = w == null ? null : w.terrain();
		int type = ter == null ? 3 : ter[m.i] & 7;
		for (int a = 0; a < 16; a++) {
			int dry = 0, snow = 0, grass = 0, sand = 0, wet = 0, wood = 0;
			for (int b = 0; b < 16; b++) {
				int c = ((a >> 2) * 4 + (b >> 2)) * 16 + (a & 3) * 4 + (b & 3);
				String raw = m.top[c];
				int br = raw.indexOf('[');
				String s = br < 0 ? raw : raw.substring(0, br);
				if (m.at(c & 15, m.ground[c] + 1, c >> 4) == States.WATER) wet++;
				else if (s.contains("snow") || s.contains("ice")) snow++;
				else if (s.contains("sand") && !s.contains("stone")) sand++;
				else if (s.contains("podzol")) wood++;
				else if (s.contains("coarse")) dry++;
				else if (s.contains("grass")) grass++;
			}
			Holder<Biome> pick;
			if (wet > 8) pick = byType.get(type <= 1 ? type : 7);
			else if (snow > 5) pick = byType.get(6);
			else if (sand > 8) pick = byType.get(2);
			else if (type == 4 || dry > 6) pick = byType.get(4);
			else if (wood > 4) pick = forest;
			else if (type == 5 || type == 6) pick = meadow;
			else pick = byType.get(3);
			q[a] = pick;
		}
		@SuppressWarnings("unchecked") Holder<Biome>[] r = (Holder<Biome>[]) (Holder<?>[]) q;
		return (x, y, z) -> r[(z & 3) << 2 | x & 3];
	}
}
