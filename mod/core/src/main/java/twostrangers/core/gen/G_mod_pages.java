// Made by mod/core/tools/aot.js from mod/core/js/pages.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_mod_pages {
	public static final String FROM = "mod/core/js/pages.js", HASH = "ddb453aea1df9455";
	static final Shape H914 = Rt.shape("town", "clan", "world");
	static final int R0 = Rt.slot();
	static final int R1 = Rt.slot();
	static final int R2 = Rt.slot();
	static final Shape H915 = Rt.shape("p", "t", "c", "f", "why", "pray", "story", "clans", "towns", "people", "faith", "world", "tales", "info", "report", "without", "hud", "map", "folk", "where");
	static final Shape H916 = Rt.shape("page", "act", "hud", "map", "tally", "plain");
	static final int R3 = Rt.slot();
	static final Shape H920 = Rt.shape("id");
	static final Shape H924 = Rt.shape("k", "y", "t", "big", "x", "z", "why");
	static final Shape H925 = Rt.shape("k", "t");
	static final Shape H926 = Rt.shape("k", "t", "dim");
	static final Shape H927 = Rt.shape("k", "b");
	static final Shape H928 = Rt.shape("t", "a", "arg", "on");
	static final Shape H929 = Rt.shape("k", "l", "v", "w");
	static final Shape H932 = Rt.shape("k", "r");
	static final Shape H937 = Rt.shape("k", "o", "id", "col", "t", "s", "n");
	static final int R4 = Rt.slot();
	static final int R5 = Rt.slot();
	static final Shape H941 = Rt.shape("y", "t", "i");
	static final Shape H942 = Rt.shape("title", "sub", "b");
	static final int R6 = Rt.slot();
	static final Shape H944 = Rt.shape("id", "away");
	static final Shape H1010 = Rt.shape("y", "pop", "nid", "nd", "tl", "cl", "tool");
	static final int R7 = Rt.slot();
	static final Shape H1020 = Rt.shape("title", "sub", "kind", "b");
	static final Shape H1026 = Rt.shape("y", "mo", "m", "pop", "pr", "news", "eid", "tally", "gods");
	static final Shape H1028 = Rt.shape("own", "vis", "towns", "clans", "faiths", "routes");
	static final Shape H1034 = Rt.shape("b", "p");
	static final Shape H1036 = Rt.shape("x", "z");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; boolean node_4; Object G_5 = Rt.U; Object Sim_6 = Rt.U; Object W_7 = Rt.U; Object MON_9 = Rt.U; Object PLUGS_10 = Rt.U; Object S_11 = Rt.U; Object P_17 = Rt.U; Object T_18 = Rt.U; Object C_19 = Rt.U; Object F_20 = Rt.U; Object TOKEN_21 = Rt.U; Object ev_25 = Rt.U; Object SKIP_32 = Rt.U; Object prow_38 = Rt.U; Object crow_39 = Rt.U; Object frow_40 = Rt.U; Object FIL_54 = Rt.U; Object GOD_65 = Rt.U; Object KIND_72 = Rt.U; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S239 extends Frame { final S3 up; Object c_240 = Rt.U; S239(S3 up) { super(up.rt); this.up = up; } }
	static final class S268 extends Frame { final S3 up; Object by_271 = Rt.U; Object used_272 = Rt.U; S268(S3 up) { super(up.rt); this.up = up; } }
	static final class S294 extends Frame { final S3 up; double id_295; Object q_297 = Rt.U; Object tr_299 = Rt.U; Object o_300 = Rt.U; Object it_301 = Rt.U; S294(S3 up) { super(up.rt); this.up = up; } }
	static final class S358 extends Frame { final S3 up; double id_359; Object t_360 = Rt.U; Object R_363 = Rt.U; S358(S3 up) { super(up.rt); this.up = up; } }
	static final class S382 extends Frame { final S358 up; Object k_383 = Rt.U; S382(S358 up) { super(up.rt); this.up = up; } }
	static final class S419 extends Frame { final S3 up; double id_420; Object c_421 = Rt.U; S419(S3 up) { super(up.rt); this.up = up; } }
	static final class S486 extends Frame { final S3 up; Object seen_490 = Rt.U; S486(S3 up) { super(up.rt); this.up = up; } }
	static final class S536 extends Frame { final S3 up; Object t_537 = Rt.U; S536(S3 up) { super(up.rt); this.up = up; } }
	static final class S557 extends Frame { final S3 up; double c_558; S557(S3 up) { super(up.rt); this.up = up; } }
	static final class S573 extends Frame { final S3 up; double id_574; Object q_575 = Rt.U; S573(S3 up) { super(up.rt); this.up = up; } }
	static final class S607 extends Frame { final S3 up; Object f_608 = Rt.U; Object x_609 = Rt.U; S607(S3 up) { super(up.rt); this.up = up; } }
	static final class S656 extends Frame { final S3 up; Object q_657 = Rt.U; S656(S3 up) { super(up.rt); this.up = up; } }
	static final class S729 extends Frame { final S3 up; Object m_730 = Rt.U; S729(S3 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			Object story_55 = new Fn(s3, "story", 1, (f, n, a, b, c, r) -> story605_91((S3) f, a));
			Object clans_56 = new Fn(s3, "clans", 0, (f, n, a, b, c, r) -> clans619_92((S3) f));
			Object towns_57 = new Fn(s3, "towns", 0, (f, n, a, b, c, r) -> towns642_93((S3) f));
			Object people_58 = new Fn(s3, "people", 1, (f, n, a, b, c, r) -> people654_94((S3) f, a));
			Object faiths_59 = new Fn(s3, "faiths", 0, (f, n, a, b, c, r) -> faiths668_95((S3) f));
			Object world_60 = new Fn(s3, "world", 0, (f, n, a, b, c, r) -> world687_96((S3) f));
			Object act_67 = new Fn(s3, "act", 2, (f, n, a, b, c, r) -> act781_117((S3) f, a, b));
			Object hud_68 = new Fn(s3, "hud", 0, (f, n, a, b, c, r) -> hud791_120((S3) f));
			Object map_69 = new Fn(s3, "map", 0, (f, n, a, b, c, r) -> map798_121((S3) f));
			Object folk_70 = new Fn(s3, "folk", 0, (f, n, a, b, c, r) -> folk840_127((S3) f));
			Object where_71 = new Fn(s3, "where", 1, (f, n, a, b, c, r) -> where847_129((S3) f, a));
			s3.node_4 = (!Rt.is(rt.typeofGlob("module"), "undefined") && Rt.is(rt.typeofGlob("require"), "function"));
			s3.G_5 = (!Rt.is(rt.typeofGlob("window"), "undefined") ? rt.glob("window") : (!Rt.is(rt.typeofGlob("globalThis"), "undefined") ? rt.glob("globalThis") : Rt.ob()));
			s3.Sim_6 = (s3.node_4 ? rt.call(rt.glob("require"), "../../../src/rules/sim.js") : rt.get(s3.G_5, "Sim"));
			s3.W_7 = rt.get(s3.Sim_6, "W");
			s3.MON_9 = Rt.arr("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December");
			s3.PLUGS_10 = Rt.arr("places", "gods", "families", "society", "stock", "homes", "works", "walls", "trails");
			s3.S_11 = (Object) null;
			s3.P_17 = new Fn(s3, "P", 1, (f, n, a, b, c, r) -> P121_22((S3) f, a));
			s3.T_18 = new Fn(s3, "T", 1, (f, n, a, b, c, r) -> T125_23((S3) f, a));
			s3.C_19 = new Fn(s3, "C", 1, (f, n, a, b, c, r) -> C129_23((S3) f, a));
			s3.F_20 = new Fn(s3, "F", 1, (f, n, a, b, c, r) -> F133_23((S3) f, a));
			s3.TOKEN_21 = rt.regex("\\{([ptcf]):(\\d+)\\}", "g");
			s3.ev_25 = new Fn(s3, "ev", 1, (f, n, a, b, c, r) -> ev155_27((S3) f, a));
			s3.SKIP_32 = Rt.ob(H914, rt.pattern(R0, "^(Prayer|Odd law)$", ""), rt.pattern(R1, "^(Their story of|What the \\{c:)", ""), rt.pattern(R2, "^Prayers$", ""));
			s3.prow_38 = new Fn(s3, "prow", 1, (f, n, a, b, c, r) -> prow233_37((S3) f, a));
			s3.crow_39 = new Fn(s3, "crow", 1, (f, n, a, b, c, r) -> crow237_38((S3) f, a));
			s3.frow_40 = new Fn(s3, "frow", 1, (f, n, a, b, c, r) -> frow255_39((S3) f, a));
			s3.FIL_54 = Rt.arr(Rt.arr("big", "Big moments", new Fn(s3, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous586_90((S3) f, a)))), Rt.arr("pol", "Politics", new Fn(s3, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous590_90((S3) f, a)))), Rt.arr("faith", "Beliefs", new Fn(s3, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous594_90((S3) f, a)))), Rt.arr("life", "People", new Fn(s3, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous598_90((S3) f, a)))), Rt.arr("all", "Everything", new Fn(s3, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous602_90((S3) f)))));
			s3.GOD_65 = Rt.arr(Rt.arr("lightning", "Lightning", "Click somewhere to strike it."), Rt.arr("harvest", "Good harvest", "Click a town to bless its fields."), Rt.arr("people", "Send people", "Click a town for wanderers, or empty land for a new clan."), Rt.arr("settle", "Settle here", "Click empty land. The nearest town will send families."), Rt.arr("star", "Falling star", "Click where it should land."));
			s3.KIND_72 = Rt.ob(H915, new Fn(s3, "p", 1, (f, n, a, b, c, r) -> p859_131((S3) f, a)), new Fn(s3, "t", 1, (f, n, a, b, c, r) -> t863_131((S3) f, a)), new Fn(s3, "c", 1, (f, n, a, b, c, r) -> c867_131((S3) f, a)), new Fn(s3, "f", 1, (f, n, a, b, c, r) -> f871_131((S3) f, a)), new Fn(s3, "why", 1, (f, n, a, b, c, r) -> why875_131((S3) f, a)), new Fn(s3, "pray", 1, (f, n, a, b, c, r) -> pray879_131((S3) f, a)), story_55, clans_56, towns_57, people_58, faiths_59, world_60, new Fn(s3, "tales", 0, (f, n, a, b, c, r) -> tales883_131((S3) f)), new Fn(s3, "info", 1, (f, n, a, b, c, r) -> info886_131((S3) f, a)), new Fn(s3, "report", 1, (f, n, a, b, c, r) -> report891_131((S3) f, a)), new Fn(s3, "without", 1, (f, n, a, b, c, r) -> without895_131((S3) f, a)), hud_68, map_69, folk_70, where_71);
			Rt.drop(rt.set(s3.KIND_72, "tally", new Fn(s3, "anonymous", 0, (f, n, a, b, c, r) -> anonymous899_132((S3) f))));
			Object page_73 = new Fn(s3, "page", 2, (f, n, a, b, c, r) -> page902_133((S3) f, a, b));
			Object Pages_74 = Rt.ob(H916, page_73, act_67, hud_68, map_69, new Fn(s3, "tally", 0, (f, n, a, b, c, r) -> tally907_134((S3) f)), new Fn(s3, "plain", 1, (f, n, a, b, c, r) -> plain910_134((S3) f, a)));
			if (s3.node_4) {
				Rt.drop(rt.set(rt.glob("module"), "exports", Pages_74));
			} else {
				Rt.drop(rt.set(s3.G_5, "Pages", Pages_74));
			}
		}
		return Rt.U;
	}
	static Object City75_14(S3 e) {
		final Rt rt = e.rt;
		try {
			{
				return (e.node_4 ? rt.call(rt.glob("require"), "../../../src/city/city.js") : rt.get(e.G_5, "City"));
			}
		} catch (RuntimeException | StackOverflowError x79) {
			Object e_80 = Rt.U;
			Rt.drop((e_80 = rt.caught(x79)));
			{
				return (Object) null;
			}
		}
	}
	static Object cap82_18(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object s_85 = p0;
		return rt.m_replace(Rt.str(s_85), rt.pattern(R3, "^.", ""), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous86_18((S3) f, a)));
	}
	static Object anonymous86_18(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object c_89 = p0;
		return rt.m_toUpperCase(c_89);
	}
	static Object nS90_18(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object n_93 = p0;
		Object w_94 = p1;
		return Rt.cat(n_93, " ", w_94, (Rt.same(n_93, 1) ? "" : "s"));
	}
	static Object mod95_19(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t917 = Rt.U;
		Object n_98 = p0;
		try {
			{
				return (Rt.truthy((t917 = rt.callM(e.Sim_6, "mod", n_98))) ? t917 : (Object) null);
			}
		} catch (RuntimeException | StackOverflowError x100) {
			Object e_101 = Rt.U;
			Rt.drop((e_101 = rt.caught(x100)));
			{
				return (Object) null;
			}
		}
	}
	static Object nm103_20(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t918 = Rt.U; Object t919 = Rt.U; Object t921 = Rt.U; Object t922 = Rt.U; Object t923 = Rt.U;
		Object id_106 = p0;
		try {
			{
				Object f_108 = mod95_19(e, "families");
				Object d_109 = rt.at(rt.get(e.S_11, "dead"), id_106);
				Object p_110 = (Rt.truthy((t918 = rt.m_get(rt.callM(e.Sim_6, "idx"), id_106))) ? t918 : (Rt.truthy((t919 = d_109)) ? rt.assign(Rt.ob(), d_109, Rt.ob(H920, id_106)) : t919));
				Object n_111 = (Rt.truthy((t923 = (Rt.truthy((t922 = (Rt.truthy((t921 = f_108)) ? rt.get(f_108, "full") : t921))) ? p_110 : t922))) ? rt.callM(f_108, "full", p_110) : t923);
				if ((Rt.is(Rt.typeof(n_111), "string") && Rt.truthy(n_111))) {
					return n_111;
				}
			}
		} catch (RuntimeException | StackOverflowError x112) {
			Object e_113 = Rt.U;
			Rt.drop((e_113 = rt.caught(x112)));
			{
			}
		}
		return rt.callM(e.Sim_6, "name", id_106);
	}
	static Object lk115_21(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object k_118 = p0;
		Object id_119 = p1;
		Object n_120 = p2;
		return Rt.cat("{", k_118, ":", id_119, "|", rt.m_replace(Rt.str(n_120), rt.regex("[{}|]", "g"), ""), "}");
	}
	static Object P121_22(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object id_124 = p0;
		return ((Rt.truthy(id_124) && (Rt.truthy(rt.m_has(rt.callM(e.Sim_6, "idx"), id_124)) || Rt.truthy(rt.at(rt.get(e.S_11, "dead"), id_124)))) ? lk115_21(e, "p", id_124, nm103_20(e, id_124)) : (Rt.truthy(id_124) ? "someone forgotten" : ""));
	}
	static Object T125_23(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object id_128 = p0;
		return (Rt.truthy(rt.at(rt.get(e.S_11, "towns"), id_128)) ? lk115_21(e, "t", id_128, rt.get(rt.at(rt.get(e.S_11, "towns"), id_128), "n")) : "a lost town");
	}
	static Object C129_23(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object id_132 = p0;
		return (Rt.truthy(rt.at(rt.get(e.S_11, "clans"), id_132)) ? lk115_21(e, "c", id_132, rt.get(rt.at(rt.get(e.S_11, "clans"), id_132), "n")) : "a lost clan");
	}
	static Object F133_23(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object id_136 = p0;
		return (Rt.truthy(rt.at(rt.get(e.S_11, "faiths"), id_136)) ? lk115_21(e, "f", id_136, rt.get(rt.at(rt.get(e.S_11, "faiths"), id_136), "n")) : "nothing in particular");
	}
	static Object rich137_24(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_140 = p0;
		return rt.m_replace(Rt.str(t_140), e.TOKEN_21, new Fn(e, "anonymous", 3, (f, n, a, b, c, r) -> anonymous141_24((S3) f, a, b, c)));
	}
	static Object anonymous141_24(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object __144 = p0;
		Object k_145 = p1;
		Object id_146 = p2;
		return rt.call((Rt.is(k_145, "p") ? e.P_17 : (Rt.is(k_145, "t") ? e.T_18 : (Rt.is(k_145, "c") ? e.C_19 : e.F_20))), Rt.box(Rt.n(id_146)));
	}
	static Object plain147_25(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_150 = p0;
		return rt.m_replace(rich137_24(e, t_150), rt.regex("\\{[ptcf]:\\d+\\|([^}]*)\\}", "g"), "$1");
	}
	static boolean hasWhy151_26(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object e_154 = p0;
		return !(!((Rt.truthy(rt.get(e_154, "id")) && (Rt.truthy(rt.get(e_154, "w")) || (Rt.truthy(rt.get(e_154, "by")) && Rt.truthy(rt.len(rt.get(e_154, "by"))))))));
	}
	static Object ev155_27(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object e_158 = p0;
		return Rt.ob(H924, "ev", rt.get(e_158, "y"), plain147_25(e, rt.get(e_158, "t")), Rt.box(((Rt.n(rt.get(e_158, "i")) > 2.0) ? 1 : 0)), ((rt.get(e_158, "x") == Rt.U) ? Rt.box((-1)) : rt.get(e_158, "x")), ((rt.get(e_158, "z") == Rt.U) ? Rt.box((-1)) : rt.get(e_158, "z")), (hasWhy151_26(e, e_158) ? rt.get(e_158, "id") : Rt.box(0)));
	}
	static Object h159_28(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_162 = p0;
		return Rt.ob(H925, "h", t_162);
	}
	static Object p163_28(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t_166 = p0;
		Object dim_167 = p1;
		return Rt.ob(H926, "p", Rt.str(t_166), Rt.box((Rt.truthy(dim_167) ? 1 : 0)));
	}
	static Object bar168_28(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object b_171 = p0;
		return Rt.ob(H927, "bar", rt.m_filter(b_171, rt.glob("Boolean")));
	}
	static Object btn172_28(S3 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object t_175 = p0;
		Object a_176 = p1;
		Object arg_177 = p2;
		Object on_178 = p3;
		return Rt.ob(H928, t_175, a_176, Rt.str(arg_177), Rt.box((Rt.truthy(on_178) ? 1 : 0)));
	}
	static Object mt179_29(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object l_182 = p0;
		Object v_183 = p1;
		Object w_184 = p2;
		return Rt.ob(H929, "mt", l_182, Rt.box(Math.max(0.0, Math.min(100.0, Num.round(Rt.n(v_183))))), w_184);
	}
	static Object dl185_30(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t930 = Rt.U; Object t931 = Rt.U;
		Object o_188 = p0;
		Object by_189 = rt.make("Map");
		for (It i190 = rt.iter(o_188); i190.next(); ) {
			Object a_191 = Rt.U;
			Object b_192 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t930 = rt.row(i190.v)), (a_191 = rt.at(t930, 0))), (b_192 = rt.at(t930, 1))), t930));
			if (Rt.truthy(b_192)) {
				Rt.drop(rt.m_set(by_189, a_191, (Rt.truthy(rt.m_has(by_189, a_191)) ? Rt.cat(rt.m_get(by_189, a_191), "\n", b_192) : Rt.str(b_192))));
			}
		}
		return (Rt.truthy(rt.get(by_189, "size")) ? Rt.arr(Rt.ob(H932, "dl", rt.from(by_189))) : Rt.arr());
	}
	static Object rows193_32(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t933 = Rt.U; Object t934 = Rt.U; Object t935 = Rt.U;
		Object kind_196 = p0;
		Object o_197 = p1;
		Object out_198 = Rt.arr();
		for (It i199 = rt.iter(e.PLUGS_10); i199.next(); ) {
			Object n_200 = i199.v;
			try {
				{
					Object f_202 = mod95_19(e, n_200);
					Object g_203 = (Rt.truthy((t934 = (Rt.truthy((t933 = f_202)) ? rt.get(f_202, "info") : t933))) ? rt.at(rt.get(f_202, "info"), kind_196) : t934);
					Object L_204 = (Rt.truthy((t935 = g_203)) ? rt.call(g_203, o_197) : t935);
					if (Rt.isArray(L_204)) {
						for (It i205 = rt.iter(L_204); i205.next(); ) {
							Object r_206 = i205.v;
							if ((((((Rt.isArray(r_206) && Rt.truthy(rt.at(r_206, 0))) && !((Rt.truthy(rt.at(e.SKIP_32, kind_196)) && Rt.truthy(rt.callM(rt.at(e.SKIP_32, kind_196), "test", rt.at(r_206, 0)))))) && (rt.at(r_206, 1) != Rt.U)) && (rt.at(r_206, 1) != null)) && !Rt.is(rt.at(r_206, 1), ""))) {
								Rt.drop(rt.m_push(out_198, Rt.arr(plain147_25(e, rt.at(r_206, 0)), rich137_24(e, rt.at(r_206, 1)))));
							}
						}
					}
				}
			} catch (RuntimeException | StackOverflowError x207) {
				Object e_208 = Rt.U;
				Rt.drop((e_208 = rt.caught(x207)));
				{
				}
			}
		}
		return out_198;
	}
	static Object happened210_33(S3 e, Object p0, Object p1, int p2) {
		final Rt rt = e.rt;
		double t936 = 0;
		Object f_213 = p0;
		Object title_214 = p1;
		int n_215 = p2;
		Object L_216 = Rt.arr();
		{
			Object i_218 = rt.len(rt.get(e.S_11, "log"));
			for (; (Rt.truthy(Rt.last(i_218 = Rt.box((t936 = Rt.n(i_218)) - 1), t936)) && (rt.nlen(L_216) < (double) (n_215))); ) {
				if (Rt.truthy(rt.call(f_213, rt.at(rt.get(e.S_11, "log"), i_218)))) {
					Rt.drop(rt.m_push(L_216, ev155_27(e, rt.at(rt.get(e.S_11, "log"), i_218))));
				}
			}
		}
		return (Rt.truthy(rt.len(L_216)) ? rt.more(new Arr(Rt.many(h159_28(e, title_214)), 1), L_216) : Rt.arr());
	}
	static Object feel219_34(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object v_222 = p0;
		return ((Rt.n(v_222) > 75.0) ? "well loved" : ((Rt.n(v_222) > 58.0) ? "liked" : ((Rt.n(v_222) > 42.0) ? "put up with" : ((Rt.n(v_222) > 28.0) ? "grumbled about" : "close to being thrown out"))));
	}
	static Object mood223_35(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object v_226 = p0;
		return ((Rt.n(v_226) > 75.0) ? "happy to belong" : ((Rt.n(v_226) > 50.0) ? "fine with it" : ((Rt.n(v_226) > 30.0) ? "restless" : "thinking of leaving")));
	}
	static Object job227_36(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object q_230 = p0;
		Object t_231 = rt.at(rt.get(e.S_11, "towns"), rt.get(q_230, "town"));
		Object a_232 = rt.callM(e.Sim_6, "age", q_230);
		if (Rt.same(rt.get(t_231, "ld"), rt.get(q_230, "id"))) {
			return Rt.cat(cap82_18(e, rt.at(rt.at(rt.get(e.Sim_6, "GOV"), rt.get(t_231, "gov")), 2)), " of ", rt.get(t_231, "n"), ", ", feel219_34(e, rt.get(t_231, "ap")));
		}
		if (Rt.truthy(rt.get(q_230, "j"))) {
			return Rt.cat(cap82_18(e, rt.get(rt.at(rt.get(e.Sim_6, "JOBS"), rt.get(q_230, "j")), "n")), ", ", ((Rt.n(rt.get(q_230, "sk")) > 0.75) ? "very good at it" : ((Rt.n(rt.get(q_230, "sk")) > 0.45) ? "good at it" : ((Rt.n(rt.get(q_230, "sk")) > 0.3) ? "getting there" : "not very good yet"))), ((Rt.truthy(rt.get(q_230, "boss")) && Rt.truthy(rt.callM(e.Sim_6, "name", rt.get(q_230, "boss")))) ? Rt.cat(". Hired by ", P121_22(e, rt.get(q_230, "boss"))) : ""));
		}
		return ((Rt.n(a_232) < 14.0) ? "Being a child" : ((Rt.n(a_232) > 68.0) ? "Resting, mostly" : "Farming"));
	}
	static Object prow233_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object q_236 = p0;
		return Rt.ob(H937, "row", "p", rt.get(q_236, "id"), rt.get(rt.at(rt.get(e.S_11, "clans"), rt.get(q_236, "clan")), "col"), nm103_20(e, rt.get(q_236, "id")), (Rt.truthy(rt.get(q_236, "note")) ? cap82_18(e, rt.m_replace(Rt.str(rt.get(q_236, "note")), rt.pattern(R4, "^who ", ""), "")) : cap82_18(e, rt.at(rt.get(e.Sim_6, "GOALS"), rt.get(q_236, "g")))), Rt.str(Rt.box(Math.floor(Rt.n(rt.callM(e.Sim_6, "age", q_236))))));
	}
	static Object crow237_38(S3 e, Object p0) {
		final Rt rt = e.rt;
		S239 s239 = new S239(e);
		s239.c_240 = p0;
		Object L_241 = rt.m_filter(rt.get(e.S_11, "tl"), new Fn(s239, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous242_38((S239) f, a))));
		return Rt.ob(H937, "row", "c", rt.get(s239.c_240, "id"), rt.get(s239.c_240, "col"), rt.get(s239.c_240, "n"), rt.m_join(rt.m_map(L_241, new Fn(s239, "anonymous", 1, (f, n, a, b, c, r) -> anonymous246_38((S239) f, a))), ", "), Rt.str(rt.m_reduce(L_241, new Fn(s239, "anonymous", 2, (f, n, a, b, c, r) -> anonymous250_38((S239) f, a, b)), Rt.box(0))));
	}
	static boolean anonymous242_38(S239 e, Object p0) {
		final Rt rt = e.rt;
		Object t_245 = p0;
		return Rt.same(rt.get(t_245, "clan"), rt.get(e.c_240, "id"));
	}
	static Object anonymous246_38(S239 e, Object p0) {
		final Rt rt = e.rt;
		Object t_249 = p0;
		return rt.get(t_249, "n");
	}
	static Object anonymous250_38(S239 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_253 = p0;
		Object t_254 = p1;
		return Rt.add(a_253, rt.get(t_254, "pop"));
	}
	static Object frow255_39(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object f_258 = p0;
		return Rt.ob(H937, "row", "f", rt.get(f_258, "id"), rt.get(f_258, "col"), rt.get(f_258, "n"), cap82_18(e, rt.get(f_258, "creed")), (Rt.truthy(rt.get(f_258, "c")) ? Rt.str(rt.get(f_258, "c")) : "gone"));
	}
	static Object words259_42(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_262 = p0;
		Object o_263 = Rt.ob();
		for (It i264 = rt.iter(rt.m_split(rt.m_toLowerCase(plain147_25(e, t_262)), rt.pattern(R5, "[^a-z\\u00c0-\\u024f]+", ""))); i264.next(); ) {
			Object w_265 = i264.v;
			if ((rt.nlen(w_265) > 3.0)) {
				Rt.drop(rt.nput(o_263, w_265, (double) (1)));
			}
		}
		return o_263;
	}
	static Object lifeOf266_43(S3 e, double p0, Object p1) {
		final Rt rt = e.rt;
		Object t940 = Rt.U;
		S268 s268 = new S268(e);
		double id_269 = p0;
		Object bio_270 = p1;
		s268.by_271 = Rt.ob();
		s268.used_272 = Rt.ob();
		for (It i273 = rt.iter(rt.get(e.S_11, "log")); i273.next(); ) {
			Object e_274 = i273.v;
			if (((Rt.truthy(rt.get(e_274, "P")) && (rt.m_indexOf(rt.get(e_274, "P"), Rt.box(id_269)) >= 0.0)) && hasWhy151_26(e, e_274))) {
				Rt.drop(rt.m_push(rt.put(s268.by_271, rt.get(e_274, "y"), (Rt.truthy((t940 = rt.at(s268.by_271, rt.get(e_274, "y")))) ? t940 : Rt.arr())), e_274));
			}
		}
		return rt.m_map(bio_270, new Fn(s268, "anonymous", 1, (f, n, a, b, c, r) -> anonymous275_45((S268) f, a)));
	}
	static Object anonymous275_45(S268 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object b_278 = p0;
		Object o_279 = Rt.ob(H941, rt.at(b_278, 0), cap82_18(u3, rt.at(b_278, 1)), Rt.box(1));
		Object best_280 = (Object) null;
		int bs_281 = 0;
		if (Rt.truthy(rt.at(e.by_271, rt.at(b_278, 0)))) {
			{
				Object w_283 = words259_42(u3, rt.at(b_278, 1));
				for (It i284 = rt.iter(rt.at(e.by_271, rt.at(b_278, 0))); i284.next(); ) {
					Object e_285 = i284.v;
					{
						if (Rt.truthy(rt.at(e.used_272, rt.get(e_285, "id")))) {
							continue;
						}
						int n_287 = 0;
						{
							final Object o288 = words259_42(u3, rt.get(e_285, "t"));
							for (String i288 : rt.keysIn(o288)) {
								if (!rt.still(o288, i288)) continue;
								Object x_289 = i288;
								if (Rt.truthy(rt.at(w_283, x_289))) {
									Rt.drop((n_287++));
								}
							}
						}
						if (((double) (n_287) > (double) (bs_281))) {
							{
								bs_281 = n_287;
								best_280 = e_285;
							}
						}
					}
				}
			}
		}
		if (Rt.truthy(best_280)) {
			{
				Rt.drop(rt.nput(e.used_272, rt.get(best_280, "id"), (double) (1)));
				Rt.drop(rt.set(o_279, "id", rt.get(best_280, "id")));
				Rt.drop(rt.set(o_279, "by", rt.get(best_280, "by")));
				Rt.drop(rt.set(o_279, "w", rt.get(best_280, "w")));
				Rt.drop(rt.set(o_279, "x", rt.get(best_280, "x")));
				Rt.drop(rt.set(o_279, "z", rt.get(best_280, "z")));
			}
		}
		return ev155_27(u3, o_279);
	}
	static Object person292296_49(S294 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		e.q_297 = rt.m_get(rt.callM(u3.Sim_6, "idx"), Rt.box(e.id_295));
		Object d_298 = rt.at(rt.get(u3.S_11, "dead"), e.id_295);
		if ((!(Rt.truthy(e.q_297)) && !(Rt.truthy(d_298)))) {
			return Rt.ob(H942, "Forgotten", "", Rt.arr(p163_28(u3, "Nobody remembers this person any more.", Rt.U)));
		}
		if (!(Rt.truthy(e.q_297))) {
			{
				Object kids_304 = rt.m_concat(rt.m_map(rt.m_filter(rt.from(rt.m_values(rt.callM(u3.Sim_6, "idx"))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous305_50((S294) f, a)))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous309_50((S294) f, a))), rt.m_map(rt.m_filter(rt.keys(rt.get(u3.S_11, "dead")), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous313_50((S294) f, a)))), rt.glob("Number")));
				return Rt.ob(H942, nm103_20(u3, Rt.box(e.id_295)), (Rt.truthy(rt.get(d_298, "away")) ? Rt.cat("Went out in year ", Rt.str((Math.floor((Rt.n(rt.get(d_298, "d")) / 12.0)) + (double) (1))), " and has not come back yet") : Rt.cat("Year ", Rt.str(Math.max(1.0, (Math.floor((Rt.n(rt.get(d_298, "b")) / 12.0)) + (double) (1)))), " to ", Rt.str((Math.floor((Rt.n(rt.get(d_298, "d")) / 12.0)) + (double) (1))))), rt.more(rt.more(new Arr(Rt.many(p163_28(u3, Rt.cat("Of the ", C129_23(u3, rt.get(d_298, "c")), ".", ((Rt.n(rt.get(d_298, "b")) < 0.0) ? " Arrived grown up." : ""), (Rt.truthy(rt.get(d_298, "note")) ? Rt.cat(" Remembered as ", rt.m_replace(Rt.str(rt.get(d_298, "note")), rt.pattern(R6, "^who", ""), "the one who"), ".") : "")), Rt.U)), 1), dl185_30(u3, rt.more(new Arr(Rt.many(Rt.arr("Parents", rt.m_join(rt.m_map(rt.m_filter(Rt.arr(rt.get(d_298, "mo"), rt.get(d_298, "fa")), rt.glob("Boolean")), u3.P_17), " and ")), Rt.arr("Children", rt.m_join(rt.m_map(rt.m_slice(kids_304, Rt.box(0), Rt.box(9)), u3.P_17), ", "))), 2), rows193_32(u3, "person", rt.assign(Rt.ob(), d_298, Rt.ob(H944, Rt.box(e.id_295), (Rt.isArray(rt.get(d_298, "away")) ? rt.get(d_298, "away") : Rt.U))))))), ((Rt.truthy(rt.get(d_298, "bio")) && Rt.truthy(rt.len(rt.get(d_298, "bio")))) ? rt.more(new Arr(Rt.many(h159_28(u3, "Life")), 1), rt.m_slice(lifeOf266_43(u3, e.id_295, rt.get(d_298, "bio")), Rt.box(0), Rt.box(20))) : Rt.arr())));
			}
		}
		e.tr_299 = rt.m_map(rt.m_filter(rt.keys(rt.get(u3.Sim_6, "TRAITS")), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous317_52((S294) f, a)))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous321_52((S294) f, a)));
		e.o_300 = Rt.arr();
		{
			double i_326 = 0.0;
			for (; (i_326 < rt.nlen(rt.get(e.q_297, "op"))); Rt.drop((i_326 = (i_326 + (double) (2))))) {
				if (Rt.truthy(rt.m_has(rt.callM(u3.Sim_6, "idx"), rt.at(rt.get(e.q_297, "op"), i_326)))) {
					Rt.drop(rt.m_push(e.o_300, Rt.arr(rt.at(rt.get(e.q_297, "op"), i_326), rt.at(rt.get(e.q_297, "op"), (i_326 + (double) (1))))));
				}
			}
		}
		Rt.drop(rt.m_sort(e.o_300, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous327_52((S294) f, a, b)))));
		e.it_301 = rt.m_filter(rt.get(u3.S_11, "items"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous332_52((S294) f, a))));
		return Rt.GO;
	}
	static Object person292302_53(S294 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		return Rt.ob(H942, nm103_20(u3, Rt.box(e.id_295)), Rt.cat(Rt.str(Math.floor(Rt.n(rt.callM(u3.Sim_6, "age", e.q_297)))), " years old, ", rt.get(rt.at(rt.get(u3.S_11, "towns"), rt.get(e.q_297, "town")), "n")), rt.more(rt.plus(rt.more(new Arr(Rt.many(p163_28(u3, Rt.cat((Rt.truthy(rt.len(e.tr_299)) ? Rt.cat(cap82_18(u3, rt.m_join(e.tr_299, ", ")), ". ") : "Even-tempered. "), cap82_18(u3, rt.at(rt.get(u3.Sim_6, "GOALS"), rt.get(e.q_297, "g"))), (Rt.truthy(rt.get(e.q_297, "gd")) ? ", and managed it" : ""), "."), Rt.U), bar168_28(u3, Rt.arr(btn172_28(u3, "Follow", "follow", Rt.box(e.id_295), Rt.U)))), 2), dl185_30(u3, rt.more(new Arr(Rt.many(Rt.arr("Home", T125_23(u3, rt.get(e.q_297, "town"))), Rt.arr("Work", job227_36(u3, e.q_297)), Rt.arr("Clan", C129_23(u3, rt.get(e.q_297, "clan"))), Rt.arr("Partner", P121_22(u3, rt.get(e.q_297, "sp"))), Rt.arr("Parents", rt.m_join(rt.m_map(rt.m_filter(Rt.arr(rt.get(e.q_297, "mo"), rt.get(e.q_297, "fa")), rt.glob("Boolean")), u3.P_17), " and ")), Rt.arr("Children", rt.m_join(rt.m_map(rt.get(e.q_297, "kids"), u3.P_17), ", ")), Rt.arr("Likes", rt.m_join(rt.m_map(rt.m_slice(rt.m_filter(e.o_300, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous336_54((S294) f, a)))), Rt.box(0), Rt.box(4)), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous340_54((S294) f, a))), ", ")), Rt.arr("Can't stand", rt.m_join(rt.m_map(rt.m_slice(rt.m_filter(e.o_300, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous344_54((S294) f, a)))), Rt.box((-3))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous348_54((S294) f, a))), ", ")), Rt.arr("Believes in", F133_23(u3, rt.get(e.q_297, "f"))), Rt.arr("Can make", (Rt.truthy(rt.get(e.q_297, "k")) ? Rt.cat(rt.at(rt.get(u3.Sim_6, "TOOLS"), rt.get(e.q_297, "k")), " tools") : "very little")), Rt.arr("Taste", ((Rt.truthy(rt.get(e.q_297, "ta")) && Rt.truthy(rt.get(rt.get(e.q_297, "ta"), "m"))) ? Rt.cat(rt.get(rt.get(e.q_297, "ta"), "m"), " houses") : "")), Rt.arr("Carries", rt.m_join(rt.m_map(e.it_301, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous352_54((S294) f, a))), "; "))), 12), rows193_32(u3, "person", e.q_297)))), h159_28(u3, "Life so far")), rt.m_slice(rt.m_reverse(lifeOf266_43(u3, e.id_295, rt.get(e.q_297, "bio"))), Rt.box(0), Rt.box(14))));
	}
	static Object person292_48(S3 e, double p0) {
		final Rt rt = e.rt;
		S294 s294 = new S294(e);
		s294.id_295 = p0;
		Object q296 = person292296_49(s294);
		if (q296 != Rt.GO) return q296;
		Object q302 = person292302_53(s294);
		if (q302 != Rt.GO) return q302;
		return Rt.U;
	}
	static boolean anonymous305_50(S294 e, Object p0) {
		final Rt rt = e.rt;
		Object k_308 = p0;
		return (Rt.same(rt.get(k_308, "mo"), e.id_295) || Rt.same(rt.get(k_308, "fa"), e.id_295));
	}
	static Object anonymous309_50(S294 e, Object p0) {
		final Rt rt = e.rt;
		Object k_312 = p0;
		return rt.get(k_312, "id");
	}
	static boolean anonymous313_50(S294 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object i_316 = p0;
		return (Rt.same(rt.get(rt.at(rt.get(u3.S_11, "dead"), i_316), "mo"), e.id_295) || Rt.same(rt.get(rt.at(rt.get(u3.S_11, "dead"), i_316), "fa"), e.id_295));
	}
	static boolean anonymous317_52(S294 e, Object p0) {
		final Rt rt = e.rt;
		Object k_320 = p0;
		return ((rt.nat(rt.get(e.q_297, "tr"), k_320) < 0.3) || (rt.nat(rt.get(e.q_297, "tr"), k_320) > 0.68));
	}
	static Object anonymous321_52(S294 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object k_324 = p0;
		return rt.at(rt.at(rt.get(u3.Sim_6, "TRAITS"), k_324), ((rt.nat(rt.get(e.q_297, "tr"), k_324) > 0.5) ? 1 : 0));
	}
	static double anonymous327_52(S294 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_330 = p0;
		Object b_331 = p1;
		return (rt.nat(b_331, 1) - rt.nat(a_330, 1));
	}
	static boolean anonymous332_52(S294 e, Object p0) {
		final Rt rt = e.rt;
		Object i_335 = p0;
		return Rt.same(rt.get(i_335, "h"), e.id_295);
	}
	static boolean anonymous336_54(S294 e, Object p0) {
		final Rt rt = e.rt;
		Object x_339 = p0;
		return ((rt.nat(x_339, 1) > 25.0) && !Rt.same(rt.at(x_339, 0), rt.get(e.q_297, "sp")));
	}
	static Object anonymous340_54(S294 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object x_343 = p0;
		return P121_22(u3, rt.at(x_343, 0));
	}
	static boolean anonymous344_54(S294 e, Object p0) {
		final Rt rt = e.rt;
		Object x_347 = p0;
		return (rt.nat(x_347, 1) < (double) ((-30)));
	}
	static Object anonymous348_54(S294 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object x_351 = p0;
		return P121_22(u3, rt.at(x_351, 0));
	}
	static Object anonymous352_54(S294 e, Object p0) {
		final Rt rt = e.rt;
		Object i_355 = p0;
		return Rt.cat(rt.get(i_355, "name"), " (made by ", rt.get(i_355, "by"), ", year ", rt.get(i_355, "y"), ")");
	}
	static Object town356_56(S3 e, double p0) {
		final Rt rt = e.rt;
		S358 s358 = new S358(e);
		s358.id_359 = p0;
		s358.t_360 = rt.at(rt.get(e.S_11, "towns"), s358.id_359);
		if (!(Rt.truthy(s358.t_360))) {
			return Rt.ob(H942, "Forgotten", "", Rt.arr(p163_28(e, "There was a town here once, or perhaps there was not.", Rt.U)));
		}
		Object c_361 = rt.at(rt.get(e.S_11, "clans"), rt.get(s358.t_360, "clan"));
		Object here_362 = new Fn(s358, "here", 1, (f, n, a, b, c, r) -> here367_57((S358) f, a));
		if (Rt.truthy(rt.get(s358.t_360, "end"))) {
			return Rt.ob(H942, rt.get(s358.t_360, "n"), Rt.cat("Abandoned in year ", rt.get(s358.t_360, "end")), rt.more(rt.more(new Arr(Rt.many(p163_28(e, Rt.cat(rt.m_replace(nS90_18(e, rt.get(s358.t_360, "peak"), "person"), "persons", "people"), " lived there at its height."), Rt.U)), 1), dl185_30(e, rows193_32(e, "town", s358.t_360))), happened210_33(e, here_362, "What happened here", 20)));
		}
		s358.R_363 = rt.m_sort(rt.m_filter(rt.get(e.S_11, "people"), new Fn(s358, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous371_59((S358) f, a)))), new Fn(s358, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous375_59((S358) f, a, b))));
		Object tr_364 = deals510_81(e, s358.t_360);
		Object J_365 = rt.m_filter(rt.m_map(rt.keys(rt.get(e.Sim_6, "JOBS")), new Fn(s358, "anonymous", 1, (f, n, a, b, c, r) -> anonymous380_59((S358) f, a))), new Fn(s358, "anonymous", 1, (f, n, a, b, c, r) -> anonymous388_59((S358) f, a)));
		Object laws_366 = rt.m_filter((Rt.isArray(rt.get(s358.t_360, "laws2")) ? rt.get(s358.t_360, "laws2") : Rt.arr()), new Fn(s358, "anonymous", 1, (f, n, a, b, c, r) -> anonymous392_59((S358) f, a)));
		return Rt.ob(H942, rt.get(s358.t_360, "n"), Rt.cat(rt.m_replace(nS90_18(e, rt.get(s358.t_360, "pop"), "person"), "persons", "people"), ", founded in year ", rt.get(s358.t_360, "y0")), rt.more(rt.plus(rt.more(rt.more(rt.more(rt.more(rt.more(rt.more(rt.more(rt.more(rt.plus(rt.more(Rt.arr(), ((Rt.n(rt.get(s358.t_360, "hungry")) > 1.0) ? Rt.arr(p163_28(e, "They are going hungry.", Rt.U)) : Rt.arr())), bar168_28(e, Rt.arr(btn172_28(e, "Go there", "go", Rt.cat(rt.get(s358.t_360, "x"), " ", rt.get(s358.t_360, "y")), Rt.U)))), prayerRows534_83(e, rt.get(s358.t_360, "id"))), dl185_30(e, rt.more(new Arr(Rt.many(Rt.arr("Run by", (Rt.truthy(rt.get(s358.t_360, "gov")) ? rt.at(rt.at(rt.get(e.Sim_6, "GOV"), rt.get(s358.t_360, "gov")), 0) : "")), Rt.arr("Leader", (Rt.truthy(rt.get(s358.t_360, "ld")) ? P121_22(e, rt.get(s358.t_360, "ld")) : "nobody")), Rt.arr("Clan", Rt.cat(C129_23(e, rt.get(c_361, "id")), (Rt.same(rt.get(c_361, "seat"), s358.id_359) ? ", who decide things here" : ""))), Rt.arr("Tools", rt.at(rt.get(e.Sim_6, "TOOLS"), rt.get(s358.t_360, "tool"))), Rt.arr("Mostly believes", F133_23(e, rt.get(s358.t_360, "f"))), Rt.arr("Food", (Rt.truthy(rt.get(s358.t_360, "pop")) ? Rt.cat(rt.callM(Rt.box((((Rt.n(rt.get(s358.t_360, "food")) / Rt.n(rt.get(s358.t_360, "pop"))) / 0.85) * 12.0)), "toFixed", Rt.box(0)), " months in store") : "")), Rt.arr("Stores", rt.m_join(rt.m_map(Rt.arr("wood", "stone", "iron", "diamond"), new Fn(s358, "anonymous", 1, (f, n, a, b, c, r) -> anonymous396_61((S358) f, a))), ", ")), Rt.arr("Trades with", rt.m_join(rt.m_map(tr_364, new Fn(s358, "anonymous", 1, (f, n, a, b, c, r) -> anonymous400_61((S358) f, a))), ", "))), 8), rows193_32(e, "town", s358.t_360)))), (Rt.truthy(rt.get(s358.t_360, "ld")) ? Rt.arr(mt179_29(e, "The leader is", rt.get(s358.t_360, "ap"), feel219_34(e, rt.get(s358.t_360, "ap")))) : Rt.arr())), ((!Rt.same(rt.get(c_361, "seat"), s358.id_359) && (rt.get(s358.t_360, "loy") != Rt.U)) ? Rt.arr(mt179_29(e, Rt.cat("About the ", rt.get(c_361, "n"), ", they are"), rt.get(s358.t_360, "loy"), mood223_35(e, rt.get(s358.t_360, "loy")))) : Rt.arr())), ((Rt.n(rt.get(s358.t_360, "gini")) > 0.02) ? Rt.arr(mt179_29(e, "Wealth is", Rt.box((100.0 - Math.min(100.0, (Rt.n(rt.get(s358.t_360, "gini")) * 150.0)))), ((Rt.n(rt.get(s358.t_360, "gini")) > 0.46) ? "mostly in a few hands" : ((Rt.n(rt.get(s358.t_360, "gini")) > 0.33) ? "uneven" : "shared fairly evenly")))) : Rt.arr())), (Rt.truthy(rt.len(laws_366)) ? rt.more(new Arr(Rt.many(h159_28(e, "Odd laws")), 1), rt.m_map(rt.m_reverse(rt.m_slice(laws_366, Rt.box((-6)))), new Fn(s358, "anonymous", 1, (f, n, a, b, c, r) -> anonymous404_63((S358) f, a)))) : Rt.arr())), happened210_33(e, here_362, "What happened here", 10)), (Rt.truthy(rt.len(J_365)) ? rt.plus(rt.more(new Arr(Rt.many(h159_28(e, "Jobs")), 1), dl185_30(e, rt.m_map(J_365, new Fn(s358, "anonymous", 1, (f, n, a, b, c, r) -> anonymous408_63((S358) f, a))))), p163_28(e, "Everyone else farms.", Rt.box(1))) : Rt.arr())), h159_28(e, "Who lives here")), rt.m_map(rt.m_slice(s358.R_363, Rt.box(0), Rt.box(30)), e.prow_38)));
	}
	static Object here367_57(S358 e, Object p0) {
		final Rt rt = e.rt;
		Object t949 = Rt.U;
		Object e_370 = p0;
		return (Rt.truthy((t949 = rt.get(e_370, "T"))) ? Rt.box((rt.m_indexOf(rt.get(e_370, "T"), Rt.box(e.id_359)) >= 0.0)) : t949);
	}
	static boolean anonymous371_59(S358 e, Object p0) {
		final Rt rt = e.rt;
		Object q_374 = p0;
		return Rt.same(rt.get(q_374, "town"), e.id_359);
	}
	static double anonymous375_59(S358 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t950 = 0;
		Object a_378 = p0;
		Object b_379 = p1;
		return (Rt.truthy((t950 = ((double) ((Rt.truthy(rt.get(b_379, "note")) ? 1 : 0)) - (double) ((Rt.truthy(rt.get(a_378, "note")) ? 1 : 0))))) ? t950 : (Rt.n(rt.get(a_378, "b")) - Rt.n(rt.get(b_379, "b"))));
	}
	static Object anonymous380_59(S358 e, Object p0) {
		final Rt rt = e.rt;
		S382 s382 = new S382(e);
		s382.k_383 = p0;
		return Rt.arr(s382.k_383, rt.m_filter(e.R_363, new Fn(s382, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous384_59((S382) f, a)))));
	}
	static boolean anonymous384_59(S382 e, Object p0) {
		final Rt rt = e.rt;
		Object q_387 = p0;
		return Rt.same(rt.get(q_387, "j"), e.k_383);
	}
	static Object anonymous388_59(S358 e, Object p0) {
		final Rt rt = e.rt;
		Object x_391 = p0;
		return rt.len(rt.at(x_391, 1));
	}
	static Object anonymous392_59(S358 e, Object p0) {
		final Rt rt = e.rt;
		Object t951 = Rt.U; Object t952 = Rt.U;
		Object l_395 = p0;
		return (Rt.truthy((t951 = l_395)) ? (Rt.truthy((t952 = rt.get(l_395, "text"))) ? t952 : Rt.box(Rt.is(Rt.typeof(l_395), "string"))) : t951);
	}
	static Object anonymous396_61(S358 e, Object p0) {
		final Rt rt = e.rt;
		Object g_399 = p0;
		return Rt.cat(Rt.str(Math.floor(rt.nat(e.t_360, g_399))), " ", g_399);
	}
	static Object anonymous400_61(S358 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object x_403 = p0;
		return Rt.cat(T125_23(u3, rt.get(rt.at(x_403, 0), "id")), (Rt.truthy(rt.get(rt.at(x_403, 1), "ban")) ? " (stopped)" : ""));
	}
	static Object anonymous404_63(S358 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t953 = Rt.U;
		Object l_407 = p0;
		return p163_28(u3, rich137_24(u3, (Rt.truthy((t953 = rt.get(l_407, "text"))) ? t953 : l_407)), Rt.U);
	}
	static Object anonymous408_63(S358 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t954 = Rt.U; Object t955 = Rt.U;
		Object k_411 = Rt.U;
		Object L_412 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t954 = rt.row(p0)), (k_411 = rt.at(t954, 0))), (L_412 = rt.at(t954, 1))), t954));
		return Rt.arr(cap82_18(u3, rt.get(rt.at(rt.get(u3.Sim_6, "JOBS"), k_411), "n")), rt.m_join(rt.m_map(L_412, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous413_63((S358) f, a))), ", "));
	}
	static Object anonymous413_63(S358 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object q_416 = p0;
		return P121_22(u3, rt.get(q_416, "id"));
	}
	static Object clan417_64(S3 e, double p0) {
		final Rt rt = e.rt;
		S419 s419 = new S419(e);
		s419.id_420 = p0;
		s419.c_421 = rt.at(rt.get(e.S_11, "clans"), s419.id_420);
		if (!(Rt.truthy(s419.c_421))) {
			return Rt.ob(H942, "Forgotten", "", Rt.arr());
		}
		Object L_422 = rt.m_filter(rt.get(e.S_11, "tl"), new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous425_65((S419) f, a))));
		Object rl_423 = rt.m_sort(rt.m_filter(rt.m_map(rt.m_filter(rt.keys(rt.get(e.S_11, "rel")), new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous429_65((S419) f, a)))), new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> anonymous433_65((S419) f, a))), new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> anonymous441_65((S419) f, a))), new Fn(s419, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous445_65((S419) f, a, b))));
		return Rt.ob(H942, Rt.cat("The ", rt.get(s419.c_421, "n")), Rt.cat("Since year ", rt.get(s419.c_421, "y"), (Rt.truthy(rt.get(s419.c_421, "end")) ? Rt.cat(", gone since year ", rt.get(s419.c_421, "end")) : "")), rt.more(rt.more(rt.more(rt.more(rt.more(rt.more(Rt.arr(), ((Rt.truthy(rt.get(s419.c_421, "from")) && Rt.truthy(rt.at(rt.get(e.S_11, "clans"), rt.get(s419.c_421, "from")))) ? Rt.arr(p163_28(e, Rt.cat("They split from the ", C129_23(e, rt.get(s419.c_421, "from")), "."), Rt.U)) : Rt.arr())), dl185_30(e, rt.more(new Arr(Rt.many(Rt.arr("Speaks for them", P121_22(e, rt.get(s419.c_421, "lead"))), Rt.arr("Decided in", ((!(Rt.truthy(rt.get(s419.c_421, "end"))) && Rt.truthy(rt.get(s419.c_421, "seat"))) ? T125_23(e, rt.get(s419.c_421, "seat")) : "")), Rt.arr("Towns", rt.m_join(rt.m_map(L_422, new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> anonymous454_66((S419) f, a))), ", "))), 3), rows193_32(e, "clan", s419.c_421)))), ((rt.nlen(L_422) > 1.0) ? rt.more(new Arr(Rt.many(h159_28(e, "Do the towns want to stay?")), 1), rt.m_map(rt.m_filter(L_422, new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous458_67((S419) f, a)))), new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> anonymous462_67((S419) f, a)))) : Rt.arr())), taleList555_85(e, s419.id_420)), (Rt.truthy(rt.len(rl_423)) ? rt.more(new Arr(Rt.many(h159_28(e, "Neighbours")), 1), rt.m_map(rl_423, new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> anonymous466_67((S419) f, a)))) : Rt.arr())), happened210_33(e, new Fn(s419, "anonymous", 1, (f, n, a, b, c, r) -> anonymous471_67((S419) f, a)), "What happened to them", 25)));
	}
	static boolean anonymous425_65(S419 e, Object p0) {
		final Rt rt = e.rt;
		Object t_428 = p0;
		return Rt.same(rt.get(t_428, "clan"), e.id_420);
	}
	static boolean anonymous429_65(S419 e, Object p0) {
		final Rt rt = e.rt;
		Object k_432 = p0;
		return (rt.m_indexOf(rt.m_map(rt.m_split(k_432, "|"), rt.glob("Number")), Rt.box(e.id_420)) >= 0.0);
	}
	static Object anonymous433_65(S419 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object k_436 = p0;
		return Rt.arr(rt.at(rt.get(u3.S_11, "clans"), rt.m_find(rt.m_map(rt.m_split(k_436, "|"), rt.glob("Number")), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous437_65((S419) f, a))))), rt.at(rt.get(u3.S_11, "rel"), k_436));
	}
	static boolean anonymous437_65(S419 e, Object p0) {
		final Rt rt = e.rt;
		Object x_440 = p0;
		return !Rt.same(x_440, e.id_420);
	}
	static Object anonymous441_65(S419 e, Object p0) {
		final Rt rt = e.rt;
		Object t958 = Rt.U;
		Object x_444 = p0;
		return (Rt.truthy((t958 = rt.at(x_444, 0))) ? Rt.box(!(Rt.truthy(rt.get(rt.at(x_444, 0), "end")))) : t958);
	}
	static double anonymous445_65(S419 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_448 = p0;
		Object b_449 = p1;
		return (Rt.n(rt.get(rt.at(b_449, 1), "v")) - Rt.n(rt.get(rt.at(a_448, 1), "v")));
	}
	static Object w450_65(S419 e, Object p0) {
		final Rt rt = e.rt;
		Object r_453 = p0;
		return (Rt.truthy(rt.get(r_453, "ally")) ? "sworn friends" : (Rt.truthy(rt.get(r_453, "ban")) ? "not speaking" : ((Rt.n(rt.get(r_453, "v")) > 25.0) ? "friendly" : ((Rt.n(rt.get(r_453, "v")) < (double) ((-18))) ? "tense" : "polite"))));
	}
	static Object anonymous454_66(S419 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t_457 = p0;
		return T125_23(u3, rt.get(t_457, "id"));
	}
	static boolean anonymous458_67(S419 e, Object p0) {
		final Rt rt = e.rt;
		Object t_461 = p0;
		return !Rt.same(rt.get(t_461, "id"), rt.get(e.c_421, "seat"));
	}
	static Object anonymous462_67(S419 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t_465 = p0;
		return mt179_29(u3, T125_23(u3, rt.get(t_465, "id")), ((rt.get(t_465, "loy") == Rt.U) ? Rt.box(65) : rt.get(t_465, "loy")), mood223_35(u3, ((rt.get(t_465, "loy") == Rt.U) ? Rt.box(65) : rt.get(t_465, "loy"))));
	}
	static Object anonymous466_67(S419 e, Object p0) {
		final Rt rt = e.rt;
		Object t959 = Rt.U; Object t960 = Rt.U;
		Object o_469 = Rt.U;
		Object r_470 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t959 = rt.row(p0)), (o_469 = rt.at(t959, 0))), (r_470 = rt.at(t959, 1))), t959));
		return Rt.ob(H937, "row", "c", rt.get(o_469, "id"), rt.get(o_469, "col"), rt.get(o_469, "n"), "", w450_65(e, r_470));
	}
	static Object anonymous471_67(S419 e, Object p0) {
		final Rt rt = e.rt;
		Object t962 = Rt.U; Object t963 = Rt.U;
		Object e_474 = p0;
		return (Rt.truthy((t963 = (Rt.truthy((t962 = rt.get(e_474, "C"))) ? Rt.box((rt.m_indexOf(rt.get(e_474, "C"), Rt.box(e.id_420)) >= 0.0)) : t962))) ? t963 : Rt.box((rt.m_indexOf(Rt.str(rt.get(e_474, "t")), rt.get(e.c_421, "n")) >= 0.0)));
	}
	static Object faith475_68(S3 e, double p0) {
		final Rt rt = e.rt;
		Object t966 = Rt.U; Object t967 = Rt.U;
		double id_478 = p0;
		Object f_479 = rt.at(rt.get(e.S_11, "faiths"), id_478);
		if (!(Rt.truthy(f_479))) {
			return Rt.ob(H942, "Forgotten", "", Rt.arr());
		}
		return Rt.ob(H942, rt.get(f_479, "n"), Rt.cat(rt.get(f_479, "c"), " believers", (Rt.gt(rt.get(f_479, "max"), rt.get(f_479, "c")) ? Rt.cat(", once ", rt.get(f_479, "max")) : "")), rt.more(rt.more(new Arr(Rt.many(p163_28(e, Rt.cat("They say ", rt.get(f_479, "creed"), "."), Rt.U)), 1), dl185_30(e, Rt.arr(Rt.arr("Began", Rt.cat("year ", rt.get(f_479, "y"), ", with ", (Rt.truthy((t966 = P121_22(e, rt.get(f_479, "bi")))) ? t966 : rt.get(f_479, "by")))), Rt.arr("Because", rich137_24(e, (Rt.truthy((t967 = rt.get(f_479, "why"))) ? t967 : ""))), Rt.arr("Came from", ((Rt.truthy(rt.get(f_479, "from")) && Rt.truthy(rt.at(rt.get(e.S_11, "faiths"), rt.get(f_479, "from")))) ? F133_23(e, rt.get(f_479, "from")) : "")), Rt.arr("Rules", rt.m_join(rt.m_map(rt.get(f_479, "te"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous480_68((S3) f, a))), "\n"))))), ((Rt.n(rt.get(f_479, "at")) >= 0.0) ? Rt.arr(bar168_28(e, Rt.arr(btn172_28(e, "See where it began", "go", Rt.cat(Rt.str((Rt.n(rt.get(f_479, "at")) % Rt.n(e.W_7))), " ", Rt.str((double) ((Rt.i32((Rt.n(rt.get(f_479, "at")) / Rt.n(e.W_7))) | 0)))), Rt.U)))) : Rt.arr())));
	}
	static Object anonymous480_68(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_483 = p0;
		return cap82_18(e, rt.at(rt.get(e.Sim_6, "TENETS"), t_483));
	}
	static Object why484_71(S3 e, double p0) {
		final Rt rt = e.rt;
		Object t969 = Rt.U;
		S486 s486 = new S486(e);
		double id_487 = p0;
		Object e_488 = rt.callM(e.Sim_6, "event", Rt.box(id_487));
		Object b_489 = Rt.arr();
		s486.seen_490 = Rt.ob();
		if (!(Rt.truthy(e_488))) {
			return Rt.ob(H942, "Why did that happen?", "", Rt.arr(p163_28(e, "The rest is lost to time.", Rt.box(1))));
		}
		{
			int n_492 = 0;
			for (; ((double) (n_492) <= 6.0); Rt.drop((n_492++))) {
				{
					Rt.drop(rt.nput(s486.seen_490, rt.get(e_488, "id"), (double) (1)));
					Object all_494 = rt.m_filter((Rt.truthy((t969 = rt.get(e_488, "by"))) ? t969 : Rt.arr()), new Fn(s486, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous498_74((S486) f, a))));
					Object L_495 = rt.m_filter(rt.m_map(all_494, new Fn(s486, "anonymous", 1, (f, n, a, b, c, r) -> anonymous502_74((S486) f, a))), rt.glob("Boolean"));
					boolean stop_496 = ((n_492 == 6) || !(Rt.truthy(rt.len(L_495))));
					Object q_497 = ev155_27(e, e_488);
					Rt.drop(rt.set(q_497, "why", Rt.box(0)));
					Rt.drop(rt.set(q_497, "big", Rt.box((((n_492) != 0) ? 0 : 1))));
					if (((n_492) != 0)) {
						Rt.drop(rt.m_push(b_489, Rt.ob(H925, "arrow", "because")));
					}
					Rt.drop(rt.m_push(b_489, q_497));
					if (Rt.truthy(rt.get(e_488, "w"))) {
						Rt.drop(rt.m_push(b_489, p163_28(e, Rt.cat("What tipped it: ", rich137_24(e, rt.get(e_488, "w")), "."), Rt.box(1))));
					}
					if ((!(stop_496) && (rt.nlen(L_495) > 1.0))) {
						{
							Rt.drop(rt.m_push(b_489, p163_28(e, "More than one thing led here. The first is next. Also:", Rt.box(1))));
							for (It i507 = rt.iter(rt.m_slice(L_495, Rt.box(1))); i507.next(); ) {
								Object x_508 = i507.v;
								Rt.drop(rt.m_push(b_489, ev155_27(e, x_508)));
							}
						}
					}
					if (stop_496) {
						{
							if ((Rt.gt(rt.len(all_494), rt.len(L_495)) || ((Rt.truthy(rt.get(e_488, "by")) && Rt.truthy(rt.len(rt.get(e_488, "by")))) && !(Rt.truthy(rt.len(all_494)))))) {
								Rt.drop(rt.m_push(b_489, p163_28(e, "The rest is lost to time.", Rt.box(1))));
							} else {
								if (Rt.truthy(rt.len(L_495))) {
									Rt.drop(rt.m_push(b_489, bar168_28(e, Rt.arr(btn172_28(e, "It goes back further. Keep going", "open", Rt.cat("why ", rt.get(rt.at(L_495, 0), "id")), Rt.U)))));
								} else {
									if ((((n_492) != 0) || !(Rt.truthy(rt.get(e_488, "w"))))) {
										Rt.drop(rt.m_push(b_489, p163_28(e, "Nothing earlier explains it.", Rt.box(1))));
									}
								}
							}
							break;
						}
					}
					e_488 = rt.at(L_495, 0);
				}
			}
		}
		return Rt.ob(H942, "Why did that happen?", "Newest first", b_489);
	}
	static boolean anonymous498_74(S486 e, Object p0) {
		final Rt rt = e.rt;
		Object x_501 = p0;
		return !(Rt.truthy(rt.at(e.seen_490, x_501)));
	}
	static Object anonymous502_74(S486 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object x_505 = p0;
		return rt.callM(u3.Sim_6, "event", x_505);
	}
	static Object deals510_81(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_513 = p0;
		Object o_514 = Rt.arr();
		{
			final Object o515 = rt.get(e.S_11, "rt");
			for (String i515 : rt.keysIn(o515)) {
				if (!rt.still(o515, i515)) continue;
				Object k_516 = i515;
				{
					Object q_518 = rt.m_map(rt.m_split(k_516, "|"), rt.glob("Number"));
					if ((Rt.same(rt.at(q_518, 0), rt.get(t_513, "id")) || Rt.same(rt.at(q_518, 1), rt.get(t_513, "id")))) {
						{
							Object u_520 = rt.at(rt.get(e.S_11, "towns"), (Rt.same(rt.at(q_518, 0), rt.get(t_513, "id")) ? rt.at(q_518, 1) : rt.at(q_518, 0)));
							if ((Rt.truthy(u_520) && !(Rt.truthy(rt.get(u_520, "end"))))) {
								Rt.drop(rt.m_push(o_514, Rt.arr(u_520, rt.at(rt.get(e.S_11, "rt"), k_516))));
							}
						}
					}
				}
			}
		}
		return rt.m_sort(o_514, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous521_81((S3) f, a, b))));
	}
	static double anonymous521_81(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_524 = p0;
		Object y_525 = p1;
		return (Rt.n(rt.get(rt.at(y_525, 1), "v")) - Rt.n(rt.get(rt.at(x_524, 1), "v")));
	}
	static Object prayers526_82(S3 e) {
		final Rt rt = e.rt;
		Object t972 = Rt.U;
		Object L_529 = (Rt.truthy((t972 = rt.get(e.S_11, "gods"))) ? rt.get(rt.get(e.S_11, "gods"), "prayers") : t972);
		return (Rt.isArray(L_529) ? rt.m_filter(L_529, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous530_82((S3) f, a))) : Rt.arr());
	}
	static Object anonymous530_82(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t973 = Rt.U; Object t974 = Rt.U; Object t975 = Rt.U; Object t976 = Rt.U; Object t977 = Rt.U;
		Object q_533 = p0;
		return (Rt.truthy((t977 = (Rt.truthy((t976 = (Rt.truthy((t975 = (Rt.truthy((t974 = (Rt.truthy((t973 = q_533)) ? rt.get(q_533, "text") : t973))) ? Rt.box(Rt.is(rt.get(q_533, "state"), "open")) : t974))) ? rt.at(rt.get(e.S_11, "towns"), rt.get(q_533, "t")) : t975))) ? Rt.box(!(Rt.truthy(rt.get(rt.at(rt.get(e.S_11, "towns"), rt.get(q_533, "t")), "end")))) : t976))) ? Rt.box(!(Rt.lt(rt.get(q_533, "until"), rt.callM(e.Sim_6, "year")))) : t977);
	}
	static Object prayerRows534_83(S3 e, Object p0) {
		final Rt rt = e.rt;
		S536 s536 = new S536(e);
		s536.t_537 = p0;
		Object L_538 = rt.m_filter(prayers526_82(e), new Fn(s536, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous539_83((S536) f, a))));
		return (Rt.truthy(rt.len(L_538)) ? rt.more(new Arr(Rt.many(h159_28(e, ((rt.nlen(L_538) > 1.0) ? "They are asking for things" : "They are asking for something"))), 1), rt.m_map(rt.m_reverse(rt.m_slice(L_538, Rt.box((Rt.truthy(s536.t_537) ? (-4) : (-12))))), new Fn(s536, "anonymous", 1, (f, n, a, b, c, r) -> anonymous543_83((S536) f, a)))) : Rt.arr());
	}
	static boolean anonymous539_83(S536 e, Object p0) {
		final Rt rt = e.rt;
		Object q_542 = p0;
		return (!(Rt.truthy(e.t_537)) || Rt.same(rt.get(q_542, "t"), e.t_537));
	}
	static Object anonymous543_83(S536 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object q_546 = p0;
		return Rt.ob(H937, "row", "pray", rt.get(q_546, "id"), rt.get(rt.at(rt.get(u3.S_11, "clans"), rt.get(rt.at(rt.get(u3.S_11, "towns"), rt.get(q_546, "t")), "clan")), "col"), plain147_25(u3, rt.get(q_546, "text")), Rt.cat(rt.get(rt.at(rt.get(u3.S_11, "towns"), rt.get(q_546, "t")), "n"), (Rt.truthy(rt.get(q_546, "until")) ? Rt.cat(", until the end of year ", rt.get(q_546, "until")) : "")), "");
	}
	static Object tales547_84(S3 e) {
		final Rt rt = e.rt;
		Object t979 = Rt.U;
		Object L_550 = (Rt.truthy((t979 = rt.get(e.S_11, "society"))) ? rt.get(rt.get(e.S_11, "society"), "tales") : t979);
		return (Rt.isArray(L_550) ? rt.m_filter(L_550, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous551_84((S3) f, a))) : Rt.arr());
	}
	static Object anonymous551_84(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t980 = Rt.U;
		Object t_554 = p0;
		return (Rt.truthy((t980 = t_554)) ? rt.get(t_554, "textA") : t980);
	}
	static Object taleList555_85(S3 e, double p0) {
		final Rt rt = e.rt;
		Object t981 = Rt.U; Object t982 = Rt.U;
		S557 s557 = new S557(e);
		s557.c_558 = p0;
		Object L_559 = rt.m_reverse(rt.m_slice(rt.m_filter(tales547_84(e), new Fn(s557, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous561_85((S557) f, a)))), Rt.box((-8))));
		Object b_560 = Rt.arr();
		for (It i565 = rt.iter(L_559); i565.next(); ) {
			Object t_566 = i565.v;
			{
				Rt.drop(rt.m_push(b_560, p163_28(e, Rt.cat((Rt.is(rt.get(t_566, "k"), "fight") ? "The fight" : (Rt.is(rt.get(t_566, "k"), "split") ? "The parting" : "The falling out")), " of year ", rt.get(t_566, "y"), ", told twice."), Rt.box(1))));
				for (It i568 = rt.iter(Rt.arr(Rt.arr(rt.get(t_566, "a"), rt.get(t_566, "textA")), Rt.arr(rt.get(t_566, "b"), rt.get(t_566, "textB")))); i568.next(); ) {
					Object k_569 = Rt.U;
					Object x_570 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last((t981 = rt.row(i568.v)), (k_569 = rt.at(t981, 0))), (x_570 = rt.at(t981, 1))), t981));
					if (Rt.truthy(x_570)) {
						Rt.drop(rt.m_push(b_560, Rt.ob(H932, "dl", Rt.arr(Rt.arr(Rt.cat("The ", (Rt.truthy(rt.at(rt.get(e.S_11, "clans"), k_569)) ? rt.get(rt.at(rt.get(e.S_11, "clans"), k_569), "n") : "others"), " say"), rich137_24(e, x_570))))));
					}
				}
			}
		}
		return (Rt.truthy(rt.len(b_560)) ? rt.more(new Arr(Rt.many(h159_28(e, "Two sides of the story")), 1), b_560) : Rt.arr());
	}
	static boolean anonymous561_85(S557 e, Object p0) {
		final Rt rt = e.rt;
		Object t_564 = p0;
		return ((!(Rt.truthy(e.c_558)) || Rt.same(rt.get(t_564, "a"), e.c_558)) || Rt.same(rt.get(t_564, "b"), e.c_558));
	}
	static Object pray571_86(S3 e, double p0) {
		final Rt rt = e.rt;
		Object t984 = Rt.U;
		S573 s573 = new S573(e);
		s573.id_574 = p0;
		s573.q_575 = rt.m_find(prayers526_82(e), new Fn(s573, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous578_86((S573) f, a))));
		Object t_576 = (Rt.truthy((t984 = s573.q_575)) ? rt.at(rt.get(e.S_11, "towns"), rt.get(s573.q_575, "t")) : t984);
		if (!(Rt.truthy(t_576))) {
			return Rt.ob(H942, "A prayer", "", Rt.arr(p163_28(e, "They have stopped asking.", Rt.U)));
		}
		Object g_577 = rt.m_find(gods774_116(e), new Fn(s573, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous582_86((S573) f, a))));
		return Rt.ob(H942, "A prayer", rt.get(t_576, "n"), rt.plus(rt.more(new Arr(Rt.many(p163_28(e, rich137_24(e, rt.get(s573.q_575, "text")), Rt.U)), 1), (Rt.truthy(g_577) ? Rt.arr(p163_28(e, (Rt.is(rt.at(g_577, 0), "settle") ? Rt.cat("To answer, choose the nudge, then click empty land near ", rt.get(t_576, "n"), ".") : Rt.cat("To answer, choose the nudge, then click ", rt.get(t_576, "n"), ".")), Rt.box(1)), bar168_28(e, Rt.arr(btn172_28(e, rt.at(g_577, 1), "nudge", Rt.cat(rt.at(g_577, 0), " ", rt.get(t_576, "x"), " ", rt.get(t_576, "y")), Rt.U), btn172_28(e, "Go there", "go", Rt.cat(rt.get(t_576, "x"), " ", rt.get(t_576, "y")), Rt.U)))) : Rt.arr(bar168_28(e, Rt.arr(btn172_28(e, "Go there", "go", Rt.cat(rt.get(t_576, "x"), " ", rt.get(t_576, "y")), Rt.U)))))), p163_28(e, "Nobody will know if you do nothing. They may wonder.", Rt.box(1))));
	}
	static boolean anonymous578_86(S573 e, Object p0) {
		final Rt rt = e.rt;
		Object x_581 = p0;
		return Rt.same(rt.get(x_581, "id"), e.id_574);
	}
	static boolean anonymous582_86(S573 e, Object p0) {
		final Rt rt = e.rt;
		Object x_585 = p0;
		return Rt.same(rt.at(x_585, 0), rt.get(e.q_575, "want"));
	}
	static boolean anonymous586_90(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object e_589 = p0;
		return (Rt.n(rt.get(e_589, "i")) > 1.0);
	}
	static boolean anonymous590_90(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object e_593 = p0;
		return (rt.m_indexOf(Rt.arr("vote", "gov", "job", "clan"), rt.get(e_593, "k")) >= 0.0);
	}
	static boolean anonymous594_90(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object e_597 = p0;
		return Rt.is(rt.get(e_597, "k"), "faith");
	}
	static boolean anonymous598_90(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object e_601 = p0;
		return (rt.m_indexOf(Rt.arr("life", "craft", "job"), rt.get(e_601, "k")) >= 0.0);
	}
	static boolean anonymous602_90(S3 e) {
		final Rt rt = e.rt;
		return true;
	}
	static Object story605_91(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t987 = Rt.U;
		S607 s607 = new S607(e);
		s607.f_608 = p0;
		s607.x_609 = (Rt.truthy((t987 = rt.m_find(e.FIL_54, new Fn(s607, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous611_91((S607) f, a)))))) ? t987 : rt.at(e.FIL_54, 0));
		Object L_610 = rt.m_reverse(rt.m_slice(rt.m_filter(rt.get(e.S_11, "log"), rt.at(s607.x_609, 2)), Rt.box((-70))));
		return Rt.ob(H942, "The story so far", Rt.cat("Year ", rt.callM(e.Sim_6, "year")), rt.more(rt.plus(rt.more(Rt.arr(), rt.m_slice(prayerRows534_83(e, Rt.box(0)), Rt.box(0), Rt.box(4))), Rt.ob(H927, "bar", rt.plus(rt.more(Rt.arr(), rt.m_map(e.FIL_54, new Fn(s607, "anonymous", 1, (f, n, a, b, c, r) -> anonymous615_91((S607) f, a)))), btn172_28(e, "Tales", "open", "tales 0", Rt.U)))), (Rt.truthy(rt.len(L_610)) ? rt.m_map(L_610, e.ev_25) : Rt.arr(p163_28(e, "Nothing yet.", Rt.box(1))))));
	}
	static boolean anonymous611_91(S607 e, Object p0) {
		final Rt rt = e.rt;
		Object q_614 = p0;
		return Rt.same(rt.at(q_614, 0), e.f_608);
	}
	static Object anonymous615_91(S607 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object q_618 = p0;
		return btn172_28(u3, rt.at(q_618, 1), "open", Rt.cat("story ", rt.at(q_618, 0)), Rt.box(Rt.same(q_618, e.x_609)));
	}
	static Object clans619_92(S3 e) {
		final Rt rt = e.rt;
		Object seen_622 = Rt.ob();
		Object l_623 = Rt.arr();
		for (It i626 = rt.iter(rt.get(e.S_11, "tl")); i626.next(); ) {
			Object t_627 = i626.v;
			if (!(Rt.truthy(rt.at(seen_622, rt.get(t_627, "clan"))))) {
				{
					Rt.drop(rt.nput(seen_622, rt.get(t_627, "clan"), (double) (1)));
					Rt.drop(rt.m_push(l_623, rt.at(rt.get(e.S_11, "clans"), rt.get(t_627, "clan"))));
				}
			}
		}
		Object R_624 = rt.m_sort(rt.m_map(l_623, e.crow_39), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous629_92((S3) f, a, b))));
		Object gone_625 = rt.m_reverse(rt.m_slice(rt.m_filter(rt.values(rt.get(e.S_11, "clans")), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous634_92((S3) f, a))), Rt.box((-12))));
		return Rt.ob(H942, "Clans", nS90_18(e, rt.len(R_624), "clan"), rt.more(rt.plus(rt.more(Rt.arr(), R_624), h159_28(e, "Gone")), (Rt.truthy(rt.len(gone_625)) ? rt.m_map(gone_625, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous638_92((S3) f, a))) : Rt.arr(p163_28(e, "Every clan that ever lived is still here.", Rt.box(1))))));
	}
	static double anonymous629_92(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_632 = p0;
		Object b_633 = p1;
		return (Rt.n(rt.get(b_633, "n")) - Rt.n(rt.get(a_632, "n")));
	}
	static Object anonymous634_92(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object c_637 = p0;
		return rt.get(c_637, "end");
	}
	static Object anonymous638_92(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object c_641 = p0;
		return Rt.ob(H937, "row", "c", rt.get(c_641, "id"), rt.get(c_641, "col"), rt.get(c_641, "n"), "", Rt.cat(rt.get(c_641, "y"), " to ", rt.get(c_641, "end")));
	}
	static Object towns642_93(S3 e) {
		final Rt rt = e.rt;
		return Rt.ob(H942, "Towns", nS90_18(e, rt.len(rt.get(e.S_11, "tl")), "town"), rt.m_map(rt.m_sort(rt.m_slice(rt.get(e.S_11, "tl")), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous645_93((S3) f, a, b)))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous650_93((S3) f, a))));
	}
	static double anonymous645_93(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_648 = p0;
		Object b_649 = p1;
		return (Rt.n(rt.get(b_649, "pop")) - Rt.n(rt.get(a_648, "pop")));
	}
	static Object anonymous650_93(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_653 = p0;
		return Rt.ob(H937, "row", "t", rt.get(t_653, "id"), rt.get(rt.at(rt.get(e.S_11, "clans"), rt.get(t_653, "clan")), "col"), rt.get(t_653, "n"), Rt.cat("The ", rt.get(rt.at(rt.get(e.S_11, "clans"), rt.get(t_653, "clan")), "n"), ", since year ", rt.get(t_653, "y0")), Rt.str(rt.get(t_653, "pop")));
	}
	static Object people654_94(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t994 = Rt.U;
		S656 s656 = new S656(e);
		s656.q_657 = p0;
		s656.q_657 = rt.m_toLowerCase(Rt.str((Rt.truthy((t994 = s656.q_657)) ? t994 : "")));
		Object L_658 = rt.m_sort(rt.m_filter(rt.get(e.S_11, "people"), new Fn(s656, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous659_94((S656) f, a)))), new Fn(s656, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous663_94((S656) f, a, b))));
		return Rt.ob(H942, "People", Rt.cat(rt.len(rt.get(e.S_11, "people")), " alive"), rt.more(new Arr(Rt.many(p163_28(e, Rt.cat(rt.get(e.S_11, "nid"), " have lived here. Start with the two who came first: ", P121_22(e, Rt.box(1)), " and ", P121_22(e, Rt.box(2)), "."), Rt.box(1)), Rt.ob(H925, "find", s656.q_657)), 2), (Rt.truthy(rt.len(L_658)) ? rt.m_map(rt.m_slice(L_658, Rt.box(0), Rt.box(40)), e.prow_38) : Rt.arr(p163_28(e, "Nobody alive has that name.", Rt.box(1))))));
	}
	static boolean anonymous659_94(S656 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object x_662 = p0;
		return ((!(Rt.truthy(e.q_657)) || (rt.m_indexOf(rt.m_toLowerCase(Rt.str(rt.get(x_662, "n"))), e.q_657) == 0)) || (rt.m_indexOf(rt.m_toLowerCase(nm103_20(u3, rt.get(x_662, "id"))), e.q_657) >= 0.0));
	}
	static double anonymous663_94(S656 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t997 = 0;
		Object a_666 = p0;
		Object b_667 = p1;
		return (Rt.truthy((t997 = ((double) ((Rt.truthy(rt.get(b_667, "note")) ? 1 : 0)) - (double) ((Rt.truthy(rt.get(a_666, "note")) ? 1 : 0))))) ? t997 : (Rt.n(rt.get(a_666, "b")) - Rt.n(rt.get(b_667, "b"))));
	}
	static Object faiths668_95(S3 e) {
		final Rt rt = e.rt;
		Object L_671 = rt.values(rt.get(e.S_11, "faiths"));
		Object live_672 = rt.m_sort(rt.m_filter(L_671, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous674_95((S3) f, a))), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous678_95((S3) f, a, b))));
		Object gone_673 = rt.m_filter(L_671, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous683_95((S3) f, a))));
		return Rt.ob(H942, "Beliefs", "", rt.more(rt.more(Rt.arr(), (Rt.truthy(rt.len(live_672)) ? rt.m_map(live_672, e.frow_40) : Rt.arr(p163_28(e, "Nobody believes in anything yet. Something strange has to happen first, and you have lightning.", Rt.box(1))))), (Rt.truthy(rt.len(gone_673)) ? rt.more(new Arr(Rt.many(h159_28(e, "Forgotten")), 1), rt.m_map(rt.m_reverse(rt.m_slice(gone_673, Rt.box((-12)))), e.frow_40)) : Rt.arr())));
	}
	static Object anonymous674_95(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object f_677 = p0;
		return rt.get(f_677, "c");
	}
	static double anonymous678_95(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_681 = p0;
		Object b_682 = p1;
		return (Rt.n(rt.get(b_682, "c")) - Rt.n(rt.get(a_681, "c")));
	}
	static boolean anonymous683_95(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object f_686 = p0;
		return !(Rt.truthy(rt.get(f_686, "c")));
	}
	static Object world687_96(S3 e) {
		final Rt rt = e.rt;
		Object t999 = Rt.U; Object t1000 = Rt.U; Object t1001 = Rt.U; Object t1002 = Rt.U; Object t1004 = Rt.U;
		Object g_690 = mod95_19(e, "gods");
		Object l_691 = (Object) null;
		try {
			{
				l_691 = (Rt.truthy((t1002 = (Rt.truthy((t1001 = (Rt.truthy((t1000 = (Rt.truthy((t999 = g_690)) ? rt.get(g_690, "without") : t999))) ? rt.get(g_690, "last") : t1000))) ? rt.callM(g_690, "last") : t1001))) ? t1002 : (Object) null);
			}
		} catch (RuntimeException | StackOverflowError x693) {
			Object e_694 = Rt.U;
			Rt.drop((e_694 = rt.caught(x693)));
			{
				l_691 = (Object) null;
			}
		}
		return Rt.ob(H942, "World", Rt.cat("World number ", rt.get(e.S_11, "seed")), rt.more(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(rt.more(Rt.arr(), (Rt.truthy(l_691) ? Rt.arr(h159_28(e, "Without you"), p163_28(e, Rt.cat("See how things would have gone if you had left ", (Rt.truthy((t1004 = rt.get(l_691, "town"))) ? t1004 : "them"), " alone in year ", rt.get(l_691, "y"), "."), Rt.U), bar168_28(e, Rt.arr(btn172_28(e, "Now", "open", "without 0", Rt.U), btn172_28(e, "20 years on", "open", "without 20", Rt.U), btn172_28(e, "100 years on", "open", "without 100", Rt.U)))) : Rt.arr())), h159_28(e, "Time")), p163_28(e, "At 1 minute per year, 8 hours is about 480 years.", Rt.U)), bar168_28(e, Rt.arr(btn172_28(e, "Skip 10 years", "act", "skip 10", Rt.U), btn172_28(e, "Skip 100 years", "act", "skip 100", Rt.U)))), h159_28(e, "Fighting")), p163_28(e, (Rt.truthy(rt.get(e.S_11, "fight")) ? "Clans may fight if it ever comes to that." : "Clans argue, and leave it there."), Rt.U)), bar168_28(e, Rt.arr(btn172_28(e, (Rt.truthy(rt.get(e.S_11, "fight")) ? "Stop them fighting" : "Let them fight"), "act", Rt.cat("fight ", Rt.str((double) ((Rt.truthy(rt.get(e.S_11, "fight")) ? 0 : 1)))), Rt.U)))), rt.call(new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous696_98((S3) f, a)), rows193_32(e, "world", Rt.U))));
	}
	static Object anonymous696_98(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object w_699 = p0;
		return (Rt.truthy(rt.len(w_699)) ? rt.more(new Arr(Rt.many(h159_28(e, "What there is to know")), 1), dl185_30(e, w_699)) : Rt.arr());
	}
	static Object without700_99(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1005 = Rt.U; Object t1006 = Rt.U; Object t1009 = Rt.U;
		Object r_703 = p0;
		Object a_704 = (Rt.truthy((t1005 = rt.get(r_703, "here"))) ? t1005 : Rt.ob());
		Object b_705 = (Rt.truthy((t1006 = rt.get(r_703, "there"))) ? t1006 : Rt.ob());
		Object L_706 = Rt.arr(Rt.arr("People", rt.get(a_704, "pop"), rt.get(b_705, "pop")), Rt.arr("Towns", rt.get(a_704, "towns"), rt.get(b_705, "towns")), Rt.arr("Clans", rt.get(a_704, "clans"), rt.get(b_705, "clans")), Rt.arr("Beliefs", rt.get(a_704, "faiths"), rt.get(b_705, "faiths")));
		return Rt.ob(H942, "Without you", Rt.cat("Year ", rt.get(r_703, "y")), rt.more(new Arr(Rt.many(p163_28(e, "The same world, run again from just before.", Rt.box(1)), Rt.ob(H932, "dl", rt.m_map(rt.m_filter(L_706, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous707_100((S3) f, a)))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous711_100((S3) f, a)))), h159_28(e, "Without you")), 3), rt.m_map((Rt.truthy((t1009 = rt.get(r_703, "lines"))) ? t1009 : Rt.arr()), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous715_100((S3) f, a)))));
	}
	static boolean anonymous707_100(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object x_710 = p0;
		return (rt.at(x_710, 1) != Rt.U);
	}
	static Object anonymous711_100(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object x_714 = p0;
		return Rt.arr(rt.at(x_714, 0), Rt.cat(rt.at(x_714, 1), " with you, ", rt.at(x_714, 2), " without"));
	}
	static Object anonymous715_100(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object x_718 = p0;
		return p163_28(e, plain147_25(e, x_718), Rt.U);
	}
	static Object tally719_103(S3 e) {
		final Rt rt = e.rt;
		double tool_722 = 0.0;
		Object c_723 = Rt.ob();
		for (It i724 = rt.iter(rt.get(e.S_11, "tl")); i724.next(); ) {
			Object t_725 = i724.v;
			{
				tool_722 = Math.max(tool_722, Rt.n(rt.get(t_725, "tool")));
				Rt.drop(rt.nput(c_723, rt.get(t_725, "clan"), (double) (1)));
			}
		}
		return Rt.ob(H1010, rt.callM(e.Sim_6, "year"), rt.len(rt.get(e.S_11, "people")), rt.get(e.S_11, "nid"), rt.get(e.S_11, "nd"), rt.len(rt.get(e.S_11, "tl")), rt.len(rt.keys(c_723)), Rt.box(tool_722));
	}
	static Object report727_104(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1011 = Rt.U;
		S729 s729 = new S729(e);
		s729.m_730 = p0;
		Object n_731 = tally719_103(e);
		double Y_732 = (Rt.n(rt.get(n_731, "y")) - Rt.n(rt.get(s729.m_730, "y")));
		Object E_733 = rt.m_filter(rt.get(e.S_11, "log"), new Fn(s729, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous738_105((S729) f, a))));
		Object seen_734 = Rt.ob();
		Object L_735 = Rt.arr();
		double span_736 = (Math.max(1.0, Y_732) / 9.0);
		{
			int k_743 = 0;
			for (; ((double) (k_743) < 9.0); Rt.drop((k_743++))) {
				{
					Object best_745 = (Object) null;
					double bs_746 = 0.0;
					for (It i747 = rt.iter(E_733); i747.next(); ) {
						Object e_748 = i747.v;
						{
							if (((Rt.lt(rt.get(e_748, "y"), Rt.add(rt.get(s729.m_730, "y"), Rt.box(((double) (k_743) * span_736)))) || (((double) (k_743) < 8.0) && Rt.ge(rt.get(e_748, "y"), Rt.add(rt.get(s729.m_730, "y"), Rt.box((((double) (k_743) + (double) (1)) * span_736)))))) || (rt.m_indexOf(L_735, e_748) >= 0.0))) {
								continue;
							}
							double w_750 = ((((Rt.n(rt.get(e_748, "i")) > 2.0) ? 3.0 : 1.4) * (Rt.truthy(rt.callM(rt.pattern(R7, "met for the first", ""), "test", rt.get(e_748, "t"))) ? 0.25 : 1.0)) / ((double) (1) + (Rt.nOr(rt.at(seen_734, rt.get(e_748, "k")), 0.0) * 0.7)));
							if ((w_750 > bs_746)) {
								{
									bs_746 = w_750;
									best_745 = e_748;
								}
							}
						}
					}
					if (Rt.truthy(best_745)) {
						{
							Rt.drop(rt.m_push(L_735, best_745));
							Rt.drop(rt.put(seen_734, rt.get(best_745, "k"), Rt.add((Rt.truthy((t1011 = rt.at(seen_734, rt.get(best_745, "k")))) ? t1011 : Rt.box(0)), Rt.box(1))));
						}
					}
				}
			}
		}
		Rt.drop(rt.m_sort(L_735, new Fn(s729, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous753_107((S729) f, a, b)))));
		double df_737 = (Rt.n(rt.get(n_731, "pop")) - Rt.n(rt.get(s729.m_730, "pop")));
		return Rt.ob(H942, ((Y_732 >= 100.0) ? "A great deal has happened" : "While you were away"), Rt.cat("Year ", rt.get(s729.m_730, "y"), " to year ", rt.get(n_731, "y")), rt.plus(rt.more(new Arr(Rt.many(Rt.ob(H932, "dl", Rt.arr(Rt.arr("People", Rt.cat(rt.get(n_731, "pop"), ", ", ((df_737 >= 0.0) ? "up " : "down "), Rt.str(Math.abs(df_737)))), Rt.arr("Towns", Rt.cat(rt.get(n_731, "tl"), ", from ", rt.get(s729.m_730, "tl"))), Rt.arr("Clans", Rt.cat(rt.get(n_731, "cl"), ", from ", rt.get(s729.m_730, "cl"))))), p163_28(e, Rt.cat(Rt.str((Rt.n(rt.get(n_731, "nid")) - Rt.n(rt.get(s729.m_730, "nid")))), " people were born or arrived and ", Rt.str((Rt.n(rt.get(n_731, "nd")) - Rt.n(rt.get(s729.m_730, "nd")))), " died.", (Rt.gt(rt.get(n_731, "tool"), rt.get(s729.m_730, "tool")) ? Rt.cat(" They went from ", rt.at(rt.get(e.Sim_6, "TOOLS"), rt.get(s729.m_730, "tool")), " to ", rt.at(rt.get(e.Sim_6, "TOOLS"), rt.get(n_731, "tool")), (Rt.truthy(rt.get(n_731, "tool")) ? " tools" : ""), ".") : "")), Rt.U)), 2), (Rt.truthy(rt.len(L_735)) ? rt.m_map(L_735, e.ev_25) : Rt.arr(p163_28(e, "It was quiet. Nothing much happened.", Rt.U)))), bar168_28(e, Rt.arr(btn172_28(e, "Back to the world", "close", "", Rt.U)))));
	}
	static boolean anonymous738_105(S729 e, Object p0) {
		final Rt rt = e.rt;
		Object e_741 = p0;
		return (Rt.ge(rt.get(e_741, "y"), rt.get(e.m_730, "y")) && (Rt.n(rt.get(e_741, "i")) > 1.0));
	}
	static double anonymous753_107(S729 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_756 = p0;
		Object b_757 = p1;
		return (Rt.n(rt.get(a_756, "y")) - Rt.n(rt.get(b_757, "y")));
	}
	static Object info758_111(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t1015 = Rt.U; Object t1017 = Rt.U; Object t1018 = Rt.U; Object t1019 = Rt.U; Object t1021 = Rt.U;
		Object x_761 = p0;
		Object y_762 = p1;
		Object z_763 = p2;
		Object c_764 = City75_14(e);
		Object q_765 = ((Rt.truthy(c_764) && Rt.truthy(rt.get(c_764, "info"))) ? rt.callM(c_764, "info", x_761, y_762, z_763) : (Object) null);
		if (!(Rt.truthy(q_765))) {
			return Rt.ob(H942, "Somewhere", "", Rt.arr());
		}
		Object b_766 = Rt.arr();
		for (It i768 = rt.iter((Rt.truthy((t1015 = rt.get(q_765, "why"))) ? t1015 : Rt.arr())); i768.next(); ) {
			Object w_769 = i768.v;
			Rt.drop(rt.m_push(b_766, Rt.ob(H924, "ev", (Rt.truthy((t1017 = rt.get(w_769, "y"))) ? t1017 : Rt.box(0)), plain147_25(e, rt.get(w_769, "t")), Rt.box(0), Rt.box((-1)), Rt.box((-1)), (Rt.truthy((t1018 = rt.get(w_769, "e"))) ? t1018 : Rt.box(0)))));
		}
		Object who_767 = rt.m_filter(rt.m_map((Rt.truthy((t1019 = rt.get(q_765, "people"))) ? t1019 : Rt.arr()), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous770_112((S3) f, a))), rt.glob("Boolean"));
		return Rt.ob(H1020, plain147_25(e, (Rt.truthy((t1021 = rt.get(q_765, "title"))) ? t1021 : "Somewhere")), ((Rt.truthy(rt.get(q_765, "t")) && Rt.truthy(rt.at(rt.get(e.S_11, "towns"), rt.get(q_765, "t")))) ? rt.get(rt.at(rt.get(e.S_11, "towns"), rt.get(q_765, "t")), "n") : ""), rt.get(q_765, "kind"), rt.more(rt.more(rt.more(Rt.arr(), b_766), (Rt.truthy(rt.len(who_767)) ? rt.more(new Arr(Rt.many(h159_28(e, "Who lives here")), 1), rt.m_map(who_767, e.prow_38)) : Rt.arr())), ((Rt.truthy(rt.get(q_765, "t")) && Rt.truthy(rt.at(rt.get(e.S_11, "towns"), rt.get(q_765, "t")))) ? Rt.arr(bar168_28(e, Rt.arr(btn172_28(e, Rt.cat("About ", rt.get(rt.at(rt.get(e.S_11, "towns"), rt.get(q_765, "t")), "n")), "open", Rt.cat("t ", rt.get(q_765, "t")), Rt.U)))) : Rt.arr())));
	}
	static Object anonymous770_112(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1022 = Rt.U; Object t1023 = Rt.U;
		Object i_773 = p0;
		return rt.m_get(rt.callM(e.Sim_6, "idx"), Rt.box(Rt.n((Rt.truthy((t1023 = (Rt.truthy((t1022 = i_773)) ? rt.get(i_773, "id") : t1022))) ? t1023 : i_773))));
	}
	static Object gods774_116(S3 e) {
		final Rt rt = e.rt;
		return rt.m_filter(e.GOD_65, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous777_116((S3) f, a)));
	}
	static Object anonymous777_116(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1024 = Rt.U;
		Object g_780 = p0;
		return (Rt.truthy((t1024 = rt.get(e.Sim_6, "power"))) ? rt.at(rt.get(e.Sim_6, "power"), rt.at(g_780, 0)) : t1024);
	}
	static Object act781_117(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object verb_784 = p0;
		Object arg_785 = p1;
		e.S_11 = rt.callM(e.Sim_6, "S");
		if ((Rt.is(Rt.typeof(arg_785), "string") && Rt.is(rt.at(arg_785, 0), "\""))) {
			arg_785 = rt.parse(arg_785);
		}
		if (Rt.is(verb_784, "nudge")) {
			{
				Object a_787 = rt.m_split(Rt.str(arg_785), " ");
				Object f_788 = rt.at(rt.get(e.Sim_6, "power"), rt.at(a_787, 0));
				Object m_789 = (Rt.truthy(f_788) ? rt.call(f_788, Rt.box(rt.nat(a_787, 1))) : "Nobody knows how to do that.");
				return (Rt.is(Rt.typeof(m_789), "string") ? plain147_25(e, m_789) : "Done.");
			}
		}
		if (Rt.is(verb_784, "fight")) {
			{
				Rt.drop(rt.set(e.S_11, "fight", Rt.box((Rt.truthy(Rt.n(arg_785)) ? 1 : 0))));
				return (Rt.truthy(rt.get(e.S_11, "fight")) ? "They may fight now. They probably will not." : "No more fighting.");
			}
		}
		return "Nothing happened.";
	}
	static Object hud791_120(S3 e) {
		final Rt rt = e.rt;
		double t1025 = 0;
		e.S_11 = rt.callM(e.Sim_6, "S");
		Object n_794 = (Object) null;
		{
			Object i_796 = rt.len(rt.get(e.S_11, "log"));
			for (; (Rt.truthy(Rt.last(i_796 = Rt.box((t1025 = Rt.n(i_796)) - 1), t1025)) && (Rt.n(i_796) > (rt.nlen(rt.get(e.S_11, "log")) - 60.0))); ) {
				if ((Rt.n(rt.get(rt.at(rt.get(e.S_11, "log"), i_796), "i")) > 1.0)) {
					{
						n_794 = rt.at(rt.get(e.S_11, "log"), i_796);
						break;
					}
				}
			}
		}
		return Rt.ob(H1026, rt.callM(e.Sim_6, "year"), rt.at(e.MON_9, (Rt.n(rt.get(e.S_11, "m")) % 12.0)), rt.get(e.S_11, "m"), rt.len(rt.get(e.S_11, "people")), rt.len(prayers526_82(e)), (Rt.truthy(n_794) ? ev155_27(e, n_794) : (Object) null), (Rt.truthy(n_794) ? rt.get(n_794, "id") : Rt.box(0)), tally719_103(e), gods774_116(e));
	}
	static Object map798_121(S3 e) {
		final Rt rt = e.rt;
		Object t1027 = Rt.U;
		e.S_11 = rt.callM(e.Sim_6, "S");
		Object own_801 = rt.callM(e.Sim_6, "own");
		Object o_802 = Rt.arr();
		Object v_803 = Rt.arr();
		{
			int i_807 = 0;
			for (; ((double) (i_807) < rt.nlen(own_801)); ) {
				{
					int j_809 = i_807;
					while ((((double) (j_809) < rt.nlen(own_801)) && Rt.same(rt.at(own_801, j_809), rt.at(own_801, i_807)))) {
						Rt.drop((j_809++));
					}
					Rt.drop(rt.m_push(o_802, (Rt.truthy((t1027 = rt.at(own_801, i_807))) ? t1027 : Rt.box(0)), Rt.box(((double) (j_809) - (double) (i_807)))));
					i_807 = j_809;
				}
			}
		}
		{
			double i_811 = 0.0;
			for (; (i_811 < rt.nlen(own_801)); ) {
				{
					int a_813 = (((Rt.truthy(rt.at(own_801, i_811)) || Rt.truthy(rt.at(rt.get(e.S_11, "bl"), i_811))) || Rt.truthy(rt.at(rt.get(e.S_11, "rd"), i_811))) ? 1 : 0);
					double j_814 = (i_811 + (double) (1));
					while (((j_814 < rt.nlen(own_801)) && ((((Rt.truthy(rt.at(own_801, j_814)) || Rt.truthy(rt.at(rt.get(e.S_11, "bl"), j_814))) || Rt.truthy(rt.at(rt.get(e.S_11, "rd"), j_814))) ? 1 : 0) == a_813))) {
						Rt.drop((j_814++));
					}
					Rt.drop(rt.m_push(v_803, Rt.box(a_813), Rt.box((j_814 - i_811))));
					i_811 = j_814;
				}
			}
		}
		Object seen_804 = Rt.ob();
		Object cl_805 = Rt.arr();
		for (It i815 = rt.iter(rt.get(e.S_11, "tl")); i815.next(); ) {
			Object t_816 = i815.v;
			if (!(Rt.truthy(rt.at(seen_804, rt.get(t_816, "clan"))))) {
				{
					Rt.drop(rt.nput(seen_804, rt.get(t_816, "clan"), (double) (1)));
					Object c_818 = rt.at(rt.get(e.S_11, "clans"), rt.get(t_816, "clan"));
					Rt.drop(rt.m_push(cl_805, Rt.arr(rt.get(c_818, "id"), rt.get(c_818, "n"), rt.get(c_818, "col"))));
				}
			}
		}
		return Rt.ob(H1028, o_802, v_803, rt.m_map(rt.get(e.S_11, "tl"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous819_124((S3) f, a))), cl_805, rt.m_map(rt.m_filter(rt.values(rt.get(e.S_11, "faiths")), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous823_124((S3) f, a))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous827_124((S3) f, a))), rt.m_filter(rt.m_map(rt.keys(rt.get(e.S_11, "rt")), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous831_124((S3) f, a))), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous836_124((S3) f, a))));
	}
	static Object anonymous819_124(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1029 = Rt.U; Object t1030 = Rt.U;
		Object t_822 = p0;
		return Rt.arr(rt.get(t_822, "id"), rt.get(t_822, "n"), rt.get(t_822, "x"), rt.get(t_822, "y"), rt.get(t_822, "pop"), rt.get(t_822, "clan"), Rt.box((Rt.same(rt.get(rt.at(rt.get(e.S_11, "clans"), rt.get(t_822, "clan")), "seat"), rt.get(t_822, "id")) ? 1 : 0)), (Rt.truthy((t1029 = rt.get(t_822, "f"))) ? t1029 : Rt.box(0)), Rt.box(((rt.get(t_822, "loy") == Rt.U) ? 65.0 : Num.round(Rt.n(rt.get(t_822, "loy"))))), (Rt.truthy((t1030 = rt.get(t_822, "hungry"))) ? t1030 : Rt.box(0)));
	}
	static Object anonymous823_124(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object f_826 = p0;
		return rt.get(f_826, "c");
	}
	static Object anonymous827_124(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object f_830 = p0;
		return Rt.arr(rt.get(f_830, "id"), rt.get(f_830, "n"), rt.get(f_830, "col"));
	}
	static Object anonymous831_124(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object k_834 = p0;
		Object q_835 = rt.m_map(rt.m_split(k_834, "|"), rt.glob("Number"));
		return Rt.arr(rt.at(q_835, 0), rt.at(q_835, 1), Rt.box(Num.round(Rt.nOr(rt.get(rt.at(rt.get(e.S_11, "rt"), k_834), "v"), 0.0))), Rt.box((Rt.truthy(rt.get(rt.at(rt.get(e.S_11, "rt"), k_834), "ban")) ? 1 : 0)), Rt.box((Rt.truthy(rt.get(rt.at(rt.get(e.S_11, "rt"), k_834), "sea")) ? 1 : 0)));
	}
	static Object anonymous836_124(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1031 = Rt.U; Object t1032 = Rt.U; Object t1033 = Rt.U;
		Object r_839 = p0;
		return (Rt.truthy((t1033 = (Rt.truthy((t1032 = (Rt.truthy((t1031 = rt.at(rt.get(e.S_11, "towns"), rt.at(r_839, 0)))) ? Rt.box(!(Rt.truthy(rt.get(rt.at(rt.get(e.S_11, "towns"), rt.at(r_839, 0)), "end")))) : t1031))) ? rt.at(rt.get(e.S_11, "towns"), rt.at(r_839, 1)) : t1032))) ? Rt.box(!(Rt.truthy(rt.get(rt.at(rt.get(e.S_11, "towns"), rt.at(r_839, 1)), "end")))) : t1033);
	}
	static Object folk840_127(S3 e) {
		final Rt rt = e.rt;
		return Rt.ob(H1034, Rt.arr(), rt.m_map(rt.get(e.S_11, "people"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous843_127((S3) f, a))));
	}
	static Object anonymous843_127(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object q_846 = p0;
		return Rt.arr(rt.get(q_846, "id"), rt.get(q_846, "clan"), (((Rt.truthy(rt.get(q_846, "town")) && Rt.truthy(rt.at(rt.get(e.S_11, "towns"), rt.get(q_846, "town")))) && Rt.same(rt.get(rt.at(rt.get(e.S_11, "towns"), rt.get(q_846, "town")), "ld"), rt.get(q_846, "id"))) ? "leader" : (Rt.truthy(rt.get(q_846, "j")) ? rt.get(rt.at(rt.get(e.Sim_6, "JOBS"), rt.get(q_846, "j")), "n") : ((Rt.n(rt.callM(e.Sim_6, "age", q_846)) < 14.0) ? "child" : "farmer"))));
	}
	static Object where847_129(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1035 = Rt.U;
		Object id_850 = p0;
		Object q_851 = rt.m_get(rt.callM(e.Sim_6, "idx"), Rt.box(Rt.n(id_850)));
		Object t_852 = (Rt.truthy((t1035 = q_851)) ? rt.at(rt.get(e.S_11, "towns"), rt.get(q_851, "town")) : t1035);
		if (!(Rt.truthy(t_852))) {
			return Rt.ob();
		}
		Object i_853 = (((Rt.n(rt.get(q_851, "h")) >= 0.0) && Rt.truthy(rt.at(rt.get(e.S_11, "bl"), rt.get(q_851, "h")))) ? rt.get(q_851, "h") : Rt.add(rt.get(t_852, "x"), Rt.box((Rt.n(rt.get(t_852, "y")) * Rt.n(e.W_7)))));
		if (Rt.same(i_853, Rt.add(rt.get(t_852, "x"), Rt.box((Rt.n(rt.get(t_852, "y")) * Rt.n(e.W_7)))))) {
			{
				final Object o854 = rt.get(e.S_11, "bl");
				for (String i854 : rt.keysIn(o854)) {
					if (!rt.still(o854, i854)) continue;
					Object k_855 = i854;
					{
						Object b_857 = rt.at(rt.get(e.S_11, "bl"), k_855);
						if ((((Rt.truthy(b_857) && Rt.is(rt.get(b_857, "k"), "house")) && Rt.same(rt.get(b_857, "t"), rt.get(t_852, "id"))) && (Rt.same(rt.get(b_857, "f"), rt.get(q_851, "id")) || (Rt.truthy(rt.get(q_851, "sp")) && Rt.same(rt.get(b_857, "f"), rt.get(q_851, "sp")))))) {
							{
								i_853 = Rt.box(Rt.n(k_855));
								break;
							}
						}
					}
				}
			}
		}
		return Rt.ob(H1036, Rt.box((((Rt.n(i_853) % Rt.n(e.W_7)) * 16.0) + (double) (8))), Rt.box((((double) ((Rt.i32((Rt.n(i_853) / Rt.n(e.W_7))) | 0)) * 16.0) + (double) (8))));
	}
	static Object p859_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_862 = p0;
		return person292_48(e, Rt.n(a_862));
	}
	static Object t863_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_866 = p0;
		return town356_56(e, Rt.n(a_866));
	}
	static Object c867_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_870 = p0;
		return clan417_64(e, Rt.n(a_870));
	}
	static Object f871_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_874 = p0;
		return faith475_68(e, Rt.n(a_874));
	}
	static Object why875_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_878 = p0;
		return why484_71(e, Rt.n(a_878));
	}
	static Object pray879_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_882 = p0;
		return pray571_86(e, Rt.n(a_882));
	}
	static Object tales883_131(S3 e) {
		final Rt rt = e.rt;
		return Rt.ob(H942, "Tales", "Both sides are sure", (Rt.truthy(rt.len(taleList555_85(e, 0.0))) ? taleList555_85(e, 0.0) : Rt.arr(p163_28(e, "Nobody has fallen out badly enough yet.", Rt.box(1)))));
	}
	static Object info886_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_889 = p0;
		Object q_890 = rt.m_map(rt.m_split(Rt.str(a_889), " "), rt.glob("Number"));
		return info758_111(e, rt.at(q_890, 0), rt.at(q_890, 1), rt.at(q_890, 2));
	}
	static Object report891_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_894 = p0;
		return report727_104(e, rt.parse(a_894));
	}
	static Object without895_131(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_898 = p0;
		return without700_99(e, rt.parse(a_898));
	}
	static Object anonymous899_132(S3 e) {
		final Rt rt = e.rt;
		return tally719_103(e);
	}
	static Object page902_133(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object kind_905 = p0;
		Object arg_906 = p1;
		e.S_11 = rt.callM(e.Sim_6, "S");
		if (!(Rt.truthy(rt.at(e.KIND_72, kind_905)))) {
			return Rt.ob(H942, "Blank page", "", Rt.arr(p163_28(e, "Nobody has written this one yet.", Rt.U)));
		}
		return rt.callE(e.KIND_72, kind_905, Rt.many(arg_906));
	}
	static Object tally907_134(S3 e) {
		final Rt rt = e.rt;
		e.S_11 = rt.callM(e.Sim_6, "S");
		return tally719_103(e);
	}
	static Object plain910_134(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t_913 = p0;
		e.S_11 = rt.callM(e.Sim_6, "S");
		return plain147_25(e, t_913);
	}
}
