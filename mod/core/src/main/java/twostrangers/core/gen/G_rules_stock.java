// Made by mod/core/tools/aot.js from src/rules/stock.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_rules_stock {
	public static final String FROM = "src/rules/stock.js", HASH = "3b6180a526e797f2";
	static final Shape H705 = Rt.shape("mushrooms", "cellar", "choir", "school", "baths");
	static final Shape H706 = Rt.shape("dug", "cut", "vein", "chests", "mine", "mark", "sites", "load", "gather", "townEnd", "year", "f", "info");
	static final Shape H707 = Rt.shape("wood", "stone", "iron", "diamond", "birth", "approval", "relation", "free", "site");
	static final Shape H708 = Rt.shape("town", "world");
	static final Shape H710 = Rt.shape("w", "q", "v", "t", "nf");
	static final Shape H712 = Rt.shape("c", "s", "wi", "si", "o", "f");
	static final Shape H719 = Rt.shape("tree", "rock", "ore", "spare");
	static final Shape H737 = Rt.shape("x", "z");
	static final Shape H739 = Rt.shape("ty", "by", "w");
	static final Shape H743 = Rt.shape("ty", "P", "by", "w");
	static final Shape H766 = Rt.shape("ty", "T", "by", "w");
	static final Shape H773 = Rt.shape("ty", "T", "C", "by", "w");
	static final Shape H777 = Rt.shape("ty", "T", "P", "by", "w");
	static final Shape H784 = Rt.shape("c", "s", "o");
	static final Shape H791 = Rt.shape("bells", "beds", "cheese", "boats", "song", "iron", "diamond", "wood", "stone", "food");
	static final Shape H794 = Rt.shape("id", "n", "c", "g");
	static final Shape H798 = Rt.shape("k", "dug", "left", "y", "end", "found", "shaft");
	static final Shape H802 = Rt.shape("wood", "stone", "ore");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S7 extends Frame { final S2 up; Object k_8 = Rt.U; Object pick_9 = Rt.U; Object has_10 = Rt.U; Object log_11 = Rt.U; Object at_12 = Rt.U; Object because_13 = Rt.U; Object life_14 = Rt.U; Object cool_15 = Rt.U; Object say_16 = Rt.U; Object year_17 = Rt.U; Object age_18 = Rt.U; Object yrs_19 = Rt.U; Object dist_20 = Rt.U; Object seedAt_21 = Rt.U; Object mix_22 = Rt.U; Object work_23 = Rt.U; Object clamp_24 = Rt.U; Object W_25 = Rt.U; Object H_26 = Rt.U; Object N_27 = Rt.U; int TREE_28; int ROCK_29; int MAXFOUND_30; Object REACH_31 = Rt.U; Object IRON_32 = Rt.U; Object GEM_33 = Rt.U; Object ck_42 = Rt.U; Object cm_43 = Rt.U; Object C_44 = Rt.U; Object USES_60 = Rt.U; Object LOG_64 = Rt.U; Object FOOD_65 = Rt.U; Object dug_67 = Rt.U; S7(S2 up) { super(up.rt); this.up = up; } }
	static final class S86 extends Frame { final S7 up; Object S_88 = Rt.U; S86(S7 up) { super(up.rt); this.up = up; } }
	static final class S138 extends Frame { final S7 up; Object t_139 = Rt.U; S138(S7 up) { super(up.rt); this.up = up; } }
	static final class S157 extends Frame { final S7 up; Object t_158 = Rt.U; Object kind_159 = Rt.U; S157(S7 up) { super(up.rt); this.up = up; } }
	static final class S166 extends Frame { final S7 up; Object kind_168 = Rt.U; S166(S7 up) { super(up.rt); this.up = up; } }
	static final class S178 extends Frame { final S7 up; Object t_179 = Rt.U; Object had_180 = Rt.U; Object S_182 = Rt.U; Object d_183 = Rt.U; Object r_184 = Rt.U; Object m_185 = Rt.U; Object Y_186 = Rt.U; double need_189; double st_192; S178(S7 up) { super(up.rt); this.up = up; } }
	static final class S213 extends Frame { final S178 up; double lim_214; S213(S178 up) { super(up.rt); this.up = up; } }
	static final class S273 extends Frame { final S7 up; Object f_275 = Rt.U; S273(S7 up) { super(up.rt); this.up = up; } }
	static final class S321 extends Frame { final S7 up; Object t_322 = Rt.U; Object r_323 = Rt.U; Object S_325 = Rt.U; Object d_326 = Rt.U; Object ter_327 = Rt.U; Object Y_328 = Rt.U; Object m_329 = Rt.U; S321(S7 up) { super(up.rt); this.up = up; } }
	static final class S349 extends Frame { final S321 up; Object kind_350 = Rt.U; S349(S321 up) { super(up.rt); this.up = up; } }
	static final class S376 extends Frame { final S7 up; Object t_377 = Rt.U; Object r_378 = Rt.U; Object S_380 = Rt.U; Object Y_381 = Rt.U; boolean none_382; double age0_384; S376(S7 up) { super(up.rt); this.up = up; } }
	static final class S468 extends Frame { final S7 up; Object t_469 = Rt.U; Object S_471 = Rt.U; Object o_472 = Rt.U; Object r_473 = Rt.U; S468(S7 up) { super(up.rt); this.up = up; } }
	static final class S508 extends Frame { final S468 up; Object id_509 = Rt.U; S508(S468 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			Object Sim_4 = (!Rt.is(rt.typeofGlob("module"), "undefined") ? rt.call(rt.glob("require"), "./sim.js") : rt.get(rt.glob("window"), "Sim"));
			Rt.drop(rt.callM(Sim_4, "use", "stock", new Fn(s2, "anonymous", 1, (f, n, a, b, c, r) -> anonymous5_17((S2) f, a))));
		}
		return Rt.U;
	}
	static Object anonymous5_17(S2 e, Object p0) {
		final Rt rt = e.rt;
		Object t704 = Rt.U;
		S7 s7 = new S7(e);
		s7.k_8 = p0;
		Object gather_52 = new Fn(s7, "gather", 2, (f, n, a, b, c, r) -> gather176_46((S7) f, a, b));
		Object chests_66 = new Fn(s7, "chests", 1, (f, n, a, b, c, r) -> chests466_128((S7) f, a));
		Object vein_69 = new Fn(s7, "vein", 1, (f, n, a, b, c, r) -> vein560_150((S7) f, a));
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t704 = s7.k_8), (s7.pick_9 = rt.get(t704, "pick"))), (s7.has_10 = rt.get(t704, "has"))), (s7.log_11 = rt.get(t704, "log"))), (s7.at_12 = rt.get(t704, "at"))), (s7.because_13 = rt.get(t704, "because"))), (s7.life_14 = rt.get(t704, "life"))), (s7.cool_15 = rt.get(t704, "cool"))), (s7.say_16 = rt.get(t704, "say"))), (s7.year_17 = rt.get(t704, "year"))), (s7.age_18 = rt.get(t704, "age"))), (s7.yrs_19 = rt.get(t704, "yrs"))), (s7.dist_20 = rt.get(t704, "dist"))), (s7.seedAt_21 = rt.get(t704, "seedAt"))), (s7.mix_22 = rt.get(t704, "mix"))), (s7.work_23 = rt.get(t704, "work"))), (s7.clamp_24 = rt.get(t704, "clamp"))), (s7.W_25 = rt.get(t704, "W"))), (s7.H_26 = rt.get(t704, "H"))), (s7.N_27 = rt.get(t704, "N"))), t704));
		s7.TREE_28 = 8;
		s7.ROCK_29 = 150;
		s7.MAXFOUND_30 = 220;
		s7.REACH_31 = Rt.arr(Rt.box(0), Rt.box(0.12), Rt.box(0.35), Rt.box(0.7), Rt.box(1), Rt.box(1));
		s7.IRON_32 = Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0.4), Rt.box(0.75), Rt.box(1), Rt.box(1));
		s7.GEM_33 = Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0.6), Rt.box(1), Rt.box(1));
		s7.ck_42 = (Object) null;
		s7.cm_43 = Rt.box((-1));
		s7.C_44 = (Object) null;
		s7.USES_60 = Rt.ob(H705, Rt.arr(Rt.str("have started growing mushrooms in the old mine. They like the dark, and never complain"), Rt.str("mushrooms grown in it")), Rt.arr(Rt.str("keep their turnips in the old mine. It is the best cellar anyone has ever had, and the furthest from the kitchen"), Rt.str("a very deep cellar")), Rt.arr(Rt.str("hold singing practice in the old mine. It sounds twice as good down there, and nobody above can hear it, which suits both sides"), Rt.str("singing practice")), Rt.arr(Rt.str("send the children to lessons in the old mine. Nobody can look out of the window"), Rt.str("lessons")), Rt.arr(Rt.str("have let the old mine fill with warm water, and call it the baths"), Rt.str("the baths")));
		s7.LOG_64 = Rt.arr(Rt.arr("oak", "Oak"), Rt.arr("oak", "Oak"), Rt.arr("birch", "Birch"), Rt.arr("spruce", "Spruce"), Rt.arr("cherry", "Cherry"), Rt.arr("acacia", "Acacia"), Rt.arr("dark_oak", "Dark oak"));
		s7.FOOD_65 = Rt.arr(Rt.arr("wheat", "Wheat", Rt.box(3)), Rt.arr("carrot", "Carrots", Rt.box(2)), Rt.arr("potato", "Potatoes", Rt.box(2)), Rt.arr("beetroot", "Beetroot", Rt.box(2)), Rt.arr("apple", "Apples", Rt.box(1.2)), Rt.arr("pumpkin", "Pumpkins", Rt.box(0.8)), Rt.arr("melon_slice", "Melon slices", Rt.box(0.7)), Rt.arr("cooked_mutton", "Mutton", Rt.box(1)), Rt.arr("cooked_chicken", "Chicken", Rt.box(1)), Rt.arr("egg", "Eggs", Rt.box(1)), Rt.arr("sweet_berries", "Sweet berries", Rt.box(0.6)), Rt.arr("honey_bottle", "Honey", Rt.box(0.3)));
		s7.dug_67 = new Fn(s7, "dug", 1, (f, n, a, b, c, r) -> Rt.box(dug549_149((S7) f, a)));
		Object cut_68 = new Fn(s7, "cut", 1, (f, n, a, b, c, r) -> Rt.box(cut556_149((S7) f, a)));
		return Rt.ob(H706, s7.dug_67, cut_68, vein_69, chests_66, new Fn(s7, "mine", 1, (f, n, a, b, c, r) -> mine575_153((S7) f, a)), new Fn(s7, "mark", 1, (f, n, a, b, c, r) -> Rt.box(mark579_154((S7) f, a))), new Fn(s7, "sites", 1, (f, n, a, b, c, r) -> sites586_155((S7) f, a)), new Fn(s7, "load", 0, (f, n, a, b, c, r) -> load591_156((S7) f)), gather_52, new Fn(s7, "townEnd", 1, (f, n, a, b, c, r) -> townEnd598_157((S7) f, a)), new Fn(s7, "year", 0, (f, n, a, b, c, r) -> year602_158((S7) f)), Rt.ob(H707, new Fn(s7, "wood", 2, (f, n, a, b, c, r) -> Rt.box(wood610_160((S7) f, a, b))), new Fn(s7, "stone", 2, (f, n, a, b, c, r) -> Rt.box(stone616_161((S7) f, a, b))), new Fn(s7, "iron", 2, (f, n, a, b, c, r) -> Rt.box(iron621_162((S7) f, a, b))), new Fn(s7, "diamond", 2, (f, n, a, b, c, r) -> Rt.box(diamond626_162((S7) f, a, b))), new Fn(s7, "birth", 2, (f, n, a, b, c, r) -> birth631_163((S7) f, a, b)), new Fn(s7, "approval", 2, (f, n, a, b, c, r) -> approval637_164((S7) f, a, b)), new Fn(s7, "relation", 2, (f, n, a, b, c, r) -> relation643_165((S7) f, a, b)), new Fn(s7, "free", 2, (f, n, a, b, c, r) -> free656_166((S7) f, a, b)), new Fn(s7, "site", 2, (f, n, a, b, c, r) -> site662_167((S7) f, a, b))), Rt.ob(H708, new Fn(s7, "town", 1, (f, n, a, b, c, r) -> town671_170((S7) f, a)), new Fn(s7, "world", 0, (f, n, a, b, c, r) -> world691_174((S7) f))));
	}
	static Object D71_21(S7 e) {
		final Rt rt = e.rt;
		Object t709 = Rt.U;
		Object S_74 = rt.callM(e.k_8, "S");
		return (Rt.truthy((t709 = rt.get(S_74, "stock"))) ? t709 : rt.set(S_74, "stock", Rt.ob(H710, Rt.ob(), Rt.ob(), Rt.ob(), Rt.ob(), Rt.box(0))));
	}
	static Object R75_22(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t711 = Rt.U;
		Object t_78 = p0;
		Object d_79 = D71_21(e);
		return (Rt.truthy((t711 = rt.at(rt.get(d_79, "t"), rt.get(t_78, "id")))) ? t711 : rt.put(rt.get(d_79, "t"), rt.get(t_78, "id"), Rt.ob(H712, Rt.box(1), Rt.box(0), Rt.box((-1)), Rt.box((-1)), Rt.arr(), Rt.box(1))));
	}
	static Object T80_23(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object id_83 = p0;
		return rt.at(rt.get(rt.callM(e.k_8, "S"), "towns"), id_83);
	}
	static Object still84_24(S7 e, Object p0) {
		final Rt rt = e.rt;
		S86 s86 = new S86(e);
		Object ids_87 = p0;
		s86.S_88 = rt.callM(e.k_8, "S");
		return rt.m_filter(ids_87, new Fn(s86, "anonymous", 1, (f, n, a, b, c, r) -> anonymous89_24((S86) f, a)));
	}
	static Object anonymous89_24(S86 e, Object p0) {
		final Rt rt = e.rt;
		Object t713 = Rt.U;
		Object id_92 = p0;
		return (Rt.truthy((t713 = id_92)) ? Rt.box((rt.at(rt.get(e.S_88, "evy"), id_92) != Rt.U)) : t713);
	}
	static Object GEMK93_25(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object kind_96 = p0;
		return (Rt.same(kind_96, 2) ? "diamond" : "iron");
	}
	static double size97_28(S7 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t714 = Rt.U;
		Object i_100 = p0;
		Object kind_101 = p1;
		Object found_102 = p2;
		double q_103 = ((Rt.u32(Rt.i32(Rt.n(rt.call(e.mix_22, i_100, Rt.box(611), (Rt.truthy((t714 = found_102)) ? t714 : Rt.box(0))))) >>> 0) % 1000.0) / 1000.0);
		return (Rt.same(kind_101, 2) ? (Rt.truthy(found_102) ? ((double) (5) + (q_103 * 9.0)) : ((double) (9) + (q_103 * 22.0))) : (Rt.truthy(found_102) ? ((double) (22) + (q_103 * 55.0)) : ((double) (45) + ((q_103 * q_103) * 190.0))));
	}
	static double left104_29(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t715 = Rt.U;
		Object i_107 = p0;
		Object v_108 = rt.at(rt.get(D71_21(e), "v"), i_107);
		Object kind_109 = rt.at(rt.get(rt.callM(e.k_8, "ter"), "ore"), i_107);
		return (size97_28(e, i_107, kind_109, (Rt.truthy((t715 = v_108)) ? rt.at(v_108, 3) : t715)) - (Rt.truthy(v_108) ? rt.nat(v_108, 0) : 0.0));
	}
	static double open110_30(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t716 = Rt.U;
		Object i_113 = p0;
		Object lv_114 = p1;
		Object v_115 = rt.at(rt.get(D71_21(e), "v"), i_113);
		Object kind_116 = rt.at(rt.get(rt.callM(e.k_8, "ter"), "ore"), i_113);
		if ((Rt.truthy(v_115) && Rt.truthy(rt.at(v_115, 2)))) {
			return 0.0;
		}
		double s_117 = size97_28(e, i_113, kind_116, (Rt.truthy((t716 = v_115)) ? rt.at(v_115, 3) : t716));
		Object r_118 = rt.at((Rt.same(kind_116, 2) ? e.GEM_33 : e.IRON_32), lv_114);
		return (Rt.truthy(r_118) ? Math.max(0.0, ((s_117 * Math.min(1.0, Rt.n(Rt.add(r_118, Rt.box(((Rt.truthy(v_115) && Rt.truthy(rt.at(v_115, 4))) ? 0.3 : 0.0)))))) - (Rt.truthy(v_115) ? rt.nat(v_115, 0) : 0.0))) : 0.0);
	}
	static Object land119_34(S7 e) {
		final Rt rt = e.rt;
		Object t717 = Rt.U; Object t718 = Rt.U; Object t720 = Rt.U;
		Object S_122 = rt.callM(e.k_8, "S");
		if (((Rt.same(e.ck_42, S_122) && Rt.same(e.cm_43, rt.get(S_122, "m"))) && Rt.truthy(e.C_44))) {
			return e.C_44;
		}
		e.ck_42 = S_122;
		e.cm_43 = rt.get(S_122, "m");
		e.C_44 = Rt.ob();
		Object own_123 = rt.callM(e.k_8, "own");
		Object ter_124 = rt.callM(e.k_8, "ter");
		Object P_125 = (Rt.truthy((t718 = (Rt.truthy((t717 = rt.get(S_122, "places"))) ? rt.get(rt.get(S_122, "places"), "trees") : t717))) ? t718 : Rt.ob());
		for (It i126 = rt.iter(rt.get(S_122, "tl")); i126.next(); ) {
			Object t_127 = i126.v;
			Rt.drop(rt.put(e.C_44, rt.get(t_127, "id"), Rt.ob(H719, Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr())));
		}
		{
			int i_129 = 0;
			for (; ((double) (i_129) < Rt.n(e.N_27)); Rt.drop((i_129++))) {
				{
					Object c_131 = (Rt.truthy((t720 = rt.at(own_123, i_129))) ? rt.at(e.C_44, rt.at(own_123, i_129)) : t720);
					if (!(Rt.truthy(c_131))) {
						continue;
					}
					if (Rt.truthy(rt.at(rt.get(ter_124, "ore"), i_129))) {
						Rt.drop(rt.m_push(rt.get(c_131, "ore"), Rt.box(i_129)));
					} else {
						if (Rt.same(rt.at(rt.get(ter_124, "type"), i_129), 5)) {
							Rt.drop(rt.m_push(rt.get(c_131, "rock"), Rt.box(i_129)));
						}
					}
					if ((Rt.same(rt.at(rt.get(ter_124, "type"), i_129), 6) && !(Rt.truthy(rt.at(rt.get(ter_124, "ore"), i_129))))) {
						Rt.drop(rt.m_push(rt.get(c_131, "spare"), Rt.box(i_129)));
					}
					if ((((Rt.truthy(rt.at(rt.get(ter_124, "tree"), i_129)) || Rt.truthy(rt.at(P_125, i_129))) && !(Rt.truthy(rt.at(rt.get(S_122, "bl"), i_129)))) && !(Rt.truthy(rt.at(rt.get(S_122, "rd"), i_129))))) {
						Rt.drop(rt.m_push(rt.get(c_131, "tree"), Rt.box(i_129)));
					}
				}
			}
		}
		return e.C_44;
	}
	static Object mine132_39(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t721 = Rt.U;
		Object t_135 = p0;
		return (Rt.truthy((t721 = rt.at(land119_34(e), rt.get(t_135, "id")))) ? t721 : Rt.ob(H719, Rt.arr(), Rt.arr(), Rt.arr(), Rt.arr()));
	}
	static Object near136_40(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S138 s138 = new S138(e);
		s138.t_139 = p0;
		Object a_140 = p1;
		return rt.m_sort(a_140, new Fn(s138, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous141_40((S138) f, a, b))));
	}
	static double anonymous141_40(S138 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		double t723 = 0;
		Object i_144 = p0;
		Object j_145 = p1;
		return (Rt.truthy((t723 = (far146_40(u7, e.t_139, i_144) - far146_40(u7, e.t_139, j_145)))) ? t723 : (Rt.n(i_144) - Rt.n(j_145)));
	}
	static double far146_40(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t_149 = p0;
		Object i_150 = p1;
		return Num.hypot(((Rt.n(i_150) % Rt.n(e.W_25)) - Rt.n(rt.get(t_149, "x"))), ((double) ((Rt.i32((Rt.n(i_150) / Rt.n(e.W_25))) | 0)) - Rt.n(rt.get(t_149, "y"))));
	}
	static double edge151_41(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_154 = p0;
		return (0.75 + (0.25 * Rt.n(rt.get(R75_22(e, t_154), "c"))));
	}
	static Object veins155_42(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S157 s157 = new S157(e);
		s157.t_158 = p0;
		s157.kind_159 = p1;
		return rt.m_filter(rt.get(mine132_39(e, s157.t_158), "ore"), new Fn(s157, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous160_42((S157) f, a))));
	}
	static boolean anonymous160_42(S157 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object i_163 = p0;
		return (Rt.same(rt.at(rt.get(rt.callM(u7.k_8, "ter"), "ore"), i_163), e.kind_159) && (open110_30(u7, i_163, rt.get(e.t_158, "tool")) > 0.0));
	}
	static double amount164_43(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S166 s166 = new S166(e);
		Object t_167 = p0;
		s166.kind_168 = p1;
		int lv_169 = (Rt.same(s166.kind_168, 2) ? 3 : 2);
		if ((Rt.n(rt.get(t_167, "tool")) < (double) (lv_169))) {
			return 0.0;
		}
		Object n_170 = rt.len(veins155_42(e, t_167, s166.kind_168));
		double all_171 = (rt.nlen(rt.m_filter(rt.get(mine132_39(e, t_167), "ore"), new Fn(s166, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous172_43((S166) f, a))))) - Rt.n(n_170));
		return ((Rt.same(s166.kind_168, 2) ? ((Rt.n(n_170) * 0.07) + (all_171 * 0.002)) : Math.min(2.0, ((Rt.n(n_170) * 0.3) + (all_171 * 0.01)))) * edge151_41(e, t_167));
	}
	static boolean anonymous172_43(S166 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object i_175 = p0;
		return Rt.same(rt.at(rt.get(rt.callM(u7.k_8, "ter"), "ore"), i_175), e.kind_168);
	}
	static Object gather176181_47(S178 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t724 = Rt.U; Object t725 = Rt.U;
		e.S_182 = rt.callM(u7.k_8, "S");
		e.d_183 = D71_21(u7);
		e.r_184 = R75_22(u7, e.t_179);
		e.m_185 = mine132_39(u7, e.t_179);
		e.Y_186 = rt.call(u7.year_17);
		Object ter_187 = rt.callM(u7.k_8, "ter");
		Object tree_188 = (Rt.truthy((t725 = (Rt.truthy((t724 = rt.get(e.t_179, "f"))) ? rt.at(rt.get(e.S_182, "faiths"), rt.get(e.t_179, "f")) : t724))) ? Rt.box(rt.m_includes(rt.get(rt.at(rt.get(e.S_182, "faiths"), rt.get(e.t_179, "f")), "te"), "tree")) : t725);
		e.need_189 = (Math.max(0.0, (Rt.n(rt.get(e.t_179, "wood")) - Rt.n(rt.get(e.had_180, "wood")))) + ((Rt.n(rt.get(e.t_179, "pop")) * (Rt.truthy(tree_188) ? 0.065 : 0.09)) * (Rt.truthy(rt.get(e.r_184, "pl")) ? 0.7 : 1.0)));
		int n_190 = 0;
		Rt.drop(rt.set(e.r_184, "wi", Rt.box((-1))));
		Object L_191 = near136_40(u7, e.t_179, rt.m_slice(rt.get(e.m_185, "tree")));
		if (Rt.truthy(rt.len(L_191))) {
			{
				if (((((rt.get(e.r_184, "wl") != Rt.U) && (Rt.n(rt.get(e.r_184, "wl")) >= 0.0)) && rt.m_includes(L_191, rt.get(e.r_184, "wl"))) && (Rt.nOr(rt.at(rt.get(e.d_183, "w"), rt.get(e.r_184, "wl")), 0.0) < 100.0))) {
					Rt.drop(go197_50(e, rt.get(e.r_184, "wl"), Rt.U));
				}
				for (It i204 = rt.iter(L_191); i204.next(); ) {
					Object i_205 = i204.v;
					{
						if ((e.need_189 <= 0.05)) {
							break;
						}
						if ((Rt.nOr(rt.at(rt.get(e.d_183, "w"), i_205), 0.0) <= 12.0)) {
							Rt.drop(go197_50(e, i_205, Rt.U));
						}
					}
				}
				for (It i207 = rt.iter(L_191); i207.next(); ) {
					Object i_208 = i207.v;
					{
						if (((e.need_189 <= 0.05) || ((double) (n_190) > 3.0))) {
							break;
						}
						if ((rt.nat(rt.get(e.d_183, "w"), i_208) < 45.0)) {
							{
								Rt.drop(go197_50(e, i_208, Rt.U));
								Rt.drop((n_190++));
							}
						}
					}
				}
				double s_196 = 0.0;
				for (It i211 = rt.iter(L_191); i211.next(); ) {
					Object i_212 = i211.v;
					Rt.drop((s_196 = (s_196 + (100.0 - Rt.nOr(rt.at(rt.get(e.d_183, "w"), i_212), 0.0)))));
				}
				Rt.drop(rt.set(e.r_184, "f", Rt.box((Num.round((s_196 / rt.nlen(L_191))) / 100.0))));
			}
		} else {
			Rt.drop(rt.set(e.r_184, "f", Rt.box(0)));
		}
		Rt.drop(rt.set(e.r_184, "wt", rt.len(L_191)));
		e.st_192 = (Math.max(0.0, (Rt.n(rt.get(e.t_179, "stone")) - Rt.n(rt.get(e.had_180, "stone")))) + (((Rt.n(rt.get(e.t_179, "tool")) > 0.0) && Rt.truthy(rt.len(rt.get(e.m_185, "rock")))) ? (Rt.n(rt.get(e.t_179, "pop")) * 0.02) : 0.0));
		Rt.drop(rt.set(e.r_184, "si", Rt.box((-1))));
		return Rt.GO;
	}
	static Object gather176193_55(S178 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t726 = Rt.U; Object t727 = Rt.U; Object t728 = Rt.U; Object t729 = Rt.U; Object t730 = Rt.U;
		if (((e.st_192 > 0.0) && Rt.truthy(rt.len(rt.get(e.m_185, "rock"))))) {
			{
				S213 s213 = new S213(e);
				s213.lim_214 = (rt.nat(u7.REACH_31, rt.get(e.t_179, "tool")) * (double) (u7.ROCK_29));
				Object i_216 = ((((rt.get(e.r_184, "sl") != Rt.U) && rt.m_includes(rt.get(e.m_185, "rock"), rt.get(e.r_184, "sl"))) && ok217_56(s213, rt.get(e.r_184, "sl"))) ? rt.get(e.r_184, "sl") : Rt.box((-1)));
				{
					int g_222 = 0;
					for (; (((double) (g_222) < 4.0) && (e.st_192 > 0.01)); Rt.drop((g_222++))) {
						{
							if ((Rt.n(i_216) < 0.0)) {
								{
									double bs_227 = 1000000000.0;
									for (It i228 = rt.iter(rt.get(e.m_185, "rock")); i228.next(); ) {
										Object j_229 = i228.v;
										if (ok217_56(s213, j_229)) {
											{
												double s_231 = (far146_40(u7, e.t_179, j_229) + (double) ((Rt.truthy(rt.at(rt.get(e.d_183, "q"), j_229)) ? (-1) : 0)));
												for (It i232 = rt.iter(Rt.arr(Rt.arr(Rt.box(1), Rt.box(0)), Rt.arr(Rt.box((-1)), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box(1)), Rt.arr(Rt.box(0), Rt.box((-1))))); i232.next(); ) {
													Object a_233 = Rt.U;
													Object b_234 = Rt.U;
													Rt.drop(Rt.last(Rt.last(Rt.last((t726 = rt.row(i232.v)), (a_233 = rt.at(t726, 0))), (b_234 = rt.at(t726, 1))), t726));
													{
														Object q_236 = rt.at(rt.get(e.d_183, "q"), Rt.add(Rt.add(j_229, a_233), Rt.box((Rt.n(b_234) * Rt.n(u7.W_25)))));
														if (Rt.truthy(q_236)) {
															Rt.drop((s_231 = (s_231 - 1.5)));
														}
													}
												}
												if ((s_231 < bs_227)) {
													{
														bs_227 = s_231;
														i_216 = j_229;
													}
												}
											}
										}
									}
								}
							}
							if ((Rt.n(i_216) < 0.0)) {
								break;
							}
							double got_224 = Math.min(e.st_192, (s213.lim_214 - Rt.nOr(rt.at(rt.get(e.d_183, "q"), i_216), 0.0)));
							Object was_225 = (Rt.truthy((t728 = rt.at(rt.get(e.d_183, "q"), i_216))) ? t728 : Rt.box(0));
							Rt.drop(rt.nput(rt.get(e.d_183, "q"), i_216, (Num.round((Rt.n(Rt.add(was_225, Rt.box(got_224))) * 10.0)) / 10.0)));
							Rt.drop((e.st_192 = (e.st_192 - got_224)));
							if ((Rt.n(rt.get(e.r_184, "si")) < 0.0)) {
								Rt.drop(rt.set(e.r_184, "si", i_216));
							}
							Rt.drop(rt.set(e.r_184, "sl", i_216));
							if (((rt.nat(rt.get(e.d_183, "q"), i_216) >= ((double) (u7.ROCK_29) - 0.2)) && (Rt.n(was_225) < ((double) (u7.ROCK_29) - 0.2)))) {
								{
									Rt.drop(rt.set(e.r_184, "qd", Rt.add((Rt.truthy((t729 = rt.get(e.r_184, "qd"))) ? t729 : Rt.box(0)), Rt.box(1))));
									Rt.drop(rt.set(e.r_184, "qn", i_216));
								}
							}
							if ((rt.nat(rt.get(e.d_183, "q"), i_216) >= (s213.lim_214 - 0.11))) {
								{
									Rt.drop(rt.nput(rt.get(e.d_183, "q"), i_216, Math.max(rt.nat(rt.get(e.d_183, "q"), i_216), (Num.round((s213.lim_214 * 10.0)) / 10.0))));
									i_216 = Rt.box((-1));
								}
							}
						}
					}
				}
				Rt.drop(rt.set(e.r_184, "sx", Rt.box(((Rt.n(rt.get(e.r_184, "si")) < 0.0) ? 1 : 0))));
			}
		}
		Rt.drop(rt.set(e.r_184, "o", Rt.arr()));
		for (It i240 = rt.iter(Rt.arr(Rt.box(1), Rt.box(2))); i240.next(); ) {
			Object kind_241 = i240.v;
			{
				Object V_243 = veins155_42(u7, e.t_179, kind_241);
				Object g_244 = GEMK93_25(u7, kind_241);
				double want_245 = amount164_43(u7, e.t_179, kind_241);
				if ((!(Rt.truthy(rt.len(V_243))) || !(Rt.truthy(want_245)))) {
					continue;
				}
				double got_246 = Math.max(0.0, (Rt.n(rt.at(e.t_179, g_244)) - Rt.n(rt.at(e.had_180, g_244))));
				double take_247 = ((got_246 + (Math.max(0.0, (want_245 - got_246)) * 0.3)) / rt.nlen(V_243));
				for (It i248 = rt.iter(V_243); i248.next(); ) {
					Object i_249 = i248.v;
					{
						Object v_251 = (Rt.truthy((t730 = rt.at(rt.get(e.d_183, "v"), i_249))) ? t730 : rt.put(rt.get(e.d_183, "v"), i_249, Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0))));
						boolean first_252 = !(Rt.truthy(rt.at(v_251, 1)));
						if (first_252) {
							Rt.drop(rt.put(v_251, 1, e.Y_186));
						}
						Object lim_253 = Rt.add(rt.at(v_251, 0), Rt.box(open110_30(u7, i_249, rt.get(e.t_179, "tool"))));
						Rt.drop(rt.nput(v_251, 0, Math.min(Rt.n(lim_253), ((Num.round((Rt.n(Rt.add(rt.at(v_251, 0), Rt.box(take_247))) * 1000.0)) / 1000.0) + 0.001))));
						Rt.drop(rt.m_push(rt.get(e.r_184, "o"), i_249));
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object gather176_46(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S178 s178 = new S178(e);
		s178.t_179 = p0;
		s178.had_180 = p1;
		gather176181_47(s178);
		gather176193_55(s178);
		return Rt.U;
	}
	static Object go197_50(S178 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t731 = Rt.U;
		Object i_200 = p0;
		Object a_201 = p1;
		Object c_202 = (Rt.truthy((t731 = rt.at(rt.get(e.d_183, "w"), i_200))) ? t731 : Rt.box(0));
		double got_203 = Math.min(e.need_189, ((double) (u7.TREE_28) * (1.0 - (Rt.n(c_202) / 100.0))));
		if ((got_203 <= 0.0)) {
			return Rt.U;
		}
		Rt.drop((e.need_189 = (e.need_189 - got_203)));
		Rt.drop(rt.nput(rt.get(e.d_183, "w"), i_200, Math.min(100.0, Math.ceil(Rt.n(Rt.add(c_202, Rt.box(((got_203 / (double) (u7.TREE_28)) * 100.0))))))));
		if ((Rt.n(rt.get(e.r_184, "wi")) < 0.0)) {
			Rt.drop(rt.set(e.r_184, "wi", i_200));
		}
		Rt.drop(rt.set(e.r_184, "wl", i_200));
		return Rt.U;
	}
	static boolean ok217_56(S213 e, Object p0) {
		final Rt rt = e.rt;
		final S178 u178 = e.up;
		Object i_220 = p0;
		return (((Rt.nOr(rt.at(rt.get(u178.d_183, "q"), i_220), 0.0) < (e.lim_214 - 0.01)) && !(Rt.truthy(rt.at(rt.get(u178.S_182, "bl"), i_220)))) && !(Rt.truthy(rt.at(rt.get(u178.S_182, "rd"), i_220))));
	}
	static Object regrow254_64(S7 e) {
		final Rt rt = e.rt;
		Object t732 = Rt.U; Object t733 = Rt.U;
		Object S_257 = rt.callM(e.k_8, "S");
		Object d_258 = D71_21(e);
		Object own_259 = rt.callM(e.k_8, "own");
		Object skip_260 = Rt.ob();
		for (It i261 = rt.iter(rt.get(S_257, "tl")); i261.next(); ) {
			Object t_262 = i261.v;
			{
				Object r_264 = rt.at(rt.get(d_258, "t"), rt.get(t_262, "id"));
				if ((Rt.truthy(r_264) && (Rt.n(rt.get(r_264, "wl")) >= 0.0))) {
					Rt.drop(rt.nput(skip_260, rt.get(r_264, "wl"), (double) (1)));
				}
			}
		}
		{
			final Object o265 = rt.get(d_258, "w");
			for (String i265 : rt.keysIn(o265)) {
				if (!rt.still(o265, i265)) continue;
				Object i_266 = i265;
				{
					if (Rt.truthy(rt.at(skip_260, i_266))) {
						continue;
					}
					Object t_268 = (Rt.truthy((t732 = rt.at(own_259, i_266))) ? T80_23(e, rt.at(own_259, i_266)) : t732);
					Object r_269 = (Rt.truthy((t733 = t_268)) ? rt.at(rt.get(d_258, "t"), rt.get(t_268, "id")) : t733);
					double c_270 = ((Rt.n(rt.at(rt.get(d_258, "w"), i_266)) - 3.0) - (double) (((Rt.truthy(r_269) && Rt.truthy(rt.get(r_269, "pl"))) ? 4 : 0)));
					if ((c_270 <= 0.0)) {
						Rt.drop(rt.del(rt.get(d_258, "w"), i_266));
					} else {
						Rt.drop(rt.nput(rt.get(d_258, "w"), i_266, c_270));
					}
				}
			}
		}
		return Rt.U;
	}
	static Object adult271_67(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S273 s273 = new S273(e);
		Object t_274 = p0;
		s273.f_275 = p1;
		Object A_276 = rt.m_filter(rt.callM(e.k_8, "residents", t_274), new Fn(s273, "anonymous", 1, (f, n, a, b, c, r) -> anonymous277_67((S273) f, a)));
		return (Rt.truthy(rt.len(A_276)) ? rt.call(e.pick_9, A_276) : (Object) null);
	}
	static Object anonymous277_67(S273 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		boolean t734 = false; boolean t735 = false;
		Object p_280 = p0;
		return ((t734 = ((Rt.n(rt.call(u7.age_18, p_280)) >= 17.0) && (Rt.n(rt.call(u7.age_18, p_280)) < 68.0))) ? ((t735 = !(Rt.truthy(e.f_275))) ? Rt.box(t735) : rt.call(e.f_275, p_280)) : Rt.box(t734));
	}
	static Object miner281_68(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t736 = Rt.U;
		Object t_284 = p0;
		return (Rt.truthy((t736 = adult271_67(e, t_284, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous285_68((S7) f, a)))))) ? t736 : adult271_67(e, t_284, Rt.U));
	}
	static boolean anonymous285_68(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object p_288 = p0;
		return Rt.is(rt.get(p_288, "j"), "mine");
	}
	static Object spotOf289_69(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object i_292 = p0;
		return Rt.ob(H737, Rt.box((Rt.n(i_292) % Rt.n(e.W_25))), Rt.box((Rt.i32((Rt.n(i_292) / Rt.n(e.W_25))) | 0)));
	}
	static Object routes293_70(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_296 = p0;
		Object S_297 = rt.callM(e.k_8, "S");
		Object o_298 = Rt.arr();
		for (It i299 = rt.iter(rt.get(S_297, "tl")); i299.next(); ) {
			Object u_300 = i299.v;
			{
				if (Rt.same(u_300, t_296)) {
					continue;
				}
				Object q_302 = rt.at(rt.get(S_297, "rt"), rt.callM(e.k_8, "relKey", rt.get(t_296, "id"), rt.get(u_300, "id")));
				if ((Rt.truthy(q_302) && !(Rt.truthy(rt.get(q_302, "ban"))))) {
					Rt.drop(rt.m_push(o_298, Rt.arr(u_300, q_302)));
				}
			}
		}
		return o_298;
	}
	static Object tools303_71(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t738 = Rt.U; Object t741 = Rt.U; Object t742 = Rt.U;
		Object t_306 = p0;
		Object r_307 = p1;
		if ((Rt.n(rt.get(t_306, "tool")) < 3.0)) {
			{
				Rt.drop(rt.set(r_307, "c", Rt.box(1)));
				return Rt.U;
			}
		}
		boolean smith_308 = (Rt.n(rt.call(e.work_23, t_306, "smith")) > 0.0);
		double need_309 = (Rt.n(rt.get(t_306, "pop")) * ((Rt.n(rt.get(t_306, "tool")) > 3.0) ? 0.007 : 0.009));
		double paid_310 = Math.min(need_309, Rt.n(rt.get(t_306, "iron")));
		Rt.drop(rt.set((t738 = t_306), "iron", Rt.box((Rt.n(rt.get(t738, "iron")) - paid_310))));
		if (smith_308) {
			Rt.drop(rt.set(t_306, "iron", Rt.box(Math.min(60.0, Rt.n(Rt.add(rt.get(t_306, "iron"), Rt.box((paid_310 * 0.45))))))));
		} else {
			Rt.drop(rt.set(r_307, "s", Rt.box(Math.min(14.0, Rt.n(Rt.add(rt.get(r_307, "s"), Rt.box((paid_310 * 0.5))))))));
		}
		Object was_311 = rt.get(r_307, "c");
		Rt.drop(rt.set(r_307, "c", Rt.box((Num.round((Rt.n(rt.call(e.clamp_24, Rt.add(rt.get(r_307, "c"), Rt.box((((paid_310 / Math.max(0.001, need_309)) - Rt.n(rt.get(r_307, "c"))) * 0.13))), Rt.box(0), Rt.box(1))) * 1000.0)) / 1000.0))));
		if ((((Rt.n(was_311) >= 0.5) && (Rt.n(rt.get(r_307, "c")) < 0.5)) && !((Rt.truthy(rt.get(r_307, "by")) && ((Rt.n(rt.call(e.year_17)) - Rt.n(rt.get(r_307, "by"))) < 70.0))))) {
			{
				Rt.drop(rt.set(r_307, "by", rt.call(e.year_17)));
				Rt.drop(rt.set(r_307, "be", rt.get(rt.callN(e.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_15, "blunt", Rt.box(45))) ? 2 : 1)), "hard", rt.call(e.say_16, "blunt", Rt.arr(Rt.cat("The tools in ", rt.get(t_306, "n"), " are mostly handles now. There is no iron to mend them with."), Rt.cat(rt.get(t_306, "n"), " has one good pickaxe left, and a list of whose turn it is."), Rt.cat("People in ", rt.get(t_306, "n"), " have started cutting bread with the good axe, because it is the only sharp thing left."))), rt.call(e.at_12, t_306, Rt.ob(H739, "blunt", rt.callN(e.because_13, Rt.many(t_306, Rt.box(80), "veinend", "ironstop", "veinlimit")), Rt.cat(Rt.str((Num.round((Rt.n(rt.get(t_306, "iron")) * 10.0)) / 10.0)), " iron left for ", rt.get(t_306, "pop"), " people"))))), "id")));
				Rt.drop(rt.set(r_307, "b", Rt.box(1)));
			}
		} else {
			if ((Rt.truthy(rt.get(r_307, "b")) && (Rt.n(rt.get(r_307, "c")) > 0.8))) {
				{
					Rt.drop(rt.set(r_307, "b", Rt.box(0)));
					Rt.drop(rt.callN(e.log_11, Rt.many(Rt.box(1), "tool", rt.call(e.say_16, "sharp", Rt.arr(Rt.cat(rt.get(t_306, "n"), " has proper tools again. Several fences are in danger."), Rt.cat("There is iron in ", rt.get(t_306, "n"), " again, and the smith has stopped sighing."))), rt.call(e.at_12, t_306, Rt.ob(H739, "sharp", rt.m_concat(still84_24(e, Rt.arr(rt.get(r_307, "be"))), rt.callN(e.because_13, Rt.many(t_306, Rt.box(30), "vein", "irontrade", "melt"))), Rt.cat(Rt.str(Num.round(Rt.n(rt.get(t_306, "iron")))), " iron in the stores"))))));
				}
			}
		}
		if (((Rt.n(rt.get(r_307, "s")) > 3.0) && (Rt.n(rt.get(t_306, "iron")) < 2.0))) {
			{
				double g_316 = Math.min(Rt.n(rt.get(r_307, "s")), 6.0);
				Rt.drop(rt.set((t741 = r_307), "s", Rt.box((Rt.n(rt.get(t741, "s")) - g_316))));
				Rt.drop(rt.set((t742 = t_306), "iron", Rt.add(rt.get(t742, "iron"), Rt.box((g_316 * 0.8)))));
				Rt.drop(rt.call(e.seedAt_21, rt.get(t_306, "u"), rt.get(rt.callM(e.k_8, "S"), "m"), Rt.box(402)));
				if ((!(Rt.truthy(rt.get(r_307, "my"))) || ((Rt.n(rt.call(e.year_17)) - Rt.n(rt.get(r_307, "my"))) > 25.0))) {
					{
						Rt.drop(rt.set(r_307, "my", rt.call(e.year_17)));
						Object p_318 = adult271_67(e, t_306, Rt.U);
						Rt.drop(rt.callN(e.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_15, "melt", Rt.box(22))) ? 2 : 1)), "tool", rt.call(e.say_16, "melt", Rt.arr(Rt.cat(rt.get(t_306, "n"), " melted down every broken tool it could find, and one that was not broken. ", (Rt.truthy(p_318) ? rt.get(p_318, "n") : "Somebody"), " is still looking for it."), Rt.cat(rt.get(t_306, "n"), " has melted the old gate to make shovels. The goats have noticed."), Rt.cat("The smith's scrap heap in ", rt.get(t_306, "n"), " turned out to be the best mine for miles. It is now eleven pickaxes and a spoon."), Rt.cat(rt.get(t_306, "n"), " collected old iron from every house. There were a surprising number of buckets."))), rt.call(e.at_12, t_306, Rt.ob(H743, "melt", (Rt.truthy(p_318) ? Rt.arr(rt.get(p_318, "id")) : Rt.arr()), rt.callN(e.because_13, Rt.many(t_306, Rt.box(80), "blunt", "veinend", "ironstop")), Rt.str("under 2 iron left in the stores"))))));
					}
				}
			}
		}
		return Rt.U;
	}
	static Object ore319324_79(S321 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t744 = Rt.U; Object t746 = Rt.U; double t747 = 0;
		e.S_325 = rt.callM(u7.k_8, "S");
		e.d_326 = D71_21(u7);
		e.ter_327 = rt.callM(u7.k_8, "ter");
		e.Y_328 = rt.call(u7.year_17);
		e.m_329 = mine132_39(u7, e.t_322);
		if ((Rt.n(rt.get(e.t_322, "tool")) < 2.0)) {
			return Rt.U;
		}
		Rt.drop(rt.call(u7.seedAt_21, rt.get(e.t_322, "u"), rt.get(e.S_325, "m"), Rt.box(403)));
		for (It i331 = rt.iter(rt.get(e.r_323, "o")); i331.next(); ) {
			Object i_332 = i331.v;
			{
				Object v_334 = rt.at(rt.get(e.d_326, "v"), i_332);
				Object kind_335 = rt.at(rt.get(e.ter_327, "ore"), i_332);
				Object g_336 = GEMK93_25(u7, kind_335);
				if (Rt.truthy(rt.at(v_334, 2))) {
					continue;
				}
				if ((left104_29(u7, i_332) <= 0.05)) {
					{
						Rt.drop(rt.put(v_334, 2, e.Y_328));
						Object rest_338 = rt.len(veins155_42(u7, e.t_322, kind_335));
						boolean last_339 = !(Rt.truthy(rest_338));
						Object p_340 = miner281_68(u7, e.t_322);
						Object was_341 = rt.at(v_334, 0);
						double ys_342 = (Rt.n(e.Y_328) - rt.nat(v_334, 1));
						if ((Rt.same(kind_335, 1) && last_339)) {
							{
								Rt.drop(rt.set(e.r_323, "dry", e.Y_328));
								Rt.drop(rt.set(e.r_323, "old", (Rt.truthy((t744 = rt.get(e.r_323, "old"))) ? t744 : "")));
							}
						}
						Object e_343 = rt.callN(u7.log_11, Rt.many(Rt.box(((last_339 && Rt.truthy(rt.call(u7.cool_15, Rt.cat("veinend", kind_335), Rt.box((Rt.same(kind_335, 1) ? 20 : 60))))) ? 2 : 1)), (last_339 ? "hard" : "craft"), (last_339 ? rt.call(u7.say_16, Rt.cat("veinend", kind_335), (Rt.same(kind_335, 1) ? Rt.arr(Rt.cat("The iron under ", rt.get(e.t_322, "n"), " has run out. ", (Rt.truthy(p_340) ? rt.get(p_340, "n") : "Somebody"), " dug for another week to be sure."), Rt.cat("The last cart of iron came up out of the ground at ", rt.get(e.t_322, "n"), ". It was mostly gravel."), Rt.cat(rt.get(e.t_322, "n"), " has finished its iron. All of it. There was a short silence, and then everyone looked at the smith.")) : Rt.arr(Rt.cat("The diamonds under ", rt.get(e.t_322, "n"), " are gone. ", (Rt.truthy(p_340) ? rt.get(p_340, "n") : "Somebody"), " has checked behind all the other rocks."), Rt.cat(rt.get(e.t_322, "n"), " has dug up its last diamond. It was a small one, and three people have claimed it.")))) : rt.call(u7.say_16, "veinend0", Rt.arr(Rt.cat("One of the ", g_336, " veins at ", rt.get(e.t_322, "n"), " is finished. There ", (Rt.same(rest_338, 1) ? "is 1 more" : Rt.cat("are ", rest_338, " more")), "."), Rt.cat(rt.get(e.t_322, "n"), " has emptied one of its ", g_336, " mines, and moved the ladders to the next.")))), rt.spread(rt.spread(Rt.ob(), rt.call(u7.at_12, e.t_322, Rt.ob(H743, (last_339 ? "veinend" : "veinout"), (Rt.truthy(p_340) ? Rt.arr(rt.get(p_340, "id")) : Rt.arr()), still84_24(u7, Rt.arr(rt.at(v_334, 5))), Rt.cat(Rt.str(Math.max(1.0, Num.round((Rt.n(was_341) * (double) ((Rt.same(kind_335, 2) ? 3 : 9)))))), " ", (Rt.same(kind_335, 2) ? "diamonds" : "bars of iron"), " came out of it in ", rt.call(u7.yrs_19, Rt.box(Math.max(1.0, ys_342))))))), spotOf289_69(u7, i_332))));
						Rt.drop(rt.put(v_334, 5, rt.get(e_343, "id")));
						if (last_339) {
							{
								Rt.drop(Rt.last(rt.set(t746 = e.S_325, "v", Rt.box((t747 = Rt.n(rt.get(t746, "v"))) + 1)), t747));
								Rt.drop(rt.put(e.r_323, Rt.cat("e", kind_335), rt.get(e_343, "id")));
							}
						}
					}
				} else {
					if (((open110_30(u7, i_332, rt.get(e.t_322, "tool")) <= 0.01) && !(Rt.truthy(rt.at(v_334, 4))))) {
						{
							boolean none_347 = !(Rt.truthy(rt.len(veins155_42(u7, e.t_322, kind_335))));
							if ((none_347 && !Rt.same(rt.get(e.r_323, "lm"), i_332))) {
								{
									Rt.drop(rt.set(e.r_323, "lm", i_332));
									Rt.drop(rt.set(e.r_323, "le", rt.get(rt.callN(u7.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(u7.cool_15, "veinlimit", Rt.box(30))) ? 2 : 1)), "craft", rt.call(u7.say_16, "veinlimit", Rt.arr(Rt.cat(rt.get(e.t_322, "n"), " can see more ", g_336, " at the bottom of its mine, and cannot get it out with ", rt.at(rt.get(u7.k_8, "TOOLS"), rt.get(e.t_322, "tool")), " tools. People have tried shouting at it."), Rt.cat("The ", g_336, " at ", rt.get(e.t_322, "n"), " goes on down into rock that ", rt.at(rt.get(u7.k_8, "TOOLS"), rt.get(e.t_322, "tool")), " tools only annoy."))), rt.spread(rt.spread(Rt.ob(), rt.call(u7.at_12, e.t_322, Rt.ob(H739, "veinlimit", still84_24(u7, Rt.arr(rt.at(v_334, 5))), Rt.cat("about ", Rt.str(Num.round(((left104_29(u7, i_332) / size97_28(u7, i_332, kind_335, rt.at(v_334, 3))) * 100.0))), "% of the vein is still down there")))), spotOf289_69(u7, i_332)))), "id")));
								}
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object ore319330_90(S321 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t749 = Rt.U; Object t750 = Rt.U; Object t752 = Rt.U; double t753 = 0; Object t755 = Rt.U; Object t756 = Rt.U; double t757 = 0;
		for (It i349 = rt.iter(Rt.arr(Rt.box(1), Rt.box(2))); i349.next(); ) {
			S349 s349 = new S349(e);
			Rt.drop((s349.kind_350 = i349.v));
			{
				Object g_352 = GEMK93_25(u7, s349.kind_350);
				if ((Rt.same(s349.kind_350, 2) && (Rt.n(rt.get(e.t_322, "tool")) < 3.0))) {
					continue;
				}
				Object V_353 = veins155_42(u7, e.t_322, s349.kind_350);
				if ((Rt.same(s349.kind_350, 1) && Rt.truthy(rt.len(V_353)))) {
					{
						if (Rt.truthy(rt.get(e.r_323, "dry"))) {
							Rt.drop(rt.set(e.r_323, "dry", Rt.box(0)));
						}
					}
				}
				if (Rt.truthy(rt.len(V_353))) {
					continue;
				}
				Object deep_354 = rt.at(rt.m_filter(rt.get(e.m_329, "ore"), new Fn(s349, "anonymous", 1, (f, n, a, b, c, r) -> anonymous358_94((S349) f, a))), 0);
				if ((((((deep_354 != Rt.U) && (Rt.n(rt.get(e.t_322, "wood")) > 14.0)) && (Rt.n(rt.get(e.t_322, "stone")) > 6.0)) && (Rt.n(rt.get(e.t_322, "pop")) > 9.0)) && Rt.truthy(rt.call(u7.has_10, Rt.box(0.16))))) {
					{
						Object v_363 = rt.at(rt.get(e.d_326, "v"), deep_354);
						Object p_364 = miner281_68(u7, e.t_322);
						Rt.drop(rt.set((t749 = e.t_322), "wood", Rt.box((Rt.n(rt.get(t749, "wood")) - (double) (9)))));
						Rt.drop(rt.set((t750 = e.t_322), "stone", Rt.box((Rt.n(rt.get(t750, "stone")) - (double) (4)))));
						Rt.drop(rt.nput(v_363, 4, (double) (1)));
						if (Rt.truthy(p_364)) {
							Rt.drop(rt.call(u7.life_14, p_364, Rt.cat("sank a shaft at ", rt.get(e.t_322, "n"))));
						}
						Rt.drop(rt.put(v_363, 5, rt.get(rt.callN(u7.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(u7.cool_15, "shaft", Rt.box(26))) ? 2 : 1)), "craft", rt.call(u7.say_16, "shaft", Rt.arr(Rt.cat(rt.get(e.t_322, "n"), " has sunk a proper shaft, with ladders, to reach the rest of its ", g_352, ". ", (Rt.truthy(p_364) ? rt.get(p_364, "n") : "Somebody"), " went first and came back quieter."), Rt.cat(rt.get(e.t_322, "n"), " is digging deeper for ", g_352, ". It is dark, wet and full of noises, and there is a rota."), Rt.cat("The mine at ", rt.get(e.t_322, "n"), " goes down a good deal further now. ", (Rt.truthy(p_364) ? rt.get(p_364, "n") : "Somebody"), " dropped a hat in and is still listening."))), rt.spread(rt.spread(Rt.ob(), rt.call(u7.at_12, e.t_322, Rt.ob(H743, "shaft", (Rt.truthy(p_364) ? Rt.arr(rt.get(p_364, "id")) : Rt.arr()), still84_24(u7, Rt.arr(rt.get(e.r_323, "le"), rt.at(v_363, 5))), "9 loads of timber and 4 of stone to prop it up"))), spotOf289_69(u7, deep_354)))), "id")));
						continue;
					}
				}
				if ((Rt.n(rt.get(e.d_326, "nf")) >= (double) (u7.MAXFOUND_30))) {
					continue;
				}
				Object rock_355 = rt.m_filter(rt.m_concat(rt.get(e.m_329, "rock"), rt.get(e.m_329, "spare")), new Fn(s349, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous365_97((S349) f, a))));
				if (!(Rt.truthy(rt.len(rock_355)))) {
					continue;
				}
				double keen_356 = Math.min(2.0, Rt.n(rt.call(u7.work_23, e.t_322, "mine")));
				if (Rt.truthy(rt.call(u7.has_10, Rt.box((Rt.same(s349.kind_350, 1) ? (0.008 + (keen_356 * 0.01)) : (0.0022 + (keen_356 * 0.0022))))))) {
					{
						Object i_370 = rt.call(u7.pick_9, rock_355);
						Object p_371 = miner281_68(u7, e.t_322);
						Rt.drop(rt.put(rt.get(e.ter_327, "ore"), i_370, s349.kind_350));
						Rt.drop(Rt.last(rt.set(t752 = e.d_326, "nf", Rt.box((t753 = Rt.n(rt.get(t752, "nf"))) + 1)), t753));
						Object e_372 = rt.callN(u7.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(u7.cool_15, Rt.cat("vein", s349.kind_350), Rt.box((Rt.same(s349.kind_350, 1) ? 40 : 70)))) ? 2 : 1)), "wild", rt.call(u7.say_16, Rt.cat("vein", s349.kind_350), (Rt.same(s349.kind_350, 1) ? Rt.arr(Rt.cat((Rt.truthy(p_371) ? rt.get(p_371, "n") : "Somebody"), " of ", rt.get(e.t_322, "n"), " sat down on a hill, noticed it was orange, and has found the town some iron."), Rt.cat(rt.get(e.t_322, "n"), " has iron. ", (Rt.truthy(p_371) ? rt.get(p_371, "n") : "Somebody"), " found it while looking for a goat."), Rt.cat((Rt.truthy(p_371) ? rt.get(p_371, "n") : "Somebody"), " followed a stream uphill from ", rt.get(e.t_322, "n"), " and came home with iron and wet feet.")) : Rt.arr(Rt.cat((Rt.truthy(p_371) ? rt.get(p_371, "n") : "Somebody"), " of ", rt.get(e.t_322, "n"), " broke a pickaxe on something blue. There is more of it."), Rt.cat(rt.get(e.t_322, "n"), " has found diamonds, right under the place where ", (Rt.truthy(p_371) ? rt.get(p_371, "n") : "somebody"), " usually has lunch.")))), rt.spread(rt.spread(Rt.ob(), rt.call(u7.at_12, e.t_322, Rt.ob(H743, "vein", (Rt.truthy(p_371) ? Rt.arr(rt.get(p_371, "id")) : Rt.arr()), still84_24(u7, Rt.arr(rt.at(e.r_323, Rt.cat("e", s349.kind_350)), rt.get(e.r_323, "be"))), (Rt.truthy(rt.at(e.r_323, Rt.cat("e", s349.kind_350))) ? Rt.str("they had been looking since the last vein ended") : Rt.cat(Rt.str(Math.max(1.0, Num.round(keen_356))), " at work in the hills"))))), spotOf289_69(u7, i_370))));
						Rt.drop(rt.put(rt.get(e.d_326, "v"), i_370, Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), e.Y_328, Rt.box(0), rt.get(e_372, "id"), s349.kind_350)));
						if (Rt.truthy(p_371)) {
							{
								Rt.drop(rt.call(u7.life_14, p_371, Rt.cat("found ", (Rt.same(s349.kind_350, 2) ? "diamonds" : "iron"), " near ", rt.get(e.t_322, "n"))));
								Rt.drop(rt.set(p_371, "note", (Rt.truthy((t755 = rt.get(p_371, "note"))) ? t755 : Rt.cat("who found ", (Rt.same(s349.kind_350, 2) ? "the diamonds" : "iron"), " at ", rt.get(e.t_322, "n")))));
							}
						}
						u7.cm_43 = Rt.box((-1));
						Rt.drop(Rt.last(rt.set(t756 = e.S_325, "v2", Rt.box((t757 = Rt.n(rt.get(t756, "v2"))) + 1)), t757));
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object ore319_78(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S321 s321 = new S321(e);
		s321.t_322 = p0;
		s321.r_323 = p1;
		Object q324 = ore319324_79(s321);
		if (q324 != Rt.GO) return q324;
		ore319330_90(s321);
		return Rt.U;
	}
	static Object anonymous358_94(S349 e, Object p0) {
		final Rt rt = e.rt;
		final S321 u321 = e.up;
		final S7 u7 = e.up.up;
		boolean t758 = false; Object t759 = Rt.U; Object t760 = Rt.U; Object t761 = Rt.U;
		Object i_361 = p0;
		return (Rt.truthy((t761 = (Rt.truthy((t760 = (Rt.truthy((t759 = ((t758 = Rt.same(rt.at(rt.get(u321.ter_327, "ore"), i_361), e.kind_350)) ? rt.at(rt.get(u321.d_326, "v"), i_361) : Rt.box(t758)))) ? Rt.box(!(Rt.truthy(rt.at(rt.at(rt.get(u321.d_326, "v"), i_361), 2)))) : t759))) ? Rt.box(!(Rt.truthy(rt.at(rt.at(rt.get(u321.d_326, "v"), i_361), 4)))) : t760))) ? Rt.box((left104_29(u7, i_361) > 1.0)) : t761);
	}
	static boolean anonymous365_97(S349 e, Object p0) {
		final Rt rt = e.rt;
		final S321 u321 = e.up;
		final S7 u7 = e.up.up;
		Object i_368 = p0;
		return ((!(Rt.truthy(rt.at(rt.get(u321.S_325, "bl"), i_368))) && !(Rt.truthy(rt.at(rt.get(u321.S_325, "rd"), i_368)))) && !((rt.nat(rt.get(u321.d_326, "q"), i_368) > ((double) (u7.ROCK_29) * 0.5))));
	}
	static Object after374379_104(S376 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t762 = Rt.U; Object t763 = Rt.U; Object t764 = Rt.U; Object t765 = Rt.U; Object t767 = Rt.U; Object t768 = Rt.U; Object t769 = Rt.U; Object t770 = Rt.U;
		e.S_380 = rt.callM(u7.k_8, "S");
		e.Y_381 = rt.call(u7.year_17);
		e.none_382 = ((Rt.n(rt.get(e.t_377, "tool")) > 2.0) && !(rt.m_some(rt.get(e.r_378, "o"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous386_104((S376) f, a))))));
		Rt.drop(rt.call(u7.seedAt_21, rt.get(e.t_377, "u"), rt.get(e.S_380, "m"), Rt.box(404)));
		if (Rt.truthy(rt.get(e.r_378, "buy"))) {
			{
				Object u_391 = T80_23(u7, rt.get(e.r_378, "buy"));
				Object q_392 = (Rt.truthy((t762 = u_391)) ? rt.at(rt.get(e.S_380, "rt"), rt.callM(u7.k_8, "relKey", rt.get(e.t_377, "id"), rt.get(u_391, "id"))) : t762);
				if (!(e.none_382)) {
					Rt.drop(rt.set(e.r_378, "buy", Rt.box(0)));
				} else {
					if ((((!(Rt.truthy(u_391)) || Rt.truthy(rt.get(u_391, "end"))) || !(Rt.truthy(q_392))) || Rt.truthy(rt.get(q_392, "ban")))) {
						{
							Object ban_394 = (Rt.truthy((t765 = (Rt.truthy((t764 = (Rt.truthy((t763 = u_391)) ? Rt.box(!(Rt.truthy(rt.get(u_391, "end")))) : t763))) ? q_392 : t764))) ? rt.get(q_392, "ban") : t765);
							Object nm_395 = (Rt.truthy(u_391) ? rt.get(u_391, "n") : "its old seller");
							Rt.drop(rt.set(e.r_378, "buy", Rt.box(0)));
							Rt.drop(rt.set(e.r_378, "xe", rt.get(rt.callN(u7.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(u7.cool_15, "ironstop", Rt.box(18))) ? 2 : 1)), "trade", (Rt.truthy(ban_394) ? rt.call(u7.say_16, "ironstop", Rt.arr(Rt.cat("No more iron is coming to ", rt.get(e.t_377, "n"), " from ", nm_395, ". The two clans are not speaking, and neither are the carts."), Rt.cat(rt.get(e.t_377, "n"), " used to buy its iron from ", nm_395, ". It now buys its iron from nobody, on principle."))) : Rt.cat("The iron carts from ", nm_395, " have stopped coming to ", rt.get(e.t_377, "n"), ".")), rt.call(u7.at_12, e.t_377, Rt.ob(H766, "ironstop", (Rt.truthy(u_391) ? Rt.arr(rt.get(u_391, "id")) : Rt.arr()), rt.m_concat(still84_24(u7, Rt.arr(rt.get(e.r_378, "te"))), (Rt.truthy(ban_394) ? rt.call(u7.because_13, rt.callM(u7.k_8, "rel", rt.get(e.t_377, "clan"), rt.get(u_391, "clan")), "ban") : (Rt.truthy(u_391) ? rt.call(u7.because_13, u_391, "abandon") : Rt.arr()))), Rt.cat(Rt.str(Num.round(Rt.n(rt.get(e.t_377, "iron")))), " iron left in the stores"))))), "id")));
							Rt.drop(rt.set(e.t_377, "ap", rt.call(u7.clamp_24, Rt.box((Rt.nOr(rt.get(e.t_377, "ap"), 55.0) - 6.0)), Rt.box(0), Rt.box(100))));
						}
					}
				}
			}
		}
		if (Rt.truthy(rt.get(e.r_378, "buy"))) {
			{
				Object u_397 = T80_23(u7, rt.get(e.r_378, "buy"));
				if (((Rt.n(rt.get(u_397, "iron")) > 6.0) && (Rt.n(rt.get(e.t_377, "iron")) < 10.0))) {
					{
						double q_399 = Math.min(1.2, ((Rt.n(rt.get(u_397, "iron")) - 5.0) * 0.3));
						double pay_400 = Math.min((q_399 * 0.6), (Rt.n(rt.get(e.t_377, "food")) * 0.04));
						Object rt_401 = rt.at(rt.get(e.S_380, "rt"), rt.callM(u7.k_8, "relKey", rt.get(e.t_377, "id"), rt.get(u_397, "id")));
						Rt.drop(rt.set((t767 = u_397), "iron", Rt.box((Rt.n(rt.get(t767, "iron")) - q_399))));
						Rt.drop(rt.set((t768 = e.t_377), "iron", Rt.add(rt.get(t768, "iron"), Rt.box(q_399))));
						Rt.drop(rt.set((t769 = e.t_377), "food", Rt.box((Rt.n(rt.get(t769, "food")) - pay_400))));
						Rt.drop(rt.set((t770 = u_397), "food", Rt.add(rt.get(t770, "food"), Rt.box(pay_400))));
						Rt.drop(rt.set(rt_401, "g", "iron"));
						Rt.drop(rt.set(rt_401, "v", Rt.box(Math.min(60.0, Rt.n(Rt.add(rt.get(rt_401, "v"), Rt.box(0.3)))))));
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object after374383_107(S376 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t771 = Rt.U; Object t772 = Rt.U; Object t774 = Rt.U;
		if ((e.none_382 && !(Rt.truthy(rt.get(e.r_378, "buy"))))) {
			{
				Object b_403 = (Object) null;
				Object bi_404 = Rt.box(7.5);
				for (It i405 = rt.iter(routes293_70(u7, e.t_377)); i405.next(); ) {
					Object u_406 = Rt.U;
					Rt.drop(Rt.last(Rt.last((t771 = rt.row(i405.v)), (u_406 = rt.at(t771, 0))), t771));
					if ((Rt.gt(rt.get(u_406, "iron"), bi_404) && (Rt.n(rt.get(u_406, "tool")) >= 2.0))) {
						{
							b_403 = u_406;
							bi_404 = rt.get(u_406, "iron");
						}
					}
				}
				if (((Rt.truthy(b_403) && (Rt.n(rt.get(e.t_377, "pop")) >= 6.0)) && (Rt.n(rt.get(e.t_377, "iron")) < 12.0))) {
					{
						Rt.drop(rt.set(e.r_378, "buy", rt.get(b_403, "id")));
						Rt.drop(rt.set(e.r_378, "te", rt.get(rt.callN(u7.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(u7.cool_15, "irontrade", Rt.box(40))) ? 2 : 1)), "trade", rt.call(u7.say_16, Rt.cat("irontrade", Rt.str((double) ((Rt.truthy(rt.get(e.r_378, "dry")) ? 1 : 0)))), Rt.arr(Rt.cat(rt.get(e.t_377, "n"), " buys its iron from ", rt.get(b_403, "n"), " now. ", rt.get(b_403, "n"), " has put the price up twice, to see what happens."), Rt.cat("Iron for ", rt.get(e.t_377, "n"), " comes by cart from ", rt.get(b_403, "n"), " these days. Bread goes back the other way."), Rt.cat((Rt.truthy(rt.get(e.r_378, "dry")) ? "With its own mine empty" : "Having no iron in its own hills"), ", ", rt.get(e.t_377, "n"), " has become very polite to ", rt.get(b_403, "n"), ", which has iron."))), rt.call(u7.at_12, e.t_377, Rt.ob(H773, "irontrade", Rt.arr(rt.get(b_403, "id")), (Rt.same(rt.get(b_403, "clan"), rt.get(e.t_377, "clan")) ? Rt.arr(rt.get(e.t_377, "clan")) : Rt.arr(rt.get(e.t_377, "clan"), rt.get(b_403, "clan"))), rt.m_concat(still84_24(u7, Rt.arr(rt.get(e.r_378, "e1"), rt.get(e.r_378, "be"))), still84_24(u7, Rt.arr(rt.get((Rt.truthy((t774 = rt.at(rt.get(e.S_380, "rt"), rt.callM(u7.k_8, "relKey", rt.get(e.t_377, "id"), rt.get(b_403, "id"))))) ? t774 : Rt.ob()), "e")))), Rt.cat(rt.get(b_403, "n"), " has ", Rt.str(Num.round(Rt.n(rt.get(b_403, "iron")))), " iron and ", rt.get(e.t_377, "n"), " has ", Rt.str(Num.round(Rt.n(rt.get(e.t_377, "iron"))))))))), "id")));
					}
				}
			}
		}
		if (!(Rt.truthy(rt.get(e.r_378, "dry")))) {
			return Rt.U;
		}
		e.age0_384 = (Rt.n(e.Y_381) - Rt.n(rt.get(e.r_378, "dry")));
		if ((((!(Rt.truthy(rt.get(e.r_378, "old"))) && (e.age0_384 > 3.0)) && (Rt.n(rt.get(e.t_377, "pop")) > 9.0)) && Rt.truthy(rt.call(u7.has_10, Rt.box(0.07))))) {
			{
				Object u_410 = rt.call(u7.pick_9, rt.keys(u7.USES_60));
				Rt.drop(rt.set(e.r_378, "old", u_410));
				Rt.drop(rt.callN(u7.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(u7.cool_15, "oldmine", Rt.box(45))) ? 2 : 1)), "town", Rt.cat("People in ", rt.get(e.t_377, "n"), " ", rt.at(rt.at(u7.USES_60, u_410), 0), "."), rt.call(u7.at_12, e.t_377, Rt.ob(H739, "oldmine", still84_24(u7, Rt.arr(rt.get(e.r_378, "e1"))), Rt.cat("the mine had been empty for ", rt.call(u7.yrs_19, Rt.box(e.age0_384))))))));
			}
		}
		return Rt.GO;
	}
	static Object after374385_110(S376 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t776 = Rt.U;
		if (((((((e.age0_384 > 1.0) && (e.age0_384 < 25.0)) && !(Rt.truthy(rt.get(e.r_378, "gone")))) && (Rt.n(rt.get(e.t_377, "pop")) > 20.0)) && !(Rt.truthy(rt.get(e.r_378, "buy")))) && Rt.truthy(rt.call(u7.has_10, Rt.box(0.05))))) {
			{
				Object to_412 = (Object) null;
				Object bs_413 = Rt.box(1000000000);
				for (It i414 = rt.iter(rt.get(e.S_380, "tl")); i414.next(); ) {
					Object u_415 = i414.v;
					if (((((!Rt.same(u_415, e.t_377) && (Rt.n(rt.get(u_415, "pop")) > 5.0)) && (Rt.n(rt.get(u_415, "pop")) < (Rt.nOr(rt.get(u_415, "cap"), 20.0) * 1.05))) && (Rt.n(rt.get(u_415, "tool")) >= 2.0)) && Rt.truthy(rt.len(rt.get(R75_22(u7, u_415), "o"))))) {
						{
							Object s_417 = Rt.add(rt.call(u7.dist_20, u_415, e.t_377), Rt.box((Rt.same(rt.get(u_415, "clan"), rt.get(e.t_377, "clan")) ? 0 : 12)));
							if ((Rt.lt(s_417, bs_413) && !(Rt.truthy(rt.get((Rt.truthy((t776 = rt.callM(u7.k_8, "rel", rt.get(e.t_377, "clan"), rt.get(u_415, "clan")))) ? t776 : Rt.ob()), "ban"))))) {
								{
									bs_413 = s_417;
									to_412 = u_415;
								}
							}
						}
					}
				}
				if (Rt.truthy(to_412)) {
					{
						Rt.drop(rt.set(e.r_378, "gone", Rt.box(1)));
						Object p_420 = rt.at(rt.m_filter(rt.callM(u7.k_8, "residents", e.t_377), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous423_112((S376) f, a)))), 0);
						Object g_421 = (Rt.truthy(p_420) ? Rt.arr(p_420) : rt.callM(u7.k_8, "emigrants", e.t_377, Rt.box(2)));
						if (Rt.truthy(p_420)) {
							{
								Object s_428 = rt.m_get(rt.callM(u7.k_8, "idx"), rt.get(p_420, "sp"));
								if ((Rt.truthy(s_428) && Rt.same(rt.get(s_428, "town"), rt.get(e.t_377, "id")))) {
									Rt.drop(rt.m_push(g_421, s_428));
								}
							}
						}
						Object kids_422 = Rt.arr();
						for (It i429 = rt.iter(g_421); i429.next(); ) {
							Object q_430 = i429.v;
							for (It i431 = rt.iter(rt.get(q_430, "kids")); i431.next(); ) {
								Object c_432 = i431.v;
								{
									Object x_434 = rt.m_get(rt.callM(u7.k_8, "idx"), c_432);
									if ((((Rt.truthy(x_434) && Rt.same(rt.get(x_434, "town"), rt.get(e.t_377, "id"))) && (Rt.n(rt.call(u7.age_18, x_434)) < 16.0)) && !(rt.m_includes(kids_422, x_434)))) {
										Rt.drop(rt.m_push(kids_422, x_434));
									}
								}
							}
						}
						if ((Rt.truthy(rt.len(g_421)) && (Rt.n(Rt.add(rt.len(g_421), rt.len(kids_422))) < (Rt.n(rt.get(e.t_377, "pop")) / 2.0)))) {
							{
								for (It i437 = rt.iter(g_421); i437.next(); ) {
									Object q_438 = i437.v;
									{
										Rt.drop(rt.callM(u7.k_8, "moveTo", q_438, to_412));
										Rt.drop(rt.call(u7.life_14, q_438, Rt.cat("left ", rt.get(e.t_377, "n"), " for the mines at ", rt.get(to_412, "n"))));
									}
								}
								Object n_436 = rt.get(rt.make("Set", rt.m_concat(g_421, kids_422)), "size");
								Rt.drop(rt.callN(u7.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(u7.cool_15, "minersleft", Rt.box(20))) ? 2 : 1)), "life", Rt.cat((Rt.same(n_436, 1) ? Rt.cat(rt.get(rt.at(g_421, 0), "n"), " has") : Rt.cat(rt.get(rt.at(g_421, 0), "n"), " and ", rt.callM(u7.k_8, "others", Rt.box((Rt.n(n_436) - 1.0))), " have")), " left ", rt.get(e.t_377, "n"), " for ", rt.get(to_412, "n"), ", where there is still something to dig. ", rt.call(u7.say_16, "minersleft", Rt.arr("They took their own shovels.", "They have promised to write, and cannot write.", "The mine at home has been left tidy."))), rt.call(u7.at_12, e.t_377, Rt.ob(H777, "minersleft", Rt.arr(rt.get(to_412, "id")), rt.m_slice(rt.m_map(g_421, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous440_113((S376) f, a))), Rt.box(0), Rt.box(8)), still84_24(u7, Rt.arr(rt.get(e.r_378, "e1"))), Rt.cat("the iron had been gone for ", rt.call(u7.yrs_19, Rt.box(e.age0_384))))))));
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object after374_103(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S376 s376 = new S376(e);
		s376.t_377 = p0;
		s376.r_378 = p1;
		after374379_104(s376);
		Object q383 = after374383_107(s376);
		if (q383 != Rt.GO) return q383;
		after374385_110(s376);
		return Rt.U;
	}
	static boolean anonymous386_104(S376 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object i_389 = p0;
		return Rt.same(rt.at(rt.get(rt.callM(u7.k_8, "ter"), "ore"), i_389), 1);
	}
	static boolean anonymous423_112(S376 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object q_426 = p0;
		return (Rt.is(rt.get(q_426, "j"), "mine") && (Rt.n(rt.call(u7.age_18, q_426)) < 50.0));
	}
	static Object anonymous440_113(S376 e, Object p0) {
		final Rt rt = e.rt;
		Object q_443 = p0;
		return rt.get(q_443, "id");
	}
	static Object woods444_115(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t779 = Rt.U;
		Object t_447 = p0;
		Object r_448 = p1;
		Object S_449 = rt.callM(e.k_8, "S");
		Object Y_450 = rt.call(e.year_17);
		if ((Rt.n(rt.get(r_448, "wt")) < 6.0)) {
			{
				Rt.drop(rt.set(r_448, "pl", Rt.box(0)));
				return Rt.U;
			}
		}
		Rt.drop(rt.call(e.seedAt_21, rt.get(t_447, "u"), rt.get(S_449, "m"), Rt.box(405)));
		if (((!(Rt.truthy(rt.get(r_448, "pl"))) && (Rt.n(rt.get(r_448, "f")) < 0.3)) && (!(Rt.truthy(rt.get(r_448, "cy"))) || ((Rt.n(Y_450) - Rt.n(rt.get(r_448, "cy"))) > 40.0)))) {
			{
				Rt.drop(rt.set(r_448, "cy", Y_450));
				Object p_453 = adult271_67(e, t_447, Rt.U);
				Rt.drop(rt.set(r_448, "ce", rt.get(rt.callN(e.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_15, "cutover", Rt.box(35))) ? 2 : 1)), "hard", rt.call(e.say_16, "cutover", Rt.arr(Rt.cat("You can see a long way from ", rt.get(t_447, "n"), " now. There used to be a wood in the way."), Rt.cat(rt.get(t_447, "n"), " has run out of trees worth cutting. The squirrels have lodged a complaint."), Rt.cat("The woods round ", rt.get(t_447, "n"), " are mostly stumps. ", (Rt.truthy(p_453) ? rt.get(p_453, "n") : "Somebody"), " walked for a day to find something to lean on."))), rt.call(e.at_12, t_447, Rt.ob(H739, "cutover", rt.callN(e.because_13, Rt.many(t_447, Rt.box(30), "fire", "wall", "bighouse", "cutover")), Rt.cat(Rt.str(Num.round((Rt.n(rt.get(r_448, "f")) * 100.0))), "% of the trees are still standing"))))), "id")));
			}
		} else {
			if (((((Rt.truthy(rt.get(r_448, "cy")) && !(Rt.truthy(rt.get(r_448, "pl")))) && (Rt.n(rt.get(r_448, "f")) < 0.5)) && (Rt.n(rt.get(t_447, "pop")) > 7.0)) && Rt.truthy(rt.call(e.has_10, Rt.box(0.22))))) {
				{
					Rt.drop(rt.set(r_448, "pl", Y_450));
					Object p_455 = (Rt.truthy((t779 = rt.callM(e.k_8, "lead", t_447))) ? t779 : adult271_67(e, t_447, Rt.U));
					boolean v_456 = Rt.is(rt.get(t_447, "gov"), "vote");
					Rt.drop(rt.set(r_448, "pe", rt.get(rt.callN(e.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_15, "replant", Rt.box(45))) ? 2 : 1)), (v_456 ? "vote" : "town"), (v_456 ? Rt.cat(rt.get(t_447, "n"), " voted to plant two trees for every one it cuts. The vote was close, because planting is dull.") : rt.call(e.say_16, "replant", Rt.arr(Rt.cat((Rt.truthy(p_455) ? rt.get(p_455, "n") : "Somebody"), " has told everyone in ", rt.get(t_447, "n"), " to plant a tree for every one they cut. The children have been told to stop pulling them up to check."), Rt.cat(rt.get(t_447, "n"), " is planting trees again. They are ankle high, and people are already arguing about who will sit under them.")))), rt.call(e.at_12, t_447, Rt.ob(H743, "replant", (Rt.truthy(p_455) ? Rt.arr(rt.get(p_455, "id")) : Rt.arr()), still84_24(e, Rt.arr(rt.get(r_448, "ce"))), Rt.cat(Rt.str(Num.round((Rt.n(rt.get(r_448, "f")) * 100.0))), "% of the woods left"))))), "id")));
				}
			} else {
				if ((Rt.truthy(rt.get(r_448, "pl")) && (Rt.n(rt.get(r_448, "f")) > 0.72))) {
					{
						double n_458 = (Rt.n(Y_450) - Rt.n(rt.get(r_448, "pl")));
						Rt.drop(rt.set(r_448, "pl", Rt.box(0)));
						Rt.drop(rt.set(r_448, "cy", Rt.box(0)));
						if ((n_458 > 4.0)) {
							Rt.drop(rt.callN(e.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_15, "regrown", Rt.box(60))) ? 2 : 1)), "town", rt.call(e.say_16, "regrown", Rt.arr(Rt.cat("The woods round ", rt.get(t_447, "n"), " have grown back. Most people think they were always there."), Rt.cat(rt.get(t_447, "n"), " has its trees back, and has put a bench under one. It is already taken."))), rt.call(e.at_12, t_447, Rt.ob(H739, "regrown", still84_24(e, Rt.arr(rt.get(r_448, "pe"))), Rt.cat(rt.call(e.yrs_19, Rt.box(n_458)), " of planting"))))));
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object quarry459_121(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t_462 = p0;
		Object r_463 = p1;
		if ((!(Rt.truthy(rt.get(r_463, "qn"))) && !Rt.same(rt.get(r_463, "qn"), 0))) {
			return Rt.U;
		}
		Object i_464 = rt.get(r_463, "qn");
		Rt.drop(rt.del(r_463, "qn"));
		if ((((Rt.n(rt.get(r_463, "qd")) > 1.0) && Rt.truthy(rt.get(r_463, "qy"))) && ((Rt.n(rt.call(e.year_17)) - Rt.n(rt.get(r_463, "qy"))) < 90.0))) {
			return Rt.U;
		}
		Rt.drop(rt.set(r_463, "qy", rt.call(e.year_17)));
		Rt.drop(rt.call(e.seedAt_21, rt.get(t_462, "u"), rt.get(rt.callM(e.k_8, "S"), "m"), Rt.box(406)));
		Object e_465 = rt.callN(e.log_11, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_15, "quarry", Rt.box(60))) ? 2 : 1)), "build", (Rt.same(rt.get(r_463, "qd"), 1) ? rt.call(e.say_16, "quarry", Rt.arr(Rt.cat(rt.get(t_462, "n"), " has finished digging a hill. There is a hole there now, about the same size, the other way up."), Rt.cat("The quarry at ", rt.get(t_462, "n"), " has hit the bottom. It has filled with rain, and the ducks have moved in without asking."), Rt.cat("There used to be a hill at ", rt.get(t_462, "n"), ". Most of it is houses now."))) : rt.call(e.say_16, "quarry2", Rt.arr(Rt.cat(rt.get(t_462, "n"), " has worked out another quarry, its ", (Rt.same(rt.get(r_463, "qd"), 2) ? "second" : (Rt.same(rt.get(r_463, "qd"), 3) ? "third" : "latest")), ", and started looking at the next hill in a thoughtful way."), Rt.cat("Another quarry at ", rt.get(t_462, "n"), " is finished. The echo is very good.")))), rt.spread(rt.spread(Rt.ob(), rt.call(e.at_12, t_462, Rt.ob(H739, "quarry", rt.callN(e.because_13, Rt.many(t_462, Rt.box(60), "wall", "wonder", "temple")), Rt.cat(Rt.str((double) (e.ROCK_29)), " loads of stone")))), spotOf289_69(e, i_464))));
		Rt.drop(rt.set(r_463, "qe", rt.get(e_465, "id")));
		return Rt.U;
	}
	static Object chests466470_129(S468 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t783 = Rt.U; Object t785 = Rt.U; Object t786 = Rt.U; Object t787 = Rt.U;
		if (Rt.is(Rt.typeof(e.t_469), "number")) {
			e.t_469 = T80_23(u7, e.t_469);
		}
		e.S_471 = rt.callM(u7.k_8, "S");
		e.o_472 = Rt.arr();
		e.r_473 = (Rt.truthy((t783 = rt.at(rt.get(D71_21(u7), "t"), rt.get(e.t_469, "id")))) ? t783 : Rt.ob(H784, Rt.box(1), Rt.box(0), Rt.arr()));
		if ((!(Rt.truthy(e.t_469)) || Rt.truthy(rt.get(e.t_469, "end")))) {
			return e.o_472;
		}
		Object c_476 = rt.at(rt.get(e.S_471, "clans"), rt.get(e.t_469, "clan"));
		Object a_477 = rt.at(u7.LOG_64, ((double) (1) + (double) (((h502_129(e, Rt.box(1)) < 0.7) ? 0 : ((h502_129(e, Rt.box(1)) < 0.9) ? 1 : 2)))));
		Object b_478 = rt.at(u7.LOG_64, (Rt.truthy((t787 = (Rt.truthy((t786 = (Rt.truthy((t785 = c_476)) ? rt.get(c_476, "planted") : t785))) ? rt.get(c_476, "tree") : t786))) ? t787 : Rt.box(1)));
		double lg_479 = (Rt.n(rt.get(e.t_469, "wood")) * 24.0);
		double sawn_480 = ((Rt.n(rt.get(e.t_469, "tool")) > 0.0) ? 0.35 : 0.0);
		double br_481 = ((Rt.truthy(c_476) && Rt.truthy(rt.get(c_476, "planted"))) ? 0.45 : 0.0);
		Rt.drop(add506_130(e, Rt.cat(rt.at(a_477, 0), "_log"), Rt.cat(rt.at(a_477, 1), " logs"), Rt.box(((lg_479 * (1.0 - sawn_480)) * (1.0 - br_481))), "wood"));
		Rt.drop(add506_130(e, Rt.cat(rt.at(b_478, 0), "_log"), Rt.cat(rt.at(b_478, 1), " logs"), Rt.box(((lg_479 * (1.0 - sawn_480)) * br_481)), "wood"));
		Rt.drop(add506_130(e, Rt.cat(rt.at(b_478, 0), "_planks"), Rt.cat(rt.at(b_478, 1), " planks"), Rt.box(((lg_479 * sawn_480) * 4.0)), "wood"));
		if ((Rt.n(rt.get(e.t_469, "tool")) > 0.0)) {
			Rt.drop(add506_130(e, "stick", "Sticks", Rt.box(((double) (6) + (Rt.n(rt.get(e.t_469, "pop")) * h502_129(e, Rt.box(2))))), "wood"));
		}
		Rt.drop(add506_130(e, "charcoal", "Charcoal", Rt.box(((Rt.n(rt.get(e.t_469, "tool")) > 1.0) ? ((Rt.n(rt.get(e.t_469, "pop")) * 0.4) * (0.5 + h502_129(e, Rt.box(3)))) : 0.0)), "wood"));
		if (Rt.truthy(rt.get(e.r_473, "pl"))) {
			Rt.drop(add506_130(e, Rt.cat(rt.at(b_478, 0), "_sapling"), Rt.cat(rt.at(b_478, 1), " saplings"), Rt.box(((double) (12) + (h502_129(e, Rt.box(4)) * 30.0))), "wood"));
		}
		double sn_482 = (Rt.n(rt.get(e.t_469, "stone")) * 48.0);
		double deep_483 = ((Rt.n(rt.get(e.t_469, "tool")) >= 4.0) ? 0.3 : 0.0);
		Object o2_484 = ((h502_129(e, Rt.box(5)) < 0.33) ? Rt.arr("andesite", "Andesite") : ((h502_129(e, Rt.box(5)) < 0.66) ? Rt.arr("diorite", "Diorite") : Rt.arr("granite", "Granite")));
		Rt.drop(add506_130(e, "cobblestone", "Cobblestone", Rt.box((sn_482 * (0.6 - (deep_483 / 2.0)))), "stone"));
		Rt.drop(add506_130(e, "cobbled_deepslate", "Deepslate", Rt.box((sn_482 * deep_483)), "stone"));
		Rt.drop(add506_130(e, rt.at(o2_484, 0), rt.at(o2_484, 1), Rt.box((sn_482 * 0.12)), "stone"));
		if ((Rt.n(rt.get(e.t_469, "tool")) >= 2.0)) {
			Rt.drop(add506_130(e, "stone_bricks", "Stone bricks", Rt.box((sn_482 * (0.28 - (deep_483 / 2.0)))), "stone"));
		}
		if (((Rt.n(rt.get(e.t_469, "tool")) > 0.0) && Rt.truthy(rt.get(e.t_469, "st")))) {
			Rt.drop(add506_130(e, "coal", "Coal", Rt.box(((Rt.n(rt.get(e.t_469, "pop")) * 0.5) * (0.5 + h502_129(e, Rt.box(6))))), "stone"));
		}
		if (Rt.truthy(rt.get(rt.get(e.S_471, "mile"), "glass"))) {
			Rt.drop(add506_130(e, "glass", "Glass", Rt.box(((double) (8) + (Rt.n(rt.get(e.t_469, "pop")) * h502_129(e, Rt.box(7))))), "stone"));
		}
		double ir_485 = (Rt.n(rt.get(e.t_469, "iron")) * 9.0);
		double raw_486 = ((Rt.truthy(rt.get(e.r_473, "o")) && Rt.truthy(rt.len(rt.get(e.r_473, "o")))) ? 0.3 : 0.0);
		Rt.drop(add506_130(e, "raw_iron", "Raw iron", Rt.box((ir_485 * raw_486)), "ore"));
		Rt.drop(add506_130(e, "iron_ingot", "Iron ingots", Rt.box((ir_485 * (1.0 - raw_486))), "ore"));
		Rt.drop(add506_130(e, "iron_nugget", "Scrap iron", Rt.box((Rt.nOr(rt.get(e.r_473, "s"), 0.0) * 40.0)), "ore"));
		Rt.drop(add506_130(e, "diamond", "Diamonds", Rt.box((Rt.n(rt.get(e.t_469, "diamond")) * 3.0)), "ore"));
		return Rt.GO;
	}
	static Object chests466487_137(S468 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t788 = Rt.U; Object t789 = Rt.U; Object t790 = Rt.U;
		if ((Rt.truthy(rt.get(rt.get(e.S_471, "mile"), "redstone")) && (Rt.n(rt.get(e.t_469, "tool")) >= 3.0))) {
			Rt.drop(add506_130(e, "redstone", "Redstone", Rt.box(((double) (10) + (h502_129(e, Rt.box(8)) * 50.0))), "ore"));
		}
		if ((Rt.truthy(rt.get(rt.get(e.S_471, "mile"), "enchant")) && (Rt.n(rt.get(e.t_469, "tool")) >= 4.0))) {
			Rt.drop(add506_130(e, "lapis_lazuli", "Lapis", Rt.box(((double) (6) + (h502_129(e, Rt.box(9)) * 30.0))), "ore"));
		}
		if ((Rt.n(rt.get(e.t_469, "tool")) >= 5.0)) {
			Rt.drop(add506_130(e, "netherite_scrap", "Netherite scrap", Rt.box(((double) (1) + (h502_129(e, Rt.box(10)) * 5.0))), "ore"));
		}
		Object F_488 = rt.m_slice(rt.m_sort(rt.m_map(u7.FOOD_65, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous518_139((S468) f, a, b))), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous525_139((S468) f, a, b)))), Rt.box(0), Rt.box(5));
		Object fish_489 = (Rt.truthy((t789 = (Rt.truthy((t788 = rt.get(e.t_469, "f"))) ? rt.at(rt.get(e.S_471, "faiths"), rt.get(e.t_469, "f")) : t788))) ? Rt.box(rt.m_includes(rt.get(rt.at(rt.get(e.S_471, "faiths"), rt.get(e.t_469, "f")), "te"), "fish")) : t789);
		Object ter_490 = rt.callM(u7.k_8, "ter");
		int wet_491 = 0;
		int salt_492 = 0;
		{
			int y_531 = (-4);
			for (; ((double) (y_531) <= 4.0); Rt.drop((y_531++))) {
				{
					int x_533 = (-4);
					for (; ((double) (x_533) <= 4.0); Rt.drop((x_533++))) {
						{
							Object X_535 = Rt.add(rt.get(e.t_469, "x"), Rt.box(x_533));
							Object Y_536 = Rt.add(rt.get(e.t_469, "y"), Rt.box(y_531));
							if (((((Rt.n(X_535) < 0.0) || (Rt.n(Y_536) < 0.0)) || Rt.ge(X_535, u7.W_25)) || Rt.ge(Y_536, u7.H_26))) {
								continue;
							}
							Object q_537 = rt.at(rt.get(ter_490, "type"), Rt.add(X_535, Rt.box((Rt.n(Y_536) * Rt.n(u7.W_25)))));
							if ((Rt.n(q_537) < 2.0)) {
								Rt.drop((salt_492++));
							}
							if (Rt.same(q_537, 7)) {
								Rt.drop((wet_491++));
							}
						}
					}
				}
			}
		}
		if ((((double) (salt_492) > 3.0) && !(Rt.truthy(fish_489)))) {
			Rt.drop(rt.m_push(F_488, Rt.arr("cooked_cod", "Cod", Rt.box(1.6))));
		}
		if ((((double) (wet_491) > 2.0) && !(Rt.truthy(fish_489)))) {
			Rt.drop(rt.m_push(F_488, Rt.arr("cooked_salmon", "Salmon", Rt.box(1))));
		}
		if (Rt.is(rt.get(e.r_473, "old"), "mushrooms")) {
			Rt.drop(rt.m_push(F_488, Rt.arr("brown_mushroom", "Mushrooms", Rt.box(1.5))));
		}
		if (Rt.truthy(rt.get(rt.get(e.S_471, "mile"), "bread"))) {
			Rt.drop(rt.m_push(F_488, Rt.arr("bread", "Bread", Rt.box(2.4))));
		}
		Object sum_493 = (Rt.truthy((t790 = rt.m_reduce(F_488, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous538_140((S468) f, a, b)), Rt.box(0)))) ? t790 : Rt.box(1));
		for (It i543 = rt.iter(F_488); i543.next(); ) {
			Object f_544 = i543.v;
			Rt.drop(add506_130(e, rt.at(f_544, 0), rt.at(f_544, 1), Rt.box((((Rt.n(rt.get(e.t_469, "food")) * 12.0) * rt.nat(f_544, 2)) / Rt.n(sum_493))), "food"));
		}
		Object lv_494 = ((Rt.same(rt.get(e.t_469, "tool"), 3) && (Rt.n(rt.get(e.r_473, "c")) < 0.4)) ? Rt.box(2) : rt.get(e.t_469, "tool"));
		Object M_495 = rt.at(Rt.arr("", "wooden", "stone", "iron", "diamond", "netherite"), lv_494);
		Object MN_496 = rt.at(Rt.arr("", "Wooden", "Stone", "Iron", "Diamond", "Netherite"), lv_494);
		if ((Rt.n(lv_494) > 3.0)) {
			{
				Rt.drop(add506_130(e, Rt.cat(M_495, "_pickaxe"), Rt.cat(MN_496, " pickaxes"), Rt.box(((double) (1) + (Rt.n(rt.get(e.t_469, "diamond")) / 3.0))), "tools"));
			}
		}
		Object lo_497 = ((Rt.n(lv_494) > 3.0) ? Rt.box(3) : lv_494);
		Object ln_498 = rt.at(Rt.arr("", "wooden", "stone", "iron"), lo_497);
		Object LN_499 = rt.at(Rt.arr("", "Wooden", "Stone", "Iron"), lo_497);
		if (Rt.truthy(lv_494)) {
			{
				double n_547 = ((Rt.n(rt.get(e.t_469, "pop")) * 0.12) * (0.4 + (0.6 * Rt.n(rt.get(e.r_473, "c")))));
				Rt.drop(add506_130(e, Rt.cat(ln_498, "_pickaxe"), Rt.cat(LN_499, " pickaxes"), Rt.box(((double) (1) + (n_547 * 0.7))), "tools"));
				Rt.drop(add506_130(e, Rt.cat(ln_498, "_axe"), Rt.cat(LN_499, " axes"), Rt.box(((double) (1) + (n_547 * 0.8))), "tools"));
				Rt.drop(add506_130(e, Rt.cat(ln_498, "_shovel"), Rt.cat(LN_499, " shovels"), Rt.box(((double) (1) + (n_547 * 0.6))), "tools"));
				Rt.drop(add506_130(e, Rt.cat(ln_498, "_hoe"), Rt.cat(LN_499, " hoes"), Rt.box(((double) (1) + n_547)), "tools"));
			}
		}
		if ((Rt.n(rt.get(e.t_469, "tool")) > 1.0)) {
			Rt.drop(add506_130(e, "torch", "Torches", Rt.box((Rt.n(rt.get(e.t_469, "pop")) * 1.5)), "tools"));
		}
		return Rt.GO;
	}
	static Object chests466500_142(S468 e) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object t792 = Rt.U;
		if ((Rt.n(rt.get(e.t_469, "tool")) > 2.0)) {
			Rt.drop(add506_130(e, "bucket", "Buckets", Rt.box(((double) (1) + (Rt.n(rt.get(e.t_469, "pop")) * 0.08))), "tools"));
		}
		if (Rt.truthy(rt.get(rt.get(e.S_471, "mile"), "bed"))) {
			Rt.drop(add506_130(e, "white_wool", "Wool", Rt.box((Rt.n(rt.get(e.t_469, "pop")) * h502_129(e, Rt.box(11)))), "goods"));
		}
		if (Rt.truthy(rt.get(rt.get(e.S_471, "mile"), "write"))) {
			{
				Rt.drop(add506_130(e, "paper", "Paper", Rt.box(((Rt.n(rt.get(e.t_469, "pop")) * h502_129(e, Rt.box(12))) * 0.6)), "goods"));
				if (Rt.truthy(rt.get(e.t_469, "bk"))) {
					Rt.drop(add506_130(e, "book", "Books", Rt.box(((double) (2) + (h502_129(e, Rt.box(13)) * 12.0))), "goods"));
				}
			}
		}
		if ((Rt.truthy(rt.get(rt.get(e.S_471, "mile"), "rail")) && (Rt.n(rt.get(e.t_469, "tool")) > 2.0))) {
			Rt.drop(add506_130(e, "rail", "Rails", Rt.box(((double) (8) + (h502_129(e, Rt.box(14)) * 40.0))), "goods"));
		}
		if ((Rt.truthy(rt.get(rt.get(e.S_471, "mile"), "potion")) && Rt.truthy(rt.call(u7.work_23, e.t_469, "heal")))) {
			Rt.drop(add506_130(e, "potion", "Pink potions", Rt.box(((double) (1) + (h502_129(e, Rt.box(15)) * 5.0))), "goods"));
		}
		Object G_501 = rt.at(Rt.ob(H791, Rt.arr("bell", "Bells", Rt.box(6)), Rt.arr("red_bed", "Beds", Rt.box(12)), Rt.arr("milk_bucket", "Milk, on its way to being cheese", Rt.box(9)), Rt.arr("oak_boat", "Boats", Rt.box(7)), Rt.arr("note_block", "Note blocks", Rt.box(5)), Rt.arr("iron_block", "Iron blocks", Rt.box(5)), Rt.arr("diamond_block", "Diamond blocks", Rt.box(1)), Rt.arr("barrel", "Barrels", Rt.box(14)), Rt.arr("chiseled_stone_bricks", "Carved stone", Rt.box(48)), Rt.arr("hay_block", "Hay bales", Rt.box(40))), (Rt.truthy((t792 = rt.get(e.t_469, "known"))) ? rt.get(rt.get(e.t_469, "known"), "good") : t792));
		if (Rt.truthy(G_501)) {
			Rt.drop(add506_130(e, rt.at(G_501, 0), rt.at(G_501, 1), Rt.add(rt.at(G_501, 2), Rt.box(((Rt.nOr(rt.get(rt.get(e.t_469, "known"), "n"), 0.0) * rt.nat(G_501, 2)) / 10.0))), "goods"));
		}
		return e.o_472;
	}
	static Object chests466_128(S7 e, Object p0) {
		final Rt rt = e.rt;
		S468 s468 = new S468(e);
		s468.t_469 = p0;
		Object q470 = chests466470_129(s468);
		if (q470 != Rt.GO) return q470;
		chests466487_137(s468);
		Object q500 = chests466500_142(s468);
		if (q500 != Rt.GO) return q500;
		return Rt.U;
	}
	static double h502_129(S468 e, Object p0) {
		final Rt rt = e.rt;
		final S7 u7 = e.up;
		Object n_505 = p0;
		return ((Rt.u32(Rt.i32(Rt.n(rt.call(u7.mix_22, rt.get(e.t_469, "u"), n_505))) >>> 0) % 1000.0) / 1000.0);
	}
	static Object add506_130(S468 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object t793 = Rt.U;
		S508 s508 = new S508(e);
		s508.id_509 = p0;
		Object n_510 = p1;
		Object c_511 = p2;
		Object g_512 = p3;
		c_511 = Rt.box(Math.floor(Rt.n(c_511)));
		if ((Rt.n(c_511) < 1.0)) {
			return Rt.U;
		}
		Object x_513 = rt.at(rt.m_filter(e.o_472, new Fn(s508, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous514_130((S508) f, a)))), 0);
		if (Rt.truthy(x_513)) {
			Rt.drop(rt.set((t793 = x_513), "c", Rt.add(rt.get(t793, "c"), c_511)));
		} else {
			Rt.drop(rt.m_push(e.o_472, Rt.ob(H794, s508.id_509, n_510, c_511, g_512)));
		}
		return Rt.U;
	}
	static boolean anonymous514_130(S508 e, Object p0) {
		final Rt rt = e.rt;
		Object q_517 = p0;
		return Rt.same(rt.get(q_517, "id"), e.id_509);
	}
	static Object anonymous518_139(S468 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t795 = Rt.U; Object t796 = Rt.U;
		Object id_521 = Rt.U;
		Object n_522 = Rt.U;
		Object w_523 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t795 = rt.row(p0)), (id_521 = rt.at(t795, 0))), (n_522 = rt.at(t795, 1))), (w_523 = rt.at(t795, 2))), t795));
		Object j_524 = p1;
		return Rt.arr(id_521, n_522, Rt.box((Rt.n(w_523) * Num.pow(h502_129(e, Rt.add(Rt.box(20), j_524)), 1.6))));
	}
	static double anonymous525_139(S468 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_528 = p0;
		Object y_529 = p1;
		return (rt.nat(y_529, 2) - rt.nat(x_528, 2));
	}
	static Object anonymous538_140(S468 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object s_541 = p0;
		Object f_542 = p1;
		return Rt.add(s_541, rt.at(f_542, 2));
	}
	static double dug549_149(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object i_552 = p0;
		Object d_553 = D71_21(e);
		Object q_554 = rt.at(rt.get(d_553, "q"), i_552);
		Object v_555 = rt.at(rt.get(d_553, "v"), i_552);
		return Math.min(1.0, Math.max((Rt.truthy(q_554) ? (Rt.n(q_554) / (double) (e.ROCK_29)) : 0.0), (Rt.truthy(v_555) ? (Rt.truthy(rt.at(v_555, 2)) ? 1.0 : (rt.nat(v_555, 0) / size97_28(e, i_552, rt.at(rt.get(rt.callM(e.k_8, "ter"), "ore"), i_552), rt.at(v_555, 3)))) : 0.0)));
	}
	static double cut556_149(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object i_559 = p0;
		return (Rt.nOr(rt.at(rt.get(D71_21(e), "w"), i_559), 0.0) / 100.0);
	}
	static Object vein560_150(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t797 = Rt.U;
		Object i_563 = p0;
		Object o_564 = rt.at(rt.get(rt.callM(e.k_8, "ter"), "ore"), i_563);
		if (!(Rt.truthy(o_564))) {
			return (Object) null;
		}
		Object v_565 = (Rt.truthy((t797 = rt.at(rt.get(D71_21(e), "v"), i_563))) ? t797 : Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0), Rt.box(0)));
		double s_566 = size97_28(e, i_563, o_564, rt.at(v_565, 3));
		return Rt.ob(H798, o_564, Rt.box((Rt.truthy(rt.at(v_565, 2)) ? 1.0 : Math.min(1.0, (rt.nat(v_565, 0) / s_566)))), Rt.box(Math.max(0.0, (Num.round(((s_566 - rt.nat(v_565, 0)) * 10.0)) / 10.0))), rt.at(v_565, 1), rt.at(v_565, 2), rt.at(v_565, 3), rt.at(v_565, 4));
	}
	static double soon567_151(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t799 = Rt.U;
		Object t_570 = p0;
		Object r_571 = p1;
		double s_572 = 0.0;
		for (It i573 = rt.iter((Rt.truthy((t799 = rt.get(r_571, "o"))) ? t799 : Rt.arr())); i573.next(); ) {
			Object i_574 = i573.v;
			if (Rt.same(rt.at(rt.get(rt.callM(e.k_8, "ter"), "ore"), i_574), 1)) {
				Rt.drop((s_572 = (s_572 + Math.max(0.0, open110_30(e, i_574, rt.get(t_570, "tool"))))));
			}
		}
		return s_572;
	}
	static Object mine575_153(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t800 = Rt.U; Object t801 = Rt.U;
		Object t_578 = p0;
		return (Rt.truthy((t801 = rt.get((Rt.truthy((t800 = rt.at(rt.get(D71_21(e), "t"), rt.get(t_578, "id")))) ? t800 : Rt.ob()), "old"))) ? t801 : "");
	}
	static double mark579_154(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object i_582 = p0;
		Object d_583 = D71_21(e);
		Object w_584 = rt.at(rt.get(d_583, "w"), i_582);
		double n_585 = (Rt.truthy(w_584) ? ((double) (1) + Math.floor((Rt.n(w_584) / 25.1))) : 0.0);
		if ((Rt.truthy(rt.at(rt.get(d_583, "q"), i_582)) || Rt.truthy(rt.at(rt.get(d_583, "v"), i_582)))) {
			Rt.drop((n_585 = (n_585 + ((5.0 * Math.ceil((dug549_149(e, i_582) * 10.0))) + (Rt.truthy(rt.at(rt.get(d_583, "v"), i_582)) ? (((double) (100) + (double) ((Rt.truthy(rt.at(rt.at(rt.get(d_583, "v"), i_582), 2)) ? 100 : 0))) + (double) ((Rt.truthy(rt.at(rt.at(rt.get(d_583, "v"), i_582), 4)) ? 200 : 0))) : 0.0)))));
		}
		return n_585;
	}
	static Object sites586_155(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_589 = p0;
		Object r_590 = rt.at(rt.get(D71_21(e), "t"), rt.get(t_589, "id"));
		return (Rt.truthy(r_590) ? Rt.ob(H802, rt.get(r_590, "wi"), rt.get(r_590, "si"), rt.m_slice(rt.get(r_590, "o"))) : Rt.ob(H802, Rt.box((-1)), Rt.box((-1)), Rt.arr()));
	}
	static Object load591_156(S7 e) {
		final Rt rt = e.rt;
		Object t804 = Rt.U;
		e.ck_42 = (Object) null;
		e.C_44 = (Object) null;
		Object d_594 = D71_21(e);
		Object o_595 = rt.get(rt.callM(e.k_8, "ter"), "ore");
		{
			final Object o596 = rt.get(d_594, "v");
			for (String i596 : rt.keysIn(o596)) {
				if (!rt.still(o596, i596)) continue;
				Object i_597 = i596;
				if ((Rt.truthy(rt.at(rt.at(rt.get(d_594, "v"), i_597), 3)) && !(Rt.truthy(rt.at(o_595, i_597))))) {
					Rt.drop(rt.put(o_595, i_597, (Rt.truthy((t804 = rt.at(rt.at(rt.get(d_594, "v"), i_597), 6))) ? t804 : Rt.box(1))));
				}
			}
		}
		return Rt.U;
	}
	static Object townEnd598_157(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_601 = p0;
		Rt.drop(rt.del(rt.get(D71_21(e), "t"), rt.get(t_601, "id")));
		return Rt.U;
	}
	static Object year602_158(S7 e) {
		final Rt rt = e.rt;
		Object S_605 = rt.callM(e.k_8, "S");
		for (It i606 = rt.iter(rt.m_slice(rt.get(S_605, "tl"))); i606.next(); ) {
			Object t_607 = i606.v;
			{
				if (!(Rt.truthy(rt.get(t_607, "pop")))) {
					continue;
				}
				Object r_609 = R75_22(e, t_607);
				Rt.drop(tools303_71(e, t_607, r_609));
				Rt.drop(ore319_78(e, t_607, r_609));
				Rt.drop(after374_103(e, t_607, r_609));
				Rt.drop(woods444_115(e, t_607, r_609));
				Rt.drop(quarry459_121(e, t_607, r_609));
			}
		}
		Rt.drop(regrow254_64(e));
		return Rt.U;
	}
	static double wood610_160(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t805 = Rt.U;
		Object v_613 = p0;
		Object t_614 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t805 = p1), (t_614 = rt.get(t805, "t"))), t805));
		Object r_615 = R75_22(e, t_614);
		return ((Rt.n(v_613) * edge151_41(e, t_614)) * ((rt.get(r_615, "wt") == Rt.U) ? 1.0 : (0.5 + (0.5 * Math.min(1.0, (Rt.n(rt.get(r_615, "f")) * 1.5))))));
	}
	static double stone616_161(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t806 = Rt.U;
		Object v_619 = p0;
		Object t_620 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t806 = p1), (t_620 = rt.get(t806, "t"))), t806));
		return ((Rt.n(v_619) * edge151_41(e, t_620)) * (Rt.truthy(rt.get(R75_22(e, t_620), "sx")) ? 0.6 : 1.0));
	}
	static double iron621_162(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t807 = Rt.U;
		Object v_624 = p0;
		Object t_625 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t807 = p1), (t_625 = rt.get(t807, "t"))), t807));
		return amount164_43(e, t_625, Rt.box(1));
	}
	static double diamond626_162(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t808 = Rt.U;
		Object v_629 = p0;
		Object t_630 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t808 = p1), (t_630 = rt.get(t808, "t"))), t808));
		return amount164_43(e, t_630, Rt.box(2));
	}
	static Object birth631_163(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t809 = Rt.U;
		Object v_634 = p0;
		Object t_635 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t809 = p1), (t_635 = rt.get(t809, "t"))), t809));
		Object r_636 = rt.at(rt.get(D71_21(e), "t"), rt.get(t_635, "id"));
		return ((((Rt.truthy(r_636) && Rt.truthy(rt.get(r_636, "dry"))) && !(Rt.truthy(rt.get(r_636, "buy")))) && ((Rt.n(rt.call(e.year_17)) - Rt.n(rt.get(r_636, "dry"))) < 40.0)) ? Rt.box((Rt.n(v_634) * 0.95)) : v_634);
	}
	static Object approval637_164(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t810 = Rt.U;
		Object v_640 = p0;
		Object t_641 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t810 = p1), (t_641 = rt.get(t810, "t"))), t810));
		Object r_642 = rt.at(rt.get(D71_21(e), "t"), rt.get(t_641, "id"));
		return ((Rt.truthy(r_642) && (Rt.n(rt.get(r_642, "c")) < 0.5)) ? Rt.box((Rt.n(v_640) - 0.8)) : v_640);
	}
	static Object relation643_165(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t811 = Rt.U;
		Object v_646 = p0;
		Object A_647 = Rt.U;
		Object B_648 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t811 = p1), (A_647 = rt.get(t811, "A"))), (B_648 = rt.get(t811, "B"))), t811));
		Object S_649 = rt.callM(e.k_8, "S");
		Object d_650 = D71_21(e);
		for (It i651 = rt.iter(rt.get(S_649, "tl")); i651.next(); ) {
			Object t_652 = i651.v;
			{
				Object r_654 = rt.at(rt.get(d_650, "t"), rt.get(t_652, "id"));
				if ((!(Rt.truthy(r_654)) || !(Rt.truthy(rt.get(r_654, "buy"))))) {
					continue;
				}
				Object u_655 = T80_23(e, rt.get(r_654, "buy"));
				if ((Rt.truthy(u_655) && ((Rt.same(rt.get(t_652, "clan"), rt.get(A_647, "id")) && Rt.same(rt.get(u_655, "clan"), rt.get(B_648, "id"))) || (Rt.same(rt.get(t_652, "clan"), rt.get(B_648, "id")) && Rt.same(rt.get(u_655, "clan"), rt.get(A_647, "id")))))) {
					return Rt.add(v_646, Rt.box(0.35));
				}
			}
		}
		return v_646;
	}
	static Object free656_166(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t812 = Rt.U; Object t813 = Rt.U; Object t814 = Rt.U;
		Object v_659 = p0;
		Object i_660 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t812 = p1), (i_660 = rt.get(t812, "i"))), t812));
		Object d_661 = D71_21(e);
		return (Rt.truthy((t814 = (Rt.truthy((t813 = v_659)) ? Rt.box(!((rt.nat(rt.get(d_661, "q"), i_660) > 8.0))) : t813))) ? Rt.box(!((Rt.truthy(rt.at(rt.get(d_661, "v"), i_660)) && Rt.truthy(rt.at(rt.at(rt.get(d_661, "v"), i_660), 1))))) : t814);
	}
	static Object site662_167(S7 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t815 = Rt.U;
		Object v_665 = p0;
		Object x_666 = Rt.U;
		Object y_667 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t815 = p1), (x_666 = rt.get(t815, "x"))), (y_667 = rt.get(t815, "y"))), t815));
		Object d_668 = D71_21(e);
		{
			final Object o669 = rt.get(d_668, "v");
			for (String i669 : rt.keysIn(o669)) {
				if (!rt.still(o669, i669)) continue;
				Object i_670 = i669;
				if (((Rt.truthy(rt.at(rt.at(rt.get(d_668, "v"), i_670), 2)) && (Math.abs(((Rt.n(i_670) % Rt.n(e.W_25)) - Rt.n(x_666))) < 5.0)) && (Math.abs(((double) ((Rt.i32((Rt.n(i_670) / Rt.n(e.W_25))) | 0)) - Rt.n(y_667))) < 5.0))) {
					Rt.drop((v_665 = Rt.box((Rt.n(v_665) - 5.0))));
				}
			}
		}
		return v_665;
	}
	static Object town671_170(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object t_674 = p0;
		if (Rt.truthy(rt.get(t_674, "end"))) {
			return Rt.arr();
		}
		Object S_675 = rt.callM(e.k_8, "S");
		Object r_676 = rt.at(rt.get(D71_21(e), "t"), rt.get(t_674, "id"));
		Object o_677 = Rt.arr();
		if (!(Rt.truthy(r_676))) {
			return o_677;
		}
		if (Rt.truthy(rt.get(r_676, "wt"))) {
			Rt.drop(rt.m_push(o_677, Rt.arr("Woods", Rt.cat(pc681_170(e, rt.get(r_676, "f")), " standing", (Rt.truthy(rt.get(r_676, "pl")) ? Rt.cat(", replanting since year ", rt.get(r_676, "pl")) : "")))));
		}
		if ((Rt.n(rt.get(r_676, "si")) >= 0.0)) {
			Rt.drop(rt.m_push(o_677, Rt.arr("Quarry", Rt.cat(pc681_170(e, Rt.box(dug549_149(e, rt.get(r_676, "si")))), " dug", (Rt.truthy(rt.get(r_676, "qd")) ? Rt.cat(", ", rt.get(r_676, "qd"), " finished") : "")))));
		} else {
			if (Rt.truthy(rt.get(r_676, "qd"))) {
				Rt.drop(rt.m_push(o_677, Rt.arr("Quarries", Rt.cat(rt.get(r_676, "qd"), " finished"))));
			}
		}
		Object n_679 = rt.len(rt.m_filter(rt.get(r_676, "o"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous685_172((S7) f, a)))));
		double g_680 = (rt.nlen(rt.get(r_676, "o")) - Rt.n(n_679));
		if (Rt.truthy(n_679)) {
			{
				double y_690 = (soon567_151(e, t_674, r_676) / Math.max(0.1, (Rt.n(n_679) * 0.2)));
				Rt.drop(rt.m_push(o_677, Rt.arr("Iron", Rt.cat(n_679, " ", (Rt.same(n_679, 1) ? "mine" : "mines"), ", good for about ", ((y_690 > 150.0) ? "as long as anyone can plan" : rt.call(e.yrs_19, Rt.box(Math.max(1.0, (Num.round((y_690 / 5.0)) * 5.0)))))))));
			}
		} else {
			if ((Rt.truthy(rt.get(r_676, "dry")) || Rt.truthy(rt.get(r_676, "buy")))) {
				Rt.drop(rt.m_push(o_677, Rt.arr("Iron", Rt.cat((Rt.truthy(rt.get(r_676, "dry")) ? Rt.cat("ran out in year ", rt.get(r_676, "dry")) : "none of its own"), (Rt.truthy(rt.get(r_676, "buy")) ? Rt.cat(", bought from {t:", rt.get(r_676, "buy"), "}") : "")))));
			}
		}
		if (Rt.truthy(g_680)) {
			Rt.drop(rt.m_push(o_677, Rt.arr("Diamonds", Rt.cat(Rt.str(g_680), " ", ((g_680 == 1) ? "mine" : "mines")))));
		}
		if ((Rt.n(rt.get(t_674, "tool")) > 2.0)) {
			Rt.drop(rt.m_push(o_677, Rt.arr("Tools", ((Rt.n(rt.get(r_676, "c")) > 0.85) ? "in good order" : ((Rt.n(rt.get(r_676, "c")) > 0.6) ? "getting worn" : ((Rt.n(rt.get(r_676, "c")) > 0.35) ? "mostly blunt" : "mostly handles"))))));
		}
		if ((Rt.truthy(rt.get(r_676, "old")) && Rt.truthy(rt.get(r_676, "dry")))) {
			Rt.drop(rt.m_push(o_677, Rt.arr("The old mine", rt.at(rt.at(e.USES_60, rt.get(r_676, "old")), 1))));
		}
		return o_677;
	}
	static Object pc681_170(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object v_684 = p0;
		return Rt.cat(Rt.str(Num.round((Rt.n(v_684) * 100.0))), "%");
	}
	static boolean anonymous685_172(S7 e, Object p0) {
		final Rt rt = e.rt;
		Object i_688 = p0;
		return Rt.same(rt.at(rt.get(rt.callM(e.k_8, "ter"), "ore"), i_688), 1);
	}
	static Object world691_174(S7 e) {
		final Rt rt = e.rt;
		Object d_694 = D71_21(e);
		Object o_695 = Rt.arr();
		int e_696 = 0;
		int w_697 = 0;
		int q_698 = 0;
		{
			final Object o700 = rt.get(d_694, "v");
			for (String i700 : rt.keysIn(o700)) {
				if (!rt.still(o700, i700)) continue;
				Object i_701 = i700;
				if (Rt.truthy(rt.at(rt.at(rt.get(d_694, "v"), i_701), 2))) {
					Rt.drop((e_696++));
				} else {
					if (Rt.truthy(rt.at(rt.at(rt.get(d_694, "v"), i_701), 1))) {
						Rt.drop((w_697++));
					}
				}
			}
		}
		{
			final Object o702 = rt.get(d_694, "q");
			for (String i702 : rt.keysIn(o702)) {
				if (!rt.still(o702, i702)) continue;
				Object i_703 = i702;
				if ((Rt.n(rt.at(rt.get(d_694, "q"), i_703)) >= ((double) (e.ROCK_29) - 0.2))) {
					Rt.drop((q_698++));
				}
			}
		}
		Object c_699 = rt.len(rt.keys(rt.get(d_694, "w")));
		if ((((w_697) != 0) || ((e_696) != 0))) {
			Rt.drop(rt.m_push(o_695, Rt.arr("Mines", Rt.cat(Rt.str((double) (w_697)), " working", (((e_696) != 0) ? Rt.cat(", ", Rt.str((double) (e_696)), " empty") : ""), (Rt.truthy(rt.get(d_694, "nf")) ? Rt.cat(", ", rt.get(d_694, "nf"), " found by accident") : "")))));
		}
		if (((q_698) != 0)) {
			Rt.drop(rt.m_push(o_695, Rt.arr("Hills turned into holes", Rt.str(Rt.str((double) (q_698))))));
		}
		if (Rt.truthy(c_699)) {
			Rt.drop(rt.m_push(o_695, Rt.arr("Woods growing back", Rt.cat(c_699, " ", (Rt.same(c_699, 1) ? "patch" : "patches")))));
		}
		return o_695;
	}
}
