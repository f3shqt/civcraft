// Made by mod/core/tools/aot.js from src/city/city.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_city_city {
	public static final String FROM = "src/city/city.js", HASH = "2934fb99c8abb4d2";
	static final Shape H783 = Rt.shape("pad", "height", "sig", "tile");
	static final Shape H784 = Rt.shape("oak", "birch", "spruce", "cobble", "brick", "sandstone");
	static final Shape H785 = Rt.shape("Land");
	static final Shape H786 = Rt.shape("deep", "shallow", "sand", "grass", "dry", "rock", "snow", "river", "tree", "road", "farm", "house", "other", "forge", "shrine", "temple", "wonder", "well", "market", "dock", "mine", "mill", "watermill", "store", "tavern", "school", "hall", "light", "graves", "wall");
	static final Shape H787 = Rt.shape("well", "farm", "forge", "market", "shrine", "temple", "wonder", "dock", "mill", "hall", "lighthouse", "mine", "storehouse");
	static final Shape H788 = Rt.shape("calm", "W", "H", "N", "TILE", "SEA", "faults", "sig", "tile", "height", "far", "people", "info", "now", "face", "plot", "parts", "forget", "using", "attach");
	static final int R0 = Rt.slot();
	static final Shape H794 = Rt.shape("part", "where", "msg", "stack", "n");
	static final Shape H799 = Rt.shape("m", "y", "mo", "season");
	static final Shape H807 = Rt.shape("x", "y", "z", "t", "s", "r");
	static final Shape H810 = Rt.shape("x", "y", "z", "t");
	static final Shape H812 = Rt.shape("ground", "top", "under", "water", "blocks");
	static final Shape H819 = Rt.shape("s", "r");
	static final Shape H821 = Rt.shape("i", "x", "z", "tx", "tz", "x0", "z0", "y", "r", "b", "t", "w", "d", "h", "level");
	static final Shape H825 = Rt.shape("b", "t", "S", "Sim", "now", "col", "tool", "faith", "ruin", "nm", "kind");
	static final Shape H834 = Rt.shape("kind", "o");
	static final Shape H846 = Rt.shape("t", "r4");
	static final Shape H851 = Rt.shape("n");
	static final Shape H853 = Rt.shape("ground", "top", "under", "water", "blocks", "wl", "parts", "fx", "smoke", "spots", "cut", "sig");
	static final Shape H857 = Rt.shape("k", "x", "y", "z");
	static final Shape H859 = Rt.shape("y", "col", "kind");
	static final Shape H866 = Rt.shape("id", "x", "y", "z", "a", "act", "say");
	static final Shape H868 = Rt.shape("kind", "id", "title", "i", "t", "people", "why");
	static final int R1 = Rt.slot();
	static final int R2 = Rt.slot();
	static final Shape H886 = Rt.shape("market", "temple", "shrine", "wonder", "well");
	static final Shape H894 = Rt.shape("y", "t", "e");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; int W_4; int H_5; double N_6; int T_7; int SEA_8; boolean node_9; Object faults_11 = Rt.U; Object log_12 = Rt.U; Object Sim_14 = Rt.U; Object S_15 = Rt.U; Object ter_16 = Rt.U; Object P_17 = Rt.U; Object landH_25 = Rt.U; Object TOP_26 = Rt.U; Object standLand_27 = Rt.U; Object MAT_28 = Rt.U; Object height_35 = Rt.U; Object level_37 = Rt.U; Object extra_40 = Rt.U; Object m0_41 = Rt.U; Object v0_42 = Rt.U; Object v1_43 = Rt.U; Object e0_44 = Rt.U; Object b0_45 = Rt.U; Object K_48 = Rt.U; Object NOW_49 = Rt.U; Object none_50 = Rt.U; Object sLand_51 = Rt.U; Object sWorks_52 = Rt.U; Object sWalls_53 = Rt.U; Object sHouse_54 = Rt.U; Object sMark_55 = Rt.U; Object at_56 = Rt.U; Object slow_57 = Rt.U; Object sig_59 = Rt.U; Object stampA_61 = Rt.U; Object slot_62 = Rt.U; int tick_63; Object keep_66 = Rt.U; int KEEP_67; Object FAR_69 = Rt.U; Object KIND_70 = Rt.U; Object NAMES_73 = Rt.U; Object LANDN_74 = Rt.U; Object City_77 = Rt.U; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S211 extends Frame { final S3 up; Object p_212 = Rt.U; Object o_219 = Rt.U; Object y_220 = Rt.U; S211(S3 up) { super(up.rt); this.up = up; } }
	static final class S257 extends Frame { final S3 up; Object p_259 = Rt.U; S257(S3 up) { super(up.rt); this.up = up; } }
	static final class S299 extends Frame { final S3 up; Object f_300 = Rt.U; Object i_301 = Rt.U; S299(S3 up) { super(up.rt); this.up = up; } }
	static final class S311 extends Frame { final S3 up; Object i_312 = Rt.U; S311(S3 up) { super(up.rt); this.up = up; } }
	static final class S322 extends Frame { final S3 up; Object bx_323 = Rt.U; Object bz_324 = Rt.U; S322(S3 up) { super(up.rt); this.up = up; } }
	static final class S452 extends Frame { final S3 up; Object i_453 = Rt.U; Object b_454 = Rt.U; S452(S3 up) { super(up.rt); this.up = up; } }
	static final class S473 extends Frame { final S452 up; Object p_474 = Rt.U; S473(S452 up) { super(up.rt); this.up = up; } }
	static final class S489 extends Frame { final S452 up; Object e_490 = Rt.U; S489(S452 up) { super(up.rt); this.up = up; } }
	static final class S491 extends Frame { final S489 up; Object p_492 = Rt.U; S491(S489 up) { super(up.rt); this.up = up; } }
	static final class S502 extends Frame { final S3 up; Object fx_512 = Rt.U; S502(S3 up) { super(up.rt); this.up = up; } }
	static final class S544 extends Frame { final S3 up; Object i_545 = Rt.U; S544(S3 up) { super(up.rt); this.up = up; } }
	static final class S563 extends Frame { final S3 up; Object tm_564 = Rt.U; S563(S3 up) { super(up.rt); this.up = up; } }
	static final class S589 extends Frame { final S3 up; Object bx_590 = Rt.U; Object by_591 = Rt.U; Object bz_592 = Rt.U; double tx_594; double tz_595; double i_596; Object b_597 = Rt.U; Object own_598 = Rt.U; Object why_599 = Rt.U; Object ids_601 = Rt.U; S589(S3 up) { super(up.rt); this.up = up; } }
	static final class S656 extends Frame { final S589 up; Object e_657 = Rt.U; S656(S589 up) { super(up.rt); this.up = up; } }
	static final class S667 extends Frame { final S656 up; Object seenE_668 = Rt.U; S667(S656 up) { super(up.rt); this.up = up; } }
	static final class S686 extends Frame { final S589 up; Object home_690 = Rt.U; S686(S589 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			s3.landH_25 = new Fn(s3, "landH", 2, (f, n, a, b, c, r) -> Rt.box(landH138_27((S3) f, a, b)));
			s3.sig_59 = new Fn(s3, "sig", 1, (f, n, a, b, c, r) -> sig419_88((S3) f, a));
			Object tile_68 = new Fn(s3, "tile", 1, (f, n, a, b, c, r) -> tile500_108((S3) f, a));
			Object far_71 = new Fn(s3, "far", 1, (f, n, a, b, c, r) -> far542_118((S3) f, a));
			Object people_72 = new Fn(s3, "people", 1, (f, n, a, b, c, r) -> people561_124((S3) f, a));
			Object info_76 = new Fn(s3, "info", 3, (f, n, a, b, c, r) -> info587_133((S3) f, a, b, c));
			s3.W_4 = 96;
			s3.H_5 = 96;
			s3.N_6 = ((double) (s3.W_4) * (double) (s3.H_5));
			s3.T_7 = 16;
			s3.SEA_8 = 62;
			s3.node_9 = (!Rt.is(rt.typeofGlob("module"), "undefined") && Rt.is(rt.typeofGlob("require"), "function"));
			s3.faults_11 = Rt.ob();
			s3.log_12 = (!Rt.is(rt.typeofGlob("console"), "undefined") ? rt.glob("console") : (Object) null);
			s3.Sim_14 = (Object) null;
			s3.S_15 = (Object) null;
			s3.ter_16 = (Object) null;
			s3.P_17 = Rt.ob();
			s3.TOP_26 = Rt.arr("gravel", "sand", "sand", "grass", "grass", "stone", "snow", "gravel");
			s3.standLand_27 = Rt.ob(H783, new Fn(s3, "pad", 1, (f, n, a, b, c, r) -> Rt.box(pad159_33((S3) f, a))), s3.landH_25, new Fn(s3, "sig", 1, (f, n, a, b, c, r) -> sig163_34((S3) f, a)), new Fn(s3, "tile", 1, (f, n, a, b, c, r) -> tile169_35((S3) f, a)));
			s3.MAT_28 = Rt.ob(H784, "oak", "birch", "spruce", "cobble", "brick", "sandstone");
			s3.height_35 = new Fn(s3, "height", 2, (f, n, a, b, c, r) -> height320_68((S3) f, a, b));
			s3.level_37 = new Fn(s3, "level", 2, (f, n, a, b, c, r) -> level337_70((S3) f, a, b));
			s3.extra_40 = (Object) null;
			s3.m0_41 = Rt.box((-1));
			s3.v0_42 = Rt.box((-1));
			s3.v1_43 = Rt.box((-1));
			s3.e0_44 = Rt.box((-1));
			s3.b0_45 = Rt.box((-1));
			s3.K_48 = (Object) null;
			s3.NOW_49 = (Object) null;
			s3.none_50 = new Fn(s3, "none", 0, (f, n, a, b, c, r) -> none381_84((S3) f));
			s3.sLand_51 = new Fn(s3, "sLand", 1, (f, n, a, b, c, r) -> sLand384_85((S3) f, a));
			s3.sWorks_52 = new Fn(s3, "sWorks", 1, (f, n, a, b, c, r) -> sWorks388_85((S3) f, a));
			s3.sWalls_53 = new Fn(s3, "sWalls", 1, (f, n, a, b, c, r) -> sWalls392_85((S3) f, a));
			s3.sHouse_54 = new Fn(s3, "sHouse", 1, (f, n, a, b, c, r) -> sHouse396_85((S3) f, a));
			s3.sMark_55 = new Fn(s3, "sMark", 1, (f, n, a, b, c, r) -> sMark400_85((S3) f, a));
			s3.at_56 = Rt.box(0);
			s3.slow_57 = Rt.ob(H785, new Fn(s3, "Land", 0, (f, n, a, b, c, r) -> Land404_86((S3) f)));
			double NB_60 = (384.0 * 256.0);
			s3.stampA_61 = rt.make("Int32Array", Rt.box(NB_60));
			s3.slot_62 = rt.make("Int32Array", Rt.box(NB_60));
			s3.tick_63 = 0;
			s3.keep_66 = rt.make("Map");
			s3.KEEP_67 = 260;
			s3.FAR_69 = Rt.ob(H786, "#2c4f8f", "#3f76b8", "#dbcf9a", "#7fa04c", "#a9a158", "#8a8a88", "#eef2f4", "#4a83c4", "#4d7436", "#a58a5c", "#c9a944", "#8d6a45", "#8c8c90", "#6f6f76", "#c9c4b4", "#d8d2c0", "#e6e0cc", "#8f9aa3", "#c8453b", "#8a6a43", "#6d675f", "#e2dccb", "#8a6a43", "#a07f4c", "#a8623a", "#b0533f", "#c2a878", "#f0ece0", "#7f8f70", "#8f8d86");
			s3.KIND_70 = Rt.arr("deep", "shallow", "sand", "grass", "dry", "rock", "snow", "river");
			s3.NAMES_73 = Rt.ob(H787, "The well", "A field", "The forge", "The market", "A shrine", "A temple", "A wonder", "The dock", "The mill", "The hall", "The lighthouse", "The mine", "The storehouse");
			s3.LANDN_74 = Rt.arr("Deep water", "Shallow water", "Sand", "Grassland", "Dry grass", "Bare rock", "Snow", "A river");
			s3.City_77 = Rt.ob(H788, new Fn(s3, "calm", 1, (f, n, a, b, c, r) -> calm737_152((S3) f, a)), Rt.box(s3.W_4), Rt.box(s3.H_5), Rt.box(s3.N_6), Rt.box(s3.T_7), Rt.box(s3.SEA_8), s3.faults_11, s3.sig_59, tile_68, s3.height_35, far_71, people_72, info_76, new Fn(s3, "now", 0, (f, n, a, b, c, r) -> now743_153((S3) f)), new Fn(s3, "face", 1, (f, n, a, b, c, r) -> face746_153((S3) f, a)), new Fn(s3, "plot", 1, (f, n, a, b, c, r) -> plot750_153((S3) f, a)), new Fn(s3, "parts", 1, (f, n, a, b, c, r) -> parts754_153((S3) f, a)), new Fn(s3, "forget", 1, (f, n, a, b, c, r) -> forget758_153((S3) f, a)), new Fn(s3, "using", 0, (f, n, a, b, c, r) -> using762_153((S3) f)), new Fn(s3, "attach", 2, (f, n, a, b, c, r) -> attach769_154((S3) f, a, b)));
			if (!Rt.is(rt.typeofGlob("module"), "undefined")) {
				Rt.drop(rt.set(rt.glob("module"), "exports", s3.City_77));
			} else {
				Rt.drop(rt.set(rt.glob("window"), "City", s3.City_77));
			}
		}
		return Rt.U;
	}
	static Object need78_11(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t789 = Rt.U;
		Object n_81 = p0;
		Object f_82 = p1;
		if (e.node_9) {
			{
				try {
					{
						return rt.call(rt.glob("require"), f_82);
					}
				} catch (RuntimeException | StackOverflowError x86) {
					Object e_87 = Rt.U;
					Rt.drop((e_87 = rt.caught(x86)));
					{
						if (!(((Rt.truthy(e_87) && Rt.is(rt.get(e_87, "code"), "MODULE_NOT_FOUND")) && (rt.m_indexOf(Rt.str(rt.get(e_87, "message")), rt.m_replace(f_82, rt.pattern(R0, "^.*\\/", ""), "")) >= 0.0)))) {
							Rt.drop(fault89_13(e, n_81, "load", e_87));
						}
						return (Object) null;
					}
				}
			}
		}
		Object g_83 = (!Rt.is(rt.typeofGlob("window"), "undefined") ? rt.glob("window") : rt.glob("globalThis"));
		return (Rt.truthy((t789 = rt.at(g_83, n_81))) ? t789 : (Object) null);
	}
	static Object fault89_13(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t790 = Rt.U; Object t791 = Rt.U; Object t792 = Rt.U; double t793 = 0; Object t795 = Rt.U; Object t796 = Rt.U; Object t797 = Rt.U; Object t798 = Rt.U;
		Object part_92 = p0;
		Object where_93 = p1;
		Object e_94 = p2;
		Object m_95 = Rt.cat(part_92, ": ", (Rt.truthy((t791 = (Rt.truthy((t790 = e_94)) ? rt.get(e_94, "message") : t790))) ? t791 : e_94));
		Object q_96 = rt.at(e.faults_11, m_95);
		if (Rt.truthy(q_96)) {
			{
				Rt.drop(Rt.last(rt.set(t792 = q_96, "n", Rt.box((t793 = Rt.n(rt.get(t792, "n"))) + 1)), t793));
				return Rt.U;
			}
		}
		Rt.drop(rt.put(e.faults_11, m_95, Rt.ob(H794, part_92, Rt.str(where_93), Rt.str((Rt.truthy((t796 = (Rt.truthy((t795 = e_94)) ? rt.get(e_94, "message") : t795))) ? t796 : e_94)), rt.m_join(rt.m_slice(rt.m_split(Rt.str((Rt.truthy((t798 = (Rt.truthy((t797 = e_94)) ? rt.get(e_94, "stack") : t797))) ? t798 : "")), "\n"), Rt.box(0), Rt.box(4)), "\n"), Rt.box(1))));
		if ((Rt.truthy(e.log_12) && Rt.truthy(rt.get(e.log_12, "warn")))) {
			Rt.drop(rt.callM(e.log_12, "warn", Rt.cat("City: ", m_95, " (", where_93, ")")));
		}
		return Rt.U;
	}
	static double hash98_17(S3 e, Object p0, Object p1, int p2) {
		final Rt rt = e.rt;
		Object a_101 = p0;
		Object b_102 = p1;
		int c_103 = p2;
		int h_104 = ((((Rt.i32(Rt.n(a_101)) | 0) * Rt.i32(2654435761.0)) ^ (Rt.i32(((double) ((Rt.i32(Rt.n(b_102)) | 0)) + (double) (77))) * Rt.i32(2246822507.0))) ^ (Rt.i32(((double) ((c_103 | 0)) + (double) (5))) * Rt.i32(3266489909.0)));
		Rt.drop((h_104 = (h_104 ^ (h_104 >>> 15))));
		h_104 = (h_104 * 739982445);
		return Rt.u32((h_104 ^ (h_104 >>> 13)) >>> 0);
	}
	static double r01105_18(S3 e, Object p0, int p1, int p2) {
		final Rt rt = e.rt;
		Object a_108 = p0;
		int b_109 = p1;
		int c_110 = p2;
		return (hash98_17(e, a_108, Rt.box(b_109), c_110) / 4294967296.0);
	}
	static Object now111_19(S3 e) {
		final Rt rt = e.rt;
		return Rt.ob(H799, rt.get(e.S_15, "m"), Rt.box((Math.floor((Rt.n(rt.get(e.S_15, "m")) / 12.0)) + (double) (1))), Rt.box((Rt.n(rt.get(e.S_15, "m")) % 12.0)), Rt.box(Math.floor(((Rt.n(rt.get(e.S_15, "m")) % 12.0) / 3.0))));
	}
	static Object town114_20(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t800 = Rt.U; Object t801 = Rt.U;
		Object b_117 = p0;
		return (Rt.truthy((t801 = (Rt.truthy((t800 = b_117)) ? rt.at(rt.get(e.S_15, "towns"), rt.get(b_117, "t")) : t800))) ? t801 : (Object) null);
	}
	static Object face118_21(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t802 = Rt.U; Object t803 = Rt.U;
		Object i_121 = p0;
		Object b_122 = p1;
		Object t_123 = town114_20(e, b_122);
		Object r_124 = (Rt.truthy((t803 = (Rt.truthy((t802 = b_122)) ? rt.get(b_122, "r4") : t802))) ? t803 : Rt.box(0));
		if (!(Rt.truthy(t_123))) {
			return r_124;
		}
		double dx_125 = (Rt.n(rt.get(t_123, "x")) - (Rt.n(i_121) % (double) (e.W_4)));
		double dz_126 = (Rt.n(rt.get(t_123, "y")) - (double) ((Rt.i32((Rt.n(i_121) / (double) (e.W_4))) | 0)));
		if ((!(Rt.truthy(dx_125)) && !(Rt.truthy(dz_126)))) {
			return r_124;
		}
		double ax_127 = Math.abs(dx_125);
		double az_128 = Math.abs(dz_126);
		if ((ax_127 == az_128)) {
			return Rt.box((Rt.truthy((Rt.n(r_124) % 2.0)) ? ((dz_126 > 0.0) ? 1 : 3) : ((dx_125 > 0.0) ? 0 : 2)));
		}
		return Rt.box(((ax_127 > az_128) ? ((dx_125 > 0.0) ? 0 : 2) : ((dz_126 > 0.0) ? 1 : 3)));
	}
	static double base129_25(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object i_132 = p0;
		Object y_133 = rt.at(rt.get(e.ter_16, "type"), i_132);
		return (Rt.same(y_133, 0) ? 48.0 : (Rt.same(y_133, 1) ? 57.0 : (Rt.same(y_133, 7) ? 60.0 : ((double) (58) + (rt.nat(rt.get(e.ter_16, "lvl"), i_132) * 6.0)))));
	}
	static Object flatAt134_26(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t804 = Rt.U;
		Object i_137 = p0;
		return (Rt.truthy((t804 = rt.at(rt.get(e.S_15, "bl"), i_137))) ? t804 : rt.at(rt.get(e.S_15, "rd"), i_137));
	}
	static double landH138_27(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_141 = p0;
		Object bz_142 = p1;
		int tx_143 = (Rt.i32(Rt.n(bx_141)) >> 4);
		int tz_144 = (Rt.i32(Rt.n(bz_142)) >> 4);
		double i_145 = ((double) (tx_143) + ((double) (tz_144) * (double) (e.W_4)));
		if ((Rt.truthy(flatAt134_26(e, Rt.box(i_145))) && (rt.nat(rt.get(e.ter_16, "type"), i_145) > 1.0))) {
			return base129_25(e, Rt.box(i_145));
		}
		double fx_146 = ((Rt.n(bx_141) - 7.5) / (double) (e.T_7));
		double fz_147 = ((Rt.n(bz_142) - 7.5) / (double) (e.T_7));
		double X_148 = Math.floor(fx_146);
		double Z_149 = Math.floor(fz_147);
		double a_150 = (fx_146 - X_148);
		double b_151 = (fz_147 - Z_149);
		double h_153 = Num.round(((((q154_29(e, X_148, Z_149) * (1.0 - a_150)) + (q154_29(e, (X_148 + (double) (1)), Z_149) * a_150)) * (1.0 - b_151)) + (((q154_29(e, X_148, (Z_149 + (double) (1))) * (1.0 - a_150)) + (q154_29(e, (X_148 + (double) (1)), (Z_149 + (double) (1))) * a_150)) * b_151)));
		if (((rt.nat(rt.get(e.ter_16, "type"), i_145) > 1.0) && !Rt.same(rt.at(rt.get(e.ter_16, "type"), i_145), 7))) {
			h_153 = Math.max(63.0, h_153);
		}
		if (Rt.same(rt.at(rt.get(e.ter_16, "type"), i_145), 7)) {
			h_153 = Math.min(60.0, h_153);
		}
		return h_153;
	}
	static double q154_29(S3 e, double p0, double p1) {
		final Rt rt = e.rt;
		double x_157 = p0;
		double z_158 = p1;
		return base129_25(e, Rt.box((Math.min(((double) (e.W_4) - 1.0), Math.max(0.0, x_157)) + (Math.min(((double) (e.H_5) - 1.0), Math.max(0.0, z_158)) * (double) (e.W_4)))));
	}
	static double pad159_33(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object i_162 = p0;
		return base129_25(e, i_162);
	}
	static Object sig163_34(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t805 = Rt.U; Object t806 = Rt.U;
		Object i_166 = p0;
		double n_167 = 0.0;
		if ((rt.nat(rt.get(e.ter_16, "type"), i_166) > 1.0)) {
			n_167 = ((double) ((Rt.truthy(flatAt134_26(e, i_166)) ? 1 : 0)) + (Rt.nOr(rt.at(rt.get(e.S_15, "rd"), i_166), 0.0) * 2.0));
		}
		Object p_168 = (Rt.truthy((t806 = (Rt.truthy((t805 = rt.get(e.S_15, "places"))) ? rt.get(rt.get(e.S_15, "places"), "trees") : t805))) ? rt.at(rt.get(rt.get(e.S_15, "places"), "trees"), i_166) : t806);
		return Rt.cat(Rt.str(n_167), (Rt.truthy(p_168) ? Rt.cat("t", p_168) : ""));
	}
	static Object tile169_35(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t808 = Rt.U; Object t809 = Rt.U;
		Object i_172 = p0;
		double x0_173 = ((Rt.n(i_172) % (double) (e.W_4)) * (double) (e.T_7));
		double z0_174 = ((double) ((Rt.i32((Rt.n(i_172) / (double) (e.W_4))) | 0)) * (double) (e.T_7));
		Object ground_175 = rt.make("Int16Array", Rt.box(256));
		Object top_176 = Rt.arr();
		Object ty_177 = rt.at(rt.get(e.ter_16, "type"), i_172);
		Object blocks_178 = Rt.arr();
		boolean wet_179 = ((Rt.n(ty_177) < 2.0) || Rt.same(ty_177, 7));
		Object water_180 = Rt.arr();
		boolean any_181 = false;
		{
			int c_185 = 0;
			for (; ((double) (c_185) < 256.0); Rt.drop((c_185++))) {
				{
					double y_187 = landH138_27(e, Rt.box((x0_173 + ((double) (c_185) % 16.0))), Rt.box((z0_174 + (double) ((c_185 >> 4)))));
					Rt.drop(rt.nput(ground_175, c_185, y_187));
					boolean w_188 = (y_187 < (double) (e.SEA_8));
					any_181 = (any_181 || w_188);
					Rt.drop(rt.m_push(water_180, Rt.box(w_188)));
					Rt.drop(rt.m_push(top_176, ((Rt.same(rt.at(rt.get(e.S_15, "rd"), i_172), 1) && !(wet_179)) ? "path" : rt.at(e.TOP_26, ty_177))));
				}
			}
		}
		if (Rt.same(rt.at(rt.get(e.S_15, "rd"), i_172), 2)) {
			{
				int c_190 = 0;
				for (; ((double) (c_190) < 256.0); Rt.drop((c_190++))) {
					if ((((double) ((c_190 >> 4)) > 5.0) && ((double) ((c_190 >> 4)) < 10.0))) {
						Rt.drop(rt.m_push(blocks_178, Rt.ob(H807, Rt.box((x0_173 + ((double) (c_190) % 16.0))), Rt.box(63), Rt.box((z0_174 + (double) ((c_190 >> 4)))), "oak", "sl", Rt.box(0))));
					}
				}
			}
		}
		Object kind_182 = (Rt.truthy((t809 = (Rt.truthy((t808 = rt.get(e.S_15, "places"))) ? rt.get(rt.get(e.S_15, "places"), "trees") : t808))) ? rt.at(rt.get(rt.get(e.S_15, "places"), "trees"), i_172) : t809);
		Object n_183 = ((Rt.truthy(flatAt134_26(e, i_172)) || wet_179) ? Rt.box(0) : (Rt.truthy(kind_182) ? Rt.box(2) : rt.at(rt.get(e.ter_16, "tree"), i_172)));
		{
			int k_192 = 0;
			for (; ((double) (k_192) < Rt.n(n_183)); Rt.drop((k_192++))) {
				{
					double dx_194 = ((double) (3) + (hash98_17(e, i_172, Rt.box(k_192), 1) % 10.0));
					double dz_195 = ((double) (3) + (hash98_17(e, i_172, Rt.box(k_192), 2) % 10.0));
					Object y_196 = rt.at(ground_175, (dx_194 + (dz_195 * 16.0)));
					double h_197 = ((double) (4) + (hash98_17(e, i_172, Rt.box(k_192), 3) % 3.0));
					boolean pine_198 = (Rt.same(rt.at(rt.get(e.ter_16, "tree"), i_172), 3) || Rt.same(kind_182, 3));
					{
						int a_200 = 1;
						for (; ((double) (a_200) <= h_197); Rt.drop((a_200++))) {
							Rt.drop(rt.m_push(blocks_178, Rt.ob(H810, Rt.box((x0_173 + dx_194)), Rt.add(y_196, Rt.box(a_200)), Rt.box((z0_174 + dz_195)), (pine_198 ? "sprucelog" : "oaklog"))));
						}
					}
					{
						double a_202 = (h_197 - 1.0);
						for (; (a_202 <= (h_197 + (double) (2))); Rt.drop((a_202++))) {
							{
								int R_204 = ((a_202 > h_197) ? 1 : 2);
								{
									double p_206 = (-(double) (R_204));
									for (; (p_206 <= (double) (R_204)); Rt.drop((p_206++))) {
										{
											double q_208 = (-(double) (R_204));
											for (; (q_208 <= (double) (R_204)); Rt.drop((q_208++))) {
												if ((((Rt.truthy(p_206) || Rt.truthy(q_208)) || (a_202 > h_197)) && ((Math.abs(p_206) + Math.abs(q_208)) < ((double) (R_204) * 2.0)))) {
													Rt.drop(rt.m_push(blocks_178, Rt.ob(H810, Rt.box(((x0_173 + dx_194) + p_206)), Rt.add(y_196, Rt.box(a_202)), Rt.box(((z0_174 + dz_195) + q_208)), (pine_198 ? "pine" : "leaf"))));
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
		return Rt.ob(H812, ground_175, top_176, (Rt.same(ty_177, 2) ? "sand" : ((Rt.n(ty_177) > 4.0) ? "stone" : "dirt")), (any_181 ? water_180 : (Object) null), blocks_178);
	}
	static Object box209_45(S3 e, Object p0, double p1, double p2, double p3, Object p4, Object p5, Object p6) {
		final Rt rt = e.rt;
		S211 s211 = new S211(e);
		s211.p_212 = p0;
		double a_213 = p1;
		double b_214 = p2;
		double h_215 = p3;
		Object wall_216 = p4;
		Object roof_217 = p5;
		Object cloth_218 = p6;
		s211.o_219 = Rt.arr();
		s211.y_220 = rt.get(s211.p_212, "y");
		double c0_221 = a_213;
		double c1_222 = b_214;
		int m_224 = (Rt.i32((a_213 + b_214)) >> 1);
		Object D_225 = rt.at(Rt.arr(Rt.arr(Rt.box(c1_222), Rt.box(m_224)), Rt.arr(Rt.box(m_224), Rt.box(c1_222)), Rt.arr(Rt.box(c0_221), Rt.box(m_224)), Rt.arr(Rt.box(m_224), Rt.box(c0_221))), rt.get(s211.p_212, "r"));
		{
			double z_239 = c0_221;
			for (; (z_239 <= c1_222); Rt.drop((z_239++))) {
				{
					double x_241 = c0_221;
					for (; (x_241 <= c1_222); Rt.drop((x_241++))) {
						{
							boolean e_243 = ((((x_241 == c0_221) || (z_239 == c0_221)) || (x_241 == c1_222)) || (z_239 == c1_222));
							Rt.drop(put226_46(s211, x_241, 0.0, z_239, "cobble", Rt.U, Rt.U, Rt.U));
							if (e_243) {
								{
									int k_245 = 1;
									for (; ((double) (k_245) <= h_215); Rt.drop((k_245++))) {
										{
											if (((Rt.same(x_241, rt.at(D_225, 0)) && Rt.same(z_239, rt.at(D_225, 1))) && ((double) (k_245) < 3.0))) {
												{
													if ((k_245 == 1)) {
														Rt.drop(put226_46(s211, x_241, 1.0, z_239, "door", "do", rt.get(s211.p_212, "r"), Rt.U));
													}
													continue;
												}
											}
											boolean mid_247 = (((x_241 == m_224) || (z_239 == m_224)) && (((double) (k_245) % 4.0) == 2));
											Rt.drop(put226_46(s211, x_241, (double) (k_245), z_239, (mid_247 ? "glass" : wall_216), (mid_247 ? "pl" : ""), Rt.box((((z_239 == c0_221) || (z_239 == c1_222)) ? 0 : 1)), Rt.U));
										}
									}
								}
							}
						}
					}
				}
			}
		}
		{
			int k_250 = 0;
			for (; ((c0_221 + (double) (k_250)) <= (c1_222 - (double) (k_250))); Rt.drop((k_250++))) {
				{
					double z_252 = (c0_221 + (double) (k_250));
					for (; (z_252 <= (c1_222 - (double) (k_250))); Rt.drop((z_252++))) {
						{
							double x_254 = (c0_221 + (double) (k_250));
							for (; (x_254 <= (c1_222 - (double) (k_250))); Rt.drop((x_254++))) {
								if (((((x_254 == (c0_221 + (double) (k_250))) || (z_252 == (c0_221 + (double) (k_250)))) || (x_254 == (c1_222 - (double) (k_250)))) || (z_252 == (c1_222 - (double) (k_250))))) {
									Rt.drop(put226_46(s211, x_254, ((h_215 + (double) (1)) + (double) ((k_250 >> 1))), z_252, (Rt.truthy(cloth_218) ? "wool" : roof_217), "", Rt.box(0), cloth_218));
								}
							}
						}
					}
				}
			}
		}
		return s211.o_219;
	}
	static Object put226_46(S211 e, double p0, double p1, double p2, Object p3, Object p4, Object p5, Object p6) {
		final Rt rt = e.rt;
		Object t814 = Rt.U;
		double dx_229 = p0;
		double dy_230 = p1;
		double dz_231 = p2;
		Object t_232 = p3;
		Object s_233 = p4;
		Object r_234 = p5;
		Object c_235 = p6;
		Object q_236 = Rt.ob(H810, Rt.add(rt.get(e.p_212, "x0"), Rt.box(dx_229)), Rt.add(e.y_220, Rt.box(dy_230)), Rt.add(rt.get(e.p_212, "z0"), Rt.box(dz_231)), t_232);
		if (Rt.truthy(s_233)) {
			{
				Rt.drop(rt.set(q_236, "s", s_233));
				Rt.drop(rt.set(q_236, "r", (Rt.truthy((t814 = r_234)) ? t814 : Rt.box(0))));
			}
		}
		if (Rt.truthy(c_235)) {
			Rt.drop(rt.set(q_236, "c", c_235));
		}
		Rt.drop(rt.m_push(e.o_219, q_236));
		return Rt.U;
	}
	static Object standBuild255_50(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t815 = Rt.U;
		S257 s257 = new S257(e);
		Object kind_258 = p0;
		s257.p_259 = p1;
		Object b_260 = rt.get(s257.p_259, "b");
		Object ruin_261 = rt.get(b_260, "ruin");
		Object o_262 = Rt.arr();
		Object q_263 = Rt.U;
		if (Rt.is(kind_258, "house")) {
			q_263 = box209_45(e, s257.p_259, (4.0 - (double) (((Rt.n(rt.get(b_260, "lv")) > 1.0) ? 1 : 0))), ((double) (11) + (double) (((Rt.n(rt.get(b_260, "lv")) > 1.0) ? 1 : 0))), (3.0 * Math.max(1.0, Math.min(3.0, Rt.nOr(rt.get(b_260, "z"), 1.0)))), (Rt.truthy((t815 = rt.at(e.MAT_28, rt.get(b_260, "m")))) ? t815 : "oak"), "oakroof", Rt.U);
		} else {
			if (Rt.is(kind_258, "farm")) {
				{
					{
						int z_266 = 1;
						for (; ((double) (z_266) < 15.0); Rt.drop((z_266++))) {
							{
								int x_268 = 1;
								for (; ((double) (x_268) < 15.0); Rt.drop((x_268++))) {
									{
										boolean w_270 = (x_268 == 8);
										Rt.drop(rt.m_push(o_262, Rt.ob(H807, Rt.add(rt.get(s257.p_259, "x0"), Rt.box(x_268)), rt.get(s257.p_259, "y"), Rt.add(rt.get(s257.p_259, "z0"), Rt.box(z_266)), (w_270 ? "water" : "farmland"), "lo", Rt.box(0))));
										if (!(w_270)) {
											Rt.drop(rt.m_push(o_262, Rt.ob(H807, Rt.add(rt.get(s257.p_259, "x0"), Rt.box(x_268)), Rt.add(rt.get(s257.p_259, "y"), Rt.box(1)), Rt.add(rt.get(s257.p_259, "z0"), Rt.box(z_266)), "wheat", "x", Rt.box(0))));
										}
									}
								}
							}
						}
					}
					return o_262;
				}
			} else {
				if (Rt.is(kind_258, "well")) {
					{
						{
							int z_273 = 6;
							for (; ((double) (z_273) < 10.0); Rt.drop((z_273++))) {
								{
									int x_275 = 6;
									for (; ((double) (x_275) < 10.0); Rt.drop((x_275++))) {
										{
											boolean e_277 = ((((x_275 == 6) || (z_273 == 6)) || (x_275 == 9)) || (z_273 == 9));
											Rt.drop(rt.m_push(o_262, rt.spread(Rt.ob(H810, Rt.add(rt.get(s257.p_259, "x0"), Rt.box(x_275)), Rt.add(rt.get(s257.p_259, "y"), Rt.box((e_277 ? 1 : 0))), Rt.add(rt.get(s257.p_259, "z0"), Rt.box(z_273)), (e_277 ? "cobble" : "water")), (e_277 ? Rt.ob() : Rt.ob(H819, "lo", Rt.box(0))))));
										}
									}
								}
							}
						}
						return o_262;
					}
				} else {
					if (Rt.is(kind_258, "forge")) {
						q_263 = box209_45(e, s257.p_259, 3.0, 12.0, 4.0, "stone", "slate", Rt.U);
					} else {
						if (Rt.is(kind_258, "market")) {
							q_263 = box209_45(e, s257.p_259, 3.0, 12.0, 3.0, "oak", "oakroof", "#c8453b");
						} else {
							if (Rt.is(kind_258, "temple")) {
								q_263 = box209_45(e, s257.p_259, 2.0, 13.0, 9.0, "stonebrick", "slate", Rt.U);
							} else {
								if (Rt.is(kind_258, "wonder")) {
									q_263 = box209_45(e, s257.p_259, 4.0, 11.0, 30.0, "stonebrick", "slate", Rt.U);
								} else {
									if (Rt.is(kind_258, "shrine")) {
										q_263 = box209_45(e, s257.p_259, 5.0, 10.0, 3.0, "stonebrick", "slate", Rt.U);
									} else {
										q_263 = box209_45(e, s257.p_259, 4.0, 11.0, 4.0, "cobble", "oakroof", Rt.U);
									}
								}
							}
						}
					}
				}
			}
		}
		return (Rt.truthy(ruin_261) ? rt.m_filter(q_263, new Fn(s257, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous278_61((S257) f, a)))) : q_263);
	}
	static boolean anonymous278_61(S257 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object k_281 = p0;
		return ((Rt.n(rt.get(k_281, "y")) - Rt.n(rt.get(e.p_259, "y"))) < ((double) (1) + (hash98_17(u3, rt.get(k_281, "x"), rt.get(k_281, "z"), 3) % 4.0)));
	}
	static Object safe285_65(S3 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object t820 = Rt.U;
		Object part_288 = p0;
		Object where_289 = p1;
		Object f_290 = p2;
		Object alt_291 = p3;
		if (Rt.truthy(part_288)) {
			try {
				{
					Object v_293 = rt.call(f_290, part_288);
					if (((v_293 != Rt.U) && (v_293 != null))) {
						return v_293;
					}
				}
			} catch (RuntimeException | StackOverflowError x294) {
				Object e_295 = Rt.U;
				Rt.drop((e_295 = rt.caught(x294)));
				{
					Rt.drop(fault89_13(e, (Rt.truthy((t820 = rt.get(part_288, "__n"))) ? t820 : where_289), where_289, e_295));
				}
			}
		}
		return rt.call(alt_291);
	}
	static Object land297_66(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S299 s299 = new S299(e);
		s299.f_300 = p0;
		s299.i_301 = p1;
		return safe285_65(e, ((Rt.truthy(rt.get(e.P_17, "Land")) && Rt.truthy(rt.at(rt.get(e.P_17, "Land"), s299.f_300))) ? rt.get(e.P_17, "Land") : (Object) null), Rt.cat("Land.", s299.f_300, " ", s299.i_301), new Fn(s299, "anonymous", 1, (f, n, a, b, c, r) -> anonymous302_66((S299) f, a)), new Fn(s299, "anonymous", 0, (f, n, a, b, c, r) -> anonymous306_66((S299) f)));
	}
	static Object anonymous302_66(S299 e, Object p0) {
		final Rt rt = e.rt;
		Object p_305 = p0;
		return rt.callE(p_305, e.f_300, Rt.many(e.i_301));
	}
	static Object anonymous306_66(S299 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		return rt.callE(u3.standLand_27, e.f_300, Rt.many(e.i_301));
	}
	static Object pad309_67(S3 e, Object p0) {
		final Rt rt = e.rt;
		S311 s311 = new S311(e);
		s311.i_312 = p0;
		return safe285_65(e, ((Rt.truthy(rt.get(e.P_17, "Land")) && Rt.truthy(rt.get(rt.get(e.P_17, "Land"), "plot"))) ? rt.get(e.P_17, "Land") : (Object) null), Rt.cat("Land.plot ", s311.i_312), new Fn(s311, "anonymous", 1, (f, n, a, b, c, r) -> anonymous313_67((S311) f, a)), new Fn(s311, "anonymous", 0, (f, n, a, b, c, r) -> anonymous317_67((S311) f)));
	}
	static Object anonymous313_67(S311 e, Object p0) {
		final Rt rt = e.rt;
		Object p_316 = p0;
		return rt.get(rt.callM(p_316, "plot", e.i_312), "y");
	}
	static Object anonymous317_67(S311 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		return ((Rt.truthy(rt.get(u3.P_17, "Land")) && Rt.truthy(rt.get(rt.get(u3.P_17, "Land"), "height"))) ? height320_68(u3, Rt.box((((Rt.n(e.i_312) % (double) (u3.W_4)) * (double) (u3.T_7)) + (double) (8))), Rt.box((((double) ((Rt.i32((Rt.n(e.i_312) / (double) (u3.W_4))) | 0)) * (double) (u3.T_7)) + (double) (8)))) : Rt.box(base129_25(u3, e.i_312)));
	}
	static Object height320_68(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S322 s322 = new S322(e);
		s322.bx_323 = p0;
		s322.bz_324 = p1;
		s322.bx_323 = Rt.box(((Rt.n(s322.bx_323) < 0.0) ? 0 : ((Rt.n(s322.bx_323) > 1535.0) ? 1535 : (Rt.i32(Rt.n(s322.bx_323)) | 0))));
		s322.bz_324 = Rt.box(((Rt.n(s322.bz_324) < 0.0) ? 0 : ((Rt.n(s322.bz_324) > 1535.0) ? 1535 : (Rt.i32(Rt.n(s322.bz_324)) | 0))));
		return safe285_65(e, ((Rt.truthy(rt.get(e.P_17, "Land")) && Rt.truthy(rt.get(rt.get(e.P_17, "Land"), "height"))) ? rt.get(e.P_17, "Land") : (Object) null), "Land.height", new Fn(s322, "anonymous", 1, (f, n, a, b, c, r) -> anonymous325_68((S322) f, a)), new Fn(s322, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous329_68((S322) f))));
	}
	static Object anonymous325_68(S322 e, Object p0) {
		final Rt rt = e.rt;
		Object p_328 = p0;
		return rt.callM(p_328, "height", e.bx_323, e.bz_324);
	}
	static double anonymous329_68(S322 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		return landH138_27(u3, e.bx_323, e.bz_324);
	}
	static Object plot332_69(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object i_335 = p0;
		Object b_336 = p1;
		return Rt.ob(H821, i_335, Rt.box((Rt.n(i_335) % (double) (e.W_4))), Rt.box((Rt.i32((Rt.n(i_335) / (double) (e.W_4))) | 0)), Rt.box((Rt.n(i_335) % (double) (e.W_4))), Rt.box((Rt.i32((Rt.n(i_335) / (double) (e.W_4))) | 0)), Rt.box(((Rt.n(i_335) % (double) (e.W_4)) * (double) (e.T_7))), Rt.box(((double) ((Rt.i32((Rt.n(i_335) / (double) (e.W_4))) | 0)) * (double) (e.T_7))), pad309_67(e, i_335), face118_21(e, i_335, b_336), b_336, town114_20(e, b_336), Rt.box(e.T_7), Rt.box(e.T_7), e.height_35, e.level_37);
	}
	static Object level337_70(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_340 = p0;
		Object bz_341 = p1;
		return ((Rt.truthy(rt.get(e.P_17, "Land")) && Rt.truthy(rt.get(rt.get(e.P_17, "Land"), "level"))) ? rt.callM(rt.get(e.P_17, "Land"), "level", bx_340, bz_341) : Rt.box(e.SEA_8));
	}
	static Object homeOf342_71(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t822 = Rt.U; Object t823 = Rt.U;
		Object b_345 = p0;
		return (Rt.truthy((t823 = (Rt.truthy((t822 = rt.get(e.S_15, "homes"))) ? rt.at(rt.get(e.S_15, "homes"), rt.get(b_345, "id")) : t822))) ? t823 : (Object) null);
	}
	static Object facts346_72(S3 e, double p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t824 = Rt.U; Object t826 = Rt.U; Object t827 = Rt.U; Object t828 = Rt.U; Object t829 = Rt.U;
		double i_349 = p0;
		Object b_350 = p1;
		Object k_351 = p2;
		Object t_352 = town114_20(e, b_350);
		Object c_353 = (Rt.truthy((t824 = t_352)) ? rt.at(rt.get(e.S_15, "clans"), rt.get(t_352, "clan")) : t824);
		return Rt.ob(H825, b_350, t_352, e.S_15, e.Sim_14, now111_19(e), (Rt.truthy(c_353) ? rt.get(c_353, "col") : "#c8453b"), (Rt.truthy(t_352) ? rt.get(t_352, "tool") : Rt.box(0)), ((Rt.truthy(b_350) && Rt.truthy(rt.get(b_350, "f2"))) ? rt.at(rt.get(e.S_15, "faiths"), rt.get(b_350, "f2")) : (Object) null), (Rt.truthy((t827 = (Rt.truthy((t826 = b_350)) ? rt.get(b_350, "ruin") : t826))) ? t827 : Rt.box(0)), (Rt.truthy((t829 = (Rt.truthy((t828 = b_350)) ? rt.get(b_350, "nm") : t828))) ? t829 : ""), k_351);
	}
	static Object fresh354_76(S3 e) {
		final Rt rt = e.rt;
		Object t830 = Rt.U; Object t831 = Rt.U; Object t832 = Rt.U;
		Object S1_357 = rt.callM(e.Sim_14, "S");
		if (!Rt.same(S1_357, e.S_15)) {
			Rt.drop(begin370_80(e));
		}
		if (((((Rt.same(rt.get(e.S_15, "m"), e.m0_41) && Rt.same(rt.get(e.S_15, "v"), e.v0_42)) && Rt.same(rt.get(e.S_15, "eid"), e.e0_44)) && Rt.same(rt.get(e.S_15, "v2"), e.v1_43)) && Rt.same(rt.get(e.S_15, "bid"), e.b0_45))) {
			return Rt.U;
		}
		e.m0_41 = rt.get(e.S_15, "m");
		e.v0_42 = rt.get(e.S_15, "v");
		e.v1_43 = rt.get(e.S_15, "v2");
		e.e0_44 = rt.get(e.S_15, "eid");
		e.b0_45 = rt.get(e.S_15, "bid");
		e.extra_40 = Rt.ob();
		e.NOW_49 = now111_19(e);
		e.K_48 = (Rt.truthy(rt.get(e.Sim_14, "mod")) ? rt.callM(e.Sim_14, "mod", "stock") : (Object) null);
		if ((Rt.truthy(e.K_48) && !(Rt.truthy(rt.get(e.K_48, "mark"))))) {
			e.K_48 = (Object) null;
		}
		Object q_358 = (Rt.truthy((t830 = rt.get(e.S_15, "places"))) ? t830 : Rt.ob());
		for (It i366 = rt.iter((Rt.truthy((t831 = rt.get(q_358, "golems"))) ? t831 : Rt.arr())); i366.next(); ) {
			Object g_367 = i366.v;
			Rt.drop(add360_78(e, rt.get(g_367, "i"), "golem", g_367));
		}
		for (It i368 = rt.iter((Rt.truthy((t832 = rt.get(q_358, "oaks"))) ? t832 : Rt.arr())); i368.next(); ) {
			Object o_369 = i368.v;
			Rt.drop(add360_78(e, rt.get(o_369, "i"), "oak", o_369));
		}
		return Rt.U;
	}
	static Object add360_78(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t833 = Rt.U;
		Object i_363 = p0;
		Object kind_364 = p1;
		Object o_365 = p2;
		if (((Rt.n(i_363) >= 0.0) && (Rt.n(i_363) < e.N_6))) {
			Rt.drop(rt.m_push(rt.put(e.extra_40, i_363, (Rt.truthy((t833 = rt.at(e.extra_40, i_363))) ? t833 : Rt.arr())), Rt.ob(H834, kind_364, o_365)));
		}
		return Rt.U;
	}
	static Object begin370_80(S3 e) {
		final Rt rt = e.rt;
		Rt.drop(rt.m_clear(e.keep_66));
		e.S_15 = rt.callM(e.Sim_14, "S");
		e.ter_16 = rt.callM(e.Sim_14, "ter");
		e.m0_41 = Rt.box((-1));
		e.extra_40 = (Object) null;
		{
			final Object o373 = e.P_17;
			for (String i373 : rt.keysIn(o373)) {
				if (!rt.still(o373, i373)) continue;
				Object n_374 = i373;
				{
					Object p_376 = rt.at(e.P_17, n_374);
					if (!(Rt.truthy(p_376))) {
						continue;
					}
					try {
						{
							if (Rt.truthy(rt.get(p_376, "init"))) {
								Rt.drop(rt.callM(p_376, "init", e.ter_16, rt.get(e.S_15, "seed"), e.Sim_14));
							}
							if (Rt.truthy(rt.get(p_376, "attach"))) {
								Rt.drop(rt.callM(p_376, "attach", e.Sim_14, e.City_77));
							}
						}
					} catch (RuntimeException | StackOverflowError x378) {
						Object e_379 = Rt.U;
						Rt.drop((e_379 = rt.caught(x378)));
						{
							Rt.drop(fault89_13(e, n_374, "start", e_379));
							if (Rt.is(n_374, "Land")) {
								Rt.drop(rt.set(e.P_17, "Land", (Object) null));
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object none381_84(S3 e) {
		final Rt rt = e.rt;
		return "";
	}
	static Object sLand384_85(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_387 = p0;
		return rt.callM(p_387, "sig", e.at_56);
	}
	static Object sWorks388_85(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t835 = Rt.U;
		Object p_391 = p0;
		return (Rt.truthy((t835 = rt.callM(p_391, "sig", e.Sim_14, e.at_56))) ? t835 : "");
	}
	static Object sWalls392_85(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t836 = Rt.U;
		Object p_395 = p0;
		return (Rt.truthy((t836 = rt.callM(p_395, "sig", e.at_56))) ? t836 : "");
	}
	static Object sHouse396_85(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object p_399 = p0;
		return rt.callM(p_399, "sig", rt.at(rt.get(e.S_15, "bl"), e.at_56), homeOf342_71(e, rt.at(rt.get(e.S_15, "bl"), e.at_56)), e.NOW_49);
	}
	static Object sMark400_85(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t837 = Rt.U;
		Object p_403 = p0;
		return (Rt.truthy((t837 = rt.callM(p_403, "mark", e.at_56))) ? t837 : Rt.box(0));
	}
	static Object Land404_86(S3 e) {
		final Rt rt = e.rt;
		return rt.callM(e.standLand_27, "sig", e.at_56);
	}
	static Object call407_87(S3 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object t838 = Rt.U;
		Object part_410 = p0;
		Object name_411 = p1;
		Object f_412 = p2;
		Object alt_413 = p3;
		try {
			{
				Object v_415 = rt.call(f_412, part_410);
				return (((v_415 == Rt.U) || (v_415 == null)) ? rt.call(alt_413) : v_415);
			}
		} catch (RuntimeException | StackOverflowError x416) {
			Object e_417 = Rt.U;
			Rt.drop((e_417 = rt.caught(x416)));
			{
				Rt.drop(fault89_13(e, (Rt.truthy((t838 = rt.get(part_410, "__n"))) ? t838 : name_411), Rt.cat(name_411, " ", e.at_56), e_417));
				return rt.call(alt_413);
			}
		}
	}
	static Object sig419_88(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t839 = Rt.U; Object t840 = Rt.U; Object t841 = Rt.U; Object t842 = Rt.U;
		Object i_422 = p0;
		Rt.drop(fresh354_76(e));
		e.at_56 = i_422;
		Object b_423 = rt.at(rt.get(e.S_15, "bl"), i_422);
		Object s_424 = ((Rt.truthy(rt.get(e.P_17, "Land")) && Rt.truthy(rt.get(rt.get(e.P_17, "Land"), "sig"))) ? call407_87(e, rt.get(e.P_17, "Land"), "Land.sig", e.sLand_51, rt.get(e.slow_57, "Land")) : rt.callM(e.standLand_27, "sig", i_422));
		Object v_425 = Rt.U;
		if ((Rt.truthy(e.K_48) && Rt.truthy((v_425 = call407_87(e, e.K_48, "stock.mark", e.sMark_55, e.none_50))))) {
			Rt.drop((s_424 = Rt.cat(s_424, Rt.cat("*", v_425))));
		}
		if (Rt.truthy(b_423)) {
			{
				Rt.drop((s_424 = Rt.cat(s_424, Rt.cat("|", rt.get(b_423, "k"), rt.get(b_423, "id"), (Rt.truthy(rt.get(b_423, "ruin")) ? "R" : "")))));
				if (Rt.is(rt.get(b_423, "k"), "house")) {
					{
						v_425 = ((Rt.truthy(rt.get(e.P_17, "House")) && Rt.truthy(rt.get(rt.get(e.P_17, "House"), "sig"))) ? call407_87(e, rt.get(e.P_17, "House"), "House.sig", e.sHouse_54, e.none_50) : "");
						Rt.drop((s_424 = Rt.cat(s_424, (!Rt.is(v_425, "") ? Rt.cat(":", v_425) : Rt.cat(",", (Rt.truthy((t841 = rt.get(b_423, "lv"))) ? t841 : Rt.box(0)), (Rt.truthy((t840 = rt.get(b_423, "z"))) ? t840 : Rt.box(0)), (Rt.truthy((t839 = rt.get(b_423, "m"))) ? t839 : ""))))));
					}
				}
			}
		}
		if ((Rt.truthy(rt.get(e.P_17, "Works")) && Rt.truthy(rt.get(rt.get(e.P_17, "Works"), "sig")))) {
			{
				if (Rt.truthy((v_425 = call407_87(e, rt.get(e.P_17, "Works"), "Works.sig", e.sWorks_52, e.none_50)))) {
					Rt.drop((s_424 = Rt.cat(s_424, Rt.cat("+", v_425))));
				}
			}
		} else {
			if (Rt.truthy(rt.at(e.extra_40, i_422))) {
				for (It i429 = rt.iter(rt.at(e.extra_40, i_422)); i429.next(); ) {
					Object e_430 = i429.v;
					Rt.drop((s_424 = Rt.cat(s_424, Rt.cat("+", rt.get(e_430, "kind"), (Rt.truthy((t842 = rt.get(rt.get(e_430, "o"), "id"))) ? t842 : Rt.box(0))))));
				}
			}
		}
		if (((Rt.truthy(rt.get(e.P_17, "Walls")) && Rt.truthy(rt.get(rt.get(e.P_17, "Walls"), "sig"))) && Rt.truthy((v_425 = call407_87(e, rt.get(e.P_17, "Walls"), "Walls.sig", e.sWalls_53, e.none_50))))) {
			Rt.drop((s_424 = Rt.cat(s_424, Rt.cat("#", v_425))));
		}
		return (Rt.is(Rt.typeof(s_424), "string") ? s_424 : Rt.cat("", s_424));
	}
	static Object put431_98(S3 e, Object p0, Object p1, double p2, double p3, boolean p4, Object p5) {
		final Rt rt = e.rt;
		Object t843 = Rt.U; double t844 = 0;
		Object list_434 = p0;
		Object src_435 = p1;
		double x0_436 = p2;
		double z0_437 = p3;
		boolean over_438 = p4;
		Object cut_439 = p5;
		{
			int n_441 = 0;
			for (; ((double) (n_441) < rt.nlen(src_435)); Rt.drop((n_441++))) {
				{
					Object b_443 = rt.at(src_435, n_441);
					double dx_444 = (Rt.n(rt.get(b_443, "x")) - x0_436);
					double dz_445 = (Rt.n(rt.get(b_443, "z")) - z0_437);
					if (!(((((((dx_444 >= 0.0) && (dz_445 >= 0.0)) && (dx_444 < 16.0)) && (dz_445 < 16.0)) && (Rt.n(rt.get(b_443, "y")) > (double) ((-64)))) && (Rt.n(rt.get(b_443, "y")) < 320.0)))) {
						{
							if (Rt.truthy(cut_439)) {
								Rt.drop(Rt.last(rt.set(t843 = cut_439, "n", Rt.box((t844 = Rt.n(rt.get(t843, "n"))) + 1)), t844));
							}
							continue;
						}
					}
					double k_446 = (((Rt.n(Rt.add(rt.get(b_443, "y"), Rt.box(64))) * 256.0) + (dz_445 * 16.0)) + dx_444);
					if (Rt.same(rt.at(e.stampA_61, k_446), e.tick_63)) {
						{
							if (over_438) {
								Rt.drop(rt.put(list_434, rt.at(e.slot_62, k_446), b_443));
							}
						}
					} else {
						{
							Rt.drop(rt.nput(e.stampA_61, k_446, (double) (e.tick_63)));
							Rt.drop(rt.put(e.slot_62, k_446, rt.len(list_434)));
							Rt.drop(rt.m_push(list_434, b_443));
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object parts450_99(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t845 = Rt.U; Object t847 = Rt.U; Object t848 = Rt.U; Object t849 = Rt.U;
		S452 s452 = new S452(e);
		s452.i_453 = p0;
		s452.b_454 = rt.at(rt.get(e.S_15, "bl"), s452.i_453);
		Object o_455 = Rt.arr();
		if (Rt.truthy(rt.get(e.P_17, "Walls"))) {
			{
				Object w_465 = safe285_65(e, rt.get(e.P_17, "Walls"), Rt.cat("Walls.tile ", s452.i_453), new Fn(s452, "anonymous", 1, (f, n, a, b, c, r) -> anonymous466_101((S452) f, a)), new Fn(s452, "anonymous", 0, (f, n, a, b, c, r) -> anonymous470_101((S452) f)));
				if ((Rt.truthy(w_465) && Rt.truthy(rt.len(w_465)))) {
					Rt.drop(rt.m_push(o_455, Rt.arr("Walls", w_465, "wall")));
				}
			}
		}
		if ((Rt.truthy(s452.b_454) && Rt.is(rt.get(s452.b_454, "k"), "house"))) {
			{
				S473 s473 = new S473(s452);
				s473.p_474 = plot332_69(e, s452.i_453, s452.b_454);
				Rt.drop(rt.m_push(o_455, Rt.arr("House", safe285_65(e, rt.get(e.P_17, "House"), Rt.cat("House.build ", s452.i_453), new Fn(s473, "anonymous", 1, (f, n, a, b, c, r) -> anonymous475_102((S473) f, a)), new Fn(s473, "anonymous", 0, (f, n, a, b, c, r) -> anonymous479_102((S473) f))), "house")));
			}
		}
		Object list_457 = ((Rt.truthy(rt.get(e.P_17, "Works")) && Rt.truthy(rt.get(rt.get(e.P_17, "Works"), "at"))) ? safe285_65(e, rt.get(e.P_17, "Works"), Rt.cat("Works.at ", s452.i_453), new Fn(s452, "anonymous", 1, (f, n, a, b, c, r) -> anonymous482_103((S452) f, a)), new Fn(s452, "anonymous", 0, (f, n, a, b, c, r) -> anonymous486_103((S452) f))) : (Object) null);
		if (Rt.truthy(list_457)) {
			for (It i489 = rt.iter(list_457); i489.next(); ) {
				S489 s489 = new S489(s452);
				Rt.drop((s489.e_490 = i489.v));
				{
					S491 s491 = new S491(s489);
					s491.p_492 = plot332_69(e, s452.i_453, (Rt.truthy((t845 = s452.b_454)) ? t845 : Rt.ob(H846, (Rt.truthy((t849 = (Rt.truthy((t848 = (Rt.truthy((t847 = rt.get(s489.e_490, "facts"))) ? rt.get(rt.get(s489.e_490, "facts"), "t") : t847))) ? rt.get(rt.get(rt.get(s489.e_490, "facts"), "t"), "id") : t848))) ? t849 : rt.at(rt.callM(e.Sim_14, "own"), s452.i_453)), Rt.box((hash98_17(e, s452.i_453, Rt.box(9), 0) % 4.0)))));
					Rt.drop(rt.m_push(o_455, Rt.arr("Works", safe285_65(e, rt.get(e.P_17, "Works"), Rt.cat("Works.build ", rt.get(s489.e_490, "kind"), " ", s452.i_453), new Fn(s491, "anonymous", 1, (f, n, a, b, c, r) -> anonymous493_104((S491) f, a)), new Fn(s491, "anonymous", 0, (f, n, a, b, c, r) -> anonymous497_104((S491) f))), rt.get(s489.e_490, "kind"))));
				}
			}
		} else {
			if ((Rt.truthy(s452.b_454) && !Rt.is(rt.get(s452.b_454, "k"), "house"))) {
				Rt.drop(rt.m_push(o_455, Rt.arr("Works", stand458_100(s452, rt.get(s452.b_454, "k"), plot332_69(e, s452.i_453, s452.b_454)), rt.get(s452.b_454, "k"))));
			}
		}
		return o_455;
	}
	static Object stand458_100(S452 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object k_461 = p0;
		Object p_462 = p1;
		Object q_463 = standBuild255_50(u3, k_461, p_462);
		Rt.drop(rt.set(q_463, "stand", Rt.box(1)));
		return q_463;
	}
	static Object anonymous466_101(S452 e, Object p0) {
		final Rt rt = e.rt;
		Object p_469 = p0;
		return rt.callM(p_469, "tile", e.i_453);
	}
	static Object anonymous470_101(S452 e) {
		final Rt rt = e.rt;
		return Rt.arr();
	}
	static Object anonymous475_102(S473 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		final S452 u452 = e.up;
		Object q_478 = p0;
		return rt.callM(q_478, "build", e.p_474, homeOf342_71(u3, u452.b_454), u3.NOW_49);
	}
	static Object anonymous479_102(S473 e) {
		final Rt rt = e.rt;
		final S452 u452 = e.up;
		return stand458_100(u452, "house", e.p_474);
	}
	static Object anonymous482_103(S452 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t850 = Rt.U;
		Object p_485 = p0;
		return (Rt.truthy((t850 = rt.m_at(p_485, u3.Sim_14, e.i_453))) ? t850 : Rt.arr());
	}
	static Object anonymous486_103(S452 e) {
		final Rt rt = e.rt;
		return (Object) null;
	}
	static Object anonymous493_104(S491 e, Object p0) {
		final Rt rt = e.rt;
		final S489 u489 = e.up;
		Object q_496 = p0;
		return rt.callM(q_496, "build", rt.get(u489.e_490, "kind"), e.p_492, rt.get(u489.e_490, "facts"));
	}
	static Object anonymous497_104(S491 e) {
		final Rt rt = e.rt;
		final S452 u452 = e.up.up;
		return ((Rt.truthy(u452.b_454) && !Rt.is(rt.get(u452.b_454, "k"), "house")) ? stand458_100(u452, rt.get(u452.b_454, "k"), e.p_492) : Rt.arr());
	}
	static Object tile500_108(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t852 = Rt.U; Object t854 = Rt.U; Object t855 = Rt.U;
		S502 s502 = new S502(e);
		Object i_503 = p0;
		Object s_504 = sig419_88(e, i_503);
		Object old_505 = rt.m_get(e.keep_66, i_503);
		if ((Rt.truthy(old_505) && Rt.same(rt.get(old_505, "sig"), s_504))) {
			return old_505;
		}
		Object l_506 = land297_66(e, "tile", i_503);
		double x0_507 = ((Rt.n(i_503) % (double) (e.W_4)) * (double) (e.T_7));
		double z0_508 = ((double) ((Rt.i32((Rt.n(i_503) / (double) (e.W_4))) | 0)) * (double) (e.T_7));
		Object out_509 = Rt.arr();
		Object cut_510 = Rt.ob(H851, Rt.box(0));
		Object mv_511 = Rt.arr();
		s502.fx_512 = Rt.arr();
		Object sp_513 = Rt.arr();
		Object ps_514 = parts450_99(e, i_503);
		Rt.drop((e.tick_63++));
		for (It i524 = rt.iter(ps_514); i524.next(); ) {
			Object p_525 = i524.v;
			{
				Object q_527 = rt.at(p_525, 1);
				Rt.drop(put431_98(e, out_509, q_527, x0_507, z0_508, false, cut_510));
				if (Rt.truthy(rt.get(q_527, "parts"))) {
					for (It i528 = rt.iter(rt.get(q_527, "parts")); i528.next(); ) {
						Object e_529 = i528.v;
						Rt.drop(rt.m_push(mv_511, e_529));
					}
				}
				if (Rt.truthy(rt.get(q_527, "spots"))) {
					for (It i530 = rt.iter(rt.get(q_527, "spots")); i530.next(); ) {
						Object e_531 = i530.v;
						Rt.drop(rt.m_push(sp_513, e_531));
					}
				} else {
					if ((Rt.truthy(rt.get(q_527, "facts")) && Rt.truthy(rt.get(rt.get(q_527, "facts"), "spots")))) {
						for (It i532 = rt.iter(rt.get(rt.get(q_527, "facts"), "spots")); i532.next(); ) {
							Object e_533 = i532.v;
							Rt.drop(rt.m_push(sp_513, e_533));
						}
					}
				}
				Rt.drop(smoke517_110(s502, ((Rt.truthy(rt.get(q_527, "smoke")) && Rt.is(Rt.typeof(rt.at(rt.get(q_527, "smoke"), 0)), "number")) ? Rt.arr(rt.get(q_527, "smoke")) : rt.get(q_527, "smoke")), "smoke"));
				Rt.drop(smoke517_110(s502, rt.get(q_527, "sails"), "sail"));
				Rt.drop(smoke517_110(s502, rt.get(q_527, "fx"), "smoke"));
			}
		}
		Rt.drop(put431_98(e, out_509, (Rt.truthy((t852 = rt.get(l_506, "blocks"))) ? t852 : Rt.arr()), x0_507, z0_508, false, cut_510));
		Object o_516 = Rt.ob(H853, rt.get(l_506, "ground"), rt.get(l_506, "top"), rt.get(l_506, "under"), (Rt.truthy((t854 = rt.get(l_506, "water"))) ? t854 : (Object) null), out_509, (Rt.truthy((t855 = rt.get(l_506, "wl"))) ? t855 : (Object) null), mv_511, s502.fx_512, rt.m_map(rt.m_filter(s502.fx_512, new Fn(s502, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous534_112((S502) f, a)))), new Fn(s502, "anonymous", 1, (f, n, a, b, c, r) -> anonymous538_112((S502) f, a))), (Rt.truthy(rt.len(sp_513)) ? sp_513 : (Object) null), rt.get(cut_510, "n"), s_504);
		if ((Rt.n(rt.get(e.keep_66, "size")) >= (double) (e.KEEP_67))) {
			Rt.drop(rt.m_delete(e.keep_66, rt.get(rt.callM(rt.m_keys(e.keep_66), "next"), "value")));
		}
		Rt.drop(rt.m_set(e.keep_66, i_503, o_516));
		return o_516;
	}
	static Object smoke517_110(S502 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t856 = Rt.U; Object t858 = Rt.U;
		Object q_520 = p0;
		Object k_521 = p1;
		for (It i522 = rt.iter((Rt.truthy((t856 = q_520)) ? t856 : Rt.arr())); i522.next(); ) {
			Object e_523 = i522.v;
			Rt.drop(rt.m_push(e.fx_512, (Rt.isArray(e_523) ? Rt.ob(H857, k_521, rt.at(e_523, 0), rt.at(e_523, 1), rt.at(e_523, 2)) : rt.plus(rt.spread(Rt.ob(), e_523), "k", (Rt.truthy((t858 = rt.get(e_523, "k"))) ? t858 : k_521)))));
		}
		return Rt.U;
	}
	static boolean anonymous534_112(S502 e, Object p0) {
		final Rt rt = e.rt;
		Object e_537 = p0;
		return Rt.is(rt.get(e_537, "k"), "smoke");
	}
	static Object anonymous538_112(S502 e, Object p0) {
		final Rt rt = e.rt;
		Object e_541 = p0;
		return Rt.arr(rt.get(e_541, "x"), rt.get(e_541, "y"), rt.get(e_541, "z"));
	}
	static Object far542_118(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t860 = Rt.U; Object t861 = Rt.U; Object t862 = Rt.U;
		S544 s544 = new S544(e);
		s544.i_545 = p0;
		Rt.drop(fresh354_76(e));
		Object alt_546 = new Fn(s544, "alt", 0, (f, n, a, b, c, r) -> alt550_119((S544) f));
		Object b_547 = rt.at(rt.get(e.S_15, "bl"), s544.i_545);
		Object o_548 = ((Rt.truthy(rt.get(e.P_17, "Land")) && Rt.truthy(rt.get(rt.get(e.P_17, "Land"), "far"))) ? safe285_65(e, rt.get(e.P_17, "Land"), Rt.cat("Land.far ", s544.i_545), new Fn(s544, "anonymous", 1, (f, n, a, b, c, r) -> anonymous554_120((S544) f, a)), alt_546) : alt550_119(s544));
		Object q_549 = Rt.ob(H859, rt.get(o_548, "y"), rt.get(o_548, "col"), rt.get(o_548, "kind"));
		if (Rt.truthy(b_547)) {
			{
				Rt.drop(rt.set(q_549, "kind", rt.get(b_547, "k")));
				Rt.drop(rt.set(q_549, "col", (Rt.is(rt.get(b_547, "k"), "house") ? (Rt.truthy((t860 = rt.get(b_547, "r"))) ? t860 : rt.get(e.FAR_69, "house")) : (Rt.truthy((t861 = rt.at(e.FAR_69, rt.get(b_547, "k")))) ? t861 : rt.get(e.FAR_69, "other")))));
				if (!Rt.is(rt.get(b_547, "k"), "farm")) {
					Rt.drop(rt.set((t862 = q_549), "y", Rt.add(rt.get(t862, "y"), Rt.box((Rt.is(rt.get(b_547, "k"), "wonder") ? 24 : 5)))));
				}
				if (Rt.truthy(rt.get(b_547, "ruin"))) {
					Rt.drop(rt.set(q_549, "col", "#77796c"));
				}
			}
		} else {
			if (Rt.truthy(rt.at(rt.get(e.S_15, "rd"), s544.i_545))) {
				{
					Rt.drop(rt.set(q_549, "kind", "road"));
					Rt.drop(rt.set(q_549, "col", rt.get(e.FAR_69, "road")));
				}
			}
		}
		e.at_56 = s544.i_545;
		if (((Rt.truthy(rt.get(e.P_17, "Walls")) && Rt.truthy(rt.get(rt.get(e.P_17, "Walls"), "sig"))) && Rt.truthy(call407_87(e, rt.get(e.P_17, "Walls"), "Walls.sig", e.sWalls_53, e.none_50)))) {
			{
				Rt.drop(rt.set(q_549, "kind", "wall"));
				Rt.drop(rt.set(q_549, "col", rt.get(e.FAR_69, "wall")));
				Rt.drop(rt.set(q_549, "y", Rt.add(rt.get(o_548, "y"), Rt.box(5))));
			}
		}
		return q_549;
	}
	static Object alt550_119(S544 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object k_553 = rt.at(u3.KIND_70, rt.at(rt.get(u3.ter_16, "type"), e.i_545));
		return Rt.ob(H859, (((rt.nat(rt.get(u3.ter_16, "type"), e.i_545) < 2.0) || Rt.same(rt.at(rt.get(u3.ter_16, "type"), e.i_545), 7)) ? Rt.box(u3.SEA_8) : pad309_67(u3, e.i_545)), (Rt.truthy(rt.at(rt.get(u3.ter_16, "tree"), e.i_545)) ? rt.get(u3.FAR_69, "tree") : rt.at(u3.FAR_69, k_553)), (Rt.truthy(rt.at(rt.get(u3.ter_16, "tree"), e.i_545)) ? "tree" : k_553));
	}
	static Object anonymous554_120(S544 e, Object p0) {
		final Rt rt = e.rt;
		Object p_557 = p0;
		return rt.callM(p_557, "far", e.i_545);
	}
	static Object people561_124(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t864 = Rt.U;
		S563 s563 = new S563(e);
		s563.tm_564 = p0;
		Rt.drop(fresh354_76(e));
		s563.tm_564 = (Rt.truthy((t864 = s563.tm_564)) ? t864 : Rt.ob());
		return safe285_65(e, ((Rt.truthy(rt.get(e.P_17, "Life")) && Rt.truthy(rt.get(rt.get(e.P_17, "Life"), "people"))) ? rt.get(e.P_17, "Life") : (Object) null), "Life.people", new Fn(s563, "anonymous", 1, (f, n, a, b, c, r) -> anonymous565_125((S563) f, a)), new Fn(s563, "anonymous", 0, (f, n, a, b, c, r) -> anonymous569_125((S563) f)));
	}
	static Object anonymous565_125(S563 e, Object p0) {
		final Rt rt = e.rt;
		Object p_568 = p0;
		return rt.callM(p_568, "people", e.tm_564);
	}
	static Object anonymous569_125(S563 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t865 = Rt.U;
		Object want_572 = (Rt.truthy(rt.get(e.tm_564, "i")) ? rt.make("Set", rt.get(e.tm_564, "i")) : (Object) null);
		Object o_573 = Rt.arr();
		Object c_574 = (Rt.truthy((t865 = rt.get(e.tm_564, "clock"))) ? t865 : Rt.box(0));
		for (It i575 = rt.iter(rt.get(u3.S_15, "people")); i575.next(); ) {
			Object p_576 = i575.v;
			{
				Object t_578 = rt.at(rt.get(u3.S_15, "towns"), rt.get(p_576, "town"));
				Object i_579 = ((Rt.n(rt.get(p_576, "h")) >= 0.0) ? rt.get(p_576, "h") : Rt.add(rt.get(t_578, "x"), Rt.box((Rt.n(rt.get(t_578, "y")) * (double) (u3.W_4)))));
				if ((Rt.truthy(want_572) && !(Rt.truthy(rt.m_has(want_572, i_579))))) {
					continue;
				}
				double a_580 = ((r01105_18(u3, rt.get(p_576, "id"), 1, 0) * 6.283) + ((Rt.n(c_574) * 0.15) * (double) (((r01105_18(u3, rt.get(p_576, "id"), 2, 0) > 0.5) ? 1 : (-1)))));
				double x_581 = ((((Rt.n(i_579) % (double) (u3.W_4)) * (double) (u3.T_7)) + (double) (8)) + (StrictMath.cos(a_580) * 6.9));
				double z_582 = ((((double) ((Rt.i32((Rt.n(i_579) / (double) (u3.W_4))) | 0)) * (double) (u3.T_7)) + (double) (8)) + (StrictMath.sin(a_580) * 6.9));
				Rt.drop(rt.m_push(o_573, Rt.ob(H866, rt.get(p_576, "id"), Rt.box(x_581), Rt.add(height320_68(u3, Rt.box(x_581), Rt.box(z_582)), Rt.box(1)), Rt.box(z_582), Rt.box((a_580 + 1.57)), "walk", "")));
			}
		}
		return o_573;
	}
	static Object cap583_132(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object s_586 = p0;
		return Rt.add(rt.m_toUpperCase(rt.at(s_586, 0)), rt.m_slice(s_586, Rt.box(1)));
	}
	static Object info587593_134(S589 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t867 = Rt.U; Object t869 = Rt.U; Object t870 = Rt.U; Object t871 = Rt.U; Object t872 = Rt.U; Object t874 = Rt.U; Object t875 = Rt.U; Object t876 = Rt.U; Object t877 = Rt.U; Object t878 = Rt.U; Object t880 = Rt.U; Object t881 = Rt.U; Object t882 = Rt.U; Object t883 = Rt.U;
		Rt.drop(fresh354_76(u3));
		e.tx_594 = Math.floor((Rt.n(e.bx_590) / (double) (u3.T_7)));
		e.tz_595 = Math.floor((Rt.n(e.bz_592) / (double) (u3.T_7)));
		if (!(((((e.tx_594 >= 0.0) && (e.tz_595 >= 0.0)) && (e.tx_594 < (double) (u3.W_4))) && (e.tz_595 < (double) (u3.H_5))))) {
			return (Object) null;
		}
		e.i_596 = (e.tx_594 + (e.tz_595 * (double) (u3.W_4)));
		e.b_597 = rt.at(rt.get(u3.S_15, "bl"), e.i_596);
		e.own_598 = rt.at(rt.callM(u3.Sim_14, "own"), e.i_596);
		e.why_599 = Rt.arr();
		Object x_600 = rt.at(u3.extra_40, e.i_596);
		e.ids_601 = rt.make("Set");
		if ((Rt.truthy(rt.get(u3.P_17, "Walls")) && Rt.truthy(rt.get(rt.get(u3.P_17, "Walls"), "info")))) {
			{
				Object w_629 = safe285_65(u3, rt.get(u3.P_17, "Walls"), "Walls.info", new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous630_136((S589) f, a)), new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> anonymous634_136((S589) f)));
				if (Rt.truthy(w_629)) {
					{
						for (It i638 = rt.iter((Rt.truthy((t867 = rt.get(w_629, "why"))) ? t867 : Rt.arr())); i638.next(); ) {
							Object q_639 = i638.v;
							Rt.drop(add609_135(e, rt.get(q_639, "y"), rt.get(q_639, "t"), rt.get(q_639, "e")));
						}
						return Rt.ob(H868, "wall", (Rt.truthy((t869 = rt.get(w_629, "id"))) ? t869 : e.own_598), (Rt.truthy((t870 = rt.get(w_629, "title"))) ? t870 : "The town wall"), Rt.box(e.i_596), (Rt.truthy((t872 = (Rt.truthy((t871 = rt.get(w_629, "t"))) ? t871 : rt.get(w_629, "id")))) ? t872 : e.own_598), Rt.arr(), e.why_599);
					}
				}
			}
		}
		if (((Rt.truthy(rt.get(u3.P_17, "Works")) && Rt.truthy(rt.get(rt.get(u3.P_17, "Works"), "about"))) && (!(Rt.truthy(e.b_597)) || !Rt.is(rt.get(e.b_597, "k"), "house")))) {
			{
				Object L_648 = safe285_65(u3, rt.get(u3.P_17, "Works"), "Works.at", new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous649_138((S589) f, a)), new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> anonymous653_138((S589) f)));
				for (It i656 = rt.iter(L_648); i656.next(); ) {
					S656 s656 = new S656(e);
					Rt.drop((s656.e_657 = i656.v));
					{
						if ((Rt.truthy(e.b_597) && !Rt.same(rt.get(s656.e_657, "kind"), rt.get(e.b_597, "k")))) {
							continue;
						}
						Object q_659 = safe285_65(u3, rt.get(u3.P_17, "Works"), "Works.about", new Fn(s656, "anonymous", 1, (f, n, a, b, c, r) -> anonymous660_138((S656) f, a)), new Fn(s656, "anonymous", 0, (f, n, a, b, c, r) -> anonymous664_138((S656) f)));
						if ((Rt.truthy(q_659) && Rt.truthy(rt.get(q_659, "title")))) {
							{
								S667 s667 = new S667(s656);
								s667.seenE_668 = Rt.ob();
								return Rt.ob(H868, (Rt.truthy((t874 = rt.get(q_659, "kind"))) ? t874 : rt.get(s656.e_657, "kind")), (Rt.truthy((t875 = rt.get(q_659, "id"))) ? t875 : Rt.box(e.i_596)), rt.get(q_659, "title"), Rt.box(e.i_596), (Rt.truthy(e.b_597) ? rt.get(e.b_597, "t") : e.own_598), (Rt.truthy((t876 = rt.get(q_659, "people"))) ? t876 : Rt.arr()), rt.m_sort(rt.m_map(rt.m_filter((Rt.truthy((t877 = rt.get(q_659, "why"))) ? t877 : Rt.arr()), new Fn(s667, "anonymous", 1, (f, n, a, b, c, r) -> anonymous669_138((S667) f, a))), new Fn(s667, "anonymous", 1, (f, n, a, b, c, r) -> anonymous673_138((S667) f, a))), new Fn(s667, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous677_138((S667) f, a, b)))));
							}
						}
					}
				}
			}
		}
		if ((!(Rt.truthy(e.b_597)) && Rt.truthy(x_600))) {
			{
				Object e_683 = rt.at(x_600, 0);
				Object o_684 = rt.get(e_683, "o");
				Object t_685 = rt.at(rt.get(u3.S_15, "towns"), rt.get(o_684, "t"));
				if (Rt.is(rt.get(e_683, "kind"), "golem")) {
					Rt.drop(add609_135(e, rt.get(o_684, "y0"), Rt.cat((Rt.truthy(rt.get(o_684, "by")) ? Rt.cat(rt.get(o_684, "by"), " built it") : "It was built"), (Rt.truthy(t_685) ? Rt.cat(" in ", rt.get(t_685, "n")) : ""), "."), rt.get(o_684, "e")));
				} else {
					Rt.drop(add609_135(e, rt.get(o_684, "y"), Rt.cat("Planted by ", (Rt.truthy((t878 = rt.get(o_684, "n"))) ? t878 : "a family"), (Rt.truthy(t_685) ? Rt.cat(" of ", rt.get(t_685, "n")) : ""), "."), rt.get(o_684, "e")));
				}
				return Rt.ob(H868, rt.get(e_683, "kind"), (Rt.truthy((t881 = (Rt.truthy((t880 = rt.get(o_684, "id"))) ? t880 : rt.get(o_684, "s")))) ? t881 : Rt.box(e.i_596)), (Rt.is(rt.get(e_683, "kind"), "golem") ? (Rt.truthy((t882 = rt.get(o_684, "n"))) ? t882 : "A golem") : Rt.cat("The ", (Rt.truthy((t883 = rt.get(o_684, "n"))) ? t883 : "family"), " oak")), Rt.box(e.i_596), rt.get(o_684, "t"), Rt.arr(), e.why_599);
			}
		}
		return Rt.GO;
	}
	static Object info587605_140(S589 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t884 = Rt.U; Object t885 = Rt.U; Object t887 = Rt.U; Object t888 = Rt.U; Object t889 = Rt.U;
		if (Rt.truthy(e.b_597)) {
			{
				S686 s686 = new S686(e);
				Object t_687 = town114_20(u3, e.b_597);
				Object who_688 = Rt.arr();
				if (Rt.is(rt.get(e.b_597, "k"), "house")) {
					for (It i693 = rt.iter(rt.get(u3.S_15, "people")); i693.next(); ) {
						Object p_694 = i693.v;
						if ((Rt.same(rt.get(p_694, "h"), e.i_596) && !(Rt.truthy(rt.get(p_694, "gone"))))) {
							Rt.drop(rt.m_push(who_688, p_694));
						}
					}
				}
				Rt.drop(rt.m_sort(who_688, new Fn(s686, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous695_141((S686) f, a, b)))));
				Object head_689 = (Rt.truthy(rt.get(e.b_597, "f")) ? rt.m_get(rt.callM(u3.Sim_14, "idx"), rt.get(e.b_597, "f")) : (Object) null);
				s686.home_690 = homeOf342_71(u3, e.b_597);
				Object title_691 = (Rt.truthy(rt.get(e.b_597, "nm")) ? cap583_132(u3, rt.get(e.b_597, "nm")) : Rt.cat((Rt.truthy((t884 = rt.at(u3.NAMES_73, rt.get(e.b_597, "k")))) ? t884 : cap583_132(u3, rt.get(e.b_597, "k"))), (Rt.truthy(t_687) ? Rt.cat((Rt.is(rt.get(e.b_597, "k"), "farm") ? " outside " : " of "), rt.get(t_687, "n")) : "")));
				if (Rt.is(rt.get(e.b_597, "k"), "house")) {
					title_691 = (Rt.truthy(head_689) ? Rt.cat(rt.get(head_689, "n"), "'s house") : (Rt.truthy(rt.get(e.b_597, "ruin")) ? Rt.cat("An old house in ", (Rt.truthy(t_687) ? rt.get(t_687, "n") : "nowhere")) : Rt.cat("An empty house in ", (Rt.truthy(t_687) ? rt.get(t_687, "n") : "nowhere"))));
				} else {
					if ((Rt.truthy(rt.get(e.b_597, "f2")) && Rt.truthy(rt.at(rt.get(u3.S_15, "faiths"), rt.get(e.b_597, "f2"))))) {
						title_691 = Rt.cat((Rt.truthy((t885 = rt.at(u3.NAMES_73, rt.get(e.b_597, "k")))) ? t885 : cap583_132(u3, rt.get(e.b_597, "k"))), " to ", rt.m_replace(rt.get(rt.at(rt.get(u3.S_15, "faiths"), rt.get(e.b_597, "f2")), "n"), rt.pattern(R1, "^The ", ""), "the "));
					} else {
						if (Rt.truthy(rt.get(e.b_597, "ruin"))) {
							title_691 = Rt.cat("What is left of ", rt.m_replace(rt.m_replace(title_691, rt.pattern(R1, "^The ", ""), "the "), rt.pattern(R2, "^A ", ""), "a "));
						}
					}
				}
				if (Rt.is(rt.get(e.b_597, "k"), "house")) {
					Rt.drop(merge616_135(e, rt.get(u3.P_17, "House"), "House.why", new Fn(s686, "anonymous", 1, (f, n, a, b, c, r) -> anonymous700_143((S686) f, a))));
				} else {
					Rt.drop(merge616_135(e, rt.get(u3.P_17, "Works"), "Works.why", new Fn(s686, "anonymous", 1, (f, n, a, b, c, r) -> anonymous704_143((S686) f, a))));
				}
				if (!(Rt.truthy(rt.len(e.why_599)))) {
					Rt.drop(add609_135(e, rt.get(e.b_597, "y"), (Rt.is(rt.get(e.b_597, "k"), "house") ? "Built by a family that needed a roof." : (Rt.is(rt.get(e.b_597, "k"), "farm") ? Rt.cat("Ploughed because ", (Rt.truthy(t_687) ? rt.get(t_687, "n") : "the town"), " had more mouths than wheat.") : Rt.cat("Built by the people of ", (Rt.truthy(t_687) ? rt.get(t_687, "n") : "the town"), "."))), Rt.U));
				}
				Object ty_692 = rt.at(Rt.ob(H886, Rt.arr("market"), Rt.arr("temple"), Rt.arr("belief"), Rt.arr("wonder"), Rt.arr("start", "found", "split", "landed")), rt.get(e.b_597, "k"));
				if (Rt.truthy(ty_692)) {
					for (It i708 = rt.iter(rt.get(u3.S_15, "log")); i708.next(); ) {
						Object e_709 = i708.v;
						if ((((rt.m_indexOf(ty_692, rt.get(e_709, "ty")) >= 0.0) && (rt.m_indexOf(rt.get(e_709, "T"), rt.get(e.b_597, "t")) >= 0.0)) && (Rt.same(rt.get(e_709, "y"), rt.get(e.b_597, "y")) || Rt.is(rt.get(e.b_597, "k"), "well")))) {
							Rt.drop(add609_135(e, rt.get(e_709, "y"), rt.get(e_709, "t"), rt.get(e_709, "id")));
						}
					}
				}
				if (((!(Rt.truthy(t_687)) || !Rt.same(rt.get(t_687, "x"), e.tx_594)) || !Rt.same(rt.get(t_687, "y"), e.tz_595))) {
					Rt.drop(here640_137(e, rt.get(e.b_597, "y"), Rt.U));
				}
				if (Rt.truthy(rt.get(e.b_597, "ruin"))) {
					{
						Object e_711 = (Rt.truthy((t889 = (Rt.truthy((t888 = (Rt.truthy((t887 = t_687)) ? rt.get(t_687, "ev") : t887))) ? rt.get(rt.get(t_687, "ev"), "abandon") : t888))) ? rt.callM(u3.Sim_14, "event", rt.get(rt.get(t_687, "ev"), "abandon")) : t889);
						Rt.drop(add609_135(e, rt.get(e.b_597, "ruin"), (Rt.truthy(e_711) ? rt.get(e_711, "t") : "Nobody has lived here since."), (Rt.truthy(e_711) ? rt.get(e_711, "id") : Rt.box(0))));
					}
				}
				Rt.drop(rt.m_sort(e.why_599, new Fn(s686, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous712_148((S686) f, a, b)))));
				return Rt.ob(H868, rt.get(e.b_597, "k"), rt.get(e.b_597, "id"), title_691, Rt.box(e.i_596), rt.get(e.b_597, "t"), rt.m_map(who_688, new Fn(s686, "anonymous", 1, (f, n, a, b, c, r) -> anonymous717_148((S686) f, a))), e.why_599);
			}
		}
		return Rt.GO;
	}
	static Object info587606_149(S589 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t891 = Rt.U;
		if (Rt.truthy(rt.at(rt.get(u3.S_15, "rd"), e.i_596))) {
			{
				{
					final Object o722 = rt.get(u3.S_15, "rt");
					for (String i722 : rt.keysIn(o722)) {
						if (!rt.still(o722, i722)) continue;
						Object k_723 = i722;
						{
							Object r_725 = rt.at(rt.get(u3.S_15, "rt"), k_723);
							if ((Rt.truthy(rt.get(r_725, "p")) && (rt.m_indexOf(rt.get(r_725, "p"), Rt.box(e.i_596)) >= 0.0))) {
								{
									Object e_727 = (Rt.truthy((t891 = rt.get(r_725, "e"))) ? rt.callM(u3.Sim_14, "event", rt.get(r_725, "e")) : t891);
									Object n_728 = rt.m_map(rt.m_split(k_723, "|"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous729_149((S589) f, a)));
									Rt.drop(add609_135(e, (Rt.truthy(e_727) ? rt.get(e_727, "y") : rt.get(r_725, "y")), (Rt.truthy(e_727) ? rt.get(e_727, "t") : Rt.cat("The road between ", rt.at(n_728, 0), " and ", rt.at(n_728, 1), ".")), (Rt.truthy(e_727) ? rt.get(e_727, "id") : Rt.box(0))));
								}
							}
						}
					}
				}
				if (!(Rt.truthy(rt.len(e.why_599)))) {
					Rt.drop(add609_135(e, Rt.box(0), "An old road. The towns that wore it in have stopped using it.", Rt.U));
				}
				return Rt.ob(H868, (Rt.same(rt.at(rt.get(u3.S_15, "rd"), e.i_596), 2) ? "bridge" : "road"), Rt.box(e.i_596), (Rt.same(rt.at(rt.get(u3.S_15, "rd"), e.i_596), 2) ? "A bridge" : "A road"), Rt.box(e.i_596), e.own_598, Rt.arr(), e.why_599);
			}
		}
		Rt.drop(merge616_135(e, rt.get(u3.P_17, "Land"), "Land.why", new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous733_150((S589) f, a))));
		Rt.drop(here640_137(e, Rt.box(0), Rt.U));
		Object ty_607 = rt.at(rt.get(u3.ter_16, "type"), e.i_596);
		boolean wet_608 = ((Rt.n(ty_607) < 2.0) || Rt.same(ty_607, 7));
		return Rt.ob(H868, (wet_608 ? "water" : "land"), Rt.box(e.i_596), Rt.cat((Rt.same(rt.at(rt.get(u3.ter_16, "ore"), e.i_596), 1) ? "Rock with iron in it" : (Rt.same(rt.at(rt.get(u3.ter_16, "ore"), e.i_596), 2) ? "Rock with diamonds in it" : ((Rt.truthy(rt.at(rt.get(u3.ter_16, "tree"), e.i_596)) && !(wet_608)) ? "Woodland" : rt.at(u3.LANDN_74, ty_607)))), ((Rt.truthy(e.own_598) && Rt.truthy(rt.at(rt.get(u3.S_15, "towns"), e.own_598))) ? Rt.cat(", ", rt.get(rt.at(rt.get(u3.S_15, "towns"), e.own_598), "n")) : "")), Rt.box(e.i_596), e.own_598, Rt.arr(), e.why_599);
	}
	static Object info587_133(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		S589 s589 = new S589(e);
		s589.bx_590 = p0;
		s589.by_591 = p1;
		s589.bz_592 = p2;
		Object q593 = info587593_134(s589);
		if (q593 != Rt.GO) return q593;
		Object q605 = info587605_140(s589);
		if (q605 != Rt.GO) return q605;
		Object q606 = info587606_149(s589);
		if (q606 != Rt.GO) return q606;
		return Rt.U;
	}
	static Object add609_135(S589 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t895 = Rt.U;
		Object y_612 = p0;
		Object t_613 = p1;
		Object e_614 = p2;
		if ((Rt.truthy(t_613) && !((Rt.truthy(e_614) && Rt.truthy(rt.m_has(e.ids_601, e_614)))))) {
			{
				if (Rt.truthy(e_614)) {
					Rt.drop(rt.m_add(e.ids_601, e_614));
				}
				Rt.drop(rt.m_push(e.why_599, Rt.ob(H894, y_612, t_613, (Rt.truthy((t895 = e_614)) ? t895 : Rt.box(0)))));
			}
		}
		return Rt.U;
	}
	static Object merge616_135(S589 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object part_619 = p0;
		Object name_620 = p1;
		Object f_621 = p2;
		Object w_622 = safe285_65(u3, ((Rt.truthy(part_619) && Rt.truthy(rt.get(part_619, "why"))) ? part_619 : (Object) null), name_620, f_621, new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> anonymous623_135((S589) f)));
		if (Rt.truthy(w_622)) {
			for (It i626 = rt.iter(w_622); i626.next(); ) {
				Object q_627 = i626.v;
				Rt.drop(add609_135(e, rt.get(q_627, "y"), rt.get(q_627, "t"), rt.get(q_627, "e")));
			}
		}
		return Rt.U;
	}
	static Object anonymous623_135(S589 e) {
		final Rt rt = e.rt;
		return (Object) null;
	}
	static Object anonymous630_136(S589 e, Object p0) {
		final Rt rt = e.rt;
		Object t896 = Rt.U;
		Object p_633 = p0;
		return (Rt.truthy((t896 = rt.callM(p_633, "info", e.bx_590, e.by_591, e.bz_592))) ? t896 : Rt.box(false));
	}
	static Object anonymous634_136(S589 e) {
		final Rt rt = e.rt;
		return (Object) null;
	}
	static Object here640_137(S589 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object y0_643 = p0;
		Object ks_644 = p1;
		for (It i645 = rt.iter(rt.get(u3.S_15, "log")); i645.next(); ) {
			Object e_646 = i645.v;
			if ((((Rt.same(rt.get(e_646, "x"), e.tx_594) && Rt.same(rt.get(e_646, "z"), e.tz_595)) && Rt.ge(rt.get(e_646, "y"), y0_643)) && (!(Rt.truthy(ks_644)) || (rt.m_indexOf(ks_644, rt.get(e_646, "ty")) >= 0.0)))) {
				Rt.drop(add609_135(e, rt.get(e_646, "y"), rt.get(e_646, "t"), rt.get(e_646, "id")));
			}
		}
		return Rt.U;
	}
	static Object anonymous649_138(S589 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object p_652 = p0;
		return rt.m_at(p_652, u3.Sim_14, Rt.box(e.i_596));
	}
	static Object anonymous653_138(S589 e) {
		final Rt rt = e.rt;
		return Rt.arr();
	}
	static Object anonymous660_138(S656 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		final S589 u589 = e.up;
		Object p_663 = p0;
		return rt.callM(p_663, "about", u3.Sim_14, Rt.box(u589.i_596), rt.get(e.e_657, "kind"));
	}
	static Object anonymous664_138(S656 e) {
		final Rt rt = e.rt;
		return (Object) null;
	}
	static Object anonymous669_138(S667 e, Object p0) {
		final Rt rt = e.rt;
		Object t897 = Rt.U; Object t898 = Rt.U;
		Object w_672 = p0;
		return (Rt.truthy((t898 = (Rt.truthy((t897 = rt.get(w_672, "t"))) ? Rt.box(!((Rt.truthy(rt.get(w_672, "e")) && Rt.truthy(rt.at(e.seenE_668, rt.get(w_672, "e")))))) : t897))) ? Rt.box(rt.nput(e.seenE_668, rt.get(w_672, "e"), (double) (1))) : t898);
	}
	static Object anonymous673_138(S667 e, Object p0) {
		final Rt rt = e.rt;
		Object t900 = Rt.U;
		Object w_676 = p0;
		return Rt.ob(H894, rt.get(w_676, "y"), rt.get(w_676, "t"), (Rt.truthy((t900 = rt.get(w_676, "e"))) ? t900 : Rt.box(0)));
	}
	static double anonymous677_138(S667 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_680 = p0;
		Object c_681 = p1;
		return (Rt.n(rt.get(a_680, "y")) - Rt.n(rt.get(c_681, "y")));
	}
	static double anonymous695_141(S686 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object p_698 = p0;
		Object q_699 = p1;
		return (Rt.n(rt.get(p_698, "b")) - Rt.n(rt.get(q_699, "b")));
	}
	static Object anonymous700_143(S686 e, Object p0) {
		final Rt rt = e.rt;
		final S589 u589 = e.up;
		Object p_703 = p0;
		return rt.callM(p_703, "why", u589.b_597, e.home_690);
	}
	static Object anonymous704_143(S686 e, Object p0) {
		final Rt rt = e.rt;
		final S589 u589 = e.up;
		final S3 u3 = e.up.up;
		Object p_707 = p0;
		return rt.callM(p_707, "why", rt.get(u589.b_597, "k"), plot332_69(u3, Rt.box(u589.i_596), u589.b_597), facts346_72(u3, u589.i_596, u589.b_597, rt.get(u589.b_597, "k")));
	}
	static double anonymous712_148(S686 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object p_715 = p0;
		Object q_716 = p1;
		return (Rt.n(rt.get(p_715, "y")) - Rt.n(rt.get(q_716, "y")));
	}
	static Object anonymous717_148(S686 e, Object p0) {
		final Rt rt = e.rt;
		Object p_720 = p0;
		return rt.get(p_720, "id");
	}
	static Object anonymous729_149(S589 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object q_732 = p0;
		return rt.get(rt.at(rt.get(u3.S_15, "towns"), q_732), "n");
	}
	static Object anonymous733_150(S589 e, Object p0) {
		final Rt rt = e.rt;
		Object p_736 = p0;
		return rt.callMN(p_736, "why", Rt.many(Rt.box(e.i_596), e.bx_590, e.by_591, e.bz_592));
	}
	static Object calm737_152(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object v_740 = p0;
		for (It i741 = rt.iter(Rt.arr("Works", "Land", "House")); i741.next(); ) {
			Object n_742 = i741.v;
			if (Rt.truthy(rt.at(e.P_17, n_742))) {
				Rt.drop(rt.set(rt.at(e.P_17, n_742), "calm", Rt.box(!(!(Rt.truthy(v_740))))));
			}
		}
		return Rt.U;
	}
	static Object now743_153(S3 e) {
		final Rt rt = e.rt;
		Rt.drop(fresh354_76(e));
		return now111_19(e);
	}
	static Object face746_153(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object i_749 = p0;
		return face118_21(e, i_749, rt.at(rt.get(e.S_15, "bl"), i_749));
	}
	static Object plot750_153(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t901 = Rt.U;
		Object i_753 = p0;
		Rt.drop(fresh354_76(e));
		return plot332_69(e, i_753, (Rt.truthy((t901 = rt.at(rt.get(e.S_15, "bl"), i_753))) ? t901 : (Object) null));
	}
	static Object parts754_153(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object i_757 = p0;
		Rt.drop(fresh354_76(e));
		return parts450_99(e, i_757);
	}
	static Object forget758_153(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object i_761 = p0;
		Rt.drop(rt.m_delete(e.keep_66, i_761));
		return Rt.U;
	}
	static Object using762_153(S3 e) {
		final Rt rt = e.rt;
		return rt.m_filter(rt.keys(e.P_17), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous765_153((S3) f, a)));
	}
	static Object anonymous765_153(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object n_768 = p0;
		return rt.at(e.P_17, n_768);
	}
	static Object attach769_154(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object sim_772 = p0;
		Object only_773 = p1;
		e.Sim_14 = sim_772;
		e.P_17 = Rt.ob();
		for (It i774 = rt.iter(Rt.arr("Blocks", "Walls", "Land", "House", "Works", "Life")); i774.next(); ) {
			Object n_775 = i774.v;
			{
				Object p_777 = ((Rt.truthy(only_773) && rt.in(n_775, only_773)) ? rt.at(only_773, n_775) : need78_11(e, n_775, Rt.cat("./", rt.m_toLowerCase(n_775), ".js")));
				if (Rt.truthy(p_777)) {
					{
						Rt.drop(rt.put(e.P_17, n_775, p_777));
						try {
							{
								Rt.drop(rt.set(p_777, "__n", n_775));
							}
						} catch (RuntimeException | StackOverflowError x780) {
							Object e_781 = Rt.U;
							Rt.drop((e_781 = rt.caught(x780)));
							{
							}
						}
					}
				}
			}
		}
		Rt.drop(begin370_80(e));
		return e.City_77;
	}
}
