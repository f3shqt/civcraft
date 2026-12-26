// Made by mod/core/tools/aot.js from src/rules/trails.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_rules_trails {
	public static final String FROM = "src/rules/trails.js", HASH = "f60e42c25482709a";
	static final Shape H80 = Rt.shape("load", "event", "year", "info");
	static final Shape H81 = Rt.shape("person");
	static final Shape H88 = Rt.shape("y0", "f");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; int FAM_5; int LINES_6; int STEP_7; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S10 extends Frame { final S3 up; Object k_11 = Rt.U; Object root_13 = Rt.U; S10(S3 up) { super(up.rt); this.up = up; } }
	static final class S16 extends Frame { final S10 up; Object n_20 = Rt.U; Object all_21 = Rt.U; S16(S10 up) { super(up.rt); this.up = up; } }
	static final class S27 extends Frame { final S16 up; Object f_28 = Rt.U; S27(S16 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			Object Sim_4 = (!Rt.is(rt.typeofGlob("module"), "undefined") ? rt.call(rt.glob("require"), "./sim.js") : rt.get(rt.glob("window"), "Sim"));
			s3.FAM_5 = 40;
			s3.LINES_6 = 48;
			s3.STEP_7 = 10;
			Rt.drop(rt.callM(Sim_4, "use", "trails", new Fn(s3, "anonymous", 1, (f, n, a, b, c, r) -> anonymous8_9((S3) f, a))));
			if (!Rt.is(rt.typeofGlob("module"), "undefined")) {
				Rt.drop(rt.set(rt.glob("module"), "exports", Sim_4));
			} else {
				Rt.drop(rt.set(rt.glob("window"), "Sim", Sim_4));
			}
		}
		return Rt.U;
	}
	static Object anonymous8_9(S3 e, Object p0) {
		final Rt rt = e.rt;
		S10 s10 = new S10(e);
		s10.k_11 = p0;
		s10.root_13 = new Fn(s10, "root", 1, (f, n, a, b, c, r) -> root52_17((S10) f, a));
		return Rt.ob(H80, new Fn(s10, "load", 0, (f, n, a, b, c, r) -> load58_19((S10) f)), s10.root_13, new Fn(s10, "year", 0, (f, n, a, b, c, r) -> year66_21((S10) f)), Rt.ob(H81, new Fn(s10, "person", 1, (f, n, a, b, c, r) -> person69_22((S10) f, a))));
	}
	static Object note14_10(S10 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t82 = Rt.U; Object t83 = Rt.U; Object t84 = Rt.U; Object t85 = Rt.U;
		S16 s16 = new S16(e);
		Object S_17 = rt.callM(e.k_11, "S");
		Object T_18 = rt.get(S_17, "trails");
		Object Y_19 = rt.callM(e.k_11, "year");
		s16.n_20 = Rt.ob();
		s16.all_21 = Rt.ob();
		for (It i23 = rt.iter(rt.get(S_17, "people")); i23.next(); ) {
			Object p_24 = i23.v;
			{
				Object f_26 = rt.get(p_24, "fm");
				if ((!(Rt.truthy(f_26)) || Rt.truthy(rt.get(p_24, "gone")))) {
					continue;
				}
				Rt.drop(rt.put(rt.put(s16.n_20, f_26, (Rt.truthy((t83 = rt.at(s16.n_20, f_26))) ? t83 : Rt.ob())), rt.get(p_24, "town"), Rt.add((Rt.truthy((t82 = rt.at(rt.at(s16.n_20, f_26), rt.get(p_24, "town")))) ? t82 : Rt.box(0)), Rt.box(1))));
				Rt.drop(rt.put(s16.all_21, f_26, Rt.add((Rt.truthy((t84 = rt.at(s16.all_21, f_26))) ? t84 : Rt.box(0)), Rt.box(1))));
			}
		}
		{
			final Object o27 = s16.n_20;
			for (String i27 : rt.keysIn(o27)) {
				if (!rt.still(o27, i27)) continue;
				S27 s27 = new S27(s16);
				Rt.drop((s27.f_28 = i27));
				{
					if ((!(Rt.truthy(rt.at(rt.get(T_18, "f"), s27.f_28))) && (Rt.n(rt.at(s16.all_21, s27.f_28)) < 4.0))) {
						continue;
					}
					Object L_30 = rt.put(rt.get(T_18, "f"), s27.f_28, (Rt.truthy((t85 = rt.at(rt.get(T_18, "f"), s27.f_28))) ? t85 : Rt.arr()));
					Object row_31 = Rt.arr(Y_19);
					for (It i37 = rt.iter(rt.m_slice(rt.m_sort(rt.keys(rt.at(s16.n_20, s27.f_28)), new Fn(s27, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous32_13((S27) f, a, b)))), Rt.box(0), Rt.box(8))); i37.next(); ) {
						Object t_38 = i37.v;
						Rt.drop(rt.m_push(row_31, Rt.box(Rt.n(t_38)), rt.at(rt.at(s16.n_20, s27.f_28), t_38)));
					}
					if ((Rt.truthy(rt.len(L_30)) && Rt.same(rt.at(rt.at(L_30, (rt.nlen(L_30) - 1.0)), 0), Y_19))) {
						Rt.drop(rt.m_pop(L_30));
					}
					Rt.drop(rt.m_push(L_30, row_31));
					if ((rt.nlen(L_30) > (double) (u3.LINES_6))) {
						Rt.drop(rt.put(rt.get(T_18, "f"), s27.f_28, rt.m_filter(L_30, new Fn(s27, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous39_14((S27) f, a, b))))));
					}
				}
			}
		}
		Object gone_22 = rt.keys(rt.get(T_18, "f"));
		if ((rt.nlen(gone_22) > (double) (u3.FAM_5))) {
			{
				Rt.drop(rt.m_sort(gone_22, new Fn(s16, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous45_15((S16) f, a, b)))));
				for (It i50 = rt.iter(rt.m_slice(gone_22, Rt.box(u3.FAM_5))); i50.next(); ) {
					Object f_51 = i50.v;
					Rt.drop(rt.del(rt.get(T_18, "f"), f_51));
				}
			}
		}
		return Rt.U;
	}
	static double anonymous32_13(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S16 u16 = e.up;
		double t86 = 0;
		Object a_35 = p0;
		Object b_36 = p1;
		return (Rt.truthy((t86 = (rt.nat(rt.at(u16.n_20, e.f_28), b_36) - rt.nat(rt.at(u16.n_20, e.f_28), a_35)))) ? t86 : (Rt.n(a_35) - Rt.n(b_36)));
	}
	static boolean anonymous39_14(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up.up;
		Object r_42 = p0;
		Object i_43 = p1;
		return ((Rt.same(i_43, 0) || (Rt.n(i_43) > ((double) (u3.LINES_6) - 12.0))) || ((Rt.n(i_43) % 2.0) == 0));
	}
	static double anonymous45_15(S16 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t87 = 0;
		Object a_48 = p0;
		Object b_49 = p1;
		return (Rt.truthy((t87 = (Rt.nOr(rt.at(e.all_21, b_49), 0.0) - Rt.nOr(rt.at(e.all_21, a_48), 0.0)))) ? t87 : (Rt.n(a_48) - Rt.n(b_49)));
	}
	static Object root52_17(S10 e, Object p0) {
		final Rt rt = e.rt;
		Object e_55 = p0;
		if (((Rt.is(rt.get(e_55, "ty"), "found") || Rt.is(rt.get(e_55, "ty"), "split")) && (rt.nlen(rt.get(e_55, "T")) > 1.0))) {
			{
				Object T_57 = rt.get(rt.callM(e.k_11, "S"), "trails");
				if (Rt.truthy(T_57)) {
					Rt.drop(rt.put(rt.get(T_57, "r"), rt.at(rt.get(e_55, "T"), 0), Rt.arr(rt.at(rt.get(e_55, "T"), 1), rt.get(e_55, "id"))));
				}
			}
		}
		return Rt.U;
	}
	static Object load58_19(S10 e) {
		final Rt rt = e.rt;
		Object S_61 = rt.callM(e.k_11, "S");
		if (!(Rt.truthy(rt.get(S_61, "trails")))) {
			Rt.drop(rt.set(S_61, "trails", Rt.ob(H88, rt.callM(e.k_11, "year"), Rt.ob())));
		}
		Object T_62 = rt.get(S_61, "trails");
		if (!(Rt.truthy(rt.get(T_62, "r")))) {
			{
				Rt.drop(rt.set(T_62, "r", Rt.ob()));
				for (It i64 = rt.iter(rt.get(S_61, "log")); i64.next(); ) {
					Object e_65 = i64.v;
					Rt.drop(root52_17(e, e_65));
				}
			}
		}
		return Rt.U;
	}
	static Object year66_21(S10 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		if (((Rt.n(rt.callM(e.k_11, "year")) % (double) (u3.STEP_7)) == 0)) {
			Rt.drop(note14_10(e));
		}
		return Rt.U;
	}
	static Object person69_22(S10 e, Object p0) {
		final Rt rt = e.rt;
		Object p_72 = p0;
		Object S_73 = rt.callM(e.k_11, "S");
		if ((!(Rt.truthy(rt.get(p_72, "fm"))) || !(Rt.truthy(rt.get(p_72, "town"))))) {
			return Rt.arr();
		}
		Object t_74 = Rt.ob();
		int n_75 = 0;
		for (It i77 = rt.iter(rt.get(S_73, "people")); i77.next(); ) {
			Object q_78 = i77.v;
			if (Rt.same(rt.get(q_78, "fm"), rt.get(p_72, "fm"))) {
				{
					Rt.drop((n_75++));
					Rt.drop(rt.nput(t_74, rt.get(q_78, "town"), (double) (1)));
				}
			}
		}
		Object m_76 = rt.len(rt.keys(t_74));
		return (((double) (n_75) > 3.0) ? Rt.arr(Rt.arr("Relations", Rt.cat(Rt.str((double) (n_75)), " of the family, living in ", m_76, " ", (Rt.same(m_76, 1) ? "town" : "towns")))) : Rt.arr());
	}
}
