// Made by mod/core/tools/aot.js from src/city/walls.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_city_walls {
	public static final String FROM = "src/city/walls.js", HASH = "d6ba5d38afeea976";
	static final Shape H894 = Rt.shape("attach", "sig", "tile", "has", "near", "gates", "gateAt", "walk", "info", "_geo", "_tops");
	static final Shape H899 = Rt.shape("x", "z", "ax");
	static final Shape H901 = Rt.shape("x", "z", "q");
	static final Shape H902 = Rt.shape("w", "p", "key", "n", "N", "X", "Z", "TX", "TZ", "R", "gates", "gc", "tow", "tops", "at");
	static final Shape H912 = Rt.shape("key", "T", "on", "lo", "sum");
	static final Shape H936 = Rt.shape("x", "y", "z", "t", "s", "r");
	static final Shape H953 = Rt.shape("x", "z", "ax", "tile");
	static final Shape H959 = Rt.shape("kind", "id", "title", "why");
	static final Shape H960 = Rt.shape("y", "t", "e");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S5 extends Frame { final S2 up; int W_6; int M_7; Object Sim_8 = Rt.U; Object S0_9 = Rt.U; Object wv_10 = Rt.U; Object sv_11 = Rt.U; int mm_12; Object TI_13 = Rt.U; Object GEO_14 = Rt.U; Object SEEN_15 = Rt.U; Object L_17 = Rt.U; Object HIGH_24 = Rt.U; Object HALF_25 = Rt.U; Object DX_26 = Rt.U; Object DZ_27 = Rt.U; Object PAL_37 = Rt.U; Object Walls_41 = Rt.U; S5(S2 up) { super(up.rt); this.up = up; } }
	static final class S107 extends Frame { final S5 up; Object S_108 = Rt.U; S107(S5 up) { super(up.rt); this.up = up; } }
	static final class S117 extends Frame { final S107 up; Object w_118 = Rt.U; S117(S107 up) { super(up.rt); this.up = up; } }
	static final class S140 extends Frame { final S5 up; Object w_141 = Rt.U; Object S_143 = Rt.U; Object n_145 = Rt.U; Object P_146 = Rt.U; Object X_150 = Rt.U; Object Z_151 = Rt.U; Object R_152 = Rt.U; Object gates_154 = Rt.U; Object leaves_157 = Rt.U; Object F_158 = Rt.U; Object N_161 = Rt.U; Object at_162 = Rt.U; Object TX_163 = Rt.U; Object TZ_164 = Rt.U; Object tow_169 = Rt.U; S140(S5 up) { super(up.rt); this.up = up; } }
	static final class S193 extends Frame { final S140 up; Object J_197 = Rt.U; S193(S140 up) { super(up.rt); this.up = up; } }
	static final class S323 extends Frame { final S140 up; double c_324; S323(S140 up) { super(up.rt); this.up = up; } }
	static final class S361 extends Frame { final S5 up; Object G_362 = Rt.U; Object key_364 = Rt.U; Object N_365 = Rt.U; Object X_366 = Rt.U; Object Z_367 = Rt.U; Object w_370 = Rt.U; Object at_371 = Rt.U; Object T_372 = Rt.U; Object on_373 = Rt.U; Object lo_374 = Rt.U; double K_375; S361(S5 up) { super(up.rt); this.up = up; } }
	static final class S499 extends Frame { final S5 up; Object i_500 = Rt.U; Object w_501 = Rt.U; Object c_502 = Rt.U; Object out_503 = Rt.U; Object used_504 = Rt.U; Object G_506 = Rt.U; Object T_508 = Rt.U; Object on_509 = Rt.U; double x0_511; double z0_512; Object mat_513 = Rt.U; Object P_514 = Rt.U; boolean wood_515; Object hw_516 = Rt.U; Object tower_517 = Rt.U; Object gate_518 = Rt.U; Object r_519 = Rt.U; Object col_522 = Rt.U; Object mossy_523 = Rt.U; Object log_524 = Rt.U; Object plank_525 = Rt.U; Object B_526 = Rt.U; Object stairs_537 = Rt.U; S499(S5 up) { super(up.rt); this.up = up; } }
	static final class S603 extends Frame { final S499 up; double z_604; S603(S499 up) { super(up.rt); this.up = up; } }
	static final class S605 extends Frame { final S603 up; double x_606; S605(S603 up) { super(up.rt); this.up = up; } }
	static final class S607 extends Frame { final S605 up; Object q_610 = Rt.U; Object side_611 = Rt.U; Object t_615 = Rt.U; Object D_616 = Rt.U; boolean whole_617; Object y1_618 = Rt.U; Object y0_619 = Rt.U; S607(S605 up) { super(up.rt); this.up = up; } }
	static final class S671 extends Frame { final S499 up; boolean round_674; Object X_678 = Rt.U; Object Z_679 = Rt.U; S671(S499 up) { super(up.rt); this.up = up; } }
	static final class S716 extends Frame { final S499 up; Object l_718 = Rt.U; Object D_719 = Rt.U; Object g_720 = Rt.U; Object y_721 = Rt.U; Object wide_722 = Rt.U; int deep_723; Object sill_725 = Rt.U; Object roof_726 = Rt.U; boolean full_727; Object tall_728 = Rt.U; S716(S499 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		Rt.drop(rt.call(new Fn(s2, "anonymous", 0, (f, n, a, b, c, r) -> anonymous3_15((S2) f))));
		return Rt.U;
	}
	static Object anonymous3_15(S2 e) {
		final Rt rt = e.rt;
		S5 s5 = new S5(e);
		Object tile_38 = new Fn(s5, "tile", 1, (f, n, a, b, c, r) -> tile488_90((S5) f, a));
		s5.W_6 = 96;
		s5.M_7 = 16;
		s5.Sim_8 = (Object) null;
		s5.S0_9 = (Object) null;
		s5.wv_10 = Rt.box((-1));
		s5.sv_11 = Rt.box((-1));
		s5.mm_12 = (-1);
		s5.TI_13 = Rt.ob();
		s5.GEO_14 = Rt.ob();
		s5.SEEN_15 = rt.make("Uint8Array", Rt.box(((double) (s5.W_6) * (double) (s5.W_6))));
		s5.L_17 = (Object) null;
		s5.HIGH_24 = Rt.arr(Rt.box(0), Rt.box(4), Rt.box(5), Rt.box(6), Rt.box(6));
		s5.HALF_25 = Rt.arr(Rt.box(0), Rt.box(0.73), Rt.box(1.55), Rt.box(1.55), Rt.box(1.55));
		s5.DX_26 = Rt.arr(Rt.box(1), Rt.box(0), Rt.box((-1)), Rt.box(0));
		s5.DZ_27 = Rt.arr(Rt.box(0), Rt.box(1), Rt.box(0), Rt.box((-1)));
		s5.PAL_37 = rt.plus(rt.plus(rt.plus(Rt.ob(), "2", Rt.arr("cobble", "cobble", "andesite", "mossy", "mossy", "cobble", "cobble", "cobble")), "3", Rt.arr("stonebrick", "stonebrick", "stonebrick", "mossbrick", "crackbrick", "stonebrick", "stonebrick", "polandesite")), "4", Rt.arr("sandstone", "sandstone", "smoothsand", "sandstone", "sand", "sandstone", "cutsand", "cutsand"));
		s5.Walls_41 = Rt.ob(H894, new Fn(s5, "attach", 1, (f, n, a, b, c, r) -> attach813_147((S5) f, a)), new Fn(s5, "sig", 1, (f, n, a, b, c, r) -> sig817_148((S5) f, a)), tile_38, new Fn(s5, "has", 2, (f, n, a, b, c, r) -> Rt.box(has833_149((S5) f, a, b))), new Fn(s5, "near", 2, (f, n, a, b, c, r) -> Rt.box(near838_149((S5) f, a, b))), new Fn(s5, "gates", 1, (f, n, a, b, c, r) -> gates843_150((S5) f, a)), new Fn(s5, "gateAt", 1, (f, n, a, b, c, r) -> Rt.box(gateAt852_151((S5) f, a))), new Fn(s5, "walk", 1, (f, n, a, b, c, r) -> walk859_152((S5) f, a)), new Fn(s5, "info", 3, (f, n, a, b, c, r) -> info873_153((S5) f, a, b, c)), new Fn(s5, "_geo", 1, (f, n, a, b, c, r) -> _geo886_154((S5) f, a)), new Fn(s5, "_tops", 1, (f, n, a, b, c, r) -> _tops890_154((S5) f, a)));
		if (!Rt.is(rt.typeofGlob("module"), "undefined")) {
			Rt.drop(rt.set(rt.glob("module"), "exports", s5.Walls_41));
		} else {
			Rt.drop(rt.set(rt.glob("window"), "Walls", s5.Walls_41));
		}
		return Rt.U;
	}
	static Object land42_17(S5 e) {
		final Rt rt = e.rt;
		if (!Rt.is(rt.typeofGlob("Land"), "undefined")) {
			return rt.glob("Land");
		}
		if ((!Rt.is(rt.typeofGlob("module"), "undefined") && Rt.is(rt.typeofGlob("require"), "function"))) {
			{
				try {
					{
						return rt.call(rt.glob("require"), "./land.js");
					}
				} catch (RuntimeException | StackOverflowError x47) {
					Object e_48 = Rt.U;
					Rt.drop((e_48 = rt.caught(x47)));
					{
						return (Object) null;
					}
				}
			}
		}
		return (Object) null;
	}
	static Object height50_18(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_53 = p0;
		Object z_54 = p1;
		try {
			{
				return (Rt.truthy(e.L_17) ? rt.callM(e.L_17, "height", x_53, z_54) : Rt.box(64));
			}
		} catch (RuntimeException | StackOverflowError x56) {
			Object e_57 = Rt.U;
			Rt.drop((e_57 = rt.caught(x56)));
			{
				return Rt.box(64);
			}
		}
	}
	static boolean wetAt59_18(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_62 = p0;
		Object z_63 = p1;
		try {
			{
				return !(!(((Rt.truthy(e.L_17) && Rt.truthy(rt.get(e.L_17, "water"))) && Rt.truthy(rt.callM(e.L_17, "water", x_62, z_63)))));
			}
		} catch (RuntimeException | StackOverflowError x65) {
			Object e_66 = Rt.U;
			Rt.drop((e_66 = rt.caught(x65)));
			{
				return false;
			}
		}
	}
	static Object level68_18(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_71 = p0;
		Object z_72 = p1;
		try {
			{
				return ((Rt.truthy(e.L_17) && Rt.truthy(rt.get(e.L_17, "level"))) ? rt.callM(e.L_17, "level", x_71, z_72) : Rt.box(62));
			}
		} catch (RuntimeException | StackOverflowError x74) {
			Object e_75 = Rt.U;
			Rt.drop((e_75 = rt.caught(x74)));
			{
				return Rt.box(62);
			}
		}
	}
	static double hash77_19(S5 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object a_80 = p0;
		Object b_81 = p1;
		Object c_82 = p2;
		int h_83 = ((((Rt.i32(Rt.n(a_80)) | 0) * Rt.i32(2654435761.0)) ^ (Rt.i32(((double) ((Rt.i32(Rt.n(b_81)) | 0)) + (double) (23505))) * Rt.i32(2246822507.0))) ^ (Rt.i32(((double) ((Rt.i32(Rt.n(c_82)) | 0)) + (double) (77))) * Rt.i32(3266489909.0)));
		Rt.drop((h_83 = (h_83 ^ (h_83 >>> 15))));
		h_83 = (h_83 * 739982445);
		Rt.drop((h_83 = (h_83 ^ (h_83 >>> 13))));
		return (Rt.u32(h_83 >>> 0) / 4294967296.0);
	}
	static double soft84_20(S5 e, Object p0, Object p1, int p2) {
		final Rt rt = e.rt;
		Object x_87 = p0;
		Object z_88 = p1;
		int k_89 = p2;
		double X_90 = Math.floor((Rt.n(x_87) / 4.0));
		double Z_91 = Math.floor((Rt.n(z_88) / 4.0));
		double a_92 = ((Rt.n(x_87) / 4.0) - X_90);
		double b_93 = ((Rt.n(z_88) / 4.0) - Z_91);
		return ((((hash77_19(e, Rt.box(X_90), Rt.box(Z_91), Rt.box(k_89)) * (1.0 - a_92)) + (hash77_19(e, Rt.box((X_90 + (double) (1))), Rt.box(Z_91), Rt.box(k_89)) * a_92)) * (1.0 - b_93)) + (((hash77_19(e, Rt.box(X_90), Rt.box((Z_91 + (double) (1))), Rt.box(k_89)) * (1.0 - a_92)) + (hash77_19(e, Rt.box((X_90 + (double) (1))), Rt.box((Z_91 + (double) (1))), Rt.box(k_89)) * a_92)) * b_93));
	}
	static Object clamp94_21(S5 e, Object p0, double p1, double p2) {
		final Rt rt = e.rt;
		Object v_97 = p0;
		double a_98 = p1;
		double b_99 = p2;
		return ((Rt.n(v_97) < a_98) ? Rt.box(a_98) : ((Rt.n(v_97) > b_99) ? Rt.box(b_99) : v_97));
	}
	static boolean drawn100_24(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object w_103 = p0;
		Object c_104 = p1;
		return (!Rt.same(rt.at(rt.get(w_103, "f"), c_104), 1) && ((rt.nat(rt.get(w_103, "h"), c_104) > 0.0) || Rt.is(rt.get(w_103, "s"), "build")));
	}
	static boolean fresh105_25(S5 e) {
		final Rt rt = e.rt;
		Object t895 = Rt.U; Object t896 = Rt.U;
		S107 s107 = new S107(e);
		if (!(Rt.truthy(e.Sim_8))) {
			{
				if ((!Rt.is(rt.typeofGlob("window"), "undefined") && Rt.truthy(rt.get(rt.glob("window"), "Sim")))) {
					e.Sim_8 = rt.get(rt.glob("window"), "Sim");
				} else {
					if ((!Rt.is(rt.typeofGlob("module"), "undefined") && Rt.is(rt.typeofGlob("require"), "function"))) {
						try {
							{
								e.Sim_8 = rt.call(rt.glob("require"), "../rules/sim.js");
							}
						} catch (RuntimeException | StackOverflowError x113) {
							Object e_114 = Rt.U;
							Rt.drop((e_114 = rt.caught(x113)));
							{
								return false;
							}
						}
					}
				}
			}
		}
		s107.S_108 = (Rt.truthy((t895 = e.Sim_8)) ? rt.callM(e.Sim_8, "S") : t895);
		if ((!(Rt.truthy(s107.S_108)) || !(Rt.truthy(rt.get(s107.S_108, "walls"))))) {
			{
				e.TI_13 = Rt.ob();
				e.S0_9 = (Object) null;
				return false;
			}
		}
		if (((Rt.same(s107.S_108, e.S0_9) && Rt.same(rt.get(rt.get(s107.S_108, "walls"), "v"), e.wv_10)) && Rt.same(rt.get(s107.S_108, "v"), e.sv_11))) {
			return true;
		}
		boolean again_109 = !Rt.same(s107.S_108, e.S0_9);
		e.S0_9 = s107.S_108;
		e.wv_10 = rt.get(rt.get(s107.S_108, "walls"), "v");
		e.sv_11 = rt.get(s107.S_108, "v");
		e.mm_12 = (-1);
		e.TI_13 = Rt.ob();
		Rt.drop(rt.m_fill(e.SEEN_15, Rt.box(0)));
		Object keep_110 = (again_109 ? Rt.ob() : e.GEO_14);
		e.GEO_14 = Rt.ob();
		for (It i117 = rt.iter(rt.get(rt.get(s107.S_108, "walls"), "l")); i117.next(); ) {
			S117 s117 = new S117(s107);
			Rt.drop((s117.w_118 = i117.v));
			{
				Object key_120 = rt.get(s117.w_118, "s");
				for (It i122 = rt.iter(rt.get(s117.w_118, "p")); i122.next(); ) {
					Object i_123 = i122.v;
					Rt.drop((key_120 = Rt.cat(key_120, Rt.cat((Rt.truthy((t896 = rt.at(rt.get(s107.S_108, "rd"), i_123))) ? t896 : Rt.box(0)), "", Rt.str((double) ((Rt.truthy(rt.at(rt.get(s107.S_108, "rd"), Rt.add(i_123, Rt.box(1)))) ? 1 : 0))), Rt.str((double) ((Rt.truthy(rt.at(rt.get(s107.S_108, "rd"), (Rt.n(i_123) - 1.0))) ? 1 : 0))), Rt.str((double) ((Rt.truthy(rt.at(rt.get(s107.S_108, "rd"), Rt.add(i_123, Rt.box(e.W_6)))) ? 1 : 0))), Rt.str((double) ((Rt.truthy(rt.at(rt.get(s107.S_108, "rd"), (Rt.n(i_123) - (double) (e.W_6)))) ? 1 : 0))), (Rt.truthy(rt.at(rt.get(s107.S_108, "bl"), i_123)) ? "b" : "")))));
				}
				Rt.drop((key_120 = Rt.add(key_120, rt.m_join(rt.get(s117.w_118, "f"), ""))));
				Object o_121 = rt.at(keep_110, rt.get(s117.w_118, "id"));
				Rt.drop(rt.put(e.GEO_14, rt.get(s117.w_118, "id"), ((((Rt.truthy(o_121) && Rt.same(rt.get(o_121, "w"), s117.w_118)) && Rt.same(rt.get(o_121, "p"), rt.get(s117.w_118, "p"))) && Rt.same(rt.get(o_121, "key"), key_120)) ? o_121 : line138_33(e, s117.w_118, key_120, s107.S_108))));
				Rt.drop(rt.set(rt.at(e.GEO_14, rt.get(s117.w_118, "id")), "tops", ((Rt.truthy(o_121) && Rt.same(rt.at(e.GEO_14, rt.get(s117.w_118, "id")), o_121)) ? rt.get(o_121, "tops") : (Object) null)));
				Rt.drop(rt.m_forEach(rt.get(s117.w_118, "p"), new Fn(s117, "anonymous", 2, (f, n, a, b, c, r) -> anonymous124_29((S117) f, a, b))));
			}
		}
		return true;
	}
	static Object anonymous124_29(S117 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S5 u5 = e.up.up;
		final S107 u107 = e.up;
		Object t897 = Rt.U;
		Object i_127 = p0;
		Object c_128 = p1;
		boolean near_129 = (drawn100_24(u5, e.w_118, c_128) || ((Rt.same(rt.at(rt.get(e.w_118, "f"), c_128), 1) && !(Rt.truthy(rt.at(rt.get(u107.S_108, "bl"), i_127)))) && (((rt.nlen(rt.get(e.w_118, "p")) > 1.0) && ((Rt.n(nb131_32(u5, e.w_118, c_128, Rt.box(1))) >= 0.0) && drawn100_24(u5, e.w_118, nb131_32(u5, e.w_118, c_128, Rt.box(1))))) || ((Rt.n(nb131_32(u5, e.w_118, c_128, Rt.box((-1)))) >= 0.0) && drawn100_24(u5, e.w_118, nb131_32(u5, e.w_118, c_128, Rt.box((-1))))))));
		if (near_129) {
			{
				Rt.drop(rt.nput(u5.SEEN_15, i_127, (double) (1)));
				Rt.drop(rt.m_push(rt.put(u5.TI_13, i_127, (Rt.truthy((t897 = rt.at(u5.TI_13, i_127))) ? t897 : Rt.arr())), Rt.arr(e.w_118, c_128)));
			}
		}
		return Rt.U;
	}
	static Object nb131_32(S5 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object w_134 = p0;
		Object c_135 = p1;
		Object d_136 = p2;
		Object n_137 = rt.len(rt.get(w_134, "p"));
		if (Rt.truthy(rt.get(w_134, "o"))) {
			return (((Rt.n(Rt.add(c_135, d_136)) < 0.0) || Rt.ge(Rt.add(c_135, d_136), n_137)) ? Rt.box((-1)) : Rt.add(c_135, d_136));
		}
		return Rt.box((Rt.n(Rt.add(Rt.add(c_135, d_136), n_137)) % Rt.n(n_137)));
	}
	static Object line138144_34(S140 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		e.n_145 = rt.len(rt.get(e.w_141, "p"));
		e.P_146 = rt.get(e.w_141, "p");
		e.X_150 = Rt.arr();
		e.Z_151 = Rt.arr();
		e.R_152 = Rt.arr();
		Object D_153 = Rt.arr();
		e.gates_154 = Rt.arr();
		e.leaves_157 = Rt.arr();
		{
			int c_192 = 0;
			for (; ((double) (c_192) < Rt.n(e.n_145)); Rt.drop((c_192++))) {
				{
					S193 s193 = new S193(e);
					Object i_194 = rt.at(e.P_146, c_192);
					if (!(((rd170_34(e, i_194)) != 0))) {
						{
							Rt.drop(rt.m_push(e.leaves_157, (Object) null));
							continue;
						}
					}
					int a_195 = into187_36(e, (double) (c_192));
					int b_196 = out183_36(e, (double) (c_192));
					if (((double) (a_195) < 0.0)) {
						a_195 = b_196;
					}
					if (((double) (b_196) < 0.0)) {
						b_196 = a_195;
					}
					s193.J_197 = Rt.arr(Rt.add(i_194, Rt.box(1)), Rt.add(i_194, Rt.box(u5.W_6)), Rt.box((Rt.n(i_194) - 1.0)), Rt.box((Rt.n(i_194) - (double) (u5.W_6))));
					Object o_198 = ((b_196 == a_195) ? Rt.arr(Rt.box((((double) (a_195) + (double) (3)) % 4.0))) : ((b_196 == (((double) (a_195) + (double) (1)) % 4.0)) ? Rt.arr(Rt.box(a_195), Rt.box((((double) (a_195) + (double) (3)) % 4.0))) : Rt.arr()));
					Object G_199 = rt.m_filter(o_198, new Fn(s193, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous202_38((S193) f, a))));
					int all_200 = 0;
					for (It i206 = rt.iter(s193.J_197); i206.next(); ) {
						Object j_207 = i206.v;
						if (((rd170_34(e, j_207)) != 0)) {
							Rt.drop((all_200++));
						}
					}
					if ((!(Rt.truthy(rt.len(G_199))) && ((double) (all_200) < 2.0))) {
						for (It i208 = rt.iter(o_198); i208.next(); ) {
							Object r_209 = i208.v;
							if ((Rt.truthy(rt.at(rt.get(e.S_143, "bl"), rt.at(s193.J_197, r_209))) && !(Rt.truthy(rt.len(G_199))))) {
								Rt.drop(rt.m_push(G_199, r_209));
							}
						}
					}
					Rt.drop(rt.m_push(e.leaves_157, G_199));
				}
			}
		}
		e.F_158 = rt.get(e.w_141, "f");
		if ((!(Rt.truthy(rt.get(e.w_141, "o"))) && !(rt.m_some(e.F_158, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous210_40((S140) f, a, b)))))) {
			{
				int b_216 = (-1);
				double bs_217 = (double) ((-1));
				{
					int c_219 = 0;
					for (; ((double) (c_219) < Rt.n(e.n_145)); Rt.drop((c_219++))) {
						if (((((!(Rt.truthy(rt.at(e.F_158, c_219))) && !(Rt.truthy(rt.at(e.F_158, (((double) (c_219) + (double) (1)) % Rt.n(e.n_145)))))) && !(Rt.truthy(rt.at(e.F_158, ((Rt.n(Rt.add(Rt.box(c_219), e.n_145)) - 1.0) % Rt.n(e.n_145)))))) && !(Rt.truthy(rt.at(e.leaves_157, c_219)))) && (into187_36(e, (double) (c_219)) == out183_36(e, (double) (c_219))))) {
							{
								double s_221 = hash77_19(u5, rt.at(e.P_146, c_219), Rt.box(6), Rt.box(1));
								if ((s_221 > bs_217)) {
									{
										bs_217 = s_221;
										b_216 = c_219;
									}
								}
							}
						}
					}
				}
				if (((double) (b_216) >= 0.0)) {
					{
						e.F_158 = rt.m_slice(e.F_158);
						Rt.drop(rt.nput(e.F_158, b_216, (double) (3)));
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object line138160_46(S140 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double t898 = 0;
		{
			int c_248 = 0;
			for (; ((double) (c_248) < Rt.n(e.n_145)); Rt.drop((c_248++))) {
				{
					int b_250 = out183_36(e, (double) (c_248));
					int a_251 = into187_36(e, (double) (c_248));
					if ((((double) (a_251) < 0.0) && ((double) (b_250) < 0.0))) {
						a_251 = (b_250 = 0);
					} else {
						if (((double) (a_251) < 0.0)) {
							a_251 = b_250;
						} else {
							if (((double) (b_250) < 0.0)) {
								b_250 = a_251;
							}
						}
					}
					double x0_252 = ((rt.nat(e.P_146, c_248) % (double) (u5.W_6)) * (double) (u5.M_7));
					double z0_253 = ((double) ((Rt.i32((rt.nat(e.P_146, c_248) / (double) (u5.W_6))) | 0)) * (double) (u5.M_7));
					double pa_255 = (((Rt.n(tileAt174_34(e, ((double) (c_248) - 1.0))) >= 0.0) && ((double) (into187_36(e, (double) (c_248))) >= 0.0)) ? cross224_41(e, ((double) (c_248) - 1.0), a_251) : 8.0);
					double pb_256 = (((Rt.n(tileAt174_34(e, ((double) (c_248) + (double) (1)))) >= 0.0) && ((double) (out183_36(e, (double) (c_248))) >= 0.0)) ? cross224_41(e, (double) (c_248), b_250) : 8.0);
					Object A_257 = edge262_47(e, a_251, pa_255, 0);
					Object E_258 = edge262_47(e, b_250, pb_256, 1);
					double k_259 = ((a_251 == b_250) ? 6.0 : 6.5);
					Object C_260 = Rt.arr(Rt.add(rt.at(A_257, 0), Rt.box((rt.nat(u5.DX_26, a_251) * k_259))), Rt.add(rt.at(A_257, 1), Rt.box((rt.nat(u5.DZ_27, a_251) * k_259))));
					Object F_261 = Rt.arr(Rt.box((rt.nat(E_258, 0) - (rt.nat(u5.DX_26, b_250) * k_259))), Rt.box((rt.nat(E_258, 1) - (rt.nat(u5.DZ_27, b_250) * k_259))));
					{
						int q_269 = 0;
						for (; ((double) (q_269) < 24.0); Rt.drop((q_269++))) {
							{
								double t_271 = (((double) (q_269) + 0.5) / 24.0);
								double s_272 = (1.0 - t_271);
								double m0_273 = ((s_272 * s_272) * s_272);
								double m1_274 = (((3.0 * s_272) * s_272) * t_271);
								double m2_275 = (((3.0 * s_272) * t_271) * t_271);
								double m3_276 = ((t_271 * t_271) * t_271);
								Rt.drop(rt.m_push(e.X_150, Rt.box(((((x0_252 + (rt.nat(A_257, 0) * m0_273)) + (rt.nat(C_260, 0) * m1_274)) + (rt.nat(F_261, 0) * m2_275)) + (rt.nat(E_258, 0) * m3_276)))));
								Rt.drop(rt.m_push(e.Z_151, Rt.box(((((z0_253 + (rt.nat(A_257, 1) * m0_273)) + (rt.nat(C_260, 1) * m1_274)) + (rt.nat(F_261, 1) * m2_275)) + (rt.nat(E_258, 1) * m3_276)))));
							}
						}
					}
				}
			}
		}
		e.N_161 = rt.len(e.X_150);
		e.at_162 = new Fn(e, "at", 1, (f, n, a, b, c, r) -> at277_51((S140) f, a));
		e.TX_163 = Rt.arr();
		e.TZ_164 = Rt.arr();
		double run_165 = 0.0;
		{
			int q_282 = 0;
			for (; ((double) (q_282) < Rt.n(e.N_161)); Rt.drop((q_282++))) {
				{
					Object a_284 = at277_51(e, Rt.box(((double) (q_282) - 1.0)));
					Object b_285 = at277_51(e, Rt.box(((double) (q_282) + (double) (1))));
					double dx_286 = (rt.nat(e.X_150, b_285) - rt.nat(e.X_150, a_284));
					double dz_287 = (rt.nat(e.Z_151, b_285) - rt.nat(e.Z_151, a_284));
					double l_288 = (Rt.truthy((t898 = Num.hypot(dx_286, dz_287))) ? t898 : 1.0);
					Rt.drop(rt.m_push(e.TX_163, Rt.box((dx_286 / l_288))));
					Rt.drop(rt.m_push(e.TZ_164, Rt.box((dz_287 / l_288))));
					if (((q_282) != 0)) {
						Rt.drop((run_165 = (run_165 + Num.hypot((rt.nat(e.X_150, q_282) - rt.nat(e.X_150, ((double) (q_282) - 1.0))), (rt.nat(e.Z_151, q_282) - rt.nat(e.Z_151, ((double) (q_282) - 1.0)))))));
					}
					Rt.drop(rt.m_push(e.R_152, Rt.box(run_165)));
				}
			}
		}
		return Rt.GO;
	}
	static Object line138166_52(S140 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		{
			int c_290 = 0;
			for (; ((double) (c_290) < Rt.n(e.n_145)); Rt.drop((c_290++))) {
				{
					Object i_292 = rt.at(e.P_146, c_290);
					double x0_293 = ((Rt.n(i_292) % (double) (u5.W_6)) * (double) (u5.M_7));
					double z0_294 = ((double) ((Rt.i32((Rt.n(i_292) / (double) (u5.W_6))) | 0)) * (double) (u5.M_7));
					int a_295 = into187_36(e, (double) (c_290));
					int b_296 = out183_36(e, (double) (c_290));
					if (Rt.same(rt.at(rt.get(e.w_141, "f"), c_290), 1)) {
						continue;
					}
					Object g_297 = (Object) null;
					if (((rd170_34(e, i_292)) != 0)) {
						{
							Object arms_299 = rt.at(e.leaves_157, c_290);
							double bd_300 = 1.3;
							for (It i301 = rt.iter(Rt.arr(Rt.box(0.6), Rt.box(0.8))); i301.next(); ) {
								Object slack_302 = i301.v;
								if (!(Rt.truthy(g_297))) {
									for (It i303 = rt.iter(arms_299); i303.next(); ) {
										Object r_304 = i303.v;
										{
											double s_306 = (double) ((-4));
											for (; (s_306 <= 8.0); Rt.drop((s_306 = (s_306 + 0.5)))) {
												{
													double x_308 = (8.5 + (rt.nat(u5.DX_26, r_304) * s_306));
													double z_309 = (8.5 + (rt.nat(u5.DZ_27, r_304) * s_306));
													{
														double q_311 = ((double) (c_290) * 24.0);
														for (; (q_311 < (((double) (c_290) * 24.0) + (double) (24))); Rt.drop((q_311++))) {
															{
																double al_313 = Math.abs(((rt.nat(e.TX_163, q_311) * rt.nat(u5.DX_26, r_304)) + (rt.nat(e.TZ_164, q_311) * rt.nat(u5.DZ_27, r_304))));
																if ((al_313 > Rt.n(slack_302))) {
																	continue;
																}
																double d_314 = (Num.hypot(((rt.nat(e.X_150, q_311) - x0_293) - x_308), ((rt.nat(e.Z_151, q_311) - z0_294) - z_309)) + (al_313 * 0.5));
																if ((d_314 < bd_300)) {
																	{
																		bd_300 = d_314;
																		g_297 = Rt.ob(H899, Rt.box((x0_293 + Math.floor(x_308))), Rt.box((z0_294 + Math.floor(z_309))), Rt.box((Rt.n(r_304) % 2.0)));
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
						}
					} else {
						if (Rt.same(rt.at(e.F_158, c_290), 3)) {
							g_297 = Rt.ob(H899, Rt.box((x0_293 + (double) (8))), Rt.box((z0_294 + (double) (8))), Rt.box((Rt.truthy(((double) ((((double) (b_296) < 0.0) ? a_295 : b_296)) % 2.0)) ? 0 : 1)));
						}
					}
					if (Rt.truthy(g_297)) {
						{
							Object lx_317 = clamp94_21(u5, Rt.box((Rt.n(rt.get(g_297, "x")) - x0_293)), 5.0, 10.0);
							Object lz_318 = clamp94_21(u5, Rt.box((Rt.n(rt.get(g_297, "z")) - z0_294)), 5.0, 10.0);
							if (Rt.truthy(rt.get(g_297, "ax"))) {
								{
									Rt.drop(rt.set(g_297, "x", rt.get(g_297, "x")));
									Rt.drop(rt.set(g_297, "wide", Rt.box(Num.min(4.0, (Rt.n(rt.get(g_297, "x")) - x0_293), (15.0 - (Rt.n(rt.get(g_297, "x")) - x0_293))))));
									Rt.drop(rt.set(g_297, "z", Rt.add(Rt.box(z0_294), clamp94_21(u5, Rt.box((Rt.n(rt.get(g_297, "z")) - z0_294)), 2.0, 13.0))));
								}
							} else {
								{
									Rt.drop(rt.set(g_297, "wide", Rt.box(Num.min(4.0, (Rt.n(rt.get(g_297, "z")) - z0_294), (15.0 - (Rt.n(rt.get(g_297, "z")) - z0_294))))));
									Rt.drop(rt.set(g_297, "x", Rt.add(Rt.box(x0_293), clamp94_21(u5, Rt.box((Rt.n(rt.get(g_297, "x")) - x0_293)), 2.0, 13.0))));
								}
							}
							Rt.drop(rt.set(g_297, "c", Rt.box(c_290)));
							Rt.drop(rt.set(g_297, "tile", i_292));
							Rt.drop(rt.set(g_297, "wide", Rt.box(Math.max(2.0, Rt.n(rt.get(g_297, "wide"))))));
							Rt.drop(rt.m_push(e.gates_154, g_297));
						}
					}
				}
			}
		}
		e.tow_169 = Rt.ob();
		{
			int c_337 = 0;
			for (; ((double) (c_337) < Rt.n(e.n_145)); Rt.drop((c_337++))) {
				{
					double s_339 = score329_60(e, (double) (c_337));
					if ((((s_339 > 0.45) && (s_339 > score329_60(e, ((double) (c_337) - 1.0)))) && (s_339 >= score329_60(e, ((double) (c_337) + (double) (1)))))) {
						{
							double q_341 = (((double) (c_337) * 24.0) + (double) (12));
							Rt.drop(rt.put(e.tow_169, c_337, Rt.ob(H901, Rt.box(Math.floor(rt.nat(e.X_150, q_341))), Rt.box(Math.floor(rt.nat(e.Z_151, q_341))), Rt.box(q_341))));
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object line138_33(S5 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		S140 s140 = new S140(e);
		s140.w_141 = p0;
		Object key_142 = p1;
		s140.S_143 = p2;
		line138144_34(s140);
		line138160_46(s140);
		line138166_52(s140);
		return Rt.ob(H902, s140.w_141, rt.get(s140.w_141, "p"), key_142, s140.n_145, s140.N_161, s140.X_150, s140.Z_151, s140.TX_163, s140.TZ_164, s140.R_152, s140.gates_154, rt.m_reduce(s140.gates_154, new Fn(s140, "anonymous", 2, (f, n, a, b, c, r) -> anonymous342_62((S140) f, a, b)), Rt.ob()), s140.tow_169, (Object) null, s140.at_162);
	}
	static int rd170_34(S140 e, Object p0) {
		final Rt rt = e.rt;
		Object i_173 = p0;
		return (Rt.truthy(rt.at(rt.get(e.S_143, "rd"), i_173)) ? 1 : 0);
	}
	static Object tileAt174_34(S140 e, double p0) {
		final Rt rt = e.rt;
		double c_177 = p0;
		return (Rt.truthy(rt.get(e.w_141, "o")) ? ((c_177 < 0.0) ? rt.get(e.w_141, "a") : ((c_177 >= Rt.n(e.n_145)) ? rt.get(e.w_141, "b") : rt.at(e.P_146, c_177))) : rt.at(e.P_146, (Rt.n(Rt.add(Rt.box(c_177), e.n_145)) % Rt.n(e.n_145))));
	}
	static int side178_34(S140 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object i_181 = p0;
		Object j_182 = p1;
		return (Rt.same(j_182, Rt.add(i_181, Rt.box(1))) ? 0 : (Rt.same(j_182, Rt.add(i_181, Rt.box(u5.W_6))) ? 1 : (Rt.same(j_182, (Rt.n(i_181) - 1.0)) ? 2 : (Rt.same(j_182, (Rt.n(i_181) - (double) (u5.W_6))) ? 3 : (-1)))));
	}
	static int out183_36(S140 e, double p0) {
		final Rt rt = e.rt;
		double c_186 = p0;
		return side178_34(e, rt.at(e.P_146, c_186), tileAt174_34(e, (c_186 + (double) (1))));
	}
	static int into187_36(S140 e, double p0) {
		final Rt rt = e.rt;
		double c_190 = p0;
		return side178_34(e, tileAt174_34(e, (c_190 - 1.0)), rt.at(e.P_146, c_190));
	}
	static int anonymous202_38(S193 e, Object p0) {
		final Rt rt = e.rt;
		final S140 u140 = e.up;
		Object r_205 = p0;
		return rd170_34(u140, rt.at(e.J_197, r_205));
	}
	static Object anonymous210_40(S140 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		boolean t903 = false; boolean t904 = false; Object t905 = Rt.U;
		Object f_213 = p0;
		Object c_214 = p1;
		return ((t903 = Rt.same(f_213, 3)) ? Rt.box(t903) : (Rt.truthy((t905 = ((t904 = !Rt.same(f_213, 1)) ? rt.at(e.leaves_157, c_214) : Rt.box(t904)))) ? rt.len(rt.at(e.leaves_157, c_214)) : t905));
	}
	static double cross224_41(S140 e, double p0, int p1) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double c_227 = p0;
		int r_228 = p1;
		Object i_229 = tileAt174_34(e, c_227);
		Object j_230 = tileAt174_34(e, (c_227 + (double) (1)));
		double ax_231 = ((double) (r_228) % 2.0);
		int o_232 = (((r_228 == 0) || (r_228 == 3)) ? (-1) : 1);
		if ((((((rd170_34(e, i_229)) != 0) && ((rd170_34(e, j_230)) != 0)) || Rt.truthy(push235_43(e, c_227))) || Rt.truthy(push235_43(e, (c_227 + (double) (1)))))) {
			return (double) (((ax_231 == 0) ? ((r_228 == 0) ? 3 : 12) : ((r_228 == 1) ? 12 : 3)));
		}
		if ((Rt.truthy(st240_44(e, c_227)) || Rt.truthy(st240_44(e, (c_227 + (double) (1)))))) {
			return 8.0;
		}
		return ((double) (5) + Math.floor((hash77_19(u5, Rt.box(Math.min(Rt.n(i_229), Rt.n(j_230))), Rt.box(Math.max(Rt.n(i_229), Rt.n(j_230))), Rt.box(5)) * 6.0)));
	}
	static Object push235_43(S140 e, double p0) {
		final Rt rt = e.rt;
		boolean t906 = false; Object t907 = Rt.U;
		double q_238 = p0;
		double m_239 = (Rt.truthy(rt.get(e.w_141, "o")) ? q_238 : (Rt.n(Rt.add(Rt.box(q_238), e.n_145)) % Rt.n(e.n_145)));
		return (Rt.truthy((t907 = ((t906 = ((m_239 >= 0.0) && (m_239 < Rt.n(e.n_145)))) ? rt.at(e.leaves_157, m_239) : Rt.box(t906)))) ? Rt.box(!(Rt.truthy(rt.len(rt.at(e.leaves_157, m_239))))) : t907);
	}
	static Object st240_44(S140 e, double p0) {
		final Rt rt = e.rt;
		boolean t908 = false; boolean t909 = false; Object t910 = Rt.U;
		double q_243 = p0;
		double m_244 = (Rt.truthy(rt.get(e.w_141, "o")) ? q_243 : (Rt.n(Rt.add(Rt.box(q_243), e.n_145)) % Rt.n(e.n_145)));
		if (((m_244 < 0.0) || (m_244 >= Rt.n(e.n_145)))) {
			return Rt.box(0);
		}
		int a_245 = side178_34(e, tileAt174_34(e, (m_244 - 1.0)), rt.at(e.P_146, m_244));
		int b_246 = side178_34(e, rt.at(e.P_146, m_244), tileAt174_34(e, (m_244 + (double) (1))));
		return ((t908 = (a_245 == b_246)) ? ((t909 = Rt.same(rt.at(e.F_158, m_244), 3)) ? Rt.box(t909) : (Rt.truthy((t910 = rt.at(e.leaves_157, m_244))) ? rt.len(rt.at(e.leaves_157, m_244)) : t910)) : Rt.box(t908));
	}
	static Object edge262_47(S140 e, int p0, double p1, int p2) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		int r_265 = p0;
		double u_266 = p1;
		int end_267 = p2;
		return ((r_265 == 0) ? Rt.arr(Rt.box((((end_267) != 0) ? u5.M_7 : 0)), Rt.box((u_266 + 0.5))) : ((r_265 == 2) ? Rt.arr(Rt.box((((end_267) != 0) ? 0 : u5.M_7)), Rt.box((u_266 + 0.5))) : ((r_265 == 1) ? Rt.arr(Rt.box((u_266 + 0.5)), Rt.box((((end_267) != 0) ? u5.M_7 : 0))) : Rt.arr(Rt.box((u_266 + 0.5)), Rt.box((((end_267) != 0) ? 0 : u5.M_7))))));
	}
	static Object at277_51(S140 e, Object p0) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object q_280 = p0;
		return (Rt.truthy(rt.get(e.w_141, "o")) ? clamp94_21(u5, q_280, 0.0, (Rt.n(e.N_161) - 1.0)) : Rt.box((Rt.n(Rt.add(q_280, e.N_161)) % Rt.n(e.N_161))));
	}
	static boolean isG321_60(S140 e, double p0) {
		final Rt rt = e.rt;
		S323 s323 = new S323(e);
		s323.c_324 = p0;
		return rt.m_some(e.gates_154, new Fn(s323, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous325_60((S323) f, a))));
	}
	static boolean anonymous325_60(S323 e, Object p0) {
		final Rt rt = e.rt;
		Object g_328 = p0;
		return Rt.same(rt.get(g_328, "c"), e.c_324);
	}
	static double score329_60(S140 e, double p0) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double c_332 = p0;
		double m_333 = (Rt.truthy(rt.get(e.w_141, "o")) ? c_332 : (Rt.n(Rt.add(Rt.box(c_332), e.n_145)) % Rt.n(e.n_145)));
		if ((((((m_333 < 0.0) || (m_333 >= Rt.n(e.n_145))) || Rt.truthy(rt.at(rt.get(e.w_141, "f"), m_333))) || ((rd170_34(e, rt.at(e.P_146, m_333))) != 0)) || isG321_60(e, m_333))) {
			return (double) ((-1));
		}
		Object l_334 = nb131_32(u5, e.w_141, Rt.box(m_333), Rt.box((-1)));
		Object r_335 = nb131_32(u5, e.w_141, Rt.box(m_333), Rt.box(1));
		return ((hash77_19(u5, rt.at(e.P_146, m_333), Rt.box(3), Rt.box(9)) + ((into187_36(e, m_333) != out183_36(e, m_333)) ? 0.35 : 0.0)) + (double) (((((Rt.n(l_334) >= 0.0) && Rt.same(rt.at(rt.get(e.w_141, "f"), l_334), 1)) || ((Rt.n(r_335) >= 0.0) && Rt.same(rt.at(rt.get(e.w_141, "f"), r_335), 1))) ? 2 : 0)));
	}
	static Object anonymous342_62(S140 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object o_345 = p0;
		Object g_346 = p1;
		Rt.drop(rt.put(o_345, rt.get(g_346, "c"), g_346));
		return o_345;
	}
	static Object val347_64(S5 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object G_350 = p0;
		Object a_351 = p1;
		Object q_352 = p2;
		Object w_353 = rt.get(G_350, "w");
		double c_354 = Math.floor((Rt.n(q_352) / 24.0));
		double f_355 = ((((Rt.n(q_352) % 24.0) + 0.5) / 24.0) - 0.5);
		Object m_356 = nb131_32(e, w_353, Rt.box(c_354), Rt.box(((f_355 < 0.0) ? (-1) : 1)));
		Object v_357 = rt.at(a_351, c_354);
		if ((Rt.n(m_356) < 0.0)) {
			return v_357;
		}
		Object o_358 = (Rt.same(rt.at(rt.get(w_353, "f"), m_356), 1) ? v_357 : rt.at(a_351, m_356));
		return Rt.add(v_357, Rt.box(((Rt.n(o_358) - Rt.n(v_357)) * Math.abs(f_355))));
	}
	static Object tops359363_69(S361 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t911 = Rt.U;
		e.key_364 = lkey440_78(u5, e.G_362);
		if ((Rt.truthy(rt.get(e.G_362, "tops")) && Rt.same(rt.get(rt.get(e.G_362, "tops"), "key"), e.key_364))) {
			return rt.get(e.G_362, "tops");
		}
		Object TX_368 = Rt.U;
		Object TZ_369 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t911 = e.G_362), (e.N_365 = rt.get(t911, "N"))), (e.X_366 = rt.get(t911, "X"))), (e.Z_367 = rt.get(t911, "Z"))), (TX_368 = rt.get(t911, "TX"))), (TZ_369 = rt.get(t911, "TZ"))), (e.w_370 = rt.get(t911, "w"))), (e.at_371 = rt.get(t911, "at"))), t911));
		e.T_372 = rt.make("Float64Array", e.N_365);
		e.on_373 = rt.make("Uint8Array", e.N_365);
		e.lo_374 = rt.make("Float64Array", e.N_365);
		{
			int q_379 = 0;
			for (; ((double) (q_379) < Rt.n(e.N_365)); Rt.drop((q_379++))) {
				{
					double c_381 = Math.floor(((double) (q_379) / 24.0));
					Object x_382 = rt.at(e.X_366, q_379);
					Object z_383 = rt.at(e.Z_367, q_379);
					double nx_384 = ((-rt.nat(TZ_369, q_379)) * 1.6);
					double nz_385 = (rt.nat(TX_368, q_379) * 1.6);
					double g_386 = (double) ((-99));
					double l_387 = 999.0;
					for (It i388 = rt.iter(Rt.arr(Rt.box((-1)), Rt.box(0), Rt.box(1))); i388.next(); ) {
						Object s_389 = i388.v;
						{
							double bx_391 = Math.floor(Rt.n(Rt.add(x_382, Rt.box((nx_384 * Rt.n(s_389))))));
							double bz_392 = Math.floor(Rt.n(Rt.add(z_383, Rt.box((nz_385 * Rt.n(s_389))))));
							Object v_393 = height50_18(u5, Rt.box(bx_391), Rt.box(bz_392));
							l_387 = Math.min(l_387, Rt.n(v_393));
							if (wetAt59_18(u5, Rt.box(bx_391), Rt.box(bz_392))) {
								v_393 = Rt.box(Math.max(Rt.n(v_393), Rt.n(level68_18(u5, Rt.box(bx_391), Rt.box(bz_392)))));
							}
							g_386 = Math.max(g_386, Rt.n(v_393));
						}
					}
					Rt.drop(rt.put(e.T_372, q_379, Rt.add(Rt.box(g_386), rt.at(u5.HIGH_24, rt.get(e.w_370, "m")))));
					Rt.drop(rt.nput(e.lo_374, q_379, l_387));
					Rt.drop(rt.nput(e.on_373, q_379, (double) ((drawn100_24(u5, e.w_370, Rt.box(c_381)) ? 1 : 0))));
				}
			}
		}
		for (It i394 = rt.iter(rt.get(e.G_362, "gates")); i394.next(); ) {
			Object g_395 = i394.v;
			{
				double gy_397 = (double) ((-99));
				{
					int b_399 = (-3);
					for (; ((double) (b_399) <= 3.0); Rt.drop((b_399++))) {
						{
							int a_401 = (-1);
							for (; ((double) (a_401) <= 1.0); Rt.drop((a_401++))) {
								gy_397 = Math.max(gy_397, Rt.n(height50_18(u5, Rt.add(rt.get(g_395, "x"), Rt.box((Rt.truthy(rt.get(g_395, "ax")) ? a_401 : b_399))), Rt.add(rt.get(g_395, "z"), Rt.box((Rt.truthy(rt.get(g_395, "ax")) ? b_399 : a_401))))));
							}
						}
					}
				}
				Rt.drop(rt.set(g_395, "y", Rt.box(gy_397)));
				{
					double q_403 = (Rt.n(rt.get(g_395, "c")) * 24.0);
					for (; (q_403 < ((Rt.n(rt.get(g_395, "c")) * 24.0) + (double) (24))); Rt.drop((q_403++))) {
						if ((Num.hypot(((rt.nat(e.X_366, q_403) - Rt.n(rt.get(g_395, "x"))) - 0.5), ((rt.nat(e.Z_367, q_403) - Rt.n(rt.get(g_395, "z"))) - 0.5)) < 6.0)) {
							Rt.drop(rt.nput(e.T_372, q_403, Math.max(rt.nat(e.T_372, q_403), (gy_397 + (double) (6)))));
						}
					}
				}
			}
		}
		{
			int c_405 = 0;
			for (; ((double) (c_405) < Rt.n(rt.get(e.G_362, "n"))); Rt.drop((c_405++))) {
				if ((Rt.same(rt.at(rt.get(e.w_370, "f"), c_405), 1) && !(Rt.truthy(rt.at(rt.get(u5.S0_9, "bl"), rt.at(rt.get(e.w_370, "p"), c_405)))))) {
					for (It i406 = rt.iter(Rt.arr(Rt.box((-1)), Rt.box(1))); i406.next(); ) {
						Object d_407 = i406.v;
						{
							Object m_409 = nb131_32(u5, e.w_370, Rt.box(c_405), d_407);
							if (((Rt.n(m_409) < 0.0) || !(drawn100_24(u5, e.w_370, m_409)))) {
								continue;
							}
							int wet_410 = 0;
							{
								int s_412 = 0;
								for (; (((double) (s_412) < 24.0) && ((double) (wet_410) < 4.0)); Rt.drop((s_412++))) {
									{
										double q_414 = (((double) (c_405) * 24.0) + ((Rt.n(d_407) < 0.0) ? (double) (s_412) : (23.0 - (double) (s_412))));
										if (wetAt59_18(u5, Rt.box(Math.floor(rt.nat(e.X_366, q_414))), Rt.box(Math.floor(rt.nat(e.Z_367, q_414))))) {
											Rt.drop((wet_410++));
										}
										Rt.drop(rt.nput(e.on_373, q_414, (double) (1)));
									}
								}
							}
						}
					}
				}
			}
		}
		e.K_375 = 0.5;
		return Rt.GO;
	}
	static Object tops359376_73(S361 e) {
		final Rt rt = e.rt;
		{
			int r_416 = 0;
			for (; ((double) (r_416) < (double) ((Rt.truthy(rt.get(e.w_370, "o")) ? 1 : 2))); Rt.drop((r_416++))) {
				{
					{
						int q_419 = (Rt.truthy(rt.get(e.w_370, "o")) ? 1 : 0);
						for (; ((double) (q_419) < Rt.n(e.N_365)); Rt.drop((q_419++))) {
							{
								Object a_421 = rt.call(e.at_371, Rt.box(((double) (q_419) - 1.0)));
								double d_422 = (Num.hypot((rt.nat(e.X_366, q_419) - rt.nat(e.X_366, a_421)), (rt.nat(e.Z_367, q_419) - rt.nat(e.Z_367, a_421))) * e.K_375);
								if (((rt.nat(e.T_372, a_421) - d_422) > rt.nat(e.T_372, q_419))) {
									Rt.drop(rt.nput(e.T_372, q_419, (rt.nat(e.T_372, a_421) - d_422)));
								}
							}
						}
					}
					{
						double q_424 = (Rt.n(e.N_365) - (double) ((Rt.truthy(rt.get(e.w_370, "o")) ? 2 : 1)));
						for (; (q_424 >= 0.0); Rt.drop((q_424--))) {
							{
								Object a_426 = rt.call(e.at_371, Rt.box((q_424 + (double) (1))));
								double d_427 = (Num.hypot((rt.nat(e.X_366, q_424) - rt.nat(e.X_366, a_426)), (rt.nat(e.Z_367, q_424) - rt.nat(e.Z_367, a_426))) * e.K_375);
								if (((rt.nat(e.T_372, a_426) - d_427) > rt.nat(e.T_372, q_424))) {
									Rt.drop(rt.nput(e.T_372, q_424, (rt.nat(e.T_372, a_426) - d_427)));
								}
							}
						}
					}
				}
			}
		}
		{
			int q_429 = 0;
			for (; ((double) (q_429) < Rt.n(e.N_365)); Rt.drop((q_429++))) {
				Rt.drop(rt.nput(e.T_372, q_429, (Num.round((rt.nat(e.T_372, q_429) * 2.0)) / 2.0)));
			}
		}
		Object sum_377 = Rt.arr();
		{
			int c_431 = 0;
			for (; ((double) (c_431) < Rt.n(rt.get(e.G_362, "n"))); Rt.drop((c_431++))) {
				{
					int h_433 = 7;
					{
						double q_437 = ((double) (c_431) * 24.0);
						for (; (q_437 < (((double) (c_431) * 24.0) + (double) (24))); Rt.drop((q_437++))) {
							h_433 = (Rt.i32((((double) ((h_433 * 31)) + (rt.nat(e.T_372, q_437) * 2.0)) + (rt.nat(e.on_373, q_437) * 999.0))) | 0);
						}
					}
					for (It i438 = rt.iter(Rt.arr(Rt.box(0), Rt.box(8), Rt.box(16), Rt.box(23))); i438.next(); ) {
						Object q_439 = i438.v;
						h_433 = (Rt.i32((((double) ((h_433 * 31)) + Num.round((rt.nat(e.X_366, Rt.add(Rt.box(((double) (c_431) * 24.0)), q_439)) * 16.0))) + (Num.round((rt.nat(e.Z_367, Rt.add(Rt.box(((double) (c_431) * 24.0)), q_439)) * 16.0)) * 7.0))) | 0);
					}
					Object t_434 = rt.at(rt.get(e.G_362, "tow"), c_431);
					if (Rt.truthy(t_434)) {
						h_433 = (Rt.i32(Rt.n(Rt.add(Rt.box((h_433 * 31)), rt.get(t_434, "q")))) | 0);
					}
					Object g_435 = rt.at(rt.get(e.G_362, "gc"), c_431);
					if (Rt.truthy(g_435)) {
						h_433 = (Rt.i32(Rt.n(Rt.add(Rt.add(Rt.box((((double) ((h_433 * 31)) + (Rt.n(rt.get(g_435, "x")) * 7.0)) + (Rt.n(rt.get(g_435, "z")) * 131.0))), rt.get(g_435, "ax")), rt.get(g_435, "y")))) | 0);
					}
					Rt.drop(rt.m_push(sum_377, Rt.box(h_433)));
				}
			}
		}
		return rt.set(e.G_362, "tops", Rt.ob(H912, e.key_364, e.T_372, e.on_373, e.lo_374, sum_377));
	}
	static Object tops359_68(S5 e, Object p0) {
		final Rt rt = e.rt;
		S361 s361 = new S361(e);
		s361.G_362 = p0;
		Object q363 = tops359363_69(s361);
		if (q363 != Rt.GO) return q363;
		Object q376 = tops359376_73(s361);
		if (q376 != Rt.GO) return q376;
		return Rt.U;
	}
	static Object lkey440_78(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object G_443 = p0;
		if (((rt.get(G_443, "lk") != Rt.U) && Rt.same(rt.get(G_443, "lm"), Rt.cat(e.sv_11, "/", rt.get(e.S0_9, "m"))))) {
			return rt.get(G_443, "lk");
		}
		int h_444 = 7;
		if ((Rt.truthy(e.L_17) && Rt.truthy(rt.get(e.L_17, "sig")))) {
			for (It i445 = rt.iter(rt.get(G_443, "p")); i445.next(); ) {
				Object i_446 = i445.v;
				{
					Object s_448 = Rt.str(rt.callM(e.L_17, "sig", i_446));
					{
						int k_450 = 0;
						for (; ((double) (k_450) < rt.nlen(s_448)); Rt.drop((k_450++))) {
							h_444 = (Rt.i32(((double) ((h_444 * 31)) + rt.m_charCodeAt(s_448, Rt.box(k_450)))) | 0);
						}
					}
				}
			}
		}
		Rt.drop(rt.set(G_443, "lm", Rt.cat(e.sv_11, "/", rt.get(e.S0_9, "m"))));
		return rt.set(G_443, "lk", Rt.box(h_444));
	}
	static double old451_80(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t913 = Rt.U;
		Object w_454 = p0;
		return ((Rt.is(rt.get(w_454, "s"), "up") || Rt.is(rt.get(w_454, "s"), "left")) ? Math.floor(Rt.n(clamp94_21(e, Rt.box((((Rt.n(rt.get(e.S0_9, "m")) / 12.0) - Rt.n((Rt.truthy((t913 = rt.get(w_454, "k"))) ? t913 : rt.get(w_454, "y")))) / 20.0)), 0.0, 5.0))) : 0.0);
	}
	static boolean near455_83(S5 e, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5) {
		final Rt rt = e.rt;
		Object t914 = Rt.U;
		Object i_458 = p0;
		Object bx_459 = p1;
		Object bz_460 = p2;
		Object G_461 = p3;
		Object c_462 = p4;
		Object out_463 = p5;
		double bd_464 = 1000000.0;
		Object bq_465 = Rt.box((-1));
		Object X_466 = Rt.U;
		Object Z_467 = Rt.U;
		Object w_468 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t914 = G_461), (X_466 = rt.get(t914, "X"))), (Z_467 = rt.get(t914, "Z"))), (w_468 = rt.get(t914, "w"))), t914));
		{
			int d_470 = (-1);
			for (; ((double) (d_470) <= 1.0); Rt.drop((d_470++))) {
				{
					Object m_472 = (((d_470) != 0) ? nb131_32(e, w_468, c_462, Rt.box(d_470)) : c_462);
					if ((Rt.n(m_472) < 0.0)) {
						continue;
					}
					{
						double q_474 = ((Rt.n(m_472) * 24.0) + (double) (1));
						double e_475 = (q_474 + (double) (23));
						for (; (q_474 < e_475); Rt.drop((q_474 = (q_474 + (double) (3))))) {
							{
								double dx_477 = (rt.nat(X_466, q_474) - Rt.n(bx_459));
								double dz_478 = (rt.nat(Z_467, q_474) - Rt.n(bz_460));
								double v_479 = ((dx_477 * dx_477) + (dz_478 * dz_478));
								if ((v_479 < bd_464)) {
									{
										bd_464 = v_479;
										bq_465 = Rt.box(q_474);
									}
								}
							}
						}
					}
				}
			}
		}
		if (((Rt.n(bq_465) < 0.0) || (bd_464 > 64.0))) {
			return false;
		}
		for (It i481 = rt.iter(Rt.arr(Rt.box((Rt.n(bq_465) - 1.0)), Rt.add(bq_465, Rt.box(1)))); i481.next(); ) {
			Object q_482 = i481.v;
			{
				double dx_484 = (rt.nat(X_466, q_482) - Rt.n(bx_459));
				double dz_485 = (rt.nat(Z_467, q_482) - Rt.n(bz_460));
				double v_486 = ((dx_484 * dx_484) + (dz_485 * dz_485));
				if ((v_486 < bd_464)) {
					{
						bd_464 = v_486;
						bq_465 = q_482;
					}
				}
			}
		}
		if ((Rt.n(bq_465) < 0.0)) {
			return false;
		}
		Rt.drop(rt.nput(out_463, 0, Math.sqrt(bd_464)));
		Rt.drop(rt.put(out_463, 1, bq_465));
		Rt.drop(rt.nput(out_463, 2, (((Rt.n(bx_459) - rt.nat(X_466, bq_465)) * rt.nat(rt.get(G_461, "TZ"), bq_465)) - ((Rt.n(bz_460) - rt.nat(Z_467, bq_465)) * rt.nat(rt.get(G_461, "TX"), bq_465)))));
		return true;
	}
	static Object tile488_90(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t915 = Rt.U; Object t916 = Rt.U;
		Object i_491 = p0;
		if ((!(fresh105_25(e)) || !(Rt.truthy(rt.at(e.TI_13, i_491))))) {
			return Rt.arr();
		}
		if (!(Rt.truthy(e.L_17))) {
			e.L_17 = land42_17(e);
		}
		Object out_492 = Rt.arr();
		Object used_493 = Rt.ob();
		for (It i494 = rt.iter(rt.at(e.TI_13, i_491)); i494.next(); ) {
			Object w_495 = Rt.U;
			Object c_496 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t915 = rt.row(i494.v)), (w_495 = rt.at(t915, 0))), (c_496 = rt.at(t915, 1))), t915));
			Rt.drop(one497_93(e, i_491, w_495, c_496, out_492, used_493));
		}
		return out_492;
	}
	static Object one497608_103(S607 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up.up.up.up;
		final S499 u499 = e.up.up.up;
		final S605 u605 = e.up;
		final S603 u603 = e.up.up;
		Object t921 = Rt.U; Object t922 = Rt.U; double t923 = 0; double t924 = 0; double t925 = 0;
		if (!(near455_83(u5, u499.i_500, Rt.box((u605.x_606 + 0.5)), Rt.box((u603.z_604 + 0.5)), u499.G_506, u499.c_502, u499.r_519))) {
			return Rt.NEXT;
		}
		Object d_609 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t921 = rt.row(u499.r_519)), (d_609 = rt.at(t921, 0))), (e.q_610 = rt.at(t921, 1))), (e.side_611 = rt.at(t921, 2))), t921));
		if ((Rt.gt(d_609, Rt.add(u499.hw_516, Rt.box(1.35))) || !(Rt.truthy(rt.at(u499.on_509, e.q_610))))) {
			return Rt.NEXT;
		}
		if (((Rt.truthy(rt.get(u499.w_501, "o")) && (Rt.same(e.q_610, 0) || Rt.same(e.q_610, (Rt.n(rt.get(u499.G_506, "N")) - 1.0)))) && Rt.gt(d_609, u499.hw_516))) {
			return Rt.NEXT;
		}
		Object g_612 = height50_18(u5, Rt.box(u605.x_606), Rt.box(u603.z_604));
		boolean wet_613 = wetAt59_18(u5, Rt.box(u605.x_606), Rt.box(u603.z_604));
		Object wl_614 = (wet_613 ? level68_18(u5, Rt.box(u605.x_606), Rt.box(u603.z_604)) : g_612);
		if (Rt.gt(d_609, u499.hw_516)) {
			{
				if (((((u499.wood_515 && (Rt.n(e.side_611) < 0.0)) && (Rt.n(lev586_99(u499, e.q_610)) > 8.95)) && (Rt.n(dmg582_99(u499, e.q_610)) < 4.0)) && !((Rt.truthy(u499.gate_518) && (Math.abs((Rt.truthy(rt.get(u499.gate_518, "ax")) ? (u605.x_606 - Rt.n(rt.get(u499.gate_518, "x"))) : (u603.z_604 - Rt.n(rt.get(u499.gate_518, "z"))))) < 3.0))))) {
					{
						double y_623 = (Math.floor(rt.nat(u499.T_508, e.q_610)) - 2.0);
						if ((y_623 > Rt.n(Rt.add(g_612, Rt.box(1))))) {
							{
								Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.box(y_623), Rt.box(u603.z_604), u499.plank_525, "sl", Rt.box(1), Rt.U));
								if ((((Math.floor(Rt.n(arc578_98(u499, e.q_610))) % 5.0) == 0) && Rt.gt(d_609, Rt.add(u499.hw_516, Rt.box(0.5))))) {
									{
										Object v_626 = Rt.add(g_612, Rt.box(1));
										for (; (Rt.n(v_626) < y_623); Rt.drop(Rt.last(v_626 = Rt.box((t923 = Rt.n(v_626)) + 1), t923))) {
											Rt.drop(put542_96(u499, Rt.box(u605.x_606), v_626, Rt.box(u603.z_604), u499.plank_525, "fe", Rt.U, Rt.U));
										}
									}
								}
							}
						}
					}
				} else {
					if ((((((!(u499.wood_515) && Rt.is(rt.get(u499.w_501, "s"), "build")) && (rt.nat(rt.get(u499.w_501, "h"), u499.c_502) > 0.0)) && (rt.nat(rt.get(u499.w_501, "h"), u499.c_502) < 9.0)) && (Rt.n(e.side_611) < 0.0)) && Rt.lt(d_609, Rt.add(u499.hw_516, Rt.box(1.05))))) {
						{
							double y_628 = Math.floor(Rt.n(Rt.add(g_612, Rt.box(((rt.nat(u499.T_508, e.q_610) - Rt.n(g_612)) * Rt.n(clamp94_21(u5, Rt.box((Rt.n(lev586_99(u499, e.q_610)) / 9.0)), 0.0, 1.0)))))));
							if ((y_628 > Rt.n(Rt.add(g_612, Rt.box(1))))) {
								{
									Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.box(y_628), Rt.box(u603.z_604), "spruce", "sl", Rt.box(1), Rt.U));
									if (((Math.floor(Rt.n(arc578_98(u499, e.q_610))) % 4.0) == 0)) {
										{
											Object v_631 = Rt.add(g_612, Rt.box(1));
											for (; (Rt.n(v_631) < y_628); Rt.drop(Rt.last(v_631 = Rt.box((t924 = Rt.n(v_631)) + 1), t924))) {
												Rt.drop(put542_96(u499, Rt.box(u605.x_606), v_631, Rt.box(u603.z_604), "spruce", "fe", Rt.U, Rt.U));
											}
										}
									}
								}
							}
						}
					}
				}
				return Rt.NEXT;
			}
		}
		if ((Rt.n(lev586_99(u499, e.q_610)) < 0.4)) {
			{
				if (((Rt.is(rt.get(u499.w_501, "s"), "build") && ((Math.floor(Rt.n(arc578_98(u499, e.q_610))) % 6.0) == 0)) && (Rt.n(d_609) < 0.5))) {
					{
						Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.add(g_612, Rt.box(1)), Rt.box(u603.z_604), "oak", "fe", Rt.U, Rt.U));
					}
				}
				return Rt.NEXT;
			}
		}
		e.t_615 = topOf590_100(u499, u605.x_606, u603.z_604, e.q_610, g_612);
		e.D_616 = dmg582_99(u499, e.q_610);
		e.whole_617 = ((Rt.n(lev586_99(u499, e.q_610)) > 8.95) && (Rt.n(e.t_615) >= (rt.nat(u499.T_508, e.q_610) - 0.01)));
		e.y1_618 = Rt.box(Math.floor(Rt.n(e.t_615)));
		if ((e.whole_617 && Rt.lt(e.y1_618, Rt.add(g_612, Rt.box(2))))) {
			e.y1_618 = Rt.add(g_612, Rt.box(2));
		}
		e.y0_619 = Rt.add(g_612, Rt.box(1));
		if (u499.wood_515) {
			{
				Object tip_635 = (e.whole_617 ? Rt.add(e.y1_618, Rt.box(((hash77_19(u5, Rt.box(Math.floor(Rt.n(arc578_98(u499, e.q_610)))), rt.get(u499.w_501, "id"), Rt.box(2)) < 0.5) ? 0 : (-1)))) : e.y1_618);
				{
					Object y_637 = e.y0_619;
					for (; Rt.le(y_637, tip_635); Rt.drop(Rt.last(y_637 = Rt.box((t925 = Rt.n(y_637)) + 1), t925))) {
						Rt.drop(put542_96(u499, Rt.box(u605.x_606), y_637, Rt.box(u603.z_604), ((hash77_19(u5, Rt.box(u605.x_606), Rt.box(u603.z_604), Rt.box(4)) < (Rt.n(e.D_616) * 0.05)) ? "darklog" : u499.log_524), Rt.U, Rt.U, Rt.U));
					}
				}
				if ((e.whole_617 && (Rt.n(e.D_616) < 5.0))) {
					Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.add(tip_635, Rt.box(1)), Rt.box(u603.z_604), u499.plank_525, "fe", Rt.U, Rt.U));
				}
				return Rt.NEXT;
			}
		}
		return Rt.GO;
	}
	static Object one497620_110(S607 e) {
		final Rt rt = e.rt;
		final S499 u499 = e.up.up.up;
		final S605 u605 = e.up;
		final S603 u603 = e.up.up;
		final S5 u5 = e.up.up.up.up;
		double t926 = 0;
		{
			Object y_639 = e.y0_619;
			for (; Rt.le(y_639, e.y1_618); Rt.drop(Rt.last(y_639 = Rt.box((t926 = Rt.n(y_639)) + 1), t926))) {
				Rt.drop(put542_96(u499, Rt.box(u605.x_606), y_639, Rt.box(u603.z_604), ((Rt.same(y_639, e.y0_619) && Rt.same(u499.mat_513, 3)) ? ((hash77_19(u5, Rt.box(u605.x_606), y_639, Rt.box(u603.z_604)) < 0.3) ? "cobble" : skin565_97(u499, Rt.box(u605.x_606), y_639, Rt.box(u603.z_604), e.D_616)) : skin565_97(u499, Rt.box(u605.x_606), y_639, Rt.box(u603.z_604), e.D_616)), Rt.U, Rt.U, Rt.U));
			}
		}
		if (e.whole_617) {
			{
				boolean half_641 = ((rt.nat(u499.T_508, e.q_610) - Math.floor(rt.nat(u499.T_508, e.q_610))) >= 0.5);
				if ((Rt.n(e.side_611) > 0.6)) {
					{
						Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.add(e.y1_618, Rt.box(1)), Rt.box(u603.z_604), skin565_97(u499, Rt.box(u605.x_606), Rt.add(e.y1_618, Rt.box(1)), Rt.box(u603.z_604), e.D_616), Rt.U, Rt.U, Rt.U));
						if (((Math.floor((Rt.n(arc578_98(u499, e.q_610)) / 2.0)) % 2.0) == 0)) {
							Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.add(e.y1_618, Rt.box(2)), Rt.box(u603.z_604), (Rt.same(u499.mat_513, 2) ? rt.at(u499.P_514, 6) : skin565_97(u499, Rt.box(u605.x_606), Rt.add(e.y1_618, Rt.box(2)), Rt.box(u603.z_604), e.D_616)), (Rt.same(u499.mat_513, 2) ? "sl" : ""), Rt.U, Rt.U));
						} else {
							if (half_641) {
								Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.add(e.y1_618, Rt.box(2)), Rt.box(u603.z_604), rt.at(u499.P_514, 6), "sl", Rt.U, Rt.U));
							}
						}
					}
				} else {
					if (half_641) {
						Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.add(e.y1_618, Rt.box(1)), Rt.box(u603.z_604), rt.at(u499.P_514, 6), "sl", Rt.U, Rt.U));
					}
				}
			}
		} else {
			if ((((Rt.n(e.t_615) - Rt.n(e.y1_618)) > 0.5) && Rt.ge(e.y1_618, e.y0_619))) {
				Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.add(e.y1_618, Rt.box(1)), Rt.box(u603.z_604), rt.at(u499.P_514, 6), "sl", Rt.U, Rt.U));
			}
		}
		if ((((Rt.n(e.D_616) > 3.0) && ((Rt.n(e.y1_618) - Rt.n(e.y0_619)) < 2.0)) && (hash77_19(u5, Rt.box(u605.x_606), Rt.box(u603.z_604), Rt.box(21)) < 0.3))) {
			Rt.drop(put542_96(u499, Rt.box(u605.x_606), Rt.add(e.y1_618, Rt.box(1)), Rt.box(u603.z_604), "tallgrass", "x", Rt.U, Rt.U));
		}
		return Rt.GO;
	}
	static Object one497505_94(S499 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t917 = Rt.U; Object t918 = Rt.U; boolean t919 = false; Object t920 = Rt.U; boolean t927 = false; boolean t928 = false; Object t929 = Rt.U;
		e.G_506 = rt.at(u5.GEO_14, rt.get(e.w_501, "id"));
		Object K_507 = tops359_68(u5, e.G_506);
		Rt.drop(Rt.last(Rt.last(Rt.last((t917 = K_507), (e.T_508 = rt.get(t917, "T"))), (e.on_509 = rt.get(t917, "on"))), t917));
		Object S_510 = u5.S0_9;
		e.x0_511 = ((Rt.n(e.i_500) % (double) (u5.W_6)) * (double) (u5.M_7));
		e.z0_512 = ((double) ((Rt.i32((Rt.n(e.i_500) / (double) (u5.W_6))) | 0)) * (double) (u5.M_7));
		e.mat_513 = (Rt.truthy((t918 = rt.at(rt.get(e.w_501, "q"), e.c_502))) ? t918 : rt.get(e.w_501, "m"));
		e.P_514 = rt.at(u5.PAL_37, e.mat_513);
		e.wood_515 = Rt.same(e.mat_513, 1);
		e.hw_516 = rt.at(u5.HALF_25, e.mat_513);
		e.tower_517 = ((t919 = (rt.nat(rt.get(e.w_501, "h"), e.c_502) >= 9.0)) ? rt.at(rt.get(e.G_506, "tow"), e.c_502) : Rt.box(t919));
		e.gate_518 = rt.at(rt.get(e.G_506, "gc"), e.c_502);
		e.r_519 = Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0));
		double age_520 = (old451_80(u5, e.w_501) * 20.0);
		Object clan_521 = rt.at(rt.get(S_510, "clans"), rt.get((Rt.truthy((t920 = rt.at(rt.get(S_510, "towns"), rt.get(e.w_501, "t")))) ? t920 : Rt.ob()), "clan"));
		e.col_522 = ((Rt.truthy(clan_521) && !(Rt.truthy(rt.get(e.w_501, "x")))) ? rt.get(clan_521, "col") : (Object) null);
		e.mossy_523 = clamp94_21(u5, Rt.box(((age_520 - 12.0) / 160.0)), 0.0, 0.45);
		e.log_524 = rt.at(Rt.arr("oaklog", "sprucelog", "darklog"), (Rt.n(rt.get(e.w_501, "id")) % 3.0));
		e.plank_525 = rt.at(Rt.arr("oak", "spruce", "dark"), (Rt.n(rt.get(e.w_501, "id")) % 3.0));
		e.B_526 = Rt.ob();
		{
			S603 s603 = new S603(e);
			s603.z_604 = e.z0_512;
			for (; (s603.z_604 < (e.z0_512 + (double) (u5.M_7))); Rt.drop((s603.z_604++))) {
				{
					S605 s605 = new S605(s603);
					s605.x_606 = e.x0_511;
					for (; (s605.x_606 < (e.x0_511 + (double) (u5.M_7))); Rt.drop((s605.x_606++))) {
						{
							S607 s607 = new S607(s605);
							Object q608 = one497608_103(s607);
							if (q608 == Rt.NEXT) continue;
							one497620_110(s607);
						}
					}
				}
			}
		}
		if (Rt.same(rt.at(rt.get(e.w_501, "f"), e.c_502), 2)) {
			{
				Object J_644 = rt.m_map(rt.keys(e.B_526), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous645_116((S499) f, a)));
				for (It i649 = rt.iter(J_644); i649.next(); ) {
					Object b_650 = i649.v;
					if (wetAt59_18(u5, rt.get(b_650, "x"), rt.get(b_650, "z"))) {
						{
							Object wl_652 = level68_18(u5, rt.get(b_650, "x"), rt.get(b_650, "z"));
							if (Rt.le(rt.get(b_650, "y"), Rt.add(wl_652, Rt.box(2)))) {
								{
									if ((((near455_83(u5, e.i_500, Rt.add(rt.get(b_650, "x"), Rt.box(0.5)), Rt.add(rt.get(b_650, "z"), Rt.box(0.5)), e.G_506, e.c_502, e.r_519) && (rt.nat(e.r_519, 0) < 0.72)) && (Rt.n(lev586_99(e, rt.at(e.r_519, 1))) > 8.9)) && (Rt.n(rt.get(b_650, "y")) > (Rt.n(wl_652) - 2.0)))) {
										Rt.drop(put542_96(e, rt.get(b_650, "x"), rt.get(b_650, "y"), rt.get(b_650, "z"), "bars", "pl", Rt.box((horiz574_98(e, rt.at(e.r_519, 1)) ? 0 : 1)), Rt.U));
									} else {
										Rt.drop(del559_96(e, rt.get(b_650, "x"), rt.get(b_650, "y"), rt.get(b_650, "z")));
									}
								}
							}
						}
					}
				}
			}
		}
		Object pv_536 = nb131_32(u5, e.w_501, e.c_502, Rt.box((-1)));
		e.stairs_537 = ((t927 = ((((((!(Rt.truthy(e.gate_518)) && !(Rt.truthy(e.tower_517))) && !(e.wood_515)) && Rt.same(rt.at(rt.get(e.w_501, "f"), e.c_502), 0)) && (rt.nat(rt.get(e.w_501, "h"), e.c_502) >= 9.0)) && (rt.nat(rt.get(e.w_501, "d"), e.c_502) < 5.0)) && !(Rt.truthy(rt.get(e.w_501, "o"))))) ? (Rt.truthy((t929 = ((t928 = (Rt.n(pv_536) >= 0.0)) ? rt.at(rt.get(e.G_506, "gc"), pv_536) : Rt.box(t928)))) ? t929 : Rt.box((hash77_19(u5, e.i_500, Rt.box(8), Rt.box(8)) < 0.2))) : Rt.box(t927));
		return Rt.GO;
	}
	static Object one497538_119(S499 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t930 = Rt.U; Object t931 = Rt.U; double t932 = 0;
		if (Rt.truthy(e.stairs_537)) {
			{
				double q0_655 = ((Rt.n(e.c_502) * 24.0) + (double) (3));
				double H_656 = Math.floor(rt.nat(e.T_508, q0_655));
				{
					double z_658 = e.z0_512;
					for (; (z_658 < (e.z0_512 + (double) (u5.M_7))); Rt.drop((z_658++))) {
						{
							double x_660 = e.x0_511;
							for (; (x_660 < (e.x0_511 + (double) (u5.M_7))); Rt.drop((x_660++))) {
								{
									if (!(near455_83(u5, e.i_500, Rt.box((x_660 + 0.5)), Rt.box((z_658 + 0.5)), e.G_506, e.c_502, e.r_519))) {
										continue;
									}
									Object d_662 = Rt.U;
									Object q_663 = Rt.U;
									Object side_664 = Rt.U;
									Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t930 = rt.row(e.r_519)), (d_662 = rt.at(t930, 0))), (q_663 = rt.at(t930, 1))), (side_664 = rt.at(t930, 2))), t930));
									if ((((((Rt.n(side_664) >= 0.0) || Rt.le(d_662, e.hw_516)) || Rt.gt(d_662, Rt.add(e.hw_516, Rt.box(1.75)))) || (Rt.n(q_663) < q0_655)) || (Rt.n(q_663) >= ((Rt.n(e.c_502) * 24.0) + (double) (24))))) {
										continue;
									}
									Object g_665 = height50_18(u5, Rt.box(x_660), Rt.box(z_658));
									double f_666 = (Rt.n(arc578_98(e, q_663)) - Rt.n(arc578_98(e, Rt.box(q0_655))));
									double y_667 = Math.min(Math.floor(rt.nat(e.T_508, q_663)), (H_656 - Math.floor(f_666)));
									if (((y_667 <= Rt.n(g_665)) || wetAt59_18(u5, Rt.box(x_660), Rt.box(z_658)))) {
										continue;
									}
									{
										Object v_670 = Rt.add(g_665, Rt.box(1));
										for (; (Rt.n(v_670) < y_667); Rt.drop(Rt.last(v_670 = Rt.box((t932 = Rt.n(v_670)) + 1), t932))) {
											Rt.drop(put542_96(e, Rt.box(x_660), v_670, Rt.box(z_658), skin565_97(e, Rt.box(x_660), v_670, Rt.box(z_658), Rt.box(0)), Rt.U, Rt.U, Rt.U));
										}
									}
									boolean h_668 = horiz574_98(e, q_663);
									Rt.drop(put542_96(e, Rt.box(x_660), Rt.box(y_667), Rt.box(z_658), rt.at(e.P_514, 5), ((Math.max(Math.abs(rt.nat(rt.get(e.G_506, "TX"), q_663)), Math.abs(rt.nat(rt.get(e.G_506, "TZ"), q_663))) > 0.93) ? "st" : ""), Rt.box((h_668 ? ((rt.nat(rt.get(e.G_506, "TX"), q_663) > 0.0) ? 2 : 0) : ((rt.nat(rt.get(e.G_506, "TZ"), q_663) > 0.0) ? 3 : 1))), Rt.U));
								}
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object one497539_121(S499 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double t933 = 0; double t934 = 0;
		if (Rt.truthy(e.tower_517)) {
			{
				S671 s671 = new S671(e);
				Object D_672 = rt.at(rt.get(e.w_501, "d"), e.c_502);
				int R_673 = (e.wood_515 ? 1 : 3);
				s671.round_674 = Rt.same(e.mat_513, 2);
				Object q_675 = rt.get(e.tower_517, "q");
				double base_676 = Math.floor(rt.nat(e.T_508, q_675));
				int up_677 = (e.wood_515 ? 3 : 4);
				s671.X_678 = clamp94_21(u5, rt.get(e.tower_517, "x"), (e.x0_511 + (double) (R_673)), ((e.x0_511 + (double) (15)) - (double) (R_673)));
				s671.Z_679 = clamp94_21(u5, rt.get(e.tower_517, "z"), (e.z0_512 + (double) (R_673)), ((e.z0_512 + (double) (15)) - (double) (R_673)));
				double ruin_681 = (Math.max(0.0, (Rt.n(D_672) - 3.0)) * 1.1);
				{
					double z_688 = (Rt.n(s671.Z_679) - (double) (R_673));
					for (; (z_688 <= Rt.n(Rt.add(s671.Z_679, Rt.box(R_673)))); Rt.drop((z_688++))) {
						{
							double x_690 = (Rt.n(s671.X_678) - (double) (R_673));
							for (; (x_690 <= Rt.n(Rt.add(s671.X_678, Rt.box(R_673)))); Rt.drop((x_690++))) {
								{
									if (!(into682_121(s671, x_690, z_688))) {
										continue;
									}
									Object g_692 = height50_18(u5, Rt.box(x_690), Rt.box(z_688));
									boolean edge_693 = ((((((Math.abs((x_690 - Rt.n(s671.X_678))) == R_673) || (Math.abs((z_688 - Rt.n(s671.Z_679))) == R_673)) || !(into682_121(s671, (x_690 + (double) (1)), z_688))) || !(into682_121(s671, (x_690 - 1.0), z_688))) || !(into682_121(s671, x_690, (z_688 + (double) (1))))) || !(into682_121(s671, x_690, (z_688 - 1.0))));
									boolean corner_694 = ((Math.abs((x_690 - Rt.n(s671.X_678))) == R_673) && (Math.abs((z_688 - Rt.n(s671.Z_679))) == R_673));
									double topY_695 = ((base_676 + (double) (up_677)) - Math.floor((ruin_681 * (0.5 + soft84_20(u5, Rt.box(x_690), Rt.box(z_688), 31)))));
									if (e.wood_515) {
										{
											{
												Object y_698 = Rt.add(g_692, Rt.box(1));
												for (; (Rt.n(y_698) <= (base_676 + (double) (1))); Rt.drop(Rt.last(y_698 = Rt.box((t933 = Rt.n(y_698)) + 1), t933))) {
													if (((corner_694 || Rt.same(y_698, (base_676 + (double) (1)))) || Rt.truthy(get553_96(e, Rt.box(x_690), y_698, Rt.box(z_688))))) {
														Rt.drop(put542_96(e, Rt.box(x_690), y_698, Rt.box(z_688), (Rt.same(y_698, (base_676 + (double) (1))) ? e.plank_525 : e.log_524), Rt.U, Rt.U, Rt.U));
													}
												}
											}
											if ((Rt.n(D_672) < 5.0)) {
												{
													if (edge_693) {
														Rt.drop(put542_96(e, Rt.box(x_690), Rt.box((base_676 + (double) (2))), Rt.box(z_688), e.plank_525, "fe", Rt.U, Rt.U));
													}
													if (corner_694) {
														{
															Rt.drop(put542_96(e, Rt.box(x_690), Rt.box((base_676 + (double) (3))), Rt.box(z_688), e.plank_525, "fe", Rt.U, Rt.U));
															Rt.drop(put542_96(e, Rt.box(x_690), Rt.box((base_676 + (double) (4))), Rt.box(z_688), e.plank_525, "fe", Rt.U, Rt.U));
														}
													}
													Rt.drop(put542_96(e, Rt.box(x_690), Rt.box((base_676 + (double) (5))), Rt.box(z_688), e.plank_525, "sl", Rt.U, Rt.U));
												}
											}
											continue;
										}
									}
									{
										Object y_702 = Rt.add(g_692, Rt.box(1));
										for (; (Rt.n(y_702) <= topY_695); Rt.drop(Rt.last(y_702 = Rt.box((t934 = Rt.n(y_702)) + 1), t934))) {
											{
												boolean wall_704 = (edge_693 || (Rt.n(y_702) <= base_676));
												if (((((((Rt.n(y_702) > base_676) && (Rt.n(y_702) <= (base_676 + (double) (2)))) && edge_693) && near455_83(u5, e.i_500, Rt.box((x_690 + 0.5)), Rt.box((z_688 + 0.5)), e.G_506, e.c_502, e.r_519)) && (rt.nat(e.r_519, 0) < 1.1)) && (Rt.n(D_672) < 6.0))) {
													{
														wall_704 = false;
													}
												}
												if (Rt.same(y_702, (base_676 + (double) (up_677)))) {
													wall_704 = true;
												}
												if (wall_704) {
													Rt.drop(put542_96(e, Rt.box(x_690), y_702, Rt.box(z_688), ((corner_694 && !Rt.same(e.mat_513, 2)) ? rt.at(e.P_514, 7) : skin565_97(e, Rt.box(x_690), y_702, Rt.box(z_688), D_672)), Rt.U, Rt.U, Rt.U));
												} else {
													Rt.drop(del559_96(e, Rt.box(x_690), y_702, Rt.box(z_688)));
												}
											}
										}
									}
									if ((Rt.n(D_672) < 4.0)) {
										{
											if ((edge_693 && (corner_694 || (((x_690 + z_688) % 2.0) == 0)))) {
												Rt.drop(put542_96(e, Rt.box(x_690), Rt.box((topY_695 + (double) (1))), Rt.box(z_688), (s671.round_674 ? rt.at(e.P_514, 6) : skin565_97(e, Rt.box(x_690), Rt.box((topY_695 + (double) (1))), Rt.box(z_688), D_672)), (s671.round_674 ? "sl" : ""), Rt.U, Rt.U));
											}
										}
									}
									if ((((edge_693 && !(corner_694)) && (Rt.n(D_672) < 5.0)) && (Rt.same(x_690, s671.X_678) || Rt.same(z_688, s671.Z_679)))) {
										{
											double y_708 = (base_676 - 2.0);
											if ((y_708 > Rt.n(Rt.add(g_692, Rt.box(2))))) {
												{
													Rt.drop(del559_96(e, Rt.box(x_690), Rt.box(y_708), Rt.box(z_688)));
													Rt.drop(put542_96(e, Rt.box(x_690), Rt.box(y_708), Rt.box(z_688), "bars", "pl", Rt.box((Rt.same(x_690, s671.X_678) ? 0 : 1)), Rt.U));
												}
											}
										}
									}
								}
							}
						}
					}
				}
				if ((!(e.wood_515) && (Rt.n(D_672) < 4.0))) {
					{
						Rt.drop(put542_96(e, s671.X_678, Rt.box((base_676 + (double) (1))), s671.Z_679, "lantern", "la", Rt.U, Rt.U));
						if (Rt.truthy(e.col_522)) {
							{
								{
									int y_713 = 1;
									for (; ((double) (y_713) <= 3.0); Rt.drop((y_713++))) {
										Rt.drop(put542_96(e, s671.X_678, Rt.box(((base_676 + (double) (up_677)) + (double) (y_713))), s671.Z_679, "oak", "fe", Rt.U, Rt.U));
									}
								}
								Rt.drop(put542_96(e, Rt.add(s671.X_678, Rt.box(1)), Rt.box(((base_676 + (double) (up_677)) + (double) (3))), s671.Z_679, "wool", "pl", Rt.box(0), e.col_522));
								Rt.drop(put542_96(e, Rt.add(s671.X_678, Rt.box(2)), Rt.box(((base_676 + (double) (up_677)) + (double) (3))), s671.Z_679, "wool", "pl", Rt.box(0), e.col_522));
								Rt.drop(put542_96(e, Rt.add(s671.X_678, Rt.box(1)), Rt.box(((base_676 + (double) (up_677)) + (double) (2))), s671.Z_679, "wool", "pl", Rt.box(0), e.col_522));
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object one497541_128(S499 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double t935 = 0;
		for (It i780 = rt.iter(Rt.arr(Rt.box((-1)), Rt.box(1))); i780.next(); ) {
			Object e_781 = i780.v;
			{
				Object m_783 = nb131_32(u5, e.w_501, e.c_502, e_781);
				Object g_784 = (((Rt.n(m_783) >= 0.0) && !Rt.same(m_783, e.c_502)) ? rt.at(rt.get(e.G_506, "gc"), m_783) : (Object) null);
				if (Rt.truthy(g_784)) {
					{
						int a_786 = (-1);
						for (; ((double) (a_786) <= 1.0); Rt.drop((a_786++))) {
							{
								int b_788 = (-4);
								for (; ((double) (b_788) <= 4.0); Rt.drop((b_788++))) {
									{
										Object x_790 = Rt.add(rt.get(g_784, "x"), Rt.box((Rt.truthy(rt.get(g_784, "ax")) ? a_786 : b_788)));
										Object z_791 = Rt.add(rt.get(g_784, "z"), Rt.box((Rt.truthy(rt.get(g_784, "ax")) ? b_788 : a_786)));
										if (((((Rt.n(x_790) < e.x0_511) || (Rt.n(z_791) < e.z0_512)) || (Rt.n(x_790) > (e.x0_511 + (double) (15)))) || (Rt.n(z_791) > (e.z0_512 + (double) (15))))) {
											continue;
										}
										{
											Object y_793 = Rt.add(height50_18(u5, x_790, z_791), Rt.box(1));
											for (; Rt.le(y_793, Rt.add(rt.get(g_784, "y"), Rt.box(4))); Rt.drop(Rt.last(y_793 = Rt.box((t935 = Rt.n(y_793)) + 1), t935))) {
												Rt.drop(del559_96(e, x_790, y_793, z_791));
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
		if (Rt.truthy(e.gate_518)) {
			Rt.drop(gatehouse714_131(e));
		}
		{
			final Object o794 = e.B_526;
			for (String i794 : rt.keysIn(o794)) {
				if (!rt.still(o794, i794)) continue;
				Object k_795 = i794;
				if (!(Rt.truthy(rt.at(e.used_504, k_795)))) {
					{
						Rt.drop(rt.nput(e.used_504, k_795, (double) (1)));
						Rt.drop(rt.m_push(e.out_503, rt.at(e.B_526, k_795)));
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object one497_93(S5 e, Object p0, Object p1, Object p2, Object p3, Object p4) {
		final Rt rt = e.rt;
		S499 s499 = new S499(e);
		s499.i_500 = p0;
		s499.w_501 = p1;
		s499.c_502 = p2;
		s499.out_503 = p3;
		s499.used_504 = p4;
		one497505_94(s499);
		one497538_119(s499);
		one497539_121(s499);
		one497541_128(s499);
		return Rt.U;
	}
	static Object put542_96(S499 e, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
		final Rt rt = e.rt;
		Object t937 = Rt.U; Object t938 = Rt.U;
		Object x_545 = p0;
		Object y_546 = p1;
		Object z_547 = p2;
		Object t_548 = p3;
		Object s_549 = p4;
		Object q_550 = p5;
		Object cc_551 = p6;
		if (((((Rt.n(x_545) < e.x0_511) || (Rt.n(z_547) < e.z0_512)) || (Rt.n(x_545) > (e.x0_511 + (double) (15)))) || (Rt.n(z_547) > (e.z0_512 + (double) (15))))) {
			return Rt.U;
		}
		Object b_552 = Rt.ob(H936, x_545, y_546, z_547, t_548, (Rt.truthy((t937 = s_549)) ? t937 : ""), (Rt.truthy((t938 = q_550)) ? t938 : Rt.box(0)));
		if (Rt.truthy(cc_551)) {
			Rt.drop(rt.set(b_552, "c", cc_551));
		}
		Rt.drop(rt.put(e.B_526, Rt.cat(x_545, ",", y_546, ",", z_547), b_552));
		return Rt.U;
	}
	static Object get553_96(S499 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object x_556 = p0;
		Object y_557 = p1;
		Object z_558 = p2;
		return rt.at(e.B_526, Rt.cat(x_556, ",", y_557, ",", z_558));
	}
	static Object del559_96(S499 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object x_562 = p0;
		Object y_563 = p1;
		Object z_564 = p2;
		Rt.drop(rt.del(e.B_526, Rt.cat(x_562, ",", y_563, ",", z_564)));
		return Rt.U;
	}
	static Object skin565_97(S499 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object x_568 = p0;
		Object y_569 = p1;
		Object z_570 = p2;
		Object d_571 = p3;
		double h_572 = hash77_19(u5, x_568, y_569, z_570);
		Object m_573 = Rt.add(e.mossy_523, Rt.box(((Rt.n(d_571) * 0.045) * ((h_572 > 0.5) ? 1.4 : 0.7))));
		return ((hash77_19(u5, x_568, z_570, Rt.add(y_569, Rt.box(9))) < Rt.n(m_573)) ? ((hash77_19(u5, y_569, x_568, z_570) < 0.7) ? rt.at(e.P_514, 3) : rt.at(e.P_514, 4)) : rt.at(e.P_514, ((h_572 < 0.4) ? 0 : ((h_572 < 0.78) ? 1 : 2))));
	}
	static boolean horiz574_98(S499 e, Object p0) {
		final Rt rt = e.rt;
		Object q_577 = p0;
		return (Math.abs(rt.nat(rt.get(e.G_506, "TX"), q_577)) >= Math.abs(rt.nat(rt.get(e.G_506, "TZ"), q_577)));
	}
	static Object arc578_98(S499 e, Object p0) {
		final Rt rt = e.rt;
		Object q_581 = p0;
		return rt.at(rt.get(e.G_506, "R"), q_581);
	}
	static Object dmg582_99(S499 e, Object p0) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object q_585 = p0;
		return val347_64(u5, e.G_506, rt.get(e.w_501, "d"), q_585);
	}
	static Object lev586_99(S499 e, Object p0) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object q_589 = p0;
		return (Rt.same(rt.at(rt.get(e.w_501, "f"), e.c_502), 1) ? Rt.box(9) : val347_64(u5, e.G_506, rt.get(e.w_501, "h"), q_589));
	}
	static Object topOf590_100(S499 e, double p0, double p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double x_593 = p0;
		double z_594 = p1;
		Object q_595 = p2;
		Object g_596 = p3;
		Object l_597 = lev586_99(e, q_595);
		Object d_598 = dmg582_99(e, q_595);
		Object full_599 = rt.at(e.T_508, q_595);
		Object t_600 = full_599;
		if ((Rt.n(l_597) < 8.95)) {
			t_600 = Rt.add(g_596, Rt.box(((Rt.n(full_599) - Rt.n(g_596)) * Math.max(0.0, ((Rt.n(l_597) / 9.0) + ((soft84_20(u5, Rt.box(x_593), Rt.box(z_594), 3) - 0.5) * 0.16))))));
		}
		if ((Rt.n(d_598) > 1.5)) {
			{
				double s_602 = soft84_20(u5, Rt.box(x_593), Rt.box(z_594), 11);
				Rt.drop((t_600 = Rt.box((Rt.n(t_600) - ((Math.max(0.0, (((Rt.n(d_598) - 1.5) / 7.5) - (s_602 * 0.75))) * (Rt.n(full_599) - Rt.n(g_596))) * 1.9)))));
			}
		}
		return t_600;
	}
	static Object anonymous645_116(S499 e, Object p0) {
		final Rt rt = e.rt;
		Object k_648 = p0;
		return rt.at(e.B_526, k_648);
	}
	static boolean into682_121(S671 e, double p0, double p1) {
		final Rt rt = e.rt;
		double x_685 = p0;
		double z_686 = p1;
		return (!(e.round_674) || ((((x_685 - Rt.n(e.X_678)) * (x_685 - Rt.n(e.X_678))) + ((z_686 - Rt.n(e.Z_679)) * (z_686 - Rt.n(e.Z_679)))) <= 11.0));
	}
	static Object gatehouse714717_132(S716 e) {
		final Rt rt = e.rt;
		final S499 u499 = e.up;
		final S5 u5 = e.up.up;
		Object t939 = Rt.U; Object t940 = Rt.U;
		e.l_718 = rt.at(rt.get(u499.w_501, "h"), u499.c_502);
		e.D_719 = rt.at(rt.get(u499.w_501, "d"), u499.c_502);
		e.g_720 = u499.gate_518;
		e.y_721 = rt.get(e.g_720, "y");
		e.wide_722 = rt.get(e.g_720, "wide");
		e.deep_723 = (u499.wood_515 ? 0 : 2);
		e.sill_725 = Rt.add(e.y_721, Rt.box(5));
		e.roof_726 = (u499.wood_515 ? e.sill_725 : Rt.box(Math.max(Rt.n(Rt.add(e.sill_725, Rt.box(1))), Math.floor(rt.nat(u499.T_508, ((Rt.n(rt.get(e.g_720, "c")) * 24.0) + (double) (12)))))));
		e.full_727 = (Rt.n(e.l_718) >= 9.0);
		{
			int a_737 = (-1);
			for (; ((double) (a_737) <= 1.0); Rt.drop((a_737++))) {
				{
					int b_739 = (-8);
					for (; ((double) (b_739) <= 8.0); Rt.drop((b_739++))) {
						{
							Object x_741 = Rt.U;
							Object z_742 = Rt.U;
							Rt.drop(Rt.last(Rt.last(Rt.last((t939 = rt.row(at731_132(e, Rt.box(a_737), (double) (b_739)))), (x_741 = rt.at(t939, 0))), (z_742 = rt.at(t939, 1))), t939));
							{
								int v_744 = 1;
								for (; ((double) (v_744) < 60.0); Rt.drop((v_744++))) {
									{
										Object h_746 = height50_18(u5, x_741, z_742);
										if (Rt.gt(Rt.add(h_746, Rt.box(v_744)), (e.full_727 ? Rt.add(e.y_721, Rt.box(4)) : Rt.add(e.y_721, Rt.box(40))))) {
											break;
										}
										if (((Math.abs((double) (b_739)) <= 4.0) || Rt.truthy(get553_96(u499, x_741, Rt.add(h_746, Rt.box(v_744)), z_742)))) {
											Rt.drop(del559_96(u499, x_741, Rt.add(h_746, Rt.box(v_744)), z_742));
										}
									}
								}
							}
						}
					}
				}
			}
		}
		e.tall_728 = Rt.add(e.roof_726, Rt.box(2));
		return Rt.GO;
	}
	static Object gatehouse714730_135(S716 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up.up;
		final S499 u499 = e.up;
		Object t941 = Rt.U; Object t942 = Rt.U; double t943 = 0; double t944 = 0; double t945 = 0; Object t946 = Rt.U; Object t947 = Rt.U;
		{
			double a_752 = (-Rt.n(e.wide_722));
			for (; (a_752 <= Rt.n(e.wide_722)); Rt.drop((a_752++))) {
				{
					double b_754 = (-(double) (e.deep_723));
					for (; (b_754 <= (double) (e.deep_723)); Rt.drop((b_754++))) {
						{
							Object x_756 = Rt.U;
							Object z_757 = Rt.U;
							Rt.drop(Rt.last(Rt.last(Rt.last((t941 = rt.row(at731_132(e, Rt.box(a_752), b_754))), (x_756 = rt.at(t941, 0))), (z_757 = rt.at(t941, 1))), t941));
							Object gr_758 = height50_18(u5, x_756, z_757);
							boolean post_759 = (Math.abs(a_752) >= 2.0);
							double cap_760 = (Math.floor((e.full_727 ? (((post_759 && (Rt.n(e.wide_722) > 2.0)) && (Math.abs(b_754) == e.deep_723)) ? Rt.n(e.tall_728) : Rt.n(e.roof_726)) : Rt.n(rise747_134(e, e.roof_726)))) - ((Rt.n(e.D_719) > 3.0) ? Math.floor((((Rt.n(e.D_719) - 3.0) * soft84_20(u5, x_756, z_757, 40)) * 1.6)) : 0.0));
							if (u499.wood_515) {
								{
									if ((Math.abs(a_752) == 2)) {
										{
											{
												Object v_764 = Rt.add(gr_758, Rt.box(1));
												for (; (Rt.n(v_764) <= Math.min(cap_760, Rt.n(Rt.add(e.sill_725, Rt.box(1))))); Rt.drop(Rt.last(v_764 = Rt.box((t943 = Rt.n(v_764)) + 1), t943))) {
													Rt.drop(put542_96(u499, x_756, v_764, z_757, u499.log_524, Rt.U, Rt.U, Rt.U));
												}
											}
											if (e.full_727) {
												Rt.drop(put542_96(u499, x_756, Rt.add(e.sill_725, Rt.box(2)), z_757, "lantern", "la", Rt.U, Rt.U));
											}
										}
									} else {
										if ((((Math.abs(a_752) < 2.0) && e.full_727) && (Rt.n(e.D_719) < 6.0))) {
											{
												Rt.drop(put542_96(u499, x_756, e.sill_725, z_757, u499.log_524, "", Rt.box((Rt.truthy(rt.get(e.g_720, "ax")) ? 1 : 2)), Rt.U));
												if (Rt.truthy(a_752)) {
													Rt.drop(put542_96(u499, x_756, Rt.add(e.sill_725, Rt.box(1)), z_757, u499.plank_525, "fe", Rt.U, Rt.U));
												}
											}
										}
									}
									continue;
								}
							}
							if (post_759) {
								{
									Object v_767 = Rt.add(gr_758, Rt.box(1));
									for (; (Rt.n(v_767) <= cap_760); Rt.drop(Rt.last(v_767 = Rt.box((t944 = Rt.n(v_767)) + 1), t944))) {
										Rt.drop(put542_96(u499, x_756, v_767, z_757, (((Rt.same(Math.abs(a_752), e.wide_722) && (Math.abs(b_754) == e.deep_723)) && !Rt.same(u499.mat_513, 2)) ? rt.at(u499.P_514, 7) : skin565_97(u499, x_756, v_767, z_757, e.D_719)), Rt.U, Rt.U, Rt.U));
									}
								}
							} else {
								if ((e.full_727 && (Rt.n(e.D_719) < 8.0))) {
									{
										{
											Object v_770 = e.sill_725;
											for (; (Rt.n(v_770) <= cap_760); Rt.drop(Rt.last(v_770 = Rt.box((t945 = Rt.n(v_770)) + 1), t945))) {
												Rt.drop(put542_96(u499, x_756, v_770, z_757, skin565_97(u499, x_756, v_770, z_757, e.D_719), Rt.U, Rt.U, Rt.U));
											}
										}
										if ((Rt.truthy(a_752) && (Rt.n(e.D_719) < 6.0))) {
											Rt.drop(put542_96(u499, x_756, Rt.box((Rt.n(e.sill_725) - 1.0)), z_757, rt.at(u499.P_514, 5), "st", Rt.box(((double) ((Rt.truthy(rt.get(e.g_720, "ax")) ? ((a_752 < 0.0) ? 2 : 0) : ((a_752 < 0.0) ? 3 : 1))) + (double) (4))), Rt.U));
										}
										if (((b_754 == 0) && !(Rt.truthy(a_752)))) {
											Rt.drop(put542_96(u499, x_756, Rt.box((Rt.n(e.sill_725) - 1.0)), z_757, "bars", "pl", Rt.box((Rt.truthy(rt.get(e.g_720, "ax")) ? 0 : 1)), Rt.U));
										}
									}
								}
							}
							if ((((e.full_727 && (Rt.n(e.D_719) < 4.0)) && ((Math.abs(b_754) == e.deep_723) || Rt.same(Math.abs(a_752), e.wide_722))) && ((((a_752 + b_754) + (double) (16)) % 2.0) == 0))) {
								Rt.drop(put542_96(u499, x_756, Rt.box((cap_760 + (double) (1))), z_757, (Rt.same(u499.mat_513, 2) ? rt.at(u499.P_514, 6) : skin565_97(u499, x_756, Rt.box((cap_760 + (double) (1))), z_757, e.D_719)), (Rt.same(u499.mat_513, 2) ? "sl" : ""), Rt.U, Rt.U));
							}
						}
					}
				}
			}
		}
		if (((e.full_727 && !(u499.wood_515)) && (Rt.n(e.D_719) < 5.0))) {
			for (It i771 = rt.iter(Rt.arr(Rt.box((-1)), Rt.box(1))); i771.next(); ) {
				Object e_772 = i771.v;
				{
					int f_774 = (Rt.truthy(rt.get(e.g_720, "ax")) ? ((Rt.n(e_772) < 0.0) ? 3 : 1) : ((Rt.n(e_772) < 0.0) ? 2 : 0));
					for (It i775 = rt.iter(Rt.arr(Rt.box((-2)), Rt.box(2))); i775.next(); ) {
						Object a_776 = i775.v;
						{
							Object x_778 = Rt.U;
							Object z_779 = Rt.U;
							Rt.drop(Rt.last(Rt.last(Rt.last((t946 = rt.row(at731_132(e, a_776, (Rt.n(e_772) * ((double) (e.deep_723) + (double) (1)))))), (x_778 = rt.at(t946, 0))), (z_779 = rt.at(t946, 1))), t946));
							if ((((Rt.n(e.wide_722) > 2.0) && Rt.truthy(u499.col_522)) && !(Rt.truthy(get553_96(u499, x_778, Rt.add(e.y_721, Rt.box(5)), z_779))))) {
								Rt.drop(put542_96(u499, x_778, Rt.add(e.y_721, Rt.box(5)), z_779, "banner", "", Rt.box(f_774), u499.col_522));
							}
							if (!(Rt.truthy(get553_96(u499, x_778, Rt.add(e.y_721, Rt.box(3)), z_779)))) {
								Rt.drop(put542_96(u499, x_778, Rt.add(e.y_721, Rt.box(3)), z_779, "walltorch", "", Rt.box(f_774), Rt.U));
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object gatehouse714_131(S499 e) {
		final Rt rt = e.rt;
		S716 s716 = new S716(e);
		gatehouse714717_132(s716);
		gatehouse714730_135(s716);
		return Rt.U;
	}
	static Object at731_132(S716 e, Object p0, double p1) {
		final Rt rt = e.rt;
		Object a_734 = p0;
		double b_735 = p1;
		return (Rt.truthy(rt.get(e.g_720, "ax")) ? Rt.arr(Rt.add(rt.get(e.g_720, "x"), a_734), Rt.add(rt.get(e.g_720, "z"), Rt.box(b_735))) : Rt.arr(Rt.add(rt.get(e.g_720, "x"), Rt.box(b_735)), Rt.add(rt.get(e.g_720, "z"), a_734)));
	}
	static Object rise747_134(S716 e, Object p0) {
		final Rt rt = e.rt;
		Object v_750 = p0;
		return Rt.add(Rt.add(e.y_721, Rt.box(1)), Rt.box((((Rt.n(v_750) - Rt.n(e.y_721)) * Rt.n(e.l_718)) / 9.0)));
	}
	static boolean hit797_145(S5 e, Object p0, Object p1, double p2) {
		final Rt rt = e.rt;
		Object t948 = Rt.U; Object t949 = Rt.U;
		Object bx_800 = p0;
		Object bz_801 = p1;
		double more_802 = p2;
		if (!(fresh105_25(e))) {
			return false;
		}
		double i_803 = ((double) ((Rt.i32(Rt.n(bx_800)) >> 4)) + ((double) ((Rt.i32(Rt.n(bz_801)) >> 4)) * (double) (e.W_6)));
		Object A_804 = rt.at(e.TI_13, i_803);
		if (!(Rt.truthy(A_804))) {
			return false;
		}
		Object r_805 = Rt.arr(Rt.box(0), Rt.box(0), Rt.box(0));
		for (It i806 = rt.iter(A_804); i806.next(); ) {
			Object w_807 = Rt.U;
			Object c_808 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t948 = rt.row(i806.v)), (w_807 = rt.at(t948, 0))), (c_808 = rt.at(t948, 1))), t948));
			{
				if (Rt.same(rt.at(rt.get(w_807, "f"), c_808), 1)) {
					continue;
				}
				Object G_810 = rt.at(e.GEO_14, rt.get(w_807, "id"));
				Object t_811 = rt.at(rt.get(G_810, "tow"), c_808);
				Object g_812 = rt.at(rt.get(G_810, "gc"), c_808);
				if ((near455_83(e, Rt.box(i_803), Rt.add(bx_800, Rt.box(0.5)), Rt.add(bz_801, Rt.box(0.5)), G_810, c_808, r_805) && Rt.le(rt.at(r_805, 0), Rt.add(rt.at(e.HALF_25, rt.get(w_807, "m")), Rt.box(more_802))))) {
					return true;
				}
				if ((Rt.truthy(t_811) && (Math.max(Math.abs((Rt.n(bx_800) - Rt.n(rt.get(t_811, "x")))), Math.abs((Rt.n(bz_801) - Rt.n(rt.get(t_811, "z"))))) <= ((double) (3) + more_802)))) {
					return true;
				}
				if (((Rt.truthy(g_812) && (Math.abs((Rt.truthy(rt.get(g_812, "ax")) ? (Rt.n(bx_800) - Rt.n(rt.get(g_812, "x"))) : (Rt.n(bz_801) - Rt.n(rt.get(g_812, "z"))))) <= Rt.n(Rt.add(rt.get(g_812, "wide"), Rt.box(more_802))))) && (Math.abs((Rt.truthy(rt.get(g_812, "ax")) ? (Rt.n(bz_801) - Rt.n(rt.get(g_812, "z"))) : (Rt.n(bx_800) - Rt.n(rt.get(g_812, "x"))))) <= ((double) (2) + more_802)))) {
					return true;
				}
			}
		}
		return false;
	}
	static Object attach813_147(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object sim_816 = p0;
		e.Sim_8 = sim_816;
		e.S0_9 = (Object) null;
		e.GEO_14 = Rt.ob();
		e.TI_13 = Rt.ob();
		e.L_17 = land42_17(e);
		return e.Walls_41;
	}
	static Object sig817_148(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t950 = Rt.U; Object t951 = Rt.U; Object t952 = Rt.U;
		Object i_820 = p0;
		if ((!(fresh105_25(e)) || !(Rt.truthy(rt.at(e.SEEN_15, i_820))))) {
			return "";
		}
		Object A_821 = rt.at(e.TI_13, i_820);
		if (!(Rt.truthy(A_821))) {
			return "";
		}
		if (!(Rt.truthy(e.L_17))) {
			e.L_17 = land42_17(e);
		}
		Object s_822 = "";
		for (It i823 = rt.iter(A_821); i823.next(); ) {
			Object w_824 = Rt.U;
			Object c_825 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t950 = rt.row(i823.v)), (w_824 = rt.at(t950, 0))), (c_825 = rt.at(t950, 1))), t950));
			{
				Object G_827 = rt.at(e.GEO_14, rt.get(w_824, "id"));
				Object K_828 = tops359_68(e, G_827);
				Rt.drop((s_822 = Rt.cat(s_822, Rt.add(Rt.add(Rt.add(rt.get(w_824, "id"), rt.get(w_824, "s")), (Rt.truthy(rt.get(w_824, "x")) ? "x" : rt.get((Rt.truthy((t952 = rt.at(rt.get(e.S0_9, "clans"), rt.get(rt.at(rt.get(e.S0_9, "towns"), rt.get(w_824, "t")), "clan")))) ? t952 : Rt.ob()), "col"))), Rt.box(old451_80(e, w_824))))));
				for (It i829 = rt.iter(Rt.arr(Rt.box((-1)), Rt.box(0), Rt.box(1))); i829.next(); ) {
					Object d_830 = i829.v;
					{
						Object m_832 = (Rt.truthy(d_830) ? nb131_32(e, w_824, c_825, d_830) : c_825);
						if ((Rt.n(m_832) >= 0.0)) {
							Rt.drop((s_822 = Rt.cat(s_822, Rt.cat(",", rt.at(rt.get(w_824, "h"), m_832), rt.at(rt.get(w_824, "d"), m_832), rt.at(rt.get(w_824, "q"), m_832), rt.at(rt.get(K_828, "sum"), m_832)))));
						}
					}
				}
			}
		}
		return s_822;
	}
	static boolean has833_149(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_836 = p0;
		Object z_837 = p1;
		return hit797_145(e, x_836, z_837, 0.2);
	}
	static boolean near838_149(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_841 = p0;
		Object z_842 = p1;
		return hit797_145(e, x_841, z_842, 3.0);
	}
	static Object gates843_150(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t_846 = p0;
		Object o_847 = Rt.arr();
		if (!(fresh105_25(e))) {
			return o_847;
		}
		for (It i848 = rt.iter(rt.get(rt.get(e.S0_9, "walls"), "l")); i848.next(); ) {
			Object w_849 = i848.v;
			if ((Rt.same(rt.get(w_849, "t"), t_846) && !(Rt.truthy(rt.get(w_849, "o"))))) {
				for (It i850 = rt.iter(rt.get(rt.at(e.GEO_14, rt.get(w_849, "id")), "gates")); i850.next(); ) {
					Object g_851 = i850.v;
					if (drawn100_24(e, w_849, rt.get(g_851, "c"))) {
						Rt.drop(rt.m_push(o_847, Rt.ob(H953, rt.get(g_851, "x"), rt.get(g_851, "z"), rt.get(g_851, "ax"), rt.get(g_851, "tile"))));
					}
				}
			}
		}
		return o_847;
	}
	static boolean gateAt852_151(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t954 = Rt.U; Object t955 = Rt.U;
		Object i_855 = p0;
		if ((!(fresh105_25(e)) || !(Rt.truthy(rt.at(e.TI_13, i_855))))) {
			return false;
		}
		for (It i856 = rt.iter(rt.at(e.TI_13, i_855)); i856.next(); ) {
			Object w_857 = Rt.U;
			Object c_858 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t954 = rt.row(i856.v)), (w_857 = rt.at(t954, 0))), (c_858 = rt.at(t954, 1))), t954));
			if ((!Rt.same(rt.at(rt.get(w_857, "f"), c_858), 1) && !(Rt.truthy(rt.at(rt.get(rt.at(e.GEO_14, rt.get(w_857, "id")), "gc"), c_858))))) {
				return false;
			}
		}
		return true;
	}
	static Object walk859_152(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t_862 = p0;
		Object o_863 = Rt.arr();
		if (!(fresh105_25(e))) {
			return o_863;
		}
		if (!(Rt.truthy(e.L_17))) {
			e.L_17 = land42_17(e);
		}
		for (It i864 = rt.iter(rt.get(rt.get(e.S0_9, "walls"), "l")); i864.next(); ) {
			Object w_865 = i864.v;
			if ((((Rt.same(rt.get(w_865, "t"), t_862) && !(Rt.truthy(rt.get(w_865, "o")))) && !(Rt.truthy(rt.get(w_865, "x")))) && !Rt.same(rt.get(w_865, "m"), 1))) {
				{
					Object G_867 = rt.at(e.GEO_14, rt.get(w_865, "id"));
					Object K_868 = tops359_68(e, G_867);
					{
						double q_870 = 0.0;
						for (; (q_870 < Rt.n(rt.get(G_867, "N"))); Rt.drop((q_870 = (q_870 + (double) (3))))) {
							{
								double c_872 = Math.floor((q_870 / 24.0));
								if (((Rt.truthy(rt.at(rt.get(K_868, "on"), q_870)) && (rt.nat(rt.get(w_865, "h"), c_872) >= 9.0)) && (rt.nat(rt.get(w_865, "d"), c_872) < 3.0))) {
									Rt.drop(rt.m_push(o_863, Rt.arr(Rt.box(Math.floor(rt.nat(rt.get(G_867, "X"), q_870))), Rt.box((Math.ceil(rt.nat(rt.get(K_868, "T"), q_870)) + (double) (1))), Rt.box(Math.floor(rt.nat(rt.get(G_867, "Z"), q_870))))));
								}
							}
						}
					}
				}
			}
		}
		return o_863;
	}
	static Object info873_153(S5 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t956 = Rt.U; Object t957 = Rt.U; Object t958 = Rt.U;
		Object bx_876 = p0;
		Object by_877 = p1;
		Object bz_878 = p2;
		if (!(hit797_145(e, bx_876, bz_878, 0.9))) {
			return (Object) null;
		}
		Object w_879 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t956 = rt.row(rt.at(rt.at(e.TI_13, ((double) ((Rt.i32(Rt.n(bx_876)) >> 4)) + ((double) ((Rt.i32(Rt.n(bz_878)) >> 4)) * (double) (e.W_6)))), 0))), (w_879 = rt.at(t956, 0))), t956));
		Object t_880 = (Rt.truthy((t958 = rt.at(rt.get(e.S0_9, "towns"), rt.get(w_879, "t")))) ? t958 : Rt.ob());
		Object nm_881 = rt.at(Rt.arr("", "palisade", "wall", "wall", "wall"), rt.get(w_879, "m"));
		return Rt.ob(H959, "wall", rt.get(w_879, "t"), (Rt.truthy(rt.get(w_879, "x")) ? Rt.cat("What is left of the ", nm_881, " at ", rt.get(t_880, "n")) : (Rt.truthy(rt.get(w_879, "o")) ? Rt.cat("The old ", nm_881, " of ", rt.get(t_880, "n")) : (Rt.is(rt.get(w_879, "s"), "build") ? Rt.cat("The ", nm_881, " of ", rt.get(t_880, "n"), ", unfinished") : Rt.cat("The ", nm_881, " of ", rt.get(t_880, "n"))))), rt.m_map(rt.m_filter(rt.get(w_879, "why"), rt.glob("Boolean")), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous882_153((S5) f, a))));
	}
	static Object anonymous882_153(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object q_885 = p0;
		return Rt.ob(H960, rt.at(q_885, 0), rt.at(q_885, 1), rt.at(q_885, 2));
	}
	static Object _geo886_154(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object id_889 = p0;
		return rt.at(e.GEO_14, id_889);
	}
	static Object _tops890_154(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object id_893 = p0;
		if (!(Rt.truthy(e.L_17))) {
			e.L_17 = land42_17(e);
		}
		return tops359_68(e, rt.at(e.GEO_14, id_893));
	}
}
