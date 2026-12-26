// Made by mod/core/tools/aot.js from src/city/land.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_city_land {
	public static final String FROM = "src/city/land.js", HASH = "c9c5de36cb4d4b4c";
	static final Shape H1478 = Rt.shape("well", "market");
	static final Shape H1479 = Rt.shape("lilac", "peony", "rosebush", "sunflower");
	static final Shape H1480 = Rt.shape("init", "attach", "tile", "sig", "height", "water", "level", "surface", "road", "walk", "pad", "face", "plaza", "plot", "far");
	static final Shape H1508 = Rt.shape("h", "l");
	static final Shape H1516 = Rt.shape("tool");
	static final Shape H1530 = Rt.shape("sig", "ground", "mat", "wl", "rmask", "deck", "under", "out", "coast");
	static final Shape H1534 = Rt.shape("sig", "l");
	static final Shape H1541 = Rt.shape("ground", "top", "under", "water", "wl", "blocks");
	static final Shape H1542 = Rt.shape("x", "y", "z", "t", "s", "r");
	static final Shape H1562 = Rt.shape("x", "z", "y", "r", "door", "in");
	static final Shape H1563 = Rt.shape("x", "z");
	static final Shape H1564 = Rt.shape("x0", "z0", "x1", "z1");
	static final Shape H1565 = Rt.shape("y", "col", "kind");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S5 extends Frame { final S2 up; Object init_13 = Rt.U; Object attach_14 = Rt.U; int W_25; double N_26; int SEA_27; double B_28; Object DX_29 = Rt.U; Object DZ_30 = Rt.U; Object MAT_31 = Rt.U; int GRASS_32; int DRY_33; int SAND_34; int ROCK_35; int SNOW_36; int GRAVEL_37; int CLAY_38; int COARSE_39; int PATH_41; int COBBLE_42; int BRICK_43; int STONE_44; int IRON_45; int DIAMOND_46; int MOSSY_47; int PODZOL_48; Object UNDER_49 = Rt.U; Object Sim_50 = Rt.U; Object T_51 = Rt.U; int seed_52; Object tab_53 = Rt.U; Object S0_54 = Rt.U; Object fl_55 = Rt.U; Object fm_56 = Rt.U; Object fd_57 = Rt.U; Object fk_58 = Rt.U; Object fs_59 = Rt.U; Object fy_60 = Rt.U; Object ft_61 = Rt.U; Object wood_62 = Rt.U; Object natC_64 = Rt.U; Object padC_65 = Rt.U; Object RL_66 = Rt.U; Object rpar_67 = Rt.U; Object rsegs_68 = Rt.U; Object isRiver_69 = Rt.U; Object cache_70 = Rt.U; Object trees_71 = Rt.U; Object W9_75 = Rt.U; Object I9_76 = Rt.U; double nK_78; double nS_79; double nY_80; double nM_81; Object spC_87 = Rt.U; Object spW_88 = Rt.U; Object haC_89 = Rt.U; Object haW_90 = Rt.U; Object codes_91 = Rt.U; Object cutT_92 = Rt.U; Object dugT_93 = Rt.U; Object plotM_94 = Rt.U; Object roadT_95 = Rt.U; Object wallM_96 = Rt.U; Object kindT_97 = Rt.U; Object markT_98 = Rt.U; Object sigs_99 = Rt.U; Object segR_100 = Rt.U; Object decks_101 = Rt.U; Object key_102 = Rt.U; Object vv_103 = Rt.U; Object mm_104 = Rt.U; Object yy_105 = Rt.U; Object nets_106 = Rt.U; Object order_107 = Rt.U; Object seenTer_108 = Rt.U; Object PLAZA_109 = Rt.U; Object DI_115 = Rt.U; Object PR_116 = Rt.U; Object US_117 = Rt.U; double RQ_120; Object RLv_122 = Rt.U; Object RW_123 = Rt.U; Object RC_124 = Rt.U; int RA_125; Object RM_126 = Rt.U; Object LOG_129 = Rt.U; Object LEAF_130 = Rt.U; Object shapes_131 = Rt.U; Object WL_132 = Rt.U; Object tile_135 = Rt.U; Object taken_138 = Rt.U; int stamp_139; Object FLOWER_140 = Rt.U; Object TALL_141 = Rt.U; double K0_146; Object face_147 = Rt.U; Object Land_148 = Rt.U; S5(S2 up) { super(up.rt); this.up = up; } }
	static final class S265 extends Frame { final S5 up; Object Q_268 = Rt.U; Object kids_269 = Rt.U; Object flow_270 = Rt.U; S265(S5 up) { super(up.rt); this.up = up; } }
	static final class S327 extends Frame { final S5 up; Object ter_328 = Rt.U; Object sd_329 = Rt.U; S327(S5 up) { super(up.rt); this.up = up; } }
	static final class S408 extends Frame { final S5 up; Object t_409 = Rt.U; Object homes_410 = Rt.U; Object ends_411 = Rt.U; Object S_412 = Rt.U; Object done_414 = Rt.U; Object bk_415 = Rt.U; int want_416; Object goal_417 = Rt.U; double X0_419; double X1_420; double Z0_421; double Z1_422; S408(S5 up) { super(up.rt); this.up = up; } }
	static final class S509 extends Frame { final S5 up; Object S_510 = Rt.U; Object code_512 = Rt.U; Object homes_513 = Rt.U; Object K_515 = Rt.U; Object ends_518 = Rt.U; Object keep_521 = Rt.U; S509(S5 up) { super(up.rt); this.up = up; } }
	static final class S769 extends Frame { final S5 up; Object i_770 = Rt.U; double x0_774; double z0_775; Object ground_776 = Rt.U; Object mat_777 = Rt.U; Object rmask_778 = Rt.U; Object cl_779 = Rt.U; Object wl_780 = Rt.U; Object deck_781 = Rt.U; Object rv_782 = Rt.U; Object rd_783 = Rt.U; Object P_784 = Rt.U; Object flat_786 = Rt.U; double py_787; double dug_788; Object plaza_789 = Rt.U; Object ore_790 = Rt.U; double left_791; S769(S5 up) { super(up.rt); this.up = up; } }
	static final class S803 extends Frame { final S769 up; int lz_804; S803(S769 up) { super(up.rt); this.up = up; } }
	static final class S805 extends Frame { final S803 up; int lx_806; S805(S803 up) { super(up.rt); this.up = up; } }
	static final class S807 extends Frame { final S805 up; double k_809; double x_810; double z_811; double bx_812; double bz_813; double h_814; double kk_815; double sn_816; double dr_817; double m_818; Object pit_820 = Rt.U; Object inner_821 = Rt.U; double hold_822; double Tm_823; double wet_824; double bank_825; Object rMax_826 = Rt.U; Object rc_828 = Rt.U; Object n1_831 = Rt.U; double rnd_832; Object s_833 = Rt.U; S807(S805 up) { super(up.rt); this.up = up; } }
	static final class S902 extends Frame { final S5 up; Object kind_903 = Rt.U; Object v_904 = Rt.U; int r_906; Object m_908 = Rt.U; S902(S5 up) { super(up.rt); this.up = up; } }
	static final class S1016 extends Frame { final S5 up; double i_1017; double X_1019; int Z_1020; Object l_1021 = Rt.U; Object ty_1023 = Rt.U; Object any_1024 = Rt.U; boolean lone_1025; Object g_1026 = Rt.U; double cut_1027; Object wall_1028 = Rt.U; S1016(S5 up) { super(up.rt); this.up = up; } }
	static final class S1036 extends Frame { final S1016 up; int cz_1037; S1036(S1016 up) { super(up.rt); this.up = up; } }
	static final class S1038 extends Frame { final S1036 up; int cx_1039; S1038(S1036 up) { super(up.rt); this.up = up; } }
	static final class S1040 extends Frame { final S1038 up; double q_1042; Object y_1046 = Rt.U; double x_1047; double z_1048; Object kind_1053 = Rt.U; Object R_1055 = Rt.U; int bad_1056; S1040(S1038 up) { super(up.rt); this.up = up; } }
	static final class S1234 extends Frame { final S5 up; Object i_1235 = Rt.U; Object g_1237 = Rt.U; double x0_1240; double z0_1241; Object blocks_1242 = Rt.U; Object own_1243 = Rt.U; Object G_1244 = Rt.U; Object wl_1245 = Rt.U; Object M_1246 = Rt.U; Object add_1247 = Rt.U; Object wild_1251 = Rt.U; S1234(S5 up) { super(up.rt); this.up = up; } }
	static final class S1304 extends Frame { final S1234 up; int k_1305; S1304(S1234 up) { super(up.rt); this.up = up; } }
	static final class S1306 extends Frame { final S1304 up; int x_1308; int z_1309; Object y_1310 = Rt.U; Object s_1311 = Rt.U; double bx_1312; double bz_1313; double r_1314; Object n_1315 = Rt.U; S1306(S1304 up) { super(up.rt); this.up = up; } }
	static final class S1460 extends Frame { final S5 up; double n_1463; S1460(S5 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		Rt.drop(rt.call(new Fn(s2, "anonymous", 0, (f, n, a, b, c, r) -> anonymous3_11((S2) f))));
		return Rt.U;
	}
	static Object anonymous324_12(S5 e) {
		final Rt rt = e.rt;
		e.W_25 = 96;
		e.N_26 = ((double) (e.W_25) * (double) (e.W_25));
		e.SEA_27 = 62;
		e.B_28 = ((double) (e.W_25) * 16.0);
		e.DX_29 = Rt.arr(Rt.box(1), Rt.box(0), Rt.box((-1)), Rt.box(0));
		e.DZ_30 = Rt.arr(Rt.box(0), Rt.box(1), Rt.box(0), Rt.box((-1)));
		e.MAT_31 = Rt.arr("grass", "drygrass", "sand", "rock", "snow", "gravel", "clay", "coarse", "dirt", "path", "cobble", "stonebrick", "stone", "ironore", "diamondore", "mossy", "podzol", "leaflitter");
		e.GRASS_32 = 0;
		e.DRY_33 = 1;
		e.SAND_34 = 2;
		e.ROCK_35 = 3;
		e.SNOW_36 = 4;
		e.GRAVEL_37 = 5;
		e.CLAY_38 = 6;
		e.COARSE_39 = 7;
		int DIRT_40 = 8;
		e.PATH_41 = 9;
		e.COBBLE_42 = 10;
		e.BRICK_43 = 11;
		e.STONE_44 = 12;
		e.IRON_45 = 13;
		e.DIAMOND_46 = 14;
		e.MOSSY_47 = 15;
		e.PODZOL_48 = 16;
		e.UNDER_49 = Rt.arr("dirt", "dirt", "sand", "rock", "rock", "gravel", "clay", "dirt", "dirt", "dirt", "dirt", "dirt", "rock", "rock", "rock", "rock", "dirt");
		e.Sim_50 = (Object) null;
		e.T_51 = (Object) null;
		e.seed_52 = 0;
		e.tab_53 = (Object) null;
		e.S0_54 = (Object) null;
		e.fl_55 = Rt.U;
		e.fm_56 = Rt.U;
		e.fd_57 = Rt.U;
		e.fk_58 = Rt.U;
		e.fs_59 = Rt.U;
		e.fy_60 = Rt.U;
		e.ft_61 = Rt.U;
		e.wood_62 = Rt.U;
		e.natC_64 = Rt.U;
		e.padC_65 = Rt.U;
		e.RL_66 = Rt.U;
		e.rpar_67 = Rt.U;
		e.rsegs_68 = Rt.U;
		e.isRiver_69 = Rt.U;
		e.cache_70 = Rt.U;
		e.trees_71 = Rt.U;
		e.W9_75 = rt.make("Float64Array", Rt.box(9));
		e.I9_76 = rt.make("Int32Array", Rt.box(9));
		e.nK_78 = 0.0;
		e.nS_79 = 0.0;
		e.nY_80 = 0.0;
		e.nM_81 = 0.0;
		e.spC_87 = rt.make("Uint8Array", Rt.box((4.0 * e.N_26)));
		e.spW_88 = rt.make("Float32Array", Rt.box((4.0 * e.N_26)));
		e.haC_89 = rt.make("Uint8Array", Rt.box((8.0 * e.N_26)));
		e.haW_90 = rt.make("Float32Array", Rt.box((8.0 * e.N_26)));
		e.codes_91 = (Object) null;
		e.cutT_92 = rt.make("Uint8Array", Rt.box(e.N_26));
		e.dugT_93 = rt.make("Uint8Array", Rt.box(e.N_26));
		e.plotM_94 = Rt.U;
		e.roadT_95 = Rt.U;
		e.wallM_96 = Rt.U;
		e.kindT_97 = Rt.U;
		e.markT_98 = Rt.U;
		e.sigs_99 = Rt.U;
		e.segR_100 = Rt.U;
		e.decks_101 = Rt.U;
		e.key_102 = Rt.U;
		e.vv_103 = Rt.U;
		e.mm_104 = Rt.U;
		e.yy_105 = Rt.U;
		e.nets_106 = Rt.U;
		e.order_107 = Rt.arr();
		e.seenTer_108 = (Object) null;
		e.PLAZA_109 = Rt.ob(H1478, Rt.box(1), Rt.box(1));
		e.DI_115 = rt.make("Int32Array", Rt.box((4.0 * e.N_26)));
		e.PR_116 = rt.make("Int32Array", Rt.box((4.0 * e.N_26)));
		e.US_117 = rt.make("Float32Array", Rt.box((4.0 * e.N_26)));
		e.RQ_120 = 0.0;
		int RT_121 = 0;
		e.RLv_122 = Rt.box(0);
		e.RW_123 = Rt.box(0);
		e.RC_124 = Rt.box(0);
		e.RA_125 = 0;
		e.RM_126 = Rt.box(0);
		e.LOG_129 = Rt.arr("", "oaklog", "birchlog", "sprucelog", "cherrylog", "acacialog", "darklog");
		e.LEAF_130 = Rt.arr("", "leaf", "birchleaf", "pine", "cherryleaf", "acacialeaf", "darkleaf");
		e.shapes_131 = Rt.ob();
		e.WL_132 = (Object) null;
		return Rt.GO;
	}
	static Object anonymous3137_285(S5 e) {
		final Rt rt = e.rt;
		e.taken_138 = rt.make("Int32Array", Rt.box((256.0 * 192.0)));
		e.stamp_139 = 0;
		e.FLOWER_140 = Rt.arr("redflower", "yelflower", "blueflower", "whiteflower", "yelflower", "lilac", "peony", "rosebush", "sunflower");
		e.TALL_141 = Rt.ob(H1479, Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(1));
		e.K0_146 = 0.0;
		e.face_147 = new Fn(e, "face", 1, (f, n, a, b, c, r) -> face1396_323((S5) f, a));
		e.Land_148 = Rt.ob(H1480, e.init_13, e.attach_14, e.tile_135, new Fn(e, "sig", 1, (f, n, a, b, c, r) -> sig1403_325((S5) f, a)), new Fn(e, "height", 2, (f, n, a, b, c, r) -> height1407_325((S5) f, a, b)), new Fn(e, "water", 2, (f, n, a, b, c, r) -> Rt.box(water1412_325((S5) f, a, b))), new Fn(e, "level", 2, (f, n, a, b, c, r) -> level1418_325((S5) f, a, b)), new Fn(e, "surface", 2, (f, n, a, b, c, r) -> surface1424_325((S5) f, a, b)), new Fn(e, "road", 2, (f, n, a, b, c, r) -> Rt.box(road1429_325((S5) f, a, b))), new Fn(e, "walk", 2, (f, n, a, b, c, r) -> walk1434_326((S5) f, a, b)), new Fn(e, "pad", 1, (f, n, a, b, c, r) -> Rt.box(pad1443_327((S5) f, a))), e.face_147, new Fn(e, "plaza", 1, (f, n, a, b, c, r) -> Rt.box(plaza1447_327((S5) f, a))), new Fn(e, "plot", 1, (f, n, a, b, c, r) -> plot1451_328((S5) f, a)), new Fn(e, "far", 1, (f, n, a, b, c, r) -> far1458_329((S5) f, a)));
		Rt.drop(rt.set(e.Land_148, "wet", rt.get(e.Land_148, "water")));
		if (!Rt.is(rt.typeofGlob("module"), "undefined")) {
			Rt.drop(rt.set(rt.glob("module"), "exports", e.Land_148));
		} else {
			Rt.drop(rt.set(rt.glob("window"), "Land", e.Land_148));
		}
		return Rt.GO;
	}
	static Object anonymous3_11(S2 e) {
		final Rt rt = e.rt;
		S5 s5 = new S5(e);
		s5.init_13 = new Fn(s5, "init", 2, (f, n, a, b, c, r) -> init325_99((S5) f, a, b));
		s5.attach_14 = new Fn(s5, "attach", 1, (f, n, a, b, c, r) -> attach391_112((S5) f, a));
		s5.tile_135 = new Fn(s5, "tile", 1, (f, n, a, b, c, r) -> tile1232_286((S5) f, a));
		anonymous324_12(s5);
		anonymous3137_285(s5);
		return Rt.U;
	}
	static double hash149_28(S5 e, double p0, double p1, double p2) {
		final Rt rt = e.rt;
		double a_152 = p0;
		double b_153 = p1;
		double c_154 = p2;
		int h_155 = (((e.seed_52 ^ (Rt.i32((a_152 + (double) (435))) * Rt.i32(2654435761.0))) ^ (Rt.i32((b_153 + (double) (1495))) * Rt.i32(2246822507.0))) ^ (Rt.i32((c_154 + (double) (11))) * Rt.i32(3266489909.0)));
		h_155 = ((h_155 ^ (h_155 >>> 15)) * 739982445);
		h_155 = ((h_155 ^ (h_155 >>> 12)) * 695872825);
		return Rt.u32((h_155 ^ (h_155 >>> 15)) >>> 0);
	}
	static Object noise156_30(S5 e, double p0, double p1) {
		final Rt rt = e.rt;
		double x_159 = p0;
		double z_160 = p1;
		double X_161 = Math.floor(x_159);
		double Z_162 = Math.floor(z_160);
		double u_163 = (x_159 - X_161);
		double v_164 = (z_160 - Z_162);
		u_163 = ((u_163 * u_163) * (3.0 - (2.0 * u_163)));
		v_164 = ((v_164 * v_164) * (3.0 - (2.0 * v_164)));
		int x0_165 = (Rt.i32(X_161) & 127);
		int x1_166 = (Rt.i32((X_161 + (double) (1))) & 127);
		int z0_167 = ((Rt.i32(Z_162) & 127) << 7);
		int z1_168 = ((Rt.i32((Z_162 + (double) (1))) & 127) << 7);
		Object a_169 = rt.at(e.tab_53, ((double) (x0_165) + (double) (z0_167)));
		Object b_170 = rt.at(e.tab_53, ((double) (x1_166) + (double) (z0_167)));
		Object c_171 = rt.at(e.tab_53, ((double) (x0_165) + (double) (z1_168)));
		Object d_172 = rt.at(e.tab_53, ((double) (x1_166) + (double) (z1_168)));
		return Rt.add(Rt.add(a_169, Rt.box(((Rt.n(b_170) - Rt.n(a_169)) * u_163))), Rt.box((((Rt.n(Rt.add(c_171, Rt.box(((Rt.n(d_172) - Rt.n(c_171)) * u_163)))) - Rt.n(a_169)) - ((Rt.n(b_170) - Rt.n(a_169)) * u_163)) * v_164)));
	}
	static Object weights173_36(S5 e, Object p0, double p1) {
		final Rt rt = e.rt;
		Object x_176 = p0;
		double z_177 = p1;
		double tx_178 = (Rt.n(x_176) / 16.0);
		double tz_179 = (z_177 / 16.0);
		double X_180 = Math.floor(tx_178);
		double Z_181 = Math.floor(tz_179);
		double f_182 = (tx_178 - X_180);
		double g_183 = (tz_179 - Z_181);
		double a0_184 = ((0.5 * (1.0 - f_182)) * (1.0 - f_182));
		double a2_185 = ((0.5 * f_182) * f_182);
		double a1_186 = ((1.0 - a0_184) - a2_185);
		double b0_187 = ((0.5 * (1.0 - g_183)) * (1.0 - g_183));
		double b2_188 = ((0.5 * g_183) * g_183);
		double b1_189 = ((1.0 - b0_187) - b2_188);
		Object x0_190 = clamp1089_26(e, Rt.box((X_180 - 1.0)), 0, 95.0);
		Object x1_191 = clamp1089_26(e, Rt.box(X_180), 0, 95.0);
		Object x2_192 = clamp1089_26(e, Rt.box((X_180 + (double) (1))), 0, 95.0);
		double z0_193 = (Rt.n(clamp1089_26(e, Rt.box((Z_181 - 1.0)), 0, 95.0)) * (double) (e.W_25));
		double z1_194 = (Rt.n(clamp1089_26(e, Rt.box(Z_181), 0, 95.0)) * (double) (e.W_25));
		double z2_195 = (Rt.n(clamp1089_26(e, Rt.box((Z_181 + (double) (1))), 0, 95.0)) * (double) (e.W_25));
		Rt.drop(rt.nput(e.W9_75, 0, (a0_184 * b0_187)));
		Rt.drop(rt.nput(e.W9_75, 1, (a1_186 * b0_187)));
		Rt.drop(rt.nput(e.W9_75, 2, (a2_185 * b0_187)));
		Rt.drop(rt.nput(e.W9_75, 3, (a0_184 * b1_189)));
		Rt.drop(rt.nput(e.W9_75, 4, (a1_186 * b1_189)));
		Rt.drop(rt.nput(e.W9_75, 5, (a2_185 * b1_189)));
		Rt.drop(rt.nput(e.W9_75, 6, (a0_184 * b2_188)));
		Rt.drop(rt.nput(e.W9_75, 7, (a1_186 * b2_188)));
		Rt.drop(rt.nput(e.W9_75, 8, (a2_185 * b2_188)));
		Rt.drop(rt.put(e.I9_76, 0, Rt.add(x0_190, Rt.box(z0_193))));
		Rt.drop(rt.put(e.I9_76, 1, Rt.add(x1_191, Rt.box(z0_193))));
		Rt.drop(rt.put(e.I9_76, 2, Rt.add(x2_192, Rt.box(z0_193))));
		Rt.drop(rt.put(e.I9_76, 3, Rt.add(x0_190, Rt.box(z1_194))));
		Rt.drop(rt.put(e.I9_76, 4, Rt.add(x1_191, Rt.box(z1_194))));
		Rt.drop(rt.put(e.I9_76, 5, Rt.add(x2_192, Rt.box(z1_194))));
		Rt.drop(rt.put(e.I9_76, 6, Rt.add(x0_190, Rt.box(z2_195))));
		Rt.drop(rt.put(e.I9_76, 7, Rt.add(x1_191, Rt.box(z2_195))));
		Rt.drop(rt.put(e.I9_76, 8, Rt.add(x2_192, Rt.box(z2_195))));
		return Rt.U;
	}
	static double nat196_47(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_199 = p0;
		Object z_200 = p1;
		Object a_201 = noise156_30(e, ((Rt.n(x_199) / 23.0) + 5.3), ((Rt.n(z_200) / 23.0) + 1.7));
		Object b_202 = noise156_30(e, ((Rt.n(x_199) / 23.0) + 61.1), ((Rt.n(z_200) / 23.0) + 40.9));
		Object c_203 = noise156_30(e, ((Rt.n(x_199) / 8.0) + (double) (17)), ((Rt.n(z_200) / 8.0) + (double) (3)));
		Rt.drop(weights173_36(e, Rt.add(Rt.add(x_199, Rt.box((Rt.n(a_201) * 7.0))), Rt.box((Rt.n(c_203) * 2.0))), (Rt.n(Rt.add(z_200, Rt.box((Rt.n(b_202) * 7.0)))) - (Rt.n(c_203) * 2.0))));
		double K_204 = mix91105_43(e, e.fk_58);
		double m_205 = ((mix91105_43(e, e.fm_56) + (Rt.n(a_201) * 0.14)) + (Rt.n(c_203) * 0.1));
		Object big_206 = noise156_30(e, ((Rt.n(x_199) / 41.0) + (double) (9)), ((Rt.n(z_200) / 41.0) + (double) (77)));
		Object mid_207 = noise156_30(e, ((Rt.n(x_199) / 15.0) + (double) (31)), ((Rt.n(z_200) / 15.0) + (double) (8)));
		e.nK_78 = K_204;
		e.nS_79 = (mix91105_43(e, e.fs_59) + (Rt.n(c_203) * 0.12));
		e.nY_80 = ((mix91105_43(e, e.fy_60) + (Rt.n(b_202) * 0.22)) + (Rt.n(c_203) * 0.12));
		e.nM_81 = m_205;
		if ((m_205 <= 0.0)) {
			{
				double s_210 = smooth1095_27(e, ((-m_205) / 0.75));
				return (((double) (e.SEA_27) - 0.1) - ((1.2 + (mix91105_43(e, e.fd_57) * ((double) (1) + (Rt.n(mid_207) * 0.25)))) * s_210));
			}
		}
		double h_208 = ((mix91105_43(e, e.fl_55) - (double) (e.SEA_27)) + (((Rt.n(big_206) * 2.6) + (Rt.n(mid_207) * 1.3)) * (0.7 + K_204)));
		if ((K_204 > 0.04)) {
			{
				double r1_212 = (1.0 - Math.abs(Rt.n(noise156_30(e, ((Rt.n(x_199) / 35.0) + (double) (3)), ((Rt.n(z_200) / 35.0) + (double) (55))))));
				double r2_213 = (1.0 - Math.abs(Rt.n(noise156_30(e, ((Rt.n(x_199) / 15.0) + (double) (71)), ((Rt.n(z_200) / 15.0) + (double) (13))))));
				double k_214 = Math.min(1.0, (K_204 * 1.12));
				Rt.drop((h_208 = (h_208 + (((k_214 * k_214) * ((((r1_212 * r1_212) * 12.0) + (r2_213 * 2.8)) - 3.2)) + ((k_214 * Rt.n(c_203)) * 0.7)))));
			}
		}
		return (((double) (e.SEA_27) + 0.35) + (Math.max(0.4, h_208) * smooth1095_27(e, ((m_205 / 0.6) + 0.06))));
	}
	static Object padF215_60(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object i_218 = p0;
		Object v_219 = rt.at(e.padC_65, i_218);
		if (Rt.truthy(v_219)) {
			return v_219;
		}
		double x_220 = (Rt.n(i_218) % (double) (e.W_25));
		int z_221 = (Rt.i32((Rt.n(i_218) / (double) (e.W_25))) | 0);
		double s_222 = 0.0;
		double w_223 = 0.0;
		double lo_224 = 0.0;
		boolean low_225 = ((rt.nat(rt.get(e.T_51, "type"), i_218) >= 2.0) && (rt.nat(rt.get(e.T_51, "type"), i_218) <= 4.0));
		{
			int b_227 = (-1);
			for (; ((double) (b_227) <= 1.0); Rt.drop((b_227++))) {
				{
					int a_229 = (-1);
					for (; ((double) (a_229) <= 1.0); Rt.drop((a_229++))) {
						{
							double X_231 = (x_220 + (double) (a_229));
							double Z_232 = ((double) (z_221) + (double) (b_227));
							if (((((X_231 < 0.0) || (Z_232 < 0.0)) || (X_231 >= (double) (e.W_25))) || (Z_232 >= (double) (e.W_25)))) {
								continue;
							}
							double j_233 = (X_231 + (Z_232 * (double) (e.W_25)));
							double k_234 = ((double) ((((a_229) != 0) ? 1 : 2)) * (double) ((((b_227) != 0) ? 1 : 2)));
							if (((rt.nat(rt.get(e.T_51, "type"), j_233) > 1.0) && (!(low_225) || (rt.nat(rt.get(e.T_51, "type"), j_233) < 5.0)))) {
								{
									Rt.drop((s_222 = (s_222 + (Rt.n(natAt1109_59(e, Rt.box(j_233))) * k_234))));
									Rt.drop((w_223 = (w_223 + k_234)));
								}
							}
							if (Rt.truthy(rt.at(e.isRiver_69, j_233))) {
								lo_224 = Math.max(lo_224, Rt.n(Rt.add(rt.at(e.RL_66, j_233), Rt.box(1))));
							}
						}
					}
				}
			}
		}
		v_219 = Rt.box((Rt.truthy(w_223) ? (s_222 / w_223) : ((double) (e.SEA_27) + (double) (1))));
		v_219 = Rt.box(Num.max(Rt.n(v_219), ((double) (e.SEA_27) + 1.2), lo_224));
		if (Rt.same(rt.at(rt.get(e.T_51, "type"), i_218), 7)) {
			v_219 = Rt.add(rt.at(e.RL_66, i_218), Rt.box(1));
		}
		Rt.drop(rt.put(e.padC_65, i_218, v_219));
		return v_219;
	}
	static Object curve236_73(S5 e, Object p0, Object p1, Object p2, Object p3, double p4, double p5, double p6, Object p7, Object p8, Object p9) {
		final Rt rt = e.rt;
		Object out_239 = p0;
		Object a_240 = p1;
		Object c_241 = p2;
		Object b_242 = p3;
		double wa_243 = p4;
		double wc_244 = p5;
		double wb_245 = p6;
		Object la_246 = p7;
		Object lc_247 = p8;
		Object lb_248 = p9;
		Object px_249 = rt.at(a_240, 0);
		Object pz_250 = rt.at(a_240, 1);
		double pw_251 = wa_243;
		Object pl_252 = la_246;
		int n_253 = 6;
		{
			int k_255 = 1;
			for (; ((double) (k_255) <= (double) (n_253)); Rt.drop((k_255++))) {
				{
					double t_257 = ((double) (k_255) / (double) (n_253));
					double u_258 = (1.0 - t_257);
					double x_259 = ((((u_258 * u_258) * rt.nat(a_240, 0)) + (((2.0 * u_258) * t_257) * rt.nat(c_241, 0))) + ((t_257 * t_257) * rt.nat(b_242, 0)));
					double z_260 = ((((u_258 * u_258) * rt.nat(a_240, 1)) + (((2.0 * u_258) * t_257) * rt.nat(c_241, 1))) + ((t_257 * t_257) * rt.nat(b_242, 1)));
					double w_261 = ((t_257 < 0.5) ? (wa_243 + (((wc_244 - wa_243) * t_257) * 2.0)) : (wc_244 + ((wb_245 - wc_244) * ((t_257 * 2.0) - 1.0))));
					Object l_262 = ((t_257 < 0.5) ? Rt.add(la_246, Rt.box((((Rt.n(lc_247) - Rt.n(la_246)) * t_257) * 2.0))) : Rt.add(lc_247, Rt.box(((Rt.n(lb_248) - Rt.n(lc_247)) * ((t_257 * 2.0) - 1.0)))));
					Rt.drop(rt.m_push(out_239, Rt.arr(px_249, pz_250, Rt.box(x_259), Rt.box(z_260), Rt.box(pw_251), Rt.box(w_261), pl_252, l_262)));
					px_249 = Rt.box(x_259);
					pz_250 = Rt.box(z_260);
					pw_251 = w_261;
					pl_252 = l_262;
				}
			}
		}
		return Rt.U;
	}
	static Object rivers263266_78(S265 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1481 = Rt.U; double t1482 = 0; Object t1483 = Rt.U; Object t1484 = Rt.U; Object t1485 = Rt.U; Object t1486 = Rt.U;
		u5.isRiver_69 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.RL_66 = rt.make("Int16Array", Rt.box(u5.N_26));
		u5.rpar_67 = rt.m_fill(rt.make("Int8Array", Rt.box(u5.N_26)), Rt.box((-1)));
		u5.rsegs_68 = rt.m_fill(rt.make("Array", Rt.box(u5.N_26)), (Object) null);
		Object d_267 = rt.make("Int16Array", Rt.box(u5.N_26));
		e.Q_268 = Rt.arr();
		{
			int i_274 = 0;
			for (; ((double) (i_274) < u5.N_26); Rt.drop((i_274++))) {
				if (Rt.same(rt.at(rt.get(u5.T_51, "type"), i_274), 7)) {
					Rt.drop(rt.nput(u5.isRiver_69, i_274, (double) (1)));
				}
			}
		}
		{
			int i_276 = 0;
			for (; ((double) (i_276) < u5.N_26); Rt.drop((i_276++))) {
				if (Rt.truthy(rt.at(u5.isRiver_69, i_276))) {
					{
						int r_278 = 0;
						for (; ((double) (r_278) < 4.0); Rt.drop((r_278++))) {
							{
								Object j_280 = near41120_68(u5, Rt.box(i_276), Rt.box(r_278));
								if ((((Rt.n(j_280) >= 0.0) && (rt.nat(rt.get(u5.T_51, "type"), j_280) < 2.0)) && !(Rt.truthy(rt.at(d_267, i_276))))) {
									{
										Rt.drop(rt.nput(d_267, i_276, (double) (1)));
										Rt.drop(rt.nput(u5.rpar_67, i_276, (double) (r_278)));
										Rt.drop(rt.m_push(e.Q_268, Rt.box(i_276)));
									}
								}
							}
						}
					}
				}
			}
		}
		{
			int q_283 = 0;
			for (; ((double) (q_283) < rt.nlen(e.Q_268)); Rt.drop((q_283++))) {
				{
					Object i_285 = rt.at(e.Q_268, q_283);
					{
						int r_287 = 0;
						for (; ((double) (r_287) < 4.0); Rt.drop((r_287++))) {
							{
								Object j_289 = near41120_68(u5, i_285, Rt.box(r_287));
								if ((((Rt.n(j_289) >= 0.0) && Rt.truthy(rt.at(u5.isRiver_69, j_289))) && !(Rt.truthy(rt.at(d_267, j_289))))) {
									{
										Rt.drop(rt.put(d_267, j_289, Rt.add(rt.at(d_267, i_285), Rt.box(1))));
										Rt.drop(rt.nput(u5.rpar_67, j_289, (((double) (r_287) + (double) (2)) % 4.0)));
										Rt.drop(rt.m_push(e.Q_268, j_289));
									}
								}
							}
						}
					}
				}
			}
		}
		e.kids_269 = Rt.ob();
		e.flow_270 = rt.make("Uint16Array", Rt.box(u5.N_26));
		{
			double q_292 = (rt.nlen(e.Q_268) - 1.0);
			for (; (q_292 >= 0.0); Rt.drop((q_292--))) {
				{
					Object i_294 = rt.at(e.Q_268, q_292);
					double v_295 = Math.max((double) (u5.SEA_27), Math.floor((Rt.n(natAt1109_59(u5, i_294)) - 2.0)));
					Rt.drop(rt.nput(u5.RL_66, i_294, (Rt.truthy(rt.at(u5.RL_66, i_294)) ? Math.min(rt.nat(u5.RL_66, i_294), v_295) : v_295)));
					Rt.drop(Rt.last(Rt.box(rt.nput(t1481 = e.flow_270, t1483 = i_294, (t1482 = rt.nat(t1481, t1483)) + 1)), t1482));
					Object p_296 = near41120_68(u5, i_294, rt.at(u5.rpar_67, i_294));
					if (Rt.truthy(rt.at(u5.isRiver_69, p_296))) {
						{
							Rt.drop(rt.put(u5.RL_66, p_296, (Rt.truthy(rt.at(u5.RL_66, p_296)) ? Rt.box(Math.min(rt.nat(u5.RL_66, p_296), rt.nat(u5.RL_66, i_294))) : rt.at(u5.RL_66, i_294))));
							Rt.drop(rt.put((t1484 = e.flow_270), (t1485 = p_296), Rt.add(rt.at(t1484, t1485), rt.at(e.flow_270, i_294))));
							Rt.drop(rt.m_push(rt.put(e.kids_269, p_296, (Rt.truthy((t1486 = rt.at(e.kids_269, p_296))) ? t1486 : Rt.arr())), i_294));
						}
					} else {
						if ((rt.nat(u5.RL_66, i_294) > ((double) (u5.SEA_27) + (double) (2)))) {
							Rt.drop(rt.nput(u5.RL_66, i_294, ((double) (u5.SEA_27) + (double) (2))));
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object rivers263272_88(S265 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1487 = Rt.U;
		for (It i302 = rt.iter(e.Q_268); i302.next(); ) {
			Object i_303 = i302.v;
			{
				double x_305 = (Rt.n(i_303) % (double) (u5.W_25));
				int z_306 = (Rt.i32((Rt.n(i_303) / (double) (u5.W_25))) | 0);
				Object C_307 = Rt.arr(Rt.box((((x_305 * 16.0) + (double) (8)) + ((h11099_29(u5, x_305, (double) (z_306), 31.0) - 0.5) * 8.0))), Rt.box(((((double) (z_306) * 16.0) + (double) (8)) + ((h11099_29(u5, x_305, (double) (z_306), 32.0) - 0.5) * 8.0))));
				Object out_308 = Rt.arr();
				Object p_309 = near41120_68(u5, i_303, rt.at(u5.rpar_67, i_303));
				boolean sea_310 = !(Rt.truthy(rt.at(u5.isRiver_69, p_309)));
				double drop_311 = (rt.nat(u5.RL_66, i_303) - (sea_310 ? (double) (u5.SEA_27) : rt.nat(u5.RL_66, p_309)));
				Object O_312 = cross1127_69(u5, i_303, rt.at(u5.rpar_67, i_303), 4.2, 40);
				Object lo_313 = ((drop_311 > 4.0) ? rt.at(u5.RL_66, i_303) : Rt.box((Rt.n(Rt.add(rt.at(u5.RL_66, i_303), (sea_310 ? Rt.box(u5.SEA_27) : rt.at(u5.RL_66, p_309)))) / 2.0)));
				double w_314 = wid298_87(e, i_303);
				double wo_315 = (sea_310 ? (w_314 + 0.8) : ((w_314 + wid298_87(e, p_309)) / 2.0));
				Object L_316 = (Rt.truthy((t1487 = rt.at(e.kids_269, i_303))) ? t1487 : Rt.arr());
				if (!(Rt.truthy(rt.len(L_316)))) {
					Rt.drop(curve236_73(u5, out_308, C_307, Rt.arr(Rt.box((Rt.n(Rt.add(rt.at(C_307, 0), rt.at(O_312, 0))) / 2.0)), Rt.box((Rt.n(Rt.add(rt.at(C_307, 1), rt.at(O_312, 1))) / 2.0))), O_312, 0.7, 1.3, wo_315, rt.at(u5.RL_66, i_303), rt.at(u5.RL_66, i_303), lo_313));
				}
				for (It i317 = rt.iter(L_316); i317.next(); ) {
					Object k_318 = i317.v;
					{
						Object A_320 = cross1127_69(u5, k_318, rt.at(u5.rpar_67, k_318), 4.2, 40);
						double dr_321 = (rt.nat(u5.RL_66, k_318) - rt.nat(u5.RL_66, i_303));
						Object la_322 = ((dr_321 > 4.0) ? rt.at(u5.RL_66, i_303) : Rt.box((Rt.n(Rt.add(rt.at(u5.RL_66, i_303), rt.at(u5.RL_66, k_318))) / 2.0)));
						Rt.drop(curve236_73(u5, out_308, A_320, C_307, O_312, ((w_314 + wid298_87(e, k_318)) / 2.0), w_314, wo_315, la_322, rt.at(u5.RL_66, i_303), lo_313));
					}
				}
				if (sea_310) {
					{
						Object E_324 = Rt.arr(Rt.box((((Rt.n(p_309) % (double) (u5.W_25)) * 16.0) + (double) (8))), Rt.box((((double) ((Rt.i32((Rt.n(p_309) / (double) (u5.W_25))) | 0)) * 16.0) + (double) (8))));
						Rt.drop(rt.m_push(out_308, Rt.arr(rt.at(O_312, 0), rt.at(O_312, 1), rt.at(E_324, 0), rt.at(E_324, 1), Rt.box(wo_315), Rt.box((wo_315 + 1.5)), Rt.box(u5.SEA_27), Rt.box(u5.SEA_27))));
					}
				}
				Rt.drop(rt.put(u5.rsegs_68, i_303, out_308));
			}
		}
		return Rt.GO;
	}
	static Object rivers263_77(S5 e) {
		final Rt rt = e.rt;
		S265 s265 = new S265(e);
		rivers263266_78(s265);
		rivers263272_88(s265);
		return Rt.U;
	}
	static double wid298_87(S265 e, Object p0) {
		final Rt rt = e.rt;
		Object i_301 = p0;
		return (1.8 + Math.min(2.8, (rt.nat(e.flow_270, i_301) * 0.11)));
	}
	static Object init325330_100(S327 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1488 = Rt.U; int t1489 = 0;
		u5.T_51 = e.ter_328;
		u5.seed_52 = (Rt.i32(Rt.n(e.sd_329)) | 0);
		u5.tab_53 = rt.make("Float32Array", Rt.box(16384));
		{
			int k_333 = 0;
			for (; ((double) (k_333) < 16384.0); Rt.drop((k_333++))) {
				Rt.drop(rt.nput(u5.tab_53, k_333, ((h11099_29(u5, (double) ((k_333 & 127)), (double) ((k_333 >> 7)), 900.0) * 2.0) - 1.0)));
			}
		}
		u5.fl_55 = rt.make("Float32Array", Rt.box(u5.N_26));
		u5.fm_56 = rt.make("Float32Array", Rt.box(u5.N_26));
		u5.fd_57 = rt.make("Float32Array", Rt.box(u5.N_26));
		u5.fk_58 = rt.make("Float32Array", Rt.box(u5.N_26));
		u5.fs_59 = rt.make("Float32Array", Rt.box(u5.N_26));
		u5.fy_60 = rt.make("Float32Array", Rt.box(u5.N_26));
		u5.ft_61 = rt.make("Float32Array", Rt.box(u5.N_26));
		{
			int i_335 = 0;
			for (; ((double) (i_335) < u5.N_26); Rt.drop((i_335++))) {
				{
					Object t_337 = rt.at(rt.get(u5.T_51, "type"), i_335);
					Rt.drop(rt.nput(u5.fl_55, i_335, ((Rt.n(t_337) < 2.0) ? 62.5 : (65.5 + ((rt.nat(rt.get(u5.T_51, "lvl"), i_335) - 1.0) * 6.0)))));
					Rt.drop(rt.nput(u5.fm_56, i_335, (double) (((Rt.n(t_337) < 2.0) ? (-1) : 1))));
					Rt.drop(rt.nput(u5.fd_57, i_335, (Rt.same(t_337, 0) ? 19.0 : (Rt.same(t_337, 1) ? 4.5 : 0.0))));
					Rt.drop(rt.nput(u5.fk_58, i_335, (Rt.same(t_337, 6) ? 1.0 : (Rt.same(t_337, 5) ? 0.72 : 0.0))));
					Rt.drop(rt.nput(u5.fs_59, i_335, (double) ((Rt.same(t_337, 6) ? 1 : 0))));
					Rt.drop(rt.nput(u5.fy_60, i_335, (double) ((Rt.same(t_337, 4) ? 1 : 0))));
					Rt.drop(rt.nput(u5.ft_61, i_335, (double) ((Rt.truthy(rt.at(rt.get(u5.T_51, "tree"), i_335)) ? 1 : 0))));
				}
			}
		}
		{
			Object far_339 = rt.make("Uint8Array", Rt.box(u5.N_26));
			Object Q_340 = Rt.arr();
			{
				int i_342 = 0;
				for (; ((double) (i_342) < u5.N_26); Rt.drop((i_342++))) {
					if (Rt.same(rt.at(u5.fk_58, i_342), 0)) {
						Rt.drop(rt.m_push(Q_340, Rt.box(i_342)));
					} else {
						Rt.drop(rt.nput(far_339, i_342, (double) (99)));
					}
				}
			}
			{
				int d_344 = 1;
				for (; ((double) (d_344) < 8.0); Rt.drop((d_344++))) {
					{
						Object q_346 = Rt.arr();
						for (It i347 = rt.iter(Q_340); i347.next(); ) {
							Object i_348 = i347.v;
							{
								int r_350 = 0;
								for (; ((double) (r_350) < 4.0); Rt.drop((r_350++))) {
									{
										Object j_352 = near41120_68(u5, i_348, Rt.box(r_350));
										if (((Rt.n(j_352) >= 0.0) && Rt.same(rt.at(far_339, j_352), 99))) {
											{
												Rt.drop(rt.nput(far_339, j_352, (double) (d_344)));
												Rt.drop(rt.m_push(q_346, j_352));
											}
										}
									}
								}
							}
						}
						Q_340 = q_346;
					}
				}
			}
			{
				int i_355 = 0;
				for (; ((double) (i_355) < u5.N_26); Rt.drop((i_355++))) {
					if (Rt.truthy(rt.at(far_339, i_355))) {
						{
							double d_357 = Math.min(rt.nat(far_339, i_355), 8.0);
							Rt.drop(rt.put((t1488 = u5.fl_55), (t1489 = i_355), Rt.add(rt.at(t1488, t1489), Rt.box(((d_357 * 2.0) + ((d_357 * d_357) * 0.45))))));
						}
					}
				}
			}
		}
		u5.wood_62 = rt.make("Uint8Array", Rt.box(u5.N_26));
		{
			int i_359 = 0;
			for (; ((double) (i_359) < u5.N_26); Rt.drop((i_359++))) {
				if (Rt.truthy(rt.at(rt.get(u5.T_51, "tree"), i_359))) {
					{
						Object n_361 = noise156_30(u5, ((((double) (i_359) % (double) (u5.W_25)) / 6.0) + (double) (19)), (((double) ((Rt.i32(((double) (i_359) / (double) (u5.W_25))) | 0)) / 6.0) + (double) (23)));
						Rt.drop(rt.nput(u5.wood_62, i_359, (double) ((Rt.same(rt.at(rt.get(u5.T_51, "tree"), i_359), 3) ? 3 : ((Rt.n(n_361) > 0.3) ? 2 : ((Rt.n(n_361) < (-0.42)) ? 3 : 1))))));
					}
				}
			}
		}
		u5.fl_55 = blur1140_98(u5, blur1140_98(u5, u5.fl_55));
		u5.fd_57 = blur1140_98(u5, u5.fd_57);
		u5.natC_64 = rt.make("Float32Array", Rt.box(u5.N_26));
		u5.padC_65 = rt.make("Float32Array", Rt.box(u5.N_26));
		Rt.drop(rivers263_77(u5));
		u5.padC_65 = rt.make("Float32Array", Rt.box(u5.N_26));
		{
			int i_363 = 0;
			for (; ((double) (i_363) < u5.N_26); Rt.drop((i_363++))) {
				Rt.drop(padF215_60(u5, Rt.box(i_363)));
			}
		}
		return Rt.GO;
	}
	static Object init325331_107(S327 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1490 = Rt.U; int t1491 = 0; Object t1492 = Rt.U; Object t1493 = Rt.U;
		{
			int k_365 = 0;
			int go_366 = 1;
			for (; (((double) (k_365) < 50.0) && ((go_366) != 0)); Rt.drop((k_365++))) {
				{
					go_366 = 0;
					{
						int i_369 = 0;
						for (; ((double) (i_369) < u5.N_26); Rt.drop((i_369++))) {
							if (((rt.nat(rt.get(u5.T_51, "type"), i_369) > 1.0) && (rt.nat(rt.get(u5.T_51, "type"), i_369) < 6.0))) {
								{
									int r_371 = 0;
									for (; ((double) (r_371) < 2.0); Rt.drop((r_371++))) {
										{
											Object j_373 = near41120_68(u5, Rt.box(i_369), Rt.box(r_371));
											if ((((Rt.n(j_373) < 0.0) || (rt.nat(rt.get(u5.T_51, "type"), j_373) < 2.0)) || (rt.nat(rt.get(u5.T_51, "type"), j_373) >= 6.0))) {
												continue;
											}
											double lim_374 = ((Rt.same(rt.at(rt.get(u5.T_51, "type"), i_369), 5) || Rt.same(rt.at(rt.get(u5.T_51, "type"), j_373), 5)) ? 4.0 : 2.5);
											double d_375 = (rt.nat(u5.padC_65, i_369) - rt.nat(u5.padC_65, j_373));
											double e_376 = (Math.abs(d_375) - lim_374);
											if ((e_376 > 0.05)) {
												{
													double a_378 = (Rt.truthy(rt.at(u5.isRiver_69, i_369)) ? 0.0 : (Rt.truthy(rt.at(u5.isRiver_69, j_373)) ? 1.0 : ((Rt.same(rt.at(rt.get(u5.T_51, "type"), i_369), 5) && (rt.nat(rt.get(u5.T_51, "type"), j_373) < 5.0)) ? 0.88 : ((Rt.same(rt.at(rt.get(u5.T_51, "type"), j_373), 5) && (rt.nat(rt.get(u5.T_51, "type"), i_369) < 5.0)) ? 0.12 : 0.5))));
													double s_379 = ((d_375 > 0.0) ? e_376 : (-e_376));
													Rt.drop(rt.nput((t1490 = u5.padC_65), (t1491 = i_369), (rt.nat(t1490, t1491) - (s_379 * a_378))));
													if (!(Rt.truthy(rt.at(u5.isRiver_69, j_373)))) {
														Rt.drop(rt.put((t1492 = u5.padC_65), (t1493 = j_373), Rt.add(rt.at(t1492, t1493), Rt.box((s_379 * (1.0 - a_378))))));
													}
													go_366 = 1;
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
		{
			int i_381 = 0;
			for (; ((double) (i_381) < u5.N_26); Rt.drop((i_381++))) {
				if (((rt.nat(rt.get(u5.T_51, "type"), i_381) > 1.0) && !(Rt.truthy(rt.at(u5.isRiver_69, i_381))))) {
					{
						double x_383 = ((double) (i_381) % (double) (u5.W_25));
						int z_384 = (Rt.i32(((double) (i_381) / (double) (u5.W_25))) | 0);
						{
							int b_386 = (-1);
							for (; ((double) (b_386) <= 1.0); Rt.drop((b_386++))) {
								{
									int a_388 = (-1);
									for (; ((double) (a_388) <= 1.0); Rt.drop((a_388++))) {
										{
											Object j_390 = Rt.add(clamp1089_26(u5, Rt.box((x_383 + (double) (a_388))), 0, 95.0), Rt.box((Rt.n(clamp1089_26(u5, Rt.box(((double) (z_384) + (double) (b_386))), 0, 95.0)) * (double) (u5.W_25))));
											if ((Rt.truthy(rt.at(u5.isRiver_69, j_390)) && Rt.lt(rt.at(u5.padC_65, i_381), Rt.add(rt.at(u5.RL_66, j_390), Rt.box(1))))) {
												Rt.drop(rt.put(u5.padC_65, i_381, Rt.add(rt.at(u5.RL_66, j_390), Rt.box(1))));
											}
										}
									}
								}
							}
						}
						if ((rt.nat(u5.padC_65, i_381) < ((double) (u5.SEA_27) + 1.2))) {
							Rt.drop(rt.nput(u5.padC_65, i_381, ((double) (u5.SEA_27) + 1.2)));
						}
					}
				}
			}
		}
		u5.cache_70 = rt.m_fill(rt.make("Array", Rt.box(u5.N_26)), (Object) null);
		u5.trees_71 = rt.m_fill(rt.make("Array", Rt.box(u5.N_26)), (Object) null);
		u5.codes_91 = (Object) null;
		u5.order_107 = Rt.arr();
		u5.plotM_94 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.roadT_95 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.wallM_96 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.kindT_97 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.markT_98 = rt.make("Int32Array", Rt.box(u5.N_26));
		u5.sigs_99 = rt.make("Int32Array", Rt.box(u5.N_26));
		u5.segR_100 = rt.m_fill(rt.make("Array", Rt.box(u5.N_26)), (Object) null);
		u5.decks_101 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.key_102 = "";
		u5.S0_54 = (Object) null;
		u5.vv_103 = Rt.box((-1));
		u5.mm_104 = Rt.box((-1));
		u5.yy_105 = Rt.box((-1));
		u5.nets_106 = Rt.ob();
		Rt.drop(rt.m_fill(u5.sigs_99, Rt.box(1)));
		return u5.Land_148;
	}
	static Object init325_99(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S327 s327 = new S327(e);
		s327.ter_328 = p0;
		s327.sd_329 = p1;
		init325330_100(s327);
		Object q331 = init325331_107(s327);
		if (q331 != Rt.GO) return q331;
		return Rt.U;
	}
	static Object attach391_112(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object sim_394 = p0;
		e.Sim_50 = sim_394;
		e.S0_54 = (Object) null;
		Rt.drop(fresh395_122(e));
		return e.Land_148;
	}
	static Object fresh395_122(S5 e) {
		final Rt rt = e.rt;
		if (!(Rt.truthy(e.Sim_50))) {
			return Rt.U;
		}
		Object S_398 = rt.callM(e.Sim_50, "S");
		if (!(Rt.truthy(S_398))) {
			return Rt.U;
		}
		if ((!Rt.same(S_398, e.S0_54) || !Rt.same(rt.callM(e.Sim_50, "ter"), e.seenTer_108))) {
			{
				Object s_403 = e.Sim_50;
				Rt.drop(init325_99(e, rt.callM(e.Sim_50, "ter"), rt.get(S_398, "seed")));
				e.Sim_50 = s_403;
				e.S0_54 = S_398;
				e.seenTer_108 = e.T_51;
			}
		}
		if ((Rt.same(rt.get(S_398, "v"), e.vv_103) && Rt.same(rt.get(S_398, "m"), e.mm_104))) {
			return Rt.U;
		}
		e.mm_104 = rt.get(S_398, "m");
		int y_399 = (Rt.i32((Rt.n(Rt.add(rt.get(S_398, "m"), Rt.box(11))) / 12.0)) | 0);
		Object W0_400 = rt.get(S_398, "walls");
		Object k_401 = Rt.cat(rt.get(S_398, "v"), "|", (Rt.truthy(W0_400) ? rt.get(W0_400, "v") : Rt.box(0)), "|", (Rt.truthy(rt.get(S_398, "places")) ? rt.get(rt.get(S_398, "places"), "nt") : Rt.box(0)), "|");
		for (It i404 = rt.iter(rt.get(S_398, "tl")); i404.next(); ) {
			Object t_405 = i404.v;
			Rt.drop((k_401 = Rt.cat(k_401, Rt.cat(rt.get(t_405, "id"), ":", Rt.str((double) (townWear1166_119(e, t_405))), rt.get(t_405, "tool"), ","))));
		}
		if ((Rt.same(k_401, e.key_102) && Rt.same(y_399, e.yy_105))) {
			return Rt.U;
		}
		e.key_102 = k_401;
		e.vv_103 = rt.get(S_398, "v");
		e.yy_105 = Rt.box(y_399);
		Rt.drop(sync507_157(e, S_398));
		return Rt.U;
	}
	static Object net406413_135(S408 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1494 = Rt.U; Object t1495 = Rt.U;
		e.done_414 = Rt.arr();
		e.bk_415 = Rt.arr();
		e.want_416 = 0;
		e.goal_417 = Rt.ob();
		for (It i429 = rt.iter(e.homes_410); i429.next(); ) {
			Object i_430 = i429.v;
			{
				Object b_432 = rt.at(rt.get(e.S_412, "bl"), i_430);
				double n_433 = mids1188_132(u5, i_430, faceOf1177_128(u5, i_430, b_432, e.t_409));
				Rt.drop(rt.put(e.goal_417, n_433, Rt.add((Rt.truthy((t1494 = rt.at(e.goal_417, n_433))) ? t1494 : Rt.box(0)), Rt.box((Rt.is(rt.get(b_432, "k"), "house") ? 1.0 : (Rt.is(rt.get(b_432, "k"), "farm") ? 0.5 : 1.5))))));
			}
		}
		for (It i434 = rt.iter(e.ends_411); i434.next(); ) {
			Object n_435 = i434.v;
			Rt.drop(rt.put(e.goal_417, n_435, Rt.add((Rt.truthy((t1495 = rt.at(e.goal_417, n_435))) ? t1495 : Rt.box(0)), Rt.box(3))));
		}
		{
			final Object o436 = e.goal_417;
			for (String i436 : rt.keysIn(o436)) {
				if (!rt.still(o436, i436)) continue;
				Object n_437 = i436;
				Rt.drop((e.want_416++));
			}
		}
		int R_418 = 15;
		e.X0_419 = Math.max(1.0, (Rt.n(rt.get(e.t_409, "x")) - (double) (R_418)));
		e.X1_420 = Math.min(((double) (u5.W_25) - 2.0), Rt.n(Rt.add(rt.get(e.t_409, "x"), Rt.box(R_418))));
		e.Z0_421 = Math.max(1.0, (Rt.n(rt.get(e.t_409, "y")) - (double) (R_418)));
		e.Z1_422 = Math.min(((double) (u5.W_25) - 2.0), Rt.n(Rt.add(rt.get(e.t_409, "y"), Rt.box(R_418))));
		{
			double z_439 = e.Z0_421;
			for (; (z_439 <= (e.Z1_422 + (double) (1))); Rt.drop((z_439++))) {
				{
					double q_441 = (4.0 * (e.X0_419 + (z_439 * (double) (u5.W_25))));
					double e_442 = ((4.0 * ((e.X1_420 + (double) (1)) + (z_439 * (double) (u5.W_25)))) + (double) (4));
					for (; (q_441 < e_442); Rt.drop((q_441++))) {
						{
							Rt.drop(rt.nput(u5.DI_115, q_441, (double) (1000000)));
							Rt.drop(rt.nput(u5.US_117, q_441, (double) (0)));
						}
					}
				}
			}
		}
		Object w_423 = Rt.add(rt.get(e.t_409, "x"), Rt.box((Rt.n(rt.get(e.t_409, "y")) * (double) (u5.W_25))));
		{
			int r_452 = 0;
			for (; ((double) (r_452) < 4.0); Rt.drop((r_452++))) {
				Rt.drop(put444_138(e, Rt.box(mids1188_132(u5, w_423, r_452)), 0.0, Rt.box((-1))));
			}
		}
		return Rt.GO;
	}
	static Object net406427_142(S408 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1496 = Rt.U; Object t1497 = Rt.U; Object t1498 = Rt.U;
		{
			int d_469 = 0;
			for (; ((((double) (d_469) < rt.nlen(e.bk_415)) && ((double) (d_469) < 700.0)) && ((double) (e.want_416) > 0.0)); Rt.drop((d_469++))) {
				{
					Object q_471 = rt.at(e.bk_415, d_469);
					if (Rt.truthy(q_471)) {
						{
							int h_473 = 0;
							for (; ((double) (h_473) < rt.nlen(q_471)); Rt.drop((h_473++))) {
								{
									Object n_475 = rt.at(q_471, h_473);
									if (!Rt.same(rt.at(u5.DI_115, n_475), d_469)) {
										continue;
									}
									if ((rt.nat(u5.US_117, n_475) < 0.0)) {
										continue;
									}
									Rt.drop(rt.nput(u5.US_117, n_475, (double) ((-1))));
									Rt.drop(rt.m_push(e.done_414, n_475));
									if (Rt.truthy(rt.at(e.goal_417, n_475))) {
										Rt.drop((e.want_416--));
									}
									int i_476 = (Rt.i32(Rt.n(n_475)) >> 2);
									int k_477 = (Rt.i32(Rt.n(n_475)) & 3);
									double x_478 = ((double) (i_476) % (double) (u5.W_25));
									int z_479 = (Rt.i32(((double) (i_476) / (double) (u5.W_25))) | 0);
									if (((((x_478 < e.X0_419) || ((double) (z_479) < e.Z0_421)) || (x_478 > e.X1_420)) || ((double) (z_479) > e.Z1_422))) {
										continue;
									}
									if ((k_477 == 0)) {
										{
											Rt.drop(put444_138(e, Rt.add(n_475, Rt.box(1)), ((double) (d_469) + side453_139(e, (double) (i_476), ((double) (i_476) - (double) (u5.W_25)))), n_475));
											Rt.drop(put444_138(e, Rt.box(((Rt.n(n_475) - 4.0) + (double) (1))), ((double) (d_469) + side453_139(e, ((double) (i_476) - 1.0), (((double) (i_476) - 1.0) - (double) (u5.W_25)))), n_475));
											Rt.drop(put444_138(e, Rt.add(n_475, Rt.box(2)), ((double) (d_469) + side453_139(e, (double) (i_476), ((double) (i_476) - 1.0))), n_475));
											Rt.drop(put444_138(e, Rt.box(((Rt.n(n_475) - (4.0 * (double) (u5.W_25))) + (double) (2))), ((double) (d_469) + side453_139(e, ((double) (i_476) - (double) (u5.W_25)), (((double) (i_476) - (double) (u5.W_25)) - 1.0))), n_475));
										}
									} else {
										if ((k_477 == 1)) {
											{
												double c_482 = ((double) (d_469) + side453_139(e, (double) (i_476), ((double) (i_476) - (double) (u5.W_25))));
												Rt.drop(put444_138(e, Rt.box((4.0 * (double) (i_476))), c_482, n_475));
												Rt.drop(put444_138(e, Rt.box(((4.0 * (double) (i_476)) + (double) (4))), c_482, n_475));
												Rt.drop(put444_138(e, Rt.box(((4.0 * (double) (i_476)) + (double) (3))), ((double) (d_469) + thru461_141(e, (double) (i_476), 3)), n_475));
												Rt.drop(put444_138(e, Rt.box(((4.0 * ((double) (i_476) - (double) (u5.W_25))) + (double) (3))), ((double) (d_469) + thru461_141(e, ((double) (i_476) - (double) (u5.W_25)), 1)), n_475));
											}
										} else {
											if ((k_477 == 2)) {
												{
													double c_484 = ((double) (d_469) + side453_139(e, (double) (i_476), ((double) (i_476) - 1.0)));
													Rt.drop(put444_138(e, Rt.box((4.0 * (double) (i_476))), c_484, n_475));
													Rt.drop(put444_138(e, Rt.box((4.0 * ((double) (i_476) + (double) (u5.W_25)))), c_484, n_475));
													Rt.drop(put444_138(e, Rt.box(((4.0 * (double) (i_476)) + (double) (3))), ((double) (d_469) + thru461_141(e, (double) (i_476), 2)), n_475));
													Rt.drop(put444_138(e, Rt.box(((4.0 * ((double) (i_476) - 1.0)) + (double) (3))), ((double) (d_469) + thru461_141(e, ((double) (i_476) - 1.0), 0)), n_475));
												}
											} else {
												{
													int r_486 = 0;
													for (; ((double) (r_486) < 4.0); Rt.drop((r_486++))) {
														Rt.drop(put444_138(e, Rt.box(mids1188_132(u5, Rt.box(i_476), r_486)), ((double) (d_469) + thru461_141(e, (double) (i_476), r_486)), n_475));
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
		for (It i487 = rt.iter(e.done_414); i487.next(); ) {
			Object n_488 = i487.v;
			Rt.drop(rt.put(u5.US_117, n_488, (Rt.truthy((t1496 = rt.at(e.goal_417, n_488))) ? t1496 : Rt.box(0))));
		}
		Object out_428 = Rt.arr();
		{
			double h_490 = (rt.nlen(e.done_414) - 1.0);
			for (; (h_490 >= 0.0); Rt.drop((h_490--))) {
				{
					Object n_492 = rt.at(e.done_414, h_490);
					Object p_493 = rt.at(u5.PR_116, n_492);
					if (((rt.nat(u5.US_117, n_492) > 0.0) && (Rt.n(p_493) >= 0.0))) {
						{
							Rt.drop(rt.put((t1497 = u5.US_117), (t1498 = p_493), Rt.add(rt.at(t1497, t1498), rt.at(u5.US_117, n_492))));
							Rt.drop(rt.m_push(out_428, Rt.arr(n_492, p_493, rt.at(u5.US_117, n_492))));
						}
					}
				}
			}
		}
		return out_428;
	}
	static Object net406_134(S5 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		S408 s408 = new S408(e);
		s408.t_409 = p0;
		s408.homes_410 = p1;
		s408.ends_411 = p2;
		s408.S_412 = p3;
		net406413_135(s408);
		Object q427 = net406427_142(s408);
		if (q427 != Rt.GO) return q427;
		return Rt.U;
	}
	static Object put444_138(S408 e, Object p0, double p1, Object p2) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1499 = Rt.U;
		Object n_447 = p0;
		double d_448 = p1;
		Object p_449 = p2;
		if ((d_448 < rt.nat(u5.DI_115, n_447))) {
			{
				Rt.drop(rt.nput(u5.DI_115, n_447, d_448));
				Rt.drop(rt.put(u5.PR_116, n_447, p_449));
				Rt.drop(rt.m_push(rt.put(e.bk_415, d_448, (Rt.truthy((t1499 = rt.at(e.bk_415, d_448))) ? t1499 : Rt.arr())), n_447));
			}
		}
		return Rt.U;
	}
	static double side453_139(S408 e, double p0, double p1) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double i_456 = p0;
		double j_457 = p1;
		Object a_458 = rt.at(rt.get(u5.T_51, "type"), i_456);
		Object b_459 = rt.at(rt.get(u5.T_51, "type"), j_457);
		if ((((Rt.n(a_458) < 2.0) || Rt.same(a_458, 7)) && ((Rt.n(b_459) < 2.0) || Rt.same(b_459, 7)))) {
			return 100000.0;
		}
		double c_460 = ((double) (8) + (Math.abs((padY1116_65(u5, Rt.box(i_456)) - padY1116_65(u5, Rt.box(j_457)))) * 3.0));
		if (((((Rt.n(a_458) < 2.0) || (Rt.n(b_459) < 2.0)) || Rt.same(a_458, 7)) || Rt.same(b_459, 7))) {
			Rt.drop((c_460 = (c_460 + (double) (16))));
		}
		if ((Rt.truthy(rt.at(u5.wallM_96, i_456)) && Rt.truthy(rt.at(u5.wallM_96, j_457)))) {
			Rt.drop((c_460 = (c_460 + (double) (200))));
		}
		if ((Rt.same(a_458, 6) || Rt.same(b_459, 6))) {
			Rt.drop((c_460 = (c_460 + (double) (10))));
		}
		if ((!(Rt.truthy(rt.at(u5.plotM_94, i_456))) && !(Rt.truthy(rt.at(u5.plotM_94, j_457))))) {
			Rt.drop((c_460 = (c_460 + (double) (4))));
		}
		return c_460;
	}
	static double thru461_141(S408 e, double p0, int p1) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double i_464 = p0;
		int r_465 = p1;
		if (Rt.truthy(rt.at(u5.plotM_94, i_464))) {
			return 100000.0;
		}
		Object a_466 = rt.at(rt.get(u5.T_51, "type"), i_464);
		Object j_467 = near41120_68(u5, Rt.box(i_464), Rt.box(r_465));
		if (Rt.same(rt.at(u5.wallM_96, i_464), 1)) {
			return 210.0;
		}
		if (Rt.truthy(rt.at(u5.roadT_95, i_464))) {
			return 5.0;
		}
		if (((Rt.n(a_466) < 2.0) || Rt.same(a_466, 7))) {
			return 100000.0;
		}
		return (((double) ((Rt.truthy(rt.at(rt.get(u5.T_51, "tree"), i_464)) ? 14 : 9)) + (double) (((Rt.n(a_466) >= 5.0) ? 8 : 0))) + ((Rt.n(j_467) >= 0.0) ? (Math.abs((padY1116_65(u5, Rt.box(i_464)) - padY1116_65(u5, j_467))) * 2.0) : 0.0));
	}
	static Object nodeAt495_151(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t1500 = Rt.U; boolean t1501 = false;
		Object n_498 = p0;
		int i_499 = (Rt.i32(Rt.n(n_498)) >> 2);
		int k_500 = (Rt.i32(Rt.n(n_498)) & 3);
		double x_501 = ((double) (i_499) % (double) (e.W_25));
		int z_502 = (Rt.i32(((double) (i_499) / (double) (e.W_25))) | 0);
		if ((k_500 == 0)) {
			return Rt.arr(Rt.box(((x_501 * 16.0) + ((h11099_29(e, x_501, (double) (z_502), 51.0) - 0.5) * 1.6))), Rt.box((((double) (z_502) * 16.0) + ((h11099_29(e, x_501, (double) (z_502), 52.0) - 0.5) * 1.6))));
		}
		if ((k_500 == 3)) {
			return Rt.arr(Rt.box((((x_501 * 16.0) + (double) (8)) + ((h11099_29(e, x_501, (double) (z_502), 53.0) - 0.5) * 5.0))), Rt.box(((((double) (z_502) * 16.0) + (double) (8)) + ((h11099_29(e, x_501, (double) (z_502), 54.0) - 0.5) * 5.0))));
		}
		double j_503 = ((k_500 == 1) ? ((double) (i_499) - (double) (e.W_25)) : ((double) (i_499) - 1.0));
		Object tight_504 = (Rt.truthy((t1500 = rt.at(e.plotM_94, i_499))) ? t1500 : ((t1501 = (j_503 >= 0.0)) ? rt.at(e.plotM_94, j_503) : Rt.box(t1501)));
		double o_505 = ((h11099_29(e, x_501, (double) (z_502), ((double) (54) + (double) (k_500))) - 0.5) * (Rt.truthy(tight_504) ? 1.4 : 6.0));
		double s_506 = ((h11099_29(e, x_501, (double) (z_502), ((double) (57) + (double) (k_500))) - 0.5) * (Rt.truthy(tight_504) ? 1.2 : 0.0));
		return ((k_500 == 1) ? Rt.arr(Rt.box((((x_501 * 16.0) + (double) (8)) + o_505)), Rt.box((((double) (z_502) * 16.0) + s_506))) : Rt.arr(Rt.box(((x_501 * 16.0) + s_506)), Rt.box(((((double) (z_502) * 16.0) + (double) (8)) + o_505))));
	}
	static Object sync507511_158(S509 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1502 = Rt.U; Object t1503 = Rt.U; Object t1504 = Rt.U; Object t1505 = Rt.U;
		u5.plotM_94 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.roadT_95 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.wallM_96 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.kindT_97 = rt.make("Uint8Array", Rt.box(u5.N_26));
		u5.segR_100 = rt.m_fill(rt.make("Array", Rt.box(u5.N_26)), (Object) null);
		u5.decks_101 = rt.make("Uint8Array", Rt.box(u5.N_26));
		Rt.drop(rt.m_fill(u5.spC_87, Rt.box(0)));
		Rt.drop(rt.m_fill(u5.haC_89, Rt.box(0)));
		e.code_512 = rt.make("Int32Array", Rt.box(u5.N_26));
		e.homes_513 = Rt.ob();
		Object q_514 = (Rt.truthy((t1502 = rt.get(e.S_510, "places"))) ? t1502 : Rt.ob());
		e.K_515 = (Rt.truthy((t1503 = rt.get(u5.Sim_50, "mod"))) ? rt.callM(u5.Sim_50, "mod", "stock") : t1503);
		{
			final Object o527 = rt.get(e.S_510, "bl");
			for (String i527 : rt.keysIn(o527)) {
				if (!rt.still(o527, i527)) continue;
				Object s_528 = i527;
				{
					double i_530 = Rt.n(s_528);
					Object b_531 = rt.at(rt.get(e.S_510, "bl"), s_528);
					Object ty_532 = rt.at(rt.get(u5.T_51, "type"), i_530);
					Rt.drop(rt.nput(u5.plotM_94, i_530, (double) ((((Rt.n(ty_532) < 2.0) || Rt.same(ty_532, 7)) ? 4 : (Rt.is(rt.get(b_531, "k"), "farm") ? 2 : ((Rt.truthy(rt.at(u5.PLAZA_109, rt.get(b_531, "k"))) && !(Rt.truthy(rt.get(b_531, "ruin")))) ? 3 : (Rt.truthy(rt.get(b_531, "ruin")) ? 5 : 1)))))));
					Object t_533 = rt.at(rt.get(e.S_510, "towns"), rt.get(b_531, "t"));
					if (((Rt.truthy(t_533) && !(Rt.truthy(rt.get(t_533, "end")))) && !(Rt.truthy(rt.get(b_531, "ruin"))))) {
						Rt.drop(rt.m_push(rt.put(e.homes_513, rt.get(b_531, "t"), (Rt.truthy((t1504 = rt.at(e.homes_513, rt.get(b_531, "t")))) ? t1504 : Rt.arr())), Rt.box(i_530)));
					}
				}
			}
		}
		for (It i534 = rt.iter((Rt.truthy((t1505 = rt.get(e.S_510, "poi"))) ? t1505 : Rt.arr())); i534.next(); ) {
			Object o_535 = i534.v;
			{
				Object i_537 = Rt.add(rt.get(o_535, "x"), Rt.box((Rt.n(rt.get(o_535, "y")) * (double) (u5.W_25))));
				if ((((!(Rt.truthy(rt.at(u5.plotM_94, i_537))) && !(Rt.truthy(rt.at(rt.get(e.S_510, "rd"), i_537)))) && (rt.nat(rt.get(u5.T_51, "type"), i_537) > 1.0)) && !Rt.same(rt.at(rt.get(u5.T_51, "type"), i_537), 7))) {
					Rt.drop(rt.nput(u5.plotM_94, i_537, (double) (6)));
				}
			}
		}
		{
			final Object o538 = rt.get(e.S_510, "rd");
			for (String i538 : rt.keysIn(o538)) {
				if (!rt.still(o538, i538)) continue;
				Object s_539 = i538;
				if ((!(Rt.truthy(rt.at(u5.plotM_94, s_539))) && Rt.truthy(rt.at(rt.get(e.S_510, "rd"), s_539)))) {
					Rt.drop(rt.nput(u5.roadT_95, s_539, (double) (1)));
				}
			}
		}
		if ((Rt.truthy(rt.get(e.S_510, "walls")) && Rt.truthy(rt.get(rt.get(e.S_510, "walls"), "l")))) {
			{
				Object G_541 = walls1216_282(u5);
				for (It i542 = rt.iter(rt.get(rt.get(e.S_510, "walls"), "l")); i542.next(); ) {
					Object w_543 = i542.v;
					{
						int n_545 = 0;
						for (; ((double) (n_545) < rt.nlen(rt.get(w_543, "p"))); Rt.drop((n_545++))) {
							{
								Object f_547 = (Rt.truthy(rt.get(w_543, "f")) ? rt.at(rt.get(w_543, "f"), n_545) : Rt.box(0));
								Object i_548 = rt.at(rt.get(w_543, "p"), n_545);
								if ((!Rt.same(f_547, 1) && ((rt.nat(rt.get(w_543, "h"), n_545) > 0.0) || Rt.is(rt.get(w_543, "s"), "build")))) {
									Rt.drop(rt.nput(u5.wallM_96, i_548, (double) ((((Rt.n(f_547) > 1.0) || ((Rt.truthy(G_541) && Rt.truthy(rt.get(G_541, "gateAt"))) ? Rt.truthy(rt.callM(G_541, "gateAt", i_548)) : Rt.truthy(rt.at(rt.get(e.S_510, "rd"), i_548)))) ? 2 : 1))));
								}
							}
						}
					}
				}
			}
		}
		if (Rt.truthy(rt.get(q_514, "trees"))) {
			{
				final Object o549 = rt.get(q_514, "trees");
				for (String i549 : rt.keysIn(o549)) {
					if (!rt.still(o549, i549)) continue;
					Object s_550 = i549;
					Rt.drop(rt.put(u5.kindT_97, s_550, rt.at(rt.get(q_514, "trees"), s_550)));
				}
			}
		}
		if (Rt.truthy(rt.get(q_514, "oaks"))) {
			for (It i551 = rt.iter(rt.get(q_514, "oaks")); i551.next(); ) {
				Object o_552 = i551.v;
				Rt.drop(rt.nput(u5.kindT_97, rt.get(o_552, "i"), (double) (99)));
			}
		}
		if (Rt.truthy(rt.get(q_514, "golems"))) {
			for (It i553 = rt.iter(rt.get(q_514, "golems")); i553.next(); ) {
				Object o_554 = i553.v;
				if (!(Rt.truthy(rt.at(u5.kindT_97, rt.get(o_554, "i"))))) {
					Rt.drop(rt.nput(u5.kindT_97, rt.get(o_554, "i"), (double) (98)));
				}
			}
		}
		Rt.drop(rt.m_fill(u5.cutT_92, Rt.box(0)));
		Rt.drop(rt.m_fill(u5.dugT_93, Rt.box(0)));
		return Rt.GO;
	}
	static Object sync507516_164(S509 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1506 = Rt.U;
		if ((Rt.truthy(e.K_515) && Rt.truthy(rt.get(e.K_515, "mark")))) {
			{
				int i_556 = 0;
				for (; ((double) (i_556) < u5.N_26); Rt.drop((i_556++))) {
					{
						double m_558 = rt.nput(u5.markT_98, i_556, (double) ((Rt.i32(Rt.n(rt.callM(e.K_515, "mark", Rt.box(i_556)))) | 0)));
						if (Rt.truthy(m_558)) {
							{
								Rt.drop(rt.nput(u5.cutT_92, i_556, Math.min(4.0, Math.ceil(((Rt.n(rt.callM(e.K_515, "cut", Rt.box(i_556))) * 4.0) - 0.02)))));
								Rt.drop(rt.nput(u5.dugT_93, i_556, Math.ceil((Rt.n(rt.callM(e.K_515, "dug", Rt.box(i_556))) * 10.0))));
							}
						}
					}
				}
			}
		}
		e.ends_518 = Rt.ob();
		{
			int i_590 = 0;
			for (; ((double) (i_590) < u5.N_26); Rt.drop((i_590++))) {
				if (Rt.truthy(rt.at(u5.roadT_95, i_590))) {
					{
						double x_592 = ((double) (i_590) % (double) (u5.W_25));
						int z_593 = (Rt.i32(((double) (i_590) / (double) (u5.W_25))) | 0);
						Object c_594 = cls575_169(e, i_590);
						int n_595 = 0;
						Rt.drop(rt.put(u5.decks_101, i_590, Rt.add(Rt.box(1), rt.at(c_594, 1))));
						{
							int r_597 = 0;
							for (; ((double) (r_597) < 4.0); Rt.drop((r_597++))) {
								if (Rt.truthy(isR570_168(e, Rt.add(Rt.box(x_592), rt.at(u5.DX_29, r_597)), Rt.add(Rt.box(z_593), rt.at(u5.DZ_30, r_597))))) {
									{
										Rt.drop((n_595++));
										if ((((double) (r_597) % 2.0) == 0)) {
											{
												double X_600 = (((r_597) != 0) ? (x_592 - 1.0) : x_592);
												if ((Rt.truthy(isR570_168(e, Rt.box(X_600), Rt.box(((double) (z_593) - 1.0)))) && Rt.truthy(isR570_168(e, Rt.box((X_600 + (double) (1))), Rt.box(((double) (z_593) - 1.0)))))) {
													continue;
												}
											}
										}
										Rt.drop(link560_165(e, i_590, r_597, rt.at(c_594, 0), 1.35));
									}
								}
							}
						}
						if (((double) (n_595) < 2.0)) {
							{
								int b_602 = (-1);
								double bd_603 = 1000000000.0;
								{
									int r_605 = 0;
									for (; ((double) (r_605) < 4.0); Rt.drop((r_605++))) {
										{
											Object j_607 = near41120_68(u5, Rt.box(i_590), Rt.box(r_605));
											if (((((Rt.n(j_607) >= 0.0) && Rt.truthy(rt.at(u5.plotM_94, j_607))) && !Rt.same(rt.at(u5.plotM_94, j_607), 4)) && Rt.truthy(rt.at(rt.get(e.S_510, "bl"), j_607)))) {
												{
													Object o_609 = rt.at(rt.get(e.S_510, "towns"), rt.get(rt.at(rt.get(e.S_510, "bl"), j_607), "t"));
													double e_610 = (Math.abs((Rt.n(rt.get(o_609, "x")) - (Rt.n(j_607) % (double) (u5.W_25)))) + Math.abs((Rt.n(rt.get(o_609, "y")) - (double) ((Rt.i32((Rt.n(j_607) / (double) (u5.W_25))) | 0)))));
													if ((e_610 < bd_603)) {
														{
															bd_603 = e_610;
															b_602 = r_605;
														}
													}
												}
											}
										}
									}
								}
								if (((double) (b_602) >= 0.0)) {
									{
										Rt.drop(link560_165(e, i_590, b_602, rt.at(c_594, 0), 1.35));
										Object o_613 = rt.get(rt.at(rt.get(e.S_510, "bl"), near41120_68(u5, Rt.box(i_590), Rt.box(b_602))), "t");
										Rt.drop(rt.m_push(rt.put(e.ends_518, o_613, (Rt.truthy((t1506 = rt.at(e.ends_518, o_613))) ? t1506 : Rt.arr())), Rt.box(mids1188_132(u5, Rt.box(i_590), b_602))));
									}
								}
							}
						}
					}
				}
			}
		}
		e.keep_521 = Rt.ob();
		return Rt.GO;
	}
	static Object sync507522_177(S509 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1507 = Rt.U; Object t1509 = Rt.U; Object t1510 = Rt.U; Object t1511 = Rt.U; Object t1512 = Rt.U;
		for (It i614 = rt.iter(rt.get(e.S_510, "tl")); i614.next(); ) {
			Object t_615 = i614.v;
			{
				Object L_617 = rt.at(e.homes_513, rt.get(t_615, "id"));
				if (!(Rt.truthy(L_617))) {
					continue;
				}
				Object h_618 = Rt.add(Rt.box((Rt.n(rt.get(t_615, "x")) * 131.0)), rt.get(t_615, "y"));
				for (It i620 = rt.iter(L_617); i620.next(); ) {
					Object i_621 = i620.v;
					h_618 = Rt.box(((double) (((Rt.i32(Rt.n(h_618)) ^ Rt.i32(Rt.n(i_621))) * 16777619)) + (double) ((Rt.i32(rt.nat(u5.plotM_94, i_621)) | (Rt.is(rt.get(rt.at(rt.get(e.S_510, "bl"), i_621), "k"), "house") ? 8 : 0)))));
				}
				for (It i622 = rt.iter((Rt.truthy((t1507 = rt.at(e.ends_518, rt.get(t_615, "id")))) ? t1507 : Rt.arr())); i622.next(); ) {
					Object n_623 = i622.v;
					h_618 = Rt.box(((Rt.i32(Rt.n(h_618)) ^ Rt.i32(Rt.n(n_623))) * 16777619));
				}
				{
					int b_625 = (-16);
					for (; ((double) (b_625) <= 16.0); Rt.drop((b_625++))) {
						{
							int a_627 = (-16);
							for (; ((double) (a_627) <= 16.0); Rt.drop((a_627++))) {
								{
									Object x_629 = Rt.add(rt.get(t_615, "x"), Rt.box(a_627));
									Object z_630 = Rt.add(rt.get(t_615, "y"), Rt.box(b_625));
									if (((((Rt.n(x_629) >= 0.0) && (Rt.n(z_630) >= 0.0)) && (Rt.n(x_629) < (double) (u5.W_25))) && (Rt.n(z_630) < (double) (u5.W_25)))) {
										{
											Object j_632 = Rt.add(x_629, Rt.box((Rt.n(z_630) * (double) (u5.W_25))));
											h_618 = Rt.box(((Rt.i32(Rt.n(h_618)) ^ Rt.i32(Rt.n(Rt.add(Rt.add(rt.at(u5.roadT_95, j_632), Rt.box((rt.nat(u5.plotM_94, j_632) * 2.0))), Rt.box((rt.nat(u5.wallM_96, j_632) * 16.0)))))) * 16777619));
										}
									}
								}
							}
						}
					}
				}
				Object e_619 = ((Rt.truthy(rt.at(u5.nets_106, rt.get(t_615, "id"))) && Rt.same(rt.get(rt.at(u5.nets_106, rt.get(t_615, "id")), "h"), h_618)) ? rt.at(u5.nets_106, rt.get(t_615, "id")) : Rt.ob(H1508, h_618, net406_134(u5, t_615, L_617, (Rt.truthy((t1509 = rt.at(e.ends_518, rt.get(t_615, "id")))) ? t1509 : Rt.arr()), e.S_510)));
				Rt.drop(rt.put(e.keep_521, rt.get(t_615, "id"), e_619));
				for (It i633 = rt.iter(rt.get(e_619, "l")); i633.next(); ) {
					Object n_634 = Rt.U;
					Object p_635 = Rt.U;
					Object u_636 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t1510 = rt.row(i633.v)), (n_634 = rt.at(t1510, 0))), (p_635 = rt.at(t1510, 1))), (u_636 = rt.at(t1510, 2))), t1510));
					{
						Object c_638 = paving1170_120(u5, t_615, u_636);
						double w_639 = Math.min(1.95, (1.05 + (Rt.n(u_636) * 0.05)));
						int k_640 = (Rt.i32(Rt.n(n_634)) & 3);
						int m_641 = (Rt.i32(Rt.n(p_635)) & 3);
						Object C_642 = ((k_640 == 3) ? n_634 : ((m_641 == 3) ? p_635 : Rt.box((-1))));
						if ((Rt.n(C_642) >= 0.0)) {
							{
								int i_644 = (Rt.i32(Rt.n(C_642)) >> 2);
								Object o_645 = (Rt.same(C_642, n_634) ? p_635 : n_634);
								{
									int r_647 = 0;
									for (; ((double) (r_647) < 4.0); Rt.drop((r_647++))) {
										if (Rt.same(mids1188_132(u5, Rt.box(i_644), r_647), o_645)) {
											Rt.drop(link560_165(e, i_644, r_647, c_638, w_639));
										}
									}
								}
							}
						} else {
							{
								Object M_649 = (((k_640) != 0) ? n_634 : p_635);
								double q_650 = ((2.0 * Rt.n(M_649)) + (double) ((Rt.gt((((k_640) != 0) ? p_635 : n_634), M_649) ? 1 : 0)));
								if (!(Rt.truthy(rt.at(u5.haC_89, q_650)))) {
									{
										Rt.drop(rt.put(u5.haC_89, q_650, c_638));
										Rt.drop(rt.nput(u5.haW_90, q_650, w_639));
									}
								} else {
									{
										if (Rt.gt(c_638, rt.at(u5.haC_89, q_650))) {
											Rt.drop(rt.put(u5.haC_89, q_650, c_638));
										}
										if ((w_639 > rt.nat(u5.haW_90, q_650))) {
											Rt.drop(rt.nput(u5.haW_90, q_650, w_639));
										}
									}
								}
							}
						}
					}
				}
				for (It i653 = rt.iter(L_617); i653.next(); ) {
					Object i_654 = i653.v;
					if ((!Rt.same(rt.at(u5.plotM_94, i_654), 4) && !Rt.same(rt.at(u5.plotM_94, i_654), 3))) {
						{
							int r_656 = faceOf1177_128(u5, i_654, rt.at(rt.get(e.S_510, "bl"), i_654), t_615);
							Object m_657 = nodeAt495_151(u5, Rt.box(mids1188_132(u5, i_654, r_656)));
							double x_658 = (((Rt.n(i_654) % (double) (u5.W_25)) * 16.0) + (double) (8));
							double z_659 = (((double) ((Rt.i32((Rt.n(i_654) / (double) (u5.W_25))) | 0)) * 16.0) + (double) (8));
							Object l_660 = nodeH1193_156(u5, Rt.box(mids1188_132(u5, i_654, r_656)));
							Rt.drop(rt.m_push(rt.put(u5.segR_100, i_654, (Rt.truthy((t1512 = rt.at(u5.segR_100, i_654))) ? t1512 : Rt.arr())), Rt.arr(rt.at(m_657, 0), rt.at(m_657, 1), Rt.box(((x_658 + (rt.nat(u5.DX_29, r_656) * 6.0)) + (0.5 * ((double) (r_656) % 2.0)))), Rt.box(((z_659 + (rt.nat(u5.DZ_30, r_656) * 6.0)) + (0.5 * (1.0 - ((double) (r_656) % 2.0))))), Rt.box(1.1), Rt.box(1), l_660, l_660, Rt.box(Math.min(3.0, Rt.n(paving1170_120(u5, t_615, Rt.box(2))))), Rt.box(1))));
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object sync507523_182(S509 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1513 = Rt.U; Object t1514 = Rt.U;
		u5.nets_106 = e.keep_521;
		{
			int q_662 = 0;
			for (; ((double) (q_662) < (8.0 * u5.N_26)); Rt.drop((q_662++))) {
				if (Rt.truthy(rt.at(u5.haC_89, q_662))) {
					{
						int M_664 = (q_662 >> 1);
						int i_665 = (M_664 >> 2);
						double V_666 = ((((q_662 & 1)) != 0) ? (((M_664 & 3) == 1) ? ((4.0 * (double) (i_665)) + (double) (4)) : (4.0 * ((double) (i_665) + (double) (u5.W_25)))) : (4.0 * (double) (i_665)));
						Object a_667 = nodeAt495_151(u5, Rt.box(V_666));
						Object b_668 = nodeAt495_151(u5, Rt.box(M_664));
						Rt.drop(rt.m_push(rt.put(u5.segR_100, i_665, (Rt.truthy((t1513 = rt.at(u5.segR_100, i_665))) ? t1513 : Rt.arr())), Rt.arr(rt.at(a_667, 0), rt.at(a_667, 1), rt.at(b_668, 0), rt.at(b_668, 1), rt.at(u5.haW_90, q_662), rt.at(u5.haW_90, q_662), nodeH1193_156(u5, Rt.box(V_666)), nodeH1193_156(u5, Rt.box(M_664)), rt.at(u5.haC_89, q_662), Rt.box(1))));
					}
				}
			}
		}
		{
			int i_670 = 0;
			for (; ((double) (i_670) < u5.N_26); Rt.drop((i_670++))) {
				{
					if ((((!(Rt.truthy(rt.at(u5.spC_87, (4.0 * (double) (i_670))))) && !(Rt.truthy(rt.at(u5.spC_87, ((4.0 * (double) (i_670)) + (double) (1)))))) && !(Rt.truthy(rt.at(u5.spC_87, ((4.0 * (double) (i_670)) + (double) (2)))))) && !(Rt.truthy(rt.at(u5.spC_87, ((4.0 * (double) (i_670)) + (double) (3))))))) {
						continue;
					}
					Object L_672 = Rt.arr();
					{
						int r_678 = 0;
						for (; ((double) (r_678) < 4.0); Rt.drop((r_678++))) {
							if (Rt.truthy(rt.at(u5.spC_87, ((4.0 * (double) (i_670)) + (double) (r_678))))) {
								Rt.drop(rt.m_push(L_672, Rt.arr(Rt.box(mids1188_132(u5, Rt.box(i_670), r_678)), rt.at(u5.spC_87, ((4.0 * (double) (i_670)) + (double) (r_678))), rt.at(u5.spW_88, ((4.0 * (double) (i_670)) + (double) (r_678))))));
							}
						}
					}
					Object C_673 = nodeAt495_151(u5, Rt.box(((4.0 * (double) (i_670)) + (double) (3))));
					Object hc_674 = nodeH1193_156(u5, Rt.box(((4.0 * (double) (i_670)) + (double) (3))));
					Object out_675 = rt.put(u5.segR_100, i_670, (Rt.truthy((t1514 = rt.at(u5.segR_100, i_670))) ? t1514 : Rt.arr()));
					Object tmp_676 = Rt.arr();
					if (Rt.same(rt.len(L_672), 2)) {
						{
							Object a_680 = rt.at(L_672, 0);
							Object b_681 = rt.at(L_672, 1);
							double c_682 = Math.max(rt.nat(a_680, 1), rt.nat(b_681, 1));
							double w_683 = Math.max(rt.nat(a_680, 2), rt.nat(b_681, 2));
							Rt.drop(curve236_73(u5, tmp_676, nodeAt495_151(u5, rt.at(a_680, 0)), C_673, nodeAt495_151(u5, rt.at(b_681, 0)), w_683, w_683, w_683, nodeH1193_156(u5, rt.at(a_680, 0)), hc_674, nodeH1193_156(u5, rt.at(b_681, 0))));
							for (It i684 = rt.iter(tmp_676); i684.next(); ) {
								Object g_685 = i684.v;
								{
									Rt.drop(rt.m_push(g_685, Rt.box(c_682), Rt.box(0)));
									Rt.drop(rt.m_push(out_675, g_685));
								}
							}
						}
					} else {
						for (It i687 = rt.iter(L_672); i687.next(); ) {
							Object a_688 = i687.v;
							{
								Object p_690 = nodeAt495_151(u5, rt.at(a_688, 0));
								Rt.drop(rt.m_push(out_675, Rt.arr(rt.at(C_673, 0), rt.at(C_673, 1), rt.at(p_690, 0), rt.at(p_690, 1), rt.at(a_688, 2), rt.at(a_688, 2), hc_674, nodeH1193_156(u5, rt.at(a_688, 0)), rt.at(a_688, 1), Rt.box(0))));
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object sync507524_190(S509 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1515 = Rt.U;
		{
			int i_692 = 0;
			for (; ((double) (i_692) < u5.N_26); Rt.drop((i_692++))) {
				{
					Object h_694 = Rt.add(Rt.add(Rt.add(Rt.add(rt.at(u5.plotM_94, i_692), Rt.box((rt.nat(u5.wallM_96, i_692) * 8.0))), Rt.box((rt.nat(u5.kindT_97, i_692) * 64.0))), Rt.box((rt.nat(u5.cutT_92, i_692) * 8192.0))), Rt.box((rt.nat(u5.dugT_93, i_692) * 65536.0)));
					if (Rt.truthy(rt.at(rt.get(u5.T_51, "ore"), i_692))) {
						Rt.drop((h_694 = Rt.add(h_694, Rt.box((77777.0 * rt.nat(rt.get(u5.T_51, "ore"), i_692))))));
					}
					Object b_695 = (Rt.same(rt.at(u5.plotM_94, i_692), 3) ? rt.at(rt.get(e.S_510, "bl"), i_692) : Rt.box(0));
					if (Rt.truthy(b_695)) {
						Rt.drop((h_694 = Rt.add(h_694, Rt.box((131.0 * Rt.n(paving1170_120(u5, (Rt.truthy((t1515 = rt.at(rt.get(e.S_510, "towns"), rt.get(b_695, "t")))) ? t1515 : Rt.ob(H1516, Rt.box(0))), Rt.box(14))))))));
					}
					if (Rt.truthy(rt.at(u5.roadT_95, i_692))) {
						h_694 = Rt.add(Rt.box((Rt.n(h_694) * 31.0)), rt.at(u5.decks_101, i_692));
					}
					Object L_696 = rt.at(u5.segR_100, i_692);
					if (Rt.truthy(L_696)) {
						for (It i697 = rt.iter(L_696); i697.next(); ) {
							Object g_698 = i697.v;
							{
								int k_700 = 0;
								for (; ((double) (k_700) < 10.0); Rt.drop((k_700++))) {
									h_694 = Rt.box(((double) (((Rt.i32(Rt.n(h_694)) ^ (Rt.i32((rt.nat(g_698, k_700) * 256.0)) | 0)) * 16777619)) + (double) (k_700)));
								}
							}
						}
					}
					Rt.drop(rt.nput(e.code_512, i_692, (double) ((Rt.i32(Rt.n(h_694)) | 0))));
				}
			}
		}
		Object ns_525 = rt.make("Int32Array", u5.sigs_99);
		Object dirty_526 = (Object) null;
		if (Rt.truthy(u5.codes_91)) {
			{
				dirty_526 = rt.make("Uint8Array", Rt.box(u5.N_26));
				{
					int i_703 = 0;
					for (; ((double) (i_703) < u5.N_26); Rt.drop((i_703++))) {
						if (!Rt.same(rt.at(e.code_512, i_703), rt.at(u5.codes_91, i_703))) {
							{
								int b_705 = (-1);
								for (; ((double) (b_705) <= 1.0); Rt.drop((b_705++))) {
									{
										int a_707 = (-1);
										for (; ((double) (a_707) <= 1.0); Rt.drop((a_707++))) {
											{
												double j_709 = (((double) (i_703) + (double) (a_707)) + ((double) (b_705) * (double) (u5.W_25)));
												if (((j_709 >= 0.0) && (j_709 < u5.N_26))) {
													Rt.drop(rt.nput(dirty_526, j_709, (double) (1)));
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
		u5.codes_91 = e.code_512;
		{
			int z_711 = 0;
			for (; ((double) (z_711) < (double) (u5.W_25)); Rt.drop((z_711++))) {
				{
					int x_713 = 0;
					for (; ((double) (x_713) < (double) (u5.W_25)); Rt.drop((x_713++))) {
						{
							if ((Rt.truthy(dirty_526) && !(Rt.truthy(rt.at(dirty_526, ((double) (x_713) + ((double) (z_711) * (double) (u5.W_25)))))))) {
								continue;
							}
							int h_715 = 7;
							{
								int b_717 = (-1);
								for (; ((double) (b_717) <= 1.0); Rt.drop((b_717++))) {
									{
										int a_719 = (-1);
										for (; ((double) (a_719) <= 1.0); Rt.drop((a_719++))) {
											{
												double X_721 = ((double) (x_713) + (double) (a_719));
												double Z_722 = ((double) (z_711) + (double) (b_717));
												h_715 = ((h_715 ^ Rt.i32((((((X_721 < 0.0) || (Z_722 < 0.0)) || (X_721 >= (double) (u5.W_25))) || (Z_722 >= (double) (u5.W_25))) ? 0.0 : rt.nat(e.code_512, (X_721 + (Z_722 * (double) (u5.W_25))))))) * 16777619);
												Rt.drop((h_715 = (h_715 ^ (h_715 >>> 13))));
											}
										}
									}
								}
							}
							Rt.drop(rt.nput(ns_525, ((double) (x_713) + ((double) (z_711) * (double) (u5.W_25))), (double) ((h_715 | 0))));
						}
					}
				}
			}
		}
		u5.sigs_99 = ns_525;
		return Rt.GO;
	}
	static Object sync507_157(S5 e, Object p0) {
		final Rt rt = e.rt;
		S509 s509 = new S509(e);
		s509.S_510 = p0;
		sync507511_158(s509);
		sync507516_164(s509);
		sync507522_177(s509);
		sync507523_182(s509);
		sync507524_190(s509);
		return Rt.U;
	}
	static Object link560_165(S509 e, int p0, int p1, Object p2, double p3) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		int i_563 = p0;
		int r_564 = p1;
		Object c_565 = p2;
		double w_566 = p3;
		double q_567 = ((4.0 * (double) (i_563)) + (double) (r_564));
		if (!(Rt.truthy(rt.at(u5.spC_87, q_567)))) {
			{
				Rt.drop(rt.put(u5.spC_87, q_567, c_565));
				Rt.drop(rt.nput(u5.spW_88, q_567, w_566));
			}
		} else {
			{
				if (Rt.gt(c_565, rt.at(u5.spC_87, q_567))) {
					Rt.drop(rt.put(u5.spC_87, q_567, c_565));
				}
				if ((w_566 > rt.nat(u5.spW_88, q_567))) {
					Rt.drop(rt.nput(u5.spW_88, q_567, w_566));
				}
			}
		}
		return Rt.U;
	}
	static Object isR570_168(S509 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		boolean t1517 = false;
		Object x_573 = p0;
		Object z_574 = p1;
		return ((t1517 = ((((Rt.n(x_573) >= 0.0) && (Rt.n(z_574) >= 0.0)) && (Rt.n(x_573) < (double) (u5.W_25))) && (Rt.n(z_574) < (double) (u5.W_25)))) ? rt.at(u5.roadT_95, Rt.add(x_573, Rt.box((Rt.n(z_574) * (double) (u5.W_25))))) : Rt.box(t1517));
	}
	static Object cls575_169(S509 e, int p0) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		int i_578 = p0;
		Object t_579 = rt.at(rt.get(e.S_510, "towns"), rt.at(rt.callM(u5.Sim_50, "own"), i_578));
		int d_580 = 0;
		if ((!(Rt.truthy(t_579)) || Rt.truthy(rt.get(t_579, "end")))) {
			{
				double b_583 = 1000000000.0;
				t_579 = (Object) null;
				for (It i584 = rt.iter(rt.get(e.S_510, "tl")); i584.next(); ) {
					Object o_585 = i584.v;
					{
						double e_587 = (Math.abs((Rt.n(rt.get(o_585, "x")) - ((double) (i_578) % (double) (u5.W_25)))) + Math.abs((Rt.n(rt.get(o_585, "y")) - (double) ((Rt.i32(((double) (i_578) / (double) (u5.W_25))) | 0)))));
						if ((e_587 < b_583)) {
							{
								b_583 = e_587;
								t_579 = o_585;
							}
						}
					}
				}
				d_580 = ((b_583 > 14.0) ? 2 : 1);
			}
		}
		if (!(Rt.truthy(t_579))) {
			return Rt.arr(Rt.box(1), Rt.box(0));
		}
		int w_581 = townWear1166_119(u5, t_579);
		return Rt.arr(clamp1089_26(u5, Rt.box((((double) (1) + (double) (w_581)) - (double) (d_580))), 1, Math.min((double) (((Rt.n(rt.get(t_579, "tool")) >= 3.0) ? 4 : ((Rt.n(rt.get(t_579, "tool")) >= 2.0) ? 3 : 2))), 4.0)), Rt.box(Math.min(4.0, (((double) (step1160_118(u5, Rt.box(((double) (year1203_194(u5, e.S_510)) - Rt.n(rt.get(t_579, "y0")))), Rt.arr(Rt.box(40), Rt.box(120)))) + (double) (((Rt.n(rt.get(t_579, "tool")) >= 2.0) ? 1 : 0))) + (double) (((Rt.n(rt.get(t_579, "tool")) >= 3.0) ? 1 : 0))))));
	}
	static double nearSeg723_198(S5 e, Object p0, double p1, double p2) {
		final Rt rt = e.rt;
		Object t1518 = Rt.U;
		Object L_726 = p0;
		double x_727 = p1;
		double z_728 = p2;
		e.RQ_120 = 1000000000.0;
		e.RM_126 = Rt.box(0);
		{
			int k_730 = 0;
			for (; ((double) (k_730) < rt.nlen(L_726)); Rt.drop((k_730++))) {
				{
					Object g_732 = rt.at(L_726, k_730);
					double dx_733 = (rt.nat(g_732, 2) - rt.nat(g_732, 0));
					double dz_734 = (rt.nat(g_732, 3) - rt.nat(g_732, 1));
					double l2_735 = ((dx_733 * dx_733) + (dz_734 * dz_734));
					double t_736 = (Rt.truthy(l2_735) ? ((((x_727 - rt.nat(g_732, 0)) * dx_733) + ((z_728 - rt.nat(g_732, 1)) * dz_734)) / l2_735) : 0.0);
					t_736 = ((t_736 < 0.0) ? 0.0 : ((t_736 > 1.0) ? 1.0 : t_736));
					double ex_737 = ((x_727 - rt.nat(g_732, 0)) - (dx_733 * t_736));
					double ez_738 = ((z_728 - rt.nat(g_732, 1)) - (dz_734 * t_736));
					Object w_739 = Rt.add(rt.at(g_732, 4), Rt.box(((rt.nat(g_732, 5) - rt.nat(g_732, 4)) * t_736)));
					double d_740 = (Math.sqrt(((ex_737 * ex_737) + (ez_738 * ez_738))) - Rt.n(w_739));
					if ((d_740 < 1.75)) {
						{
							Object l_742 = Rt.add(rt.at(g_732, 6), Rt.box(((rt.nat(g_732, 7) - rt.nat(g_732, 6)) * t_736)));
							if (Rt.gt(l_742, e.RM_126)) {
								e.RM_126 = l_742;
							}
						}
					}
					if ((d_740 < e.RQ_120)) {
						{
							e.RQ_120 = d_740;
							e.RLv_122 = Rt.add(rt.at(g_732, 6), Rt.box(((rt.nat(g_732, 7) - rt.nat(g_732, 6)) * t_736)));
							e.RW_123 = w_739;
							e.RC_124 = (Rt.truthy((t1518 = rt.at(g_732, 8))) ? t1518 : Rt.box(0));
							e.RA_125 = ((Math.abs(dx_733) > Math.abs(dz_734)) ? 0 : 1);
						}
					}
				}
			}
		}
		return e.RQ_120;
	}
	static Object gather744_202(S5 e, Object p0, Object p1, int p2) {
		final Rt rt = e.rt;
		Object A_747 = p0;
		Object i_748 = p1;
		int reach_749 = p2;
		Object out_750 = Rt.arr();
		double x0_751 = (Rt.n(i_748) % (double) (e.W_25));
		int z0_752 = (Rt.i32((Rt.n(i_748) / (double) (e.W_25))) | 0);
		double bx_753 = (x0_751 * 16.0);
		double bz_754 = ((double) (z0_752) * 16.0);
		{
			int b_756 = (-1);
			for (; ((double) (b_756) <= 1.0); Rt.drop((b_756++))) {
				{
					int a_758 = (-1);
					for (; ((double) (a_758) <= 1.0); Rt.drop((a_758++))) {
						{
							double x_760 = (x0_751 + (double) (a_758));
							double z_761 = ((double) (z0_752) + (double) (b_756));
							if (((((x_760 < 0.0) || (z_761 < 0.0)) || (x_760 >= (double) (e.W_25))) || (z_761 >= (double) (e.W_25)))) {
								continue;
							}
							Object L_762 = rt.at(A_747, (x_760 + (z_761 * (double) (e.W_25))));
							if (Rt.truthy(L_762)) {
								for (It i763 = rt.iter(L_762); i763.next(); ) {
									Object g_764 = i763.v;
									{
										double r_766 = ((double) (reach_749) + Math.max(rt.nat(g_764, 4), rt.nat(g_764, 5)));
										if ((((((Math.max(rt.nat(g_764, 0), rt.nat(g_764, 2)) + r_766) >= bx_753) && ((Math.min(rt.nat(g_764, 0), rt.nat(g_764, 2)) - r_766) <= (bx_753 + (double) (16)))) && ((Math.max(rt.nat(g_764, 1), rt.nat(g_764, 3)) + r_766) >= bz_754)) && ((Math.min(rt.nat(g_764, 1), rt.nat(g_764, 3)) - r_766) <= (bz_754 + (double) (16))))) {
											Rt.drop(rt.m_push(out_750, g_764));
										}
									}
								}
							}
						}
					}
				}
			}
		}
		return out_750;
	}
	static Object geo767808_214(S807 e) {
		final Rt rt = e.rt;
		final S805 u805 = e.up;
		final S803 u803 = e.up.up;
		final S769 u769 = e.up.up.up;
		final S5 u5 = e.up.up.up.up;
		Object t1522 = Rt.U; Object t1523 = Rt.U; Object t1524 = Rt.U; Object t1525 = Rt.U;
		e.k_809 = ((double) (u805.lx_806) + ((double) (u803.lz_804) * 16.0));
		e.x_810 = ((u769.x0_774 + (double) (u805.lx_806)) + 0.5);
		e.z_811 = ((u769.z0_775 + (double) (u803.lz_804)) + 0.5);
		e.bx_812 = (u769.x0_774 + (double) (u805.lx_806));
		e.bz_813 = (u769.z0_775 + (double) (u803.lz_804));
		e.h_814 = nat196_47(u5, Rt.box(e.x_810), Rt.box(e.z_811));
		e.kk_815 = u5.nK_78;
		e.sn_816 = u5.nS_79;
		e.dr_817 = u5.nY_80;
		e.m_818 = u5.nM_81;
		double land_819 = e.h_814;
		e.pit_820 = Rt.box(0);
		e.inner_821 = (Rt.truthy((t1525 = (Rt.truthy((t1524 = (Rt.truthy((t1523 = (Rt.truthy((t1522 = u769.flat_786)) ? Rt.box(((double) (u805.lx_806) > 1.0)) : t1522))) ? Rt.box(((double) (u805.lx_806) < 14.0)) : t1523))) ? Rt.box(((double) (u803.lz_804) > 1.0)) : t1524))) ? Rt.box(((double) (u803.lz_804) < 14.0)) : t1525);
		if ((u769.dug_788 > 0.0)) {
			{
				double d_836 = (Math.max(Math.abs(((double) (u805.lx_806) - 7.5)), Math.abs(((double) (u803.lz_804) - 7.5))) + (Rt.n(noise156_30(u5, (e.x_810 / 4.0), (e.z_811 / 4.0))) * 1.1));
				Object s_837 = clamp1089_26(u5, Rt.box(Math.floor(((8.4 - d_836) / 1.5))), 0, Math.ceil((u769.dug_788 * 5.0)));
				if (((Rt.n(s_837) > 0.0) && (d_836 < 7.6))) {
					{
						double f_839 = Math.max(((double) (u5.SEA_27) + 1.4), (e.h_814 - (Rt.n(s_837) * 2.2)));
						if ((f_839 < e.h_814)) {
							{
								e.h_814 = f_839;
								e.pit_820 = s_837;
							}
						}
					}
				}
			}
		}
		e.hold_822 = 0.0;
		e.Tm_823 = 0.0;
		if (Rt.truthy(e.inner_821)) {
			{
				e.h_814 = u769.py_787;
				e.hold_822 = 1.0;
			}
		} else {
			if (Rt.truthy(rt.len(u769.P_784))) {
				{
					double s_843 = 0.0;
					double w_844 = 0.0;
					double dm_845 = 99.0;
					{
						int q_847 = 0;
						for (; ((double) (q_847) < rt.nlen(u769.P_784)); Rt.drop((q_847++))) {
							{
								Object p_849 = rt.at(u769.P_784, q_847);
								double ax_850 = (((rt.nat(p_849, 0) - e.bx_812) > 0.0) ? (rt.nat(p_849, 0) - e.bx_812) : ((((e.bx_812 - rt.nat(p_849, 0)) - 11.0) > 0.0) ? ((e.bx_812 - rt.nat(p_849, 0)) - 11.0) : 0.0));
								double az_851 = (((rt.nat(p_849, 1) - e.bz_813) > 0.0) ? (rt.nat(p_849, 1) - e.bz_813) : ((((e.bz_813 - rt.nat(p_849, 1)) - 11.0) > 0.0) ? ((e.bz_813 - rt.nat(p_849, 1)) - 11.0) : 0.0));
								double d2_852 = ((ax_850 * ax_850) + (az_851 * az_851));
								if ((d2_852 >= 256.0)) {
									continue;
								}
								double u_853 = ((1.0 / Math.sqrt(d2_852)) - (1.0 / 16.0));
								Rt.drop((s_843 = (s_843 + (rt.nat(p_849, 2) * u_853))));
								Rt.drop((w_844 = (w_844 + u_853)));
								if ((d2_852 < (dm_845 * dm_845))) {
									dm_845 = Math.sqrt(d2_852);
								}
							}
						}
					}
					if ((w_844 > 0.0)) {
						{
							e.hold_822 = (1.0 - smooth1095_27(u5, ((dm_845 - 1.5) / 10.0)));
							if ((e.hold_822 > 0.0)) {
								e.Tm_823 = (s_843 / w_844);
							}
							Rt.drop((e.h_814 = (e.h_814 + ((e.Tm_823 - e.h_814) * e.hold_822))));
						}
					}
				}
			}
		}
		e.wet_824 = 0.0;
		e.bank_825 = 9.0;
		e.rMax_826 = Rt.box(0);
		return Rt.GO;
	}
	static Object geo767827_219(S807 e) {
		final Rt rt = e.rt;
		final S769 u769 = e.up.up.up;
		final S5 u5 = e.up.up.up.up;
		final S805 u805 = e.up;
		final S803 u803 = e.up.up;
		double t1526 = 0;
		if (((Rt.truthy(rt.len(u769.rv_782)) && !(Rt.truthy(e.inner_821))) && !(((e.m_818 <= 0.0) && (e.h_814 < ((double) (u5.SEA_27) - 2.0)))))) {
			{
				double wob_856 = (Rt.n(noise156_30(u5, ((e.x_810 / 6.0) + (double) (2)), ((e.z_811 / 6.0) + (double) (9)))) * 0.5);
				Rt.drop(nearSeg723_198(u5, u769.rv_782, e.x_810, e.z_811));
				e.rMax_826 = u5.RM_126;
				double q_857 = (u5.RQ_120 + wob_856);
				double L_858 = Math.floor(Rt.n(Rt.add(u5.RLv_122, Rt.box(0.02))));
				if (((q_857 < 11.0) && !((((((e.m_818 <= 0.0) && (q_857 > 0.0)) && (L_858 <= (double) (u5.SEA_27))) && (Rt.n(e.rMax_826) < ((double) (u5.SEA_27) + 0.9))) && (e.h_814 < (double) (u5.SEA_27)))))) {
					{
						e.bank_825 = q_857;
						if ((q_857 <= 0.0)) {
							{
								double bed_861 = ((L_858 - 0.7) - Math.min(2.4, ((-q_857) * 0.85)));
								e.h_814 = ((L_858 > (double) (u5.SEA_27)) ? bed_861 : Math.min(e.h_814, bed_861));
								e.wet_824 = L_858;
							}
						} else {
							{
								double t_863 = smooth1095_27(u5, (q_857 / 10.5));
								double b_864 = Math.max(((L_858 + 0.2) + (q_857 * 0.26)), ((double) (u5.SEA_27) + 0.2));
								e.h_814 = (b_864 + ((Math.max(e.h_814, ((q_857 < 2.0) ? (L_858 + 0.2) : e.h_814)) - b_864) * t_863));
								if (((q_857 < 1.65) && (Rt.n(e.rMax_826) > 0.0))) {
									e.h_814 = Math.max(e.h_814, (Math.floor(Rt.n(Rt.add(e.rMax_826, Rt.box(0.02)))) + 0.1));
								}
							}
						}
					}
				}
			}
		}
		e.rc_828 = Rt.box(0);
		if ((Rt.truthy(rt.len(u769.rd_783)) && !((Rt.truthy(e.inner_821) && !(Rt.truthy(rt.len(u769.rd_783))))))) {
			{
				double wx_866 = (Rt.n(noise156_30(u5, ((e.x_810 / 9.0) + (double) (40)), ((e.z_811 / 9.0) + (double) (4)))) * 0.9);
				double wz_867 = (Rt.n(noise156_30(u5, ((e.x_810 / 9.0) + (double) (7)), ((e.z_811 / 9.0) + (double) (90)))) * 0.9);
				double tight_868 = (Rt.truthy(rt.len(u769.P_784)) ? 0.5 : 1.3);
				Rt.drop(nearSeg723_198(u5, u769.rd_783, (e.x_810 + (wx_866 * tight_868)), (e.z_811 + (wz_867 * tight_868))));
				double q_869 = u5.RQ_120;
				if ((q_869 <= 0.0)) {
					{
						e.rc_828 = u5.RC_124;
						if ((Rt.same(e.rc_828, 1) && (h11099_29(u5, e.bx_812, e.bz_813, 61.0) < (0.3 + ((q_869 + (double) (1)) * 0.3))))) {
							e.rc_828 = Rt.box(0);
						}
						if ((Rt.truthy(e.wet_824) || (e.h_814 < ((double) (u5.SEA_27) - 0.4)))) {
							{
								if ((Rt.truthy(rt.at(u5.roadT_95, u769.i_770)) || Rt.same(rt.len(u769.P_784), 0))) {
									{
										double y_873 = Math.max(Num.round(Rt.n(nodeH1193_156(u5, Rt.box(((4.0 * Rt.n(u769.i_770)) + (double) (3)))))), ((Rt.truthy((t1526 = e.wet_824)) ? t1526 : (double) (u5.SEA_27)) + (double) (1)));
										if (!(Rt.truthy(u769.deck_781))) {
											u769.deck_781 = Rt.arr();
										}
										Rt.drop(rt.m_push(u769.deck_781, Rt.arr(Rt.box(u805.lx_806), Rt.box(u803.lz_804), Rt.box(y_873), Rt.box(((q_869 > (double) ((-1))) ? 1 : 0)), Rt.box(u5.RA_125))));
										Rt.drop(rt.nput(u769.rmask_778, e.k_809, (double) (9)));
									}
								}
								e.rc_828 = Rt.box(0);
							}
						} else {
							Rt.drop(rt.put(u769.rmask_778, e.k_809, u5.RC_124));
						}
					}
				}
				if ((((!(Rt.truthy(e.wet_824)) && (e.h_814 >= ((double) (u5.SEA_27) - 0.4))) && (q_869 < 6.0)) && !(Rt.truthy(e.inner_821)))) {
					{
						double f_875 = (1.0 - smooth1095_27(u5, (q_869 / 6.0)));
						double v_876 = ((e.hold_822 > 0.0) ? Math.max(Rt.n(u5.RLv_122), ((double) (u5.SEA_27) + (double) (1))) : Math.max(((double) (u5.SEA_27) + (double) (1)), Rt.n(Rt.add(Rt.box(e.h_814), clamp1089_26(u5, Rt.box((Rt.n(u5.RLv_122) - e.h_814)), (-3), 3.0)))));
						Rt.drop((e.h_814 = (e.h_814 + (((v_876 + ((e.Tm_823 - v_876) * e.hold_822)) - e.h_814) * f_875))));
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object geo767829_224(S807 e) {
		final Rt rt = e.rt;
		final S769 u769 = e.up.up.up;
		final S5 u5 = e.up.up.up.up;
		if ((((!(Rt.truthy(e.wet_824)) && (e.bank_825 < 1.65)) && (Rt.n(e.rMax_826) > 0.0)) && (e.h_814 < (Math.floor(Rt.n(Rt.add(e.rMax_826, Rt.box(0.02)))) + 0.1)))) {
			e.h_814 = (Math.floor(Rt.n(Rt.add(e.rMax_826, Rt.box(0.02)))) + 0.1);
		}
		double y_830 = Num.round(e.h_814);
		if (Rt.truthy(e.inner_821)) {
			y_830 = u769.py_787;
		}
		if ((Rt.truthy(u769.flat_786) && (y_830 < ((double) (u5.SEA_27) + (double) (1))))) {
			y_830 = ((double) (u5.SEA_27) + (double) (1));
		}
		if ((Rt.truthy(e.rc_828) && (y_830 < ((double) (u5.SEA_27) + (double) (1))))) {
			y_830 = ((double) (u5.SEA_27) + (double) (1));
		}
		if ((!(Rt.truthy(e.wet_824)) && (y_830 < (double) (u5.SEA_27)))) {
			e.wet_824 = (double) (u5.SEA_27);
		}
		if ((Rt.truthy(e.wet_824) && (y_830 >= e.wet_824))) {
			y_830 = (e.wet_824 - 1.0);
		}
		if (Rt.truthy(e.wet_824)) {
			{
				if (!(Rt.truthy(u769.wl_780))) {
					u769.wl_780 = rt.make("Int16Array", Rt.box(256));
				}
				Rt.drop(rt.nput(u769.wl_780, e.k_809, e.wet_824));
			}
		}
		Rt.drop(rt.nput(u769.ground_776, e.k_809, y_830));
		Rt.drop(rt.nput(u769.cl_779, e.k_809, e.m_818));
		e.n1_831 = noise156_30(u5, ((e.x_810 / 5.0) + (double) (13)), ((e.z_811 / 5.0) + (double) (27)));
		e.rnd_832 = h11099_29(u5, e.bx_812, e.bz_813, 62.0);
		e.s_833 = Rt.U;
		if (Rt.truthy(e.wet_824)) {
			e.s_833 = Rt.box((((e.wet_824 > (double) (u5.SEA_27)) || (e.bank_825 <= 0.0)) ? ((Rt.n(e.n1_831) > 0.45) ? u5.CLAY_38 : ((Rt.n(e.n1_831) > (-0.3)) ? u5.GRAVEL_37 : u5.SAND_34)) : ((y_830 > ((double) (u5.SEA_27) - 5.0)) ? ((Rt.n(e.n1_831) > 0.6) ? u5.CLAY_38 : ((e.kk_815 > 0.5) ? u5.GRAVEL_37 : u5.SAND_34)) : ((Rt.n(e.n1_831) > 0.15) ? u5.GRAVEL_37 : ((Rt.n(e.n1_831) < (-0.62)) ? u5.CLAY_38 : u5.SAND_34)))));
		} else {
			if (Rt.truthy(e.pit_820)) {
				e.s_833 = Rt.box(((e.rnd_832 < 0.16) ? u5.COBBLE_42 : ((e.rnd_832 < 0.3) ? u5.GRAVEL_37 : u5.STONE_44)));
			} else {
				{
					Object type_879 = rt.at(rt.get(u5.T_51, "type"), clampTile1211_247(u5, (e.bx_812 + (Rt.n(e.n1_831) * 5.0)), (e.bz_813 + (Rt.n(noise156_30(u5, ((e.x_810 / 5.0) + (double) (81)), ((e.z_811 / 5.0) + (double) (7)))) * 5.0))));
					if ((e.kk_815 > (0.42 + (Rt.n(e.n1_831) * 0.08)))) {
						e.s_833 = Rt.box((((e.sn_816 > 0.5) || (y_830 > ((double) (112) + (Rt.n(e.n1_831) * 5.0)))) ? u5.SNOW_36 : ((e.rnd_832 < 0.05) ? u5.GRAVEL_37 : ((((e.kk_815 < 0.56) && (Rt.n(e.n1_831) > 0.1)) && (y_830 < 104.0)) ? u5.GRASS_32 : u5.ROCK_35))));
					} else {
						if (((Rt.same(type_879, 2) && (y_830 < ((double) (u5.SEA_27) + (double) (7)))) || ((e.m_818 < (0.62 + (Rt.n(e.n1_831) * 0.2))) && (y_830 <= ((double) (u5.SEA_27) + (double) (2)))))) {
							e.s_833 = Rt.box((((e.kk_815 > 0.2) && (Rt.n(e.n1_831) > 0.0)) ? u5.GRAVEL_37 : u5.SAND_34));
						} else {
							if (((e.bank_825 < 2.2) && (Rt.n(e.n1_831) > (-0.25)))) {
								e.s_833 = Rt.box(((Rt.n(e.n1_831) > 0.48) ? u5.CLAY_38 : ((Rt.n(e.n1_831) > 0.1) ? u5.GRAVEL_37 : u5.SAND_34)));
							} else {
								if (((e.dr_817 > 0.5) || ((e.dr_817 > 0.4) && (e.rnd_832 < ((e.dr_817 - 0.4) * 10.0))))) {
									e.s_833 = Rt.box(((Rt.n(e.n1_831) > 0.62) ? u5.COARSE_39 : u5.DRY_33));
								} else {
									{
										Object w_881 = (Rt.truthy(rt.at(u5.ft_61, u769.i_770)) ? kindOf1085_21(u5, u769.i_770) : Rt.box(0));
										e.s_833 = Rt.box(((Rt.truthy(w_881) && (Rt.n(e.n1_831) > ((Rt.same(w_881, 3) || Rt.same(w_881, 6)) ? 0.1 : 0.72))) ? ((Rt.same(w_881, 3) || Rt.same(w_881, 6)) ? u5.PODZOL_48 : u5.COARSE_39) : u5.GRASS_32));
									}
								}
							}
						}
					}
				}
			}
		}
		if (((((((Rt.truthy(u769.ore_790) && (u769.left_791 > 0.0)) && !(Rt.truthy(e.wet_824))) && !(Rt.truthy(e.inner_821))) && !(Rt.truthy(e.rc_828))) && (Rt.n(noise156_30(u5, ((e.x_810 / 3.1) + (double) (50)), ((e.z_811 / 3.1) + (double) (20)))) > (0.62 - (u769.left_791 * 0.16)))) && (e.kk_815 > 0.3))) {
			e.s_833 = Rt.box((Rt.same(u769.ore_790, 1) ? u5.IRON_45 : u5.DIAMOND_46));
		}
		return Rt.GO;
	}
	static Object geo767834_238(S807 e) {
		final Rt rt = e.rt;
		final S769 u769 = e.up.up.up;
		final S5 u5 = e.up.up.up.up;
		final S805 u805 = e.up;
		final S803 u803 = e.up.up;
		if ((Rt.truthy(u769.plaza_789) && !(Rt.truthy(e.wet_824)))) {
			{
				double e_883 = Math.max(inset1207_205(u5, ((double) (u805.lx_806) + (double) (0))), inset1207_205(u5, ((double) (u803.lz_804) + (double) (0))));
				double d_884 = (Math.sqrt(((((double) (u805.lx_806) - 7.5) * ((double) (u805.lx_806) - 7.5)) + (((double) (u803.lz_804) - 7.5) * ((double) (u803.lz_804) - 7.5)))) + (Rt.n(e.n1_831) * 1.2));
				if (((((d_884 < 8.6) && (e_883 < 2.0)) || (Math.abs(((double) (u805.lx_806) - 7.5)) < 2.0)) || (Math.abs(((double) (u803.lz_804) - 7.5)) < 2.0))) {
					{
						e.rc_828 = Rt.box(Math.max(Rt.n(e.rc_828), Rt.n(u769.plaza_789)));
						Rt.drop(rt.nput(u769.rmask_778, e.k_809, Math.max(rt.nat(u769.rmask_778, e.k_809), Rt.n(u769.plaza_789))));
					}
				}
			}
		}
		if (Rt.truthy(e.rc_828)) {
			e.s_833 = Rt.box((Rt.same(e.rc_828, 1) ? ((e.rnd_832 < 0.55) ? u5.PATH_41 : u5.COARSE_39) : (Rt.same(e.rc_828, 2) ? ((e.rnd_832 < 0.08) ? u5.COARSE_39 : u5.PATH_41) : (Rt.same(e.rc_828, 3) ? ((e.rnd_832 < 0.16) ? u5.PATH_41 : u5.GRAVEL_37) : (Rt.same(e.rc_828, 4) ? ((e.rnd_832 < 0.12) ? u5.GRAVEL_37 : ((e.rnd_832 < 0.2) ? u5.MOSSY_47 : u5.COBBLE_42)) : ((e.rnd_832 < 0.16) ? u5.COBBLE_42 : ((e.rnd_832 < 0.2) ? u5.STONE_44 : u5.BRICK_43)))))));
		}
		Rt.drop(rt.put(u769.mat_777, e.k_809, e.s_833));
		return Rt.GO;
	}
	static Object geo767_206(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t1519 = Rt.U; Object t1520 = Rt.U; Object t1527 = Rt.U; double t1528 = 0; Object t1529 = Rt.U;
		S769 s769 = new S769(e);
		s769.i_770 = p0;
		Object c_771 = rt.at(e.cache_70, s769.i_770);
		if ((Rt.truthy(c_771) && Rt.same(rt.get(c_771, "sig"), rt.at(e.sigs_99, s769.i_770)))) {
			return c_771;
		}
		double X_772 = (Rt.n(s769.i_770) % (double) (e.W_25));
		int Z_773 = (Rt.i32((Rt.n(s769.i_770) / (double) (e.W_25))) | 0);
		s769.x0_774 = (X_772 * 16.0);
		s769.z0_775 = ((double) (Z_773) * 16.0);
		s769.ground_776 = rt.make("Int16Array", Rt.box(256));
		s769.mat_777 = rt.make("Uint8Array", Rt.box(256));
		s769.rmask_778 = rt.make("Uint8Array", Rt.box(256));
		s769.cl_779 = rt.make("Float32Array", Rt.box(256));
		s769.wl_780 = (Object) null;
		s769.deck_781 = (Object) null;
		s769.rv_782 = gather744_202(e, e.rsegs_68, s769.i_770, 11);
		s769.rd_783 = gather744_202(e, e.segR_100, s769.i_770, 6);
		s769.P_784 = Rt.arr();
		Object own_785 = rt.at(e.plotM_94, s769.i_770);
		{
			int b_796 = (-1);
			for (; ((double) (b_796) <= 1.0); Rt.drop((b_796++))) {
				{
					int a_798 = (-1);
					for (; ((double) (a_798) <= 1.0); Rt.drop((a_798++))) {
						{
							double x_800 = (X_772 + (double) (a_798));
							double z_801 = ((double) (Z_773) + (double) (b_796));
							if (((((x_800 < 0.0) || (z_801 < 0.0)) || (x_800 >= (double) (e.W_25))) || (z_801 >= (double) (e.W_25)))) {
								continue;
							}
							Object p_802 = rt.at(e.plotM_94, (x_800 + (z_801 * (double) (e.W_25))));
							if ((Rt.truthy(p_802) && !Rt.same(p_802, 4))) {
								Rt.drop(rt.m_push(s769.P_784, Rt.arr(Rt.box(((x_800 * 16.0) + (double) (2))), Rt.box(((z_801 * 16.0) + (double) (2))), Rt.box(padY1116_65(e, Rt.box((x_800 + (z_801 * (double) (e.W_25)))))))));
							}
						}
					}
				}
			}
		}
		s769.flat_786 = (Rt.truthy((t1519 = own_785)) ? Rt.box(!Rt.same(own_785, 4)) : t1519);
		s769.py_787 = (Rt.truthy(s769.flat_786) ? padY1116_65(e, s769.i_770) : 0.0);
		s769.dug_788 = (((!(Rt.truthy(own_785)) && (rt.nat(rt.get(e.T_51, "type"), s769.i_770) >= 5.0)) && (rt.nat(rt.get(e.T_51, "type"), s769.i_770) < 7.0)) ? (rt.nat(e.dugT_93, s769.i_770) / 10.0) : 0.0);
		s769.plaza_789 = (Rt.same(own_785, 3) ? paving1170_120(e, (Rt.truthy((t1520 = rt.at(rt.get(e.S0_54, "towns"), rt.get(rt.at(rt.get(e.S0_54, "bl"), s769.i_770), "t")))) ? t1520 : Rt.ob(H1516, Rt.box(0))), Rt.box(14)) : Rt.box(0));
		s769.ore_790 = rt.at(rt.get(e.T_51, "ore"), s769.i_770);
		s769.left_791 = (Rt.truthy(s769.ore_790) ? (1.0 - (rt.nat(e.dugT_93, s769.i_770) / 10.0)) : 0.0);
		{
			S803 s803 = new S803(s769);
			s803.lz_804 = 0;
			for (; ((double) (s803.lz_804) < 16.0); Rt.drop((s803.lz_804++))) {
				{
					S805 s805 = new S805(s803);
					s805.lx_806 = 0;
					for (; ((double) (s805.lx_806) < 16.0); Rt.drop((s805.lx_806++))) {
						{
							S807 s807 = new S807(s805);
							geo767808_214(s807);
							geo767827_219(s807);
							geo767829_224(s807);
							geo767834_238(s807);
						}
					}
				}
			}
		}
		{
			int lz_887 = 0;
			for (; ((double) (lz_887) < 16.0); Rt.drop((lz_887++))) {
				{
					int lx_889 = 0;
					for (; ((double) (lx_889) < 16.0); Rt.drop((lx_889++))) {
						{
							double k_891 = ((double) (lx_889) + ((double) (lz_887) * 16.0));
							Object s_892 = rt.at(s769.mat_777, k_891);
							if ((((Rt.n(s_892) > (double) (e.DRY_33)) && !Rt.same(s_892, e.SNOW_36)) || Rt.truthy(rt.at(s769.rmask_778, k_891)))) {
								continue;
							}
							Object y_893 = rt.at(s769.ground_776, k_891);
							double d_894 = 0.0;
							if (((lx_889) != 0)) {
								d_894 = Math.max(d_894, (Rt.n(y_893) - rt.nat(s769.ground_776, (k_891 - 1.0))));
							}
							if (((double) (lx_889) < 15.0)) {
								d_894 = Math.max(d_894, (Rt.n(y_893) - rt.nat(s769.ground_776, (k_891 + (double) (1)))));
							}
							if (((lz_887) != 0)) {
								d_894 = Math.max(d_894, (Rt.n(y_893) - rt.nat(s769.ground_776, (k_891 - 16.0))));
							}
							if (((double) (lz_887) < 15.0)) {
								d_894 = Math.max(d_894, (Rt.n(y_893) - rt.nat(s769.ground_776, (k_891 + (double) (16)))));
							}
							if ((d_894 >= 3.0)) {
								Rt.drop(rt.nput(s769.mat_777, k_891, (double) ((Rt.same(s_892, e.SNOW_36) ? e.ROCK_35 : (Rt.truthy(s769.flat_786) ? e.COARSE_39 : ((d_894 > 3.0) ? e.ROCK_35 : e.COARSE_39))))));
							}
						}
					}
				}
			}
		}
		Object cn_792 = rt.make("Uint8Array", Rt.box(20));
		Object best_793 = Rt.box(0);
		{
			int k_896 = 0;
			for (; ((double) (k_896) < 256.0); Rt.drop((k_896++))) {
				if (((Rt.last(Rt.box(rt.nput(t1527 = cn_792, t1529 = rt.at(s769.mat_777, k_896), (t1528 = rt.nat(t1527, t1529)) + 1)), t1528) + 1) > rt.nat(cn_792, best_793))) {
					best_793 = rt.at(s769.mat_777, k_896);
				}
			}
		}
		if ((Rt.same(own_785, 3) || ((Rt.n(best_793) >= (double) (e.PATH_41)) && (Rt.n(best_793) <= (double) (e.BRICK_43))))) {
			best_793 = Rt.box((Rt.same(rt.at(rt.get(e.T_51, "type"), s769.i_770), 2) ? e.SAND_34 : (Rt.same(rt.at(rt.get(e.T_51, "type"), s769.i_770), 5) ? e.ROCK_35 : e.GRASS_32)));
		}
		Object g_794 = Rt.ob(H1530, rt.at(e.sigs_99, s769.i_770), s769.ground_776, s769.mat_777, s769.wl_780, s769.rmask_778, s769.deck_781, rt.at(e.UNDER_49, best_793), (Object) null, s769.cl_779);
		if (!(Rt.truthy(c_771))) {
			{
				Rt.drop(rt.m_push(e.order_107, s769.i_770));
				if ((rt.nlen(e.order_107) > 5000.0)) {
					{
						Object j_899 = rt.m_shift(e.order_107);
						if (!Rt.same(j_899, s769.i_770)) {
							Rt.drop(rt.put(e.cache_70, j_899, rt.put(e.trees_71, j_899, (Object) null)));
						}
					}
				}
			}
		}
		Rt.drop(rt.put(e.cache_70, s769.i_770, g_794));
		return g_794;
	}
	static Object shape900912_254(S902 e) {
		final Rt rt = e.rt;
		double t1531 = 0; Object t1532 = Rt.U; Object t1533 = Rt.U;
		if (Rt.same(e.kind_903, 1)) {
			{
				if (((Rt.n(e.v_904) % 4.0) == 3)) {
					{
						double h_952 = ((double) (6) + (Rt.n(e.v_904) % 3.0));
						Rt.drop(pole941_253(e, Rt.box(0), Rt.box(0), 1, h_952));
						Rt.drop(blob924_253(e, 0.0, h_952, 0.0, 2.6, 2.1));
						{
							int k_954 = 0;
							for (; ((double) (k_954) < 3.0); Rt.drop((k_954++))) {
								{
									double a_956 = (R913_252(e) * 6.28);
									double x_957 = Num.round((StrictMath.cos(a_956) * 2.0));
									double z_958 = Num.round((StrictMath.sin(a_956) * 2.0));
									double y_959 = ((h_952 - 1.0) - (double) ((Rt.i32((R913_252(e) * 2.0)) | 0)));
									Rt.drop(put916_252(e, Rt.box(Num.sign(x_957)), (y_959 - 1.0), Rt.box(Num.sign(z_958)), 0));
									Rt.drop(put916_252(e, Rt.box(x_957), y_959, Rt.box(z_958), 0));
									Rt.drop(blob924_253(e, x_957, (y_959 + (double) (1)), z_958, 1.9, 1.5));
								}
							}
						}
					}
				} else {
					{
						double h_961 = ((double) (4) + (Rt.n(e.v_904) % 3.0));
						double q_962 = (Rt.truthy((Rt.n(e.v_904) % 2.0)) ? 2.3 : 2.6);
						Rt.drop(pole941_253(e, Rt.box(0), Rt.box(0), 1, h_961));
						Rt.drop(blob924_253(e, 0.0, h_961, 0.0, q_962, (((Rt.n(e.v_904) % 4.0) == 1) ? 2.4 : 1.8)));
						if (((Rt.n(e.v_904) % 4.0) == 2)) {
							Rt.drop(blob924_253(e, 1.0, (h_961 - 1.0), 1.0, 1.8, 1.2));
						}
					}
				}
			}
		} else {
			if (Rt.same(e.kind_903, 2)) {
				{
					double h_964 = ((double) (6) + (Rt.n(e.v_904) % 4.0));
					Rt.drop(pole941_253(e, Rt.box(0), Rt.box(0), 1, h_964));
					Rt.drop(blob924_253(e, 0.0, (h_964 - 1.0), 0.0, 1.75, 2.9));
					Rt.drop(put916_252(e, Rt.box(0), (h_964 + (double) (1)), Rt.box(0), 1));
					Rt.drop(put916_252(e, Rt.box(0), (h_964 + (double) (2)), Rt.box(0), 1));
				}
			} else {
				if (Rt.same(e.kind_903, 3)) {
					{
						double h_966 = ((double) (7) + (Rt.n(e.v_904) % 5.0));
						boolean fat_967 = ((Rt.n(e.v_904) % 3.0) > 0.0);
						Object Q_968 = Rt.arr(Rt.box(0), Rt.box(1), Rt.box(1), Rt.box(1), Rt.box(2), Rt.box(1), Rt.box(2), Rt.box((fat_967 ? 3 : 1)), Rt.box(2), Rt.box((fat_967 ? 3 : 1)), Rt.box(2));
						Rt.drop(pole941_253(e, Rt.box(0), Rt.box(0), 1, h_966));
						{
							double y_970 = (h_966 + (double) (2));
							int k_971 = 0;
							for (; (y_970 > (double) ((Rt.truthy((Rt.n(e.v_904) % 2.0)) ? 2 : 1))); Rt.drop((y_970--)), Rt.drop((k_971++))) {
								{
									Object q_973 = rt.at(Q_968, k_971);
									{
										double z_975 = (-Rt.n(q_973));
										for (; (z_975 <= Rt.n(q_973)); Rt.drop((z_975++))) {
											{
												double x_977 = (-Rt.n(q_973));
												for (; (x_977 <= Rt.n(q_973)); Rt.drop((x_977++))) {
													if (((Math.abs(x_977) + Math.abs(z_975)) <= Rt.n(Rt.add(q_973, Rt.box(((Rt.n(q_973) > 1.0) ? 1 : 0)))))) {
														Rt.drop(put916_252(e, Rt.box(x_977), y_970, Rt.box(z_975), 1));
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
					if (Rt.same(e.kind_903, 4)) {
						{
							double h_979 = ((double) (5) + (Rt.n(e.v_904) % 2.0));
							Rt.drop(pole941_253(e, Rt.box(0), Rt.box(0), 1, (h_979 - 1.0)));
							{
								int k_981 = 0;
								for (; ((double) (k_981) < ((double) (2) + (Rt.n(e.v_904) % 2.0))); Rt.drop((k_981++))) {
									{
										Object a_983 = Rt.add(Rt.box(((double) (k_981) * 2.3)), e.v_904);
										double x_984 = Num.round((StrictMath.cos(Rt.n(a_983)) * 2.0));
										double z_985 = Num.round((StrictMath.sin(Rt.n(a_983)) * 2.0));
										Rt.drop(put916_252(e, Rt.box(Num.sign(x_984)), (h_979 - 1.0), Rt.box(Num.sign(z_985)), 0));
										Rt.drop(put916_252(e, Rt.box(x_984), h_979, Rt.box(z_985), 0));
										Rt.drop(blob924_253(e, x_984, (h_979 + (double) (1)), z_985, 2.3, 1.4));
										{
											int q_987 = 0;
											for (; ((double) (q_987) < 4.0); Rt.drop((q_987++))) {
												{
													double b_989 = (R913_252(e) * 6.28);
													double e_990 = Num.round((x_984 + (StrictMath.cos(b_989) * 2.0)));
													double f_991 = Num.round((z_985 + (StrictMath.sin(b_989) * 2.0)));
													Rt.drop(put916_252(e, Rt.box(e_990), (h_979 - 1.0), Rt.box(f_991), 1));
													if ((R913_252(e) < 0.5)) {
														Rt.drop(put916_252(e, Rt.box(e_990), (h_979 - 2.0), Rt.box(f_991), 1));
													}
												}
											}
										}
									}
								}
							}
							Rt.drop(blob924_253(e, 0.0, (h_979 + (double) (2)), 0.0, 2.2, 1.1));
						}
					} else {
						if (Rt.same(e.kind_903, 5)) {
							{
								double h_993 = ((double) (4) + (Rt.n(e.v_904) % 3.0));
								double a_994 = (Rt.n(e.v_904) * 1.7);
								double sx_995 = Num.round(StrictMath.cos(a_994));
								double sz_996 = (Rt.truthy((t1531 = Num.round(StrictMath.sin(a_994)))) ? t1531 : (double) ((Rt.truthy(sx_995) ? 0 : 1)));
								Rt.drop(pole941_253(e, Rt.box(0), Rt.box(0), 1, (h_993 - 2.0)));
								double x_997 = 0.0;
								double z_998 = 0.0;
								{
									double y_1000 = (h_993 - 1.0);
									for (; (y_1000 <= (h_993 + (double) (1))); Rt.drop((y_1000++))) {
										{
											Rt.drop((x_997 = (x_997 + sx_995)));
											Rt.drop((z_998 = (z_998 + sz_996)));
											if (((Math.abs(x_997) > 2.0) || (Math.abs(z_998) > 2.0))) {
												{
													Rt.drop((x_997 = (x_997 - sx_995)));
													Rt.drop((z_998 = (z_998 - sz_996)));
												}
											}
											Rt.drop(put916_252(e, Rt.box(x_997), y_1000, Rt.box(z_998), 0));
										}
									}
								}
								Rt.drop(blob924_253(e, x_997, (h_993 + (double) (2)), z_998, 3.1, 0.8));
								if (Rt.truthy((Rt.n(e.v_904) % 2.0))) {
									{
										Rt.drop(put916_252(e, Rt.box((-sx_995)), (h_993 - 1.0), Rt.box((-sz_996)), 0));
										Rt.drop(put916_252(e, Rt.box(((double) ((-2)) * sx_995)), h_993, Rt.box(((double) ((-2)) * sz_996)), 0));
										Rt.drop(blob924_253(e, ((double) ((-2)) * sx_995), (h_993 + (double) (1)), ((double) ((-2)) * sz_996), 2.1, 0.7));
									}
								}
							}
						} else {
							{
								double h_1005 = ((double) (6) + (Rt.n(e.v_904) % 3.0));
								for (It i1006 = rt.iter(Rt.arr(Rt.arr(Rt.box(0), Rt.box(0)), Rt.arr(Rt.box(1), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box(1)), Rt.arr(Rt.box(1), Rt.box(1)))); i1006.next(); ) {
									Object x_1007 = Rt.U;
									Object z_1008 = Rt.U;
									Rt.drop(Rt.last(Rt.last(Rt.last((t1532 = rt.row(i1006.v)), (x_1007 = rt.at(t1532, 0))), (z_1008 = rt.at(t1532, 1))), t1532));
									Rt.drop(pole941_253(e, x_1007, z_1008, 1, h_1005));
								}
								Rt.drop(blob924_253(e, 0.0, h_1005, 0.0, 3.4, 1.7));
								Rt.drop(blob924_253(e, 1.0, h_1005, 1.0, 3.4, 1.7));
								Rt.drop(blob924_253(e, 0.0, (h_1005 + (double) (1)), 1.0, 2.4, 1.6));
								if (Rt.truthy((Rt.n(e.v_904) % 2.0))) {
									{
										Rt.drop(put916_252(e, Rt.box((-1)), (h_1005 - 2.0), Rt.box(0), 0));
										Rt.drop(put916_252(e, Rt.box(2), (h_1005 - 1.0), Rt.box(1), 0));
									}
								}
								Rt.drop(put916_252(e, Rt.box((-1)), 1.0, Rt.box(0), 0));
								if (Rt.truthy((Rt.n(e.v_904) % 3.0))) {
									Rt.drop(put916_252(e, Rt.box(2), 1.0, Rt.box(1), 0));
								}
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object shape900_251(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S902 s902 = new S902(e);
		s902.kind_903 = p0;
		s902.v_904 = p1;
		Object id_905 = Rt.add(Rt.box((Rt.n(s902.kind_903) * 16.0)), s902.v_904);
		if (Rt.truthy(rt.at(e.shapes_131, id_905))) {
			return rt.at(e.shapes_131, id_905);
		}
		s902.r_906 = ((Rt.i32(Rt.n(Rt.add(id_905, Rt.box(5)))) * Rt.i32(2654435761.0)) | 0);
		s902.m_908 = Rt.ob();
		shape900912_254(s902);
		return rt.put(e.shapes_131, id_905, rt.m_map(rt.keys(s902.m_908), new Fn(s902, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1010_262((S902) f, a))));
	}
	static double R913_252(S902 e) {
		final Rt rt = e.rt;
		e.r_906 = (Rt.i32(((double) (((e.r_906 ^ (e.r_906 >>> 15)) * 739982445)) + (double) (1831565813))) | 0);
		return (Rt.u32((e.r_906 ^ (e.r_906 >>> 13)) >>> 0) / 4294967296.0);
	}
	static Object put916_252(S902 e, Object p0, double p1, Object p2, int p3) {
		final Rt rt = e.rt;
		Object x_919 = p0;
		double y_920 = p1;
		Object z_921 = p2;
		int l_922 = p3;
		Object k_923 = Rt.cat(x_919, ",", Rt.str(y_920), ",", z_921);
		if (((y_920 > 0.0) && (!(Rt.truthy(rt.at(e.m_908, k_923))) || (Rt.truthy(rt.at(rt.at(e.m_908, k_923), 3)) && !(((l_922) != 0)))))) {
			Rt.drop(rt.put(e.m_908, k_923, Rt.arr(x_919, Rt.box(y_920), z_921, Rt.box(l_922))));
		}
		return Rt.U;
	}
	static Object blob924_253(S902 e, double p0, double p1, double p2, double p3, double p4) {
		final Rt rt = e.rt;
		double cx_927 = p0;
		double cy_928 = p1;
		double cz_929 = p2;
		double rx_930 = p3;
		double ry_931 = p4;
		double q_932 = Math.ceil(rx_930);
		{
			double y_934 = (-Math.ceil(ry_931));
			for (; (y_934 <= Math.ceil(ry_931)); Rt.drop((y_934++))) {
				{
					double z_936 = (-q_932);
					for (; (z_936 <= q_932); Rt.drop((z_936++))) {
						{
							double x_938 = (-q_932);
							for (; (x_938 <= q_932); Rt.drop((x_938++))) {
								{
									double d_940 = ((((x_938 * x_938) + (z_936 * z_936)) / (rx_930 * rx_930)) + ((y_934 * y_934) / (ry_931 * ry_931)));
									if (((d_940 < 0.78) || ((d_940 < 1.12) && (R913_252(e) < 0.62)))) {
										Rt.drop(put916_252(e, Rt.box((cx_927 + x_938)), (cy_928 + y_934), Rt.box((cz_929 + z_936)), 1));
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
	static Object pole941_253(S902 e, Object p0, Object p1, int p2, double p3) {
		final Rt rt = e.rt;
		Object x_944 = p0;
		Object z_945 = p1;
		int a_946 = p2;
		double b_947 = p3;
		{
			int y_949 = a_946;
			for (; ((double) (y_949) <= b_947); Rt.drop((y_949++))) {
				Rt.drop(put916_252(e, x_944, (double) (y_949), z_945, 0));
			}
		}
		return Rt.U;
	}
	static Object anonymous1010_262(S902 e, Object p0) {
		final Rt rt = e.rt;
		Object k_1013 = p0;
		return rt.at(e.m_908, k_1013);
	}
	static Object treeList10141041_269(S1040 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up.up.up.up;
		final S1016 u1016 = e.up.up.up;
		final S1038 u1038 = e.up;
		final S1036 u1036 = e.up.up;
		Object t1537 = Rt.U;
		e.q_1042 = hash149_28(u5, ((u1016.X_1019 * 3.0) + (double) (u1038.cx_1039)), (((double) (u1016.Z_1020) * 3.0) + (double) (u1036.cz_1037)), 71.0);
		double lx_1043 = Math.min(15.0, Math.floor(((((double) (u1038.cx_1039) * 5.33) + (double) (1)) + (((double) ((Rt.i32(e.q_1042) & 255)) / 256.0) * 3.9))));
		double lz_1044 = Math.min(15.0, Math.floor(((((double) (u1036.cz_1037) * 5.33) + (double) (1)) + (((double) (((Rt.i32(e.q_1042) >> 8) & 255)) / 256.0) * 3.9))));
		double k_1045 = (lx_1043 + (lz_1044 * 16.0));
		e.y_1046 = rt.at(rt.get(u1016.g_1026, "ground"), k_1045);
		e.x_1047 = ((u1016.X_1019 * 16.0) + lx_1043);
		e.z_1048 = (((double) (u1016.Z_1020) * 16.0) + lz_1044);
		double p_1049 = ((double) (((Rt.i32(e.q_1042) >>> 16) & 1023)) / 1024.0);
		Rt.drop(weights173_36(u5, Rt.box((e.x_1047 + 0.5)), (e.z_1048 + 0.5)));
		double near_1050 = Math.max(mix91105_43(u5, u5.ft_61), (Rt.truthy(rt.at(u5.kindT_97, u1016.i_1017)) ? 0.6 : 0.0));
		double dens_1051 = (Rt.truthy(u1016.any_1024) ? ((((near_1050 * near_1050) * 1.35) + ((near_1050 > 0.3) ? 0.12 : 0.0)) + ((Rt.n(noise156_30(u5, (e.x_1047 / 19.0), (e.z_1048 / 19.0))) * 0.2) * near_1050)) : 0.0);
		Object wi_1052 = clampTile1211_247(u5, (e.x_1047 + (Rt.n(noise156_30(u5, ((e.x_1047 / 7.0) + (double) (3)), (e.z_1048 / 7.0))) * 6.0)), (e.z_1048 + (Rt.n(noise156_30(u5, (e.x_1047 / 7.0), ((e.z_1048 / 7.0) + (double) (44)))) * 6.0)));
		e.kind_1053 = (Rt.truthy((t1537 = kindOf1085_21(u5, wi_1052))) ? t1537 : kindOf1085_21(u5, Rt.box(u1016.i_1017)));
		if ((p_1049 > dens_1051)) {
			{
				if (!(((((u1016.lone_1025 && (u1038.cx_1039 == 1)) && (u1036.cz_1037 == 1)) && (Rt.n(u1016.ty_1023) > 2.0)) && (Rt.n(u1016.ty_1023) < 5.0)))) {
					return Rt.NEXT;
				}
			}
		}
		if (!(Rt.truthy(e.kind_1053))) {
			{
				e.kind_1053 = Rt.box(1);
				Object bw_1060 = Rt.box(0);
				{
					int n_1062 = 0;
					for (; ((double) (n_1062) < 9.0); Rt.drop((n_1062++))) {
						if ((Rt.truthy(rt.at(rt.get(u5.T_51, "tree"), rt.at(u5.I9_76, n_1062))) && Rt.gt(rt.at(u5.W9_75, n_1062), bw_1060))) {
							{
								bw_1060 = rt.at(u5.W9_75, n_1062);
								e.kind_1053 = kindOf1085_21(u5, rt.at(u5.I9_76, n_1062));
							}
						}
					}
				}
				if ((!(Rt.truthy(bw_1060)) && Rt.same(u1016.ty_1023, 4))) {
					e.kind_1053 = Rt.box(5);
				}
			}
		}
		if (((Rt.same(e.kind_1053, 1) && ((Rt.i32(e.q_1042) & 50331648) == 0)) && !(Rt.truthy(rt.at(u5.kindT_97, u1016.i_1017))))) {
			e.kind_1053 = Rt.box(2);
		}
		Object s_1054 = rt.at(rt.get(u1016.g_1026, "mat"), k_1045);
		if ((((Rt.truthy(rt.get(u1016.g_1026, "wl")) && Rt.truthy(rt.at(rt.get(u1016.g_1026, "wl"), k_1045))) || (Rt.n(e.y_1046) < ((double) (u5.SEA_27) + (double) (1)))) || ((((!Rt.same(s_1054, u5.GRASS_32) && !Rt.same(s_1054, u5.DRY_33)) && !Rt.same(s_1054, u5.COARSE_39)) && !Rt.same(s_1054, u5.PODZOL_48)) && !((Rt.same(s_1054, u5.SNOW_36) || (Rt.same(s_1054, u5.ROCK_35) && Rt.same(e.kind_1053, 3))))))) {
			return Rt.NEXT;
		}
		if ((Rt.same(e.kind_1053, 3) && (Rt.n(e.y_1046) > 116.0))) {
			return Rt.NEXT;
		}
		e.R_1055 = rt.at(Rt.arr(Rt.box(0), Rt.box(4), Rt.box(2), Rt.box(3), Rt.box(5), Rt.box(5), Rt.box(5)), e.kind_1053);
		e.bad_1056 = 0;
		{
			int e_1065 = 0;
			for (; (((double) (e_1065) < 9.0) && !(((e.bad_1056) != 0))); Rt.drop((e_1065++))) {
				{
					double u_1067 = (lx_1043 + ((((double) (e_1065) % 3.0) - 1.0) * 2.0));
					double v_1068 = (lz_1044 + (((double) ((Rt.i32(((double) (e_1065) / 3.0)) | 0)) - 1.0) * 2.0));
					if ((((((u_1067 >= 0.0) && (v_1068 >= 0.0)) && (u_1067 < 16.0)) && (v_1068 < 16.0)) && (Rt.truthy(rt.at(rt.get(u1016.g_1026, "rmask"), (u_1067 + (v_1068 * 16.0)))) || ((((double) (e_1065) % 2.0) == 0) && (Math.abs((rt.nat(rt.get(u1016.g_1026, "ground"), (u_1067 + (v_1068 * 16.0))) - Rt.n(e.y_1046))) > 3.0))))) {
						e.bad_1056 = 1;
					}
				}
			}
		}
		if (((e.bad_1056) != 0)) {
			return Rt.NEXT;
		}
		return Rt.GO;
	}
	static Object treeList10141057_275(S1040 e) {
		final Rt rt = e.rt;
		final S1016 u1016 = e.up.up.up;
		final S5 u5 = e.up.up.up.up;
		{
			int b_1070 = (-1);
			for (; (((double) (b_1070) <= 1.0) && !(((e.bad_1056) != 0))); Rt.drop((b_1070++))) {
				{
					int a_1072 = (-1);
					for (; ((double) (a_1072) <= 1.0); Rt.drop((a_1072++))) {
						{
							double P_1074 = (u1016.X_1019 + (double) (a_1072));
							double Q_1075 = ((double) (u1016.Z_1020) + (double) (b_1070));
							if ((((((P_1074 < 0.0) || (Q_1075 < 0.0)) || (P_1074 >= (double) (u5.W_25))) || (Q_1075 >= (double) (u5.W_25))) || !(Rt.truthy(rt.at(u5.plotM_94, (P_1074 + (Q_1075 * (double) (u5.W_25)))))))) {
								continue;
							}
							double ex_1076 = Num.max((((P_1074 * 16.0) + (double) (1)) - e.x_1047), ((e.x_1047 - (P_1074 * 16.0)) - 14.0), 0.0);
							double ez_1077 = Num.max((((Q_1075 * 16.0) + (double) (1)) - e.z_1048), ((e.z_1048 - (Q_1075 * 16.0)) - 14.0), 0.0);
							if (((ex_1076 <= Rt.n(e.R_1055)) && (ez_1077 <= Rt.n(e.R_1055)))) {
								{
									e.bad_1056 = 1;
									break;
								}
							}
						}
					}
				}
			}
		}
		if (((e.bad_1056) != 0)) {
			return Rt.NEXT;
		}
		if (Rt.truthy(u1016.wall_1028)) {
			{
				double b_1080 = (double) ((-6));
				for (; ((b_1080 <= 6.0) && !(((e.bad_1056) != 0))); Rt.drop((b_1080 = (b_1080 + (double) (2))))) {
					{
						double a_1082 = (double) ((-6));
						for (; (a_1082 <= 6.0); Rt.drop((a_1082 = (a_1082 + (double) (2))))) {
							if (Rt.truthy(rt.m_has(u1016.wall_1028, Rt.box((e.x_1047 + a_1082)), Rt.box((e.z_1048 + b_1080))))) {
								{
									e.bad_1056 = 1;
									break;
								}
							}
						}
					}
				}
			}
		}
		if (((e.bad_1056) != 0)) {
			return Rt.NEXT;
		}
		if ((h11099_29(u5, e.x_1047, e.z_1048, 72.0) < u1016.cut_1027)) {
			{
				if ((h11099_29(u5, e.x_1047, e.z_1048, 73.0) < 0.5)) {
					Rt.drop(rt.m_push(u1016.l_1021, Rt.arr(Rt.box(e.x_1047), e.y_1046, Rt.box(e.z_1048), Rt.box(0), e.kind_1053)));
				} else {
					if ((h11099_29(u5, e.x_1047, e.z_1048, 74.0) < 0.5)) {
						Rt.drop(rt.m_push(u1016.l_1021, Rt.arr(Rt.box(e.x_1047), e.y_1046, Rt.box(e.z_1048), Rt.box((-1)), e.kind_1053)));
					}
				}
				return Rt.NEXT;
			}
		}
		Rt.drop(rt.m_push(u1016.l_1021, Rt.arr(Rt.box(e.x_1047), e.y_1046, Rt.box(e.z_1048), e.kind_1053, Rt.box(((Rt.i32(e.q_1042) >>> 20) & 7)))));
		return Rt.GO;
	}
	static Object treeList1014_264(S5 e, double p0) {
		final Rt rt = e.rt;
		Object t1535 = Rt.U; boolean t1536 = false;
		S1016 s1016 = new S1016(e);
		s1016.i_1017 = p0;
		Object c_1018 = rt.at(e.trees_71, s1016.i_1017);
		if ((Rt.truthy(c_1018) && Rt.same(rt.get(c_1018, "sig"), rt.at(e.sigs_99, s1016.i_1017)))) {
			return rt.get(c_1018, "l");
		}
		s1016.X_1019 = (s1016.i_1017 % (double) (e.W_25));
		s1016.Z_1020 = (Rt.i32((s1016.i_1017 / (double) (e.W_25))) | 0);
		s1016.l_1021 = Rt.arr();
		Object own_1022 = rt.at(e.plotM_94, s1016.i_1017);
		s1016.ty_1023 = rt.at(rt.get(e.T_51, "type"), s1016.i_1017);
		Rt.drop(rt.put(e.trees_71, s1016.i_1017, Rt.ob(H1534, rt.at(e.sigs_99, s1016.i_1017), s1016.l_1021)));
		if (((Rt.truthy(own_1022) || (Rt.n(s1016.ty_1023) < 2.0)) || (rt.nat(e.kindT_97, s1016.i_1017) >= 98.0))) {
			return s1016.l_1021;
		}
		s1016.any_1024 = (Rt.truthy((t1535 = rt.at(e.kindT_97, s1016.i_1017))) ? t1535 : rt.at(rt.get(e.T_51, "tree"), s1016.i_1017));
		{
			int b_1030 = (-1);
			for (; (((double) (b_1030) <= 1.0) && !(Rt.truthy(s1016.any_1024))); Rt.drop((b_1030++))) {
				{
					int a_1032 = (-1);
					for (; ((double) (a_1032) <= 1.0); Rt.drop((a_1032++))) {
						{
							double x_1034 = (s1016.X_1019 + (double) (a_1032));
							double z_1035 = ((double) (s1016.Z_1020) + (double) (b_1030));
							if ((((((x_1034 >= 0.0) && (z_1035 >= 0.0)) && (x_1034 < (double) (e.W_25))) && (z_1035 < (double) (e.W_25))) && Rt.truthy(rt.at(rt.get(e.T_51, "tree"), (x_1034 + (z_1035 * (double) (e.W_25))))))) {
								s1016.any_1024 = Rt.box(1);
							}
						}
					}
				}
			}
		}
		s1016.lone_1025 = (h11099_29(e, s1016.X_1019, (double) (s1016.Z_1020), 70.0) < 0.25);
		if ((!(Rt.truthy(s1016.any_1024)) && !(s1016.lone_1025))) {
			return s1016.l_1021;
		}
		s1016.g_1026 = geo767_206(e, Rt.box(s1016.i_1017));
		s1016.cut_1027 = ((rt.nat(e.cutT_92, s1016.i_1017) / 4.0) * 0.92);
		s1016.wall_1028 = ((t1536 = nearWall1224_283(e, s1016.i_1017)) ? walls1216_282(e) : Rt.box(t1536));
		{
			S1036 s1036 = new S1036(s1016);
			s1036.cz_1037 = 0;
			for (; ((double) (s1036.cz_1037) < 3.0); Rt.drop((s1036.cz_1037++))) {
				{
					S1038 s1038 = new S1038(s1036);
					s1038.cx_1039 = 0;
					for (; ((double) (s1038.cx_1039) < 3.0); Rt.drop((s1038.cx_1039++))) {
						{
							S1040 s1040 = new S1040(s1038);
							Object q1041 = treeList10141041_269(s1040);
							if (q1041 == Rt.NEXT) continue;
							Object q1057 = treeList10141057_275(s1040);
							if (q1057 == Rt.NEXT) continue;
						}
					}
				}
			}
		}
		return s1016.l_1021;
	}
	static Object kindOf1085_21(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object i_1088 = p0;
		return ((Rt.truthy(rt.at(e.kindT_97, i_1088)) && (rt.nat(e.kindT_97, i_1088) < 98.0)) ? rt.at(e.kindT_97, i_1088) : rt.at(e.wood_62, i_1088));
	}
	static Object clamp1089_26(S5 e, Object p0, int p1, double p2) {
		final Rt rt = e.rt;
		Object v_1092 = p0;
		int a_1093 = p1;
		double b_1094 = p2;
		return ((Rt.n(v_1092) < (double) (a_1093)) ? Rt.box(a_1093) : ((Rt.n(v_1092) > b_1094) ? Rt.box(b_1094) : v_1092));
	}
	static double smooth1095_27(S5 e, double p0) {
		final Rt rt = e.rt;
		double t_1098 = p0;
		return ((t_1098 <= 0.0) ? 0.0 : ((t_1098 >= 1.0) ? 1.0 : ((t_1098 * t_1098) * (3.0 - (2.0 * t_1098)))));
	}
	static double h11099_29(S5 e, double p0, double p1, double p2) {
		final Rt rt = e.rt;
		double a_1102 = p0;
		double b_1103 = p1;
		double c_1104 = p2;
		return (hash149_28(e, a_1102, b_1103, c_1104) / 4294967296.0);
	}
	static double mix91105_43(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object F_1108 = p0;
		return (((((((((rt.nat(e.W9_75, 0) * rt.nat(F_1108, rt.at(e.I9_76, 0))) + (rt.nat(e.W9_75, 1) * rt.nat(F_1108, rt.at(e.I9_76, 1)))) + (rt.nat(e.W9_75, 2) * rt.nat(F_1108, rt.at(e.I9_76, 2)))) + (rt.nat(e.W9_75, 3) * rt.nat(F_1108, rt.at(e.I9_76, 3)))) + (rt.nat(e.W9_75, 4) * rt.nat(F_1108, rt.at(e.I9_76, 4)))) + (rt.nat(e.W9_75, 5) * rt.nat(F_1108, rt.at(e.I9_76, 5)))) + (rt.nat(e.W9_75, 6) * rt.nat(F_1108, rt.at(e.I9_76, 6)))) + (rt.nat(e.W9_75, 7) * rt.nat(F_1108, rt.at(e.I9_76, 7)))) + (rt.nat(e.W9_75, 8) * rt.nat(F_1108, rt.at(e.I9_76, 8))));
	}
	static Object natAt1109_59(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object i_1112 = p0;
		Object v_1113 = rt.at(e.natC_64, i_1112);
		if (Rt.same(v_1113, 0)) {
			{
				Object t_1115 = rt.at(rt.get(e.T_51, "type"), i_1112);
				v_1113 = Rt.box(((Rt.n(t_1115) < 2.0) ? ((double) (e.SEA_27) + (double) (1)) : Math.max(((double) (e.SEA_27) + (double) (1)), nat196_47(e, Rt.box((((Rt.n(i_1112) % (double) (e.W_25)) * 16.0) + (double) (8))), Rt.box((((double) ((Rt.i32((Rt.n(i_1112) / (double) (e.W_25))) | 0)) * 16.0) + (double) (8)))))));
				Rt.drop(rt.put(e.natC_64, i_1112, v_1113));
			}
		}
		return v_1113;
	}
	static double padY1116_65(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object i_1119 = p0;
		return Num.round(Rt.n(padF215_60(e, i_1119)));
	}
	static Object near41120_68(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object i_1123 = p0;
		Object r_1124 = p1;
		Object x_1125 = Rt.add(Rt.box((Rt.n(i_1123) % (double) (e.W_25))), rt.at(e.DX_29, r_1124));
		Object z_1126 = Rt.add(Rt.box((Rt.i32((Rt.n(i_1123) / (double) (e.W_25))) | 0)), rt.at(e.DZ_30, r_1124));
		return (((((Rt.n(x_1125) < 0.0) || (Rt.n(z_1126) < 0.0)) || (Rt.n(x_1125) >= (double) (e.W_25))) || (Rt.n(z_1126) >= (double) (e.W_25))) ? Rt.box((-1)) : Rt.add(x_1125, Rt.box((Rt.n(z_1126) * (double) (e.W_25)))));
	}
	static Object cross1127_69(S5 e, Object p0, Object p1, double p2, int p3) {
		final Rt rt = e.rt;
		Object i_1130 = p0;
		Object r_1131 = p1;
		double amp_1132 = p2;
		int salt_1133 = p3;
		double x_1134 = (Rt.n(i_1130) % (double) (e.W_25));
		int z_1135 = (Rt.i32((Rt.n(i_1130) / (double) (e.W_25))) | 0);
		boolean vert_1136 = ((Rt.n(r_1131) % 2.0) == 0);
		double ex_1137 = (Rt.same(r_1131, 0) ? (x_1134 + (double) (1)) : x_1134);
		double ez_1138 = (Rt.same(r_1131, 1) ? ((double) (z_1135) + (double) (1)) : (double) (z_1135));
		double o_1139 = (((h11099_29(e, ex_1137, ez_1138, ((double) (salt_1133) + (double) ((vert_1136 ? 1 : 2)))) - 0.5) * 2.0) * amp_1132);
		return (vert_1136 ? Rt.arr(Rt.box((ex_1137 * 16.0)), Rt.box(((((double) (z_1135) * 16.0) + (double) (8)) + o_1139))) : Rt.arr(Rt.box((((x_1134 * 16.0) + (double) (8)) + o_1139)), Rt.box((ez_1138 * 16.0))));
	}
	static Object blur1140_98(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object F_1143 = p0;
		Object o_1144 = rt.make("Float32Array", Rt.box(e.N_26));
		{
			int z_1146 = 0;
			for (; ((double) (z_1146) < (double) (e.W_25)); Rt.drop((z_1146++))) {
				{
					int x_1148 = 0;
					for (; ((double) (x_1148) < (double) (e.W_25)); Rt.drop((x_1148++))) {
						{
							double s_1150 = 0.0;
							double w_1151 = 0.0;
							{
								int b_1153 = (-1);
								for (; ((double) (b_1153) <= 1.0); Rt.drop((b_1153++))) {
									{
										int a_1155 = (-1);
										for (; ((double) (a_1155) <= 1.0); Rt.drop((a_1155++))) {
											{
												Object X_1157 = clamp1089_26(e, Rt.box(((double) (x_1148) + (double) (a_1155))), 0, 95.0);
												Object Z_1158 = clamp1089_26(e, Rt.box(((double) (z_1146) + (double) (b_1153))), 0, 95.0);
												double k_1159 = ((double) ((((a_1155) != 0) ? 1 : 2)) * (double) ((((b_1153) != 0) ? 1 : 2)));
												Rt.drop((s_1150 = (s_1150 + (rt.nat(F_1143, Rt.add(X_1157, Rt.box((Rt.n(Z_1158) * (double) (e.W_25))))) * k_1159))));
												Rt.drop((w_1151 = (w_1151 + k_1159)));
											}
										}
									}
								}
							}
							Rt.drop(rt.nput(o_1144, ((double) (x_1148) + ((double) (z_1146) * (double) (e.W_25))), (s_1150 / w_1151)));
						}
					}
				}
			}
		}
		return o_1144;
	}
	static int step1160_118(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object v_1163 = p0;
		Object a_1164 = p1;
		int k_1165 = 0;
		while ((((double) (k_1165) < rt.nlen(a_1164)) && Rt.ge(v_1163, rt.at(a_1164, k_1165)))) {
			Rt.drop((k_1165++));
		}
		return k_1165;
	}
	static int townWear1166_119(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t1538 = Rt.U; Object t1539 = Rt.U;
		Object t_1169 = p0;
		return (Rt.truthy(rt.get(t_1169, "end")) ? 0 : step1160_118(e, (Rt.truthy((t1539 = (Rt.truthy((t1538 = rt.get(t_1169, "peak"))) ? t1538 : rt.get(t_1169, "pop")))) ? t1539 : Rt.box(0)), Rt.arr(Rt.box(10), Rt.box(18), Rt.box(27), Rt.box(45))));
	}
	static Object paving1170_120(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t_1173 = p0;
		Object use_1174 = p1;
		int max_1175 = ((Rt.n(rt.get(t_1173, "tool")) >= 3.0) ? 5 : ((Rt.n(rt.get(t_1173, "tool")) >= 2.0) ? 4 : ((Rt.n(rt.get(t_1173, "tool")) >= 1.0) ? 3 : 2)));
		int w_1176 = townWear1166_119(e, t_1173);
		return clamp1089_26(e, Rt.box(Math.floor((((Rt.n(use_1174) >= 14.0) ? 2.6 : ((Rt.n(use_1174) >= 6.0) ? 1.9 : ((Rt.n(use_1174) >= 3.0) ? 1.2 : 0.4))) + ((double) (w_1176) * 0.72)))), 1, (double) (max_1175));
	}
	static int faceOf1177_128(S5 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object i_1180 = p0;
		Object b_1181 = p1;
		Object t_1182 = p2;
		double dx_1183 = (Rt.n(rt.get(t_1182, "x")) - (Rt.n(i_1180) % (double) (e.W_25)));
		double dz_1184 = (Rt.n(rt.get(t_1182, "y")) - (double) ((Rt.i32((Rt.n(i_1180) / (double) (e.W_25))) | 0)));
		double a_1185 = Math.abs(dx_1183);
		double c_1186 = Math.abs(dz_1184);
		if ((!(Rt.truthy(a_1185)) && !(Rt.truthy(c_1186)))) {
			return 1;
		}
		boolean alongX_1187 = ((a_1185 == c_1186) ? ((Rt.n(rt.get(b_1181, "r4")) % 2.0) == 0) : (a_1185 > c_1186));
		return (alongX_1187 ? ((dx_1183 > 0.0) ? 0 : 2) : ((dz_1184 > 0.0) ? 1 : 3));
	}
	static double mids1188_132(S5 e, Object p0, int p1) {
		final Rt rt = e.rt;
		Object i_1191 = p0;
		int r_1192 = p1;
		return ((r_1192 == 0) ? ((4.0 * Rt.n(Rt.add(i_1191, Rt.box(1)))) + (double) (2)) : ((r_1192 == 1) ? ((4.0 * Rt.n(Rt.add(i_1191, Rt.box(e.W_25)))) + (double) (1)) : ((r_1192 == 2) ? ((4.0 * Rt.n(i_1191)) + (double) (2)) : ((4.0 * Rt.n(i_1191)) + (double) (1)))));
	}
	static Object nodeH1193_156(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object n_1196 = p0;
		int i_1197 = (Rt.i32(Rt.n(n_1196)) >> 2);
		int k_1198 = (Rt.i32(Rt.n(n_1196)) & 3);
		if ((k_1198 == 3)) {
			{
				if ((Rt.truthy(rt.at(e.roadT_95, i_1197)) && Rt.truthy(rt.at(e.isRiver_69, i_1197)))) {
					return Rt.add(rt.at(e.RL_66, i_1197), Rt.box(2));
				}
				if ((!(Rt.truthy(rt.at(e.plotM_94, i_1197))) && !(Rt.truthy(rt.at(e.isRiver_69, i_1197))))) {
					{
						Object p_1202 = nodeAt495_151(e, n_1196);
						return Rt.box(Math.max(((double) (e.SEA_27) + (double) (1)), nat196_47(e, rt.at(p_1202, 0), rt.at(p_1202, 1))));
					}
				}
				return padF215_60(e, Rt.box(i_1197));
			}
		}
		if (((k_1198 == 0) && ((double) (i_1197) > (double) (e.W_25)))) {
			return Rt.box((Rt.n(Rt.add(Rt.add(Rt.add(nodeH1193_156(e, Rt.box(((4.0 * (double) (i_1197)) + (double) (3)))), nodeH1193_156(e, Rt.box(((4.0 * ((double) (i_1197) - 1.0)) + (double) (3))))), nodeH1193_156(e, Rt.box(((4.0 * ((double) (i_1197) - (double) (e.W_25))) + (double) (3))))), nodeH1193_156(e, Rt.box(((4.0 * (((double) (i_1197) - (double) (e.W_25)) - 1.0)) + (double) (3)))))) / 4.0));
		}
		double j_1199 = ((k_1198 == 1) ? ((double) (i_1197) - (double) (e.W_25)) : ((double) (i_1197) - 1.0));
		return ((j_1199 < 0.0) ? nodeH1193_156(e, Rt.box(((4.0 * (double) (i_1197)) + (double) (3)))) : Rt.box((Rt.n(Rt.add(nodeH1193_156(e, Rt.box(((4.0 * (double) (i_1197)) + (double) (3)))), nodeH1193_156(e, Rt.box(((4.0 * j_1199) + (double) (3)))))) / 2.0)));
	}
	static int year1203_194(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object S_1206 = p0;
		return (Rt.i32((Rt.n(rt.get(S_1206, "m")) / 12.0)) | 0);
	}
	static double inset1207_205(S5 e, double p0) {
		final Rt rt = e.rt;
		double v_1210 = p0;
		return ((v_1210 < 2.0) ? (2.0 - v_1210) : ((v_1210 > 13.0) ? (v_1210 - 13.0) : 0.0));
	}
	static Object clampTile1211_247(S5 e, double p0, double p1) {
		final Rt rt = e.rt;
		double bx_1214 = p0;
		double bz_1215 = p1;
		return Rt.add(clamp1089_26(e, Rt.box((Rt.i32(bx_1214) >> 4)), 0, 95.0), Rt.box((Rt.n(clamp1089_26(e, Rt.box((Rt.i32(bz_1215) >> 4)), 0, 95.0)) * (double) (e.W_25))));
	}
	static Object walls1216_282(S5 e) {
		final Rt rt = e.rt;
		if (!(Rt.truthy(e.WL_132))) {
			{
				if (!Rt.is(rt.typeofGlob("Walls"), "undefined")) {
					e.WL_132 = rt.glob("Walls");
				} else {
					if ((!Rt.is(rt.typeofGlob("module"), "undefined") && !Rt.is(rt.typeofGlob("require"), "undefined"))) {
						try {
							{
								e.WL_132 = rt.call(rt.glob("require"), "./walls.js");
							}
						} catch (RuntimeException | StackOverflowError x1221) {
							Object e_1222 = Rt.U;
							Rt.drop((e_1222 = rt.caught(x1221)));
							{
								e.WL_132 = Rt.ob();
							}
						}
					}
				}
			}
		}
		return ((Rt.truthy(e.WL_132) && Rt.truthy(rt.get(e.WL_132, "has"))) ? e.WL_132 : (Object) null);
	}
	static boolean nearWall1224_283(S5 e, double p0) {
		final Rt rt = e.rt;
		double i_1227 = p0;
		{
			int b_1229 = (-1);
			for (; ((double) (b_1229) <= 1.0); Rt.drop((b_1229++))) {
				{
					int a_1231 = (-1);
					for (; ((double) (a_1231) <= 1.0); Rt.drop((a_1231++))) {
						if (Rt.truthy(rt.at(e.wallM_96, Rt.add(clamp1089_26(e, Rt.box(((i_1227 % (double) (e.W_25)) + (double) (a_1231))), 0, 95.0), Rt.box((Rt.n(clamp1089_26(e, Rt.box(((double) ((Rt.i32((i_1227 / (double) (e.W_25))) | 0)) + (double) (b_1229))), 0, 95.0)) * (double) (e.W_25))))))) {
							return true;
						}
					}
				}
			}
		}
		return false;
	}
	static Object tile12321236_287(S1234 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Rt.drop(fresh395_122(u5));
		e.g_1237 = geo767_206(u5, e.i_1235);
		if (Rt.truthy(rt.get(e.g_1237, "out"))) {
			return rt.get(e.g_1237, "out");
		}
		double X_1238 = (Rt.n(e.i_1235) % (double) (u5.W_25));
		int Z_1239 = (Rt.i32((Rt.n(e.i_1235) / (double) (u5.W_25))) | 0);
		e.x0_1240 = (X_1238 * 16.0);
		e.z0_1241 = ((double) (Z_1239) * 16.0);
		e.blocks_1242 = Rt.arr();
		e.own_1243 = rt.at(u5.plotM_94, e.i_1235);
		e.G_1244 = rt.get(e.g_1237, "ground");
		e.wl_1245 = rt.get(e.g_1237, "wl");
		e.M_1246 = rt.get(e.g_1237, "mat");
		Rt.drop((u5.stamp_139++));
		e.add_1247 = new Fn(e, "add", 6, (f, n, a, b, c, r) -> add1254_288((S1234) f, a, b, c, Rt.arg(r, 3), Rt.arg(r, 4), Rt.arg(r, 5)));
		if (Rt.truthy(rt.get(e.g_1237, "deck"))) {
			Rt.drop(bridge1337_314(u5, e.i_1235, e.g_1237, e.add_1247));
		}
		Object L_1249 = Rt.arr();
		{
			int b_1270 = (-1);
			for (; ((double) (b_1270) <= 1.0); Rt.drop((b_1270++))) {
				{
					int a_1272 = (-1);
					for (; ((double) (a_1272) <= 1.0); Rt.drop((a_1272++))) {
						{
							double x_1274 = (X_1238 + (double) (a_1272));
							double z_1275 = ((double) (Z_1239) + (double) (b_1270));
							if (((((x_1274 < 0.0) || (z_1275 < 0.0)) || (x_1274 >= (double) (u5.W_25))) || (z_1275 >= (double) (u5.W_25)))) {
								continue;
							}
							for (It i1276 = rt.iter(treeList1014_264(u5, (x_1274 + (z_1275 * (double) (u5.W_25))))); i1276.next(); ) {
								Object t_1277 = i1276.v;
								if (((((rt.nat(t_1277, 0) > (e.x0_1240 - 7.0)) && (rt.nat(t_1277, 0) < (e.x0_1240 + (double) (22)))) && (rt.nat(t_1277, 2) > (e.z0_1241 - 7.0))) && (rt.nat(t_1277, 2) < (e.z0_1241 + (double) (22))))) {
									Rt.drop(rt.m_push(L_1249, t_1277));
								}
							}
						}
					}
				}
			}
		}
		{
			int pass_1279 = 0;
			for (; ((double) (pass_1279) < 2.0); Rt.drop((pass_1279++))) {
				for (It i1280 = rt.iter(L_1249); i1280.next(); ) {
					Object t_1281 = i1280.v;
					{
						double ox_1283 = (rt.nat(t_1281, 0) - e.x0_1240);
						double oz_1284 = (rt.nat(t_1281, 2) - e.z0_1241);
						if ((rt.nat(t_1281, 3) <= 0.0)) {
							{
								if ((((((!(((pass_1279) != 0)) && (ox_1283 >= 0.0)) && (oz_1284 >= 0.0)) && (ox_1283 < 16.0)) && (oz_1284 < 16.0)) && free1263_288(e, Rt.box(ox_1283), Rt.add(rt.at(t_1281, 1), Rt.box(1)), Rt.box(oz_1284)))) {
									{
										if (Rt.truthy(rt.at(t_1281, 3))) {
											Rt.drop(add1254_288(e, Rt.box(ox_1283), Rt.add(rt.at(t_1281, 1), Rt.box(1)), Rt.box(oz_1284), "sapling", "x", Rt.U));
										} else {
											Rt.drop(add1254_288(e, Rt.box(ox_1283), Rt.add(rt.at(t_1281, 1), Rt.box(1)), Rt.box(oz_1284), rt.at(u5.LOG_129, rt.at(t_1281, 4)), Rt.U, Rt.U));
										}
									}
								}
								continue;
							}
						}
						Object P_1285 = shape900_251(u5, rt.at(t_1281, 3), rt.at(t_1281, 4));
						Object name_1286 = (((pass_1279) != 0) ? rt.at(u5.LEAF_130, rt.at(t_1281, 3)) : rt.at(u5.LOG_129, rt.at(t_1281, 3)));
						{
							int k_1290 = 0;
							for (; ((double) (k_1290) < rt.nlen(P_1285)); Rt.drop((k_1290++))) {
								{
									Object p_1292 = rt.at(P_1285, k_1290);
									if (!Rt.same(rt.at(p_1292, 3), pass_1279)) {
										continue;
									}
									Object x_1293 = Rt.add(Rt.box(ox_1283), rt.at(p_1292, 0));
									Object z_1294 = Rt.add(Rt.box(oz_1284), rt.at(p_1292, 2));
									if (((((Rt.n(x_1293) < 0.0) || (Rt.n(z_1294) < 0.0)) || (Rt.n(x_1293) > 15.0)) || (Rt.n(z_1294) > 15.0))) {
										continue;
									}
									Object y_1295 = Rt.add(rt.at(t_1281, 1), rt.at(p_1292, 1));
									if (free1263_288(e, x_1293, y_1295, z_1294)) {
										Rt.drop(add1254_288(e, x_1293, y_1295, z_1294, name_1286, Rt.U, Rt.U));
									}
								}
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object tile12321307_297(S1306 e) {
		final Rt rt = e.rt;
		final S1304 u1304 = e.up;
		final S1234 u1234 = e.up.up;
		final S5 u5 = e.up.up.up;
		e.x_1308 = (u1304.k_1305 & 15);
		e.z_1309 = (u1304.k_1305 >> 4);
		e.y_1310 = Rt.add(rt.at(u1234.G_1244, u1304.k_1305), Rt.box(1));
		e.s_1311 = rt.at(u1234.M_1246, u1304.k_1305);
		e.bx_1312 = (u1234.x0_1240 + (double) (e.x_1308));
		e.bz_1313 = (u1234.z0_1241 + (double) (e.z_1309));
		if (Rt.truthy(rt.at(rt.get(u1234.g_1237, "rmask"), u1304.k_1305))) {
			return Rt.NEXT;
		}
		e.r_1314 = h11099_29(u5, e.bx_1312, e.bz_1313, 80.0);
		e.n_1315 = noise156_30(u5, ((e.bx_1312 / 9.0) + (double) (3)), ((e.bz_1313 / 9.0) + (double) (70)));
		if ((Rt.truthy(u1234.wl_1245) && Rt.truthy(rt.at(u1234.wl_1245, u1304.k_1305)))) {
			{
				double d_1318 = (rt.nat(u1234.wl_1245, u1304.k_1305) - rt.nat(u1234.G_1244, u1304.k_1305));
				if ((((Rt.same(rt.at(u1234.wl_1245, u1304.k_1305), u5.SEA_27) && (d_1318 > 1.0)) && (d_1318 < 8.0)) && (e.r_1314 < (0.05 + ((Rt.n(e.n_1315) > 0.3) ? 0.16 : 0.0))))) {
					Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "seagrass", "x", Rt.U));
				} else {
					if ((((((d_1318 < 4.0) && (Rt.n(e.n_1315) > 0.35)) && (e.r_1314 > 0.9)) && still1377_312(u5, u1234.g_1237, u1304.k_1305)) && !Rt.same(rt.at(u5.taken_138, ((double) (u1304.k_1305) + (Rt.n(Rt.add(rt.at(u1234.wl_1245, u1304.k_1305), Rt.box(1))) * 256.0))), u5.stamp_139))) {
						Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), Rt.add(rt.at(u1234.wl_1245, u1304.k_1305), Rt.box(1)), Rt.box(e.z_1309), "lily", "fl", Rt.U));
					}
				}
				return Rt.NEXT;
			}
		}
		if ((((((Rt.truthy(u1234.own_1243) && !Rt.same(u1234.own_1243, 5)) && ((double) (e.x_1308) > 1.0)) && ((double) (e.z_1309) > 1.0)) && ((double) (e.x_1308) < 14.0)) && ((double) (e.z_1309) < 14.0))) {
			return Rt.NEXT;
		}
		if ((Rt.same(rt.at(u5.taken_138, ((double) (u1304.k_1305) + (Rt.n(e.y_1310) * 256.0))), u5.stamp_139) || (Rt.n(e.y_1310) > 190.0))) {
			return Rt.NEXT;
		}
		if (((((((Rt.truthy(u1234.wl_1245) && ((Rt.n(e.y_1310) - 1.0) <= ((double) (u5.SEA_27) + (double) (40)))) && (Rt.n(e.n_1315) > 0.05)) && (e.r_1314 < 0.5)) && !Rt.same(e.s_1311, u5.ROCK_35)) && !Rt.same(e.s_1311, u5.SNOW_36)) && Rt.truthy(beside1365_311(u5, u1234.wl_1245, u1304.k_1305, (Rt.n(e.y_1310) - 1.0))))) {
			{
				double h_1320 = ((double) (2) + (double) ((Rt.i32((e.r_1314 * 40.0)) & 1)));
				{
					int q_1322 = 0;
					for (; ((double) (q_1322) < h_1320); Rt.drop((q_1322++))) {
						if (!Rt.same(rt.at(u5.taken_138, ((double) (u1304.k_1305) + (Rt.n(Rt.add(e.y_1310, Rt.box(q_1322))) * 256.0))), u5.stamp_139)) {
							Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), Rt.add(e.y_1310, Rt.box(q_1322)), Rt.box(e.z_1309), "reed", "x", Rt.U));
						}
					}
				}
				return Rt.NEXT;
			}
		}
		return Rt.GO;
	}
	static Object tile12321316_301(S1306 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up.up.up;
		final S1234 u1234 = e.up.up;
		final S1304 u1304 = e.up;
		if (Rt.same(e.s_1311, u5.GRASS_32)) {
			{
				if (((Rt.n(e.n_1315) > 0.4) && (e.r_1314 < 0.12))) {
					{
						Object f_1325 = rt.at(u5.FLOWER_140, ((hash149_28(u5, (double) ((Rt.i32(e.bx_1312) >> 5)), (double) ((Rt.i32(e.bz_1313) >> 5)), 81.0) + (double) ((Rt.i32((e.r_1314 * 50.0)) & 1))) % rt.nlen(u5.FLOWER_140)));
						Object tall_1326 = rt.at(u5.TALL_141, f_1325);
						Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), ((Rt.truthy(tall_1326) && Rt.same(rt.at(u5.taken_138, ((double) (u1304.k_1305) + (Rt.n(Rt.add(e.y_1310, Rt.box(1))) * 256.0))), u5.stamp_139)) ? "yelflower" : f_1325), "x", Rt.U));
						if ((Rt.truthy(tall_1326) && !Rt.same(rt.at(u5.taken_138, ((double) (u1304.k_1305) + (Rt.n(Rt.add(e.y_1310, Rt.box(1))) * 256.0))), u5.stamp_139))) {
							Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), Rt.add(e.y_1310, Rt.box(1)), Rt.box(e.z_1309), Rt.cat(f_1325, "top"), "x", Rt.U));
						}
					}
				} else {
					if ((Rt.same(u1234.wild_1251, 3) && (e.r_1314 < 0.13))) {
						Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), ((e.r_1314 < 0.012) ? "berry" : ((e.r_1314 < 0.08) ? "fern" : "tallgrass")), "x", Rt.U));
					} else {
						if ((Rt.same(u1234.wild_1251, 6) && (e.r_1314 < 0.04))) {
							Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), ((e.r_1314 < 0.01) ? "redshroom" : ((e.r_1314 < 0.02) ? "brownshroom" : "fern")), "x", Rt.U));
						} else {
							if ((Rt.same(u1234.wild_1251, 4) && (e.r_1314 < 0.16))) {
								Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "petals", "fl", Rt.U));
							} else {
								if ((e.r_1314 > (0.9 - (Math.max(0.0, Rt.n(e.n_1315)) * 0.12)))) {
									{
										boolean h_1328 = (((Rt.n(e.n_1315) > 0.2) && (e.r_1314 > 0.97)) && !Rt.same(rt.at(u5.taken_138, ((double) (u1304.k_1305) + (Rt.n(Rt.add(e.y_1310, Rt.box(1))) * 256.0))), u5.stamp_139));
										Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), (h_1328 ? "meadow" : "tallgrass"), "x", Rt.U));
										if (h_1328) {
											Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), Rt.add(e.y_1310, Rt.box(1)), Rt.box(e.z_1309), "meadowtop", "x", Rt.U));
										}
									}
								} else {
									if (((e.r_1314 > 0.5) && (e.r_1314 < 0.5007))) {
										Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "mossy", Rt.U, Rt.U));
									}
								}
							}
						}
					}
				}
			}
		} else {
			if (Rt.same(e.s_1311, u5.DRY_33)) {
				{
					if ((e.r_1314 < (0.11 + (Rt.n(e.n_1315) * 0.08)))) {
						Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "drytuft", "x", Rt.U));
					} else {
						if ((e.r_1314 > 0.9965)) {
							Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "deadbush", "x", Rt.U));
						}
					}
				}
			} else {
				if ((Rt.same(e.s_1311, u5.SAND_34) && (Rt.n(e.y_1310) > ((double) (u5.SEA_27) + (double) (2))))) {
					{
						if ((e.r_1314 < 0.008)) {
							Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "deadbush", "x", Rt.U));
						} else {
							if ((e.r_1314 > 0.988)) {
								Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "drytuft", "x", Rt.U));
							}
						}
					}
				} else {
					if (Rt.same(e.s_1311, u5.PODZOL_48)) {
						{
							if ((e.r_1314 < 0.1)) {
								Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), ((e.r_1314 < 0.01) ? "brownshroom" : "fern"), "x", Rt.U));
							} else {
								if ((e.r_1314 > 0.8)) {
									Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "leaflitter", "fl", Rt.U));
								}
							}
						}
					} else {
						if ((Rt.same(e.s_1311, u5.COARSE_39) && (e.r_1314 < 0.05))) {
							Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), (Rt.truthy(u1234.wild_1251) ? "fern" : "drytuft"), "x", Rt.U));
						} else {
							if ((Rt.same(e.s_1311, u5.ROCK_35) && (e.r_1314 < 0.002))) {
								Rt.drop(add1254_288(u1234, Rt.box(e.x_1308), e.y_1310, Rt.box(e.z_1309), "mossy", Rt.U, Rt.U));
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object tile12321250_294(S1234 e) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		double t1540 = 0;
		if (Rt.truthy(e.wl_1245)) {
			{
				int k_1297 = 0;
				for (; ((double) (k_1297) < 256.0); Rt.drop((k_1297++))) {
					if (Rt.truthy(rt.at(e.wl_1245, k_1297))) {
						{
							int x_1299 = (k_1297 & 15);
							int z_1300 = (k_1297 >> 4);
							double hi_1301 = 0.0;
							if (((x_1299) != 0)) {
								hi_1301 = Math.max(hi_1301, rt.nat(e.wl_1245, ((double) (k_1297) - 1.0)));
							}
							if (((double) (x_1299) < 15.0)) {
								hi_1301 = Math.max(hi_1301, rt.nat(e.wl_1245, ((double) (k_1297) + (double) (1))));
							}
							if (((z_1300) != 0)) {
								hi_1301 = Math.max(hi_1301, rt.nat(e.wl_1245, ((double) (k_1297) - 16.0)));
							}
							if (((double) (z_1300) < 15.0)) {
								hi_1301 = Math.max(hi_1301, rt.nat(e.wl_1245, ((double) (k_1297) + (double) (16))));
							}
							if (!(((x_1299) != 0))) {
								hi_1301 = Math.max(hi_1301, Rt.n(wlAt1385_313(u5, (e.x0_1240 - 1.0), (e.z0_1241 + (double) (z_1300)))));
							}
							if ((x_1299 == 15)) {
								hi_1301 = Math.max(hi_1301, Rt.n(wlAt1385_313(u5, (e.x0_1240 + (double) (16)), (e.z0_1241 + (double) (z_1300)))));
							}
							if (!(((z_1300) != 0))) {
								hi_1301 = Math.max(hi_1301, Rt.n(wlAt1385_313(u5, (e.x0_1240 + (double) (x_1299)), (e.z0_1241 - 1.0))));
							}
							if ((z_1300 == 15)) {
								hi_1301 = Math.max(hi_1301, Rt.n(wlAt1385_313(u5, (e.x0_1240 + (double) (x_1299)), (e.z0_1241 + (double) (16)))));
							}
							if (((hi_1301 - rt.nat(e.wl_1245, k_1297)) > 2.0)) {
								{
									Object y_1303 = Rt.add(rt.at(e.wl_1245, k_1297), Rt.box(1));
									for (; (Rt.n(y_1303) <= hi_1301); Rt.drop(Rt.last(y_1303 = Rt.box((t1540 = Rt.n(y_1303)) + 1), t1540))) {
										if (!Rt.same(rt.at(u5.taken_138, ((double) (k_1297) + (Rt.n(y_1303) * 256.0))), u5.stamp_139)) {
											Rt.drop(add1254_288(e, Rt.box(x_1299), y_1303, Rt.box(z_1300), "water", Rt.U, Rt.U));
										}
									}
								}
							}
						}
					}
				}
			}
		}
		e.wild_1251 = kindOf1085_21(u5, e.i_1235);
		{
			S1304 s1304 = new S1304(e);
			s1304.k_1305 = 0;
			for (; ((double) (s1304.k_1305) < 256.0); Rt.drop((s1304.k_1305++))) {
				{
					S1306 s1306 = new S1306(s1304);
					Object q1307 = tile12321307_297(s1306);
					if (q1307 == Rt.NEXT) continue;
					tile12321316_301(s1306);
				}
			}
		}
		Object top_1252 = rt.make("Array", Rt.box(256));
		{
			int k_1333 = 0;
			for (; ((double) (k_1333) < 256.0); Rt.drop((k_1333++))) {
				Rt.drop(rt.put(top_1252, k_1333, rt.at(u5.MAT_31, rt.at(e.M_1246, k_1333))));
			}
		}
		Object water_1253 = (Object) null;
		if (Rt.truthy(e.wl_1245)) {
			{
				water_1253 = rt.make("Uint8Array", Rt.box(256));
				{
					int k_1336 = 0;
					for (; ((double) (k_1336) < 256.0); Rt.drop((k_1336++))) {
						if (Rt.truthy(rt.at(e.wl_1245, k_1336))) {
							Rt.drop(rt.nput(water_1253, k_1336, (double) (1)));
						}
					}
				}
			}
		}
		return rt.set(e.g_1237, "out", Rt.ob(H1541, e.G_1244, top_1252, rt.get(e.g_1237, "under"), water_1253, e.wl_1245, e.blocks_1242));
	}
	static Object tile1232_286(S5 e, Object p0) {
		final Rt rt = e.rt;
		S1234 s1234 = new S1234(e);
		s1234.i_1235 = p0;
		Object q1236 = tile12321236_287(s1234);
		if (q1236 != Rt.GO) return q1236;
		Object q1250 = tile12321250_294(s1234);
		if (q1250 != Rt.GO) return q1250;
		return Rt.U;
	}
	static Object add1254_288(S1234 e, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object t1543 = Rt.U; Object t1544 = Rt.U;
		Object lx_1257 = p0;
		Object y_1258 = p1;
		Object lz_1259 = p2;
		Object t_1260 = p3;
		Object s_1261 = p4;
		Object r_1262 = p5;
		Rt.drop(rt.m_push(e.blocks_1242, Rt.ob(H1542, Rt.add(Rt.box(e.x0_1240), lx_1257), y_1258, Rt.add(Rt.box(e.z0_1241), lz_1259), t_1260, (Rt.truthy((t1543 = s_1261)) ? t1543 : ""), (Rt.truthy((t1544 = r_1262)) ? t1544 : Rt.box(0)))));
		if (((Rt.n(y_1258) >= 0.0) && (Rt.n(y_1258) < 192.0))) {
			Rt.drop(rt.nput(u5.taken_138, Rt.add(Rt.add(lx_1257, Rt.box((Rt.n(lz_1259) * 16.0))), Rt.box((Rt.n(y_1258) * 256.0))), (double) (u5.stamp_139)));
		}
		return Rt.U;
	}
	static boolean free1263_288(S1234 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object lx_1266 = p0;
		Object y_1267 = p1;
		Object lz_1268 = p2;
		return ((((Rt.n(y_1267) < 192.0) && Rt.gt(y_1267, rt.at(e.G_1244, Rt.add(lx_1266, Rt.box((Rt.n(lz_1268) * 16.0)))))) && !((Rt.truthy(e.wl_1245) && Rt.le(y_1267, rt.at(e.wl_1245, Rt.add(lx_1266, Rt.box((Rt.n(lz_1268) * 16.0)))))))) && !Rt.same(rt.at(u5.taken_138, Rt.add(Rt.add(lx_1266, Rt.box((Rt.n(lz_1268) * 16.0))), Rt.box((Rt.n(y_1267) * 256.0)))), u5.stamp_139));
	}
	static Object bridge1337_314(S5 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t1545 = Rt.U; Object t1546 = Rt.U; Object t1547 = Rt.U; Object t1548 = Rt.U; Object t1549 = Rt.U; double t1550 = 0; double t1551 = 0; double t1552 = 0;
		Object i_1340 = p0;
		Object g_1341 = p1;
		Object add_1342 = p2;
		Object q_1343 = (Rt.truthy((t1545 = rt.at(e.decks_101, i_1340))) ? t1545 : Rt.box(1));
		for (It i1344 = rt.iter(rt.get(g_1341, "deck")); i1344.next(); ) {
			Object x_1345 = Rt.U;
			Object z_1346 = Rt.U;
			Object y_1347 = Rt.U;
			Object edge_1348 = Rt.U;
			Object ax_1349 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t1546 = rt.row(i1344.v)), (x_1345 = rt.at(t1546, 0))), (z_1346 = rt.at(t1546, 1))), (y_1347 = rt.at(t1546, 2))), (edge_1348 = rt.at(t1546, 3))), (ax_1349 = rt.at(t1546, 4))), t1546));
			{
				Object w_1351 = (Rt.truthy((t1548 = (Rt.truthy(rt.get(g_1341, "wl")) ? rt.at(rt.get(g_1341, "wl"), Rt.add(x_1345, Rt.box((Rt.n(z_1346) * 16.0)))) : Rt.box(e.SEA_27)))) ? t1548 : Rt.box(e.SEA_27));
				Object bed_1352 = rt.at(rt.get(g_1341, "ground"), Rt.add(x_1345, Rt.box((Rt.n(z_1346) * 16.0))));
				Object a_1353 = (Rt.truthy(ax_1349) ? z_1346 : x_1345);
				Object post_1354 = (Rt.truthy((t1549 = edge_1348)) ? Rt.box(((Rt.n(a_1353) % 4.0) == 1)) : t1549);
				if ((Rt.n(q_1343) <= 1.0)) {
					{
						Rt.drop(rt.callN(add_1342, Rt.many(x_1345, y_1347, z_1346, (((Rt.n(Rt.add(x_1345, Rt.box((Rt.n(z_1346) * 3.0)))) % 7.0) == 0) ? "mossy" : "oaklog"))));
						if (Rt.truthy(post_1354)) {
							{
								Object h_1357 = Rt.add(bed_1352, Rt.box(1));
								for (; Rt.lt(h_1357, y_1347); Rt.drop(Rt.last(h_1357 = Rt.box((t1550 = Rt.n(h_1357)) + 1), t1550))) {
									Rt.drop(rt.callN(add_1342, Rt.many(x_1345, h_1357, z_1346, "oaklog")));
								}
							}
						}
					}
				} else {
					if ((Rt.n(q_1343) <= 3.0)) {
						{
							Rt.drop(rt.callN(add_1342, Rt.many(x_1345, y_1347, z_1346, ((Rt.same(q_1343, 3) && !(Rt.truthy(edge_1348))) ? "spruce" : "oak"))));
							if (Rt.truthy(post_1354)) {
								{
									Object h_1360 = Rt.add(bed_1352, Rt.box(1));
									for (; Rt.lt(h_1360, y_1347); Rt.drop(Rt.last(h_1360 = Rt.box((t1551 = Rt.n(h_1360)) + 1), t1551))) {
										Rt.drop(rt.callN(add_1342, Rt.many(x_1345, h_1360, z_1346, "oaklog")));
									}
								}
							}
							if ((Rt.truthy(edge_1348) && Rt.same(q_1343, 3))) {
								Rt.drop(rt.callN(add_1342, Rt.many(x_1345, Rt.add(y_1347, Rt.box(1)), z_1346, "oak", "fe")));
							}
						}
					} else {
						{
							Rt.drop(rt.callN(add_1342, Rt.many(x_1345, y_1347, z_1346, (Rt.same(q_1343, 5) ? "stonebrick" : (Rt.truthy(edge_1348) ? "stonebrick" : "cobble")))));
							if (((Rt.n(a_1353) % 6.0) == 1)) {
								{
									Object h_1363 = Rt.add(bed_1352, Rt.box(1));
									for (; Rt.lt(h_1363, y_1347); Rt.drop(Rt.last(h_1363 = Rt.box((t1552 = Rt.n(h_1363)) + 1), t1552))) {
										Rt.drop(rt.callN(add_1342, Rt.many(x_1345, h_1363, z_1346, "cobble")));
									}
								}
							} else {
								if ((((Rt.n(y_1347) - 1.0) > Rt.n(w_1351)) && (((Rt.n(a_1353) % 6.0) == 0) || ((Rt.n(a_1353) % 6.0) == 2)))) {
									Rt.drop(rt.callN(add_1342, Rt.many(x_1345, Rt.box((Rt.n(y_1347) - 1.0)), z_1346, "cobble", "sl", Rt.box(1))));
								}
							}
							if (Rt.truthy(edge_1348)) {
								{
									Rt.drop(rt.callN(add_1342, Rt.many(x_1345, Rt.add(y_1347, Rt.box(1)), z_1346, "stonebrick", (((Rt.n(a_1353) % 6.0) == 1) ? "" : "sl"))));
									if ((Rt.same(q_1343, 5) && ((Rt.n(a_1353) % 6.0) == 1))) {
										Rt.drop(rt.callN(add_1342, Rt.many(x_1345, Rt.add(y_1347, Rt.box(2)), z_1346, "lantern", "la")));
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
	static Object beside1365_311(S5 e, Object p0, int p1, double p2) {
		final Rt rt = e.rt;
		Object t1553 = Rt.U; Object t1554 = Rt.U; Object t1555 = Rt.U; Object t1556 = Rt.U; Object t1557 = Rt.U; Object t1558 = Rt.U; Object t1559 = Rt.U;
		Object wl_1368 = p0;
		int k_1369 = p1;
		double y_1370 = p2;
		int x_1371 = (k_1369 & 15);
		int z_1372 = (k_1369 >> 4);
		Object a_1373 = (((x_1371) != 0) ? rt.at(wl_1368, ((double) (k_1369) - 1.0)) : Rt.box(0));
		Object b_1374 = (((double) (x_1371) < 15.0) ? rt.at(wl_1368, ((double) (k_1369) + (double) (1))) : Rt.box(0));
		Object c_1375 = (((z_1372) != 0) ? rt.at(wl_1368, ((double) (k_1369) - 16.0)) : Rt.box(0));
		Object d_1376 = (((double) (z_1372) < 15.0) ? rt.at(wl_1368, ((double) (k_1369) + (double) (16))) : Rt.box(0));
		return (Rt.truthy((t1558 = (Rt.truthy((t1556 = (Rt.truthy((t1554 = (Rt.truthy((t1553 = a_1373)) ? Rt.box((Rt.same(a_1373, y_1370) || Rt.same(a_1373, (y_1370 - 1.0)))) : t1553))) ? t1554 : (Rt.truthy((t1555 = b_1374)) ? Rt.box((Rt.same(b_1374, y_1370) || Rt.same(b_1374, (y_1370 - 1.0)))) : t1555)))) ? t1556 : (Rt.truthy((t1557 = c_1375)) ? Rt.box((Rt.same(c_1375, y_1370) || Rt.same(c_1375, (y_1370 - 1.0)))) : t1557)))) ? t1558 : (Rt.truthy((t1559 = d_1376)) ? Rt.box((Rt.same(d_1376, y_1370) || Rt.same(d_1376, (y_1370 - 1.0)))) : t1559));
	}
	static boolean still1377_312(S5 e, Object p0, int p1) {
		final Rt rt = e.rt;
		Object g_1380 = p0;
		int k_1381 = p1;
		Object w_1382 = rt.at(rt.get(g_1380, "wl"), k_1381);
		int x_1383 = (k_1381 & 15);
		int z_1384 = (k_1381 >> 4);
		return ((((((((((double) (x_1383) > 0.0) && ((double) (z_1384) > 0.0)) && ((double) (x_1383) < 15.0)) && ((double) (z_1384) < 15.0)) && (Rt.n(w_1382) > (double) (e.SEA_27))) && (!(Rt.truthy(rt.at(rt.get(g_1380, "wl"), ((double) (k_1381) - 1.0)))) || Rt.same(rt.at(rt.get(g_1380, "wl"), ((double) (k_1381) - 1.0)), w_1382))) && (!(Rt.truthy(rt.at(rt.get(g_1380, "wl"), ((double) (k_1381) + (double) (1))))) || Rt.same(rt.at(rt.get(g_1380, "wl"), ((double) (k_1381) + (double) (1))), w_1382))) && (!(Rt.truthy(rt.at(rt.get(g_1380, "wl"), ((double) (k_1381) - 16.0)))) || Rt.same(rt.at(rt.get(g_1380, "wl"), ((double) (k_1381) - 16.0)), w_1382))) && (!(Rt.truthy(rt.at(rt.get(g_1380, "wl"), ((double) (k_1381) + (double) (16))))) || Rt.same(rt.at(rt.get(g_1380, "wl"), ((double) (k_1381) + (double) (16))), w_1382)));
	}
	static Object wlAt1385_313(S5 e, double p0, double p1) {
		final Rt rt = e.rt;
		double bx_1388 = p0;
		double bz_1389 = p1;
		if (((((bx_1388 < 0.0) || (bz_1389 < 0.0)) || (bx_1388 >= e.B_28)) || (bz_1389 >= e.B_28))) {
			return Rt.box(0);
		}
		Object g_1390 = geo767_206(e, Rt.box(((double) ((Rt.i32(bx_1388) >> 4)) + ((double) ((Rt.i32(bz_1389) >> 4)) * (double) (e.W_25)))));
		return (Rt.truthy(rt.get(g_1390, "wl")) ? rt.at(rt.get(g_1390, "wl"), ((double) ((Rt.i32(bx_1388) & 15)) + ((double) ((Rt.i32(bz_1389) & 15)) * 16.0))) : Rt.box(0));
	}
	static Object at1391_322(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object bx_1394 = p0;
		Object bz_1395 = p1;
		Rt.drop(fresh395_122(e));
		bx_1394 = clamp1089_26(e, Rt.box(Math.floor(Rt.n(bx_1394))), 0, (e.B_28 - 1.0));
		bz_1395 = clamp1089_26(e, Rt.box(Math.floor(Rt.n(bz_1395))), 0, (e.B_28 - 1.0));
		e.K0_146 = ((double) ((Rt.i32(Rt.n(bx_1394)) & 15)) + ((double) ((Rt.i32(Rt.n(bz_1395)) & 15)) * 16.0));
		return geo767_206(e, Rt.box(((double) ((Rt.i32(Rt.n(bx_1394)) >> 4)) + ((double) ((Rt.i32(Rt.n(bz_1395)) >> 4)) * (double) (e.W_25)))));
	}
	static Object face1396_323(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object t1560 = Rt.U; Object t1561 = Rt.U;
		Object i_1399 = p0;
		Rt.drop(fresh395_122(e));
		Object S_1400 = e.S0_54;
		Object b_1401 = (Rt.truthy((t1560 = S_1400)) ? rt.at(rt.get(S_1400, "bl"), i_1399) : t1560);
		Object t_1402 = (Rt.truthy((t1561 = b_1401)) ? rt.at(rt.get(S_1400, "towns"), rt.get(b_1401, "t")) : t1561);
		return (!(Rt.truthy(b_1401)) ? Rt.box(1) : ((Rt.same(rt.at(e.plotM_94, i_1399), 4) || !(Rt.truthy(t_1402))) ? rt.get(b_1401, "r4") : Rt.box(faceOf1177_128(e, i_1399, b_1401, t_1402))));
	}
	static Object sig1403_325(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object i_1406 = p0;
		Rt.drop(fresh395_122(e));
		return rt.at(e.sigs_99, i_1406);
	}
	static Object height1407_325(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_1410 = p0;
		Object z_1411 = p1;
		return rt.at(rt.get(at1391_322(e, x_1410, z_1411), "ground"), e.K0_146);
	}
	static boolean water1412_325(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_1415 = p0;
		Object z_1416 = p1;
		Object g_1417 = at1391_322(e, x_1415, z_1416);
		return !(!((Rt.truthy(rt.get(g_1417, "wl")) && Rt.truthy(rt.at(rt.get(g_1417, "wl"), e.K0_146)))));
	}
	static Object level1418_325(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_1421 = p0;
		Object z_1422 = p1;
		Object g_1423 = at1391_322(e, x_1421, z_1422);
		return (Rt.truthy(rt.get(g_1423, "wl")) ? rt.at(rt.get(g_1423, "wl"), e.K0_146) : Rt.box(0));
	}
	static Object surface1424_325(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_1427 = p0;
		Object z_1428 = p1;
		return rt.at(e.MAT_31, rt.at(rt.get(at1391_322(e, x_1427, z_1428), "mat"), e.K0_146));
	}
	static boolean road1429_325(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_1432 = p0;
		Object z_1433 = p1;
		return (rt.nat(rt.get(at1391_322(e, x_1432, z_1433), "rmask"), e.K0_146) > 0.0);
	}
	static Object walk1434_326(S5 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object x_1437 = p0;
		Object z_1438 = p1;
		Object g_1439 = at1391_322(e, x_1437, z_1438);
		double k_1440 = e.K0_146;
		if ((Rt.truthy(rt.get(g_1439, "deck")) && Rt.same(rt.at(rt.get(g_1439, "rmask"), k_1440), 9))) {
			for (It i1441 = rt.iter(rt.get(g_1439, "deck")); i1441.next(); ) {
				Object d_1442 = i1441.v;
				if (Rt.same(Rt.add(rt.at(d_1442, 0), Rt.box((rt.nat(d_1442, 1) * 16.0))), k_1440)) {
					return rt.at(d_1442, 2);
				}
			}
		}
		return rt.at(rt.get(g_1439, "ground"), k_1440);
	}
	static double pad1443_327(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object i_1446 = p0;
		Rt.drop(fresh395_122(e));
		return padY1116_65(e, i_1446);
	}
	static boolean plaza1447_327(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object i_1450 = p0;
		Rt.drop(fresh395_122(e));
		return Rt.same(rt.at(e.plotM_94, i_1450), 3);
	}
	static Object plot1451_328(S5 e, Object p0) {
		final Rt rt = e.rt;
		Object i_1454 = p0;
		Object r_1455 = face1396_323(e, i_1454);
		double x_1456 = ((Rt.n(i_1454) % (double) (e.W_25)) * 16.0);
		double z_1457 = ((double) ((Rt.i32((Rt.n(i_1454) / (double) (e.W_25))) | 0)) * 16.0);
		return Rt.ob(H1562, Rt.box(x_1456), Rt.box(z_1457), Rt.box(padY1116_65(e, i_1454)), r_1455, Rt.ob(H1563, Rt.box((x_1456 + (double) ((Rt.same(r_1455, 0) ? 14 : (Rt.same(r_1455, 2) ? 1 : 8))))), Rt.box((z_1457 + (double) ((Rt.same(r_1455, 1) ? 14 : (Rt.same(r_1455, 3) ? 1 : 8)))))), Rt.ob(H1564, Rt.box((x_1456 + (double) (2))), Rt.box((z_1457 + (double) (2))), Rt.box((x_1456 + (double) (13))), Rt.box((z_1457 + (double) (13)))));
	}
	static Object far1458_329(S5 e, Object p0) {
		final Rt rt = e.rt;
		S1460 s1460 = new S1460(e);
		Object i_1461 = p0;
		Rt.drop(fresh395_122(e));
		Object t_1462 = rt.at(rt.get(e.T_51, "type"), i_1461);
		s1460.n_1463 = Num.round(((h11099_29(e, (Rt.n(i_1461) % (double) (e.W_25)), (double) ((Rt.i32((Rt.n(i_1461) / (double) (e.W_25))) | 0)), 95.0) - 0.5) * 14.0));
		Object c_1464 = Rt.U;
		Object kind_1465 = "land";
		Object y_1466 = Rt.box(padY1116_65(e, i_1461));
		Object k_1467 = kindOf1085_21(e, i_1461);
		if (Rt.same(t_1462, 0)) {
			{
				c_1464 = Rt.arr(Rt.box(38), Rt.box(84), Rt.box(130));
				kind_1465 = "water";
				y_1466 = Rt.box(e.SEA_27);
			}
		} else {
			if (Rt.same(t_1462, 1)) {
				{
					c_1464 = Rt.arr(Rt.box(70), Rt.box(134), Rt.box(170));
					kind_1465 = "water";
					y_1466 = Rt.box(e.SEA_27);
				}
			} else {
				if (Rt.same(t_1462, 7)) {
					{
						c_1464 = Rt.arr(Rt.box(74), Rt.box(142), Rt.box(184));
						kind_1465 = "river";
						y_1466 = rt.at(e.RL_66, i_1461);
					}
				} else {
					if (Rt.truthy(k_1467)) {
						{
							c_1464 = rt.at(Rt.arr(Rt.box(0), Rt.arr(Rt.box(76), Rt.box(122), Rt.box(48)), Rt.arr(Rt.box(112), Rt.box(148), Rt.box(70)), Rt.arr(Rt.box(52), Rt.box(92), Rt.box(62)), Rt.arr(Rt.box(214), Rt.box(150), Rt.box(176)), Rt.arr(Rt.box(126), Rt.box(138), Rt.box(58)), Rt.arr(Rt.box(50), Rt.box(74), Rt.box(32))), k_1467);
							kind_1465 = "wood";
						}
					} else {
						c_1464 = rt.at(Rt.arr(Rt.box(0), Rt.box(0), Rt.arr(Rt.box(222), Rt.box(208), Rt.box(158)), Rt.arr(Rt.box(122), Rt.box(164), Rt.box(78)), Rt.arr(Rt.box(186), Rt.box(172), Rt.box(98)), Rt.arr(Rt.box(136), Rt.box(138), Rt.box(140)), Rt.arr(Rt.box(236), Rt.box(242), Rt.box(246))), t_1462);
					}
				}
			}
		}
		if ((Rt.truthy(rt.at(e.roadT_95, i_1461)) && !(Rt.truthy(rt.at(e.isRiver_69, i_1461))))) {
			{
				c_1464 = Rt.arr(Rt.box(150), Rt.box(128), Rt.box(92));
				kind_1465 = "road";
			}
		}
		return Rt.ob(H1565, y_1466, Rt.cat("#", e1474_332(s1460, rt.at(c_1464, 0)), e1474_332(s1460, rt.at(c_1464, 1)), e1474_332(s1460, rt.at(c_1464, 2))), kind_1465);
	}
	static Object e1474_332(S1460 e, Object p0) {
		final Rt rt = e.rt;
		final S5 u5 = e.up;
		Object v_1477 = p0;
		v_1477 = clamp1089_26(u5, Rt.add(v_1477, Rt.box(e.n_1463)), 0, 255.0);
		return Rt.cat(((Rt.n(v_1477) < 16.0) ? "0" : ""), rt.callM(v_1477, "toString", Rt.box(16)));
	}
}
