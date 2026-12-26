// Made by mod/core/tools/aot.js.
package twostrangers.core.gen;

import twostrangers.core.rt.Rt;

/** Which source files have been turned into Java, and the text of the bundle they belong to. */
public final class Index {
	public static String hash(String file) {
		return switch (file) {
			case "src/rules/sim.js" -> G_rules_sim.HASH;
			case "src/rules/places.js" -> G_rules_places.HASH;
			case "src/rules/gods.js" -> G_rules_gods.HASH;
			case "src/rules/families.js" -> G_rules_families.HASH;
			case "src/rules/society.js" -> G_rules_society.HASH;
			case "src/rules/stock.js" -> G_rules_stock.HASH;
			case "src/rules/homes.js" -> G_rules_homes.HASH;
			case "src/rules/works.js" -> G_rules_works.HASH;
			case "src/rules/walls.js" -> G_rules_walls.HASH;
			case "src/rules/trails.js" -> G_rules_trails.HASH;
			case "src/city/blocks.js" -> G_city_blocks.HASH;
			case "src/city/land.js" -> G_city_land.HASH;
			case "src/city/house.js" -> G_city_house.HASH;
			case "src/city/works.js" -> G_city_works.HASH;
			case "src/city/walls.js" -> G_city_walls.HASH;
			case "src/city/life.js" -> G_city_life.HASH;
			case "src/city/city.js" -> G_city_city.HASH;
			case "mod/core/js/pages.js" -> G_mod_pages.HASH;
			case "mod/core/js/chests.js" -> G_mod_chests.HASH;
			default -> null; };
	}
	public static void run(String file, Rt rt) {
		switch (file) {
			case "src/rules/sim.js" -> G_rules_sim.main(rt);
			case "src/rules/places.js" -> G_rules_places.main(rt);
			case "src/rules/gods.js" -> G_rules_gods.main(rt);
			case "src/rules/families.js" -> G_rules_families.main(rt);
			case "src/rules/society.js" -> G_rules_society.main(rt);
			case "src/rules/stock.js" -> G_rules_stock.main(rt);
			case "src/rules/homes.js" -> G_rules_homes.main(rt);
			case "src/rules/works.js" -> G_rules_works.main(rt);
			case "src/rules/walls.js" -> G_rules_walls.main(rt);
			case "src/rules/trails.js" -> G_rules_trails.main(rt);
			case "src/city/blocks.js" -> G_city_blocks.main(rt);
			case "src/city/land.js" -> G_city_land.main(rt);
			case "src/city/house.js" -> G_city_house.main(rt);
			case "src/city/works.js" -> G_city_works.main(rt);
			case "src/city/walls.js" -> G_city_walls.main(rt);
			case "src/city/life.js" -> G_city_life.main(rt);
			case "src/city/city.js" -> G_city_city.main(rt);
			case "mod/core/js/pages.js" -> G_mod_pages.main(rt);
			case "mod/core/js/chests.js" -> G_mod_chests.main(rt);
			default -> throw new IllegalArgumentException(file); }
	}
}
