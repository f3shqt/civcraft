// Made by mod/core/tools/aot.js from src/rules/places.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_rules_places {
	public static final String FROM = "src/rules/places.js", HASH = "dc1531b275a3848a";
	static final Shape H968 = Rt.shape("load", "month", "year", "built", "born", "died", "townStart", "townEnd", "f", "info");
	static final Shape H969 = Rt.shape("opinion", "discover", "crop", "wood", "stone", "loyalty", "free", "site");
	static final Shape H970 = Rt.shape("person", "town", "clan", "world", "house");
	static final Shape H972 = Rt.shape("moods", "golems", "ng", "trees", "nt", "ruins", "strata", "books", "oaks", "q");
	static final int R0 = Rt.slot();
	static final Shape H981 = Rt.shape("p", "m0", "need", "got", "e");
	static final Shape H982 = Rt.shape("ty", "P");
	static final Shape H986 = Rt.shape("ty", "P", "by");
	static final Shape H987 = Rt.shape("ty", "P", "by", "w");
	static final Shape H990 = Rt.shape("food", "mat", "tools", "holy", "trade", "mean");
	static final Shape H994 = Rt.shape("rich");
	static final Shape H1004 = Rt.shape("ty", "by", "w");
	static final Shape H1009 = Rt.shape("id", "n", "t", "y0", "by", "was", "alone");
	static final Shape H1015 = Rt.shape("x", "z", "T", "P", "ty", "by", "w");
	static final Shape H1022 = Rt.shape("ty", "C", "w");
	static final Shape H1029 = Rt.shape("id", "n", "y0", "y1");
	static final Shape H1032 = Rt.shape("id", "n", "x", "y", "y0", "y1", "who");
	static final Shape H1036 = Rt.shape("ty", "by");
	static final Shape H1037 = Rt.shape("ty", "P", "T", "by", "w");
	static final Shape H1038 = Rt.shape("ty", "P", "T", "by");
	static final Shape H1043 = Rt.shape("x", "z", "T", "ty", "by", "w");
	static final Shape H1044 = Rt.shape("ty", "T", "by", "w");
	static final Shape H1050 = Rt.shape("y", "k", "f");
	static final Shape H1061 = Rt.shape("n", "c", "end");
	static final Shape H1064 = Rt.shape("s", "t", "a", "b", "n", "y", "c", "z", "br");
	static final Shape H1067 = Rt.shape("x", "z", "T", "P", "ty", "by");
	static final Shape H1078 = Rt.shape("x", "z", "T");
	static final Shape H1083 = Rt.shape("id", "y", "who");
	static final Shape H1088 = Rt.shape("t", "o", "g", "w");
	static final int R1 = Rt.slot();
	static final Shape H1092 = Rt.shape("id", "n", "x", "y", "k", "f", "y0", "y1");
	static final Shape H1093 = Rt.shape("x", "z", "T", "ty", "by");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S7 extends Frame { final S2 up; Object k_8 = Rt.U; Object rnd_9 = Rt.U; Object has_10 = Rt.U; Object pick_11 = Rt.U; Object ri_12 = Rt.U; Object log_13 = Rt.U; Object at_14 = Rt.U; Object because_15 = Rt.U; Object life_16 = Rt.U; Object cool_17 = Rt.U; Object say_18 = Rt.U; Object year_19 = Rt.U; Object age_20 = Rt.U; Object yrs_21 = Rt.U; Object dist_22 = Rt.U; Object seedAt_23 = Rt.U; Object work_24 = Rt.U; Object W_25 = Rt.U; Object H_26 = Rt.U; Object TOOLS_27 = Rt.U; Object clamp_28 = Rt.U; Object LV_29 = Rt.U; Object TREES_30 = Rt.U; int OAKS_31; int BOUGHS_32; int SLEEP_33; Object ODDS_46 = Rt.U; Object THINGS_47 = Rt.U; Object ADJ_48 = Rt.U; S7(S2 up) { super(up.rt); this.up = up; } }
	static final class S93 extends Frame { final S7 up; Object i_94 = Rt.U; S93(S7 up) { super(up.rt); this.up = up; } }
	static final class S146 extends Frame { final S7 up; Object t_147 = Rt.U; S146(S7 up) { super(up.rt); this.up = up; } }
	static final class S215 extends Frame { final S7 up; Object t_216 = Rt.U; S215(S7 up) { super(up.rt); this.up = up; } }
	static final class S261 extends Frame { final S7 up; Object m_262 = Rt.U; S261(S7 up) { super(up.rt); this.up = up; } }
	static final class S291 extends Frame { final S7 up; Object by_292 = Rt.U; Object idx_294 = Rt.U; Object hs_295 = Rt.U; Object holy_296 = Rt.U; Object trade_297 = Rt.U; int any_298; S291(S7 up) { super(up.rt); this.up = up; } }
	static final class S307 extends Frame { final S291 up; Object t_308 = Rt.U; S307(S291 up) { super(up.rt); this.up = up; } }
	static final class S309 extends Frame { final S307 up; Object B_312 = Rt.U; double avg_317; double d_318; S309(S307 up) { super(up.rt); this.up = up; } }
	static final class S347 extends Frame { final S7 up; Object t_348 = Rt.U; S347(S7 up) { super(up.rt); this.up = up; } }
	static final class S378 extends Frame { final S7 up; Object S_379 = Rt.U; S378(S7 up) { super(up.rt); this.up = up; } }
	static final class S420 extends Frame { final S7 up; Object l_421 = Rt.U; S420(S7 up) { super(up.rt); this.up = up; } }
	static final class S439 extends Frame { final S7 up; Object t_440 = Rt.U; S439(S7 up) { super(up.rt); this.up = up; } }
	static final class S459 extends Frame { final S7 up; Object ids_462 = Rt.U; Object l_464 = Rt.U; S459(S7 up) { super(up.rt); this.up = up; } }
	static final class S498 extends Frame { final S7 up; Object a_499 = Rt.U; S498(S7 up) { super(up.rt); this.up = up; } }
	static final class S511 extends Frame { final S7 up; Object S_515 = Rt.U; S511(S7 up) { super(up.rt); this.up = up; } }
	static final class S530 extends Frame { final S511 up; Object f_531 = Rt.U; S530(S511 up) { super(up.rt); this.up = up; } }
	static final class S543 extends Frame { final S7 up; Object by_544 = Rt.U; Object S_545 = Rt.U; S543(S7 up) { super(up.rt); this.up = up; } }
	static final class S548 extends Frame { final S543 up; Object t_549 = Rt.U; S548(S543 up) { super(up.rt); this.up = up; } }
	static final class S562 extends Frame { final S543 up; Object b_563 = Rt.U; S562(S543 up) { super(up.rt); this.up = up; } }
	static final class S624 extends Frame { final S7 up; Object q_628 = Rt.U; int s_635; S624(S7 up) { super(up.rt); this.up = up; } }
	static final class S639 extends Frame { final S624 up; Object p_640 = Rt.U; S639(S624 up) { super(up.rt); this.up = up; } }
	static final class S660 extends Frame { final S7 up; Object n_663 = Rt.U; S660(S7 up) { super(up.rt); this.up = up; } }
	static final class S710 extends Frame { final S7 up; Object t_711 = Rt.U; S710(S7 up) { super(up.rt); this.up = up; } }
	static final class S745 extends Frame { final S7 up; Object y_747 = Rt.U; S745(S7 up) { super(up.rt); this.up = up; } }
	static final class S763 extends Frame { final S7 up; Object t_764 = Rt.U; Object S_765 = Rt.U; S763(S7 up) { super(up.rt); this.up = up; } }
	static final class S787 extends Frame { final S763 up; Object base_788 = Rt.U; S787(S763 up) { super(up.rt); this.up = up; } }
	static final class S796 extends Frame { final S787 up; Object n_797 = Rt.U; S796(S787 up) { super(up.rt); this.up = up; } }
	static final class S856 extends Frame { final S7 up; Object x_858 = Rt.U; Object y_859 = Rt.U; S856(S7 up) { super(up.rt); this.up = up; } }
	static final class S871 extends Frame { final S7 up; Object p_872 = Rt.U; Object m_876 = Rt.U; S871(S7 up) { super(up.rt); this.up = up; } }
	static final class S897 extends Frame { final S871 up; Object o_898 = Rt.U; S897(S871 up) { super(up.rt); this.up = up; } }
	static final class S910 extends Frame { final S7 up; Object t_911 = Rt.U; Object need_917 = Rt.U; S910(S7 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			Object Sim_4 = (!Rt.is(rt.typeofGlob("module"), "undefined") ? rt.call(rt.glob("require"), "./sim.js") : rt.get(rt.glob("window"), "Sim"));
			Rt.drop(rt.callM(Sim_4, "use", "places", new Fn(s2, "anonymous", 1, (f, n, a, b, c, r) -> anonymous5_14((S2) f, a))));
		}
		return Rt.U;
	}
	static Object anonymous5_14(S2 e, Object p0) {
		final Rt rt = e.rt;
		Object t967 = Rt.U;
		S7 s7 = new S7(e);
		s7.k_8 = p0;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t967 = s7.k_8), (s7.rnd_9 = rt.get(t967, "rnd"))), (s7.has_10 = rt.get(t967, "has"))), (s7.pick_11 = rt.get(t967, "pick"))), (s7.ri_12 = rt.get(t967, "ri"))), (s7.log_13 = rt.get(t967, "log"))), (s7.at_14 = rt.get(t967, "at"))), (s7.because_15 = rt.get(t967, "because"))), (s7.life_16 = rt.get(t967, "life"))), (s7.cool_17 = rt.get(t967, "cool"))), (s7.say_18 = rt.get(t967, "say"))), (s7.year_19 = rt.get(t967, "year"))), (s7.age_20 = rt.get(t967, "age"))), (s7.yrs_21 = rt.get(t967, "yrs"))), (s7.dist_22 = rt.get(t967, "dist"))), (s7.seedAt_23 = rt.get(t967, "seedAt"))), (s7.work_24 = rt.get(t967, "work"))), (s7.W_25 = rt.get(t967, "W"))), (s7.H_26 = rt.get(t967, "H"))), (s7.TOOLS_27 = rt.get(t967, "TOOLS"))), (s7.clamp_28 = rt.get(t967, "clamp"))), t967));
		s7.LV_29 = Rt.arr("hut", "cottage", "house", "manor");
		s7.TREES_30 = Rt.arr("", "oak", "birch", "spruce", "cherry", "acacia", "dark oak");
		s7.OAKS_31 = 24;
		s7.BOUGHS_32 = 4;
		s7.SLEEP_33 = 40;
		Object routes_45 = new Fn(s7, "routes", 1, (f, n, a, b, c, r) -> Rt.box(routes144_30((S7) f, a)));
		s7.ODDS_46 = Rt.arr(Rt.arr("iron that has been rained on", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous152_32((S7) f, a))), new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> anonymous156_32((S7) f, a))), Rt.arr("a very flat stone", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous160_32((S7) f, a))), new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> anonymous164_32((S7) f, a))), Rt.arr("wood from a tree that fell by itself", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous168_32((S7) f, a))), new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> anonymous172_32((S7) f, a))), Rt.arr("a diamond of any size", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous176_33((S7) f, a))), new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> anonymous180_33((S7) f, a))), Rt.arr("blue wool", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous184_33((S7) f, a)))), Rt.arr("three left boots", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous188_33((S7) f, a)))), Rt.arr("a quiet chicken", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous192_33((S7) f, a)))), Rt.arr("sand from somebody else's beach", routes_45), Rt.arr("a wolf's tooth given freely", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous196_34((S7) f, a)))), Rt.arr("glass with a bubble in it", new Fn(s7, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous200_34((S7) f)))), Rt.arr("a page nobody has read", new Fn(s7, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous203_34((S7) f)))), Rt.arr("a bell that is out of tune", new Fn(s7, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous206_34((S7) f)))), Rt.arr("candle ends from the shrine", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous209_34((S7) f, a)))), Rt.arr("salt from a stranger", routes_45), Rt.arr("soup from a giant mushroom", new Fn(s7, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous213_35((S7) f, a)))), Rt.arr("clay from the bottom of the well", new Fn(s7, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous221_35((S7) f)))), Rt.arr("the longest feather in town", new Fn(s7, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous224_35((S7) f)))), Rt.arr("string (but not that string)", new Fn(s7, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous227_35((S7) f)))));
		s7.THINGS_47 = Rt.arr("chair", "spoon", "door", "kettle", "drum", "lantern", "bell", "weathercock", "ladder", "chest", "mask", "music box");
		s7.ADJ_48 = Rt.arr("singing", "uncomfortable", "perfect", "endless", "unnecessary", "glowing", "three-legged", "quiet", "impossible", "warm", "honest", "backward");
		return Rt.ob(H968, new Fn(s7, "load", 0, (f, n, a, b, c, r) -> load700_164((S7) f)), new Fn(s7, "month", 0, (f, n, a, b, c, r) -> month721_166((S7) f)), new Fn(s7, "year", 0, (f, n, a, b, c, r) -> year724_167((S7) f)), new Fn(s7, "built", 1, (f, n, a, b, c, r) -> built734_172((S7) f, a)), new Fn(s7, "born", 3, (f, n, a, b, c, r) -> born739_173((S7) f, a, b, c)), new Fn(s7, "died", 2, (f, n, a, b, c, r) -> died755_174((S7) f, a, b)), new Fn(s7, "townStart", 1, (f, n, a, b, c, r) -> townStart761_175((S7) f, a)), new Fn(s7, "townEnd", 1, (f, n, a, b, c, r) -> townEnd804_180((S7) f, a)), Rt.ob(H969, new Fn(s7, "opinion", 2, (f, n, a, b, c, r) -> opinion816_185((S7) f, a, b)), new Fn(s7, "discover", 2, (f, n, a, b, c, r) -> discover823_186((S7) f, a, b)), new Fn(s7, "crop", 2, (f, n, a, b, c, r) -> crop829_187((S7) f, a, b)), new Fn(s7, "wood", 2, (f, n, a, b, c, r) -> wood834_187((S7) f, a, b)), new Fn(s7, "stone", 2, (f, n, a, b, c, r) -> stone839_187((S7) f, a, b)), new Fn(s7, "loyalty", 2, (f, n, a, b, c, r) -> loyalty844_188((S7) f, a, b)), new Fn(s7, "free", 2, (f, n, a, b, c, r) -> free849_189((S7) f, a, b)), new Fn(s7, "site", 2, (f, n, a, b, c, r) -> site854_190((S7) f, a, b))), Rt.ob(H970, new Fn(s7, "person", 1, (f, n, a, b, c, r) -> person869_193((S7) f, a)), new Fn(s7, "town", 1, (f, n, a, b, c, r) -> town908_195((S7) f, a)), new Fn(s7, "clan", 1, (f, n, a, b, c, r) -> clan949_198((S7) f, a)), new Fn(s7, "world", 0, (f, n, a, b, c, r) -> world953_199((S7) f)), new Fn(s7, "house", 1, (f, n, a, b, c, r) -> house963_200((S7) f, a))));
	}
	static Object P69_17(S7 e) {
		final Rt rt = e.rt;
		Object t971 = Rt.U;
		Object S_72 = rt.callM(e.k_8, "S");
		return (Rt.truthy((t971 = rt.get(S_72, "places"))) ? t971 : rt.set(S_72, "places", Rt.ob(H972, Rt.arr(), Rt.arr(), Rt.box(0), Rt.ob(), Rt.box(0), Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr())));
	}
	static Object an73_18(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object s_76 = p0;
		return Rt.cat((Rt.truthy(rt.callM(rt.pattern(R0, "^[aeiou]", "i"), "test", s_76)) ? "an " : "a "), s_76);
	}
	static Object list77_18(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object a_80 = p0;
		return ((rt.nlen(a_80) < 2.0) ? rt.m_join(a_80, "") : Rt.cat(rt.m_join(rt.m_slice(a_80, Rt.box(0), Rt.box((-1))), ", "), " and ", rt.at(a_80, (rt.nlen(a_80) - 1.0))));
	}
	static Object alive81_19(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object id_84 = p0;
		return rt.m_get(rt.callM(e.k_8, "idx"), id_84);
	}
	static Object name85_19(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object id_88 = p0;
		Object p_89 = alive81_19(e, id_88);
		Object d_90 = rt.at(rt.get(rt.callM(e.k_8, "S"), "dead"), id_88);
		return (Rt.truthy(p_89) ? rt.get(p_89, "n") : (Rt.truthy(d_90) ? rt.get(d_90, "n") : ""));
	}
	static boolean marked91_20(S7 e, Object p0) {
		final Rt rt = e.rt;
		S93 s93 = new S93(e);
		s93.i_94 = p0;
		Object q_95 = P69_17(e);
		return (rt.m_some(rt.get(q_95, "golems"), new Fn(s93, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous96_20((S93) f, a)))) || rt.m_some(rt.get(q_95, "oaks"), new Fn(s93, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous100_20((S93) f, a)))));
	}
	static boolean anonymous96_20(S93 e, Object p0) {
		final Rt rt = e.rt;
		Object g_99 = p0;
		return Rt.same(rt.get(g_99, "i"), e.i_94);
	}
	static boolean anonymous100_20(S93 e, Object p0) {
		final Rt rt = e.rt;
		Object o_103 = p0;
		return Rt.same(rt.get(o_103, "i"), e.i_94);
	}
	static Object open104_21(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t973 = Rt.U; Object t974 = Rt.U; Object t975 = Rt.U;
		Object i_107 = p0;
		Object S_108 = rt.callM(e.k_8, "S");
		return (Rt.truthy((t975 = (Rt.truthy((t974 = (Rt.truthy((t973 = rt.callM(e.k_8, "buildable", i_107))) ? Rt.box(!(Rt.truthy(rt.at(rt.get(S_108, "bl"), i_107)))) : t973))) ? Rt.box(!(Rt.truthy(rt.at(rt.get(S_108, "rd"), i_107)))) : t974))) ? Rt.box(!(marked91_20(e, i_107))) : t975);
	}
	static double corner109_22(S7 e, Object p0, int p1) {
		final Rt rt = e.rt;
		Object t_112 = p0;
		int R_113 = p1;
		Object own_114 = rt.callM(e.k_8, "own");
		{
			int n_116 = 0;
			for (; ((double) (n_116) < 80.0); Rt.drop((n_116++))) {
				{
					double x_118 = (Rt.n(Rt.add(rt.get(t_112, "x"), rt.call(e.ri_12, Rt.box((((double) (R_113) * 2.0) + (double) (1)))))) - (double) (R_113));
					double y_119 = (Rt.n(Rt.add(rt.get(t_112, "y"), rt.call(e.ri_12, Rt.box((((double) (R_113) * 2.0) + (double) (1)))))) - (double) (R_113));
					if (((((x_118 < 1.0) || (y_119 < 1.0)) || (x_118 >= (Rt.n(e.W_25) - 1.0))) || (y_119 >= (Rt.n(e.H_26) - 1.0)))) {
						continue;
					}
					double i_120 = (x_118 + (y_119 * Rt.n(e.W_25)));
					if ((Rt.truthy(open104_21(e, Rt.box(i_120))) && (Rt.same(rt.at(own_114, i_120), rt.get(t_112, "id")) || Rt.truthy(rt.get(t_112, "end"))))) {
						return i_120;
					}
				}
			}
		}
		return (double) ((-1));
	}
	static Object put121_24(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object o_124 = p0;
		Object i_125 = p1;
		Rt.drop(rt.set(o_124, "i", i_125));
		Rt.drop(rt.set(o_124, "x", Rt.box((Rt.n(i_125) % Rt.n(e.W_25)))));
		Rt.drop(rt.set(o_124, "y", Rt.box((Rt.i32((Rt.n(i_125) / Rt.n(e.W_25))) | 0))));
		return o_124;
	}
	static Object shift126_25(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object o_129 = p0;
		if (!(Rt.truthy(rt.at(rt.get(rt.callM(e.k_8, "S"), "bl"), rt.get(o_129, "i"))))) {
			return Rt.U;
		}
		{
			int r_131 = 1;
			for (; ((double) (r_131) < 7.0); Rt.drop((r_131++))) {
				{
					double b_133 = (-(double) (r_131));
					for (; (b_133 <= (double) (r_131)); Rt.drop((b_133++))) {
						{
							double a_135 = (-(double) (r_131));
							for (; (a_135 <= (double) (r_131)); Rt.drop((a_135++))) {
								{
									Object x_137 = Rt.add(rt.get(o_129, "x"), Rt.box(a_135));
									Object y_138 = Rt.add(rt.get(o_129, "y"), Rt.box(b_133));
									if (((((((Math.max(Math.abs(a_135), Math.abs(b_133)) == r_131) && (Rt.n(x_137) > 0.0)) && (Rt.n(y_138) > 0.0)) && Rt.lt(x_137, e.W_25)) && Rt.lt(y_138, e.H_26)) && Rt.truthy(open104_21(e, Rt.add(x_137, Rt.box((Rt.n(y_138) * Rt.n(e.W_25)))))))) {
										{
											Rt.drop(put121_24(e, o_129, Rt.add(x_137, Rt.box((Rt.n(y_138) * Rt.n(e.W_25))))));
											return Rt.U;
										}
									}
								}
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static boolean has1140_30(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object x_143 = p0;
		return !(!(Rt.truthy(rt.at(rt.get(rt.callM(e.k_8, "S"), "mile"), x_143))));
	}
	static boolean routes144_30(S7 e, Object p0) {
		final Rt rt = e.rt;
		S146 s146 = new S146(e);
		s146.t_147 = p0;
		return rt.m_some(rt.keys(rt.get(rt.callM(e.k_8, "S"), "rt")), new Fn(s146, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous148_30((S146) f, a))));
	}
	static boolean anonymous148_30(S146 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object r_151 = p0;
		return (!(Rt.truthy(rt.get(rt.at(rt.get(rt.callM(u7.k_8, "S"), "rt"), r_151), "ban"))) && rt.m_includes(rt.m_split(r_151, "|"), Rt.cat("", rt.get(e.t_147, "id"))));
	}
	static boolean anonymous152_32(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_155 = p0;
		return (Rt.n(rt.get(t_155, "iron")) > 1.0);
	}
	static Object anonymous156_32(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t976 = Rt.U;
		Object t_159 = p0;
		Rt.drop(rt.set((t976 = t_159), "iron", Rt.box((Rt.n(rt.get(t976, "iron")) - (double) (1)))));
		return Rt.U;
	}
	static boolean anonymous160_32(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_163 = p0;
		return (Rt.n(rt.get(t_163, "stone")) > 2.0);
	}
	static Object anonymous164_32(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t977 = Rt.U;
		Object t_167 = p0;
		Rt.drop(rt.set((t977 = t_167), "stone", Rt.box((Rt.n(rt.get(t977, "stone")) - (double) (1)))));
		return Rt.U;
	}
	static boolean anonymous168_32(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_171 = p0;
		return (Rt.n(rt.get(t_171, "wood")) > 4.0);
	}
	static Object anonymous172_32(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t978 = Rt.U;
		Object t_175 = p0;
		Rt.drop(rt.set((t978 = t_175), "wood", Rt.box((Rt.n(rt.get(t978, "wood")) - (double) (2)))));
		return Rt.U;
	}
	static boolean anonymous176_33(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_179 = p0;
		return (Rt.n(rt.get(t_179, "diamond")) > 0.8);
	}
	static Object anonymous180_33(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t979 = Rt.U;
		Object t_183 = p0;
		Rt.drop(rt.set((t979 = t_183), "diamond", Rt.box((Rt.n(rt.get(t979, "diamond")) - 0.4))));
		return Rt.U;
	}
	static boolean anonymous184_33(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_187 = p0;
		return (Rt.n(rt.get(t_187, "tool")) > 0.0);
	}
	static boolean anonymous188_33(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_191 = p0;
		return (Rt.n(rt.get(t_191, "pop")) > 30.0);
	}
	static boolean anonymous192_33(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_195 = p0;
		return (Rt.n(rt.get(t_195, "food")) > (Rt.n(rt.get(t_195, "pop")) * 0.8));
	}
	static boolean anonymous196_34(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_199 = p0;
		return !(!(Rt.truthy(rt.get(t_199, "pet"))));
	}
	static boolean anonymous200_34(S7 e) {
		final Rt rt = e.rt;
		return has1140_30(e, "glass");
	}
	static boolean anonymous203_34(S7 e) {
		final Rt rt = e.rt;
		return has1140_30(e, "write");
	}
	static boolean anonymous206_34(S7 e) {
		final Rt rt = e.rt;
		return has1140_30(e, "bell");
	}
	static boolean anonymous209_34(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_212 = p0;
		return !(!(Rt.truthy(rt.get(t_212, "f"))));
	}
	static boolean anonymous213_35(S7 e, Object p0) {
		final Rt rt = e.rt;
		S215 s215 = new S215(e);
		s215.t_216 = p0;
		return rt.m_some(rt.get(rt.callM(e.k_8, "S"), "poi"), new Fn(s215, "anonymous", 1, (f, n, a, b, c, r) -> anonymous217_35((S215) f, a)));
	}
	static Object anonymous217_35(S215 e, Object p0) {
		final Rt rt = e.rt;
		boolean t980 = false;
		Object o_220 = p0;
		return ((t980 = Rt.is(rt.get(o_220, "k"), "mushroom")) ? rt.at(rt.get(o_220, "by"), rt.get(e.t_216, "clan")) : Rt.box(t980));
	}
	static boolean anonymous221_35(S7 e) {
		final Rt rt = e.rt;
		return true;
	}
	static boolean anonymous224_35(S7 e) {
		final Rt rt = e.rt;
		return true;
	}
	static boolean anonymous227_35(S7 e) {
		final Rt rt = e.rt;
		return true;
	}
	static Object moodStart230_37(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t_233 = p0;
		Object L_234 = p1;
		Object C_235 = rt.m_filter(L_234, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous240_38((S7) f, a))));
		if (!(Rt.truthy(rt.len(C_235)))) {
			return Rt.U;
		}
		double w_236 = 0.0;
		for (It i244 = rt.iter(C_235); i244.next(); ) {
			Object p_245 = i244.v;
			Rt.drop((w_236 = (w_236 + (double) (((Rt.n(rt.get(rt.get(p_245, "tr"), "curious")) > 0.6) ? 2 : 1)))));
		}
		Rt.drop((w_236 = (w_236 * Rt.n(rt.call(e.rnd_9)))));
		Object p_237 = rt.at(C_235, 0);
		for (It i246 = rt.iter(C_235); i246.next(); ) {
			Object q_247 = i246.v;
			{
				Rt.drop((w_236 = (w_236 - (double) (((Rt.n(rt.get(rt.get(q_247, "tr"), "curious")) > 0.6) ? 2 : 1)))));
				if ((w_236 <= 0.0)) {
					{
						p_237 = q_247;
						break;
					}
				}
			}
		}
		Object need_238 = Rt.arr();
		while ((rt.nlen(need_238) < 3.0)) {
			{
				Object i_251 = rt.call(e.ri_12, rt.len(e.ODDS_46));
				if (!(rt.m_includes(need_238, i_251))) {
					Rt.drop(rt.m_push(need_238, i_251));
				}
			}
		}
		Rt.drop(rt.set(p_237, "md", rt.call(e.year_19)));
		Object m_239 = Rt.ob(H981, rt.get(p_237, "id"), rt.get(rt.callM(e.k_8, "S"), "m"), need_238, Rt.arr(), Rt.box(0));
		Rt.drop(rt.m_push(rt.get(P69_17(e), "moods"), m_239));
		Rt.drop(rt.call(e.life_16, p_237, "was taken by a strange mood"));
		if (Rt.truthy(rt.call(e.cool_17, "moodst", Rt.box(4)))) {
			Rt.drop(rt.set(m_239, "e", rt.get(rt.callN(e.log_13, Rt.many(Rt.box(1), "craft", Rt.cat(rt.get(p_237, "n"), " of ", rt.get(t_233, "n"), " ", rt.call(e.say_18, "mood", Rt.arr("has shut the workshop door and will not say why", "has stopped answering to their name", "got up in the night and began measuring things", "has taken over somebody else's shed")), ". They want ", list77_18(e, rt.m_map(need_238, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous252_40((S7) f, a)))), "."), rt.call(e.at_14, t_233, Rt.ob(H982, "mood", Rt.arr(rt.get(p_237, "id")))))), "id")));
		}
		return Rt.U;
	}
	static boolean anonymous240_38(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object p_243 = p0;
		return ((!(Rt.truthy(rt.get(p_243, "md"))) && (Rt.n(rt.call(e.age_20, p_243)) >= 15.0)) && (Rt.n(rt.call(e.age_20, p_243)) < 66.0));
	}
	static Object anonymous252_40(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object i_255 = p0;
		return rt.at(rt.at(e.ODDS_46, i_255), 0);
	}
	static Object moods256_42(S7 e) {
		final Rt rt = e.rt;
		Object t983 = Rt.U; Object t984 = Rt.U; Object t985 = Rt.U;
		Object S_259 = rt.callM(e.k_8, "S");
		Object q_260 = P69_17(e);
		if (!(Rt.truthy(rt.len(rt.get(q_260, "moods"))))) {
			return Rt.U;
		}
		for (It i261 = rt.iter(rt.m_slice(rt.get(q_260, "moods"))); i261.next(); ) {
			S261 s261 = new S261(e);
			Rt.drop((s261.m_262 = i261.v));
			{
				Object p_264 = alive81_19(e, rt.get(s261.m_262, "p"));
				Object t_265 = (Rt.truthy((t983 = p_264)) ? rt.at(rt.get(S_259, "towns"), rt.get(p_264, "town")) : t983);
				if ((((!(Rt.truthy(p_264)) || Rt.truthy(rt.get(p_264, "gone"))) || !(Rt.truthy(t_265))) || Rt.truthy(rt.get(t_265, "end")))) {
					{
						Rt.drop(rt.m_splice(rt.get(q_260, "moods"), Rt.box(rt.m_indexOf(rt.get(q_260, "moods"), s261.m_262)), Rt.box(1)));
						continue;
					}
				}
				Rt.drop(rt.call(e.seedAt_23, rt.get(p_264, "u"), rt.get(S_259, "m"), Rt.box(101)));
				for (It i267 = rt.iter(rt.get(s261.m_262, "need")); i267.next(); ) {
					Object i_268 = i267.v;
					if (((!(rt.m_includes(rt.get(s261.m_262, "got"), i_268)) && Rt.truthy(rt.callE(rt.at(e.ODDS_46, i_268), Rt.box(1), Rt.many(t_265)))) && Rt.truthy(rt.call(e.has_10, Rt.box(0.17))))) {
						{
							if (Rt.truthy(rt.at(rt.at(e.ODDS_46, i_268), 2))) {
								Rt.drop(rt.callE(rt.at(e.ODDS_46, i_268), Rt.box(2), Rt.many(t_265)));
							}
							Rt.drop(rt.m_push(rt.get(s261.m_262, "got"), i_268));
						}
					}
				}
				if (Rt.same(rt.len(rt.get(s261.m_262, "got")), 3)) {
					{
						Rt.drop(rt.m_splice(rt.get(q_260, "moods"), Rt.box(rt.m_indexOf(rt.get(q_260, "moods"), s261.m_262)), Rt.box(1)));
						Object it_271 = rt.callM(e.k_8, "heirloom", p_264, rt.get(p_264, "k"));
						Object mats_272 = rt.m_map(rt.get(s261.m_262, "need"), new Fn(s261, "anonymous", 1, (f, n, a, b, c, r) -> anonymous273_48((S261) f, a)));
						Rt.drop(rt.set(it_271, "name", Rt.cat(rt.at(rt.m_split(rt.get(it_271, "name"), ","), 0), ", the ", rt.call(e.pick_11, e.ADJ_48), " ", rt.call(e.pick_11, e.THINGS_47))));
						Rt.drop(rt.set(it_271, "mp", Rt.box(1)));
						Rt.drop(rt.set(it_271, "of", list77_18(e, mats_272)));
						Rt.drop(rt.put(rt.at(rt.get(p_264, "bio"), (rt.nlen(rt.get(p_264, "bio")) - 1.0)), 1, Rt.cat("made a masterpiece, ", rt.get(it_271, "name"))));
						Rt.drop(rt.set(p_264, "sk", Rt.box(1)));
						Rt.drop(rt.set(p_264, "k", Rt.box(Math.max(Rt.n(rt.get(p_264, "k")), Rt.n(rt.get(t_265, "tool"))))));
						Rt.drop(rt.set(p_264, "note", (Rt.truthy((t984 = rt.get(p_264, "note"))) ? t984 : Rt.cat("who made ", rt.get(it_271, "name")))));
						Rt.drop(rt.set(p_264, "w", Rt.add((Rt.truthy((t985 = rt.get(p_264, "w"))) ? t985 : Rt.box(0)), Rt.box(4))));
						Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "master", Rt.box(22))) ? 2 : 1)), "craft", Rt.cat(rt.get(p_264, "n"), " of ", rt.get(t_265, "n"), " came out of the workshop with ", rt.get(it_271, "name"), ". ", rt.call(e.say_18, "master", Rt.arr(Rt.cat("It is made of ", rt.get(it_271, "of"), ", and it is the best thing anyone there has seen."), Rt.cat("It took ", rt.get(it_271, "of"), ". Nobody can say how it works, only that it does."), "People have been queueing to look at it, and some of them have cried.", "They slept for two days and have no memory of making it."))), rt.call(e.at_14, t_265, Rt.ob(H986, "masterpiece", Rt.arr(rt.get(p_264, "id")), Rt.arr(rt.get(s261.m_262, "e")))))));
					}
				} else {
					if (((Rt.n(rt.get(S_259, "m")) - Rt.n(rt.get(s261.m_262, "m0"))) >= 12.0)) {
						{
							Rt.drop(rt.m_splice(rt.get(q_260, "moods"), Rt.box(rt.m_indexOf(rt.get(q_260, "moods"), s261.m_262)), Rt.box(1)));
							Object miss_278 = rt.at(rt.at(e.ODDS_46, rt.m_find(rt.get(s261.m_262, "need"), new Fn(s261, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous279_52((S261) f, a))))), 0);
							Rt.drop(rt.set(p_264, "sulk", Rt.add(rt.get(S_259, "m"), Rt.box(60))));
							Rt.drop(rt.call(e.life_16, p_264, Rt.cat("never got ", miss_278, ", and sulked for years")));
							if (Rt.truthy(rt.call(e.cool_17, "moodno", Rt.box(6)))) {
								Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box(1), "craft", Rt.cat("Nobody in ", rt.get(t_265, "n"), " could find ", miss_278, ", so ", rt.get(p_264, "n"), " has thrown the whole thing down the well and is ", rt.call(e.say_18, "sulk", Rt.arr("not speaking to anyone", "sitting with their back to the town", "eating alone, loudly", "going to be like this for some time")), "."), rt.call(e.at_14, t_265, Rt.ob(H987, "moodfail", Rt.arr(rt.get(p_264, "id")), Rt.arr(rt.get(s261.m_262, "e")), Rt.cat(rt.len(rt.get(s261.m_262, "got")), " of the 3 things found in a year"))))));
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object anonymous273_48(S261 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object i_276 = p0;
		return rt.at(rt.at(u7.ODDS_46, i_276), 0);
	}
	static boolean anonymous279_52(S261 e, Object p0) {
		final Rt rt = e.rt;
		Object i_282 = p0;
		return !(rt.m_includes(rt.get(e.m_262, "got"), i_282));
	}
	static Object lacks283_60(S7 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object lv_286 = p0;
		Object x_287 = p1;
		Object o_288 = p2;
		if (!(Rt.truthy(o_288))) {
			return "somebody to live in it";
		}
		if (((Rt.n(lv_286) > 0.0) && !(Rt.truthy(rt.get(x_287, "food"))))) {
			return "enough to eat";
		}
		if (((Rt.n(lv_286) > 1.0) && !(Rt.truthy(rt.get(x_287, "mat"))))) {
			return "wood or stone in the stores";
		}
		if (((Rt.n(lv_286) > 1.0) && !(Rt.truthy(rt.get(x_287, "tools"))))) {
			return "better tools";
		}
		if (((Rt.n(lv_286) > 2.0) && !(Rt.truthy(rt.get(x_287, "holy"))))) {
			return "a shrine nearby";
		}
		if (((Rt.n(lv_286) > 2.0) && !(Rt.truthy(rt.get(x_287, "trade"))))) {
			return "a town to trade with";
		}
		if (((Rt.n(lv_286) > 2.0) && (Rt.n(rt.get(o_288, "rich")) < (Rt.n(rt.get(x_287, "mean")) * 1.8)))) {
			return "a richer owner";
		}
		return "";
	}
	static Object houses289310_67(S309 e) {
		final Rt rt = e.rt;
		final S291 u291 = e.up.up;
		final S307 u307 = e.up;
		final S7 u7 = e.up.up.up;
		Object t989 = Rt.U; Object t991 = Rt.U; Object t992 = Rt.U; Object t993 = Rt.U; Object t995 = Rt.U; Object t997 = Rt.U; Object t998 = Rt.U; Object t999 = Rt.U; Object t1000 = Rt.U; double t1001 = 0; Object t1002 = Rt.U; double t1003 = 0;
		Object L_311 = rt.at(u291.by_292, rt.get(u307.t_308, "id"));
		e.B_312 = rt.at(u291.hs_295, rt.get(u307.t_308, "id"));
		if ((!(Rt.truthy(L_311)) || !(Rt.truthy(e.B_312)))) {
			return Rt.NEXT;
		}
		Object w_313 = Rt.box(0);
		int n_314 = 0;
		for (It i320 = rt.iter(L_311); i320.next(); ) {
			Object p_321 = i320.v;
			if ((Rt.n(rt.call(u7.age_20, p_321)) >= 20.0)) {
				{
					Rt.drop((w_313 = Rt.add(w_313, (Rt.truthy((t989 = rt.get(p_321, "w"))) ? t989 : Rt.box(0)))));
					Rt.drop((n_314++));
				}
			}
		}
		Object x_315 = Rt.ob(H990, Rt.box((!(Rt.truthy(rt.get(u307.t_308, "hungry"))) && (Rt.n(rt.get(u307.t_308, "food")) > (Rt.n(rt.get(u307.t_308, "pop")) * 0.12)))), Rt.box((Rt.n(Rt.add(rt.get(u307.t_308, "wood"), rt.get(u307.t_308, "stone"))) > ((double) (6) + (rt.nlen(e.B_312) * 0.9)))), Rt.box((Rt.n(rt.get(u307.t_308, "tool")) >= 2.0)), rt.at(u291.holy_296, rt.get(u307.t_308, "id")), rt.at(u291.trade_297, rt.get(u307.t_308, "id")), Rt.box((((n_314) != 0) ? (Rt.n(w_313) / (double) (n_314)) : 0.0)));
		Object sum_316 = Rt.box(0);
		for (It i323 = rt.iter(e.B_312); i323.next(); ) {
			Object b_324 = i323.v;
			{
				if (((rt.get(b_324, "lv") == Rt.U) || !Rt.same(rt.get(b_324, "z"), Rt.add(rt.get(b_324, "lv"), Rt.box(1))))) {
					{
						Rt.drop(rt.set(b_324, "lv", rt.call(u7.clamp_28, Rt.box((Rt.nOr(rt.get(b_324, "z"), 1.0) - 1.0)), Rt.box(0), Rt.box(3))));
						Rt.drop(rt.set(b_324, "lc", Rt.box(0)));
					}
				}
				Object p_326 = (Rt.truthy((t991 = rt.get(b_324, "f"))) ? rt.m_get(u291.idx_294, rt.get(b_324, "f")) : t991);
				Object s_327 = (Rt.truthy((t993 = (Rt.truthy((t992 = p_326)) ? rt.get(p_326, "sp") : t992))) ? rt.m_get(u291.idx_294, rt.get(p_326, "sp")) : t993);
				Object o_328 = (Rt.truthy(p_326) ? Rt.ob(H994, Rt.box(Math.max(Rt.nOr(rt.get(p_326, "w"), 0.0), (Rt.truthy(s_327) ? Rt.nOr(rt.get(s_327, "w"), 0.0) : 0.0)))) : (Object) null);
				Object keep_329 = lacks283_60(u7, rt.get(b_324, "lv"), x_315, (Rt.truthy((t995 = o_328)) ? Rt.ob(H994, Rt.box((Rt.n(rt.get(o_328, "rich")) * 1.25))) : t995));
				Object up_330 = (((Rt.n(rt.get(b_324, "lv")) < 3.0) && !(Rt.truthy(keep_329))) ? lacks283_60(u7, Rt.add(rt.get(b_324, "lv"), Rt.box(1)), x_315, o_328) : "");
				Rt.drop(rt.set(b_324, "need", (Rt.truthy((t997 = keep_329)) ? t997 : up_330)));
				if (Rt.truthy(keep_329)) {
					Rt.drop(rt.set(b_324, "lc", Rt.box((Math.min(Rt.nOr(rt.get(b_324, "lc"), 0.0), 0.0) - 1.0))));
				} else {
					Rt.drop(rt.set(b_324, "lc", Rt.box(((Rt.truthy(up_330) || (Rt.n(rt.get(b_324, "lv")) > 2.0)) ? 0.0 : (Math.max(Rt.nOr(rt.get(b_324, "lc"), 0.0), 0.0) + (double) (1))))));
				}
				if ((Rt.n(rt.get(b_324, "lc")) >= 2.0)) {
					{
						if ((((Rt.n(rt.get(b_324, "lv")) < 1.0) || (Rt.n(rt.get(u307.t_308, "wood")) > 9.0)) || (Rt.n(rt.get(u307.t_308, "stone")) > 9.0))) {
							{
								if ((Rt.n(rt.get(b_324, "lv")) > 0.0)) {
									{
										if (Rt.ge(rt.get(u307.t_308, "wood"), rt.get(u307.t_308, "stone"))) {
											Rt.drop(rt.set((t998 = u307.t_308), "wood", Rt.box((Rt.n(rt.get(t998, "wood")) - 1.5))));
										} else {
											Rt.drop(rt.set((t999 = u307.t_308), "stone", Rt.box((Rt.n(rt.get(t999, "stone")) - 1.5))));
										}
									}
								}
								Rt.drop(Rt.last(rt.set(t1000 = b_324, "lv", Rt.box((t1001 = Rt.n(rt.get(t1000, "lv"))) + 1)), t1001));
								Rt.drop(rt.set(b_324, "lc", Rt.box(0)));
								u291.any_298 = 1;
								if ((Rt.same(rt.get(b_324, "lv"), 3) && Rt.truthy(p_326))) {
									Rt.drop(rt.call(u7.life_16, p_326, "has the grandest house on the street"));
								}
							}
						} else {
							Rt.drop(rt.set(b_324, "lc", Rt.box(2)));
						}
					}
				} else {
					if ((Rt.n(rt.get(b_324, "lc")) <= (double) ((-3)))) {
						{
							Rt.drop(rt.set(b_324, "lc", Rt.box(0)));
							if ((Rt.n(rt.get(b_324, "lv")) > 0.0)) {
								{
									Rt.drop(Rt.last(rt.set(t1002 = b_324, "lv", Rt.box((t1003 = Rt.n(rt.get(t1002, "lv"))) - 1)), t1003));
									u291.any_298 = 1;
								}
							}
						}
					}
				}
				Rt.drop(rt.set(b_324, "z", Rt.add(rt.get(b_324, "lv"), Rt.box(1))));
				Rt.drop((sum_316 = Rt.add(sum_316, rt.get(b_324, "lv"))));
			}
		}
		e.avg_317 = (Rt.n(sum_316) / rt.nlen(e.B_312));
		if ((rt.get(u307.t_308, "hl") == Rt.U)) {
			Rt.drop(rt.set(u307.t_308, "hl", Rt.box((Num.round((e.avg_317 * 100.0)) / 100.0))));
		}
		e.d_318 = (e.avg_317 - Rt.n(rt.get(u307.t_308, "hl")));
		return Rt.GO;
	}
	static Object houses289319_76(S309 e) {
		final Rt rt = e.rt;
		final S307 u307 = e.up;
		final S7 u7 = e.up.up.up;
		if ((((Rt.n(rt.get(u307.t_308, "pop")) > 15.0) && (rt.nlen(e.B_312) > 5.0)) && (Math.abs(e.d_318) > 0.7))) {
			{
				boolean up_338 = (e.d_318 > 0.0);
				Rt.drop(rt.set(u307.t_308, "hl", Rt.box((Num.round((e.avg_317 * 100.0)) / 100.0))));
				if (Rt.truthy(rt.call(u7.cool_17, Rt.cat("street", Rt.str(up_338)), Rt.box(20)))) {
					Rt.drop(rt.callN(u7.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(u7.cool_17, "streets", Rt.box(60))) ? 2 : 1)), "build", (up_338 ? rt.call(u7.say_18, "rise", Rt.arr(Rt.cat(rt.get(u307.t_308, "n"), " has gone up in the world. There are second floors, and people mention them."), Rt.cat("Most of ", rt.get(u307.t_308, "n"), " has been rebuilt, bigger. The huts are used for hens now."), Rt.cat("The houses in ", rt.get(u307.t_308, "n"), " have got better one by one, until nobody could say when it happened."))) : rt.call(u7.say_18, "fall", Rt.arr(Rt.cat(rt.get(u307.t_308, "n"), " is looking tired. Roofs are being mended with other roofs."), Rt.cat("The good houses in ", rt.get(u307.t_308, "n"), " have been let go. Several upstairs are now downstairs."), Rt.cat("People in ", rt.get(u307.t_308, "n"), " have stopped painting their doors.")))), rt.call(u7.at_14, u307.t_308, Rt.ob(H1004, (up_338 ? "rise" : "fall"), (up_338 ? rt.callN(u7.because_15, Rt.many(u307.t_308, "market", "temple", "tool", "golden")) : rt.callN(u7.because_15, Rt.many(u307.t_308, "hungry", "plague", "ban", "drought", "lostskill"))), Rt.cat("on a scale from 0, all huts, to 3, all manors, its homes went from ", rt.callM(Rt.box((e.avg_317 - e.d_318)), "toFixed", Rt.box(1)), " to ", rt.callM(Rt.box(e.avg_317), "toFixed", Rt.box(1))))))));
				}
			}
		}
		return Rt.GO;
	}
	static Object houses289_63(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t988 = Rt.U; Object t1005 = Rt.U; double t1006 = 0;
		S291 s291 = new S291(e);
		s291.by_292 = p0;
		Object S_293 = rt.callM(e.k_8, "S");
		s291.idx_294 = rt.callM(e.k_8, "idx");
		s291.hs_295 = Rt.ob();
		s291.holy_296 = Rt.ob();
		s291.trade_297 = Rt.ob();
		s291.any_298 = 0;
		{
			final Object o299 = rt.get(S_293, "bl");
			for (String i299 : rt.keysIn(o299)) {
				if (!rt.still(o299, i299)) continue;
				Object i_300 = i299;
				{
					Object b_302 = rt.at(rt.get(S_293, "bl"), i_300);
					if (Rt.truthy(rt.get(b_302, "ruin"))) {
						continue;
					}
					if (Rt.is(rt.get(b_302, "k"), "house")) {
						Rt.drop(rt.m_push(rt.put(s291.hs_295, rt.get(b_302, "t"), (Rt.truthy((t988 = rt.at(s291.hs_295, rt.get(b_302, "t")))) ? t988 : Rt.arr())), b_302));
					} else {
						if ((Rt.is(rt.get(b_302, "k"), "shrine") || Rt.is(rt.get(b_302, "k"), "temple"))) {
							Rt.drop(rt.nput(s291.holy_296, rt.get(b_302, "t"), (double) (1)));
						}
					}
				}
			}
		}
		{
			final Object o303 = rt.get(S_293, "rt");
			for (String i303 : rt.keysIn(o303)) {
				if (!rt.still(o303, i303)) continue;
				Object r_304 = i303;
				if (!(Rt.truthy(rt.get(rt.at(rt.get(S_293, "rt"), r_304), "ban")))) {
					for (It i305 = rt.iter(rt.m_split(r_304, "|")); i305.next(); ) {
						Object z_306 = i305.v;
						Rt.drop(rt.nput(s291.trade_297, z_306, (double) (1)));
					}
				}
			}
		}
		for (It i307 = rt.iter(rt.get(S_293, "tl")); i307.next(); ) {
			S307 s307 = new S307(s291);
			Rt.drop((s307.t_308 = i307.v));
			{
				S309 s309 = new S309(s307);
				Object q310 = houses289310_67(s309);
				if (q310 == Rt.NEXT) continue;
				houses289319_76(s309);
			}
		}
		if (((s291.any_298) != 0)) {
			Rt.drop(Rt.last(rt.set(t1005 = S_293, "v", Rt.box((t1006 = Rt.n(rt.get(t1005, "v"))) + 1)), t1006));
		}
		return Rt.U;
	}
	static Object golems339_83(S7 e) {
		final Rt rt = e.rt;
		Object t1007 = Rt.U; Object t1008 = Rt.U; Object t1010 = Rt.U; double t1011 = 0; Object t1012 = Rt.U; double t1013 = 0; Object t1014 = Rt.U;
		Object S_342 = rt.callM(e.k_8, "S");
		Object q_343 = P69_17(e);
		Object Y_344 = rt.call(e.year_19);
		for (It i345 = rt.iter(rt.get(q_343, "golems")); i345.next(); ) {
			Object g_346 = i345.v;
			Rt.drop(shift126_25(e, g_346));
		}
		if ((rt.nlen(rt.get(q_343, "golems")) >= 16.0)) {
			return Rt.U;
		}
		for (It i347 = rt.iter(rt.get(S_342, "tl")); i347.next(); ) {
			S347 s347 = new S347(e);
			Rt.drop((s347.t_348 = i347.v));
			{
				if ((((((((Rt.n(rt.get(s347.t_348, "tool")) < 3.0) || (Rt.n(rt.get(s347.t_348, "iron")) < 20.0)) || (Rt.n(rt.get(s347.t_348, "pop")) < 16.0)) || Rt.truthy(rt.get(s347.t_348, "hungry"))) || ((Rt.n(Y_344) - Rt.n(rt.get(s347.t_348, "y0"))) < 40.0)) || rt.m_some(rt.get(q_343, "golems"), new Fn(s347, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous356_86((S347) f, a))))) || Rt.truthy(rt.len(rt.call(e.because_15, s347.t_348, "fight"))))) {
					continue;
				}
				Rt.drop(rt.call(e.seedAt_23, rt.get(s347.t_348, "u"), rt.get(S_342, "m"), Rt.box(103)));
				if (!(Rt.truthy(rt.call(e.has_10, Rt.box(0.018))))) {
					continue;
				}
				double i_350 = corner109_22(e, s347.t_348, 5);
				if ((i_350 < 0.0)) {
					continue;
				}
				Object A_351 = rt.m_filter(rt.get(S_342, "people"), new Fn(s347, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous360_87((S347) f, a))));
				Object p_352 = (Rt.truthy((t1007 = rt.m_find(A_351, new Fn(s347, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous364_87((S347) f, a)))))) ? t1007 : rt.call(e.pick_11, A_351));
				if (!(Rt.truthy(p_352))) {
					continue;
				}
				Rt.drop(rt.set((t1008 = s347.t_348), "iron", Rt.box((Rt.n(rt.get(t1008, "iron")) - (double) (16)))));
				Object n_353 = rt.m_slice(rt.callM(e.k_8, "word", rt.get(rt.at(rt.get(S_342, "clans"), rt.get(s347.t_348, "clan")), "lang"), Rt.box(2)), Rt.box(0), Rt.box(9));
				boolean first_354 = !(Rt.truthy(rt.get(q_343, "ng")));
				Rt.drop(rt.m_push(rt.get(q_343, "golems"), put121_24(e, Rt.ob(H1009, Rt.box((Rt.last(rt.set(t1010 = q_343, "ng", Rt.box((t1011 = Rt.n(rt.get(t1010, "ng"))) + 1)), t1011) + 1)), n_353, rt.get(s347.t_348, "id"), Y_344, rt.get(p_352, "n"), rt.get(s347.t_348, "n"), Rt.box(0)), Rt.box(i_350))));
				Rt.drop(Rt.last(rt.set(t1012 = S_342, "v", Rt.box((t1013 = Rt.n(rt.get(t1012, "v"))) + 1)), t1013));
				Rt.drop(rt.call(e.life_16, p_352, Rt.cat("built ", n_353, ", a golem")));
				Rt.drop(rt.set(p_352, "note", (Rt.truthy((t1014 = rt.get(p_352, "note"))) ? t1014 : Rt.cat("who built ", n_353, " the golem"))));
				Object e_355 = rt.callN(e.log_13, Rt.many(Rt.box((first_354 ? 3 : 2)), "build", Rt.cat(rt.get(p_352, "n"), " of ", rt.get(s347.t_348, "n"), " built a golem out of all the spare iron and named it ", n_353, ". ", rt.call(e.say_18, "golem", Rt.arr("It has already picked a flower.", "It walks round the well once an hour.", "The children have been told not to climb it. It lets them.", "Nobody told it what to guard, so it is guarding everything."))), Rt.ob(H1015, Rt.box((i_350 % Rt.n(e.W_25))), Rt.box((Rt.i32((i_350 / Rt.n(e.W_25))) | 0)), Rt.arr(rt.get(s347.t_348, "id")), Rt.arr(rt.get(p_352, "id")), "golem", rt.callN(e.because_15, Rt.many(s347.t_348, "road", "market", "star")), Rt.cat(Rt.str(Num.round(Rt.n(Rt.add(rt.get(s347.t_348, "iron"), Rt.box(16))))), " iron in the stores and nothing to be afraid of"))));
				Rt.drop(rt.set(rt.at(rt.get(q_343, "golems"), (rt.nlen(rt.get(q_343, "golems")) - 1.0)), "e", rt.get(e_355, "id")));
			}
		}
		return Rt.U;
	}
	static boolean anonymous356_86(S347 e, Object p0) {
		final Rt rt = e.rt;
		Object g_359 = p0;
		return Rt.same(rt.get(g_359, "t"), rt.get(e.t_348, "id"));
	}
	static boolean anonymous360_87(S347 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object p_363 = p0;
		return ((Rt.same(rt.get(p_363, "town"), rt.get(e.t_348, "id")) && (Rt.n(rt.call(u7.age_20, p_363)) > 20.0)) && (Rt.n(rt.call(u7.age_20, p_363)) < 70.0));
	}
	static boolean anonymous364_87(S347 e, Object p0) {
		final Rt rt = e.rt;
		Object p_367 = p0;
		return Rt.is(rt.get(p_367, "j"), "smith");
	}
	static Object treeOf368_92(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t1016 = Rt.U;
		Object c_371 = p0;
		Object S_372 = rt.callM(e.k_8, "S");
		if (!(Rt.truthy(c_371))) {
			return Rt.box(1);
		}
		if (!(Rt.truthy(rt.get(c_371, "tree")))) {
			{
				Object q_374 = c_371;
				int n_375 = 0;
				while ((((Rt.truthy(rt.get(q_374, "from")) && Rt.truthy(rt.at(rt.get(S_372, "clans"), rt.get(q_374, "from")))) && !(Rt.truthy(rt.get(q_374, "tree")))) && ((double) ((n_375++)) < 40.0))) {
					q_374 = rt.at(rt.get(S_372, "clans"), rt.get(q_374, "from"));
				}
				Rt.drop(rt.set(c_371, "tree", (Rt.truthy((t1016 = rt.get(q_374, "tree"))) ? t1016 : rt.set(q_374, "tree", Rt.box(((double) (1) + (Rt.u32(Rt.i32(Rt.n(rt.callM(e.k_8, "mix", rt.get(q_374, "id"), Rt.box(31)))) >>> 0) % 6.0)))))));
			}
		}
		return rt.get(c_371, "tree");
	}
	static Object forests376_93(S7 e) {
		final Rt rt = e.rt;
		Object t1017 = Rt.U; double t1018 = 0; Object t1019 = Rt.U; Object t1020 = Rt.U; double t1021 = 0; Object t1023 = Rt.U; double t1024 = 0; Object t1025 = Rt.U; double t1026 = 0;
		S378 s378 = new S378(e);
		s378.S_379 = rt.callM(e.k_8, "S");
		Object q_380 = P69_17(e);
		Object T_381 = rt.callM(e.k_8, "ter");
		Object own_382 = rt.callM(e.k_8, "own");
		if ((Rt.n(rt.get(q_380, "nt")) < 1300.0)) {
			for (It i383 = rt.iter(rt.get(s378.S_379, "tl")); i383.next(); ) {
				Object t_384 = i383.v;
				{
					Rt.drop(rt.call(e.seedAt_23, rt.get(t_384, "u"), rt.get(s378.S_379, "m"), Rt.box(104)));
					Object c_386 = rt.at(rt.get(s378.S_379, "clans"), rt.get(t_384, "clan"));
					Object kind_387 = treeOf368_92(e, c_386);
					int R_388 = 9;
					if ((Rt.n(rt.get(t_384, "pop")) < 8.0)) {
						continue;
					}
					{
						int n_390 = 0;
						for (; ((double) (n_390) < 9.0); Rt.drop((n_390++))) {
							{
								double x_392 = (Rt.n(Rt.add(rt.get(t_384, "x"), rt.call(e.ri_12, Rt.box((((double) (R_388) * 2.0) + (double) (1)))))) - (double) (R_388));
								double y_393 = (Rt.n(Rt.add(rt.get(t_384, "y"), rt.call(e.ri_12, Rt.box((((double) (R_388) * 2.0) + (double) (1)))))) - (double) (R_388));
								if (((((x_392 < 0.0) || (y_393 < 0.0)) || (x_392 >= Rt.n(e.W_25))) || (y_393 >= Rt.n(e.H_26)))) {
									continue;
								}
								double i_394 = (x_392 + (y_393 * Rt.n(e.W_25)));
								Object ty_395 = rt.at(rt.get(T_381, "type"), i_394);
								if ((((((((Rt.truthy(rt.at(own_382, i_394)) && !Rt.same(rt.at(own_382, i_394), rt.get(t_384, "id"))) || (!Rt.same(ty_395, 3) && !Rt.same(ty_395, 4))) || Rt.truthy(rt.at(rt.get(s378.S_379, "bl"), i_394))) || Rt.truthy(rt.at(rt.get(s378.S_379, "rd"), i_394))) || Rt.same(rt.at(rt.get(q_380, "trees"), i_394), kind_387)) || marked91_20(e, Rt.box(i_394))) || (Rt.same(rt.at(rt.get(T_381, "tree"), i_394), kind_387) && !(Rt.truthy(rt.at(rt.get(q_380, "trees"), i_394)))))) {
									continue;
								}
								if (((!(Rt.truthy(rt.at(rt.get(T_381, "tree"), i_394))) && !(Rt.truthy(rt.at(rt.get(q_380, "trees"), i_394)))) && !(Rt.truthy(rt.call(e.has_10, Rt.box(0.12)))))) {
									continue;
								}
								if (!(Rt.truthy(rt.at(rt.get(q_380, "trees"), i_394)))) {
									Rt.drop(Rt.last(rt.set(t1017 = q_380, "nt", Rt.box((t1018 = Rt.n(rt.get(t1017, "nt"))) + 1)), t1018));
								}
								Rt.drop(rt.put(rt.get(q_380, "trees"), i_394, kind_387));
								Rt.drop(rt.set(c_386, "planted", Rt.add((Rt.truthy((t1019 = rt.get(c_386, "planted"))) ? t1019 : Rt.box(0)), Rt.box(1))));
								Rt.drop(Rt.last(rt.set(t1020 = s378.S_379, "v", Rt.box((t1021 = Rt.n(rt.get(t1020, "v"))) + 1)), t1021));
								break;
							}
						}
					}
					if (((Rt.n(rt.get(c_386, "planted")) >= 45.0) && !(Rt.truthy(rt.get(c_386, "grove"))))) {
						{
							Rt.drop(rt.set(c_386, "grove", rt.call(e.year_19)));
							Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "grove", Rt.box(40))) ? 2 : 1)), "clan", Rt.cat("You can tell ", rt.get(rt.at(rt.get(s378.S_379, "clans"), rt.get(t_384, "clan")), "n"), " land from a distance now. ", rt.call(e.say_18, "grove", Rt.arr(Rt.cat("They have planted ", rt.at(e.TREES_30, kind_387), " everywhere, the way it was where they came from."), Rt.cat("It is all ", rt.at(e.TREES_30, kind_387), ", and most of the people who planted it had never seen the first wood."), Rt.cat("Wherever they cut a tree down, ", rt.at(e.TREES_30, kind_387), " comes up instead.")))), rt.call(e.at_14, t_384, Rt.ob(H1022, "grove", Rt.arr(rt.get(c_386, "id")), Rt.cat(rt.get(c_386, "planted"), " trees planted"))))));
						}
					}
				}
			}
		}
		if (((Rt.n(rt.call(e.year_19)) % 10.0) == 0)) {
			{
				Object all_398 = rt.keys(rt.get(q_380, "trees"));
				Object free_399 = rt.m_filter(all_398, new Fn(s378, "anonymous", 1, (f, n, a, b, c, r) -> anonymous400_100((S378) f, a)));
				for (It i404 = rt.iter(free_399); i404.next(); ) {
					Object i_405 = i404.v;
					Rt.drop(rt.del(rt.get(q_380, "trees"), i_405));
				}
				Rt.drop(rt.set(q_380, "nt", Rt.box((rt.nlen(all_398) - rt.nlen(free_399)))));
				if ((Rt.n(rt.get(q_380, "nt")) >= 1250.0)) {
					{
						int n_407 = 200;
						Rt.drop(rt.call(e.seedAt_23, rt.get(s378.S_379, "m"), Rt.box(105)));
						for (It i408 = rt.iter(rt.keys(rt.get(q_380, "trees"))); i408.next(); ) {
							Object i_409 = i408.v;
							if (((((double) (n_407) > 0.0) && !(Rt.truthy(rt.at(own_382, i_409)))) && Rt.truthy(rt.call(e.has_10, Rt.box(0.6))))) {
								{
									Rt.drop(rt.del(rt.get(q_380, "trees"), i_409));
									Rt.drop(Rt.last(rt.set(t1023 = q_380, "nt", Rt.box((t1024 = Rt.n(rt.get(t1023, "nt"))) - 1)), t1024));
									Rt.drop((n_407--));
								}
							}
						}
						for (It i411 = rt.iter(rt.keys(rt.get(q_380, "trees"))); i411.next(); ) {
							Object i_412 = i411.v;
							if ((((double) (n_407) > 0.0) && Rt.truthy(rt.call(e.has_10, Rt.box(0.15))))) {
								{
									Rt.drop(rt.del(rt.get(q_380, "trees"), i_412));
									Rt.drop(Rt.last(rt.set(t1025 = q_380, "nt", Rt.box((t1026 = Rt.n(rt.get(t1025, "nt"))) - 1)), t1026));
									Rt.drop((n_407--));
								}
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object anonymous400_100(S378 e, Object p0) {
		final Rt rt = e.rt;
		Object t1027 = Rt.U;
		Object i_403 = p0;
		return (Rt.truthy((t1027 = rt.at(rt.get(e.S_379, "bl"), i_403))) ? t1027 : rt.at(rt.get(e.S_379, "rd"), i_403));
	}
	static Object addLayer414_104(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1028 = Rt.U; Object t1030 = Rt.U; Object t1031 = Rt.U;
		Object t_417 = p0;
		Object s_418 = p1;
		Rt.drop(rt.set(t_417, "layers", (Rt.truthy((t1028 = rt.get(t_417, "layers"))) ? t1028 : Rt.arr())));
		Object old_419 = rt.at(rt.get(rt.callM(e.k_8, "S"), "towns"), rt.get(s_418, "id"));
		for (It i420 = rt.iter(rt.more(new Arr(Rt.many(Rt.ob(H1029, rt.get(s_418, "id"), rt.get(s_418, "n"), rt.get(s_418, "y0"), rt.get(s_418, "y1"))), 1), (Rt.truthy((t1031 = (Rt.truthy((t1030 = old_419)) ? rt.get(old_419, "layers") : t1030))) ? t1031 : Rt.arr()))); i420.next(); ) {
			S420 s420 = new S420(e);
			Rt.drop((s420.l_421 = i420.v));
			if (!(rt.m_some(rt.get(t_417, "layers"), new Fn(s420, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous422_104((S420) f, a)))))) {
				Rt.drop(rt.m_push(rt.get(t_417, "layers"), s420.l_421));
			}
		}
		Rt.drop(rt.m_sort(rt.get(t_417, "layers"), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous426_104((S7) f, a, b)))));
		if ((rt.nlen(rt.get(t_417, "layers")) > 5.0)) {
			Rt.drop(rt.set(rt.get(t_417, "layers"), "length", Rt.box(5)));
		}
		return Rt.U;
	}
	static boolean anonymous422_104(S420 e, Object p0) {
		final Rt rt = e.rt;
		Object q_425 = p0;
		return Rt.same(rt.get(q_425, "id"), rt.get(e.l_421, "id"));
	}
	static double anonymous426_104(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_429 = p0;
		Object b_430 = p1;
		return (Rt.n(rt.get(b_430, "y1")) - Rt.n(rt.get(a_429, "y1")));
	}
	static Object sink431_105(S7 e) {
		final Rt rt = e.rt;
		Object t1033 = Rt.U; Object t1034 = Rt.U; double t1035 = 0;
		Object S_434 = rt.callM(e.k_8, "S");
		Object q_435 = P69_17(e);
		Object Y_436 = rt.call(e.year_19);
		for (It i437 = rt.iter(rt.m_slice(rt.get(q_435, "ruins"))); i437.next(); ) {
			Object r_438 = i437.v;
			if (((Rt.n(Y_436) - Rt.n(rt.get(r_438, "y"))) >= (double) (e.SLEEP_33))) {
				{
					S439 s439 = new S439(e);
					Rt.drop(rt.m_splice(rt.get(q_435, "ruins"), Rt.box(rt.m_indexOf(rt.get(q_435, "ruins"), r_438)), Rt.box(1)));
					s439.t_440 = rt.at(rt.get(S_434, "towns"), rt.get(r_438, "id"));
					if (!(Rt.truthy(s439.t_440))) {
						continue;
					}
					Object s_441 = Rt.ob(H1032, rt.get(s439.t_440, "id"), rt.get(s439.t_440, "n"), rt.get(s439.t_440, "x"), rt.get(s439.t_440, "y"), rt.get(s439.t_440, "y0"), (Rt.truthy((t1033 = rt.get(s439.t_440, "end"))) ? t1033 : rt.get(r_438, "y")), rt.get(r_438, "who"));
					Rt.drop(rt.m_push(rt.get(q_435, "strata"), s_441));
					if ((rt.nlen(rt.get(q_435, "strata")) > 40.0)) {
						Rt.drop(rt.m_shift(rt.get(q_435, "strata")));
					}
					{
						final Object o443 = rt.get(S_434, "bl");
						for (String i443 : rt.keysIn(o443)) {
							if (!rt.still(o443, i443)) continue;
							Object i_444 = i443;
							{
								Object b_446 = rt.at(rt.get(S_434, "bl"), i_444);
								if (((Rt.same(rt.get(b_446, "t"), rt.get(s439.t_440, "id")) && Rt.truthy(rt.get(b_446, "ruin"))) && !Rt.is(rt.get(b_446, "k"), "wonder"))) {
									Rt.drop(rt.del(rt.get(S_434, "bl"), i_444));
								}
							}
						}
					}
					Rt.drop(Rt.last(rt.set(t1034 = S_434, "v", Rt.box((t1035 = Rt.n(rt.get(t1034, "v"))) + 1)), t1035));
					Object u_442 = rt.m_find(rt.get(S_434, "tl"), new Fn(s439, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous447_109((S439) f, a))));
					if (Rt.truthy(u_442)) {
						Rt.drop(addLayer414_104(e, u_442, s_441));
					}
					Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box(1), "town", rt.call(e.say_18, "sink", Rt.arr(Rt.cat("The grass has closed over ", rt.get(s439.t_440, "n"), ". It is a bumpy field now, and the sheep like it."), Rt.cat("The last wall of ", rt.get(s439.t_440, "n"), " fell over. Nobody was there, so nobody knows which way."), Rt.cat("There is nothing left of ", rt.get(s439.t_440, "n"), " above the ground."))), rt.call(e.at_14, s439.t_440, Rt.ob(H1036, "strata", rt.call(e.because_15, s439.t_440, "abandon"))))));
				}
			}
		}
		return Rt.U;
	}
	static boolean anonymous447_109(S439 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object u_450 = p0;
		return (Rt.n(rt.call(u7.dist_22, u_450, e.t_440)) <= 8.0);
	}
	static Object dig451_111(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object by_454 = p0;
		Object S_455 = rt.callM(e.k_8, "S");
		Object q_456 = P69_17(e);
		for (It i457 = rt.iter(rt.get(S_455, "tl")); i457.next(); ) {
			Object t_458 = i457.v;
			if ((Rt.truthy(rt.get(t_458, "layers")) && Rt.truthy(rt.at(by_454, rt.get(t_458, "id"))))) {
				{
					S459 s459 = new S459(e);
					Rt.drop(rt.call(e.seedAt_23, rt.get(t_458, "u"), rt.get(S_455, "m"), Rt.box(106)));
					if (!(Rt.truthy(rt.call(e.has_10, Rt.box(0.011))))) {
						continue;
					}
					Object A_460 = rt.m_filter(rt.at(by_454, rt.get(t_458, "id")), new Fn(s459, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous467_113((S459) f, a))));
					if (!(Rt.truthy(rt.len(A_460)))) {
						continue;
					}
					Object p_461 = rt.call(e.pick_11, A_460);
					s459.ids_462 = rt.m_map(rt.get(t_458, "layers"), new Fn(s459, "anonymous", 1, (f, n, a, b, c, r) -> anonymous471_113((S459) f, a)));
					Object it_463 = rt.m_filter(rt.get(S_455, "items"), new Fn(s459, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous475_113((S459) f, a))));
					s459.l_464 = rt.call(e.pick_11, rt.get(t_458, "layers"));
					Object s_465 = rt.m_find(rt.get(q_456, "strata"), new Fn(s459, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous479_113((S459) f, a))));
					Object book_466 = rt.m_find(rt.get(q_456, "books"), new Fn(s459, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous483_113((S459) f, a))));
					if ((Rt.truthy(book_466) && Rt.truthy(rt.call(e.has_10, Rt.box(0.5))))) {
						{
							Rt.drop(read509_127(e, t_458, p_461, book_466));
							continue;
						}
					}
					if (Rt.truthy(rt.len(it_463))) {
						{
							Object i_489 = rt.call(e.pick_11, it_463);
							Object from_490 = rt.at(rt.get(S_455, "towns"), rt.get(i_489, "at"));
							Rt.drop(rt.set(i_489, "h", rt.get(p_461, "id")));
							Rt.drop(rt.set(i_489, "at", Rt.box(0)));
							Rt.drop(rt.m_push(rt.get(i_489, "l"), Rt.arr(rt.call(e.year_19), rt.get(p_461, "n"))));
							if ((rt.nlen(rt.get(i_489, "l")) > 14.0)) {
								Rt.drop(rt.m_splice(rt.get(i_489, "l"), Rt.box(1), Rt.box(1)));
							}
							Rt.drop(rt.call(e.life_16, p_461, Rt.cat("dug up ", rt.get(i_489, "name"), " in a cellar")));
							Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "cellar", Rt.box(25))) ? 2 : 1)), "craft", Rt.cat(rt.get(p_461, "n"), " of ", rt.get(t_458, "n"), " was digging a cellar and came up in ", rt.get(from_490, "n"), ", or what is left of it. ", rt.get(i_489, "name"), " was on a shelf. ", rt.get(i_489, "by"), " made it in year ", rt.get(i_489, "y"), "."), rt.call(e.at_14, t_458, Rt.ob(H1037, "dug", Rt.arr(rt.get(p_461, "id")), Rt.arr(rt.get(from_490, "id")), rt.more(rt.more(Rt.arr(), rt.call(e.because_15, from_490, "abandon")), rt.call(e.because_15, t_458, "layers")), Rt.cat(rt.get(from_490, "n"), " has been under ", rt.get(t_458, "n"), " since year ", rt.get(s459.l_464, "y1")))))));
						}
					} else {
						if ((Rt.truthy(s_465) && Rt.truthy(rt.len(rt.get(s_465, "who"))))) {
							{
								Object w_492 = rt.call(e.pick_11, rt.get(s_465, "who"));
								Rt.drop(rt.call(e.life_16, p_461, Rt.str("found an old name in a cellar")));
								Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "cellarname", Rt.box(30))) ? 2 : 1)), "town", Rt.cat(rt.get(p_461, "n"), " of ", rt.get(t_458, "n"), " dug a cellar and hit a floor. ", rt.call(e.say_18, "floor", Rt.arr(Rt.cat("It belonged to ", rt.get(s459.l_464, "n"), ", and somebody called ", w_492, " had scratched their name on it."), Rt.cat("There was a doorstep from ", rt.get(s459.l_464, "n"), " with \"", w_492, "\" on it. They have put it back in use."), Rt.cat("Under it was a cup from ", rt.get(s459.l_464, "n"), ", marked \"", w_492, ", do not touch\".")))), rt.call(e.at_14, t_458, Rt.ob(H1038, "cellar", Rt.arr(rt.get(p_461, "id")), Rt.arr(rt.get(s459.l_464, "id")), rt.more(rt.more(Rt.arr(), rt.call(e.because_15, rt.at(rt.get(S_455, "towns"), rt.get(s459.l_464, "id")), "abandon")), rt.call(e.because_15, t_458, "layers")))))));
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static boolean anonymous467_113(S459 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object p_470 = p0;
		return ((Rt.n(rt.call(u7.age_20, p_470)) >= 16.0) && (Rt.n(rt.call(u7.age_20, p_470)) < 70.0));
	}
	static Object anonymous471_113(S459 e, Object p0) {
		final Rt rt = e.rt;
		Object l_474 = p0;
		return rt.get(l_474, "id");
	}
	static boolean anonymous475_113(S459 e, Object p0) {
		final Rt rt = e.rt;
		Object i_478 = p0;
		return (!(Rt.truthy(rt.get(i_478, "h"))) && rt.m_includes(e.ids_462, rt.get(i_478, "at")));
	}
	static boolean anonymous479_113(S459 e, Object p0) {
		final Rt rt = e.rt;
		Object s_482 = p0;
		return Rt.same(rt.get(s_482, "id"), rt.get(e.l_464, "id"));
	}
	static boolean anonymous483_113(S459 e, Object p0) {
		final Rt rt = e.rt;
		Object b_486 = p0;
		return rt.m_includes(e.ids_462, rt.get(b_486, "id"));
	}
	static Object greet493_118(S7 e) {
		final Rt rt = e.rt;
		Object t1039 = Rt.U; Object t1040 = Rt.U; Object t1041 = Rt.U; Object t1042 = Rt.U;
		Object S_496 = rt.callM(e.k_8, "S");
		Object q_497 = P69_17(e);
		if (!(Rt.truthy(rt.len(rt.get(q_497, "q"))))) {
			return Rt.U;
		}
		for (It i498 = rt.iter(rt.get(q_497, "q")); i498.next(); ) {
			S498 s498 = new S498(e);
			Rt.drop((s498.a_499 = i498.v));
			{
				Object t_501 = rt.at(rt.get(S_496, "towns"), rt.get(s498.a_499, "t"));
				if ((!(Rt.truthy(t_501)) || Rt.truthy(rt.get(t_501, "end")))) {
					continue;
				}
				Rt.drop(rt.set(t_501, "fo", (Rt.truthy((t1040 = (Rt.truthy((t1039 = rt.get(t_501, "ld"))) ? t1039 : rt.get(rt.at(rt.get(S_496, "clans"), rt.get(t_501, "clan")), "lead")))) ? t1040 : Rt.box(0))));
				Object o_502 = (Rt.truthy((t1041 = rt.get(s498.a_499, "o"))) ? rt.at(rt.get(S_496, "towns"), rt.get(s498.a_499, "o")) : t1041);
				Object g_503 = (Rt.truthy((t1042 = rt.get(s498.a_499, "g"))) ? rt.m_find(rt.get(q_497, "golems"), new Fn(s498, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous504_120((S498) f, a)))) : t1042);
				Rt.drop(rt.call(e.seedAt_23, rt.get(t_501, "u"), rt.get(S_496, "m"), Rt.box(107)));
				if (Rt.truthy(g_503)) {
					{
						Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "greet", Rt.box(60))) ? 3 : 2)), "town", Rt.cat(rt.get(g_503, "n"), ", the golem from ", rt.get(g_503, "was"), ", was still there when people came to found ", rt.get(t_501, "n"), ". ", rt.call(e.say_18, "greet", Rt.arr(Rt.cat("It had been alone for ", rt.call(e.yrs_21, rt.get(s498.a_499, "w")), ". It gave the first child it saw a flower."), Rt.cat("It had kept the paths clear for ", rt.call(e.yrs_21, rt.get(s498.a_499, "w")), ", in case."), Rt.str("It followed them round for a week, then stood by the new well as if nothing had happened.")))), Rt.ob(H1043, rt.get(g_503, "x"), rt.get(g_503, "y"), rt.more(new Arr(Rt.many(rt.get(t_501, "id")), 1), (Rt.truthy(rt.get(s498.a_499, "o")) ? Rt.arr(rt.get(s498.a_499, "o")) : Rt.arr())), "greet", rt.more(rt.more(new Arr(Rt.many(rt.get(g_503, "e")), 1), (Rt.truthy(o_502) ? rt.call(e.because_15, o_502, "abandon") : Rt.arr())), rt.callN(e.because_15, Rt.many(t_501, "found", "split", "landed"))), Rt.cat(rt.call(e.yrs_21, rt.get(s498.a_499, "w")), " on its own")))));
					}
				} else {
					if (Rt.truthy(o_502)) {
						Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "layers", Rt.box(40))) ? 2 : 1)), "town", Rt.cat(rt.get(t_501, "n"), " stands where ", rt.get(o_502, "n"), " used to be. ", rt.call(e.say_18, "layers", Rt.arr("The first cellar came ready dug.", "The old well was found by somebody's goat, and then by the goat's owner.", "Every garden there grows bits of plate."))), rt.call(e.at_14, t_501, Rt.ob(H1044, "layers", Rt.arr(rt.get(o_502, "id")), rt.more(rt.more(Rt.arr(), rt.call(e.because_15, o_502, "abandon", "strata")), rt.callN(e.because_15, Rt.many(t_501, "found", "split", "landed"))), Rt.cat(rt.get(o_502, "n"), " was left in year ", rt.get(o_502, "end")))))));
					}
				}
			}
		}
		Rt.drop(rt.set(q_497, "q", Rt.arr()));
		return Rt.U;
	}
	static boolean anonymous504_120(S498 e, Object p0) {
		final Rt rt = e.rt;
		Object g_507 = p0;
		return Rt.same(rt.get(g_507, "id"), rt.get(e.a_499, "g"));
	}
	static Object read509_127(S7 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t1045 = Rt.U; Object t1046 = Rt.U;
		S511 s511 = new S511(e);
		Object t_512 = p0;
		Object p_513 = p1;
		Object b_514 = p2;
		s511.S_515 = rt.callM(e.k_8, "S");
		Object q_516 = P69_17(e);
		Object Y_517 = rt.call(e.year_19);
		Rt.drop(rt.m_splice(rt.get(q_516, "books"), Rt.box(rt.m_indexOf(rt.get(q_516, "books"), b_514)), Rt.box(1)));
		Rt.drop(rt.set(t_512, "gold", Rt.add(Y_517, Rt.box(20))));
		Object o_518 = rt.at(rt.get(s511.S_515, "towns"), rt.get(b_514, "id"));
		double old_519 = (Rt.n(Y_517) - Rt.n(rt.get(b_514, "y1")));
		Rt.drop(rt.call(e.life_16, p_513, Rt.cat("found the book of ", rt.get(b_514, "n"))));
		Rt.drop(rt.set(p_513, "note", (Rt.truthy((t1045 = rt.get(p_513, "note"))) ? t1045 : Rt.cat("who found the book of ", rt.get(b_514, "n")))));
		Object f_520 = rt.m_find(rt.m_map(rt.get(b_514, "f"), new Fn(s511, "anonymous", 1, (f, n, a, b, c, r) -> anonymous524_129((S511) f, a))), new Fn(s511, "anonymous", 1, (f, n, a, b, c, r) -> anonymous528_129((S511) f, a)));
		Object lv_521 = ((Rt.gt(rt.get(b_514, "k"), rt.get(t_512, "tool")) && Rt.truthy(rt.at(rt.get(s511.S_515, "first"), Rt.cat("t", Rt.add(rt.get(t_512, "tool"), Rt.box(1)))))) ? Rt.add(rt.get(t_512, "tool"), Rt.box(1)) : Rt.box(0));
		Object got_522 = rt.call(e.say_18, "book", Rt.arr("It is mostly about drains, and the drains are very good.", "Half of it is recipes. The other half changed everything.", "Nobody had thought of doing it that way round."));
		if (Rt.truthy(lv_521)) {
			got_522 = Rt.cat("It explains ", rt.at(e.TOOLS_27, lv_521), " tools, with drawings.");
		} else {
			if (Rt.truthy(f_520)) {
				got_522 = Rt.cat("It sets out ", rt.callM(e.k_8, "the", rt.get(f_520, "n")), ", which nobody had believed in for ", rt.call(e.yrs_21, Rt.box(Math.max(1.0, (Rt.n(Y_517) - Rt.n((Rt.truthy((t1046 = rt.get(f_520, "end"))) ? t1046 : Rt.box((Rt.n(Y_517) - 1.0)))))))), ". Some of them do now.");
			}
		}
		Object e_523 = rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "redisc", Rt.box(60))) ? 3 : 2)), "craft", Rt.cat(rt.get(p_513, "n"), " of ", rt.get(t_512, "n"), " dug up the book of ", rt.get(b_514, "n"), ", buried for ", rt.call(e.yrs_21, Rt.box(old_519)), ". ", got_522), rt.call(e.at_14, t_512, Rt.ob(H1037, "rediscovery", Rt.arr(rt.get(p_513, "id")), Rt.arr(rt.get(b_514, "id")), (Rt.truthy(o_518) ? rt.call(e.because_15, o_518, "abandon", "strata") : Rt.arr()), Rt.cat("everything ", rt.get(b_514, "n"), " knew when it was left in year ", rt.get(b_514, "y1"))))));
		if (Rt.truthy(lv_521)) {
			Rt.drop(rt.callMN(e.k_8, "learn", Rt.many(t_512, p_513, lv_521, Rt.cat(rt.get(t_512, "n"), " got ", rt.at(e.TOOLS_27, lv_521), " tools back out of a book."))));
		} else {
			if (Rt.truthy(f_520)) {
				{
					Rt.drop(rt.set(p_513, "f", rt.get(f_520, "id")));
					int n_537 = 0;
					for (It i538 = rt.iter(rt.get(s511.S_515, "people")); i538.next(); ) {
						Object r_539 = i538.v;
						if ((((((Rt.same(rt.get(r_539, "town"), rt.get(t_512, "id")) && !(Rt.truthy(rt.get(r_539, "gone")))) && (Rt.n(rt.call(e.age_20, r_539)) > 14.0)) && (Rt.n(rt.get(rt.get(r_539, "tr"), "devout")) > 0.45)) && ((double) (n_537) < 12.0)) && Rt.truthy(rt.call(e.has_10, Rt.box(0.5))))) {
							{
								Rt.drop(rt.set(r_539, "f", rt.get(f_520, "id")));
								Rt.drop((n_537++));
							}
						}
					}
					Rt.drop(rt.set(f_520, "c", Rt.box(((double) (n_537) + (double) (1)))));
					Rt.drop(rt.set(f_520, "end", Rt.box(0)));
					Rt.drop(rt.set(f_520, "again", Y_517));
				}
			}
		}
		Rt.drop(rt.set(t_512, "ge", rt.get(e_523, "id")));
		Rt.drop(rt.set(t_512, "gb", rt.get(b_514, "n")));
		return Rt.U;
	}
	static Object anonymous524_129(S511 e, Object p0) {
		final Rt rt = e.rt;
		Object i_527 = p0;
		return rt.at(rt.get(e.S_515, "faiths"), i_527);
	}
	static Object anonymous528_129(S511 e, Object p0) {
		final Rt rt = e.rt;
		Object t1048 = Rt.U;
		S530 s530 = new S530(e);
		s530.f_531 = p0;
		return (Rt.truthy((t1048 = s530.f_531)) ? Rt.box(!(rt.m_some(rt.get(e.S_515, "people"), new Fn(s530, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous532_129((S530) f, a)))))) : t1048);
	}
	static boolean anonymous532_129(S530 e, Object p0) {
		final Rt rt = e.rt;
		Object q_535 = p0;
		return (!(Rt.truthy(rt.get(q_535, "gone"))) && Rt.same(rt.get(q_535, "f"), rt.get(e.f_531, "id")));
	}
	static Object books541_135(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t1049 = Rt.U;
		S543 s543 = new S543(e);
		s543.by_544 = p0;
		s543.S_545 = rt.callM(e.k_8, "S");
		Object q_546 = P69_17(e);
		Object Y_547 = rt.call(e.year_19);
		for (It i548 = rt.iter(rt.get(s543.S_545, "tl")); i548.next(); ) {
			S548 s548 = new S548(s543);
			Rt.drop((s548.t_549 = i548.v));
			{
				if ((Rt.n(rt.call(e.work_24, s548.t_549, "teach")) > 0.0)) {
					{
						Object b_552 = (Rt.truthy((t1049 = rt.get(s548.t_549, "bk"))) ? t1049 : rt.set(s548.t_549, "bk", Rt.ob(H1050, Y_547, Rt.box(0), Rt.arr())));
						Rt.drop(rt.set(b_552, "k", Rt.box(Math.max(Rt.n(rt.get(b_552, "k")), Rt.n(rt.get(s548.t_549, "tool"))))));
						if ((Rt.truthy(rt.get(s548.t_549, "f")) && !(rt.m_includes(rt.get(b_552, "f"), rt.get(s548.t_549, "f"))))) {
							{
								Rt.drop(rt.m_push(rt.get(b_552, "f"), rt.get(s548.t_549, "f")));
								if ((rt.nlen(rt.get(b_552, "f")) > 4.0)) {
									Rt.drop(rt.m_shift(rt.get(b_552, "f")));
								}
							}
						}
					}
				} else {
					if (!(Rt.truthy(rt.get(s548.t_549, "bk")))) {
						{
							Rt.drop(rt.call(e.seedAt_23, rt.get(s548.t_549, "u"), rt.get(s543.S_545, "m"), Rt.box(111)));
							if (Rt.truthy(rt.call(e.has_10, Rt.box(0.12)))) {
								{
									Object u_556 = rt.m_find(rt.get(s543.S_545, "tl"), new Fn(s548, "anonymous", 1, (f, n, a, b, c, r) -> anonymous557_137((S548) f, a)));
									if (Rt.truthy(u_556)) {
										Rt.drop(rt.set(s548.t_549, "bk", Rt.ob(H1050, Y_547, Rt.box(Math.min(Rt.n(rt.get(rt.get(u_556, "bk"), "k")), Rt.n(Rt.add(rt.get(s548.t_549, "tool"), Rt.box(1))))), rt.m_slice(rt.get(rt.get(u_556, "bk"), "f")))));
									}
								}
							}
						}
					}
				}
				if ((Rt.truthy(rt.get(s548.t_549, "gold")) && Rt.ge(Y_547, rt.get(s548.t_549, "gold")))) {
					{
						Rt.drop(rt.set(s548.t_549, "gold", Rt.box(0)));
						Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box(1), "town", Rt.cat("The golden years in ", rt.get(s548.t_549, "n"), " are over. ", rt.call(e.say_18, "over", Rt.arr("People had got used to them.", "Nobody noticed until the bread went back to normal.", "They have kept the hats."))), rt.call(e.at_14, s548.t_549, Rt.ob(H1036, "goldend", Rt.arr(rt.get(s548.t_549, "ge")))))));
					}
				}
			}
		}
		for (It i562 = rt.iter(rt.m_slice(rt.get(q_546, "books"))); i562.next(); ) {
			S562 s562 = new S562(s543);
			Rt.drop((s562.b_563 = i562.v));
			if (((Rt.n(Y_547) - Rt.n(rt.get(s562.b_563, "y1"))) >= 25.0)) {
				{
					Rt.drop(rt.call(e.seedAt_23, rt.get(s562.b_563, "id"), rt.get(s543.S_545, "m"), Rt.box(108)));
					if (!(Rt.truthy(rt.call(e.has_10, Rt.box(0.05))))) {
						continue;
					}
					Object T_565 = rt.m_filter(rt.get(s543.S_545, "tl"), new Fn(s562, "anonymous", 1, (f, n, a, b, c, r) -> anonymous568_139((S562) f, a)));
					if (!(Rt.truthy(rt.len(T_565)))) {
						continue;
					}
					Rt.drop(rt.m_sort(T_565, new Fn(s562, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous572_139((S562) f, a, b)))));
					Object t_566 = rt.at(T_565, rt.call(e.ri_12, Rt.box(Math.min(3.0, rt.nlen(T_565)))));
					Object A_567 = rt.m_sort(rt.m_filter(rt.at(s543.by_544, rt.get(t_566, "id")), new Fn(s562, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous577_139((S562) f, a)))), new Fn(s562, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous581_139((S562) f, a, b))));
					if (Rt.truthy(rt.len(A_567))) {
						Rt.drop(read509_127(e, t_566, rt.at(A_567, rt.call(e.ri_12, Rt.box(Math.min(5.0, rt.nlen(A_567))))), s562.b_563));
					}
				}
			}
		}
		return Rt.U;
	}
	static Object anonymous557_137(S548 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up.up;
		final S543 u543 = e.up;
		Object t1053 = Rt.U; Object t1054 = Rt.U; Object t1055 = Rt.U;
		Object u_560 = p0;
		return (Rt.truthy((t1055 = (Rt.truthy((t1054 = (Rt.truthy((t1053 = rt.get(u_560, "bk"))) ? Rt.box((Rt.n(rt.call(u7.work_24, u_560, "teach")) > 0.0)) : t1053))) ? rt.at(rt.get(u543.S_545, "rt"), rt.callM(u7.k_8, "relKey", rt.get(u_560, "id"), rt.get(e.t_549, "id"))) : t1054))) ? Rt.box(!(Rt.truthy(rt.get(rt.at(rt.get(u543.S_545, "rt"), rt.callM(u7.k_8, "relKey", rt.get(u_560, "id"), rt.get(e.t_549, "id"))), "ban")))) : t1055);
	}
	static Object anonymous568_139(S562 e, Object p0) {
		final Rt rt = e.rt;
		final S543 u543 = e.up;
		final S7 u7 = e.up.up;
		Object t1056 = Rt.U; Object t1057 = Rt.U;
		Object t_571 = p0;
		return (Rt.truthy((t1057 = (Rt.truthy((t1056 = rt.at(u543.by_544, rt.get(t_571, "id")))) ? Rt.box(!(Rt.truthy(rt.get(t_571, "gold")))) : t1056))) ? Rt.box((Rt.n(rt.call(u7.dist_22, t_571, e.b_563)) < ((double) (16) + (Rt.n(rt.get(t_571, "tool")) * 5.0)))) : t1057);
	}
	static double anonymous572_139(S562 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S7 u7 = e.up.up;
		Object a_575 = p0;
		Object c_576 = p1;
		return (Rt.n(rt.call(u7.dist_22, a_575, e.b_563)) - Rt.n(rt.call(u7.dist_22, c_576, e.b_563)));
	}
	static boolean anonymous577_139(S562 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up.up;
		Object p_580 = p0;
		return ((Rt.n(rt.call(u7.age_20, p_580)) >= 16.0) && (Rt.n(rt.call(u7.age_20, p_580)) < 66.0));
	}
	static double anonymous581_139(S562 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_584 = p0;
		Object b_585 = p1;
		return (Rt.n(rt.get(rt.get(b_585, "tr"), "curious")) - Rt.n(rt.get(rt.get(a_584, "tr"), "curious")));
	}
	static Object mark586_144(S7 e, Object p0, Object p1, double p2) {
		final Rt rt = e.rt;
		Object t1058 = Rt.U; Object t1059 = Rt.U; double t1060 = 0;
		Object p_589 = p0;
		Object s_590 = p1;
		double b_591 = p2;
		Object o_592 = (Rt.truthy((t1058 = rt.get(p_589, "oa"))) ? t1058 : rt.set(p_589, "oa", Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0))));
		Rt.drop(rt.nput((t1059 = o_592), (t1060 = b_591), (double) ((Rt.i32(rt.nat(t1059, t1060)) | Rt.i32((double) ((1 << Rt.i32(Rt.n(s_590)))))))));
		return Rt.U;
	}
	static double bough593_145(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1062 = Rt.U;
		Object o_596 = p0;
		Object p_597 = p1;
		double b_598 = ((rt.nlen(rt.get(o_596, "br")) < (double) (e.BOUGHS_32)) ? (Rt.n(rt.m_push(rt.get(o_596, "br"), Rt.ob(H1061, rt.get(p_597, "n"), Rt.box(1), Rt.box(0)))) - 1.0) : rt.m_findIndex(rt.get(o_596, "br"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous599_145((S7) f, a))));
		if ((b_598 < 0.0)) {
			{
				b_598 = 0.0;
				{
					int j_605 = 1;
					for (; ((double) (j_605) < (double) (e.BOUGHS_32)); Rt.drop((j_605++))) {
						if (Rt.lt(rt.get(rt.at(rt.get(o_596, "br"), j_605), "c"), rt.get(rt.at(rt.get(o_596, "br"), b_598), "c"))) {
							b_598 = (double) (j_605);
						}
					}
				}
				if (!(rt.m_includes(rt.get(rt.at(rt.get(o_596, "br"), b_598), "n"), " and "))) {
					Rt.drop(rt.set((t1062 = rt.at(rt.get(o_596, "br"), b_598)), "n", Rt.cat(rt.get(t1062, "n"), Rt.cat(" and ", rt.get(p_597, "n")))));
				}
			}
		} else {
			if (Rt.truthy(rt.get(rt.at(rt.get(o_596, "br"), b_598), "end"))) {
				{
					Rt.drop(rt.set(rt.at(rt.get(o_596, "br"), b_598), "n", rt.get(p_597, "n")));
					Rt.drop(rt.set(rt.at(rt.get(o_596, "br"), b_598), "end", Rt.box(0)));
					Rt.drop(rt.set(rt.at(rt.get(o_596, "br"), b_598), "c", Rt.box(1)));
				}
			}
		}
		return b_598;
	}
	static Object anonymous599_145(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object q_602 = p0;
		return rt.get(q_602, "end");
	}
	static Object under607_146(S7 e, Object p0, int p1, double p2, double p3) {
		final Rt rt = e.rt;
		Object p_610 = p0;
		int s_611 = p1;
		double b_612 = p2;
		double n_613 = p3;
		Rt.drop(mark586_144(e, p_610, Rt.box(s_611), b_612));
		if ((n_613 < 6.0)) {
			for (It i614 = rt.iter(rt.get(p_610, "kids")); i614.next(); ) {
				Object c_615 = i614.v;
				{
					Object q_617 = alive81_19(e, c_615);
					if (Rt.truthy(q_617)) {
						Rt.drop(under607_146(e, q_617, s_611, b_612, (n_613 + (double) (1))));
					}
				}
			}
		}
		return Rt.U;
	}
	static int size618_147(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object c_621 = p0;
		return ((Rt.n(c_621) < 4.0) ? 1 : ((Rt.n(c_621) < 14.0) ? 2 : ((Rt.n(c_621) < 45.0) ? 3 : ((Rt.n(c_621) < 140.0) ? 4 : 5))));
	}
	static Object plant622_148(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1063 = Rt.U; Object t1065 = Rt.U; double t1066 = 0;
		S624 s624 = new S624(e);
		Object t_625 = p0;
		Object by_626 = p1;
		Object S_627 = rt.callM(e.k_8, "S");
		s624.q_628 = P69_17(e);
		if (((Rt.truthy(rt.get(t_625, "ok")) || (rt.nlen(rt.get(s624.q_628, "oaks")) >= (double) (e.OAKS_31))) || !(Rt.truthy(rt.at(by_626, rt.get(t_625, "id")))))) {
			return Rt.U;
		}
		Object L_629 = rt.at(by_626, rt.get(t_625, "id"));
		Object fo_630 = alive81_19(e, rt.get(t_625, "fo"));
		Object a_632 = (Object) null;
		if ((((Rt.truthy(fo_630) && Rt.same(rt.get(fo_630, "town"), rt.get(t_625, "id"))) && (Rt.n(rt.call(e.age_20, fo_630)) < 60.0)) && !(busy637_149(s624, fo_630)))) {
			{
				if (!(Rt.truthy(rt.get(fo_630, "sp")))) {
					return Rt.U;
				}
				a_632 = fo_630;
			}
		} else {
			a_632 = rt.m_find(L_629, new Fn(s624, "anonymous", 1, (f, n, a, b, c, r) -> anonymous646_150((S624) f, a)));
		}
		Object b_633 = (Rt.truthy((t1063 = a_632)) ? alive81_19(e, rt.get(a_632, "sp")) : t1063);
		if (!(Rt.truthy(b_633))) {
			return Rt.U;
		}
		double i_634 = corner109_22(e, t_625, 6);
		if ((i_634 < 0.0)) {
			return Rt.U;
		}
		s624.s_635 = 0;
		while (rt.m_some(rt.get(s624.q_628, "oaks"), new Fn(s624, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous650_151((S624) f, a))))) {
			Rt.drop((s624.s_635++));
		}
		Rt.drop(rt.set(t_625, "ok", Rt.box(1)));
		Object o_636 = put121_24(e, Rt.ob(H1064, Rt.box(s624.s_635), rt.get(t_625, "id"), rt.get(a_632, "id"), rt.get(b_633, "id"), Rt.arr(rt.get(a_632, "n"), rt.get(b_633, "n")), rt.call(e.year_19), Rt.box(0), Rt.box(1), Rt.arr()), Rt.box(i_634));
		Rt.drop(rt.m_push(rt.get(s624.q_628, "oaks"), o_636));
		Rt.drop(Rt.last(rt.set(t1065 = S_627, "v", Rt.box((t1066 = Rt.n(rt.get(t1065, "v"))) + 1)), t1066));
		for (It i654 = rt.iter(rt.more(Rt.arr(), rt.make("Set", rt.more(rt.more(Rt.arr(), rt.get(a_632, "kids")), rt.get(b_633, "kids"))))); i654.next(); ) {
			Object c_655 = i654.v;
			{
				Object p_657 = alive81_19(e, c_655);
				if (Rt.truthy(p_657)) {
					Rt.drop(under607_146(e, p_657, s624.s_635, bough593_145(e, o_636, p_657), 0.0));
				}
			}
		}
		Rt.drop(count658_154(e, o_636));
		Rt.drop(rt.call(e.life_16, a_632, "planted the family oak"));
		Rt.drop(rt.call(e.life_16, b_633, "planted the family oak"));
		Rt.drop(rt.set(o_636, "e", rt.get(rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "oak", Rt.box(1000000))) ? 2 : 1)), "life", Rt.cat(rt.get(a_632, "n"), " and ", rt.get(b_633, "n"), " planted an oak in ", rt.get(t_625, "n"), ". ", rt.call(e.say_18, "oak", Rt.arr("It is for the family, once there is more of one.", "It is about as tall as a boot.", "They argued about where, and then about which way up.", "Goats have been asked to leave it alone."))), Rt.ob(H1067, rt.get(o_636, "x"), rt.get(o_636, "y"), Rt.arr(rt.get(t_625, "id")), Rt.arr(rt.get(a_632, "id"), rt.get(b_633, "id")), "oak", rt.callN(e.because_15, Rt.many(t_625, "found", "split", "landed"))))), "id")));
		return Rt.U;
	}
	static boolean busy637_149(S624 e, Object p0) {
		final Rt rt = e.rt;
		S639 s639 = new S639(e);
		s639.p_640 = p0;
		return rt.m_some(rt.get(e.q_628, "oaks"), new Fn(s639, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous641_149((S639) f, a))));
	}
	static boolean anonymous641_149(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object o_644 = p0;
		return (Rt.same(rt.get(o_644, "a"), rt.get(e.p_640, "id")) || Rt.same(rt.get(o_644, "b"), rt.get(e.p_640, "id")));
	}
	static Object anonymous646_150(S624 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		boolean t1068 = false; Object t1069 = Rt.U; Object t1070 = Rt.U; Object t1071 = Rt.U;
		Object p_649 = p0;
		return (Rt.truthy((t1070 = (Rt.truthy((t1069 = ((t1068 = Rt.same(rt.get(p_649, "s"), 0)) ? rt.get(p_649, "sp") : Rt.box(t1068)))) ? Rt.box(!(busy637_149(e, p_649))) : t1069))) ? Rt.box(!(busy637_149(e, (Rt.truthy((t1071 = alive81_19(u7, rt.get(p_649, "sp")))) ? t1071 : p_649)))) : t1070);
	}
	static boolean anonymous650_151(S624 e, Object p0) {
		final Rt rt = e.rt;
		Object o_653 = p0;
		return Rt.same(rt.get(o_653, "s"), e.s_635);
	}
	static double count658_154(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t1072 = Rt.U; double t1073 = 0; int t1074 = 0;
		S660 s660 = new S660(e);
		Object o_661 = p0;
		double all_662 = 0.0;
		s660.n_663 = Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0));
		int bit_664 = (1 << Rt.i32(Rt.n(rt.get(o_661, "s"))));
		for (It i665 = rt.iter(rt.get(rt.callM(e.k_8, "S"), "people")); i665.next(); ) {
			Object p_666 = i665.v;
			{
				Object a_668 = rt.get(p_666, "oa");
				if ((!(Rt.truthy(a_668)) || Rt.truthy(rt.get(p_666, "gone")))) {
					continue;
				}
				int any_669 = 0;
				{
					int j_671 = 0;
					for (; ((double) (j_671) < (double) (e.BOUGHS_32)); Rt.drop((j_671++))) {
						if ((((Rt.i32(rt.nat(a_668, j_671)) & bit_664)) != 0)) {
							{
								Rt.drop(Rt.last(Rt.box(rt.nput(t1072 = s660.n_663, t1074 = j_671, (t1073 = rt.nat(t1072, t1074)) + 1)), t1073));
								any_669 = 1;
							}
						}
					}
				}
				Rt.drop((all_662 = (all_662 + (double) (any_669))));
			}
		}
		Rt.drop(rt.set(o_661, "c", Rt.box(all_662)));
		Rt.drop(rt.m_forEach(rt.get(o_661, "br"), new Fn(s660, "anonymous", 2, (f, n, a, b, c, r) -> anonymous673_154((S660) f, a, b))));
		return all_662;
	}
	static Object anonymous673_154(S660 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object b_676 = p0;
		Object j_677 = p1;
		Rt.drop(rt.set(b_676, "c", rt.at(e.n_663, j_677)));
		return Rt.U;
	}
	static Object oaks678_155(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t1075 = Rt.U; double t1076 = 0; Object t1077 = Rt.U; Object t1079 = Rt.U; double t1080 = 0; Object t1081 = Rt.U; double t1082 = 0;
		Object by_681 = p0;
		Object S_682 = rt.callM(e.k_8, "S");
		Object q_683 = P69_17(e);
		Object Y_684 = rt.call(e.year_19);
		for (It i685 = rt.iter(rt.get(S_682, "tl")); i685.next(); ) {
			Object t_686 = i685.v;
			if (!(Rt.truthy(rt.get(t_686, "ok")))) {
				{
					Rt.drop(rt.call(e.seedAt_23, rt.get(t_686, "u"), rt.get(S_682, "m"), Rt.box(109)));
					if (Rt.truthy(rt.call(e.has_10, Rt.box(0.5)))) {
						Rt.drop(plant622_148(e, t_686, by_681));
					}
				}
			}
		}
		for (It i688 = rt.iter(rt.m_slice(rt.get(q_683, "oaks"))); i688.next(); ) {
			Object o_689 = i688.v;
			{
				Rt.drop(shift126_25(e, o_689));
				if (Rt.truthy((Rt.n(Rt.add(Y_684, rt.get(o_689, "s"))) % 4.0))) {
					continue;
				}
				Rt.drop(rt.call(e.seedAt_23, rt.get(o_689, "a"), rt.get(S_682, "m"), Rt.box(110)));
				Object t_691 = rt.at(rt.get(S_682, "towns"), rt.get(o_689, "t"));
				Object z_692 = rt.get(o_689, "z");
				Rt.drop(count658_154(e, o_689));
				Rt.drop(rt.set(o_689, "z", Rt.box(size618_147(e, rt.get(o_689, "c")))));
				if (!Rt.same(z_692, rt.get(o_689, "z"))) {
					Rt.drop(Rt.last(rt.set(t1075 = S_682, "v", Rt.box((t1076 = Rt.n(rt.get(t1075, "v"))) + 1)), t1076));
				}
				Object head_693 = (Rt.truthy((t1077 = alive81_19(e, rt.get(o_689, "a")))) ? t1077 : alive81_19(e, rt.get(o_689, "b")));
				Object where_694 = (Rt.truthy(rt.get(t_691, "end")) ? Rt.cat("where ", rt.get(t_691, "n"), " used to be") : Rt.cat("in ", rt.get(t_691, "n")));
				Object spot_695 = Rt.ob(H1078, rt.get(o_689, "x"), rt.get(o_689, "y"), Rt.arr(rt.get(t_691, "id")));
				if ((!(Rt.truthy(rt.get(o_689, "c"))) && !(Rt.truthy(head_693)))) {
					{
						Rt.drop(rt.m_splice(rt.get(q_683, "oaks"), Rt.box(rt.m_indexOf(rt.get(q_683, "oaks"), o_689)), Rt.box(1)));
						Rt.drop(Rt.last(rt.set(t1079 = S_682, "v", Rt.box((t1080 = Rt.n(rt.get(t1079, "v"))) + 1)), t1080));
						Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_17, "oakfall", Rt.box(30))) ? 2 : 1)), "life", Rt.cat("The oak ", rt.at(rt.get(o_689, "n"), 0), " and ", rt.at(rt.get(o_689, "n"), 1), " planted ", where_694, " came down in the night. ", rt.call(e.say_18, "oakfall", Rt.arr("There was nobody left to inherit it.", "It had outlived the whole family, and made very good benches.", "The family had already gone."))), rt.plus(rt.plus(rt.plus(rt.spread(Rt.ob(), spot_695), "ty", "oakfall"), "by", Rt.arr(rt.get(o_689, "e"), rt.get(o_689, "le"))), "w", "no living descendants"))));
						continue;
					}
				}
				for (It i697 = rt.iter(rt.get(o_689, "br")); i697.next(); ) {
					Object b_698 = i697.v;
					if ((!(Rt.truthy(rt.get(b_698, "c"))) && !(Rt.truthy(rt.get(b_698, "end"))))) {
						{
							Rt.drop(rt.set(b_698, "end", Y_684));
							Rt.drop(Rt.last(rt.set(t1081 = S_682, "v", Rt.box((t1082 = Rt.n(rt.get(t1081, "v"))) + 1)), t1082));
							if (Rt.truthy(rt.call(e.cool_17, "bough", Rt.box(8)))) {
								Rt.drop(rt.set(o_689, "le", rt.get(rt.callN(e.log_13, Rt.many(Rt.box(1), "life", Rt.cat("The oak ", rt.at(rt.get(o_689, "n"), 0), " and ", rt.at(rt.get(o_689, "n"), 1), " planted ", where_694, " dropped a branch. ", rt.call(e.say_18, "bough", Rt.arr(Rt.cat("There is nobody left on ", rt.get(b_698, "n"), "'s side."), Rt.cat("It was the one people called ", rt.get(b_698, "n"), "'s."), Rt.cat(rt.get(b_698, "n"), "'s line had ended, though the tree was not told.")))), rt.plus(rt.plus(rt.plus(rt.spread(Rt.ob(), spot_695), "ty", "bough"), "by", Rt.arr(rt.get(o_689, "e"))), "w", Rt.cat(rt.get(o_689, "c"), " living descendants")))), "id")));
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object load700_164(S7 e) {
		final Rt rt = e.rt;
		Object S_703 = rt.callM(e.k_8, "S");
		Object q_704 = P69_17(e);
		{
			final Object o705 = rt.get(S_703, "bl");
			for (String i705 : rt.keysIn(o705)) {
				if (!rt.still(o705, i705)) continue;
				Object i_706 = i705;
				{
					Object b_708 = rt.at(rt.get(S_703, "bl"), i_706);
					if ((Rt.is(rt.get(b_708, "k"), "house") && (rt.get(b_708, "lv") == Rt.U))) {
						{
							Rt.drop(rt.set(b_708, "lv", rt.call(e.clamp_28, Rt.box((Rt.nOr(rt.get(b_708, "z"), 1.0) - 1.0)), Rt.box(0), Rt.box(3))));
							Rt.drop(rt.set(b_708, "lc", Rt.box(0)));
							Rt.drop(rt.set(b_708, "need", ""));
						}
					}
				}
			}
		}
		for (It i710 = rt.iter(rt.values(rt.get(S_703, "towns"))); i710.next(); ) {
			S710 s710 = new S710(e);
			Rt.drop((s710.t_711 = i710.v));
			if ((((Rt.truthy(rt.get(s710.t_711, "end")) && !(rt.m_some(rt.get(q_704, "ruins"), new Fn(s710, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous712_165((S710) f, a)))))) && !(rt.m_some(rt.get(q_704, "strata"), new Fn(s710, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous716_165((S710) f, a)))))) && !(Rt.truthy(rt.get(s710.t_711, "sunk"))))) {
				{
					Rt.drop(rt.set(s710.t_711, "sunk", Rt.box(1)));
					Rt.drop(rt.m_push(rt.get(q_704, "ruins"), Rt.ob(H1083, rt.get(s710.t_711, "id"), rt.get(s710.t_711, "end"), Rt.arr())));
				}
			}
		}
		return Rt.U;
	}
	static boolean anonymous712_165(S710 e, Object p0) {
		final Rt rt = e.rt;
		Object r_715 = p0;
		return Rt.same(rt.get(r_715, "id"), rt.get(e.t_711, "id"));
	}
	static boolean anonymous716_165(S710 e, Object p0) {
		final Rt rt = e.rt;
		Object s_719 = p0;
		return Rt.same(rt.get(s_719, "id"), rt.get(e.t_711, "id"));
	}
	static Object month721_166(S7 e) {
		final Rt rt = e.rt;
		Rt.drop(greet493_118(e));
		Rt.drop(moods256_42(e));
		return Rt.U;
	}
	static Object year724_167(S7 e) {
		final Rt rt = e.rt;
		Object t1084 = Rt.U;
		Object S_727 = rt.callM(e.k_8, "S");
		Object by_728 = Rt.ob();
		for (It i729 = rt.iter(rt.get(S_727, "people")); i729.next(); ) {
			Object p_730 = i729.v;
			if (!(Rt.truthy(rt.get(p_730, "gone")))) {
				Rt.drop(rt.m_push(rt.put(by_728, rt.get(p_730, "town"), (Rt.truthy((t1084 = rt.at(by_728, rt.get(p_730, "town")))) ? t1084 : Rt.arr())), p_730));
			}
		}
		Rt.drop(sink431_105(e));
		for (It i731 = rt.iter(rt.get(S_727, "tl")); i731.next(); ) {
			Object t_732 = i731.v;
			if (((Rt.n(rt.get(t_732, "pop")) >= 20.0) && Rt.truthy(rt.at(by_728, rt.get(t_732, "id"))))) {
				{
					Rt.drop(rt.call(e.seedAt_23, rt.get(t_732, "u"), rt.get(S_727, "m"), Rt.box(102)));
					if (Rt.truthy(rt.call(e.has_10, Rt.box(0.03)))) {
						Rt.drop(moodStart230_37(e, t_732, rt.at(by_728, rt.get(t_732, "id"))));
					}
				}
			}
		}
		Rt.drop(houses289_63(e, by_728));
		Rt.drop(golems339_83(e));
		Rt.drop(forests376_93(e));
		Rt.drop(dig451_111(e, by_728));
		Rt.drop(books541_135(e, by_728));
		Rt.drop(oaks678_155(e, by_728));
		return Rt.U;
	}
	static Object built734_172(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object b_737 = p0;
		if (Rt.is(rt.get(b_737, "k"), "house")) {
			{
				Rt.drop(rt.set(b_737, "lv", rt.call(e.clamp_28, Rt.box((Rt.nOr(rt.get(b_737, "z"), 1.0) - 1.0)), Rt.box(0), Rt.box(3))));
				Rt.drop(rt.set(b_737, "lc", Rt.box(0)));
				Rt.drop(rt.set(b_737, "need", ""));
			}
		}
		return Rt.U;
	}
	static Object born739_173(S7 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t1085 = Rt.U; Object t1086 = Rt.U;
		Object b_742 = p0;
		Object m_743 = p1;
		Object fa_744 = p2;
		if ((Rt.truthy(rt.get(m_743, "oa")) || Rt.truthy(rt.get(fa_744, "oa")))) {
			{
				S745 s745 = new S745(e);
				Object x_746 = (Rt.truthy((t1085 = rt.get(m_743, "oa"))) ? t1085 : Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0)));
				s745.y_747 = (Rt.truthy((t1086 = rt.get(fa_744, "oa"))) ? t1086 : Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0)));
				Rt.drop(rt.set(b_742, "oa", rt.m_map(x_746, new Fn(s745, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous748_173((S745) f, a, b))))));
			}
		}
		for (It i753 = rt.iter(rt.get(P69_17(e), "oaks")); i753.next(); ) {
			Object o_754 = i753.v;
			if ((((Rt.same(rt.get(o_754, "a"), rt.get(m_743, "id")) || Rt.same(rt.get(o_754, "b"), rt.get(m_743, "id"))) || Rt.same(rt.get(o_754, "a"), rt.get(fa_744, "id"))) || Rt.same(rt.get(o_754, "b"), rt.get(fa_744, "id")))) {
				Rt.drop(mark586_144(e, b_742, rt.get(o_754, "s"), bough593_145(e, o_754, b_742)));
			}
		}
		return Rt.U;
	}
	static int anonymous748_173(S745 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object v_751 = p0;
		Object j_752 = p1;
		return (Rt.i32(Rt.n(v_751)) | Rt.i32(rt.nat(e.y_747, j_752)));
	}
	static Object died755_174(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1087 = Rt.U;
		Object p_758 = p0;
		Object t_759 = p1;
		if ((Rt.truthy(rt.get(p_758, "note")) && Rt.truthy(t_759))) {
			{
				Rt.drop(rt.set(t_759, "nm", (Rt.truthy((t1087 = rt.get(t_759, "nm"))) ? t1087 : Rt.arr())));
				if ((rt.nlen(rt.get(t_759, "nm")) < 5.0)) {
					Rt.drop(rt.m_push(rt.get(t_759, "nm"), rt.get(p_758, "n")));
				} else {
					Rt.drop(rt.put(rt.get(t_759, "nm"), (Rt.n(rt.get(p_758, "id")) % 5.0), rt.get(p_758, "n")));
				}
			}
		}
		return Rt.U;
	}
	static Object townStart761_175(S7 e, Object p0) {
		final Rt rt = e.rt;
		S763 s763 = new S763(e);
		s763.t_764 = p0;
		s763.S_765 = rt.callM(e.k_8, "S");
		Object q_766 = P69_17(e);
		Object s_767 = rt.m_sort(rt.m_filter(rt.get(q_766, "strata"), new Fn(s763, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous772_176((S763) f, a)))), new Fn(s763, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous776_176((S763) f, a, b))));
		Object g_768 = rt.at(rt.m_filter(rt.get(q_766, "golems"), new Fn(s763, "anonymous", 1, (f, n, a, b, c, r) -> anonymous781_176((S763) f, a))), 0);
		for (It i785 = rt.iter(s_767); i785.next(); ) {
			Object l_786 = i785.v;
			Rt.drop(addLayer414_104(e, s763.t_764, l_786));
		}
		Object o_769 = (Rt.truthy(rt.at(s_767, 0)) ? rt.at(rt.get(s763.S_765, "towns"), rt.get(rt.at(s_767, 0), "id")) : (Object) null);
		Object a_770 = Rt.ob(H1088, rt.get(s763.t_764, "id"), (Rt.truthy(o_769) ? rt.get(o_769, "id") : (Rt.truthy(g_768) ? rt.get(g_768, "t") : Rt.box(0))), (Rt.truthy(g_768) ? rt.get(g_768, "id") : Rt.box(0)), Rt.box((Rt.truthy(g_768) ? Math.max(1.0, (Rt.n(rt.call(e.year_19)) - Rt.n(rt.get(g_768, "alone")))) : 0.0)));
		Object src_771 = (Rt.truthy(g_768) ? rt.at(rt.get(s763.S_765, "towns"), rt.get(g_768, "t")) : o_769);
		if ((Rt.truthy(src_771) && (Rt.truthy(g_768) || Rt.truthy(rt.call(e.has_10, Rt.box(0.5)))))) {
			{
				S787 s787 = new S787(s763);
				s787.base_788 = rt.m_replace(rt.get(src_771, "n"), rt.pattern(R1, "^(New|Upper|Little|Old) ", ""), "");
				Object nm_789 = rt.m_find(rt.m_map(Rt.arr("New", "Upper", "Little", "Old"), new Fn(s787, "anonymous", 1, (f, n, a, b, c, r) -> anonymous790_177((S787) f, a))), new Fn(s787, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous794_177((S787) f, a))));
				if (Rt.truthy(nm_789)) {
					{
						Rt.drop(rt.set(s763.t_764, "n", nm_789));
						Rt.drop(rt.set(s763.t_764, "named", rt.get(src_771, "id")));
					}
				}
			}
		}
		if (Rt.truthy(g_768)) {
			{
				Rt.drop(rt.set(g_768, "t", rt.get(s763.t_764, "id")));
				Rt.drop(rt.set(g_768, "alone", Rt.box(0)));
				Rt.drop(rt.set(s763.t_764, "gol", Rt.add(rt.call(e.year_19), Rt.box(30))));
			}
		}
		Rt.drop(rt.m_push(rt.get(q_766, "q"), a_770));
		return Rt.U;
	}
	static boolean anonymous772_176(S763 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object s_775 = p0;
		return (Rt.n(rt.call(u7.dist_22, s_775, e.t_764)) <= 8.0);
	}
	static double anonymous776_176(S763 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object a_779 = p0;
		Object b_780 = p1;
		return (Rt.n(rt.call(u7.dist_22, a_779, e.t_764)) - Rt.n(rt.call(u7.dist_22, b_780, e.t_764)));
	}
	static Object anonymous781_176(S763 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t1089 = Rt.U;
		Object g_784 = p0;
		return (Rt.truthy((t1089 = rt.get(g_784, "alone"))) ? Rt.box((Rt.n(rt.call(u7.dist_22, g_784, e.t_764)) <= 12.0)) : t1089);
	}
	static Object anonymous790_177(S787 e, Object p0) {
		final Rt rt = e.rt;
		Object w_793 = p0;
		return Rt.cat(w_793, " ", e.base_788);
	}
	static boolean anonymous794_177(S787 e, Object p0) {
		final Rt rt = e.rt;
		final S763 u763 = e.up;
		S796 s796 = new S796(e);
		s796.n_797 = p0;
		return !(rt.m_some(rt.values(rt.get(u763.S_765, "towns")), new Fn(s796, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous798_177((S796) f, a)))));
	}
	static boolean anonymous798_177(S796 e, Object p0) {
		final Rt rt = e.rt;
		Object u_801 = p0;
		return Rt.same(rt.get(u_801, "n"), e.n_797);
	}
	static Object townEnd804_180(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t1090 = Rt.U;
		Object t_807 = p0;
		Object S_808 = rt.callM(e.k_8, "S");
		Object q_809 = P69_17(e);
		Object Y_810 = rt.call(e.year_19);
		Object who_811 = rt.m_slice(rt.m_filter(rt.more(Rt.arr(), rt.make("Set", rt.more(new Arr(Rt.many(name85_19(e, rt.get(t_807, "lastld"))), 1), (Rt.truthy((t1090 = rt.get(t_807, "nm"))) ? t1090 : Rt.arr())))), rt.glob("Boolean")), Rt.box(0), Rt.box(5));
		Rt.drop(rt.set(t_807, "sunk", Rt.box(1)));
		Rt.drop(rt.m_push(rt.get(q_809, "ruins"), Rt.ob(H1083, rt.get(t_807, "id"), Y_810, who_811)));
		if (Rt.truthy(rt.get(t_807, "bk"))) {
			{
				Rt.drop(rt.m_push(rt.get(q_809, "books"), Rt.ob(H1092, rt.get(t_807, "id"), rt.get(t_807, "n"), rt.get(t_807, "x"), rt.get(t_807, "y"), rt.get(rt.get(t_807, "bk"), "k"), rt.get(rt.get(t_807, "bk"), "f"), rt.get(rt.get(t_807, "bk"), "y"), Y_810)));
				if ((rt.nlen(rt.get(q_809, "books")) > 24.0)) {
					Rt.drop(rt.m_shift(rt.get(q_809, "books")));
				}
			}
		}
		for (It i813 = rt.iter(rt.get(q_809, "golems")); i813.next(); ) {
			Object g_814 = i813.v;
			if ((Rt.same(rt.get(g_814, "t"), rt.get(t_807, "id")) && !(Rt.truthy(rt.get(g_814, "alone"))))) {
				{
					Rt.drop(rt.set(g_814, "alone", Y_810));
					Rt.drop(rt.callN(e.log_13, Rt.many(Rt.box(2), "town", Rt.cat(rt.get(g_814, "n"), " the golem did not leave ", rt.get(t_807, "n"), " with the others. ", rt.call(e.say_18, "stay", Rt.arr("It is still doing its rounds.", "Somebody explained it twice.", "It was last seen watering a window box."))), Rt.ob(H1093, rt.get(g_814, "x"), rt.get(g_814, "y"), Rt.arr(rt.get(t_807, "id")), "golemstay", Rt.arr(rt.get(g_814, "e"))))));
				}
			}
		}
		return Rt.U;
	}
	static Object opinion816_185(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1094 = Rt.U;
		Object v_819 = p0;
		Object p_820 = Rt.U;
		Object o_821 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t1094 = p1), (p_820 = rt.get(t1094, "p"))), (o_821 = rt.get(t1094, "o"))), t1094));
		Object m_822 = rt.get(rt.callM(e.k_8, "S"), "m");
		return ((Rt.gt(rt.get(p_820, "sulk"), m_822) || Rt.gt(rt.get(o_821, "sulk"), m_822)) ? Rt.box((Rt.n(v_819) - 3.0)) : v_819);
	}
	static Object discover823_186(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1095 = Rt.U;
		Object v_826 = p0;
		Object p_827 = Rt.U;
		Object t_828 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t1095 = p1), (p_827 = rt.get(t1095, "p"))), (t_828 = rt.get(t1095, "t"))), t1095));
		if (Rt.gt(rt.get(t_828, "gold"), rt.call(e.year_19))) {
			Rt.drop((v_826 = Rt.box((Rt.n(v_826) * 1.7))));
		}
		return (Rt.gt(rt.get(p_827, "sulk"), rt.get(rt.callM(e.k_8, "S"), "m")) ? Rt.box((Rt.n(v_826) * 0.2)) : v_826);
	}
	static Object crop829_187(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1096 = Rt.U;
		Object v_832 = p0;
		Object t_833 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t1096 = p1), (t_833 = rt.get(t1096, "t"))), t1096));
		return (Rt.gt(rt.get(t_833, "gold"), rt.call(e.year_19)) ? Rt.box((Rt.n(v_832) * 1.06)) : v_832);
	}
	static Object wood834_187(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1097 = Rt.U;
		Object v_837 = p0;
		Object t_838 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t1097 = p1), (t_838 = rt.get(t1097, "t"))), t1097));
		return (Rt.gt(rt.get(t_838, "gold"), rt.call(e.year_19)) ? Rt.box((Rt.n(v_837) * 1.12)) : v_837);
	}
	static Object stone839_187(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1098 = Rt.U;
		Object v_842 = p0;
		Object t_843 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t1098 = p1), (t_843 = rt.get(t1098, "t"))), t1098));
		return (Rt.gt(rt.get(t_843, "gold"), rt.call(e.year_19)) ? Rt.box((Rt.n(v_842) * 1.12)) : v_842);
	}
	static Object loyalty844_188(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1099 = Rt.U;
		Object why_847 = p0;
		Object t_848 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t1099 = p1), (t_848 = rt.get(t1099, "t"))), t1099));
		if (Rt.gt(rt.get(t_848, "gol"), rt.call(e.year_19))) {
			Rt.drop(rt.set(why_847, "the golem that waited", Rt.box(1.5)));
		}
		return why_847;
	}
	static Object free849_189(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1100 = Rt.U; Object t1101 = Rt.U;
		Object v_852 = p0;
		Object i_853 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t1100 = p1), (i_853 = rt.get(t1100, "i"))), t1100));
		return (Rt.truthy((t1101 = v_852)) ? Rt.box(!(marked91_20(e, i_853))) : t1101);
	}
	static Object site854_190(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1102 = Rt.U;
		S856 s856 = new S856(e);
		Object v_857 = p0;
		Rt.drop(Rt.last(Rt.last(Rt.last((t1102 = p1), (s856.x_858 = rt.get(t1102, "x"))), (s856.y_859 = rt.get(t1102, "y"))), t1102));
		Object q_860 = P69_17(e);
		if (rt.m_some(rt.get(q_860, "golems"), new Fn(s856, "anonymous", 1, (f, n, a, b, c, r) -> anonymous861_190((S856) f, a)))) {
			return Rt.add(v_857, Rt.box(40));
		}
		return (rt.m_some(rt.get(q_860, "strata"), new Fn(s856, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous865_190((S856) f, a)))) ? Rt.add(v_857, Rt.box(16)) : v_857);
	}
	static Object anonymous861_190(S856 e, Object p0) {
		final Rt rt = e.rt;
		Object t1103 = Rt.U;
		Object g_864 = p0;
		return (Rt.truthy((t1103 = rt.get(g_864, "alone"))) ? Rt.box((Num.hypot((Rt.n(rt.get(g_864, "x")) - Rt.n(e.x_858)), (Rt.n(rt.get(g_864, "y")) - Rt.n(e.y_859))) < 9.0)) : t1103);
	}
	static boolean anonymous865_190(S856 e, Object p0) {
		final Rt rt = e.rt;
		Object s_868 = p0;
		return (Num.hypot((Rt.n(rt.get(s_868, "x")) - Rt.n(e.x_858)), (Rt.n(rt.get(s_868, "y")) - Rt.n(e.y_859))) < 6.0);
	}
	static Object person869_193(S7 e, Object p0) {
		final Rt rt = e.rt;
		boolean t1104 = false; Object t1105 = Rt.U; Object t1106 = Rt.U;
		S871 s871 = new S871(e);
		s871.p_872 = p0;
		Object S_873 = rt.callM(e.k_8, "S");
		Object R_874 = Rt.arr();
		Object q_875 = P69_17(e);
		s871.m_876 = rt.m_find(rt.get(q_875, "moods"), new Fn(s871, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous879_193((S871) f, a))));
		if (Rt.truthy(s871.m_876)) {
			Rt.drop(rt.m_push(R_874, Rt.arr("Strange mood", Rt.cat("wants ", list77_18(e, rt.m_map(rt.m_filter(rt.get(s871.m_876, "need"), new Fn(s871, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous883_193((S871) f, a)))), new Fn(s871, "anonymous", 1, (f, n, a, b, c, r) -> anonymous887_193((S871) f, a))))))));
		}
		if (Rt.gt(rt.get(s871.p_872, "sulk"), rt.get(S_873, "m"))) {
			Rt.drop(rt.m_push(R_874, Rt.arr("Sulking", Rt.cat("for another ", rt.call(e.yrs_21, Rt.box(Math.ceil(((Rt.n(rt.get(s871.p_872, "sulk")) - Rt.n(rt.get(S_873, "m"))) / 12.0))))))));
		}
		Object b_877 = ((t1104 = (Rt.n(rt.get(s871.p_872, "h")) >= 0.0)) ? rt.at(rt.get(S_873, "bl"), rt.get(s871.p_872, "h")) : Rt.box(t1104));
		if (((Rt.truthy(b_877) && Rt.is(rt.get(b_877, "k"), "house")) && (rt.get(b_877, "lv") != Rt.U))) {
			Rt.drop(rt.m_push(R_874, Rt.arr("Home", Rt.cat(an73_18(e, rt.at(e.LV_29, rt.get(b_877, "lv"))), (Rt.truthy(rt.get(b_877, "need")) ? Rt.cat(", which needs ", rt.get(b_877, "need")) : "")))));
		}
		Object mine_878 = (Rt.truthy((t1105 = rt.at(rt.m_filter(rt.get(q_875, "oaks"), new Fn(s871, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous891_194((S871) f, a)))), 0))) ? t1105 : (Rt.truthy((t1106 = rt.get(s871.p_872, "oa"))) ? rt.at(rt.m_sort(rt.m_filter(rt.get(q_875, "oaks"), new Fn(s871, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous895_194((S871) f, a)))), new Fn(s871, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous903_194((S871) f, a, b)))), 0) : t1106));
		if (Rt.truthy(mine_878)) {
			Rt.drop(rt.m_push(R_874, Rt.arr("Family oak", ((Rt.same(rt.get(mine_878, "a"), rt.get(s871.p_872, "id")) || Rt.same(rt.get(mine_878, "b"), rt.get(s871.p_872, "id"))) ? Rt.cat("planted it in year ", rt.get(mine_878, "y")) : Rt.cat("the one {p:", rt.get(mine_878, "a"), "} and {p:", rt.get(mine_878, "b"), "} planted in {t:", rt.get(mine_878, "t"), "}")))));
		}
		return R_874;
	}
	static boolean anonymous879_193(S871 e, Object p0) {
		final Rt rt = e.rt;
		Object m_882 = p0;
		return Rt.same(rt.get(m_882, "p"), rt.get(e.p_872, "id"));
	}
	static boolean anonymous883_193(S871 e, Object p0) {
		final Rt rt = e.rt;
		Object i_886 = p0;
		return !(rt.m_includes(rt.get(e.m_876, "got"), i_886));
	}
	static Object anonymous887_193(S871 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object i_890 = p0;
		return rt.at(rt.at(u7.ODDS_46, i_890), 0);
	}
	static boolean anonymous891_194(S871 e, Object p0) {
		final Rt rt = e.rt;
		Object o_894 = p0;
		return (Rt.same(rt.get(o_894, "a"), rt.get(e.p_872, "id")) || Rt.same(rt.get(o_894, "b"), rt.get(e.p_872, "id")));
	}
	static boolean anonymous895_194(S871 e, Object p0) {
		final Rt rt = e.rt;
		S897 s897 = new S897(e);
		s897.o_898 = p0;
		return rt.m_some(rt.get(e.p_872, "oa"), new Fn(s897, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous899_194((S897) f, a))));
	}
	static int anonymous899_194(S897 e, Object p0) {
		final Rt rt = e.rt;
		Object v_902 = p0;
		return (Rt.i32(Rt.n(v_902)) & (1 << Rt.i32(Rt.n(rt.get(e.o_898, "s")))));
	}
	static double anonymous903_194(S871 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_906 = p0;
		Object b_907 = p1;
		return (Rt.n(rt.get(a_906, "c")) - Rt.n(rt.get(b_907, "c")));
	}
	static Object town908_195(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t1107 = Rt.U; double t1108 = 0; Object t1109 = Rt.U; Object t1110 = Rt.U; Object t1111 = Rt.U;
		S910 s910 = new S910(e);
		s910.t_911 = p0;
		Object S_912 = rt.callM(e.k_8, "S");
		Object q_913 = P69_17(e);
		Object R_914 = Rt.arr();
		Object Y_915 = rt.call(e.year_19);
		Object n_916 = Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0));
		s910.need_917 = Rt.ob();
		if (!(Rt.truthy(rt.get(s910.t_911, "end")))) {
			{
				{
					final Object o922 = rt.get(S_912, "bl");
					for (String i922 : rt.keysIn(o922)) {
						if (!rt.still(o922, i922)) continue;
						Object i_923 = i922;
						{
							Object b_925 = rt.at(rt.get(S_912, "bl"), i_923);
							if (((Rt.same(rt.get(b_925, "t"), rt.get(s910.t_911, "id")) && Rt.is(rt.get(b_925, "k"), "house")) && !(Rt.truthy(rt.get(b_925, "ruin"))))) {
								{
									Rt.drop(Rt.last(Rt.box(rt.nput(t1107 = n_916, t1109 = (Rt.truthy((t1110 = rt.get(b_925, "lv"))) ? t1110 : Rt.box(0)), (t1108 = rt.nat(t1107, t1109)) + 1)), t1108));
									if (Rt.truthy(rt.get(b_925, "need"))) {
										Rt.drop(rt.put(s910.need_917, rt.get(b_925, "need"), Rt.add((Rt.truthy((t1111 = rt.at(s910.need_917, rt.get(b_925, "need")))) ? t1111 : Rt.box(0)), Rt.box(1))));
									}
								}
							}
						}
					}
				}
				Object w_921 = rt.at(rt.m_sort(rt.keys(s910.need_917), new Fn(s910, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous927_195((S910) f, a, b)))), 0);
				if (rt.m_some(n_916, rt.glob("Boolean"))) {
					Rt.drop(rt.m_push(R_914, Rt.arr("Homes", rt.m_join(rt.m_filter(rt.m_map(n_916, new Fn(s910, "anonymous", 2, (f, n, a, b, c, r) -> anonymous932_195((S910) f, a, b))), rt.glob("Boolean")), ", "))));
				}
				if (Rt.truthy(w_921)) {
					Rt.drop(rt.m_push(R_914, Rt.arr("Homes want", w_921)));
				}
			}
		}
		if (Rt.gt(rt.get(s910.t_911, "gold"), Y_915)) {
			Rt.drop(rt.m_push(R_914, Rt.arr("Golden years", Rt.cat("until year ", rt.get(s910.t_911, "gold"), ", thanks to the book of ", rt.get(s910.t_911, "gb")))));
		}
		Object g_918 = rt.m_find(rt.get(q_913, "golems"), new Fn(s910, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous937_196((S910) f, a))));
		if (Rt.truthy(g_918)) {
			Rt.drop(rt.m_push(R_914, Rt.arr("Golem", (Rt.truthy(rt.get(g_918, "alone")) ? Rt.cat(rt.get(g_918, "n"), ", alone since year ", rt.get(g_918, "alone")) : Rt.cat(rt.get(g_918, "n"), ", built by ", rt.get(g_918, "by"), " in year ", rt.get(g_918, "y0"))))));
		}
		if (Rt.truthy(rt.get(s910.t_911, "layers"))) {
			Rt.drop(rt.m_push(R_914, Rt.arr("Underneath", rt.m_join(rt.m_map(rt.get(s910.t_911, "layers"), new Fn(s910, "anonymous", 1, (f, n, a, b, c, r) -> anonymous941_196((S910) f, a))), ", "))));
		}
		Object o_919 = rt.at(rt.m_filter(rt.get(q_913, "oaks"), new Fn(s910, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous945_197((S910) f, a)))), 0);
		if (Rt.truthy(o_919)) {
			Rt.drop(rt.m_push(R_914, Rt.arr("Family oak", Rt.cat(rt.at(rt.get(o_919, "n"), 0), " and ", rt.at(rt.get(o_919, "n"), 1), "'s, ", rt.get(o_919, "c"), " living descendant", (Rt.same(rt.get(o_919, "c"), 1) ? "" : "s")))));
		}
		if ((Rt.truthy(rt.get(s910.t_911, "bk")) && !(Rt.truthy(rt.get(s910.t_911, "end"))))) {
			Rt.drop(rt.m_push(R_914, Rt.arr("Book of the town", Rt.cat("kept since year ", rt.get(rt.get(s910.t_911, "bk"), "y")))));
		}
		return R_914;
	}
	static double anonymous927_195(S910 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_930 = p0;
		Object b_931 = p1;
		return (rt.nat(e.need_917, b_931) - rt.nat(e.need_917, a_930));
	}
	static Object anonymous932_195(S910 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object c_935 = p0;
		Object j_936 = p1;
		return (Rt.truthy(c_935) ? Rt.cat(c_935, " ", rt.at(u7.LV_29, j_936), ((Rt.n(c_935) > 1.0) ? "s" : "")) : "");
	}
	static boolean anonymous937_196(S910 e, Object p0) {
		final Rt rt = e.rt;
		Object g_940 = p0;
		return Rt.same(rt.get(g_940, "t"), rt.get(e.t_911, "id"));
	}
	static Object anonymous941_196(S910 e, Object p0) {
		final Rt rt = e.rt;
		Object l_944 = p0;
		return Rt.cat("{t:", rt.get(l_944, "id"), "} (years ", rt.get(l_944, "y0"), " to ", rt.get(l_944, "y1"), ")");
	}
	static boolean anonymous945_197(S910 e, Object p0) {
		final Rt rt = e.rt;
		Object o_948 = p0;
		return Rt.same(rt.get(o_948, "t"), rt.get(e.t_911, "id"));
	}
	static Object clan949_198(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object c_952 = p0;
		return (Rt.truthy(rt.get(c_952, "planted")) ? Rt.arr(Rt.arr("Their tree", Rt.cat(rt.at(e.TREES_30, treeOf368_92(e, c_952)), ", ", rt.get(c_952, "planted"), " planted"))) : Rt.arr());
	}
	static Object world953_199(S7 e) {
		final Rt rt = e.rt;
		Object q_956 = P69_17(e);
		Object R_957 = Rt.arr();
		Object lone_958 = rt.len(rt.m_filter(rt.get(q_956, "golems"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous959_199((S7) f, a))));
		if (Rt.truthy(rt.len(rt.get(q_956, "golems")))) {
			Rt.drop(rt.m_push(R_957, Rt.arr("Golems", Rt.cat(rt.len(rt.get(q_956, "golems")), (Rt.truthy(lone_958) ? Rt.cat(", ", lone_958, " of them alone") : "")))));
		}
		if (Rt.truthy(rt.len(rt.get(q_956, "oaks")))) {
			Rt.drop(rt.m_push(R_957, Rt.arr("Family oaks", Rt.str(rt.len(rt.get(q_956, "oaks"))))));
		}
		if (Rt.truthy(rt.len(rt.get(q_956, "strata")))) {
			Rt.drop(rt.m_push(R_957, Rt.arr("Towns under the grass", Rt.str(rt.len(rt.get(q_956, "strata"))))));
		}
		if (Rt.truthy(rt.len(rt.get(q_956, "books")))) {
			Rt.drop(rt.m_push(R_957, Rt.arr("Books still buried", Rt.str(rt.len(rt.get(q_956, "books"))))));
		}
		return R_957;
	}
	static Object anonymous959_199(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object g_962 = p0;
		return rt.get(g_962, "alone");
	}
	static Object house963_200(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object b_966 = p0;
		return ((rt.get(b_966, "lv") == Rt.U) ? Rt.arr() : rt.more(new Arr(Rt.many(Rt.arr("Home", rt.at(e.LV_29, rt.get(b_966, "lv")))), 1), (Rt.truthy(rt.get(b_966, "need")) ? Rt.arr(Rt.arr("Needs", rt.get(b_966, "need"))) : Rt.arr())));
	}
}
