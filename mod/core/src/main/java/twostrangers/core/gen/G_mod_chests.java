// Made by mod/core/tools/aot.js from mod/core/js/chests.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_mod_chests {
	public static final String FROM = "mod/core/js/chests.js", HASH = "365c1cf241537b3e";
	static final Shape H49 = Rt.shape("store", "hall", "market", "forge", "dock", "tavern", "mill", "watermill", "school");
	static final Shape H50 = Rt.shape("market", "forge", "tavern", "mill", "watermill", "school", "dock");
	static final Shape H51 = Rt.shape("at");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; Object Sim_4 = Rt.U; Object SHARE_5 = Rt.U; Object ONLY_6 = Rt.U; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S10 extends Frame { final S3 up; Object b_13 = Rt.U; Object s_17 = Rt.U; Object only_18 = Rt.U; S10(S3 up) { super(up.rt); this.up = up; } }
	static final class S19 extends Frame { final S10 up; double f_21; S19(S10 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			s3.Sim_4 = rt.get(rt.glob("window"), "Sim");
			s3.SHARE_5 = Rt.ob(H49, Rt.box(1), Rt.box(0.1), Rt.box(0.2), Rt.box(0.3), Rt.box(0.1), Rt.box(0.08), Rt.box(0.15), Rt.box(0.15), Rt.box(0.03));
			s3.ONLY_6 = Rt.ob(H50, Rt.arr("food", "goods"), Rt.arr("ore", "tools"), Rt.arr("food"), Rt.arr("food"), Rt.arr("food"), Rt.arr("goods"), Rt.arr("food", "goods", "wood"));
			Object Chests_7 = Rt.ob(H51, new Fn(s3, "at", 1, (f, n, a, b, c, r) -> at8_4((S3) f, a)));
			Rt.drop(rt.set(rt.glob("window"), "Chests", Chests_7));
		}
		return Rt.U;
	}
	static Object at8_4(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t52 = Rt.U;
		S10 s10 = new S10(e);
		Object i_11 = p0;
		Object S_12 = rt.callM(e.Sim_4, "S");
		s10.b_13 = rt.at(rt.get(S_12, "bl"), i_11);
		Object K_14 = rt.callM(e.Sim_4, "mod", "stock");
		if ((((!(Rt.truthy(s10.b_13)) || !(Rt.truthy(K_14))) || !(Rt.truthy(rt.get(K_14, "chests")))) || Rt.truthy(rt.get(s10.b_13, "ruin")))) {
			return Rt.arr();
		}
		Object t_15 = rt.at(rt.get(S_12, "towns"), rt.get(s10.b_13, "t"));
		Object L_16 = (Rt.truthy((t52 = rt.callM(K_14, "chests", t_15))) ? t52 : Rt.arr());
		if (!(Rt.truthy(t_15))) {
			return Rt.arr();
		}
		if (Rt.is(rt.get(s10.b_13, "k"), "house")) {
			{
				S19 s19 = new S19(s10);
				int n_20 = 0;
				for (It i22 = rt.iter(rt.get(S_12, "people")); i22.next(); ) {
					Object p_23 = i22.v;
					if (Rt.same(rt.get(p_23, "h"), i_11)) {
						Rt.drop((n_20++));
					}
				}
				if (!(((n_20) != 0))) {
					return Rt.arr();
				}
				s19.f_21 = ((double) (n_20) / Math.max(1.0, Rt.n(rt.get(t_15, "pop"))));
				return rt.m_filter(rt.m_map(rt.m_filter(L_16, new Fn(s19, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous24_6((S19) f, a)))), new Fn(s19, "anonymous", 2, (f, n, a, b, c, r) -> anonymous28_6((S19) f, a, b))), new Fn(s19, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous33_6((S19) f, a))));
			}
		}
		s10.s_17 = ((rt.at(e.SHARE_5, rt.get(s10.b_13, "k")) == Rt.U) ? Rt.box(0.05) : rt.at(e.SHARE_5, rt.get(s10.b_13, "k")));
		s10.only_18 = rt.at(e.ONLY_6, rt.get(s10.b_13, "k"));
		return rt.m_filter(rt.m_map(rt.m_filter(L_16, new Fn(s10, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous37_7((S10) f, a)))), new Fn(s10, "anonymous", 1, (f, n, a, b, c, r) -> anonymous41_7((S10) f, a))), new Fn(s10, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous45_7((S10) f, a))));
	}
	static boolean anonymous24_6(S19 e, Object p0) {
		final Rt rt = e.rt;
		Object q_27 = p0;
		return ((Rt.is(rt.get(q_27, "g"), "food") || Rt.is(rt.get(q_27, "g"), "tools")) || Rt.is(rt.get(q_27, "g"), "goods"));
	}
	static Object anonymous28_6(S19 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S10 u10 = e.up;
		Object q_31 = p0;
		Object j_32 = p1;
		return Rt.arr(rt.get(q_31, "id"), Rt.box((Rt.is(rt.get(q_31, "g"), "food") ? Math.floor(((Rt.n(rt.get(q_31, "c")) * e.f_21) * 0.4)) : (double) (((((((Rt.n(rt.get(u10.b_13, "id")) * 7.0) + (Rt.n(j_32) * 5.0)) % 4.0) == 0) && (Rt.n(rt.get(q_31, "c")) > 2.0)) ? 1 : 0)))));
	}
	static boolean anonymous33_6(S19 e, Object p0) {
		final Rt rt = e.rt;
		Object q_36 = p0;
		return (rt.nat(q_36, 1) > 0.0);
	}
	static boolean anonymous37_7(S10 e, Object p0) {
		final Rt rt = e.rt;
		Object q_40 = p0;
		return (!(Rt.truthy(e.only_18)) || (rt.m_indexOf(e.only_18, rt.get(q_40, "g")) >= 0.0));
	}
	static Object anonymous41_7(S10 e, Object p0) {
		final Rt rt = e.rt;
		Object q_44 = p0;
		return Rt.arr(rt.get(q_44, "id"), Rt.box(Math.floor((Rt.n(rt.get(q_44, "c")) * Rt.n(e.s_17)))));
	}
	static boolean anonymous45_7(S10 e, Object p0) {
		final Rt rt = e.rt;
		Object q_48 = p0;
		return (rt.nat(q_48, 1) > 0.0);
	}
}
