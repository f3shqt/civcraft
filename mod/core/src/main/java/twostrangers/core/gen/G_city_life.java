// Made by mod/core/tools/aot.js from src/city/life.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_city_life {
	public static final String FROM = "src/city/life.js", HASH = "7ecf27dd1aeb38ef";
	static final int R0 = Rt.slot();
	static final int R1 = Rt.slot();
	static final Shape H2862 = Rt.shape("x", "do", "fl", "cl", "am", "wa");
	static final Shape H2863 = Rt.shape("fe", "pl", "la");
	static final Shape H2864 = Rt.shape("smith", "trade", "priest", "teach", "fish", "mill", "store", "tavern", "water", "mine", "heal");
	static final Shape H2865 = Rt.shape("sit", "drink", "bed", "seat", "bench", "hearth", "table", "work", "chest", "yard");
	static final Shape H2866 = Rt.shape("wood", "mine", "smith", "build", "heal", "trade", "priest", "teach", "guard");
	static final Shape H2867 = Rt.shape("farm", "wood", "mine", "smith", "build", "trade", "priest", "teach", "heal", "guard", "fish", "mill", "store", "tavern", "craft", "water", "forage", "lead");
	static final Shape H2868 = Rt.shape("smith", "trade", "priest", "teach", "heal", "guard", "fish", "mill", "store", "tavern", "water", "lead");
	static final Shape H2869 = Rt.shape("death", "wedding", "leader", "rule", "stayed", "secede", "gov", "ousted", "plotfound", "town", "hungry", "drought", "plague", "fight", "shortage", "belief", "schism", "temple", "wonder", "market", "star", "plenty", "ally", "peace", "reconcile", "found", "tool", "returned", "golem", "masterpiece", "split", "landed", "dock", "mill", "hall");
	static final Shape H2870 = Rt.shape("funeral", "party", "vote", "meeting", "pray", "fair");
	static final Shape H2871 = Rt.shape("quarrel", "court", "couple", "friends", "company", "lunch", "elders", "fair", "game");
	static final Shape H2872 = Rt.shape("x", "y", "z", "a");
	static final Shape H2873 = Rt.shape("goodp", "goodpno", "badp", "badpno", "clear", "cloud", "rain", "snow", "wind", "fog", "dry", "plenty", "hungry", "goods", "dear", "cheap", "leader", "leaderlow", "leaderhigh", "nolead", "plot", "loyal", "friendly", "unfriendly", "allied", "grudge", "rumour", "prayer", "faith", "tenet", "otherfaith", "law", "sup", "roof", "myroof", "building", "work_farm", "work_mine", "work_wood", "work_smith", "work_build", "work_heal", "work_trade", "work_priest", "work_teach", "work_guard", "work_other", "skillbad", "skillgood", "item", "gone", "baby", "dream", "promise", "known", "oldtown", "lead_me", "small");
	static final Shape H2874 = Rt.shape("drought", "hungry", "plenty", "prayer", "rumour", "death", "bighouse", "rise", "known", "shortage", "branch", "grudge", "retold", "quarrel", "givenup", "promise", "goal", "life", "bough", "grove", "heirloom", "cellar", "strata", "marked", "sulk", "wedding", "leader", "gov", "rule", "ousted", "sacked", "nepotism", "plotfound", "plague", "fight", "ban", "unban", "ally", "cooled", "split", "secede", "stayed", "road", "market", "temple", "wonder", "build", "fall", "star", "nudge", "arrive", "landed", "found", "tool", "lostskill", "craft", "masterpiece", "mood", "moodfail", "creeper");
	static final Shape H2875 = Rt.shape("quarrel", "court", "couple", "game");
	static final Shape H2876 = Rt.shape("class", "pray", "fair", "funeral", "party", "vote", "meeting");
	static final Shape H2877 = Rt.shape("hungry", "drought", "plague", "wedding", "star", "belief", "plotfound", "leader", "fight", "tool", "wonder");
	static final Shape H2878 = Rt.shape("farm", "wood", "mine", "smith", "build", "heal", "trade", "priest", "guard", "fish", "mill", "store", "tavern", "craft", "water", "forage", "lead", "rest", "play", "home");
	static final Shape H2879 = Rt.shape("harvest", "people", "lightning", "star", "settle");
	static final Shape H2880 = Rt.shape("house", "ocean", "family", "town", "craft", "friends", "explore");
	static final Shape H2881 = Rt.shape("wood", "stone", "iron", "diamond", "food");
	static final Shape H2882 = Rt.shape("ICONS", "POSES", "HOLDS", "House", "Works", "Walls", "stats", "attach", "reset", "people", "one", "dots", "smooth", "settle", "ready", "weather", "hour", "words", "lines", "walkable", "ground", "route", "_");
	static final Shape H2883 = Rt.shape("read", "moved", "days", "plans", "routes");
	static final Shape H2884 = Rt.shape("TALK", "NEWS", "PAIRS", "CROWD", "CROWDEV", "SOLO");
	static final Shape H2885 = Rt.shape("tiles", "towns", "routes", "costAt", "highAt");
	static final Shape H2886 = Rt.shape("k", "n");
	static final int R2 = Rt.slot();
	static final int R3 = Rt.slot();
	static final Shape H2894 = Rt.shape("i", "sig", "h", "c", "rf", "fx", "spots", "lab", "nl", "fields", "nf", "v");
	static final Shape H2897 = Rt.shape("ground", "top", "water", "blocks");
	static final Shape H2898 = Rt.shape("x", "y", "z", "t", "s", "r");
	static final Shape H2903 = Rt.shape("D", "P");
	static final Shape H2904 = Rt.shape("a", "b", "l");
	static final Shape H2908 = Rt.shape("i", "j", "a", "b", "w", "id");
	static final Shape H2911 = Rt.shape("v", "p", "w", "J", "c", "prev", "i");
	static final Shape H2918 = Rt.shape("X", "Z", "s", "L", "y");
	static final Shape H2929 = Rt.shape("id", "t", "has", "reg", "q", "ready", "old", "gv", "plans", "day", "sv", "seen", "bl", "stale");
	static final Shape H2946 = Rt.shape("i", "k", "b", "spots", "ins", "out", "crop", "bed", "seat");
	static final Shape H2947 = Rt.shape("k", "x", "z", "a", "pose", "act", "hold");
	static final int R4 = Rt.slot();
	static final Shape H2954 = Rt.shape("k", "x", "z", "y", "cx", "cz", "a", "pose", "act");
	static final Shape H2955 = Rt.shape("k", "x", "z", "a", "pose", "act");
	static final Shape H2968 = Rt.shape("want", "f", "l");
	static final Shape H2970 = Rt.shape("x", "z", "a");
	static final Shape H2983 = Rt.shape("D", "len", "U", "at", "job", "tile", "claim", "slot", "groups", "asm", "serve", "klass", "home", "rest", "key");
	static final Shape H2984 = Rt.shape("am", "break", "noon", "aft", "eve");
	static final Shape H2989 = Rt.shape("h");
	static final Shape H2995 = Rt.shape("id");
	static final Shape H2996 = Rt.shape("foe", "pal", "love", "sp");
	static final Shape H3000 = Rt.shape("slot", "k", "m", "v", "h0", "h1");
	static final Shape H3009 = Rt.shape("x", "z");
	static final Shape H3010 = Rt.shape("x", "z", "a", "o");
	static final Shape H3011 = Rt.shape("L");
	static final Shape H3013 = Rt.shape("id", "k", "v", "head", "m", "at", "f", "l", "h0", "h1", "e", "ev", "words", "lead", "key", "n");
	static final Shape H3019 = Rt.shape("x", "z", "a", "w");
	static final Shape H3021 = Rt.shape("from", "arr", "end", "r", "p", "pose", "act", "hold", "k");
	static final Shape H3022 = Rt.shape("pose", "act", "k");
	static final Shape H3026 = Rt.shape("k", "j", "pose", "hold", "tool", "act", "walk");
	static final Shape H3027 = Rt.shape("must", "k", "pose", "act", "walk");
	static final Shape H3028 = Rt.shape("k", "pose", "act");
	static final Shape H3029 = Rt.shape("k", "pose", "hold", "act");
	static final Shape H3031 = Rt.shape("hold");
	static final Shape H3032 = Rt.shape("k", "pose", "act", "walk", "min");
	static final Shape H3038 = Rt.shape("act", "walk");
	static final Shape H3042 = Rt.shape("k", "j", "pose", "hold", "tool", "act", "walk", "min");
	static final Shape H3047 = Rt.shape("D", "len", "day", "segs", "id", "u", "kid", "a");
	static final Shape H3049 = Rt.shape("from", "arr", "end", "r", "v", "p", "pose", "act", "hold", "k", "min");
	static final Shape H3055 = Rt.shape("k", "j", "at", "pose", "hold", "act", "wk", "dw", "tool", "walk");
	static final Shape H3056 = Rt.shape("k", "g", "pose", "act", "wk", "dw", "fast", "walk", "run");
	static final Shape H3057 = Rt.shape("k", "g", "pose", "hold", "act", "walk");
	static final Shape H3066 = Rt.shape("from", "arr", "end", "r", "v", "p", "pose", "act", "hold", "k", "walk", "min");
	static final int R5 = Rt.slot();
	static final int R6 = Rt.slot();
	static final Shape H3092 = Rt.shape("x");
	static final Shape H3093 = Rt.shape("x", "q");
	static final Shape H3096 = Rt.shape("say", "u");
	static final Shape H3102 = Rt.shape("l");
	static final Shape H3105 = Rt.shape("wood", "stone", "iron", "diamond");
	static final Shape H3107 = Rt.shape("g");
	static final Shape H3108 = Rt.shape("g", "u");
	static final Shape H3110 = Rt.shape("u", "g");
	static final Shape H3112 = Rt.shape("d");
	static final Shape H3116 = Rt.shape("d", "u");
	static final Shape H3117 = Rt.shape("c");
	static final Shape H3121 = Rt.shape("q", "y");
	static final Shape H3124 = Rt.shape("q");
	static final Shape H3126 = Rt.shape("f");
	static final Shape H3144 = Rt.shape("q", "x");
	static final int R7 = Rt.slot();
	static final int R8 = Rt.slot();
	static final Shape H3150 = Rt.shape("u");
	static final int R9 = Rt.slot();
	static final int R10 = Rt.slot();
	static final int R11 = Rt.slot();
	static final Shape H3154 = Rt.shape("e", "near", "L");
	static final Shape H3167 = Rt.shape("b", "u");
	static final Shape H3168 = Rt.shape("b");
	static final int R12 = Rt.slot();
	static final Shape H3179 = Rt.shape("w", "t", "ic", "to", "s", "d", "k");
	static final Shape H3181 = Rt.shape("t");
	static final Shape H3184 = Rt.shape("k", "mates", "v", "m", "h0", "key", "n");
	static final Shape H3188 = Rt.shape("t", "ic", "e", "to", "near", "left");
	static final Shape H3195 = Rt.shape("farm", "wood", "mine", "smith", "build", "trade", "priest", "guard", "tavern", "heal", "lead", "play");
	static final Shape H3197 = Rt.shape("id", "x", "y", "z", "a", "pose", "act", "hold", "in", "kid", "sp", "g", "say");
	static final Shape H3199 = Rt.shape("quarrel", "court", "couple", "game", "lunch");
	static final Shape H3213 = Rt.shape("t", "p", "s", "d");
	static final Shape H3224 = Rt.shape("t", "ic", "e");
	static final int R13 = Rt.slot();
	static final int R14 = Rt.slot();
	static final int R15 = Rt.slot();
	static final Shape H3235 = Rt.shape("farm", "fish", "mill", "store", "tavern", "craft", "water", "forage");
	static final Shape H3237 = Rt.shape("h", "t", "now");
	static final Shape H3239 = Rt.shape("id", "i");
	static final Shape H3240 = Rt.shape("x", "y", "z", "a", "r", "d");
	static final int R16 = Rt.slot();
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; Object weather_4 = Rt.U; int W_37; int H_38; double N_39; int SEA_40; double TAU_41; Object Sim_42 = Rt.U; Object City_43 = Rt.U; Object S_44 = Rt.U; Object ter_45 = Rt.U; Object who_51 = Rt.U; Object hour_60 = Rt.U; Object FURN_64 = Rt.U; Object PATHS_65 = Rt.U; Object PASS_66 = Rt.U; Object THIN_67 = Rt.U; Object tiles_68 = Rt.U; Object ports_69 = Rt.U; Object routes_70 = Rt.U; Object byTile_71 = Rt.U; int navV_72; int groundV_73; Object dyAt_74 = Rt.U; Object costAt_76 = Rt.U; Object highAt_77 = Rt.U; Object ring_79 = Rt.U; Object inq_80 = Rt.U; int nroutes_81; Object towns_82 = Rt.U; Object folk_83 = Rt.U; Object blOf_84 = Rt.U; Object stamp_85 = Rt.U; Object logV_86 = Rt.U; Object news_87 = Rt.U; Object about_88 = Rt.U; int calls_89; Object FITS_93 = Rt.U; Object POSE_94 = Rt.U; Object one_95 = Rt.U; Object JOBN_96 = Rt.U; Object DO_98 = Rt.U; Object WHERE_99 = Rt.U; Object MEET_117 = Rt.U; Object PH_118 = Rt.U; double dayTmp_119; Object WORDS_122 = Rt.U; Object O_124 = Rt.U; Object ICONS_125 = Rt.U; Object TALK_127 = Rt.U; Object NEWS_129 = Rt.U; Object PAIRS_131 = Rt.U; Object CROWD_135 = Rt.U; Object CROWDEV_136 = Rt.U; Object SOLO_137 = Rt.U; Object PLEA_138 = Rt.U; Object GOALV_139 = Rt.U; Object GOODN_140 = Rt.U; Object AFTER_144 = Rt.U; Object people_161 = Rt.U; Object settle_163 = Rt.U; Object oneOf_165 = Rt.U; Object dots_166 = Rt.U; Object smooth_167 = Rt.U; Object FLAV_169 = Rt.U; Object scripts_170 = Rt.U; int nscripts_171; int ROUND_172; Object mark_174 = Rt.U; boolean waiting_175; Object Life_178 = Rt.U; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S206 extends Frame { final S3 up; Object i_207 = Rt.U; Object t_209 = Rt.U; Object h_212 = Rt.U; Object c_213 = Rt.U; Object rf_214 = Rt.U; Object g_215 = Rt.U; Object fx_216 = Rt.U; Object crop_217 = Rt.U; Object deck_218 = Rt.U; Object wet_219 = Rt.U; Object top_220 = Rt.U; Object up_221 = Rt.U; S206(S3 up) { super(up.rt); this.up = up; } }
	static final class S291 extends Frame { final S3 up; double x0_293; double z0_294; Object blocks_299 = Rt.U; S291(S3 up) { super(up.rt); this.up = up; } }
	static final class S372 extends Frame { final S3 up; Object i_373 = Rt.U; int dir_374; double key_375; Object q_376 = Rt.U; Object j_377 = Rt.U; Object A_378 = Rt.U; Object B_379 = Rt.U; S372(S3 up) { super(up.rt); this.up = up; } }
	static final class S436 extends Frame { final S3 up; Object bx_439 = Rt.U; Object bz_440 = Rt.U; Object G_449 = Rt.U; Object from_450 = Rt.U; Object heap_451 = Rt.U; S436(S3 up) { super(up.rt); this.up = up; } }
	static final class S694 extends Frame { final S3 up; Object t_696 = Rt.U; Object o_698 = Rt.U; Object l_704 = Rt.U; S694(S3 up) { super(up.rt); this.up = up; } }
	static final class S743 extends Frame { final S3 up; Object t_744 = Rt.U; S743(S3 up) { super(up.rt); this.up = up; } }
	static final class S833 extends Frame { final S3 up; Object up_835 = Rt.U; S833(S3 up) { super(up.rt); this.up = up; } }
	static final class S875 extends Frame { final S3 up; Object T_876 = Rt.U; Object i_877 = Rt.U; Object P_879 = Rt.U; Object n_880 = Rt.U; double x0_881; double z0_882; Object b_883 = Rt.U; Object L_884 = Rt.U; Object taken_887 = Rt.U; S875(S3 up) { super(up.rt); this.up = up; } }
	static final class S942 extends Frame { final S875 up; Object no_943 = Rt.U; S942(S875 up) { super(up.rt); this.up = up; } }
	static final class S1045 extends Frame { final S3 up; Object c_1053 = Rt.U; S1045(S3 up) { super(up.rt); this.up = up; } }
	static final class S1320 extends Frame { final S3 up; int h_1325; S1320(S3 up) { super(up.rt); this.up = up; } }
	static final class S1341 extends Frame { final S3 up; Object T_1342 = Rt.U; double D_1343; Object tm_1344 = Rt.U; Object day_1349 = Rt.U; Object f_1350 = Rt.U; Object A_1352 = Rt.U; Object kids_1353 = Rt.U; Object old_1354 = Rt.U; Object ev_1355 = Rt.U; Object leader_1356 = Rt.U; Object priest_1357 = Rt.U; Object busy_1360 = Rt.U; Object G_1361 = Rt.U; boolean dry_1363; double out_1364; Object best_1365 = Rt.U; Object soc_1370 = Rt.U; S1341(S3 up) { super(up.rt); this.up = up; } }
	static final class S1406 extends Frame { final S1341 up; Object p_1407 = Rt.U; S1406(S1341 up) { super(up.rt); this.up = up; } }
	static final class S1608 extends Frame { final S3 up; Object me_1609 = Rt.U; S1608(S3 up) { super(up.rt); this.up = up; } }
	static final class S1628 extends Frame { final S3 up; Object at_1642 = Rt.U; S1628(S3 up) { super(up.rt); this.up = up; } }
	static final class S1701 extends Frame { final S3 up; Object T_1702 = Rt.U; Object day_1703 = Rt.U; Object id_1704 = Rt.U; Object j_1705 = Rt.U; Object ids_1708 = Rt.U; Object P_1709 = Rt.U; double n_1710; Object acts_1712 = Rt.U; Object u_1713 = Rt.U; Object L_1716 = Rt.U; S1701(S3 up) { super(up.rt); this.up = up; } }
	static final class S1782 extends Frame { final S3 up; Object T_1783 = Rt.U; Object day_1784 = Rt.U; Object p_1785 = Rt.U; Object id_1787 = Rt.U; double a_1788; Object D_1789 = Rt.U; Object U_1790 = Rt.U; Object j_1791 = Rt.U; Object u_1792 = Rt.U; Object B_1794 = Rt.U; Object segs_1795 = Rt.U; double v_1796; double late_1797; Object cur_1798 = Rt.U; Object h_1804 = Rt.U; double wake_1805; S1782(S3 up) { super(up.rt); this.up = up; } }
	static final class S1875 extends Frame { final S1782 up; Object R_1877 = Rt.U; S1875(S1782 up) { super(up.rt); this.up = up; } }
	static final class S1914 extends Frame { final S1782 up; Object off_1916 = Rt.U; S1914(S1782 up) { super(up.rt); this.up = up; } }
	static final class S1948 extends Frame { final S3 up; Object day_1950 = Rt.U; Object p_1951 = Rt.U; Object n_1953 = Rt.U; double x0_1957; double z0_1958; S1948(S3 up) { super(up.rt); this.up = up; } }
	static final class S2022 extends Frame { final S3 up; Object s_2026 = Rt.U; S2022(S3 up) { super(up.rt); this.up = up; } }
	static final class S2031 extends Frame { final S2022 up; double n_2032; S2031(S2022 up) { super(up.rt); this.up = up; } }
	static final class S2097 extends Frame { final S3 up; Object T_2098 = Rt.U; Object a_2099 = Rt.U; Object b_2100 = Rt.U; double n_2101; Object t_2103 = Rt.U; Object o_2104 = Rt.U; double Y_2105; Object ev_2106 = Rt.U; Object K_2109 = Rt.U; Object soc_2110 = Rt.U; Object hb_2120 = Rt.U; Object nb_2121 = Rt.U; S2097(S3 up) { super(up.rt); this.up = up; } }
	static final class S2140 extends Frame { final S2097 up; Object e_2141 = Rt.U; S2140(S2097 up) { super(up.rt); this.up = up; } }
	static final class S2222 extends Frame { final S3 up; Object v_2224 = Rt.U; boolean ok_2225; S2222(S3 up) { super(up.rt); this.up = up; } }
	static final class S2299 extends Frame { final S3 up; Object T_2300 = Rt.U; S2299(S3 up) { super(up.rt); this.up = up; } }
	static final class S2320 extends Frame { final S3 up; Object T_2321 = Rt.U; Object g_2322 = Rt.U; double r_2323; Object ids_2324 = Rt.U; Object tm_2325 = Rt.U; Object s_2328 = Rt.U; double n_2329; Object P_2330 = Rt.U; Object lines_2331 = Rt.U; Object e_2332 = Rt.U; Object ic_2333 = Rt.U; Object v_2334 = Rt.U; S2320(S3 up) { super(up.rt); this.up = up; } }
	static final class S2341 extends Frame { final S2320 up; Object hd_2345 = Rt.U; S2341(S2320 up) { super(up.rt); this.up = up; } }
	static final class S2358 extends Frame { final S2320 up; Object a_2360 = Rt.U; Object b_2362 = Rt.U; Object third_2363 = Rt.U; Object scenes_2364 = Rt.U; S2358(S2320 up) { super(up.rt); this.up = up; } }
	static final class S2383 extends Frame { final S2358 up; Object q_2390 = Rt.U; S2383(S2358 up) { super(up.rt); this.up = up; } }
	static final class S2491 extends Frame { final S3 up; Object T_2492 = Rt.U; Object p_2493 = Rt.U; double t_2494; Object tm_2495 = Rt.U; int full_2496; Object P_2498 = Rt.U; Object o_2499 = Rt.U; Object s_2500 = Rt.U; Object r_2502 = Rt.U; Object g_2503 = Rt.U; S2491(S3 up) { super(up.rt); this.up = up; } }
	static final class S2555 extends Frame { final S3 up; Object box_2558 = Rt.U; double cx_2559; double cy_2560; S2555(S3 up) { super(up.rt); this.up = up; } }
	static final class S2637 extends Frame { final S3 up; Object T_2638 = Rt.U; Object p_2639 = Rt.U; double k_2640; Object t_2642 = Rt.U; Object o_2643 = Rt.U; double a_2644; Object ev_2645 = Rt.U; Object me_2649 = Rt.U; S2637(S3 up) { super(up.rt); this.up = up; } }
	static final class S2681 extends Frame { final S3 up; Object id_2682 = Rt.U; Object T_2686 = Rt.U; double x_2688; Object s_2691 = Rt.U; S2681(S3 up) { super(up.rt); this.up = up; } }
	static final class S2786 extends Frame { final S3 up; Object u_2787 = Rt.U; Object walk_2788 = Rt.U; S2786(S3 up) { super(up.rt); this.up = up; } }
	static final class S2791 extends Frame { final S2786 up; Object v_2792 = Rt.U; S2791(S2786 up) { super(up.rt); this.up = up; } }
	static final class S2834 extends Frame { final S3 up; Object r_2843 = Rt.U; S2834(S3 up) { super(up.rt); this.up = up; } }
	static Object xmain36_16(S3 e) {
		final Rt rt = e.rt;
		e.W_37 = 96;
		e.H_38 = 96;
		e.N_39 = ((double) (e.W_37) * (double) (e.H_38));
		e.SEA_40 = 62;
		e.TAU_41 = (Rt.n(Rt.box(Math.PI)) * 2.0);
		e.Sim_42 = (Object) null;
		e.City_43 = (Object) null;
		e.S_44 = (Object) null;
		e.ter_45 = (Object) null;
		e.who_51 = new Fn(e, "who", 1, (f, n, a, b, c, r) -> who1149_25((S3) f, a));
		e.hour_60 = new Fn(e, "hour", 1, (f, n, a, b, c, r) -> Rt.box(hour1194_33((S3) f, a)));
		e.FURN_64 = rt.pattern(R0, "^(anvil|furnace|craft|crafting|chest|bell|barrel|books|loom|cauldron|altar|hay|campfire|table|blackboard|composter|stand|lectern|grind|shelf|hearth|pot|urn|bench|brew|mapdesk|chair|workbench|smithing|trough|sign|wool|pumpkin|glow|iron|copper|gold)", "");
		e.PATHS_65 = rt.pattern(R1, "^(path|gravel|cobble|stonebrick|brick|planks|oak|birch|spruce|dark|slab|sandstone|mossy|coarse)", "");
		e.PASS_66 = Rt.ob(H2862, Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1));
		e.THIN_67 = Rt.ob(H2863, Rt.box(1), Rt.box(1), Rt.box(1));
		e.tiles_68 = Rt.ob();
		e.ports_69 = Rt.ob();
		e.routes_70 = rt.make("Map");
		e.byTile_71 = Rt.ob();
		e.navV_72 = 1;
		e.groundV_73 = 1;
		e.dyAt_74 = rt.make("Uint8Array", Rt.box((256.0 * 16.0)));
		e.costAt_76 = new Fn(e, "costAt", 2, (f, n, a, b, c, r) -> costAt1215_89((S3) f, a, b));
		e.highAt_77 = new Fn(e, "highAt", 2, (f, n, a, b, c, r) -> highAt1221_90((S3) f, a, b));
		e.ring_79 = rt.make("Int32Array", Rt.box(1024));
		e.inq_80 = rt.make("Uint8Array", Rt.box(256));
		e.nroutes_81 = 0;
		e.towns_82 = Rt.ob();
		e.folk_83 = Rt.ob();
		e.blOf_84 = Rt.ob();
		e.stamp_85 = "";
		e.logV_86 = Rt.box((-1));
		e.news_87 = Rt.ob();
		e.about_88 = Rt.ob();
		e.calls_89 = 0;
		e.FITS_93 = Rt.ob(H2864, Rt.arr("hammer"), Rt.arr("sell"), Rt.arr("pray", "serve"), Rt.arr("teach"), Rt.arr("fish"), Rt.arr("carry"), Rt.arr("count", "carry"), Rt.arr("serve"), Rt.arr("water"), Rt.arr("mine", "pick"), Rt.arr("water"));
		e.POSE_94 = Rt.ob(H2865, "sit", "sit", "sleep", "sit", "sit", "work", "stand", "work", "work", "stand");
		e.one_95 = new Fn(e, "one", 2, (f, n, a, b, c, r) -> one1263_198((S3) f, a, b, Rt.rest(2, n, a, b, c, r)));
		e.JOBN_96 = Rt.ob(H2866, "woodcutter", "miner", "smith", "builder", "healer", "trader", "priest", "teacher", "guard");
		return Rt.GO;
	}
	static Object xmain97_219(S3 e) {
		final Rt rt = e.rt;
		e.DO_98 = Rt.ob(H2867, Rt.arr(Rt.arr(Rt.arr("hoe", "hoe", "breaking up the ground"), Rt.arr("sow", "basket", "sowing wheat"), Rt.arr("sow", "basket", "planting beetroot in a line"), Rt.arr("carry", "bucket", "watering the seedlings")), Rt.arr(Rt.arr("hoe", "hoe", "weeding"), Rt.arr("work", (Object) null, "scaring off a crow"), Rt.arr("carry", "bucket", "watering the field"), Rt.arr("stand", "hoe", "looking at the wheat to see if it has grown")), Rt.arr(Rt.arr("work", "basket", "bringing in the wheat"), Rt.arr("work", "basket", "pulling up beetroot"), Rt.arr("carry", "basket", "carrying the harvest"), Rt.arr("hoe", "hoe", "turning over the stubble")), Rt.arr(Rt.arr("work", "plank", "mending the fence"), Rt.arr("dig", "hoe", "clearing the ditch"), Rt.arr("stand", "hoe", "looking at a frozen field"), Rt.arr("work", "bucket", "spreading muck, upwind"))), Rt.arr(Rt.arr("chop", "axe", "cutting down a tree"), Rt.arr("chop", "axe", "taking the branches off a log"), Rt.arr("stand", "axe", "deciding which way it will fall"), Rt.arr("carry", "plank", "stacking logs")), Rt.arr(Rt.arr("dig", "pick", "digging"), Rt.arr("dig", "pick", "following a seam"), Rt.arr("stand", "pick", "tapping a rock and listening"), Rt.arr("carry", "stone", "hauling stone")), Rt.arr(Rt.arr("hammer", "hammer", "hammering a horseshoe"), Rt.arr("hammer", "hammer", "beating out a pick head"), Rt.arr("work", "hammer", "working the fire"), Rt.arr("stand", "hammer", "looking down a blade with one eye shut")), Rt.arr(Rt.arr("hammer", "hammer", "nailing a beam"), Rt.arr("work", "plank", "measuring a plank for the third time"), Rt.arr("stand", "plank", "standing back to look at it"), Rt.arr("hammer", "hammer", "patching a roof edge")), Rt.arr(Rt.arr("stand", "basket", "minding the stall"), Rt.arr("work", "basket", "laying out the goods"), Rt.arr("wave", (Object) null, "calling out prices"), Rt.arr("read", "book", "doing the accounts")), Rt.arr(Rt.arr("pray", (Object) null, "praying"), Rt.arr("work", "broom", "sweeping the step"), Rt.arr("read", "book", "practising a sermon"), Rt.arr("work", (Object) null, "lighting the candles")), Rt.arr(Rt.arr("talk", "book", "teaching"), Rt.arr("read", "book", "marking slates")), Rt.arr(Rt.arr("work", "basket", "sorting herbs"), Rt.arr("work", "soup", "stirring something medicinal"), Rt.arr("read", "book", "looking up a rash")), Rt.arr(Rt.arr("stand", "shield", "on watch"), Rt.arr("stand", "lantern", "listening to a hedge")), Rt.arr(Rt.arr("fish", "rod", "fishing"), Rt.arr("fish", "rod", "waiting for a fish to make a mistake"), Rt.arr("work", "basket", "mending a net")), Rt.arr(Rt.arr("carry", "basket", "carrying sacks to the mill"), Rt.arr("work", (Object) null, "grinding flour")), Rt.arr(Rt.arr("read", "book", "counting the stores"), Rt.arr("carry", "basket", "stacking sacks")), Rt.arr(Rt.arr("work", "soup", "stirring the soup"), Rt.arr("work", "broom", "sweeping under the benches"), Rt.arr("carry", "bread", "carrying bread out")), Rt.arr(Rt.arr("work", (Object) null, "weaving"), Rt.arr("work", "plank", "carving a spoon"), Rt.arr("work", (Object) null, "mending a coat"), Rt.arr("sit", (Object) null, "plaiting a rope")), Rt.arr(Rt.arr("work", "bucket", "drawing water"), Rt.arr("carry", "bucket", "carrying water"), Rt.arr("work", "basket", "washing clothes")), Rt.arr(Rt.arr("work", "basket", "picking mushrooms, carefully"), Rt.arr("work", "basket", "gathering kindling"), Rt.arr("stand", "basket", "looking for berries")), Rt.arr(Rt.arr("listen", (Object) null, "hearing complaints"), Rt.arr("talk", (Object) null, "settling an argument about a fence"), Rt.arr("read", "book", "going through the town books"), Rt.arr("stand", (Object) null, "being seen")));
		e.WHERE_99 = Rt.ob(H2868, Rt.arr("forge", "forge"), Rt.arr("market", "store"), Rt.arr("temple", "shrine"), Rt.arr("school", "hall", "shrine"), Rt.arr("well", "well"), Rt.arr("well"), Rt.arr("dock"), Rt.arr("mill", "watermill"), Rt.arr("store"), Rt.arr("tavern"), Rt.arr("well"), Rt.arr("hall", "market"));
		return Rt.GO;
	}
	static Object xmain116_243(S3 e) {
		final Rt rt = e.rt;
		e.MEET_117 = Rt.ob(H2869, Rt.arr("funeral", Rt.box(0.5), Rt.arr("graves", "temple", "shrine"), "at the funeral", "saying a few words"), Rt.arr("party", Rt.box(0.8), Rt.arr("market", "tavern", "hall"), "at the wedding", "making a wedding speech"), Rt.arr("vote", Rt.box(0.95), Rt.arr("hall", "market"), "waiting to vote", "counting the votes"), Rt.arr("meeting", Rt.box(0.7), Rt.arr("hall", "market"), "at the town meeting", "reading out the new rule"), Rt.arr("vote", Rt.box(0.95), Rt.arr("hall", "market"), "voting on whether to stay", "counting hands"), Rt.arr("vote", Rt.box(0.95), Rt.arr("hall", "market"), "voting on whether to leave", "counting hands"), Rt.arr("meeting", Rt.box(0.8), Rt.arr("hall", "market"), "at the town meeting", "explaining how it will work"), Rt.arr("meeting", Rt.box(0.8), Rt.arr("hall", "market"), "at a loud meeting", "asking for quiet"), Rt.arr("meeting", Rt.box(0.7), Rt.arr("hall", "market"), "hearing about the plot", "reading out the evidence"), Rt.arr("meeting", Rt.box(0.7), Rt.arr("hall", "market"), "hearing the new law", "reading out the new law"), Rt.arr("meeting", Rt.box(0.7), Rt.arr("store", "market", "hall"), "at a meeting about food", "counting what is left"), Rt.arr("pray", Rt.box(0.6), Rt.arr("temple", "shrine"), "asking for rain", "asking the sky, politely"), Rt.arr("pray", Rt.box(0.4), Rt.arr("temple", "shrine"), "praying for the sick", "reading out the names"), Rt.arr("meeting", Rt.box(0.8), Rt.arr("hall", "market"), "hearing what happened at the border", "explaining what happened"), Rt.arr("meeting", Rt.box(0.5), Rt.arr("market", "hall"), "at a meeting about the shortage", "explaining the shortage"), Rt.arr("pray", Rt.box(0.6), Rt.arr("temple", "shrine"), "listening to a new idea", "preaching"), Rt.arr("pray", Rt.box(0.6), Rt.arr("temple", "shrine"), "arguing about a rule, quietly", "explaining the new rule"), Rt.arr("party", Rt.box(0.8), Rt.arr("temple"), "at the opening of the temple", "opening the temple"), Rt.arr("party", Rt.box(0.9), Rt.arr("wonder"), "admiring it", "explaining how it stays up"), Rt.arr("party", Rt.box(0.8), Rt.arr("market"), "at the new market", "opening the market"), Rt.arr("pray", Rt.box(0.5), Rt.arr("temple", "shrine"), "talking about the star", "explaining the star"), Rt.arr("party", Rt.box(0.85), Rt.arr("tavern", "market"), "at the feast", "proposing a toast"), Rt.arr("party", Rt.box(0.8), Rt.arr("market", "hall"), "at the feast of friendship", "proposing a toast"), Rt.arr("party", Rt.box(0.7), Rt.arr("market", "tavern"), "celebrating the end of a quarrel", "proposing a toast"), Rt.arr("party", Rt.box(0.7), Rt.arr("market", "hall"), "celebrating one book instead of two", "reading from the book"), Rt.arr("party", Rt.box(0.9), Rt.arr("well"), "celebrating the new town", "making a speech about the well"), Rt.arr("party", Rt.box(0.5), Rt.arr("forge"), "looking at the new tools", "showing off the new tools"), Rt.arr("party", Rt.box(0.8), Rt.arr("market", "tavern"), "at a welcome home", "telling the whole story"), Rt.arr("party", Rt.box(0.6), Rt.arr("market"), "looking at the golem", "introducing the golem"), Rt.arr("party", Rt.box(0.5), Rt.arr("market"), "looking at the masterpiece", "explaining the masterpiece"), Rt.arr("party", Rt.box(0.9), Rt.arr("well"), "celebrating the new clan", "making a speech"), Rt.arr("party", Rt.box(0.8), Rt.arr("well"), "celebrating dry land", "making a speech"), Rt.arr("party", Rt.box(0.6), Rt.arr("dock"), "at the opening of the dock", "opening the dock"), Rt.arr("party", Rt.box(0.6), Rt.arr("mill", "watermill"), "at the opening of the mill", "opening the mill"), Rt.arr("party", Rt.box(0.7), Rt.arr("hall"), "at the opening of the hall", "opening the hall"));
		e.PH_118 = Rt.ob(H2870, Rt.arr("stand", "flower", "talk"), Rt.arr("stand", "soup", "talk"), Rt.arr("stand", (Object) null, "talk"), Rt.arr("listen", (Object) null, "talk"), Rt.arr("pray", (Object) null, "pray"), Rt.arr("stand", "basket", "talk"));
		e.dayTmp_119 = 0.0;
		e.WORDS_122 = Rt.ob(H2871, "having words", "talking to somebody they like", "out for some air", "catching up", "putting the world right", "eating lunch with the others", "remembering things differently", "at the market", "playing");
		e.O_124 = Rt.ob(H2872, Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0));
		e.ICONS_125 = Rt.arr("bread", "heart", "broken", "storm", "sun", "snow", "coin", "pick", "axe", "star", "house", "ballot", "crown", "candle", "ear", "anger", "flower", "baby", "book", "boot", "cup", "question", "skull", "wolf", "cart", "music", "sleep", "ball", "tree", "sword");
		return Rt.GO;
	}
	static Object xmain126_365(S3 e) {
		final Rt rt = e.rt;
		e.TALK_127 = Rt.ob(H2873, Rt.arr("heart", "I will say this for {x}: they return things.|They still have my rake.|They have not finished with it.", "{x} is all right, you know.|I have always said so.|You have never said so.", "{x} helped with my roof. Did not even sigh.|They sighed at mine.|Yours is a bigger roof.", "I have a lot of time for {x}.|You only like them for the soup.|It is very good soup.", "If I had two chairs, {x} could have one.|You have two chairs.|Then I had better tell them."), Rt.arr("question", "{x} is all right, you know.|{x}? Really?|We must know different people called {x}.", "I have a lot of time for {x}.|You have not lent them a ladder.|Everybody has something.", "You should give {x} a chance.|I gave them a chance. They kept it.|I said all right. I did not say wonderful."), Rt.arr("anger", "Do not look now. {x} is about.|What have they done now?|Nothing yet. That is how it starts.", "{x} said good morning. I did not care for the tone.|What sort of tone?|A morning sort of tone.", "I am not saying a word about {x}. Not one.|I cannot stand them either. Go on.|Sit down. This will take a while.", "{x} still has my bucket.|I heard it was a nice bucket.|It is the principle. And the bucket.", "I saw {x} today. I pretended to be a fence.|Did it work?|They leaned on me."), Rt.arr("question", "{x} said good morning. I did not care for the tone.|{x} has always been nice to me.|Well, you would say that.", "I am not saying a word about {x}.|Good. That is my friend.|Then I will say it to somebody else.", "{x} still has my bucket.|You gave {x} that bucket. I was there.|I gave it in a lending way."), Rt.arr("sun", "Nice day.|It will not last.|Let us not get used to it.", "Look at that. Not a cloud.|My knee says rain.|Your knee said that last week.", "Good drying weather.|I will believe it when it is dry.", "You can see all the way to the hill.|What is it doing?|Same as yesterday.", "Lovely out.|Too bright, if anything.|You could shut one eye."), Rt.arr("storm", "It is thinking about raining.|It is always thinking about something.|I will get the washing in.", "Bit grey.|I quite like grey.|You would.", "That cloud has been there since breakfast.|As long as it stays up there.|I have asked it to."), Rt.arr("storm", "Good for the beetroot.|The beetroot can have it.|It has had most of it.", "It is only water.|There is a lot of it, though.|We could stand somewhere else.", "Is it raining on you as well?|It goes round me. I am very thin.", "I came out without a hat. Again.|You own one hat. It is at home.|It is having a lovely dry day.", "My boots have started a pond.|Any ducks yet?|One. It seems happy."), Rt.arr("snow", "Cold.|Very.|Soup?", "I cannot feel my hat.|You are not wearing a hat.|That explains it.", "Somebody has built a snow {l}.|It has the nose just right.|Do not tell {l}.", "It is quite pretty, if you do not have to walk in it.|I have walked in it.|I can see that. You are blue.", "I am wearing both coats.|Everything I own is on my feet.|Roll on spring."), Rt.arr("storm", "Windy.|What?|I said windy!", "There goes somebody's washing.|I think it was yours.|It will be in {u} by supper.", "Hold on to your hat.|I am holding on to the fence.|Good. Hold the fence on too."), Rt.arr("question", "Is that you, {b}?|It might be. Who is asking?|I was hoping you would know.", "I have been talking to that post for some time.|Did it agree with you?|More than you do.", "Foggy.|Where are you standing?|Stay there. I will come and find you."), Rt.arr("sun", "No rain again.|We could ask for it nicely.|I will bring a bucket, to show willing.", "The well sounds further away than it was.|Did you drop something?|A stone. I am still listening.", "I said something rude to the sky.|Keep your voice down. It can hear.|I have apologised. Twice.", "My cabbages look like old men.|Mine look like your cabbages.|It will rain when we stop looking."), Rt.arr("bread", "The barn is full. I went in and looked twice.|It makes me nervous.|Enjoy it while it is there.", "We have more bread than sense.|We always had more bread than sense.|Now we have a lot more bread.", "Second helpings again tonight.|I had thirds. Do not tell anyone.|Your belt told me.", "Somebody has been feeding the ducks cake.|What sort of cake?|The ducks can hardly walk."), Rt.arr("bread", "Soup again.|We had soup. It was more of a warm idea.|I will pretend yours has a carrot in it.", "What is in the soup?|Mostly water. Some hope.|I thought I could taste hope.", "I dreamed about a potato.|Was it a big one?|Do not make me describe it.", "The barn echoes now.|I heard. I thought it was my stomach.|It will be better by harvest."), Rt.arr("coin", "{u} will take {g} if we have any to spare.|What do they do with it all?|I did not like to ask.", "The cart from {u} is due. More {g}, I expect.|They always say it is the last one.|It was the last one last time.", "Have you seen what {u} wants for a cartload?|You should ask for an egg on top.|I did. That is why it costs so much.", "I sold some {g} to {u}. I feel quite clever.|They count it twice, you know.|I counted it three times."), Rt.arr("coin", "There is hardly any {g} left.|I am using my old lot until it falls apart.|I will be next to you, falling apart.", "Have you seen the price of {g}?|It will come down.|Or we will get used to it.", "One bit of {g}, and they wanted a chicken for it.|A whole chicken?|It was a good chicken, too.", "I asked for {g} and they laughed.|A nice laugh?|No. I shall manage without. Loudly."), Rt.arr("coin", "You cannot give {g} away at the moment.|Try {u}. They will buy anything.|I sold them a stick once.", "Everybody has {g}. I use mine as a doorstop.|I have a pile you could hide a cow in.|Is that where the cow went?", "There is {g} up to the rafters.|Then why is my roof still leaking?|You have not asked it to stop."), Rt.arr("crown", "What do you make of {l}?|Could be worse. Has been.|Let us leave it at that.", "{l} has been saying things again.|Means well, I think.|That is what worries me.", "{l} waved at me. I think it was at me.|I was behind you.|I shall wave back anyway.", "Do you ever wonder what {l} does all day?|Points at things, mainly.|Somebody has to.", "I voted for the other one. Do not tell anyone.|What other one?|Never mind."), Rt.arr("crown", "How much longer is {l} going to be in charge?|I give it until harvest.|This harvest?", "I went to complain to {l}. There was a queue.|I was in that queue. I had two complaints.|I had one, but I took my time.", "Nobody is listening to {l} any more.|Sorry, who?|Exactly.", "{l} made a speech. The hens left.|I nodded all through it. I was asleep.|You were the best audience there.", "Something will have to be done about {l}.|You could stand.|I am standing. That is about my limit."), Rt.arr("crown", "{l} is doing a decent job, considering.|Considering what?|Considering us.", "I like {l}. There, I said it.|I like them too. It is unsettling.|Do not let it get back to them.", "{l} remembered my name.|What did they call you?|{b}. But they said it warmly."), Rt.arr("question", "Who is in charge here, anyway?|I thought it was you.|I thought it was the goat.", "Somebody ought to decide about the well.|What about it?|That is what somebody ought to decide.", "We should have a meeting.|We had one. Nobody knew who should start.|I thought that went quite well."), Rt.arr("ear", "Keep your voice down. It is about {x}.|We are talking about turnips, if anybody asks.|Lovely turnips.", "Is it still on for Thursday?|I have forgotten the password.|It is turnip. Do not shout it.", "I have brought the notebook.|Does it say what is in it on the front?|...I will turn it round.", "You have not told anyone about {x}?|Only my mother. And her friends.|We will need a bigger notebook."), Rt.arr("ballot", "Do we really need the {c}?|It is a long way to go to be told what to do.|They could tell us by post.", "I hear some people want us to leave the {c}.|My cousin says we could manage.|Your cousin cannot manage a gate.", "What have the {c} ever done for us?|They sent that cheese.|It was a good cheese, to be fair."), Rt.arr("heart", "The {d} are all right, really.|They say the same about us.|That is nice of them. Really.", "I met one of the {d}. Perfectly normal.|They do put odd things in soup.|I ate it. I am still here.", "I might visit {u}, if the road is dry.|Take a hat. They like hats.|To wear, or to give?"), Rt.arr("sword", "Nobody is talking to the {d} at the moment.|Remind me why?|It is complicated. There was a fence in it.", "I saw one of the {d} by the fence. Looking.|Looking at what?|At our fence. As if it was a normal fence.", "If you meet one of the {d}, nod. No more than that.|I nodded once. It took them years to get over it.|Nod less, then."), Rt.arr("heart", "Our friends the {d} are sending somebody over.|I will hide the good cups.|They have already seen the good cups.", "We are friends with the {d}, so smile.|I am smiling. This is it.|Try it with your eyes as well.", "Is it our turn to feed the {d}?|It was our turn last time.|They bring their own spoons, at least."), Rt.arr("anger", "We do not speak to the family of {y}. You know that.|Why not, exactly?|I would have to ask my mother.", "My family has not forgotten about {q}.|Were you there?|No, but I have been told about it. Often.", "It all goes back to {q}.|That was before you were born.|We are keeping it going out of respect.", "Before you ask: yes, I am still cross about {q}.|I was going to ask about lunch.|Oh. Yes. Lunch."), Rt.arr("ear", "You did not hear this from me.|Who told you that?|I am only passing it on.", "You will never guess what I heard.|That is not how I heard it.|I may have added the last bit.", "Have you heard about {u}?|I believe about half of that.|Which half? I will tell them.", "Somebody off the cart told me something.|I knew it. I did not, but I knew it.|It must be true. I have heard it twice.", "I do not repeat things. But listen.|It was a hedge when I heard it.|Tell nobody. I have told everybody."), Rt.arr("candle", "{x} has been asking the sky for things again.|Any answer?|Not yet. We keep looking up.", "Did you hear what {x} prayed for?|I would have asked for a new spade.|Perhaps they do requests.", "Do you think anyone is listening up there?|If they are, they are very quiet about it.|So was my father. He heard everything.", "I left a loaf out, after what {x} asked for.|Did they take it?|Something did. I am not saying who."), Rt.arr("candle", "You coming to the shrine later?|If my knees allow it.|Bring your own cushion.", "They were singing for {f} again.|I liked the second song. It ended.|I was in the second song.", "I have been thinking about {f}.|Did it help?|I feel better. Or it was the soup.", "I did think about {f} today, while digging.|What did you think?|That I had dug far enough."), Rt.arr("candle", "We are supposed to {q}, you know.|Nobody told my grandmother.|I am sure it is written down somewhere.", "I nearly forgot to {q}.|I do it on the days when people are looking.|It is the thought that counts.", "Do you always {q}?|I do my best.|That is a no, then."), Rt.arr("question", "Do you people really believe in {f}?|Most days.|What happens on the other days?", "What is it you do for {f}, exactly?|We sit, we sing, there is soup.|What kind of soup?", "I heard some of your lot singing for {f}.|You could come. Nobody bites.|I might look in. For the soup."), Rt.arr("book", "You know we have a law now: {q}.|Who thought of that?|I expect there was a reason. Nobody wrote it down.", "Somebody carved it on a rock: {q}.|It is on a rock, so it must be right.|That is why I sat on it.", "I nearly broke a law this morning.|Which one?|\"{q}.\" It was very close."), Rt.arr("question", "Careful. In this town {q}.|Says who?|Everybody. Better safe.", "You know how it is here: {q}.|I do not believe in that. I do keep to it, though.|That is the best way to not believe in it.", "My aunt says {q}.|I did that once. My hat blew off.|There you are, then."), Rt.arr("house", "Have you seen the new place {x} has?|I counted the windows.|So did I. We should compare.", "New roof at the {x} house.|I give it two winters.|You gave ours two winters.", "{x} has been building. I can hear them being pleased.|It blocks my sun, but it is nicely done.|We will never hear the end of it.", "I walked past the {x} house. Slowly.|Who needs that many chimneys?|I am not jealous. I was only measuring."), Rt.arr("house", "I have been looking at my roof.|And?|It looked back.", "Our roof leaks in three places now.|That is one more than last year.|I put a bucket under two of them.", "I am thinking of adding a room.|What for?|To put the other rooms' things in.", "I ought to mend that wall.|My brother-in-law knows a man with a ladder.|So do I. That is the trouble."), Rt.arr("house", "They have started on the new {q}.|How long will that take?|They are very sure. So, years.", "The {q} is coming along.|Is it meant to lean?|They say it settles.", "I went to watch them build the {q}.|They were having lunch when I looked.|It is a very thorough lunch."), Rt.arr("bread", "The beetroot is coming on.|It usually does.|You could sound pleased for it.", "I have grown a carrot shaped like {l}.|Can I see it?|We ate it. It felt disrespectful.", "There is a crow that knows my name.|What does it call you?|I cannot repeat it.", "I have been bending over since sunrise.|You should stand up now and then.|I tried that. Everything was still there."), Rt.arr("pick", "It is very dark down there, you know.|Did you bring a torch?|That was the first mistake.", "I found a rock today.|Only one?|I put it back. It looked settled.", "We heard something behind the wall.|Was it another miner?|We said hello. It said it back. It was us."), Rt.arr("axe", "I cut down a tree today.|Did you ask it first?|It is a bit late to ask.", "That big tree looked at me again.|Which one?|I left it alone. We have an understanding.", "There is a knack to it. You hit the tree.|I thought there was more to it.|There is. You also have to move."), Rt.arr("pick", "I have been hitting the same bit of iron since Tuesday.|Is it winning?|It is a draw, so far.", "Somebody asked me to sharpen a spoon.|What did you say?|I charged extra and asked no questions.", "It is warm in there. That is the best of it.|Can you look at my spade? It has gone round at the end.|Bring it over. Everybody else does."), Rt.arr("house", "It is nearly straight.|How nearly?|You would not notice without a ball.", "I measured twice. I got two answers.|Which one did you use?|The one in the middle.", "They want another window now.|Do they know about walls?|I explained about walls. They want fewer."), Rt.arr("cup", "Does it hurt when I say it does?|It does now.|Then rest it. That is my advice for everything.", "I have run out of the green stuff.|Is the brown stuff any good?|It is the same stuff. It is just older.", "Three bad backs and a swallowed button.|Did you get the button back?|We are waiting."), Rt.arr("coin", "I sold a kettle to somebody who came in for a hat.|What did they do about the hat?|Wore the kettle.", "They wanted it for half. We settled on half.|You drive a hard bargain.|I have a reputation to keep up.", "Business is business.|Is that my kettle?|It was. It has moved on, and so should you."), Rt.arr("candle", "I had three people in this morning. One was lost.|Did they stay?|Until the soup.", "The sermon is a short one this week.|You said that last week.|It was short. It was the pauses.", "We are nearly out of candles.|Could you talk faster?|It has been suggested before."), Rt.arr("book", "They can count to nine now.|What happens after nine?|Lunch, mostly.", "I asked what two and two made. We had a vote.|Who won?|Five, by a wide margin.", "One of them brought in a frog. It did well.|Better than mine, then.|I did not like to say."), Rt.arr("sword", "All quiet last night.|That is what I would say if I had been asleep.|I was resting my eyes in turns.", "I asked a hedge who went there.|What did it say?|It would not give its name.", "I saw a light in the hills.|Did you go and look?|I shouted at it from here. It is part of the training."), Rt.arr("boot", "Busy?|I am always busy. I am just not doing anything.|I can see that.", "I have been meaning to start since breakfast.|So have I. It is tiring.|I have sat down to think about it.", "I had one job today.|And how is it going?|It is still there. I checked."), Rt.arr("question", "{x} is not much of a {q}, are they?|They are learning. We are what they learn on.|I will have it seen to. By somebody else.", "I had {x} in to do a job. I have since done it again.|They are very friendly, though.|Very. They stayed for supper."), Rt.arr("star", "Nobody is a better {q} than {x}.|It is a pleasure to stand about and watch.|I took a chair.", "You can always tell when {x} did it.|It is the straight edges that give it away.|I hope they are teaching somebody.", "I watched {x} work today.|They make it look easy. I tried. It is not.|I clapped. They asked me to leave."), Rt.arr("star", "That is a fine {q} you have there.|It was {x} who made it.|It must have some stories in it.", "Is that really the {q} people talk about?|It has been in better hands than mine.|It has been in worse. I knew them.", "Can I hold the {q}?|You can look at it. With your eyes.|I would not drop it. I dropped the last one."), Rt.arr("flower", "I still look for {x} when I walk past.|So do I. I wave at the door.|Well. More soup?", "{x} would have liked today.|They would have complained about it, too.|They would have liked that most of all.", "I was thinking about {x}.|Remember the business with the ladder?|I still have the ladder.", "It is quiet without {x}.|I have a spoon of theirs. I keep it polished.|They would have hated the fuss."), Rt.arr("baby", "{x} is walking now. Into things, mainly.|They grow up so fast. Mine still has not.|We have moved the crockery.", "Have you seen little {x}?|They have your ears. Sorry.|I am told I will grow into them.", "{x} said a word today.|Was it a nice word?|It was \"goat\". We are very proud."), Rt.arr("star", "I am going to {q}, you know. One day.|You said that last year.|It is still one day.", "I have not forgotten. I still mean to {q}.|What is stopping you?|The weather, mostly.", "All I ever wanted was to {q}.|I would come too, but there is the goat.|Bring the goat."), Rt.arr("star", "I promised {x} I would {q}.|That is a lot to hand somebody.|They just looked at me, and then at the hills.", "My family has been meaning to {q} for ages.|You could just say you did.|I would know.", "It was {x} who wanted to {q}. Now it is me.|Did they say how?|They said \"somehow\"."), Rt.arr("coin", "People come a long way for our {g}.|It is only {g}.|Do not say that where they can hear.", "They were talking about our {g} on the road.|I tell them it is a secret. It is not.|What do you say when they ask?", "Do you ever get tired of {g}?|I could not look at any more.|You say that, and then you go back for more."), Rt.arr("skull", "They say there is an older town under this one.|Do they want it back?|Nobody has asked.", "I dug a hole and found somebody's cup.|Was it a nice cup?|I have put it on the shelf, facing the wall.", "You know we are standing on {u}?|Is that why the floor is warm?|I walk more softly these days."), Rt.arr("crown", "While I have you, {l}: my fence.|Is it the same fence?|It leans more now. It has had time.", "{l}, I have a small matter to raise.|Go on. Quickly, if you can.|It can wait. It has waited since spring.", "Hello, {l}. Lovely hat.|What do you want?|A smaller hat of my own, one day.", "Can I ask you something, {l}?|I am listening. I am also eating.|It is about the noise you make eating."), Rt.arr("boot", "You well?|Mustn't grumble.|Good talk.", "Have you seen my goat?|Which goat?|The one that is looking at us.", "I have lost a boot.|Which foot?|Both, eventually.", "Do you ever think about sheep?|Only when I cannot sleep.|I think that is what they are for.", "Hello, {b}.|Hello.|Well, I must get on.", "What was I saying?|You had not started.|Good. Then I have not lost my place."));
		return Rt.GO;
	}
	static Object xmain128_425(S3 e) {
		final Rt rt = e.rt;
		e.NEWS_129 = rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(Rt.ob(H2874, "dry", "hungry", "plenty", "prayer", "rumour", "gone", "roof", "roof", "known", "dear", "surname", "grudge", "grudge", "grudge", "gone", "wild", "promisekept", "wild", "oakfall", "oak", "item", "oldtown", "oldtown", "leader", "moodfail", Rt.arr("heart", "Lovely wedding, {x} and {y}.|I cried. It was the onions.|I had two onions.", "{x} and {y}, married. Who would have thought?|Everybody. We had a bet on it.|Who won?", "Did you get any of the cake at the wedding?|There was cake?|I had a corner of it.", "What did you give {x} and {y}?|I gave them a ladder.|I hope they like ladders. I did too."), Rt.arr("ballot", "So. {x} is in charge now.|We shall see.|We always do.", "Did you want {x} to win?|I wanted lunch. It was a long count.|It was my third favourite result.", "Well, {x} has got the big chair.|They have already moved the furniture.|Give it a year.", "Do you think {x} will do anything about my fence?|What did the last one say?|The same as the fence. Nothing."), Rt.arr("ballot", "So that is how we do things now.|It was the old way with more chairs.|I like a chair.", "I did not understand a word of that meeting.|I put my hand up when you did.|I was stretching.", "New way of running things, they say.|Who decides if it works?|We will find out by shouting."), Rt.arr("ballot", "Have you heard the new rule?|I am obeying it now, I think.|I will start tomorrow.", "I see we have a new rule.|I read it twice. It got no better.|It will be forgotten by harvest.", "Who comes up with these rules?|Somebody with a clean desk.|I liked the old rule. It was nothing."), Rt.arr("crown", "Well, that is {x} out.|I liked the hat, though.|The hat can stay.", "Nobody told {x} it was going that badly.|I did. I told everyone but them.|That is how it got to me.", "Did you see {x} carrying that chair home?|It was their own chair, in fairness.|It never fitted through the door anyway."), Rt.arr("boot", "{x} has lost that job, I hear.|About time.|You say that about lunch.", "They have let {x} go.|It was not about the work, you know.|It never is.", "Poor {x}. Out on their ear.|Who is going to do it now?|Not me. I have a back."), Rt.arr("anger", "Funny how {y} got that job.|Family is family.|I should have been born next door.", "{y} got the job, then. What a surprise.|I hear the interview was a pudding.|I can make a pudding.", "There was a job going. Then {y} had it.|They can hold the tool. Give them that.|By the wrong end."), Rt.arr("ear", "Fancy {x} plotting like that.|I was asked. I had a cold.|You have never had a cold.", "All those evenings, and it was a plot.|I did wonder about the lanterns.|I just thought they liked turnips.", "I always thought {x} was harmless.|Did you see the notes? Terrible spelling.|We should all talk about something else."), Rt.arr("cup", "How is everyone at yours?|Better, thank you. Sitting up and complaining.|Complaining is a good sign.", "I have been boiling everything. Even the spoons.|Has it helped?|The spoons are very well.", "Stand over there, if you do not mind.|I am standing over here.|Lovely. Look after yourself.", "We are eating onions. It keeps people away.|It does smell safe.|Would you like one?"), Rt.arr("sword", "All that over a border.|Nobody asked the sheep.|The sheep would have moved.", "I would have let them have the hill.|It is not even a good hill.|It is mostly up.", "Let us not do that again.|I have hung the helmet up. There is a plant in it.|We should send them a cheese."), Rt.arr("sword", "So we are not speaking to the {d}.|Did anybody say why?|I will ask next year.", "No more carts from the {d}, then.|I had an order in.|It is hard to be cross with people that far away."), Rt.arr("cart", "The carts are running again.|Good. I am down to one spoon.|I will lend you one until they get here.", "We are talking to the {d} again, I see.|I never found out why we stopped.|Best not to ask."), Rt.arr("heart", "So we are friends with the {d}. In writing.|What does it say in the writing?|Mostly it says bells.", "They swapped bells, did you see?|Was it a good bell?|Second best. So was ours.", "I shook hands with four of the {d}.|Did you count your fingers after?|It was very friendly. Damp, but friendly."), Rt.arr("broken", "We are not such good friends with the {d} now.|Was it the ladder?|It is usually a ladder.", "It has gone a bit quiet with the {d}.|What did we say?|It was how we said it."), Rt.arr("broken", "So they have gone and started their own clan.|They always talked about it.|It is quieter. I do not hate it.", "They walked out with all their pots.|Were they all their pots?|One of them was mine."), Rt.arr("ballot", "So we are the {c} now.|Do we need a new flag?|There was talk of a flag. It was mostly talk.", "I keep saying the old clan name.|I have sewn the new one in my coat.|I can only read it with the coat off.", "We left. We are still in the same place, but we left.|Does the goat know?|The goat was told."), Rt.arr("ballot", "So we are staying put.|I voted to go. I had packed.|Unpack slowly. You never know.", "After all that shouting, we stayed.|I liked the shouting.|We will do it all again in a few years."), Rt.arr("cart", "Have you been on the new road?|I walked to the end of it and came back.|That is what it is for.", "You can get to {u} without changing your socks now.|Why would I go to {u}?|To change your socks.", "The road to {u} is in, then.|It goes both ways. That is what worries me.|They have been told to use the other half."), Rt.arr("coin", "Have you been to the new market?|I only went to look. I bought two.|Two what?", "We have a market now. I bought a duck.|What do you want with a duck?|It was looking at me.", "I went in for bread and came out with a rug.|Everybody has to have a rug.|I had bread in mind, though."), Rt.arr("candle", "It is a very big temple.|I carried some of those stones, you know.|Which ones?", "Have you been in the temple yet?|It echoes. I said sorry to myself.|That is good manners.", "You can see the temple from my bed.|Can it see you?|I feel I should tidy up."), Rt.arr("star", "I still cannot believe we built that.|I held a rope. For a while.|We could not have done it without that while.", "People are walking for days to see it.|I can see it for nothing.|We should charge you.", "What is it for, exactly?|It is for looking at.|Well, it works."), Rt.arr("house", "Have you seen what they have put up?|I walked round it twice.|Was it different the second time?", "I am not sure what that is pointing at.|It is art, I think.|I will ask it to point somewhere else."), Rt.arr("house", "The place looks a bit tired.|It has character.|It needs less character and more nails.", "My roof is mostly other roofs now.|So is mine. I think some of it is yours.|I thought I knew that tile.", "Mind that wall. It has opinions.|It was like that when I got here.|I lean on it. It leans on me."), Rt.arr("star", "Did you see that star come down?|I made a wish. Then I made for the door.|What did you wish for?", "It fell right over there. I was in my nightshirt.|Everybody was. We looked very nice.|Let us hope it was the only one.", "They say there is iron in it.|I thought it was my fault.|Why would it be your fault?"), Rt.arr("star", "Something odd happened, did it not?|I saw nothing. I was under the table.|That is how you know it was odd.", "I had the feeling of being looked at. From above.|I waved. It seemed polite.|I have tidied the garden, just in case.", "I do not think that was the weather.|My aunt says it means luck.|Good or bad?"), Rt.arr("boot", "Have you met the new people?|Nice enough. Odd boots.|I expect they say that about ours.", "{x} has only just got here.|They asked me where the well was. We were at it.|What did you say?", "New faces about. I counted them.|They brought their own chairs. I respect that.|I took them a loaf."), Rt.arr("boot", "It is good to be on something that does not rock.|I still sway a bit.|Try lying down.", "So this is it, then. Land.|I thought there would be more of it.|There is some more over there."), Rt.arr("house", "So this is home now.|Give it time. And a roof.|A roof first.", "It is a nice valley. A bit empty.|That is what is nice about it.|It will be full of neighbours soon enough.", "I miss the old place. A little.|I miss the bread. Not the noise.|The well works, at any rate."), Rt.arr("pick", "Have you tried the new tools?|I cut a loaf with mine. And the table.|We did need a new table.", "They have worked out a better sort of pick.|What was wrong with the old one?|It was the old one. That was all.", "{x} let me hold one of the new tools.|Did you give it back?|Eventually."), Rt.arr("pick", "Nobody knows how to make the good tools now.|I watched once. I was looking at the hammer.|Somebody will work it out again.", "We used to be able to do this.|I know it starts with a fire.|That is how most things end, too.", "Did {x} not write any of it down?|There is a drawing. It might be a duck.|Have we tried asking the duck?"), Rt.arr("star", "{x} has invented something.|Does it have a point?|Two, if you hold it right.", "Have you seen what {x} came up with?|I thought of that years ago. I had a cold.|You should have said.", "I do not know how we managed before.|We managed. We were just slower and damper.|I was quite good at damp."), Rt.arr("star", "Have you seen the thing {x} made?|What is it?|Nobody likes to ask.", "{x} has come out of that workshop at last.|Did they eat in there?|They say not. They looked thin and pleased.", "I looked at it for an hour.|I am told it is perfect. It would not hold soup.|I do not think it wants to."), Rt.arr("question", "Is {x} all right?|It is a mood. It passes, or there is a chair at the end.|I hope it is a chair.", "{x} asked me for the longest feather in town.|Did you have one?|I gave them the second longest.", "{x} has not come out of that shed.|I left some soup by the door.|The bowl came back full of nails."), Rt.arr("broken", "{x} is sitting with their back to everybody.|Take them a bun. Do not talk.|What if the bun squeaks?", "Best not mention feathers to {x}.|Did they never find it?|Nobody could. We did look."), Rt.arr("anger", "What happened to {x} and those eyebrows?|It takes years off them.|They will grow back. They usually do.", "{x} met something green.|They say it hissed first.|I would have hissed back.", "I heard a hiss last night.|That was the kettle.|We have not got a kettle.")), "wild", Rt.arr("wolf", "Did you hear about {x}?|Again?|Every year it is something.", "Odd things happen to {x}.|I was there. I was facing the other way.|You always are.", "You could not make it up. {x} might have.|I heard it from the goat's owner.|It makes a change from beetroot.")), "gems", Rt.arr("star", "Diamonds! Down our hole!|Can you eat them?|You can, but only once.", "Somebody came up with a handful of diamonds.|I have been down that hole. I found a boot.|Was it my boot?")), "belief", Rt.arr("candle", "What do you make of {f}?|I was with them as far as the soup.|I might go along. To be polite.", "{x} says it all makes sense now.|What does?|They did not get to that part.", "I have been told that {q}.|Who told you?|{x} did. Loudly, for an hour.")), "schism", Rt.arr("broken", "So now there are two kinds of candle.|Which kind are you?|The kind that is lit.", "All that fuss about one rule.|It was quite a big rule, if you believe in it.|I just want to sit down in peace.", "My cousin is with the other lot now.|Do you still speak?|At weddings. We nod.")), "lesson", Rt.arr("question", "They say it happened because of what {x} was doing.|That cannot be right.|It cannot hurt to try it.", "Everybody is copying {x} now.|I tried it. Nothing.|You were not doing it properly.")), "town", Rt.arr("book", "We have a new law. It is on a rock.|Is it a big rock?|Big rock. Medium law.", "Have you read the rock?|I got as far as the second word.|I will wait until somebody sums it up.")), "unanswered", Rt.arr("question", "Still nothing from up there, then.|Perhaps they are out.|I left the door open, at least.", "We waited. We looked up. I have a stiff neck.|You have to ask in the right voice.|We will have to do it ourselves.")), "luck", Rt.arr("star", "It turned out all right by itself.|Do not question it.|I said thank you anyway. Upwards.", "{x} says it was the praying that did it.|{x} says that about breakfast.|I never question breakfast.")), "unknown", Rt.arr("coin", "Nobody comes here for the good stuff now.|We still have the sign.|It is a very good sign.", "We used to be known for something.|I never saw what they saw in it.|We could be known for the sign.")), "need", Rt.arr("cart", "We could not do without {u} these days.|What if the cart does not come?|Then we will all have to be very brave.", "Remember when we made our own?|I do. That is why we stopped.|It was mostly smoke.")), "surname", Rt.arr("book", "They have taken a second name, that family.|One was plenty for my mother.|There was only one of your mother.", "I hear you need two names now.|What is wrong with \"you there\"?|There were three of you there. It got confusing.")), "peace", Rt.arr("heart", "So that is the end of that quarrel.|I had forgotten what it was about.|So had they. That is what helped.", "They shook hands in the end.|After all those years. Over that.|I shall miss it, in a way.")), "generation", Rt.arr("bread", "The young ones keep hiding bread.|I still do it. Look in my hat.|That is quite old bread.", "You can tell who grew up in the bad years.|They finish everything. Even yours.|I eat faster near them.")), "vanished", Rt.arr("question", "Any word of {x}?|Not yet. It is a big hill.|Somebody should go and look.", "I still leave a light on for {x}.|They took their good hat. They mean to be back.|I will put the kettle on, just in case.")), "returned", Rt.arr("boot", "{x} walked back in as if it was Tuesday.|It was Tuesday.|A different Tuesday.", "Did you see {x}? With a beard?|Where had they been?|They will not say. There was soup involved.", "{x} is back, and we had given away their chair.|They can have mine. It wobbles.|So do they, a bit.")), "promisekept", Rt.arr("star", "{x} did it in the end, then.|It took long enough.|What will they talk about now?", "They always said they would, and {x} went and did it.|I got something in my eye. It was a fly.|I had the same fly.")), "golem", Rt.arr("pick", "What does the golem do?|Stands. Very well.|You feel safer. Until it turns round.", "The golem gave me a flower.|It gave me one too. I thought I was special.|I have put mine in water.", "It just stands there. I like that.|Did you say good morning?|It nodded. Or it settled.")), "oak", Rt.arr("tree", "They have planted an oak.|It is a stick.|It is a stick with ideas.", "It will be a fine tree, one day.|We will not be here to see it.|Somebody will. That is the point of a tree.")), "oakfall", Rt.arr("tree", "Shame about the old oak.|It will make a good bench.|I shall sit on it and be sorry.", "That tree was older than the well.|I fell out of it once. We were both younger.|It was a good tree.")), "dug", Rt.arr("pick", "They dug up something old, I hear.|Who does it belong to?|Whoever is holding it, I suppose.", "{x} found it in a field. Just lying there, underneath.|I have been digging that field for years.|You were digging the wrong bit.")), "tale", Rt.arr("book", "I heard their side of the story.|Were we in it?|We were. We were shorter.", "They tell it differently over there.|I like ours better. We win.|There are a lot more goats in theirs.")), "reconcile", Rt.arr("book", "They have made one book out of both stories.|Whose goats are in it?|Everybody's. It is mainly goats.", "So we agree about what happened now.|That must have been a long meeting.|They ran out of ink before they ran out of cross.")), "scandal", Rt.arr("ear", "You heard what they are saying about {x}?|I had. It was better yesterday.|It cannot all be true. There was a barrel.", "I do not repeat things. But about {x}...|Go on. I do not listen to things.|I feel bad now. Do you?")), "abandon", Rt.arr("skull", "Nobody lives in {u} now.|Did they leave the well?|You cannot take a well with you.", "They left {u}, just like that.|I had an aunt there.|She has your spare room now, does she not?")), "start", Rt.arr("heart", "Just us, then.|So it seems.|We should have brought a kettle.", "It is a good shore. Nobody else wanted it.|There is nobody else.|That is what I like about it.", "What did we decide to call it?|{t}.|That will do for now.", "Which bit is yours?|The bit I am standing on.|I will have this bit, then.")), "wall", Rt.arr("house", "What do you think of the wall?|Is it to keep them out or us in?|Yes.", "We have a wall now. I walked round it.|It took me all morning. I missed the gate.|It is a very good gate. It opens.", "I liked being able to see the sheep.|The sheep are fine. I went and told them.|What did they say?"));
		return Rt.GO;
	}
	static Object xmain130_488(S3 e) {
		final Rt rt = e.rt;
		e.PAIRS_131 = Rt.ob(H2875, Rt.arr(Rt.arr(Rt.arr(Rt.box(0), "I said it was my bucket.", "anger"), Rt.arr(Rt.box(1), "It has my name on it.", "anger"), Rt.arr(Rt.box(0), "You wrote it on this morning.", "anger"), Rt.arr(Rt.box(1), "I was tidying up the facts.", "anger")), Rt.arr(Rt.arr(Rt.box(0), "You always do this.", "anger"), Rt.arr(Rt.box(1), "I have never done this before in my life.", "anger"), Rt.arr(Rt.box(0), "You did it on Tuesday!", "anger"), Rt.arr(Rt.box(1), "That was a different this.", "question")), Rt.arr(Rt.arr(Rt.box(1), "Nice hat.", "anger"), Rt.arr(Rt.box(0), "What is that supposed to mean?", "anger"), Rt.arr(Rt.box(1), "It means nice hat.", "question"), Rt.arr(Rt.box(0), "I know what you mean by hat.", "anger")), Rt.arr(Rt.arr(Rt.box(0), "I am not angry.", "anger"), Rt.arr(Rt.box(1), "You are holding a chair.", "question"), Rt.arr(Rt.box(0), "I am holding it calmly.", "anger"), Rt.arr(Rt.box(1), "It is my chair.", "anger")), Rt.arr(Rt.arr(Rt.box(0), "I walked here to say I am not speaking to you.", "anger"), Rt.arr(Rt.box(1), "Good.", "anger"), Rt.arr(Rt.box(0), "Good!", "anger"), Rt.arr(Rt.box(1), "Is there more, or was that it?", "question")), Rt.arr(Rt.arr(Rt.box(1), "Your goat ate my gate.", "anger"), Rt.arr(Rt.box(0), "It was a tasty gate.", "anger"), Rt.arr(Rt.box(1), "It was a wedding present.", "broken"), Rt.arr(Rt.box(0), "I will have a word with the goat.", "question"))), Rt.arr(Rt.arr(Rt.arr(Rt.box(0), "I was just passing.", "heart"), Rt.arr(Rt.box(1), "You live at the other end of town.", "question"), Rt.arr(Rt.box(0), "I was passing slowly.", "heart"), Rt.arr(Rt.box(1), "You can pass again tomorrow, if you like.", "heart")), Rt.arr(Rt.arr(Rt.box(0), "I brought you a beetroot.", "flower"), Rt.arr(Rt.box(1), "You do know how to talk to people.", "heart"), Rt.arr(Rt.box(0), "It was that or a rock.", "question"), Rt.arr(Rt.box(1), "I like the beetroot.", "heart")), Rt.arr(Rt.arr(Rt.box(1), "You have flour on your nose.", "heart"), Rt.arr(Rt.box(0), "It is there on purpose.", "question"), Rt.arr(Rt.box(1), "Do you bake?", "bread"), Rt.arr(Rt.box(0), "No.", "heart")), Rt.arr(Rt.arr(Rt.box(0), "I made up a song about you.", "music"), Rt.arr(Rt.box(1), "Is it long?", "question"), Rt.arr(Rt.box(0), "It has one verse. And a goat.", "music"), Rt.arr(Rt.box(1), "Go on, then. Quietly.", "heart")), Rt.arr(Rt.arr(Rt.box(0), "Nice evening.", "heart"), Rt.arr(Rt.box(1), "It is raining.", "storm"), Rt.arr(Rt.box(0), "I had not noticed.", "heart"), Rt.arr(Rt.box(1), "No. Nor had I, really.", "heart")), Rt.arr(Rt.arr(Rt.box(1), "Do you want children?", "baby"), Rt.arr(Rt.box(0), "Now?", "question"), Rt.arr(Rt.box(1), "In general.", "heart"), Rt.arr(Rt.box(0), "I have not even finished my soup.", "cup"))), Rt.arr(Rt.arr(Rt.arr(Rt.box(0), "Did you shut the door?", "house"), Rt.arr(Rt.box(1), "I thought you did.", "question"), Rt.arr(Rt.box(0), "The goat will be in the kitchen.", "house"), Rt.arr(Rt.box(1), "Let us give the goat a minute.", "heart")), Rt.arr(Rt.arr(Rt.box(1), "We should do this more often.", "heart"), Rt.arr(Rt.box(0), "Walk?", "boot"), Rt.arr(Rt.box(1), "Leave the house.", "heart"), Rt.arr(Rt.box(0), "It was very nice of the house to let us.", "house")), Rt.arr(Rt.arr(Rt.box(0), "You are humming again.", "music"), Rt.arr(Rt.box(1), "I am not.", "question"), Rt.arr(Rt.box(0), "It was nice.", "heart"), Rt.arr(Rt.box(1), "Then I was.", "heart")), Rt.arr(Rt.arr(Rt.box(0), "What are you thinking about?", "question"), Rt.arr(Rt.box(1), "Turnips.", "bread"), Rt.arr(Rt.box(0), "Not me?", "heart"), Rt.arr(Rt.box(1), "You were holding one.", "heart")), Rt.arr(Rt.arr(Rt.box(1), "My feet hurt.", "boot"), Rt.arr(Rt.box(0), "We have only come round the corner.", "question"), Rt.arr(Rt.box(1), "It is a long corner.", "boot"), Rt.arr(Rt.box(0), "Lean on me, then.", "heart"))), Rt.arr(Rt.arr(Rt.arr(Rt.box(0), "I am a horse.", "boot"), Rt.arr(Rt.box(1), "You were a horse yesterday.", "question"), Rt.arr(Rt.box(0), "I am the same horse.", "boot")), Rt.arr(Rt.arr(Rt.box(1), "What is that?", "question"), Rt.arr(Rt.box(0), "It is soup.", "cup"), Rt.arr(Rt.box(1), "It is mud.", "question"), Rt.arr(Rt.box(0), "It is soup for worms.", "cup")), Rt.arr(Rt.arr(Rt.box(0), "I am hiding.", "star"), Rt.arr(Rt.box(1), "I can see you.", "question"), Rt.arr(Rt.box(0), "You can see me hiding.", "star")), Rt.arr(Rt.arr(Rt.box(0), "You have to be the queen.", "crown"), Rt.arr(Rt.box(1), "What does the queen do?", "question"), Rt.arr(Rt.box(0), "Carries the bucket.", "crown")), Rt.arr(Rt.arr(Rt.box(0), "You are the wolf!", "wolf"), Rt.arr(Rt.box(1), "I was the wolf yesterday!", "wolf"), Rt.arr(Rt.box(0), "It is a different wolf.", "wolf")), Rt.arr(Rt.arr(Rt.box(0), "You have to stay in the bucket.", "question"), Rt.arr(Rt.box(1), "For how long?", "question"), Rt.arr(Rt.box(0), "Nobody knows. That is the game.", "star")), Rt.arr(Rt.arr(Rt.box(0), "I found a worm.", "star"), Rt.arr(Rt.box(1), "Is it a good one?", "question"), Rt.arr(Rt.box(0), "It is the best one.", "star")), Rt.arr(Rt.arr(Rt.box(1), "That is not in the rules!", "anger"), Rt.arr(Rt.box(0), "There are no rules!", "ball"), Rt.arr(Rt.box(1), "There is one!", "anger")), Rt.arr(Rt.arr(Rt.box(0), "I can count to nine.", "book"), Rt.arr(Rt.box(1), "So can I.", "book"), Rt.arr(Rt.box(0), "I can do it louder.", "music")), Rt.arr(Rt.arr(Rt.box(0), "When I grow up I will be a goat.", "star"), Rt.arr(Rt.box(1), "You cannot be a goat.", "question"), Rt.arr(Rt.box(0), "That is what they told the goat.", "star")), Rt.arr(Rt.arr(Rt.box(1), "Race you to the well!", "boot"), Rt.arr(Rt.box(0), "You have already started!", "anger"), Rt.arr(Rt.box(1), "That is how I win!", "star"))));
		return Rt.GO;
	}
	static Object xmain134_508(S3 e) {
		final Rt rt = e.rt;
		e.CROWD_135 = Rt.ob(H2876, Rt.arr("book", Rt.arr("Two and two. Anybody? Not you.", "Sit down. On the chair. Beside it is not on it.", "This is the letter B. It is having a rest.", "Who drew this goat? It is quite good.", "Seven, eight, nine. We will stop there.", "Put the frog outside. Gently."), Rt.arr("Is it lunch?", "Five!", "The frog did it.", "I know this one. I have forgotten it.", "Please may I go home?", "What comes after nine?")), Rt.arr("candle", Rt.arr("We are thankful for the bread, and for most of the weather.", "Let us be quiet for a moment. Properly quiet.", "Remember to {q}. Some of you have not been.", "We ask for a good year. A fair one would do.", "Somebody has left a boot here. It has been a week."), Rt.arr("So say we all.", "Quite right.", "Is it nearly over?", "It is my boot.", "Amen, or whatever we say.")), Rt.arr("coin", Rt.arr("Fresh eggs! Fairly fresh!"), Rt.arr("How much?")), Rt.arr("flower", Rt.arr("{x} did not like a fuss, so this will be short.", "We all remember {x}. Some of us are still owed money.", "{x} once told me I talked too much. I shall stop there.", "There is soup afterwards. {x} would have insisted."), Rt.arr("They were good company.", "I shall miss the complaining.", "They mended my gate, you know.", "It was a good long go.")), Rt.arr("cup", Rt.arr("I will keep this short. I have four pages.", "Raise your cups. If you have not got a cup, raise a hand.", "Eat something! It took two days to make.", "Well, here we all are. That is the main thing."), Rt.arr("Hear, hear!", "Is there more cake?", "Speech! A shorter one!", "I like this bit.", "Mind my foot.")), Rt.arr("ballot", Rt.arr("One each. I saw that.", "Put it in the box. Not the soup.", "We will count them twice. Then I will have a sit down.", "If you have drawn a duck, please come and see me."), Rt.arr("I have changed my mind.", "Which one is the tall one?", "Is this the queue?", "It was not a duck.")), Rt.arr("ballot", Rt.arr("One at a time, please.", "I will come to the fence in a minute.", "Let us be sensible about this. Sit down, all of you.", "Does anybody object? Quietly?", "I have written it down, so it is true."), Rt.arr("What about my fence?", "I cannot see from here.", "Speak up!", "I object. I will think of a reason.", "Hear, hear.")));
		e.CROWDEV_136 = Rt.ob(H2877, Rt.arr("bread", Rt.arr("We have counted it. Nobody is going to like this.", "One bowl each. Small bowls count as bowls."), Rt.arr("How small?")), Rt.arr("storm", Rt.arr("If anybody up there is listening: rain. Please.", "We are sorry about whatever it was."), Rt.arr("I said sorry twice.")), Rt.arr("cup", Rt.arr("Look after each other. From a distance."), Rt.arr("We will be all right.")), Rt.arr("heart", Rt.arr("I have known {x} for years, and I came anyway.", "To {x} and {y}. May the roof hold."), Rt.arr("Kiss the bride! Or the groom! Somebody!", "I gave them a ladder.")), Rt.arr("star", Rt.arr("It came down over there. We do not know why.", "I think it was meant for us. It nearly hit us."), Rt.arr("Will it hatch?", "Can we keep it?")), Rt.arr("candle", Rt.arr("Listen: {q}. I am quite sure of it.", "It came to me while I was doing the washing up."), Rt.arr("That does make sense.", "Could you say it again, slower?")), Rt.arr("ear", Rt.arr("I have here a notebook. It is mostly turnips."), Rt.arr("I knew it!", "Who brought snacks?")), Rt.arr("ballot", Rt.arr("Votes for {x} on the left. The other left."), Rt.arr("I am voting for {x}. Do not tell {x}.")), Rt.arr("sword", Rt.arr("It is over. Put the forks down."), Rt.arr("Who had the hill in the end?")), Rt.arr("pick", Rt.arr("It cuts anything. Stand back. Further."), Rt.arr("Can I hold it?", "Mind the table!")), Rt.arr("star", Rt.arr("It took years, and nobody has asked what it is for."), Rt.arr("What is it for?", "It is very tall.")));
		e.SOLO_137 = Rt.ob(H2878, Rt.arr("Come on, then. Grow.", "My back.", "I will just do this row.", "You are not a beetroot. What are you?", "Beetroot. Always beetroot.", "Hello, worm.", "Forty-one, forty-two... oh, bother.", "Get off! Shoo! That is ours!"), Rt.arr("Sorry, tree.", "Timber! Hello? Anyone? Timber.", "One more, then lunch.", "It fell the other way. Good job I did too.", "Nice bit of oak, this."), Rt.arr("Rock. Rock. Rock.", "What was that?", "Down is this way, I think."), Rt.arr("Nearly flat.", "Ow.", "That will do nicely.", "Hot. Still hot. Yes, hot.", "Who bent this?"), Rt.arr("Who left this here?", "Straight enough.", "Pass me that. Oh. I am on my own."), Rt.arr("This will taste terrible. That is how you know."), Rt.arr("Last one! I have six more last ones!", "Fine kettles! One careful owner!"), Rt.arr("Is this thing lit?", "Anybody up there?"), Rt.arr("Who goes there? Oh. Evening, cat.", "All is well. More or less.", "Halt! No, sorry. As you were."), Rt.arr("I can see you, you know.", "It was this big.", "Any minute now."), Rt.arr("Round and round.", "I have flour in my ears.", "Slow down, wind."), Rt.arr("Nineteen, twenty... who is talking?", "There were two of these."), Rt.arr("Who ordered the soup? Everybody. Good.", "Wipe your feet!"), Rt.arr("Nearly a spoon.", "That was my good thread.", "It is a very small coat.", "It is meant to look like that."), Rt.arr("It was lighter going up the hill.", "Hello, down there!", "Who has been washing boots in this?", "I came with two buckets."), Rt.arr("Is this one the good one or the bad one?", "I will let somebody else try it first.", "Ouch. Nettle.", "There was a path here a minute ago."), Rt.arr("I will look into it.", "Yes. The fence. I know.", "One thing at a time. Not that thing."), Rt.arr("Lovely.", "I could get used to this.", "I am not asleep.", "I thought there would be more to a day off.", "Is that a cow or a rock?", "What a lot of sky."), Rt.arr("I am a wolf! Grr!", "Nobody can see me in here.", "The floor is soup!", "Come back, chicken!", "I am not lost. The house is."), Rt.arr("Who moved my spoon?", "Something is burning. It is supper.", "I came in here for something.", "That shelf was straight yesterday.", "Whose boots are these?", "No, I did not hear a noise."));
		e.PLEA_138 = Rt.ob(H2879, Rt.arr("One good harvest. That is all.", "Hello. It is about the wheat."), Rt.arr("Some new faces would be nice.", "Send somebody. Anybody. They can be short."), Rt.arr("A sign, please. Not too close.", "If you are there, make a noise."), Rt.arr("Just a small star. Iron, if possible.", "Drop anything you like. I will look after it."), Rt.arr("Show me where to go, and I will pack.", "An empty valley. That is all I ask."));
		e.GOALV_139 = Rt.ob(H2880, "build the biggest house around", "see the ocean", "have a big family", "start my own town", "make something that outlives me", "be liked by everybody", "see what is out there");
		e.GOODN_140 = Rt.ob(H2881, "timber", "stone", "iron", "diamond", "grain");
		e.AFTER_144 = Rt.arr("Well.", "Anyway.", "Fair enough.", "I only mentioned it.", "You asked.", "Noted.", "Right you are.", "I will leave you to it.");
		return Rt.GO;
	}
	static Object xmain168_557(S3 e) {
		final Rt rt = e.rt;
		e.FLAV_169 = Rt.arr(Rt.arr(new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2746_557((S3) f, a))), Rt.arr("That is nice.", "I am sure they mean well.", "Have you eaten?")), Rt.arr(new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2750_557((S3) f, a))), Rt.arr("If you say so.", "I did not ask.", "Is there much more of this?")), Rt.arr(new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2754_557((S3) f, a))), Rt.arr("How does that work, though?", "What happens if you turn it upside down?")), Rt.arr(new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2758_557((S3) f, a))), Rt.arr("It was better before.", "I do not hold with it.")), Rt.arr(new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2762_557((S3) f, a))), Rt.arr("Somebody up there is having a laugh.", "It was meant. Everything is meant.")), Rt.arr(new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2766_557((S3) f, a))), Rt.arr("Leave it to me.", "I would have said it to their face.")), Rt.arr(new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2770_557((S3) f, a))), Rt.arr("I would rather not get involved.", "Is it safe to say that out loud?")));
		e.scripts_170 = Rt.ob();
		e.nscripts_171 = 0;
		e.ROUND_172 = 26;
		e.mark_174 = rt.make("Int32Array", Rt.box(e.N_39));
		e.waiting_175 = false;
		Object count_177 = new Fn(e, "count", 0, (f, n, a, b, c, r) -> count2784_633((S3) f));
		e.Life_178 = Rt.ob(H2882, e.ICONS_125, Rt.arr("stand", "walk", "run", "sit", "sleep", "work", "dig", "chop", "hammer", "hoe", "sow", "carry", "pray", "talk", "listen", "wave", "argue", "read", "play", "dance", "fish"), Rt.arr("pick", "axe", "hoe", "hammer", "bread", "basket", "book", "flower", "lantern", "broom", "rod", "shield", "bucket", "plank", "stone", "soup"), (Object) null, (Object) null, (Object) null, Rt.ob(H2883, Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0)), new Fn(e, "attach", 2, (f, n, a, b, c, r) -> attach2804_636((S3) f, a, b)), new Fn(e, "reset", 0, (f, n, a, b, c, r) -> reset2816_637((S3) f)), e.people_161, e.oneOf_165, e.dots_166, e.smooth_167, e.settle_163, new Fn(e, "ready", 0, (f, n, a, b, c, r) -> Rt.box(ready2819_637((S3) f))), e.weather_4, e.hour_60, count_177, Rt.ob(H2884, e.TALK_127, e.NEWS_129, e.PAIRS_131, e.CROWD_135, e.CROWDEV_136, e.SOLO_137), new Fn(e, "walkable", 2, (f, n, a, b, c, r) -> Rt.box(walkable2822_638((S3) f, a, b))), new Fn(e, "ground", 2, (f, n, a, b, c, r) -> ground2827_638((S3) f, a, b)), new Fn(e, "route", 4, (f, n, a, b, c, r) -> route2832_639((S3) f, a, b, c, Rt.arg(r, 3))), Rt.ob(H2885, new Fn(e, "tiles", 0, (f, n, a, b, c, r) -> tiles2853_640((S3) f)), new Fn(e, "towns", 0, (f, n, a, b, c, r) -> towns2856_640((S3) f)), new Fn(e, "routes", 0, (f, n, a, b, c, r) -> routes2859_640((S3) f)), e.costAt_76, e.highAt_77));
		if (!Rt.is(rt.typeofGlob("module"), "undefined")) {
			Rt.drop(rt.set(rt.glob("module"), "exports", e.Life_178));
		} else {
			Rt.drop(rt.set(rt.glob("window"), "Life", e.Life_178));
		}
		return Rt.GO;
	}
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			s3.weather_4 = new Fn(s3, "weather", 1, (f, n, a, b, c, r) -> weather179_37((S3) f, a));
			s3.people_161 = new Fn(s3, "people", 1, (f, n, a, b, c, r) -> people2581_601((S3) f, a));
			s3.settle_163 = new Fn(s3, "settle", 1, (f, n, a, b, c, r) -> settle2628_607((S3) f, a));
			s3.oneOf_165 = new Fn(s3, "oneOf", 2, (f, n, a, b, c, r) -> oneOf2679_618((S3) f, a, b));
			s3.dots_166 = new Fn(s3, "dots", 1, (f, n, a, b, c, r) -> dots2705_623((S3) f, a));
			s3.smooth_167 = new Fn(s3, "smooth", 3, (f, n, a, b, c, r) -> smooth2721_626((S3) f, a, b, c));
			xmain36_16(s3);
			xmain97_219(s3);
			xmain116_243(s3);
			xmain126_365(s3);
			xmain128_425(s3);
			xmain130_488(s3);
			xmain134_508(s3);
			xmain168_557(s3);
		}
		return Rt.U;
	}
	static Object weather179_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t2887 = Rt.U;
		Object tm_182 = p0;
		double h_183 = hours1190_32(e, tm_182);
		double D_184 = Math.floor(((h_183 - 3.0) / 24.0));
		double hh_185 = (h_183 - (D_184 * 24.0));
		double q_186 = r011126_21(e, Rt.box(((D_184 * 4.0) + Math.floor(((hh_185 - 3.0) / 6.0)))), Rt.box(92), seed1202_35(e));
		double n_187 = (0.35 + (r011126_21(e, Rt.box(((D_184 * 4.0) + Math.floor(((hh_185 - 3.0) / 6.0)))), Rt.box(93), seed1202_35(e)) * 0.65));
		double s_188 = (Rt.truthy(e.S_44) ? season1166_26(e) : 1.0);
		if ((Rt.truthy(tm_182) && (rt.get(tm_182, "wet") != Rt.U))) {
			return Rt.ob(H2886, (Rt.truthy((t2887 = rt.get(tm_182, "wet"))) ? t2887 : "clear"), Rt.box(n_187));
		}
		if (wetAt1205_36(e, D_184, hh_185)) {
			return ((Rt.truthy(e.S_44) && Rt.truthy(rt.get(e.S_44, "dry"))) ? Rt.ob(H2886, "cloud", Rt.box(n_187)) : Rt.ob(H2886, ((s_188 == 3) ? "snow" : "rain"), Rt.box(n_187)));
		}
		return Rt.ob(H2886, ((q_186 < 0.14) ? "wind" : (((q_186 < 0.24) && (hh_185 < 10.0)) ? "fog" : ((q_186 < 0.45) ? "cloud" : "clear"))), Rt.box(n_187));
	}
	static Object source189_49(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object i_192 = p0;
		if ((Rt.truthy(e.City_43) && Rt.truthy(rt.get(e.City_43, "tile")))) {
			{
				Object t_194 = rt.callM(e.City_43, "tile", i_192);
				if ((Rt.truthy(t_194) && Rt.truthy(rt.get(t_194, "ground")))) {
					return t_194;
				}
			}
		}
		return standin289_81(e, i_192);
	}
	static Object sigOf195_50(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t2891 = Rt.U; Object t2892 = Rt.U;
		Object i_198 = p0;
		try {
			{
				if ((Rt.truthy(e.City_43) && Rt.truthy(rt.get(e.City_43, "sig")))) {
					return rt.callM(e.City_43, "sig", i_198);
				}
			}
		} catch (RuntimeException | StackOverflowError x201) {
			Object e_202 = Rt.U;
			Rt.drop((e_202 = rt.caught(x201)));
			{
			}
		}
		Object b_199 = rt.at(rt.get(e.S_44, "bl"), i_198);
		return (Rt.truthy(b_199) ? Rt.add(Rt.add(rt.get(b_199, "k"), rt.get(b_199, "id")), (Rt.truthy((t2891 = rt.get(b_199, "ruin"))) ? t2891 : "")) : Rt.cat("", (Rt.truthy((t2892 = rt.at(rt.get(e.S_44, "rd"), i_198))) ? t2892 : Rt.box(0))));
	}
	static Object read204208_53(S206 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t2893 = Rt.U;
		e.t_209 = source189_49(u3, e.i_207);
		double x0_210 = ((Rt.n(e.i_207) % (double) (u3.W_37)) * 16.0);
		double z0_211 = ((double) ((Rt.i32((Rt.n(e.i_207) / (double) (u3.W_37))) | 0)) * 16.0);
		e.h_212 = rt.make("Float32Array", Rt.box(256));
		e.c_213 = rt.make("Uint8Array", Rt.box(256));
		e.rf_214 = rt.make("Uint8Array", Rt.box(256));
		e.g_215 = rt.get(e.t_209, "ground");
		e.fx_216 = Rt.arr();
		e.crop_217 = rt.make("Uint8Array", Rt.box(256));
		Rt.drop(rt.m_fill(u3.dyAt_74, Rt.box(0)));
		e.deck_218 = rt.m_fill(rt.make("Int16Array", Rt.box(256)), Rt.box((-1)));
		for (It i226 = rt.iter(rt.get(e.t_209, "blocks")); i226.next(); ) {
			Object b_227 = i226.v;
			{
				double k_229 = ((Rt.n(rt.get(b_227, "x")) - x0_210) + ((Rt.n(rt.get(b_227, "z")) - z0_211) * 16.0));
				if (((((k_229 < 0.0) || (k_229 > 255.0)) || (Rt.n(rt.get(b_227, "x")) < x0_210)) || (Rt.n(rt.get(b_227, "x")) > (x0_210 + (double) (15))))) {
					continue;
				}
				double d_230 = (Rt.n(rt.get(b_227, "y")) - rt.nat(e.g_215, k_229));
				Object s_231 = (Rt.truthy((t2893 = rt.get(b_227, "s"))) ? t2893 : "");
				Object m_232 = rt.get(b_227, "t");
				int v_233 = 1;
				if ((d_230 < 0.0)) {
					continue;
				}
				if ((d_230 > 15.0)) {
					{
						Rt.drop(rt.nput(e.rf_214, k_229, (double) (1)));
						continue;
					}
				}
				if ((Rt.is(m_232, "water") || Rt.is(m_232, "lava"))) {
					v_233 = 5;
				} else {
					if (Rt.is(s_231, "x")) {
						v_233 = (Rt.is(m_232, "flame") ? 3 : (((d_230 < 2.0) && Rt.truthy(rt.callM(rt.pattern(R2, "wheat|beet|carrot|potato|cabbage|crop|stubble|sapling", ""), "test", m_232))) ? 7 : 0));
					} else {
						if (Rt.is(s_231, "do")) {
							v_233 = 4;
						} else {
							if (Rt.truthy(rt.at(u3.PASS_66, s_231))) {
								v_233 = 0;
							} else {
								if (Rt.truthy(rt.at(u3.THIN_67, s_231))) {
									v_233 = 3;
								} else {
									if (Rt.is(s_231, "sl")) {
										v_233 = (Rt.truthy(rt.get(b_227, "r")) ? 1 : 2);
									} else {
										if (((Rt.is(s_231, "st") || Rt.is(s_231, "so")) || Rt.is(s_231, "si"))) {
											v_233 = 6;
										} else {
											if (Rt.is(s_231, "lo")) {
												v_233 = 7;
											} else {
												if (Rt.truthy(rt.callM(u3.FURN_64, "test", m_232))) {
													v_233 = 8;
												}
											}
										}
									}
								}
							}
						}
					}
				}
				if ((d_230 == 0)) {
					{
						if ((v_233 == 5)) {
							Rt.drop(rt.nput(u3.dyAt_74, (k_229 * 16.0), (double) (5)));
						} else {
							if ((v_233 == 7)) {
								Rt.drop(rt.nput(e.crop_217, k_229, (double) (1)));
							}
						}
						continue;
					}
				}
				if ((v_233 == 7)) {
					{
						Rt.drop(rt.nput(e.crop_217, k_229, (double) (1)));
						v_233 = 0;
					}
				}
				if (((v_233) != 0)) {
					Rt.drop(rt.nput(u3.dyAt_74, ((k_229 * 16.0) + d_230), (double) (v_233)));
				}
				if (((((d_230 < 5.0) && (rt.nlen(e.fx_216) < 160.0)) && Rt.truthy(rt.callM(rt.pattern(R3, "^(anvil|furnace|hearth|craft|workbench|smithing|chest|barrel|bed|bell|books|altar|hay|campfire|table|blackboard|loom|cauldron|pot|mapdesk|lectern)$|log$", ""), "test", m_232))) && !Rt.is(s_231, "x"))) {
					Rt.drop(rt.m_push(e.fx_216, Rt.arr(m_232, Rt.box(k_229), rt.get(b_227, "y"))));
				}
				if ((((d_230 > 2.0) && ((v_233) != 0)) && (v_233 != 4))) {
					Rt.drop(rt.nput(e.rf_214, k_229, (double) (1)));
				}
			}
		}
		e.wet_219 = rt.get(e.t_209, "water");
		e.top_220 = rt.get(e.t_209, "top");
		e.up_221 = rt.make("Float32Array", Rt.box(256));
		return Rt.GO;
	}
	static Object read204222_64(S206 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		{
			int k_238 = 0;
			for (; ((double) (k_238) < 256.0); Rt.drop((k_238++))) {
				{
					double o_240 = ((double) (k_238) * 16.0);
					if (((Rt.truthy(e.wet_219) && Rt.truthy(rt.at(e.wet_219, k_238))) || Rt.same(rt.at(u3.dyAt_74, o_240), 5))) {
						{
							int d_245 = 0;
							double lvl_246 = ((Rt.truthy(rt.get(e.t_209, "wl")) && Rt.truthy(rt.at(rt.get(e.t_209, "wl"), k_238))) ? (rt.nat(rt.get(e.t_209, "wl"), k_238) - rt.nat(e.g_215, k_238)) : (Rt.nOr(rt.get(e.t_209, "wy"), (double) (u3.SEA_40)) - rt.nat(e.g_215, k_238)));
							{
								int q_248 = 14;
								for (; ((double) (q_248) >= Math.max(1.0, lvl_246)); Rt.drop((q_248--))) {
									if ((((Rt.same(rt.at(u3.dyAt_74, (o_240 + (double) (q_248))), 1) || Rt.same(rt.at(u3.dyAt_74, (o_240 + (double) (q_248))), 2)) && !(Rt.truthy(rt.at(u3.dyAt_74, ((o_240 + (double) (q_248)) + (double) (1)))))) && (((double) (q_248) > 13.0) || !(Rt.truthy(rt.at(u3.dyAt_74, ((o_240 + (double) (q_248)) + (double) (2)))))))) {
										{
											d_245 = q_248;
											break;
										}
									}
								}
							}
							if (((((d_245) != 0) && !(Rt.truthy(rt.at(e.rf_214, k_238)))) || (((d_245) != 0) && ((double) (d_245) < 7.0)))) {
								{
									Rt.drop(rt.put(e.h_212, k_238, Rt.add(Rt.add(rt.at(e.g_215, k_238), Rt.box(d_245)), Rt.box((Rt.same(rt.at(u3.dyAt_74, (o_240 + (double) (d_245))), 2) ? 0.5 : 1.0)))));
									Rt.drop(rt.nput(e.c_213, k_238, (double) (2)));
									Rt.drop(rt.nput(e.deck_218, k_238, (double) (d_245)));
								}
							}
							continue;
						}
					}
					Object a_241 = rt.at(u3.dyAt_74, (o_240 + (double) (1)));
					Object b_242 = rt.at(u3.dyAt_74, (o_240 + (double) (2)));
					Object e_243 = rt.at(u3.dyAt_74, (o_240 + (double) (3)));
					if (((!(Rt.truthy(a_241)) || Rt.same(a_241, 4)) && (!(Rt.truthy(b_242)) || Rt.same(b_242, 4)))) {
						{
							Rt.drop(rt.put(e.h_212, k_238, Rt.add(rt.at(e.g_215, k_238), Rt.box(1))));
							Rt.drop(rt.nput(e.c_213, k_238, (double) ((Rt.truthy(rt.at(e.crop_217, k_238)) ? 9 : (Rt.truthy(rt.callM(u3.PATHS_65, "test", rt.at(e.top_220, k_238))) ? 2 : ((Rt.is(rt.at(e.top_220, k_238), "sand") || Rt.is(rt.at(e.top_220, k_238), "snow")) ? 4 : 3))))));
							if (Rt.truthy(rt.at(e.rf_214, k_238))) {
								Rt.drop(rt.nput(e.c_213, k_238, (double) (3)));
							}
						}
					} else {
						if (((((Rt.same(a_241, 1) || Rt.same(a_241, 2)) || Rt.same(a_241, 6)) && (!(Rt.truthy(b_242)) || Rt.same(b_242, 4))) && (!(Rt.truthy(e_243)) || Rt.same(e_243, 4)))) {
							Rt.drop(rt.put(e.up_221, k_238, a_241));
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object read204224_73(S206 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t2895 = Rt.U; Object t2896 = Rt.U;
		{
			int k_257 = 0;
			for (; ((double) (k_257) < 256.0); Rt.drop((k_257++))) {
				if (Rt.truthy(rt.at(e.up_221, k_257))) {
					{
						int x_259 = (k_257 & 15);
						int z_260 = (k_257 >> 4);
						boolean ok_261 = Rt.same(rt.at(u3.dyAt_74, (((double) (k_257) * 16.0) + (double) (2))), 4);
						if (!(ok_261)) {
							{
								int q_263 = 0;
								for (; (((double) (q_263) < 4.0) && !(ok_261)); Rt.drop((q_263++))) {
									{
										int a_265 = ((((q_263 & 1)) != 0) ? 1 : (-1));
										int b_266 = ((((q_263 & 2)) != 0) ? 1 : (-1));
										if (((((((double) (x_259) + (double) (a_265)) < 0.0) || (((double) (x_259) + (double) (a_265)) > 15.0)) || (((double) (z_260) + (double) (b_266)) < 0.0)) || (((double) (z_260) + (double) (b_266)) > 15.0))) {
											continue;
										}
										ok_261 = !(!(((isUp252_72(e, ((double) (k_257) + (double) (a_265))) && isUp252_72(e, ((double) (k_257) + ((double) (b_266) * 16.0)))) && isUp252_72(e, (((double) (k_257) + (double) (a_265)) + ((double) (b_266) * 16.0))))));
									}
								}
							}
						}
						if ((!(ok_261) && (Rt.same(rt.at(e.up_221, k_257), 6) || Rt.same(rt.at(e.up_221, k_257), 2)))) {
							ok_261 = ((((((double) (x_259) > 0.0) && isUp252_72(e, ((double) (k_257) - 1.0))) || (((double) (x_259) < 15.0) && isUp252_72(e, ((double) (k_257) + (double) (1))))) || (((double) (z_260) > 0.0) && isUp252_72(e, ((double) (k_257) - 16.0)))) || (((double) (z_260) < 15.0) && isUp252_72(e, ((double) (k_257) + (double) (16)))));
						}
						if (ok_261) {
							{
								Rt.drop(rt.put(e.h_212, k_257, Rt.add(rt.at(e.g_215, k_257), Rt.box((Rt.same(rt.at(e.up_221, k_257), 2) ? 1.5 : 2.0)))));
								Rt.drop(rt.nput(e.c_213, k_257, (double) (3)));
							}
						}
					}
				}
			}
		}
		Object n_225 = Rt.ob(H2894, e.i_207, (Rt.truthy((t2895 = rt.get(e.t_209, "sig"))) ? t2895 : sigOf195_50(u3, e.i_207)), e.h_212, e.c_213, e.rf_214, e.fx_216, (Rt.truthy((t2896 = rt.get(e.t_209, "spots"))) ? t2896 : (Object) null), (Object) null, Rt.box(0), Rt.ob(), Rt.box(0), Rt.box((++u3.navV_72)));
		Rt.drop(label268_79(u3, n_225));
		return n_225;
	}
	static Object read204_52(S3 e, Object p0) {
		final Rt rt = e.rt;
		S206 s206 = new S206(e);
		s206.i_207 = p0;
		read204208_53(s206);
		read204222_64(s206);
		Object q224 = read204224_73(s206);
		if (q224 != Rt.GO) return q224;
		return Rt.U;
	}
	static boolean isUp252_72(S206 e, double p0) {
		final Rt rt = e.rt;
		double k_255 = p0;
		return (Rt.same(rt.at(e.up_221, k_255), 1) || Rt.same(rt.at(e.up_221, k_255), 2));
	}
	static Object label268_79(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object n_271 = p0;
		Object L_272 = rt.set(n_271, "lab", rt.make("Uint8Array", Rt.box(256)));
		Object q_273 = Rt.arr();
		int l_274 = 0;
		{
			int s_276 = 0;
			for (; ((double) (s_276) < 256.0); Rt.drop((s_276++))) {
				if (((Rt.truthy(rt.at(rt.get(n_271, "c"), s_276)) && !(Rt.truthy(rt.at(L_272, s_276)))) && ((double) (l_274) < 250.0))) {
					{
						Rt.drop((l_274++));
						Rt.drop(rt.set(q_273, "length", Rt.box(0)));
						Rt.drop(rt.m_push(q_273, Rt.box(s_276)));
						Rt.drop(rt.nput(L_272, s_276, (double) (l_274)));
						while (Rt.truthy(rt.len(q_273))) {
							{
								Object k_279 = rt.m_pop(q_273);
								int x_280 = (Rt.i32(Rt.n(k_279)) & 15);
								int z_281 = (Rt.i32(Rt.n(k_279)) >> 4);
								{
									int d_283 = 0;
									for (; ((double) (d_283) < 4.0); Rt.drop((d_283++))) {
										{
											double X_285 = ((double) (x_280) + (double) (((d_283 == 0) ? 1 : ((d_283 == 1) ? (-1) : 0))));
											double Z_286 = ((double) (z_281) + (double) (((d_283 == 2) ? 1 : ((d_283 == 3) ? (-1) : 0))));
											if (((((X_285 < 0.0) || (Z_286 < 0.0)) || (X_285 > 15.0)) || (Z_286 > 15.0))) {
												continue;
											}
											double j_287 = (X_285 + (Z_286 * 16.0));
											if (((Rt.truthy(rt.at(rt.get(n_271, "c"), j_287)) && !(Rt.truthy(rt.at(L_272, j_287)))) && (Math.abs((rt.nat(rt.get(n_271, "h"), j_287) - rt.nat(rt.get(n_271, "h"), k_279))) < 1.6))) {
												{
													Rt.drop(rt.nput(L_272, j_287, (double) (l_274)));
													Rt.drop(rt.m_push(q_273, Rt.box(j_287)));
												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
		Rt.drop(rt.set(n_271, "nl", Rt.box(l_274)));
		return Rt.U;
	}
	static Object standin289_81(S3 e, Object p0) {
		final Rt rt = e.rt;
		S291 s291 = new S291(e);
		Object i_292 = p0;
		s291.x0_293 = ((Rt.n(i_292) % (double) (e.W_37)) * 16.0);
		s291.z0_294 = ((double) ((Rt.i32((Rt.n(i_292) / (double) (e.W_37))) | 0)) * 16.0);
		Object ty_295 = rt.at(rt.get(e.ter_45, "type"), i_292);
		boolean wet_296 = ((Rt.n(ty_295) < 2.0) || Rt.same(ty_295, 7));
		Object g_297 = rt.m_fill(rt.make("Int16Array", Rt.box(256)), Rt.box((wet_296 ? 58 : 63)));
		Object top_298 = Rt.arr();
		s291.blocks_299 = Rt.arr();
		Object b_300 = rt.at(rt.get(e.S_44, "bl"), i_292);
		{
			int k_312 = 0;
			for (; ((double) (k_312) < 256.0); Rt.drop((k_312++))) {
				Rt.drop(rt.m_push(top_298, (Rt.truthy(rt.at(rt.get(e.S_44, "rd"), i_292)) ? "path" : "grass")));
			}
		}
		if (Rt.same(rt.at(rt.get(e.S_44, "rd"), i_292), 2)) {
			{
				int k_314 = 0;
				for (; ((double) (k_314) < 256.0); Rt.drop((k_314++))) {
					Rt.drop(add302_82(s291, Rt.box((k_314 & 15)), 0, Rt.box((k_314 >> 4)), "oak", Rt.U, Rt.U));
				}
			}
		}
		if (((Rt.truthy(b_300) && !(Rt.truthy(rt.get(b_300, "ruin")))) && !(wet_296))) {
			{
				if (Rt.is(rt.get(b_300, "k"), "farm")) {
					{
						int z_317 = 2;
						for (; ((double) (z_317) < 14.0); Rt.drop((z_317++))) {
							{
								int x_319 = 2;
								for (; ((double) (x_319) < 14.0); Rt.drop((x_319++))) {
									{
										Rt.drop(add302_82(s291, Rt.box(x_319), 0, Rt.box(z_317), "farmland", "lo", Rt.U));
										Rt.drop(add302_82(s291, Rt.box(x_319), 1, Rt.box(z_317), "wheat", "x", Rt.U));
									}
								}
							}
						}
					}
				} else {
					if (Rt.is(rt.get(b_300, "k"), "well")) {
						{
							for (It i322 = rt.iter(Rt.arr(Rt.box(7), Rt.box(8))); i322.next(); ) {
								Object q_323 = i322.v;
								for (It i324 = rt.iter(Rt.arr(Rt.box(7), Rt.box(8))); i324.next(); ) {
									Object p_325 = i324.v;
									Rt.drop(add302_82(s291, p_325, 1, q_323, "cobble", Rt.U, Rt.U));
								}
							}
						}
					} else {
						{
							int z_327 = 4;
							for (; ((double) (z_327) < 12.0); Rt.drop((z_327++))) {
								{
									int x_329 = 4;
									for (; ((double) (x_329) < 12.0); Rt.drop((x_329++))) {
										{
											boolean e_331 = ((((x_329 == 4) || (z_327 == 4)) || (x_329 == 11)) || (z_327 == 11));
											if (e_331) {
												{
													int y_333 = 1;
													for (; ((double) (y_333) < 4.0); Rt.drop((y_333++))) {
														{
															if ((((z_327 == 11) && (x_329 == 8)) && ((double) (y_333) < 3.0))) {
																{
																	if ((y_333 == 1)) {
																		Rt.drop(add302_82(s291, Rt.box(x_329), y_333, Rt.box(z_327), "door", "do", Rt.U));
																	}
																}
															} else {
																Rt.drop(add302_82(s291, Rt.box(x_329), y_333, Rt.box(z_327), "oak", Rt.U, Rt.U));
															}
														}
													}
												}
											}
											Rt.drop(add302_82(s291, Rt.box(x_329), 4, Rt.box(z_327), "oakroof", Rt.U, Rt.U));
											if (((x_329 == 6) && (z_327 == 6))) {
												Rt.drop(add302_82(s291, Rt.box(x_329), 1, Rt.box(z_327), (Rt.is(rt.get(b_300, "k"), "house") ? "bed" : (Rt.is(rt.get(b_300, "k"), "forge") ? "anvil" : "chest")), (Rt.is(rt.get(b_300, "k"), "house") ? "sl" : ""), Rt.U));
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
		return Rt.ob(H2897, g_297, top_298, (wet_296 ? rt.m_fill(rt.make("Uint8Array", Rt.box(256)), Rt.box(1)) : (Object) null), s291.blocks_299);
	}
	static Object add302_82(S291 e, Object p0, int p1, Object p2, Object p3, Object p4, Object p5) {
		final Rt rt = e.rt;
		Object t2899 = Rt.U; Object t2900 = Rt.U;
		Object x_305 = p0;
		int y_306 = p1;
		Object z_307 = p2;
		Object t_308 = p3;
		Object s_309 = p4;
		Object r_310 = p5;
		return rt.m_push(e.blocks_299, Rt.ob(H2898, Rt.add(Rt.box(e.x0_293), x_305), Rt.box(((double) (63) + (double) (y_306))), Rt.add(Rt.box(e.z0_294), z_307), t_308, (Rt.truthy((t2899 = s_309)) ? t2899 : ""), (Rt.truthy((t2900 = r_310)) ? t2900 : Rt.box(0))));
	}
	static Object field336_95(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t2901 = Rt.U; double t2902 = 0;
		Object n_339 = p0;
		Object s_340 = p1;
		Object f_341 = rt.at(rt.get(n_339, "fields"), s_340);
		if (Rt.truthy(f_341)) {
			return f_341;
		}
		Object D_342 = rt.m_fill(rt.make("Float32Array", Rt.box(256)), Rt.box(1000000000));
		Object P_343 = rt.m_fill(rt.make("Int16Array", Rt.box(256)), Rt.box((-1)));
		Object c_344 = rt.get(n_339, "c");
		Object h_345 = rt.get(n_339, "h");
		Rt.drop(rt.nput(D_342, s_340, (double) (0)));
		int a_346 = 0;
		int b_347 = 1;
		Rt.drop(rt.put(e.ring_79, 0, s_340));
		Rt.drop(rt.m_fill(e.inq_80, Rt.box(0)));
		while ((a_346 != b_347)) {
			{
				Object k_349 = rt.at(e.ring_79, a_346);
				a_346 = (Rt.i32(((double) (a_346) + (double) (1))) & 1023);
				Rt.drop(rt.nput(e.inq_80, k_349, (double) (0)));
				int x_350 = (Rt.i32(Rt.n(k_349)) & 15);
				int z_351 = (Rt.i32(Rt.n(k_349)) >> 4);
				Object d0_352 = rt.at(D_342, k_349);
				Object h0_353 = rt.at(h_345, k_349);
				{
					int v_355 = (-1);
					for (; ((double) (v_355) < 2.0); Rt.drop((v_355++))) {
						{
							int u_357 = (-1);
							for (; ((double) (u_357) < 2.0); Rt.drop((u_357++))) {
								{
									if ((!(((u_357) != 0)) && !(((v_355) != 0)))) {
										continue;
									}
									double X_359 = ((double) (x_350) + (double) (u_357));
									double Z_360 = ((double) (z_351) + (double) (v_355));
									if (((((X_359 < 0.0) || (Z_360 < 0.0)) || (X_359 > 15.0)) || (Z_360 > 15.0))) {
										continue;
									}
									double j_361 = (X_359 + (Z_360 * 16.0));
									if (!(Rt.truthy(rt.at(c_344, j_361)))) {
										continue;
									}
									double dh_362 = Math.abs((rt.nat(h_345, j_361) - Rt.n(h0_353)));
									if ((((u_357) != 0) && ((v_355) != 0))) {
										{
											double p_365 = (X_359 + ((double) (z_351) * 16.0));
											double q_366 = ((double) (x_350) + (Z_360 * 16.0));
											if (((((!(Rt.truthy(rt.at(c_344, p_365))) || !(Rt.truthy(rt.at(c_344, q_366)))) || (dh_362 > 0.6)) || (Math.abs((rt.nat(h_345, p_365) - Rt.n(h0_353))) > 0.6)) || (Math.abs((rt.nat(h_345, q_366) - Rt.n(h0_353))) > 0.6))) {
												continue;
											}
										}
									} else {
										if ((dh_362 > 1.6)) {
											continue;
										}
									}
									Object w_363 = Rt.add(Rt.add(d0_352, Rt.box((rt.nat(c_344, j_361) * ((((u_357) != 0) && ((v_355) != 0)) ? 1.42 : 1.0)))), Rt.box(((dh_362 > 1.1) ? (22.0 * dh_362) : (double) (((dh_362 > 0.6) ? 1 : 0)))));
									if ((Rt.n(w_363) < (rt.nat(D_342, j_361) - 0.001))) {
										{
											Rt.drop(rt.put(D_342, j_361, w_363));
											Rt.drop(rt.put(P_343, j_361, k_349));
											if (!(Rt.truthy(rt.at(e.inq_80, j_361)))) {
												{
													Rt.drop(rt.nput(e.inq_80, j_361, (double) (1)));
													Rt.drop(rt.nput(e.ring_79, b_347, j_361));
													b_347 = (Rt.i32(((double) (b_347) + (double) (1))) & 1023);
												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
		if (((Rt.last(rt.set(t2901 = n_339, "nf", Rt.box((t2902 = Rt.n(rt.get(t2901, "nf"))) + 1)), t2902) + 1) > 26.0)) {
			{
				Rt.drop(rt.set(n_339, "fields", Rt.ob()));
				Rt.drop(rt.set(n_339, "nf", Rt.box(1)));
			}
		}
		f_341 = rt.put(rt.get(n_339, "fields"), s_340, Rt.ob(H2903, D_342, P_343));
		return f_341;
	}
	static Object cross370_104(S3 e, Object p0, int p1) {
		final Rt rt = e.rt;
		boolean t2905 = false; Object t2906 = Rt.U; Object t2907 = Rt.U;
		S372 s372 = new S372(e);
		s372.i_373 = p0;
		s372.dir_374 = p1;
		s372.key_375 = ((Rt.n(s372.i_373) * 2.0) + (double) (s372.dir_374));
		s372.q_376 = rt.at(e.ports_69, s372.key_375);
		s372.j_377 = Rt.add(s372.i_373, Rt.box((((s372.dir_374) != 0) ? e.W_37 : 1)));
		s372.A_378 = rt.at(e.tiles_68, s372.i_373);
		s372.B_379 = rt.at(e.tiles_68, s372.j_377);
		if (((!(Rt.truthy(s372.A_378)) || !(Rt.truthy(s372.B_379))) || (((s372.dir_374) != 0) ? (Rt.n(s372.i_373) >= (e.N_39 - (double) (e.W_37))) : ((Rt.n(s372.i_373) % (double) (e.W_37)) == ((double) (e.W_37) - 1.0))))) {
			return (Object) null;
		}
		if (((Rt.truthy(s372.q_376) && Rt.same(rt.get(s372.q_376, "a"), rt.get(s372.A_378, "v"))) && Rt.same(rt.get(s372.q_376, "b"), rt.get(s372.B_379, "v")))) {
			return s372.q_376;
		}
		s372.q_376 = rt.put(e.ports_69, s372.key_375, Rt.ob(H2904, rt.get(s372.A_378, "v"), rt.get(s372.B_379, "v"), Rt.arr()));
		double max_382 = 1.1;
		boolean any_383 = false;
		{
			int pass_393 = 0;
			for (; (((double) (pass_393) < 2.0) && !(any_383)); Rt.drop((pass_393++)), Rt.drop((max_382 = 1.6))) {
				{
					int s_395 = (-1);
					{
						int k_397 = 0;
						for (; ((double) (k_397) <= 16.0); Rt.drop((k_397++))) {
							{
								Object ok_399 = (Rt.truthy((t2907 = (Rt.truthy((t2906 = ((t2905 = ((double) (k_397) < 16.0)) ? rt.at(rt.get(s372.A_378, "c"), ca384_106(s372, (double) (k_397))) : Rt.box(t2905)))) ? rt.at(rt.get(s372.B_379, "c"), cb388_106(s372, (double) (k_397))) : t2906))) ? Rt.box((Math.abs((rt.nat(rt.get(s372.A_378, "h"), ca384_106(s372, (double) (k_397))) - rt.nat(rt.get(s372.B_379, "h"), cb388_106(s372, (double) (k_397))))) <= max_382)) : t2907);
								if ((Rt.truthy(ok_399) && ((double) (s_395) < 0.0))) {
									s_395 = k_397;
								}
								if ((!(Rt.truthy(ok_399)) && ((double) (s_395) >= 0.0))) {
									{
										any_383 = true;
										int m_401 = (Rt.i32((((double) (s_395) + (double) (k_397)) - 1.0)) >> 1);
										int best_402 = m_401;
										Object bs_403 = Rt.box(99);
										{
											int p_406 = s_395;
											for (; ((double) (p_406) < (double) (k_397)); Rt.drop((p_406++))) {
												{
													Object w_408 = Rt.add(Rt.add(rt.at(rt.get(s372.A_378, "c"), ca384_106(s372, (double) (p_406))), rt.at(rt.get(s372.B_379, "c"), cb388_106(s372, (double) (p_406)))), Rt.box((Math.abs(((double) (p_406) - (double) (m_401))) * 0.05)));
													if (Rt.lt(w_408, bs_403)) {
														{
															bs_403 = w_408;
															best_402 = p_406;
														}
													}
												}
											}
										}
										Rt.drop(put410_107(s372, (double) (best_402)));
										if ((((double) (k_397) - (double) (s_395)) > 7.0)) {
											{
												double o_416 = (((double) (best_402) < ((double) (m_401) + (double) (1))) ? ((double) (k_397) - 2.0) : ((double) (s_395) + (double) (1)));
												if ((Math.abs((o_416 - (double) (best_402))) > 4.0)) {
													Rt.drop(put410_107(s372, o_416));
												}
											}
										}
										s_395 = (-1);
									}
								}
							}
						}
					}
				}
			}
		}
		return s372.q_376;
	}
	static double ca384_106(S372 e, double p0) {
		final Rt rt = e.rt;
		double k_387 = p0;
		return (((e.dir_374) != 0) ? (k_387 + (double) (240)) : ((double) (15) + (k_387 * 16.0)));
	}
	static double cb388_106(S372 e, double p0) {
		final Rt rt = e.rt;
		double k_391 = p0;
		return (((e.dir_374) != 0) ? k_391 : (k_391 * 16.0));
	}
	static Object put410_107(S372 e, double p0) {
		final Rt rt = e.rt;
		double p_413 = p0;
		double dh_414 = Math.abs((rt.nat(rt.get(e.A_378, "h"), ca384_106(e, p_413)) - rt.nat(rt.get(e.B_379, "h"), cb388_106(e, p_413))));
		Rt.drop(rt.m_push(rt.get(e.q_376, "l"), Rt.ob(H2908, e.i_373, e.j_377, Rt.box(ca384_106(e, p_413)), Rt.box(cb388_106(e, p_413)), Rt.box(((Rt.n(Rt.add(rt.at(rt.get(e.A_378, "c"), ca384_106(e, p_413)), rt.at(rt.get(e.B_379, "c"), cb388_106(e, p_413)))) / 2.0) + ((dh_414 > 1.1) ? (22.0 * dh_414) : (double) (((dh_414 > 0.6) ? 1 : 0))))), Rt.box(((e.key_375 * 16.0) + p_413)))));
		return Rt.U;
	}
	static Object exits417_109(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object i_420 = p0;
		Object n_421 = rt.at(e.tiles_68, i_420);
		if ((Rt.truthy(rt.get(n_421, "ex")) && Rt.same(rt.get(n_421, "exv"), e.groundV_73))) {
			return rt.get(n_421, "ex");
		}
		Object doors_422 = Rt.arr();
		Rt.drop(rt.set(n_421, "exv", Rt.box(e.groundV_73)));
		Rt.drop(rt.set(n_421, "ex", doors_422));
		Object q_423 = cross370_104(e, i_420, 0);
		if (Rt.truthy(q_423)) {
			for (It i424 = rt.iter(rt.get(q_423, "l")); i424.next(); ) {
				Object p_425 = i424.v;
				Rt.drop(rt.m_push(doors_422, p_425));
			}
		}
		q_423 = cross370_104(e, i_420, 1);
		if (Rt.truthy(q_423)) {
			for (It i426 = rt.iter(rt.get(q_423, "l")); i426.next(); ) {
				Object p_427 = i426.v;
				Rt.drop(rt.m_push(doors_422, p_427));
			}
		}
		if (Rt.truthy((Rt.n(i_420) % (double) (e.W_37)))) {
			{
				q_423 = cross370_104(e, Rt.box((Rt.n(i_420) - 1.0)), 0);
				if (Rt.truthy(q_423)) {
					for (It i429 = rt.iter(rt.get(q_423, "l")); i429.next(); ) {
						Object p_430 = i429.v;
						Rt.drop(rt.m_push(doors_422, p_430));
					}
				}
			}
		}
		if ((Rt.n(i_420) >= (double) (e.W_37))) {
			{
				q_423 = cross370_104(e, Rt.box((Rt.n(i_420) - (double) (e.W_37))), 1);
				if (Rt.truthy(q_423)) {
					for (It i432 = rt.iter(rt.get(q_423, "l")); i432.next(); ) {
						Object p_433 = i432.v;
						Rt.drop(rt.m_push(doors_422, p_433));
					}
				}
			}
		}
		return doors_422;
	}
	static Object walkPath434_112(S3 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object t2909 = Rt.U; Object t2910 = Rt.U;
		S436 s436 = new S436(e);
		Object ax_437 = p0;
		Object az_438 = p1;
		s436.bx_439 = p2;
		s436.bz_440 = p3;
		double ti_441 = ((double) ((Rt.i32(Rt.n(ax_437)) >> 4)) + ((double) ((Rt.i32(Rt.n(az_438)) >> 4)) * (double) (e.W_37)));
		double tj_442 = ((double) ((Rt.i32(Rt.n(s436.bx_439)) >> 4)) + ((double) ((Rt.i32(Rt.n(s436.bz_440)) >> 4)) * (double) (e.W_37)));
		Object A_443 = rt.at(e.tiles_68, ti_441);
		Object B_444 = rt.at(e.tiles_68, tj_442);
		if ((!(Rt.truthy(A_443)) || !(Rt.truthy(B_444)))) {
			return (Object) null;
		}
		double s_445 = ((double) ((Rt.i32(Rt.n(ax_437)) & 15)) + ((double) ((Rt.i32(Rt.n(az_438)) & 15)) * 16.0));
		double g_446 = ((double) ((Rt.i32(Rt.n(s436.bx_439)) & 15)) + ((double) ((Rt.i32(Rt.n(s436.bz_440)) & 15)) * 16.0));
		if ((!(Rt.truthy(rt.at(rt.get(A_443, "c"), s_445))) || !(Rt.truthy(rt.at(rt.get(B_444, "c"), g_446))))) {
			return (Object) null;
		}
		Object F0_447 = field336_95(e, A_443, Rt.box(s_445));
		Object FG_448 = field336_95(e, B_444, Rt.box(g_446));
		s436.G_449 = Rt.ob();
		s436.from_450 = Rt.ob();
		s436.heap_451 = Rt.arr();
		Object best_452 = Rt.box(1000000000);
		Object last_453 = (Object) null;
		if (((ti_441 == tj_442) && (rt.nat(rt.get(F0_447, "D"), g_446) < 100000000.0))) {
			best_452 = rt.at(rt.get(F0_447, "D"), g_446);
		}
		Rt.drop(reach488_118(s436, Rt.box(ti_441), F0_447, Rt.box(0), (Object) null));
		while (Rt.truthy(rt.len(s436.heap_451))) {
			{
				Object f_506 = Rt.U;
				Object n_507 = Rt.U;
				Rt.drop(Rt.last(Rt.last(Rt.last((t2909 = rt.row(pop472_116(s436))), (f_506 = rt.at(t2909, 0))), (n_507 = rt.at(t2909, 1))), t2909));
				if (Rt.ge(f_506, best_452)) {
					break;
				}
				if (Rt.gt(rt.get(n_507, "w"), Rt.add(rt.at(s436.G_449, rt.get(n_507, "v")), Rt.box(0.001)))) {
					continue;
				}
				if (((Rt.same(rt.get(n_507, "J"), tj_442) && (rt.nat(rt.get(FG_448, "D"), rt.get(n_507, "c")) < 100000000.0)) && Rt.lt(Rt.add(rt.get(n_507, "w"), rt.at(rt.get(FG_448, "D"), rt.get(n_507, "c"))), best_452))) {
					{
						best_452 = Rt.add(rt.get(n_507, "w"), rt.at(rt.get(FG_448, "D"), rt.get(n_507, "c")));
						last_453 = n_507;
					}
				}
				Rt.drop(reach488_118(s436, rt.get(n_507, "J"), field336_95(e, rt.at(e.tiles_68, rt.get(n_507, "J")), rt.get(n_507, "c")), rt.get(n_507, "w"), n_507));
			}
		}
		if ((Rt.n(best_452) > 100000000.0)) {
			return (Object) null;
		}
		Object cells_458 = Rt.arr();
		Object chain_460 = Rt.arr();
		{
			Object n_519 = last_453;
			for (; Rt.truthy(n_519); Rt.drop((n_519 = rt.get(n_519, "prev")))) {
				Rt.drop(rt.m_unshift(chain_460, n_519));
			}
		}
		if (!(Rt.truthy(rt.len(chain_460)))) {
			return leg509_121(s436, Rt.box(ti_441), F0_447, Rt.box(g_446));
		}
		Object i_461 = Rt.box(ti_441);
		Object F_462 = F0_447;
		for (It i520 = rt.iter(chain_460); i520.next(); ) {
			Object n_521 = i520.v;
			{
				Object out_523 = (Rt.same(rt.get(rt.get(n_521, "p"), "i"), rt.get(n_521, "i")) ? rt.get(rt.get(n_521, "p"), "a") : rt.get(rt.get(n_521, "p"), "b"));
				for (It i524 = rt.iter(leg509_121(s436, i_461, F_462, out_523)); i524.next(); ) {
					Object q_525 = i524.v;
					Rt.drop(rt.m_push(cells_458, q_525));
				}
				i_461 = rt.get(n_521, "J");
				F_462 = field336_95(e, rt.at(e.tiles_68, i_461), rt.get(n_521, "c"));
			}
		}
		for (It i526 = rt.iter(leg509_121(s436, i_461, F_462, Rt.box(g_446))); i526.next(); ) {
			Object q_527 = i526.v;
			Rt.drop(rt.m_push(cells_458, q_527));
		}
		return cells_458;
	}
	static Object push463_115(S436 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object f_466 = p0;
		Object v_467 = p1;
		Object k_468 = rt.len(e.heap_451);
		Rt.drop(rt.m_push(e.heap_451, Rt.arr(f_466, v_467)));
		while (Rt.truthy(k_468)) {
			{
				int p_470 = (Rt.i32((Rt.n(k_468) - 1.0)) >> 1);
				if (Rt.le(rt.at(rt.at(e.heap_451, p_470), 0), rt.at(rt.at(e.heap_451, k_468), 0))) {
					break;
				}
				Object t_471 = rt.at(e.heap_451, p_470);
				Rt.drop(rt.put(e.heap_451, p_470, rt.at(e.heap_451, k_468)));
				Rt.drop(rt.put(e.heap_451, k_468, t_471));
				k_468 = Rt.box(p_470);
			}
		}
		return Rt.U;
	}
	static Object pop472_116(S436 e) {
		final Rt rt = e.rt;
		Object r_475 = rt.at(e.heap_451, 0);
		Object l_476 = rt.m_pop(e.heap_451);
		if (Rt.truthy(rt.len(e.heap_451))) {
			{
				Rt.drop(rt.put(e.heap_451, 0, l_476));
				double k_478 = 0.0;
				{
					for (; Rt.yes; ) {
						{
							double a_481 = ((k_478 * 2.0) + (double) (1));
							if ((a_481 >= rt.nlen(e.heap_451))) {
								break;
							}
							if ((((a_481 + (double) (1)) < rt.nlen(e.heap_451)) && Rt.lt(rt.at(rt.at(e.heap_451, (a_481 + (double) (1))), 0), rt.at(rt.at(e.heap_451, a_481), 0)))) {
								Rt.drop((a_481++));
							}
							if (Rt.le(rt.at(rt.at(e.heap_451, k_478), 0), rt.at(rt.at(e.heap_451, a_481), 0))) {
								break;
							}
							Object t_482 = rt.at(e.heap_451, a_481);
							Rt.drop(rt.put(e.heap_451, a_481, rt.at(e.heap_451, k_478)));
							Rt.drop(rt.put(e.heap_451, k_478, t_482));
							k_478 = a_481;
						}
					}
				}
			}
		}
		return r_475;
	}
	static double est483_117(S436 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object i_486 = p0;
		Object c_487 = p1;
		return (2.7 * Num.hypot(((((Rt.n(i_486) % (double) (u3.W_37)) * 16.0) + (double) ((Rt.i32(Rt.n(c_487)) & 15))) - Rt.n(e.bx_439)), ((((double) ((Rt.i32((Rt.n(i_486) / (double) (u3.W_37))) | 0)) * 16.0) + (double) ((Rt.i32(Rt.n(c_487)) >> 4))) - Rt.n(e.bz_440))));
	}
	static Object reach488_118(S436 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object i_491 = p0;
		Object F_492 = p1;
		Object g0_493 = p2;
		Object prev_494 = p3;
		for (It i495 = rt.iter(exits417_109(u3, i_491)); i495.next(); ) {
			Object p_496 = i495.v;
			{
				Object out_498 = (Rt.same(rt.get(p_496, "i"), i_491) ? rt.get(p_496, "a") : rt.get(p_496, "b"));
				Object d_499 = rt.at(rt.get(F_492, "D"), out_498);
				if ((Rt.n(d_499) > 100000000.0)) {
					continue;
				}
				double v_500 = ((Rt.n(rt.get(p_496, "id")) * 2.0) + (double) ((Rt.same(rt.get(p_496, "i"), i_491) ? 0 : 1)));
				Object w_501 = Rt.add(Rt.add(g0_493, d_499), rt.get(p_496, "w"));
				if ((Rt.n(w_501) < (((rt.at(e.G_449, v_500) == Rt.U) ? 1000000000.0 : rt.nat(e.G_449, v_500)) - 0.001))) {
					{
						Rt.drop(rt.put(e.G_449, v_500, w_501));
						Rt.drop(rt.put(e.from_450, v_500, prev_494));
						Object J_503 = (Rt.same(rt.get(p_496, "i"), i_491) ? rt.get(p_496, "j") : rt.get(p_496, "i"));
						Object c_504 = (Rt.same(rt.get(p_496, "i"), i_491) ? rt.get(p_496, "b") : rt.get(p_496, "a"));
						Rt.drop(push463_115(e, Rt.add(w_501, Rt.box(est483_117(e, J_503, c_504))), Rt.ob(H2911, Rt.box(v_500), p_496, w_501, J_503, c_504, prev_494, i_491)));
					}
				}
			}
		}
		return Rt.U;
	}
	static Object leg509_121(S436 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object i_512 = p0;
		Object F_513 = p1;
		Object to_514 = p2;
		Object o_515 = Rt.arr();
		{
			Object k_517 = to_514;
			for (; (Rt.n(k_517) >= 0.0); Rt.drop((k_517 = rt.at(rt.get(F_513, "P"), k_517)))) {
				Rt.drop(rt.m_push(o_515, Rt.arr(Rt.box((((Rt.n(i_512) % (double) (u3.W_37)) * 16.0) + (double) ((Rt.i32(Rt.n(k_517)) & 15)))), Rt.box((((double) ((Rt.i32((Rt.n(i_512) / (double) (u3.W_37))) | 0)) * 16.0) + (double) ((Rt.i32(Rt.n(k_517)) >> 4)))))));
			}
		}
		Rt.drop(rt.m_reverse(o_515));
		return o_515;
	}
	static boolean clear528_124(S3 e, Object p0, Object p1, Object p2, Object p3, double p4) {
		final Rt rt = e.rt;
		Object ax_531 = p0;
		Object az_532 = p1;
		Object bx_533 = p2;
		Object bz_534 = p3;
		double limit_535 = p4;
		double dx_536 = (Rt.n(bx_533) - Rt.n(ax_531));
		double dz_537 = (Rt.n(bz_534) - Rt.n(az_532));
		double L_538 = Num.hypot(dx_536, dz_537);
		double n_539 = Math.max(1.0, Math.ceil((L_538 / 0.3)));
		double nx_540 = (Rt.truthy(L_538) ? (((-dz_537) / L_538) * 0.34) : 0.0);
		double nz_541 = (Rt.truthy(L_538) ? ((dx_536 / L_538) * 0.34) : 0.0);
		Object w_542 = Rt.box(0);
		Object h_543 = highAt1221_90(e, Rt.box(Math.floor(Rt.n(ax_531))), Rt.box(Math.floor(Rt.n(az_532))));
		{
			int k_545 = 0;
			for (; ((double) (k_545) <= n_539); Rt.drop((k_545++))) {
				{
					Object x_547 = Rt.add(ax_531, Rt.box(((dx_536 * (double) (k_545)) / n_539)));
					Object z_548 = Rt.add(az_532, Rt.box(((dz_537 * (double) (k_545)) / n_539)));
					Object c_549 = costAt1215_89(e, Rt.box(Math.floor(Rt.n(x_547))), Rt.box(Math.floor(Rt.n(z_548))));
					if (((!(Rt.truthy(c_549)) || !(Rt.truthy(costAt1215_89(e, Rt.box(Math.floor(Rt.n(Rt.add(x_547, Rt.box(nx_540))))), Rt.box(Math.floor(Rt.n(Rt.add(z_548, Rt.box(nz_541))))))))) || !(Rt.truthy(costAt1215_89(e, Rt.box(Math.floor((Rt.n(x_547) - nx_540))), Rt.box(Math.floor((Rt.n(z_548) - nz_541)))))))) {
						return false;
					}
					Object g_550 = highAt1221_90(e, Rt.box(Math.floor(Rt.n(x_547))), Rt.box(Math.floor(Rt.n(z_548))));
					if ((Math.abs((Rt.n(g_550) - Rt.n(h_543))) > 1.1)) {
						return false;
					}
					h_543 = g_550;
					Rt.drop((w_542 = Rt.add(w_542, c_549)));
				}
			}
		}
		return (((Rt.n(w_542) * L_538) / (n_539 + (double) (1))) <= limit_535);
	}
	static Object route551_127(S3 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object t2912 = Rt.U; Object t2913 = Rt.U; Object t2914 = Rt.U; Object t2915 = Rt.U; double t2916 = 0;
		Object ax_554 = p0;
		Object az_555 = p1;
		Object bx_556 = p2;
		Object bz_557 = p3;
		Object ka_558 = Rt.add(ax_554, Rt.box((Rt.n(az_555) * 1536.0)));
		Object kb_559 = Rt.add(bx_556, Rt.box((Rt.n(bz_557) * 1536.0)));
		Object key_560 = Rt.add(Rt.box((Rt.n(ka_558) * 2359296.0)), kb_559);
		if (Rt.truthy(rt.m_has(e.routes_70, key_560))) {
			return rt.m_get(e.routes_70, key_560);
		}
		if (((double) (e.nroutes_81) > 6000.0)) {
			{
				Rt.drop(rt.m_clear(e.routes_70));
				e.byTile_71 = Rt.ob();
				e.nroutes_81 = 0;
			}
		}
		Object C_561 = walkPath434_112(e, ax_554, az_555, bx_556, bz_557);
		Object r_562 = (Object) null;
		if (Rt.truthy(C_561)) {
			{
				Object n_565 = rt.len(C_561);
				Object cum_566 = rt.make("Float32Array", n_565);
				Object X_567 = Rt.arr(Rt.add(rt.at(rt.at(C_561, 0), 0), Rt.box(0.5)));
				Object Z_568 = Rt.arr(Rt.add(rt.at(rt.at(C_561, 0), 1), Rt.box(0.5)));
				{
					int k_570 = 1;
					for (; ((double) (k_570) < Rt.n(n_565)); Rt.drop((k_570++))) {
						{
							double d_572 = ((!Rt.same(rt.at(rt.at(C_561, k_570), 0), rt.at(rt.at(C_561, ((double) (k_570) - 1.0)), 0)) && !Rt.same(rt.at(rt.at(C_561, k_570), 1), rt.at(rt.at(C_561, ((double) (k_570) - 1.0)), 1))) ? 1.42 : 1.0);
							Rt.drop(rt.put(cum_566, k_570, Rt.add(rt.at(cum_566, ((double) (k_570) - 1.0)), Rt.box(((d_572 * Rt.n(Rt.add(costAt1215_89(e, rt.at(rt.at(C_561, k_570), 0), rt.at(rt.at(C_561, k_570), 1)), costAt1215_89(e, rt.at(rt.at(C_561, ((double) (k_570) - 1.0)), 0), rt.at(rt.at(C_561, ((double) (k_570) - 1.0)), 1))))) / 2.0)))));
						}
					}
				}
				{
					double k_574 = 0.0;
					for (; (k_574 < (Rt.n(n_565) - 1.0)); ) {
						{
							double j_576 = (k_574 + (double) (1));
							{
								double q_578 = Math.min((Rt.n(n_565) - 1.0), (k_574 + (double) (28)));
								for (; (q_578 > (k_574 + (double) (1))); Rt.drop((q_578 = (q_578 - (double) ((((q_578 - k_574) > 10.0) ? 3 : 1)))))) {
									if (clear528_124(e, Rt.add(rt.at(rt.at(C_561, k_574), 0), Rt.box(0.5)), Rt.add(rt.at(rt.at(C_561, k_574), 1), Rt.box(0.5)), Rt.add(rt.at(rt.at(C_561, q_578), 0), Rt.box(0.5)), Rt.add(rt.at(rt.at(C_561, q_578), 1), Rt.box(0.5)), (((rt.nat(cum_566, q_578) - rt.nat(cum_566, k_574)) * 1.04) + 0.8))) {
										{
											j_576 = q_578;
											break;
										}
									}
								}
							}
							Rt.drop(rt.m_push(X_567, Rt.add(rt.at(rt.at(C_561, j_576), 0), Rt.box(0.5))));
							Rt.drop(rt.m_push(Z_568, Rt.add(rt.at(rt.at(C_561, j_576), 1), Rt.box(0.5))));
							k_574 = j_576;
						}
					}
				}
				r_562 = finish589_134(e, X_567, Z_568);
				Rt.drop(rt.set(r_562, "t", Rt.arr()));
				for (It i580 = rt.iter(C_561); i580.next(); ) {
					Object q_581 = i580.v;
					{
						double i_583 = ((double) ((Rt.i32(rt.nat(q_581, 0)) >> 4)) + ((double) ((Rt.i32(rt.nat(q_581, 1)) >> 4)) * (double) (e.W_37)));
						if ((rt.m_indexOf(rt.get(r_562, "t"), Rt.box(i_583)) < 0.0)) {
							Rt.drop(rt.m_push(rt.get(r_562, "t"), Rt.box(i_583)));
						}
					}
				}
				for (It i584 = rt.iter(rt.get(r_562, "t")); i584.next(); ) {
					Object i_585 = i584.v;
					Rt.drop(rt.m_push(rt.put(e.byTile_71, i_585, (Rt.truthy((t2912 = rt.at(e.byTile_71, i_585))) ? t2912 : Rt.arr())), key_560));
				}
			}
		} else {
			{
				double i_587 = ((double) ((Rt.i32(Rt.n(ax_554)) >> 4)) + ((double) ((Rt.i32(Rt.n(az_555)) >> 4)) * (double) (e.W_37)));
				double j_588 = ((double) ((Rt.i32(Rt.n(bx_556)) >> 4)) + ((double) ((Rt.i32(Rt.n(bz_557)) >> 4)) * (double) (e.W_37)));
				Rt.drop(rt.m_push(rt.put(e.byTile_71, i_587, (Rt.truthy((t2913 = rt.at(e.byTile_71, i_587))) ? t2913 : Rt.arr())), key_560));
				if ((j_588 != i_587)) {
					Rt.drop(rt.m_push(rt.put(e.byTile_71, j_588, (Rt.truthy((t2914 = rt.at(e.byTile_71, j_588))) ? t2914 : Rt.arr())), key_560));
				}
			}
		}
		Rt.drop(rt.m_set(e.routes_70, key_560, r_562));
		Rt.drop((e.nroutes_81++));
		Rt.drop(Rt.last(rt.set(t2915 = rt.get(e.Life_178, "stats"), "routes", Rt.box((t2916 = Rt.n(rt.get(t2915, "routes"))) + 1)), t2916));
		return r_562;
	}
	static Object finish589_134(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t2917 = Rt.U;
		Object X_592 = p0;
		Object Z_593 = p1;
		Object n_594 = rt.len(X_592);
		Object s_595 = rt.make("Float32Array", n_594);
		{
			int k_602 = 1;
			for (; ((double) (k_602) < Rt.n(n_594)); Rt.drop((k_602++))) {
				Rt.drop(rt.put(s_595, k_602, Rt.add(rt.at(s_595, ((double) (k_602) - 1.0)), Rt.box(Num.hypot((rt.nat(X_592, k_602) - rt.nat(X_592, ((double) (k_602) - 1.0))), (rt.nat(Z_593, k_602) - rt.nat(Z_593, ((double) (k_602) - 1.0))))))));
			}
		}
		Object L_596 = rt.at(s_595, (Rt.n(n_594) - 1.0));
		double m_597 = Math.max(2.0, (Math.ceil((Rt.n(L_596) * 2.0)) + (double) (1)));
		Object raw_598 = rt.make("Float32Array", Rt.box(m_597));
		Object y_599 = rt.make("Float32Array", Rt.box(m_597));
		int k_600 = 1;
		{
			int q_604 = 0;
			for (; ((double) (q_604) < m_597); Rt.drop((q_604++))) {
				{
					double d_606 = ((Rt.n(L_596) * (double) (q_604)) / (m_597 - 1.0));
					while ((((double) (k_600) < (Rt.n(n_594) - 1.0)) && (rt.nat(s_595, k_600) < d_606))) {
						Rt.drop((k_600++));
					}
					double u_607 = (((Rt.n(n_594) > 1.0) && Rt.gt(rt.at(s_595, k_600), rt.at(s_595, ((double) (k_600) - 1.0)))) ? ((d_606 - rt.nat(s_595, ((double) (k_600) - 1.0))) / (rt.nat(s_595, k_600) - rt.nat(s_595, ((double) (k_600) - 1.0)))) : 0.0);
					Object x_608 = ((Rt.n(n_594) > 1.0) ? Rt.add(rt.at(X_592, ((double) (k_600) - 1.0)), Rt.box(((rt.nat(X_592, k_600) - rt.nat(X_592, ((double) (k_600) - 1.0))) * u_607))) : rt.at(X_592, 0));
					Object z_609 = ((Rt.n(n_594) > 1.0) ? Rt.add(rt.at(Z_593, ((double) (k_600) - 1.0)), Rt.box(((rt.nat(Z_593, k_600) - rt.nat(Z_593, ((double) (k_600) - 1.0))) * u_607))) : rt.at(Z_593, 0));
					Rt.drop(rt.put(raw_598, q_604, (Rt.truthy((t2917 = highAt1221_90(e, Rt.box(Math.floor(Rt.n(x_608))), Rt.box(Math.floor(Rt.n(z_609)))))) ? t2917 : (((q_604) != 0) ? rt.at(raw_598, ((double) (q_604) - 1.0)) : Rt.box(0)))));
				}
			}
		}
		{
			double q_611 = (m_597 - 2.0);
			for (; (q_611 >= 0.0); Rt.drop((q_611--))) {
				if (!(Rt.truthy(rt.at(raw_598, q_611)))) {
					Rt.drop(rt.put(raw_598, q_611, rt.at(raw_598, (q_611 + (double) (1)))));
				}
			}
		}
		{
			int q_613 = 0;
			for (; ((double) (q_613) < m_597); Rt.drop((q_613++))) {
				{
					Object a_615 = rt.at(raw_598, (((double) (q_613) > 0.0) ? ((double) (q_613) - 1.0) : 0.0));
					Object b_616 = rt.at(raw_598, (((double) (q_613) < (m_597 - 1.0)) ? ((double) (q_613) + (double) (1)) : (double) (q_613)));
					Rt.drop(rt.nput(y_599, q_613, Math.max((Rt.n(Rt.add(Rt.add(a_615, Rt.box((rt.nat(raw_598, q_613) * 2.0))), b_616)) / 4.0), (rt.nat(raw_598, q_613) - 0.35))));
				}
			}
		}
		Rt.drop(rt.put(y_599, 0, rt.at(raw_598, 0)));
		Rt.drop(rt.put(y_599, (m_597 - 1.0), rt.at(raw_598, (m_597 - 1.0))));
		return Rt.ob(H2918, X_592, Z_593, s_595, L_596, y_599);
	}
	static Object along617_138(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object r_620 = p0;
		Object d_621 = p1;
		Object o_622 = p2;
		Object n_623 = rt.len(rt.get(r_620, "X"));
		Object s_624 = rt.get(r_620, "s");
		if (Rt.ge(d_621, rt.get(r_620, "L"))) {
			d_621 = rt.get(r_620, "L");
		}
		if ((Rt.n(d_621) < 0.0)) {
			d_621 = Rt.box(0);
		}
		int k_625 = 1;
		while ((((double) (k_625) < (Rt.n(n_623) - 1.0)) && Rt.lt(rt.at(s_624, k_625), d_621))) {
			Rt.drop((k_625++));
		}
		if ((Rt.n(n_623) < 2.0)) {
			{
				Rt.drop(rt.set(o_622, "x", rt.at(rt.get(r_620, "X"), 0)));
				Rt.drop(rt.set(o_622, "z", rt.at(rt.get(r_620, "Z"), 0)));
				Rt.drop(rt.set(o_622, "y", rt.at(rt.get(r_620, "y"), 0)));
				return o_622;
			}
		}
		double l_626 = (rt.nat(s_624, k_625) - rt.nat(s_624, ((double) (k_625) - 1.0)));
		double u_627 = ((l_626 > 0.0) ? ((Rt.n(d_621) - rt.nat(s_624, ((double) (k_625) - 1.0))) / l_626) : 1.0);
		double dx_628 = (rt.nat(rt.get(r_620, "X"), k_625) - rt.nat(rt.get(r_620, "X"), ((double) (k_625) - 1.0)));
		double dz_629 = (rt.nat(rt.get(r_620, "Z"), k_625) - rt.nat(rt.get(r_620, "Z"), ((double) (k_625) - 1.0)));
		Rt.drop(rt.set(o_622, "x", Rt.add(rt.at(rt.get(r_620, "X"), ((double) (k_625) - 1.0)), Rt.box((dx_628 * u_627)))));
		Rt.drop(rt.set(o_622, "z", Rt.add(rt.at(rt.get(r_620, "Z"), ((double) (k_625) - 1.0)), Rt.box((dz_629 * u_627)))));
		if ((Rt.truthy(dx_628) || Rt.truthy(dz_629))) {
			Rt.drop(rt.set(o_622, "a", Rt.box(StrictMath.atan2(dz_629, dx_628))));
		}
		Object y_630 = rt.get(r_620, "y");
		double pos_631 = ((Rt.n(rt.get(r_620, "L")) > 0.0) ? ((Rt.n(d_621) / Rt.n(rt.get(r_620, "L"))) * (rt.nlen(y_630) - 1.0)) : 0.0);
		int q_632 = (Rt.i32(pos_631) | 0);
		double f_633 = (pos_631 - (double) (q_632));
		Rt.drop(rt.set(o_622, "y", ((((double) (q_632) + (double) (1)) < rt.nlen(y_630)) ? Rt.add(rt.at(y_630, q_632), Rt.box(((rt.nat(y_630, ((double) (q_632) + (double) (1))) - rt.nat(y_630, q_632)) * f_633))) : rt.at(y_630, (rt.nlen(y_630) - 1.0)))));
		return o_622;
	}
	static Object leg635_141(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_638 = p0;
		Object b_639 = p1;
		Object ca_640 = ((rt.get(a_638, "cx") == Rt.U) ? Rt.box(Math.floor(Rt.n(rt.get(a_638, "x")))) : rt.get(a_638, "cx"));
		Object za_641 = ((rt.get(a_638, "cz") == Rt.U) ? Rt.box(Math.floor(Rt.n(rt.get(a_638, "z")))) : rt.get(a_638, "cz"));
		Object cb_642 = ((rt.get(b_639, "cx") == Rt.U) ? Rt.box(Math.floor(Rt.n(rt.get(b_639, "x")))) : rt.get(b_639, "cx"));
		Object zb_643 = ((rt.get(b_639, "cz") == Rt.U) ? Rt.box(Math.floor(Rt.n(rt.get(b_639, "z")))) : rt.get(b_639, "cz"));
		Object r_644 = route551_127(e, ca_640, za_641, cb_642, zb_643);
		if (!(Rt.truthy(r_644))) {
			return (Object) null;
		}
		Object X_645 = rt.from(rt.get(r_644, "X"));
		Object Z_646 = rt.from(rt.get(r_644, "Z"));
		Object n_647 = rt.len(X_645);
		if ((((rt.get(a_638, "y") == Rt.U) && (Rt.n(n_647) > 1.0)) && clear528_124(e, rt.get(a_638, "x"), rt.get(a_638, "z"), rt.at(X_645, 1), rt.at(Z_646, 1), 1000000000.0))) {
			{
				Rt.drop(rt.put(X_645, 0, rt.get(a_638, "x")));
				Rt.drop(rt.put(Z_646, 0, rt.get(a_638, "z")));
			}
		} else {
			{
				Rt.drop(rt.m_unshift(X_645, rt.get(a_638, "x")));
				Rt.drop(rt.m_unshift(Z_646, rt.get(a_638, "z")));
			}
		}
		double l_648 = (rt.nlen(X_645) - 1.0);
		if ((((rt.get(b_639, "y") == Rt.U) && (l_648 > 0.0)) && clear528_124(e, rt.at(X_645, (l_648 - 1.0)), rt.at(Z_646, (l_648 - 1.0)), rt.get(b_639, "x"), rt.get(b_639, "z"), 1000000000.0))) {
			{
				Rt.drop(rt.put(X_645, l_648, rt.get(b_639, "x")));
				Rt.drop(rt.put(Z_646, l_648, rt.get(b_639, "z")));
			}
		} else {
			{
				Rt.drop(rt.m_push(X_645, rt.get(b_639, "x")));
				Rt.drop(rt.m_push(Z_646, rt.get(b_639, "z")));
			}
		}
		Object q_649 = finish589_134(e, X_645, Z_646);
		if ((rt.get(a_638, "y") != Rt.U)) {
			Rt.drop(lift654_145(e, rt.get(q_649, "y"), 0.0, 1, rt.get(a_638, "y")));
		}
		if ((rt.get(b_639, "y") != Rt.U)) {
			Rt.drop(lift654_145(e, rt.get(q_649, "y"), (rt.nlen(rt.get(q_649, "y")) - 1.0), (-1), rt.get(b_639, "y")));
		}
		Rt.drop(rt.set(q_649, "A", Rt.box((rt.get(a_638, "y") != Rt.U))));
		Rt.drop(rt.set(q_649, "B", Rt.box((rt.get(b_639, "y") != Rt.U))));
		return q_649;
	}
	static Object lift654_145(S3 e, Object p0, double p1, int p2, Object p3) {
		final Rt rt = e.rt;
		Object y_657 = p0;
		double k_658 = p1;
		int d_659 = p2;
		Object v_660 = p3;
		{
			int n_662 = 0;
			for (; ((((double) (n_662) < 4.0) && (k_658 >= 0.0)) && (k_658 < rt.nlen(y_657))); Rt.drop((n_662++)), Rt.drop((k_658 = (k_658 + (double) (d_659))))) {
				Rt.drop(rt.put(y_657, k_658, Rt.add(v_660, Rt.box((((rt.nat(y_657, k_658) - Rt.n(v_660)) * (double) (n_662)) / 4.0)))));
			}
		}
		return Rt.U;
	}
	static Object begin663_149(S3 e) {
		final Rt rt = e.rt;
		e.S_44 = rt.callM(e.Sim_42, "S");
		e.ter_45 = rt.callM(e.Sim_42, "ter");
		e.tiles_68 = Rt.ob();
		e.ports_69 = Rt.ob();
		e.routes_70 = rt.make("Map");
		e.byTile_71 = Rt.ob();
		e.towns_82 = Rt.ob();
		e.folk_83 = Rt.ob();
		e.blOf_84 = Rt.ob();
		e.stamp_85 = "";
		e.logV_86 = Rt.box((-1));
		e.news_87 = Rt.ob();
		e.about_88 = Rt.ob();
		e.scripts_170 = Rt.ob();
		e.nroutes_81 = 0;
		return Rt.U;
	}
	static Object fresh666_150(S3 e) {
		final Rt rt = e.rt;
		Object t2919 = Rt.U; Object t2920 = Rt.U; Object t2921 = Rt.U;
		if (!(Rt.truthy(e.Sim_42))) {
			throw rt.raise(rt.make("Error", "Life.attach(Sim) first"));
		}
		if (!Rt.same(rt.callM(e.Sim_42, "S"), e.S_44)) {
			Rt.drop(begin663_149(e));
		}
		Object k_669 = Rt.cat(rt.get(e.S_44, "m"), "|", rt.get(e.S_44, "v"), "|", rt.get(e.S_44, "eid"), "|", rt.len(rt.get(e.S_44, "people")));
		if (Rt.same(k_669, e.stamp_85)) {
			return Rt.U;
		}
		e.stamp_85 = k_669;
		e.folk_83 = Rt.ob();
		for (It i670 = rt.iter(rt.get(e.S_44, "people")); i670.next(); ) {
			Object p_671 = i670.v;
			if (!(Rt.truthy(rt.get(p_671, "gone")))) {
				Rt.drop(rt.m_push(rt.put(e.folk_83, rt.get(p_671, "town"), (Rt.truthy((t2919 = rt.at(e.folk_83, rt.get(p_671, "town")))) ? t2919 : Rt.arr())), p_671));
			}
		}
		e.blOf_84 = Rt.ob();
		{
			final Object o672 = rt.get(e.S_44, "bl");
			for (String i672 : rt.keysIn(o672)) {
				if (!rt.still(o672, i672)) continue;
				Object i_673 = i672;
				{
					Object b_675 = rt.at(rt.get(e.S_44, "bl"), i_673);
					if (!(Rt.truthy(rt.get(b_675, "ruin")))) {
						Rt.drop(rt.m_push(rt.put(e.blOf_84, rt.get(b_675, "t"), (Rt.truthy((t2920 = rt.at(e.blOf_84, rt.get(b_675, "t")))) ? t2920 : Rt.arr())), Rt.box(Rt.n(i_673))));
					}
				}
			}
		}
		if (!Rt.same(e.logV_86, rt.get(e.S_44, "eid"))) {
			{
				e.logV_86 = rt.get(e.S_44, "eid");
				e.news_87 = Rt.ob();
				e.about_88 = Rt.ob();
				Object L_677 = rt.get(e.S_44, "log");
				double Y_678 = year1159_26(e);
				{
					double q_680 = (rt.nlen(L_677) - 1.0);
					for (; (q_680 >= 0.0); Rt.drop((q_680--))) {
						{
							Object e_682 = rt.at(L_677, q_680);
							if (((Y_678 - Rt.n(rt.get(e_682, "y"))) <= 12.0)) {
								for (It i683 = rt.iter(rt.get(e_682, "T")); i683.next(); ) {
									Object t_684 = i683.v;
									{
										Object n_686 = (Rt.truthy((t2921 = rt.at(e.news_87, t_684))) ? t2921 : rt.put(e.news_87, t_684, Rt.arr()));
										if ((rt.nlen(n_686) < 40.0)) {
											Rt.drop(rt.m_push(n_686, e_682));
										}
									}
								}
							}
							for (It i687 = rt.iter(rt.get(e_682, "P")); i687.next(); ) {
								Object p_688 = i687.v;
								if (!(Rt.truthy(rt.at(e.about_88, p_688)))) {
									Rt.drop(rt.put(e.about_88, p_688, rt.get(e_682, "id")));
								}
							}
						}
					}
				}
			}
		}
		{
			final Object o689 = e.towns_82;
			for (String i689 : rt.keysIn(o689)) {
				if (!rt.still(o689, i689)) continue;
				Object id_690 = i689;
				Rt.drop(rt.set(rt.at(e.towns_82, id_690), "old", Rt.box(1)));
			}
		}
		if (((double) (e.nroutes_81) > 6000.0)) {
			{
				Rt.drop(rt.m_clear(e.routes_70));
				e.byTile_71 = Rt.ob();
				e.nroutes_81 = 0;
			}
		}
		return Rt.U;
	}
	static Object region692_157(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t2922 = Rt.U;
		S694 s694 = new S694(e);
		Object T_695 = p0;
		s694.t_696 = rt.get(T_695, "t");
		Object L_697 = (Rt.truthy((t2922 = rt.at(e.blOf_84, rt.get(s694.t_696, "id")))) ? t2922 : Rt.arr());
		s694.o_698 = rt.make("Set");
		double x0_700 = (Rt.n(rt.get(s694.t_696, "x")) - 2.0);
		Object x1_701 = Rt.add(rt.get(s694.t_696, "x"), Rt.box(2));
		double y0_702 = (Rt.n(rt.get(s694.t_696, "y")) - 2.0);
		Object y1_703 = Rt.add(rt.get(s694.t_696, "y"), Rt.box(2));
		for (It i710 = rt.iter(L_697); i710.next(); ) {
			Object i_711 = i710.v;
			{
				double x_713 = (Rt.n(i_711) % (double) (e.W_37));
				int y_714 = (Rt.i32((Rt.n(i_711) / (double) (e.W_37))) | 0);
				if (((Math.abs((x_713 - Rt.n(rt.get(s694.t_696, "x")))) > 13.0) || (Math.abs(((double) (y_714) - Rt.n(rt.get(s694.t_696, "y")))) > 13.0))) {
					continue;
				}
				x0_700 = Math.min(x0_700, (x_713 - 1.0));
				x1_701 = Rt.box(Math.max(Rt.n(x1_701), (x_713 + (double) (1))));
				y0_702 = Math.min(y0_702, ((double) (y_714) - 1.0));
				y1_703 = Rt.box(Math.max(Rt.n(y1_703), ((double) (y_714) + (double) (1))));
			}
		}
		{
			double y_716 = y0_702;
			for (; (y_716 <= Rt.n(y1_703)); Rt.drop((y_716++))) {
				{
					double x_718 = x0_700;
					for (; (x_718 <= Rt.n(x1_701)); Rt.drop((x_718++))) {
						Rt.drop(add705_158(s694, x_718, y_716));
					}
				}
			}
		}
		Rt.drop(rt.set(T_695, "site", Rt.ob()));
		for (It i719 = rt.iter(Rt.arr("wood", "mine")); i719.next(); ) {
			Object j_720 = i719.v;
			{
				Object s_722 = siteOf741_161(e, s694.t_696, j_720);
				Rt.drop(rt.put(rt.get(T_695, "site"), j_720, s_722));
				if ((Rt.n(s_722) < 0.0)) {
					continue;
				}
				double sx_723 = (Rt.n(s_722) % (double) (e.W_37));
				int sy_724 = (Rt.i32((Rt.n(s_722) / (double) (e.W_37))) | 0);
				double n_725 = Math.max(Math.abs((sx_723 - Rt.n(rt.get(s694.t_696, "x")))), Math.abs(((double) (sy_724) - Rt.n(rt.get(s694.t_696, "y")))));
				{
					int k_727 = 0;
					for (; ((double) (k_727) <= n_725); Rt.drop((k_727++))) {
						{
							int b_729 = (-1);
							for (; ((double) (b_729) < 2.0); Rt.drop((b_729++))) {
								{
									int a_731 = (-1);
									for (; ((double) (a_731) < 2.0); Rt.drop((a_731++))) {
										Rt.drop(add705_158(s694, (Num.round(Rt.n(Rt.add(rt.get(s694.t_696, "x"), Rt.box((((sx_723 - Rt.n(rt.get(s694.t_696, "x"))) * (double) (k_727)) / n_725))))) + (double) (a_731)), (Num.round(Rt.n(Rt.add(rt.get(s694.t_696, "y"), Rt.box(((((double) (sy_724) - Rt.n(rt.get(s694.t_696, "y"))) * (double) (k_727)) / n_725))))) + (double) (b_729))));
									}
								}
							}
						}
					}
				}
			}
		}
		s694.l_704 = Rt.arr();
		Rt.drop(rt.m_forEach(s694.o_698, new Fn(s694, "anonymous", 1, (f, n, a, b, c, r) -> anonymous732_160((S694) f, a))));
		return rt.m_sort(s694.l_704, new Fn(s694, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous736_160((S694) f, a, b))));
	}
	static Object add705_158(S694 e, double p0, double p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		double x_708 = p0;
		double y_709 = p1;
		if (((((x_708 >= 0.0) && (y_709 >= 0.0)) && (x_708 < (double) (u3.W_37))) && (y_709 < (double) (u3.H_38)))) {
			Rt.drop(rt.m_add(e.o_698, Rt.box((x_708 + (y_709 * (double) (u3.W_37))))));
		}
		return Rt.U;
	}
	static Object anonymous732_160(S694 e, Object p0) {
		final Rt rt = e.rt;
		Object i_735 = p0;
		return rt.m_push(e.l_704, i_735);
	}
	static double anonymous736_160(S694 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object a_739 = p0;
		Object b_740 = p1;
		return (Num.hypot(((Rt.n(a_739) % (double) (u3.W_37)) - Rt.n(rt.get(e.t_696, "x"))), ((double) ((Rt.i32((Rt.n(a_739) / (double) (u3.W_37))) | 0)) - Rt.n(rt.get(e.t_696, "y")))) - Num.hypot(((Rt.n(b_740) % (double) (u3.W_37)) - Rt.n(rt.get(e.t_696, "x"))), ((double) ((Rt.i32((Rt.n(b_740) / (double) (u3.W_37))) | 0)) - Rt.n(rt.get(e.t_696, "y")))));
	}
	static Object siteOf741_161(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t2923 = Rt.U; Object t2924 = Rt.U;
		S743 s743 = new S743(e);
		s743.t_744 = p0;
		Object j_745 = p1;
		Object K_746 = (Rt.truthy((t2923 = rt.get(e.Sim_42, "mod"))) ? rt.callM(e.Sim_42, "mod", "stock") : t2923);
		if ((Rt.truthy(K_746) && Rt.truthy(rt.get(K_746, "sites")))) {
			{
				try {
					{
						Object s_754 = rt.callM(K_746, "sites", s743.t_744);
						Object i_755 = (Rt.truthy(s_754) ? (Rt.is(j_745, "wood") ? rt.get(s_754, "wood") : ((Rt.n(rt.get(s_754, "stone")) >= 0.0) ? rt.get(s_754, "stone") : ((Rt.truthy(rt.get(s_754, "ore")) && Rt.truthy(rt.len(rt.get(s_754, "ore")))) ? rt.at(rt.get(s_754, "ore"), 0) : Rt.box((-1))))) : Rt.box((-1)));
						if (near748_161(s743, i_755)) {
							return i_755;
						}
					}
				} catch (RuntimeException | StackOverflowError x756) {
					Object e_757 = Rt.U;
					Rt.drop((e_757 = rt.caught(x756)));
					{
					}
				}
			}
		}
		if (Rt.is(j_745, "mine")) {
			for (It i759 = rt.iter((Rt.truthy((t2924 = rt.at(e.blOf_84, rt.get(s743.t_744, "id")))) ? t2924 : Rt.arr())); i759.next(); ) {
				Object i_760 = i759.v;
				if (Rt.is(rt.get(rt.at(rt.get(e.S_44, "bl"), i_760), "k"), "mine")) {
					return i_760;
				}
			}
		}
		{
			int r_762 = 2;
			for (; ((double) (r_762) < 12.0); Rt.drop((r_762++))) {
				{
					int q_764 = 0;
					for (; ((double) (q_764) < 14.0); Rt.drop((q_764++))) {
						{
							Object x_766 = Rt.add(rt.get(s743.t_744, "x"), Rt.box(Num.round((StrictMath.cos(Rt.n(Rt.add(Rt.box(((double) (q_764) * 0.45)), rt.get(s743.t_744, "id")))) * (double) (r_762)))));
							Object y_767 = Rt.add(rt.get(s743.t_744, "y"), Rt.box(Num.round((StrictMath.sin(Rt.n(Rt.add(Rt.box(((double) (q_764) * 0.45)), rt.get(s743.t_744, "id")))) * (double) (r_762)))));
							Object i_768 = Rt.add(x_766, Rt.box((Rt.n(y_767) * (double) (e.W_37))));
							if (((((((Rt.n(x_766) >= 0.0) && (Rt.n(y_767) >= 0.0)) && (Rt.n(x_766) < (double) (e.W_37))) && (Rt.n(y_767) < (double) (e.H_38))) && !(Rt.truthy(rt.at(rt.get(e.S_44, "bl"), i_768)))) && (Rt.is(j_745, "wood") ? Rt.truthy(rt.at(rt.get(e.ter_45, "tree"), i_768)) : Rt.same(rt.at(rt.get(e.ter_45, "type"), i_768), 5)))) {
								return i_768;
							}
						}
					}
				}
			}
		}
		return Rt.box((-1));
	}
	static boolean near748_161(S743 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object i_751 = p0;
		return ((Rt.n(i_751) >= 0.0) && (Num.hypot(((Rt.n(i_751) % (double) (u3.W_37)) - Rt.n(rt.get(e.t_744, "x"))), ((double) ((Rt.i32((Rt.n(i_751) / (double) (u3.W_37))) | 0)) - Rt.n(rt.get(e.t_744, "y")))) < 13.0));
	}
	static Object drop769_163(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object i_772 = p0;
		Object L_773 = rt.at(e.byTile_71, i_772);
		if (Rt.truthy(L_773)) {
			{
				for (It i775 = rt.iter(L_773); i775.next(); ) {
					Object k_776 = i775.v;
					if (Rt.truthy(rt.m_delete(e.routes_70, k_776))) {
						Rt.drop((e.nroutes_81--));
					}
				}
				Rt.drop(rt.del(e.byTile_71, i_772));
			}
		}
		return Rt.U;
	}
	static boolean take777_164(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t2925 = Rt.U; double t2926 = 0; Object t2927 = Rt.U; double t2928 = 0;
		Object i_780 = p0;
		Object o_781 = rt.at(e.tiles_68, i_780);
		Object n_782 = read204_52(e, i_780);
		boolean same_783 = !(!(Rt.truthy(o_781)));
		if (Rt.truthy(o_781)) {
			{
				{
					int k_786 = 0;
					for (; (((double) (k_786) < 256.0) && same_783); Rt.drop((k_786++))) {
						same_783 = ((!(Rt.truthy(rt.at(rt.get(o_781, "c"), k_786))) == !(Rt.truthy(rt.at(rt.get(n_782, "c"), k_786)))) && Rt.same(rt.at(rt.get(o_781, "h"), k_786), rt.at(rt.get(n_782, "h"), k_786)));
					}
				}
				if (same_783) {
					{
						Rt.drop(rt.set(n_782, "fields", rt.get(o_781, "fields")));
						Rt.drop(rt.set(n_782, "nf", rt.get(o_781, "nf")));
						Rt.drop(rt.set(n_782, "v", rt.get(o_781, "v")));
					}
				} else {
					Rt.drop(drop769_163(e, i_780));
				}
			}
		}
		Rt.drop(rt.put(e.tiles_68, i_780, n_782));
		if (!(same_783)) {
			Rt.drop((e.groundV_73++));
		}
		Rt.drop(Rt.last(rt.set(t2925 = rt.get(e.Life_178, "stats"), "read", Rt.box((t2926 = Rt.n(rt.get(t2925, "read"))) + 1)), t2926));
		if ((Rt.truthy(o_781) && !(same_783))) {
			Rt.drop(Rt.last(rt.set(t2927 = rt.get(e.Life_178, "stats"), "moved", Rt.box((t2928 = Rt.n(rt.get(t2927, "moved"))) + 1)), t2928));
		}
		{
			final Object o788 = e.towns_82;
			for (String i788 : rt.keysIn(o788)) {
				if (!rt.still(o788, i788)) continue;
				Object id_789 = i788;
				{
					Object T_791 = rt.at(e.towns_82, id_789);
					if (Rt.truthy(rt.at(rt.get(T_791, "has"), i_780))) {
						{
							if (same_783) {
								{
									if (Rt.truthy(rt.get(T_791, "pl"))) {
										Rt.drop(rt.del(rt.get(T_791, "pl"), i_780));
									}
								}
							} else {
								{
									Rt.drop(rt.set(T_791, "gv", Rt.box((-1))));
									Rt.drop(rt.set(T_791, "stale", Rt.box(1)));
								}
							}
						}
					}
				}
			}
		}
		return !(same_783);
	}
	static Object town795_166(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t_798 = p0;
		Object tm_799 = p1;
		Object T_800 = rt.at(e.towns_82, rt.get(t_798, "id"));
		if (!(Rt.truthy(T_800))) {
			T_800 = rt.put(e.towns_82, rt.get(t_798, "id"), Rt.ob(H2929, rt.get(t_798, "id"), t_798, Rt.ob(), Rt.arr(), Rt.arr(), Rt.box(false), Rt.box(1), Rt.box((-1)), Rt.ob(), (Object) null, Rt.box((-1)), Rt.box(0), Rt.ob(), Rt.arr()));
		}
		Rt.drop(rt.set(T_800, "seen", Rt.box(e.calls_89)));
		return T_800;
	}
	static boolean work801_167(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t2930 = Rt.U; double t2931 = 0; Object t2932 = Rt.U; double t2933 = 0; Object t2934 = Rt.U; double t2935 = 0; double t2936 = 0; Object t2937 = Rt.U; double t2938 = 0; Object t2939 = Rt.U; double t2940 = 0; Object t2941 = Rt.U; double t2942 = 0; Object t2943 = Rt.U; double t2944 = 0;
		Object T_804 = p0;
		Object tm_805 = p1;
		Object b_806 = p2;
		if (Rt.truthy(rt.get(T_804, "old"))) {
			{
				Rt.drop(rt.set(T_804, "t", rt.at(rt.get(e.S_44, "towns"), rt.get(T_804, "id"))));
				if ((((!Rt.same(rt.get(T_804, "sv"), rt.get(e.S_44, "v")) || (rt.get(T_804, "sm") == Rt.U)) || ((Rt.n(rt.get(e.S_44, "m")) - Rt.n(rt.get(T_804, "sm"))) > 11.0)) || Rt.lt(rt.get(e.S_44, "m"), rt.get(T_804, "sm")))) {
					{
						Rt.drop(rt.set(T_804, "sv", rt.get(e.S_44, "v")));
						Rt.drop(rt.set(T_804, "sm", rt.get(e.S_44, "m")));
						Rt.drop(rt.set(T_804, "reg", region692_157(e, T_804)));
						Rt.drop(rt.set(T_804, "has", Rt.ob()));
						for (It i812 = rt.iter(rt.get(T_804, "reg")); i812.next(); ) {
							Object i_813 = i812.v;
							Rt.drop(rt.nput(rt.get(T_804, "has"), i_813, (double) (1)));
						}
						Rt.drop(rt.set(T_804, "gv", Rt.box((-1))));
						Rt.drop(rt.set(T_804, "kinds", (Object) null));
					}
				}
				Rt.drop(rt.set(T_804, "q", Rt.arr()));
				Rt.drop(rt.set(T_804, "scan", Rt.box(0)));
				Rt.drop(rt.set(T_804, "old", Rt.box(0)));
				Rt.drop(rt.set(T_804, "miss", Rt.box(0)));
				for (It i814 = rt.iter(rt.get(T_804, "reg")); i814.next(); ) {
					Object i_815 = i814.v;
					if (!(Rt.truthy(rt.at(e.tiles_68, i_815)))) {
						{
							Rt.drop(rt.m_push(rt.get(T_804, "q"), i_815));
							Rt.drop(Rt.last(rt.set(t2930 = T_804, "miss", Rt.box((t2931 = Rt.n(rt.get(t2930, "miss"))) + 1)), t2931));
						}
					}
				}
			}
		}
		while ((Rt.lt(rt.get(T_804, "scan"), rt.len(rt.get(T_804, "reg"))) && (Rt.n(rt.get(b_806, "s")) > 0.0))) {
			{
				Object i_818 = rt.at(rt.get(T_804, "reg"), Rt.last(rt.set(t2932 = T_804, "scan", Rt.box((t2933 = Rt.n(rt.get(t2932, "scan"))) + 1)), t2933));
				Object n_819 = rt.at(e.tiles_68, i_818);
				if (!(Rt.truthy(n_819))) {
					continue;
				}
				Rt.drop(Rt.last(rt.set(t2934 = b_806, "s", Rt.box((t2935 = Rt.n(rt.get(t2934, "s"))) - 1)), t2935));
				if (!Rt.same(rt.get(n_819, "sig"), sigOf195_50(e, i_818))) {
					Rt.drop(rt.m_push(rt.get(T_804, "q"), i_818));
				}
			}
		}
		Object one_807 = (Rt.truthy(rt.get(T_804, "miss")) ? rt.get(b_806, "t") : Rt.box(Math.max(1.0, (double) ((Rt.i32(Rt.n(rt.get(b_806, "t"))) >> 2)))));
		while (((Rt.truthy(rt.len(rt.get(T_804, "q"))) && (Rt.n(rt.get(b_806, "t")) > 0.0)) && (Rt.last(one_807 = Rt.box((t2936 = Rt.n(one_807)) - 1), t2936) > 0.0))) {
			{
				Object i_821 = rt.m_shift(rt.get(T_804, "q"));
				Object n_822 = rt.at(e.tiles_68, i_821);
				if (!(Rt.truthy(n_822))) {
					Rt.drop(Rt.last(rt.set(t2937 = T_804, "miss", Rt.box((t2938 = Rt.n(rt.get(t2937, "miss"))) - 1)), t2938));
				} else {
					if (Rt.same(rt.get(n_822, "sig"), sigOf195_50(e, i_821))) {
						continue;
					}
				}
				Rt.drop(Rt.last(rt.set(t2939 = b_806, "t", Rt.box((t2940 = Rt.n(rt.get(t2939, "t"))) - 1)), t2940));
				if (take777_164(e, i_821)) {
					Rt.drop(rt.set(T_804, "stale", Rt.box(1)));
				}
			}
		}
		if ((Rt.n(rt.get(T_804, "miss")) > 0.0)) {
			{
				for (It i824 = rt.iter(rt.get(T_804, "q")); i824.next(); ) {
					Object i_825 = i824.v;
					if (!(Rt.truthy(rt.at(e.tiles_68, i_825)))) {
						return false;
					}
				}
				Rt.drop(rt.set(T_804, "miss", Rt.box(0)));
			}
		}
		double D_808 = dayOf1198_34(e, tm_805);
		boolean settled_809 = (Rt.ge(rt.get(T_804, "scan"), rt.len(rt.get(T_804, "reg"))) && !(Rt.truthy(rt.len(rt.get(T_804, "q")))));
		if ((((!(Rt.truthy(rt.get(T_804, "day"))) || !Rt.same(rt.get(rt.get(T_804, "day"), "D"), D_808)) || !Rt.same(rt.get(rt.get(T_804, "day"), "len"), dayLen1186_31(e, tm_805))) || ((Rt.truthy(rt.get(T_804, "stale")) || !Rt.same(rt.get(T_804, "asked"), rt.get(e.S_44, "m"))) && settled_809))) {
			{
				Object g_827 = ((Rt.same(rt.get(T_804, "asked"), rt.get(e.S_44, "m")) && Rt.truthy(rt.get(T_804, "day"))) ? rt.get(rt.get(T_804, "day"), "sig") : Rt.box(daySig1318_260(e, T_804, tm_805)));
				Rt.drop(rt.set(T_804, "asked", rt.get(e.S_44, "m")));
				if (((((Rt.truthy(rt.get(T_804, "day")) && !(Rt.truthy(rt.get(T_804, "stale")))) && Rt.same(rt.get(rt.get(T_804, "day"), "D"), D_808)) && Rt.same(rt.get(rt.get(T_804, "day"), "len"), dayLen1186_31(e, tm_805))) && Rt.same(rt.get(rt.get(T_804, "day"), "sig"), g_827))) {
					return true;
				}
				if ((Rt.truthy(rt.get(T_804, "day")) && (Rt.n(rt.get(b_806, "d")) <= 0.0))) {
					{
						Rt.drop(rt.set(T_804, "stale", Rt.box(1)));
						return true;
					}
				}
				Rt.drop(Rt.last(rt.set(t2941 = b_806, "d", Rt.box((t2942 = Rt.n(rt.get(t2941, "d"))) - 1)), t2942));
				if ((Rt.n(rt.get(T_804, "gv")) < 0.0)) {
					{
						Rt.drop(join831_175(e, T_804));
						if ((Rt.truthy(rt.get(T_804, "day")) && (Rt.n(rt.get(b_806, "d")) < 99.0))) {
							{
								Rt.drop(rt.set(T_804, "stale", Rt.box(1)));
								return true;
							}
						}
					}
				}
				Rt.drop(rt.set(T_804, "stale", Rt.box(0)));
				Rt.drop(rt.set(T_804, "day", arrange1339_263(e, T_804, D_808, tm_805)));
				Rt.drop(rt.set(rt.get(T_804, "day"), "sig", g_827));
				Rt.drop(Rt.last(rt.set(t2943 = rt.get(e.Life_178, "stats"), "days", Rt.box((t2944 = Rt.n(rt.get(t2943, "days"))) + 1)), t2944));
				Rt.drop(rt.set(T_804, "pd", (Object) null));
			}
		}
		return true;
	}
	static Object join831_175(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t2945 = Rt.U;
		S833 s833 = new S833(e);
		Object T_834 = p0;
		s833.up_835 = Rt.ob();
		for (It i845 = rt.iter(rt.get(T_834, "reg")); i845.next(); ) {
			Object i_846 = i845.v;
			{
				Object n_848 = rt.at(e.tiles_68, i_846);
				if (Rt.truthy(n_848)) {
					{
						int l_850 = 1;
						for (; ((double) (l_850) <= Rt.n(rt.get(n_848, "nl"))); Rt.drop((l_850++))) {
							Rt.drop(rt.nput(s833.up_835, ((Rt.n(i_846) * 256.0) + (double) (l_850)), ((Rt.n(i_846) * 256.0) + (double) (l_850))));
						}
					}
				}
			}
		}
		for (It i851 = rt.iter(rt.get(T_834, "reg")); i851.next(); ) {
			Object i_852 = i851.v;
			{
				int d_854 = 0;
				for (; ((double) (d_854) < 2.0); Rt.drop((d_854++))) {
					{
						Object q_856 = cross370_104(e, i_852, d_854);
						if (Rt.truthy(q_856)) {
							for (It i857 = rt.iter(rt.get(q_856, "l")); i857.next(); ) {
								Object p_858 = i857.v;
								{
									Object a_860 = Rt.add(Rt.box((Rt.n(rt.get(p_858, "i")) * 256.0)), rt.at(rt.get(rt.at(e.tiles_68, rt.get(p_858, "i")), "lab"), rt.get(p_858, "a")));
									Object b_861 = Rt.add(Rt.box((Rt.n(rt.get(p_858, "j")) * 256.0)), rt.at(rt.get(rt.at(e.tiles_68, rt.get(p_858, "j")), "lab"), rt.get(p_858, "b")));
									if (((rt.at(s833.up_835, a_860) != Rt.U) && (rt.at(s833.up_835, b_861) != Rt.U))) {
										Rt.drop(rt.put(s833.up_835, find840_176(s833, a_860), find840_176(s833, b_861)));
									}
								}
							}
						}
					}
				}
			}
		}
		Object size_837 = Rt.ob();
		Object best_838 = Rt.box(0);
		Object bs_839 = Rt.box((-1));
		for (It i862 = rt.iter(rt.get(T_834, "reg")); i862.next(); ) {
			Object i_863 = i862.v;
			{
				if ((Math.max(Math.abs(((Rt.n(i_863) % (double) (e.W_37)) - Rt.n(rt.get(rt.get(T_834, "t"), "x")))), Math.abs(((double) ((Rt.i32((Rt.n(i_863) / (double) (e.W_37))) | 0)) - Rt.n(rt.get(rt.get(T_834, "t"), "y"))))) > 2.0)) {
					continue;
				}
				Object n_865 = rt.at(e.tiles_68, i_863);
				if (!(Rt.truthy(n_865))) {
					continue;
				}
				{
					int k_867 = 0;
					for (; ((double) (k_867) < 256.0); Rt.drop((k_867++))) {
						if (Rt.truthy(rt.at(rt.get(n_865, "lab"), k_867))) {
							{
								Object r_869 = find840_176(s833, Rt.add(Rt.box((Rt.n(i_863) * 256.0)), rt.at(rt.get(n_865, "lab"), k_867)));
								Rt.drop(rt.put(size_837, r_869, Rt.add((Rt.truthy((t2945 = rt.at(size_837, r_869))) ? t2945 : Rt.box(0)), Rt.box(1))));
								if (Rt.gt(rt.at(size_837, r_869), bs_839)) {
									{
										bs_839 = rt.at(size_837, r_869);
										best_838 = r_869;
									}
								}
							}
						}
					}
				}
			}
		}
		Rt.drop(rt.set(T_834, "main", Rt.ob()));
		{
			final Object o871 = s833.up_835;
			for (String i871 : rt.keysIn(o871)) {
				if (!rt.still(o871, i871)) continue;
				Object k_872 = i871;
				if (Rt.same(find840_176(s833, Rt.box(Rt.n(k_872))), best_838)) {
					Rt.drop(rt.nput(rt.get(T_834, "main"), k_872, (double) (1)));
				}
			}
		}
		Rt.drop(rt.set(T_834, "gv", Rt.box(e.navV_72)));
		Rt.drop(rt.set(T_834, "pl", Rt.ob()));
		Rt.drop(rt.set(T_834, "kinds", (Object) null));
		Rt.drop(rt.set(T_834, "cen", Rt.ob()));
		return Rt.U;
	}
	static Object find840_176(S833 e, Object p0) {
		final Rt rt = e.rt;
		Object a_843 = p0;
		while (!Rt.same(rt.at(e.up_835, a_843), a_843)) {
			{
				Rt.drop(rt.put(e.up_835, a_843, rt.at(e.up_835, rt.at(e.up_835, a_843))));
				a_843 = rt.at(e.up_835, a_843);
			}
		}
		return a_843;
	}
	static Object place873878_187(S875 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		e.P_879 = rt.at(rt.get(e.T_876, "pl"), e.i_877);
		if (Rt.truthy(e.P_879)) {
			return e.P_879;
		}
		e.n_880 = rt.at(u3.tiles_68, e.i_877);
		e.x0_881 = ((Rt.n(e.i_877) % (double) (u3.W_37)) * 16.0);
		e.z0_882 = ((double) ((Rt.i32((Rt.n(e.i_877) / (double) (u3.W_37))) | 0)) * 16.0);
		e.b_883 = rt.at(rt.get(u3.S_44, "bl"), e.i_877);
		e.P_879 = rt.put(rt.get(e.T_876, "pl"), e.i_877, Rt.ob(H2946, e.i_877, (Rt.truthy(e.b_883) ? rt.get(e.b_883, "k") : ""), e.b_883, Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr()));
		if (!(Rt.truthy(e.n_880))) {
			return e.P_879;
		}
		{
			int k_891 = 0;
			for (; ((double) (k_891) < 256.0); Rt.drop((k_891++))) {
				if (Rt.truthy(rt.at(rt.get(e.n_880, "c"), k_891))) {
					{
						double x_893 = (e.x0_881 + (double) ((k_891 & 15)));
						double z_894 = (e.z0_882 + (double) ((k_891 >> 4)));
						if (!(can1237_180(u3, e.T_876, Rt.box(x_893), Rt.box(z_894)))) {
							continue;
						}
						if (Rt.same(rt.at(rt.get(e.n_880, "c"), k_891), 9)) {
							Rt.drop(rt.m_push(rt.get(e.P_879, "crop"), Rt.arr(Rt.box(x_893), Rt.box(z_894))));
						} else {
							if (Rt.truthy(rt.at(rt.get(e.n_880, "rf"), k_891))) {
								Rt.drop(rt.m_push(rt.get(e.P_879, "ins"), Rt.arr(Rt.box(x_893), Rt.box(z_894))));
							} else {
								Rt.drop(rt.m_push(rt.get(e.P_879, "out"), Rt.arr(Rt.box(x_893), Rt.box(z_894))));
							}
						}
					}
				}
			}
		}
		e.L_884 = rt.get(e.n_880, "spots");
		if ((!(Rt.truthy(e.L_884)) && Rt.truthy(e.b_883))) {
			e.L_884 = ask952_195(u3, e.i_877, e.b_883);
		}
		e.taken_887 = Rt.ob();
		return Rt.GO;
	}
	static Object place873888_191(S875 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t2948 = Rt.U; Object t2949 = Rt.U; Object t2950 = Rt.U; Object t2951 = Rt.U; Object t2952 = Rt.U; Object t2953 = Rt.U;
		if (Rt.truthy(e.L_884)) {
			for (It i914 = rt.iter(e.L_884); i914.next(); ) {
				Object s_915 = i914.v;
				{
					double X_917 = Math.floor(Rt.n(rt.get(s_915, "x")));
					double Z_918 = Math.floor(Rt.n(rt.get(s_915, "z")));
					boolean whole_919 = (Rt.same(rt.get(s_915, "x"), X_917) && Rt.same(rt.get(s_915, "z"), Z_918));
					Object sx_920 = (whole_919 ? Rt.add(rt.get(s_915, "x"), Rt.box(0.5)) : rt.get(s_915, "x"));
					Object sz_921 = (whole_919 ? Rt.add(rt.get(s_915, "z"), Rt.box(0.5)) : rt.get(s_915, "z"));
					Object a_922 = ((rt.get(s_915, "a") != Rt.U) ? rt.get(s_915, "a") : ((rt.get(s_915, "r") != Rt.U) ? Rt.box(((Rt.n(rt.get(s_915, "r")) * Rt.n(Rt.box(Math.PI))) / 2.0)) : towards1246_182(u3, X_917, Z_918, (e.x0_881 + (double) (8)), (e.z0_882 + (double) (8)))));
					boolean free_923 = (can1237_180(u3, e.T_876, Rt.box(X_917), Rt.box(Z_918)) && (Math.abs((Rt.n(highAt1221_90(u3, Rt.box(X_917), Rt.box(Z_918))) - Rt.n(rt.get(s_915, "y")))) < 0.8));
					Object g_924 = (free_923 ? Rt.arr(Rt.box(X_917), Rt.box(Z_918)) : near895_189(e, X_917, Z_918));
					if ((!(Rt.truthy(g_924)) || (Math.abs((Rt.n(highAt1221_90(u3, rt.at(g_924, 0), rt.at(g_924, 1))) - Rt.n(rt.get(s_915, "y")))) > 1.6))) {
						continue;
					}
					Object q_925 = Rt.ob(H2947, (Rt.truthy((t2949 = (Rt.truthy((t2948 = rt.get(s_915, "k"))) ? t2948 : rt.get(s_915, "do")))) ? t2949 : ""), sx_920, sz_921, a_922, (Rt.truthy((t2951 = (Rt.truthy((t2950 = rt.get(s_915, "pose"))) ? t2950 : rt.at(u3.POSE_94, rt.get(s_915, "k"))))) ? t2951 : ""), (Rt.truthy((t2952 = rt.get(s_915, "act"))) ? t2952 : ""), (Rt.truthy((t2953 = rt.get(s_915, "hold"))) ? t2953 : (Object) null));
					if (!(free_923)) {
						{
							Rt.drop(rt.set(q_925, "cx", rt.at(g_924, 0)));
							Rt.drop(rt.set(q_925, "cz", rt.at(g_924, 1)));
							Rt.drop(rt.set(q_925, "y", rt.get(s_915, "y")));
							if ((!Rt.is(rt.get(q_925, "pose"), "sleep") && !Rt.is(rt.get(q_925, "pose"), "sit"))) {
								{
									Rt.drop(rt.set(q_925, "x", Rt.add(rt.at(g_924, 0), Rt.box(0.5))));
									Rt.drop(rt.set(q_925, "z", Rt.add(rt.at(g_924, 1), Rt.box(0.5))));
									Rt.drop(rt.set(q_925, "a", Rt.box(StrictMath.atan2((Rt.n(sz_921) - Rt.n(rt.get(q_925, "z"))), (Rt.n(sx_920) - Rt.n(rt.get(q_925, "x")))))));
									Rt.drop(rt.del(q_925, "y"));
								}
							}
						}
					}
					Rt.drop(add909_190(e, q_925));
				}
			}
		}
		return Rt.GO;
	}
	static Object place873889_192(S875 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		for (It i928 = rt.iter(rt.get(e.n_880, "fx")); i928.next(); ) {
			Object f_929 = i928.v;
			{
				Object m_931 = rt.at(f_929, 0);
				double x_932 = (e.x0_881 + (double) ((Rt.i32(rt.nat(f_929, 1)) & 15)));
				double z_933 = (e.z0_882 + (double) ((Rt.i32(rt.nat(f_929, 1)) >> 4)));
				if (Rt.truthy(rt.callM(rt.pattern(R4, "log$", ""), "test", m_931))) {
					{
						if (Rt.truthy(e.b_883)) {
							continue;
						}
					}
				}
				Object g_934 = (Object) null;
				for (It i938 = rt.iter(Rt.arr(Rt.arr(Rt.box(1), Rt.box(0)), Rt.arr(Rt.box((-1)), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box(1)), Rt.arr(Rt.box(0), Rt.box((-1))))); i938.next(); ) {
					Object q_939 = i938.v;
					if ((can1237_180(u3, e.T_876, Rt.add(Rt.box(x_932), rt.at(q_939, 0)), Rt.add(Rt.box(z_933), rt.at(q_939, 1))) && (Math.abs((Rt.n(highAt1221_90(u3, Rt.add(Rt.box(x_932), rt.at(q_939, 0)), Rt.add(Rt.box(z_933), rt.at(q_939, 1)))) - rt.nat(f_929, 2))) < 1.3))) {
						{
							g_934 = q_939;
							break;
						}
					}
				}
				if (!(Rt.truthy(g_934))) {
					continue;
				}
				boolean bed_935 = Rt.is(m_931, "bed");
				double a_936 = StrictMath.atan2((-rt.nat(g_934, 1)), (-rt.nat(g_934, 0)));
				if (bed_935) {
					{
						if (!(Rt.truthy(e.L_884))) {
							Rt.drop(rt.m_push(rt.get(e.P_879, "bed"), Rt.ob(H2954, "bed", Rt.box((x_932 + 0.5)), Rt.box((z_933 + 0.5)), Rt.add(rt.at(f_929, 2), Rt.box(0.56)), Rt.add(Rt.box(x_932), rt.at(g_934, 0)), Rt.add(Rt.box(z_933), rt.at(g_934, 1)), Rt.box(a_936), "sleep", "")));
						}
					}
				} else {
					Rt.drop(add909_190(e, Rt.ob(H2955, (Rt.truthy(rt.callM(rt.pattern(R4, "log$", ""), "test", m_931)) ? "tree" : m_931), Rt.add(Rt.add(Rt.box(x_932), rt.at(g_934, 0)), Rt.box(0.5)), Rt.add(Rt.add(Rt.box(z_933), rt.at(g_934, 1)), Rt.box(0.5)), Rt.box(a_936), "", "")));
				}
			}
		}
		if ((Rt.truthy(rt.len(rt.get(e.P_879, "seat"))) || Rt.truthy(rt.len(rt.get(e.P_879, "bed"))))) {
			{
				S942 s942 = new S942(e);
				s942.no_943 = Rt.ob();
				for (It i945 = rt.iter(rt.m_concat(rt.get(e.P_879, "seat"), rt.get(e.P_879, "bed"))); i945.next(); ) {
					Object q_946 = i945.v;
					{
						Rt.drop(rt.nput(s942.no_943, (Math.floor(Rt.n(rt.get(q_946, "x"))) + (Math.floor(Rt.n(rt.get(q_946, "z"))) * 1536.0)), (double) (1)));
						if ((rt.get(q_946, "cx") != Rt.U)) {
							Rt.drop(rt.nput(s942.no_943, Rt.add(rt.get(q_946, "cx"), Rt.box((Rt.n(rt.get(q_946, "cz")) * 1536.0))), (double) (1)));
						}
					}
				}
				Object f_944 = rt.m_filter(rt.get(e.P_879, "ins"), new Fn(s942, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous948_193((S942) f, a))));
				if ((rt.nlen(f_944) > 3.0)) {
					Rt.drop(rt.set(e.P_879, "ins", f_944));
				}
			}
		}
		return e.P_879;
	}
	static Object place873_186(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S875 s875 = new S875(e);
		s875.T_876 = p0;
		s875.i_877 = p1;
		Object q878 = place873878_187(s875);
		if (q878 != Rt.GO) return q878;
		place873888_191(s875);
		Object q889 = place873889_192(s875);
		if (q889 != Rt.GO) return q889;
		return Rt.U;
	}
	static Object near895_189(S875 e, double p0, double p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		double x_898 = p0;
		double z_899 = p1;
		Object g_900 = (Object) null;
		double d_901 = 9.0;
		{
			int v_903 = (-1);
			for (; ((double) (v_903) < 2.0); Rt.drop((v_903++))) {
				{
					int u_905 = (-1);
					for (; ((double) (u_905) < 2.0); Rt.drop((u_905++))) {
						if (can1237_180(u3, e.T_876, Rt.box((x_898 + (double) (u_905))), Rt.box((z_899 + (double) (v_903))))) {
							{
								double q_907 = (Math.abs((double) (u_905)) + Math.abs((double) (v_903)));
								if ((q_907 < d_901)) {
									{
										d_901 = q_907;
										g_900 = Rt.arr(Rt.box((x_898 + (double) (u_905))), Rt.box((z_899 + (double) (v_903))));
									}
								}
							}
						}
					}
				}
			}
		}
		return g_900;
	}
	static Object add909_190(S875 e, Object p0) {
		final Rt rt = e.rt;
		Object s_912 = p0;
		if ((Rt.is(rt.get(s_912, "k"), "bed") || Rt.is(rt.get(s_912, "pose"), "sleep"))) {
			Rt.drop(rt.m_push(rt.get(e.P_879, "bed"), s_912));
		} else {
			if (((((Rt.is(rt.get(s_912, "k"), "seat") || Rt.is(rt.get(s_912, "k"), "bench")) || Rt.is(rt.get(s_912, "k"), "sit")) || Rt.is(rt.get(s_912, "k"), "drink")) || Rt.is(rt.get(s_912, "pose"), "sit"))) {
				Rt.drop(rt.m_push(rt.get(e.P_879, "seat"), s_912));
			} else {
				if (!(Rt.truthy(rt.at(e.taken_887, (Math.floor(Rt.n(rt.get(s_912, "x"))) + (Math.floor(Rt.n(rt.get(s_912, "z"))) * 1536.0)))))) {
					{
						Rt.drop(rt.nput(e.taken_887, (Math.floor(Rt.n(rt.get(s_912, "x"))) + (Math.floor(Rt.n(rt.get(s_912, "z"))) * 1536.0)), (double) (1)));
						Rt.drop(rt.m_push(rt.get(e.P_879, "spots"), s_912));
					}
				}
			}
		}
		return Rt.U;
	}
	static boolean anonymous948_193(S942 e, Object p0) {
		final Rt rt = e.rt;
		Object c_951 = p0;
		return !(Rt.truthy(rt.at(e.no_943, Rt.add(rt.at(c_951, 0), Rt.box((rt.nat(c_951, 1) * 1536.0))))));
	}
	static Object ask952_195(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		boolean t2956 = false; Object t2957 = Rt.U; Object t2958 = Rt.U; Object t2959 = Rt.U; Object t2960 = Rt.U; boolean t2961 = false; Object t2962 = Rt.U; Object t2963 = Rt.U;
		Object i_955 = p0;
		Object b_956 = p1;
		try {
			{
				if (Rt.is(rt.get(b_956, "k"), "house")) {
					{
						Object Q_959 = (!Rt.is(rt.typeofGlob("House"), "undefined") ? rt.glob("House") : (Rt.truthy((t2957 = ((t2956 = !Rt.is(rt.typeofGlob("window"), "undefined")) ? rt.get(rt.glob("window"), "House") : Rt.box(t2956)))) ? t2957 : rt.get(e.Life_178, "House")));
						if (((Rt.truthy(Q_959) && Rt.truthy(rt.get(Q_959, "facts"))) && Rt.truthy(e.City_43))) {
							{
								Object f_961 = rt.callM(Q_959, "facts", rt.callM(e.City_43, "plot", i_955), (Rt.truthy((t2958 = rt.get(e.S_44, "homes"))) ? rt.at(rt.get(e.S_44, "homes"), rt.get(b_956, "id")) : t2958), rt.callM(e.City_43, "now"));
								return (Rt.truthy((t2960 = (Rt.truthy((t2959 = f_961)) ? rt.get(f_961, "spots") : t2959))) ? t2960 : (Object) null);
							}
						}
					}
				} else {
					{
						Object Q_963 = (!Rt.is(rt.typeofGlob("Works"), "undefined") ? rt.glob("Works") : (Rt.truthy((t2962 = ((t2961 = !Rt.is(rt.typeofGlob("window"), "undefined")) ? rt.get(rt.glob("window"), "Works") : Rt.box(t2961)))) ? t2962 : rt.get(e.Life_178, "Works")));
						if (((Rt.truthy(Q_963) && Rt.truthy(rt.get(Q_963, "at"))) && Rt.truthy(e.City_43))) {
							{
								Object o_965 = Rt.arr();
								for (It i966 = rt.iter((Rt.truthy((t2963 = rt.m_at(Q_963, e.Sim_42, i_955))) ? t2963 : Rt.arr())); i966.next(); ) {
									Object e_967 = i966.v;
									{
										Object r_969 = rt.callM(Q_963, "build", rt.get(e_967, "kind"), rt.callM(e.City_43, "plot", i_955), rt.get(e_967, "facts"));
										if ((Rt.truthy(r_969) && Rt.truthy(rt.get(r_969, "spots")))) {
											for (It i970 = rt.iter(rt.get(r_969, "spots")); i970.next(); ) {
												Object s_971 = i970.v;
												Rt.drop(rt.m_push(o_965, s_971));
											}
										}
									}
								}
								return (Rt.truthy(rt.len(o_965)) ? o_965 : (Object) null);
							}
						}
					}
				}
			}
		} catch (RuntimeException | StackOverflowError x972) {
			Object e_973 = Rt.U;
			Rt.drop((e_973 = rt.caught(x972)));
			{
			}
		}
		return (Object) null;
	}
	static Object kinds975_197(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t2964 = Rt.U; Object t2965 = Rt.U;
		Object T_978 = p0;
		if (Rt.truthy(rt.get(T_978, "kinds"))) {
			return rt.get(T_978, "kinds");
		}
		Object K_979 = rt.set(T_978, "kinds", Rt.ob());
		for (It i980 = rt.iter((Rt.truthy((t2964 = rt.at(e.blOf_84, rt.get(T_978, "id")))) ? t2964 : Rt.arr())); i980.next(); ) {
			Object i_981 = i980.v;
			{
				if (!(Rt.truthy(rt.at(rt.get(T_978, "has"), i_981)))) {
					continue;
				}
				Object k_983 = rt.get(rt.at(rt.get(e.S_44, "bl"), i_981), "k");
				Rt.drop(rt.m_push(rt.put(K_979, k_983, (Rt.truthy((t2965 = rt.at(K_979, k_983))) ? t2965 : Rt.arr())), i_981));
			}
		}
		{
			final Object o984 = K_979;
			for (String i984 : rt.keysIn(o984)) {
				if (!rt.still(o984, i984)) continue;
				Object k_985 = i984;
				Rt.drop(rt.m_sort(rt.at(K_979, k_985), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous986_197((S3) f, a, b)))));
			}
		}
		return K_979;
	}
	static double anonymous986_197(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_989 = p0;
		Object b_990 = p1;
		return (Rt.n(a_989) - Rt.n(b_990));
	}
	static Object centres991_201(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object T_994 = p0;
		Object i_995 = p1;
		Object o_996 = rt.at(rt.get(T_994, "cen"), i_995);
		if (Rt.truthy(o_996)) {
			return o_996;
		}
		o_996 = rt.put(rt.get(T_994, "cen"), i_995, Rt.arr());
		double tx_997 = (Rt.n(i_995) % (double) (e.W_37));
		int tz_998 = (Rt.i32((Rt.n(i_995) / (double) (e.W_37))) | 0);
		double cx_999 = ((tx_997 * 16.0) + (double) (8));
		double cz_1000 = (((double) (tz_998) * 16.0) + (double) (8));
		Object c_1001 = Rt.arr();
		Object b_1002 = rt.at(rt.get(e.S_44, "bl"), i_995);
		{
			int r_1004 = 0;
			for (; ((double) (r_1004) < 2.0); Rt.drop((r_1004++))) {
				{
					{
						double v_1007 = (-(double) (r_1004));
						for (; (v_1007 <= (double) (r_1004)); Rt.drop((v_1007++))) {
							{
								double u_1009 = (-(double) (r_1004));
								for (; (u_1009 <= (double) (r_1004)); Rt.drop((u_1009++))) {
									{
										if ((Math.max(Math.abs(u_1009), Math.abs(v_1007)) != r_1004)) {
											continue;
										}
										double j_1011 = ((tx_997 + u_1009) + (((double) (tz_998) + v_1007) * (double) (e.W_37)));
										Object B_1012 = rt.at(rt.get(e.S_44, "bl"), j_1011);
										if ((!(Rt.truthy(rt.at(rt.get(T_994, "has"), j_1011))) || ((((r_1004) != 0) && Rt.truthy(B_1012)) && Rt.is(rt.get(B_1012, "k"), "house")))) {
											continue;
										}
										double x0_1013 = ((tx_997 + u_1009) * 16.0);
										double z0_1014 = (((double) (tz_998) + v_1007) * 16.0);
										{
											int z_1016 = 1;
											for (; ((double) (z_1016) < 15.0); Rt.drop((z_1016++))) {
												{
													int x_1018 = 1;
													for (; ((double) (x_1018) < 15.0); Rt.drop((x_1018++))) {
														if (flat1031_205(e, T_994, (x0_1013 + (double) (x_1018)), (z0_1014 + (double) (z_1016)), 1)) {
															Rt.drop(rt.m_push(c_1001, Rt.arr(Rt.box((Num.hypot(((x0_1013 + (double) (x_1018)) - cx_999), ((z0_1014 + (double) (z_1016)) - cz_1000)) + (double) ((Rt.truthy(roofAt1227_91(e, Rt.box((x0_1013 + (double) (x_1018))), Rt.box((z0_1014 + (double) (z_1016))))) ? ((Rt.truthy(b_1002) && Rt.is(rt.get(b_1002, "k"), "tavern")) ? (-20) : 14) : 0)))), Rt.box((x0_1013 + (double) (x_1018))), Rt.box((z0_1014 + (double) (z_1016))))));
														}
													}
												}
											}
										}
									}
								}
							}
						}
					}
					if ((rt.nlen(c_1001) > 200.0)) {
						break;
					}
				}
			}
		}
		Rt.drop(rt.m_sort(c_1001, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1019_204((S3) f, a, b)))));
		for (It i1024 = rt.iter(c_1001); i1024.next(); ) {
			Object q_1025 = i1024.v;
			{
				boolean ok_1027 = true;
				for (It i1028 = rt.iter(o_996); i1028.next(); ) {
					Object k_1029 = i1028.v;
					if (((Math.abs((rt.nat(k_1029, 0) - rt.nat(q_1025, 1))) < 4.0) && (Math.abs((rt.nat(k_1029, 1) - rt.nat(q_1025, 2))) < 4.0))) {
						{
							ok_1027 = false;
							break;
						}
					}
				}
				if (ok_1027) {
					Rt.drop(rt.m_push(o_996, Rt.arr(rt.at(q_1025, 1), rt.at(q_1025, 2))));
				}
				if ((rt.nlen(o_996) > 23.0)) {
					break;
				}
			}
		}
		return o_996;
	}
	static double anonymous1019_204(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t2966 = 0; double t2967 = 0;
		Object p_1022 = p0;
		Object q_1023 = p1;
		return (Rt.truthy((t2967 = (Rt.truthy((t2966 = (rt.nat(p_1022, 0) - rt.nat(q_1023, 0)))) ? t2966 : (rt.nat(p_1022, 1) - rt.nat(q_1023, 1))))) ? t2967 : (rt.nat(p_1022, 2) - rt.nat(q_1023, 2)));
	}
	static boolean flat1031_205(S3 e, Object p0, double p1, double p2, int p3) {
		final Rt rt = e.rt;
		Object T_1034 = p0;
		double x_1035 = p1;
		double z_1036 = p2;
		int r_1037 = p3;
		if (!(can1237_180(e, T_1034, Rt.box(x_1035), Rt.box(z_1036)))) {
			return false;
		}
		Object h_1038 = highAt1221_90(e, Rt.box(x_1035), Rt.box(z_1036));
		{
			double v_1040 = (-(double) (r_1037));
			for (; (v_1040 <= (double) (r_1037)); Rt.drop((v_1040++))) {
				{
					double u_1042 = (-(double) (r_1037));
					for (; (u_1042 <= (double) (r_1037)); Rt.drop((u_1042++))) {
						if ((((Rt.n(costAt1215_89(e, Rt.box((x_1035 + u_1042)), Rt.box((z_1036 + v_1040)))) % 9.0) == 0) || (Math.abs((Rt.n(highAt1221_90(e, Rt.box((x_1035 + u_1042)), Rt.box((z_1036 + v_1040)))) - Rt.n(h_1038))) > 0.6))) {
							return false;
						}
					}
				}
			}
		}
		return true;
	}
	static Object stage1043_207(S3 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		S1045 s1045 = new S1045(e);
		Object T_1046 = p0;
		Object i_1047 = p1;
		Object n_1048 = p2;
		Object inside_1049 = p3;
		Object key_1050 = Rt.cat(i_1047, "r", Rt.str((double) ((Rt.truthy(inside_1049) ? 1 : 0))));
		Object old_1051 = rt.at(rt.get(T_1046, "cen"), key_1050);
		if ((Rt.truthy(old_1051) && Rt.ge(rt.get(old_1051, "want"), n_1048))) {
			return old_1051;
		}
		Object C_1052 = centres991_201(e, T_1046, i_1047);
		s1045.c_1053 = rt.at(C_1052, 0);
		double best_1054 = (double) ((-1));
		{
			int k_1063 = 0;
			for (; ((double) (k_1063) < Math.min(rt.nlen(C_1052), 10.0)); Rt.drop((k_1063++))) {
				{
					double s_1065 = 0.0;
					{
						int v_1067 = (-5);
						for (; ((double) (v_1067) < 6.0); Rt.drop((v_1067++))) {
							{
								int u_1069 = (-5);
								for (; ((double) (u_1069) < 6.0); Rt.drop((u_1069++))) {
									if ((can1237_180(e, T_1046, Rt.add(rt.at(rt.at(C_1052, k_1063), 0), Rt.box(u_1069)), Rt.add(rt.at(rt.at(C_1052, k_1063), 1), Rt.box(v_1067))) && (Math.abs((Rt.n(highAt1221_90(e, Rt.add(rt.at(rt.at(C_1052, k_1063), 0), Rt.box(u_1069)), Rt.add(rt.at(rt.at(C_1052, k_1063), 1), Rt.box(v_1067)))) - Rt.n(highAt1221_90(e, rt.at(rt.at(C_1052, k_1063), 0), rt.at(rt.at(C_1052, k_1063), 1))))) < 1.1))) {
										Rt.drop((s_1065++));
									}
								}
							}
						}
					}
					Rt.drop((s_1065 = (s_1065 - ((double) (k_1063) * 2.0))));
					if ((s_1065 > best_1054)) {
						{
							best_1054 = s_1065;
							s1045.c_1053 = rt.at(C_1052, k_1063);
						}
					}
				}
			}
		}
		if (!(Rt.truthy(s1045.c_1053))) {
			return rt.put(rt.get(T_1046, "cen"), key_1050, Rt.ob(H2968, Rt.box(1000000000), (Object) null, Rt.arr()));
		}
		Object seen_1055 = Rt.ob();
		Object q_1056 = Rt.arr(s1045.c_1053);
		Object cells_1057 = Rt.arr();
		Rt.drop(rt.nput(seen_1055, Rt.add(rt.at(s1045.c_1053, 0), Rt.box((rt.nat(s1045.c_1053, 1) * 1536.0))), (double) (1)));
		while ((Rt.truthy(rt.len(q_1056)) && (rt.nlen(cells_1057) < 700.0))) {
			{
				Object p_1072 = rt.m_shift(q_1056);
				Rt.drop(rt.m_push(cells_1057, p_1072));
				for (It i1073 = rt.iter(Rt.arr(Rt.arr(Rt.box(1), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box(1)), Rt.arr(Rt.box((-1)), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box((-1))))); i1073.next(); ) {
					Object d_1074 = i1073.v;
					{
						Object x_1076 = Rt.add(rt.at(p_1072, 0), rt.at(d_1074, 0));
						Object z_1077 = Rt.add(rt.at(p_1072, 1), rt.at(d_1074, 1));
						Object k_1078 = Rt.add(x_1076, Rt.box((Rt.n(z_1077) * 1536.0)));
						if (((((Rt.truthy(rt.at(seen_1055, k_1078)) || !(can1237_180(e, T_1046, x_1076, z_1077))) || Rt.same(costAt1215_89(e, x_1076, z_1077), 9)) || (Math.abs((Rt.n(highAt1221_90(e, x_1076, z_1077)) - Rt.n(highAt1221_90(e, rt.at(p_1072, 0), rt.at(p_1072, 1))))) > 1.1)) || !Rt.same(roofAt1227_91(e, x_1076, z_1077), roofAt1227_91(e, rt.at(s1045.c_1053, 0), rt.at(s1045.c_1053, 1))))) {
							continue;
						}
						Rt.drop(rt.nput(seen_1055, k_1078, (double) (1)));
						Rt.drop(rt.m_push(q_1056, Rt.arr(x_1076, z_1077)));
					}
				}
			}
		}
		double bx_1058 = 0.0;
		double bz_1059 = 0.0;
		for (It i1079 = rt.iter(cells_1057); i1079.next(); ) {
			Object p_1080 = i1079.v;
			{
				double d_1082 = Num.hypot((rt.nat(p_1080, 0) - rt.nat(s1045.c_1053, 0)), (rt.nat(p_1080, 1) - rt.nat(s1045.c_1053, 1)));
				if (((d_1082 > 1.9) && (d_1082 < 9.0))) {
					{
						Rt.drop((bx_1058 = (bx_1058 + ((rt.nat(p_1080, 0) - rt.nat(s1045.c_1053, 0)) / d_1082))));
						Rt.drop((bz_1059 = (bz_1059 + ((rt.nat(p_1080, 1) - rt.nat(s1045.c_1053, 1)) / d_1082))));
					}
				}
			}
		}
		double a_1060 = StrictMath.atan2(bz_1059, bx_1058);
		Object l_1061 = Rt.arr();
		for (It i1084 = rt.iter(cells_1057); i1084.next(); ) {
			Object p_1085 = i1084.v;
			{
				double dx_1087 = (rt.nat(p_1085, 0) - rt.nat(s1045.c_1053, 0));
				double dz_1088 = (rt.nat(p_1085, 1) - rt.nat(s1045.c_1053, 1));
				double d_1089 = Num.hypot(dx_1087, dz_1088);
				if (((d_1089 < 2.0) || (d_1089 > 13.0))) {
					continue;
				}
				double t_1090 = Math.abs((StrictMath.atan2(dz_1088, dx_1087) - a_1060));
				if ((t_1090 > Rt.n(Rt.box(Math.PI)))) {
					t_1090 = (e.TAU_41 - t_1090);
				}
				if (((t_1090 > 1.35) || Rt.truthy((Rt.n(Rt.add(rt.at(p_1085, 0), rt.at(p_1085, 1))) % 2.0)))) {
					continue;
				}
				Rt.drop(rt.m_push(l_1061, Rt.arr(Rt.box((d_1089 + t_1090)), rt.at(p_1085, 0), rt.at(p_1085, 1))));
			}
		}
		Rt.drop(rt.m_sort(l_1061, new Fn(s1045, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1091_211((S1045) f, a, b)))));
		return rt.put(rt.get(T_1046, "cen"), key_1050, Rt.ob(H2968, Rt.box(Math.max(Rt.n(n_1048), (double) ((Rt.truthy(rt.len(l_1061)) ? 1000000000 : 0)))), Rt.ob(H2970, Rt.add(rt.at(s1045.c_1053, 0), Rt.box(0.5)), Rt.add(rt.at(s1045.c_1053, 1), Rt.box(0.5)), Rt.box(a_1060)), rt.m_map(rt.m_slice(l_1061, Rt.box(0), Rt.box(90)), new Fn(s1045, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1096_212((S1045) f, a)))));
	}
	static double anonymous1091_211(S1045 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t2971 = 0; double t2972 = 0;
		Object p_1094 = p0;
		Object q_1095 = p1;
		return (Rt.truthy((t2972 = (Rt.truthy((t2971 = (rt.nat(p_1094, 0) - rt.nat(q_1095, 0)))) ? t2971 : (rt.nat(p_1094, 1) - rt.nat(q_1095, 1))))) ? t2972 : (rt.nat(p_1094, 2) - rt.nat(q_1095, 2)));
	}
	static Object anonymous1096_212(S1045 e, Object p0) {
		final Rt rt = e.rt;
		Object p_1099 = p0;
		return Rt.ob(H2970, Rt.add(rt.at(p_1099, 1), Rt.box(0.5)), Rt.add(rt.at(p_1099, 2), Rt.box(0.5)), Rt.box(StrictMath.atan2((rt.nat(e.c_1053, 1) - rt.nat(p_1099, 2)), (rt.nat(e.c_1053, 0) - rt.nat(p_1099, 1)))));
	}
	static Object seat1100_214(S3 e, Object p0, double p1, Object p2) {
		final Rt rt = e.rt;
		Object ids_1103 = p0;
		double n_1104 = p1;
		Object salt_1105 = p2;
		Object o_1106 = Rt.ob();
		Object used_1107 = Rt.ob();
		for (It i1113 = rt.iter(rt.m_sort(rt.m_slice(ids_1103), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1108_214((S3) f, a, b))))); i1113.next(); ) {
			Object id_1114 = i1113.v;
			{
				double k_1116 = (hash1119_20(e, id_1114, salt_1105, 9.0) % n_1104);
				int g_1117 = 0;
				while ((Rt.truthy(rt.at(used_1107, k_1116)) && ((double) ((g_1117++)) < n_1104))) {
					k_1116 = ((k_1116 + (double) (1)) % n_1104);
				}
				if (((double) (g_1117) >= n_1104)) {
					{
						Rt.drop(rt.nput(o_1106, id_1114, (double) ((-1))));
						continue;
					}
				}
				Rt.drop(rt.nput(used_1107, k_1116, (double) (1)));
				Rt.drop(rt.nput(o_1106, id_1114, k_1116));
			}
		}
		return o_1106;
	}
	static double anonymous1108_214(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_1111 = p0;
		Object b_1112 = p1;
		return (Rt.n(a_1111) - Rt.n(b_1112));
	}
	static double hash1119_20(S3 e, Object p0, Object p1, double p2) {
		final Rt rt = e.rt;
		Object a_1122 = p0;
		Object b_1123 = p1;
		double c_1124 = p2;
		int h_1125 = ((((Rt.i32(Rt.n(a_1122)) | 0) * Rt.i32(2654435761.0)) ^ (Rt.i32(((double) ((Rt.i32(Rt.n(b_1123)) | 0)) + (double) (77))) * Rt.i32(2246822507.0))) ^ (Rt.i32(((double) ((Rt.i32(c_1124) | 0)) + (double) (5))) * Rt.i32(3266489909.0)));
		Rt.drop((h_1125 = (h_1125 ^ (h_1125 >>> 15))));
		h_1125 = (h_1125 * 739982445);
		Rt.drop((h_1125 = (h_1125 ^ (h_1125 >>> 13))));
		h_1125 = (h_1125 * 695872825);
		return Rt.u32((h_1125 ^ (h_1125 >>> 16)) >>> 0);
	}
	static double r011126_21(S3 e, Object p0, Object p1, int p2) {
		final Rt rt = e.rt;
		Object a_1129 = p0;
		Object b_1130 = p1;
		int c_1131 = p2;
		return (hash1119_20(e, a_1129, b_1130, (double) (c_1131)) / 4294967296.0);
	}
	static int str1132_22(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object s_1135 = p0;
		int h_1136 = 7;
		{
			int i_1138 = 0;
			for (; ((double) (i_1138) < rt.nlen(s_1135)); Rt.drop((i_1138++))) {
				h_1136 = (Rt.i32(((double) ((h_1136 * 31)) + rt.m_charCodeAt(s_1135, Rt.box(i_1138)))) | 0);
			}
		}
		return h_1136;
	}
	static double clamp1139_23(S3 e, double p0, int p1, int p2) {
		final Rt rt = e.rt;
		double v_1142 = p0;
		int a_1143 = p1;
		int b_1144 = p2;
		return ((v_1142 < (double) (a_1143)) ? (double) (a_1143) : ((v_1142 > (double) (b_1144)) ? (double) (b_1144) : v_1142));
	}
	static Object cap1145_24(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object s_1148 = p0;
		return (Rt.truthy(s_1148) ? Rt.add(rt.m_toUpperCase(rt.at(s_1148, 0)), rt.m_slice(s_1148, Rt.box(1))) : s_1148);
	}
	static Object who1149_25(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object id_1152 = p0;
		return rt.m_get(rt.callM(e.Sim_42, "idx"), id_1152);
	}
	static Object nameOf1153_25(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object id_1156 = p0;
		Object p_1157 = who1149_25(e, id_1156);
		Object d_1158 = rt.at(rt.get(e.S_44, "dead"), id_1156);
		return (Rt.truthy(p_1157) ? rt.get(p_1157, "n") : (Rt.truthy(d_1158) ? rt.get(d_1158, "n") : ""));
	}
	static double year1159_26(S3 e) {
		final Rt rt = e.rt;
		return (Math.floor((Rt.n(rt.get(e.S_44, "m")) / 12.0)) + (double) (1));
	}
	static double ageOf1162_26(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_1165 = p0;
		return ((Rt.n(rt.get(e.S_44, "m")) - Rt.n(rt.get(p_1165, "b"))) / 12.0);
	}
	static double season1166_26(S3 e) {
		final Rt rt = e.rt;
		return Math.floor(((Rt.n(rt.get(e.S_44, "m")) % 12.0) / 3.0));
	}
	static Object opin1169_27(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_1172 = p0;
		Object id_1173 = p1;
		Object o_1174 = rt.get(a_1172, "op");
		if (Rt.truthy(o_1174)) {
			{
				double i_1176 = 0.0;
				for (; (i_1176 < rt.nlen(o_1174)); Rt.drop((i_1176 = (i_1176 + (double) (2))))) {
					if (Rt.same(rt.at(o_1174, i_1176), id_1173)) {
						return rt.at(o_1174, (i_1176 + (double) (1)));
					}
				}
			}
		}
		return Rt.box(0);
	}
	static boolean kin1177_28(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t2974 = Rt.U; Object t2975 = Rt.U;
		Object a_1180 = p0;
		Object b_1181 = p1;
		Object A_1182 = rt.m_concat(Rt.arr(rt.get(a_1180, "id"), rt.get(a_1180, "mo"), rt.get(a_1180, "fa")), (Rt.truthy((t2974 = rt.get(a_1180, "gp"))) ? t2974 : Rt.arr()));
		Object B_1183 = rt.m_concat(Rt.arr(rt.get(b_1181, "id"), rt.get(b_1181, "mo"), rt.get(b_1181, "fa")), (Rt.truthy((t2975 = rt.get(b_1181, "gp"))) ? t2975 : Rt.arr()));
		for (It i1184 = rt.iter(A_1182); i1184.next(); ) {
			Object x_1185 = i1184.v;
			if ((Rt.truthy(x_1185) && (rt.m_indexOf(B_1183, x_1185) >= 0.0))) {
				return true;
			}
		}
		return false;
	}
	static Object dayLen1186_31(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object tm_1189 = p0;
		return ((Rt.truthy(tm_1189) && (Rt.n(rt.get(tm_1189, "day")) > 0.0)) ? rt.get(tm_1189, "day") : Rt.box(1200));
	}
	static double hours1190_32(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t2976 = Rt.U;
		Object tm_1193 = p0;
		return (((Rt.nOr((Rt.truthy((t2976 = tm_1193)) ? rt.get(tm_1193, "clock") : t2976), 0.0) / Rt.n(dayLen1186_31(e, tm_1193))) * 24.0) + (double) (6));
	}
	static double hour1194_33(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object tm_1197 = p0;
		return (((hours1190_32(e, tm_1197) % 24.0) + (double) (24)) % 24.0);
	}
	static double dayOf1198_34(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object tm_1201 = p0;
		return Math.floor(((hours1190_32(e, tm_1201) - 3.0) / 24.0));
	}
	static int seed1202_35(S3 e) {
		final Rt rt = e.rt;
		return (Rt.truthy(e.S_44) ? (Rt.i32(Rt.n(rt.get(e.S_44, "seed"))) | 0) : 1);
	}
	static boolean wetAt1205_36(S3 e, double p0, double p1) {
		final Rt rt = e.rt;
		double D_1208 = p0;
		double h_1209 = p1;
		return (r011126_21(e, Rt.box(((D_1208 * 4.0) + Math.floor(((h_1209 - 3.0) / 6.0)))), Rt.box(91), seed1202_35(e)) < 0.24);
	}
	static Object at1210_88(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_1213 = p0;
		Object bz_1214 = p1;
		return (((((Rt.n(bx_1213) < 0.0) || (Rt.n(bz_1214) < 0.0)) || (Rt.n(bx_1213) > 1535.0)) || (Rt.n(bz_1214) > 1535.0)) ? (Object) null : rt.at(e.tiles_68, ((double) ((Rt.i32(Rt.n(bx_1213)) >> 4)) + ((double) ((Rt.i32(Rt.n(bz_1214)) >> 4)) * (double) (e.W_37)))));
	}
	static Object costAt1215_89(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_1218 = p0;
		Object bz_1219 = p1;
		Object n_1220 = at1210_88(e, bx_1218, bz_1219);
		return (Rt.truthy(n_1220) ? rt.at(rt.get(n_1220, "c"), ((double) ((Rt.i32(Rt.n(bx_1218)) & 15)) + ((double) ((Rt.i32(Rt.n(bz_1219)) & 15)) * 16.0))) : Rt.box(0));
	}
	static Object highAt1221_90(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_1224 = p0;
		Object bz_1225 = p1;
		Object n_1226 = at1210_88(e, bx_1224, bz_1225);
		return (Rt.truthy(n_1226) ? rt.at(rt.get(n_1226, "h"), ((double) ((Rt.i32(Rt.n(bx_1224)) & 15)) + ((double) ((Rt.i32(Rt.n(bz_1225)) & 15)) * 16.0))) : Rt.box(0));
	}
	static Object roofAt1227_91(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_1230 = p0;
		Object bz_1231 = p1;
		Object n_1232 = at1210_88(e, bx_1230, bz_1231);
		return (Rt.truthy(n_1232) ? rt.at(rt.get(n_1232, "rf"), ((double) ((Rt.i32(Rt.n(bx_1230)) & 15)) + ((double) ((Rt.i32(Rt.n(bz_1231)) & 15)) * 16.0))) : Rt.box(0));
	}
	static Object known1233_155(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object id_1236 = p0;
		return ((Rt.truthy(id_1236) && (rt.at(rt.get(e.S_44, "evy"), id_1236) != Rt.U)) ? id_1236 : Rt.box(0));
	}
	static boolean can1237_180(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object T_1240 = p0;
		Object x_1241 = p1;
		Object z_1242 = p2;
		double i_1243 = ((double) ((Rt.i32(Rt.n(x_1241)) >> 4)) + ((double) ((Rt.i32(Rt.n(z_1242)) >> 4)) * (double) (e.W_37)));
		Object n_1244 = rt.at(e.tiles_68, i_1243);
		if ((!(Rt.truthy(n_1244)) || !(Rt.truthy(rt.at(rt.get(T_1240, "has"), i_1243))))) {
			return false;
		}
		Object l_1245 = rt.at(rt.get(n_1244, "lab"), ((double) ((Rt.i32(Rt.n(x_1241)) & 15)) + ((double) ((Rt.i32(Rt.n(z_1242)) & 15)) * 16.0)));
		return ((Rt.n(l_1245) > 0.0) && Rt.same(rt.at(rt.get(T_1240, "main"), Rt.add(Rt.box((i_1243 * 256.0)), l_1245)), 1));
	}
	static Object towards1246_182(S3 e, double p0, double p1, double p2, double p3) {
		final Rt rt = e.rt;
		double x_1249 = p0;
		double z_1250 = p1;
		double cx_1251 = p2;
		double cz_1252 = p3;
		Object b_1253 = (Object) null;
		double bd_1254 = 9.0;
		{
			int d_1256 = 0;
			for (; ((double) (d_1256) < 4.0); Rt.drop((d_1256++))) {
				{
					int u_1258 = ((d_1256 == 0) ? 1 : ((d_1256 == 2) ? (-1) : 0));
					int v_1259 = ((d_1256 == 1) ? 1 : ((d_1256 == 3) ? (-1) : 0));
					if (!(Rt.truthy(costAt1215_89(e, Rt.box((x_1249 + (double) (u_1258))), Rt.box((z_1250 + (double) (v_1259))))))) {
						{
							double e_1261 = Num.hypot(((x_1249 + (double) (u_1258)) - cx_1251), ((z_1250 + (double) (v_1259)) - cz_1252));
							if ((e_1261 < bd_1254)) {
								{
									bd_1254 = e_1261;
									b_1253 = Rt.box((((double) (d_1256) * Rt.n(Rt.box(Math.PI))) / 2.0));
								}
							}
						}
					}
				}
			}
		}
		return ((b_1253 == null) ? Rt.box(StrictMath.atan2((cz_1252 - z_1250), (cx_1251 - x_1249))) : b_1253);
	}
	static Object one1263_198(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object T_1266 = p0;
		Object u_1267 = p1;
		Object ks_1268 = p2;
		Object K_1269 = kinds975_197(e, T_1266);
		for (It i1270 = rt.iter(ks_1268); i1270.next(); ) {
			Object k_1271 = i1270.v;
			{
				Object L_1273 = rt.at(K_1269, k_1271);
				if ((Rt.truthy(L_1273) && Rt.truthy(rt.len(L_1273)))) {
					return rt.at(L_1273, (hash1119_20(e, u_1267, Rt.box(3), 1.0) % rt.nlen(L_1273)));
				}
			}
		}
		return Rt.add(rt.get(rt.get(T_1266, "t"), "x"), Rt.box((Rt.n(rt.get(rt.get(T_1266, "t"), "y")) * (double) (e.W_37))));
	}
	static Object trade1274_252(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object T_1277 = p0;
		Object p_1278 = p1;
		if (Rt.truthy(rt.get(p_1278, "j"))) {
			return rt.get(p_1278, "j");
		}
		if ((Rt.same(rt.get(rt.get(T_1277, "t"), "ld"), rt.get(p_1278, "id")) && (Rt.n(rt.get(rt.get(T_1277, "t"), "pop")) > 7.0))) {
			return "lead";
		}
		Object K_1279 = kinds975_197(e, T_1277);
		Object o_1280 = Rt.arr(Rt.arr("farm", Rt.box((Rt.truthy(rt.get(K_1279, "farm")) ? 5 : 1))));
		if (Rt.truthy(rt.get(K_1279, "dock"))) {
			Rt.drop(rt.m_push(o_1280, Rt.arr("fish", Rt.box(1.6))));
		}
		if ((Rt.truthy(rt.get(K_1279, "mill")) || Rt.truthy(rt.get(K_1279, "watermill")))) {
			Rt.drop(rt.m_push(o_1280, Rt.arr("mill", Rt.box(0.9))));
		}
		if (Rt.truthy(rt.get(K_1279, "store"))) {
			Rt.drop(rt.m_push(o_1280, Rt.arr("store", Rt.box(0.5))));
		}
		if (Rt.truthy(rt.get(K_1279, "tavern"))) {
			Rt.drop(rt.m_push(o_1280, Rt.arr("tavern", Rt.box(0.8))));
		}
		Rt.drop(rt.m_push(o_1280, Rt.arr("craft", Rt.box(1.1)), Rt.arr("water", Rt.box(0.7)), Rt.arr("forage", Rt.box(0.8))));
		Object s_1281 = Rt.box(0);
		for (It i1282 = rt.iter(o_1280); i1282.next(); ) {
			Object q_1283 = i1282.v;
			Rt.drop((s_1281 = Rt.add(s_1281, rt.at(q_1283, 1))));
		}
		Rt.drop((s_1281 = Rt.box((Rt.n(s_1281) * r011126_21(e, rt.get(p_1278, "u"), Rt.box(5), 1)))));
		for (It i1284 = rt.iter(o_1280); i1284.next(); ) {
			Object q_1285 = i1284.v;
			{
				Rt.drop((s_1281 = Rt.box((Rt.n(s_1281) - rt.nat(q_1285, 1)))));
				if ((Rt.n(s_1281) <= 0.0)) {
					return rt.at(q_1285, 0);
				}
			}
		}
		return "farm";
	}
	static Object jobTile1287_253(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t2977 = Rt.U; Object t2978 = Rt.U;
		Object T_1290 = p0;
		Object p_1291 = p1;
		Object j_1292 = p2;
		Object t_1293 = rt.get(T_1290, "t");
		Object c_1294 = Rt.add(rt.get(t_1293, "x"), Rt.box((Rt.n(rt.get(t_1293, "y")) * (double) (e.W_37))));
		if (Rt.is(j_1292, "farm")) {
			return one1263_198(e, T_1290, rt.get(p_1291, "u"), Rt.arr("farm"));
		}
		if ((Rt.is(j_1292, "wood") || Rt.is(j_1292, "mine"))) {
			return ((rt.nat(rt.get(T_1290, "site"), j_1292) >= 0.0) ? rt.at(rt.get(T_1290, "site"), j_1292) : one1263_198(e, T_1290, rt.get(p_1291, "u"), Rt.arr("farm")));
		}
		if (Rt.is(j_1292, "craft")) {
			return (Rt.truthy(rt.at(rt.get(T_1290, "has"), rt.get(p_1291, "h"))) ? rt.get(p_1291, "h") : c_1294);
		}
		if (Rt.is(j_1292, "forage")) {
			return ((Rt.n(rt.get(rt.get(T_1290, "site"), "wood")) >= 0.0) ? rt.get(rt.get(T_1290, "site"), "wood") : c_1294);
		}
		if (Rt.is(j_1292, "build")) {
			{
				Object L_1296 = (Rt.truthy((t2977 = rt.at(e.blOf_84, rt.get(T_1290, "id")))) ? t2977 : Rt.arr());
				Object b_1297 = Rt.box((-1));
				Object d_1298 = Rt.box((-1));
				for (It i1299 = rt.iter(L_1296); i1299.next(); ) {
					Object i_1300 = i1299.v;
					{
						Object q_1302 = rt.at(rt.get(e.S_44, "bl"), i_1300);
						if (((((Rt.truthy(rt.at(rt.get(T_1290, "has"), i_1300)) && !Rt.is(rt.get(q_1302, "k"), "farm")) && !Rt.is(rt.get(q_1302, "k"), "well")) && Rt.gt(rt.get(q_1302, "d"), d_1298)) && ((rt.get(q_1302, "done") == Rt.U) ? ((Rt.n(rt.get(e.S_44, "m")) - Rt.n(rt.get(q_1302, "d"))) < 18.0) : (((Rt.n(rt.get(q_1302, "done")) - 1.0) * 12.0) > Rt.n(rt.get(e.S_44, "m")))))) {
							{
								d_1298 = rt.get(q_1302, "d");
								b_1297 = i_1300;
							}
						}
					}
				}
				return ((Rt.n(b_1297) >= 0.0) ? b_1297 : one1263_198(e, T_1290, Rt.add(rt.get(p_1291, "u"), Rt.box(e.dayTmp_119)), Rt.arr("house")));
			}
		}
		return rt.callN(e.one_95, Rt.args(rt.more(new Arr(Rt.many(T_1290, rt.get(p_1291, "u")), 2), (Rt.truthy((t2978 = rt.at(e.WHERE_99, j_1292))) ? t2978 : Rt.arr("well")))));
	}
	static Object bigNews1304_259(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t2979 = Rt.U;
		Object T_1307 = p0;
		Object tm_1308 = p1;
		double win_1309 = ((Rt.truthy(tm_1308) && Rt.truthy(rt.get(tm_1308, "month"))) ? clamp1139_23(e, Math.ceil((240.0 / Rt.n(rt.get(tm_1308, "month")))), 1, 12) : 4.0);
		Object ev_1310 = (Object) null;
		double bs_1311 = (double) ((-99));
		for (It i1312 = rt.iter((Rt.truthy((t2979 = rt.at(e.news_87, rt.get(T_1307, "id")))) ? t2979 : Rt.arr())); i1312.next(); ) {
			Object e_1313 = i1312.v;
			{
				double ago_1315 = (Rt.n(rt.get(e.S_44, "m")) - Rt.n(Rt.add(Rt.box(((Rt.n(rt.get(e_1313, "y")) - 1.0) * 12.0)), rt.get(e_1313, "m"))));
				if ((ago_1315 > win_1309)) {
					break;
				}
				if ((!Rt.same(rt.at(rt.get(e_1313, "T"), 0), rt.get(T_1307, "id")) || !(Rt.truthy(rt.at(e.MEET_117, rt.get(e_1313, "ty")))))) {
					continue;
				}
				double s_1316 = ((Rt.n(rt.get(e_1313, "i")) * 10.0) - ago_1315);
				if ((s_1316 > bs_1311)) {
					{
						bs_1311 = s_1316;
						ev_1310 = e_1313;
					}
				}
			}
		}
		return ev_1310;
	}
	static int daySig1318_260(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t2980 = Rt.U; Object t2981 = Rt.U;
		S1320 s1320 = new S1320(e);
		Object T_1321 = p0;
		Object tm_1322 = p1;
		Object t_1323 = rt.get(T_1321, "t");
		Object e_1324 = bigNews1304_259(e, T_1321, tm_1322);
		s1320.h_1325 = (Rt.i32(((((double) ((Rt.i32((Rt.truthy(e_1324) ? Rt.n(rt.get(e_1324, "id")) : 0.0)) * 31)) + season1166_26(e)) + ((double) ((Rt.i32(Rt.n(rt.get(t_1323, "ld"))) | 0)) * 17.0)) + ((double) ((Rt.i32(Rt.n(rt.get(t_1323, "f"))) | 0)) * 13.0))) | 0);
		for (It i1331 = rt.iter((Rt.truthy((t2980 = rt.at(e.folk_83, rt.get(T_1321, "id")))) ? t2980 : Rt.arr())); i1331.next(); ) {
			Object p_1332 = i1331.v;
			{
				double a_1334 = ageOf1162_26(e, p_1332);
				Rt.drop(mix1327_261(s1320, rt.get(p_1332, "id")));
				Rt.drop(mix1327_261(s1320, rt.get(p_1332, "h")));
				Rt.drop(mix1327_261(s1320, Rt.box((Rt.i32(Rt.n(rt.get(p_1332, "sp"))) | 0))));
				Rt.drop(mix1327_261(s1320, Rt.box((Rt.i32(Rt.n(rt.get(p_1332, "f"))) | 0))));
				Rt.drop(mix1327_261(s1320, Rt.box(str1132_22(e, rt.get(p_1332, "j")))));
				Rt.drop(mix1327_261(s1320, Rt.box(((a_1334 < 3.0) ? 0 : ((a_1334 < 6.0) ? 1 : ((a_1334 < 14.0) ? 2 : ((a_1334 < 18.0) ? 3 : ((a_1334 > 70.0) ? 6 : ((a_1334 > 66.0) ? 5 : 4)))))))));
			}
		}
		for (It i1335 = rt.iter((Rt.truthy((t2981 = rt.at(e.blOf_84, rt.get(T_1321, "id")))) ? t2981 : Rt.arr())); i1335.next(); ) {
			Object i_1336 = i1335.v;
			{
				Object b_1338 = rt.at(rt.get(e.S_44, "bl"), i_1336);
				Rt.drop(mix1327_261(s1320, i_1336));
				Rt.drop(mix1327_261(s1320, rt.get(b_1338, "id")));
				if ((rt.get(b_1338, "done") != Rt.U)) {
					Rt.drop(mix1327_261(s1320, Rt.box(((((Rt.n(rt.get(b_1338, "done")) - 1.0) * 12.0) > Rt.n(rt.get(e.S_44, "m"))) ? 1 : 0))));
				}
			}
		}
		return s1320.h_1325;
	}
	static Object mix1327_261(S1320 e, Object p0) {
		final Rt rt = e.rt;
		Object v_1330 = p0;
		e.h_1325 = ((e.h_1325 ^ Rt.i32(Rt.n(v_1330))) * 1540483477);
		Rt.drop((e.h_1325 = (e.h_1325 ^ (e.h_1325 >>> 15))));
		return Rt.U;
	}
	static Object arrange13391345_264(S1341 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t2982 = Rt.U; Object t2985 = Rt.U; Object t2986 = Rt.U; Object t2987 = Rt.U; Object t2988 = Rt.U; Object t2990 = Rt.U;
		u3.dayTmp_119 = e.D_1343;
		Object t_1346 = rt.get(e.T_1342, "t");
		Object R_1347 = (Rt.truthy((t2982 = rt.at(u3.folk_83, rt.get(e.T_1342, "id")))) ? t2982 : Rt.arr());
		Object len_1348 = dayLen1186_31(u3, e.tm_1344);
		e.day_1349 = Rt.ob(H2983, Rt.box(e.D_1343), len_1348, Rt.box((Rt.n(len_1348) / 24.0)), Rt.ob(), Rt.ob(), Rt.ob(), Rt.ob(), Rt.ob(H2984, Rt.ob(), Rt.ob(), Rt.ob(), Rt.ob(), Rt.ob()), Rt.arr(), (Object) null, (Object) null, (Object) null, Rt.ob(), Rt.box(false), Rt.box(((Rt.n(rt.get(e.T_1342, "id")) * 1000.0) + e.D_1343)));
		e.f_1350 = (Rt.truthy((t2985 = rt.get(t_1346, "f"))) ? rt.at(rt.get(u3.S_44, "faiths"), rt.get(t_1346, "f")) : t2985);
		Rt.drop(rt.set(e.day_1349, "rest", Rt.box(((Rt.truthy(e.f_1350) && (rt.m_indexOf(rt.get(e.f_1350, "te"), "rest") >= 0.0)) ? ((e.D_1343 % 5.0) == 0) : ((e.D_1343 % 7.0) == 6)))));
		e.A_1352 = Rt.arr();
		e.kids_1353 = Rt.arr();
		e.old_1354 = Rt.arr();
		for (It i1375 = rt.iter(R_1347); i1375.next(); ) {
			Object p_1376 = i1375.v;
			{
				double a_1378 = ageOf1162_26(u3, p_1376);
				if ((a_1378 >= 14.0)) {
					Rt.drop(rt.m_push(e.A_1352, p_1376));
				} else {
					if ((a_1378 >= 3.0)) {
						Rt.drop(rt.m_push(e.kids_1353, p_1376));
					}
				}
				if ((a_1378 > 66.0)) {
					Rt.drop(rt.m_push(e.old_1354, p_1376));
				}
				Object h_1379 = rt.get(p_1376, "h");
				if (!(((((Rt.n(h_1379) >= 0.0) && Rt.truthy(rt.at(rt.get(e.T_1342, "has"), h_1379))) && Rt.truthy(rt.at(rt.get(u3.S_44, "bl"), h_1379))) && Rt.is(rt.get(rt.at(rt.get(u3.S_44, "bl"), h_1379), "k"), "house")))) {
					{
						Object m_1381 = (Rt.truthy((t2987 = (Rt.truthy((t2986 = who1149_25(u3, rt.get(p_1376, "sp")))) ? t2986 : who1149_25(u3, rt.get(p_1376, "mo"))))) ? t2987 : who1149_25(u3, rt.get(p_1376, "fa")));
						h_1379 = (((Rt.truthy(m_1381) && Rt.same(rt.get(m_1381, "town"), rt.get(p_1376, "town"))) && Rt.truthy(rt.at(rt.get(e.T_1342, "has"), rt.get(m_1381, "h")))) ? rt.get(m_1381, "h") : one1263_198(u3, e.T_1342, rt.get(p_1376, "u"), Rt.arr("house", "hall", "temple", "shrine", "market")));
					}
				}
				Rt.drop(rt.m_push(rt.put(rt.get(e.day_1349, "home"), h_1379, (Rt.truthy((t2988 = rt.at(rt.get(e.day_1349, "home"), h_1379))) ? t2988 : Rt.arr())), rt.get(p_1376, "id")));
				Rt.drop(rt.put(rt.get(e.day_1349, "tile"), rt.get(p_1376, "id"), Rt.ob(H2989, h_1379)));
			}
		}
		for (It i1382 = rt.iter(e.A_1352); i1382.next(); ) {
			Object p_1383 = i1382.v;
			{
				Object j_1385 = trade1274_252(u3, e.T_1342, p_1383);
				Object i_1386 = jobTile1287_253(u3, e.T_1342, p_1383, j_1385);
				Rt.drop(rt.put(rt.get(e.day_1349, "job"), rt.get(p_1383, "id"), j_1385));
				Rt.drop(rt.set(rt.at(rt.get(e.day_1349, "tile"), rt.get(p_1383, "id")), "w", i_1386));
				Rt.drop(rt.m_push(rt.put(rt.get(e.day_1349, "at"), i_1386, (Rt.truthy((t2990 = rt.at(rt.get(e.day_1349, "at"), i_1386))) ? t2990 : Rt.arr())), rt.get(p_1383, "id")));
			}
		}
		e.ev_1355 = bigNews1304_259(u3, e.T_1342, e.tm_1344);
		e.leader_1356 = who1149_25(u3, rt.get(t_1346, "ld"));
		e.priest_1357 = rt.m_find(e.A_1352, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1387_270((S1341) f, a))));
		return Rt.GO;
	}
	static Object arrange13391358_270(S1341 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t2991 = Rt.U; boolean t2992 = false; Object t2993 = Rt.U; Object t2994 = Rt.U;
		if ((Rt.truthy(e.ev_1355) && (rt.nlen(e.A_1352) > 3.0))) {
			{
				Object M_1392 = rt.at(u3.MEET_117, rt.get(e.ev_1355, "ty"));
				Object head_1393 = (Object) null;
				if ((Rt.is(rt.at(M_1392, 0), "pray") && Rt.truthy(e.priest_1357))) {
					head_1393 = e.priest_1357;
				} else {
					{
						for (It i1396 = rt.iter(rt.get(e.ev_1355, "P")); i1396.next(); ) {
							Object id_1397 = i1396.v;
							{
								Object p_1399 = who1149_25(u3, id_1397);
								if ((((Rt.truthy(p_1399) && Rt.same(rt.get(p_1399, "town"), rt.get(e.T_1342, "id"))) && (ageOf1162_26(u3, p_1399) > 13.0)) && (Rt.is(rt.at(M_1392, 0), "party") || Rt.same(p_1399, e.leader_1356)))) {
									{
										head_1393 = p_1399;
										break;
									}
								}
							}
						}
					}
				}
				head_1393 = (Rt.truthy((t2994 = (Rt.truthy((t2993 = (Rt.truthy((t2991 = head_1393)) ? t2991 : ((t2992 = Rt.is(rt.at(M_1392, 0), "pray")) ? e.priest_1357 : Rt.box(t2992))))) ? t2993 : ((Rt.truthy(e.leader_1356) && Rt.same(rt.get(e.leader_1356, "town"), rt.get(e.T_1342, "id"))) ? e.leader_1356 : (Object) null)))) ? t2994 : rt.at(rt.m_sort(rt.m_slice(e.A_1352), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1401_271((S1341) f, a, b)))), 0));
				Object m_1394 = Rt.arr();
				for (It i1406 = rt.iter(rt.m_concat(e.A_1352, e.kids_1353)); i1406.next(); ) {
					S1406 s1406 = new S1406(e);
					Rt.drop((s1406.p_1407 = i1406.v));
					if ((!Rt.same(s1406.p_1407, head_1393) && (((r011126_21(u3, rt.get(s1406.p_1407, "u"), rt.get(e.ev_1355, "id"), 11) < (rt.nat(M_1392, 1) * ((Rt.n(rt.get(s1406.p_1407, "b")) > (Rt.n(rt.get(u3.S_44, "m")) - 168.0)) ? 0.7 : 1.0))) || (rt.m_indexOf(rt.get(e.ev_1355, "P"), rt.get(s1406.p_1407, "id")) >= 0.0)) || (Rt.is(rt.at(M_1392, 0), "funeral") && rt.m_some(rt.get(e.ev_1355, "P"), new Fn(s1406, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1408_272((S1406) f, a)))))))) {
						Rt.drop(rt.m_push(m_1394, rt.get(s1406.p_1407, "id")));
					}
				}
				Rt.drop(rt.set(e.day_1349, "asm", crowd1626_300(u3, e.T_1342, e.day_1349, "asm", rt.at(M_1392, 0), rt.callN(u3.one_95, Rt.args(rt.plus(rt.more(new Arr(Rt.many(e.T_1342, rt.get(e.ev_1355, "id")), 2), rt.at(M_1392, 2)), "well"))), head_1393, m_1394, 10.4, 11.9, e.ev_1355, rt.at(M_1392, 3), rt.at(M_1392, 4))));
			}
		}
		Object teacher_1359 = rt.m_find(e.A_1352, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1412_274((S1341) f, a))));
		if (((Rt.truthy(teacher_1359) && Rt.truthy(rt.len(e.kids_1353))) && !(Rt.truthy(rt.get(e.day_1349, "rest"))))) {
			{
				Object m_1417 = rt.m_map(rt.m_filter(e.kids_1353, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1418_274((S1341) f, a)))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1422_274((S1341) f, a)));
				if (Rt.truthy(rt.len(m_1417))) {
					Rt.drop(rt.set(e.day_1349, "klass", crowd1626_300(u3, e.T_1342, e.day_1349, "class", "class", rt.get(rt.at(rt.get(e.day_1349, "tile"), rt.get(teacher_1359, "id")), "w"), teacher_1359, m_1417, 8.3, (Rt.truthy(rt.get(e.day_1349, "asm")) ? 10.1 : 11.5), (Object) null, "at school", "teaching")));
				}
			}
		}
		if ((Rt.truthy(e.priest_1357) && !((Rt.truthy(rt.get(e.day_1349, "asm")) && Rt.is(rt.get(rt.get(e.day_1349, "asm"), "k"), "pray"))))) {
			{
				Object m_1427 = rt.m_map(rt.m_filter(rt.m_concat(e.A_1352, e.kids_1353), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1428_276((S1341) f, a)))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1432_276((S1341) f, a)));
				if ((rt.nlen(m_1427) > 1.0)) {
					Rt.drop(rt.set(e.day_1349, "serve", crowd1626_300(u3, e.T_1342, e.day_1349, "serve", "pray", rt.get(rt.at(rt.get(e.day_1349, "tile"), rt.get(e.priest_1357, "id")), "w"), e.priest_1357, m_1427, 17.2, 18.2, (((Rt.truthy(e.f_1350) && Rt.truthy(rt.get(e.f_1350, "e"))) && Rt.truthy(known1233_155(u3, rt.get(e.f_1350, "e")))) ? Rt.ob(H2995, rt.get(e.f_1350, "e")) : (Object) null), "at prayers", "leading the prayers")));
				}
			}
		}
		e.busy_1360 = Rt.ob();
		e.G_1361 = Rt.arr();
		if (Rt.truthy(rt.get(e.day_1349, "serve"))) {
			{
				for (It i1437 = rt.iter(rt.get(rt.get(e.day_1349, "serve"), "m")); i1437.next(); ) {
					Object id_1438 = i1437.v;
					Rt.drop(rt.nput(e.busy_1360, id_1438, (double) (1)));
				}
				Rt.drop(rt.nput(e.busy_1360, rt.get(rt.get(e.day_1349, "serve"), "head"), (double) (1)));
			}
		}
		for (It i1439 = rt.iter(e.A_1352); i1439.next(); ) {
			Object p_1440 = i1439.v;
			if (Rt.is(rt.get(p_1440, "j"), "guard")) {
				Rt.drop(rt.nput(e.busy_1360, rt.get(p_1440, "id"), (double) (1)));
			}
		}
		e.dry_1363 = !(wet1371_265(e, 18));
		e.out_1364 = (e.dry_1363 ? 1.0 : 0.45);
		e.best_1365 = Rt.ob();
		return Rt.GO;
	}
	static Object arrange13391366_280(S1341 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t2997 = Rt.U; Object t2998 = Rt.U;
		for (It i1448 = rt.iter(e.A_1352); i1448.next(); ) {
			Object p_1449 = i1448.v;
			{
				if (Rt.truthy(rt.at(e.busy_1360, rt.get(p_1449, "id")))) {
					continue;
				}
				Object foe_1451 = (Object) null;
				Object fv_1452 = Rt.box((-12));
				Object pal_1453 = (Object) null;
				Object pv_1454 = Rt.box(28);
				Object love_1455 = (Object) null;
				Object lv_1456 = Rt.box(8);
				Object sp_1457 = who1149_25(u3, rt.get(p_1449, "sp"));
				{
					double i_1459 = 0.0;
					for (; (i_1459 < rt.nlen(rt.get(p_1449, "op"))); Rt.drop((i_1459 = (i_1459 + (double) (2))))) {
						{
							Object q_1461 = who1149_25(u3, rt.at(rt.get(p_1449, "op"), i_1459));
							Object v_1462 = rt.at(rt.get(p_1449, "op"), (i_1459 + (double) (1)));
							if ((((!(Rt.truthy(q_1461)) || !Rt.same(rt.get(q_1461, "town"), rt.get(p_1449, "town"))) || Rt.truthy(rt.at(e.busy_1360, rt.get(q_1461, "id")))) || (rt.at(rt.get(e.day_1349, "job"), rt.get(q_1461, "id")) == Rt.U))) {
								continue;
							}
							if ((Rt.lt(v_1462, fv_1452) && (Rt.n(opin1169_27(u3, q_1461, rt.get(p_1449, "id"))) < 8.0))) {
								{
									fv_1452 = v_1462;
									foe_1451 = q_1461;
								}
							}
							if (((Rt.gt(v_1462, pv_1454) && !Rt.same(q_1461, sp_1457)) && (Rt.n(opin1169_27(u3, q_1461, rt.get(p_1449, "id"))) > 10.0))) {
								{
									pv_1454 = v_1462;
									pal_1453 = q_1461;
								}
							}
							if ((((((((((!(Rt.truthy(rt.get(p_1449, "sp"))) && !(Rt.truthy(rt.get(q_1461, "sp")))) && !Rt.same(rt.get(p_1449, "s"), rt.get(q_1461, "s"))) && Rt.gt(v_1462, lv_1456)) && (Rt.n(opin1169_27(u3, q_1461, rt.get(p_1449, "id"))) > 0.0)) && (ageOf1162_26(u3, p_1449) >= 18.0)) && (ageOf1162_26(u3, q_1461) >= 18.0)) && (ageOf1162_26(u3, p_1449) < 48.0)) && (Math.abs((Rt.n(rt.get(p_1449, "b")) - Rt.n(rt.get(q_1461, "b")))) < 168.0)) && !(kin1177_28(u3, p_1449, q_1461)))) {
								{
									lv_1456 = v_1462;
									love_1455 = q_1461;
								}
							}
						}
					}
				}
				Rt.drop(rt.put(e.best_1365, rt.get(p_1449, "id"), Rt.ob(H2996, foe_1451, pal_1453, love_1455, ((Rt.truthy(sp_1457) && Rt.same(rt.get(sp_1457, "town"), rt.get(p_1449, "town"))) ? sp_1457 : (Object) null))));
			}
		}
		for (It i1472 = rt.iter(e.A_1352); i1472.next(); ) {
			Object p_1473 = i1472.v;
			{
				Object b_1475 = rt.at(e.best_1365, rt.get(p_1473, "id"));
				if (((((Rt.truthy(b_1475) && !(Rt.truthy(rt.at(e.busy_1360, rt.get(p_1473, "id"))))) && Rt.truthy(rt.get(b_1475, "foe"))) && !(Rt.truthy(rt.at(e.busy_1360, rt.get(rt.get(b_1475, "foe"), "id"))))) && (coin1466_281(e, p_1473, rt.get(b_1475, "foe"), 21) < (0.3 * e.out_1364)))) {
					Rt.drop(pair1441_279(e, "quarrel", p_1473, rt.get(b_1475, "foe"), one1263_198(u3, e.T_1342, Rt.add(rt.get(p_1473, "id"), rt.get(rt.get(b_1475, "foe"), "id")), Rt.arr("market", "well"))));
				}
			}
		}
		for (It i1476 = rt.iter(e.A_1352); i1476.next(); ) {
			Object p_1477 = i1476.v;
			{
				Object b_1479 = rt.at(e.best_1365, rt.get(p_1477, "id"));
				Object q_1480 = (Rt.truthy((t2997 = b_1479)) ? rt.get(b_1479, "love") : t2997);
				if ((((Rt.truthy(q_1480) && !(Rt.truthy(rt.at(e.busy_1360, rt.get(p_1477, "id"))))) && !(Rt.truthy(rt.at(e.busy_1360, rt.get(q_1480, "id"))))) && (coin1466_281(e, p_1477, q_1480, 22) < (0.7 * e.out_1364)))) {
					Rt.drop(pair1441_279(e, "court", p_1477, q_1480, quiet2050_293(u3, e.T_1342, Rt.add(Rt.add(rt.get(p_1477, "id"), rt.get(q_1480, "id")), Rt.box(e.D_1343)))));
				}
			}
		}
		for (It i1481 = rt.iter(e.A_1352); i1481.next(); ) {
			Object p_1482 = i1481.v;
			{
				Object b_1484 = rt.at(e.best_1365, rt.get(p_1482, "id"));
				Object q_1485 = (Rt.truthy((t2998 = b_1484)) ? rt.get(b_1484, "sp") : t2998);
				if (((((Rt.truthy(q_1485) && !(Rt.truthy(rt.at(e.busy_1360, rt.get(p_1482, "id"))))) && !(Rt.truthy(rt.at(e.busy_1360, rt.get(q_1485, "id"))))) && Rt.truthy(rt.at(e.best_1365, rt.get(q_1485, "id")))) && (coin1466_281(e, p_1482, q_1485, 23) < (0.38 * e.out_1364)))) {
					Rt.drop(pair1441_279(e, "couple", p_1482, q_1485, quiet2050_293(u3, e.T_1342, Rt.add(Rt.add(rt.get(p_1482, "id"), rt.get(q_1485, "id")), Rt.box(e.D_1343)))));
				}
			}
		}
		return Rt.GO;
	}
	static Object arrange13391368_285(S1341 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t2999 = Rt.U; Object t3001 = Rt.U;
		for (It i1486 = rt.iter(e.A_1352); i1486.next(); ) {
			Object p_1487 = i1486.v;
			{
				Object b_1489 = rt.at(e.best_1365, rt.get(p_1487, "id"));
				Object q_1490 = (Rt.truthy((t2999 = b_1489)) ? rt.get(b_1489, "pal") : t2999);
				if ((((Rt.truthy(q_1490) && !(Rt.truthy(rt.at(e.busy_1360, rt.get(p_1487, "id"))))) && !(Rt.truthy(rt.at(e.busy_1360, rt.get(q_1490, "id"))))) && (coin1466_281(e, p_1487, q_1490, 24) < (0.4 * e.out_1364)))) {
					Rt.drop(pair1441_279(e, "friends", p_1487, q_1490, one1263_198(u3, e.T_1342, Rt.add(Rt.add(rt.get(p_1487, "id"), rt.get(q_1490, "id")), Rt.box(e.D_1343)), Rt.arr("tavern", "market", "well"))));
				}
			}
		}
		e.soc_1370 = Rt.arr("tavern", "market", "well", "hall");
		Rt.drop(circles1491_286(e, "eve", "company", rt.m_filter(e.A_1352, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1513_287((S1341) f, a)))), 3.2, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1517_287((S1341) f, a)), 17.4, 19.3));
		{
			final Object o1526 = rt.get(e.day_1349, "at");
			for (String i1526 : rt.keysIn(o1526)) {
				if (!rt.still(o1526, i1526)) continue;
				Object i_1527 = i1526;
				{
					Object m_1529 = rt.m_filter(rt.at(rt.get(e.day_1349, "at"), i_1527), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1530_288((S1341) f, a))));
					if ((((rt.nlen(m_1529) > 1.0) && !(Rt.truthy(rt.get(e.day_1349, "rest")))) && (r011126_21(u3, Rt.box(Rt.n(i_1527)), Rt.box(e.D_1343), 30) < 0.75))) {
						Rt.drop(rt.m_push(e.G_1361, Rt.ob(H3000, "break", "company", rt.m_slice(m_1529, Rt.box(0), Rt.box(4)), Rt.box(Rt.n(i_1527)), Rt.box((Rt.truthy(rt.get(e.day_1349, "asm")) ? 9.1 : 9.8)), Rt.box((Rt.truthy(rt.get(e.day_1349, "asm")) ? 9.9 : 10.7)))));
					}
				}
			}
		}
		Rt.drop(circles1491_286(e, "noon", "lunch", rt.m_filter(e.A_1352, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1534_289((S1341) f, a)))), 3.0, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1538_289((S1341) f, a)), 12.0, 13.0));
		Rt.drop(circles1491_286(e, "aft", "elders", rt.m_filter(e.old_1354, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1542_290((S1341) f, a)))), 3.0, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1546_290((S1341) f, a)), 14.2, 16.4));
		if ((Rt.truthy(rt.get(e.day_1349, "rest")) && !(Rt.truthy(rt.get(e.day_1349, "asm"))))) {
			Rt.drop(circles1491_286(e, "am", "fair", rt.m_filter(e.A_1352, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1550_290((S1341) f, a)))), 3.0, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1554_290((S1341) f, a)), 10.0, 11.8));
		}
		if (!(wet1371_265(e, 15))) {
			{
				Object L_1559 = rt.m_filter(e.kids_1353, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1562_291((S1341) f, a))));
				double n_1560 = Math.max(1.0, Num.round((rt.nlen(L_1559) / 5.0)));
				Object by_1561 = Rt.ob();
				for (It i1566 = rt.iter(L_1559); i1566.next(); ) {
					Object p_1567 = i1566.v;
					{
						double c_1569 = (hash1119_20(u3, rt.get(p_1567, "u"), Rt.box(e.D_1343), 33.0) % n_1560);
						Rt.drop(rt.m_push(rt.put(by_1561, c_1569, (Rt.truthy((t3001 = rt.at(by_1561, c_1569))) ? t3001 : Rt.arr())), rt.get(p_1567, "id")));
					}
				}
				{
					final Object o1570 = by_1561;
					for (String i1570 : rt.keysIn(o1570)) {
						if (!rt.still(o1570, i1570)) continue;
						Object c_1571 = i1570;
						Rt.drop(rt.m_push(e.G_1361, Rt.ob(H3000, "aft", "game", rt.at(by_1561, c_1571), one1263_198(u3, e.T_1342, Rt.box((Rt.n(c_1571) + e.D_1343)), Rt.arr("well", "market")), Rt.box(14), Rt.box(16.7))));
					}
				}
			}
		}
		Rt.drop(settleGroups1572_294(u3, e.T_1342, e.day_1349, e.G_1361));
		return e.day_1349;
	}
	static Object arrange1339_263(S3 e, Object p0, double p1, Object p2) {
		final Rt rt = e.rt;
		S1341 s1341 = new S1341(e);
		s1341.T_1342 = p0;
		s1341.D_1343 = p1;
		s1341.tm_1344 = p2;
		arrange13391345_264(s1341);
		arrange13391358_270(s1341);
		arrange13391366_280(s1341);
		Object q1368 = arrange13391368_285(s1341);
		if (q1368 != Rt.GO) return q1368;
		return Rt.U;
	}
	static boolean wet1371_265(S1341 e, int p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		int h_1374 = p0;
		return wetAt1205_36(u3, e.D_1343, (double) (h_1374));
	}
	static boolean anonymous1387_270(S1341 e, Object p0) {
		final Rt rt = e.rt;
		Object p_1390 = p0;
		return Rt.is(rt.get(p_1390, "j"), "priest");
	}
	static double anonymous1401_271(S1341 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t3003 = 0;
		Object a_1404 = p0;
		Object b_1405 = p1;
		return (Rt.truthy((t3003 = (Rt.n(rt.get(a_1404, "b")) - Rt.n(rt.get(b_1405, "b"))))) ? t3003 : (Rt.n(rt.get(a_1404, "id")) - Rt.n(rt.get(b_1405, "id"))));
	}
	static boolean anonymous1408_272(S1406 e, Object p0) {
		final Rt rt = e.rt;
		Object q_1411 = p0;
		return ((Rt.same(rt.get(e.p_1407, "mo"), q_1411) || Rt.same(rt.get(e.p_1407, "fa"), q_1411)) || (rt.m_indexOf(rt.get(e.p_1407, "kids"), q_1411) >= 0.0));
	}
	static boolean anonymous1412_274(S1341 e, Object p0) {
		final Rt rt = e.rt;
		Object p_1415 = p0;
		return Rt.is(rt.get(p_1415, "j"), "teach");
	}
	static boolean anonymous1418_274(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object p_1421 = p0;
		return (ageOf1162_26(u3, p_1421) >= 6.0);
	}
	static Object anonymous1422_274(S1341 e, Object p0) {
		final Rt rt = e.rt;
		Object p_1425 = p0;
		return rt.get(p_1425, "id");
	}
	static boolean anonymous1428_276(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object p_1431 = p0;
		return ((!Rt.same(p_1431, e.priest_1357) && Rt.same(rt.get(p_1431, "f"), rt.get(e.priest_1357, "f"))) && (r011126_21(u3, rt.get(p_1431, "u"), Rt.box(e.D_1343), 12) < (Rt.n(rt.get(rt.get(p_1431, "tr"), "devout")) * (Rt.truthy(rt.get(e.day_1349, "rest")) ? 1.1 : 0.55))));
	}
	static Object anonymous1432_276(S1341 e, Object p0) {
		final Rt rt = e.rt;
		Object p_1435 = p0;
		return rt.get(p_1435, "id");
	}
	static Object pair1441_279(S1341 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object k_1444 = p0;
		Object a_1445 = p1;
		Object b_1446 = p2;
		Object v_1447 = p3;
		Rt.drop(rt.nput(e.busy_1360, rt.get(a_1445, "id"), rt.nput(e.busy_1360, rt.get(b_1446, "id"), (double) (1))));
		Rt.drop(rt.m_push(e.G_1361, Rt.ob(H3000, "eve", k_1444, (Rt.lt(rt.get(a_1445, "id"), rt.get(b_1446, "id")) ? Rt.arr(rt.get(a_1445, "id"), rt.get(b_1446, "id")) : Rt.arr(rt.get(b_1446, "id"), rt.get(a_1445, "id"))), v_1447, Rt.box((17.3 + (r011126_21(u3, Rt.add(rt.get(a_1445, "id"), rt.get(b_1446, "id")), Rt.box(e.D_1343), 2) * 0.5))), Rt.box((19.1 + (r011126_21(u3, Rt.add(rt.get(a_1445, "id"), rt.get(b_1446, "id")), Rt.box(e.D_1343), 3) * 0.5))))));
		return Rt.U;
	}
	static double coin1466_281(S1341 e, Object p0, Object p1, int p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object a_1469 = p0;
		Object b_1470 = p1;
		int n_1471 = p2;
		return r011126_21(u3, Rt.box(((Math.min(Rt.n(rt.get(a_1469, "id")), Rt.n(rt.get(b_1470, "id"))) * 7919.0) + Math.max(Rt.n(rt.get(a_1469, "id")), Rt.n(rt.get(b_1470, "id"))))), Rt.box(e.D_1343), n_1471);
	}
	static Object circles1491_286(S1341 e, Object p0, Object p1, Object p2, double p3, Object p4, double p5, double p6) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3005 = Rt.U;
		Object slot_1494 = p0;
		Object k_1495 = p1;
		Object L_1496 = p2;
		double size_1497 = p3;
		Object venue_1498 = p4;
		double h0_1499 = p5;
		double h1_1500 = p6;
		double n_1501 = Math.max(1.0, (double) ((1 << Rt.i32(Num.round((StrictMath.log(Math.max(1.0, (rt.nlen(L_1496) / size_1497))) / Rt.n(rt.get(rt.glob("Math"), "LN2"))))))));
		Object by_1502 = Rt.ob();
		for (It i1503 = rt.iter(L_1496); i1503.next(); ) {
			Object p_1504 = i1503.v;
			{
				double c_1506 = (hash1119_20(u3, rt.get(p_1504, "u"), Rt.add(Rt.box((e.D_1343 * 5.0)), rt.len(slot_1494)), 31.0) % n_1501);
				Rt.drop(rt.m_push(rt.put(by_1502, c_1506, (Rt.truthy((t3005 = rt.at(by_1502, c_1506))) ? t3005 : Rt.arr())), rt.get(p_1504, "id")));
			}
		}
		{
			final Object o1507 = by_1502;
			for (String i1507 : rt.keysIn(o1507)) {
				if (!rt.still(o1507, i1507)) continue;
				Object c_1508 = i1507;
				{
					double q_1510 = 0.0;
					for (; (q_1510 < rt.nlen(rt.at(by_1502, c_1508))); Rt.drop((q_1510 = (q_1510 + (double) (5))))) {
						{
							Object m_1512 = rt.m_slice(rt.at(by_1502, c_1508), Rt.box(q_1510), Rt.box((q_1510 + (double) (5))));
							if ((rt.nlen(m_1512) > 1.0)) {
								Rt.drop(rt.m_push(e.G_1361, Rt.ob(H3000, slot_1494, k_1495, m_1512, rt.call(venue_1498, Rt.box(hash1119_20(u3, Rt.box(Rt.n(c_1508)), Rt.box(e.D_1343), ((double) (32) + q_1510)))), Rt.box(h0_1499), Rt.box(h1_1500))));
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static boolean anonymous1513_287(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object p_1516 = p0;
		return (!(Rt.truthy(rt.at(e.busy_1360, rt.get(p_1516, "id")))) && (r011126_21(u3, rt.get(p_1516, "u"), Rt.box(e.D_1343), 25) < ((Rt.truthy(rt.get(e.day_1349, "rest")) ? 0.85 : 0.7) * (e.dry_1363 ? 1.0 : 0.5))));
	}
	static Object anonymous1517_287(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3007 = Rt.U;
		Object u_1520 = p0;
		Object s_1521 = rt.m_filter(e.soc_1370, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1522_287((S1341) f, a)));
		return one1263_198(u3, e.T_1342, u_1520, Rt.arr((Rt.truthy((t3007 = rt.at(s_1521, (Rt.n(u_1520) % rt.nlen(s_1521))))) ? t3007 : "well")));
	}
	static Object anonymous1522_287(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object k_1525 = p0;
		return rt.at(kinds975_197(u3, e.T_1342), k_1525);
	}
	static boolean anonymous1530_288(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object q_1533 = p0;
		return ((rt.m_indexOf(Rt.arr("trade", "priest", "teach", "guard", "craft", "lead", "heal"), rt.at(rt.get(e.day_1349, "job"), q_1533)) < 0.0) && (ageOf1162_26(u3, who1149_25(u3, q_1533)) <= 70.0));
	}
	static boolean anonymous1534_289(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object p_1537 = p0;
		return ((rt.m_indexOf(Rt.arr("wood", "mine", "guard"), rt.at(rt.get(e.day_1349, "job"), rt.get(p_1537, "id"))) < 0.0) && (r011126_21(u3, rt.get(p_1537, "u"), Rt.box(e.D_1343), 26) < (wet1371_265(e, 12) ? 0.2 : 0.55)));
	}
	static Object anonymous1538_289(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object u_1541 = p0;
		return one1263_198(u3, e.T_1342, u_1541, Rt.arr((Rt.truthy((Rt.n(u_1541) % 3.0)) ? "well" : "market"), "well"));
	}
	static boolean anonymous1542_290(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object p_1545 = p0;
		return (r011126_21(u3, rt.get(p_1545, "u"), Rt.box(e.D_1343), 27) < (wet1371_265(e, 15) ? 0.2 : 0.8));
	}
	static Object anonymous1546_290(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object u_1549 = p0;
		return one1263_198(u3, e.T_1342, u_1549, Rt.arr((Rt.truthy((Rt.n(u_1549) % 2.0)) ? "tavern" : "well"), "well"));
	}
	static boolean anonymous1550_290(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object p_1553 = p0;
		return (!Rt.is(rt.get(p_1553, "j"), "trade") && (r011126_21(u3, rt.get(p_1553, "u"), Rt.box(e.D_1343), 28) < 0.7));
	}
	static Object anonymous1554_290(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object u_1557 = p0;
		return one1263_198(u3, e.T_1342, u_1557, Rt.arr("market", "well"));
	}
	static boolean anonymous1562_291(S1341 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object p_1565 = p0;
		return (r011126_21(u3, rt.get(p_1565, "u"), Rt.box(e.D_1343), 29) < 0.85);
	}
	static Object settleGroups1572_294(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object T_1575 = p0;
		Object day_1576 = p1;
		Object G_1577 = p2;
		Object used_1578 = Rt.ob(H2984, Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr());
		if ((Rt.truthy(rt.get(day_1576, "serve")) && Rt.truthy(rt.get(rt.get(day_1576, "serve"), "f")))) {
			Rt.drop(rt.m_push(rt.get(used_1578, "eve"), Rt.arr(rt.get(rt.get(rt.get(day_1576, "serve"), "f"), "x"), rt.get(rt.get(rt.get(day_1576, "serve"), "f"), "z"), Rt.box(9))));
		}
		if ((Rt.truthy(rt.get(day_1576, "klass")) && Rt.truthy(rt.get(rt.get(day_1576, "klass"), "f")))) {
			Rt.drop(rt.m_push(rt.get(used_1578, "am"), Rt.arr(rt.get(rt.get(rt.get(day_1576, "klass"), "f"), "x"), rt.get(rt.get(rt.get(day_1576, "klass"), "f"), "z"), Rt.box(9))));
		}
		for (It i1579 = rt.iter(G_1577); i1579.next(); ) {
			Object g_1580 = i1579.v;
			Rt.drop(rt.set(g_1580, "n", rt.m_reduce(rt.get(g_1580, "m"), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1581_296((S3) f, a, b))), Rt.box(str1132_22(e, rt.get(g_1580, "k"))))));
		}
		Rt.drop(rt.m_sort(G_1577, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1586_296((S3) f, a, b)))));
		for (It i1591 = rt.iter(G_1577); i1591.next(); ) {
			Object g_1592 = i1591.v;
			{
				Object U_1594 = rt.at(used_1578, rt.get(g_1592, "slot"));
				Object C_1595 = centres991_201(e, T_1575, rt.get(g_1592, "v"));
				Object c_1596 = (Object) null;
				double near_1597 = Math.min(rt.nlen(C_1595), 8.0);
				double r_1598 = (Rt.is(rt.get(g_1592, "k"), "game") ? 6.0 : 3.8);
				double h_1599 = (Rt.truthy(near_1597) ? (hash1119_20(e, rt.get(g_1592, "n"), rt.get(day_1576, "D"), 51.0) % near_1597) : 0.0);
				{
					int k_1601 = 0;
					for (; (((double) (k_1601) < rt.nlen(C_1595)) && !(Rt.truthy(c_1596))); Rt.drop((k_1601++))) {
						{
							Object q_1603 = rt.at(C_1595, (((double) (k_1601) < near_1597) ? ((h_1599 + (double) (k_1601)) % near_1597) : (double) (k_1601)));
							boolean ok_1604 = true;
							for (It i1605 = rt.iter(U_1594); i1605.next(); ) {
								Object u_1606 = i1605.v;
								if ((Num.hypot((rt.nat(u_1606, 0) - rt.nat(q_1603, 0)), (rt.nat(u_1606, 1) - rt.nat(q_1603, 1))) < Math.max(r_1598, rt.nat(u_1606, 2)))) {
									{
										ok_1604 = false;
										break;
									}
								}
							}
							if (ok_1604) {
								c_1596 = q_1603;
							}
						}
					}
				}
				if (!(Rt.truthy(c_1596))) {
					continue;
				}
				Rt.drop(rt.m_push(U_1594, Rt.arr(rt.at(c_1596, 0), rt.at(c_1596, 1), Rt.box(r_1598))));
				Rt.drop(rt.set(g_1592, "c", Rt.ob(H3009, Rt.add(rt.at(c_1596, 0), Rt.box(0.5)), Rt.add(rt.at(c_1596, 1), Rt.box(0.5)))));
				Rt.drop(rt.set(g_1592, "turn", Rt.box((r011126_21(e, rt.get(g_1592, "n"), rt.get(day_1576, "D"), 52) * e.TAU_41))));
				Rt.drop(rt.set(g_1592, "key", Rt.box(((Rt.i32(Rt.n(rt.get(g_1592, "n"))) ^ Rt.i32((Rt.n(rt.get(day_1576, "D")) * 7919.0))) | 0))));
				if (Rt.is(rt.get(g_1592, "k"), "game")) {
					{
						S1608 s1608 = new S1608(e);
						Rt.drop(rt.set(g_1592, "pts", Rt.arr()));
						{
							double v_1611 = (double) ((-5));
							for (; (v_1611 <= 5.0); Rt.drop((v_1611 = (v_1611 + (double) (2))))) {
								{
									double u_1613 = (double) ((-5));
									for (; (u_1613 <= 5.0); Rt.drop((u_1613 = (u_1613 + (double) (2))))) {
										if (((can1237_180(e, T_1575, Rt.add(rt.at(c_1596, 0), Rt.box(u_1613)), Rt.add(rt.at(c_1596, 1), Rt.box(v_1611))) && (Rt.n(costAt1215_89(e, Rt.add(rt.at(c_1596, 0), Rt.box(u_1613)), Rt.add(rt.at(c_1596, 1), Rt.box(v_1611)))) < 9.0)) && (Math.abs((Rt.n(highAt1221_90(e, Rt.add(rt.at(c_1596, 0), Rt.box(u_1613)), Rt.add(rt.at(c_1596, 1), Rt.box(v_1611)))) - Rt.n(highAt1221_90(e, rt.at(c_1596, 0), rt.at(c_1596, 1))))) < 2.1))) {
											Rt.drop(rt.m_push(rt.get(g_1592, "pts"), Rt.ob(H3010, Rt.add(Rt.add(rt.at(c_1596, 0), Rt.box(u_1613)), Rt.box(0.5)), Rt.add(Rt.add(rt.at(c_1596, 1), Rt.box(v_1611)), Rt.box(0.5)), Rt.box(0), Rt.box(hash1119_20(e, Rt.box(u_1613), Rt.box(v_1611), 53.0)))));
										}
									}
								}
							}
						}
						Rt.drop(rt.m_sort(rt.get(g_1592, "pts"), new Fn(s1608, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1614_298((S1608) f, a, b)))));
						s1608.me_1609 = rt.at(rt.get(g_1592, "pts"), 0);
						Rt.drop(rt.set(g_1592, "pts", rt.m_filter(rt.m_slice(rt.get(g_1592, "pts"), Rt.box(0), Rt.box(11)), new Fn(s1608, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1619_298((S1608) f, a)))));
						if (Rt.lt(rt.len(rt.get(g_1592, "pts")), Rt.add(rt.len(rt.get(g_1592, "m")), Rt.box(1)))) {
							continue;
						}
					}
				}
				Rt.drop(rt.m_push(rt.get(day_1576, "groups"), g_1592));
				for (It i1624 = rt.iter(rt.get(g_1592, "m")); i1624.next(); ) {
					Object id_1625 = i1624.v;
					Rt.drop(rt.put(rt.at(rt.get(day_1576, "slot"), rt.get(g_1592, "slot")), id_1625, g_1592));
				}
			}
		}
		return Rt.U;
	}
	static int anonymous1581_296(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_1584 = p0;
		Object b_1585 = p1;
		return (Rt.i32(Rt.n(Rt.add(Rt.box((Rt.n(a_1584) * 31.0)), b_1585))) | 0);
	}
	static double anonymous1586_296(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_1589 = p0;
		Object b_1590 = p1;
		return (Rt.n(rt.get(a_1589, "n")) - Rt.n(rt.get(b_1590, "n")));
	}
	static double anonymous1614_298(S1608 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_1617 = p0;
		Object b_1618 = p1;
		return (Rt.n(rt.get(a_1617, "o")) - Rt.n(rt.get(b_1618, "o")));
	}
	static Object anonymous1619_298(S1608 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3012 = Rt.U;
		Object q_1622 = p0;
		Object r_1623 = (Rt.same(q_1622, e.me_1609) ? Rt.ob(H3011, Rt.box(0)) : leg635_141(u3, e.me_1609, q_1622));
		return (Rt.truthy((t3012 = r_1623)) ? Rt.box((Rt.n(rt.get(r_1623, "L")) < 11.0)) : t3012);
	}
	static Object crowd1626_300(S3 e, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, double p7, double p8, Object p9, Object p10, Object p11) {
		final Rt rt = e.rt;
		S1628 s1628 = new S1628(e);
		Object T_1629 = p0;
		Object day_1630 = p1;
		Object id_1631 = p2;
		Object k_1632 = p3;
		Object i_1633 = p4;
		Object head_1634 = p5;
		Object m_1635 = p6;
		double h0_1636 = p7;
		double h1_1637 = p8;
		Object ev_1638 = p9;
		Object words_1639 = p10;
		Object lead_1640 = p11;
		Object s_1641 = stage1043_207(e, T_1629, i_1633, rt.len(m_1635), Rt.U);
		if (!(Rt.truthy(rt.get(s_1641, "f")))) {
			return (Object) null;
		}
		s1628.at_1642 = seat1100_214(e, m_1635, Math.max(1.0, rt.nlen(rt.get(s_1641, "l"))), rt.get(day_1630, "key"));
		Object g_1643 = Rt.ob(H3013, id_1631, k_1632, i_1633, rt.get(head_1634, "id"), rt.m_filter(m_1635, new Fn(s1628, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1644_300((S1628) f, a)))), s1628.at_1642, rt.get(s_1641, "f"), rt.get(s_1641, "l"), Rt.box(h0_1636), Rt.box(h1_1637), (Rt.truthy(ev_1638) ? rt.get(ev_1638, "id") : Rt.box(0)), ev_1638, words_1639, lead_1640, Rt.box((Rt.i32(((Rt.n(rt.get(day_1630, "key")) * 31.0) + (double) (str1132_22(e, id_1631)))) | 0)), Rt.box(str1132_22(e, id_1631)));
		if (!(Rt.truthy(rt.len(rt.get(s_1641, "l"))))) {
			Rt.drop(rt.set(g_1643, "m", Rt.arr()));
		}
		Rt.drop(rt.set(g_1643, "has", Rt.ob()));
		for (It i1648 = rt.iter(rt.get(g_1643, "m")); i1648.next(); ) {
			Object q_1649 = i1648.v;
			Rt.drop(rt.nput(rt.get(g_1643, "has"), q_1649, (double) (1)));
		}
		Rt.drop(rt.nput(rt.get(g_1643, "has"), rt.get(g_1643, "head"), (double) (1)));
		Rt.drop(rt.m_push(rt.get(day_1630, "groups"), g_1643));
		return g_1643;
	}
	static boolean anonymous1644_300(S1628 e, Object p0) {
		final Rt rt = e.rt;
		Object q_1647 = p0;
		return (rt.nat(e.at_1642, q_1647) >= 0.0);
	}
	static Object indoors1650_304(S3 e, Object p0, Object p1, Object p2, Object p3, Object p4, int p5) {
		final Rt rt = e.rt;
		Object T_1653 = p0;
		Object day_1654 = p1;
		Object i_1655 = p2;
		Object ids_1656 = p3;
		Object id_1657 = p4;
		int salt_1658 = p5;
		Object P_1659 = place873_186(e, T_1653, i_1655);
		Object at_1660 = rt.at(seat1100_214(e, ids_1656, Math.max(rt.nlen(ids_1656), (Rt.ge(rt.len(rt.get(P_1659, "ins")), rt.len(ids_1656)) ? rt.nlen(rt.get(P_1659, "ins")) : Rt.n(Rt.add(rt.len(rt.get(P_1659, "ins")), Rt.box(Math.min(40.0, rt.nlen(rt.get(P_1659, "out")))))))), Rt.box(salt_1658)), id_1657);
		Object L_1661 = (Rt.ge(rt.len(rt.get(P_1659, "ins")), rt.len(ids_1656)) ? rt.get(P_1659, "ins") : rt.m_concat(rt.get(P_1659, "ins"), rt.m_slice(rt.get(P_1659, "out"), Rt.box(0), Rt.box(40))));
		if (!(Rt.truthy(rt.len(L_1661)))) {
			return (Object) null;
		}
		Object c_1662 = rt.at(L_1661, (Rt.n(at_1660) % rt.nlen(L_1661)));
		return Rt.ob(H2970, Rt.add(rt.at(c_1662, 0), Rt.box(0.5)), Rt.add(rt.at(c_1662, 1), Rt.box(0.5)), Rt.box((r011126_21(e, id_1657, Rt.box(salt_1658), 61) * e.TAU_41)));
	}
	static Object bed1663_305(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object T_1666 = p0;
		Object day_1667 = p1;
		Object id_1668 = p2;
		Object i_1669 = rt.get(rt.at(rt.get(day_1667, "tile"), id_1668), "h");
		Object ids_1670 = rt.at(rt.get(day_1667, "home"), i_1669);
		Object P_1671 = place873_186(e, T_1666, i_1669);
		double n_1672 = rt.m_indexOf(rt.m_sort(rt.m_slice(ids_1670), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1674_305((S3) f, a, b)))), id_1668);
		if ((n_1672 < rt.nlen(rt.get(P_1671, "bed")))) {
			return rt.at(rt.get(P_1671, "bed"), n_1672);
		}
		Object q_1673 = indoors1650_304(e, T_1666, day_1667, i_1669, ids_1670, id_1668, 1);
		return (Rt.truthy(q_1673) ? rt.plus(rt.spread(Rt.ob(), q_1673), "pose", "sleep") : (Object) null);
	}
	static double anonymous1674_305(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_1677 = p0;
		Object b_1678 = p1;
		return (Rt.n(a_1677) - Rt.n(b_1678));
	}
	static Object table1679_306(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object T_1682 = p0;
		Object day_1683 = p1;
		Object id_1684 = p2;
		Object i_1685 = rt.get(rt.at(rt.get(day_1683, "tile"), id_1684), "h");
		Object ids_1686 = rt.at(rt.get(day_1683, "home"), i_1685);
		Object P_1687 = place873_186(e, T_1682, i_1685);
		double n_1688 = rt.m_indexOf(rt.m_sort(rt.m_slice(ids_1686), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1690_306((S3) f, a, b)))), id_1684);
		Object L_1689 = rt.m_filter(rt.get(P_1687, "seat"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1695_306((S3) f, a))));
		if ((n_1688 < rt.nlen(L_1689))) {
			return rt.at(L_1689, n_1688);
		}
		return indoors1650_304(e, T_1682, day_1683, i_1685, ids_1686, id_1684, 2);
	}
	static double anonymous1690_306(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_1693 = p0;
		Object b_1694 = p1;
		return (Rt.n(a_1693) - Rt.n(b_1694));
	}
	static boolean anonymous1695_306(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object s_1698 = p0;
		return !Rt.is(rt.get(s_1698, "k"), "bench");
	}
	static Object bench16991706_308(S1701 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3015 = Rt.U;
		Object i_1707 = rt.get(rt.at(rt.get(e.day_1703, "tile"), e.id_1704), "w");
		e.ids_1708 = rt.at(rt.get(e.day_1703, "at"), i_1707);
		e.P_1709 = place873_186(u3, e.T_1702, i_1707);
		e.n_1710 = Math.max(1.0, rt.nlen(e.ids_1708));
		Object F_1711 = (Rt.truthy((t3015 = rt.at(u3.DO_98, e.j_1705))) ? t3015 : rt.get(u3.DO_98, "craft"));
		e.acts_1712 = (Rt.is(e.j_1705, "farm") ? rt.at(F_1711, season1166_26(u3)) : F_1711);
		e.u_1713 = rt.get(who1149_25(u3, e.id_1704), "u");
		if ((Rt.is(e.j_1705, "farm") && (rt.nlen(rt.get(e.P_1709, "crop")) > 5.0))) {
			{
				double per_1732 = Math.max(3.0, Math.min(7.0, (double) ((Rt.i32((rt.nlen(rt.get(e.P_1709, "crop")) / e.n_1710)) | 0))));
				Object seg_1733 = rt.at(seat1100_214(u3, e.ids_1708, Math.max(e.n_1710, (double) ((Rt.i32((rt.nlen(rt.get(e.P_1709, "crop")) / per_1732)) | 0))), Rt.box(3)), e.id_1704);
				Object o_1734 = Rt.arr();
				{
					int k_1736 = 0;
					for (; ((double) (k_1736) < per_1732); Rt.drop((k_1736++))) {
						Rt.drop(rt.m_push(o_1734, make1725_308(e, rt.at(rt.get(e.P_1709, "crop"), (((Rt.n(seg_1733) * per_1732) + (double) (k_1736)) % rt.nlen(rt.get(e.P_1709, "crop")))), k_1736, Rt.U)));
					}
				}
				return o_1734;
			}
		}
		e.L_1716 = rt.get(e.P_1709, "spots");
		if (Rt.is(e.j_1705, "wood")) {
			e.L_1716 = rt.m_filter(e.L_1716, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1737_310((S1701) f, a))));
		} else {
			if (Rt.is(e.j_1705, "forage")) {
				e.L_1716 = Rt.arr();
			} else {
				if ((Rt.is(e.j_1705, "lead") || Rt.is(e.j_1705, "water"))) {
					e.L_1716 = Rt.arr();
				} else {
					if (Rt.is(e.j_1705, "build")) {
						{
							Object o_1742 = Rt.arr();
							for (It i1743 = rt.iter(rt.get(e.P_1709, "out")); i1743.next(); ) {
								Object c_1744 = i1743.v;
								{
									int d_1746 = 0;
									for (; ((double) (d_1746) < 4.0); Rt.drop((d_1746++))) {
										{
											Object x_1748 = Rt.add(rt.at(c_1744, 0), rt.at(Rt.arr(Rt.box(1), Rt.box(0), Rt.box((-1)), Rt.box(0)), d_1746));
											Object z_1749 = Rt.add(rt.at(c_1744, 1), rt.at(Rt.arr(Rt.box(0), Rt.box(1), Rt.box(0), Rt.box((-1))), d_1746));
											if (!(Rt.truthy(costAt1215_89(u3, x_1748, z_1749)))) {
												{
													Rt.drop(rt.m_push(o_1742, Rt.ob(H2970, Rt.add(rt.at(c_1744, 0), Rt.box(0.5)), Rt.add(rt.at(c_1744, 1), Rt.box(0.5)), Rt.box((((double) (d_1746) * Rt.n(Rt.box(Math.PI))) / 2.0)))));
													break;
												}
											}
										}
									}
								}
							}
							e.L_1716 = o_1742;
						}
					} else {
						if (Rt.is(e.j_1705, "mine")) {
							{
								Object o_1752 = Rt.arr();
								for (It i1753 = rt.iter(rt.m_concat(rt.get(e.P_1709, "out"), rt.get(e.P_1709, "ins"))); i1753.next(); ) {
									Object c_1754 = i1753.v;
									{
										int d_1756 = 0;
										for (; ((double) (d_1756) < 4.0); Rt.drop((d_1756++))) {
											{
												Object x_1758 = Rt.add(rt.at(c_1754, 0), rt.at(Rt.arr(Rt.box(1), Rt.box(0), Rt.box((-1)), Rt.box(0)), d_1756));
												Object z_1759 = Rt.add(rt.at(c_1754, 1), rt.at(Rt.arr(Rt.box(0), Rt.box(1), Rt.box(0), Rt.box((-1))), d_1756));
												if ((!(Rt.truthy(costAt1215_89(u3, x_1758, z_1759))) || Rt.gt(highAt1221_90(u3, x_1758, z_1759), Rt.add(highAt1221_90(u3, rt.at(c_1754, 0), rt.at(c_1754, 1)), Rt.box(0.6))))) {
													{
														Rt.drop(rt.m_push(o_1752, Rt.ob(H2970, Rt.add(rt.at(c_1754, 0), Rt.box(0.5)), Rt.add(rt.at(c_1754, 1), Rt.box(0.5)), Rt.box((((double) (d_1756) * Rt.n(Rt.box(Math.PI))) / 2.0)))));
														break;
													}
												}
											}
										}
									}
								}
								e.L_1716 = rt.m_concat(rt.get(e.P_1709, "spots"), o_1752);
							}
						}
					}
				}
			}
		}
		if (Rt.truthy(rt.at(u3.FITS_93, e.j_1705))) {
			{
				Object M_1762 = rt.m_filter(e.L_1716, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1763_311((S1701) f, a))));
				if (Rt.truthy(rt.len(M_1762))) {
					e.L_1716 = M_1762;
				}
			}
		}
		return Rt.GO;
	}
	static Object bench16991717_312(S1701 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3018 = Rt.U;
		if (Rt.truthy(rt.len(e.L_1716))) {
			{
				double per_1768 = Math.max(1.0, Math.min(5.0, (double) ((Rt.i32((rt.nlen(e.L_1716) / e.n_1710)) | 0))));
				Object seg_1769 = rt.at(seat1100_214(u3, e.ids_1708, Math.max(e.n_1710, (double) ((Rt.i32((rt.nlen(e.L_1716) / per_1768)) | 0))), Rt.box(4)), e.id_1704);
				Object o_1770 = Rt.arr();
				{
					int k_1772 = 0;
					for (; ((double) (k_1772) < per_1768); Rt.drop((k_1772++))) {
						{
							Object s_1774 = rt.at(e.L_1716, (((Rt.n(seg_1769) * per_1768) + (double) (k_1772)) % rt.nlen(e.L_1716)));
							Rt.drop(rt.m_push(o_1770, rt.plus(rt.spread(Rt.ob(), s_1774), "w", (Rt.truthy(rt.get(s_1774, "act")) ? Rt.arr((Rt.truthy((t3018 = rt.get(s_1774, "pose"))) ? t3018 : "work"), rt.get(s_1774, "hold"), rt.get(s_1774, "act")) : pick1721_308(e, k_1772)))));
						}
					}
				}
				if (((Rt.n(seg_1769) * per_1768) < rt.nlen(e.L_1716))) {
					{
						for (It i1776 = rt.iter(o_1770); i1776.next(); ) {
							Object s_1777 = i1776.v;
							Rt.drop(rt.nput(rt.get(e.day_1703, "claim"), (Math.floor(Rt.n(rt.get(s_1777, "x"))) + (Math.floor(Rt.n(rt.get(s_1777, "z"))) * 1536.0)), (double) (1)));
						}
						return o_1770;
					}
				}
			}
		}
		Object C_1718 = ((((rt.nlen(rt.get(e.P_1709, "ins")) > 1.0) && !Rt.is(e.j_1705, "build")) && !Rt.is(e.j_1705, "water")) ? rt.get(e.P_1709, "ins") : (Rt.truthy(rt.len(rt.get(e.P_1709, "out"))) ? rt.get(e.P_1709, "out") : rt.get(e.P_1709, "ins")));
		if (!(Rt.truthy(rt.len(C_1718)))) {
			return (Object) null;
		}
		Object o_1719 = Rt.arr();
		double k_1720 = hash1119_20(u3, e.id_1704, Rt.box(5), 66.0);
		{
			int q_1779 = 0;
			for (; ((double) (q_1779) < 3.0); Rt.drop((q_1779++))) {
				Rt.drop(rt.m_push(o_1719, make1725_308(e, claim2068_350(u3, e.day_1703, C_1718, (k_1720 + ((double) (q_1779) * 2.0))), q_1779, Rt.U)));
			}
		}
		return o_1719;
	}
	static Object bench1699_307(S3 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		S1701 s1701 = new S1701(e);
		s1701.T_1702 = p0;
		s1701.day_1703 = p1;
		s1701.id_1704 = p2;
		s1701.j_1705 = p3;
		Object q1706 = bench16991706_308(s1701);
		if (q1706 != Rt.GO) return q1706;
		Object q1717 = bench16991717_312(s1701);
		if (q1717 != Rt.GO) return q1717;
		return Rt.U;
	}
	static Object pick1721_308(S1701 e, int p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		int k_1724 = p0;
		return rt.at(e.acts_1712, ((hash1119_20(u3, e.u_1713, rt.get(e.day_1703, "D"), 71.0) + (double) (k_1724)) % rt.nlen(e.acts_1712)));
	}
	static Object make1725_308(S1701 e, Object p0, int p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object c_1728 = p0;
		int k_1729 = p1;
		Object a_1730 = p2;
		return Rt.ob(H3019, Rt.add(rt.at(c_1728, 0), Rt.box(0.5)), Rt.add(rt.at(c_1728, 1), Rt.box(0.5)), ((a_1730 == Rt.U) ? Rt.box((r011126_21(u3, e.id_1704, Rt.box(k_1729), 62) * u3.TAU_41)) : a_1730), pick1721_308(e, k_1729));
	}
	static boolean anonymous1737_310(S1701 e, Object p0) {
		final Rt rt = e.rt;
		Object s_1740 = p0;
		return Rt.is(rt.get(s_1740, "k"), "tree");
	}
	static boolean anonymous1763_311(S1701 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object s_1766 = p0;
		return (rt.m_indexOf(rt.at(u3.FITS_93, e.j_1705), rt.get(s_1766, "k")) >= 0.0);
	}
	static Object planFor17801786_316(S1782 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3020 = Rt.U;
		e.id_1787 = rt.get(e.p_1785, "id");
		e.a_1788 = ageOf1162_26(u3, e.p_1785);
		e.D_1789 = rt.get(e.day_1784, "D");
		e.U_1790 = rt.get(e.day_1784, "U");
		e.j_1791 = rt.at(rt.get(e.day_1784, "job"), e.id_1787);
		e.u_1792 = rt.get(e.p_1785, "u");
		e.B_1794 = bed1663_305(u3, e.T_1783, e.day_1784, e.id_1787);
		e.segs_1795 = Rt.arr();
		e.v_1796 = (((e.a_1788 < 14.0) ? 3.2 : ((e.a_1788 > 66.0) ? 1.7 : (2.5 + (r011126_21(u3, e.u_1792, Rt.box(1), 81) * 0.5)))) * Math.max(1.0, (800.0 / Rt.n(rt.get(e.day_1784, "len")))));
		if (!(Rt.truthy(e.B_1794))) {
			return hermit1946_344(u3, e.T_1783, e.day_1784, e.p_1785, e.v_1796);
		}
		e.late_1797 = (((rt.m_indexOf((Rt.truthy((t3020 = rt.at(rt.get(e.day_1784, "home"), rt.get(rt.at(rt.get(e.day_1784, "tile"), e.id_1787), "h")))) ? t3020 : Rt.arr()), e.id_1787) * 1.6) / Rt.n(e.U_1790)) + (rr1809_316(e, 80) * 0.12));
		e.cur_1798 = e.B_1794;
		Rt.drop(rt.m_push(e.segs_1795, Rt.ob(H3021, Rt.box(0), Rt.box(0), Rt.box(0), (Object) null, e.B_1794, "sleep", "asleep", (Object) null, "bed")));
		e.h_1804 = Rt.U;
		e.wake_1805 = ((e.a_1788 < 14.0) ? (6.9 + (rr1809_316(e, 83) * 0.5)) : ((e.a_1788 > 66.0) ? (5.6 + (rr1809_316(e, 83) * 0.8)) : (5.9 + (rr1809_316(e, 83) * 0.9))));
		return Rt.GO;
	}
	static Object planFor17801915_331(S1914 e) {
		final Rt rt = e.rt;
		final S1782 u1782 = e.up;
		final S3 u3 = e.up.up;
		Object t3033 = Rt.U; Object t3034 = Rt.U; Object t3035 = Rt.U; Object t3039 = Rt.U;
		Rt.drop(home1826_320(u1782, u1782.wake_1805, 8.0, ((u1782.a_1788 > 66.0) ? "having breakfast slowly" : "eating breakfast"), (Object) null, Rt.ob(H3031, "bread")));
		if ((((Rt.truthy(rt.get(u1782.p_1785, "f")) && (Rt.n(rt.get(rt.get(u1782.p_1785, "tr"), "devout")) > 0.72)) && !Rt.is(u1782.j_1791, "priest")) && Rt.truthy(rt.get(kinds975_197(u3, u1782.T_1783), "shrine")))) {
			{
				Object i_1921 = one1263_198(u3, u1782.T_1783, u1782.u_1792, Rt.arr("shrine", "temple"));
				Object P_1922 = place873_186(u3, u1782.T_1783, i_1921);
				Object L_1923 = (Rt.truthy(rt.len(rt.get(P_1922, "spots"))) ? rt.get(P_1922, "spots") : (Object) null);
				Object s_1924 = ((Rt.truthy(L_1923) && (rt.nlen(L_1923) > 5.0)) ? claim2068_350(u3, u1782.day_1784, L_1923, hash1119_20(u3, u1782.u_1792, Rt.box(1), 91.0)) : near1993_351(u3, u1782.T_1783, u1782.day_1784, u1782.id_1787, 91.0, i_1921));
				Rt.drop(go1813_319(u1782, Rt.box((u1782.wake_1805 + 0.45)), Rt.box(8), s_1924, Rt.ob(H3032, "pray", "pray", "saying a morning prayer", "off to the shrine", Rt.box((Rt.n(u1782.U_1790) * 0.2)))));
			}
		}
		e.off_1916 = (Rt.truthy((t3035 = (Rt.truthy((t3034 = (Rt.truthy((t3033 = rt.get(u1782.day_1784, "rest"))) ? Rt.box(!Rt.is(u1782.j_1791, "priest")) : t3033))) ? Rt.box(!Rt.is(u1782.j_1791, "heal")) : t3034))) ? Rt.box(!Rt.is(u1782.j_1791, "tavern")) : t3035);
		double w0_1917 = (7.4 + (rr1809_316(u1782, 92) * 0.7));
		boolean done_1918 = false;
		if ((u1782.a_1788 > 70.0)) {
			{
				Object s_1926 = near1993_351(u3, u1782.T_1783, u1782.day_1784, u1782.id_1787, 93.0, rt.get(rt.at(rt.get(u1782.day_1784, "tile"), u1782.id_1787), "h"));
				Rt.drop(go1813_319(u1782, Rt.box(9), Rt.box(11.5), s_1926, Rt.ob(H3028, "rest", "stand", rt.at(Rt.arr("watching the street", "complaining about the wind", "telling a long story about a ladder to nobody", "feeding a pigeon"), (hash1119_20(u3, u1782.u_1792, u1782.D_1789, 94.0) % 4.0)))));
			}
		} else {
			if (Rt.truthy(e.off_1916)) {
				{
					Object s_1928 = near1993_351(u3, u1782.T_1783, u1782.day_1784, u1782.id_1787, 95.0, quiet2050_293(u3, u1782.T_1783, Rt.add(u1782.u_1792, u1782.D_1789)));
					Rt.drop(go1813_319(u1782, Rt.box(9), Rt.box(10.4), s_1928, Rt.ob(H3028, "rest", "stand", rt.at(Rt.arr("looking at the view", "having a morning off", "doing nothing, on purpose", "admiring somebody else's beetroot"), (hash1119_20(u3, u1782.u_1792, u1782.D_1789, 96.0) % 4.0)))));
				}
			} else {
				if ((Rt.is(u1782.j_1791, "teach") && Rt.truthy(rt.get(u1782.day_1784, "klass")))) {
					{
						Rt.drop(join21856_322(u1782, rt.get(u1782.day_1784, "klass")));
						done_1918 = true;
					}
				} else {
					if (Rt.is(u1782.j_1791, "heal")) {
						{
							Rt.drop(rounds1863_342(u1782, 8.0, 4));
							done_1918 = true;
						}
					} else {
						{
							Rt.drop(job1835_320(u1782, Rt.box(w0_1917), 12, Rt.U));
							done_1918 = true;
							Object q_1932 = meet1847_321(u1782, "break", Rt.ob(H3038, "having a break", "putting the tools down for a minute"));
							if (Rt.truthy(q_1932)) {
								Rt.drop(job1835_320(u1782, q_1932, 12, Rt.U));
							}
						}
					}
				}
			}
		}
		u1782.h_1804 = (Rt.truthy((t3039 = join21856_322(u1782, rt.get(u1782.day_1784, "asm")))) ? t3039 : (Rt.truthy(rt.get(u1782.day_1784, "rest")) ? meet1847_321(u1782, "am", Rt.U) : Rt.box(0)));
		if ((((((Rt.truthy(u1782.h_1804) && !(Rt.truthy(e.off_1916))) && (u1782.a_1788 <= 70.0)) && Rt.truthy(rt.get(u1782.day_1784, "asm"))) && (Rt.n(u1782.h_1804) < 12.0)) && !Rt.is(u1782.j_1791, "priest"))) {
			{
			}
		}
		u1782.h_1804 = meet1847_321(u1782, "noon", Rt.U);
		if (!(Rt.truthy(u1782.h_1804))) {
			{
				if (((done_1918 && ((Rt.is(u1782.j_1791, "wood") || Rt.is(u1782.j_1791, "mine")) || ((hash1119_20(u3, u1782.u_1792, u1782.D_1789, 97.0) % 3.0) == 0))) && Rt.is(rt.get(rt.at(u1782.segs_1795, (rt.nlen(u1782.segs_1795) - 1.0)), "k"), "work"))) {
					{
						Object l_1936 = rt.at(u1782.segs_1795, (rt.nlen(u1782.segs_1795) - 1.0));
						Rt.drop(rt.set(l_1936, "end", Rt.box(((12.1 - 3.0) * Rt.n(u1782.U_1790)))));
						if (Rt.gt(rt.get(l_1936, "end"), rt.get(l_1936, "arr"))) {
							Rt.drop(rt.m_push(u1782.segs_1795, rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.spread(Rt.ob(), l_1936), "from", rt.get(l_1936, "end")), "arr", rt.get(l_1936, "end")), "end", Rt.box(1000000000)), "r", (Object) null), "wk", (Object) null), "pose", "sit"), "hold", "bread"), "act", "eating lunch off a knee"), "k", "eat"), "min", Rt.box(0))));
						} else {
							Rt.drop(rt.set(l_1936, "end", Rt.box(1000000000)));
						}
					}
				} else {
					Rt.drop(home1826_320(u1782, 12.0, 13.0, "eating lunch", (Object) null, Rt.ob(H3031, "bread")));
				}
			}
		}
		return Rt.GO;
	}
	static Object planFor17801919_338(S1914 e) {
		final Rt rt = e.rt;
		final S1782 u1782 = e.up;
		final S3 u3 = e.up.up;
		if ((u1782.a_1788 > 66.0)) {
			{
				if (!(Rt.truthy(meet1847_321(u1782, "aft", Rt.U)))) {
					Rt.drop(home1826_320(u1782, 14.0, 17.0, "having a nap in a chair", "sit", Rt.U));
				}
			}
		} else {
			if (Rt.truthy(e.off_1916)) {
				{
					Object s_1939 = near1993_351(u3, u1782.T_1783, u1782.day_1784, u1782.id_1787, 98.0, quiet2050_293(u3, u1782.T_1783, Rt.add(Rt.add(u1782.u_1792, u1782.D_1789), Rt.box(1))));
					Rt.drop(go1813_319(u1782, Rt.box(13.4), Rt.box(16), s_1939, Rt.ob(H3029, "rest", rt.at(Rt.arr("stand", "read", "play", "stand"), (hash1119_20(u3, u1782.u_1792, u1782.D_1789, 99.0) % 4.0)), (((hash1119_20(u3, u1782.u_1792, u1782.D_1789, 99.0) % 4.0) == 1) ? "book" : (Object) null), rt.at(Rt.arr("skimming stones, badly", "reading", "kicking a ball about", "walking off lunch"), (hash1119_20(u3, u1782.u_1792, u1782.D_1789, 99.0) % 4.0)))));
				}
			} else {
				if (Rt.is(u1782.j_1791, "heal")) {
					Rt.drop(rounds1863_342(u1782, 13.2, 3));
				} else {
					Rt.drop(job1835_320(u1782, Rt.box(((double) (13) + (rr1809_316(u1782, 100) * 0.4))), 17, Rt.U));
				}
			}
		}
		if ((Rt.is(u1782.j_1791, "wood") || Rt.is(u1782.j_1791, "mine"))) {
			{
				Object K_1941 = kinds975_197(u3, u1782.T_1783);
				Object i_1942 = one1263_198(u3, u1782.T_1783, Rt.box(1), Rt.arr("store", "market", "well"));
				Object s_1943 = (Rt.truthy(K_1941) ? near1993_351(u3, u1782.T_1783, u1782.day_1784, u1782.id_1787, 101.0, i_1942) : (Object) null);
				Rt.drop(go1813_319(u1782, Rt.box(16.4), Rt.box(17.4), s_1943, Rt.ob(H3042, "work", u1782.j_1791, "carry", (Rt.is(u1782.j_1791, "wood") ? "plank" : "stone"), (Rt.is(u1782.j_1791, "wood") ? "plank" : "stone"), (Rt.is(u1782.j_1791, "wood") ? "stacking the day's wood" : "tipping out the day's stone"), (Rt.is(u1782.j_1791, "wood") ? "carrying wood home" : "carrying stone home"), Rt.box(8))));
			}
		}
		u1782.h_1804 = join21856_322(u1782, rt.get(u1782.day_1784, "serve"));
		if (!(Rt.truthy(u1782.h_1804))) {
			u1782.h_1804 = meet1847_321(u1782, "eve", Rt.U);
		}
		if (!(Rt.truthy(u1782.h_1804))) {
			Rt.drop(home1826_320(u1782, 17.2, 19.0, rt.at(Rt.arr("mending a boot", "sweeping the same bit of floor", "watching the pot", "sharpening a knife that was already sharp", "moving the furniture back"), (hash1119_20(u3, u1782.u_1792, u1782.D_1789, 102.0) % 5.0)), "work", Rt.U));
		}
		Rt.drop(home1826_320(u1782, (Rt.truthy(u1782.h_1804) ? 18.4 : 19.0), 21.0, "eating supper", (Object) null, Rt.ob(H3031, "soup")));
		if ((Rt.truthy(rt.get(kinds975_197(u3, u1782.T_1783), "tavern")) && ((hash1119_20(u3, u1782.u_1792, u1782.D_1789, 103.0) % 6.0) == 0))) {
			{
				Object s_1945 = near1993_351(u3, u1782.T_1783, u1782.day_1784, u1782.id_1787, 104.0, one1263_198(u3, u1782.T_1783, u1782.u_1792, Rt.arr("tavern")));
				Rt.drop(go1813_319(u1782, Rt.box(20), Rt.box(21.4), s_1945, Rt.ob(H3029, "rest", "stand", "soup", "having one more before bed")));
			}
		}
		Rt.drop(go1813_319(u1782, Rt.box(((u1782.a_1788 > 66.0) ? 20.4 : ((double) (21) + (rr1809_316(u1782, 105) * 1.2)))), Rt.box(27), u1782.B_1794, Rt.ob(H3027, Rt.box(1), "bed", "sleep", "asleep", "going home to bed")));
		return Rt.GO;
	}
	static Object planFor17801807_324(S1782 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		boolean t3023 = false; Object t3024 = Rt.U;
		if ((e.a_1788 < 3.0)) {
			{
				Rt.drop(home1826_320(e, 8.0, 12.0, "learning to stand up", "sit", Rt.U));
				Rt.drop(go1813_319(e, Rt.box(12.5), Rt.box(14), e.B_1794, Rt.ob(H3022, "sleep", "having a nap", "bed")));
				Rt.drop(home1826_320(e, 15.0, 18.0, "banging a spoon on the floor", "play", Rt.U));
			}
		} else {
			if (Rt.is(e.j_1791, "guard")) {
				{
					S1875 s1875 = new S1875(e);
					Rt.drop(home1826_320(e, 11.0, 12.0, "eating breakfast at the wrong time", Rt.U, Rt.U));
					Rt.drop(join21856_322(e, ((Rt.truthy(rt.get(e.day_1784, "asm")) && (Rt.n(rt.get(rt.get(e.day_1784, "asm"), "h0")) > 10.0)) ? rt.get(e.day_1784, "asm") : (Object) null)));
					Object K_1876 = kinds975_197(u3, e.T_1783);
					s1875.R_1877 = Rt.arr();
					Object G_1879 = (Object) null;
					try {
						{
							Object q_1889 = (!Rt.is(rt.typeofGlob("Walls"), "undefined") ? rt.glob("Walls") : (Rt.truthy((t3024 = ((t3023 = !Rt.is(rt.typeofGlob("window"), "undefined")) ? rt.get(rt.glob("window"), "Walls") : Rt.box(t3023)))) ? t3024 : rt.get(u3.Life_178, "Walls")));
							G_1879 = ((Rt.truthy(q_1889) && Rt.truthy(rt.get(q_1889, "gates"))) ? rt.callM(q_1889, "gates", rt.get(e.T_1783, "id")) : (Object) null);
						}
					} catch (RuntimeException | StackOverflowError x1890) {
						Object e_1891 = Rt.U;
						Rt.drop((e_1891 = rt.caught(x1890)));
						{
							G_1879 = (Object) null;
						}
					}
					if (Rt.truthy(G_1879)) {
						for (It i1893 = rt.iter(rt.m_slice(G_1879, Rt.box(0), Rt.box(4))); i1893.next(); ) {
							Object g_1894 = i1893.v;
							{
								double x_1896 = Math.floor(Rt.n(rt.get(g_1894, "x")));
								double z_1897 = Math.floor(Rt.n(rt.get(g_1894, "z")));
								double i_1898 = ((double) ((Rt.i32(x_1896) >> 4)) + ((double) ((Rt.i32(z_1897) >> 4)) * (double) (u3.W_37)));
								if ((can1237_180(u3, e.T_1783, Rt.box(x_1896), Rt.box(z_1897)) && Rt.truthy(rt.at(u3.tiles_68, i_1898)))) {
									Rt.drop(rt.m_push(s1875.R_1877, Rt.arr(Rt.ob(H2970, Rt.box((x_1896 + 0.5)), Rt.box((z_1897 + 0.5)), Rt.box(StrictMath.atan2((z_1897 - (Rt.n(rt.get(rt.get(e.T_1783, "t"), "y")) * 16.0)), (x_1896 - (Rt.n(rt.get(rt.get(e.T_1783, "t"), "x")) * 16.0))))), "guarding the gate")));
								}
							}
						}
					}
					for (It i1899 = rt.iter(Rt.arr("market", "store", "forge", "well")); i1899.next(); ) {
						Object k_1900 = i1899.v;
						if (Rt.truthy(rt.at(K_1876, k_1900))) {
							Rt.drop(add1880_326(s1875, rt.at(rt.at(K_1876, k_1900), 0), (Rt.is(k_1900, "store") ? "checking the locks" : (Rt.is(k_1900, "well") ? "listening to a hedge" : "on watch"))));
						}
					}
					if (!(Rt.truthy(rt.len(s1875.R_1877)))) {
						Rt.drop(add1880_326(s1875, Rt.add(rt.get(rt.get(e.T_1783, "t"), "x"), Rt.box((Rt.n(rt.get(rt.get(e.T_1783, "t"), "y")) * (double) (u3.W_37)))), "on watch"));
					}
					{
						int k_1902 = 0;
						double h_1903 = 14.0;
						for (; ((h_1903 < 24.4) && Rt.truthy(rt.len(s1875.R_1877))); Rt.drop((k_1902++)), Rt.drop((h_1903 = (h_1903 + 1.4)))) {
							{
								Object q_1905 = rt.at(s1875.R_1877, (((double) (k_1902) + hash1119_20(u3, e.id_1787, e.D_1789, 86.0)) % rt.nlen(s1875.R_1877)));
								Rt.drop(go1813_319(e, Rt.box(h_1903), Rt.box((h_1903 + 1.4)), rt.spread(Rt.ob(), rt.at(q_1905, 0)), Rt.ob(H3026, "work", e.j_1791, "stand", ((h_1903 > 18.0) ? "lantern" : "shield"), ((h_1903 > 18.0) ? "lantern" : "shield"), rt.at(q_1905, 1), ((h_1903 > 18.0) ? "doing the rounds with a lantern" : "doing the rounds"))));
								if (((h_1903 > 18.0) && (h_1903 < 19.4))) {
									{
										Rt.drop(home1826_320(e, 19.0, 19.6, "eating supper standing up", Rt.U, Rt.U));
										h_1903 = 18.6;
									}
								}
							}
						}
					}
					Rt.drop(go1813_319(e, Rt.box(25), Rt.box(27), e.B_1794, Rt.ob(H3027, Rt.box(1), "bed", "sleep", "asleep", "going home to bed")));
				}
			} else {
				if ((e.a_1788 < 14.0)) {
					{
						Rt.drop(home1826_320(e, e.wake_1805, 8.0, "eating breakfast", Rt.U, Rt.U));
						Object k_1908 = join21856_322(e, rt.get(e.day_1784, "klass"));
						if (!(Rt.truthy(k_1908))) {
							{
								if ((e.a_1788 > 5.0)) {
									{
										Object s_1911 = near1993_351(u3, e.T_1783, e.day_1784, e.id_1787, 87.0, Rt.U);
										Rt.drop(go1813_319(e, Rt.box(8.5), Rt.box(10), s_1911, Rt.ob(H3028, "play", "play", rt.at(Rt.arr("hitting a puddle with a stick", "wearing a bucket as a hat", "chasing a chicken backwards", "being a wolf", "burying a spoon"), (hash1119_20(u3, e.u_1792, e.D_1789, 88.0) % 5.0)))));
									}
								}
							}
						}
						Rt.drop(join21856_322(e, rt.get(e.day_1784, "asm")));
						Rt.drop(home1826_320(e, 12.0, 13.0, "eating lunch", Rt.U, Rt.U));
						e.h_1804 = meet1847_321(e, "aft", Rt.U);
						if ((!(Rt.truthy(e.h_1804)) && (e.a_1788 > 8.0))) {
							{
								Object s_1913 = near1993_351(u3, e.T_1783, e.day_1784, e.id_1787, 89.0, Rt.U);
								Rt.drop(go1813_319(e, Rt.box(14), Rt.box(16), s_1913, Rt.ob(H3029, "work", "carry", "bucket", "fetching water, mostly")));
							}
						}
						if ((Rt.truthy(e.h_1804) || (e.a_1788 > 8.0))) {
							Rt.drop(home1826_320(e, 17.0, 19.0, "telling everyone about their day", Rt.U, Rt.U));
						}
						if (!(Rt.truthy(join21856_322(e, rt.get(e.day_1784, "serve"))))) {
							Rt.drop(home1826_320(e, 17.6, 19.0, "helping, in a way", Rt.U, Rt.U));
						}
						Rt.drop(home1826_320(e, 19.0, 20.0, "eating supper", Rt.U, Rt.U));
						Rt.drop(go1813_319(e, Rt.box(((double) (20) + (rr1809_316(e, 90) * 0.7))), Rt.box(27), e.B_1794, Rt.ob(H3027, Rt.box(1), "bed", "sleep", "asleep", "being sent to bed")));
					}
				} else {
					{
						S1914 s1914 = new S1914(e);
						planFor17801915_331(s1914);
						planFor17801919_338(s1914);
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object planFor17801808_343(S1782 e) {
		final Rt rt = e.rt;
		if ((!Rt.is(rt.get(rt.at(e.segs_1795, (rt.nlen(e.segs_1795) - 1.0)), "k"), "bed") || !Rt.same(e.cur_1798, e.B_1794))) {
			Rt.drop(go1813_319(e, Rt.box(23), Rt.box(27), e.B_1794, Rt.ob(H3027, Rt.box(1), "bed", "sleep", "asleep", "going home to bed")));
		}
		return Rt.ob(H3047, e.D_1789, rt.get(e.day_1784, "len"), e.day_1784, e.segs_1795, e.id_1787, e.u_1792, Rt.box(((e.a_1788 < 14.0) ? 1 : 0)), Rt.box(e.a_1788));
	}
	static Object planFor1780_315(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		S1782 s1782 = new S1782(e);
		s1782.T_1783 = p0;
		s1782.day_1784 = p1;
		s1782.p_1785 = p2;
		Object q1786 = planFor17801786_316(s1782);
		if (q1786 != Rt.GO) return q1786;
		planFor17801807_324(s1782);
		Object q1808 = planFor17801808_343(s1782);
		if (q1808 != Rt.GO) return q1808;
		return Rt.U;
	}
	static double rr1809_316(S1782 e, int p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		int n_1812 = p0;
		return r011126_21(u3, e.u_1792, e.D_1789, n_1812);
	}
	static boolean go1813_319(S1782 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3048 = Rt.U; Object t3050 = Rt.U;
		Object h0_1816 = p0;
		Object h1_1817 = p1;
		Object s_1818 = p2;
		Object o_1819 = p3;
		if (!(Rt.truthy(s_1818))) {
			return false;
		}
		Object last_1820 = rt.at(e.segs_1795, (rt.nlen(e.segs_1795) - 1.0));
		double from_1821 = Math.max(Rt.n(Rt.add(rt.get(last_1820, "arr"), (Rt.truthy((t3048 = rt.get(last_1820, "min"))) ? t3048 : Rt.box(0)))), (((Rt.n(h0_1816) - 3.0) + e.late_1797) * Rt.n(e.U_1790)));
		Object r_1822 = (Rt.same(s_1818, e.cur_1798) ? (Object) null : leg635_141(u3, e.cur_1798, s_1818));
		if ((!Rt.same(s_1818, e.cur_1798) && !(Rt.truthy(r_1822)))) {
			return false;
		}
		Object L_1823 = (Rt.truthy(r_1822) ? rt.get(r_1822, "L") : Rt.box(0));
		double vv_1824 = ((Rt.truthy(o_1819) && Rt.truthy(rt.get(o_1819, "run"))) ? (e.v_1796 * 1.5) : e.v_1796);
		double arr_1825 = (from_1821 + (Rt.n(L_1823) / vv_1824));
		if (((arr_1825 > (((Rt.n(h1_1817) - 3.0) * Rt.n(e.U_1790)) - 2.0)) && !((Rt.truthy(o_1819) && Rt.truthy(rt.get(o_1819, "must")))))) {
			return false;
		}
		Rt.drop(rt.set(last_1820, "end", Rt.box(from_1821)));
		Rt.drop(rt.m_push(e.segs_1795, rt.spread(Rt.ob(H3049, Rt.box(from_1821), Rt.box(arr_1825), Rt.box(1000000000), r_1822, Rt.box(vv_1824), s_1818, (Rt.truthy((t3050 = rt.get(s_1818, "pose"))) ? t3050 : "stand"), "", (Object) null, "", Rt.box(0)), o_1819)));
		e.cur_1798 = s_1818;
		return true;
	}
	static boolean home1826_320(S1782 e, double p0, double p1, Object p2, Object p3, Object p4) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3052 = Rt.U; Object t3053 = Rt.U; Object t3054 = Rt.U;
		double h_1829 = p0;
		double h1_1830 = p1;
		Object act_1831 = p2;
		Object pose_1832 = p3;
		Object x_1833 = p4;
		Object s_1834 = table1679_306(u3, e.T_1783, e.day_1784, e.id_1787);
		return go1813_319(e, Rt.box(h_1829), Rt.box(h1_1830), s_1834, rt.spread(Rt.ob(H3028, "home", (Rt.truthy((t3054 = (Rt.truthy((t3052 = pose_1832)) ? t3052 : (Rt.truthy((t3053 = s_1834)) ? rt.get(s_1834, "pose") : t3053)))) ? t3054 : "stand"), act_1831), x_1833));
	}
	static boolean job1835_320(S1782 e, Object p0, int p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object h0_1838 = p0;
		int h1_1839 = p1;
		Object x_1840 = p2;
		Object L_1841 = bench1699_307(u3, e.T_1783, e.day_1784, e.id_1787, e.j_1791);
		if ((!(Rt.truthy(L_1841)) || !(Rt.truthy(rt.len(L_1841))))) {
			return false;
		}
		Object w_1842 = rt.get(rt.at(L_1841, 0), "w");
		if ((rt.nlen(L_1841) > 1.0)) {
			{
				double k_1844 = (rt.nlen(L_1841) - 1.0);
				for (; (k_1844 > 0.0); Rt.drop((k_1844--))) {
					{
						Object r_1846 = leg635_141(u3, rt.at(L_1841, 0), rt.at(L_1841, k_1844));
						if ((!(Rt.truthy(r_1846)) || (Rt.n(rt.get(r_1846, "L")) > 26.0))) {
							Rt.drop(rt.m_splice(L_1841, Rt.box(k_1844), Rt.box(1)));
						}
					}
				}
			}
		}
		return go1813_319(e, h0_1838, Rt.box(h1_1839), rt.at(L_1841, 0), rt.spread(Rt.ob(H3055, "work", e.j_1791, rt.get(rt.at(rt.get(e.day_1784, "tile"), e.id_1787), "w"), rt.at(w_1842, 0), rt.at(w_1842, 1), rt.at(w_1842, 2), ((rt.nlen(L_1841) > 1.0) ? L_1841 : (Object) null), Rt.box(Math.max(14.0, (Rt.n(e.U_1790) * 0.5))), rt.at(w_1842, 1), "off to work"), x_1840));
	}
	static Object meet1847_321(S1782 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3058 = Rt.U;
		Object slot_1850 = p0;
		Object extra_1851 = p1;
		Object g_1852 = rt.at(rt.at(rt.get(e.day_1784, "slot"), slot_1850), e.id_1787);
		if (!(Rt.truthy(g_1852))) {
			return Rt.box(0);
		}
		if (Rt.is(rt.get(g_1852, "k"), "game")) {
			{
				double n_1854 = rt.m_indexOf(rt.get(g_1852, "m"), e.id_1787);
				Object P_1855 = rt.m_concat(rt.m_slice(rt.get(g_1852, "pts"), Rt.box(n_1854)), rt.m_slice(rt.get(g_1852, "pts"), Rt.box(0), Rt.box(n_1854)));
				return (go1813_319(e, rt.get(g_1852, "h0"), rt.get(g_1852, "h1"), rt.at(P_1855, 0), Rt.ob(H3056, "play", g_1852, "play", "playing a game with no rules", P_1855, Rt.box(4.5), Rt.box(1), "running about", Rt.box(1))) ? rt.get(g_1852, "h1") : Rt.box(0));
			}
		}
		return (go1813_319(e, rt.get(g_1852, "h0"), rt.get(g_1852, "h1"), member2059_301(u3, g_1852, e.id_1787), rt.spread(Rt.ob(H3057, "group", g_1852, "listen", (Rt.is(rt.get(g_1852, "k"), "lunch") ? "bread" : (Object) null), (Rt.truthy((t3058 = rt.at(u3.WORDS_122, rt.get(g_1852, "k")))) ? t3058 : "talking"), (Rt.is(rt.get(g_1852, "k"), "court") ? "going to meet somebody, slowly, to look casual" : "going to see who is about")), extra_1851)) ? rt.get(g_1852, "h1") : Rt.box(0));
	}
	static Object join21856_322(S1782 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3059 = Rt.U;
		Object g_1859 = p0;
		if ((!(Rt.truthy(g_1859)) || !(Rt.truthy(rt.at(rt.get(g_1859, "has"), e.id_1787))))) {
			return Rt.box(0);
		}
		boolean hd_1860 = Rt.same(rt.get(g_1859, "head"), e.id_1787);
		Object s_1861 = (hd_1860 ? rt.get(g_1859, "f") : rt.at(rt.get(g_1859, "l"), rt.at(rt.get(g_1859, "at"), e.id_1787)));
		Object q_1862 = (Rt.truthy((t3059 = rt.at(u3.PH_118, rt.get(g_1859, "k")))) ? t3059 : Rt.arr("listen", (Object) null, "talk"));
		return (go1813_319(e, Rt.box((Rt.n(rt.get(g_1859, "h0")) - (hd_1860 ? 0.25 : 0.05))), rt.get(g_1859, "h1"), s_1861, Rt.ob(H3057, "crowd", g_1859, (hd_1860 ? rt.at(q_1862, 2) : (((Rt.is(rt.get(g_1859, "k"), "party") && Rt.truthy(s_1861)) && ((hash1119_20(u3, e.id_1787, e.D_1789, 82.0) % 4.0) == 0)) ? "dance" : (Rt.is(rt.get(g_1859, "k"), "class") ? "sit" : rt.at(q_1862, 0)))), (hd_1860 ? (Object) null : rt.at(q_1862, 1)), (hd_1860 ? rt.get(g_1859, "lead") : rt.get(g_1859, "words")), (Rt.is(rt.get(g_1859, "k"), "funeral") ? "on the way to a funeral" : (Rt.is(rt.get(g_1859, "k"), "class") ? "on the way to school" : "going to see what is happening")))) ? rt.get(g_1859, "h1") : Rt.box(0));
	}
	static Object rounds1863_342(S1782 e, double p0, int p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3061 = Rt.U;
		double h0_1866 = p0;
		int n_1867 = p1;
		Object L_1868 = (Rt.truthy((t3061 = rt.get(kinds975_197(u3, e.T_1783), "house"))) ? t3061 : Rt.arr());
		Object w_1869 = Rt.arr("looking at a sore knee", "delivering soup", "asking somebody to say aah", "recommending a lie-down");
		{
			int k_1871 = 0;
			for (; ((double) (k_1871) < (double) (n_1867)); Rt.drop((k_1871++))) {
				{
					Object i_1873 = (Rt.truthy(rt.len(L_1868)) ? rt.at(L_1868, (hash1119_20(u3, e.u_1792, Rt.box(((Rt.n(e.D_1789) * 9.0) + (double) (k_1871))), ((double) (106) + (double) ((Rt.i32(h0_1866) | 0)))) % rt.nlen(L_1868))) : Rt.box((-1)));
					if (((Rt.n(i_1873) < 0.0) || Rt.same(i_1873, rt.get(rt.at(rt.get(e.day_1784, "tile"), e.id_1787), "h")))) {
						continue;
					}
					Rt.drop(go1813_319(e, Rt.box((h0_1866 + (double) (k_1871))), Rt.box(((h0_1866 + (double) (k_1871)) + (double) (1))), near1993_351(u3, e.T_1783, e.day_1784, e.id_1787, ((double) (107) + (double) (k_1871)), i_1873), Rt.ob(H3026, "work", "heal", (Rt.truthy(((double) (k_1871) % 2.0)) ? "talk" : "work"), (Rt.truthy(((double) (k_1871) % 2.0)) ? "soup" : "basket"), "basket", rt.at(w_1869, (hash1119_20(u3, e.u_1792, Rt.add(e.D_1789, Rt.box(k_1871)), 108.0) % 4.0)), "on the way to a patient")));
				}
			}
		}
		return Rt.U;
	}
	static Object add1880_326(S1875 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		final S1782 u1782 = e.up;
		Object i_1883 = p0;
		Object w_1884 = p1;
		Object C_1885 = centres991_201(u3, u1782.T_1783, i_1883);
		if (Rt.truthy(rt.len(C_1885))) {
			{
				Object c_1887 = rt.at(C_1885, (hash1119_20(u3, u1782.id_1787, i_1883, 84.0) % Math.min(3.0, rt.nlen(C_1885))));
				Rt.drop(rt.m_push(e.R_1877, Rt.arr(Rt.ob(H2970, Rt.add(rt.at(c_1887, 0), Rt.box(0.5)), Rt.add(rt.at(c_1887, 1), Rt.box(0.5)), Rt.box((r011126_21(u3, u1782.id_1787, i_1883, 85) * u3.TAU_41))), w_1884)));
			}
		}
		return Rt.U;
	}
	static Object hermit1946_344(S3 e, Object p0, Object p1, Object p2, double p3) {
		final Rt rt = e.rt;
		Object t3064 = Rt.U;
		S1948 s1948 = new S1948(e);
		Object T_1949 = p0;
		s1948.day_1950 = p1;
		s1948.p_1951 = p2;
		double v_1952 = p3;
		s1948.n_1953 = rt.at(e.tiles_68, rt.get(rt.at(rt.get(s1948.day_1950, "tile"), rt.get(s1948.p_1951, "id")), "h"));
		Object U_1954 = rt.get(s1948.day_1950, "U");
		Object i_1955 = rt.get(rt.at(rt.get(s1948.day_1950, "tile"), rt.get(s1948.p_1951, "id")), "h");
		Object by_1956 = Rt.ob();
		s1948.x0_1957 = ((Rt.n(i_1955) % (double) (e.W_37)) * 16.0);
		s1948.z0_1958 = ((double) ((Rt.i32((Rt.n(i_1955) / (double) (e.W_37))) | 0)) * 16.0);
		if (!(Rt.truthy(s1948.n_1953))) {
			return (Object) null;
		}
		Object L_1959 = (Object) null;
		{
			int k_1968 = 0;
			for (; ((double) (k_1968) < 256.0); Rt.drop((k_1968++))) {
				if ((Rt.truthy(rt.at(rt.get(s1948.n_1953, "c"), k_1968)) && !Rt.same(rt.at(rt.get(s1948.n_1953, "c"), k_1968), 9))) {
					{
						Object q_1970 = rt.put(by_1956, rt.at(rt.get(s1948.n_1953, "lab"), k_1968), (Rt.truthy((t3064 = rt.at(by_1956, rt.at(rt.get(s1948.n_1953, "lab"), k_1968)))) ? t3064 : Rt.arr()));
						Rt.drop(rt.m_push(q_1970, Rt.box(k_1968)));
						if ((!(Rt.truthy(L_1959)) || Rt.gt(rt.len(q_1970), rt.len(L_1959)))) {
							L_1959 = q_1970;
						}
					}
				}
			}
		}
		if ((!(Rt.truthy(L_1959)) || (rt.nlen(L_1959) < 12.0))) {
			return (Object) null;
		}
		Object roof_1960 = rt.m_filter(L_1959, new Fn(s1948, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1971_346((S1948) f, a)));
		Object M_1961 = ((rt.nlen(roof_1960) > 6.0) ? roof_1960 : L_1959);
		Object B_1963 = rt.plus(rt.spread(Rt.ob(), spot1975_346(s1948, M_1961, 1.0)), "pose", "sleep");
		Object segs_1964 = Rt.arr(Rt.ob(H3021, Rt.box(0), Rt.box(0), Rt.box(0), (Object) null, B_1963, "sleep", "asleep", (Object) null, "bed"));
		Object cur_1965 = B_1963;
		Object acts_1966 = Rt.arr(Rt.arr(Rt.box(6.6), "eating breakfast", "stand", "bread", M_1961), Rt.arr(Rt.box(8.2), rt.at(Rt.arr("waiting for somebody to build a bridge", "waving at the town", "digging over the yard", "throwing stones to see how far it is"), (hash1119_20(e, rt.get(s1948.p_1951, "u"), rt.get(s1948.day_1950, "D"), 69.0) % 4.0)), rt.at(Rt.arr("stand", "wave", "dig", "play"), (hash1119_20(e, rt.get(s1948.p_1951, "u"), rt.get(s1948.day_1950, "D"), 69.0) % 4.0)), (Object) null, L_1959), Rt.arr(Rt.box(12), "eating lunch", "stand", "bread", M_1961), Rt.arr(Rt.box(13.2), rt.at(Rt.arr("chopping firewood", "talking to a goat about the river", "mending the fence"), (hash1119_20(e, rt.get(s1948.p_1951, "u"), rt.get(s1948.day_1950, "D"), 70.0) % 3.0)), rt.at(Rt.arr("chop", "talk", "hammer"), (hash1119_20(e, rt.get(s1948.p_1951, "u"), rt.get(s1948.day_1950, "D"), 70.0) % 3.0)), (Object) null, L_1959), Rt.arr(Rt.box(18), "eating supper", "stand", "soup", M_1961), Rt.arr(Rt.box(21), "asleep", "sleep", (Object) null, (Object) null));
		{
			int q_1986 = 0;
			for (; ((double) (q_1986) < rt.nlen(acts_1966)); Rt.drop((q_1986++))) {
				{
					Object a_1988 = rt.at(acts_1966, q_1986);
					Object s_1989 = (Rt.truthy(rt.at(a_1988, 4)) ? spot1975_346(s1948, rt.at(a_1988, 4), ((double) (q_1986) + (double) (2))) : B_1963);
					Object r_1990 = leg635_141(e, cur_1965, s_1989);
					if (!(Rt.truthy(r_1990))) {
						continue;
					}
					Object last_1991 = rt.at(segs_1964, (rt.nlen(segs_1964) - 1.0));
					double from_1992 = (((rt.nat(a_1988, 0) - 3.0) + (r011126_21(e, rt.get(s1948.p_1951, "u"), Rt.box(q_1986), 71) * 0.4)) * Rt.n(U_1954));
					Rt.drop(rt.set(last_1991, "end", Rt.box(from_1992)));
					Rt.drop(rt.m_push(segs_1964, Rt.ob(H3066, Rt.box(from_1992), Rt.box((from_1992 + (Rt.n(rt.get(r_1990, "L")) / v_1952))), Rt.box(1000000000), r_1990, Rt.box(v_1952), s_1989, rt.at(a_1988, 2), rt.at(a_1988, 1), rt.at(a_1988, 3), ((q_1986 == 5) ? "bed" : "home"), "pottering about", Rt.box(0))));
					cur_1965 = s_1989;
				}
			}
		}
		return Rt.ob(H3047, rt.get(s1948.day_1950, "D"), rt.get(s1948.day_1950, "len"), s1948.day_1950, segs_1964, rt.get(s1948.p_1951, "id"), rt.get(s1948.p_1951, "u"), Rt.box(((ageOf1162_26(e, s1948.p_1951) < 14.0) ? 1 : 0)), Rt.box(ageOf1162_26(e, s1948.p_1951)));
	}
	static Object anonymous1971_346(S1948 e, Object p0) {
		final Rt rt = e.rt;
		Object k_1974 = p0;
		return rt.at(rt.get(e.n_1953, "rf"), k_1974);
	}
	static Object spot1975_346(S1948 e, Object p0, double p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object A_1978 = p0;
		double s_1979 = p1;
		Object k_1980 = claim2068_350(u3, e.day_1950, rt.m_map(A_1978, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1981_346((S1948) f, a))), hash1119_20(u3, rt.get(e.p_1951, "id"), Rt.box(s_1979), 67.0));
		return Rt.ob(H2970, Rt.add(rt.at(k_1980, 0), Rt.box(0.5)), Rt.add(rt.at(k_1980, 1), Rt.box(0.5)), Rt.box((r011126_21(u3, rt.get(e.p_1951, "id"), Rt.box(s_1979), 68) * u3.TAU_41)));
	}
	static Object anonymous1981_346(S1948 e, Object p0) {
		final Rt rt = e.rt;
		Object q_1984 = p0;
		return Rt.arr(Rt.box((e.x0_1957 + (double) ((Rt.i32(Rt.n(q_1984)) & 15)))), Rt.box((e.z0_1958 + (double) ((Rt.i32(Rt.n(q_1984)) >> 4)))));
	}
	static Object near1993_351(S3 e, Object p0, Object p1, Object p2, double p3, Object p4) {
		final Rt rt = e.rt;
		Object t3069 = Rt.U;
		Object T_1996 = p0;
		Object day_1997 = p1;
		Object id_1998 = p2;
		double salt_1999 = p3;
		Object i_2000 = p4;
		if ((i_2000 == Rt.U)) {
			i_2000 = rt.get(rt.at(rt.get(day_1997, "tile"), id_1998), "h");
		}
		Object P_2001 = place873_186(e, T_1996, i_2000);
		Object L_2002 = (Rt.truthy(rt.len(rt.get(P_2001, "out"))) ? rt.get(P_2001, "out") : rt.get(P_2001, "ins"));
		if (!(Rt.truthy(rt.len(L_2002)))) {
			return (Object) null;
		}
		Object o_2003 = (Rt.truthy((t3069 = rt.get(P_2001, "free"))) ? t3069 : rt.set(P_2001, "free", rt.m_filter(L_2002, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2009_352((S3) f, a))))));
		Object M_2004 = (Rt.truthy(rt.len(o_2003)) ? o_2003 : L_2002);
		Object c_2005 = claim2068_350(e, day_1997, M_2004, hash1119_20(e, id_1998, Rt.box(salt_1999), 63.0));
		Object t_2006 = rt.at(e.tiles_68, i_2000);
		double x_2007 = (((Rt.n(i_2000) % (double) (e.W_37)) * 16.0) + (double) (8));
		double z_2008 = (((double) ((Rt.i32((Rt.n(i_2000) / (double) (e.W_37))) | 0)) * 16.0) + (double) (8));
		return (Rt.truthy(t_2006) ? Rt.ob(H2970, Rt.add(rt.at(c_2005, 0), Rt.box(0.5)), Rt.add(rt.at(c_2005, 1), Rt.box(0.5)), Rt.box(((r011126_21(e, id_1998, Rt.box(salt_1999), 64) < 0.5) ? StrictMath.atan2((z_2008 - rt.nat(c_2005, 1)), (x_2007 - rt.nat(c_2005, 0))) : (r011126_21(e, id_1998, Rt.box(salt_1999), 65) * e.TAU_41)))) : (Object) null);
	}
	static boolean anonymous2009_352(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object c_2012 = p0;
		return ((Rt.n(Rt.add(rt.at(c_2012, 0), Rt.box((rt.nat(c_2012, 1) * 2.0)))) % 5.0) == 0);
	}
	static Object segAt2013_356(S3 e, Object p0, double p1) {
		final Rt rt = e.rt;
		Object P_2016 = p0;
		double t_2017 = p1;
		Object L_2018 = rt.get(P_2016, "segs");
		double k_2019 = (rt.nlen(L_2018) - 1.0);
		while (((k_2019 > 0.0) && (Rt.n(rt.get(rt.at(L_2018, k_2019), "from")) > t_2017))) {
			Rt.drop((k_2019--));
		}
		return rt.at(L_2018, k_2019);
	}
	static Object stand2020_357(S3 e, Object p0, double p1, Object p2) {
		final Rt rt = e.rt;
		Object t3071 = Rt.U; Object t3072 = Rt.U; Object t3073 = Rt.U; Object t3074 = Rt.U; Object t3075 = Rt.U; Object t3076 = Rt.U; Object t3077 = Rt.U; Object t3078 = Rt.U; Object t3079 = Rt.U; Object t3080 = Rt.U; Object t3081 = Rt.U;
		S2022 s2022 = new S2022(e);
		Object P_2023 = p0;
		double t_2024 = p1;
		Object out_2025 = p2;
		s2022.s_2026 = segAt2013_356(e, P_2023, t_2024);
		Object o_2027 = out_2025;
		Rt.drop(rt.set(e.O_124, "a", Rt.box(0)));
		Rt.drop(rt.set(o_2027, "seg", s2022.s_2026));
		Rt.drop(rt.set(o_2027, "sp", Rt.box(0)));
		Rt.drop(rt.set(o_2027, "on", Rt.box(false)));
		Rt.drop(rt.set(o_2027, "walk", Rt.box(false)));
		if (((t_2024 < Rt.n(rt.get(s2022.s_2026, "arr"))) && Rt.truthy(rt.get(s2022.s_2026, "r")))) {
			{
				Rt.drop(along617_138(e, rt.get(s2022.s_2026, "r"), Rt.box(((t_2024 - Rt.n(rt.get(s2022.s_2026, "from"))) * Rt.n(rt.get(s2022.s_2026, "v")))), e.O_124));
				Rt.drop(rt.set(o_2027, "x", rt.get(e.O_124, "x")));
				Rt.drop(rt.set(o_2027, "y", rt.get(e.O_124, "y")));
				Rt.drop(rt.set(o_2027, "z", rt.get(e.O_124, "z")));
				Rt.drop(rt.set(o_2027, "a", rt.get(e.O_124, "a")));
				Rt.drop(rt.set(o_2027, "on", (Rt.truthy((t3072 = (Rt.truthy((t3071 = rt.get(rt.get(s2022.s_2026, "r"), "A"))) ? Rt.box((((t_2024 - Rt.n(rt.get(s2022.s_2026, "from"))) * Rt.n(rt.get(s2022.s_2026, "v"))) < 1.7)) : t3071))) ? t3072 : (Rt.truthy((t3073 = rt.get(rt.get(s2022.s_2026, "r"), "B"))) ? Rt.box(((Rt.n(rt.get(rt.get(s2022.s_2026, "r"), "L")) - ((t_2024 - Rt.n(rt.get(s2022.s_2026, "from"))) * Rt.n(rt.get(s2022.s_2026, "v")))) < 1.7)) : t3073))));
				Rt.drop(rt.set(o_2027, "sp", rt.get(s2022.s_2026, "v")));
				Rt.drop(rt.set(o_2027, "walk", Rt.box(true)));
				Rt.drop(rt.set(o_2027, "pose", (Rt.truthy(rt.get(s2022.s_2026, "run")) ? "run" : "walk")));
				Rt.drop(rt.set(o_2027, "hold", (Rt.truthy((t3074 = rt.get(s2022.s_2026, "tool"))) ? t3074 : (Object) null)));
				Rt.drop(rt.set(o_2027, "act", (Rt.truthy((t3075 = rt.get(s2022.s_2026, "walk"))) ? t3075 : (Rt.is(rt.get(s2022.s_2026, "k"), "home") ? "walking home" : "walking"))));
				return o_2027;
			}
		}
		Object p_2028 = rt.get(s2022.s_2026, "p");
		Object w_2029 = (Object) null;
		if (Rt.truthy(rt.get(s2022.s_2026, "wk"))) {
			{
				S2031 s2031 = new S2031(s2022);
				s2031.n_2032 = Math.floor(((((Rt.n(rt.get(s2022.s_2026, "end")) > 100000000.0) ? Rt.n(rt.get(s2022.s_2026, "arr")) : Rt.n(rt.get(s2022.s_2026, "end"))) - Rt.n(rt.get(s2022.s_2026, "arr"))) / Rt.n(rt.get(s2022.s_2026, "dw"))));
				double k_2033 = Math.floor(((t_2024 - Rt.n(rt.get(s2022.s_2026, "arr"))) / Rt.n(rt.get(s2022.s_2026, "dw"))));
				if ((s2031.n_2032 > 2.0)) {
					{
						Object c_2040 = rt.at(rt.get(s2022.s_2026, "wk"), q2035_359(s2031, k_2033));
						Object b_2041 = rt.at(rt.get(s2022.s_2026, "wk"), q2035_359(s2031, (k_2033 - 1.0)));
						p_2028 = c_2040;
						if (!Rt.same(c_2040, b_2041)) {
							{
								double key_2043 = ((q2035_359(s2031, (k_2033 - 1.0)) * 64.0) + q2035_359(s2031, k_2033));
								Object R_2044 = (Rt.truthy((t3076 = rt.get(s2022.s_2026, "rs"))) ? t3076 : rt.set(s2022.s_2026, "rs", Rt.ob()));
								Object r_2045 = ((rt.at(R_2044, key_2043) == Rt.U) ? rt.put(R_2044, key_2043, leg635_141(e, b_2041, c_2040)) : rt.at(R_2044, key_2043));
								if (Rt.truthy(r_2045)) {
									{
										double v_2047 = Math.max((Rt.truthy(rt.get(s2022.s_2026, "fast")) ? 4.2 : 1.6), (Rt.n(rt.get(r_2045, "L")) / (Rt.n(rt.get(s2022.s_2026, "dw")) * 0.8)));
										double d_2048 = (((t_2024 - Rt.n(rt.get(s2022.s_2026, "arr"))) - (k_2033 * Rt.n(rt.get(s2022.s_2026, "dw")))) * v_2047);
										if ((d_2048 < Rt.n(rt.get(r_2045, "L")))) {
											{
												Rt.drop(along617_138(e, r_2045, Rt.box(d_2048), e.O_124));
												Rt.drop(rt.set(o_2027, "x", rt.get(e.O_124, "x")));
												Rt.drop(rt.set(o_2027, "y", rt.get(e.O_124, "y")));
												Rt.drop(rt.set(o_2027, "z", rt.get(e.O_124, "z")));
												Rt.drop(rt.set(o_2027, "a", rt.get(e.O_124, "a")));
												Rt.drop(rt.set(o_2027, "on", (Rt.truthy((t3078 = (Rt.truthy((t3077 = rt.get(r_2045, "A"))) ? Rt.box((d_2048 < 1.7)) : t3077))) ? t3078 : (Rt.truthy((t3079 = rt.get(r_2045, "B"))) ? Rt.box(((Rt.n(rt.get(r_2045, "L")) - d_2048) < 1.7)) : t3079))));
												Rt.drop(rt.set(o_2027, "sp", Rt.box(v_2047)));
												Rt.drop(rt.set(o_2027, "walk", Rt.box(true)));
												Rt.drop(rt.set(o_2027, "pose", (Rt.truthy(rt.get(s2022.s_2026, "fast")) ? "run" : "walk")));
												Rt.drop(rt.set(o_2027, "hold", (Rt.truthy((t3080 = rt.get(s2022.s_2026, "tool"))) ? t3080 : (Object) null)));
												Rt.drop(rt.set(o_2027, "act", rt.get(s2022.s_2026, "act")));
												return o_2027;
											}
										}
									}
								} else {
									p_2028 = b_2041;
								}
							}
						}
					}
				}
				w_2029 = rt.get(p_2028, "w");
			}
		}
		Rt.drop(rt.set(o_2027, "on", Rt.box((rt.get(p_2028, "y") != Rt.U))));
		Rt.drop(rt.set(o_2027, "x", rt.get(p_2028, "x")));
		Rt.drop(rt.set(o_2027, "z", rt.get(p_2028, "z")));
		Rt.drop(rt.set(o_2027, "a", (Rt.truthy((t3081 = rt.get(p_2028, "a"))) ? t3081 : Rt.box(0))));
		Rt.drop(rt.set(o_2027, "y", ((rt.get(p_2028, "y") != Rt.U) ? rt.get(p_2028, "y") : highAt1221_90(e, Rt.box(Math.floor(Rt.n(rt.get(p_2028, "x")))), Rt.box(Math.floor(Rt.n(rt.get(p_2028, "z"))))))));
		Rt.drop(rt.set(o_2027, "pose", (Rt.truthy(w_2029) ? rt.at(w_2029, 0) : rt.get(s2022.s_2026, "pose"))));
		Rt.drop(rt.set(o_2027, "hold", (Rt.truthy(w_2029) ? rt.at(w_2029, 1) : rt.get(s2022.s_2026, "hold"))));
		Rt.drop(rt.set(o_2027, "act", (Rt.truthy(w_2029) ? rt.at(w_2029, 2) : rt.get(s2022.s_2026, "act"))));
		return o_2027;
	}
	static double q2035_359(S2031 e, double p0) {
		final Rt rt = e.rt;
		final S2022 u2022 = e.up;
		double i_2038 = p0;
		return (((i_2038 <= 0.0) || (i_2038 >= (e.n_2032 - 1.0))) ? 0.0 : (i_2038 % rt.nlen(rt.get(u2022.s_2026, "wk"))));
	}
	static Object quiet2050_293(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t3082 = Rt.U;
		Object T_2053 = p0;
		Object u_2054 = p1;
		Object K_2055 = kinds975_197(e, T_2053);
		Object o_2056 = Rt.arr();
		for (It i2057 = rt.iter(Rt.arr("dock", "light", "farm", "shrine", "temple", "well", "mill")); i2057.next(); ) {
			Object k_2058 = i2057.v;
			if (Rt.truthy(rt.at(K_2055, k_2058))) {
				Rt.drop(rt.m_push(o_2056, k_2058));
			}
		}
		return one1263_198(e, T_2053, u_2054, Rt.arr((Rt.truthy((t3082 = rt.at(o_2056, (hash1119_20(e, u_2054, Rt.box(1), 41.0) % Math.max(1.0, rt.nlen(o_2056)))))) ? t3082 : "well")));
	}
	static Object member2059_301(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object g_2062 = p0;
		Object id_2063 = p1;
		Object n_2064 = rt.len(rt.get(g_2062, "m"));
		double k_2065 = rt.m_indexOf(rt.get(g_2062, "m"), id_2063);
		double r_2066 = ((Rt.n(n_2064) < 3.0) ? 0.78 : (Rt.same(n_2064, 3) ? 0.95 : 1.15));
		Object a_2067 = Rt.add(rt.get(g_2062, "turn"), Rt.box(((k_2065 * e.TAU_41) / Rt.n(n_2064))));
		return Rt.ob(H2970, Rt.add(rt.get(rt.get(g_2062, "c"), "x"), Rt.box((StrictMath.cos(Rt.n(a_2067)) * r_2066))), Rt.add(rt.get(rt.get(g_2062, "c"), "z"), Rt.box((StrictMath.sin(Rt.n(a_2067)) * r_2066))), Rt.add(a_2067, Rt.box(Math.PI)));
	}
	static Object claim2068_350(S3 e, Object p0, Object p1, double p2) {
		final Rt rt = e.rt;
		Object day_2071 = p0;
		Object M_2072 = p1;
		double h_2073 = p2;
		{
			int k_2075 = 0;
			for (; ((double) (k_2075) < Math.min(12.0, rt.nlen(M_2072))); Rt.drop((k_2075++))) {
				{
					Object c_2077 = rt.at(M_2072, ((h_2073 + (double) (k_2075)) % rt.nlen(M_2072)));
					Object q_2078 = (Rt.isArray(c_2077) ? Rt.add(rt.at(c_2077, 0), Rt.box((rt.nat(c_2077, 1) * 1536.0))) : Rt.box((Math.floor(Rt.n(rt.get(c_2077, "x"))) + (Math.floor(Rt.n(rt.get(c_2077, "z"))) * 1536.0))));
					if (!(Rt.truthy(rt.at(rt.get(day_2071, "claim"), q_2078)))) {
						{
							Rt.drop(rt.nput(rt.get(day_2071, "claim"), q_2078, (double) (1)));
							return c_2077;
						}
					}
				}
			}
		}
		return rt.at(M_2072, (h_2073 % rt.nlen(M_2072)));
	}
	static Object slots2080_530(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t3084 = Rt.U; Object t3085 = Rt.U; Object t3086 = Rt.U; Object t3087 = Rt.U;
		Object T_2083 = p0;
		Object e_2084 = p1;
		Object v_2085 = p2;
		Object t_2086 = rt.get(T_2083, "t");
		Rt.drop(rt.set(v_2085, "t", rt.get(t_2086, "n")));
		Rt.drop(rt.set(v_2085, "l", (Rt.truthy((t3084 = rt.get(v_2085, "l"))) ? t3084 : leadName2287_528(e, t_2086))));
		Object c_2087 = rt.at(rt.get(e.S_44, "clans"), rt.get(t_2086, "clan"));
		Rt.drop(rt.set(v_2085, "c", (Rt.truthy(c_2087) ? rt.get(c_2087, "n") : "")));
		if (Rt.truthy(e_2084)) {
			{
				Rt.drop(rt.set(v_2085, "x", (Rt.truthy((t3085 = rt.get(v_2085, "x"))) ? t3085 : evName2292_529(e, e_2084, 0))));
				Rt.drop(rt.set(v_2085, "y", (Rt.truthy((t3086 = rt.get(v_2085, "y"))) ? t3086 : evName2292_529(e, e_2084, 1))));
				if (Rt.truthy(rt.get(e_2084, "T"))) {
					for (It i2089 = rt.iter(rt.get(e_2084, "T")); i2089.next(); ) {
						Object id_2090 = i2089.v;
						if ((!Rt.same(id_2090, rt.get(T_2083, "id")) && Rt.truthy(rt.at(rt.get(e.S_44, "towns"), id_2090)))) {
							{
								Rt.drop(rt.set(v_2085, "u", (Rt.truthy((t3087 = rt.get(v_2085, "u"))) ? t3087 : rt.get(rt.at(rt.get(e.S_44, "towns"), id_2090), "n"))));
								break;
							}
						}
					}
				}
				if (Rt.truthy(rt.get(e_2084, "C"))) {
					for (It i2092 = rt.iter(rt.get(e_2084, "C")); i2092.next(); ) {
						Object id_2093 = i2092.v;
						if ((!Rt.same(id_2093, rt.get(t_2086, "clan")) && Rt.truthy(rt.at(rt.get(e.S_44, "clans"), id_2093)))) {
							{
								Rt.drop(rt.set(v_2085, "d", rt.get(rt.at(rt.get(e.S_44, "clans"), id_2093), "n")));
								break;
							}
						}
					}
				}
			}
		}
		return v_2085;
	}
	static Object topics20952102_534(S2097 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3088 = Rt.U; Object t3089 = Rt.U; Object t3090 = Rt.U; Object t3091 = Rt.U;
		e.t_2103 = rt.get(e.T_2098, "t");
		e.o_2104 = Rt.arr();
		e.Y_2105 = year1159_26(u3);
		e.ev_2106 = (Rt.truthy((t3088 = rt.get(e.t_2103, "ev"))) ? t3088 : Rt.ob());
		e.K_2109 = kinds975_197(u3, e.T_2098);
		for (It i2140 = rt.iter(rt.m_slice((Rt.truthy((t3089 = rt.at(u3.news_87, rt.get(e.T_2098, "id")))) ? t3089 : Rt.arr()), Rt.box(0), Rt.box(14))); i2140.next(); ) {
			S2140 s2140 = new S2140(e);
			Rt.drop((s2140.e_2141 = i2140.v));
			{
				Object E_2143 = entry2275_527(u3, u3.NEWS_129, rt.get(s2140.e_2141, "ty"));
				if (!(Rt.truthy(E_2143))) {
					continue;
				}
				double old_2144 = (e.Y_2105 - Rt.n(rt.get(s2140.e_2141, "y")));
				Object mine_2145 = (Rt.truthy((t3091 = (Rt.truthy((t3090 = rt.get(s2140.e_2141, "P"))) ? Rt.box(((rt.m_indexOf(rt.get(s2140.e_2141, "P"), rt.get(e.a_2099, "id")) >= 0.0) || (rt.m_indexOf(rt.get(s2140.e_2141, "P"), rt.get(e.b_2100, "id")) >= 0.0))) : t3090))) ? Rt.box((rt.nlen(rt.get(s2140.e_2141, "P")) < 5.0)) : t3091);
				if ((Rt.truthy(mine_2145) || (old_2144 > 9.0))) {
					continue;
				}
				Object v_2146 = Rt.ob();
				if (Rt.is(rt.get(s2140.e_2141, "ty"), "belief")) {
					{
						Object f_2148 = rt.m_find(rt.values(rt.get(u3.S_44, "faiths")), new Fn(s2140, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2149_535((S2140) f, a))));
						if (Rt.truthy(f_2148)) {
							{
								Rt.drop(rt.set(v_2146, "f", rt.m_replace(rt.get(f_2148, "n"), rt.pattern(R5, "^The ", ""), "the ")));
								Rt.drop(rt.set(v_2146, "q", rt.get(f_2148, "creed")));
							}
						}
					}
				}
				if (Rt.same(E_2143, rt.get(u3.TALK_127, "dear"))) {
					{
						Object m_2155 = rt.callM(rt.pattern(R6, "no (\\w+)", ""), "exec", rt.get(s2140.e_2141, "t"));
						Rt.drop(rt.set(v_2146, "g", (Rt.truthy(m_2155) ? rt.at(m_2155, 1) : "")));
					}
				}
				if ((Rt.same(E_2143, rt.get(u3.TALK_127, "grudge")) && ((rt.get(e.a_2099, "fm") == Rt.U) || (rt.m_indexOf(rt.get(s2140.e_2141, "P"), rt.get(e.a_2099, "id")) < 0.0)))) {
					continue;
				}
				if (((Rt.same(E_2143, rt.get(u3.TALK_127, "rumour")) || Rt.same(E_2143, rt.get(u3.TALK_127, "item"))) || Rt.same(E_2143, rt.get(u3.TALK_127, "building")))) {
					continue;
				}
				Rt.drop(rt.m_push(e.o_2104, Rt.arr(Rt.box((((Rt.n(rt.get(s2140.e_2141, "i")) * 2.0) + (double) (1)) * ((old_2144 < 2.0) ? 2.4 : ((old_2144 < 5.0) ? 1.0 : 0.4)))), E_2143, rt.get(s2140.e_2141, "id"), slots2080_530(u3, e.T_2098, s2140.e_2141, v_2146), rt.get(s2140.e_2141, "ty"))));
			}
		}
		{
			double i_2157 = 0.0;
			int c_2158 = 0;
			for (; ((i_2157 < rt.nlen(rt.get(e.a_2099, "op"))) && ((double) (c_2158) < 5.0)); Rt.drop((i_2157 = (i_2157 + (double) (2))))) {
				{
					Object q_2160 = who1149_25(u3, rt.at(rt.get(e.a_2099, "op"), i_2157));
					Object w_2161 = rt.at(rt.get(e.a_2099, "op"), (i_2157 + (double) (1)));
					if ((((!(Rt.truthy(q_2160)) || Rt.same(q_2160, e.b_2100)) || (!Rt.same(rt.get(q_2160, "town"), rt.get(e.T_2098, "id")) && (Math.abs(Rt.n(w_2161)) < 40.0))) || (Math.abs(Rt.n(w_2161)) < 14.0))) {
						continue;
					}
					Rt.drop((c_2158++));
					Object z_2162 = opin1169_27(u3, e.b_2100, rt.get(q_2160, "id"));
					Object e_2163 = known1233_155(u3, rt.at(u3.about_88, rt.get(q_2160, "id")));
					Rt.drop(add2125_534(e, Rt.box((Rt.truthy(e_2163) ? 1.5 : 0.6)), ((Rt.n(w_2161) > 0.0) ? ((Rt.n(z_2162) < (double) ((-8))) ? "goodpno" : "goodp") : ((Rt.n(z_2162) > 12.0) ? "badpno" : "badp")), e_2163, Rt.ob(H3092, rt.get(q_2160, "n")), Rt.U));
					if ((((Rt.truthy(rt.get(q_2160, "j")) && Rt.same(rt.get(q_2160, "town"), rt.get(e.T_2098, "id"))) && (rt.get(q_2160, "sk") != Rt.U)) && ((Rt.n(rt.get(q_2160, "sk")) < 0.4) || (Rt.n(rt.get(q_2160, "sk")) > 0.85)))) {
						Rt.drop(add2125_534(e, Rt.box((Rt.truthy(e_2163) ? 0.8 : 0.3)), ((Rt.n(rt.get(q_2160, "sk")) < 0.4) ? "skillbad" : "skillgood"), e_2163, Rt.ob(H3093, rt.get(q_2160, "n"), rt.at(u3.JOBN_96, rt.get(q_2160, "j"))), Rt.U));
					}
				}
			}
		}
		e.soc_2110 = rt.get(u3.S_44, "society");
		return Rt.GO;
	}
	static Object topics20952111_537(S2097 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3094 = Rt.U; Object t3095 = Rt.U; Object t3097 = Rt.U; Object t3098 = Rt.U; Object t3099 = Rt.U; Object t3100 = Rt.U;
		if (Rt.truthy(e.soc_2110)) {
			for (It i2164 = rt.iter((Rt.truthy((t3094 = rt.get(e.soc_2110, "rumours"))) ? t3094 : Rt.arr())); i2164.next(); ) {
				Object r_2165 = i2164.v;
				if (((Rt.truthy(rt.get(r_2165, "seen")) && (rt.m_indexOf(rt.get(r_2165, "seen"), rt.get(e.T_2098, "id")) >= 0.0)) && !Rt.same(rt.get(r_2165, "o"), rt.get(e.T_2098, "id")))) {
					Rt.drop(add2125_534(e, Rt.box(6), "rumour", (Rt.truthy((t3095 = known1233_155(u3, rt.get(r_2165, "le")))) ? t3095 : rt.get(r_2165, "e")), Rt.ob(H3096, ((Rt.same(rt.get(r_2165, "at"), rt.get(e.T_2098, "id")) || !(Rt.truthy(rt.get(r_2165, "path")))) ? rt.get(r_2165, "t") : rt.at((Rt.truthy((t3097 = rt.m_pop(rt.m_filter(rt.get(r_2165, "path"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2166_537((S2097) f, a))))))) ? t3097 : Rt.arr(Rt.box(0), Rt.box(0), rt.get(r_2165, "t"))), 2)), rt.get((Rt.truthy((t3098 = rt.at(rt.get(u3.S_44, "towns"), rt.get(r_2165, "o")))) ? t3098 : Rt.ob()), "n")), Rt.U));
				}
			}
		}
		for (It i2170 = rt.iter((Rt.truthy((t3100 = (Rt.truthy((t3099 = rt.get(u3.S_44, "gods"))) ? rt.get(rt.get(u3.S_44, "gods"), "prayers") : t3099))) ? t3100 : Rt.arr())); i2170.next(); ) {
			Object q_2171 = i2170.v;
			if (((Rt.is(rt.get(q_2171, "state"), "open") && Rt.same(rt.get(q_2171, "t"), rt.get(e.T_2098, "id"))) && !Rt.same(rt.get(q_2171, "p"), rt.get(e.a_2099, "id")))) {
				Rt.drop(add2125_534(e, Rt.box(5), "prayer", rt.get(q_2171, "e"), Rt.ob(H3092, rt.get(q_2171, "n")), Rt.U));
			}
		}
		Object L_2112 = who1149_25(u3, rt.get(e.t_2103, "ld"));
		if ((Rt.truthy(L_2112) && (Rt.same(e.a_2099, L_2112) || Rt.same(e.b_2100, L_2112)))) {
			{
				if (Rt.same(e.b_2100, L_2112)) {
					Rt.drop(add2125_534(e, Rt.box(4), "lead_me", rt.get(e.ev_2106, "leader"), Rt.ob(H3102, leadName2287_528(u3, e.t_2103)), Rt.U));
				}
			}
		} else {
			if (Rt.truthy(L_2112)) {
				Rt.drop(add2125_534(e, Rt.box((Rt.truthy(rt.get(e.ev_2106, "leader")) ? 3 : 1)), ((Rt.n(rt.get(e.t_2103, "ap")) < 38.0) ? "leaderlow" : ((Rt.n(rt.get(e.t_2103, "ap")) > 66.0) ? "leaderhigh" : "leader")), recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "scandal"), rt.get(e.ev_2106, "rule"), rt.get(e.ev_2106, "leader"))), Rt.ob(H3102, leadName2287_528(u3, e.t_2103)), Rt.U));
			} else {
				if ((Rt.n(rt.get(e.t_2103, "pop")) > 6.0)) {
					Rt.drop(add2125_534(e, Rt.box(2), "nolead", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "ousted"), rt.get(e.ev_2106, "gov"), rt.get(e.ev_2106, "quarrel"))), Rt.ob(), Rt.U));
				}
			}
		}
		Object P_2113 = rt.get(e.t_2103, "plot");
		if (((Rt.truthy(P_2113) && (Rt.same(rt.get(P_2113, "by"), rt.get(e.a_2099, "id")) || (rt.m_indexOf(rt.get(P_2113, "allies"), rt.get(e.a_2099, "id")) >= 0.0))) && (Rt.same(rt.get(P_2113, "by"), rt.get(e.b_2100, "id")) || (rt.m_indexOf(rt.get(P_2113, "allies"), rt.get(e.b_2100, "id")) >= 0.0)))) {
			Rt.drop(add2125_534(e, Rt.box(30), "plot", rt.get(P_2113, "e"), Rt.ob(H3092, rt.get(P_2113, "vn")), Rt.U));
		}
		double fp_2114 = (Rt.truthy(rt.get(e.t_2103, "pop")) ? (Rt.n(rt.get(e.t_2103, "food")) / Rt.n(rt.get(e.t_2103, "pop"))) : 1.0);
		if (((Rt.n(rt.get(e.t_2103, "hungry")) > 0.0) || (fp_2114 < 0.35))) {
			Rt.drop(add2125_534(e, Rt.box(6), "hungry", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "hungry"), rt.get(e.ev_2106, "drought"), rt.get(e.ev_2106, "shortage"))), Rt.ob(), Rt.U));
		} else {
			if ((fp_2114 > 1.2)) {
				Rt.drop(add2125_534(e, Rt.box(1.6), "plenty", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "plenty"), rt.get(e.ev_2106, "harvest"))), Rt.ob(), Rt.U));
			}
		}
		if ((Rt.truthy(rt.get(u3.S_44, "dry")) && (Num.hypot((Rt.n(rt.get(rt.get(u3.S_44, "dry"), "x")) - Rt.n(rt.get(e.t_2103, "x"))), (Rt.n(rt.get(rt.get(u3.S_44, "dry"), "y")) - Rt.n(rt.get(e.t_2103, "y")))) < Rt.n(rt.get(rt.get(u3.S_44, "dry"), "r"))))) {
			Rt.drop(add2125_534(e, Rt.box(6), "dry", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "drought"))), Rt.ob(), Rt.U));
		}
		return Rt.GO;
	}
	static Object topics20952115_542(S2097 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3109 = Rt.U; Object t3111 = Rt.U; Object t3113 = Rt.U; Object t3115 = Rt.U;
		for (It i2173 = rt.iter(Rt.arr("wood", "stone", "iron", "diamond")); i2173.next(); ) {
			Object k_2174 = i2173.v;
			if ((rt.at(e.t_2103, k_2174) != Rt.U)) {
				{
					Object lim_2176 = rt.at(Rt.ob(H3105, Rt.box(12), Rt.box(6), Rt.box(2), Rt.box(0.5)), k_2174);
					Object hi_2177 = rt.at(Rt.ob(H3105, Rt.box(70), Rt.box(55), Rt.box(25), Rt.box(6)), k_2174);
					if ((Rt.lt(rt.at(e.t_2103, k_2174), lim_2176) && (Rt.is(k_2174, "wood") || (Rt.n(rt.get(e.t_2103, "tool")) > (double) ((Rt.is(k_2174, "stone") ? 0 : (Rt.is(k_2174, "iron") ? 1 : 3))))))) {
						Rt.drop(add2125_534(e, Rt.box(1.4), "dear", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "shortage"), rt.get(e.ev_2106, "need"))), Rt.ob(H3107, rt.at(u3.GOODN_140, k_2174)), Rt.U));
					} else {
						if (Rt.gt(rt.at(e.t_2103, k_2174), hi_2177)) {
							Rt.drop(add2125_534(e, Rt.box(1), "cheap", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "known"), rt.get(e.ev_2106, "gems"))), Rt.ob(H3108, rt.at(u3.GOODN_140, k_2174), any2297_556(u3, e.T_2098, e.n_2101)), Rt.U));
						}
					}
				}
			}
		}
		int c_2116 = 0;
		{
			final Object o2178 = rt.get(u3.S_44, "rt");
			for (String i2178 : rt.keysIn(o2178)) {
				if (!rt.still(o2178, i2178)) continue;
				Object k_2179 = i2178;
				{
					double i_2181 = rt.m_indexOf(k_2179, "|");
					double x_2182 = Rt.n(rt.m_slice(k_2179, Rt.box(0), Rt.box(i_2181)));
					double y_2183 = Rt.n(rt.m_slice(k_2179, Rt.box((i_2181 + (double) (1)))));
					Object r_2184 = rt.at(rt.get(u3.S_44, "rt"), k_2179);
					if ((((!Rt.same(x_2182, rt.get(e.T_2098, "id")) && !Rt.same(y_2183, rt.get(e.T_2098, "id"))) || ((double) (c_2116) > 3.0)) || !(Rt.truthy(rt.get(r_2184, "g"))))) {
						continue;
					}
					Rt.drop((c_2116++));
					Object u_2185 = rt.at(rt.get(u3.S_44, "towns"), (Rt.same(x_2182, rt.get(e.T_2098, "id")) ? y_2183 : x_2182));
					if ((!(Rt.truthy(rt.get(r_2184, "ban"))) && Rt.truthy(u_2185))) {
						Rt.drop(add2125_534(e, Rt.box((Rt.is(rt.get(e.a_2099, "j"), "trade") ? 3 : 1)), "goods", (Rt.truthy((t3109 = known1233_155(u3, rt.get(r_2184, "e")))) ? t3109 : recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "road"), rt.get(e.ev_2106, "market")))), Rt.ob(H3110, rt.get(u_2185, "n"), (Rt.truthy((t3111 = rt.at(u3.GOODN_140, rt.get(r_2184, "g")))) ? t3111 : rt.get(r_2184, "g"))), Rt.U));
					}
				}
			}
		}
		{
			final Object o2186 = rt.get(u3.S_44, "clans");
			for (String i2186 : rt.keysIn(o2186)) {
				if (!rt.still(o2186, i2186)) continue;
				Object id_2187 = i2186;
				{
					Object q_2189 = rt.at(rt.get(u3.S_44, "clans"), id_2187);
					if ((Rt.truthy(rt.get(q_2189, "end")) || Rt.same(rt.get(q_2189, "id"), rt.get(e.t_2103, "clan")))) {
						continue;
					}
					Object r_2190 = rt.at(rt.get(u3.S_44, "rel"), (Rt.lt(rt.get(e.t_2103, "clan"), rt.get(q_2189, "id")) ? Rt.cat(rt.get(e.t_2103, "clan"), "|", rt.get(q_2189, "id")) : Rt.cat(rt.get(q_2189, "id"), "|", rt.get(e.t_2103, "clan"))));
					if ((!(Rt.truthy(r_2190)) || !(Rt.truthy(rt.get(r_2190, "ev"))))) {
						continue;
					}
					Object e_2191 = recent2134_534(e, Rt.arr(rt.get(rt.get(r_2190, "ev"), "fight"), rt.get(rt.get(r_2190, "ev"), "ban"), rt.get(rt.get(r_2190, "ev"), "cooled"), rt.get(rt.get(r_2190, "ev"), "ally"), rt.get(rt.get(r_2190, "ev"), "unban"), rt.get(rt.get(r_2190, "ev"), "wedding")));
					if ((Rt.n(rt.get(r_2190, "v")) < (double) ((-28)))) {
						Rt.drop(add2125_534(e, Rt.box(1.4), "unfriendly", recent2134_534(e, Rt.arr(rt.get(rt.get(r_2190, "ev"), "fight"), rt.get(rt.get(r_2190, "ev"), "ban"), rt.get(rt.get(r_2190, "ev"), "cooled"), rt.get(rt.get(r_2190, "ev"), "wedding"))), Rt.ob(H3112, rt.get(q_2189, "n")), Rt.U));
					} else {
						if (Rt.truthy(rt.get(r_2190, "ally"))) {
							Rt.drop(add2125_534(e, Rt.box(1.1), "allied", (Rt.truthy((t3113 = recent2134_534(e, Rt.arr(rt.get(rt.get(r_2190, "ev"), "ally"))))) ? t3113 : e_2191), Rt.ob(H3112, rt.get(q_2189, "n")), Rt.U));
						} else {
							if ((Rt.n(rt.get(r_2190, "v")) > 35.0)) {
								Rt.drop(add2125_534(e, Rt.box(0.7), "friendly", (Rt.truthy((t3115 = recent2134_534(e, Rt.arr(rt.get(rt.get(r_2190, "ev"), "wedding"), rt.get(rt.get(r_2190, "ev"), "unban"))))) ? t3115 : e_2191), Rt.ob(H3116, rt.get(q_2189, "n"), any2297_556(u3, e.T_2098, e.n_2101)), Rt.U));
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object topics20952117_545(S2097 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3118 = Rt.U; Object t3119 = Rt.U; Object t3120 = Rt.U; Object t3122 = Rt.U; Object t3125 = Rt.U; Object t3128 = Rt.U; Object t3132 = Rt.U; Object t3133 = Rt.U; Object t3134 = Rt.U;
		if (((rt.get(e.t_2103, "loy") != Rt.U) && (Rt.n(rt.get(e.t_2103, "loy")) < 48.0))) {
			Rt.drop(add2125_534(e, Rt.box(3), "loyal", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "stayed"), rt.get(e.ev_2106, "rule"))), Rt.ob(H3117, rt.get((Rt.truthy((t3118 = rt.at(rt.get(u3.S_44, "clans"), rt.get(e.t_2103, "clan")))) ? t3118 : Rt.ob()), "n")), Rt.U));
		}
		if (Rt.truthy(rt.get(u3.S_44, "families"))) {
			{
				for (It i2193 = rt.iter((Rt.truthy((t3119 = rt.get(rt.get(u3.S_44, "families"), "grudges"))) ? t3119 : Rt.arr())); i2193.next(); ) {
					Object g_2194 = i2193.v;
					if ((Rt.truthy(rt.get(e.a_2099, "fm")) && (Rt.same(rt.get(g_2194, "a"), rt.get(e.a_2099, "fm")) || Rt.same(rt.get(g_2194, "b"), rt.get(e.a_2099, "fm"))))) {
						Rt.drop(add2125_534(e, Rt.box(4), "grudge", (Rt.truthy((t3120 = known1233_155(u3, rt.get(g_2194, "l")))) ? t3120 : rt.get(g_2194, "e")), Rt.ob(H3121, rt.get(g_2194, "cause"), (Rt.same(rt.get(g_2194, "a"), rt.get(e.a_2099, "fm")) ? rt.get(g_2194, "bn") : rt.get(g_2194, "an"))), Rt.U));
					}
				}
			}
		}
		if ((Rt.truthy(rt.get(e.a_2099, "pr")) && !(Rt.truthy(rt.get(rt.get(e.a_2099, "pr"), "ok"))))) {
			Rt.drop(add2125_534(e, Rt.box(2.5), "promise", (Rt.truthy((t3122 = known1233_155(u3, rt.get(rt.get(e.a_2099, "pr"), "l")))) ? t3122 : rt.get(rt.get(e.a_2099, "pr"), "e")), Rt.ob(H3093, rt.get(rt.get(e.a_2099, "pr"), "fn"), rt.at(u3.GOALV_139, rt.get(rt.get(e.a_2099, "pr"), "g"))), Rt.U));
		} else {
			if ((!(Rt.truthy(rt.get(e.a_2099, "gd"))) && Rt.truthy(rt.at(u3.GOALV_139, rt.get(e.a_2099, "g"))))) {
				Rt.drop(add2125_534(e, Rt.box(1.6), "dream", Rt.box(0), Rt.ob(H3124, rt.at(u3.GOALV_139, rt.get(e.a_2099, "g"))), Rt.U));
			}
		}
		Object f_2118 = (Rt.truthy((t3125 = rt.get(e.a_2099, "f"))) ? rt.at(rt.get(u3.S_44, "faiths"), rt.get(e.a_2099, "f")) : t3125);
		if (Rt.truthy(f_2118)) {
			{
				Object nm_2196 = rt.m_replace(rt.get(f_2118, "n"), rt.pattern(R5, "^The ", ""), "the ");
				if (Rt.same(rt.get(e.a_2099, "f"), rt.get(e.b_2100, "f"))) {
					{
						Rt.drop(add2125_534(e, Rt.add(Rt.box(1), rt.get(rt.get(e.a_2099, "tr"), "devout")), "faith", rt.get(f_2118, "e"), Rt.ob(H3126, nm_2196), Rt.U));
						Object q_2198 = rt.at(rt.get(u3.Sim_42, "TENETS"), rt.at(rt.get(f_2118, "te"), (e.n_2101 % rt.nlen(rt.get(f_2118, "te")))));
						if (Rt.truthy(q_2198)) {
							Rt.drop(add2125_534(e, Rt.box(1), "tenet", rt.get(f_2118, "e"), Rt.ob(H3124, q_2198), Rt.U));
						}
					}
				} else {
					{
						Object g_2200 = (Rt.truthy((t3128 = rt.get(e.b_2100, "f"))) ? rt.at(rt.get(u3.S_44, "faiths"), rt.get(e.b_2100, "f")) : t3128);
						if (Rt.truthy(g_2200)) {
							Rt.drop(add2125_534(e, Rt.box(1.2), "otherfaith", rt.get(g_2200, "e"), Rt.ob(H3126, rt.m_replace(rt.get(g_2200, "n"), rt.pattern(R5, "^The ", ""), "the ")), Rt.U));
						}
					}
				}
			}
		}
		Object law_2119 = ((Rt.truthy(rt.get(e.t_2103, "laws2")) && Rt.truthy(rt.len(rt.get(e.t_2103, "laws2")))) ? rt.at(rt.get(e.t_2103, "laws2"), (e.n_2101 % rt.nlen(rt.get(e.t_2103, "laws2")))) : (Object) null);
		if (Rt.truthy(law_2119)) {
			Rt.drop(add2125_534(e, Rt.box(1.5), "law", rt.get(law_2119, "e"), Rt.ob(H3124, Rt.add(rt.m_toLowerCase(rt.at(rt.get(law_2119, "text"), 0)), rt.m_slice(rt.get(law_2119, "text"), Rt.box(1)))), Rt.U));
		}
		if (Rt.truthy(rt.get(e.t_2103, "sup"))) {
			Rt.drop(add2125_534(e, Rt.box(1.6), "sup", rt.get(rt.get(e.t_2103, "sup"), "e"), Rt.ob(H3124, rt.get(rt.get(e.t_2103, "sup"), "s")), Rt.U));
		}
		e.hb_2120 = (Object) null;
		e.nb_2121 = (Object) null;
		for (It i2201 = rt.iter((Rt.truthy((t3132 = rt.get(e.K_2109, "house"))) ? t3132 : Rt.arr())); i2201.next(); ) {
			Object i_2202 = i2201.v;
			{
				Object q_2204 = rt.at(rt.get(u3.S_44, "bl"), i_2202);
				Object h_2205 = (Rt.truthy((t3133 = rt.get(u3.S_44, "homes"))) ? rt.at(rt.get(u3.S_44, "homes"), rt.get(q_2204, "id")) : t3133);
				if ((((Rt.truthy(rt.get(q_2204, "f")) && !Rt.same(rt.get(q_2204, "f"), rt.get(e.a_2099, "id"))) && !Rt.same(rt.get(q_2204, "f"), rt.get(e.b_2100, "id"))) && (((Rt.n(rt.get(u3.S_44, "m")) - Rt.n(rt.get(q_2204, "d"))) < 60.0) || ((Rt.truthy(h_2205) && Rt.truthy(rt.get(h_2205, "y"))) && ((e.Y_2105 - Rt.n(rt.get(h_2205, "y"))) < 3.0))))) {
					e.hb_2120 = (Rt.truthy((t3134 = who1149_25(u3, rt.get(q_2204, "f")))) ? t3134 : e.hb_2120);
				}
			}
		}
		return Rt.GO;
	}
	static Object topics20952122_549(S2097 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3135 = Rt.U; Object t3136 = Rt.U; Object t3139 = Rt.U; Object t3140 = Rt.U; Object t3142 = Rt.U; Object t3143 = Rt.U; Object t3145 = Rt.U; Object t3149 = Rt.U;
		for (It i2206 = rt.iter((Rt.truthy((t3135 = rt.at(u3.blOf_84, rt.get(e.T_2098, "id")))) ? t3135 : Rt.arr())); i2206.next(); ) {
			Object i_2207 = i2206.v;
			{
				Object q_2209 = rt.at(rt.get(u3.S_44, "bl"), i_2207);
				if ((((rt.get(q_2209, "done") != Rt.U) && (((Rt.n(rt.get(q_2209, "done")) - 1.0) * 12.0) > Rt.n(rt.get(u3.S_44, "m")))) && !Rt.is(rt.get(q_2209, "k"), "house"))) {
					e.nb_2121 = q_2209;
				}
			}
		}
		if (Rt.truthy(e.hb_2120)) {
			Rt.drop(add2125_534(e, Rt.box(2.2), "roof", (Rt.truthy((t3136 = rt.at(u3.about_88, rt.get(e.hb_2120, "id")))) ? t3136 : recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "rise"), rt.get(e.ev_2106, "bighouse")))), Rt.ob(H3092, rt.get(e.hb_2120, "n")), Rt.U));
		}
		if (Rt.truthy(e.nb_2121)) {
			Rt.drop(add2125_534(e, Rt.box(4), "building", recent2134_534(e, Rt.arr(rt.at(e.ev_2106, rt.get(e.nb_2121, "k")), rt.get(e.ev_2106, "build"), rt.get(e.ev_2106, "rule"))), Rt.ob(H3124, (Rt.truthy((t3139 = rt.get(e.nb_2121, "nm"))) ? t3139 : (Rt.is(rt.get(e.nb_2121, "k"), "light") ? "lighthouse" : rt.get(e.nb_2121, "k")))), Rt.U));
		}
		Object mb_2123 = rt.at(rt.get(u3.S_44, "bl"), rt.get(e.a_2099, "h"));
		if ((Rt.truthy(mb_2123) && Rt.truthy(rt.get(mb_2123, "need")))) {
			Rt.drop(add2125_534(e, Rt.box(1.6), "myroof", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "fall"), rt.get(e.ev_2106, "rise"))), Rt.ob(), Rt.U));
		}
		Rt.drop(add2125_534(e, Rt.box(2), Rt.cat("work_", (Rt.truthy((t3140 = rt.get(e.a_2099, "j"))) ? t3140 : ((Rt.truthy(rt.get(e.T_2098, "day")) && Rt.is(rt.at(rt.get(rt.get(e.T_2098, "day"), "job"), rt.get(e.a_2099, "id")), "farm")) ? "farm" : "other"))), Rt.box(0), Rt.ob(H3102, leadName2287_528(u3, e.t_2103)), Rt.U));
		if (((Rt.n(rt.get(u3.S_44, "m")) - Rt.n((Rt.truthy((t3142 = rt.get(e.T_2098, "im"))) ? t3142 : Rt.box((-99))))) > 2.0)) {
			{
				Rt.drop(rt.set(e.T_2098, "im", rt.get(u3.S_44, "m")));
				Rt.drop(rt.set(e.T_2098, "items", Rt.ob()));
				for (It i2211 = rt.iter(rt.get(u3.S_44, "items")); i2211.next(); ) {
					Object i_2212 = i2211.v;
					if (Rt.truthy(rt.get(i_2212, "h"))) {
						Rt.drop(rt.put(rt.get(e.T_2098, "items"), rt.get(i_2212, "h"), i_2212));
					}
				}
			}
		}
		Object it_2124 = (Rt.truthy((t3143 = rt.get(e.T_2098, "items"))) ? rt.at(rt.get(e.T_2098, "items"), rt.get(e.b_2100, "id")) : t3143);
		if (Rt.truthy(it_2124)) {
			Rt.drop(add2125_534(e, Rt.box(2), "item", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "heirloom"), rt.get(e.ev_2106, "masterpiece"), rt.at(u3.about_88, rt.get(e.b_2100, "id")))), Rt.ob(H3144, rt.m_replace(rt.get(it_2124, "name"), rt.pattern(R7, "^.*, the ", ""), ""), rt.get(it_2124, "by")), Rt.U));
		}
		for (It i2213 = rt.iter(rt.get(e.a_2099, "kids")); i2213.next(); ) {
			Object id_2214 = i2213.v;
			{
				Object q_2216 = who1149_25(u3, id_2214);
				if ((Rt.truthy(q_2216) && (ageOf1162_26(u3, q_2216) < 4.0))) {
					Rt.drop(add2125_534(e, Rt.box(3), "baby", (Rt.truthy((t3145 = rt.at(u3.about_88, id_2214))) ? t3145 : rt.at(u3.about_88, rt.get(e.a_2099, "id"))), Rt.ob(H3092, rt.get(q_2216, "n")), Rt.U));
				}
			}
		}
		if ((Rt.same(rt.get(e.a_2099, "sp"), 0) && Rt.truthy(rt.get(e.a_2099, "bio")))) {
			{
				double i_2218 = (rt.nlen(rt.get(e.a_2099, "bio")) - 1.0);
				for (; ((i_2218 >= 0.0) && ((e.Y_2105 - rt.nat(rt.at(rt.get(e.a_2099, "bio"), i_2218), 0)) < 6.0)); Rt.drop((i_2218--))) {
					if (Rt.truthy(rt.callM(rt.pattern(R8, "^lost [A-Z]", ""), "test", rt.at(rt.at(rt.get(e.a_2099, "bio"), i_2218), 1)))) {
						{
							Rt.drop(add2125_534(e, Rt.box(3), "gone", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "death"))), Rt.ob(H3092, rt.m_slice(rt.at(rt.at(rt.get(e.a_2099, "bio"), i_2218), 1), Rt.box(5))), Rt.U));
							break;
						}
					}
				}
			}
		}
		if (Rt.truthy(rt.get(e.t_2103, "known"))) {
			Rt.drop(add2125_534(e, Rt.box(1.6), "known", rt.get(rt.get(e.t_2103, "known"), "e"), Rt.ob(H3107, (Rt.truthy((t3149 = rt.at(u3.GOODN_140, rt.get(rt.get(e.t_2103, "known"), "good")))) ? t3149 : (Rt.is(rt.get(rt.get(e.t_2103, "known"), "good"), "song") ? "singing" : rt.get(rt.get(e.t_2103, "known"), "good")))), Rt.U));
		}
		if ((Rt.truthy(rt.get(e.t_2103, "layers")) && Rt.truthy(rt.len(rt.get(e.t_2103, "layers"))))) {
			Rt.drop(add2125_534(e, Rt.box(0.9), "oldtown", recent2134_534(e, Rt.arr(rt.get(e.ev_2106, "cellar"), rt.get(e.ev_2106, "strata"))), Rt.ob(H3150, rt.get(rt.at(rt.get(e.t_2103, "layers"), (rt.nlen(rt.get(e.t_2103, "layers")) - 1.0)), "n")), Rt.U));
		}
		return e.o_2104;
	}
	static Object topics2095_533(S3 e, Object p0, Object p1, Object p2, double p3) {
		final Rt rt = e.rt;
		S2097 s2097 = new S2097(e);
		s2097.T_2098 = p0;
		s2097.a_2099 = p1;
		s2097.b_2100 = p2;
		s2097.n_2101 = p3;
		topics20952102_534(s2097);
		topics20952111_537(s2097);
		topics20952115_542(s2097);
		topics20952117_545(s2097);
		Object q2122 = topics20952122_549(s2097);
		if (q2122 != Rt.GO) return q2122;
		return Rt.U;
	}
	static Object add2125_534(S2097 e, Object p0, Object p1, Object p2, Object p3, Object p4) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3151 = Rt.U; Object t3152 = Rt.U;
		Object w_2128 = p0;
		Object k_2129 = p1;
		Object e_2130 = p2;
		Object v_2131 = p3;
		Object tab_2132 = p4;
		Object E_2133 = (Rt.truthy((t3151 = tab_2132)) ? t3151 : rt.at(u3.TALK_127, k_2129));
		if (Rt.truthy(E_2133)) {
			Rt.drop(rt.m_push(e.o_2104, Rt.arr(w_2128, E_2133, known1233_155(u3, e_2130), (Rt.truthy((t3152 = v_2131)) ? t3152 : Rt.ob()), k_2129)));
		}
		return Rt.U;
	}
	static Object recent2134_534(S2097 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object ids_2137 = p0;
		for (It i2138 = rt.iter(ids_2137); i2138.next(); ) {
			Object i_2139 = i2138.v;
			if (Rt.truthy(known1233_155(u3, i_2139))) {
				return i_2139;
			}
		}
		return Rt.box(0);
	}
	static boolean anonymous2149_535(S2140 e, Object p0) {
		final Rt rt = e.rt;
		Object q_2152 = p0;
		return Rt.same(rt.get(q_2152, "e"), rt.get(e.e_2141, "id"));
	}
	static boolean anonymous2166_537(S2097 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2169 = p0;
		return Rt.same(rt.at(p_2169, 1), rt.get(e.T_2098, "id"));
	}
	static Object fill2220_523(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S2222 s2222 = new S2222(e);
		Object s_2223 = p0;
		s2222.v_2224 = p1;
		s2222.ok_2225 = true;
		Object o_2226 = rt.m_replace(s_2223, rt.regex("\\{(\\w)\\}", "g"), new Fn(s2222, "anonymous", 2, (f, n, a, b, c, r) -> anonymous2227_523((S2222) f, a, b)));
		return (s2222.ok_2225 ? rt.m_replace(rt.m_replace(o_2226, rt.pattern(R9, "^([a-z])", ""), new Fn(s2222, "anonymous", 1, (f, n, a, b, c, r) -> anonymous2233_523((S2222) f, a))), rt.regex("\\. ([a-z])", "g"), new Fn(s2222, "anonymous", 2, (f, n, a, b, c, r) -> anonymous2237_523((S2222) f, a, b))) : (Object) null);
	}
	static Object anonymous2227_523(S2222 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object m_2230 = p0;
		Object k_2231 = p1;
		if (!(Rt.truthy(rt.at(e.v_2224, k_2231)))) {
			{
				e.ok_2225 = false;
				return "";
			}
		}
		return rt.at(e.v_2224, k_2231);
	}
	static Object anonymous2233_523(S2222 e, Object p0) {
		final Rt rt = e.rt;
		Object c_2236 = p0;
		return rt.m_toUpperCase(c_2236);
	}
	static Object anonymous2237_523(S2222 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object m_2240 = p0;
		Object c_2241 = p1;
		return Rt.cat(". ", rt.m_toUpperCase(c_2241));
	}
	static Object pickLine2242_524(S3 e, Object p0, double p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object L_2245 = p0;
		double n_2246 = p1;
		Object v_2247 = p2;
		Object not_2248 = p3;
		Object best_2249 = (Object) null;
		{
			int k_2251 = 0;
			for (; ((double) (k_2251) < rt.nlen(L_2245)); Rt.drop((k_2251++))) {
				{
					Object s_2253 = fill2220_523(e, rt.at(L_2245, ((n_2246 + (double) (k_2251)) % rt.nlen(L_2245))), v_2247);
					if ((!(Rt.truthy(s_2253)) || Rt.same(s_2253, not_2248))) {
						continue;
					}
					if ((rt.nlen(s_2253) <= 62.0)) {
						return s_2253;
					}
					if ((!(Rt.truthy(best_2249)) || Rt.lt(rt.len(s_2253), rt.len(best_2249)))) {
						best_2249 = s_2253;
					}
				}
			}
		}
		return best_2249;
	}
	static Object chat2254_525(S3 e, Object p0, double p1, Object p2) {
		final Rt rt = e.rt;
		Object E_2257 = p0;
		double n_2258 = p1;
		Object v_2259 = p2;
		Object best_2260 = (Object) null;
		Object bl_2261 = Rt.box(1000000000);
		{
			int k_2263 = 1;
			for (; ((double) (k_2263) < rt.nlen(E_2257)); Rt.drop((k_2263++))) {
				{
					Object q_2265 = rt.m_split(rt.at(E_2257, ((double) (1) + ((n_2258 + (double) (k_2263)) % (rt.nlen(E_2257) - 1.0)))), "|");
					Object o_2266 = Rt.arr();
					boolean ok_2267 = true;
					Object big_2268 = Rt.box(0);
					for (It i2269 = rt.iter(q_2265); i2269.next(); ) {
						Object s_2270 = i2269.v;
						{
							Object f_2272 = fill2220_523(e, s_2270, v_2259);
							if (!(Rt.truthy(f_2272))) {
								{
									ok_2267 = false;
									break;
								}
							}
							Rt.drop(rt.m_push(o_2266, f_2272));
							if (Rt.gt(rt.len(f_2272), big_2268)) {
								big_2268 = rt.len(f_2272);
							}
						}
					}
					if (!(ok_2267)) {
						continue;
					}
					if ((Rt.n(big_2268) <= 64.0)) {
						return o_2266;
					}
					if (Rt.lt(big_2268, bl_2261)) {
						{
							bl_2261 = big_2268;
							best_2260 = o_2266;
						}
					}
				}
			}
		}
		return ((Rt.n(bl_2261) <= 66.0) ? best_2260 : (Object) null);
	}
	static Object entry2275_527(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t3153 = Rt.U;
		Object tab_2278 = p0;
		Object k_2279 = p1;
		Object e_2280 = rt.at(tab_2278, k_2279);
		{
			int n_2282 = 0;
			for (; (Rt.is(Rt.typeof(e_2280), "string") && ((double) (n_2282) < 3.0)); Rt.drop((n_2282++))) {
				e_2280 = (Rt.is(Rt.typeof(rt.at(tab_2278, e_2280)), "object") ? rt.at(tab_2278, e_2280) : (Rt.truthy((t3153 = rt.at(e.TALK_127, e_2280))) ? t3153 : rt.at(tab_2278, e_2280)));
			}
		}
		return (Rt.is(Rt.typeof(e_2280), "object") ? e_2280 : (Object) null);
	}
	static Object leadName2287_528(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_2290 = p0;
		Object l_2291 = who1149_25(e, rt.get(t_2290, "ld"));
		return (Rt.truthy(l_2291) ? Rt.add(rt.callM(e.Sim_42, "title", t_2290), rt.get(l_2291, "n")) : "");
	}
	static Object evName2292_529(S3 e, Object p0, int p1) {
		final Rt rt = e.rt;
		Object e_2295 = p0;
		int n_2296 = p1;
		return ((Rt.truthy(rt.get(e_2295, "P")) && Rt.truthy(rt.at(rt.get(e_2295, "P"), n_2296))) ? nameOf1153_25(e, rt.at(rt.get(e_2295, "P"), n_2296)) : "");
	}
	static Object any2297_556(S3 e, Object p0, double p1) {
		final Rt rt = e.rt;
		S2299 s2299 = new S2299(e);
		s2299.T_2300 = p0;
		double n_2301 = p1;
		Object L_2302 = rt.m_filter(rt.get(e.S_44, "tl"), new Fn(s2299, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2303_556((S2299) f, a))));
		return (Rt.truthy(rt.len(L_2302)) ? rt.get(rt.at(L_2302, (n_2301 % rt.nlen(L_2302))), "n") : "");
	}
	static boolean anonymous2303_556(S2299 e, Object p0) {
		final Rt rt = e.rt;
		Object q_2306 = p0;
		return !Rt.same(rt.get(q_2306, "id"), rt.get(e.T_2300, "id"));
	}
	static Object chop2307_560(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object s_2310 = p0;
		s_2310 = Rt.cat(cap1145_24(e, s_2310), (Rt.truthy(rt.callM(rt.pattern(R10, "[.!?]$", ""), "test", s_2310)) ? "" : "."));
		if ((rt.nlen(s_2310) <= 62.0)) {
			return Rt.arr(s_2310);
		}
		double c_2311 = (double) ((-1));
		for (It i2312 = rt.iter(Rt.arr(", ", " and ", " that ", " over ", " because ", " from ", " to ", " with ", " ")); i2312.next(); ) {
			Object m_2313 = i2312.v;
			{
				double i_2315 = (double) ((-1));
				double b_2316 = (double) ((-1));
				while (((i_2315 = rt.m_indexOf(s_2310, m_2313, Rt.box((i_2315 + (double) (1))))) >= 0.0)) {
					if (((((i_2315 > 14.0) && (i_2315 < 60.0)) && ((rt.nlen(s_2310) - i_2315) > 6.0)) && ((b_2316 < 0.0) || (Math.abs((i_2315 - (rt.nlen(s_2310) / 2.0))) < Math.abs((b_2316 - (rt.nlen(s_2310) / 2.0))))))) {
						b_2316 = i_2315;
					}
				}
				if (((b_2316 > 0.0) && ((rt.nlen(s_2310) - b_2316) <= 64.0))) {
					{
						c_2311 = (b_2316 + (double) ((Rt.is(rt.at(m_2313, 0), ",") ? 1 : 0)));
						break;
					}
				}
			}
		}
		if ((c_2311 < 0.0)) {
			return ((rt.nlen(s_2310) < 96.0) ? Rt.arr(s_2310) : Rt.arr(Rt.cat(rt.m_slice(s_2310, Rt.box(0), rt.callM(s_2310, "lastIndexOf", " ", Rt.box(90))), "...")));
		}
		return Rt.arr(Rt.cat(rt.m_replace(rt.m_slice(s_2310, Rt.box(0), Rt.box(c_2311)), rt.pattern(R11, ",$", ""), ""), "..."), Rt.cat("...", rt.m_trim(rt.m_slice(s_2310, Rt.box(c_2311)))));
	}
	static Object script23182359_568(S2358 e) {
		final Rt rt = e.rt;
		final S2320 u2320 = e.up;
		final S3 u3 = e.up.up;
		if (((rt.nlen(u2320.P_2330) < 2.0) || ((u2320.n_2329 % 10.0) > 8.0))) {
			return u2320.s_2328;
		}
		e.a_2360 = rt.at(u2320.P_2330, (Rt.u32(Rt.i32(u2320.n_2329) >>> 3) % rt.nlen(u2320.P_2330)));
		Object o_2361 = rt.m_filter(u2320.P_2330, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2366_568((S2358) f, a))));
		e.b_2362 = rt.at(o_2361, (Rt.u32(Rt.i32(u2320.n_2329) >>> 7) % rt.nlen(o_2361)));
		e.third_2363 = ((rt.nlen(o_2361) > 1.0) ? rt.at(rt.m_filter(o_2361, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2370_568((S2358) f, a)))), (Rt.u32(Rt.i32(u2320.n_2329) >>> 9) % (rt.nlen(o_2361) - 1.0))) : (Object) null);
		e.scenes_2364 = rt.at(u3.PAIRS_131, rt.get(u2320.g_2322, "k"));
		return Rt.GO;
	}
	static Object script23182365_569(S2358 e) {
		final Rt rt = e.rt;
		final S2320 u2320 = e.up;
		final S3 u3 = e.up.up;
		Object t3163 = Rt.U; Object t3165 = Rt.U; Object t3166 = Rt.U; Object t3169 = Rt.U; Object t3170 = Rt.U; int t3171 = 0; Object t3172 = Rt.U; Object t3173 = Rt.U;
		if ((Rt.truthy(e.scenes_2364) && (((!Rt.is(rt.get(u2320.g_2322, "k"), "couple") && !Rt.is(rt.get(u2320.g_2322, "k"), "court")) || ((u2320.r_2323 % 2.0) == 0)) || (Rt.is(rt.get(u2320.g_2322, "k"), "court") && Rt.truthy((u2320.n_2329 % 3.0)))))) {
			{
				Object sc_2375 = rt.at(e.scenes_2364, (((Rt.u32(Rt.i32(Rt.n(rt.get(u2320.g_2322, "n"))) >>> 0) % 31.0) + u2320.r_2323) % rt.nlen(e.scenes_2364)));
				for (It i2377 = rt.iter(sc_2375); i2377.next(); ) {
					Object q_2378 = i2377.v;
					Rt.drop(rt.m_push(u2320.lines_2331, Rt.arr((Rt.truthy(rt.at(q_2378, 0)) ? e.b_2362 : e.a_2360), rt.at(q_2378, 1), rt.at(q_2378, 2), (Rt.truthy(rt.at(q_2378, 0)) ? e.a_2360 : e.b_2362))));
				}
				Object ge_2376 = ((Rt.is(rt.get(u2320.g_2322, "k"), "quarrel") && Rt.truthy(rt.get(u3.S_44, "families"))) ? rt.m_find((Rt.truthy((t3163 = rt.get(rt.get(u3.S_44, "families"), "grudges"))) ? t3163 : Rt.arr()), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2379_569((S2358) f, a)))) : (Object) null);
				if (Rt.truthy(ge_2376)) {
					Rt.drop(rt.put(rt.at(u2320.lines_2331, 0), 1, pickLine2242_524(u3, Rt.arr("This is about {q}, is it not?", "I have not forgotten about {q}.", "Go on, then. Say it. Say {q}."), u2320.r_2323, Rt.ob(H3124, rt.get(ge_2376, "cause")), Rt.U)));
				}
				u2320.e_2332 = (Rt.truthy(ge_2376) ? (Rt.truthy((t3165 = known1233_155(u3, rt.get(ge_2376, "l")))) ? t3165 : known1233_155(u3, rt.get(ge_2376, "e"))) : (Rt.truthy((t3166 = known1233_155(u3, rt.at(u3.about_88, rt.get(e.a_2360, "id"))))) ? t3166 : known1233_155(u3, rt.at(u3.about_88, rt.get(e.b_2362, "id")))));
			}
		} else {
			{
				S2383 s2383 = new S2383(e);
				Object w_2384 = weather179_37(u3, u2320.tm_2325);
				Object O_2385 = topics2095_533(u3, u2320.T_2321, e.a_2360, e.b_2362, u2320.n_2329);
				Object wv_2386 = slots2080_530(u3, u2320.T_2321, (Object) null, Rt.ob(H3167, rt.get(e.b_2362, "n"), any2297_556(u3, u2320.T_2321, u2320.n_2329)));
				Rt.drop(rt.m_push(O_2385, Rt.arr(Rt.box((Rt.is(rt.get(w_2384, "k"), "clear") ? 1.0 : 2.6)), rt.at(u3.TALK_127, ((Rt.truthy(rt.get(u3.S_44, "dry")) && Rt.is(rt.get(w_2384, "k"), "clear")) ? "clear" : rt.get(w_2384, "k"))), Rt.box(0), wv_2386, "weather"), Rt.arr(Rt.box(0.8), rt.get(u3.TALK_127, "small"), Rt.box(0), Rt.ob(H3168, rt.get(e.b_2362, "n")), "small")));
				Object sum_2387 = Rt.box(0);
				Object last_2388 = (Rt.truthy((t3169 = rt.get(u2320.T_2321, "lastTopic"))) ? t3169 : rt.set(u2320.T_2321, "lastTopic", Rt.ob()));
				for (It i2398 = rt.iter(O_2385); i2398.next(); ) {
					Object q_2399 = i2398.v;
					{
						if (!(Rt.truthy(rt.at(q_2399, 2)))) {
							Rt.drop(rt.nput((t3170 = q_2399), (t3171 = 0), (rt.nat(t3170, t3171) * 0.5)));
						}
						Rt.drop((sum_2387 = Rt.add(sum_2387, rt.at(q_2399, 0))));
					}
				}
				double z_2389 = (r011126_21(u3, rt.get(u2320.g_2322, "key"), Rt.box(u2320.r_2323), 73) * Rt.n(sum_2387));
				s2383.q_2390 = rt.at(O_2385, 0);
				for (It i2401 = rt.iter(O_2385); i2401.next(); ) {
					Rt.drop((s2383.q_2390 = i2401.v));
					{
						Rt.drop((z_2389 = (z_2389 - rt.nat(s2383.q_2390, 0))));
						if ((z_2389 <= 0.0)) {
							break;
						}
					}
				}
				double N_2391 = ((u2320.n_2329 % 89.0) + u2320.r_2323);
				Object order_2392 = rt.m_concat(Rt.arr(s2383.q_2390), rt.m_filter(O_2385, new Fn(s2383, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2403_571((S2383) f, a)))));
				Object C_2393 = (Object) null;
				for (It i2407 = rt.iter(order_2392); i2407.next(); ) {
					Rt.drop((s2383.q_2390 = i2407.v));
					{
						u2320.v_2334 = rt.at(s2383.q_2390, 3);
						Rt.drop(rt.set(u2320.v_2334, "b", (Rt.truthy((t3172 = rt.get(u2320.v_2334, "b"))) ? t3172 : rt.get(e.b_2362, "n"))));
						C_2393 = chat2254_525(u3, rt.at(s2383.q_2390, 1), N_2391, u2320.v_2334);
						if (Rt.truthy(C_2393)) {
							break;
						}
					}
				}
				if (!(Rt.truthy(C_2393))) {
					return u2320.s_2328;
				}
				u2320.e_2332 = rt.at(s2383.q_2390, 2);
				u2320.ic_2333 = rt.at(rt.at(s2383.q_2390, 1), 0);
				Rt.drop(rt.m_push(u2320.lines_2331, Rt.arr(e.a_2360, rt.at(C_2393, 0), u2320.ic_2333, e.b_2362)));
				if (Rt.truthy(rt.get(u2320.v_2334, "say"))) {
					for (It i2409 = rt.iter(chop2307_560(u3, rt.get(u2320.v_2334, "say"))); i2409.next(); ) {
						Object c_2410 = i2409.v;
						Rt.drop(rt.m_push(u2320.lines_2331, Rt.arr(e.a_2360, c_2410, u2320.ic_2333, e.b_2362)));
					}
				}
				Object fl_2394 = ((((!Rt.is(rt.at(s2383.q_2390, 4), "small") && !(Rt.truthy(rt.get(u2320.v_2334, "say")))) && !(Rt.truthy(rt.callM(rt.pattern(R12, "\\?$", ""), "test", rt.at(C_2393, 0))))) && (r011126_21(u3, rt.get(u2320.g_2322, "key"), Rt.box(u2320.r_2323), 74) < 0.3)) ? rt.m_filter(u3.FLAV_169, new Fn(s2383, "anonymous", 1, (f, n, a, b, c, r) -> anonymous2411_572((S2383) f, a))) : Rt.arr());
				Object F_2395 = (Rt.truthy(rt.len(fl_2394)) ? rt.at(rt.at(fl_2394, (Rt.u32(Rt.i32(u2320.n_2329) >>> 5) % rt.nlen(fl_2394))), 1) : (Object) null);
				Rt.drop(rt.m_push(u2320.lines_2331, Rt.arr(e.b_2362, (Rt.truthy(F_2395) ? rt.at(F_2395, (Rt.u32(Rt.i32(u2320.n_2329) >>> 3) % rt.nlen(F_2395))) : (Rt.truthy((t3173 = rt.at(C_2393, 1))) ? t3173 : "Quite.")), u2320.ic_2333, e.a_2360)));
				Object c_2396 = (((Rt.truthy(e.third_2363) && !(Rt.truthy(F_2395))) && ((u2320.n_2329 % 4.0) == 0)) ? e.third_2363 : e.a_2360);
				Object l2_2397 = (Rt.truthy(F_2395) ? rt.at(u3.AFTER_144, (Rt.u32(Rt.i32(u2320.n_2329) >>> 6) % rt.nlen(u3.AFTER_144))) : rt.at(C_2393, 2));
				if (Rt.truthy(l2_2397)) {
					Rt.drop(rt.m_push(u2320.lines_2331, Rt.arr(c_2396, l2_2397, u2320.ic_2333, (Rt.same(c_2396, e.a_2360) ? e.b_2362 : e.a_2360))));
				}
			}
		}
		return Rt.GO;
	}
	static Object script23182326_564(S2320 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3155 = Rt.U; Object t3156 = Rt.U; Object t3157 = Rt.U; Object t3158 = Rt.U; Object t3159 = Rt.U; Object t3161 = Rt.U; Object t3162 = Rt.U;
		Object key_2327 = Rt.cat(rt.get(e.g_2322, "key"), ":", Rt.str(e.r_2323), ":", rt.len(e.ids_2324));
		e.s_2328 = rt.at(u3.scripts_170, key_2327);
		if (Rt.truthy(e.s_2328)) {
			return e.s_2328;
		}
		if (((double) ((u3.nscripts_171++)) > 500.0)) {
			{
				u3.scripts_170 = Rt.ob();
				u3.nscripts_171 = 1;
			}
		}
		e.s_2328 = rt.put(u3.scripts_170, key_2327, Rt.ob(H3154, Rt.box(0), Rt.box(0), Rt.arr()));
		e.n_2329 = hash1119_20(u3, rt.get(e.g_2322, "key"), Rt.box(e.r_2323), 71.0);
		e.P_2330 = rt.m_filter(rt.m_map(e.ids_2324, u3.who_51), rt.glob("Boolean"));
		if (!(Rt.truthy(rt.len(e.P_2330)))) {
			return e.s_2328;
		}
		e.lines_2331 = Rt.arr();
		e.e_2332 = Rt.box(0);
		e.ic_2333 = "boot";
		e.v_2334 = Rt.ob();
		if (Rt.truthy(rt.get(e.g_2322, "head"))) {
			{
				S2341 s2341 = new S2341(e);
				Object E0_2342 = (Rt.truthy((t3156 = (Rt.truthy((t3155 = rt.get(e.g_2322, "ev"))) ? rt.get(rt.get(e.g_2322, "ev"), "ty") : t3155))) ? rt.at(u3.CROWDEV_136, rt.get(rt.get(e.g_2322, "ev"), "ty")) : t3156);
				Object E_2343 = ((Rt.truthy(E0_2342) && ((e.r_2323 % 2.0) == 0)) ? E0_2342 : (Rt.truthy((t3157 = rt.at(u3.CROWD_135, rt.get(e.g_2322, "k")))) ? t3157 : rt.get(u3.CROWD_135, "meeting")));
				Object f_2344 = rt.at(rt.get(u3.S_44, "faiths"), rt.get(rt.get(e.T_2321, "t"), "f"));
				s2341.hd_2345 = who1149_25(u3, rt.get(e.g_2322, "head"));
				Object M_2346 = rt.m_filter(e.P_2330, new Fn(s2341, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2348_566((S2341) f, a))));
				e.e_2332 = (Rt.truthy((t3158 = rt.get(e.g_2322, "e"))) ? t3158 : known1233_155(u3, (Rt.truthy((t3159 = rt.get(rt.get(e.T_2321, "t"), "ev"))) ? rt.at(rt.get(rt.get(e.T_2321, "t"), "ev"), (Rt.is(rt.get(e.g_2322, "k"), "class") ? "craft" : "leader")) : t3159)));
				e.v_2334 = slots2080_530(u3, e.T_2321, ((Rt.truthy(rt.get(e.g_2322, "ev")) && Rt.truthy(rt.get(rt.get(e.g_2322, "ev"), "P"))) ? rt.get(e.g_2322, "ev") : (Object) null), Rt.ob(H3124, ((Rt.truthy(rt.get(e.g_2322, "ev")) && Rt.is(rt.get(rt.get(e.g_2322, "ev"), "ty"), "belief")) ? rt.get((Rt.truthy((t3161 = rt.m_find(rt.values(rt.get(u3.S_44, "faiths")), new Fn(s2341, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2352_566((S2341) f, a)))))) ? t3161 : Rt.ob()), "creed") : (Rt.truthy(f_2344) ? rt.at(rt.get(u3.Sim_42, "TENETS"), rt.at(rt.get(f_2344, "te"), (e.r_2323 % rt.nlen(rt.get(f_2344, "te"))))) : ""))));
				if ((!(Rt.truthy(s2341.hd_2345)) || (rt.m_indexOf(e.P_2330, s2341.hd_2345) < 0.0))) {
					return e.s_2328;
				}
				Object m_2347 = (Rt.truthy(rt.len(M_2346)) ? rt.at(M_2346, (e.n_2329 % rt.nlen(M_2346))) : (Object) null);
				Rt.drop(rt.m_push(e.lines_2331, Rt.arr(s2341.hd_2345, pickLine2242_524(u3, rt.at(E_2343, 1), ((e.n_2329 % 97.0) + e.r_2323), e.v_2334, Rt.U), rt.at(E_2343, 0), m_2347)));
				if (Rt.truthy(m_2347)) {
					Rt.drop(rt.m_push(e.lines_2331, Rt.arr(m_2347, pickLine2242_524(u3, rt.at(E_2343, 2), ((Rt.u32(Rt.i32(e.n_2329) >>> 8) % 97.0) + e.r_2323), e.v_2334, Rt.U), rt.at(E_2343, 0), s2341.hd_2345)));
				}
				Rt.drop(rt.m_push(e.lines_2331, Rt.arr(s2341.hd_2345, pickLine2242_524(u3, rt.at(E_2343, 1), (((e.n_2329 % 97.0) + e.r_2323) + (double) (1)), e.v_2334, rt.at(rt.at(e.lines_2331, 0), 1)), rt.at(E_2343, 0), m_2347)));
				if ((rt.nlen(M_2346) > 2.0)) {
					{
						Object q_2357 = rt.at(M_2346, (Rt.u32(Rt.i32(e.n_2329) >>> 4) % rt.nlen(M_2346)));
						Rt.drop(rt.m_push(e.lines_2331, Rt.arr(q_2357, pickLine2242_524(u3, rt.at(E_2343, 2), (((Rt.u32(Rt.i32(e.n_2329) >>> 8) % 97.0) + e.r_2323) + (double) (1)), e.v_2334, (Rt.truthy((t3162 = rt.at(e.lines_2331, 1))) ? rt.at(rt.at(e.lines_2331, 1), 1) : t3162)), rt.at(E_2343, 0), s2341.hd_2345)));
					}
				}
			}
		} else {
			{
				S2358 s2358 = new S2358(e);
				Object q2359 = script23182359_568(s2358);
				if (q2359 != Rt.GO) return q2359;
				Object q2365 = script23182365_569(s2358);
				if (q2365 != Rt.GO) return q2365;
			}
		}
		Rt.drop(rt.set(e.s_2328, "near", Rt.box(0)));
		return Rt.GO;
	}
	static Object script23182335_573(S2320 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3174 = Rt.U; Object t3175 = Rt.U; Object t3176 = Rt.U; Object t3177 = Rt.U; Object t3178 = Rt.U;
		if (!(Rt.truthy(known1233_155(u3, e.e_2332)))) {
			{
				Rt.drop(rt.set(e.s_2328, "near", Rt.box(1)));
				e.e_2332 = Rt.box(0);
				for (It i2417 = rt.iter(e.P_2330); i2417.next(); ) {
					Object p_2418 = i2417.v;
					if (!(Rt.truthy(e.e_2332))) {
						e.e_2332 = known1233_155(u3, rt.at(u3.about_88, rt.get(p_2418, "id")));
					}
				}
				Object x_2416 = (Rt.truthy((t3174 = rt.get(rt.get(e.T_2321, "t"), "ev"))) ? t3174 : Rt.ob());
				if (!(Rt.truthy(e.e_2332))) {
					e.e_2332 = (Rt.truthy((t3178 = (Rt.truthy((t3177 = (Rt.truthy((t3176 = (Rt.truthy((t3175 = known1233_155(u3, rt.get(x_2416, "leader")))) ? t3175 : known1233_155(u3, rt.get(x_2416, "found"))))) ? t3176 : known1233_155(u3, rt.get(x_2416, "start"))))) ? t3177 : known1233_155(u3, rt.get(x_2416, "split"))))) ? t3178 : known1233_155(u3, rt.get(x_2416, "landed")));
				}
				if (((!(Rt.truthy(e.e_2332)) && Rt.truthy(rt.at(u3.news_87, rt.get(e.T_2321, "id")))) && Rt.truthy(rt.len(rt.at(u3.news_87, rt.get(e.T_2321, "id")))))) {
					e.e_2332 = rt.get(rt.at(rt.at(u3.news_87, rt.get(e.T_2321, "id")), 0), "id");
				}
				if ((!(Rt.truthy(e.e_2332)) && Rt.truthy(rt.len(rt.get(u3.S_44, "log"))))) {
					e.e_2332 = rt.get(rt.at(rt.get(u3.S_44, "log"), (rt.nlen(rt.get(u3.S_44, "log")) - 1.0)), "id");
				}
			}
		}
		Rt.drop(rt.set(e.s_2328, "e", e.e_2332));
		double t_2336 = 0.8;
		int k_2337 = 0;
		e.lines_2331 = rt.m_filter(e.lines_2331, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous2419_574((S2320) f, a)));
		double total_2338 = 0.0;
		for (It i2423 = rt.iter(e.lines_2331); i2423.next(); ) {
			Object l_2424 = i2423.v;
			Rt.drop((total_2338 = (total_2338 + (Math.max(4.0, (2.2 + (rt.nlen(rt.at(l_2424, 1)) * 0.055))) + 0.4))));
		}
		double f_2339 = Math.min(1.0, (((double) (u3.ROUND_172) - 2.0) / total_2338));
		for (It i2425 = rt.iter(e.lines_2331); i2425.next(); ) {
			Object l_2426 = i2425.v;
			{
				double d_2428 = (Math.max(4.0, (2.2 + (rt.nlen(rt.at(l_2426, 1)) * 0.055))) * f_2339);
				if (((t_2336 + d_2428) > (double) (u3.ROUND_172))) {
					break;
				}
				Rt.drop(rt.m_push(rt.get(e.s_2328, "L"), Rt.ob(H3179, rt.get(rt.at(l_2426, 0), "id"), rt.at(l_2426, 1), rt.at(l_2426, 2), (Rt.truthy(rt.at(l_2426, 3)) ? rt.get(rt.at(l_2426, 3), "id") : Rt.box(0)), Rt.box(t_2336), Rt.box(d_2428), Rt.box((k_2337++)))));
				Rt.drop((t_2336 = (t_2336 + (d_2428 + (0.4 * f_2339)))));
			}
		}
		return e.s_2328;
	}
	static Object script2318_563(S3 e, Object p0, Object p1, double p2, Object p3, Object p4) {
		final Rt rt = e.rt;
		S2320 s2320 = new S2320(e);
		s2320.T_2321 = p0;
		s2320.g_2322 = p1;
		s2320.r_2323 = p2;
		s2320.ids_2324 = p3;
		s2320.tm_2325 = p4;
		Object q2326 = script23182326_564(s2320);
		if (q2326 != Rt.GO) return q2326;
		Object q2335 = script23182335_573(s2320);
		if (q2335 != Rt.GO) return q2335;
		return Rt.U;
	}
	static boolean anonymous2348_566(S2341 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2351 = p0;
		return !Rt.same(p_2351, e.hd_2345);
	}
	static boolean anonymous2352_566(S2341 e, Object p0) {
		final Rt rt = e.rt;
		final S2320 u2320 = e.up;
		Object q_2355 = p0;
		return Rt.same(rt.get(q_2355, "e"), rt.get(u2320.g_2322, "e"));
	}
	static boolean anonymous2366_568(S2358 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2369 = p0;
		return !Rt.same(p_2369, e.a_2360);
	}
	static boolean anonymous2370_568(S2358 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2373 = p0;
		return !Rt.same(p_2373, e.b_2362);
	}
	static boolean anonymous2379_569(S2358 e, Object p0) {
		final Rt rt = e.rt;
		Object q_2382 = p0;
		return ((Rt.same(rt.get(q_2382, "a"), rt.get(e.a_2360, "fm")) && Rt.same(rt.get(q_2382, "b"), rt.get(e.b_2362, "fm"))) || (Rt.same(rt.get(q_2382, "b"), rt.get(e.a_2360, "fm")) && Rt.same(rt.get(q_2382, "a"), rt.get(e.b_2362, "fm"))));
	}
	static boolean anonymous2403_571(S2383 e, Object p0) {
		final Rt rt = e.rt;
		Object k_2406 = p0;
		return !Rt.same(k_2406, e.q_2390);
	}
	static Object anonymous2411_572(S2383 e, Object p0) {
		final Rt rt = e.rt;
		final S2358 u2358 = e.up;
		Object k_2414 = p0;
		return rt.callE(k_2414, Rt.box(0), Rt.many(u2358.b_2362));
	}
	static Object anonymous2419_574(S2320 e, Object p0) {
		final Rt rt = e.rt;
		Object l_2422 = p0;
		return rt.at(l_2422, 1);
	}
	static Object speech2429_577(S3 e, Object p0, Object p1, double p2, Object p3) {
		final Rt rt = e.rt;
		Object t3180 = Rt.U;
		Object T_2432 = p0;
		Object g_2433 = p1;
		double t_2434 = p2;
		Object tm_2435 = p3;
		Object now_2436 = (Rt.truthy((t3180 = rt.get(g_2433, "now"))) ? t3180 : rt.set(g_2433, "now", Rt.ob(H3181, Rt.box((-1)))));
		if ((Rt.same(rt.get(now_2436, "t"), t_2434) && Rt.same(rt.get(now_2436, "c"), e.calls_89))) {
			return now_2436;
		}
		Rt.drop(rt.set(now_2436, "t", Rt.box(t_2434)));
		Rt.drop(rt.set(now_2436, "c", Rt.box(e.calls_89)));
		Rt.drop(rt.set(now_2436, "l", (Object) null));
		Rt.drop(rt.set(now_2436, "s", (Object) null));
		Rt.drop(rt.set(now_2436, "r", Rt.box(0)));
		double base_2437 = ((Rt.n(rt.get(g_2433, "h0")) - 3.0) * Rt.n(rt.get(rt.get(T_2432, "day"), "U")));
		double x_2438 = ((t_2434 - base_2437) + (Rt.u32(Rt.i32(Rt.n(rt.get(g_2433, "key"))) >>> 0) % 23.0));
		double r_2439 = Math.floor((x_2438 / (double) (e.ROUND_172)));
		double q_2440 = (x_2438 - (r_2439 * (double) (e.ROUND_172)));
		Rt.drop(rt.set(now_2436, "r", Rt.box(r_2439)));
		if ((x_2438 < 0.0)) {
			return now_2436;
		}
		double t0_2441 = ((base_2437 + (r_2439 * (double) (e.ROUND_172))) - (Rt.u32(Rt.i32(Rt.n(rt.get(g_2433, "key"))) >>> 0) % 23.0));
		Object all_2442 = (Rt.truthy(rt.get(g_2433, "head")) ? rt.m_concat(rt.get(g_2433, "m"), Rt.arr(rt.get(g_2433, "head"))) : rt.get(g_2433, "m"));
		Object ids_2443 = Rt.arr();
		for (It i2445 = rt.iter(all_2442); i2445.next(); ) {
			Object id_2446 = i2445.v;
			{
				Object P_2448 = rt.at(rt.get(T_2432, "plans"), id_2446);
				if ((!(Rt.truthy(P_2448)) || !Rt.same(rt.get(P_2448, "D"), rt.get(rt.get(T_2432, "day"), "D")))) {
					continue;
				}
				Object s_2449 = segAt2013_356(e, P_2448, (t0_2441 + (double) (1)));
				if ((((Rt.truthy(rt.get(g_2433, "mates")) ? ((Rt.is(rt.get(s_2449, "k"), "work") && Rt.same(rt.get(s_2449, "at"), rt.get(g_2433, "v"))) && !(Rt.truthy(rt.get(s_2449, "solo")))) : Rt.same(rt.get(s_2449, "g"), g_2433)) && (Rt.n(rt.get(s_2449, "arr")) <= (t0_2441 + (double) (1)))) && (Rt.n(rt.get(s_2449, "end")) >= ((t0_2441 + (double) (e.ROUND_172)) - 4.0)))) {
					Rt.drop(rt.m_push(ids_2443, id_2446));
				}
			}
		}
		if (!(Rt.truthy(rt.len(ids_2443)))) {
			return now_2436;
		}
		Object sc_2444 = script2318_563(e, T_2432, g_2433, r_2439, ids_2443, tm_2435);
		Rt.drop(rt.set(now_2436, "s", sc_2444));
		for (It i2450 = rt.iter(rt.get(sc_2444, "L")); i2450.next(); ) {
			Object l_2451 = i2450.v;
			if (((q_2440 >= Rt.n(rt.get(l_2451, "s"))) && (q_2440 < Rt.n(Rt.add(rt.get(l_2451, "s"), rt.get(l_2451, "d")))))) {
				{
					Rt.drop(rt.set(now_2436, "l", l_2451));
					Rt.drop(rt.set(now_2436, "left", Rt.box((Rt.n(Rt.add(rt.get(l_2451, "s"), rt.get(l_2451, "d"))) - q_2440))));
					break;
				}
			}
		}
		return now_2436;
	}
	static Object mates2453_579(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t3182 = Rt.U; Object t3183 = Rt.U;
		Object T_2456 = p0;
		Object s_2457 = p1;
		Object M_2458 = (Rt.truthy((t3182 = rt.get(rt.get(T_2456, "day"), "mates"))) ? t3182 : rt.set(rt.get(T_2456, "day"), "mates", Rt.ob()));
		if ((rt.at(M_2458, rt.get(s_2457, "at")) != Rt.U)) {
			return rt.at(M_2458, rt.get(s_2457, "at"));
		}
		Object m_2459 = rt.m_slice((Rt.truthy((t3183 = rt.at(rt.get(rt.get(T_2456, "day"), "at"), rt.get(s_2457, "at")))) ? t3183 : Rt.arr()), Rt.box(0), Rt.box(6));
		return rt.put(M_2458, rt.get(s_2457, "at"), ((rt.nlen(m_2459) > 1.0) ? Rt.ob(H3184, "mates", Rt.box(1), rt.get(s_2457, "at"), m_2459, Rt.box(7), Rt.box((Rt.i32(hash1119_20(e, rt.get(s_2457, "at"), rt.get(rt.get(T_2456, "day"), "D"), 57.0)) | 0)), rt.get(s_2457, "at")) : (Object) null));
	}
	static Object solo2460_581(S3 e, Object p0, Object p1, Object p2, Object p3, double p4) {
		final Rt rt = e.rt;
		Object t3185 = Rt.U; Object t3186 = Rt.U; Object t3187 = Rt.U; Object t3189 = Rt.U; Object t3190 = Rt.U; Object t3191 = Rt.U; Object t3192 = Rt.U; Object t3193 = Rt.U; Object t3196 = Rt.U;
		Object T_2463 = p0;
		Object P_2464 = p1;
		Object p_2465 = p2;
		Object o_2466 = p3;
		double t_2467 = p4;
		if (((Rt.truthy(rt.get(o_2466, "walk")) && !Rt.is(rt.get(rt.get(o_2466, "seg"), "k"), "work")) && !Rt.is(rt.get(rt.get(o_2466, "seg"), "k"), "play"))) {
			return (Object) null;
		}
		Object s_2468 = rt.get(o_2466, "seg");
		Object k_2469 = (Rt.is(rt.get(s_2468, "k"), "work") ? rt.get(s_2468, "j") : rt.get(s_2468, "k"));
		double n_2470 = Math.floor(((t_2467 + (Rt.n(rt.get(p_2465, "u")) % 61.0)) / 47.0));
		double x_2471 = ((t_2467 + (Rt.n(rt.get(p_2465, "u")) % 61.0)) - (n_2470 * 47.0));
		if ((x_2471 > 5.5)) {
			return (Object) null;
		}
		if (Rt.is(rt.get(s_2468, "k"), "pray")) {
			{
				for (It i2476 = rt.iter((Rt.truthy((t3186 = (Rt.truthy((t3185 = rt.get(e.S_44, "gods"))) ? rt.get(rt.get(e.S_44, "gods"), "prayers") : t3185))) ? t3186 : Rt.arr())); i2476.next(); ) {
					Object q_2477 = i2476.v;
					if ((Rt.same(rt.get(q_2477, "p"), rt.get(p_2465, "id")) && Rt.is(rt.get(q_2477, "state"), "open"))) {
						{
							Object L_2479 = (Rt.truthy((t3187 = rt.at(e.PLEA_138, rt.get(q_2477, "want")))) ? t3187 : rt.get(e.PLEA_138, "lightning"));
							return Rt.ob(H3188, rt.at(L_2479, (n_2470 % rt.nlen(L_2479))), "candle", rt.get(q_2477, "e"), Rt.box(0), Rt.box(0), Rt.box((5.5 - x_2471)));
						}
					}
				}
			}
		}
		Object L_2472 = rt.at(e.SOLO_137, k_2469);
		if ((!(Rt.truthy(L_2472)) || Rt.truthy((hash1119_20(e, rt.get(p_2465, "u"), Rt.box(n_2470), 77.0) % (double) ((Rt.is(k_2469, "home") ? 19 : (Rt.is(rt.get(rt.get(o_2466, "seg"), "k"), "home") ? 19 : 4))))))) {
			return (Object) null;
		}
		Object e_2473 = known1233_155(e, rt.at(e.about_88, rt.get(p_2465, "id")));
		Object x2_2474 = (Rt.truthy((t3189 = rt.get(rt.get(T_2463, "t"), "ev"))) ? t3189 : Rt.ob());
		if (!(Rt.truthy(e_2473))) {
			e_2473 = (Rt.truthy((t3193 = (Rt.truthy((t3192 = (Rt.truthy((t3191 = (Rt.truthy((t3190 = known1233_155(e, rt.get(x2_2474, "found")))) ? t3190 : known1233_155(e, rt.get(x2_2474, "start"))))) ? t3191 : known1233_155(e, rt.get(x2_2474, "split"))))) ? t3192 : known1233_155(e, rt.get(x2_2474, "leader"))))) ? t3193 : ((Rt.truthy(rt.at(e.news_87, rt.get(T_2463, "id"))) && Rt.truthy(rt.at(rt.at(e.news_87, rt.get(T_2463, "id")), 0))) ? rt.get(rt.at(rt.at(e.news_87, rt.get(T_2463, "id")), 0), "id") : Rt.box(0)));
		}
		return Rt.ob(H3188, rt.at(L_2472, (hash1119_20(e, rt.get(p_2465, "u"), Rt.box(n_2470), 78.0) % rt.nlen(L_2472))), (Rt.truthy((t3196 = rt.at(Rt.ob(H3195, "bread", "axe", "pick", "pick", "house", "coin", "candle", "sword", "cup", "cup", "crown", "ball"), k_2469))) ? t3196 : "boot"), e_2473, Rt.box(0), Rt.box(1), Rt.box((5.5 - x_2471)));
	}
	static Object person2480_589(S3 e, Object p0, Object p1, double p2, Object p3, int p4) {
		final Rt rt = e.rt;
		Object T_2483 = p0;
		Object p_2484 = p1;
		double t_2485 = p2;
		Object tm_2486 = p3;
		int full_2487 = p4;
		Object r_2488 = figure2489_590(e, T_2483, p_2484, t_2485, tm_2486, full_2487);
		if (Rt.truthy(r_2488)) {
			Rt.drop(rt.set(r_2488, "a", turnIn2774_588(e, rt.get(r_2488, "a"))));
		}
		return r_2488;
	}
	static Object figure24892497_591(S2491 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		e.P_2498 = rt.at(rt.get(e.T_2492, "plans"), rt.get(e.p_2493, "id"));
		if (!(Rt.truthy(e.P_2498))) {
			return (Object) null;
		}
		e.o_2499 = Rt.ob();
		Rt.drop(stand2020_357(u3, e.P_2498, e.t_2494, e.o_2499));
		e.s_2500 = rt.get(e.o_2499, "seg");
		Object n_2501 = at1210_88(u3, Rt.box(Math.floor(Rt.n(rt.get(e.o_2499, "x")))), Rt.box(Math.floor(Rt.n(rt.get(e.o_2499, "z")))));
		e.r_2502 = Rt.ob(H3197, rt.get(e.p_2493, "id"), rt.get(e.o_2499, "x"), rt.get(e.o_2499, "y"), rt.get(e.o_2499, "z"), rt.get(e.o_2499, "a"), rt.get(e.o_2499, "pose"), rt.get(e.o_2499, "act"), rt.get(e.o_2499, "hold"), Rt.box(((Rt.truthy(n_2501) && Rt.truthy(rt.at(rt.get(n_2501, "rf"), ((double) ((Rt.i32(Math.floor(Rt.n(rt.get(e.o_2499, "x")))) & 15)) + ((double) ((Rt.i32(Math.floor(Rt.n(rt.get(e.o_2499, "z")))) & 15)) * 16.0))))) ? 1 : 0)), rt.get(e.P_2498, "kid"), rt.get(e.o_2499, "sp"), Rt.box(0), (Object) null);
		if (Rt.truthy(rt.get(e.o_2499, "on"))) {
			Rt.drop(rt.set(e.r_2502, "on", Rt.box(1)));
		}
		if ((Rt.truthy(rt.get(e.o_2499, "walk")) && !Rt.is(rt.get(e.s_2500, "k"), "play"))) {
			return e.r_2502;
		}
		e.g_2503 = rt.get(e.s_2500, "g");
		return Rt.GO;
	}
	static Object figure24892504_592(S2491 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3200 = Rt.U;
		if (Rt.truthy(e.g_2503)) {
			{
				Rt.drop(rt.set(e.r_2502, "g", rt.get(e.g_2503, "key")));
				if ((Rt.truthy(rt.get(e.tm_2495, "cheap")) && !(((e.full_2496) != 0)))) {
					{
						if ((((rt.get(e.g_2503, "id") == Rt.U) && ((hash1119_20(u3, rt.get(e.g_2503, "key"), Rt.box(Math.floor((e.t_2494 / 9.0))), 79.0) % rt.nlen(rt.get(e.g_2503, "m"))) == rt.m_indexOf(rt.get(e.g_2503, "m"), rt.get(e.p_2493, "id")))) && ((e.t_2494 % 9.0) < 5.0))) {
							Rt.drop(rt.set(e.r_2502, "say", Rt.ob(H3188, "", (Rt.truthy((t3200 = rt.at(Rt.ob(H3199, "anger", "heart", "heart", "ball", "bread"), rt.get(e.g_2503, "k")))) ? t3200 : "ear"), Rt.box(0), Rt.box(0), Rt.box(1), Rt.box((5.0 - (e.t_2494 % 9.0))))));
						}
						return e.r_2502;
					}
				}
				Object sp_2507 = speech2429_577(u3, e.T_2492, e.g_2503, e.t_2494, e.tm_2495);
				Object l_2508 = rt.get(sp_2507, "l");
				if ((Rt.truthy(l_2508) && !(Rt.truthy(rt.get(e.o_2499, "walk"))))) {
					{
						if (Rt.same(rt.get(l_2508, "w"), rt.get(e.p_2493, "id"))) {
							{
								Rt.drop(rt.set(e.r_2502, "say", Rt.ob(H3188, rt.get(l_2508, "t"), rt.get(l_2508, "ic"), rt.get(rt.get(sp_2507, "s"), "e"), rt.get(l_2508, "to"), rt.get(rt.get(sp_2507, "s"), "near"), rt.get(sp_2507, "left"))));
								Rt.drop(rt.set(e.r_2502, "pose", (Rt.is(rt.get(e.g_2503, "k"), "quarrel") ? "argue" : ((Rt.is(rt.get(e.g_2503, "k"), "pray") && Rt.same(rt.get(e.g_2503, "head"), rt.get(e.p_2493, "id"))) ? "pray" : "talk"))));
							}
						} else {
							if (!(Rt.truthy(rt.get(e.g_2503, "head")))) {
								Rt.drop(rt.set(e.r_2502, "pose", "listen"));
							}
						}
						Object f_2511 = (Rt.same(rt.get(l_2508, "w"), rt.get(e.p_2493, "id")) ? rt.get(l_2508, "to") : rt.get(l_2508, "w"));
						if ((((!(Rt.truthy(rt.get(e.g_2503, "head"))) || Rt.same(rt.get(l_2508, "w"), rt.get(e.p_2493, "id"))) && Rt.truthy(f_2511)) && !Rt.same(f_2511, rt.get(e.p_2493, "id")))) {
							{
								Object q_2514 = rt.at(rt.get(e.T_2492, "plans"), f_2511);
								if (Rt.truthy(q_2514)) {
									{
										Object z_2516 = Rt.ob();
										Object e_2517 = segAt2013_356(u3, q_2514, e.t_2494);
										if ((Rt.same(rt.get(e_2517, "g"), e.g_2503) && (e.t_2494 >= Rt.n(rt.get(e_2517, "arr"))))) {
											{
												Rt.drop(rt.set(z_2516, "x", rt.get(rt.get(e_2517, "p"), "x")));
												Rt.drop(rt.set(z_2516, "z", rt.get(rt.get(e_2517, "p"), "z")));
												Rt.drop(rt.set(e.r_2502, "a", Rt.box(StrictMath.atan2((Rt.n(rt.get(z_2516, "z")) - Rt.n(rt.get(e.r_2502, "z"))), (Rt.n(rt.get(z_2516, "x")) - Rt.n(rt.get(e.r_2502, "x")))))));
											}
										}
									}
								}
							}
						}
					}
				} else {
					if ((Rt.truthy(l_2508) && Rt.same(rt.get(l_2508, "w"), rt.get(e.p_2493, "id")))) {
						Rt.drop(rt.set(e.r_2502, "say", Rt.ob(H3188, rt.get(l_2508, "t"), rt.get(l_2508, "ic"), rt.get(rt.get(sp_2507, "s"), "e"), rt.get(l_2508, "to"), rt.get(rt.get(sp_2507, "s"), "near"), rt.get(sp_2507, "left"))));
					} else {
						if (((!(Rt.truthy(l_2508)) && !(Rt.truthy(rt.get(e.g_2503, "head")))) && !(Rt.truthy(rt.get(e.o_2499, "walk"))))) {
							Rt.drop(rt.set(e.r_2502, "pose", (Rt.is(rt.get(e.g_2503, "k"), "lunch") ? "stand" : "stand")));
						}
					}
				}
				return e.r_2502;
			}
		}
		return Rt.GO;
	}
	static Object figure24892505_594(S2491 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		if (((((!(Rt.truthy(rt.get(e.tm_2495, "cheap"))) || ((e.full_2496) != 0)) && Rt.is(rt.get(e.s_2500, "k"), "work")) && (rt.get(e.s_2500, "at") != Rt.U)) && !Rt.is(rt.get(e.s_2500, "j"), "guard"))) {
			{
				Object g2_2520 = mates2453_579(u3, e.T_2492, e.s_2500);
				if (Rt.truthy(g2_2520)) {
					{
						Object sp_2522 = speech2429_577(u3, e.T_2492, g2_2520, e.t_2494, e.tm_2495);
						Object l_2523 = rt.get(sp_2522, "l");
						if ((Rt.truthy(l_2523) && (Rt.same(rt.get(l_2523, "w"), rt.get(e.p_2493, "id")) || Rt.same(rt.get(l_2523, "to"), rt.get(e.p_2493, "id"))))) {
							{
								if (Rt.same(rt.get(l_2523, "w"), rt.get(e.p_2493, "id"))) {
									Rt.drop(rt.set(e.r_2502, "say", Rt.ob(H3188, rt.get(l_2523, "t"), rt.get(l_2523, "ic"), rt.get(rt.get(sp_2522, "s"), "e"), rt.get(l_2523, "to"), rt.get(rt.get(sp_2522, "s"), "near"), rt.get(sp_2522, "left"))));
								}
								if (!(Rt.truthy(rt.get(e.o_2499, "walk")))) {
									{
										Object f_2526 = (Rt.same(rt.get(l_2523, "w"), rt.get(e.p_2493, "id")) ? rt.get(l_2523, "to") : rt.get(l_2523, "w"));
										Object Q_2527 = rt.at(rt.get(e.T_2492, "plans"), f_2526);
										Object z_2528 = Rt.ob();
										if (Rt.truthy(Q_2527)) {
											{
												Rt.drop(stand2020_357(u3, Q_2527, e.t_2494, z_2528));
												Rt.drop(rt.set(e.r_2502, "a", Rt.box(StrictMath.atan2((Rt.n(rt.get(z_2528, "z")) - Rt.n(rt.get(e.r_2502, "z"))), (Rt.n(rt.get(z_2528, "x")) - Rt.n(rt.get(e.r_2502, "x")))))));
												Rt.drop(rt.set(e.r_2502, "pose", (Rt.same(rt.get(l_2523, "w"), rt.get(e.p_2493, "id")) ? "talk" : "listen")));
											}
										}
									}
								}
								return e.r_2502;
							}
						}
					}
				}
			}
		}
		if ((!(Rt.truthy(rt.get(e.tm_2495, "cheap"))) || ((e.full_2496) != 0))) {
			Rt.drop(rt.set(e.r_2502, "say", solo2460_581(u3, e.T_2492, e.P_2498, e.p_2493, e.o_2499, e.t_2494)));
		}
		if ((Rt.is(rt.get(e.s_2500, "k"), "group") && Rt.is(rt.get(e.r_2502, "pose"), "listen"))) {
			Rt.drop(rt.set(e.r_2502, "pose", "stand"));
		}
		return e.r_2502;
	}
	static Object figure2489_590(S3 e, Object p0, Object p1, double p2, Object p3, int p4) {
		final Rt rt = e.rt;
		S2491 s2491 = new S2491(e);
		s2491.T_2492 = p0;
		s2491.p_2493 = p1;
		s2491.t_2494 = p2;
		s2491.tm_2495 = p3;
		s2491.full_2496 = p4;
		Object q2497 = figure24892497_591(s2491);
		if (q2497 != Rt.GO) return q2497;
		Object q2504 = figure24892504_592(s2491);
		if (q2504 != Rt.GO) return q2504;
		Object q2505 = figure24892505_594(s2491);
		if (q2505 != Rt.GO) return q2505;
		return Rt.U;
	}
	static double nowIn2530_596(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object T_2533 = p0;
		Object tm_2534 = p1;
		double U_2535 = (Rt.n(dayLen1186_31(e, tm_2534)) / 24.0);
		return (((hours1190_32(e, tm_2534) - (dayOf1198_34(e, tm_2534) * 24.0)) - 3.0) * U_2535);
	}
	static Object planTown2536_597(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t3204 = Rt.U; Object t3205 = Rt.U; double t3206 = 0; Object t3207 = Rt.U; double t3208 = 0; Object t3209 = Rt.U; double t3210 = 0; Object t3211 = Rt.U;
		Object T_2539 = p0;
		Object day_2540 = p1;
		Object b_2541 = p2;
		Object R_2542 = (Rt.truthy((t3204 = rt.at(e.folk_83, rt.get(T_2539, "id")))) ? t3204 : Rt.arr());
		if (!Rt.same(rt.get(T_2539, "pd"), day_2540)) {
			{
				Rt.drop(rt.set(T_2539, "pd", day_2540));
				Rt.drop(rt.set(T_2539, "pi", Rt.box(0)));
				if ((Rt.truthy(rt.get(T_2539, "plans0")) && (Rt.n(rt.get(T_2539, "plans0")) > ((rt.nlen(R_2542) * 2.0) + (double) (20))))) {
					{
						Object o_2546 = Rt.ob();
						for (It i2547 = rt.iter(R_2542); i2547.next(); ) {
							Object p_2548 = i2547.v;
							if (Rt.truthy(rt.at(rt.get(T_2539, "plans"), rt.get(p_2548, "id")))) {
								Rt.drop(rt.put(o_2546, rt.get(p_2548, "id"), rt.at(rt.get(T_2539, "plans"), rt.get(p_2548, "id"))));
							}
						}
						Rt.drop(rt.set(T_2539, "plans", o_2546));
						Rt.drop(rt.set(T_2539, "plans0", rt.len(R_2542)));
					}
				}
			}
		}
		Object r0_2543 = rt.get(rt.get(e.Life_178, "stats"), "routes");
		while (((Rt.lt(rt.get(T_2539, "pi"), rt.len(R_2542)) && (Rt.n(rt.get(b_2541, "p")) > 0.0)) && ((Rt.n(rt.get(b_2541, "p")) > 99.0) || ((Rt.n(rt.get(rt.get(e.Life_178, "stats"), "routes")) - Rt.n(r0_2543)) < 5.0)))) {
			{
				Object p_2550 = rt.at(R_2542, Rt.last(rt.set(t3205 = T_2539, "pi", Rt.box((t3206 = Rt.n(rt.get(t3205, "pi"))) + 1)), t3206));
				Rt.drop(Rt.last(rt.set(t3207 = b_2541, "p", Rt.box((t3208 = Rt.n(rt.get(t3207, "p"))) - 1)), t3208));
				Rt.drop(Rt.last(rt.set(t3209 = rt.get(e.Life_178, "stats"), "plans", Rt.box((t3210 = Rt.n(rt.get(t3209, "plans"))) + 1)), t3210));
				Object n_2551 = planFor1780_315(e, T_2539, day_2540, p_2550);
				if (Rt.truthy(n_2551)) {
					{
						if (!(Rt.truthy(rt.at(rt.get(T_2539, "plans"), rt.get(p_2550, "id"))))) {
							Rt.drop(rt.set(T_2539, "plans0", Rt.add((Rt.truthy((t3211 = rt.get(T_2539, "plans0"))) ? t3211 : Rt.box(0)), Rt.box(1))));
						}
						Rt.drop(rt.put(rt.get(T_2539, "plans"), rt.get(p_2550, "id"), n_2551));
					}
				} else {
					Rt.drop(rt.del(rt.get(T_2539, "plans"), rt.get(p_2550, "id")));
				}
			}
		}
		Rt.drop(rt.set(T_2539, "done", Rt.box(Rt.ge(rt.get(T_2539, "pi"), rt.len(R_2542)))));
		return Rt.U;
	}
	static Object wanted2553_599(S3 e, Object p0) {
		final Rt rt = e.rt;
		S2555 s2555 = new S2555(e);
		Object tm_2556 = p0;
		Object L_2557 = rt.m_slice(rt.get(e.S_44, "tl"));
		if (!(Rt.truthy(rt.get(tm_2556, "i")))) {
			return L_2557;
		}
		s2555.box_2558 = Rt.arr(Rt.box(e.W_37), Rt.box(e.H_38), Rt.box(0), Rt.box(0));
		for (It i2561 = rt.iter(rt.get(tm_2556, "i")); i2561.next(); ) {
			Object i_2562 = i2561.v;
			{
				double x_2564 = (Rt.n(i_2562) % (double) (e.W_37));
				int y_2565 = (Rt.i32((Rt.n(i_2562) / (double) (e.W_37))) | 0);
				if ((x_2564 < rt.nat(s2555.box_2558, 0))) {
					Rt.drop(rt.nput(s2555.box_2558, 0, x_2564));
				}
				if (((double) (y_2565) < rt.nat(s2555.box_2558, 1))) {
					Rt.drop(rt.nput(s2555.box_2558, 1, (double) (y_2565)));
				}
				if ((x_2564 > rt.nat(s2555.box_2558, 2))) {
					Rt.drop(rt.nput(s2555.box_2558, 2, x_2564));
				}
				if (((double) (y_2565) > rt.nat(s2555.box_2558, 3))) {
					Rt.drop(rt.nput(s2555.box_2558, 3, (double) (y_2565)));
				}
			}
		}
		s2555.cx_2559 = (Rt.n(Rt.add(rt.at(s2555.box_2558, 0), rt.at(s2555.box_2558, 2))) / 2.0);
		s2555.cy_2560 = (Rt.n(Rt.add(rt.at(s2555.box_2558, 1), rt.at(s2555.box_2558, 3))) / 2.0);
		return rt.m_sort(rt.m_filter(L_2557, new Fn(s2555, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2566_599((S2555) f, a)))), new Fn(s2555, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous2570_599((S2555) f, a, b))));
	}
	static boolean anonymous2566_599(S2555 e, Object p0) {
		final Rt rt = e.rt;
		Object t_2569 = p0;
		return ((((Rt.n(rt.get(t_2569, "x")) > (rt.nat(e.box_2558, 0) - 13.0)) && Rt.lt(rt.get(t_2569, "x"), Rt.add(rt.at(e.box_2558, 2), Rt.box(13)))) && (Rt.n(rt.get(t_2569, "y")) > (rt.nat(e.box_2558, 1) - 13.0))) && Rt.lt(rt.get(t_2569, "y"), Rt.add(rt.at(e.box_2558, 3), Rt.box(13))));
	}
	static double anonymous2570_599(S2555 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_2573 = p0;
		Object b_2574 = p1;
		return (Num.hypot((Rt.n(rt.get(a_2573, "x")) - e.cx_2559), (Rt.n(rt.get(a_2573, "y")) - e.cy_2560)) - Num.hypot((Rt.n(rt.get(b_2574, "x")) - e.cx_2559), (Rt.n(rt.get(b_2574, "y")) - e.cy_2560)));
	}
	static boolean prep2575_600(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object T_2578 = p0;
		Object tm_2579 = p1;
		Object b_2580 = p2;
		if (!(work801_167(e, T_2578, tm_2579, b_2580))) {
			return false;
		}
		if ((!Rt.same(rt.get(T_2578, "pd"), rt.get(T_2578, "day")) || !(Rt.truthy(rt.get(T_2578, "done"))))) {
			Rt.drop(planTown2536_597(e, T_2578, rt.get(T_2578, "day"), b_2580));
		}
		return true;
	}
	static Object people2581_601(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t3212 = Rt.U; Object t3214 = Rt.U; Object t3215 = Rt.U; Object t3216 = Rt.U;
		Object tm_2584 = p0;
		tm_2584 = (Rt.truthy((t3212 = tm_2584)) ? t3212 : Rt.ob());
		Rt.drop(fresh666_150(e));
		Rt.drop((e.calls_89++));
		Object b_2585 = Rt.ob(H3213, (Rt.truthy((t3214 = rt.get(tm_2584, "tiles"))) ? t3214 : Rt.box(4)), (Rt.truthy((t3215 = rt.get(tm_2584, "plans"))) ? t3215 : Rt.box(4)), Rt.box(((Rt.n(rt.get(tm_2584, "tiles")) > 99.0) ? 1000000000 : 40)), Rt.box(((Rt.n(rt.get(tm_2584, "plans")) > 99.0) ? 1000000000 : 1)));
		Object o_2586 = Rt.arr();
		Object set_2587 = rt.get(tm_2584, "i");
		if (Rt.truthy(set_2587)) {
			{
				int k_2590 = 0;
				for (; ((double) (k_2590) < rt.nlen(set_2587)); Rt.drop((k_2590++))) {
					Rt.drop(rt.nput(e.mark_174, rt.at(set_2587, k_2590), (double) (e.calls_89)));
				}
			}
		}
		boolean left_2588 = false;
		for (It i2591 = rt.iter(wanted2553_599(e, tm_2584)); i2591.next(); ) {
			Object t_2592 = i2591.v;
			{
				Object T_2594 = town795_166(e, t_2592, tm_2584);
				if (!(prep2575_600(e, T_2594, tm_2584, b_2585))) {
					{
						left_2588 = true;
						if (!(Rt.truthy(rt.len(rt.keys(rt.get(T_2594, "plans")))))) {
							continue;
						}
					}
				}
				if (((((!(Rt.truthy(rt.get(T_2594, "done"))) || Rt.truthy(rt.len(rt.get(T_2594, "q")))) || Rt.truthy(rt.get(T_2594, "stale"))) || Rt.lt(rt.get(T_2594, "scan"), rt.len(rt.get(T_2594, "reg")))) || (Rt.truthy(rt.get(T_2594, "day")) && !Rt.same(rt.get(rt.get(T_2594, "day"), "D"), dayOf1198_34(e, tm_2584))))) {
					left_2588 = true;
				}
				double x_2595 = nowIn2530_596(e, T_2594, tm_2584);
				Object len_2596 = dayLen1186_31(e, tm_2584);
				double D_2597 = dayOf1198_34(e, tm_2584);
				Object R_2598 = (Rt.truthy((t3216 = rt.at(e.folk_83, rt.get(T_2594, "id")))) ? t3216 : Rt.arr());
				if (!(Rt.truthy(rt.get(T_2594, "day")))) {
					continue;
				}
				for (It i2600 = rt.iter(R_2598); i2600.next(); ) {
					Object p_2601 = i2600.v;
					{
						Object P_2603 = rt.at(rt.get(T_2594, "plans"), rt.get(p_2601, "id"));
						if (((!(Rt.truthy(P_2603)) || !Rt.same(rt.get(P_2603, "len"), len_2596)) || !Rt.same(rt.get(P_2603, "D"), D_2597))) {
							continue;
						}
						Object r_2604 = person2480_589(e, T_2594, p_2601, x_2595, tm_2584, 0);
						if ((Rt.truthy(r_2604) && (!(Rt.truthy(set_2587)) || Rt.same(rt.at(e.mark_174, ((double) ((Rt.i32(Rt.n(rt.get(r_2604, "x"))) >> 4)) + ((double) ((Rt.i32(Rt.n(rt.get(r_2604, "z"))) >> 4)) * (double) (e.W_37)))), e.calls_89)))) {
							Rt.drop(rt.m_push(o_2586, r_2604));
						}
					}
				}
			}
		}
		e.waiting_175 = left_2588;
		if ((((double) (e.calls_89) % 600.0) == 0)) {
			Rt.drop(tidy2605_606(e));
		}
		return o_2586;
	}
	static Object tidy2605_606(S3 e) {
		final Rt rt = e.rt;
		Object L_2608 = rt.m_sort(rt.m_map(rt.keys(e.towns_82), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous2609_606((S3) f, a))), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous2613_606((S3) f, a, b))));
		for (It i2618 = rt.iter(rt.m_slice(L_2608, Rt.box(6))); i2618.next(); ) {
			Object T_2619 = i2618.v;
			if ((((double) (e.calls_89) - Rt.n(rt.get(T_2619, "seen"))) > 300.0)) {
				{
					Rt.drop(rt.del(e.towns_82, rt.get(T_2619, "id")));
					for (It i2621 = rt.iter(rt.get(T_2619, "reg")); i2621.next(); ) {
						Object i_2622 = i2621.v;
						{
							boolean used_2624 = false;
							{
								final Object o2625 = e.towns_82;
								for (String i2625 : rt.keysIn(o2625)) {
									if (!rt.still(o2625, i2625)) continue;
									Object k_2626 = i2625;
									if (Rt.truthy(rt.at(rt.get(rt.at(e.towns_82, k_2626), "has"), i_2622))) {
										used_2624 = true;
									}
								}
							}
							if (!(used_2624)) {
								{
									Rt.drop(drop769_163(e, i_2622));
									Rt.drop(rt.del(e.tiles_68, i_2622));
									Rt.drop(rt.del(e.ports_69, Rt.box((Rt.n(i_2622) * 2.0))));
									Rt.drop(rt.del(e.ports_69, Rt.box(((Rt.n(i_2622) * 2.0) + (double) (1)))));
								}
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object anonymous2609_606(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object k_2612 = p0;
		return rt.at(e.towns_82, k_2612);
	}
	static double anonymous2613_606(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_2616 = p0;
		Object b_2617 = p1;
		return (Rt.n(rt.get(b_2617, "seen")) - Rt.n(rt.get(a_2616, "seen")));
	}
	static Object settle2628_607(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t3217 = Rt.U;
		Object tm_2631 = p0;
		tm_2631 = rt.plus(rt.plus(rt.spread(Rt.ob(), (Rt.truthy((t3217 = tm_2631)) ? t3217 : Rt.ob())), "tiles", Rt.box(1000000000)), "plans", Rt.box(1000000000));
		{
			int k_2633 = 0;
			for (; ((double) (k_2633) < 4.0); Rt.drop((k_2633++))) {
				{
					Rt.drop(people2581_601(e, tm_2631));
					if (!(e.waiting_175)) {
						break;
					}
				}
			}
		}
		return e.Life_178;
	}
	static Object thought26352641_612(S2637 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3218 = Rt.U; Object t3219 = Rt.U; Object t3220 = Rt.U; Object t3221 = Rt.U;
		e.t_2642 = rt.get(e.T_2638, "t");
		e.o_2643 = Rt.arr();
		e.a_2644 = ageOf1162_26(u3, e.p_2639);
		e.ev_2645 = (Rt.truthy((t3218 = rt.get(e.t_2642, "ev"))) ? t3218 : Rt.ob());
		Object sp_2646 = who1149_25(u3, rt.get(e.p_2639, "sp"));
		double Y_2647 = year1159_26(u3);
		e.me_2649 = known1233_155(u3, rt.at(u3.about_88, rt.get(e.p_2639, "id")));
		if ((Rt.n(rt.get(e.t_2642, "hungry")) > 0.0)) {
			Rt.drop(add2657_612(e, 6.0, "I could eat a chair.", "bread", rt.get(e.ev_2645, "hungry")));
		}
		if ((Rt.truthy(rt.get(u3.S_44, "dry")) && (Num.hypot((Rt.n(rt.get(rt.get(u3.S_44, "dry"), "x")) - Rt.n(rt.get(e.t_2642, "x"))), (Rt.n(rt.get(rt.get(u3.S_44, "dry"), "y")) - Rt.n(rt.get(e.t_2642, "y")))) < Rt.n(rt.get(rt.get(u3.S_44, "dry"), "r"))))) {
			Rt.drop(add2657_612(e, 4.0, "If it does not rain soon I am having a word with somebody.", "storm", rt.get(e.ev_2645, "drought")));
		}
		if ((Rt.truthy(rt.get(e.p_2639, "pr")) && !(Rt.truthy(rt.get(rt.get(e.p_2639, "pr"), "ok"))))) {
			Rt.drop(add2657_612(e, 3.0, Rt.cat("I promised ", rt.get(rt.get(e.p_2639, "pr"), "fn"), " I would ", rt.at(u3.GOALV_139, rt.get(rt.get(e.p_2639, "pr"), "g")), ". I have not forgotten."), "star", (Rt.truthy((t3219 = rt.get(rt.get(e.p_2639, "pr"), "l"))) ? t3219 : rt.get(rt.get(e.p_2639, "pr"), "e"))));
		} else {
			if (Rt.truthy(rt.at(u3.GOALV_139, rt.get(e.p_2639, "g")))) {
				Rt.drop(add2657_612(e, 2.0, (Rt.truthy(rt.get(e.p_2639, "gd")) ? rt.m_replace(Rt.cat("I did ", rt.m_replace(rt.at(u3.GOALV_139, rt.get(e.p_2639, "g")), "my own", "my own"), ", you know. Nobody asks about it."), "I did be", "I came to be") : Rt.cat("One day I will ", rt.at(u3.GOALV_139, rt.get(e.p_2639, "g")), ".")), "star", e.me_2649));
			}
		}
		if (Rt.truthy(sp_2646)) {
			{
				Object v_2665 = opin1169_27(u3, e.p_2639, rt.get(sp_2646, "id"));
				Rt.drop(add2657_612(e, 2.0, ((Rt.n(v_2665) > 60.0) ? Rt.cat("I like it when ", rt.get(sp_2646, "n"), " laughs.") : ((Rt.n(v_2665) < 10.0) ? Rt.cat(rt.get(sp_2646, "n"), " and I should talk. After supper. Or after winter.") : Rt.cat("I wonder what ", rt.get(sp_2646, "n"), " is cooking."))), ((Rt.n(v_2665) < 10.0) ? "broken" : "heart"), e.me_2649));
			}
		}
		Object hi_2650 = Rt.box(0);
		Object lo_2651 = Rt.box(0);
		Object hv_2652 = Rt.box(40);
		Object lv_2653 = Rt.box((-12));
		{
			double i_2667 = 0.0;
			for (; (i_2667 < rt.nlen(rt.get(e.p_2639, "op"))); Rt.drop((i_2667 = (i_2667 + (double) (2))))) {
				{
					Object q_2669 = who1149_25(u3, rt.at(rt.get(e.p_2639, "op"), i_2667));
					if (((!(Rt.truthy(q_2669)) || Rt.same(q_2669, sp_2646)) || kin1177_28(u3, e.p_2639, q_2669))) {
						continue;
					}
					if (Rt.gt(rt.at(rt.get(e.p_2639, "op"), (i_2667 + (double) (1))), hv_2652)) {
						{
							hv_2652 = rt.at(rt.get(e.p_2639, "op"), (i_2667 + (double) (1)));
							hi_2650 = q_2669;
						}
					}
					if (Rt.lt(rt.at(rt.get(e.p_2639, "op"), (i_2667 + (double) (1))), lv_2653)) {
						{
							lv_2653 = rt.at(rt.get(e.p_2639, "op"), (i_2667 + (double) (1)));
							lo_2651 = q_2669;
						}
					}
				}
			}
		}
		if (Rt.truthy(hi_2650)) {
			Rt.drop(add2657_612(e, 1.6, Rt.cat(rt.get(hi_2650, "n"), " is good company. I should say so one day."), "heart", rt.at(u3.about_88, rt.get(hi_2650, "id"))));
		}
		if (Rt.truthy(lo_2651)) {
			Rt.drop(add2657_612(e, 2.4, Rt.cat("I bet ", rt.get(lo_2651, "n"), " is telling people about me."), "anger", rt.at(u3.about_88, rt.get(lo_2651, "id"))));
		}
		if (Rt.truthy(rt.get(u3.S_44, "families"))) {
			for (It i2672 = rt.iter((Rt.truthy((t3220 = rt.get(rt.get(u3.S_44, "families"), "grudges"))) ? t3220 : Rt.arr())); i2672.next(); ) {
				Object g_2673 = i2672.v;
				if ((Rt.truthy(rt.get(e.p_2639, "fm")) && (Rt.same(rt.get(g_2673, "a"), rt.get(e.p_2639, "fm")) || Rt.same(rt.get(g_2673, "b"), rt.get(e.p_2639, "fm"))))) {
					Rt.drop(add2657_612(e, 2.5, Rt.cat("We have not forgotten about ", rt.get(g_2673, "cause"), "."), "anger", (Rt.truthy((t3221 = rt.get(g_2673, "l"))) ? t3221 : rt.get(g_2673, "e"))));
				}
			}
		}
		if (Rt.truthy(rt.get(e.p_2639, "mark"))) {
			Rt.drop(add2657_612(e, 1.5, (Rt.is(rt.get(rt.get(e.p_2639, "mark"), "k"), "hoarder") ? "There is a loaf under the bed. Just in case." : "You do not forget the years you grow up in."), "bread", rt.get(rt.get(e.p_2639, "mark"), "e")));
		}
		if (Rt.same(rt.get(e.p_2639, "id"), rt.get(e.t_2642, "ld"))) {
			Rt.drop(add2657_612(e, 4.0, ((Rt.n(rt.get(e.t_2642, "ap")) < 38.0) ? "They nod, but they do not mean it." : "I hope nobody asks me about the fence today."), "crown", rt.get(e.ev_2645, "leader")));
		}
		return Rt.GO;
	}
	static Object thought26352654_615(S2637 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t3222 = Rt.U; Object t3223 = Rt.U; Object t3225 = Rt.U; Object t3226 = Rt.U; Object t3227 = Rt.U; Object t3228 = Rt.U; Object t3229 = Rt.U;
		if ((Rt.truthy(rt.get(e.t_2642, "plot")) && (Rt.same(rt.get(rt.get(e.t_2642, "plot"), "by"), rt.get(e.p_2639, "id")) || (rt.m_indexOf(rt.get(rt.get(e.t_2642, "plot"), "allies"), rt.get(e.p_2639, "id")) >= 0.0)))) {
			Rt.drop(add2657_612(e, 6.0, "Act natural. Turnips.", "ear", rt.get(rt.get(e.t_2642, "plot"), "e")));
		}
		if ((Rt.truthy(rt.get(e.p_2639, "j")) && (Rt.n(rt.get(e.p_2639, "sk")) < 0.4))) {
			Rt.drop(add2657_612(e, 2.0, Rt.cat("I am not sure I am cut out to be a ", rt.at(u3.JOBN_96, rt.get(e.p_2639, "j")), "."), "question", e.me_2649));
		}
		if ((Rt.truthy(rt.get(e.p_2639, "j")) && (Rt.n(rt.get(e.p_2639, "sk")) > 0.85))) {
			Rt.drop(add2657_612(e, 1.6, Rt.cat("Nobody round here is a better ", rt.at(u3.JOBN_96, rt.get(e.p_2639, "j")), " than me. I would never say it. Much."), "star", e.me_2649));
		}
		if (((Rt.truthy(rt.get(e.p_2639, "f")) && Rt.truthy(rt.at(rt.get(u3.S_44, "faiths"), rt.get(e.p_2639, "f")))) && (Rt.n(rt.get(rt.get(e.p_2639, "tr"), "devout")) > 0.6))) {
			Rt.drop(add2657_612(e, 2.0, Rt.cat("They say ", rt.get(rt.at(rt.get(u3.S_44, "faiths"), rt.get(e.p_2639, "f")), "creed"), ". It does make you think."), "candle", rt.get(rt.at(rt.get(u3.S_44, "faiths"), rt.get(e.p_2639, "f")), "e")));
		}
		if ((e.a_2644 > 66.0)) {
			Rt.drop(add2657_612(e, 3.0, "I have sat on better benches than this.", "boot", e.me_2649));
		}
		if ((e.a_2644 < 14.0)) {
			Rt.drop(rt.m_splice(e.o_2643, Rt.box(0), rt.len(e.o_2643), Rt.arr(Rt.box(3), "If I had a bucket, I could be anybody.", "star", e.me_2649), Rt.arr(Rt.box(2), "What do goats think about?", "question", e.me_2649), Rt.arr(Rt.box(2), "I am not tired. I am only lying down.", "sleep", e.me_2649)));
		}
		Object w_2655 = (Rt.truthy((t3222 = rt.get(e.T_2638, "day"))) ? rt.at(rt.get(u3.S_44, "bl"), rt.get(e.p_2639, "h")) : t3222);
		if ((Rt.truthy(w_2655) && Rt.truthy(rt.get(w_2655, "need")))) {
			Rt.drop(add2657_612(e, 1.8, Rt.cat("The house wants ", rt.get(w_2655, "need"), "."), "house", (Rt.truthy((t3223 = rt.get(e.ev_2645, "fall"))) ? t3223 : rt.get(e.ev_2645, "rise"))));
		}
		if (!(Rt.truthy(rt.len(e.o_2643)))) {
			Rt.drop(add2657_612(e, 1.0, "I had something to do today. It will come to me.", "question", e.me_2649));
		}
		Object s_2656 = Rt.box(0);
		for (It i2674 = rt.iter(e.o_2643); i2674.next(); ) {
			Object q_2675 = i2674.v;
			Rt.drop((s_2656 = Rt.add(s_2656, rt.at(q_2675, 0))));
		}
		Rt.drop((s_2656 = Rt.box((Rt.n(s_2656) * r011126_21(u3, rt.get(e.p_2639, "u"), Rt.box(e.k_2640), 88)))));
		for (It i2676 = rt.iter(e.o_2643); i2676.next(); ) {
			Object q_2677 = i2676.v;
			{
				Rt.drop((s_2656 = Rt.box((Rt.n(s_2656) - rt.nat(q_2677, 0)))));
				if ((Rt.n(s_2656) <= 0.0)) {
					return Rt.ob(H3224, rt.at(q_2677, 1), rt.at(q_2677, 2), (Rt.truthy((t3229 = (Rt.truthy((t3228 = (Rt.truthy((t3227 = (Rt.truthy((t3226 = (Rt.truthy((t3225 = rt.at(q_2677, 3))) ? t3225 : e.me_2649))) ? t3226 : known1233_155(u3, rt.get(e.ev_2645, "leader"))))) ? t3227 : known1233_155(u3, rt.get(e.ev_2645, "found"))))) ? t3228 : known1233_155(u3, rt.get(e.ev_2645, "start"))))) ? t3229 : Rt.box(0)));
				}
			}
		}
		return (Object) null;
	}
	static Object thought2635_611(S3 e, Object p0, Object p1, double p2) {
		final Rt rt = e.rt;
		S2637 s2637 = new S2637(e);
		s2637.T_2638 = p0;
		s2637.p_2639 = p1;
		s2637.k_2640 = p2;
		thought26352641_612(s2637);
		Object q2654 = thought26352654_615(s2637);
		if (q2654 != Rt.GO) return q2654;
		return Rt.U;
	}
	static Object add2657_612(S2637 e, double p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		double w_2660 = p0;
		Object s_2661 = p1;
		Object ic_2662 = p2;
		Object e_2663 = p3;
		return rt.m_push(e.o_2643, Rt.arr(Rt.box(w_2660), s_2661, ic_2662, known1233_155(u3, e_2663)));
	}
	static Object oneOf2679_618(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t3230 = Rt.U; Object t3232 = Rt.U; Object t3233 = Rt.U; Object t3234 = Rt.U; Object t3236 = Rt.U;
		S2681 s2681 = new S2681(e);
		s2681.id_2682 = p0;
		Object tm_2683 = p1;
		tm_2683 = (Rt.truthy((t3230 = tm_2683)) ? t3230 : Rt.ob());
		Rt.drop(fresh666_150(e));
		Object p_2684 = who1149_25(e, s2681.id_2682);
		if (!(Rt.truthy(p_2684))) {
			return (Object) null;
		}
		Object t_2685 = rt.at(rt.get(e.S_44, "towns"), rt.get(p_2684, "town"));
		if (!(Rt.truthy(t_2685))) {
			return (Object) null;
		}
		Rt.drop((e.calls_89++));
		s2681.T_2686 = town795_166(e, t_2685, tm_2683);
		Object b_2687 = Rt.ob(H3213, (Rt.truthy((t3232 = rt.get(tm_2683, "tiles"))) ? t3232 : Rt.box(4)), (Rt.truthy((t3233 = rt.get(tm_2683, "plans"))) ? t3233 : Rt.box(4)), Rt.box(40), Rt.box(1));
		if ((!(prep2575_600(e, s2681.T_2686, tm_2683, b_2687)) && !(Rt.truthy(rt.at(rt.get(s2681.T_2686, "plans"), s2681.id_2682))))) {
			return (Object) null;
		}
		s2681.x_2688 = nowIn2530_596(e, s2681.T_2686, tm_2683);
		Object P_2689 = rt.at(rt.get(s2681.T_2686, "plans"), s2681.id_2682);
		if (((!(Rt.truthy(P_2689)) || !Rt.same(rt.get(P_2689, "D"), dayOf1198_34(e, tm_2683))) || !Rt.same(rt.get(P_2689, "len"), dayLen1186_31(e, tm_2683)))) {
			return (Object) null;
		}
		Object r_2690 = person2480_589(e, s2681.T_2686, p_2684, s2681.x_2688, tm_2683, 1);
		if (!(Rt.truthy(r_2690))) {
			return (Object) null;
		}
		s2681.s_2691 = segAt2013_356(e, P_2689, s2681.x_2688);
		Object full_2692 = Rt.cat(rt.get(p_2684, "n"), (Rt.truthy(rt.get(p_2684, "sn")) ? Rt.cat(" ", rt.get(p_2684, "sn")) : ""));
		Rt.drop(rt.set(r_2690, "n", full_2692));
		Object act_2693 = rt.get(r_2690, "act");
		Rt.drop(rt.set(r_2690, "doing", Rt.cat(rt.get(p_2684, "n"), " is ", ((Rt.truthy(rt.callM(rt.pattern(R13, "^(at |on |off |out |asleep|in )", ""), "test", act_2693)) || Rt.truthy(rt.callM(rt.pattern(R14, "ing\\b", ""), "test", rt.at(rt.m_split(act_2693, " "), 0)))) ? act_2693 : (Rt.truthy(rt.callM(rt.pattern(R15, "^(off)", ""), "test", act_2693)) ? act_2693 : Rt.cat("busy ", act_2693))), ".")));
		Rt.drop(rt.set(r_2690, "job", (Rt.same(rt.get(p_2684, "id"), rt.get(t_2685, "ld")) ? rt.m_toLowerCase((Rt.truthy((t3234 = rt.m_trim(rt.callM(e.Sim_42, "title", t_2685)))) ? t3234 : "leader")) : (Rt.truthy(rt.get(p_2684, "j")) ? rt.at(e.JOBN_96, rt.get(p_2684, "j")) : ((Rt.n(rt.get(P_2689, "a")) < 14.0) ? "child" : (Rt.truthy((t3236 = rt.at(Rt.ob(H3235, "farmer", "fisher", "miller", "storekeeper", "cook", "weaver and mender", "water carrier", "forager"), rt.at(rt.get(rt.get(s2681.T_2686, "day"), "job"), s2681.id_2682)))) ? t3236 : ""))))));
		Rt.drop(rt.set(r_2690, "where", Rt.box(((double) ((Rt.i32(Rt.n(rt.get(r_2690, "x"))) >> 4)) + ((double) ((Rt.i32(Rt.n(rt.get(r_2690, "z"))) >> 4)) * (double) (e.W_37))))));
		Rt.drop(rt.set(r_2690, "with", ((Rt.truthy(rt.get(s2681.s_2691, "g")) && (s2681.x_2688 >= Rt.n(rt.get(s2681.s_2691, "arr")))) ? rt.m_filter((Rt.truthy(rt.get(rt.get(s2681.s_2691, "g"), "head")) ? rt.m_concat(rt.get(rt.get(s2681.s_2691, "g"), "m"), Rt.arr(rt.get(rt.get(s2681.s_2691, "g"), "head"))) : rt.get(rt.get(s2681.s_2691, "g"), "m")), new Fn(s2681, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous2696_621((S2681) f, a)))) : Rt.arr())));
		Rt.drop(rt.set(r_2690, "thought", thought2635_611(e, s2681.T_2686, p_2684, (Math.floor((s2681.x_2688 / 20.0)) + (Rt.n(rt.get(rt.get(s2681.T_2686, "day"), "D")) * 100.0)))));
		Object f_2694 = rt.get(r_2690, "thought");
		Rt.drop(rt.set(r_2690, "mood", ((Rt.n(rt.get(t_2685, "hungry")) > 1.0) ? "hungry" : (Rt.gt(rt.get(p_2684, "sulk"), rt.get(e.S_44, "m")) ? "sulking" : (Rt.truthy(rt.get(p_2684, "md")) ? "in a strange mood" : ((Rt.is(rt.get(s2681.s_2691, "k"), "bed") && !(Rt.truthy(rt.get(r_2690, "sp")))) ? "asleep" : ((Rt.truthy(rt.get(s2681.s_2691, "g")) && Rt.is(rt.get(rt.get(s2681.s_2691, "g"), "k"), "quarrel")) ? "cross" : ((Rt.truthy(rt.get(s2681.s_2691, "g")) && (Rt.is(rt.get(rt.get(s2681.s_2691, "g"), "k"), "court") || Rt.is(rt.get(rt.get(s2681.s_2691, "g"), "k"), "party"))) ? "cheerful" : (((rt.get(t_2685, "ap") != Rt.U) && (Rt.n(rt.get(t_2685, "ap")) < 30.0)) ? "fed up with the way things are run" : "well enough")))))))));
		Rt.drop(rt.set(r_2690, "today", Rt.arr()));
		Object last_2695 = "";
		for (It i2701 = rt.iter(rt.get(P_2689, "segs")); i2701.next(); ) {
			Object q_2702 = i2701.v;
			{
				double h_2704 = ((double) (3) + (Rt.n(rt.get(q_2702, "arr")) / (Rt.n(rt.get(P_2689, "len")) / 24.0)));
				if (Rt.same(rt.get(q_2702, "act"), last_2695)) {
					continue;
				}
				last_2695 = rt.get(q_2702, "act");
				Rt.drop(rt.m_push(rt.get(r_2690, "today"), Rt.ob(H3237, (Rt.same(q_2702, rt.at(rt.get(P_2689, "segs"), 0)) ? "" : hm2778_609(e, h_2704)), rt.get(q_2702, "act"), Rt.box((Rt.same(q_2702, s2681.s_2691) ? 1 : 0)))));
			}
		}
		Rt.drop(rt.set(r_2690, "e", (Rt.truthy(rt.get(r_2690, "say")) ? rt.get(rt.get(r_2690, "say"), "e") : (Rt.truthy(f_2694) ? rt.get(f_2694, "e") : Rt.box(0)))));
		return r_2690;
	}
	static boolean anonymous2696_621(S2681 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object q_2699 = p0;
		if ((Rt.same(q_2699, e.id_2682) || !(Rt.truthy(rt.at(rt.get(e.T_2686, "plans"), q_2699))))) {
			return false;
		}
		Object e_2700 = segAt2013_356(u3, rt.at(rt.get(e.T_2686, "plans"), q_2699), e.x_2688);
		return (Rt.same(rt.get(e_2700, "g"), rt.get(e.s_2691, "g")) && (e.x_2688 >= Rt.n(rt.get(e_2700, "arr"))));
	}
	static Object dots2705_623(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t3238 = Rt.U;
		Object tm_2708 = p0;
		tm_2708 = (Rt.truthy((t3238 = tm_2708)) ? t3238 : Rt.ob());
		Rt.drop(fresh666_150(e));
		double h_2709 = hour1194_33(e, tm_2708);
		double D_2710 = dayOf1198_34(e, tm_2708);
		Object o_2711 = Rt.arr();
		for (It i2712 = rt.iter(rt.get(e.S_44, "people")); i2712.next(); ) {
			Object p_2713 = i2712.v;
			{
				if (Rt.truthy(rt.get(p_2713, "gone"))) {
					continue;
				}
				Object t_2715 = rt.at(rt.get(e.S_44, "towns"), rt.get(p_2713, "town"));
				Object c_2716 = Rt.add(rt.get(t_2715, "x"), Rt.box((Rt.n(rt.get(t_2715, "y")) * (double) (e.W_37))));
				double a_2717 = ageOf1162_26(e, p_2713);
				Object home_2718 = ((Rt.n(rt.get(p_2713, "h")) >= 0.0) ? rt.get(p_2713, "h") : c_2716);
				double w_2719 = (7.4 + (r011126_21(e, rt.get(p_2713, "u"), Rt.box(D_2710), 92) * 0.7));
				Object i_2720 = home_2718;
				if ((Rt.is(rt.get(p_2713, "j"), "guard") ? ((h_2709 > 14.0) || (h_2709 < 1.0)) : (((h_2709 > w_2719) && (h_2709 < 12.0)) || ((h_2709 > 13.0) && (h_2709 < 17.0))))) {
					i_2720 = (((a_2717 < 12.0) || (a_2717 > 70.0)) ? home_2718 : rt.callM(e.Sim_42, "workplace", p_2713));
				} else {
					if ((((h_2709 > 17.3) && (h_2709 < 19.0)) && (r011126_21(e, rt.get(p_2713, "u"), Rt.box(D_2710), 25) < 0.5))) {
						i_2720 = c_2716;
					}
				}
				Rt.drop(rt.m_push(o_2711, Rt.ob(H3239, rt.get(p_2713, "id"), i_2720)));
			}
		}
		return o_2711;
	}
	static Object smooth2721_626(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t3241 = Rt.U; Object t3242 = Rt.U; Object t3243 = Rt.U; Object t3244 = Rt.U; Object t3245 = Rt.U; Object t3246 = Rt.U;
		Object mem_2724 = p0;
		Object list_2725 = p1;
		Object dt_2726 = p2;
		Object seen_2727 = Rt.ob();
		for (It i2728 = rt.iter(list_2725); i2728.next(); ) {
			Object r_2729 = i2728.v;
			{
				Rt.drop(rt.nput(seen_2727, rt.get(r_2729, "id"), (double) (1)));
				Object m_2731 = rt.at(mem_2724, rt.get(r_2729, "id"));
				if (!(Rt.truthy(m_2731))) {
					{
						Rt.drop(rt.put(mem_2724, rt.get(r_2729, "id"), Rt.ob(H3240, rt.get(r_2729, "x"), rt.get(r_2729, "y"), rt.get(r_2729, "z"), rt.get(r_2729, "a"), (Object) null, Rt.box(0))));
						continue;
					}
				}
				double gap_2732 = Num.hypot((Rt.n(rt.get(r_2729, "x")) - Rt.n(rt.get(m_2731, "x"))), (Rt.n(rt.get(r_2729, "z")) - Rt.n(rt.get(m_2731, "z"))));
				double step_2733 = Math.max(((Rt.n(rt.get(r_2729, "sp")) * Rt.n(dt_2726)) * 1.6), 0.35);
				if ((!(Rt.truthy(rt.get(m_2731, "r"))) && (gap_2732 <= (step_2733 + 0.02)))) {
					{
						Rt.drop(rt.set(m_2731, "x", rt.get(r_2729, "x")));
						Rt.drop(rt.set(m_2731, "y", rt.get(r_2729, "y")));
						Rt.drop(rt.set(m_2731, "z", rt.get(r_2729, "z")));
					}
				} else {
					if ((gap_2732 > 70.0)) {
						{
							Rt.drop(rt.set(m_2731, "r", (Object) null));
							Rt.drop(rt.set(m_2731, "x", rt.get(r_2729, "x")));
							Rt.drop(rt.set(m_2731, "y", rt.get(r_2729, "y")));
							Rt.drop(rt.set(m_2731, "z", rt.get(r_2729, "z")));
							Rt.drop(rt.set(r_2729, "new", Rt.box(1)));
						}
					} else {
						{
							if (((!(Rt.truthy(rt.get(m_2731, "r"))) || ((Num.hypot((Rt.n(rt.get(m_2731, "gx")) - Rt.n(rt.get(r_2729, "x"))), (Rt.n(rt.get(m_2731, "gz")) - Rt.n(rt.get(r_2729, "z")))) > 1.5) && (Rt.n(rt.get(m_2731, "d")) > (Rt.n(rt.get(rt.get(m_2731, "r"), "L")) * 0.5)))) || Rt.ge(rt.get(m_2731, "d"), rt.get(rt.get(m_2731, "r"), "L")))) {
								{
									Object q_2742 = route551_127(e, Rt.box(Math.floor(Rt.n(rt.get(m_2731, "x")))), Rt.box(Math.floor(Rt.n(rt.get(m_2731, "z")))), Rt.box(Math.floor(Rt.n(rt.get(r_2729, "x")))), Rt.box(Math.floor(Rt.n(rt.get(r_2729, "z")))));
									if (!(Rt.truthy(q_2742))) {
										{
											Rt.drop(rt.set(m_2731, "r", (Object) null));
											Rt.drop(rt.set(m_2731, "x", rt.get(r_2729, "x")));
											Rt.drop(rt.set(m_2731, "y", rt.get(r_2729, "y")));
											Rt.drop(rt.set(m_2731, "z", rt.get(r_2729, "z")));
											Rt.drop(rt.set(r_2729, "new", Rt.box(1)));
											continue;
										}
									}
									Rt.drop(rt.set(m_2731, "r", q_2742));
									Rt.drop(rt.set(m_2731, "d", Rt.box(0)));
									Rt.drop(rt.set(m_2731, "gx", rt.get(r_2729, "x")));
									Rt.drop(rt.set(m_2731, "gz", rt.get(r_2729, "z")));
								}
							}
							Rt.drop(rt.set((t3241 = m_2731), "d", Rt.add(rt.get(t3241, "d"), Rt.box((Math.max(5.0, Rt.n(Rt.add(rt.get(r_2729, "sp"), Rt.box(2.5)))) * Rt.n(dt_2726))))));
							Object o_2739 = along617_138(e, rt.get(m_2731, "r"), rt.get(m_2731, "d"), e.O_124);
							double k_2740 = Math.min(1.0, (Rt.n(dt_2726) * 12.0));
							Rt.drop(rt.set((t3242 = m_2731), "x", Rt.add(rt.get(t3242, "x"), Rt.box(((Rt.n(rt.get(o_2739, "x")) - Rt.n(rt.get(m_2731, "x"))) * k_2740)))));
							Rt.drop(rt.set((t3243 = m_2731), "z", Rt.add(rt.get(t3243, "z"), Rt.box(((Rt.n(rt.get(o_2739, "z")) - Rt.n(rt.get(m_2731, "z"))) * k_2740)))));
							Rt.drop(rt.set((t3244 = m_2731), "y", Rt.add(rt.get(t3244, "y"), Rt.box(((Rt.n(rt.get(o_2739, "y")) - Rt.n(rt.get(m_2731, "y"))) * k_2740)))));
							Rt.drop(rt.set(r_2729, "a", Rt.box(StrictMath.atan2((Rt.n(rt.get(r_2729, "z")) - Rt.n(rt.get(m_2731, "z"))), (Rt.n(rt.get(r_2729, "x")) - Rt.n(rt.get(m_2731, "x")))))));
							if (Rt.lt(rt.get(m_2731, "d"), rt.get(rt.get(m_2731, "r"), "L"))) {
								Rt.drop(rt.set(r_2729, "a", (Rt.truthy((t3245 = rt.get(o_2739, "a"))) ? t3245 : rt.get(r_2729, "a"))));
							}
							Rt.drop(rt.set(r_2729, "pose", "run"));
							Rt.drop(rt.set(r_2729, "sp", Rt.box(5)));
							if ((Num.hypot((Rt.n(rt.get(r_2729, "x")) - Rt.n(rt.get(m_2731, "x"))), (Rt.n(rt.get(r_2729, "z")) - Rt.n(rt.get(m_2731, "z")))) < 0.4)) {
								Rt.drop(rt.set(m_2731, "r", (Object) null));
							}
						}
					}
				}
				Rt.drop(rt.set(r_2729, "x", rt.get(m_2731, "x")));
				Rt.drop(rt.set(r_2729, "y", rt.get(m_2731, "y")));
				Rt.drop(rt.set(r_2729, "z", rt.get(m_2731, "z")));
				double da_2734 = (Rt.n(rt.get(r_2729, "a")) - Rt.n(rt.get(m_2731, "a")));
				while ((da_2734 > Rt.n(Rt.box(Math.PI)))) {
					Rt.drop((da_2734 = (da_2734 - e.TAU_41)));
				}
				while ((da_2734 < (-Rt.n(Rt.box(Math.PI))))) {
					Rt.drop((da_2734 = (da_2734 + e.TAU_41)));
				}
				Rt.drop(rt.set((t3246 = m_2731), "a", Rt.add(rt.get(t3246, "a"), Rt.box((da_2734 * Math.min(1.0, (Rt.n(dt_2726) * 9.0)))))));
				Rt.drop(rt.set(r_2729, "a", rt.get(m_2731, "a")));
			}
		}
		{
			final Object o2744 = mem_2724;
			for (String i2744 : rt.keysIn(o2744)) {
				if (!rt.still(o2744, i2744)) continue;
				Object id_2745 = i2744;
				if (!(Rt.truthy(rt.at(seen_2727, id_2745)))) {
					Rt.drop(rt.del(mem_2724, id_2745));
				}
			}
		}
		return list_2725;
	}
	static boolean anonymous2746_557(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2749 = p0;
		return (Rt.n(rt.get(rt.get(p_2749, "tr"), "kind")) > 0.72);
	}
	static boolean anonymous2750_557(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2753 = p0;
		return (Rt.n(rt.get(rt.get(p_2753, "tr"), "kind")) < 0.26);
	}
	static boolean anonymous2754_557(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2757 = p0;
		return (Rt.n(rt.get(rt.get(p_2757, "tr"), "curious")) > 0.76);
	}
	static boolean anonymous2758_557(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2761 = p0;
		return (Rt.n(rt.get(rt.get(p_2761, "tr"), "curious")) < 0.22);
	}
	static boolean anonymous2762_557(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2765 = p0;
		return (Rt.n(rt.get(rt.get(p_2765, "tr"), "devout")) > 0.8);
	}
	static boolean anonymous2766_557(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2769 = p0;
		return (Rt.n(rt.get(rt.get(p_2769, "tr"), "bold")) > 0.8);
	}
	static boolean anonymous2770_557(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_2773 = p0;
		return (Rt.n(rt.get(rt.get(p_2773, "tr"), "bold")) < 0.18);
	}
	static Object turnIn2774_588(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_2777 = p0;
		a_2777 = Rt.box((Rt.n(a_2777) % e.TAU_41));
		return (Rt.gt(a_2777, Rt.box(Math.PI)) ? Rt.box((Rt.n(a_2777) - e.TAU_41)) : ((Rt.n(a_2777) < (-Rt.n(Rt.box(Math.PI)))) ? Rt.add(a_2777, Rt.box(e.TAU_41)) : a_2777));
	}
	static Object hm2778_609(S3 e, double p0) {
		final Rt rt = e.rt;
		double t_2781 = p0;
		double h_2782 = Math.floor((((t_2781 % 24.0) + (double) (24)) % 24.0));
		double m_2783 = Math.floor(((t_2781 - Math.floor(t_2781)) * 60.0));
		return Rt.cat(((h_2782 < 10.0) ? "0" : ""), Rt.str(h_2782), ":", ((m_2783 < 10.0) ? "0" : ""), Rt.str(m_2783));
	}
	static Object count2784_633(S3 e) {
		final Rt rt = e.rt;
		S2786 s2786 = new S2786(e);
		s2786.u_2787 = Rt.ob();
		s2786.walk_2788 = new Fn(s2786, "walk", 1, (f, n, a, b, c, r) -> walk2789_633((S2786) f, a));
		Rt.drop(rt.m_forEach(Rt.arr(e.TALK_127, e.NEWS_129, e.PAIRS_131, e.CROWD_135, e.CROWDEV_136, e.SOLO_137, e.PLEA_138, rt.m_map(e.FLAV_169, new Fn(s2786, "anonymous", 1, (f, n, a, b, c, r) -> anonymous2800_633((S2786) f, a)))), s2786.walk_2788));
		return rt.len(rt.keys(s2786.u_2787));
	}
	static Object walk2789_633(S2786 e, Object p0) {
		final Rt rt = e.rt;
		S2791 s2791 = new S2791(e);
		s2791.v_2792 = p0;
		if (Rt.is(Rt.typeof(s2791.v_2792), "string")) {
			{
				if (Rt.truthy(rt.callM(rt.pattern(R16, "[ .!?]", ""), "test", s2791.v_2792))) {
					for (It i2794 = rt.iter(rt.m_split(s2791.v_2792, "|")); i2794.next(); ) {
						Object q_2795 = i2794.v;
						Rt.drop(rt.nput(e.u_2787, q_2795, (double) (1)));
					}
				}
			}
		} else {
			if (Rt.isArray(s2791.v_2792)) {
				Rt.drop(rt.m_forEach(s2791.v_2792, e.walk_2788));
			} else {
				if ((Rt.truthy(s2791.v_2792) && Rt.is(Rt.typeof(s2791.v_2792), "object"))) {
					Rt.drop(rt.m_forEach(rt.keys(s2791.v_2792), new Fn(s2791, "anonymous", 1, (f, n, a, b, c, r) -> anonymous2796_633((S2791) f, a))));
				}
			}
		}
		return Rt.U;
	}
	static Object anonymous2796_633(S2791 e, Object p0) {
		final Rt rt = e.rt;
		final S2786 u2786 = e.up;
		Object k_2799 = p0;
		return walk2789_633(u2786, rt.at(e.v_2792, k_2799));
	}
	static Object anonymous2800_633(S2786 e, Object p0) {
		final Rt rt = e.rt;
		Object f_2803 = p0;
		return rt.at(f_2803, 1);
	}
	static Object attach2804_636(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t3247 = Rt.U;
		Object sim_2807 = p0;
		Object city_2808 = p1;
		e.Sim_42 = sim_2807;
		e.City_43 = (Rt.truthy((t3247 = city_2808)) ? t3247 : (Object) null);
		if ((!Rt.is(rt.typeofGlob("module"), "undefined") && Rt.is(rt.typeofGlob("require"), "function"))) {
			for (It i2809 = rt.iter(Rt.arr("House", "Works", "Walls")); i2809.next(); ) {
				Object n_2810 = i2809.v;
				{
					try {
						{
							Rt.drop(rt.put(e.Life_178, n_2810, rt.call(rt.glob("require"), Rt.cat("./", rt.m_toLowerCase(n_2810), ".js"))));
						}
					} catch (RuntimeException | StackOverflowError x2813) {
						Object e_2814 = Rt.U;
						Rt.drop((e_2814 = rt.caught(x2813)));
						{
							Rt.drop(rt.put(e.Life_178, n_2810, (Object) null));
						}
					}
				}
			}
		}
		Rt.drop(begin663_149(e));
		return e.Life_178;
	}
	static Object reset2816_637(S3 e) {
		final Rt rt = e.rt;
		Rt.drop(begin663_149(e));
		return e.Life_178;
	}
	static boolean ready2819_637(S3 e) {
		final Rt rt = e.rt;
		return !(e.waiting_175);
	}
	static boolean walkable2822_638(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_2825 = p0;
		Object bz_2826 = p1;
		return (Rt.n(costAt1215_89(e, Rt.box(Math.floor(Rt.n(bx_2825))), Rt.box(Math.floor(Rt.n(bz_2826))))) > 0.0);
	}
	static Object ground2827_638(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_2830 = p0;
		Object bz_2831 = p1;
		return highAt1221_90(e, Rt.box(Math.floor(Rt.n(bx_2830))), Rt.box(Math.floor(Rt.n(bz_2831))));
	}
	static Object route2832_639(S3 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		S2834 s2834 = new S2834(e);
		Object ax_2835 = p0;
		Object az_2836 = p1;
		Object bx_2837 = p2;
		Object bz_2838 = p3;
		Rt.drop(fresh666_150(e));
		int x0_2839 = (Rt.i32((Math.floor(Math.min(Rt.n(ax_2835), Rt.n(bx_2837))) - 16.0)) >> 4);
		int x1_2840 = (Rt.i32((Math.floor(Math.max(Rt.n(ax_2835), Rt.n(bx_2837))) + (double) (16))) >> 4);
		int z0_2841 = (Rt.i32((Math.floor(Math.min(Rt.n(az_2836), Rt.n(bz_2838))) - 16.0)) >> 4);
		int z1_2842 = (Rt.i32((Math.floor(Math.max(Rt.n(az_2836), Rt.n(bz_2838))) + (double) (16))) >> 4);
		{
			double z_2845 = Math.max(0.0, (double) (z0_2841));
			for (; (z_2845 <= Math.min(((double) (e.H_38) - 1.0), (double) (z1_2842))); Rt.drop((z_2845++))) {
				{
					double x_2847 = Math.max(0.0, (double) (x0_2839));
					for (; (x_2847 <= Math.min(((double) (e.W_37) - 1.0), (double) (x1_2840))); Rt.drop((x_2847++))) {
						if (!(Rt.truthy(rt.at(e.tiles_68, (x_2847 + (z_2845 * (double) (e.W_37))))))) {
							Rt.drop(take777_164(e, Rt.box((x_2847 + (z_2845 * (double) (e.W_37))))));
						}
					}
				}
			}
		}
		s2834.r_2843 = route551_127(e, Rt.box(Math.floor(Rt.n(ax_2835))), Rt.box(Math.floor(Rt.n(az_2836))), Rt.box(Math.floor(Rt.n(bx_2837))), Rt.box(Math.floor(Rt.n(bz_2838))));
		return (Rt.truthy(s2834.r_2843) ? rt.m_map(rt.from(rt.get(s2834.r_2843, "X")), new Fn(s2834, "anonymous", 2, (f, n, a, b, c, r) -> anonymous2848_639((S2834) f, a, b))) : (Object) null);
	}
	static Object anonymous2848_639(S2834 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object x_2851 = p0;
		Object k_2852 = p1;
		return Rt.arr(x_2851, highAt1221_90(u3, Rt.box(Math.floor(Rt.n(x_2851))), Rt.box(Math.floor(rt.nat(rt.get(e.r_2843, "Z"), k_2852)))), rt.at(rt.get(e.r_2843, "Z"), k_2852));
	}
	static Object tiles2853_640(S3 e) {
		final Rt rt = e.rt;
		return e.tiles_68;
	}
	static Object towns2856_640(S3 e) {
		final Rt rt = e.rt;
		return e.towns_82;
	}
	static Object routes2859_640(S3 e) {
		final Rt rt = e.rt;
		return e.routes_70;
	}
}
