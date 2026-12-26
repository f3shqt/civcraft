// Made by mod/core/tools/aot.js from src/city/house.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_city_house {
	public static final String FROM = "src/city/house.js", HASH = "d62bc95cbdd73ca4";
	static final Shape H1360 = Rt.shape("oaklog", "sprucelog", "darklog", "birchlog", "acacialog", "sandstone", "stonebrick");
	static final Shape H1362 = Rt.shape("calm", "build", "sig", "facts", "spots", "look", "GENE", "why");
	static final Shape H1365 = Rt.shape("oak", "birch", "spruce", "cobble", "brick", "sandstone");
	static final Shape H1367 = Rt.shape("y", "f", "p", "k", "r", "x", "g", "j", "n", "c", "v", "w");
	static final Shape H1373 = Rt.shape("n");
	static final int R0 = Rt.slot();
	static final Shape H1390 = Rt.shape("gable", "hip", "steep", "gambrel", "low", "spire");
	static final Shape H1408 = Rt.shape("x", "z", "f", "o");
	static final Shape H1414 = Rt.shape("x", "y", "z", "t", "s", "r");
	static final Shape H1415 = Rt.shape("k", "x", "y", "z", "r");
	static final Shape H1419 = Rt.shape("floor", "door", "path", "smoke", "rooms", "spots");
	static final Shape H1420 = Rt.shape("x", "z", "ox", "oz", "f", "y");
	static final Shape H1423 = Rt.shape("x", "y", "z", "t", "s", "r", "c", "d", "i", "roof");
	static final Shape H1426 = Rt.shape("x", "z", "w", "d", "u", "e", "k");
	static final Shape H1428 = Rt.shape("r", "t", "n", "H", "top", "kind", "long");
	static final Shape H1432 = Rt.shape("x", "z", "base", "h", "o");
	static final Shape H1448 = Rt.shape("", "wood", "mine", "smith", "build", "heal", "trade", "priest", "teach", "guard", "harbour");
	static final Shape H1485 = Rt.shape("x", "z", "w", "d");
	static final Shape H1498 = Rt.shape("s", "h", "f");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; Object COL_4 = Rt.U; Object CREAM_5 = Rt.U; Object D36_6 = Rt.U; Object GENE_7 = Rt.U; Object looks_8 = Rt.U; Object look_9 = Rt.U; Object PLANK_10 = Rt.U; Object BOARD_11 = Rt.U; Object DR_12 = Rt.U; int HI_16; Object G_17 = Rt.U; Object used_18 = Rt.U; Object MARK_19 = Rt.U; Object QUE_20 = Rt.U; Object NB_21 = Rt.U; Object WALK_22 = Rt.U; Object WQ_23 = Rt.U; Object make_25 = Rt.U; Object sig_26 = Rt.U; Object memo_27 = Rt.U; int kept_28; Object facts_29 = Rt.U; Object House_30 = Rt.U; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S50 extends Frame { final S3 up; int r_52; Object f_53 = Rt.U; S50(S3 up) { super(up.rt); this.up = up; } }
	static final class S99 extends Frame { final S3 up; Object plot_100 = Rt.U; Object home_101 = Rt.U; Object now_102 = Rt.U; Object b_104 = Rt.U; Object h_105 = Rt.U; Object gy_106 = Rt.U; double yb_107; Object season_108 = Rt.U; Object year_109 = Rt.U; Object R_110 = Rt.U; Object lost_111 = Rt.U; Object spots_112 = Rt.U; Object rooms_120 = Rt.U; Object t0_123 = Rt.U; Object F0_124 = Rt.U; int poor_125; Object info_126 = Rt.U; Object hall_127 = Rt.U; double dx_128; int dz_129; Object ox_130 = Rt.U; Object oz_131 = Rt.U; Object log_132 = Rt.U; Object board_133 = Rt.U; Object prof_137 = Rt.U; Object roofs_138 = Rt.U; Object all_139 = Rt.U; Object tops_142 = Rt.U; Object sd_147 = Rt.U; double back_148; Object smoke_152 = Rt.U; Object fire_153 = Rt.U; Object path_160 = Rt.U; Object x0_162 = Rt.U; Object z0_163 = Rt.U; Object out_164 = Rt.U; S99(S3 up) { super(up.rt); this.up = up; } }
	static final class S259 extends Frame { final S99 up; Object o_260 = Rt.U; S259(S99 up) { super(up.rt); this.up = up; } }
	static final class S261 extends Frame { final S259 up; Object r_262 = Rt.U; Object H_265 = Rt.U; boolean shed_266; Object wallT_267 = Rt.U; S261(S259 up) { super(up.rt); this.up = up; } }
	static final class S281 extends Frame { final S261 up; int k_282; S281(S261 up) { super(up.rt); this.up = up; } }
	static final class S283 extends Frame { final S281 up; Object y0_284 = Rt.U; Object tt_285 = Rt.U; Object wt_286 = Rt.U; S283(S281 up) { super(up.rt); this.up = up; } }
	static final class S288 extends Frame { final S283 up; Object z_289 = Rt.U; S288(S283 up) { super(up.rt); this.up = up; } }
	static final class S290 extends Frame { final S288 up; Object x_291 = Rt.U; S290(S288 up) { super(up.rt); this.up = up; } }
	static final class S292 extends Frame { final S290 up; boolean ex_293; S292(S290 up) { super(up.rt); this.up = up; } }
	static final class S307 extends Frame { final S292 up; int qx_308; int qz_309; S307(S292 up) { super(up.rt); this.up = up; } }
	static final class S392 extends Frame { final S99 up; Object base_393 = Rt.U; S392(S99 up) { super(up.rt); this.up = up; } }
	static final class S405 extends Frame { final S392 up; Object S_406 = Rt.U; S405(S392 up) { super(up.rt); this.up = up; } }
	static final class S434 extends Frame { final S392 up; Object o_435 = Rt.U; S434(S392 up) { super(up.rt); this.up = up; } }
	static final class S459 extends Frame { final S434 up; double x_460; double z_461; S459(S434 up) { super(up.rt); this.up = up; } }
	static final class S507 extends Frame { final S99 up; Object o_508 = Rt.U; S507(S99 up) { super(up.rt); this.up = up; } }
	static final class S509 extends Frame { final S507 up; Object r_511 = Rt.U; Object t_512 = Rt.U; Object top_513 = Rt.U; Object X_516 = Rt.U; Object c_518 = Rt.U; Object H_519 = Rt.U; Object gt_520 = Rt.U; S509(S507 up) { super(up.rt); this.up = up; } }
	static final class S537 extends Frame { final S509 up; Object z_538 = Rt.U; S537(S509 up) { super(up.rt); this.up = up; } }
	static final class S539 extends Frame { final S537 up; Object x_540 = Rt.U; S539(S537 up) { super(up.rt); this.up = up; } }
	static final class S545 extends Frame { final S539 up; Object a_546 = Rt.U; Object c_547 = Rt.U; S545(S539 up) { super(up.rt); this.up = up; } }
	static final class S620 extends Frame { final S99 up; Object col_621 = Rt.U; Object alt_622 = Rt.U; Object keep_624 = Rt.U; Object ways_627 = Rt.U; Object conn_628 = Rt.U; double beds_637; int nb_638; Object TOOL_642 = Rt.U; Object sleep_643 = Rt.U; Object shop_644 = Rt.U; S620(S99 up) { super(up.rt); this.up = up; } }
	static final class S776 extends Frame { final S620 up; Object o_777 = Rt.U; S776(S620 up) { super(up.rt); this.up = up; } }
	static final class S778 extends Frame { final S776 up; Object last_779 = Rt.U; Object r_780 = Rt.U; Object H_781 = Rt.U; Object n_782 = Rt.U; Object up_783 = Rt.U; S778(S776 up) { super(up.rt); this.up = up; } }
	static final class S787 extends Frame { final S778 up; Object y0_788 = Rt.U; S787(S778 up) { super(up.rt); this.up = up; } }
	static final class S790 extends Frame { final S787 up; int e_791; S790(S787 up) { super(up.rt); this.up = up; } }
	static final class S806 extends Frame { final S790 up; Object c_807 = Rt.U; S806(S790 up) { super(up.rt); this.up = up; } }
	static final class S823 extends Frame { final S787 up; Object x_824 = Rt.U; Object z_825 = Rt.U; S823(S787 up) { super(up.rt); this.up = up; } }
	static final class S866 extends Frame { final S620 up; Object y_868 = Rt.U; Object t_869 = Rt.U; Object k_870 = Rt.U; S866(S620 up) { super(up.rt); this.up = up; } }
	static final class S880 extends Frame { final S620 up; Object o_881 = Rt.U; Object y_882 = Rt.U; S880(S620 up) { super(up.rt); this.up = up; } }
	static final class S924 extends Frame { final S620 up; Object o_925 = Rt.U; S924(S620 up) { super(up.rt); this.up = up; } }
	static final class S943 extends Frame { final S620 up; Object o_944 = Rt.U; Object cx_946 = Rt.U; Object cz_947 = Rt.U; S943(S620 up) { super(up.rt); this.up = up; } }
	static final class S979 extends Frame { final S99 up;  S979(S99 up) { super(up.rt); this.up = up; } }
	static final class S1069 extends Frame { final S979 up; Object o_1070 = Rt.U; S1069(S979 up) { super(up.rt); this.up = up; } }
	static final class S1146 extends Frame { final S99 up; Object age_1147 = Rt.U; Object n_1149 = Rt.U; S1146(S99 up) { super(up.rt); this.up = up; } }
	static final class S1222 extends Frame { final S99 up; Object o_1224 = Rt.U; Object r_1225 = Rt.U; Object C_1226 = Rt.U; S1222(S99 up) { super(up.rt); this.up = up; } }
	static final class S1237 extends Frame { final S1222 up; Object x_1238 = Rt.U; Object z_1239 = Rt.U; double f_1240; S1237(S1222 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			s3.make_25 = new Fn(s3, "make", 3, (f, n, a, b, c, r) -> make97_25((S3) f, a, b, c));
			s3.COL_4 = Rt.arr("#c8453b", "#3f73c4", "#e0a92f", "#7d4fb5", "#1f9486", "#d9742c", "#c25b93", "#5b6b3a");
			s3.CREAM_5 = "#f4efe4";
			s3.D36_6 = "0123456789abcdefghijklmnopqrstuvwxyz";
			s3.GENE_7 = Rt.arr(Rt.arr("frame", Rt.arr("oaklog", "sprucelog", "darklog", "birchlog", "acacialog", "sandstone", "stonebrick")), Rt.arr("wall", Rt.arr("oak", "spruce", "birch", "dark", "bluewood", "redwood", "plaster", "ochre", "terra", "cobble", "stone", "stonebrick", "brick", "mud", "sandstone")), Rt.arr("base", Rt.arr("cobble", "stone", "mossy", "sandstone", "mud", "brick")), Rt.arr("roof", Rt.arr("thatch", "sproof", "oakroof", "darkroof", "redtile", "slate", "turf", "mud", "sandstone", "acaroof", "claytile", "greentile", "blueroof", "copper2")), Rt.arr("shape", Rt.arr("gable", "steep", "hip", "gambrel", "low", "flat")), Rt.arr("beams", Rt.arr(Rt.box(0), Rt.box(2), Rt.box(3), Rt.box(4))), Rt.arr("eave", Rt.arr(Rt.box(0), Rt.box(1))), Rt.arr("win", Rt.arr("small", "tall", "wide", "pair")), Rt.arr("foot", Rt.arr(Rt.box(1), Rt.box(2))), Rt.arr("high", Rt.arr(Rt.box(3), Rt.box(4))), Rt.arr("col", Rt.arr(Rt.box(0), Rt.box(1), Rt.box(2), Rt.box(3), Rt.box(4), Rt.box(5), Rt.box(6), Rt.box(7))), Rt.arr("door", Rt.arr("oak", "spruce", "dark", "red", "blue")));
			s3.looks_8 = Rt.ob();
			s3.look_9 = new Fn(s3, "look", 1, (f, n, a, b, c, r) -> look31_12((S3) f, a));
			s3.PLANK_10 = Rt.ob(H1360, "oak", "spruce", "dark", "birch", "mud", "mud", "cobble");
			s3.BOARD_11 = Rt.ob(H1360, "oak", "spruce", "dark", "birch", "oak", "oak", "spruce");
			s3.DR_12 = Rt.arr(Rt.arr(Rt.box(1), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box(1)), Rt.arr(Rt.box((-1)), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box((-1))));
			s3.HI_16 = 72;
			s3.G_17 = rt.make("Array", Rt.box((256.0 * (double) (s3.HI_16))));
			{
				int i_83 = 0;
				for (; ((double) (i_83) < rt.nlen(s3.G_17)); Rt.drop((i_83++))) {
					Rt.drop(rt.put(s3.G_17, i_83, (Object) null));
				}
			}
			s3.used_18 = Rt.arr();
			s3.MARK_19 = rt.make("Uint8Array", Rt.box((256.0 * (double) (s3.HI_16))));
			s3.QUE_20 = rt.make("Int32Array", Rt.box((256.0 * (double) (s3.HI_16))));
			s3.NB_21 = Rt.arr();
			s3.WALK_22 = rt.make("Uint8Array", Rt.box(256));
			s3.WQ_23 = rt.make("Int32Array", Rt.box(256));
			{
				int e_85 = (-1);
				for (; ((double) (e_85) < 2.0); Rt.drop((e_85++))) {
					{
						int c_87 = (-1);
						for (; ((double) (c_87) < 2.0); Rt.drop((c_87++))) {
							{
								int a_89 = (-1);
								for (; ((double) (a_89) < 2.0); Rt.drop((a_89++))) {
									if ((((((a_89) != 0) || ((c_87) != 0)) || ((e_85) != 0)) && !(((((a_89) != 0) && ((c_87) != 0)) && ((e_85) != 0))))) {
										Rt.drop(rt.m_push(s3.NB_21, Rt.box(a_89), Rt.box(c_87), Rt.box(e_85), Rt.box((((double) (a_89) + ((double) (c_87) * 16.0)) + ((double) (e_85) * 256.0)))));
									}
								}
							}
						}
					}
				}
			}
			s3.sig_26 = new Fn(s3, "sig", 3, (f, n, a, b, c, r) -> sig1321_190((S3) f, a, b, c));
			s3.memo_27 = Rt.ob();
			s3.kept_28 = 0;
			s3.facts_29 = new Fn(s3, "facts", 3, (f, n, a, b, c, r) -> facts1330_192((S3) f, a, b, c));
			s3.House_30 = Rt.ob(H1362, Rt.box(false), s3.make_25, s3.sig_26, s3.facts_29, new Fn(s3, "spots", 3, (f, n, a, b, c, r) -> spots1341_193((S3) f, a, b, c)), s3.look_9, s3.GENE_7, new Fn(s3, "why", 2, (f, n, a, b, c, r) -> why1347_194((S3) f, a, b)));
			if (!Rt.is(rt.typeofGlob("module"), "undefined")) {
				Rt.drop(rt.set(rt.glob("module"), "exports", s3.House_30));
			} else {
				Rt.drop(rt.set(rt.glob("window"), "House", s3.House_30));
			}
		}
		return Rt.U;
	}
	static Object look31_12(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object s_34 = p0;
		Object o_35 = rt.at(e.looks_8, s_34);
		if (!(Rt.truthy(o_35))) {
			{
				o_35 = Rt.ob();
				{
					int i_38 = 0;
					for (; ((double) (i_38) < 12.0); Rt.drop((i_38++))) {
						{
							Object L_40 = rt.at(rt.at(e.GENE_7, i_38), 1);
							Object v_41 = rt.at(L_40, rt.m_indexOf(e.D36_6, rt.at(s_34, i_38)));
							Rt.drop(rt.put(o_35, rt.at(rt.at(e.GENE_7, i_38), 0), ((v_41 == Rt.U) ? rt.at(L_40, 0) : v_41)));
						}
					}
				}
				Rt.drop(rt.put(e.looks_8, s_34, o_35));
			}
		}
		return o_35;
	}
	static Object clamp42_14(S3 e, Object p0, int p1, int p2) {
		final Rt rt = e.rt;
		Object v_45 = p0;
		int a_46 = p1;
		int b_47 = p2;
		return ((Rt.n(v_45) < (double) (a_46)) ? Rt.box(a_46) : ((Rt.n(v_45) > (double) (b_47)) ? Rt.box(b_47) : v_45));
	}
	static Object rng48_15(S3 e, double p0) {
		final Rt rt = e.rt;
		S50 s50 = new S50(e);
		double seed_51 = p0;
		s50.r_52 = (Rt.i32(seed_51) | 0);
		s50.f_53 = new Fn(s50, "f", 0, (f, n, a, b, c, r) -> Rt.box(f54_15((S50) f)));
		Rt.drop(rt.set(s50.f_53, "i", new Fn(s50, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous58_15((S50) f, a)))));
		Rt.drop(rt.set(s50.f_53, "has", new Fn(s50, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous62_15((S50) f, a)))));
		return s50.f_53;
	}
	static double f54_15(S50 e) {
		final Rt rt = e.rt;
		e.r_52 = (Rt.i32(((double) (e.r_52) + (double) (1831565813))) | 0);
		int t_57 = ((e.r_52 ^ (e.r_52 >>> 15)) * (1 | e.r_52));
		t_57 = (Rt.i32(((double) (t_57) + (double) (((t_57 ^ (t_57 >>> 7)) * (61 | t_57))))) ^ t_57);
		return (Rt.u32((t_57 ^ (t_57 >>> 14)) >>> 0) / 4294967296.0);
	}
	static double anonymous58_15(S50 e, Object p0) {
		final Rt rt = e.rt;
		Object n_61 = p0;
		return Math.floor((f54_15(e) * Rt.n(n_61)));
	}
	static boolean anonymous62_15(S50 e, Object p0) {
		final Rt rt = e.rt;
		Object p_65 = p0;
		return (f54_15(e) < Rt.n(p_65));
	}
	static Object guess66_18(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1363 = Rt.U; Object t1364 = Rt.U; Object t1366 = Rt.U;
		Object b_69 = p0;
		Object side_70 = p1;
		Object q_71 = rng48_15(e, (Rt.nOr(rt.get(b_69, "id"), 1.0) * 389.0));
		Object z_72 = clamp42_14(e, (Rt.truthy((t1363 = rt.get(b_69, "z"))) ? t1363 : Rt.box(2)), 1, 4);
		Object w_73 = Rt.add(Rt.box(5), rt.callM(q_71, "i", z_72));
		Object d_74 = Rt.add(Rt.box(5), rt.callM(q_71, "i", z_72));
		Object f_75 = ((side_70 == Rt.U) ? (Rt.truthy((t1364 = rt.get(b_69, "r4"))) ? t1364 : Rt.box(0)) : side_70);
		Object x_76 = Rt.add(Rt.box(2), rt.callM(q_71, "i", Rt.box((13.0 - Rt.n(w_73)))));
		Object y_77 = Rt.add(Rt.box(2), rt.callM(q_71, "i", Rt.box((13.0 - Rt.n(d_74)))));
		Object W_78 = (Rt.truthy((t1366 = rt.at(Rt.ob(H1365, Rt.box(0), Rt.box(2), Rt.box(1), Rt.box(9), Rt.box(12), Rt.box(14)), rt.get(b_69, "m")))) ? t1366 : Rt.box(0));
		Object al_79 = Rt.add(Rt.box(1), rt.callM(q_71, "i", Rt.box(((Rt.truthy((Rt.n(f_75) % 2.0)) ? Rt.n(w_73) : Rt.n(d_74)) - 2.0))));
		Object s_80 = Rt.cat("0", rt.at(e.D36_6, W_78), "00", rt.at(e.D36_6, rt.callM(q_71, "i", Rt.box(3))), "20", rt.at(e.D36_6, rt.callM(q_71, "i", Rt.box(4))), "000", rt.at(e.D36_6, rt.callM(q_71, "i", Rt.box(5))));
		Object r_81 = Rt.arr(Rt.add(x_76, Rt.box((Rt.n(y_77) * 16.0))), Rt.add(w_73, Rt.box((Rt.n(d_74) * 16.0))), Rt.box(0), Rt.box(4), Rt.box(0));
		if ((Rt.n(z_72) > 2.0)) {
			Rt.drop(rt.m_push(r_81, Rt.box(0)));
		}
		return Rt.ob(H1367, rt.get(b_69, "y"), f_75, (Rt.truthy((Rt.n(f_75) % 2.0)) ? Rt.add(Rt.add(x_76, al_79), Rt.box(((Rt.same(f_75, 1) ? (Rt.n(Rt.add(y_77, d_74)) - 1.0) : Rt.n(y_77)) * 16.0))) : Rt.add((Rt.same(f_75, 0) ? Rt.box((Rt.n(Rt.add(x_76, w_73)) - 1.0)) : x_76), Rt.box((Rt.n(Rt.add(y_77, al_79)) * 16.0)))), Rt.arr(s_80), Rt.arr(r_81), "", "g", "", Rt.box(2), Rt.box(1), Rt.box(0), Rt.arr());
	}
	static int worn90_24(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object b_93 = p0;
		Object now_94 = p1;
		Object y_95 = p2;
		if ((Rt.truthy(rt.get(b_93, "f")) || !(Rt.truthy(rt.get(b_93, "e"))))) {
			return 0;
		}
		double n_96 = ((((Rt.truthy(now_94) && (Rt.n(rt.get(now_94, "m")) > 11.0)) ? Rt.n(rt.get(now_94, "m")) : (Rt.n(y_95) * 12.0)) - Rt.n(rt.get(b_93, "e"))) / 12.0);
		return ((n_96 > 6.0) ? 2 : ((n_96 > 2.0) ? 1 : 0));
	}
	static Object make97103_26(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1368 = Rt.U; Object t1369 = Rt.U; Object t1370 = Rt.U; Object t1371 = Rt.U; Object t1372 = Rt.U; Object t1374 = Rt.U; Object t1375 = Rt.U; double t1376 = 0; Object t1377 = Rt.U;
		for (It i166 = rt.iter(u3.used_18); i166.next(); ) {
			Object i_167 = i166.v;
			Rt.drop(rt.put(u3.G_17, i_167, (Object) null));
		}
		u3.used_18 = Rt.arr();
		e.b_104 = (Rt.truthy((t1368 = rt.get(e.plot_100, "b"))) ? t1368 : Rt.ob());
		e.h_105 = (Rt.truthy((t1369 = e.home_101)) ? t1369 : guess66_18(u3, e.b_104, rt.get(e.plot_100, "r")));
		e.gy_106 = rt.get(e.plot_100, "y");
		e.yb_107 = (Rt.n(e.gy_106) - 2.0);
		e.season_108 = (Rt.truthy(rt.get(u3.House_30, "calm")) ? Rt.box(1) : ((Rt.truthy(e.now_102) && (rt.get(e.now_102, "season") != Rt.U)) ? rt.get(e.now_102, "season") : Rt.box(((Rt.truthy(e.now_102) && (rt.get(e.now_102, "m") != Rt.U)) ? Math.floor(((Rt.n(rt.get(e.now_102, "m")) % 12.0) / 3.0)) : 1.0))));
		e.year_109 = (Rt.truthy((t1372 = (Rt.truthy((t1371 = (Rt.truthy((t1370 = e.now_102)) ? rt.get(e.now_102, "y") : t1370))) ? t1371 : rt.get(e.b_104, "y")))) ? t1372 : Rt.box(1));
		e.R_110 = rng48_15(u3, ((Rt.nOr(rt.get(e.b_104, "id"), 1.0) * 977.0) + (double) (5)));
		e.lost_111 = Rt.ob(H1373, Rt.box(0));
		e.spots_112 = Rt.arr();
		e.rooms_120 = rt.m_map(rt.get(e.h_105, "r"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous212_31((S99) f, a)));
		e.t0_123 = look31_12(u3, (Rt.truthy((t1374 = rt.at(rt.get(e.h_105, "k"), rt.at(rt.get(rt.at(e.rooms_120, 0), "k"), 0)))) ? t1374 : rt.at(rt.get(e.h_105, "k"), 0)));
		e.F0_124 = Rt.add(e.gy_106, Rt.box(((Rt.n(rt.get(e.t0_123, "foot")) > 1.0) ? 1 : 0)));
		e.poor_125 = (Rt.truthy(rt.get(e.b_104, "ruin")) ? 0 : worn90_24(u3, e.b_104, e.now_102, e.year_109));
		e.info_126 = rt.m_map(e.rooms_120, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous228_34((S99) f, a)));
		for (It i235 = rt.iter(e.info_126); i235.next(); ) {
			Object o_236 = i235.v;
			if (Rt.same(rt.get(rt.get(o_236, "r"), "u"), 4)) {
				{
					double m_238 = 0.0;
					for (It i239 = rt.iter(e.info_126); i239.next(); ) {
						Object q_240 = i239.v;
						if (!Rt.same(rt.get(rt.get(q_240, "r"), "u"), 4)) {
							m_238 = Math.max(m_238, Rt.n(rt.get(q_240, "top")));
						}
					}
					while (((Rt.n(rt.get(o_236, "top")) < (m_238 + (double) (3))) && (Rt.n(rt.get(o_236, "n")) < 6.0))) {
						{
							Rt.drop(rt.m_push(rt.get(rt.get(o_236, "r"), "k"), rt.at(rt.get(rt.get(o_236, "r"), "k"), 0)));
							Rt.drop(Rt.last(rt.set(t1375 = o_236, "n", Rt.box((t1376 = Rt.n(rt.get(t1375, "n"))) + 1)), t1376));
							Rt.drop(rt.set((t1377 = o_236), "top", Rt.add(rt.get(t1377, "top"), Rt.add(rt.get(o_236, "H"), Rt.box(1)))));
						}
					}
				}
			}
		}
		e.hall_127 = rt.at(e.info_126, 0);
		e.dx_128 = (Rt.n(rt.get(e.h_105, "p")) % 16.0);
		e.dz_129 = (Rt.i32(Rt.n(rt.get(e.h_105, "p"))) >> 4);
		e.ox_130 = Rt.add(Rt.box(e.dx_128), rt.at(rt.at(u3.DR_12, rt.get(e.h_105, "f")), 0));
		e.oz_131 = Rt.add(Rt.box(e.dz_129), rt.at(rt.at(u3.DR_12, rt.get(e.h_105, "f")), 1));
		e.log_132 = (Rt.truthy(rt.callM(rt.pattern(R0, "log", ""), "test", rt.get(e.t0_123, "frame"))) ? rt.get(e.t0_123, "frame") : "sprucelog");
		e.board_133 = rt.at(u3.BOARD_11, rt.get(e.t0_123, "frame"));
		return Rt.GO;
	}
	static Object make97287_43(S283 e) {
		final Rt rt = e.rt;
		final S261 u261 = e.up.up;
		final S99 u99 = e.up.up.up.up;
		final S259 u259 = e.up.up.up;
		final S281 u281 = e.up;
		double t1383 = 0; double t1384 = 0; boolean t1385 = false; Object t1386 = Rt.U; Object t1387 = Rt.U; Object t1388 = Rt.U; double t1389 = 0;
		{
			S288 s288 = new S288(e);
			s288.z_289 = rt.get(u261.r_262, "z");
			boolean g288 = false;
			for (; Rt.yes; ) {
				if (g288) {
					S288 k288 = new S288(s288.up);
					k288.z_289 = s288.z_289;
					s288 = k288;
					Rt.drop(Rt.last(s288.z_289 = Rt.box((t1383 = Rt.n(s288.z_289)) + 1), t1383));
				}
				g288 = true;
				if (!(Rt.lt(s288.z_289, Rt.add(rt.get(u261.r_262, "z"), rt.get(u261.r_262, "d"))))) break;
				{
					S290 s290 = new S290(s288);
					s290.x_291 = rt.get(u261.r_262, "x");
					boolean g290 = false;
					for (; Rt.yes; ) {
						if (g290) {
							S290 k290 = new S290(s290.up);
							k290.x_291 = s290.x_291;
							s290 = k290;
							Rt.drop(Rt.last(s290.x_291 = Rt.box((t1384 = Rt.n(s290.x_291)) + 1), t1384));
						}
						g290 = true;
						if (!(Rt.lt(s290.x_291, Rt.add(rt.get(u261.r_262, "x"), rt.get(u261.r_262, "w"))))) break;
						{
							S292 s292 = new S292(s290);
							s292.ex_293 = (Rt.same(s290.x_291, rt.get(u261.r_262, "x")) || Rt.same(s290.x_291, (Rt.n(Rt.add(rt.get(u261.r_262, "x"), rt.get(u261.r_262, "w"))) - 1.0)));
							boolean ez_294 = (Rt.same(s288.z_289, rt.get(u261.r_262, "z")) || Rt.same(s288.z_289, (Rt.n(Rt.add(rt.get(u261.r_262, "z"), rt.get(u261.r_262, "d"))) - 1.0)));
							if ((!(s292.ex_293) && !(ez_294))) {
								continue;
							}
							double along_295 = (s292.ex_293 ? (Rt.n(s288.z_289) - Rt.n(rt.get(u261.r_262, "z"))) : (Rt.n(s290.x_291) - Rt.n(rt.get(u261.r_262, "x"))));
							Object len_296 = (s292.ex_293 ? rt.get(u261.r_262, "d") : rt.get(u261.r_262, "w"));
							boolean corner_297 = (s292.ex_293 && ez_294);
							Object post_298 = ((t1385 = corner_297) ? Rt.box(t1385) : (Rt.truthy((t1388 = (Rt.truthy((t1387 = (Rt.truthy((t1386 = rt.get(e.tt_285, "beams"))) ? Rt.box(!Rt.same(rt.get(u261.r_262, "u"), 4)) : t1386))) ? Rt.box(((along_295 % Rt.n(rt.get(e.tt_285, "beams"))) == 0)) : t1387))) ? Rt.box((((Rt.n(len_296) - 1.0) - along_295) > 1.0)) : t1388));
							boolean join_299 = false;
							for (It i300 = rt.iter(u99.info_126); i300.next(); ) {
								Object q_301 = i300.v;
								if ((!Rt.same(q_301, u259.o_260) && onR222_32(u99, rt.get(q_301, "r"), s290.x_291, s288.z_289))) {
									join_299 = true;
								}
							}
							{
								int y_303 = 1;
								for (; ((double) (y_303) <= Rt.n(Rt.add(u261.H_265, Rt.box(1)))); Rt.drop((y_303++))) {
									{
										if ((join_299 && inside242_37(u99, u259.o_260, s290.x_291, s288.z_289, Rt.add(e.y0_284, Rt.box(y_303))))) {
											continue;
										}
										boolean beam_305 = Rt.same(y_303, Rt.add(u261.H_265, Rt.box(1)));
										Object m_306 = (Rt.truthy(post_298) ? rt.get(e.tt_285, "frame") : (beam_305 ? (Rt.truthy(rt.get(e.tt_285, "beams")) ? rt.get(e.tt_285, "frame") : e.wt_286) : ((((double) (y_303) <= (Rt.n(rt.get(e.tt_285, "foot")) - 1.0)) && (u281.k_282 == 0)) ? rt.get(e.tt_285, "base") : e.wt_286)));
										if (Rt.same(rt.get(u261.r_262, "u"), 4)) {
											m_306 = (corner_297 ? (Rt.is(rt.get(e.tt_285, "base"), "cobble") ? "stonebrick" : rt.get(e.tt_285, "base")) : u261.wallT_267);
										}
										if ((u261.shed_266 && corner_297)) {
											m_306 = rt.get(e.tt_285, "frame");
										}
										Rt.drop(put174_28(u99, s290.x_291, Rt.add(e.y0_284, Rt.box(y_303)), s288.z_289, m_306, Rt.U, Rt.U, Rt.U));
									}
								}
							}
							if ((!(Rt.truthy(post_298)) && !(join_299))) {
								{
									S307 s307 = new S307(s292);
									s307.qx_308 = (s292.ex_293 ? (Rt.same(s290.x_291, rt.get(u261.r_262, "x")) ? (-1) : 1) : 0);
									s307.qz_309 = (s292.ex_293 ? 0 : (Rt.same(s288.z_289, rt.get(u261.r_262, "z")) ? (-1) : 1));
									boolean near_310 = rt.m_some(u99.info_126, new Fn(s307, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous317_46((S307) f, a))));
									if (near_310) {
										continue;
									}
									if (u261.shed_266) {
										{
											if (((along_295 == (Rt.i32(Rt.n(len_296)) >> 1)) && !(s292.ex_293))) {
												{
													int y_330 = 1;
													for (; ((double) (y_330) <= 2.0); Rt.drop((y_330++))) {
														Rt.drop(hole321_47(s307, Rt.add(e.y0_284, Rt.box(y_330)), Rt.U));
													}
												}
											}
											continue;
										}
									}
									Object w_312 = rt.get(e.tt_285, "win");
									double a_313 = along_295;
									boolean hit_314 = (Rt.same(rt.get(u261.r_262, "u"), 4) ? (a_313 == 2) : ((Rt.is(w_312, "small") || Rt.is(w_312, "tall")) ? (((a_313 % 3.0) == 2) && (a_313 < (Rt.n(len_296) - 1.0))) : (Rt.is(w_312, "wide") ? (((a_313 > 1.0) && (a_313 < (Rt.n(len_296) - 2.0))) && ((a_313 % 4.0) != 0)) : (((a_313 % 4.0) == 2) || (((a_313 % 4.0) == 3) && (a_313 < (Rt.n(len_296) - 2.0)))))));
									if ((!(hit_314) || (((u281.k_282 == 0) && Rt.same(u261.r_262, rt.at(u99.rooms_120, 0))) && ((Math.abs((Rt.n(s290.x_291) - u99.dx_128)) + Math.abs((Rt.n(s288.z_289) - (double) (u99.dz_129)))) < 2.0)))) {
										continue;
									}
									Object lo_315 = Rt.add(e.y0_284, Rt.box((((Rt.n(u261.H_265) > 3.0) && !Rt.is(w_312, "tall")) ? 3 : 2)));
									Object hi_316 = ((Rt.is(w_312, "tall") || (Rt.n(u261.H_265) > 3.0)) ? Rt.add(lo_315, Rt.box(1)) : lo_315);
									{
										Object y_332 = lo_315;
										for (; (Rt.n(y_332) <= Math.min(Rt.n(hi_316), Rt.n(Rt.add(e.y0_284, u261.H_265)))); Rt.drop(Rt.last(y_332 = Rt.box((t1389 = Rt.n(y_332)) + 1), t1389))) {
											Rt.drop(hole321_47(s307, y_332, Rt.U));
										}
									}
									if ((((has204_30(u99, "b") && !Rt.is(w_312, "wide")) && !(Rt.truthy(rt.get(u99.b_104, "ruin")))) && !(Rt.truthy(get187_29(u99, Rt.add(s290.x_291, Rt.box(s307.qx_308)), Rt.box((Rt.n(lo_315) - 1.0)), Rt.add(s288.z_289, Rt.box(s307.qz_309))))))) {
										{
											Rt.drop(put174_28(u99, Rt.add(s290.x_291, Rt.box(s307.qx_308)), Rt.box((Rt.n(lo_315) - 1.0)), Rt.add(s288.z_289, Rt.box(s307.qz_309)), "spruce", "sl", Rt.box(1), Rt.U));
											if (((!(((u99.poor_125) != 0)) && (Rt.n(u99.season_108) < 3.0)) && !(Rt.truthy(get187_29(u99, Rt.add(s290.x_291, Rt.box(s307.qx_308)), lo_315, Rt.add(s288.z_289, Rt.box(s307.qz_309))))))) {
												Rt.drop(put174_28(u99, Rt.add(s290.x_291, Rt.box(s307.qx_308)), lo_315, Rt.add(s288.z_289, Rt.box(s307.qz_309)), (Rt.truthy(rt.m_has(u99.R_110, Rt.box(0.5))) ? "redflower" : "yelflower"), "x", Rt.U, Rt.U));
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
		return Rt.GO;
	}
	static Object make97136_39(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1378 = Rt.U; double t1379 = 0; double t1380 = 0; double t1381 = 0; Object t1382 = Rt.U;
		for (It i259 = rt.iter(e.info_126); i259.next(); ) {
			S259 s259 = new S259(e);
			Rt.drop((s259.o_260 = i259.v));
			{
				S261 s261 = new S261(s259);
				Object t_263 = Rt.U;
				Object n_264 = Rt.U;
				Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t1378 = s259.o_260), (s261.r_262 = rt.get(t1378, "r"))), (t_263 = rt.get(t1378, "t"))), (n_264 = rt.get(t1378, "n"))), (s261.H_265 = rt.get(t1378, "H"))), t1378));
				s261.shed_266 = (Rt.same(rt.get(s261.r_262, "u"), 2) || Rt.same(rt.get(s261.r_262, "u"), 3));
				s261.wallT_267 = ((Rt.is(rt.get(e.h_105, "j"), "smith") && Rt.same(rt.get(s261.r_262, "u"), 3)) ? "cobble" : (Rt.same(rt.get(s261.r_262, "u"), 4) ? rt.get(t_263, "base") : ((s261.shed_266 && (rt.m_indexOf(Rt.arr("plaster", "brick", "ochre", "stonebrick", "terra"), rt.get(t_263, "wall")) >= 0.0)) ? rt.at(u3.PLANK_10, rt.get(t_263, "frame")) : rt.get(t_263, "wall"))));
				Object fl_268 = (((Rt.n(rt.get(e.h_105, "c")) < 1.0) || s261.shed_266) ? (Rt.same(rt.get(s261.r_262, "u"), 2) ? "path" : rt.get(t_263, "base")) : e.board_133);
				{
					Object z_270 = rt.get(s261.r_262, "z");
					for (; Rt.lt(z_270, Rt.add(rt.get(s261.r_262, "z"), rt.get(s261.r_262, "d"))); Rt.drop(Rt.last(z_270 = Rt.box((t1379 = Rt.n(z_270)) + 1), t1379))) {
						{
							Object x_272 = rt.get(s261.r_262, "x");
							for (; Rt.lt(x_272, Rt.add(rt.get(s261.r_262, "x"), rt.get(s261.r_262, "w"))); Rt.drop(Rt.last(x_272 = Rt.box((t1380 = Rt.n(x_272)) + 1), t1380))) {
								{
									boolean core_274 = inR216_32(e, s261.r_262, x_272, z_270);
									{
										Object y_276 = e.gy_106;
										for (; Rt.le(y_276, e.F0_124); Rt.drop(Rt.last(y_276 = Rt.box((t1381 = Rt.n(y_276)) + 1), t1381))) {
											{
												Object g_278 = get187_29(e, x_272, y_276, z_270);
												if ((!(Rt.truthy(g_278)) || core_274)) {
													Rt.drop(put174_28(e, x_272, y_276, z_270, ((core_274 && Rt.same(y_276, e.F0_124)) ? fl_268 : rt.get(t_263, "base")), Rt.U, Rt.U, Rt.U));
												}
											}
										}
									}
									if (core_274) {
										{
											int k_280 = 1;
											for (; ((double) (k_280) < Rt.n(n_264)); Rt.drop((k_280++))) {
												Rt.drop(put174_28(e, x_272, Rt.add(e.F0_124, Rt.box(((double) (k_280) * Rt.n(Rt.add(s261.H_265, Rt.box(1)))))), z_270, e.board_133, Rt.U, Rt.U, Rt.U));
											}
										}
									}
								}
							}
						}
					}
				}
				{
					S281 s281 = new S281(s261);
					s281.k_282 = 0;
					for (; ((double) (s281.k_282) < Rt.n(n_264)); Rt.drop((s281.k_282++))) {
						{
							S283 s283 = new S283(s281);
							s283.y0_284 = Rt.add(e.F0_124, Rt.box(((double) (s281.k_282) * Rt.n(Rt.add(s261.H_265, Rt.box(1))))));
							s283.tt_285 = (((s281.k_282) != 0) ? look31_12(u3, (Rt.truthy((t1382 = rt.at(rt.get(e.h_105, "k"), rt.at(rt.get(s261.r_262, "k"), s281.k_282)))) ? t1382 : rt.at(rt.get(e.h_105, "k"), 0))) : t_263);
							s283.wt_286 = ((((s281.k_282) != 0) && !Rt.same(rt.get(s261.r_262, "u"), 4)) ? rt.get(s283.tt_285, "wall") : s261.wallT_267);
							make97287_43(s283);
						}
					}
				}
			}
		}
		e.prof_137 = Rt.ob(H1390, new Fn(e, "gable", 1, (f, n, a, b, c, r) -> gable334_55((S99) f, a)), new Fn(e, "hip", 1, (f, n, a, b, c, r) -> hip338_55((S99) f, a)), new Fn(e, "steep", 1, (f, n, a, b, c, r) -> Rt.box(steep342_55((S99) f, a))), new Fn(e, "gambrel", 1, (f, n, a, b, c, r) -> Rt.box(gambrel346_55((S99) f, a))), new Fn(e, "low", 1, (f, n, a, b, c, r) -> Rt.box(low350_55((S99) f, a))), new Fn(e, "spire", 1, (f, n, a, b, c, r) -> Rt.box(spire354_55((S99) f, a))));
		for (It i358 = rt.iter(e.info_126); i358.next(); ) {
			Object o_359 = i358.v;
			{
				Object r_361 = rt.get(o_359, "r");
				Object sh_362 = rt.get(rt.get(o_359, "t"), "shape");
				Rt.drop(rt.set(o_359, "kind", (Rt.same(rt.get(r_361, "u"), 4) ? (Rt.is(sh_362, "flat") ? "flat" : "spire") : (((Rt.same(rt.get(r_361, "u"), 2) || Rt.same(rt.get(r_361, "u"), 3)) && !Rt.is(sh_362, "flat")) ? (Rt.is(sh_362, "low") ? "low" : "gable") : sh_362))));
				Rt.drop(rt.set(o_359, "long", Rt.box((((Rt.same(rt.get(r_361, "u"), 4) || Rt.same(o_359, e.hall_127)) || (Rt.n(rt.get(r_361, "e")) > 3.0)) ? (Rt.same(rt.get(r_361, "w"), rt.get(r_361, "d")) ? ((Rt.n(rt.get(e.h_105, "f")) % 2.0) == 0) : Rt.gt(rt.get(r_361, "w"), rt.get(r_361, "d"))) : ((Math.min(Rt.n(rt.get(r_361, "w")), Rt.n(rt.get(r_361, "d"))) > 7.0) ? Rt.gt(rt.get(r_361, "w"), rt.get(r_361, "d")) : ((Rt.n(rt.get(r_361, "e")) % 2.0) == 0))))));
			}
		}
		e.roofs_138 = Rt.arr();
		{
			int i_364 = 0;
			for (; ((double) (i_364) < 256.0); Rt.drop((i_364++))) {
				Rt.drop(rt.m_push(e.roofs_138, (Object) null));
			}
		}
		e.all_139 = Rt.arr();
		e.tops_142 = Rt.arr();
		return Rt.GO;
	}
	static Object make97143_61(S99 e) {
		final Rt rt = e.rt;
		for (It i392 = rt.iter(e.tops_142); i392.next(); ) {
			S392 s392 = new S392(e);
			Rt.drop((s392.base_393 = i392.v));
			{
				Object A_395 = rt.m_filter(e.info_126, new Fn(s392, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous397_62((S392) f, a))));
				Object hips_396 = rt.m_filter(A_395, new Fn(s392, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous401_62((S392) f, a))));
				if (Rt.truthy(rt.len(hips_396))) {
					{
						S405 s405 = new S405(s392);
						s405.S_406 = Rt.arr();
						{
							int i_409 = 0;
							for (; ((double) (i_409) < 400.0); Rt.drop((i_409++))) {
								Rt.drop(rt.m_push(s405.S_406, (Object) null));
							}
						}
						for (It i410 = rt.iter(hips_396); i410.next(); ) {
							Object o_411 = i410.v;
							{
								double z_413 = (Rt.n(rt.get(rt.get(o_411, "r"), "z")) - 1.0);
								for (; (z_413 <= Rt.n(Rt.add(rt.get(rt.get(o_411, "r"), "z"), rt.get(rt.get(o_411, "r"), "d")))); Rt.drop((z_413++))) {
									{
										double x_415 = (Rt.n(rt.get(rt.get(o_411, "r"), "x")) - 1.0);
										for (; (x_415 <= Rt.n(Rt.add(rt.get(rt.get(o_411, "r"), "x"), rt.get(rt.get(o_411, "r"), "w")))); Rt.drop((x_415++))) {
											Rt.drop(rt.put(s405.S_406, ((x_415 + (double) (2)) + ((z_413 + (double) (2)) * 20.0)), o_411));
										}
									}
								}
							}
						}
						Object left_407 = Rt.arr();
						{
							int i_417 = 0;
							for (; ((double) (i_417) < 400.0); Rt.drop((i_417++))) {
								if (Rt.truthy(rt.at(s405.S_406, i_417))) {
									Rt.drop(rt.m_push(left_407, Rt.box(i_417)));
								}
							}
						}
						{
							int k_419 = 0;
							for (; (Rt.truthy(rt.len(left_407)) && ((double) (k_419) < 30.0)); Rt.drop((k_419++))) {
								{
									Object edge_421 = rt.m_filter(left_407, new Fn(s405, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous422_65((S405) f, a))));
									for (It i426 = rt.iter(edge_421); i426.next(); ) {
										Object i_427 = i426.v;
										Rt.drop(put2365_58(e, ((Rt.n(i_427) % 20.0) - 2.0), ((double) ((Rt.i32((Rt.n(i_427) / 20.0)) | 0)) - 2.0), s392.base_393, Rt.box(k_419), rt.at(s405.S_406, i_427)));
									}
									for (It i428 = rt.iter(edge_421); i428.next(); ) {
										Object i_429 = i428.v;
										Rt.drop(rt.put(s405.S_406, i_429, (Object) null));
									}
									left_407 = rt.m_filter(left_407, new Fn(s405, "anonymous", 1, (f, n, a, b, c, r) -> anonymous430_65((S405) f, a)));
								}
							}
						}
					}
				}
				for (It i434 = rt.iter(A_395); i434.next(); ) {
					S434 s434 = new S434(s392);
					Rt.drop((s434.o_435 = i434.v));
					if (!Rt.is(rt.get(s434.o_435, "kind"), "hip")) {
						{
							Object r_437 = rt.get(s434.o_435, "r");
							Object X_438 = rt.get(s434.o_435, "long");
							double a0_439 = ((Rt.truthy(X_438) ? Rt.n(rt.get(r_437, "z")) : Rt.n(rt.get(r_437, "x"))) - 1.0);
							Object a1_440 = (Rt.truthy(X_438) ? Rt.add(rt.get(r_437, "z"), rt.get(r_437, "d")) : Rt.add(rt.get(r_437, "x"), rt.get(r_437, "w")));
							int over_441 = ((Rt.is(rt.get(s434.o_435, "kind"), "spire") || Rt.truthy(rt.get(rt.get(s434.o_435, "t"), "eave"))) ? 1 : 0);
							double s0_442 = ((Rt.truthy(X_438) ? Rt.n(rt.get(r_437, "x")) : Rt.n(rt.get(r_437, "z"))) - (double) (over_441));
							double s1_443 = ((Rt.truthy(X_438) ? (Rt.n(Rt.add(rt.get(r_437, "x"), rt.get(r_437, "w"))) - 1.0) : (Rt.n(Rt.add(rt.get(r_437, "z"), rt.get(r_437, "d"))) - 1.0)) + (double) (over_441));
							double p0_444 = s0_442;
							double p1_445 = s1_443;
							Object P_446 = rt.at(e.prof_137, rt.get(s434.o_435, "kind"));
							for (It i447 = rt.iter(A_395); i447.next(); ) {
								Object q_448 = i447.v;
								if (((!Rt.same(q_448, s434.o_435) && !Rt.is(rt.get(q_448, "kind"), "spire")) && !Rt.is(rt.get(s434.o_435, "kind"), "spire"))) {
									{
										Object qa0_450 = (Rt.truthy(X_438) ? rt.get(rt.get(q_448, "r"), "z") : rt.get(rt.get(q_448, "r"), "x"));
										double qa1_451 = (Rt.n(Rt.add(qa0_450, (Rt.truthy(X_438) ? rt.get(rt.get(q_448, "r"), "d") : rt.get(rt.get(q_448, "r"), "w")))) - 1.0);
										Object qs0_452 = (Rt.truthy(X_438) ? rt.get(rt.get(q_448, "r"), "x") : rt.get(rt.get(q_448, "r"), "z"));
										double qs1_453 = (Rt.n(Rt.add(qs0_452, (Rt.truthy(X_438) ? rt.get(rt.get(q_448, "r"), "w") : rt.get(rt.get(q_448, "r"), "d")))) - 1.0);
										double mid_454 = (Rt.n(Rt.add(qs0_452, Rt.box(qs1_453))) / 2.0);
										if (((qa1_451 < (a0_439 + (double) (1))) || (Rt.n(qa0_450) > (Rt.n(a1_440) - 1.0)))) {
											continue;
										}
										if (((qs1_453 < ((p0_444 + (double) (over_441)) + (double) (2))) && (qs1_453 >= (p0_444 - 2.0)))) {
											s0_442 = Math.min(s0_442, Math.ceil(mid_454));
										}
										if (((Rt.n(qs0_452) > ((p1_445 - (double) (over_441)) - 2.0)) && (Rt.n(qs0_452) <= (p1_445 + (double) (2))))) {
											s1_443 = Math.max(s1_443, Math.floor(mid_454));
										}
									}
								}
							}
							{
								double sx_456 = s0_442;
								for (; (sx_456 <= s1_443); Rt.drop((sx_456++))) {
									{
										double a_458 = a0_439;
										for (; (a_458 <= Rt.n(a1_440)); Rt.drop((a_458++))) {
											{
												S459 s459 = new S459(s434);
												s459.x_460 = (Rt.truthy(X_438) ? sx_456 : a_458);
												s459.z_461 = (Rt.truthy(X_438) ? a_458 : sx_456);
												double k_462 = Math.min((a_458 - a0_439), (Rt.n(a1_440) - a_458));
												if (Rt.is(rt.get(s434.o_435, "kind"), "spire")) {
													k_462 = Num.min(k_462, (sx_456 - s0_442), (s1_443 - sx_456));
												}
												if (((((sx_456 < p0_444) || (sx_456 > p1_445)) && (Rt.n(HT381_59(e, Rt.box(s459.x_460), Rt.box(s459.z_461), s392.base_393)) < 0.0)) && !(rt.m_some(A_395, new Fn(s459, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous463_68((S459) f, a))))))) {
													continue;
												}
												Rt.drop(put2365_58(e, s459.x_460, s459.z_461, s392.base_393, rt.call(P_446, Rt.box(k_462)), s434.o_435));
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
		return Rt.GO;
	}
	static Object make97510_80(S509 e) {
		final Rt rt = e.rt;
		final S507 u507 = e.up;
		final S3 u3 = e.up.up.up;
		final S99 u99 = e.up.up;
		Object t1392 = Rt.U; double t1393 = 0; double t1394 = 0;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t1392 = u507.o_508), (e.r_511 = rt.get(t1392, "r"))), (e.t_512 = rt.get(t1392, "t"))), (e.top_513 = rt.get(t1392, "top"))), t1392));
		Object m_514 = rt.get(e.t_512, "roof");
		if (Rt.is(rt.get(u507.o_508, "kind"), "flat")) {
			{
				boolean tw_531 = Rt.same(rt.get(e.r_511, "u"), 4);
				{
					S537 s537 = new S537(e);
					s537.z_538 = rt.get(e.r_511, "z");
					boolean g537 = false;
					for (; Rt.yes; ) {
						if (g537) {
							S537 k537 = new S537(s537.up);
							k537.z_538 = s537.z_538;
							s537 = k537;
							Rt.drop(Rt.last(s537.z_538 = Rt.box((t1393 = Rt.n(s537.z_538)) + 1), t1393));
						}
						g537 = true;
						if (!(Rt.lt(s537.z_538, Rt.add(rt.get(e.r_511, "z"), rt.get(e.r_511, "d"))))) break;
						{
							S539 s539 = new S539(s537);
							s539.x_540 = rt.get(e.r_511, "x");
							boolean g539 = false;
							for (; Rt.yes; ) {
								if (g539) {
									S539 k539 = new S539(s539.up);
									k539.x_540 = s539.x_540;
									s539 = k539;
									Rt.drop(Rt.last(s539.x_540 = Rt.box((t1394 = Rt.n(s539.x_540)) + 1), t1394));
								}
								g539 = true;
								if (!(Rt.lt(s539.x_540, Rt.add(rt.get(e.r_511, "x"), rt.get(e.r_511, "w"))))) break;
								{
									if (!(free522_80(e, s539.x_540, Rt.add(e.top_513, Rt.box(1)), s537.z_538))) {
										continue;
									}
									boolean ed_542 = rt.m_some(u3.DR_12, new Fn(s539, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous543_81((S539) f, a))));
									Rt.drop(mark533_81(e, put174_28(u99, s539.x_540, e.top_513, s537.z_538, (Rt.is(m_514, "redtile") ? "mud" : m_514), Rt.U, Rt.U, Rt.U)));
									if (ed_542) {
										Rt.drop(mark533_81(e, put174_28(u99, s539.x_540, Rt.add(e.top_513, Rt.box(1)), s537.z_538, m_514, ((tw_531 && Rt.truthy((Rt.n(Rt.add(s539.x_540, s537.z_538)) % 2.0))) ? "sl" : (Rt.truthy(rt.get(e.t_512, "beams")) ? "" : "sl")), Rt.U, Rt.U)));
									}
								}
							}
						}
					}
				}
				if (((((!(tw_531) && (Rt.n(rt.get(e.r_511, "w")) > 5.0)) && (has204_30(u99, "n") || has204_30(u99, "p"))) && free522_80(e, Rt.add(rt.get(e.r_511, "x"), Rt.box(2)), Rt.add(e.top_513, Rt.box(1)), Rt.add(rt.get(e.r_511, "z"), Rt.box(2)))) && !(Rt.truthy(rt.get(u99.b_104, "ruin"))))) {
					{
						Rt.drop(put174_28(u99, Rt.add(rt.get(e.r_511, "x"), Rt.box(2)), Rt.add(e.top_513, Rt.box(1)), Rt.add(rt.get(e.r_511, "z"), Rt.box(2)), "wool", "sl", Rt.box(0), rt.at(u3.COL_4, rt.get(e.t_512, "col"))));
						Rt.drop(put174_28(u99, Rt.add(rt.get(e.r_511, "x"), Rt.box(3)), Rt.add(e.top_513, Rt.box(1)), Rt.add(rt.get(e.r_511, "z"), Rt.box(2)), "wool", "sl", Rt.box(0), rt.at(u3.COL_4, rt.get(e.t_512, "col"))));
					}
				}
				if ((Rt.truthy(rt.get(e.t_512, "beams")) && !(tw_531))) {
					{
						double a_554 = 1.0;
						for (; (a_554 < ((Rt.ge(rt.get(e.r_511, "w"), rt.get(e.r_511, "d")) ? Rt.n(rt.get(e.r_511, "w")) : Rt.n(rt.get(e.r_511, "d"))) - 1.0)); Rt.drop((a_554 = (a_554 + (double) (2))))) {
							{
								int s_556 = 0;
								for (; ((double) (s_556) < 2.0); Rt.drop((s_556++))) {
									{
										boolean lg_558 = Rt.ge(rt.get(e.r_511, "w"), rt.get(e.r_511, "d"));
										Object x_559 = (lg_558 ? Rt.add(rt.get(e.r_511, "x"), Rt.box(a_554)) : (((s_556) != 0) ? Rt.add(rt.get(e.r_511, "x"), rt.get(e.r_511, "w")) : Rt.box((Rt.n(rt.get(e.r_511, "x")) - 1.0))));
										Object z_560 = (lg_558 ? (((s_556) != 0) ? Rt.add(rt.get(e.r_511, "z"), rt.get(e.r_511, "d")) : Rt.box((Rt.n(rt.get(e.r_511, "z")) - 1.0))) : Rt.add(rt.get(e.r_511, "z"), Rt.box(a_554)));
										if ((!(within251_37(u99, x_559, z_560, e.top_513)) && !(Rt.truthy(get187_29(u99, x_559, Rt.box((Rt.n(e.top_513) - 1.0)), z_560))))) {
											Rt.drop(put174_28(u99, x_559, Rt.box((Rt.n(e.top_513) - 1.0)), z_560, rt.get(e.t_512, "frame"), "sl", Rt.box(1), Rt.U));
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
		if ((Rt.is(rt.get(u507.o_508, "kind"), "hip") || Rt.is(rt.get(u507.o_508, "kind"), "spire"))) {
			return Rt.NEXT;
		}
		e.X_516 = rt.get(u507.o_508, "long");
		Object span_517 = (Rt.truthy(e.X_516) ? rt.get(e.r_511, "d") : rt.get(e.r_511, "w"));
		e.c_518 = Rt.add((Rt.truthy(e.X_516) ? rt.get(e.r_511, "z") : rt.get(e.r_511, "x")), Rt.box(((Rt.n(span_517) - 1.0) / 2.0)));
		e.H_519 = rt.callE(u99.prof_137, rt.get(u507.o_508, "kind"), Rt.many(Rt.box((Rt.i32((Rt.n(Rt.add(span_517, Rt.box(1))) / 2.0)) | 0))));
		e.gt_520 = gableT502_78(u99, u507.o_508);
		return Rt.GO;
	}
	static Object make97521_85(S509 e) {
		final Rt rt = e.rt;
		final S99 u99 = e.up.up;
		double t1395 = 0; double t1396 = 0;
		{
			int s_562 = 0;
			for (; ((double) (s_562) < 2.0); Rt.drop((s_562++))) {
				{
					Object e_564 = (Rt.truthy(e.X_516) ? (((s_562) != 0) ? Rt.box((Rt.n(Rt.add(rt.get(e.r_511, "x"), rt.get(e.r_511, "w"))) - 1.0)) : rt.get(e.r_511, "x")) : (((s_562) != 0) ? Rt.box((Rt.n(Rt.add(rt.get(e.r_511, "z"), rt.get(e.r_511, "d"))) - 1.0)) : rt.get(e.r_511, "z")));
					{
						Object a_566 = (Rt.truthy(e.X_516) ? rt.get(e.r_511, "z") : rt.get(e.r_511, "x"));
						for (; Rt.lt(a_566, (Rt.truthy(e.X_516) ? Rt.add(rt.get(e.r_511, "z"), rt.get(e.r_511, "d")) : Rt.add(rt.get(e.r_511, "x"), rt.get(e.r_511, "w")))); Rt.drop(Rt.last(a_566 = Rt.box((t1395 = Rt.n(a_566)) + 1), t1395))) {
							{
								Object x_568 = (Rt.truthy(e.X_516) ? e_564 : a_566);
								Object z_569 = (Rt.truthy(e.X_516) ? a_566 : e_564);
								Object hh_570 = HT381_59(u99, x_568, z_569, e.top_513);
								if (!(free522_80(e, x_568, Rt.add(e.top_513, Rt.box(1)), z_569))) {
									continue;
								}
								{
									Object y_572 = Rt.add(e.top_513, Rt.box(1));
									for (; Rt.lt(y_572, Rt.add(e.top_513, hh_570)); Rt.drop(Rt.last(y_572 = Rt.box((t1396 = Rt.n(y_572)) + 1), t1396))) {
										{
											if (Rt.truthy(get187_29(u99, x_568, y_572, z_569))) {
												continue;
											}
											boolean mid_574 = (Math.abs((Rt.n(a_566) - Rt.n(e.c_518))) < 1.0);
											boolean win_575 = (((mid_574 && (Rt.n(e.H_519) > 4.0)) && Rt.same(y_572, Rt.add(e.top_513, Rt.box(2)))) && (Math.abs((Rt.n(a_566) - Rt.n(e.c_518))) < 0.6));
											if (win_575) {
												{
													if (own208_30(u99, "g")) {
														Rt.drop(put174_28(u99, x_568, y_572, z_569, "glass", "pl", Rt.box((Rt.truthy(e.X_516) ? 1 : 0)), Rt.U));
													} else {
														Rt.drop(put174_28(u99, x_568, y_572, z_569, u99.log_132, "fe", Rt.U, Rt.U));
													}
												}
											} else {
												Rt.drop(put174_28(u99, x_568, y_572, z_569, ((mid_574 && Rt.truthy(rt.get(e.t_512, "beams"))) ? rt.get(e.t_512, "frame") : e.gt_520), Rt.U, Rt.U, Rt.U));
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
		return Rt.GO;
	}
	static Object make97144_70(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1391 = Rt.U; double t1397 = 0;
		for (It i479 = rt.iter(e.all_139); i479.next(); ) {
			Object x_480 = Rt.U;
			Object z_481 = Rt.U;
			Object base_482 = Rt.U;
			Object hh_483 = Rt.U;
			Object o_484 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t1391 = i479.v), (x_480 = rt.get(t1391, "x"))), (z_481 = rt.get(t1391, "z"))), (base_482 = rt.get(t1391, "base"))), (hh_483 = rt.get(t1391, "h"))), (o_484 = rt.get(t1391, "o"))), t1391));
			{
				Object m_486 = rt.get(rt.get(o_484, "t"), "roof");
				Object y_487 = Rt.add(base_482, Rt.box(Math.floor(Rt.n(hh_483))));
				Object n_488 = Rt.arr(HT381_59(e, Rt.add(x_480, Rt.box(1)), z_481, base_482), HT381_59(e, x_480, Rt.add(z_481, Rt.box(1)), base_482), HT381_59(e, Rt.box((Rt.n(x_480) - 1.0)), z_481, base_482), HT381_59(e, x_480, Rt.box((Rt.n(z_481) - 1.0)), base_482));
				Object up_489 = Rt.arr();
				double rise_490 = 0.0;
				Object low_491 = hh_483;
				{
					int i_493 = 0;
					for (; ((double) (i_493) < 4.0); Rt.drop((i_493++))) {
						{
							if (Rt.gt(rt.at(n_488, i_493), hh_483)) {
								{
									Rt.drop(rt.m_push(up_489, Rt.box(i_493)));
									rise_490 = Math.max(rise_490, (rt.nat(n_488, i_493) - Rt.n(hh_483)));
								}
							}
							low_491 = Rt.box(Math.min(Rt.n(low_491), ((rt.nat(n_488, i_493) < 0.0) ? Rt.n(hh_483) : rt.nat(n_488, i_493))));
						}
					}
				}
				if (((Rt.is(rt.get(o_484, "kind"), "low") || Rt.truthy((Rt.n(hh_483) % 1.0))) || (Rt.truthy(rise_490) && (rise_490 < 1.0)))) {
					Rt.drop(lay467_70(e, x_480, y_487, z_481, m_486, "sl", Rt.box((Rt.truthy((Rt.n(hh_483) % 1.0)) ? 1 : 0)), o_484));
				} else {
					if (Rt.same(rt.len(up_489), 1)) {
						Rt.drop(lay467_70(e, x_480, y_487, z_481, m_486, "st", rt.at(up_489, 0), o_484));
					} else {
						if ((Rt.same(rt.len(up_489), 2) && Rt.truthy(((rt.nat(up_489, 1) - rt.nat(up_489, 0)) % 2.0)))) {
							Rt.drop(lay467_70(e, x_480, y_487, z_481, m_486, "si", ((Rt.same(rt.at(up_489, 0), 0) && Rt.same(rt.at(up_489, 1), 3)) ? Rt.box(3) : rt.at(up_489, 0)), o_484));
						} else {
							if (Rt.truthy(rt.len(up_489))) {
								Rt.drop(lay467_70(e, x_480, y_487, z_481, m_486, "", Rt.box(0), o_484));
							} else {
								{
									Object c_497 = Rt.arr();
									{
										int i_499 = 0;
										for (; ((double) (i_499) < 4.0); Rt.drop((i_499++))) {
											if (Rt.gt(HT381_59(e, Rt.add(Rt.add(x_480, rt.at(rt.at(u3.DR_12, i_499), 0)), rt.at(rt.at(u3.DR_12, (((double) (i_499) + (double) (1)) % 4.0)), 0)), Rt.add(Rt.add(z_481, rt.at(rt.at(u3.DR_12, i_499), 1)), rt.at(rt.at(u3.DR_12, (((double) (i_499) + (double) (1)) % 4.0)), 1)), base_482), hh_483)) {
												Rt.drop(rt.m_push(c_497, Rt.box(i_499)));
											}
										}
									}
									if (Rt.same(rt.len(c_497), 1)) {
										Rt.drop(lay467_70(e, x_480, y_487, z_481, m_486, "so", rt.at(c_497, 0), o_484));
									} else {
										if (Rt.truthy(rt.len(c_497))) {
											Rt.drop(lay467_70(e, x_480, y_487, z_481, m_486, "", Rt.box(0), o_484));
										} else {
											Rt.drop(lay467_70(e, x_480, y_487, z_481, m_486, "sl", Rt.box(0), o_484));
										}
									}
								}
							}
						}
					}
				}
				{
					double q_501 = (Math.floor(Rt.n(low_491)) + (double) (1));
					for (; (q_501 < Math.floor(Rt.n(hh_483))); Rt.drop((q_501++))) {
						Rt.drop(lay467_70(e, x_480, Rt.add(base_482, Rt.box(q_501)), z_481, m_486, "", Rt.box(0), o_484));
					}
				}
			}
		}
		for (It i507 = rt.iter(e.info_126); i507.next(); ) {
			S507 s507 = new S507(e);
			Rt.drop((s507.o_508 = i507.v));
			{
				S509 s509 = new S509(s507);
				Object q510 = make97510_80(s509);
				if (q510 == Rt.NEXT) continue;
				make97521_85(s509);
			}
		}
		for (It i577 = rt.iter(e.info_126); i577.next(); ) {
			Object o_578 = i577.v;
			if (Rt.is(rt.get(o_578, "kind"), "spire")) {
				{
					Object x_580 = Rt.add(rt.get(rt.get(o_578, "r"), "x"), Rt.box(2));
					Object z_581 = Rt.add(rt.get(rt.get(o_578, "r"), "z"), Rt.box(2));
					Object y_582 = Rt.add(rt.get(o_578, "top"), Rt.box(12));
					while ((Rt.gt(y_582, rt.get(o_578, "top")) && !(Rt.truthy(get187_29(e, x_580, y_582, z_581))))) {
						Rt.drop(Rt.last(y_582 = Rt.box((t1397 = Rt.n(y_582)) - 1), t1397));
					}
					Rt.drop(put174_28(e, x_580, Rt.add(y_582, Rt.box(1)), z_581, rt.get(rt.get(o_578, "t"), "frame"), "fe", Rt.U, Rt.U));
				}
			}
		}
		e.sd_147 = Rt.arr(rt.at(rt.at(u3.DR_12, rt.get(e.h_105, "f")), 1), rt.at(rt.at(u3.DR_12, rt.get(e.h_105, "f")), 0));
		e.back_148 = (Rt.n(Rt.add(rt.get(e.h_105, "f"), Rt.box(2))) % 4.0);
		return Rt.GO;
	}
	static Object make97149_89(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		double t1398 = 0;
		{
			int y_584 = 0;
			for (; ((double) (y_584) < 2.0); Rt.drop((y_584++))) {
				Rt.drop(rt.set(put174_28(e, Rt.box(e.dx_128), Rt.add(Rt.add(e.F0_124, Rt.box(1)), Rt.box(y_584)), Rt.box(e.dz_129), "door", "do", rt.get(e.h_105, "f"), Rt.U), "d", rt.get(e.t0_123, "door")));
			}
		}
		{
			Object y_586 = Rt.add(e.F0_124, Rt.box(1));
			for (; Rt.lt(y_586, Rt.add(e.F0_124, Rt.box(3))); Rt.drop(Rt.last(y_586 = Rt.box((t1398 = Rt.n(y_586)) + 1), t1398))) {
				Rt.drop(del193_29(e, e.ox_130, y_586, e.oz_131));
			}
		}
		if (Rt.gt(e.F0_124, e.gy_106)) {
			Rt.drop(put174_28(e, e.ox_130, e.F0_124, e.oz_131, rt.get(e.t0_123, "base"), "st", Rt.box(e.back_148), Rt.U));
		} else {
			Rt.drop(put174_28(e, e.ox_130, e.F0_124, e.oz_131, rt.get(e.t0_123, "base"), Rt.U, Rt.U, Rt.U));
		}
		if (has204_30(e, "p")) {
			{
				int s_594 = (-1);
				for (; ((double) (s_594) < 2.0); Rt.drop((s_594++))) {
					{
						Object x_596 = Rt.add(e.ox_130, Rt.box((rt.nat(e.sd_147, 0) * (double) (s_594))));
						Object z_597 = Rt.add(e.oz_131, Rt.box((rt.nat(e.sd_147, 1) * (double) (s_594))));
						if (within251_37(e, x_596, z_597, Rt.add(e.F0_124, Rt.box(1)))) {
							continue;
						}
						if (clearF587_91(e, x_596, Rt.add(e.F0_124, Rt.box(3)), z_597)) {
							Rt.drop(put174_28(e, x_596, Rt.add(e.F0_124, Rt.box(3)), z_597, (Rt.is(rt.get(e.t0_123, "roof"), "turf") ? "spruce" : rt.get(e.t0_123, "roof")), "st", Rt.box(e.back_148), Rt.U));
						}
						if ((((s_594) != 0) && !(Rt.truthy(get187_29(e, x_596, Rt.add(e.F0_124, Rt.box(1)), z_597))))) {
							{
								Rt.drop(put174_28(e, x_596, Rt.add(e.F0_124, Rt.box(1)), z_597, rt.get(e.t0_123, "frame"), "fe", Rt.U, Rt.U));
								if (!(Rt.truthy(get187_29(e, x_596, Rt.add(e.F0_124, Rt.box(2)), z_597)))) {
									Rt.drop(put174_28(e, x_596, Rt.add(e.F0_124, Rt.box(2)), z_597, rt.get(e.t0_123, "frame"), "fe", Rt.U, Rt.U));
								}
								if (!(Rt.truthy(get187_29(e, x_596, e.F0_124, z_597)))) {
									{
										Rt.drop(put174_28(e, x_596, e.F0_124, z_597, e.board_133, Rt.U, Rt.U, Rt.U));
									}
								}
							}
						}
					}
				}
			}
		}
		if (has204_30(e, "a")) {
			{
				int s_601 = (-2);
				for (; ((double) (s_601) < 3.0); Rt.drop((s_601++))) {
					{
						Object x_603 = Rt.add(e.ox_130, Rt.box((rt.nat(e.sd_147, 0) * (double) (s_601))));
						Object z_604 = Rt.add(e.oz_131, Rt.box((rt.nat(e.sd_147, 1) * (double) (s_601))));
						if (((clearF587_91(e, x_603, Rt.add(e.F0_124, Rt.box(3)), z_604) && !(within251_37(e, x_603, z_604, Rt.add(e.F0_124, Rt.box(3))))) && within251_37(e, Rt.box((Rt.n(x_603) - rt.nat(rt.at(u3.DR_12, rt.get(e.h_105, "f")), 0))), Rt.box((Rt.n(z_604) - rt.nat(rt.at(u3.DR_12, rt.get(e.h_105, "f")), 1))), Rt.add(e.F0_124, Rt.box(3))))) {
							Rt.drop(put174_28(e, x_603, Rt.add(e.F0_124, Rt.box(3)), z_604, "wool", "sl", Rt.box(1), (Rt.truthy(((double) (s_601) % 2.0)) ? u3.CREAM_5 : rt.at(u3.COL_4, rt.get(e.t0_123, "col")))));
						}
						if ((((Rt.is(rt.get(e.h_105, "j"), "trade") && ((s_601 == 2) || (s_601 == (-2)))) && clearF587_91(e, x_603, Rt.add(e.F0_124, Rt.box(1)), z_604)) && within251_37(e, Rt.box((Rt.n(x_603) - rt.nat(rt.at(u3.DR_12, rt.get(e.h_105, "f")), 0))), Rt.box((Rt.n(z_604) - rt.nat(rt.at(u3.DR_12, rt.get(e.h_105, "f")), 1))), Rt.add(e.F0_124, Rt.box(1))))) {
							{
								Rt.drop(put174_28(e, x_603, Rt.add(e.gy_106, Rt.box(1)), z_604, "barrel", Rt.U, Rt.U, Rt.U));
							}
						}
					}
				}
			}
		}
		{
			int s_607 = 1;
			if (!(within251_37(e, Rt.add(Rt.box(e.dx_128), rt.at(e.sd_147, 0)), Rt.add(Rt.box(e.dz_129), rt.at(e.sd_147, 1)), Rt.add(e.F0_124, Rt.box(1))))) {
				s_607 = (-1);
			}
			Object x_608 = Rt.add(e.ox_130, Rt.box((rt.nat(e.sd_147, 0) * (double) (s_607))));
			Object z_609 = Rt.add(e.oz_131, Rt.box((rt.nat(e.sd_147, 1) * (double) (s_607))));
			Object q_610 = get187_29(e, x_608, Rt.add(e.F0_124, Rt.box(3)), z_609);
			if (((Rt.truthy(q_610) || !(Rt.truthy(get187_29(e, x_608, Rt.add(e.F0_124, Rt.box(2)), z_609)))) && !(within251_37(e, x_608, z_609, Rt.add(e.F0_124, Rt.box(2)))))) {
				{
					if (!(Rt.truthy(q_610))) {
						Rt.drop(put174_28(e, x_608, Rt.add(e.F0_124, Rt.box(3)), z_609, rt.get(e.t0_123, "frame"), "fe", Rt.U, Rt.U));
					}
					if (!(Rt.truthy(get187_29(e, x_608, Rt.add(e.F0_124, Rt.box(2)), z_609)))) {
						Rt.drop(put174_28(e, x_608, Rt.add(e.F0_124, Rt.box(2)), z_609, "lantern", "la", Rt.U, Rt.U));
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object make97151_95(S99 e) {
		final Rt rt = e.rt;
		Object t1399 = Rt.U; Object t1400 = Rt.U;
		if (has204_30(e, "l")) {
			{
				Object r_613 = rt.at(e.rooms_120, 0);
				for (It i614 = rt.iter(Rt.arr(Rt.arr(Rt.box((Rt.n(rt.get(r_613, "x")) - 1.0)), Rt.box((Rt.n(rt.get(r_613, "z")) - 1.0))), Rt.arr(Rt.add(rt.get(r_613, "x"), rt.get(r_613, "w")), Rt.box((Rt.n(rt.get(r_613, "z")) - 1.0))), Rt.arr(Rt.box((Rt.n(rt.get(r_613, "x")) - 1.0)), Rt.add(rt.get(r_613, "z"), rt.get(r_613, "d"))), Rt.arr(Rt.add(rt.get(r_613, "x"), rt.get(r_613, "w")), Rt.add(rt.get(r_613, "z"), rt.get(r_613, "d"))))); i614.next(); ) {
					Object x_615 = Rt.U;
					Object z_616 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last((t1399 = rt.row(i614.v)), (x_615 = rt.at(t1399, 0))), (z_616 = rt.at(t1399, 1))), t1399));
					if (((!(Rt.truthy(get187_29(e, x_615, Rt.add(e.gy_106, Rt.box(1)), z_616))) && !(within251_37(e, x_615, z_616, Rt.add(e.gy_106, Rt.box(1))))) && !((Rt.same(x_615, e.ox_130) && Rt.same(z_616, e.oz_131))))) {
						{
							Rt.drop(put174_28(e, x_615, Rt.add(e.gy_106, Rt.box(1)), z_616, rt.get(e.t0_123, "frame"), "fe", Rt.U, Rt.U));
							if (!(Rt.truthy(get187_29(e, x_615, Rt.add(e.gy_106, Rt.box(2)), z_616)))) {
								Rt.drop(put174_28(e, x_615, Rt.add(e.gy_106, Rt.box(2)), z_616, "lantern", "la", Rt.U, Rt.U));
							}
						}
					}
				}
			}
		}
		e.smoke_152 = (Object) null;
		e.fire_153 = (Object) null;
		return Rt.GO;
	}
	static Object make97159_99(S99 e) {
		final Rt rt = e.rt;
		Object t1401 = Rt.U; Object t1402 = Rt.U; Object t1403 = Rt.U; Object t1404 = Rt.U; Object t1405 = Rt.U; double t1406 = 0; double t1407 = 0;
		{
			S1222 s1222 = new S1222(e);
			Object forge_1223 = rt.m_find(e.info_126, new Fn(s1222, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1231_99((S1222) f, a))));
			s1222.o_1224 = (Rt.truthy((t1401 = forge_1223)) ? t1401 : e.hall_127);
			s1222.r_1225 = rt.get(s1222.o_1224, "r");
			s1222.C_1226 = Rt.arr();
			Object w_1228 = rt.get(s1222.r_1225, "w");
			Object d_1229 = rt.get(s1222.r_1225, "d");
			for (It i1249 = rt.iter((Rt.same(s1222.o_1224, e.hall_127) ? Rt.arr(Rt.box(e.back_148), Rt.box(((e.back_148 + (double) (1)) % 4.0)), Rt.box(((e.back_148 + (double) (3)) % 4.0))) : Rt.arr(Rt.box((Rt.nOr(rt.get(s1222.r_1225, "e"), 0.0) % 4.0)), Rt.box((Rt.n(Rt.add((Rt.truthy((t1402 = rt.get(s1222.r_1225, "e"))) ? t1402 : Rt.box(0)), Rt.box(1))) % 4.0)), Rt.box((Rt.n(Rt.add((Rt.truthy((t1403 = rt.get(s1222.r_1225, "e"))) ? t1403 : Rt.box(0)), Rt.box(3))) % 4.0))))); i1249.next(); ) {
				Object s_1250 = i1249.v;
				{
					int a_1252 = 1;
					for (; ((double) (a_1252) < ((Rt.truthy((Rt.n(s_1250) % 2.0)) ? Rt.n(w_1228) : Rt.n(d_1229)) - 1.0)); Rt.drop((a_1252++))) {
						Rt.drop(add1235_99(s1222, (Rt.same(s_1250, 0) ? Rt.box((Rt.n(Rt.add(rt.get(s1222.r_1225, "x"), w_1228)) - 1.0)) : (Rt.same(s_1250, 2) ? rt.get(s1222.r_1225, "x") : Rt.add(rt.get(s1222.r_1225, "x"), Rt.box(a_1252)))), (Rt.same(s_1250, 1) ? Rt.box((Rt.n(Rt.add(rt.get(s1222.r_1225, "z"), d_1229)) - 1.0)) : (Rt.same(s_1250, 3) ? rt.get(s1222.r_1225, "z") : Rt.add(rt.get(s1222.r_1225, "z"), Rt.box(a_1252)))), (Rt.n(Rt.add(s_1250, Rt.box(2))) % 4.0)));
					}
				}
			}
			Object c_1230 = rt.at(s1222.C_1226, 0);
			if (Rt.truthy(c_1230)) {
				{
					Object x_1254 = Rt.U;
					Object z_1255 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last((t1404 = rt.row(c_1230)), (x_1254 = rt.at(t1404, 0))), (z_1255 = rt.at(t1404, 1))), t1404));
					Object m_1256 = ((Rt.is(rt.get(e.t0_123, "wall"), "brick") || (((Rt.n(rt.get(e.b_104, "id")) % 5.0) == 0) && (Rt.n(rt.get(e.h_105, "c")) > 1.0))) ? "brick" : (Rt.is(rt.get(e.t0_123, "base"), "mossy") ? "cobble" : rt.get(e.t0_123, "base")));
					Object hi_1257 = Rt.add(rt.get(s1222.o_1224, "top"), Rt.box(1));
					{
						Object y_1261 = rt.get(s1222.o_1224, "top");
						for (; Rt.lt(y_1261, Rt.add(rt.get(s1222.o_1224, "top"), Rt.box(14))); Rt.drop(Rt.last(y_1261 = Rt.box((t1406 = Rt.n(y_1261)) + 1), t1406))) {
							if (((((Rt.truthy(get187_29(e, x_1254, y_1261, z_1255)) || Rt.truthy(get187_29(e, Rt.add(x_1254, Rt.box(1)), y_1261, z_1255))) || Rt.truthy(get187_29(e, Rt.box((Rt.n(x_1254) - 1.0)), y_1261, z_1255))) || Rt.truthy(get187_29(e, x_1254, y_1261, Rt.add(z_1255, Rt.box(1))))) || Rt.truthy(get187_29(e, x_1254, y_1261, Rt.box((Rt.n(z_1255) - 1.0)))))) {
								hi_1257 = y_1261;
							}
						}
					}
					double end_1258 = Math.min(Rt.n(Rt.add(hi_1257, Rt.box(1))), Rt.n(Rt.add(rt.get(s1222.o_1224, "top"), Rt.box(9))));
					if ((!Rt.is(rt.get(s1222.o_1224, "kind"), "flat") || Rt.is(rt.get(e.h_105, "j"), "smith"))) {
						{
							{
								Object y_1264 = Rt.add(e.F0_124, Rt.box(1));
								for (; (Rt.n(y_1264) <= end_1258); Rt.drop(Rt.last(y_1264 = Rt.box((t1407 = Rt.n(y_1264)) + 1), t1407))) {
									Rt.drop(put174_28(e, x_1254, y_1264, z_1255, m_1256, Rt.U, Rt.U, Rt.U));
								}
							}
							if (((Rt.n(rt.get(e.h_105, "n")) > 0.0) || !(Rt.truthy(e.home_101)))) {
								e.smoke_152 = Rt.arr(x_1254, Rt.box((end_1258 + (double) (1))), z_1255);
							}
						}
					}
					Object f_1259 = put174_28(e, x_1254, Rt.add(e.F0_124, Rt.box(1)), z_1255, "hearth", "", rt.at(c_1230, 2), Rt.U);
					e.fire_153 = Rt.ob(H1408, x_1254, z_1255, rt.at(c_1230, 2), s1222.o_1224);
				}
			}
		}
		if (Rt.truthy(rt.get(e.b_104, "ruin"))) {
			Rt.drop(decay1144_169(e));
		} else {
			{
				Rt.drop(furnish618_107(e));
				Rt.drop(yard977_152(e));
				if (((e.poor_125) != 0)) {
					{
						e.smoke_152 = (Object) null;
						Rt.drop(tired1137_168(e));
					}
				}
			}
		}
		Rt.drop(tidy1188_175(e));
		e.path_160 = Rt.arr();
		return Rt.GO;
	}
	static Object make97161_181(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1409 = Rt.U; Object t1410 = Rt.U; Object t1411 = Rt.U; Object t1412 = Rt.U; Object t1413 = Rt.U;
		if (!(Rt.truthy(rt.get(e.b_104, "ruin")))) {
			{
				Object side_1268 = ((rt.get(e.plot_100, "r") == Rt.U) ? rt.get(e.h_105, "f") : rt.get(e.plot_100, "r"));
				int tx_1269 = (Rt.same(side_1268, 0) ? 14 : (Rt.same(side_1268, 2) ? 1 : 8));
				int tz_1270 = (Rt.same(side_1268, 1) ? 14 : (Rt.same(side_1268, 3) ? 1 : 8));
				Object D_1271 = Rt.arr();
				Object P_1272 = Rt.arr();
				{
					int i_1278 = 0;
					for (; ((double) (i_1278) < 256.0); Rt.drop((i_1278++))) {
						{
							Rt.drop(rt.m_push(D_1271, Rt.box((-1))));
							Rt.drop(rt.m_push(P_1272, Rt.box((-1))));
						}
					}
				}
				Object s_1273 = Rt.add(e.ox_130, Rt.box((Rt.n(e.oz_131) * 16.0)));
				double g_1274 = ((double) (tx_1269) + ((double) (tz_1270) * 16.0));
				Object Q_1275 = Rt.arr(s_1273);
				Rt.drop(rt.nput(D_1271, s_1273, (double) (0)));
				{
					int n_1281 = 0;
					for (; ((double) (n_1281) < rt.nlen(Q_1275)); Rt.drop((n_1281++))) {
						{
							Object i_1283 = rt.at(Q_1275, n_1281);
							if (Rt.same(i_1283, g_1274)) {
								break;
							}
							int x_1284 = (Rt.i32(Rt.n(i_1283)) & 15);
							int z_1285 = (Rt.i32(Rt.n(i_1283)) >> 4);
							for (It i1286 = rt.iter(u3.DR_12); i1286.next(); ) {
								Object a_1287 = Rt.U;
								Object c_1288 = Rt.U;
								Rt.drop(Rt.last(Rt.last(Rt.last((t1409 = rt.row(i1286.v)), (a_1287 = rt.at(t1409, 0))), (c_1288 = rt.at(t1409, 1))), t1409));
								{
									Object X_1290 = Rt.add(Rt.box(x_1284), a_1287);
									Object Z_1291 = Rt.add(Rt.box(z_1285), c_1288);
									Object j_1292 = Rt.add(X_1290, Rt.box((Rt.n(Z_1291) * 16.0)));
									if ((((((Rt.n(X_1290) < 0.0) || (Rt.n(Z_1291) < 0.0)) || (Rt.n(X_1290) > 15.0)) || (Rt.n(Z_1291) > 15.0)) || (rt.nat(D_1271, j_1292) >= 0.0))) {
										continue;
									}
									Object p_1293 = get187_29(e, X_1290, Rt.add(e.gy_106, Rt.box(1)), Z_1291);
									if (((Rt.truthy(p_1293) || Rt.is(rt.get((Rt.truthy((t1411 = get187_29(e, X_1290, e.gy_106, Z_1291))) ? t1411 : Rt.ob()), "t"), "farm")) || within251_37(e, X_1290, Z_1291, Rt.add(e.gy_106, Rt.box(1))))) {
										continue;
									}
									Rt.drop(rt.put(D_1271, j_1292, Rt.add(rt.at(D_1271, i_1283), Rt.box(1))));
									Rt.drop(rt.put(P_1272, j_1292, i_1283));
									Rt.drop(rt.m_push(Q_1275, j_1292));
								}
							}
						}
					}
				}
				Object end_1276 = Rt.box(((rt.nat(D_1271, g_1274) >= 0.0) ? g_1274 : (double) ((-1))));
				if ((Rt.n(end_1276) < 0.0)) {
					{
						double bs_1295 = 99.0;
						for (It i1296 = rt.iter(Q_1275); i1296.next(); ) {
							Object j_1297 = i1296.v;
							{
								int x_1299 = (Rt.i32(Rt.n(j_1297)) & 15);
								int z_1300 = (Rt.i32(Rt.n(j_1297)) >> 4);
								double off_1301 = (Rt.truthy((Rt.n(side_1268) % 2.0)) ? Math.abs(((double) (x_1299) - 8.0)) : Math.abs(((double) (z_1300) - 8.0)));
								if (((Rt.same(side_1268, 0) ? ((double) (x_1299) > 13.0) : (Rt.same(side_1268, 2) ? ((double) (x_1299) < 2.0) : (Rt.same(side_1268, 1) ? ((double) (z_1300) > 13.0) : ((double) (z_1300) < 2.0)))) && (off_1301 < bs_1295))) {
									{
										bs_1295 = off_1301;
										end_1276 = j_1297;
									}
								}
							}
						}
					}
				}
				if ((Rt.n(end_1276) >= 0.0)) {
					{
						{
							Object j_1305 = end_1276;
							for (; (Rt.n(j_1305) >= 0.0); Rt.drop((j_1305 = rt.at(P_1272, j_1305)))) {
								Rt.drop(rt.m_push(e.path_160, Rt.arr(Rt.box((Rt.i32(Rt.n(j_1305)) & 15)), Rt.box((Rt.i32(Rt.n(j_1305)) >> 4)))));
							}
						}
						Rt.drop(rt.m_reverse(e.path_160));
						for (It i1306 = rt.iter(e.path_160); i1306.next(); ) {
							Object x_1307 = Rt.U;
							Object z_1308 = Rt.U;
							Rt.drop(Rt.last(Rt.last(Rt.last((t1412 = rt.row(i1306.v)), (x_1307 = rt.at(t1412, 0))), (z_1308 = rt.at(t1412, 1))), t1412));
							if ((((((Rt.n(x_1307) > 1.0) && (Rt.n(z_1308) > 1.0)) && (Rt.n(x_1307) < 14.0)) && (Rt.n(z_1308) < 14.0)) && !(Rt.truthy(get187_29(e, x_1307, e.gy_106, z_1308))))) {
								Rt.drop(put174_28(e, x_1307, e.gy_106, z_1308, ((Rt.n(rt.get(e.h_105, "c")) > 2.0) ? "gravel" : "path"), Rt.U, Rt.U, Rt.U));
							}
						}
					}
				}
			}
		}
		e.x0_162 = ((rt.get(e.plot_100, "x0") == Rt.U) ? Rt.box((Rt.nOr(rt.get(e.plot_100, "x"), 0.0) * 16.0)) : rt.get(e.plot_100, "x0"));
		e.z0_163 = ((rt.get(e.plot_100, "z0") == Rt.U) ? Rt.box((Rt.nOr(rt.get(e.plot_100, "z"), 0.0) * 16.0)) : rt.get(e.plot_100, "z0"));
		e.out_164 = Rt.arr();
		return Rt.GO;
	}
	static Object make97165_184(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1416 = Rt.U; Object t1417 = Rt.U; Object t1418 = Rt.U;
		for (It i1309 = rt.iter(u3.used_18); i1309.next(); ) {
			Object i_1310 = i1309.v;
			{
				Object p_1312 = rt.at(u3.G_17, i_1310);
				if (!(Rt.truthy(p_1312))) {
					continue;
				}
				Rt.drop(rt.put(u3.G_17, i_1310, (Object) null));
				Object o_1313 = Rt.ob(H1414, Rt.add(rt.get(p_1312, "x"), e.x0_162), rt.get(p_1312, "y"), Rt.add(rt.get(p_1312, "z"), e.z0_163), rt.get(p_1312, "t"), rt.get(p_1312, "s"), rt.get(p_1312, "r"));
				if (Rt.truthy(rt.get(p_1312, "c"))) {
					Rt.drop(rt.set(o_1313, "c", rt.get(p_1312, "c")));
				}
				if (Rt.truthy(rt.get(p_1312, "d"))) {
					Rt.drop(rt.set(o_1313, "d", rt.get(p_1312, "d")));
				}
				if (Rt.truthy(rt.get(p_1312, "i"))) {
					Rt.drop(rt.set(o_1313, "i", Rt.box(1)));
				}
				Rt.drop(rt.m_push(e.out_164, o_1313));
			}
		}
		u3.used_18 = Rt.arr();
		Rt.drop(rt.m_unshift(e.spots_112, Rt.ob(H1415, "door", e.ox_130, Rt.add(e.F0_124, Rt.box(1)), e.oz_131, rt.get(e.h_105, "f"))));
		for (It i1314 = rt.iter(e.spots_112); i1314.next(); ) {
			Object s_1315 = i1314.v;
			{
				Rt.drop(rt.set((t1416 = s_1315), "x", Rt.add(rt.get(t1416, "x"), e.x0_162)));
				Rt.drop(rt.set((t1417 = s_1315), "z", Rt.add(rt.get(t1417, "z"), e.z0_163)));
			}
		}
		Rt.drop(rt.set(e.out_164, "smoke", (Rt.truthy((t1418 = e.smoke_152)) ? Rt.arr(Rt.add(rt.at(e.smoke_152, 0), e.x0_162), rt.at(e.smoke_152, 1), Rt.add(rt.at(e.smoke_152, 2), e.z0_163)) : t1418)));
		Rt.drop(rt.set(e.out_164, "lost", e.lost_111));
		Rt.drop(rt.set(e.out_164, "spots", e.spots_112));
		Rt.drop(rt.set(e.out_164, "facts", Rt.ob(H1419, e.F0_124, Rt.ob(H1420, Rt.add(Rt.box(e.dx_128), e.x0_162), Rt.add(Rt.box(e.dz_129), e.z0_163), Rt.add(e.ox_130, e.x0_162), Rt.add(e.oz_131, e.z0_163), rt.get(e.h_105, "f"), Rt.add(e.F0_124, Rt.box(1))), rt.m_map(e.path_160, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1317_186((S99) f, a))), rt.get(e.out_164, "smoke"), rt.len(e.rooms_120), e.spots_112)));
		return e.out_164;
	}
	static Object make97_25(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		S99 s99 = new S99(e);
		s99.plot_100 = p0;
		s99.home_101 = p1;
		s99.now_102 = p2;
		make97103_26(s99);
		make97136_39(s99);
		for (It i390 = rt.iter(s99.info_126); i390.next(); ) {
			Object o_391 = i390.v;
			if ((rt.m_indexOf(s99.tops_142, rt.get(o_391, "top")) < 0.0)) {
				Rt.drop(rt.m_push(s99.tops_142, rt.get(o_391, "top")));
			}
		}
		make97143_61(s99);
		make97144_70(s99);
		make97149_89(s99);
		make97151_95(s99);
		make97159_99(s99);
		make97161_181(s99);
		Object q165 = make97165_184(s99);
		if (q165 != Rt.GO) return q165;
		return Rt.U;
	}
	static Object ix168_27(S99 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object x_171 = p0;
		Object y_172 = p1;
		Object z_173 = p2;
		return Rt.add(Rt.add(x_171, Rt.box((Rt.n(z_173) * 16.0))), Rt.box(((Rt.n(y_172) - e.yb_107) * 256.0)));
	}
	static Object put174_28(S99 e, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1421 = Rt.U; double t1422 = 0; Object t1424 = Rt.U; Object t1425 = Rt.U;
		Object x_177 = p0;
		Object y_178 = p1;
		Object z_179 = p2;
		Object t_180 = p3;
		Object s_181 = p4;
		Object r_182 = p5;
		Object c_183 = p6;
		if (((((((Rt.n(x_177) < 0.0) || (Rt.n(z_179) < 0.0)) || (Rt.n(x_177) > 15.0)) || (Rt.n(z_179) > 15.0)) || (Rt.n(y_178) < e.yb_107)) || (Rt.n(y_178) >= (e.yb_107 + (double) (u3.HI_16))))) {
			{
				Rt.drop(Rt.last(rt.set(t1421 = e.lost_111, "n", Rt.box((t1422 = Rt.n(rt.get(t1421, "n"))) + 1)), t1422));
				return (Object) null;
			}
		}
		Object i_184 = ix168_27(e, x_177, y_178, z_179);
		Object o_185 = Rt.ob(H1423, x_177, y_178, z_179, t_180, (Rt.truthy((t1424 = s_181)) ? t1424 : ""), (Rt.truthy((t1425 = r_182)) ? t1425 : Rt.box(0)), c_183, Rt.U, Rt.U, Rt.box(0));
		if (!(Rt.truthy(rt.at(u3.G_17, i_184)))) {
			Rt.drop(rt.m_push(u3.used_18, i_184));
		}
		Rt.drop(rt.put(u3.G_17, i_184, o_185));
		return o_185;
	}
	static Object get187_29(S99 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object x_190 = p0;
		Object y_191 = p1;
		Object z_192 = p2;
		return (((((((Rt.n(x_190) < 0.0) || (Rt.n(z_192) < 0.0)) || (Rt.n(x_190) > 15.0)) || (Rt.n(z_192) > 15.0)) || (Rt.n(y_191) < e.yb_107)) || (Rt.n(y_191) >= (e.yb_107 + (double) (u3.HI_16)))) ? (Object) null : rt.at(u3.G_17, ix168_27(e, x_190, y_191, z_192)));
	}
	static Object del193_29(S99 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object x_196 = p0;
		Object y_197 = p1;
		Object z_198 = p2;
		if (Rt.truthy(get187_29(e, x_196, y_197, z_198))) {
			Rt.drop(rt.put(u3.G_17, ix168_27(e, x_196, y_197, z_198), (Object) null));
		}
		return Rt.U;
	}
	static boolean has204_30(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object c_207 = p0;
		return (rt.m_indexOf(rt.get(e.h_105, "x"), c_207) >= 0.0);
	}
	static boolean own208_30(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object c_211 = p0;
		return (rt.m_indexOf(rt.get(e.h_105, "g"), c_211) >= 0.0);
	}
	static Object anonymous212_31(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object a_215 = p0;
		return Rt.ob(H1426, Rt.box((rt.nat(a_215, 0) % 16.0)), Rt.box((Rt.i32(rt.nat(a_215, 0)) >> 4)), Rt.box((rt.nat(a_215, 1) % 16.0)), Rt.box((Rt.i32(rt.nat(a_215, 1)) >> 4)), rt.at(a_215, 2), rt.at(a_215, 3), rt.m_slice(a_215, Rt.box(4)));
	}
	static boolean inR216_32(S99 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object r_219 = p0;
		Object x_220 = p1;
		Object z_221 = p2;
		return (((Rt.gt(x_220, rt.get(r_219, "x")) && Rt.gt(z_221, rt.get(r_219, "z"))) && (Rt.n(x_220) < (Rt.n(Rt.add(rt.get(r_219, "x"), rt.get(r_219, "w"))) - 1.0))) && (Rt.n(z_221) < (Rt.n(Rt.add(rt.get(r_219, "z"), rt.get(r_219, "d"))) - 1.0)));
	}
	static boolean onR222_32(S99 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object r_225 = p0;
		Object x_226 = p1;
		Object z_227 = p2;
		return (((Rt.ge(x_226, rt.get(r_225, "x")) && Rt.ge(z_227, rt.get(r_225, "z"))) && Rt.lt(x_226, Rt.add(rt.get(r_225, "x"), rt.get(r_225, "w")))) && Rt.lt(z_227, Rt.add(rt.get(r_225, "z"), rt.get(r_225, "d"))));
	}
	static Object anonymous228_34(S99 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1427 = Rt.U;
		Object r_231 = p0;
		Object t_232 = look31_12(u3, (Rt.truthy((t1427 = rt.at(rt.get(e.h_105, "k"), rt.at(rt.get(r_231, "k"), 0)))) ? t1427 : rt.at(rt.get(e.h_105, "k"), 0)));
		Object n_233 = rt.len(rt.get(r_231, "k"));
		Object H_234 = (Rt.same(rt.get(r_231, "u"), 4) ? Rt.box(3) : rt.get(e.t0_123, "high"));
		return Rt.ob(H1428, r_231, t_232, n_233, H_234, Rt.add(e.F0_124, Rt.box((Rt.n(n_233) * Rt.n(Rt.add(H_234, Rt.box(1)))))), "", Rt.box(true));
	}
	static boolean inside242_37(S99 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object o_245 = p0;
		Object x_246 = p1;
		Object z_247 = p2;
		Object y_248 = p3;
		for (It i249 = rt.iter(e.info_126); i249.next(); ) {
			Object q_250 = i249.v;
			if (((!Rt.same(q_250, o_245) && Rt.le(y_248, rt.get(q_250, "top"))) && inR216_32(e, rt.get(q_250, "r"), x_246, z_247))) {
				return true;
			}
		}
		return false;
	}
	static boolean within251_37(S99 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object x_254 = p0;
		Object z_255 = p1;
		Object y_256 = p2;
		for (It i257 = rt.iter(e.info_126); i257.next(); ) {
			Object q_258 = i257.v;
			if ((Rt.le(y_256, rt.get(q_258, "top")) && onR222_32(e, rt.get(q_258, "r"), x_254, z_255))) {
				return true;
			}
		}
		return false;
	}
	static boolean anonymous317_46(S307 e, Object p0) {
		final Rt rt = e.rt;
		final S259 u259 = e.up.up.up.up.up.up.up;
		final S99 u99 = e.up.up.up.up.up.up.up.up;
		final S290 u290 = e.up.up;
		final S288 u288 = e.up.up.up;
		final S283 u283 = e.up.up.up.up;
		Object q_320 = p0;
		return ((!Rt.same(q_320, u259.o_260) && onR222_32(u99, rt.get(q_320, "r"), Rt.add(u290.x_291, Rt.box(e.qx_308)), Rt.add(u288.z_289, Rt.box(e.qz_309)))) && Rt.lt(u283.y0_284, rt.get(q_320, "top")));
	}
	static Object hole321_47(S307 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up.up.up.up.up.up.up.up;
		final S290 u290 = e.up.up;
		final S288 u288 = e.up.up.up;
		final S292 u292 = e.up;
		Object y_324 = p0;
		Object lo_325 = p1;
		Object p_326 = (own208_30(u99, "g") ? put174_28(u99, u290.x_291, y_324, u288.z_289, "glass", "pl", Rt.box((u292.ex_293 ? 1 : 0)), Rt.U) : put174_28(u99, u290.x_291, y_324, u288.z_289, u99.log_132, "fe", Rt.U, Rt.U));
		Rt.drop(rt.set(p_326, "w", Rt.box(1)));
		if ((((double) (u99.poor_125) > 1.0) && ((Rt.n(Rt.add(Rt.box(((Rt.n(u290.x_291) * 7.0) + (Rt.n(u288.z_289) * 3.0))), rt.get(u99.b_104, "id"))) % 3.0) == 0))) {
			{
				Rt.drop(rt.set(p_326, "t", "spruce"));
				Rt.drop(rt.set(p_326, "s", "pl"));
				Rt.drop(rt.set(p_326, "r", Rt.box((u292.ex_293 ? 1 : 0))));
			}
		}
		return Rt.U;
	}
	static Object gable334_55(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object k_337 = p0;
		return k_337;
	}
	static Object hip338_55(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object k_341 = p0;
		return k_341;
	}
	static double steep342_55(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object k_345 = p0;
		return (Rt.truthy(k_345) ? ((2.0 * Rt.n(k_345)) - 1.0) : 0.0);
	}
	static double gambrel346_55(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object k_349 = p0;
		return ((Rt.n(k_349) < 3.0) ? (Rt.truthy(k_349) ? ((2.0 * Rt.n(k_349)) - 1.0) : 0.0) : ((double) (4) + ((Rt.n(k_349) - 3.0) * 0.5)));
	}
	static double low350_55(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object k_353 = p0;
		return (Rt.n(Rt.add(k_353, Rt.box(1))) / 2.0);
	}
	static double spire354_55(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object k_357 = p0;
		return (2.0 * Rt.n(k_357));
	}
	static Object put2365_58(S99 e, double p0, double p1, Object p2, Object p3, Object p4) {
		final Rt rt = e.rt;
		Object t1429 = Rt.U; double t1430 = 0; Object t1431 = Rt.U;
		double x_368 = p0;
		double z_369 = p1;
		Object base_370 = p2;
		Object y_371 = p3;
		Object o_372 = p4;
		if (((((x_368 < 0.0) || (z_369 < 0.0)) || (x_368 > 15.0)) || (z_369 > 15.0))) {
			{
				Rt.drop(Rt.last(rt.set(t1429 = e.lost_111, "n", Rt.box((t1430 = Rt.n(rt.get(t1429, "n"))) + 1)), t1430));
				return Rt.U;
			}
		}
		double k_373 = (x_368 + (z_369 * 16.0));
		Object L_374 = (Rt.truthy((t1431 = rt.at(e.roofs_138, k_373))) ? t1431 : rt.put(e.roofs_138, k_373, Rt.arr()));
		for (It i377 = rt.iter(L_374); i377.next(); ) {
			Object q_378 = i377.v;
			if (Rt.same(rt.get(q_378, "base"), base_370)) {
				{
					if (Rt.gt(y_371, rt.get(q_378, "h"))) {
						{
							Rt.drop(rt.set(q_378, "h", y_371));
							Rt.drop(rt.set(q_378, "o", o_372));
						}
					}
					return Rt.U;
				}
			}
		}
		Object q_375 = Rt.ob(H1432, Rt.box(x_368), Rt.box(z_369), base_370, y_371, o_372);
		Rt.drop(rt.m_push(L_374, q_375));
		Rt.drop(rt.m_push(e.all_139, q_375));
		return Rt.U;
	}
	static Object HT381_59(S99 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object x_384 = p0;
		Object z_385 = p1;
		Object base_386 = p2;
		if (((((Rt.n(x_384) < 0.0) || (Rt.n(z_385) < 0.0)) || (Rt.n(x_384) > 15.0)) || (Rt.n(z_385) > 15.0))) {
			return Rt.box((-1));
		}
		Object L_387 = rt.at(e.roofs_138, Rt.add(x_384, Rt.box((Rt.n(z_385) * 16.0))));
		if (Rt.truthy(L_387)) {
			for (It i388 = rt.iter(L_387); i388.next(); ) {
				Object q_389 = i388.v;
				if (Rt.same(rt.get(q_389, "base"), base_386)) {
					return rt.get(q_389, "h");
				}
			}
		}
		return Rt.box((-1));
	}
	static boolean anonymous397_62(S392 e, Object p0) {
		final Rt rt = e.rt;
		Object o_400 = p0;
		return (Rt.same(rt.get(o_400, "top"), e.base_393) && !Rt.is(rt.get(o_400, "kind"), "flat"));
	}
	static boolean anonymous401_62(S392 e, Object p0) {
		final Rt rt = e.rt;
		Object o_404 = p0;
		return Rt.is(rt.get(o_404, "kind"), "hip");
	}
	static boolean anonymous422_65(S405 e, Object p0) {
		final Rt rt = e.rt;
		Object i_425 = p0;
		return !((((((((Rt.truthy(rt.at(e.S_406, Rt.add(i_425, Rt.box(1)))) && Rt.truthy(rt.at(e.S_406, (Rt.n(i_425) - 1.0)))) && Rt.truthy(rt.at(e.S_406, Rt.add(i_425, Rt.box(20))))) && Rt.truthy(rt.at(e.S_406, (Rt.n(i_425) - 20.0)))) && Rt.truthy(rt.at(e.S_406, Rt.add(i_425, Rt.box(21))))) && Rt.truthy(rt.at(e.S_406, Rt.add(i_425, Rt.box(19))))) && Rt.truthy(rt.at(e.S_406, (Rt.n(i_425) - 19.0)))) && Rt.truthy(rt.at(e.S_406, (Rt.n(i_425) - 21.0)))));
	}
	static Object anonymous430_65(S405 e, Object p0) {
		final Rt rt = e.rt;
		Object i_433 = p0;
		return rt.at(e.S_406, i_433);
	}
	static boolean anonymous463_68(S459 e, Object p0) {
		final Rt rt = e.rt;
		final S434 u434 = e.up;
		Object q_466 = p0;
		return ((((!Rt.same(q_466, u434.o_435) && (e.x_460 >= (Rt.n(rt.get(rt.get(q_466, "r"), "x")) - 1.0))) && (e.z_461 >= (Rt.n(rt.get(rt.get(q_466, "r"), "z")) - 1.0))) && (e.x_460 <= Rt.n(Rt.add(rt.get(rt.get(q_466, "r"), "x"), rt.get(rt.get(q_466, "r"), "w"))))) && (e.z_461 <= Rt.n(Rt.add(rt.get(rt.get(q_466, "r"), "z"), rt.get(rt.get(q_466, "r"), "d")))));
	}
	static Object lay467_70(S99 e, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
		final Rt rt = e.rt;
		Object x_470 = p0;
		Object y_471 = p1;
		Object z_472 = p2;
		Object t_473 = p3;
		Object s_474 = p4;
		Object r_475 = p5;
		Object o_476 = p6;
		if (((Rt.n(y_471) > (Rt.n(rt.get(o_476, "top")) - 1.0)) && !(within251_37(e, x_470, z_472, y_471)))) {
			{
				Object p_478 = put174_28(e, x_470, y_471, z_472, t_473, s_474, r_475, Rt.U);
				if (Rt.truthy(p_478)) {
					Rt.drop(rt.set(p_478, "roof", Rt.box(1)));
				}
			}
		}
		return Rt.U;
	}
	static Object gableT502_78(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object o_505 = p0;
		Object t_506 = rt.get(o_505, "t");
		return (((Rt.same(rt.get(rt.get(o_505, "r"), "u"), 2) || Rt.same(rt.get(rt.get(o_505, "r"), "u"), 3)) && (rt.m_indexOf(Rt.arr("plaster", "ochre", "terra"), rt.get(t_506, "wall")) >= 0.0)) ? "oak" : (((rt.m_indexOf(Rt.arr("plaster", "ochre", "brick", "stone", "cobble"), rt.get(t_506, "wall")) >= 0.0) && ((Rt.n(rt.get(e.b_104, "id")) % 3.0) == 0)) ? e.board_133 : rt.get(t_506, "wall")));
	}
	static boolean free522_80(S509 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S99 u99 = e.up.up;
		final S507 u507 = e.up;
		Object x_525 = p0;
		Object y_526 = p1;
		Object z_527 = p2;
		for (It i528 = rt.iter(u99.info_126); i528.next(); ) {
			Object q_529 = i528.v;
			if (((!Rt.same(q_529, u507.o_508) && Rt.le(y_526, rt.get(q_529, "top"))) && onR222_32(u99, rt.get(q_529, "r"), x_525, z_527))) {
				return false;
			}
		}
		return true;
	}
	static Object mark533_81(S509 e, Object p0) {
		final Rt rt = e.rt;
		Object p_536 = p0;
		if (Rt.truthy(p_536)) {
			Rt.drop(rt.set(p_536, "roof", Rt.box(1)));
		}
		return Rt.U;
	}
	static boolean anonymous543_81(S539 e, Object p0) {
		final Rt rt = e.rt;
		final S99 u99 = e.up.up.up.up;
		Object t1433 = Rt.U; Object t1434 = Rt.U;
		S545 s545 = new S545(e);
		Rt.drop(Rt.last(Rt.last(Rt.last((t1433 = rt.row(p0)), (s545.a_546 = rt.at(t1433, 0))), (s545.c_547 = rt.at(t1433, 1))), t1433));
		return !(rt.m_some(u99.info_126, new Fn(s545, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous548_81((S545) f, a)))));
	}
	static boolean anonymous548_81(S545 e, Object p0) {
		final Rt rt = e.rt;
		final S509 u509 = e.up.up.up;
		final S99 u99 = e.up.up.up.up.up;
		final S539 u539 = e.up;
		final S537 u537 = e.up.up;
		Object q_551 = p0;
		return ((Rt.is(rt.get(q_551, "kind"), "flat") && Rt.ge(rt.get(q_551, "top"), u509.top_513)) && onR222_32(u99, rt.get(q_551, "r"), Rt.add(u539.x_540, e.a_546), Rt.add(u537.z_538, e.c_547)));
	}
	static boolean clearF587_91(S99 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object x_590 = p0;
		Object y_591 = p1;
		Object z_592 = p2;
		return ((((!(Rt.truthy(get187_29(e, x_590, y_591, z_592))) && (Rt.n(x_590) > 0.0)) && (Rt.n(z_592) > 0.0)) && (Rt.n(x_590) < 15.0)) && (Rt.n(z_592) < 15.0));
	}
	static Object furnish618629_111(S620 e) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		double t1435 = 0; double t1436 = 0; double t1437 = 0; double t1438 = 0; Object t1439 = Rt.U; Object t1440 = Rt.U;
		{
			int pass_672 = 0;
			for (; ((double) (pass_672) < rt.nlen(u99.info_126)); Rt.drop((pass_672++))) {
				{
					boolean added_674 = false;
					{
						int a_676 = 1;
						for (; ((double) (a_676) < rt.nlen(u99.info_126)); Rt.drop((a_676++))) {
							{
								if (Rt.truthy(rt.at(e.conn_628, a_676))) {
									continue;
								}
								Object done_678 = Rt.box(false);
								{
									int c_680 = 0;
									for (; (((double) (c_680) < rt.nlen(u99.info_126)) && !(Rt.truthy(done_678))); Rt.drop((c_680++))) {
										{
											if (!(Rt.truthy(rt.at(e.conn_628, c_680)))) {
												continue;
											}
											Object A_682 = rt.at(u99.info_126, a_676);
											Object B_683 = rt.at(u99.info_126, c_680);
											Object L_684 = Rt.arr();
											if ((Rt.same(rt.get(rt.get(A_682, "r"), "u"), 4) || Rt.same(rt.get(rt.get(B_683, "r"), "u"), 4))) {
												{
													boolean open_687 = false;
													{
														Object z_689 = Rt.add(rt.get(rt.get(A_682, "r"), "z"), Rt.box(1));
														for (; (Rt.n(z_689) < (Rt.n(Rt.add(rt.get(rt.get(A_682, "r"), "z"), rt.get(rt.get(A_682, "r"), "d"))) - 1.0)); Rt.drop(Rt.last(z_689 = Rt.box((t1435 = Rt.n(z_689)) + 1), t1435))) {
															{
																Object x_691 = Rt.add(rt.get(rt.get(A_682, "r"), "x"), Rt.box(1));
																for (; (Rt.n(x_691) < (Rt.n(Rt.add(rt.get(rt.get(A_682, "r"), "x"), rt.get(rt.get(A_682, "r"), "w"))) - 1.0)); Rt.drop(Rt.last(x_691 = Rt.box((t1436 = Rt.n(x_691)) + 1), t1436))) {
																	if (inR216_32(u99, rt.get(B_683, "r"), x_691, z_689)) {
																		open_687 = true;
																	}
																}
															}
														}
													}
													if (open_687) {
														{
															done_678 = rt.put(e.conn_628, a_676, Rt.box((added_674 = true)));
															continue;
														}
													}
												}
											}
											{
												Object z_694 = Rt.add(rt.get(rt.get(A_682, "r"), "z"), Rt.box(1));
												for (; (Rt.n(z_694) < (Rt.n(Rt.add(rt.get(rt.get(A_682, "r"), "z"), rt.get(rt.get(A_682, "r"), "d"))) - 1.0)); Rt.drop(Rt.last(z_694 = Rt.box((t1437 = Rt.n(z_694)) + 1), t1437))) {
													{
														Object x_696 = Rt.add(rt.get(rt.get(A_682, "r"), "x"), Rt.box(1));
														for (; (Rt.n(x_696) < (Rt.n(Rt.add(rt.get(rt.get(A_682, "r"), "x"), rt.get(rt.get(A_682, "r"), "w"))) - 1.0)); Rt.drop(Rt.last(x_696 = Rt.box((t1438 = Rt.n(x_696)) + 1), t1438))) {
															{
																int e_698 = 0;
																for (; ((double) (e_698) < 4.0); Rt.drop((e_698++))) {
																	{
																		Object p_700 = Rt.U;
																		Object q_701 = Rt.U;
																		Rt.drop(Rt.last(Rt.last(Rt.last((t1439 = rt.row(rt.at(u3.DR_12, e_698))), (p_700 = rt.at(t1439, 0))), (q_701 = rt.at(t1439, 1))), t1439));
																		Object x1_702 = Rt.add(x_696, p_700);
																		Object z1_703 = Rt.add(z_694, q_701);
																		Object x2_704 = Rt.add(x1_702, p_700);
																		Object z2_705 = Rt.add(z1_703, q_701);
																		if (inR216_32(u99, rt.get(A_682, "r"), x1_702, z1_703)) {
																			continue;
																		}
																		if ((Rt.truthy(u99.fire_153) && ((Rt.same(rt.get(u99.fire_153, "x"), x1_702) && Rt.same(rt.get(u99.fire_153, "z"), z1_703)) || (Rt.same(rt.get(u99.fire_153, "x"), x2_704) && Rt.same(rt.get(u99.fire_153, "z"), z2_705))))) {
																			continue;
																		}
																		if (inR216_32(u99, rt.get(B_683, "r"), x2_704, z2_705)) {
																			Rt.drop(rt.m_push(L_684, Rt.arr(x_696, z_694, x1_702, z1_703, x1_702, z1_703, x2_704, z2_705)));
																		} else {
																			if (inR216_32(u99, rt.get(B_683, "r"), Rt.add(x2_704, p_700), Rt.add(z2_705, q_701))) {
																				Rt.drop(rt.m_push(L_684, Rt.arr(x_696, z_694, x1_702, z1_703, x2_704, z2_705, Rt.add(x2_704, p_700), Rt.add(z2_705, q_701))));
																			}
																		}
																	}
																}
															}
														}
													}
												}
											}
											if (!(Rt.truthy(rt.len(L_684)))) {
												continue;
											}
											done_678 = rt.put(e.conn_628, a_676, Rt.box((added_674 = true)));
											Object w_685 = rt.at(L_684, (Rt.i32(rt.nlen(L_684)) >> 1));
											{
												int k_707 = 0;
												for (; ((double) (k_707) < Math.min(Rt.n(rt.get(A_682, "n")), Rt.n(rt.get(B_683, "n")))); Rt.drop((k_707++))) {
													{
														if ((((k_707) != 0) && !Rt.same(rt.get(A_682, "H"), rt.get(B_683, "H")))) {
															break;
														}
														Object y0_709 = Rt.add(u99.F0_124, Rt.box(((double) (k_707) * Rt.n(Rt.add(rt.get(A_682, "H"), Rt.box(1))))));
														{
															int y_711 = 1;
															for (; ((double) (y_711) < 3.0); Rt.drop((y_711++))) {
																{
																	Rt.drop(del193_29(u99, rt.at(w_685, 2), Rt.add(y0_709, Rt.box(y_711)), rt.at(w_685, 3)));
																	Rt.drop(del193_29(u99, rt.at(w_685, 4), Rt.add(y0_709, Rt.box(y_711)), rt.at(w_685, 5)));
																}
															}
														}
														if (((k_707) != 0)) {
															{
																Rt.drop(put174_28(u99, rt.at(w_685, 2), y0_709, rt.at(w_685, 3), u99.board_133, Rt.U, Rt.U, Rt.U));
																Rt.drop(put174_28(u99, rt.at(w_685, 4), y0_709, rt.at(w_685, 5), u99.board_133, Rt.U, Rt.U, Rt.U));
															}
														}
														Rt.drop(must665_110(e, rt.at(w_685, 0), y0_709, rt.at(w_685, 1)));
														Rt.drop(must665_110(e, rt.at(w_685, 6), y0_709, rt.at(w_685, 7)));
														Rt.drop(rt.nput(e.ways_627, Rt.cat(Rt.str((double) (c_680)), ".", Rt.str((double) (k_707))), rt.nput(e.ways_627, Rt.cat(Rt.str((double) (a_676)), ".", Rt.str((double) (k_707))), (double) (1))));
													}
												}
											}
										}
									}
								}
							}
						}
					}
					if (!(added_674)) {
						break;
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object furnish618784_128(S778 e) {
		final Rt rt = e.rt;
		final S99 u99 = e.up.up.up;
		final S3 u3 = e.up.up.up.up;
		final S620 u620 = e.up.up;
		final S776 u776 = e.up;
		Object t1442 = Rt.U; Object t1443 = Rt.U; Object t1444 = Rt.U; Object t1445 = Rt.U; Object t1446 = Rt.U;
		{
			int k_786 = 0;
			for (; ((double) (k_786) < Rt.n(e.up_783)); Rt.drop((k_786++))) {
				{
					S787 s787 = new S787(e);
					s787.y0_788 = Rt.add(u99.F0_124, Rt.box(((double) (k_786) * Rt.n(Rt.add(e.H_781, Rt.box(1))))));
					boolean done_789 = false;
					if ((((((k_786 == 0) && ((double) (k_786) < (Rt.n(e.n_782) - 1.0))) && !Rt.same(rt.get(e.r_780, "u"), 4)) && ((Math.max(Rt.n(rt.get(e.r_780, "w")), Rt.n(rt.get(e.r_780, "d"))) - 2.0) > Rt.n(Rt.add(e.H_781, Rt.box(1))))) && (Math.min(Rt.n(rt.get(e.r_780, "w")), Rt.n(rt.get(e.r_780, "d"))) > 5.0))) {
						{
							S790 s790 = new S790(s787);
							s790.e_791 = 0;
							boolean g790 = false;
							for (; Rt.yes; ) {
								if (g790) {
									S790 k790 = new S790(s790.up);
									k790.e_791 = s790.e_791;
									s790 = k790;
									Rt.drop((s790.e_791++));
								}
								g790 = true;
								if (!((((double) (s790.e_791) < 4.0) && !(done_789)))) break;
								{
									Object p_793 = Rt.U;
									Object q_794 = Rt.U;
									Rt.drop(Rt.last(Rt.last(Rt.last((t1442 = rt.row(rt.at(u3.DR_12, s790.e_791))), (p_793 = rt.at(t1442, 0))), (q_794 = rt.at(t1442, 1))), t1442));
									double len_795 = ((Rt.truthy(((double) (s790.e_791) % 2.0)) ? Rt.n(rt.get(e.r_780, "d")) : Rt.n(rt.get(e.r_780, "w"))) - 2.0);
									if ((len_795 <= Rt.n(Rt.add(e.H_781, Rt.box(1))))) {
										continue;
									}
									{
										int side_797 = 0;
										for (; (((double) (side_797) < 2.0) && !(done_789)); Rt.drop((side_797++))) {
											{
												Object X_799 = (Rt.truthy(((double) (s790.e_791) % 2.0)) ? (((side_797) != 0) ? Rt.box((Rt.n(Rt.add(rt.get(e.r_780, "x"), rt.get(e.r_780, "w"))) - 2.0)) : Rt.add(rt.get(e.r_780, "x"), Rt.box(1))) : ((s790.e_791 == 0) ? Rt.add(rt.get(e.r_780, "x"), Rt.box(2)) : Rt.box((Rt.n(Rt.add(rt.get(e.r_780, "x"), rt.get(e.r_780, "w"))) - 3.0))));
												Object Z_800 = (Rt.truthy(((double) (s790.e_791) % 2.0)) ? ((s790.e_791 == 1) ? Rt.add(rt.get(e.r_780, "z"), Rt.box(2)) : Rt.box((Rt.n(Rt.add(rt.get(e.r_780, "z"), rt.get(e.r_780, "d"))) - 3.0))) : (((side_797) != 0) ? Rt.box((Rt.n(Rt.add(rt.get(e.r_780, "z"), rt.get(e.r_780, "d"))) - 2.0)) : Rt.add(rt.get(e.r_780, "z"), Rt.box(1))));
												Object L_801 = Rt.arr();
												{
													int j_803 = 0;
													for (; ((double) (j_803) <= Rt.n(e.H_781)); Rt.drop((j_803++))) {
														Rt.drop(rt.m_push(L_801, Rt.arr(Rt.add(X_799, Rt.box((Rt.n(p_793) * (double) (j_803)))), Rt.add(Z_800, Rt.box((Rt.n(q_794) * (double) (j_803)))))));
													}
												}
												if ((!(okay765_126(u620, u776.o_777, s787.y0_788, L_801)) || rt.m_some(L_801, new Fn(s790, "anonymous", 1, (f, n, a, b, c, r) -> anonymous804_129((S790) f, a))))) {
													continue;
												}
												Rt.drop(rt.m_forEach(L_801, new Fn(s790, "anonymous", 2, (f, n, a, b, c, r) -> anonymous812_130((S790) f, a, b))));
												Rt.drop(must665_110(u620, Rt.box((Rt.n(X_799) - Rt.n(p_793))), s787.y0_788, Rt.box((Rt.n(Z_800) - Rt.n(q_794)))));
												done_789 = true;
											}
										}
									}
								}
							}
						}
					}
					if (!(done_789)) {
						{
							Object T_821 = Rt.arr();
							for (It i823 = rt.iter(cells714_122(u620, u776.o_777, s787.y0_788)); i823.next(); ) {
								S823 s823 = new S823(s787);
								Rt.drop(Rt.last(Rt.last(Rt.last((t1444 = rt.row(i823.v)), (s823.x_824 = rt.at(t1444, 0))), (s823.z_825 = rt.at(t1444, 1))), t1444));
								{
									int e_827 = 0;
									for (; ((double) (e_827) < 4.0); Rt.drop((e_827++))) {
										{
											boolean ok_829 = (!(Rt.truthy(rt.at(u620.keep_624, K659_110(u620, s823.x_824, s787.y0_788, s823.z_825)))) && !((!Rt.same(rt.get(rt.get(u776.o_777, "r"), "u"), 4) && rt.m_some(u99.info_126, new Fn(s823, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous830_131((S823) f, a)))))));
											{
												int y_835 = 1;
												for (; (((double) (y_835) <= Rt.n(Rt.add(e.H_781, Rt.box(1)))) && ok_829); Rt.drop((y_835++))) {
													if (!(Rt.truthy(wallAt757_125(u620, s823.x_824, Rt.add(s787.y0_788, Rt.box(y_835)), s823.z_825, e_827)))) {
														ok_829 = false;
													}
												}
											}
											if ((ok_829 && (((double) (k_786) + (double) (1)) < Rt.n(e.n_782)))) {
												{
													Object g_837 = get187_29(u99, s823.x_824, Rt.add(Rt.add(s787.y0_788, e.H_781), Rt.box(1)), s823.z_825);
													if ((!(Rt.truthy(g_837)) || Rt.truthy(rt.at(u620.keep_624, K659_110(u620, s823.x_824, Rt.add(Rt.add(s787.y0_788, e.H_781), Rt.box(1)), s823.z_825))))) {
														ok_829 = false;
													}
												}
											}
											if ((ok_829 && joined726_123(u620, u776.o_777, s787.y0_788, Rt.arr(Rt.arr(s823.x_824, s823.z_825))))) {
												Rt.drop(rt.m_push(T_821, Rt.arr(s823.x_824, s823.z_825, Rt.box(e_827))));
											}
										}
									}
								}
							}
							Object c_822 = (Rt.truthy((t1446 = rt.m_find(T_821, new Fn(s787, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous838_132((S787) f, a)))))) ? t1446 : rt.at(T_821, 0));
							if (Rt.truthy(c_822)) {
								{
									boolean flatR_843 = (k_786 == (Rt.n(e.n_782) - 1.0));
									{
										int y_845 = 1;
										for (; ((double) (y_845) <= Rt.n(Rt.add(e.H_781, Rt.box(1)))); Rt.drop((y_845++))) {
											Rt.drop(IN646_108(u620, rt.at(c_822, 0), Rt.add(s787.y0_788, Rt.box(y_845)), rt.at(c_822, 1), "ladder", "", Rt.box((Rt.n(Rt.add(rt.at(c_822, 2), Rt.box(2))) % 4.0)), Rt.U, Rt.U));
										}
									}
									if (flatR_843) {
										Rt.drop(del193_29(u99, rt.at(c_822, 0), Rt.add(Rt.add(s787.y0_788, e.H_781), Rt.box(2)), rt.at(c_822, 1)));
									}
									e.last_779 = Rt.add(Rt.box((rt.nat(c_822, 0) * 16.0)), rt.at(c_822, 1));
									for (It i846 = rt.iter(u3.DR_12); i846.next(); ) {
										Object s_847 = i846.v;
										if ((Rt.truthy(get187_29(u99, Rt.add(rt.at(c_822, 0), rt.at(s_847, 0)), Rt.add(Rt.add(s787.y0_788, e.H_781), Rt.box(1)), Rt.add(rt.at(c_822, 1), rt.at(s_847, 1)))) && inR216_32(u99, e.r_780, Rt.add(rt.at(c_822, 0), rt.at(s_847, 0)), Rt.add(rt.at(c_822, 1), rt.at(s_847, 1))))) {
											{
												Rt.drop(must665_110(u620, Rt.add(rt.at(c_822, 0), rt.at(s_847, 0)), Rt.add(Rt.add(s787.y0_788, e.H_781), Rt.box(1)), Rt.add(rt.at(c_822, 1), rt.at(s_847, 1))));
												break;
											}
										}
									}
									if (flatR_843) {
										Rt.drop(rt.m_push(u99.spots_112, Rt.ob(H1415, "roof", clamp42_14(u3, Rt.add(rt.at(c_822, 0), Rt.box((Rt.lt(rt.at(c_822, 0), Rt.add(rt.get(e.r_780, "x"), Rt.box((Rt.n(rt.get(e.r_780, "w")) / 2.0)))) ? 1 : (-1)))), 0, 15), Rt.add(rt.get(u776.o_777, "top"), Rt.box(1)), rt.at(c_822, 1), rt.get(u99.h_105, "f"))));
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
	static Object furnish618630_120(S620 e) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		Object t1441 = Rt.U; Object t1449 = Rt.U;
		Rt.drop(must665_110(e, Rt.box((u99.dx_128 - rt.nat(rt.at(u3.DR_12, rt.get(u99.h_105, "f")), 0))), u99.F0_124, Rt.box(((double) (u99.dz_129) - rt.nat(rt.at(u3.DR_12, rt.get(u99.h_105, "f")), 1)))));
		if (Rt.truthy(u99.fire_153)) {
			Rt.drop(must665_110(e, Rt.add(rt.get(u99.fire_153, "x"), rt.at(rt.at(u3.DR_12, rt.get(u99.fire_153, "f")), 0)), u99.F0_124, Rt.add(rt.get(u99.fire_153, "z"), rt.at(rt.at(u3.DR_12, rt.get(u99.fire_153, "f")), 1))));
		}
		for (It i776 = rt.iter(u99.info_126); i776.next(); ) {
			S776 s776 = new S776(e);
			Rt.drop((s776.o_777 = i776.v));
			{
				S778 s778 = new S778(s776);
				s778.last_779 = Rt.box((-1));
				Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t1441 = s776.o_777), (s778.r_780 = rt.get(t1441, "r"))), (s778.H_781 = rt.get(t1441, "H"))), (s778.n_782 = rt.get(t1441, "n"))), t1441));
				s778.up_783 = ((Rt.is(rt.get(s776.o_777, "kind"), "flat") && Rt.same(s776.o_777, u99.hall_127)) ? s778.n_782 : Rt.box((Rt.n(s778.n_782) - 1.0)));
				furnish618784_128(s778);
			}
		}
		e.beds_637 = Math.min(8.0, Math.max((Rt.truthy(u99.home_101) ? Rt.n(rt.get(u99.h_105, "n")) : 2.0), 1.0));
		e.nb_638 = 0;
		e.TOOL_642 = (Rt.truthy((t1449 = rt.at(Rt.ob(H1448, Rt.arr("workbench", "barrel"), Rt.arr("workbench", "oaklog", "barrel"), Rt.arr("furnace", "barrel", "chest"), Rt.arr("anvil", "furnace", "cauldron", "grindstone"), Rt.arr("workbench", "spruce", "cobble", "barrel"), Rt.arr("fullcauldron", "redpot", "bookshelf"), Rt.arr("chest", "barrel", "chest", "mapdesk"), Rt.arr("lectern", "bookshelf"), Rt.arr("lectern", "bookshelf", "bookshelf", "mapdesk"), Rt.arr("grindstone", "target", "chest"), Rt.arr("barrel", "loom", "barrel")), rt.get(u99.h_105, "j")))) ? t1449 : Rt.arr("workbench", "barrel"));
		e.sleep_643 = Rt.arr();
		e.shop_644 = rt.m_find(u99.info_126, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous915_141((S620) f, a))));
		for (It i919 = rt.iter(u99.info_126); i919.next(); ) {
			Object o_920 = i919.v;
			{
				if (((Rt.same(rt.get(rt.get(o_920, "r"), "u"), 4) || Rt.same(rt.get(rt.get(o_920, "r"), "u"), 2)) || Rt.same(rt.get(rt.get(o_920, "r"), "u"), 3))) {
					continue;
				}
				{
					int k_923 = (Rt.same(o_920, u99.hall_127) ? 1 : 0);
					for (; ((double) (k_923) < Rt.n(rt.get(o_920, "n"))); Rt.drop((k_923++))) {
						Rt.drop(rt.m_push(e.sleep_643, Rt.arr(o_920, Rt.add(u99.F0_124, Rt.box(((double) (k_923) * Rt.n(Rt.add(rt.get(o_920, "H"), Rt.box(1)))))))));
					}
				}
			}
		}
		for (It i924 = rt.iter(u99.info_126); i924.next(); ) {
			S924 s924 = new S924(e);
			Rt.drop((s924.o_925 = i924.v));
			if (Rt.same(rt.get(rt.get(s924.o_925, "r"), "u"), 2)) {
				{
					for (It i928 = rt.iter(Rt.arr("hay", "hay", "barrel")); i928.next(); ) {
						Object t_929 = i928.v;
						Rt.drop(thing864_134(e, s924.o_925, u99.F0_124, t_929, (Rt.is(t_929, "barrel") ? "work" : "")));
					}
					Object c_927 = rt.m_find(cells714_122(e, s924.o_925, u99.F0_124), new Fn(s924, "anonymous", 1, (f, n, a, b, c, r) -> anonymous930_142((S924) f, a)));
					if (Rt.truthy(c_927)) {
						Rt.drop(IN646_108(e, rt.at(c_927, 0), Rt.add(u99.F0_124, Rt.box(1)), rt.at(c_927, 1), "hay", Rt.U, Rt.U, Rt.U, Rt.U));
					}
				}
			} else {
				if (Rt.same(rt.get(rt.get(s924.o_925, "r"), "u"), 3)) {
					{
						Rt.drop(rt.m_forEach(e.TOOL_642, new Fn(s924, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous935_142((S924) f, a, b)))));
						Rt.drop(lamp895_137(e, s924.o_925, u99.F0_124));
					}
				} else {
					if (Rt.same(rt.get(rt.get(s924.o_925, "r"), "u"), 4)) {
						{
							Object y_941 = Rt.add(u99.F0_124, Rt.box(((Rt.n(rt.get(s924.o_925, "n")) - 1.0) * Rt.n(Rt.add(rt.get(s924.o_925, "H"), Rt.box(1))))));
							Rt.drop(thing864_134(e, s924.o_925, y_941, (((Rt.n(rt.get(u99.h_105, "c")) > 2.0) && own208_30(u99, "s")) ? "mapdesk" : "chest"), "work"));
							Rt.drop(lamp895_137(e, s924.o_925, y_941));
						}
					}
				}
			}
		}
		if (!(Rt.truthy(rt.len(e.sleep_643)))) {
			{
				Rt.drop(bed878_136(e, u99.hall_127, u99.F0_124));
				if ((e.beds_637 > 2.0)) {
					Rt.drop(bed878_136(e, u99.hall_127, u99.F0_124));
				}
			}
		}
		return Rt.GO;
	}
	static Object furnish618645_144(S620 e) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		Object t1452 = Rt.U; Object t1453 = Rt.U; Object t1454 = Rt.U; Object t1455 = Rt.U;
		if (Rt.truthy(u99.fire_153)) {
			Rt.drop(rt.m_push(u99.spots_112, Rt.ob(H1415, "hearth", Rt.add(rt.get(u99.fire_153, "x"), rt.at(rt.at(u3.DR_12, rt.get(u99.fire_153, "f")), 0)), Rt.add(u99.F0_124, Rt.box(1)), Rt.add(rt.get(u99.fire_153, "z"), rt.at(rt.at(u3.DR_12, rt.get(u99.fire_153, "f")), 1)), Rt.box((Rt.n(Rt.add(rt.get(u99.fire_153, "f"), Rt.box(2))) % 4.0)))));
		}
		Rt.drop(thing864_134(e, u99.hall_127, u99.F0_124, "chest", "chest"));
		if ((!(Rt.truthy(e.shop_644)) && !Rt.is(rt.at(e.TOOL_642, 0), "spruce"))) {
			Rt.drop(thing864_134(e, u99.hall_127, u99.F0_124, rt.at(e.TOOL_642, 0), "work"));
		}
		{
			S943 s943 = new S943(e);
			s943.o_944 = u99.hall_127;
			Object L_945 = rt.m_filter(cells714_122(e, s943.o_944, u99.F0_124), new Fn(s943, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous949_146((S943) f, a))));
			s943.cx_946 = Rt.add(rt.get(rt.get(s943.o_944, "r"), "x"), Rt.box(((Rt.n(rt.get(rt.get(s943.o_944, "r"), "w")) - 1.0) / 2.0)));
			s943.cz_947 = Rt.add(rt.get(rt.get(s943.o_944, "r"), "z"), Rt.box(((Rt.n(rt.get(rt.get(s943.o_944, "r"), "d")) - 1.0) / 2.0)));
			Rt.drop(rt.m_sort(L_945, new Fn(s943, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous953_146((S943) f, a, b)))));
			Object c_948 = rt.at(L_945, 0);
			if (Rt.truthy(c_948)) {
				{
					Rt.drop(IN646_108(e, rt.at(c_948, 0), Rt.add(u99.F0_124, Rt.box(1)), rt.at(c_948, 1), u99.board_133, "sl", Rt.box(1), Rt.U, Rt.U));
					if ((!(Rt.truthy(get187_29(u99, rt.at(c_948, 0), Rt.add(u99.F0_124, Rt.box(2)), rt.at(c_948, 1)))) && (Rt.n(rt.get(u99.hall_127, "H")) > 3.0))) {
						Rt.drop(IN646_108(e, rt.at(c_948, 0), Rt.add(u99.F0_124, Rt.box(2)), rt.at(c_948, 1), rt.at(Rt.arr("candle", "redpot", "cake", "candle", "fernpot"), (Rt.n(rt.get(u99.b_104, "id")) % 5.0)), Rt.U, Rt.U, Rt.U, Rt.U));
					}
					int n_959 = 0;
					{
						int e_961 = 0;
						for (; (((double) (e_961) < 4.0) && ((double) (n_959) < 2.0)); Rt.drop((e_961++))) {
							{
								Object x_963 = Rt.add(rt.at(c_948, 0), rt.at(rt.at(u3.DR_12, e_961), 0));
								Object z_964 = Rt.add(rt.at(c_948, 1), rt.at(rt.at(u3.DR_12, e_961), 1));
								if (okay765_126(e, s943.o_944, u99.F0_124, Rt.arr(Rt.arr(x_963, z_964)))) {
									{
										Rt.drop(IN646_108(e, x_963, Rt.add(u99.F0_124, Rt.box(1)), z_964, u99.board_133, "st", Rt.box(e_961), Rt.U, Rt.U));
										Rt.drop((n_959++));
										Rt.drop(rt.m_push(u99.spots_112, Rt.ob(H1415, "seat", x_963, Rt.add(u99.F0_124, Rt.box(1)), z_964, Rt.box((((double) (e_961) + (double) (2)) % 4.0)))));
									}
								}
							}
						}
					}
				}
			}
		}
		Rt.drop(thing864_134(e, u99.hall_127, u99.F0_124, "cauldron", Rt.U));
		if ((own208_30(u99, "s") && (Rt.n(rt.get(u99.h_105, "c")) > 1.0))) {
			Rt.drop(thing864_134(e, u99.hall_127, u99.F0_124, "bookshelf", Rt.U));
		}
		if (((Rt.n(rt.get(rt.get(u99.hall_127, "r"), "w")) * Rt.n(rt.get(rt.get(u99.hall_127, "r"), "d"))) > 40.0)) {
			Rt.drop(thing864_134(e, u99.hall_127, u99.F0_124, "barrel", Rt.U));
		}
		Rt.drop(lamp895_137(e, u99.hall_127, u99.F0_124));
		if (Rt.truthy(rt.len(e.sleep_643))) {
			{
				double left_967 = e.beds_637;
				{
					int pass_969 = 0;
					for (; (((double) (pass_969) < 3.0) && (left_967 > 0.0)); Rt.drop((pass_969++))) {
						for (It i970 = rt.iter(e.sleep_643); i970.next(); ) {
							Object o_971 = Rt.U;
							Object y_972 = Rt.U;
							Rt.drop(Rt.last(Rt.last(Rt.last((t1452 = rt.row(i970.v)), (o_971 = rt.at(t1452, 0))), (y_972 = rt.at(t1452, 1))), t1452));
							if (((left_967 > 0.0) && bed878_136(e, o_971, y_972))) {
								Rt.drop((left_967--));
							}
						}
					}
				}
				for (It i973 = rt.iter(e.sleep_643); i973.next(); ) {
					Object o_974 = Rt.U;
					Object y_975 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last((t1454 = rt.row(i973.v)), (o_974 = rt.at(t1454, 0))), (y_975 = rt.at(t1454, 1))), t1454));
					{
						Rt.drop(thing864_134(e, o_974, y_975, "chest", "chest"));
						if ((own208_30(u99, "s") && (Rt.n(rt.get(u99.h_105, "c")) > 2.0))) {
							Rt.drop(thing864_134(e, o_974, y_975, "bookshelf", Rt.U));
						}
						Rt.drop(lamp895_137(e, o_974, y_975));
						Rt.drop(rug903_138(e, o_974, y_975));
					}
				}
				if ((left_967 > 0.0)) {
					Rt.drop(bed878_136(e, u99.hall_127, u99.F0_124));
				}
			}
		}
		return Rt.GO;
	}
	static Object furnish618_107(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		S620 s620 = new S620(e);
		s620.col_621 = rt.at(u3.COL_4, rt.get(e.t0_123, "col"));
		s620.alt_622 = rt.at(u3.COL_4, (Rt.n(Rt.add(rt.get(e.t0_123, "col"), Rt.box(3))) % 8.0));
		s620.keep_624 = Rt.ob();
		s620.ways_627 = Rt.ob();
		s620.conn_628 = Rt.arr(Rt.box(true));
		furnish618629_111(s620);
		furnish618630_120(s620);
		furnish618645_144(s620);
		return Rt.U;
	}
	static Object IN646_108(S620 e, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_649 = p0;
		Object y_650 = p1;
		Object z_651 = p2;
		Object t_652 = p3;
		Object s_653 = p4;
		Object r_654 = p5;
		Object c_655 = p6;
		Object d_656 = p7;
		Object p_657 = put174_28(u99, x_649, y_650, z_651, t_652, s_653, r_654, c_655);
		if (Rt.truthy(p_657)) {
			{
				Rt.drop(rt.set(p_657, "i", Rt.box(1)));
				Rt.drop(rt.set(p_657, "d", d_656));
			}
		}
		return p_657;
	}
	static Object K659_110(S620 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_662 = p0;
		Object y_663 = p1;
		Object z_664 = p2;
		return Rt.add(Rt.add(x_662, Rt.box((Rt.n(z_664) * 16.0))), Rt.box(((Rt.n(y_663) - u99.yb_107) * 256.0)));
	}
	static Object must665_110(S620 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object x_668 = p0;
		Object y_669 = p1;
		Object z_670 = p2;
		Rt.drop(rt.nput(e.keep_624, K659_110(e, x_668, y_669, z_670), (double) (1)));
		return Rt.U;
	}
	static Object cells714_122(S620 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		double t1456 = 0; double t1457 = 0;
		Object o_717 = p0;
		Object y_718 = p1;
		Object L_719 = Rt.arr();
		{
			Object z_721 = Rt.add(rt.get(rt.get(o_717, "r"), "z"), Rt.box(1));
			for (; (Rt.n(z_721) < (Rt.n(Rt.add(rt.get(rt.get(o_717, "r"), "z"), rt.get(rt.get(o_717, "r"), "d"))) - 1.0)); Rt.drop(Rt.last(z_721 = Rt.box((t1456 = Rt.n(z_721)) + 1), t1456))) {
				{
					Object x_723 = Rt.add(rt.get(rt.get(o_717, "r"), "x"), Rt.box(1));
					for (; (Rt.n(x_723) < (Rt.n(Rt.add(rt.get(rt.get(o_717, "r"), "x"), rt.get(rt.get(o_717, "r"), "w"))) - 1.0)); Rt.drop(Rt.last(x_723 = Rt.box((t1457 = Rt.n(x_723)) + 1), t1457))) {
						{
							Object g_725 = get187_29(u99, x_723, y_718, z_721);
							if (((!(Rt.truthy(get187_29(u99, x_723, Rt.add(y_718, Rt.box(1)), z_721))) && Rt.truthy(g_725)) && !(Rt.truthy(rt.get(g_725, "s"))))) {
								Rt.drop(rt.m_push(L_719, Rt.arr(x_723, z_721)));
							}
						}
					}
				}
			}
		}
		return L_719;
	}
	static boolean joined726_123(S620 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		double t1458 = 0; double t1459 = 0;
		Object o_729 = p0;
		Object y_730 = p1;
		Object gone_731 = p2;
		Object r_732 = rt.get(o_729, "r");
		int n_733 = 0;
		int k_734 = 0;
		Object first_735 = Rt.box((-1));
		{
			Object z_737 = rt.get(r_732, "z");
			for (; Rt.lt(z_737, Rt.add(rt.get(r_732, "z"), rt.get(r_732, "d"))); Rt.drop(Rt.last(z_737 = Rt.box((t1458 = Rt.n(z_737)) + 1), t1458))) {
				{
					Object x_739 = rt.get(r_732, "x");
					for (; Rt.lt(x_739, Rt.add(rt.get(r_732, "x"), rt.get(r_732, "w"))); Rt.drop(Rt.last(x_739 = Rt.box((t1459 = Rt.n(x_739)) + 1), t1459))) {
						{
							int ok_741 = 0;
							if ((((Rt.gt(x_739, rt.get(r_732, "x")) && Rt.gt(z_737, rt.get(r_732, "z"))) && (Rt.n(x_739) < (Rt.n(Rt.add(rt.get(r_732, "x"), rt.get(r_732, "w"))) - 1.0))) && (Rt.n(z_737) < (Rt.n(Rt.add(rt.get(r_732, "z"), rt.get(r_732, "d"))) - 1.0)))) {
								{
									Object g_744 = get187_29(u99, x_739, y_730, z_737);
									if (((Rt.truthy(g_744) && !(Rt.truthy(rt.get(g_744, "s")))) && !(Rt.truthy(get187_29(u99, x_739, Rt.add(y_730, Rt.box(1)), z_737))))) {
										{
											ok_741 = 1;
											for (It i746 = rt.iter(gone_731); i746.next(); ) {
												Object c_747 = i746.v;
												if ((Rt.same(rt.at(c_747, 0), x_739) && Rt.same(rt.at(c_747, 1), z_737))) {
													ok_741 = 0;
												}
											}
										}
									}
								}
							}
							Object i_742 = Rt.add(x_739, Rt.box((Rt.n(z_737) * 16.0)));
							Rt.drop(rt.nput(u3.WALK_22, i_742, (double) (ok_741)));
							if (((ok_741) != 0)) {
								{
									Rt.drop((n_733++));
									first_735 = i_742;
								}
							}
						}
					}
				}
			}
		}
		if (!(((n_733) != 0))) {
			return true;
		}
		Rt.drop(rt.put(u3.WQ_23, (k_734++), first_735));
		Rt.drop(rt.nput(u3.WALK_22, first_735, (double) (0)));
		{
			int i_750 = 0;
			for (; ((double) (i_750) < (double) (k_734)); Rt.drop((i_750++))) {
				{
					Object c_752 = rt.at(u3.WQ_23, i_750);
					if (Rt.truthy(rt.at(u3.WALK_22, Rt.add(c_752, Rt.box(1))))) {
						{
							Rt.drop(rt.nput(u3.WALK_22, Rt.add(c_752, Rt.box(1)), (double) (0)));
							Rt.drop(rt.put(u3.WQ_23, (k_734++), Rt.add(c_752, Rt.box(1))));
						}
					}
					if (Rt.truthy(rt.at(u3.WALK_22, (Rt.n(c_752) - 1.0)))) {
						{
							Rt.drop(rt.nput(u3.WALK_22, (Rt.n(c_752) - 1.0), (double) (0)));
							Rt.drop(rt.nput(u3.WQ_23, (k_734++), (Rt.n(c_752) - 1.0)));
						}
					}
					if (Rt.truthy(rt.at(u3.WALK_22, Rt.add(c_752, Rt.box(16))))) {
						{
							Rt.drop(rt.nput(u3.WALK_22, Rt.add(c_752, Rt.box(16)), (double) (0)));
							Rt.drop(rt.put(u3.WQ_23, (k_734++), Rt.add(c_752, Rt.box(16))));
						}
					}
					if (Rt.truthy(rt.at(u3.WALK_22, (Rt.n(c_752) - 16.0)))) {
						{
							Rt.drop(rt.nput(u3.WALK_22, (Rt.n(c_752) - 16.0), (double) (0)));
							Rt.drop(rt.nput(u3.WQ_23, (k_734++), (Rt.n(c_752) - 16.0)));
						}
					}
				}
			}
		}
		return (k_734 == n_733);
	}
	static Object wallAt757_125(S620 e, Object p0, Object p1, Object p2, int p3) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		Object t1460 = Rt.U; Object t1461 = Rt.U; Object t1462 = Rt.U; Object t1463 = Rt.U;
		Object x_760 = p0;
		Object y_761 = p1;
		Object z_762 = p2;
		int e_763 = p3;
		Object g_764 = get187_29(u99, Rt.add(x_760, rt.at(rt.at(u3.DR_12, e_763), 0)), y_761, Rt.add(z_762, rt.at(rt.at(u3.DR_12, e_763), 1)));
		return (Rt.truthy((t1463 = (Rt.truthy((t1462 = (Rt.truthy((t1461 = (Rt.truthy((t1460 = g_764)) ? Rt.box(!(Rt.truthy(rt.get(g_764, "s")))) : t1460))) ? Rt.box(!Rt.is(rt.get(g_764, "t"), "hearth")) : t1461))) ? Rt.box(!Rt.is(rt.get(g_764, "t"), "chest")) : t1462))) ? Rt.box(!(Rt.truthy(rt.get(g_764, "i")))) : t1463);
	}
	static boolean okay765_126(S620 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object t1464 = Rt.U; Object t1465 = Rt.U;
		Object o_768 = p0;
		Object y_769 = p1;
		Object L_770 = p2;
		for (It i771 = rt.iter(L_770); i771.next(); ) {
			Object x_772 = Rt.U;
			Object z_773 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t1464 = rt.row(i771.v)), (x_772 = rt.at(t1464, 0))), (z_773 = rt.at(t1464, 1))), t1464));
			{
				Object g_775 = get187_29(u99, x_772, y_769, z_773);
				if (((((!(inR216_32(u99, rt.get(o_768, "r"), x_772, z_773)) || Rt.truthy(get187_29(u99, x_772, Rt.add(y_769, Rt.box(1)), z_773))) || !(Rt.truthy(g_775))) || Rt.truthy(rt.get(g_775, "s"))) || Rt.truthy(rt.at(e.keep_624, K659_110(e, x_772, y_769, z_773))))) {
					return false;
				}
			}
		}
		return joined726_123(e, o_768, y_769, L_770);
	}
	static Object anonymous804_129(S790 e, Object p0) {
		final Rt rt = e.rt;
		final S620 u620 = e.up.up.up.up;
		final S787 u787 = e.up;
		final S778 u778 = e.up.up;
		final S99 u99 = e.up.up.up.up.up;
		Object t1466 = Rt.U;
		S806 s806 = new S806(e);
		s806.c_807 = p0;
		return (Rt.truthy((t1466 = rt.at(u620.keep_624, K659_110(u620, rt.at(s806.c_807, 0), Rt.add(Rt.add(u787.y0_788, u778.H_781), Rt.box(1)), rt.at(s806.c_807, 1))))) ? t1466 : Rt.box(rt.m_some(u99.info_126, new Fn(s806, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous808_129((S806) f, a))))));
	}
	static boolean anonymous808_129(S806 e, Object p0) {
		final Rt rt = e.rt;
		final S776 u776 = e.up.up.up.up;
		final S99 u99 = e.up.up.up.up.up.up;
		Object v_811 = p0;
		return (!Rt.same(v_811, u776.o_777) && inR216_32(u99, rt.get(v_811, "r"), rt.at(e.c_807, 0), rt.at(e.c_807, 1)));
	}
	static Object anonymous812_130(S790 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S620 u620 = e.up.up.up.up;
		final S787 u787 = e.up;
		final S99 u99 = e.up.up.up.up.up;
		final S778 u778 = e.up.up;
		Object t1467 = Rt.U; Object t1468 = Rt.U;
		Object x_815 = Rt.U;
		Object z_816 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t1467 = rt.row(p0)), (x_815 = rt.at(t1467, 0))), (z_816 = rt.at(t1467, 1))), t1467));
		Object j_817 = p1;
		{
			int y_819 = 1;
			for (; ((double) (y_819) <= Rt.n(j_817)); Rt.drop((y_819++))) {
				Rt.drop(IN646_108(u620, x_815, Rt.add(u787.y0_788, Rt.box(y_819)), z_816, u99.board_133, Rt.U, Rt.U, Rt.U, Rt.U));
			}
		}
		if ((Rt.n(j_817) >= (Rt.n(u778.H_781) - 2.0))) {
			Rt.drop(del193_29(u99, x_815, Rt.add(Rt.add(u787.y0_788, u778.H_781), Rt.box(1)), z_816));
		}
		Rt.drop(IN646_108(u620, x_815, Rt.add(Rt.add(u787.y0_788, Rt.box(1)), j_817), z_816, u99.board_133, "st", Rt.box(e.e_791), Rt.U, Rt.U));
		return Rt.U;
	}
	static boolean anonymous830_131(S823 e, Object p0) {
		final Rt rt = e.rt;
		final S776 u776 = e.up.up.up;
		final S99 u99 = e.up.up.up.up.up;
		Object v_833 = p0;
		return (!Rt.same(v_833, u776.o_777) && onR222_32(u99, rt.get(v_833, "r"), e.x_824, e.z_825));
	}
	static boolean anonymous838_132(S787 e, Object p0) {
		final Rt rt = e.rt;
		final S778 u778 = e.up;
		Object c_841 = p0;
		return !Rt.same(Rt.add(Rt.box((rt.nat(c_841, 0) * 16.0)), rt.at(c_841, 1)), u778.last_779);
	}
	static boolean against849_133(S620 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object t1469 = Rt.U; Object t1470 = Rt.U;
		Object o_852 = p0;
		Object y_853 = p1;
		Object fn_854 = p2;
		Object L_855 = cells714_122(e, o_852, y_853);
		Object s_856 = rt.callM(u99.R_110, "i", Rt.box(Math.max(1.0, rt.nlen(L_855))));
		{
			int i_858 = 0;
			for (; ((double) (i_858) < rt.nlen(L_855)); Rt.drop((i_858++))) {
				{
					Object x_860 = Rt.U;
					Object z_861 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last((t1469 = rt.row(rt.at(L_855, (Rt.n(Rt.add(Rt.box(i_858), s_856)) % rt.nlen(L_855))))), (x_860 = rt.at(t1469, 0))), (z_861 = rt.at(t1469, 1))), t1469));
					{
						int e_863 = 0;
						for (; ((double) (e_863) < 4.0); Rt.drop((e_863++))) {
							if (((Rt.truthy(wallAt757_125(e, x_860, Rt.add(y_853, Rt.box(1)), z_861, e_863)) && okay765_126(e, o_852, y_853, Rt.arr(Rt.arr(x_860, z_861)))) && !Rt.same(rt.call(fn_854, x_860, z_861, Rt.box((((double) (e_863) + (double) (2)) % 4.0))), false))) {
								return true;
							}
						}
					}
				}
			}
		}
		return false;
	}
	static boolean thing864_134(S620 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		S866 s866 = new S866(e);
		Object o_867 = p0;
		s866.y_868 = p1;
		s866.t_869 = p2;
		s866.k_870 = p3;
		return against849_133(e, o_867, s866.y_868, new Fn(s866, "anonymous", 3, (f, n, a, b, c, r) -> anonymous871_134((S866) f, a, b, c)));
	}
	static Object anonymous871_134(S866 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S99 u99 = e.up.up;
		final S3 u3 = e.up.up.up;
		final S620 u620 = e.up;
		Object t1471 = Rt.U;
		Object x_874 = p0;
		Object z_875 = p1;
		Object r_876 = p2;
		Object p_877 = rt.get((Rt.truthy((t1471 = get187_29(u99, Rt.add(x_874, rt.at(rt.at(u3.DR_12, (Rt.n(Rt.add(r_876, Rt.box(2))) % 4.0)), 0)), Rt.add(e.y_868, Rt.box(2)), Rt.add(z_875, rt.at(rt.at(u3.DR_12, (Rt.n(Rt.add(r_876, Rt.box(2))) % 4.0)), 1))))) ? t1471 : Rt.ob()), "w");
		if ((Rt.truthy(p_877) && (Rt.is(e.t_869, "bookshelf") || Rt.is(e.t_869, "loom")))) {
			return Rt.box(false);
		}
		Rt.drop(IN646_108(u620, x_874, Rt.add(e.y_868, Rt.box(1)), z_875, e.t_869, "", r_876, Rt.U, Rt.U));
		if (Rt.truthy(e.k_870)) {
			Rt.drop(rt.m_push(u99.spots_112, Rt.ob(H1415, e.k_870, Rt.add(x_874, rt.at(rt.at(u3.DR_12, r_876), 0)), Rt.add(e.y_868, Rt.box(1)), Rt.add(z_875, rt.at(rt.at(u3.DR_12, r_876), 1)), Rt.box((Rt.n(Rt.add(r_876, Rt.box(2))) % 4.0)))));
		}
		return Rt.U;
	}
	static boolean bed878_136(S620 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S880 s880 = new S880(e);
		s880.o_881 = p0;
		s880.y_882 = p1;
		return against849_133(e, s880.o_881, s880.y_882, new Fn(s880, "anonymous", 3, (f, n, a, b, c, r) -> anonymous883_136((S880) f, a, b, c)));
	}
	static Object anonymous883_136(S880 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up.up;
		final S620 u620 = e.up;
		final S99 u99 = e.up.up;
		Object x_886 = p0;
		Object z_887 = p1;
		Object r_888 = p2;
		Object x2_889 = Rt.add(x_886, rt.at(rt.at(u3.DR_12, r_888), 0));
		Object z2_890 = Rt.add(z_887, rt.at(rt.at(u3.DR_12, r_888), 1));
		if (!(okay765_126(u620, e.o_881, e.y_882, Rt.arr(Rt.arr(x_886, z_887), Rt.arr(x2_889, z2_890))))) {
			return Rt.box(false);
		}
		double e_891 = (Rt.n(Rt.add(r_888, Rt.box(2))) % 4.0);
		Object c_892 = (Rt.truthy(((double) ((u620.nb_638++)) % 2.0)) ? u620.alt_622 : u620.col_621);
		if (own208_30(u99, "b")) {
			{
				Rt.drop(IN646_108(u620, x_886, Rt.add(e.y_882, Rt.box(1)), z_887, "bedhead", "", Rt.box(e_891), c_892, Rt.U));
				Rt.drop(IN646_108(u620, x2_889, Rt.add(e.y_882, Rt.box(1)), z2_890, "bed", "", Rt.box(e_891), c_892, Rt.U));
			}
		} else {
			{
				Rt.drop(IN646_108(u620, x_886, Rt.add(e.y_882, Rt.box(1)), z_887, "hay", "sl", Rt.box(0), Rt.U, Rt.U));
				Rt.drop(IN646_108(u620, x2_889, Rt.add(e.y_882, Rt.box(1)), z2_890, "hay", "sl", Rt.box(0), Rt.U, Rt.U));
			}
		}
		Rt.drop(rt.m_push(u99.spots_112, Rt.ob(H1415, "bed", x_886, Rt.add(e.y_882, Rt.box(1)), z_887, Rt.box(e_891))));
		return Rt.U;
	}
	static Object lamp895_137(S620 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object o_898 = p0;
		Object y_899 = p1;
		Object x_900 = Rt.add(rt.get(rt.get(o_898, "r"), "x"), Rt.box((Rt.i32(Rt.n(rt.get(rt.get(o_898, "r"), "w"))) >> 1)));
		Object z_901 = Rt.add(rt.get(rt.get(o_898, "r"), "z"), Rt.box((Rt.i32(Rt.n(rt.get(rt.get(o_898, "r"), "d"))) >> 1)));
		Object g_902 = get187_29(u99, x_900, Rt.add(Rt.add(y_899, rt.get(o_898, "H")), Rt.box(1)), z_901);
		if (((Rt.truthy(g_902) && !(Rt.truthy(rt.get(g_902, "s")))) && !(Rt.truthy(get187_29(u99, x_900, Rt.add(y_899, rt.get(o_898, "H")), z_901))))) {
			Rt.drop(IN646_108(e, x_900, Rt.add(y_899, rt.get(o_898, "H")), z_901, "lantern", "la", Rt.U, Rt.U, Rt.U));
		}
		return Rt.U;
	}
	static Object rug903_138(S620 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		Object t1474 = Rt.U; Object t1475 = Rt.U;
		Object o_906 = p0;
		Object y_907 = p1;
		if ((Rt.n(rt.get(u99.h_105, "c")) < 2.0)) {
			return Rt.U;
		}
		Object x_908 = Rt.add(rt.get(rt.get(o_906, "r"), "x"), Rt.box((Rt.i32(Rt.n(rt.get(rt.get(o_906, "r"), "w"))) >> 1)));
		Object z_909 = Rt.add(rt.get(rt.get(o_906, "r"), "z"), Rt.box((Rt.i32(Rt.n(rt.get(rt.get(o_906, "r"), "d"))) >> 1)));
		for (It i910 = rt.iter(Rt.arr(Rt.arr(Rt.box(0), Rt.box(0)), Rt.arr(Rt.box(1), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box(1)), Rt.arr(Rt.box((-1)), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box((-1))))); i910.next(); ) {
			Object a_911 = Rt.U;
			Object c_912 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t1474 = rt.row(i910.v)), (a_911 = rt.at(t1474, 0))), (c_912 = rt.at(t1474, 1))), t1474));
			{
				Object g_914 = get187_29(u99, Rt.add(x_908, a_911), y_907, Rt.add(z_909, c_912));
				if (((((inR216_32(u99, rt.get(o_906, "r"), Rt.add(x_908, a_911), Rt.add(z_909, c_912)) && Rt.truthy(g_914)) && !(Rt.truthy(rt.get(g_914, "s")))) && !(Rt.truthy(get187_29(u99, Rt.add(x_908, a_911), Rt.add(y_907, Rt.box(1)), Rt.add(z_909, c_912))))) && (Rt.same(Rt.add(a_911, c_912), 0) || (Rt.n(rt.get(u99.h_105, "c")) > 2.0)))) {
					Rt.drop(IN646_108(e, Rt.add(x_908, a_911), Rt.add(y_907, Rt.box(1)), Rt.add(z_909, c_912), "wool", "fl", Rt.box(0), (Rt.truthy(Rt.add(a_911, c_912)) ? e.col_621 : u3.CREAM_5), Rt.U));
				}
			}
		}
		return Rt.U;
	}
	static boolean anonymous915_141(S620 e, Object p0) {
		final Rt rt = e.rt;
		Object o_918 = p0;
		return (Rt.same(rt.get(rt.get(o_918, "r"), "u"), 3) || Rt.same(rt.get(rt.get(o_918, "r"), "u"), 2));
	}
	static Object anonymous930_142(S924 e, Object p0) {
		final Rt rt = e.rt;
		final S99 u99 = e.up.up;
		final S620 u620 = e.up;
		boolean t1476 = false; Object t1477 = Rt.U;
		Object c_933 = p0;
		return (Rt.truthy((t1477 = ((t1476 = (get187_29(u99, rt.at(c_933, 0), Rt.add(u99.F0_124, Rt.box(1)), rt.at(c_933, 1)) == null)) ? wallAt757_125(u620, rt.at(c_933, 0), Rt.add(u99.F0_124, Rt.box(1)), rt.at(c_933, 1), 0) : Rt.box(t1476)))) ? Rt.box(okay765_126(u620, e.o_925, u99.F0_124, Rt.arr(c_933))) : t1477);
	}
	static boolean anonymous935_142(S924 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S620 u620 = e.up;
		final S99 u99 = e.up.up;
		Object t_938 = p0;
		Object i_939 = p1;
		return thing864_134(u620, e.o_925, u99.F0_124, t_938, ((Rt.n(i_939) < 2.0) ? "work" : ""));
	}
	static boolean anonymous949_146(S943 e, Object p0) {
		final Rt rt = e.rt;
		final S620 u620 = e.up;
		final S99 u99 = e.up.up;
		Object c_952 = p0;
		return okay765_126(u620, e.o_944, u99.F0_124, Rt.arr(c_952));
	}
	static double anonymous953_146(S943 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_956 = p0;
		Object c_957 = p1;
		return (((Math.abs((rt.nat(a_956, 0) - Rt.n(e.cx_946))) + Math.abs((rt.nat(a_956, 1) - Rt.n(e.cz_947)))) - Math.abs((rt.nat(c_957, 0) - Rt.n(e.cx_946)))) - Math.abs((rt.nat(c_957, 1) - Rt.n(e.cz_947))));
	}
	static Object yard977980_153(S979 e) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		Object t1478 = Rt.U;
		Object g_982 = rt.get(u99.h_105, "q");
		if (Rt.truthy(g_982)) {
			{
				double X_991 = (rt.nat(g_982, 0) % 16.0);
				int Z_992 = (Rt.i32(rt.nat(g_982, 0)) >> 4);
				double W_993 = (rt.nat(g_982, 1) % 16.0);
				int D_994 = (Rt.i32(rt.nat(g_982, 1)) >> 4);
				double gate_995 = (X_991 + (double) (1));
				{
					int z_997 = Z_992;
					for (; ((double) (z_997) < ((double) (Z_992) + (double) (D_994))); Rt.drop((z_997++))) {
						{
							double x_999 = X_991;
							for (; (x_999 < (X_991 + W_993)); Rt.drop((x_999++))) {
								{
									boolean e_1001 = ((((x_999 == X_991) || (z_997 == Z_992)) || (x_999 == ((X_991 + W_993) - 1.0))) || (z_997 == (((double) (Z_992) + (double) (D_994)) - 1.0)));
									if ((Rt.truthy(get187_29(u99, Rt.box(x_999), Rt.add(u99.gy_106, Rt.box(1)), Rt.box(z_997))) || within251_37(u99, Rt.box(x_999), Rt.box(z_997), Rt.add(u99.gy_106, Rt.box(1))))) {
										continue;
									}
									Rt.drop(put174_28(u99, Rt.box(x_999), u99.gy_106, Rt.box(z_997), (e_1001 ? "grass" : "farm"), (e_1001 ? "" : "lo"), Rt.U, Rt.U));
									if (e_1001) {
										{
											if (!(((x_999 == gate_995) && (z_997 == Z_992)))) {
												Rt.drop(put174_28(u99, Rt.box(x_999), Rt.add(u99.gy_106, Rt.box(1)), Rt.box(z_997), rt.get(u99.t0_123, "frame"), "fe", Rt.U, Rt.U));
											}
										}
									} else {
										if (((u99.poor_125) != 0)) {
											{
												if (Rt.truthy((((x_999 * 3.0) + (double) (z_997)) % 3.0))) {
													Rt.drop(put174_28(u99, Rt.box(x_999), Rt.add(u99.gy_106, Rt.box(1)), Rt.box(z_997), "tallgrass", "x", Rt.U, Rt.U));
												}
											}
										} else {
											if ((Rt.n(u99.season_108) < 3.0)) {
												{
													Object c_1005 = rt.at(g_982, 2);
													if ((!Rt.same(c_1005, 2) && Rt.same(u99.season_108, 0))) {
														{
															Rt.drop(put174_28(u99, Rt.box(x_999), Rt.add(u99.gy_106, Rt.box(1)), Rt.box(z_997), rt.at(Rt.arr("wheat1", "cabbage1", "", "beet1"), c_1005), "x", Rt.U, Rt.U));
															continue;
														}
													}
													Rt.drop(put174_28(u99, Rt.box(x_999), Rt.add(u99.gy_106, Rt.box(1)), Rt.box(z_997), (Rt.truthy((t1478 = rt.at(Rt.arr(((Rt.n(u99.season_108) < 2.0) ? "wheat2" : "wheat"), "cabbage", (Rt.truthy(((x_999 + (double) (z_997)) % 2.0)) ? "redflower" : "yelflower"), "beet"), c_1005))) ? t1478 : "wheat"), "x", Rt.U, Rt.U));
												}
											} else {
												if ((Rt.same(rt.at(g_982, 2), 1) && (((x_999 + (double) (z_997)) % 3.0) == 0))) {
													Rt.drop(put174_28(u99, Rt.box(x_999), Rt.add(u99.gy_106, Rt.box(1)), Rt.box(z_997), "cabbage", "x", Rt.U, Rt.U));
												}
											}
										}
									}
								}
							}
						}
					}
				}
				Rt.drop(rt.m_push(u99.spots_112, Rt.ob(H1415, "yard", Rt.box((X_991 + (double) (1))), Rt.add(u99.gy_106, Rt.box(1)), Rt.box(((double) (Z_992) + (double) ((((double) (D_994) > 3.0) ? 1 : 0)))), Rt.box(1))));
			}
		}
		if (has204_30(u99, "n")) {
			{
				for (It i1036 = rt.iter(Rt.arr(Rt.box((-2)), Rt.box(2), Rt.box((-3)), Rt.box(3))); i1036.next(); ) {
					Object s_1037 = i1036.v;
					{
						Object x_1039 = Rt.add(u99.ox_130, Rt.box((rt.nat(u99.sd_147, 0) * Rt.n(s_1037))));
						Object z_1040 = Rt.add(u99.oz_131, Rt.box((rt.nat(u99.sd_147, 1) * Rt.n(s_1037))));
						if ((((((!(Rt.truthy(get187_29(u99, x_1039, Rt.add(u99.gy_106, Rt.box(1)), z_1040))) && within251_37(u99, Rt.box((Rt.n(x_1039) - rt.nat(rt.at(u3.DR_12, rt.get(u99.h_105, "f")), 0))), Rt.box((Rt.n(z_1040) - rt.nat(rt.at(u3.DR_12, rt.get(u99.h_105, "f")), 1))), Rt.add(u99.gy_106, Rt.box(1)))) && (Rt.n(x_1039) > 0.0)) && (Rt.n(z_1040) > 0.0)) && (Rt.n(x_1039) < 15.0)) && (Rt.n(z_1040) < 15.0))) {
							{
								Rt.drop(put174_28(u99, x_1039, Rt.add(u99.gy_106, Rt.box(1)), z_1040, u99.board_133, "st", Rt.box(u99.back_148), Rt.U));
								Rt.drop(rt.m_push(u99.spots_112, Rt.ob(H1415, "bench", x_1039, Rt.add(u99.gy_106, Rt.box(1)), z_1040, rt.get(u99.h_105, "f"))));
								break;
							}
						}
					}
				}
			}
		}
		if ((has204_30(u99, "w") || Rt.same(u99.season_108, 3))) {
			Rt.drop(wallSide1007_155(e, 3, new Fn(e, "anonymous", 4, (f, n, a, b, c, r) -> anonymous1042_157((S979) f, a, b, c, Rt.arg(r, 3)))));
		}
		if (has204_30(u99, "h")) {
			Rt.drop(wallSide1007_155(e, 2, new Fn(e, "anonymous", 5, (f, n, a, b, c, r) -> anonymous1052_158((S979) f, a, b, c, Rt.arg(r, 3), Rt.arg(r, 4)))));
		}
		if (has204_30(u99, "s")) {
			Rt.drop(wallSide1007_155(e, 1, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous1060_159((S979) f, a, b))));
		}
		if ((!(Rt.truthy(rt.get(u99.h_105, "j"))) && rt.m_some(u99.info_126, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1065_160((S979) f, a)))))) {
			{
				S1069 s1069 = new S1069(e);
				s1069.o_1070 = rt.m_find(u99.info_126, new Fn(s1069, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1071_160((S1069) f, a))));
				Rt.drop(wallSide1007_155(e, 2, new Fn(s1069, "anonymous", 4, (f, n, a, b, c, r) -> anonymous1075_160((S1069) f, a, b, c, Rt.arg(r, 3)))));
			}
		}
		return Rt.GO;
	}
	static Object yard977984_161(S979 e) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		Object t1481 = Rt.U; Object t1482 = Rt.U;
		if (Rt.is(rt.get(u99.h_105, "j"), "mine")) {
			Rt.drop(wallSide1007_155(e, 2, new Fn(e, "anonymous", 4, (f, n, a, b, c, r) -> anonymous1082_161((S979) f, a, b, c, Rt.arg(r, 3)))));
		}
		if (Rt.is(rt.get(u99.h_105, "j"), "build")) {
			Rt.drop(wallSide1007_155(e, 2, new Fn(e, "anonymous", 4, (f, n, a, b, c, r) -> anonymous1089_161((S979) f, a, b, c, Rt.arg(r, 3)))));
		}
		if (((Rt.same(u99.season_108, 2) && !(Rt.truthy(rt.get(u99.h_105, "j")))) && Rt.truthy((Rt.n(rt.get(u99.b_104, "id")) % 2.0)))) {
			Rt.drop(wallSide1007_155(e, 1, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous1096_162((S979) f, a, b))));
		}
		if (has204_30(u99, "f")) {
			{
				for (It i1102 = rt.iter(Rt.arr(Rt.box(2), Rt.box((-2)), Rt.box(3), Rt.box((-3)))); i1102.next(); ) {
					Object s_1103 = i1102.v;
					{
						Object x_1105 = Rt.add(u99.ox_130, Rt.box((rt.nat(u99.sd_147, 0) * Rt.n(s_1103))));
						Object z_1106 = Rt.add(u99.oz_131, Rt.box((rt.nat(u99.sd_147, 1) * Rt.n(s_1103))));
						boolean ok_1107 = ((((Rt.n(x_1105) > 0.0) && (Rt.n(z_1106) > 0.0)) && (Rt.n(x_1105) < 15.0)) && (Rt.n(z_1106) < 15.0));
						{
							int y_1109 = 1;
							for (; (((double) (y_1109) < 7.0) && ok_1107); Rt.drop((y_1109++))) {
								if (Rt.truthy(get187_29(u99, x_1105, Rt.add(u99.gy_106, Rt.box(y_1109)), z_1106))) {
									ok_1107 = false;
								}
							}
						}
						if (!(ok_1107)) {
							continue;
						}
						{
							int y_1111 = 1;
							for (; ((double) (y_1111) < 5.0); Rt.drop((y_1111++))) {
								Rt.drop(put174_28(u99, x_1105, Rt.add(u99.gy_106, Rt.box(y_1111)), z_1106, u99.log_132, "fe", Rt.U, Rt.U));
							}
						}
						Rt.drop(put174_28(u99, x_1105, Rt.add(u99.gy_106, Rt.box(5)), z_1106, "flag", "", rt.get(u99.h_105, "f"), rt.at(u3.COL_4, rt.get(u99.t0_123, "col"))));
						break;
					}
				}
			}
		}
		if (((Rt.same(u99.season_108, 1) && (Rt.n(rt.get(u99.h_105, "n")) > 2.0)) && Rt.truthy((Rt.n(rt.get(u99.b_104, "id")) % 3.0)))) {
			{
				Object L_1113 = Rt.arr();
				{
					int z_1115 = 2;
					for (; ((double) (z_1115) < 14.0); Rt.drop((z_1115++))) {
						{
							int x_1117 = 2;
							for (; ((double) (x_1117) < 11.0); Rt.drop((x_1117++))) {
								{
									int e_1119 = 0;
									for (; ((double) (e_1119) < 2.0); Rt.drop((e_1119++))) {
										{
											int a_1121 = (((e_1119) != 0) ? 0 : 1);
											int c_1122 = (((e_1119) != 0) ? 1 : 0);
											boolean ok_1123 = true;
											{
												int j_1125 = 0;
												for (; (((double) (j_1125) < 4.0) && ok_1123); Rt.drop((j_1125++))) {
													{
														double X_1127 = ((double) (x_1117) + ((double) (a_1121) * (double) (j_1125)));
														double Z_1128 = ((double) (z_1115) + ((double) (c_1122) * (double) (j_1125)));
														if ((!(open985_153(e, Rt.box(X_1127), Rt.box(Z_1128))) || Rt.truthy(get187_29(u99, Rt.box(X_1127), Rt.add(u99.gy_106, Rt.box(3)), Rt.box(Z_1128))))) {
															ok_1123 = false;
														}
													}
												}
											}
											if (ok_1123) {
												Rt.drop(rt.m_push(L_1113, Rt.arr(Rt.box(x_1117), Rt.box(z_1115), Rt.box(a_1121), Rt.box(c_1122))));
											}
										}
									}
								}
							}
						}
					}
				}
				if (Rt.truthy(rt.len(L_1113))) {
					{
						Object x_1130 = Rt.U;
						Object z_1131 = Rt.U;
						Object a_1132 = Rt.U;
						Object c_1133 = Rt.U;
						Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t1481 = rt.row(rt.at(L_1113, rt.callM(u99.R_110, "i", rt.len(L_1113))))), (x_1130 = rt.at(t1481, 0))), (z_1131 = rt.at(t1481, 1))), (a_1132 = rt.at(t1481, 2))), (c_1133 = rt.at(t1481, 3))), t1481));
						{
							int j_1135 = 0;
							for (; ((double) (j_1135) < 4.0); Rt.drop((j_1135++))) {
								{
									Rt.drop(put174_28(u99, Rt.add(x_1130, Rt.box((Rt.n(a_1132) * (double) (j_1135)))), Rt.add(u99.gy_106, Rt.box(1)), Rt.add(z_1131, Rt.box((Rt.n(c_1133) * (double) (j_1135)))), u99.log_132, "fe", Rt.U, Rt.U));
									if ((j_1135 != 3)) {
										Rt.drop(put174_28(u99, Rt.add(x_1130, Rt.box((Rt.n(a_1132) * (double) (j_1135)))), Rt.add(u99.gy_106, Rt.box(2)), Rt.add(z_1131, Rt.box((Rt.n(c_1133) * (double) (j_1135)))), "wool", "fl", Rt.box(0), ((j_1135 == 1) ? u3.CREAM_5 : rt.at(u3.COL_4, (Rt.n(Rt.add(Rt.add(rt.get(u99.t0_123, "col"), Rt.box(1)), Rt.box(j_1135))) % 8.0)))));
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
	static Object yard977_152(S99 e) {
		final Rt rt = e.rt;
		S979 s979 = new S979(e);
		yard977980_153(s979);
		yard977984_161(s979);
		return Rt.U;
	}
	static boolean open985_153(S979 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		final S3 u3 = e.up.up;
		Object x_988 = p0;
		Object z_989 = p1;
		return (((((((((Rt.n(x_988) > 1.0) && (Rt.n(z_989) > 1.0)) && (Rt.n(x_988) < 14.0)) && (Rt.n(z_989) < 14.0)) && !(Rt.truthy(get187_29(u99, x_988, Rt.add(u99.gy_106, Rt.box(1)), z_989)))) && !(Rt.truthy(get187_29(u99, x_988, Rt.add(u99.gy_106, Rt.box(2)), z_989)))) && !(within251_37(u99, x_988, z_989, Rt.add(u99.gy_106, Rt.box(1))))) && !((Rt.same(x_988, u99.ox_130) && Rt.same(z_989, u99.oz_131)))) && !((Rt.same(x_988, Rt.add(u99.ox_130, rt.at(rt.at(u3.DR_12, rt.get(u99.h_105, "f")), 0))) && Rt.same(z_989, Rt.add(u99.oz_131, rt.at(rt.at(u3.DR_12, rt.get(u99.h_105, "f")), 1))))));
	}
	static boolean wallSide1007_155(S979 e, int p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object t1483 = Rt.U; Object t1484 = Rt.U;
		int n_1010 = p0;
		Object fn_1011 = p1;
		Object L_1012 = Rt.arr();
		for (It i1014 = rt.iter(u99.info_126); i1014.next(); ) {
			Object o_1015 = i1014.v;
			{
				if (Rt.same(rt.get(rt.get(o_1015, "r"), "u"), 4)) {
					continue;
				}
				Object r_1017 = rt.get(o_1015, "r");
				{
					int a_1019 = 1;
					for (; ((double) (a_1019) < (Rt.n(rt.get(r_1017, "w")) - (double) (n_1010))); Rt.drop((a_1019++))) {
						{
							Rt.drop(rt.m_push(L_1012, Rt.arr(Rt.add(rt.get(r_1017, "x"), Rt.box(a_1019)), Rt.box((Rt.n(rt.get(r_1017, "z")) - 1.0)), Rt.box(1), Rt.box(0), Rt.box(1))));
							Rt.drop(rt.m_push(L_1012, Rt.arr(Rt.add(rt.get(r_1017, "x"), Rt.box(a_1019)), Rt.add(rt.get(r_1017, "z"), rt.get(r_1017, "d")), Rt.box(1), Rt.box(0), Rt.box(3))));
						}
					}
				}
				{
					int a_1022 = 1;
					for (; ((double) (a_1022) < (Rt.n(rt.get(r_1017, "d")) - (double) (n_1010))); Rt.drop((a_1022++))) {
						{
							Rt.drop(rt.m_push(L_1012, Rt.arr(Rt.box((Rt.n(rt.get(r_1017, "x")) - 1.0)), Rt.add(rt.get(r_1017, "z"), Rt.box(a_1022)), Rt.box(0), Rt.box(1), Rt.box(0))));
							Rt.drop(rt.m_push(L_1012, Rt.arr(Rt.add(rt.get(r_1017, "x"), rt.get(r_1017, "w")), Rt.add(rt.get(r_1017, "z"), Rt.box(a_1022)), Rt.box(0), Rt.box(1), Rt.box(2))));
						}
					}
				}
			}
		}
		Object s_1013 = rt.callM(u99.R_110, "i", Rt.box(Math.max(1.0, rt.nlen(L_1012))));
		{
			int i_1025 = 0;
			for (; ((double) (i_1025) < rt.nlen(L_1012)); Rt.drop((i_1025++))) {
				{
					Object x_1027 = Rt.U;
					Object z_1028 = Rt.U;
					Object a_1029 = Rt.U;
					Object c_1030 = Rt.U;
					Object e_1031 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t1483 = rt.row(rt.at(L_1012, (Rt.n(Rt.add(Rt.box(i_1025), s_1013)) % rt.nlen(L_1012))))), (x_1027 = rt.at(t1483, 0))), (z_1028 = rt.at(t1483, 1))), (a_1029 = rt.at(t1483, 2))), (c_1030 = rt.at(t1483, 3))), (e_1031 = rt.at(t1483, 4))), t1483));
					boolean ok_1032 = true;
					{
						int j_1034 = 0;
						for (; (((double) (j_1034) < (double) (n_1010)) && ok_1032); Rt.drop((j_1034++))) {
							if (!(open985_153(e, Rt.add(x_1027, Rt.box((Rt.n(a_1029) * (double) (j_1034)))), Rt.add(z_1028, Rt.box((Rt.n(c_1030) * (double) (j_1034))))))) {
								ok_1032 = false;
							}
						}
					}
					if ((ok_1032 && !Rt.same(rt.callN(fn_1011, Rt.many(x_1027, z_1028, a_1029, c_1030, e_1031)), false))) {
						return true;
					}
				}
			}
		}
		return false;
	}
	static Object anonymous1042_157(S979 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_1045 = p0;
		Object z_1046 = p1;
		Object a_1047 = p2;
		Object c_1048 = p3;
		{
			int j_1050 = 0;
			for (; ((double) (j_1050) < 3.0); Rt.drop((j_1050++))) {
				{
					Rt.drop(put174_28(u99, Rt.add(x_1045, Rt.box((Rt.n(a_1047) * (double) (j_1050)))), Rt.add(u99.gy_106, Rt.box(1)), Rt.add(z_1046, Rt.box((Rt.n(c_1048) * (double) (j_1050)))), u99.log_132, Rt.U, Rt.U, Rt.U));
					if (((((double) (j_1050) < 2.0) && has204_30(u99, "w")) && !(Rt.truthy(get187_29(u99, Rt.add(x_1045, Rt.box((Rt.n(a_1047) * (double) (j_1050)))), Rt.add(u99.gy_106, Rt.box(2)), Rt.add(z_1046, Rt.box((Rt.n(c_1048) * (double) (j_1050))))))))) {
						Rt.drop(put174_28(u99, Rt.add(x_1045, Rt.box((Rt.n(a_1047) * (double) (j_1050)))), Rt.add(u99.gy_106, Rt.box(2)), Rt.add(z_1046, Rt.box((Rt.n(c_1048) * (double) (j_1050)))), u99.log_132, (((j_1050) != 0) ? "" : ""), Rt.U, Rt.U));
					}
				}
			}
		}
		return Rt.U;
	}
	static Object anonymous1052_158(S979 e, Object p0, Object p1, Object p2, Object p3, Object p4) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_1055 = p0;
		Object z_1056 = p1;
		Object a_1057 = p2;
		Object c_1058 = p3;
		Object e_1059 = p4;
		Rt.drop(put174_28(u99, x_1055, Rt.add(u99.gy_106, Rt.box(1)), z_1056, "beehive", "", Rt.box((Rt.n(Rt.add(e_1059, Rt.box(2))) % 4.0)), Rt.U));
		Rt.drop(put174_28(u99, Rt.add(x_1055, a_1057), Rt.add(u99.gy_106, Rt.box(1)), Rt.add(z_1056, c_1058), "beehive", "", Rt.box((Rt.n(Rt.add(e_1059, Rt.box(2))) % 4.0)), Rt.U));
		return Rt.U;
	}
	static Object anonymous1060_159(S979 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_1063 = p0;
		Object z_1064 = p1;
		Rt.drop(put174_28(u99, x_1063, Rt.add(u99.gy_106, Rt.box(1)), z_1064, "barrel", Rt.U, Rt.U, Rt.U));
		if ((Rt.n(u99.season_108) < 3.0)) {
			Rt.drop(put174_28(u99, x_1063, Rt.add(u99.gy_106, Rt.box(2)), z_1064, "fern", "x", Rt.U, Rt.U));
		}
		return Rt.U;
	}
	static boolean anonymous1065_160(S979 e, Object p0) {
		final Rt rt = e.rt;
		Object o_1068 = p0;
		return Rt.same(rt.get(rt.get(o_1068, "r"), "u"), 2);
	}
	static boolean anonymous1071_160(S1069 e, Object p0) {
		final Rt rt = e.rt;
		Object o_1074 = p0;
		return Rt.same(rt.get(rt.get(o_1074, "r"), "u"), 2);
	}
	static Object anonymous1075_160(S1069 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S99 u99 = e.up.up;
		Object x_1078 = p0;
		Object z_1079 = p1;
		Object a_1080 = p2;
		Object c_1081 = p3;
		if (!(onR222_32(u99, Rt.ob(H1485, Rt.box((Rt.n(rt.get(rt.get(e.o_1070, "r"), "x")) - 1.0)), Rt.box((Rt.n(rt.get(rt.get(e.o_1070, "r"), "z")) - 1.0)), Rt.add(rt.get(rt.get(e.o_1070, "r"), "w"), Rt.box(2)), Rt.add(rt.get(rt.get(e.o_1070, "r"), "d"), Rt.box(2))), x_1078, z_1079))) {
			return Rt.box(false);
		}
		Rt.drop(put174_28(u99, x_1078, Rt.add(u99.gy_106, Rt.box(1)), z_1079, "hay", Rt.U, Rt.U, Rt.U));
		Rt.drop(put174_28(u99, Rt.add(x_1078, a_1080), Rt.add(u99.gy_106, Rt.box(1)), Rt.add(z_1079, c_1081), "hay", Rt.U, Rt.U, Rt.U));
		if (((Rt.n(u99.season_108) > 0.0) && !(Rt.truthy(get187_29(u99, x_1078, Rt.add(u99.gy_106, Rt.box(2)), z_1079))))) {
			Rt.drop(put174_28(u99, x_1078, Rt.add(u99.gy_106, Rt.box(2)), z_1079, "hay", Rt.U, Rt.U, Rt.U));
		}
		return Rt.U;
	}
	static Object anonymous1082_161(S979 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_1085 = p0;
		Object z_1086 = p1;
		Object a_1087 = p2;
		Object c_1088 = p3;
		Rt.drop(put174_28(u99, x_1085, Rt.add(u99.gy_106, Rt.box(1)), z_1086, "cobble", Rt.U, Rt.U, Rt.U));
		Rt.drop(put174_28(u99, Rt.add(x_1085, a_1087), Rt.add(u99.gy_106, Rt.box(1)), Rt.add(z_1086, c_1088), "gravel", "sl", Rt.U, Rt.U));
		return Rt.U;
	}
	static Object anonymous1089_161(S979 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_1092 = p0;
		Object z_1093 = p1;
		Object a_1094 = p2;
		Object c_1095 = p3;
		Rt.drop(put174_28(u99, x_1092, Rt.add(u99.gy_106, Rt.box(1)), z_1093, u99.board_133, Rt.U, Rt.U, Rt.U));
		Rt.drop(put174_28(u99, Rt.add(x_1092, a_1094), Rt.add(u99.gy_106, Rt.box(1)), Rt.add(z_1093, c_1095), rt.get(u99.t0_123, "base"), Rt.U, Rt.U, Rt.U));
		if (!(Rt.truthy(get187_29(u99, x_1092, Rt.add(u99.gy_106, Rt.box(2)), z_1093)))) {
			Rt.drop(put174_28(u99, x_1092, Rt.add(u99.gy_106, Rt.box(2)), z_1093, u99.board_133, "sl", Rt.U, Rt.U));
		}
		return Rt.U;
	}
	static Object anonymous1096_162(S979 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_1099 = p0;
		Object z_1100 = p1;
		Rt.drop(put174_28(u99, x_1099, Rt.add(u99.gy_106, Rt.box(1)), z_1100, "pumpkin", "", rt.get(u99.h_105, "f"), Rt.U));
		return Rt.U;
	}
	static Object tired1137_168(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		for (It i1140 = rt.iter(u3.used_18); i1140.next(); ) {
			Object i_1141 = i1140.v;
			{
				Object p_1143 = rt.at(u3.G_17, i_1141);
				if (!(Rt.truthy(p_1143))) {
					continue;
				}
				if ((Rt.is(rt.get(p_1143, "t"), "lantern") && !(Rt.truthy(rt.get(p_1143, "i"))))) {
					Rt.drop(rt.put(u3.G_17, i_1141, (Object) null));
				} else {
					if ((((((double) (e.poor_125) > 1.0) && Rt.truthy(rt.get(p_1143, "roof"))) && !Rt.is(rt.get(p_1143, "s"), "")) && ((Rt.n(Rt.add(Rt.box((((Rt.n(rt.get(p_1143, "x")) * 13.0) + (Rt.n(rt.get(p_1143, "z")) * 7.0)) + (Rt.n(rt.get(p_1143, "y")) * 5.0))), rt.get(e.b_104, "id"))) % 17.0) == 0))) {
						Rt.drop(rt.put(u3.G_17, i_1141, (Object) null));
					} else {
						if ((((!(Rt.truthy(rt.get(p_1143, "s"))) && Rt.lt(rt.get(p_1143, "y"), Rt.add(e.F0_124, Rt.box(3)))) && ((Rt.is(rt.get(p_1143, "t"), "cobble") || Rt.is(rt.get(p_1143, "t"), "stone")) || Rt.is(rt.get(p_1143, "t"), "stonebrick"))) && ((Rt.n(Rt.add(Rt.box(((Rt.n(rt.get(p_1143, "x")) * 5.0) + (Rt.n(rt.get(p_1143, "z")) * 3.0))), rt.get(p_1143, "y"))) % 3.0) == 0))) {
							Rt.drop(rt.set(p_1143, "t", "mossy"));
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object decay1144_169(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1486 = Rt.U; Object t1487 = Rt.U; double t1488 = 0; double t1489 = 0; Object t1490 = Rt.U; Object t1491 = Rt.U;
		S1146 s1146 = new S1146(e);
		e.smoke_152 = (Object) null;
		s1146.age_1147 = clamp42_14(u3, Rt.box((Rt.n(e.year_109) - Rt.n(rt.get(e.b_104, "ruin")))), 1, 40);
		Object q_1148 = rng48_15(u3, (Rt.nOr(rt.get(e.b_104, "id"), 1.0) * 31.0));
		s1146.n_1149 = Rt.arr();
		{
			int i_1153 = 0;
			for (; ((double) (i_1153) < 64.0); Rt.drop((i_1153++))) {
				Rt.drop(rt.m_push(s1146.n_1149, rt.call(q_1148)));
			}
		}
		double hi_1151 = 0.0;
		for (It i1159 = rt.iter(u3.used_18); i1159.next(); ) {
			Object i_1160 = i1159.v;
			if (Rt.truthy(rt.at(u3.G_17, i_1160))) {
				hi_1151 = Math.max(hi_1151, Rt.n(rt.get(rt.at(u3.G_17, i_1160), "y")));
			}
		}
		for (It i1161 = rt.iter(u3.used_18); i1161.next(); ) {
			Object i_1162 = i1161.v;
			{
				Object p_1164 = rt.at(u3.G_17, i_1162);
				if ((!(Rt.truthy(p_1164)) || Rt.le(rt.get(p_1164, "y"), e.F0_124))) {
					continue;
				}
				Object soft_1165 = (Rt.truthy((t1487 = (Rt.truthy((t1486 = rt.get(p_1164, "roof"))) ? t1486 : rt.get(p_1164, "s")))) ? t1487 : Rt.box((rt.m_indexOf(Rt.arr("wool", "glass", "lantern", "door", "hay", "barrel", "hearth"), rt.get(p_1164, "t")) >= 0.0)));
				if (((Rt.truthy(soft_1165) && ((Rt.n(s1146.age_1147) > 9.0) || (rt.nat(s1146.n_1149, (Rt.i32(Rt.n(Rt.add(rt.get(p_1164, "x"), Rt.box((Rt.n(rt.get(p_1164, "z")) * 7.0))))) & 63)) < (Rt.n(s1146.age_1147) * 0.11)))) || (Rt.n(rt.get(p_1164, "y")) > Math.max(Rt.n(low1154_170(s1146, rt.get(p_1164, "x"), rt.get(p_1164, "z"))), ((Rt.n(s1146.age_1147) < 4.0) ? hi_1151 : 0.0))))) {
					Rt.drop(rt.put(u3.G_17, i_1162, (Object) null));
				} else {
					if ((((!(Rt.truthy(rt.get(p_1164, "s"))) && (rt.m_indexOf(Rt.arr("cobble", "stone", "stonebrick"), rt.get(p_1164, "t")) >= 0.0)) && (rt.nat(s1146.n_1149, (Rt.i32(Rt.n(Rt.add(Rt.add(Rt.box((Rt.n(rt.get(p_1164, "x")) * 5.0)), rt.get(p_1164, "z")), rt.get(p_1164, "y")))) & 63)) > 0.5)) && (Rt.n(s1146.age_1147) > 10.0))) {
						Rt.drop(rt.set(p_1164, "t", "mossy"));
					}
				}
			}
		}
		for (It i1166 = rt.iter(u3.used_18); i1166.next(); ) {
			Object i_1167 = i1166.v;
			{
				Object p_1169 = rt.at(u3.G_17, i_1167);
				if (((Rt.truthy(p_1169) && Rt.gt(rt.get(p_1169, "y"), Rt.add(e.F0_124, Rt.box(1)))) && !(Rt.truthy(get187_29(e, rt.get(p_1169, "x"), Rt.box((Rt.n(rt.get(p_1169, "y")) - 1.0)), rt.get(p_1169, "z")))))) {
					{
						double y_1171 = (Rt.n(rt.get(p_1169, "y")) - 1.0);
						while (((y_1171 > Rt.n(e.F0_124)) && !(Rt.truthy(get187_29(e, rt.get(p_1169, "x"), Rt.box(y_1171), rt.get(p_1169, "z")))))) {
							Rt.drop((y_1171--));
						}
						if ((((Rt.n(rt.get(p_1169, "y")) - y_1171) > 2.0) || (Rt.n(s1146.age_1147) > 9.0))) {
							Rt.drop(rt.put(u3.G_17, i_1167, (Object) null));
						}
					}
				}
			}
		}
		if ((Rt.n(s1146.age_1147) > 10.0)) {
			for (It i1172 = rt.iter(e.info_126); i1172.next(); ) {
				Object o_1173 = i1172.v;
				{
					Object z_1175 = Rt.add(rt.get(rt.get(o_1173, "r"), "z"), Rt.box(1));
					for (; (Rt.n(z_1175) < (Rt.n(Rt.add(rt.get(rt.get(o_1173, "r"), "z"), rt.get(rt.get(o_1173, "r"), "d"))) - 1.0)); Rt.drop(Rt.last(z_1175 = Rt.box((t1488 = Rt.n(z_1175)) + 1), t1488))) {
						{
							Object x_1177 = Rt.add(rt.get(rt.get(o_1173, "r"), "x"), Rt.box(1));
							for (; (Rt.n(x_1177) < (Rt.n(Rt.add(rt.get(rt.get(o_1173, "r"), "x"), rt.get(rt.get(o_1173, "r"), "w"))) - 1.0)); Rt.drop(Rt.last(x_1177 = Rt.box((t1489 = Rt.n(x_1177)) + 1), t1489))) {
								if (!(Rt.truthy(get187_29(e, x_1177, Rt.add(e.F0_124, Rt.box(1)), z_1175)))) {
									{
										Object v_1179 = rt.at(s1146.n_1149, (Rt.i32(((Rt.n(x_1177) * 7.0) + (Rt.n(z_1175) * 11.0))) & 63));
										Object f_1180 = get187_29(e, x_1177, e.F0_124, z_1175);
										if ((((Rt.n(v_1179) < 0.5) && Rt.truthy(f_1180)) && !(Rt.truthy(rt.get(f_1180, "s"))))) {
											Rt.drop(rt.set(f_1180, "t", ((Rt.n(v_1179) < 0.25) ? "grass" : "mossy")));
										}
										if ((Rt.n(v_1179) < 0.16)) {
											Rt.drop(put174_28(e, x_1177, Rt.add(e.F0_124, Rt.box(1)), z_1175, ((Rt.n(v_1179) < 0.08) ? "yelflower" : "tallgrass"), "x", Rt.U, Rt.U));
										} else {
											if (((Rt.n(v_1179) > 0.94) && (Rt.n(s1146.age_1147) > 22.0))) {
												{
													{
														int y_1183 = 1;
														for (; ((double) (y_1183) < 4.0); Rt.drop((y_1183++))) {
															Rt.drop(put174_28(e, x_1177, Rt.add(e.F0_124, Rt.box(y_1183)), z_1175, "oaklog", Rt.U, Rt.U, Rt.U));
														}
													}
													for (It i1184 = rt.iter(Rt.arr(Rt.arr(Rt.box(0), Rt.box(0), Rt.box(4)), Rt.arr(Rt.box(1), Rt.box(0), Rt.box(4)), Rt.arr(Rt.box((-1)), Rt.box(0), Rt.box(4)), Rt.arr(Rt.box(0), Rt.box(1), Rt.box(4)), Rt.arr(Rt.box(0), Rt.box((-1)), Rt.box(4)), Rt.arr(Rt.box(0), Rt.box(0), Rt.box(5)), Rt.arr(Rt.box(1), Rt.box(0), Rt.box(3)), Rt.arr(Rt.box((-1)), Rt.box(0), Rt.box(3)), Rt.arr(Rt.box(0), Rt.box(1), Rt.box(3)), Rt.arr(Rt.box(0), Rt.box((-1)), Rt.box(3)))); i1184.next(); ) {
														Object a_1185 = Rt.U;
														Object c_1186 = Rt.U;
														Object e_1187 = Rt.U;
														Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t1490 = rt.row(i1184.v)), (a_1185 = rt.at(t1490, 0))), (c_1186 = rt.at(t1490, 1))), (e_1187 = rt.at(t1490, 2))), t1490));
														if (!(Rt.truthy(get187_29(e, Rt.add(x_1177, a_1185), Rt.add(e.F0_124, e_1187), Rt.add(z_1175, c_1186))))) {
															Rt.drop(put174_28(e, Rt.add(x_1177, a_1185), Rt.add(e.F0_124, e_1187), Rt.add(z_1175, c_1186), "leaf", Rt.U, Rt.U, Rt.U));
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
		}
		return Rt.U;
	}
	static Object low1154_170(S1146 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object x_1157 = p0;
		Object z_1158 = p1;
		return Rt.add(u99.F0_124, Rt.box(Math.max(0.0, ((((13.0 - (Rt.n(e.age_1147) * 0.42)) * (0.35 + (rt.nat(e.n_1149, (Rt.i32(((double) ((Rt.i32(Rt.n(x_1157)) >> 1)) + ((double) ((Rt.i32(Rt.n(z_1158)) >> 1)) * 8.0))) & 63)) * 0.75))) + (rt.nat(e.n_1149, (Rt.i32(((Rt.n(x_1157) * 3.0) + (Rt.n(z_1158) * 5.0))) & 63)) * 1.5)) - 1.0))));
	}
	static Object tidy1188_175(S99 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1492 = Rt.U;
		int n_1191 = 0;
		for (It i1192 = rt.iter(u3.used_18); i1192.next(); ) {
			Object i_1193 = i1192.v;
			{
				Rt.drop(rt.nput(u3.MARK_19, i_1193, (double) (0)));
			}
		}
		for (It i1195 = rt.iter(u3.used_18); i1195.next(); ) {
			Object i_1196 = i1195.v;
			{
				Object p_1198 = rt.at(u3.G_17, i_1196);
				if (((Rt.truthy(p_1198) && !(Rt.truthy(rt.at(u3.MARK_19, i_1196)))) && Rt.le(rt.get(p_1198, "y"), Rt.add(e.gy_106, Rt.box(1))))) {
					{
						Rt.drop(rt.nput(u3.MARK_19, i_1196, (double) (1)));
						Rt.drop(rt.put(u3.QUE_20, (n_1191++), i_1196));
					}
				}
			}
		}
		{
			int k_1201 = 0;
			for (; ((double) (k_1201) < (double) (n_1191)); Rt.drop((k_1201++))) {
				{
					Object i_1203 = rt.at(u3.QUE_20, k_1201);
					int x_1204 = (Rt.i32(Rt.n(i_1203)) & 15);
					int z_1205 = ((Rt.i32(Rt.n(i_1203)) >> 4) & 15);
					{
						int q_1207 = 0;
						for (; ((double) (q_1207) < 18.0); Rt.drop((q_1207++))) {
							{
								Object a_1209 = rt.at(u3.NB_21, ((double) (q_1207) * 4.0));
								Object c_1210 = rt.at(u3.NB_21, (((double) (q_1207) * 4.0) + (double) (1)));
								if (((Rt.n(a_1209) < 0.0) ? !(((x_1204) != 0)) : (Rt.truthy(a_1209) && (x_1204 == 15)))) {
									continue;
								}
								if (((Rt.n(c_1210) < 0.0) ? !(((z_1205) != 0)) : (Rt.truthy(c_1210) && (z_1205 == 15)))) {
									continue;
								}
								Object j_1211 = Rt.add(i_1203, rt.at(u3.NB_21, (((double) (q_1207) * 4.0) + (double) (3))));
								if (((((Rt.n(j_1211) >= 0.0) && Rt.lt(j_1211, rt.len(u3.G_17))) && !(Rt.truthy(rt.at(u3.MARK_19, j_1211)))) && Rt.truthy(rt.at(u3.G_17, j_1211)))) {
									{
										Rt.drop(rt.nput(u3.MARK_19, j_1211, (double) (1)));
										Rt.drop(rt.put(u3.QUE_20, (n_1191++), j_1211));
									}
								}
							}
						}
					}
				}
			}
		}
		for (It i1213 = rt.iter(u3.used_18); i1213.next(); ) {
			Object i_1214 = i1213.v;
			{
				Object p_1216 = rt.at(u3.G_17, i_1214);
				if ((Rt.truthy(p_1216) && !(Rt.truthy(rt.at(u3.MARK_19, i_1214))))) {
					{
						Rt.drop(rt.put(u3.G_17, i_1214, (Object) null));
						Rt.drop(rt.set(e.lost_111, "f", Rt.add((Rt.truthy((t1492 = rt.get(e.lost_111, "f"))) ? t1492 : Rt.box(0)), Rt.box(1))));
					}
				}
			}
		}
		for (It i1218 = rt.iter(u3.used_18); i1218.next(); ) {
			Object i_1219 = i1218.v;
			{
				Object p_1221 = rt.at(u3.G_17, i_1219);
				if (((Rt.truthy(p_1221) && Rt.is(rt.get(p_1221, "s"), "x")) && !(Rt.truthy(rt.at(u3.G_17, (Rt.n(i_1219) - 256.0)))))) {
					Rt.drop(rt.put(u3.G_17, i_1219, (Object) null));
				}
			}
		}
		return Rt.U;
	}
	static boolean anonymous1231_99(S1222 e, Object p0) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object q_1234 = p0;
		return (Rt.same(rt.get(rt.get(q_1234, "r"), "u"), 3) && Rt.is(rt.get(u99.h_105, "j"), "smith"));
	}
	static Object add1235_99(S1222 e, Object p0, Object p1, double p2) {
		final Rt rt = e.rt;
		final S99 u99 = e.up;
		Object t1493 = Rt.U;
		S1237 s1237 = new S1237(e);
		s1237.x_1238 = p0;
		s1237.z_1239 = p1;
		s1237.f_1240 = p2;
		if ((((((onR222_32(u99, e.r_1225, s1237.x_1238, s1237.z_1239) && !((Rt.same(s1237.x_1238, u99.dx_128) && Rt.same(s1237.z_1239, u99.dz_129)))) && ((Math.abs((Rt.n(s1237.x_1238) - u99.dx_128)) + Math.abs((Rt.n(s1237.z_1239) - (double) (u99.dz_129)))) > 1.0)) && !(rt.m_some(u99.info_126, new Fn(s1237, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1241_99((S1237) f, a)))))) && !(rt.m_some(u99.info_126, new Fn(s1237, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1245_99((S1237) f, a)))))) && !(Rt.truthy(rt.get((Rt.truthy((t1493 = get187_29(u99, s1237.x_1238, Rt.add(u99.F0_124, Rt.box(2)), s1237.z_1239))) ? t1493 : Rt.ob()), "w"))))) {
			Rt.drop(rt.m_push(e.C_1226, Rt.arr(s1237.x_1238, s1237.z_1239, Rt.box(s1237.f_1240))));
		}
		return Rt.U;
	}
	static boolean anonymous1241_99(S1237 e, Object p0) {
		final Rt rt = e.rt;
		final S1222 u1222 = e.up;
		final S99 u99 = e.up.up;
		Object q_1244 = p0;
		return (!Rt.same(q_1244, u1222.o_1224) && onR222_32(u99, rt.get(q_1244, "r"), e.x_1238, e.z_1239));
	}
	static boolean anonymous1245_99(S1237 e, Object p0) {
		final Rt rt = e.rt;
		final S1222 u1222 = e.up;
		final S99 u99 = e.up.up;
		final S3 u3 = e.up.up.up;
		Object q_1248 = p0;
		return (!Rt.same(q_1248, u1222.o_1224) && onR222_32(u99, rt.get(q_1248, "r"), Rt.box((Rt.n(e.x_1238) - rt.nat(rt.at(u3.DR_12, e.f_1240), 0))), Rt.box((Rt.n(e.z_1239) - rt.nat(rt.at(u3.DR_12, e.f_1240), 1)))));
	}
	static Object anonymous1317_186(S99 e, Object p0) {
		final Rt rt = e.rt;
		Object p_1320 = p0;
		return Rt.arr(Rt.add(rt.at(p_1320, 0), e.x0_162), Rt.add(rt.at(p_1320, 1), e.z0_163));
	}
	static Object sig1321_190(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object t1494 = Rt.U; Object t1495 = Rt.U; Object t1496 = Rt.U; Object t1497 = Rt.U;
		Object plot_1324 = p0;
		Object h_1325 = p1;
		Object now_1326 = p2;
		Object b_1327 = (Rt.truthy((t1494 = rt.get(plot_1324, "b"))) ? t1494 : plot_1324);
		Object y_1328 = (Rt.truthy((t1497 = (Rt.truthy((t1496 = (Rt.truthy((t1495 = now_1326)) ? rt.get(now_1326, "y") : t1495))) ? t1496 : rt.get(b_1327, "y")))) ? t1497 : Rt.box(1));
		Object s_1329 = (Rt.truthy(rt.get(e.House_30, "calm")) ? Rt.box(1) : ((Rt.truthy(now_1326) && (rt.get(now_1326, "season") != Rt.U)) ? rt.get(now_1326, "season") : Rt.box(((Rt.truthy(now_1326) && (rt.get(now_1326, "m") != Rt.U)) ? Math.floor(((Rt.n(rt.get(now_1326, "m")) % 12.0) / 3.0)) : 1.0))));
		if (Rt.truthy(rt.get(b_1327, "ruin"))) {
			return Rt.cat(rt.get(b_1327, "id"), "r", Rt.str(Math.min(40.0, (Rt.n(y_1328) - Rt.n(rt.get(b_1327, "ruin"))))));
		}
		return Rt.cat(rt.get(b_1327, "id"), ".", (Rt.truthy(h_1325) ? rt.get(h_1325, "v") : Rt.cat(rt.get(b_1327, "z"), "", rt.get(b_1327, "m"))), ".", s_1329, "e", Rt.str((double) (worn90_24(e, b_1327, now_1326, y_1328))));
	}
	static Object facts1330_192(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object plot_1333 = p0;
		Object h_1334 = p1;
		Object now_1335 = p2;
		Object k_1336 = ((rt.get(plot_1333, "i") == Rt.U) ? Rt.cat(rt.get(plot_1333, "x0"), ",", rt.get(plot_1333, "z0")) : rt.get(plot_1333, "i"));
		Object s_1337 = Rt.cat(sig1321_190(e, plot_1333, h_1334, now_1335), "|", rt.get(plot_1333, "y"));
		Object m_1338 = rt.at(e.memo_27, k_1336);
		if (((Rt.truthy(m_1338) && Rt.same(rt.get(m_1338, "s"), s_1337)) && Rt.same(rt.get(m_1338, "h"), h_1334))) {
			return rt.get(m_1338, "f");
		}
		Object f_1339 = rt.get(make97_25(e, plot_1333, h_1334, now_1335), "facts");
		if (((double) ((++e.kept_28)) > 600.0)) {
			{
				e.memo_27 = Rt.ob();
				e.kept_28 = 0;
			}
		}
		Rt.drop(rt.put(e.memo_27, k_1336, Rt.ob(H1498, s_1337, h_1334, f_1339)));
		return f_1339;
	}
	static Object spots1341_193(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object p_1344 = p0;
		Object h_1345 = p1;
		Object now_1346 = p2;
		return rt.get(facts1330_192(e, p_1344, h_1345, now_1346), "spots");
	}
	static Object why1347_194(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		boolean t1499 = false; Object t1500 = Rt.U; boolean t1501 = false; Object t1502 = Rt.U; Object t1503 = Rt.U;
		Object b_1350 = p0;
		Object h_1351 = p1;
		if (((Rt.truthy(h_1351) && Rt.truthy(rt.get(h_1351, "k"))) && !(Rt.truthy(rt.get(b_1350, "w"))))) {
			{
			}
		} else {
			if ((Rt.truthy(b_1350) && Rt.truthy(rt.get(b_1350, "w")))) {
				b_1350 = h_1351;
			}
		}
		Object S_1352 = (Rt.truthy((t1500 = ((t1499 = !Rt.is(rt.typeofGlob("window"), "undefined")) ? rt.get(rt.glob("window"), "Sim") : Rt.box(t1499)))) ? t1500 : ((t1501 = !Rt.is(rt.typeofGlob("Sim"), "undefined")) ? rt.glob("Sim") : Rt.box(t1501)));
		if ((!(Rt.truthy(S_1352)) && Rt.is(rt.typeofGlob("require"), "function"))) {
			{
				try {
					{
						S_1352 = rt.call(rt.glob("require"), "../rules/sim.js");
					}
				} catch (RuntimeException | StackOverflowError x1357) {
					Object e_1358 = Rt.U;
					Rt.drop((e_1358 = rt.caught(x1357)));
					{
						S_1352 = (Object) null;
					}
				}
			}
		}
		Object M_1353 = (Rt.truthy((t1503 = (Rt.truthy((t1502 = S_1352)) ? rt.get(S_1352, "mod") : t1502))) ? rt.callM(S_1352, "mod", "homes") : t1503);
		return ((Rt.truthy(M_1353) && Rt.truthy(rt.get(M_1353, "why"))) ? rt.callM(M_1353, "why", b_1350) : Rt.arr());
	}
}
