// Made by mod/core/tools/aot.js from src/rules/walls.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_rules_walls {
	public static final String FROM = "src/rules/walls.js", HASH = "f8ae1d459a917b2b";
	static final Shape H917 = Rt.shape("farm", "dock", "mill", "watermill", "light", "mine", "graves", "oak");
	static final Shape H919 = Rt.shape("load", "townEnd", "year", "f", "at", "main", "inside", "MAT", "info");
	static final Shape H920 = Rt.shape("free", "crop", "approval", "relation");
	static final Shape H921 = Rt.shape("town", "world");
	static final Shape H928 = Rt.shape("p", "f");
	static final Shape H935 = Rt.shape("ty");
	static final Shape H947 = Rt.shape("ty", "P", "C", "by", "w");
	static final Shape H951 = Rt.shape("id", "t", "y", "end", "s", "m", "fr", "who", "ag", "p", "h", "d", "q", "f", "why", "sl", "k");
	static final Shape H962 = Rt.shape("ty", "by", "w");
	static final Shape H963 = Rt.shape("ty", "by");
	static final Shape H969 = Rt.shape("v");
	static final Shape H980 = Rt.shape("ty", "P", "by", "w");
	static final Shape H994 = Rt.shape("a", "c", "b");
	static final Shape H995 = Rt.shape("id", "t", "y", "end", "s", "m", "fr", "who", "ag", "o", "a", "b", "p", "h", "d", "q", "f", "why", "sl", "k");
	static final Shape H1023 = Rt.shape("w", "c");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; Object Sim_4 = Rt.U; Object MAT_5 = Rt.U; Object COST_6 = Rt.U; Object ROT_7 = Rt.U; Object NOTIN_8 = Rt.U; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S11 extends Frame { final S3 up; Object k_12 = Rt.U; Object W_13 = Rt.U; Object H_14 = Rt.U; Object N_15 = Rt.U; Object rnd_16 = Rt.U; Object ri_17 = Rt.U; Object pick_18 = Rt.U; Object has_19 = Rt.U; Object seedAt_20 = Rt.U; Object clamp_21 = Rt.U; Object log_22 = Rt.U; Object at_23 = Rt.U; Object because_24 = Rt.U; Object year_25 = Rt.U; Object age_26 = Rt.U; Object say_27 = Rt.U; Object cool_28 = Rt.U; Object dist_29 = Rt.U; Object lead_30 = Rt.U; Object work_31 = Rt.U; Object residents_32 = Rt.U; Object opin_33 = Rt.U; Object rel_34 = Rt.U; Object built_35 = Rt.U; Object life_36 = Rt.U; Object yrs_37 = Rt.U; Object title_38 = Rt.U; Object bs_39 = Rt.U; Object bw_40 = Rt.U; Object bv_41 = Rt.U; Object bk_42 = Rt.U; Object main_45 = Rt.U; Object inside_51 = Rt.U; S11(S3 up) { super(up.rt); this.up = up; } }
	static final class S76 extends Frame { final S11 up; Object t_77 = Rt.U; S76(S11 up) { super(up.rt); this.up = up; } }
	static final class S88 extends Frame { final S11 up; Object w_89 = Rt.U; S88(S11 up) { super(up.rt); this.up = up; } }
	static final class S106 extends Frame { final S11 up; Object w_107 = Rt.U; S106(S11 up) { super(up.rt); this.up = up; } }
	static final class S178 extends Frame { final S11 up; Object t_179 = Rt.U; Object old_180 = Rt.U; Object S_182 = Rt.U; double n_189; double x0_190; double y0_191; Object E_192 = Rt.U; Object ring_198 = Rt.U; Object R_200 = Rt.U; S178(S11 up) { super(up.rt); this.up = up; } }
	static final class S296 extends Frame { final S11 up; Object P_298 = Rt.U; Object S_299 = Rt.U; Object ter_300 = Rt.U; Object n_301 = Rt.U; Object f_304 = Rt.U; Object G_311 = Rt.U; Object on_312 = Rt.U; S296(S11 up) { super(up.rt); this.up = up; } }
	static final class S348 extends Frame { final S296 up; Object i_349 = Rt.U; Object c_350 = Rt.U; S348(S296 up) { super(up.rt); this.up = up; } }
	static final class S364 extends Frame { final S296 up; int c_365; S364(S296 up) { super(up.rt); this.up = up; } }
	static final class S409 extends Frame { final S11 up; Object t_410 = Rt.U; S409(S11 up) { super(up.rt); this.up = up; } }
	static final class S458 extends Frame { final S11 up; Object P_463 = Rt.U; Object gone_479 = Rt.U; S458(S11 up) { super(up.rt); this.up = up; } }
	static final class S486 extends Frame { final S458 up; int v_487; S486(S458 up) { super(up.rt); this.up = up; } }
	static final class S528 extends Frame { final S11 up; Object w_529 = Rt.U; S528(S11 up) { super(up.rt); this.up = up; } }
	static final class S564 extends Frame { final S11 up; Object t_565 = Rt.U; S564(S11 up) { super(up.rt); this.up = up; } }
	static final class S573 extends Frame { final S11 up; Object w_574 = Rt.U; Object t_575 = Rt.U; Object Y_578 = Rt.U; double old_579; double mean_580; S573(S11 up) { super(up.rt); this.up = up; } }
	static final class S639 extends Frame { final S11 up; Object w_640 = Rt.U; Object t_641 = Rt.U; Object n_642 = Rt.U; Object all_643 = Rt.U; Object Y_645 = Rt.U; Object P_648 = Rt.U; Object y_650 = Rt.U; Object no_651 = Rt.U; Object l_652 = Rt.U; Object L_654 = Rt.U; Object pos_656 = Rt.U; Object runs_659 = Rt.U; Object kept_663 = Rt.U; Object m2_664 = Rt.U; S639(S11 up) { super(up.rt); this.up = up; } }
	static final class S774 extends Frame { final S11 up; Object w_775 = Rt.U; S774(S11 up) { super(up.rt); this.up = up; } }
	static final class S815 extends Frame { final S11 up; Object w_816 = Rt.U; S815(S11 up) { super(up.rt); this.up = up; } }
	static final class S891 extends Frame { final S11 up; Object w_893 = Rt.U; S891(S11 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			s3.Sim_4 = (!Rt.is(rt.typeofGlob("module"), "undefined") ? rt.call(rt.glob("require"), "./sim.js") : rt.get(rt.glob("window"), "Sim"));
			s3.MAT_5 = Rt.arr("", "palisade", "rough stone wall", "cut stone wall", "sandstone wall");
			s3.COST_6 = Rt.arr(Rt.box(0), Rt.box(0.1), Rt.box(0.17), Rt.box(0.24), Rt.box(0.19));
			s3.ROT_7 = Rt.arr(Rt.box(0), Rt.box(0.1), Rt.box(0.03), Rt.box(0.016), Rt.box(0.024));
			s3.NOTIN_8 = Rt.ob(H917, Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1));
			Rt.drop(rt.callM(s3.Sim_4, "use", "walls", new Fn(s3, "anonymous", 1, (f, n, a, b, c, r) -> anonymous9_13((S3) f, a))));
			if (!Rt.is(rt.typeofGlob("module"), "undefined")) {
				Rt.drop(rt.set(rt.glob("module"), "exports", s3.Sim_4));
			}
		}
		return Rt.U;
	}
	static Object anonymous9_13(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t918 = Rt.U;
		S11 s11 = new S11(e);
		s11.k_12 = p0;
		s11.inside_51 = new Fn(s11, "inside", 1, (f, n, a, b, c, r) -> inside150_26((S11) f, a));
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t918 = s11.k_12), (s11.W_13 = rt.get(t918, "W"))), (s11.H_14 = rt.get(t918, "H"))), (s11.N_15 = rt.get(t918, "N"))), (s11.rnd_16 = rt.get(t918, "rnd"))), (s11.ri_17 = rt.get(t918, "ri"))), (s11.pick_18 = rt.get(t918, "pick"))), (s11.has_19 = rt.get(t918, "has"))), (s11.seedAt_20 = rt.get(t918, "seedAt"))), (s11.clamp_21 = rt.get(t918, "clamp"))), (s11.log_22 = rt.get(t918, "log"))), (s11.at_23 = rt.get(t918, "at"))), (s11.because_24 = rt.get(t918, "because"))), (s11.year_25 = rt.get(t918, "year"))), (s11.age_26 = rt.get(t918, "age"))), (s11.say_27 = rt.get(t918, "say"))), (s11.cool_28 = rt.get(t918, "cool"))), (s11.dist_29 = rt.get(t918, "dist"))), (s11.lead_30 = rt.get(t918, "lead"))), (s11.work_31 = rt.get(t918, "work"))), (s11.residents_32 = rt.get(t918, "residents"))), (s11.opin_33 = rt.get(t918, "opin"))), (s11.rel_34 = rt.get(t918, "rel"))), (s11.built_35 = rt.get(t918, "built"))), (s11.life_36 = rt.get(t918, "life"))), (s11.yrs_37 = rt.get(t918, "yrs"))), (s11.title_38 = rt.get(t918, "title"))), t918));
		s11.bs_39 = (Object) null;
		s11.bw_40 = (Object) null;
		s11.bv_41 = Rt.box((-1));
		s11.bk_42 = (Object) null;
		s11.main_45 = new Fn(s11, "main", 1, (f, n, a, b, c, r) -> xmain74_16((S11) f, a));
		return Rt.ob(H919, new Fn(s11, "load", 0, (f, n, a, b, c, r) -> load790_135((S11) f)), new Fn(s11, "townEnd", 1, (f, n, a, b, c, r) -> townEnd795_136((S11) f, a)), new Fn(s11, "year", 0, (f, n, a, b, c, r) -> year802_137((S11) f)), Rt.ob(H920, new Fn(s11, "free", 2, (f, n, a, b, c, r) -> free854_151((S11) f, a, b)), new Fn(s11, "crop", 2, (f, n, a, b, c, r) -> crop859_152((S11) f, a, b)), new Fn(s11, "approval", 2, (f, n, a, b, c, r) -> approval865_153((S11) f, a, b)), new Fn(s11, "relation", 2, (f, n, a, b, c, r) -> relation871_154((S11) f, a, b))), new Fn(s11, "at", 1, (f, n, a, b, c, r) -> at881_155((S11) f, a)), s11.main_45, s11.inside_51, e.MAT_5, Rt.ob(H921, new Fn(s11, "town", 1, (f, n, a, b, c, r) -> town889_157((S11) f, a)), new Fn(s11, "world", 0, (f, n, a, b, c, r) -> world909_158((S11) f))));
	}
	static Object D68_16(S11 e) {
		final Rt rt = e.rt;
		return rt.get(rt.callM(e.k_12, "S"), "walls");
	}
	static Object touch71_16(S11 e) {
		final Rt rt = e.rt;
		Object t922 = Rt.U; double t923 = 0;
		Rt.drop(Rt.last(rt.set(t922 = D68_16(e), "v", Rt.box((t923 = Rt.n(rt.get(t922, "v"))) + 1)), t923));
		return Rt.U;
	}
	static Object xmain74_16(S11 e, Object p0) {
		final Rt rt = e.rt;
		S76 s76 = new S76(e);
		s76.t_77 = p0;
		return rt.m_find(rt.get(D68_16(e), "l"), new Fn(s76, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous78_16((S76) f, a))));
	}
	static boolean anonymous78_16(S76 e, Object p0) {
		final Rt rt = e.rt;
		Object w_81 = p0;
		return ((Rt.same(rt.get(w_81, "t"), rt.get(e.t_77, "id")) && !(Rt.truthy(rt.get(w_81, "o")))) && !(Rt.truthy(rt.get(w_81, "x"))));
	}
	static Object taken82_17(S11 e) {
		final Rt rt = e.rt;
		Object S_85 = rt.callM(e.k_12, "S");
		Object d_86 = rt.get(S_85, "walls");
		if (((!Rt.same(e.bs_39, S_85) || !Rt.same(e.bw_40, d_86)) || !Rt.same(e.bv_41, rt.get(d_86, "v")))) {
			{
				e.bs_39 = S_85;
				e.bw_40 = d_86;
				e.bv_41 = rt.get(d_86, "v");
				e.bk_42 = rt.make("Uint8Array", e.N_15);
				for (It i88 = rt.iter(rt.get(d_86, "l")); i88.next(); ) {
					S88 s88 = new S88(e);
					Rt.drop((s88.w_89 = i88.v));
					Rt.drop(rt.m_forEach(rt.get(s88.w_89, "p"), new Fn(s88, "anonymous", 2, (f, n, a, b, c, r) -> anonymous90_17((S88) f, a, b))));
				}
			}
		}
		return e.bk_42;
	}
	static Object anonymous90_17(S88 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object i_93 = p0;
		Object n_94 = p1;
		if ((!Rt.same(rt.at(rt.get(e.w_89, "f"), n_94), 1) && ((rt.nat(rt.get(e.w_89, "h"), n_94) > 0.0) || Rt.is(rt.get(e.w_89, "s"), "build")))) {
			Rt.drop(rt.nput(u11.bk_42, i_93, (double) (1)));
		}
		return Rt.U;
	}
	static double avg95_18(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object a_98 = p0;
		return (Rt.n(rt.m_reduce(a_98, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous99_18((S11) f, a, b)), Rt.box(0))) / Math.max(1.0, rt.nlen(a_98)));
	}
	static Object anonymous99_18(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_102 = p0;
		Object y_103 = p1;
		return Rt.add(x_102, y_103);
	}
	static Object past104_19(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S106 s106 = new S106(e);
		s106.w_107 = p0;
		Object i_108 = p1;
		return rt.m_filter(rt.m_map(rt.m_map(i_108, new Fn(s106, "anonymous", 1, (f, n, a, b, c, r) -> anonymous109_19((S106) f, a))), new Fn(s106, "anonymous", 1, (f, n, a, b, c, r) -> anonymous113_19((S106) f, a))), new Fn(s106, "anonymous", 1, (f, n, a, b, c, r) -> anonymous117_19((S106) f, a)));
	}
	static Object anonymous109_19(S106 e, Object p0) {
		final Rt rt = e.rt;
		Object q_112 = p0;
		return rt.at(rt.get(e.w_107, "why"), ((Rt.n(q_112) < 0.0) ? Rt.add(rt.len(rt.get(e.w_107, "why")), q_112) : q_112));
	}
	static Object anonymous113_19(S106 e, Object p0) {
		final Rt rt = e.rt;
		Object t924 = Rt.U;
		Object q_116 = p0;
		return (Rt.truthy((t924 = q_116)) ? rt.at(q_116, 2) : t924);
	}
	static Object anonymous117_19(S106 e, Object p0) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object t925 = Rt.U;
		Object id_120 = p0;
		return (Rt.truthy((t925 = id_120)) ? Rt.box((rt.at(rt.get(rt.callM(u11.k_12, "S"), "evy"), id_120) != Rt.U)) : t925);
	}
	static Object note121_20(S11 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object w_124 = p0;
		Object e_125 = p1;
		Object t_126 = p2;
		Rt.drop(rt.m_push(rt.get(w_124, "why"), Rt.arr(rt.call(e.year_25), t_126, (Rt.truthy(e_125) ? rt.get(e_125, "id") : Rt.box(0)))));
		if ((rt.nlen(rt.get(w_124, "why")) > 8.0)) {
			Rt.drop(rt.m_splice(rt.get(w_124, "why"), Rt.box(1), Rt.box(1)));
		}
		return Rt.U;
	}
	static Object fill127_23(S11 e, Object p0, double p1, double p2, double p3) {
		final Rt rt = e.rt;
		Object t926 = Rt.U; Object t927 = Rt.U;
		Object E_130 = p0;
		double x0_131 = p1;
		double y0_132 = p2;
		double n_133 = p3;
		Object out_134 = rt.make("Uint8Array", Rt.box((n_133 * n_133)));
		Object q_135 = Rt.arr(Rt.box(0));
		Rt.drop(rt.nput(out_134, 0, (double) (1)));
		while (Rt.truthy(rt.len(q_135))) {
			{
				Object c_137 = rt.m_pop(q_135);
				double x_138 = (Rt.n(c_137) % n_133);
				int y_139 = (Rt.i32((Rt.n(c_137) / n_133)) | 0);
				for (It i140 = rt.iter(Rt.arr(Rt.arr(Rt.box(1), Rt.box(0)), Rt.arr(Rt.box((-1)), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box(1)), Rt.arr(Rt.box(0), Rt.box((-1))))); i140.next(); ) {
					Object a_141 = Rt.U;
					Object b_142 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last((t926 = rt.row(i140.v)), (a_141 = rt.at(t926, 0))), (b_142 = rt.at(t926, 1))), t926));
					{
						Object X_144 = Rt.add(Rt.box(x_138), a_141);
						Object Y_145 = Rt.add(Rt.box(y_139), b_142);
						Object j_146 = Rt.add(X_144, Rt.box((Rt.n(Y_145) * n_133)));
						if (((((((Rt.n(X_144) >= 0.0) && (Rt.n(Y_145) >= 0.0)) && (Rt.n(X_144) < n_133)) && (Rt.n(Y_145) < n_133)) && !(Rt.truthy(rt.at(out_134, j_146)))) && !(Rt.truthy(rt.at(E_130, j_146))))) {
							{
								Rt.drop(rt.nput(out_134, j_146, (double) (1)));
								Rt.drop(rt.m_push(q_135, j_146));
							}
						}
					}
				}
			}
		}
		{
			int j_149 = 0;
			for (; ((double) (j_149) < (n_133 * n_133)); Rt.drop((j_149++))) {
				Rt.drop(rt.nput(E_130, j_149, (double) ((Rt.truthy(rt.at(out_134, j_149)) ? 0 : 1))));
			}
		}
		return Rt.U;
	}
	static Object inside150_26(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object w_153 = p0;
		Object xs_154 = rt.m_map(rt.get(w_153, "p"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous162_27((S11) f, a))));
		Object ys_155 = rt.m_map(rt.get(w_153, "p"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous166_27((S11) f, a))));
		double x0_156 = (Num.min(rt.numbers(rt.more(Rt.arr(), xs_154))) - 1.0);
		double y0_157 = (Num.min(rt.numbers(rt.more(Rt.arr(), ys_155))) - 1.0);
		double n_158 = (Math.max((Num.max(rt.numbers(rt.more(Rt.arr(), xs_154))) - x0_156), (Num.max(rt.numbers(rt.more(Rt.arr(), ys_155))) - y0_157)) + (double) (2));
		Object E_159 = rt.make("Uint8Array", Rt.box((n_158 * n_158)));
		Object R_160 = rt.make("Set", rt.get(w_153, "p"));
		Object o_161 = rt.make("Set");
		for (It i170 = rt.iter(rt.get(w_153, "p")); i170.next(); ) {
			Object i_171 = i170.v;
			Rt.drop(rt.nput(E_159, (((Rt.n(i_171) % Rt.n(e.W_13)) - x0_156) + (((double) ((Rt.i32((Rt.n(i_171) / Rt.n(e.W_13))) | 0)) - y0_157) * n_158)), (double) (1)));
		}
		Rt.drop(fill127_23(e, E_159, x0_156, y0_157, n_158));
		{
			int j_173 = 0;
			for (; ((double) (j_173) < (n_158 * n_158)); Rt.drop((j_173++))) {
				if (Rt.truthy(rt.at(E_159, j_173))) {
					{
						double i_175 = ((((double) (j_173) % n_158) + x0_156) + (((double) ((Rt.i32(((double) (j_173) / n_158)) | 0)) + y0_157) * Rt.n(e.W_13)));
						if (!(Rt.truthy(rt.m_has(R_160, Rt.box(i_175))))) {
							Rt.drop(rt.m_add(o_161, Rt.box(i_175)));
						}
					}
				}
			}
		}
		return o_161;
	}
	static double anonymous162_27(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object i_165 = p0;
		return (Rt.n(i_165) % Rt.n(e.W_13));
	}
	static int anonymous166_27(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object i_169 = p0;
		return (Rt.i32((Rt.n(i_169) / Rt.n(e.W_13))) | 0);
	}
	static Object plan176181_30(S178 e) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		e.S_182 = rt.callM(u11.k_12, "S");
		Object ter_183 = rt.callM(u11.k_12, "ter");
		Object B_184 = rt.m_filter(rt.call(u11.built_35, e.t_179), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous204_30((S178) f, a)));
		Object far_185 = new Fn(e, "far", 1, (f, n, a, b, c, r) -> Rt.box(far208_30((S178) f, a)));
		if ((rt.nlen(B_184) < 6.0)) {
			return (Object) null;
		}
		Object ds_186 = rt.m_sort(rt.m_map(B_184, far_185), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous212_31((S178) f, a, b))));
		double lim_187 = Math.min(10.0, Rt.n(Rt.add(rt.at(ds_186, Math.floor(((rt.nlen(ds_186) - 1.0) * 0.85))), Rt.box(1))));
		double M_188 = (lim_187 + (double) (9));
		e.n_189 = ((M_188 * 2.0) + (double) (1));
		e.x0_190 = (Rt.n(rt.get(e.t_179, "x")) - M_188);
		e.y0_191 = (Rt.n(rt.get(e.t_179, "y")) - M_188);
		e.E_192 = rt.make("Uint8Array", Rt.box((e.n_189 * e.n_189)));
		Rt.drop(rt.nput(e.E_192, (M_188 + (M_188 * e.n_189)), (double) (1)));
		for (It i221 = rt.iter(B_184); i221.next(); ) {
			Object i_222 = i221.v;
			if ((far208_30(e, i_222) <= lim_187)) {
				Rt.drop(rt.nput(e.E_192, C217_31(e, i_222), (double) (1)));
			}
		}
		if (Rt.truthy(e.old_180)) {
			for (It i223 = rt.iter(e.old_180); i223.next(); ) {
				Object i_224 = i223.v;
				{
					double c_226 = ((Rt.n(i_224) % Rt.n(u11.W_13)) - e.x0_190);
					double r_227 = ((double) ((Rt.i32((Rt.n(i_224) / Rt.n(u11.W_13))) | 0)) - e.y0_191);
					if (((((c_226 < 2.0) || (r_227 < 2.0)) || (c_226 > (e.n_189 - 3.0))) || (r_227 > (e.n_189 - 3.0)))) {
						return (Object) null;
					}
					Rt.drop(rt.nput(e.E_192, (c_226 + (r_227 * e.n_189)), (double) (1)));
				}
			}
		}
		Object Z_195 = grow228_33(e, grow228_33(e, e.E_192, 1), 1);
		Z_195 = grow228_33(e, grow228_33(e, Z_195, 0), 0);
		{
			int j_243 = 0;
			for (; ((double) (j_243) < (e.n_189 * e.n_189)); Rt.drop((j_243++))) {
				if (Rt.truthy(rt.at(Z_195, j_243))) {
					Rt.drop(rt.nput(e.E_192, j_243, (double) (1)));
				}
			}
		}
		Object part_196 = rt.make("Uint8Array", Rt.box((e.n_189 * e.n_189)));
		Object q_197 = Rt.arr(Rt.box((M_188 + (M_188 * e.n_189))));
		Rt.drop(rt.nput(part_196, rt.at(q_197, 0), (double) (1)));
		while (Rt.truthy(rt.len(q_197))) {
			{
				Object c_245 = rt.m_pop(q_197);
				for (It i246 = rt.iter(Rt.arr(Rt.add(c_245, Rt.box(1)), Rt.box((Rt.n(c_245) - 1.0)), Rt.add(c_245, Rt.box(e.n_189)), Rt.box((Rt.n(c_245) - e.n_189)))); i246.next(); ) {
					Object j_247 = i246.v;
					if ((Rt.truthy(rt.at(e.E_192, j_247)) && !(Rt.truthy(rt.at(part_196, j_247))))) {
						{
							Rt.drop(rt.nput(part_196, j_247, (double) (1)));
							Rt.drop(rt.m_push(q_197, j_247));
						}
					}
				}
			}
		}
		Rt.drop(rt.m_set(e.E_192, part_196));
		e.ring_198 = (Object) null;
		return Rt.GO;
	}
	static Object plan176199_38(S178 e) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		{
			int go_250 = 0;
			for (; ((double) (go_250) < 60.0); Rt.drop((go_250++))) {
				{
					Rt.drop(fill127_23(u11, e.E_192, e.x0_190, e.y0_191, e.n_189));
					e.ring_198 = Rt.arr();
					Object R_252 = rt.make("Uint8Array", Rt.box((e.n_189 * e.n_189)));
					int bad_253 = 0;
					{
						int y_255 = 1;
						for (; ((double) (y_255) < (e.n_189 - 1.0)); Rt.drop((y_255++))) {
							{
								int x_257 = 1;
								for (; ((double) (x_257) < (e.n_189 - 1.0)); Rt.drop((x_257++))) {
									{
										double j_259 = ((double) (x_257) + ((double) (y_255) * e.n_189));
										if (Rt.truthy(rt.at(e.E_192, j_259))) {
											{
												if ((((((double) (x_257) < 3.0) || ((double) (y_255) < 3.0)) || ((double) (x_257) > (e.n_189 - 4.0))) || ((double) (y_255) > (e.n_189 - 4.0)))) {
													return (Object) null;
												}
												continue;
											}
										}
										int e_260 = 0;
										{
											int b_263 = (-1);
											for (; (((double) (b_263) <= 1.0) && !(((e_260) != 0))); Rt.drop((b_263++))) {
												{
													int a_265 = (-1);
													for (; ((double) (a_265) <= 1.0); Rt.drop((a_265++))) {
														if (Rt.truthy(rt.at(e.E_192, ((j_259 + (double) (a_265)) + ((double) (b_263) * e.n_189))))) {
															{
																e_260 = 1;
																break;
															}
														}
													}
												}
											}
										}
										if (((e_260) != 0)) {
											{
												Rt.drop(rt.nput(R_252, j_259, (double) (1)));
												Rt.drop(rt.m_push(e.ring_198, Rt.box(j_259)));
											}
										}
									}
								}
							}
						}
					}
					for (It i268 = rt.iter(e.ring_198); i268.next(); ) {
						Object j_269 = i268.v;
						{
							double X_271 = ((Rt.n(j_269) % e.n_189) + e.x0_190);
							double Y_272 = ((double) ((Rt.i32((Rt.n(j_269) / e.n_189)) | 0)) + e.y0_191);
							if (((((X_271 < 1.0) || (Y_272 < 1.0)) || (X_271 >= (Rt.n(u11.W_13) - 1.0))) || (Y_272 >= (Rt.n(u11.H_14) - 1.0)))) {
								return (Object) null;
							}
							Object b_273 = rt.at(rt.get(e.S_182, "bl"), (X_271 + (Y_272 * Rt.n(u11.W_13))));
							if ((((Rt.truthy(b_273) && !Rt.is(rt.get(b_273, "k"), "farm")) && !Rt.is(rt.get(b_273, "k"), "dock")) || !Rt.same(Rt.add(Rt.add(Rt.add(rt.at(R_252, Rt.add(j_269, Rt.box(1))), rt.at(R_252, (Rt.n(j_269) - 1.0))), rt.at(R_252, Rt.add(j_269, Rt.box(e.n_189)))), rt.at(R_252, (Rt.n(j_269) - e.n_189))), 2))) {
								{
									Rt.drop(rt.nput(e.E_192, j_269, (double) (1)));
									bad_253 = 1;
								}
							}
						}
					}
					if (!(((bad_253) != 0))) {
						break;
					}
					e.ring_198 = (Object) null;
				}
			}
		}
		if (((!(Rt.truthy(e.ring_198)) || (rt.nlen(e.ring_198) < 16.0)) || (rt.nlen(e.ring_198) > 96.0))) {
			return (Object) null;
		}
		e.R_200 = rt.make("Uint8Array", Rt.box((e.n_189 * e.n_189)));
		Object p_201 = Rt.arr(rt.at(e.ring_198, 0));
		for (It i275 = rt.iter(e.ring_198); i275.next(); ) {
			Object j_276 = i275.v;
			Rt.drop(rt.nput(e.R_200, j_276, (double) (1)));
		}
		Rt.drop(rt.nput(e.R_200, rt.at(e.ring_198, 0), (double) (0)));
		{
			Object c_278 = rt.at(e.ring_198, 0);
			for (; Rt.yes; ) {
				{
					Object j_280 = rt.m_find(Rt.arr(Rt.add(c_278, Rt.box(1)), Rt.add(c_278, Rt.box(e.n_189)), Rt.box((Rt.n(c_278) - 1.0)), Rt.box((Rt.n(c_278) - e.n_189))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous281_45((S178) f, a)));
					if ((j_280 == Rt.U)) {
						break;
					}
					Rt.drop(rt.nput(e.R_200, j_280, (double) (0)));
					Rt.drop(rt.m_push(p_201, j_280));
					c_278 = j_280;
				}
			}
		}
		if (!Rt.same(rt.len(p_201), rt.len(e.ring_198))) {
			return (Object) null;
		}
		Object P_202 = rt.m_map(p_201, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous285_46((S178) f, a))));
		double A_203 = 0.0;
		{
			int c_290 = 0;
			for (; ((double) (c_290) < rt.nlen(P_202)); Rt.drop((c_290++))) {
				{
					Object a_292 = rt.at(P_202, c_290);
					Object b_293 = rt.at(P_202, (((double) (c_290) + (double) (1)) % rt.nlen(P_202)));
					Rt.drop((A_203 = (A_203 + (((Rt.n(a_292) % Rt.n(u11.W_13)) * (double) ((Rt.i32((Rt.n(b_293) / Rt.n(u11.W_13))) | 0))) - ((Rt.n(b_293) % Rt.n(u11.W_13)) * (double) ((Rt.i32((Rt.n(a_292) / Rt.n(u11.W_13))) | 0)))))));
				}
			}
		}
		if ((A_203 < 0.0)) {
			Rt.drop(rt.m_reverse(P_202));
		}
		return Rt.ob(H928, P_202, marks294_50(u11, e.t_179, P_202));
	}
	static Object plan176_29(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S178 s178 = new S178(e);
		s178.t_179 = p0;
		s178.old_180 = p1;
		Object q181 = plan176181_30(s178);
		if (q181 != Rt.GO) return q181;
		Object q199 = plan176199_38(s178);
		if (q199 != Rt.GO) return q199;
		return Rt.U;
	}
	static Object anonymous204_30(S178 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object t929 = Rt.U; Object t930 = Rt.U;
		Object i_207 = p0;
		return (Rt.truthy((t930 = (Rt.truthy((t929 = rt.at(rt.get(e.S_182, "bl"), i_207))) ? Rt.box(!(Rt.truthy(rt.at(u3.NOTIN_8, rt.get(rt.at(rt.get(e.S_182, "bl"), i_207), "k"))))) : t929))) ? Rt.box(!(Rt.truthy(rt.get(rt.at(rt.get(e.S_182, "bl"), i_207), "ruin")))) : t930);
	}
	static double far208_30(S178 e, Object p0) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object i_211 = p0;
		return Math.max(Math.abs(((Rt.n(i_211) % Rt.n(u11.W_13)) - Rt.n(rt.get(e.t_179, "x")))), Math.abs(((double) ((Rt.i32((Rt.n(i_211) / Rt.n(u11.W_13))) | 0)) - Rt.n(rt.get(e.t_179, "y")))));
	}
	static double anonymous212_31(S178 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_215 = p0;
		Object b_216 = p1;
		return (Rt.n(a_215) - Rt.n(b_216));
	}
	static double C217_31(S178 e, Object p0) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object i_220 = p0;
		return (((Rt.n(i_220) % Rt.n(u11.W_13)) - e.x0_190) + (((double) ((Rt.i32((Rt.n(i_220) / Rt.n(u11.W_13))) | 0)) - e.y0_191) * e.n_189));
	}
	static Object grow228_33(S178 e, Object p0, int p1) {
		final Rt rt = e.rt;
		Object A_231 = p0;
		int v_232 = p1;
		Object o_233 = rt.m_slice(A_231);
		{
			int y_235 = 1;
			for (; ((double) (y_235) < (e.n_189 - 1.0)); Rt.drop((y_235++))) {
				{
					int x_237 = 1;
					for (; ((double) (x_237) < (e.n_189 - 1.0)); Rt.drop((x_237++))) {
						if (Rt.same(rt.at(A_231, ((double) (x_237) + ((double) (y_235) * e.n_189))), v_232)) {
							{
								int b_239 = (-1);
								for (; ((double) (b_239) <= 1.0); Rt.drop((b_239++))) {
									{
										int a_241 = (-1);
										for (; ((double) (a_241) <= 1.0); Rt.drop((a_241++))) {
											Rt.drop(rt.nput(o_233, (((double) (x_237) + (double) (a_241)) + (((double) (y_235) + (double) (b_239)) * e.n_189)), (double) (v_232)));
										}
									}
								}
							}
						}
					}
				}
			}
		}
		return o_233;
	}
	static Object anonymous281_45(S178 e, Object p0) {
		final Rt rt = e.rt;
		Object j_284 = p0;
		return rt.at(e.R_200, j_284);
	}
	static double anonymous285_46(S178 e, Object p0) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object j_288 = p0;
		return (((Rt.n(j_288) % e.n_189) + e.x0_190) + (((double) ((Rt.i32((Rt.n(j_288) / e.n_189)) | 0)) + e.y0_191) * Rt.n(u11.W_13)));
	}
	static Object marks294_50(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S296 s296 = new S296(e);
		Object t_297 = p0;
		s296.P_298 = p1;
		s296.S_299 = rt.callM(e.k_12, "S");
		s296.ter_300 = rt.callM(e.k_12, "ter");
		s296.n_301 = rt.len(s296.P_298);
		s296.f_304 = rt.m_map(s296.P_298, new Fn(s296, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous323_51((S296) f, a, b))));
		double fx_308 = 0.0;
		double fy_309 = 0.0;
		int m_310 = 0;
		for (It i343 = rt.iter(rt.call(e.built_35, t_297)); i343.next(); ) {
			Object i_344 = i343.v;
			if ((Rt.truthy(rt.at(rt.get(s296.S_299, "bl"), i_344)) && Rt.is(rt.get(rt.at(rt.get(s296.S_299, "bl"), i_344), "k"), "farm"))) {
				{
					Rt.drop((fx_308 = (fx_308 + (Rt.n(i_344) % Rt.n(e.W_13)))));
					Rt.drop((fy_309 = (fy_309 + (double) ((Rt.i32((Rt.n(i_344) / Rt.n(e.W_13))) | 0)))));
					Rt.drop((m_310++));
				}
			}
		}
		s296.G_311 = Rt.arr();
		s296.on_312 = rt.make("Set", s296.P_298);
		Rt.drop(rt.m_forEach(s296.P_298, new Fn(s296, "anonymous", 2, (f, n, a, b, c, r) -> anonymous346_53((S296) f, a, b))));
		int want_313 = ((Rt.n(s296.n_301) > 34.0) ? 3 : 2);
		double aim_314 = (((m_310) != 0) ? StrictMath.atan2(((fy_309 / (double) (m_310)) - Rt.n(rt.get(t_297, "y"))), ((fx_308 / (double) (m_310)) - Rt.n(rt.get(t_297, "x")))) : 0.0);
		{
			int g_360 = 0;
			for (; (((double) (g_360) < 3.0) && (rt.nlen(s296.G_311) < (double) (want_313))); Rt.drop((g_360++))) {
				{
					int b_362 = (-1);
					double s0_363 = (double) ((-9));
					{
						S364 s364 = new S364(s296);
						s364.c_365 = 0;
						boolean g364 = false;
						for (; Rt.yes; ) {
							if (g364) {
								S364 k364 = new S364(s364.up);
								k364.c_365 = s364.c_365;
								s364 = k364;
								Rt.drop((s364.c_365++));
							}
							g364 = true;
							if (!(((double) (s364.c_365) < Rt.n(s296.n_301)))) break;
							{
								if ((!(ok339_52(s296, s364.c_365)) || rt.m_some(s296.G_311, new Fn(s364, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous370_55((S364) f, a)))))) {
									continue;
								}
								double x_367 = ((rt.nat(s296.P_298, s364.c_365) % Rt.n(e.W_13)) - Rt.n(rt.get(t_297, "x")));
								double y_368 = ((double) ((Rt.i32((rt.nat(s296.P_298, s364.c_365) / Rt.n(e.W_13))) | 0)) - Rt.n(rt.get(t_297, "y")));
								double s_369 = (Rt.truthy(rt.len(s296.G_311)) ? (Num.min(rt.numbers(rt.more(Rt.arr(), rt.m_map(s296.G_311, new Fn(s364, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous374_55((S364) f, a))))))) / Rt.n(s296.n_301)) : StrictMath.cos((StrictMath.atan2(y_368, x_367) - aim_314)));
								if ((s_369 > s0_363)) {
									{
										s0_363 = s_369;
										b_362 = s364.c_365;
									}
								}
							}
						}
					}
					if (((double) (b_362) < 0.0)) {
						break;
					}
					Rt.drop(rt.nput(s296.f_304, b_362, (double) (3)));
					Rt.drop(rt.m_push(s296.G_311, Rt.box(b_362)));
				}
			}
		}
		return s296.f_304;
	}
	static boolean wet315_51(S296 e, Object p0) {
		final Rt rt = e.rt;
		Object i_318 = p0;
		return (rt.nat(rt.get(e.ter_300, "type"), i_318) < 2.0);
	}
	static boolean riv319_51(S296 e, Object p0) {
		final Rt rt = e.rt;
		Object i_322 = p0;
		return Rt.same(rt.at(rt.get(e.ter_300, "type"), i_322), 7);
	}
	static int anonymous323_51(S296 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object i_326 = p0;
		Object c_327 = p1;
		return (wet315_51(e, i_326) ? 1 : (riv319_51(e, i_326) ? ((riv319_51(e, rt.at(e.P_298, (Rt.n(Rt.add(c_327, Rt.box(1))) % Rt.n(e.n_301)))) || riv319_51(e, rt.at(e.P_298, ((Rt.n(Rt.add(c_327, e.n_301)) - 1.0) % Rt.n(e.n_301))))) ? 1 : 2) : 0));
	}
	static boolean straight328_52(S296 e, int p0) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		int c_331 = p0;
		Object a_332 = rt.at(e.P_298, ((Rt.n(Rt.add(Rt.box(c_331), e.n_301)) - 1.0) % Rt.n(e.n_301)));
		Object b_333 = rt.at(e.P_298, (((double) (c_331) + (double) (1)) % Rt.n(e.n_301)));
		return ((Math.abs((Rt.n(a_332) - Rt.n(b_333))) == 2) || (Math.abs((Rt.n(a_332) - Rt.n(b_333))) == (2.0 * Rt.n(u11.W_13))));
	}
	static double gap334_52(S296 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_337 = p0;
		Object b_338 = p1;
		return Math.min((Rt.n(Rt.add(Rt.box((Rt.n(a_337) - Rt.n(b_338))), e.n_301)) % Rt.n(e.n_301)), (Rt.n(Rt.add(Rt.box((Rt.n(b_338) - Rt.n(a_337))), e.n_301)) % Rt.n(e.n_301)));
	}
	static boolean ok339_52(S296 e, int p0) {
		final Rt rt = e.rt;
		int c_342 = p0;
		return ((((!(Rt.truthy(rt.at(e.f_304, c_342))) && straight328_52(e, c_342)) && !(Rt.truthy(rt.at(e.f_304, (((double) (c_342) + (double) (1)) % Rt.n(e.n_301)))))) && !(Rt.truthy(rt.at(e.f_304, ((Rt.n(Rt.add(Rt.box(c_342), e.n_301)) - 1.0) % Rt.n(e.n_301)))))) && !(Rt.truthy(rt.at(rt.get(e.S_299, "rd"), rt.at(e.P_298, c_342)))));
	}
	static Object anonymous346_53(S296 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		S348 s348 = new S348(e);
		s348.i_349 = p0;
		s348.c_350 = p1;
		if ((((Rt.truthy(rt.at(rt.get(e.S_299, "rd"), s348.i_349)) && !Rt.same(rt.at(e.f_304, s348.c_350), 1)) && rt.m_some(Rt.arr(Rt.box(1), Rt.box((-1)), u11.W_13, Rt.box((-Rt.n(u11.W_13)))), new Fn(s348, "anonymous", 1, (f, n, a, b, c, r) -> anonymous351_53((S348) f, a)))) && !(rt.m_some(e.G_311, new Fn(s348, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous355_53((S348) f, a))))))) {
			Rt.drop(rt.m_push(e.G_311, s348.c_350));
		}
		return Rt.U;
	}
	static Object anonymous351_53(S348 e, Object p0) {
		final Rt rt = e.rt;
		final S296 u296 = e.up;
		Object t931 = Rt.U;
		Object q_354 = p0;
		return (Rt.truthy((t931 = rt.at(rt.get(u296.S_299, "rd"), Rt.add(e.i_349, q_354)))) ? Rt.box(!(Rt.truthy(rt.m_has(u296.on_312, Rt.add(e.i_349, q_354))))) : t931);
	}
	static boolean anonymous355_53(S348 e, Object p0) {
		final Rt rt = e.rt;
		final S296 u296 = e.up;
		Object g_358 = p0;
		return (gap334_52(u296, g_358, e.c_350) < 3.0);
	}
	static boolean anonymous370_55(S364 e, Object p0) {
		final Rt rt = e.rt;
		final S296 u296 = e.up;
		Object g_373 = p0;
		return (gap334_52(u296, g_373, Rt.box(e.c_365)) < 5.0);
	}
	static double anonymous374_55(S364 e, Object p0) {
		final Rt rt = e.rt;
		final S296 u296 = e.up;
		Object g_377 = p0;
		return gap334_52(u296, g_377, Rt.box(e.c_365));
	}
	static Object outer379_57(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object w_382 = p0;
		Object t_383 = p1;
		Object S_384 = rt.callM(e.k_12, "S");
		Object I_385 = inside150_26(e, w_382);
		int n_386 = 0;
		int all_387 = 0;
		for (It i388 = rt.iter(rt.call(e.built_35, t_383)); i388.next(); ) {
			Object i_389 = i388.v;
			if ((Rt.truthy(rt.at(rt.get(S_384, "bl"), i_389)) && Rt.is(rt.get(rt.at(rt.get(S_384, "bl"), i_389), "k"), "house"))) {
				{
					Rt.drop((all_387++));
					if (!(Rt.truthy(rt.m_has(I_385, i_389)))) {
						Rt.drop((n_386++));
					}
				}
			}
		}
		return Rt.arr(Rt.box(n_386), Rt.box(all_387));
	}
	static int stuff391_58(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object t_394 = p0;
		Object ter_395 = rt.callM(e.k_12, "ter");
		int dry_396 = 0;
		int all_397 = 0;
		{
			int b_399 = (-5);
			for (; ((double) (b_399) <= 5.0); Rt.drop((b_399++))) {
				{
					int a_401 = (-5);
					for (; ((double) (a_401) <= 5.0); Rt.drop((a_401++))) {
						{
							Object x_403 = Rt.add(rt.get(t_394, "x"), Rt.box(a_401));
							Object y_404 = Rt.add(rt.get(t_394, "y"), Rt.box(b_399));
							if (((((Rt.n(x_403) < 0.0) || (Rt.n(y_404) < 0.0)) || Rt.ge(x_403, e.W_13)) || Rt.ge(y_404, e.H_14))) {
								continue;
							}
							Object T_405 = rt.at(rt.get(ter_395, "type"), Rt.add(x_403, Rt.box((Rt.n(y_404) * Rt.n(e.W_13)))));
							if ((Rt.n(T_405) > 1.0)) {
								{
									Rt.drop((all_397++));
									if ((Rt.same(T_405, 2) || Rt.same(T_405, 4))) {
										Rt.drop((dry_396++));
									}
								}
							}
						}
					}
				}
			}
		}
		if (((Rt.n(rt.get(t_394, "tool")) < 1.0) || ((Rt.n(rt.get(t_394, "stone")) < 16.0) && (Rt.n(rt.get(t_394, "st")) < 3.0)))) {
			return 1;
		}
		if (((double) (dry_396) > ((double) (all_397) * 0.5))) {
			return 4;
		}
		return (((Rt.n(rt.get(t_394, "tool")) >= 3.0) && (Rt.n(rt.get(t_394, "pop")) > 24.0)) ? 3 : (((Rt.n(rt.get(t_394, "tool")) < 2.0) && Rt.truthy(rt.call(e.has_19, Rt.box(0.4)))) ? 1 : 2));
	}
	static Object scare407_64(S11 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t932 = Rt.U; Object t933 = Rt.U; Object t934 = Rt.U; Object t936 = Rt.U; Object t937 = Rt.U; Object t938 = Rt.U; Object t939 = Rt.U; Object t940 = Rt.U; Object t941 = Rt.U;
		S409 s409 = new S409(e);
		s409.t_410 = p0;
		Object S_411 = rt.callM(e.k_12, "S");
		Object Y_412 = rt.call(e.year_25);
		Object l_413 = rt.call(e.lead_30, s409.t_410);
		Object d_414 = (Rt.truthy((t932 = rt.get(S_411, "society"))) ? t932 : Rt.ob());
		Object f_415 = rt.call(e.because_24, s409.t_410, Rt.box(3), "fight");
		if ((Rt.truthy(rt.len(f_415)) && Rt.truthy(rt.call(e.has_19, Rt.box(0.5))))) {
			{
				Object e_419 = rt.callM(u3.Sim_4, "event", rt.at(f_415, 0));
				Object c_420 = (Rt.truthy((t933 = e_419)) ? rt.m_find(rt.get(e_419, "C"), new Fn(s409, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous421_66((S409) f, a)))) : t933);
				return Rt.arr(Rt.box(30), rt.call(e.say_27, "wfight", Rt.arr("The fighting had been one valley away, and it is not a large valley.", "Everyone had heard the fighting, and nobody had liked it.", "After the fighting, people had begun sleeping with a shovel.")), f_415, (Rt.truthy((t934 = c_420)) ? t934 : Rt.box(0)));
			}
		}
		for (It i425 = rt.iter(rt.get(S_411, "tl")); i425.next(); ) {
			Object u_426 = i425.v;
			if ((!Rt.same(rt.get(u_426, "clan"), rt.get(s409.t_410, "clan")) && (Rt.n(rt.call(e.dist_29, u_426, s409.t_410)) < 19.0))) {
				{
					Object r_428 = rt.call(e.rel_34, rt.get(s409.t_410, "clan"), rt.get(u_426, "clan"));
					if ((((Rt.truthy(r_428) && Rt.truthy(rt.get(r_428, "ban"))) && (Rt.n(rt.get(r_428, "v")) < (double) ((-30)))) && Rt.truthy(rt.call(e.has_19, Rt.box(0.034))))) {
						return Rt.arr(Rt.box(17), rt.call(e.say_27, "wban", Rt.arr(Rt.cat("People from ", rt.get(u_426, "n"), " had been seen on the hill, counting."), Rt.cat("Nobody was speaking to ", rt.get(u_426, "n"), ", and ", rt.get(u_426, "n"), " was not speaking back quite loudly."), Rt.cat("Somebody took the good cart in the night, and ", rt.get(u_426, "n"), " was mentioned."))), rt.call(e.because_24, r_428, "ban", "fight"), rt.get(u_426, "clan"));
					}
				}
			}
		}
		if (((!(Rt.truthy(rt.get(s409.t_410, "pet"))) && rt.m_some(rt.get(S_411, "poi"), new Fn(s409, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous429_68((S409) f, a))))) && Rt.truthy(rt.call(e.has_19, Rt.box(0.014))))) {
			{
				Object e_434 = rt.callN(e.log_22, Rt.many(Rt.box(1), "wild", Rt.cat("Wolves got into the barns at ", rt.get(s409.t_410, "n"), ". ", rt.call(e.say_27, "wolfb", Rt.arr("They left the turnips.", "One of them was still there at breakfast.", "The hens have asked for changes."))), rt.call(e.at_23, s409.t_410, Rt.ob(H935, "wolfbarn"))));
				return Rt.arr(Rt.box(15), "Wolves had got into the barns.", Rt.arr(rt.get(e_434, "id")), Rt.box(0));
			}
		}
		Object ru_416 = rt.m_find((Rt.truthy((t936 = rt.get(d_414, "rumours"))) ? t936 : Rt.arr()), new Fn(s409, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous435_69((S409) f, a))));
		Object wy_417 = ((Rt.truthy(rt.get(s409.t_410, "worry")) && Rt.ge(rt.get(rt.get(s409.t_410, "worry"), "end"), Y_412)) ? rt.get(s409.t_410, "worry") : (Object) null);
		if (((Rt.truthy(ru_416) || Rt.truthy(wy_417)) && Rt.truthy(rt.call(e.has_19, Rt.box(0.03))))) {
			return Rt.arr(Rt.box(12), ((Rt.truthy(wy_417) || !(Rt.truthy(ru_416))) ? "There was talk, and none of it was good." : Rt.cat("The story from ", rt.get((Rt.truthy((t937 = rt.at(rt.get(S_411, "towns"), rt.get(ru_416, "o")))) ? t937 : s409.t_410), "n"), " had got worse on the way.")), rt.m_filter(Rt.arr((Rt.truthy((t939 = (Rt.truthy((t938 = wy_417)) ? rt.get(wy_417, "e") : t938))) ? t939 : (Rt.truthy((t940 = ru_416)) ? (Rt.truthy((t941 = rt.get(ru_416, "le"))) ? t941 : rt.get(ru_416, "e")) : t940))), rt.glob("Boolean")), Rt.box(0));
		}
		if ((((Rt.truthy(l_413) && (Rt.n(rt.get(rt.get(l_413, "tr"), "bold")) > 0.74)) && (Rt.n(rt.get(s409.t_410, "ap")) > 58.0)) && Rt.truthy(rt.call(e.has_19, Rt.box(0.008))))) {
			return Rt.arr(Rt.box(9), Rt.cat(rt.call(e.title_38, s409.t_410), rt.get(l_413, "n"), " wanted a wall, and had already drawn it."), rt.call(e.because_24, s409.t_410, "leader"), Rt.box(0));
		}
		return (Object) null;
	}
	static boolean anonymous421_66(S409 e, Object p0) {
		final Rt rt = e.rt;
		Object c_424 = p0;
		return !Rt.same(c_424, rt.get(e.t_410, "clan"));
	}
	static boolean anonymous429_68(S409 e, Object p0) {
		final Rt rt = e.rt;
		Object o_432 = p0;
		return (Rt.is(rt.get(o_432, "k"), "wolves") && (Num.hypot((Rt.n(rt.get(o_432, "x")) - Rt.n(rt.get(e.t_410, "x"))), (Rt.n(rt.get(o_432, "y")) - Rt.n(rt.get(e.t_410, "y")))) < 13.0));
	}
	static boolean anonymous435_69(S409 e, Object p0) {
		final Rt rt = e.rt;
		Object r_438 = p0;
		return (Rt.same(rt.get(r_438, "at"), rt.get(e.t_410, "id")) && (Rt.n(rt.get(r_438, "hop")) > 0.0));
	}
	static Object ballot439_72(S11 e, Object p0, double p1) {
		final Rt rt = e.rt;
		Object t_442 = p0;
		double base_443 = p1;
		Object l_444 = rt.call(e.lead_30, t_442);
		Object A_445 = rt.m_filter(rt.call(e.residents_32, t_442), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous448_73((S11) f, a))));
		int y_446 = 0;
		Object S_447 = rt.callM(e.k_12, "S");
		for (It i452 = rt.iter(A_445); i452.next(); ) {
			Object p_453 = i452.v;
			{
				double h_455 = ((Rt.n(rt.get(p_453, "h")) >= 0.0) ? Math.max(Math.abs(((Rt.n(rt.get(p_453, "h")) % Rt.n(e.W_13)) - Rt.n(rt.get(t_442, "x")))), Math.abs(((double) ((Rt.i32((Rt.n(rt.get(p_453, "h")) / Rt.n(e.W_13))) | 0)) - Rt.n(rt.get(t_442, "y"))))) : 0.0);
				if ((((((((base_443 + ((0.5 - Rt.n(rt.get(rt.get(p_453, "tr"), "bold"))) * 34.0)) + ((Rt.truthy(l_444) && !Rt.same(l_444, p_453)) ? (Rt.n(rt.call(e.opin_33, p_453, rt.get(l_444, "id"))) * 0.12) : (double) ((Rt.same(l_444, p_453) ? 9 : 0)))) + (Math.min(5.0, h_455) * 1.6)) - (Rt.n(rt.get(rt.get(p_453, "tr"), "kind")) * 9.0)) - (double) (((Rt.n(rt.get(t_442, "hungry")) > 1.0) ? 16 : 0))) + ((Rt.n(rt.call(e.rnd_16)) - 0.5) * 34.0)) > 0.0)) {
					Rt.drop((y_446++));
				}
			}
		}
		return Rt.arr(Rt.box(y_446), Rt.box((rt.nlen(A_445) - (double) (y_446))), l_444, A_445);
	}
	static boolean anonymous448_73(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object p_451 = p0;
		return (Rt.n(rt.call(e.age_26, p_451)) >= 18.0);
	}
	static Object debate456_75(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t942 = Rt.U; Object t943 = Rt.U; boolean t944 = false; Object t945 = Rt.U; Object t946 = Rt.U; Object t948 = Rt.U; double t949 = 0; Object t952 = Rt.U; double t953 = 0; Object t954 = Rt.U;
		S458 s458 = new S458(e);
		Object t_459 = p0;
		Object sc_460 = p1;
		Object S_461 = rt.callM(e.k_12, "S");
		Object Y_462 = rt.call(e.year_25);
		Rt.drop(rt.put(rt.get(D68_16(e), "c"), rt.get(t_459, "id"), Y_462));
		s458.P_463 = plan176_29(e, t_459, Rt.U);
		if (!(Rt.truthy(s458.P_463))) {
			return Rt.U;
		}
		Object y_464 = Rt.U;
		Object no_465 = Rt.U;
		Object l_466 = Rt.U;
		Object A_467 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t942 = rt.row(ballot439_72(e, t_459, (rt.nat(sc_460, 0) - 13.0)))), (y_464 = rt.at(t942, 0))), (no_465 = rt.at(t942, 1))), (l_466 = rt.at(t942, 2))), (A_467 = rt.at(t942, 3))), t942));
		if ((rt.nlen(A_467) < 8.0)) {
			return Rt.U;
		}
		Object by_468 = rt.m_filter(rt.at(sc_460, 2), rt.glob("Boolean"));
		Object chief_469 = (Rt.truthy((t946 = (Rt.truthy((t945 = ((t944 = Rt.is(rt.get(t_459, "gov"), "heir")) ? l_466 : Rt.box(t944)))) ? Rt.box((Rt.n(rt.get(rt.get(l_466, "tr"), "bold")) > 0.6)) : t945))) ? Rt.box(Rt.le(y_464, no_465)) : t946);
		int m_470 = stuff391_58(e, t_459);
		Object w0_471 = Rt.cat(y_464, " for, ", no_465, " against");
		if ((Rt.le(y_464, no_465) && !(Rt.truthy(chief_469)))) {
			{
				Rt.drop(rt.callN(e.log_22, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_28, "wallno", Rt.box(40))) ? 2 : 1)), "vote", Rt.cat(rt.at(sc_460, 1), " ", rt.get(t_459, "n"), " argued about a wall ", (Rt.same(y_464, no_465) ? Rt.cat("and split ", y_464, " to ", no_465, ", so there is no wall") : Rt.cat("and voted ", no_465, " to ", y_464, " to go without")), ". ", rt.call(e.say_27, "wallno", Rt.arr("The goats would only have climbed it.", "Too much stone, was the feeling.", "They have bought a louder dog.", "The gate alone took up two evenings.", "It would have spoiled the view.", "They will keep an eye out instead, in turns, until about Thursday."))), rt.call(e.at_23, t_459, Rt.ob(H947, "wallno", (Rt.truthy(l_466) ? Rt.arr(rt.get(l_466, "id")) : Rt.arr()), (Rt.truthy(rt.at(sc_460, 3)) ? Rt.arr(rt.get(t_459, "clan"), rt.at(sc_460, 3)) : Rt.arr()), by_468, w0_471)))));
				return Rt.U;
			}
		}
		int farms_472 = 0;
		for (It i481 = rt.iter(rt.get(s458.P_463, "p")); i481.next(); ) {
			Object i_482 = i481.v;
			if ((Rt.truthy(rt.at(rt.get(S_461, "bl"), i_482)) && Rt.is(rt.get(rt.at(rt.get(S_461, "bl"), i_482), "k"), "farm"))) {
				{
					Rt.drop(rt.del(rt.get(S_461, "bl"), i_482));
					Rt.drop((farms_472++));
				}
			}
		}
		if (((farms_472) != 0)) {
			Rt.drop(Rt.last(rt.set(t948 = S_461, "v", Rt.box((t949 = Rt.n(rt.get(t948, "v"))) + 1)), t949));
		}
		boolean first_473 = !(Rt.truthy(rt.get(rt.get(S_461, "first"), "wall")));
		if (first_473) {
			Rt.drop(rt.set(rt.get(S_461, "first"), "wall", Y_462));
		}
		Object what_474 = rt.at(rt.plus(rt.plus(rt.plus(rt.plus(Rt.ob(), "1", "a palisade"), "2", "a stone wall"), "3", "a proper wall of cut stone"), "4", "a sandstone wall"), m_470);
		Object e_475 = rt.callN(e.log_22, Rt.many(Rt.box((first_473 ? 3 : 2)), "vote", Rt.cat(rt.at(sc_460, 1), " ", (Rt.truthy(chief_469) ? Rt.cat(rt.get(t_459, "n"), " voted ", no_465, " to ", y_464, " against ", what_474, ", and ", rt.call(e.title_38, t_459), rt.get(l_466, "n"), " is building it anyway.") : Rt.cat(rt.get(t_459, "n"), " voted ", y_464, " to ", no_465, " to build ", what_474, ".")), (((double) (farms_472) > 1.0) ? Rt.cat(" ", Rt.str((double) (farms_472)), " fields were in the way. They are not fields now.") : "")), rt.call(e.at_23, t_459, Rt.ob(H947, "wallvote", (Rt.truthy(l_466) ? Rt.arr(rt.get(l_466, "id")) : Rt.arr()), (Rt.truthy(rt.at(sc_460, 3)) ? Rt.arr(rt.get(t_459, "clan"), rt.at(sc_460, 3)) : Rt.arr()), by_468, w0_471))));
		if (Rt.truthy(chief_469)) {
			Rt.drop(rt.set(t_459, "ap", rt.call(e.clamp_21, Rt.box((Rt.n(rt.get(t_459, "ap")) - 9.0)), Rt.box(0), Rt.box(100))));
		}
		Object n_476 = rt.len(rt.get(s458.P_463, "p"));
		Object w_478 = Rt.ob(H951, Rt.box((Rt.last(rt.set(t952 = D68_16(e), "id", Rt.box((t953 = Rt.n(rt.get(t952, "id"))) + 1)), t953) + 1)), rt.get(t_459, "id"), Y_462, Rt.box(0), "build", Rt.box(m_470), Rt.add(Rt.box(40), rt.at(sc_460, 0)), (Rt.truthy(l_466) ? rt.get(l_466, "id") : Rt.box(0)), (Rt.truthy((t954 = rt.at(sc_460, 3))) ? t954 : Rt.box(0)), rt.get(s458.P_463, "p"), z484_81(s458, 0), z484_81(s458, 0), z484_81(s458, m_470), rt.get(s458.P_463, "f"), Rt.arr(), Rt.box(0), Y_462);
		if (Rt.truthy(l_466)) {
			Rt.drop(rt.call(e.life_36, l_466, Rt.cat("talked ", rt.get(t_459, "n"), " into a wall")));
		}
		Rt.drop(note121_20(e, w_478, e_475, Rt.cat(rt.at(sc_460, 1), " ", (Rt.truthy(chief_469) ? Rt.cat("Voted down ", no_465, " to ", y_464, ", and built anyway.") : Rt.cat("Voted for, ", y_464, " to ", no_465, ".")))));
		Rt.drop(rt.m_push(rt.get(D68_16(e), "l"), w_478));
		Rt.drop(touch71_16(e));
		s458.gone_479 = rt.m_filter(rt.get(D68_16(e), "l"), new Fn(s458, "anonymous", 1, (f, n, a, b, c, r) -> anonymous491_83((S458) f, a)));
		if (Rt.truthy(rt.len(s458.gone_479))) {
			Rt.drop(rt.set(D68_16(e), "l", rt.m_filter(rt.get(D68_16(e), "l"), new Fn(s458, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous499_83((S458) f, a))))));
		}
		return Rt.U;
	}
	static Object z484_81(S458 e, int p0) {
		final Rt rt = e.rt;
		S486 s486 = new S486(e);
		s486.v_487 = p0;
		return rt.m_map(rt.get(e.P_463, "p"), new Fn(s486, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous488_81((S486) f))));
	}
	static int anonymous488_81(S486 e) {
		final Rt rt = e.rt;
		return e.v_487;
	}
	static Object anonymous491_83(S458 e, Object p0) {
		final Rt rt = e.rt;
		Object t955 = Rt.U;
		Object q_494 = p0;
		return (Rt.truthy((t955 = rt.get(q_494, "x"))) ? Rt.box(rt.m_some(rt.get(q_494, "p"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous495_83((S458) f, a))))) : t955);
	}
	static boolean anonymous495_83(S458 e, Object p0) {
		final Rt rt = e.rt;
		Object i_498 = p0;
		return rt.m_includes(rt.get(e.P_463, "p"), i_498);
	}
	static boolean anonymous499_83(S458 e, Object p0) {
		final Rt rt = e.rt;
		Object q_502 = p0;
		return !(rt.m_includes(e.gone_479, q_502));
	}
	static boolean needs503_87(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object w_506 = p0;
		Object c_507 = p1;
		return (!Rt.same(rt.at(rt.get(w_506, "f"), c_507), 1) && ((rt.nat(rt.get(w_506, "h"), c_507) < 9.0) || !Rt.same(rt.at(rt.get(w_506, "q"), c_507), rt.get(w_506, "m"))));
	}
	static int carry508_88(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t956 = Rt.U; double t957 = 0; double t958 = 0; Object t959 = Rt.U; Object t960 = Rt.U;
		Object w_511 = p0;
		Object t_512 = p1;
		Object n_513 = rt.len(rt.get(w_511, "p"));
		boolean wood_514 = Rt.same(rt.get(w_511, "m"), 1);
		Object g_515 = (wood_514 ? "wood" : "stone");
		int keep_516 = (wood_514 ? 7 : 4);
		double start_517 = Math.max(0.0, rt.m_indexOf(rt.get(w_511, "f"), Rt.box(3)));
		double u_518 = ((((double) (5) + (Rt.n(rt.get(t_512, "pop")) * 0.5)) + (Rt.n(rt.call(e.work_31, t_512, "build")) * 5.0)) + (Rt.n(rt.get(t_512, "tool")) * 2.0));
		int did_519 = 0;
		if ((Rt.n(rt.get(t_512, "hungry")) > 1.0)) {
			Rt.drop((u_518 = (u_518 * 0.3)));
		}
		{
			int r_521 = 0;
			for (; (((double) (r_521) < Rt.n(n_513)) && (u_518 >= 1.0)); Rt.drop((r_521++))) {
				{
					double c_523 = ((start_517 + (Rt.truthy(((double) (r_521) % 2.0)) ? (((double) (r_521) + (double) (1)) / 2.0) : (Rt.n(n_513) - ((double) (r_521) / 2.0)))) % Rt.n(n_513));
					if (!(needs503_87(e, w_511, Rt.box(c_523)))) {
						continue;
					}
					if (!Rt.same(rt.at(rt.get(w_511, "q"), c_523), rt.get(w_511, "m"))) {
						{
							Rt.drop(rt.put(rt.get(w_511, "q"), c_523, rt.get(w_511, "m")));
							Rt.drop(rt.nput(rt.get(w_511, "h"), c_523, Math.min(rt.nat(rt.get(w_511, "h"), c_523), 1.0)));
							Rt.drop(rt.nput(rt.get(w_511, "d"), c_523, (double) (0)));
						}
					}
					while ((((rt.nat(rt.get(w_511, "h"), c_523) < 9.0) && (u_518 >= 1.0)) && ((Rt.n(rt.at(t_512, g_515)) - rt.nat(u3.COST_6, rt.get(w_511, "m"))) > (double) (keep_516)))) {
						{
							Rt.drop(Rt.last(Rt.box(rt.nput(t956 = rt.get(w_511, "h"), t958 = c_523, (t957 = rt.nat(t956, t958)) + 1)), t957));
							Rt.drop((u_518--));
							Rt.drop(rt.nput((t959 = t_512), (t960 = g_515), (rt.nat(t959, t960) - Rt.n(rt.at(u3.COST_6, rt.get(w_511, "m"))))));
							Rt.drop((did_519++));
						}
					}
					if (((Rt.n(rt.at(t_512, g_515)) - rt.nat(u3.COST_6, rt.get(w_511, "m"))) <= (double) (keep_516))) {
						break;
					}
				}
			}
		}
		if (((did_519) != 0)) {
			Rt.drop(touch71_16(e));
		}
		return did_519;
	}
	static Object building526_94(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t961 = Rt.U; Object t964 = Rt.U; double t965 = 0;
		S528 s528 = new S528(e);
		s528.w_529 = p0;
		Object t_530 = p1;
		Object Y_531 = rt.call(e.year_25);
		int did_532 = carry508_88(e, s528.w_529, t_530);
		Object left_533 = rt.len(rt.m_filter(rt.get(s528.w_529, "p"), new Fn(s528, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous536_95((S528) f, a, b)))));
		boolean wood_534 = Rt.same(rt.get(s528.w_529, "m"), 1);
		Object g_535 = (wood_534 ? "wood" : "stone");
		if (!(Rt.truthy(left_533))) {
			{
				Object redo_542 = rt.get(s528.w_529, "end");
				Rt.drop(rt.set(s528.w_529, "end", Y_531));
				Rt.drop(rt.set(s528.w_529, "s", "up"));
				Rt.drop(rt.set(s528.w_529, "k", Y_531));
				Rt.drop(rt.set(s528.w_529, "sl", Rt.box(0)));
				Rt.drop(touch71_16(e));
				double took_543 = (Rt.n(Y_531) - Rt.n((Rt.truthy((t961 = rt.get(s528.w_529, "y2"))) ? t961 : rt.get(s528.w_529, "y"))));
				boolean first_544 = !(S1557_101(e, "walldone"));
				Object e_545 = rt.callN(e.log_22, Rt.many(Rt.box((first_544 ? 3 : (Rt.truthy(rt.call(e.cool_28, "walldone", Rt.box(12))) ? 2 : 1))), "build", Rt.cat(rt.get(t_530, "n"), " finished its ", rt.at(u3.MAT_5, rt.get(s528.w_529, "m")), ((took_543 > 0.0) ? Rt.cat(" after ", rt.call(e.yrs_37, Rt.box(took_543))) : ""), ". ", rt.call(e.say_27, "walldone", Rt.arr("Nobody has tried it yet.", "It keeps the goats in, which nobody had planned.", "Everyone walked round it once and went home.", "It leans a little, but outwards.", "The gate squeaks. This is considered a feature.", "Children are already walking along the top."))), rt.call(e.at_23, t_530, Rt.ob(H962, "walldone", past104_19(e, s528.w_529, Rt.arr(Rt.box((-1)), Rt.box(0))), Rt.cat(Rt.str((rt.nlen(rt.get(s528.w_529, "p")) - rt.nlen(rt.m_filter(rt.get(s528.w_529, "f"), new Fn(s528, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous546_96((S528) f, a))))))), " stretches of wall", (rt.m_includes(rt.get(s528.w_529, "f"), Rt.box(1)) ? ", and water for the rest" : ""))))));
				Rt.drop(note121_20(e, s528.w_529, e_545, (Rt.truthy(redo_542) ? Rt.cat("The new ", rt.at(u3.MAT_5, rt.get(s528.w_529, "m")), " was finished.") : Rt.cat("Finished, after ", rt.call(e.yrs_37, Rt.box(Math.max(1.0, took_543))), "."))));
				return Rt.U;
			}
		}
		if (((double) (did_532) >= 2.0)) {
			{
				if (((Rt.n(rt.get(s528.w_529, "sl")) > 2.0) && Rt.truthy(rt.get(s528.w_529, "told")))) {
					{
						Object e_552 = rt.callN(e.log_22, Rt.many(Rt.box(1), "build", Rt.cat("Work on the wall at ", rt.get(t_530, "n"), " has started again."), rt.call(e.at_23, t_530, Rt.ob(H963, "wallon", rt.call(e.because_24, t_530, "wallstall")))));
						Rt.drop(note121_20(e, s528.w_529, e_552, "Work started again."));
					}
				}
				Rt.drop(rt.set(s528.w_529, "sl", Rt.box(0)));
				Rt.drop(rt.set(s528.w_529, "told", Rt.box(0)));
				return Rt.U;
			}
		}
		Rt.drop(Rt.last(rt.set(t964 = s528.w_529, "sl", Rt.box((t965 = Rt.n(rt.get(t964, "sl"))) + 1)), t965));
		if (Rt.same(rt.get(s528.w_529, "sl"), 3)) {
			{
				Rt.drop(rt.set(s528.w_529, "told", Rt.box(1)));
				Object e_554 = rt.callN(e.log_22, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_28, "wallstall", Rt.box(20))) ? 2 : 1)), "build", Rt.cat("The wall at ", rt.get(t_530, "n"), " has stopped ", rt.call(e.say_27, "wallstall", Rt.arr("at about knee height in places", "just short of the bit that mattered", "where the cart broke", "at an awkward corner")), ". ", ((Rt.n(rt.get(t_530, "hungry")) > 1.0) ? "Everyone is in the fields, looking for lunch." : Rt.cat("There is no ", g_535, " left to put on it."))), rt.call(e.at_23, t_530, Rt.ob(H962, "wallstall", ((Rt.n(rt.get(t_530, "hungry")) > 1.0) ? rt.call(e.because_24, t_530, "hungry", "wallvote") : rt.call(e.because_24, t_530, "wallvote", "shortage")), ((Rt.n(rt.get(t_530, "hungry")) > 1.0) ? Rt.cat(rt.get(t_530, "hungry"), " months with empty stores") : Rt.cat(Rt.str(Num.round(Rt.n(rt.at(t_530, g_535)))), " ", g_535, " in the store, ", Rt.str(Math.ceil(((Rt.n(left_533) * 9.0) * rt.nat(u3.COST_6, rt.get(s528.w_529, "m"))))), " still needed"))))));
				Rt.drop(note121_20(e, s528.w_529, e_554, ((Rt.n(rt.get(t_530, "hungry")) > 1.0) ? "Work stopped. There was nothing to eat." : Rt.cat("Work stopped for lack of ", g_535, "."))));
			}
		}
		if (((Rt.n(rt.get(s528.w_529, "sl")) > 11.0) && Rt.truthy(rt.call(e.has_19, Rt.box(0.2))))) {
			{
				Rt.drop(rt.set(s528.w_529, "s", "left"));
				Object e_556 = rt.callN(e.log_22, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_28, "wallleft", Rt.box(20))) ? 2 : 1)), "build", Rt.cat(rt.get(t_530, "n"), " has given up on its wall. ", rt.call(e.say_27, "wallleft", Rt.arr("It is now officially a bench.", "What there is of it will be described as a feature.", "It is very good at stopping people who come from the one direction."))), rt.call(e.at_23, t_530, Rt.ob(H962, "wallleft", rt.call(e.because_24, t_530, "wallstall", "wallvote"), Rt.cat(rt.call(e.yrs_37, rt.get(s528.w_529, "sl")), " without a stone laid")))));
				Rt.drop(note121_20(e, s528.w_529, e_556, "Given up, unfinished."));
			}
		}
		return Rt.U;
	}
	static boolean anonymous536_95(S528 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object i_539 = p0;
		Object c_540 = p1;
		return needs503_87(u11, e.w_529, c_540);
	}
	static boolean anonymous546_96(S528 e, Object p0) {
		final Rt rt = e.rt;
		Object x_549 = p0;
		return Rt.same(x_549, 1);
	}
	static boolean S1557_101(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object n_560 = p0;
		Object S_561 = rt.callM(e.k_12, "S");
		if (Rt.truthy(rt.at(rt.get(S_561, "first"), n_560))) {
			return true;
		}
		Rt.drop(rt.put(rt.get(S_561, "first"), n_560, rt.call(e.year_25)));
		return false;
	}
	static boolean friendly562_102(S11 e, Object p0) {
		final Rt rt = e.rt;
		S564 s564 = new S564(e);
		s564.t_565 = p0;
		Object S_566 = rt.callM(e.k_12, "S");
		return !(rt.m_some(rt.get(S_566, "tl"), new Fn(s564, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous567_102((S564) f, a)))));
	}
	static boolean anonymous567_102(S564 e, Object p0) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object t968 = Rt.U;
		Object u_570 = p0;
		return ((!Rt.same(rt.get(u_570, "clan"), rt.get(e.t_565, "clan")) && (Rt.n(rt.call(u11.dist_29, u_570, e.t_565)) < 24.0)) && (Rt.n(rt.get((Rt.truthy((t968 = rt.call(u11.rel_34, rt.get(e.t_565, "clan"), rt.get(u_570, "clan")))) ? t968 : Rt.ob(H969, Rt.box(0))), "v")) < (double) ((-15))));
	}
	static Object standing571576_105(S573 e) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		final S3 u3 = e.up.up;
		Object t970 = Rt.U; Object t971 = Rt.U; Object t972 = Rt.U; Object t974 = Rt.U; double t975 = 0; int t976 = 0;
		Object S_577 = rt.callM(u11.k_12, "S");
		e.Y_578 = rt.call(u11.year_25);
		e.old_579 = (Rt.n(e.Y_578) - Rt.n((Rt.truthy((t970 = rt.get(e.w_574, "end"))) ? t970 : rt.get(e.w_574, "y"))));
		Rt.drop(rt.set(e.w_574, "fr", Rt.box(Math.max(0.0, ((Rt.n(rt.get(e.w_574, "fr")) * 0.965) - 0.3)))));
		e.mean_580 = avg95_18(u11, rt.get(e.w_574, "d"));
		if ((((Rt.n(rt.get(e.w_574, "fr")) > 24.0) && (e.mean_580 > 0.6)) && Rt.is(rt.get(e.w_574, "s"), "up"))) {
			{
				Object g_583 = (Rt.same(rt.get(e.w_574, "m"), 1) ? "wood" : "stone");
				int n_584 = 0;
				{
					int c_586 = 0;
					for (; (((double) (c_586) < rt.nlen(rt.get(e.w_574, "p"))) && (Rt.n(rt.at(e.t_575, g_583)) > 10.0)); Rt.drop((c_586++))) {
						if (Rt.truthy(rt.at(rt.get(e.w_574, "d"), c_586))) {
							{
								Rt.drop(rt.nput(rt.get(e.w_574, "d"), c_586, Math.max(0.0, (rt.nat(rt.get(e.w_574, "d"), c_586) - 3.0))));
								Rt.drop(rt.nput((t971 = e.t_575), (t972 = g_583), (rt.nat(t971, t972) - 0.4)));
								Rt.drop((n_584++));
							}
						}
					}
				}
				if (((n_584) != 0)) {
					{
						Rt.drop(touch71_16(u11));
						Rt.drop(rt.set(e.w_574, "moss", Rt.box(0)));
						Rt.drop(rt.set(e.w_574, "k", e.Y_578));
						if ((((double) (n_584) > 6.0) && Rt.truthy(rt.call(u11.cool_28, Rt.cat("wallfix", rt.get(e.t_575, "id")), Rt.box(25))))) {
							{
								Object e_590 = rt.callN(u11.log_22, Rt.many(Rt.box(1), "build", Rt.cat(rt.get(e.t_575, "n"), " has patched its wall. ", rt.call(u11.say_27, "wallfix", Rt.arr("Some of the holes had been in use.", "Two families lost a short cut.", "The new bits do not match, and have been called the new bits."))), rt.call(u11.at_23, e.t_575, Rt.ob(H963, "wallfix", rt.callN(u11.because_24, Rt.many(e.t_575, Rt.box(12), "fight", "ban", "wolfbarn", "rumour", "wallfear"))))));
								Rt.drop(note121_20(u11, e.w_574, e_590, "Patched up again."));
							}
						}
					}
				}
			}
		} else {
			if ((Rt.n(rt.get(e.w_574, "fr")) < 24.0)) {
				{
					int n_592 = 0;
					{
						int c_594 = 0;
						for (; ((double) (c_594) < rt.nlen(rt.get(e.w_574, "p"))); Rt.drop((c_594++))) {
							if (((Rt.truthy(rt.at(rt.get(e.w_574, "h"), c_594)) && (rt.nat(rt.get(e.w_574, "d"), c_594) < 8.0)) && Rt.truthy(rt.call(u11.has_19, rt.at(u3.ROT_7, rt.at(rt.get(e.w_574, "q"), c_594)))))) {
								{
									Rt.drop(Rt.last(Rt.box(rt.nput(t974 = rt.get(e.w_574, "d"), t976 = c_594, (t975 = rt.nat(t974, t976)) + 1)), t975));
									n_592 = 1;
								}
							}
						}
					}
					if (((n_592) != 0)) {
						Rt.drop(touch71_16(u11));
					}
					if (((!(Rt.truthy(rt.get(e.w_574, "moss"))) && (e.mean_580 > 2.0)) && (e.old_579 > 20.0))) {
						{
							Rt.drop(rt.set(e.w_574, "moss", Rt.box(1)));
							Object e_597 = rt.callN(u11.log_22, Rt.many(Rt.box((Rt.truthy(rt.call(u11.cool_28, "wallmoss", Rt.box(40))) ? 2 : 1)), "town", Rt.cat("Nobody looks after the wall at ", rt.get(e.t_575, "n"), " any more. ", rt.call(u11.say_27, "wallmoss", Rt.arr("There is a tree growing out of the good side.", "The moss is doing most of the work.", "The last guard was a hen.", "It has been a while since anything happened to it."))), rt.call(u11.at_23, e.t_575, Rt.ob(H962, "wallmoss", rt.more(rt.more(Rt.arr(), past104_19(u11, e.w_574, Rt.arr(Rt.box((-1))))), rt.call(u11.because_24, e.t_575, "ally", "peace")), Rt.cat(rt.call(u11.yrs_37, Rt.box((Rt.n(e.Y_578) - Rt.n(rt.get(e.w_574, "k"))))), " since the last repair")))));
							Rt.drop(note121_20(u11, e.w_574, e_597, "Neglected. Moss moved in."));
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object standing571581_110(S573 e) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object t978 = Rt.U; Object t979 = Rt.U; Object t981 = Rt.U; Object t982 = Rt.U;
		if ((((((Rt.n(rt.get(e.w_574, "m")) > 1.0) && (Rt.n(rt.get(e.w_574, "fr")) < 14.0)) && (e.old_579 > 25.0)) && (Rt.n(rt.get(e.t_575, "stone")) < 16.0)) && Rt.truthy(rt.call(u11.has_19, Rt.box(0.22))))) {
			{
				Object L_599 = rt.m_filter(rt.m_map(rt.get(e.w_574, "p"), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous600_110((S573) f, a, b))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous605_110((S573) f, a)));
				if (Rt.truthy(rt.len(L_599))) {
					{
						Object c_610 = rt.at(L_599, rt.call(u11.ri_17, rt.len(L_599)));
						Rt.drop(rt.nput(rt.get(e.w_574, "d"), c_610, Math.min(9.0, Rt.n(Rt.add(rt.at(rt.get(e.w_574, "d"), c_610), Rt.box(4))))));
						Rt.drop(rt.set((t978 = e.t_575), "stone", Rt.add(rt.get(t978, "stone"), Rt.box(2.5))));
						Rt.drop(touch71_16(u11));
						Rt.drop(rt.set(e.w_574, "rob", Rt.add((Rt.truthy((t979 = rt.get(e.w_574, "rob"))) ? t979 : Rt.box(0)), Rt.box(1))));
						if (Rt.truthy(rt.call(u11.cool_28, Rt.cat("wallrob", rt.get(e.t_575, "id")), Rt.box(45)))) {
							{
								Object ps_612 = rt.m_filter(rt.call(u11.residents_32, e.t_575), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous615_110((S573) f, a))));
								Object p_613 = (Rt.truthy(rt.len(ps_612)) ? rt.call(u11.pick_18, ps_612) : (Object) null);
								Object e_614 = rt.callN(u11.log_22, Rt.many(Rt.box((Rt.truthy(rt.call(u11.cool_28, "wallrob", Rt.box(25))) ? 2 : 1)), "build", Rt.cat((Rt.truthy(p_613) ? Rt.cat(rt.get(p_613, "n"), "'s house in ", rt.get(e.t_575, "n"), " has a very nice new corner") : Rt.cat("A house in ", rt.get(e.t_575, "n"), " has a very nice new corner")), ", and the town wall has a hole of about the same size."), rt.call(u11.at_23, e.t_575, Rt.ob(H980, "wallrob", (Rt.truthy(p_613) ? Rt.arr(rt.get(p_613, "id")) : Rt.arr()), rt.more(rt.more(Rt.arr(), past104_19(u11, e.w_574, Rt.arr(Rt.box((-1))))), rt.call(u11.because_24, e.t_575, "shortage")), Rt.cat(Rt.str(Num.round(Rt.n(rt.get(e.t_575, "stone")))), " stone in the store, and a whole wall doing nothing")))));
								Rt.drop(note121_20(u11, e.w_574, e_614, "People began taking stone for their houses."));
							}
						}
					}
				}
			}
		}
		if ((((Rt.is(rt.get(e.w_574, "s"), "left") && (Rt.n(rt.get(e.t_575, "stone")) > 40.0)) && (Rt.n(rt.get(e.w_574, "fr")) > 20.0)) && Rt.truthy(rt.call(u11.has_19, Rt.box(0.1))))) {
			{
				Rt.drop(rt.set(e.w_574, "s", "build"));
				Rt.drop(rt.set(e.w_574, "sl", Rt.box(0)));
				Rt.drop(rt.set(e.w_574, "y2", e.Y_578));
				Rt.drop(touch71_16(u11));
			}
		}
		if (!Rt.is(rt.get(e.w_574, "s"), "up")) {
			{
				if ((((Rt.is(rt.get(e.w_574, "s"), "left") && (e.old_579 > 40.0)) && (avg95_18(u11, rt.get(e.w_574, "h")) < 2.0)) && Rt.truthy(rt.call(u11.has_19, Rt.box(0.05))))) {
					{
						Rt.drop(rt.set(D68_16(u11), "l", rt.m_filter(rt.get(D68_16(u11), "l"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous622_112((S573) f, a))))));
						Rt.drop(touch71_16(u11));
					}
				} else {
					if ((((Rt.is(rt.get(e.w_574, "s"), "left") && friendly562_102(u11, e.t_575)) && (e.old_579 > 45.0)) && Rt.truthy(rt.call(u11.has_19, Rt.box(0.015))))) {
						Rt.drop(pull754_128(u11, e.w_574, e.t_575));
					}
				}
				return Rt.U;
			}
		}
		if ((((((Rt.same(rt.get(e.w_574, "m"), 1) && (e.old_579 > 16.0)) && (Rt.n(rt.get(e.t_575, "tool")) >= 1.0)) && (Rt.n(rt.get(e.t_575, "stone")) > 34.0)) && ((e.mean_580 > 2.5) || (Rt.n(rt.get(e.w_574, "fr")) > 30.0))) && Rt.truthy(rt.call(u11.has_19, Rt.box(0.1))))) {
			{
				int m_627 = stuff391_58(u11, e.t_575);
				if (((double) (m_627) > 1.0)) {
					{
						Object y_629 = Rt.U;
						Object no_630 = Rt.U;
						Object l_631 = Rt.U;
						Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t981 = rt.row(ballot439_72(u11, e.t_575, (Rt.n(rt.get(e.w_574, "fr")) * 0.3)))), (y_629 = rt.at(t981, 0))), (no_630 = rt.at(t981, 1))), (l_631 = rt.at(t981, 2))), t981));
						if (Rt.gt(y_629, no_630)) {
							{
								Rt.drop(rt.set(e.w_574, "m", Rt.box(m_627)));
								Rt.drop(rt.set(e.w_574, "s", "build"));
								Rt.drop(rt.set(e.w_574, "y2", e.Y_578));
								Rt.drop(rt.set(e.w_574, "sl", Rt.box(0)));
								Rt.drop(touch71_16(u11));
								Object e_633 = rt.callN(u11.log_22, Rt.many(Rt.box((Rt.truthy(rt.call(u11.cool_28, "wallstone", Rt.box(25))) ? 2 : 1)), "vote", Rt.cat("The palisade at ", rt.get(e.t_575, "n"), " has gone soft. The town voted ", y_629, " to ", no_630, " to do it again in stone."), rt.call(u11.at_23, e.t_575, Rt.ob(H980, "wallstone", (Rt.truthy(l_631) ? Rt.arr(rt.get(l_631, "id")) : Rt.arr()), past104_19(u11, e.w_574, Rt.arr(Rt.box((-1)), Rt.box(0))), Rt.cat(Rt.str(Num.round(Rt.n(rt.get(e.t_575, "stone")))), " stone in the store")))));
								Rt.drop(note121_20(u11, e.w_574, e_633, Rt.cat("Voted ", y_629, " to ", no_630, " to replace the palisade with stone.")));
								return Rt.U;
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object standing571_104(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t984 = Rt.U; Object t985 = Rt.U;
		S573 s573 = new S573(e);
		s573.w_574 = p0;
		s573.t_575 = p1;
		standing571576_105(s573);
		Object q581 = standing571581_110(s573);
		if (q581 != Rt.GO) return q581;
		if (((s573.old_579 > 22.0) && Rt.truthy(rt.call(e.has_19, Rt.box(0.09))))) {
			{
				Object n_635 = Rt.U;
				Object all_636 = Rt.U;
				Rt.drop(Rt.last(Rt.last(Rt.last((t984 = rt.row(outer379_57(e, s573.w_574, s573.t_575))), (n_635 = rt.at(t984, 0))), (all_636 = rt.at(t984, 1))), t984));
				if (((Rt.n(n_635) >= Math.max(3.0, (Rt.n(all_636) * 0.24))) && ((extend637_117(e, s573.w_574, s573.t_575, n_635, all_636)) != 0))) {
					return Rt.U;
				}
			}
		}
		if (((((s573.old_579 > 45.0) && (Rt.n(rt.get(s573.w_574, "fr")) < 10.0)) && friendly562_102(e, s573.t_575)) && Rt.truthy(rt.call(e.has_19, Rt.box(0.011))))) {
			Rt.drop(pull754_128(e, s573.w_574, s573.t_575));
		}
		return Rt.U;
	}
	static Object anonymous600_110(S573 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object i_603 = p0;
		Object c_604 = p1;
		return c_604;
	}
	static Object anonymous605_110(S573 e, Object p0) {
		final Rt rt = e.rt;
		Object t986 = Rt.U; Object t987 = Rt.U; Object t988 = Rt.U;
		Object c_608 = p0;
		return (Rt.truthy((t988 = (Rt.truthy((t987 = (Rt.truthy((t986 = rt.at(rt.get(e.w_574, "h"), c_608))) ? Rt.box(!Rt.same(rt.at(rt.get(e.w_574, "f"), c_608), 1)) : t986))) ? Rt.box((rt.nat(rt.get(e.w_574, "d"), c_608) < 9.0)) : t987))) ? Rt.box((rt.nat(rt.get(e.w_574, "d"), c_608) > 0.0)) : t988);
	}
	static boolean anonymous615_110(S573 e, Object p0) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object p_618 = p0;
		return ((Rt.n(rt.call(u11.age_26, p_618)) > 20.0) && (Rt.n(rt.get(p_618, "h")) >= 0.0));
	}
	static boolean anonymous622_112(S573 e, Object p0) {
		final Rt rt = e.rt;
		Object q_625 = p0;
		return !Rt.same(q_625, e.w_574);
	}
	static Object extend637644_118(S639 e) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object t989 = Rt.U; Object t990 = Rt.U; Object t992 = Rt.U; double t993 = 0;
		e.Y_645 = rt.call(u11.year_25);
		Object S_646 = rt.callM(u11.k_12, "S");
		Object last_647 = rt.at(rt.get(D68_16(u11), "c"), Rt.cat("x", rt.get(e.t_641, "id")));
		if ((Rt.truthy(last_647) && ((Rt.n(e.Y_645) - Rt.n(last_647)) < 25.0))) {
			return Rt.box(0);
		}
		Rt.drop(rt.put(rt.get(D68_16(u11), "c"), Rt.cat("x", rt.get(e.t_641, "id")), e.Y_645));
		e.P_648 = plan176_29(u11, e.t_641, inside150_26(u11, e.w_640));
		if ((!(Rt.truthy(e.P_648)) || Rt.lt(rt.len(rt.get(e.P_648, "p")), Rt.add(rt.len(rt.get(e.w_640, "p")), Rt.box(2))))) {
			return Rt.box(0);
		}
		Object add_649 = rt.len(rt.m_filter(rt.get(e.P_648, "p"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous667_118((S639) f, a)))));
		if ((Rt.n(add_649) < 5.0)) {
			return Rt.box(0);
		}
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t989 = rt.row(ballot439_72(u11, e.t_641, (((Rt.n(rt.get(e.w_640, "fr")) * 0.35) + ((Rt.n(e.n_642) / Rt.n(e.all_643)) * 26.0)) - 7.0)))), (e.y_650 = rt.at(t989, 0))), (e.no_651 = rt.at(t989, 1))), (e.l_652 = rt.at(t989, 2))), t989));
		if (Rt.le(e.y_650, e.no_651)) {
			{
				Rt.drop(rt.callN(u11.log_22, Rt.many(Rt.box(1), "vote", Rt.cat(e.n_642, " houses in ", rt.get(e.t_641, "n"), " stand outside the wall. The town ", (Rt.same(e.y_650, e.no_651) ? Rt.cat("split ", e.y_650, " to ", e.no_651, ", so there they stay") : Rt.cat("voted ", e.no_651, " to ", e.y_650, " to leave them there")), ". ", rt.call(u11.say_27, "wallout", Rt.arr("They have been told it is quieter.", "The people inside voted no, on the whole."))), rt.call(u11.at_23, e.t_641, Rt.ob(H962, "wallout", past104_19(u11, e.w_640, Rt.arr(Rt.box((-1)), Rt.box(0))), Rt.cat(e.n_642, " of ", e.all_643, " houses outside"))))));
				return Rt.box(0);
			}
		}
		int farms_653 = 0;
		for (It i672 = rt.iter(rt.get(e.P_648, "p")); i672.next(); ) {
			Object i_673 = i672.v;
			if ((Rt.truthy(rt.at(rt.get(S_646, "bl"), i_673)) && Rt.is(rt.get(rt.at(rt.get(S_646, "bl"), i_673), "k"), "farm"))) {
				{
					Rt.drop(rt.del(rt.get(S_646, "bl"), i_673));
					Rt.drop((farms_653++));
				}
			}
		}
		if (((farms_653) != 0)) {
			Rt.drop(Rt.last(rt.set(t992 = S_646, "v", Rt.box((t993 = Rt.n(rt.get(t992, "v"))) + 1)), t993));
		}
		e.L_654 = rt.len(rt.get(e.w_640, "p"));
		e.pos_656 = Rt.ob();
		Rt.drop(rt.m_forEach(rt.get(e.w_640, "p"), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous679_121((S639) f, a, b))));
		double s0_657 = rt.m_findIndex(rt.get(e.w_640, "p"), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous684_122((S639) f, a, b))));
		if ((s0_657 < 0.0)) {
			s0_657 = 0.0;
		}
		Object run_658 = (Object) null;
		e.runs_659 = Rt.arr();
		{
			int r_690 = 1;
			for (; ((double) (r_690) <= Rt.n(e.L_654)); Rt.drop((r_690++))) {
				{
					double c_692 = ((s0_657 + (double) (r_690)) % Rt.n(e.L_654));
					if (on675_121(e, rt.at(rt.get(e.w_640, "p"), c_692))) {
						{
							if (Rt.truthy(run_658)) {
								{
									Rt.drop(rt.set(run_658, "b", rt.at(rt.get(e.w_640, "p"), c_692)));
									Rt.drop(rt.m_push(e.runs_659, run_658));
									run_658 = (Object) null;
								}
							}
							continue;
						}
					}
					if (!(Rt.truthy(run_658))) {
						run_658 = Rt.ob(H994, rt.at(rt.get(e.w_640, "p"), ((Rt.n(Rt.add(Rt.box(c_692), e.L_654)) - 1.0) % Rt.n(e.L_654))), Rt.arr(), Rt.box((-1)));
					}
					Rt.drop(rt.m_push(rt.get(run_658, "c"), Rt.box(c_692)));
				}
			}
		}
		if (Rt.truthy(run_658)) {
			Rt.drop(rt.m_push(e.runs_659, run_658));
		}
		return Rt.GO;
	}
	static Object extend637660_124(S639 e) {
		final Rt rt = e.rt;
		final S11 u11 = e.up;
		Object t996 = Rt.U; double t997 = 0;
		for (It i695 = rt.iter(e.runs_659); i695.next(); ) {
			Object r_696 = i695.v;
			if (rt.m_some(rt.get(r_696, "c"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous697_124((S639) f, a)))) {
				Rt.drop(rt.m_push(rt.get(D68_16(u11), "l"), Rt.ob(H995, Rt.box((Rt.last(rt.set(t996 = D68_16(u11), "id", Rt.box((t997 = Rt.n(rt.get(t996, "id"))) + 1)), t997) + 1)), rt.get(e.t_641, "id"), rt.get(e.w_640, "y"), rt.get(e.w_640, "end"), "up", rt.get(e.w_640, "m"), Rt.box(0), rt.get(e.w_640, "who"), Rt.box(0), Rt.box(1), rt.get(r_696, "a"), rt.get(r_696, "b"), rt.m_map(rt.get(r_696, "c"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous701_124((S639) f, a))), rt.m_map(rt.get(r_696, "c"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous705_124((S639) f, a))), rt.m_map(rt.get(r_696, "c"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous709_124((S639) f, a))), rt.m_map(rt.get(r_696, "c"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous713_124((S639) f, a))), rt.m_map(rt.get(r_696, "c"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous717_124((S639) f, a))), Rt.arr(rt.at(rt.get(e.w_640, "why"), 0), Rt.arr(e.Y_645, "The town grew past it, and a new wall went up further out.", Rt.box(0))), Rt.box(0), e.Y_645)));
			}
		}
		double m_662 = Math.max(Rt.n(rt.get(e.w_640, "m")), (double) (stuff391_58(u11, e.t_641)));
		if (((Rt.n(rt.get(e.w_640, "m")) > 1.0) && !Rt.same(m_662, rt.get(e.w_640, "m")))) {
			Rt.drop(rt.set(e.w_640, "m", rt.get(e.w_640, "m")));
		} else {
			Rt.drop(rt.set(e.w_640, "m", Rt.box(m_662)));
		}
		Rt.drop(rt.set(e.w_640, "h", rt.m_map(rt.get(e.P_648, "p"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous727_125((S639) f, a)))));
		Rt.drop(rt.set(e.w_640, "d", rt.m_map(rt.get(e.P_648, "p"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous731_125((S639) f, a)))));
		Rt.drop(rt.set(e.w_640, "q", rt.m_map(rt.get(e.P_648, "p"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous735_125((S639) f, a)))));
		e.kept_663 = rt.m_map(rt.get(e.P_648, "p"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous739_125((S639) f, a))));
		e.m2_664 = rt.len(rt.get(e.P_648, "p"));
		Rt.drop(rt.set(e.w_640, "f", rt.m_map(rt.get(e.P_648, "p"), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous749_125((S639) f, a, b)))));
		Object e_666 = rt.callN(u11.log_22, Rt.many(Rt.box((Rt.truthy(rt.call(u11.cool_28, "wallext", Rt.box(20))) ? 2 : 1)), "vote", Rt.cat(rt.get(e.t_641, "n"), " had outgrown its wall. ", e.n_642, " houses stood outside it, complaining. The town voted ", e.y_650, " to ", e.no_651, " to move it."), rt.call(u11.at_23, e.t_641, Rt.ob(H980, "wallext", (Rt.truthy(e.l_652) ? Rt.arr(rt.get(e.l_652, "id")) : Rt.arr()), past104_19(u11, e.w_640, Rt.arr(Rt.box((-1)), Rt.box(0))), Rt.cat(e.n_642, " of ", e.all_643, " houses outside")))));
		Rt.drop(note121_20(u11, e.w_640, e_666, Rt.cat("Moved outwards. ", e.n_642, " houses had been left outside.")));
		return Rt.box(1);
	}
	static int extend637_117(S11 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		S639 s639 = new S639(e);
		s639.w_640 = p0;
		s639.t_641 = p1;
		s639.n_642 = p2;
		s639.all_643 = p3;
		Object q644 = extend637644_118(s639);
		if (q644 != Rt.GO) return Rt.i32(q644);
		Object q660 = extend637660_124(s639);
		if (q660 != Rt.GO) return Rt.i32(q660);
		return Rt.i32(Rt.U);
	}
	static boolean anonymous667_118(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object i_670 = p0;
		return !(rt.m_includes(rt.get(e.w_640, "p"), i_670));
	}
	static boolean on675_121(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object i_678 = p0;
		return rt.m_includes(rt.get(e.P_648, "p"), i_678);
	}
	static Object anonymous679_121(S639 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object i_682 = p0;
		Object c_683 = p1;
		Rt.drop(rt.put(e.pos_656, i_682, c_683));
		return Rt.U;
	}
	static boolean anonymous684_122(S639 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object i_687 = p0;
		Object c_688 = p1;
		return (on675_121(e, i_687) && !(on675_121(e, rt.at(rt.get(e.w_640, "p"), (Rt.n(Rt.add(c_688, Rt.box(1))) % Rt.n(e.L_654))))));
	}
	static Object anonymous697_124(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object c_700 = p0;
		return rt.at(rt.get(e.w_640, "h"), c_700);
	}
	static Object anonymous701_124(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object c_704 = p0;
		return rt.at(rt.get(e.w_640, "p"), c_704);
	}
	static Object anonymous705_124(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object c_708 = p0;
		return rt.at(rt.get(e.w_640, "h"), c_708);
	}
	static Object anonymous709_124(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object c_712 = p0;
		return rt.at(rt.get(e.w_640, "d"), c_712);
	}
	static Object anonymous713_124(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object c_716 = p0;
		return rt.at(rt.get(e.w_640, "q"), c_716);
	}
	static Object anonymous717_124(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object c_720 = p0;
		return rt.at(rt.get(e.w_640, "f"), c_720);
	}
	static Object get721_125(S639 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object a_724 = p0;
		Object i_725 = p1;
		Object z_726 = p2;
		return ((rt.at(e.pos_656, i_725) == Rt.U) ? z_726 : rt.at(rt.at(e.w_640, a_724), rt.at(e.pos_656, i_725)));
	}
	static Object anonymous727_125(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object i_730 = p0;
		return get721_125(e, "h", i_730, Rt.box(0));
	}
	static Object anonymous731_125(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object i_734 = p0;
		return get721_125(e, "d", i_734, Rt.box(0));
	}
	static Object anonymous735_125(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object i_738 = p0;
		return get721_125(e, "q", i_738, rt.get(e.w_640, "m"));
	}
	static boolean anonymous739_125(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object i_742 = p0;
		return ((rt.at(e.pos_656, i_742) != Rt.U) && Rt.same(rt.at(rt.get(e.w_640, "f"), rt.at(e.pos_656, i_742)), 3));
	}
	static boolean close743_125(S639 e, Object p0) {
		final Rt rt = e.rt;
		Object c_746 = p0;
		{
			int q_748 = (-4);
			for (; ((double) (q_748) <= 4.0); Rt.drop((q_748++))) {
				if (Rt.truthy(rt.at(e.kept_663, (Rt.n(Rt.add(Rt.add(c_746, Rt.box(q_748)), e.m2_664)) % Rt.n(e.m2_664))))) {
					return true;
				}
			}
		}
		return false;
	}
	static Object anonymous749_125(S639 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object i_752 = p0;
		Object c_753 = p1;
		return (((Rt.truthy(rt.at(e.kept_663, c_753)) && !Rt.same(rt.at(rt.get(e.P_648, "f"), c_753), 1)) && !Rt.same(rt.at(rt.get(e.P_648, "f"), c_753), 2)) ? Rt.box(3) : ((Rt.same(rt.at(rt.get(e.P_648, "f"), c_753), 3) && close743_125(e, c_753)) ? Rt.box(0) : rt.at(rt.get(e.P_648, "f"), c_753)));
	}
	static Object pull754_128(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t999 = Rt.U; Object t1000 = Rt.U;
		Object w_757 = p0;
		Object t_758 = p1;
		Object y_759 = Rt.U;
		Object no_760 = Rt.U;
		Object l_761 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t999 = rt.row(ballot439_72(e, t_758, (((9.0 - Rt.n(rt.get(w_757, "fr"))) + (double) (((Rt.n(rt.get(t_758, "stone")) < 20.0) ? 8 : 0))) - 2.0)))), (y_759 = rt.at(t999, 0))), (no_760 = rt.at(t999, 1))), (l_761 = rt.at(t999, 2))), t999));
		if (Rt.le(y_759, no_760)) {
			{
				if (Rt.truthy(rt.call(e.cool_28, Rt.cat("wallkeep", rt.get(t_758, "id")), Rt.box(60)))) {
					{
						Object e_767 = rt.callN(e.log_22, Rt.many(Rt.box(1), "vote", Rt.cat(rt.get(t_758, "n"), " ", (Rt.same(y_759, no_760) ? Rt.cat("split ", y_759, " to ", no_760, " over pulling down its old wall, so it stays") : Rt.cat("voted ", no_760, " to ", y_759, " to keep its old wall")), ". ", rt.call(e.say_27, "wallkeep", Rt.arr("People have got used to leaning on it.", "It is where everybody dries the washing.", "Nobody could say what it was for, but nobody wanted it gone."))), rt.call(e.at_23, t_758, Rt.ob(H962, "wallkeep", past104_19(e, w_757, Rt.arr(Rt.box((-1)), Rt.box(0))), Rt.cat(rt.call(e.yrs_37, Rt.box((Rt.n(rt.call(e.year_25)) - Rt.n(rt.get(w_757, "y"))))), " old")))));
						Rt.drop(note121_20(e, w_757, e_767, (Rt.same(y_759, no_760) ? Rt.cat("Split ", y_759, " to ", no_760, ", so it stayed.") : Rt.cat("Voted ", no_760, " to ", y_759, " to keep it."))));
					}
				}
				return Rt.U;
			}
		}
		Rt.drop(rt.set(w_757, "s", "down"));
		Rt.drop(rt.set(w_757, "y2", rt.call(e.year_25)));
		Rt.drop(touch71_16(e));
		Object S_762 = rt.callM(e.k_12, "S");
		Object r_763 = rt.m_find(rt.values(rt.get(S_762, "rel")), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous768_130((S11) f, a)));
		Object e_764 = rt.callN(e.log_22, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_28, "wallpull", Rt.box(30))) ? 2 : 1)), "vote", Rt.cat(rt.get(t_758, "n"), " voted ", y_759, " to ", no_760, " to pull down its wall. ", rt.call(e.say_27, "wallpull", Rt.arr("Nobody could remember who it was for.", "The neighbours have offered to help, which rather proved the point.", "It was mostly in the way of the carts.", "The stone is spoken for already."))), rt.call(e.at_23, t_758, Rt.ob(H980, "wallpull", (Rt.truthy(l_761) ? Rt.arr(rt.get(l_761, "id")) : Rt.arr()), rt.more(rt.more(rt.more(Rt.arr(), past104_19(e, w_757, Rt.arr(Rt.box((-1)), Rt.box(0)))), rt.call(e.because_24, t_758, "peace")), rt.call(e.because_24, r_763, "ally")), Rt.cat("no trouble with the neighbours, and ", rt.call(e.yrs_37, Rt.box((Rt.n(rt.call(e.year_25)) - Rt.n(rt.get(w_757, "y"))))), " since it was begun")))));
		Rt.drop(note121_20(e, w_757, e_764, Rt.cat("Voted ", y_759, " to ", no_760, " to pull it down.")));
		return Rt.U;
	}
	static Object anonymous768_130(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object t1003 = Rt.U; Object t1004 = Rt.U;
		Object r_771 = p0;
		return (Rt.truthy((t1004 = (Rt.truthy((t1003 = rt.get(r_771, "ally"))) ? rt.get(r_771, "ev") : t1003))) ? rt.get(rt.get(r_771, "ev"), "ally") : t1004);
	}
	static Object unbuild772_132(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1005 = Rt.U; double t1006 = 0; int t1007 = 0;
		S774 s774 = new S774(e);
		s774.w_775 = p0;
		Object t_776 = p1;
		double u_777 = ((double) (6) + (Rt.n(rt.get(t_776, "pop")) * 0.7));
		Object n_778 = rt.len(rt.get(s774.w_775, "p"));
		{
			int c_780 = 0;
			for (; (((double) (c_780) < Rt.n(n_778)) && (u_777 > 0.0)); Rt.drop((c_780++))) {
				while (((rt.nat(rt.get(s774.w_775, "h"), c_780) > 0.0) && (u_777 > 0.0))) {
					{
						Rt.drop(Rt.last(Rt.box(rt.nput(t1005 = rt.get(s774.w_775, "h"), t1007 = c_780, (t1006 = rt.nat(t1005, t1007)) - 1)), t1006));
						Rt.drop((u_777--));
						if (Rt.same(rt.at(rt.get(s774.w_775, "q"), c_780), 1)) {
							Rt.drop(rt.set(t_776, "wood", Rt.box(Math.min(90.0, Rt.n(Rt.add(rt.get(t_776, "wood"), Rt.box(0.04)))))));
						} else {
							Rt.drop(rt.set(t_776, "stone", Rt.box(Math.min(90.0, Rt.n(Rt.add(rt.get(t_776, "stone"), Rt.box(0.08)))))));
						}
					}
				}
			}
		}
		Rt.drop(touch71_16(e));
		if (rt.m_some(rt.get(s774.w_775, "h"), new Fn(s774, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous782_132((S774) f, a))))) {
			return Rt.U;
		}
		Rt.drop(rt.set(D68_16(e), "l", rt.m_filter(rt.get(D68_16(e), "l"), new Fn(s774, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous786_132((S774) f, a))))));
		Rt.drop(rt.callN(e.log_22, Rt.many(Rt.box(1), "build", Rt.cat("The last of the wall at ", rt.get(t_776, "n"), " has gone. ", rt.call(e.say_27, "wallgone", Rt.arr("Several houses look a good deal sturdier.", "You can see the hills again, and they can see you.", "The gate was kept, and stands on its own, being a gate."))), rt.call(e.at_23, t_776, Rt.ob(H963, "wallgone", past104_19(e, s774.w_775, Rt.arr(Rt.box((-1)))))))));
		return Rt.U;
	}
	static boolean anonymous782_132(S774 e, Object p0) {
		final Rt rt = e.rt;
		Object v_785 = p0;
		return (Rt.n(v_785) > 0.0);
	}
	static boolean anonymous786_132(S774 e, Object p0) {
		final Rt rt = e.rt;
		Object q_789 = p0;
		return !Rt.same(q_789, e.w_775);
	}
	static Object load790_135(S11 e) {
		final Rt rt = e.rt;
		Object t1009 = Rt.U; Object t1010 = Rt.U; Object t1011 = Rt.U; Object t1012 = Rt.U; Object t1013 = Rt.U;
		Object S_793 = rt.callM(e.k_12, "S");
		Object d_794 = rt.set(S_793, "walls", (Rt.truthy((t1009 = rt.get(S_793, "walls"))) ? t1009 : Rt.ob()));
		Rt.drop(rt.set(d_794, "v", (Rt.truthy((t1010 = rt.get(d_794, "v"))) ? t1010 : Rt.box(0))));
		Rt.drop(rt.set(d_794, "id", (Rt.truthy((t1011 = rt.get(d_794, "id"))) ? t1011 : Rt.box(0))));
		Rt.drop(rt.set(d_794, "l", (Rt.truthy((t1012 = rt.get(d_794, "l"))) ? t1012 : Rt.arr())));
		Rt.drop(rt.set(d_794, "c", (Rt.truthy((t1013 = rt.get(d_794, "c"))) ? t1013 : Rt.ob())));
		e.bs_39 = (Object) null;
		return Rt.U;
	}
	static Object townEnd795_136(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object t_798 = p0;
		for (It i799 = rt.iter(rt.get(D68_16(e), "l")); i799.next(); ) {
			Object w_800 = i799.v;
			if ((Rt.same(rt.get(w_800, "t"), rt.get(t_798, "id")) && !(Rt.truthy(rt.get(w_800, "x"))))) {
				{
					Rt.drop(rt.set(w_800, "x", rt.call(e.year_25)));
					if ((Rt.is(rt.get(w_800, "s"), "build") || Rt.is(rt.get(w_800, "s"), "down"))) {
						Rt.drop(rt.set(w_800, "s", "left"));
					}
					Rt.drop(rt.set(w_800, "fr", Rt.box(0)));
					Rt.drop(note121_20(e, w_800, (Object) null, Rt.cat(rt.get(t_798, "n"), " was abandoned.")));
				}
			}
		}
		Rt.drop(touch71_16(e));
		return Rt.U;
	}
	static Object year802_137(S11 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1014 = Rt.U; int t1015 = 0; Object t1017 = Rt.U;
		Object S_805 = rt.callM(e.k_12, "S");
		Object Y_806 = rt.call(e.year_25);
		Object d_807 = D68_16(e);
		for (It i808 = rt.iter(rt.get(d_807, "l")); i808.next(); ) {
			Object w_809 = i808.v;
			{
				int c_811 = 0;
				for (; ((double) (c_811) < rt.nlen(rt.get(w_809, "p"))); Rt.drop((c_811++))) {
					if ((Rt.truthy(rt.at(rt.get(w_809, "h"), c_811)) || Rt.is(rt.get(w_809, "s"), "build"))) {
						{
							Object b_813 = rt.at(rt.get(S_805, "bl"), rt.at(rt.get(w_809, "p"), c_811));
							if (((((Rt.truthy(b_813) && !(Rt.truthy(rt.get(b_813, "ruin")))) && !Rt.is(rt.get(b_813, "k"), "farm")) && !Rt.is(rt.get(b_813, "k"), "dock")) && !Rt.same(rt.at(rt.get(w_809, "f"), c_811), 1))) {
								{
									Rt.drop(rt.nput(rt.get(w_809, "f"), c_811, (double) (1)));
									Rt.drop(rt.nput(rt.get(w_809, "h"), c_811, (double) (0)));
									Rt.drop(touch71_16(e));
								}
							}
						}
					}
				}
			}
		}
		for (It i815 = rt.iter(rt.m_slice(rt.get(d_807, "l"))); i815.next(); ) {
			S815 s815 = new S815(e);
			Rt.drop((s815.w_816 = i815.v));
			{
				if ((!(Rt.truthy(rt.get(s815.w_816, "x"))) && !(Rt.truthy(rt.get(s815.w_816, "o"))))) {
					continue;
				}
				Rt.drop(rt.call(e.seedAt_20, rt.get(s815.w_816, "id"), rt.get(S_805, "m"), Rt.box(71)));
				Object t_818 = rt.at(rt.get(S_805, "towns"), rt.get(s815.w_816, "t"));
				int hit_819 = 0;
				{
					int c_821 = 0;
					for (; ((double) (c_821) < rt.nlen(rt.get(s815.w_816, "p"))); Rt.drop((c_821++))) {
						if (Rt.truthy(rt.at(rt.get(s815.w_816, "h"), c_821))) {
							{
								if (Rt.truthy(rt.call(e.has_19, Rt.box(((Rt.truthy(rt.get(s815.w_816, "o")) && !(Rt.truthy(rt.get(s815.w_816, "x")))) ? 0.07 : (rt.nat(u3.ROT_7, rt.at(rt.get(s815.w_816, "q"), c_821)) * 1.2)))))) {
									{
										Rt.drop(rt.put((t1014 = rt.get(s815.w_816, "d")), (t1015 = c_821), Rt.add(rt.at(t1014, t1015), Rt.box((Rt.truthy(rt.get(s815.w_816, "o")) ? 2 : 1)))));
										hit_819 = 1;
										if (((Rt.truthy(rt.get(s815.w_816, "o")) && !(Rt.truthy(rt.get(s815.w_816, "x")))) && (rt.nat(rt.get(s815.w_816, "q"), c_821) > 1.0))) {
											Rt.drop(rt.set(t_818, "stone", Rt.box(Math.min(90.0, Rt.n(Rt.add(rt.get(t_818, "stone"), Rt.box(0.8)))))));
										}
										if ((rt.nat(rt.get(s815.w_816, "d"), c_821) > 9.0)) {
											{
												Rt.drop(rt.nput(rt.get(s815.w_816, "d"), c_821, (double) (9)));
												Rt.drop(rt.nput(rt.get(s815.w_816, "h"), c_821, (double) (0)));
											}
										}
									}
								}
							}
						}
					}
				}
				if (((hit_819) != 0)) {
					Rt.drop(touch71_16(e));
				}
				if ((!(rt.m_some(rt.get(s815.w_816, "h"), new Fn(s815, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous825_140((S815) f, a))))) || (Rt.truthy(rt.get(s815.w_816, "x")) && ((Rt.n(Y_806) - Rt.n(rt.get(s815.w_816, "x"))) > 260.0)))) {
					{
						Rt.drop(rt.set(d_807, "l", rt.m_filter(rt.get(d_807, "l"), new Fn(s815, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous830_140((S815) f, a))))));
						Rt.drop(touch71_16(e));
					}
				}
			}
		}
		for (It i834 = rt.iter(rt.m_slice(rt.get(S_805, "tl"))); i834.next(); ) {
			Object t_835 = i834.v;
			{
				Rt.drop(rt.call(e.seedAt_20, rt.get(t_835, "u"), rt.get(S_805, "m"), Rt.box(70)));
				Object w_837 = xmain74_16(e, t_835);
				if ((Rt.truthy(w_837) && Rt.is(rt.get(w_837, "s"), "down"))) {
					{
						Rt.drop(unbuild772_132(e, w_837, t_835));
						continue;
					}
				}
				if ((!(Rt.truthy(w_837)) && ((((Rt.n(rt.get(t_835, "pop")) < 17.0) || ((Rt.n(Y_806) - Rt.n(rt.get(t_835, "y0"))) < 14.0)) || (Rt.n(rt.get(t_835, "hungry")) > 1.0)) || ((Rt.n(Y_806) - ((rt.at(rt.get(d_807, "c"), rt.get(t_835, "id")) == Rt.U) ? (double) ((-99)) : rt.nat(rt.get(d_807, "c"), rt.get(t_835, "id")))) < 24.0)))) {
					continue;
				}
				Object sc_838 = scare407_64(e, t_835);
				if (!(Rt.truthy(w_837))) {
					{
						if (Rt.truthy(sc_838)) {
							Rt.drop(debate456_75(e, t_835, sc_838));
						}
						continue;
					}
				}
				if (Rt.truthy(sc_838)) {
					{
						Object b_842 = rt.get(w_837, "fr");
						Rt.drop(rt.set(w_837, "fr", Rt.box(Math.min(100.0, Rt.n(Rt.add(rt.get(w_837, "fr"), Rt.box((rt.nat(sc_838, 0) * 1.6))))))));
						if (((((Rt.n(b_842) < 24.0) && (Rt.n(rt.get(w_837, "fr")) >= 24.0)) && Rt.is(rt.get(w_837, "s"), "up")) && (rt.nat(sc_838, 0) > 14.0))) {
							Rt.drop(rt.callN(e.log_22, Rt.many(Rt.box(1), "town", Rt.cat(rt.at(sc_838, 1), " ", rt.get(t_835, "n"), " has remembered it has a wall."), rt.call(e.at_23, t_835, Rt.ob(H963, "wallfear", rt.m_filter(rt.at(sc_838, 2), rt.glob("Boolean")))))));
						}
					}
				}
				if (Rt.is(rt.get(w_837, "s"), "build")) {
					Rt.drop(building526_94(e, w_837, t_835));
				} else {
					Rt.drop(standing571_104(e, w_837, t_835));
				}
			}
		}
		if ((rt.nlen(rt.get(d_807, "l")) > 40.0)) {
			{
				Object x_844 = (Rt.truthy((t1017 = rt.m_find(rt.get(d_807, "l"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous845_148((S11) f, a))))) ? t1017 : rt.m_find(rt.get(d_807, "l"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous849_148((S11) f, a))));
				if (Rt.truthy(x_844)) {
					{
						Rt.drop(rt.m_splice(rt.get(d_807, "l"), Rt.box(rt.m_indexOf(rt.get(d_807, "l"), x_844)), Rt.box(1)));
						Rt.drop(touch71_16(e));
					}
				}
			}
		}
		return Rt.U;
	}
	static boolean anonymous825_140(S815 e, Object p0) {
		final Rt rt = e.rt;
		Object v_828 = p0;
		return (Rt.n(v_828) > 0.0);
	}
	static boolean anonymous830_140(S815 e, Object p0) {
		final Rt rt = e.rt;
		Object q_833 = p0;
		return !Rt.same(q_833, e.w_816);
	}
	static Object anonymous845_148(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object w_848 = p0;
		return rt.get(w_848, "x");
	}
	static Object anonymous849_148(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object w_852 = p0;
		return rt.get(w_852, "o");
	}
	static Object free854_151(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1018 = Rt.U; Object t1019 = Rt.U;
		Object v_857 = p0;
		Object i_858 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t1018 = p1), (i_858 = rt.get(t1018, "i"))), t1018));
		return (Rt.truthy((t1019 = v_857)) ? Rt.box(!(Rt.truthy(rt.at(taken82_17(e), i_858)))) : t1019);
	}
	static Object crop859_152(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1020 = Rt.U;
		Object v_862 = p0;
		Object t_863 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t1020 = p1), (t_863 = rt.get(t1020, "t"))), t1020));
		Object w_864 = xmain74_16(e, t_863);
		return (((Rt.truthy(w_864) && Rt.is(rt.get(w_864, "s"), "build")) && !(Rt.truthy(rt.get(w_864, "sl")))) ? Rt.box((Rt.n(v_862) * 0.95)) : v_862);
	}
	static Object approval865_153(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1021 = Rt.U;
		Object v_868 = p0;
		Object t_869 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t1021 = p1), (t_869 = rt.get(t1021, "t"))), t1021));
		Object w_870 = xmain74_16(e, t_869);
		return (Rt.truthy(w_870) ? Rt.add(v_868, Rt.box(((Rt.is(rt.get(w_870, "s"), "build") && (Rt.n(rt.get(w_870, "sl")) > 2.0)) ? (-0.8) : ((Rt.is(rt.get(w_870, "s"), "up") && (Rt.n(rt.get(w_870, "fr")) > 24.0)) ? 0.7 : 0.0)))) : v_868);
	}
	static Object relation871_154(S11 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1022 = Rt.U;
		Object v_874 = p0;
		Object A_875 = Rt.U;
		Object B_876 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t1022 = p1), (A_875 = rt.get(t1022, "A"))), (B_876 = rt.get(t1022, "B"))), t1022));
		for (It i877 = rt.iter(rt.get(D68_16(e), "l")); i877.next(); ) {
			Object w_878 = i877.v;
			if (((Rt.is(rt.get(w_878, "s"), "build") && Rt.truthy(rt.get(w_878, "ag"))) && !(Rt.truthy(rt.get(w_878, "x"))))) {
				{
					Object t_880 = rt.at(rt.get(rt.callM(e.k_12, "S"), "towns"), rt.get(w_878, "t"));
					if (((Rt.same(rt.get(w_878, "ag"), rt.get(A_875, "id")) && Rt.same(rt.get(t_880, "clan"), rt.get(B_876, "id"))) || (Rt.same(rt.get(w_878, "ag"), rt.get(B_876, "id")) && Rt.same(rt.get(t_880, "clan"), rt.get(A_875, "id"))))) {
						return Rt.box((Rt.n(v_874) - 0.3));
					}
				}
			}
		}
		return v_874;
	}
	static Object at881_155(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object i_884 = p0;
		for (It i885 = rt.iter(rt.get(D68_16(e), "l")); i885.next(); ) {
			Object w_886 = i885.v;
			{
				double c_888 = rt.m_indexOf(rt.get(w_886, "p"), i_884);
				if ((((c_888 >= 0.0) && (Rt.truthy(rt.at(rt.get(w_886, "h"), c_888)) || Rt.is(rt.get(w_886, "s"), "build"))) && !Rt.same(rt.at(rt.get(w_886, "f"), c_888), 1))) {
					return Rt.ob(H1023, w_886, Rt.box(c_888));
				}
			}
		}
		return (Object) null;
	}
	static Object town889_157(S11 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		S891 s891 = new S891(e);
		Object t_892 = p0;
		s891.w_893 = xmain74_16(e, t_892);
		Object o_894 = Rt.arr();
		if (Rt.truthy(s891.w_893)) {
			{
				Object Y_896 = rt.call(e.year_25);
				Object done_897 = rt.m_filter(rt.get(s891.w_893, "p"), new Fn(s891, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous900_157((S891) f, a, b))));
				double pc_898 = Num.round(((100.0 * rt.nlen(rt.m_filter(done_897, new Fn(s891, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous905_157((S891) f, a)))))) / Math.max(1.0, rt.nlen(done_897))));
				double D9_899 = avg95_18(e, rt.get(s891.w_893, "d"));
				Rt.drop(rt.m_push(o_894, Rt.arr("Wall", (Rt.is(rt.get(s891.w_893, "s"), "build") ? Rt.cat("A ", rt.at(u3.MAT_5, rt.get(s891.w_893, "m")), ", ", Rt.str(pc_898), "% built", ((Rt.n(rt.get(s891.w_893, "sl")) > 2.0) ? ", stuck" : "")) : (Rt.is(rt.get(s891.w_893, "s"), "left") ? Rt.cat("Unfinished since year ", rt.at(rt.at(rt.get(s891.w_893, "why"), (rt.nlen(rt.get(s891.w_893, "why")) - 1.0)), 0)) : (Rt.is(rt.get(s891.w_893, "s"), "down") ? "Being pulled down, on purpose" : Rt.cat("A ", rt.at(u3.MAT_5, rt.get(s891.w_893, "m")), ", finished in year ", rt.get(s891.w_893, "end"), ((D9_899 > 4.0) ? ", mostly holes" : ((D9_899 > 2.0) ? ", mossy" : "")))))))));
				if (Rt.truthy(rt.at(rt.get(s891.w_893, "why"), 0))) {
					Rt.drop(rt.m_push(o_894, Rt.arr("Why a wall", rt.at(rt.at(rt.get(s891.w_893, "why"), 0), 1))));
				}
			}
		}
		return o_894;
	}
	static boolean anonymous900_157(S891 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object i_903 = p0;
		Object c_904 = p1;
		return !Rt.same(rt.at(rt.get(e.w_893, "f"), c_904), 1);
	}
	static boolean anonymous905_157(S891 e, Object p0) {
		final Rt rt = e.rt;
		Object i_908 = p0;
		return (rt.nat(rt.get(e.w_893, "h"), rt.m_indexOf(rt.get(e.w_893, "p"), i_908)) >= 9.0);
	}
	static Object world909_158(S11 e) {
		final Rt rt = e.rt;
		Object n_912 = rt.len(rt.m_filter(rt.get(D68_16(e), "l"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous913_158((S11) f, a)))));
		return (Rt.truthy(n_912) ? Rt.arr(Rt.arr("Towns with a wall", Rt.str(n_912))) : Rt.arr());
	}
	static boolean anonymous913_158(S11 e, Object p0) {
		final Rt rt = e.rt;
		Object w_916 = p0;
		return ((!(Rt.truthy(rt.get(w_916, "o"))) && !(Rt.truthy(rt.get(w_916, "x")))) && Rt.is(rt.get(w_916, "s"), "up"));
	}
}
