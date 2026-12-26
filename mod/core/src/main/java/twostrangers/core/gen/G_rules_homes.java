// Made by mod/core/tools/aot.js from src/rules/homes.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_rules_homes {
	public static final String FROM = "src/rules/homes.js", HASH = "6516d6aebf5b17cb";
	static final Shape H1178 = Rt.shape("forest", "coast", "desert", "hills");
	static final Shape H1179 = Rt.shape("frame", "wall", "base", "roof", "shape");
	static final Shape H1183 = Rt.shape("oak", "birch", "spruce", "cobble", "brick", "sandstone");
	static final Shape H1184 = Rt.shape("oak", "plaster", "ochre", "birch", "bluewood", "spruce", "redwood", "dark", "cobble", "stone", "stonebrick", "brick", "sandstone", "mud", "terra");
	static final Shape H1185 = Rt.shape("#a8433a", "#3f5f8a", "#5f7f3d", "#6b4a35", "#d09a3c", "#4a4a58", "#2f8078");
	static final Shape H1186 = Rt.shape("redtile", "slate", "turf", "sproof", "oakroof", "thatch", "darkroof", "mud", "sandstone", "acaroof", "claytile", "greentile", "blueroof", "copper2");
	static final Shape H1188 = Rt.shape("oaklog", "sprucelog", "darklog", "birchlog", "acacialog", "oak", "spruce", "birch", "dark", "bluewood", "redwood", "plaster", "ochre", "terra", "cobble", "mossy", "stone", "stonebrick", "brick", "mud", "sandstone", "thatch", "sproof", "oakroof", "darkroof", "redtile", "slate", "turf", "acaroof", "claytile", "greentile", "blueroof", "copper2");
	static final Shape H1189 = Rt.shape("gable", "steep", "hip", "gambrel", "low", "flat");
	static final Shape H1190 = Rt.shape("wall", "roof", "shape", "win", "frame", "beams", "door");
	static final Shape H1191 = Rt.shape("F", "O", "P", "U1", "U2", "U3", "R1", "R2", "R3", "W", "T", "m", "o", "c", "d", "u", "p", "l", "b", "a", "n", "h", "w", "f", "s", "g", "G", "B", "N", "A", "E", "Z", "Y", "D", "S", "H", "L", "C");
	static final Shape H1192 = Rt.shape("small", "tall", "wide", "pair");
	static final Shape H1193 = Rt.shape("", "wood", "mine", "smith", "build", "heal", "trade", "priest", "teach", "guard", "harbour");
	static final Shape H1196 = Rt.shape("load", "built", "month", "year", "split", "event", "why", "genes", "decode", "info");
	static final Shape H1197 = Rt.shape("house", "person", "town", "clan", "world");
	static final Shape H1203 = Rt.shape("frame", "wall", "base", "roof", "shape", "beams", "eave", "win", "foot", "high", "col", "door");
	static final Shape H1225 = Rt.shape("y", "f", "p", "k", "r", "x", "g", "j", "n", "c", "t", "v", "w");
	static final Shape H1235 = Rt.shape("ty", "P", "by", "w");
	static final Shape H1238 = Rt.shape("i", "b", "t", "mat", "n");
	static final Shape H1255 = Rt.shape("n", "g");
	static final int R0 = Rt.slot();
	static final Shape H1259 = Rt.shape("ty", "by", "w");
	static final Shape H1263 = Rt.shape("y", "t", "e");
	static final int R1 = Rt.slot();
	static final int R2 = Rt.slot();
	static final int R3 = Rt.slot();
	static final int R4 = Rt.slot();
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; Object Sim_5 = Rt.U; Object GENE_6 = Rt.U; Object POS_7 = Rt.U; Object D36_8 = Rt.U; Object LANDS_11 = Rt.U; Object FROM_M_12 = Rt.U; Object TO_M_14 = Rt.U; Object FROM_R_15 = Rt.U; Object TO_R_16 = Rt.U; Object FRAME_M_17 = Rt.U; Object NICE_18 = Rt.U; Object SHAPE_19 = Rt.U; Object say1_20 = Rt.U; Object WHY_24 = Rt.U; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S220 extends Frame { final S3 up; Object k_221 = Rt.U; Object rnd_222 = Rt.U; Object has_223 = Rt.U; Object pick_224 = Rt.U; Object ri_225 = Rt.U; Object log_226 = Rt.U; Object at_227 = Rt.U; Object because_228 = Rt.U; Object life_229 = Rt.U; Object cool_230 = Rt.U; Object say_231 = Rt.U; Object year_232 = Rt.U; Object age_233 = Rt.U; Object opin_234 = Rt.U; Object seedAt_235 = Rt.U; Object mix_236 = Rt.U; Object clamp_237 = Rt.U; Object W_238 = Rt.U; Object H_239 = Rt.U; Object fresh_243 = Rt.U; Object LOOKS_249 = Rt.U; Object DIR_261 = Rt.U; Object RANGE_271 = Rt.U; Object why_282 = Rt.U; S220(S3 up) { super(up.rt); this.up = up; } }
	static final class S325 extends Frame { final S220 up; int w_327; S325(S220 up) { super(up.rt); this.up = up; } }
	static final class S388 extends Frame { final S220 up; Object all_392 = Rt.U; S388(S220 up) { super(up.rt); this.up = up; } }
	static final class S542 extends Frame { final S220 up; Object h_543 = Rt.U; S542(S220 up) { super(up.rt); this.up = up; } }
	static final class S615 extends Frame { final S220 up; Object b_616 = Rt.U; double i_617; Object old_618 = Rt.U; Object S_620 = Rt.U; Object t_621 = Rt.U; Object p_622 = Rt.U; Object keep_623 = Rt.U; Object s_626 = Rt.U; Object par_627 = Rt.U; S615(S220 up) { super(up.rt); this.up = up; } }
	static final class S694 extends Frame { final S220 up; Object h_695 = Rt.U; Object b_696 = Rt.U; double i_697; Object t_698 = Rt.U; Object p_699 = Rt.U; double rich_700; Object faith_701 = Rt.U; Object s_704 = Rt.U; Object land_705 = Rt.U; Object o_706 = Rt.U; int lvl_708; Object T_709 = Rt.U; Object dear_712 = Rt.U; Object droof_713 = Rt.U; Object adm_715 = Rt.U; Object foe_717 = Rt.U; S694(S220 up) { super(up.rt); this.up = up; } }
	static final class S726 extends Frame { final S694 up; Object c_727 = Rt.U; Object a_729 = Rt.U; S726(S694 up) { super(up.rt); this.up = up; } }
	static final class S743 extends Frame { final S694 up; Object c_744 = Rt.U; S743(S694 up) { super(up.rt); this.up = up; } }
	static final class S768 extends Frame { final S694 up; Object a_769 = Rt.U; Object D_770 = Rt.U; S768(S694 up) { super(up.rt); this.up = up; } }
	static final class S780 extends Frame { final S694 up; Object a_781 = Rt.U; Object D_782 = Rt.U; S780(S694 up) { super(up.rt); this.up = up; } }
	static final class S792 extends Frame { final S694 up; Object g_793 = Rt.U; Object v_794 = Rt.U; S792(S694 up) { super(up.rt); this.up = up; } }
	static final class S838 extends Frame { final S220 up; Object g_839 = Rt.U; Object s_840 = Rt.U; S838(S220 up) { super(up.rt); this.up = up; } }
	static final class S876 extends Frame { final S220 up; Object S_877 = Rt.U; Object HM_878 = Rt.U; Object Y_879 = Rt.U; Object inn_880 = Rt.U; Object seen_881 = Rt.U; S876(S220 up) { super(up.rt); this.up = up; } }
	static final class S884 extends Frame { final S876 up; Object is_885 = Rt.U; S884(S876 up) { super(up.rt); this.up = up; } }
	static final class S886 extends Frame { final S884 up; Object b_888 = Rt.U; double i_889; Object h_890 = Rt.U; Object t_891 = Rt.U; Object L_892 = Rt.U; Object p_893 = Rt.U; double rich_895; double n_896; boolean grew_897; double z_900; double u_901; Object s_902 = Rt.U; S886(S884 up) { super(up.rt); this.up = up; } }
	static final class S966 extends Frame { final S220 up; double n_968; Object r_969 = Rt.U; S966(S220 up) { super(up.rt); this.up = up; } }
	static final class S1006 extends Frame { final S220 up; Object a_1007 = Rt.U; S1006(S220 up) { super(up.rt); this.up = up; } }
	static final class S1011 extends Frame { final S1006 up; int q_1012; S1011(S1006 up) { super(up.rt); this.up = up; } }
	static final class S1022 extends Frame { final S220 up; Object g_1025 = Rt.U; S1022(S220 up) { super(up.rt); this.up = up; } }
	static final class S1038 extends Frame { final S220 up; Object b_1039 = Rt.U; S1038(S220 up) { super(up.rt); this.up = up; } }
	static final class S1072 extends Frame { final S220 up; Object s_1078 = Rt.U; Object was_1079 = Rt.U; S1072(S220 up) { super(up.rt); this.up = up; } }
	static final class S1093 extends Frame { final S220 up; Object e_1094 = Rt.U; Object S_1095 = Rt.U; S1093(S220 up) { super(up.rt); this.up = up; } }
	static final class S1107 extends Frame { final S1093 up; Object v_1109 = Rt.U; S1107(S1093 up) { super(up.rt); this.up = up; } }
	static final class S1116 extends Frame { final S1093 up; int n_1117; S1116(S1093 up) { super(up.rt); this.up = up; } }
	static final class S1130 extends Frame { final S220 up; Object s_1131 = Rt.U; Object o_1132 = Rt.U; S1130(S220 up) { super(up.rt); this.up = up; } }
	static Object xmain4_16(S3 e) {
		final Rt rt = e.rt;
		e.Sim_5 = (!Rt.is(rt.typeofGlob("module"), "undefined") ? rt.call(rt.glob("require"), "./sim.js") : rt.get(rt.glob("window"), "Sim"));
		e.GENE_6 = Rt.arr(Rt.arr("frame", Rt.arr("oaklog", "sprucelog", "darklog", "birchlog", "acacialog", "sandstone", "stonebrick")), Rt.arr("wall", Rt.arr("oak", "spruce", "birch", "dark", "bluewood", "redwood", "plaster", "ochre", "terra", "cobble", "stone", "stonebrick", "brick", "mud", "sandstone")), Rt.arr("base", Rt.arr("cobble", "stone", "mossy", "sandstone", "mud", "brick")), Rt.arr("roof", Rt.arr("thatch", "sproof", "oakroof", "darkroof", "redtile", "slate", "turf", "mud", "sandstone", "acaroof", "claytile", "greentile", "blueroof", "copper2")), Rt.arr("shape", Rt.arr("gable", "steep", "hip", "gambrel", "low", "flat")), Rt.arr("beams", Rt.arr(Rt.box(0), Rt.box(2), Rt.box(3), Rt.box(4))), Rt.arr("eave", Rt.arr(Rt.box(0), Rt.box(1))), Rt.arr("win", Rt.arr("small", "tall", "wide", "pair")), Rt.arr("foot", Rt.arr(Rt.box(1), Rt.box(2))), Rt.arr("high", Rt.arr(Rt.box(3), Rt.box(4))), Rt.arr("col", Rt.arr(Rt.box(0), Rt.box(1), Rt.box(2), Rt.box(3), Rt.box(4), Rt.box(5), Rt.box(6), Rt.box(7))), Rt.arr("door", Rt.arr("oak", "spruce", "dark", "red", "blue")));
		e.POS_7 = Rt.ob();
		Rt.drop(rt.m_forEach(e.GENE_6, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous25_22((S3) f, a, b))));
		e.D36_8 = "0123456789abcdefghijklmnopqrstuvwxyz";
		e.LANDS_11 = Rt.ob(H1178, Rt.ob(H1179, Rt.arr("oaklog", "sprucelog", "darklog"), Rt.arr(Rt.arr("oak", Rt.box(1)), Rt.arr("spruce", Rt.box(1)), Rt.arr("plaster", Rt.box(1)), Rt.arr("cobble", Rt.box(2)), Rt.arr("brick", Rt.box(3)), Rt.arr("ochre", Rt.box(2))), Rt.arr("cobble", "stone", "mossy"), Rt.arr(Rt.arr("thatch", Rt.box(1)), Rt.arr("sproof", Rt.box(1)), Rt.arr("oakroof", Rt.box(1)), Rt.arr("darkroof", Rt.box(2)), Rt.arr("claytile", Rt.box(2)), Rt.arr("redtile", Rt.box(3)), Rt.arr("greentile", Rt.box(3))), Rt.arr("gable", "gable", "steep", "hip", "gambrel")), Rt.ob(H1179, Rt.arr("birchlog", "sprucelog", "darklog"), Rt.arr(Rt.arr("birch", Rt.box(1)), Rt.arr("bluewood", Rt.box(1)), Rt.arr("plaster", Rt.box(1)), Rt.arr("redwood", Rt.box(2)), Rt.arr("stone", Rt.box(2)), Rt.arr("cobble", Rt.box(2))), Rt.arr("cobble", "stone"), Rt.arr(Rt.arr("thatch", Rt.box(1)), Rt.arr("darkroof", Rt.box(1)), Rt.arr("slate", Rt.box(2)), Rt.arr("blueroof", Rt.box(2)), Rt.arr("redtile", Rt.box(2)), Rt.arr("copper2", Rt.box(3))), Rt.arr("gable", "gable", "low", "hip", "gambrel")), Rt.ob(H1179, Rt.arr("acacialog", "sandstone", "darklog"), Rt.arr(Rt.arr("mud", Rt.box(1)), Rt.arr("sandstone", Rt.box(1)), Rt.arr("terra", Rt.box(1)), Rt.arr("ochre", Rt.box(1)), Rt.arr("plaster", Rt.box(2)), Rt.arr("brick", Rt.box(3))), Rt.arr("sandstone", "mud"), Rt.arr(Rt.arr("mud", Rt.box(1)), Rt.arr("sandstone", Rt.box(1)), Rt.arr("acaroof", Rt.box(1)), Rt.arr("claytile", Rt.box(2)), Rt.arr("redtile", Rt.box(3))), Rt.arr("flat", "flat", "flat", "low", "hip")), Rt.ob(H1179, Rt.arr("sprucelog", "darklog", "stonebrick"), Rt.arr(Rt.arr("spruce", Rt.box(1)), Rt.arr("cobble", Rt.box(1)), Rt.arr("stone", Rt.box(1)), Rt.arr("stonebrick", Rt.box(3)), Rt.arr("plaster", Rt.box(2)), Rt.arr("dark", Rt.box(2))), Rt.arr("cobble", "stone", "mossy"), Rt.arr(Rt.arr("sproof", Rt.box(1)), Rt.arr("turf", Rt.box(1)), Rt.arr("slate", Rt.box(1)), Rt.arr("darkroof", Rt.box(2)), Rt.arr("copper2", Rt.box(3))), Rt.arr("steep", "gable", "steep", "gambrel", "low")));
		e.FROM_M_12 = Rt.ob(H1183, Rt.arr("oak", "plaster", "ochre"), Rt.arr("birch", "bluewood", "plaster"), Rt.arr("spruce", "redwood", "dark", "plaster"), Rt.arr("cobble", "stone", "stonebrick"), Rt.arr("brick"), Rt.arr("sandstone", "mud", "terra", "ochre"));
		return Rt.GO;
	}
	static Object xmain13_30(S3 e) {
		final Rt rt = e.rt;
		e.TO_M_14 = Rt.ob(H1184, "oak", "birch", "oak", "birch", "birch", "spruce", "spruce", "spruce", "cobble", "cobble", "cobble", "brick", "sandstone", "sandstone", "sandstone");
		e.FROM_R_15 = Rt.ob(H1185, "redtile", "slate", "turf", "sproof", "thatch", "darkroof", "blueroof");
		e.TO_R_16 = Rt.ob(H1186, "#a8433a", "#3f5f8a", "#5f7f3d", "#6b4a35", "#d09a3c", "#d09a3c", "#4a4a58", "#d09a3c", "#d09a3c", "#a8433a", "#6b4a35", "#5f7f3d", "#2f8078", "#2f8078");
		e.FRAME_M_17 = Rt.ob(H1183, Rt.arr("oaklog", "darklog", "sprucelog"), Rt.arr("birchlog", "sprucelog", "oaklog"), Rt.arr("sprucelog", "darklog", "oaklog"), Rt.arr("oaklog", "sprucelog", "darklog", "stonebrick"), Rt.arr("darklog", "oaklog", "sprucelog", "stonebrick"), Rt.arr("acacialog", "sandstone", "darklog"));
		e.NICE_18 = Rt.ob(H1188, "oak beams", "spruce beams", "dark beams", "birch beams", "acacia beams", "oak boards", "spruce boards", "birch boards", "dark boards", "blue-painted boards", "red-painted boards", "white plaster", "yellow plaster", "pink plaster", "cobblestone", "mossy cobble", "plain stone", "cut stone", "brick", "mud brick", "sandstone", "thatch", "spruce", "oak", "dark oak", "red tile", "slate", "turf", "acacia", "brown tile", "green tile", "blue-painted board", "copper");
		e.SHAPE_19 = Rt.ob(H1189, "a pitched roof", "a steep roof", "a roof that slopes on all four sides", "a barn-shaped roof", "a shallow roof", "a flat roof you can sit on");
		e.say1_20 = Rt.ob(H1190, new Fn(e, "wall", 1, (f, n, a, b, c, r) -> wall44_37((S3) f, a)), new Fn(e, "roof", 1, (f, n, a, b, c, r) -> roof48_37((S3) f, a)), new Fn(e, "shape", 1, (f, n, a, b, c, r) -> shape52_37((S3) f, a)), new Fn(e, "win", 1, (f, n, a, b, c, r) -> win56_37((S3) f, a)), new Fn(e, "frame", 1, (f, n, a, b, c, r) -> frame60_37((S3) f, a)), new Fn(e, "beams", 1, (f, n, a, b, c, r) -> beams64_37((S3) f, a)), new Fn(e, "door", 1, (f, n, a, b, c, r) -> door68_37((S3) f, a)));
		return Rt.GO;
	}
	static Object xmain23_40(S3 e) {
		final Rt rt = e.rt;
		e.WHY_24 = Rt.ob(H1191, new Fn(e, "F", 2, (f, n, a, b, c, r) -> F81_41((S3) f, a, b)), new Fn(e, "O", 1, (f, n, a, b, c, r) -> O87_42((S3) f, a)), new Fn(e, "P", 1, (f, n, a, b, c, r) -> P91_43((S3) f, a)), new Fn(e, "U1", 1, (f, n, a, b, c, r) -> U195_44((S3) f, a)), new Fn(e, "U2", 0, (f, n, a, b, c, r) -> U299_45((S3) f)), new Fn(e, "U3", 0, (f, n, a, b, c, r) -> U3102_46((S3) f)), new Fn(e, "R1", 1, (f, n, a, b, c, r) -> R1105_47((S3) f, a)), new Fn(e, "R2", 0, (f, n, a, b, c, r) -> R2109_48((S3) f)), new Fn(e, "R3", 0, (f, n, a, b, c, r) -> R3112_49((S3) f)), new Fn(e, "W", 1, (f, n, a, b, c, r) -> W115_50((S3) f, a)), new Fn(e, "T", 0, (f, n, a, b, c, r) -> T119_51((S3) f)), new Fn(e, "m", 2, (f, n, a, b, c, r) -> m122_52((S3) f, a, b)), new Fn(e, "o", 1, (f, n, a, b, c, r) -> o127_53((S3) f, a)), new Fn(e, "c", 2, (f, n, a, b, c, r) -> c132_54((S3) f, a, b)), new Fn(e, "d", 1, (f, n, a, b, c, r) -> d137_55((S3) f, a)), new Fn(e, "u", 2, (f, n, a, b, c, r) -> u141_56((S3) f, a, b)), new Fn(e, "p", 0, (f, n, a, b, c, r) -> p146_57((S3) f)), new Fn(e, "l", 0, (f, n, a, b, c, r) -> l149_58((S3) f)), new Fn(e, "b", 0, (f, n, a, b, c, r) -> b152_59((S3) f)), new Fn(e, "a", 1, (f, n, a, b, c, r) -> a155_60((S3) f, a)), new Fn(e, "n", 0, (f, n, a, b, c, r) -> n159_61((S3) f)), new Fn(e, "h", 0, (f, n, a, b, c, r) -> h162_62((S3) f)), new Fn(e, "w", 0, (f, n, a, b, c, r) -> w165_62((S3) f)), new Fn(e, "f", 0, (f, n, a, b, c, r) -> f168_62((S3) f)), new Fn(e, "s", 0, (f, n, a, b, c, r) -> s171_62((S3) f)), new Fn(e, "g", 1, (f, n, a, b, c, r) -> g174_63((S3) f, a)), new Fn(e, "G", 0, (f, n, a, b, c, r) -> G178_64((S3) f)), new Fn(e, "B", 0, (f, n, a, b, c, r) -> B181_65((S3) f)), new Fn(e, "N", 1, (f, n, a, b, c, r) -> N184_66((S3) f, a)), new Fn(e, "A", 1, (f, n, a, b, c, r) -> A188_67((S3) f, a)), new Fn(e, "E", 0, (f, n, a, b, c, r) -> E192_67((S3) f)), new Fn(e, "Z", 0, (f, n, a, b, c, r) -> Z195_68((S3) f)), new Fn(e, "Y", 0, (f, n, a, b, c, r) -> Y198_69((S3) f)), new Fn(e, "D", 1, (f, n, a, b, c, r) -> D201_70((S3) f, a)), new Fn(e, "S", 0, (f, n, a, b, c, r) -> S205_70((S3) f)), new Fn(e, "H", 0, (f, n, a, b, c, r) -> H208_71((S3) f)), new Fn(e, "L", 0, (f, n, a, b, c, r) -> L211_71((S3) f)), new Fn(e, "C", 1, (f, n, a, b, c, r) -> C214_71((S3) f, a)));
		Rt.drop(rt.callM(e.Sim_5, "use", "homes", new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous218_73((S3) f, a))));
		return Rt.GO;
	}
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			xmain4_16(s3);
			xmain13_30(s3);
			xmain23_40(s3);
		}
		return Rt.U;
	}
	static Object anonymous25_22(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object g_28 = p0;
		Object i_29 = p1;
		Rt.drop(rt.put(e.POS_7, rt.at(g_28, 0), i_29));
		return Rt.U;
	}
	static Object get30_23(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object s_33 = p0;
		Object g_34 = p1;
		Object i_35 = rt.at(e.POS_7, g_34);
		return rt.at(rt.at(rt.at(e.GENE_6, i_35), 1), rt.m_indexOf(e.D36_8, rt.at(s_33, i_35)));
	}
	static Object set36_23(S3 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		Object s_39 = p0;
		Object g_40 = p1;
		Object v_41 = p2;
		Object i_42 = rt.at(e.POS_7, g_40);
		double n_43 = rt.m_indexOf(rt.at(rt.at(e.GENE_6, i_42), 1), v_41);
		return ((n_43 < 0.0) ? s_39 : Rt.add(Rt.add(rt.m_slice(s_39, Rt.box(0), i_42), rt.at(e.D36_8, n_43)), rt.m_slice(s_39, Rt.add(i_42, Rt.box(1)))));
	}
	static Object wall44_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object g_47 = p0;
		return Rt.cat(rt.at(e.NICE_18, g_47), " walls");
	}
	static Object roof48_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object g_51 = p0;
		return Rt.cat("a ", rt.at(e.NICE_18, g_51), " roof");
	}
	static Object shape52_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object g_55 = p0;
		return rt.at(e.SHAPE_19, g_55);
	}
	static Object win56_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object g_59 = p0;
		return Rt.cat(rt.at(Rt.ob(H1192, "small square", "tall", "wide", "paired"), g_59), " windows");
	}
	static Object frame60_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object g_63 = p0;
		return rt.at(e.NICE_18, g_63);
	}
	static Object beams64_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object g_67 = p0;
		return (Rt.truthy(g_67) ? Rt.cat("beams every ", g_67, " blocks") : "plain walls");
	}
	static Object door68_37(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object g_71 = p0;
		return Rt.cat("a ", g_71, " door");
	}
	static Object who72_38(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object id_75 = p0;
		return (Rt.truthy(id_75) ? Rt.cat("{p:", id_75, "}") : "somebody");
	}
	static Object gene76_38(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object c_79 = p0;
		Object g_80 = rt.at(e.GENE_6, rt.m_indexOf(e.D36_8, rt.at(c_79, 0)));
		return rt.callE(e.say1_20, rt.at(g_80, 0), Rt.many(rt.at(rt.at(g_80, 1), rt.m_indexOf(e.D36_8, rt.at(c_79, 1)))));
	}
	static Object F81_41(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_84 = p0;
		Object b_85 = p1;
		Object l_86 = Rt.cat(rt.at(e.NICE_18, get30_23(e, a_84, "wall")), ", with ", rt.at(e.SHAPE_19, get30_23(e, a_84, "shape")), " in ", rt.at(e.NICE_18, get30_23(e, a_84, "roof")));
		return Rt.arr((Rt.truthy(b_85) ? Rt.cat(who72_38(e, b_85), " built here, in ", l_86, ".") : Rt.cat("Built in ", l_86, ".")), (Rt.truthy(b_85) ? Rt.cat(who72_38(e, b_85), " needed somewhere to live and used what was lying around: ", l_86, ".") : Rt.cat("Put up with what was lying around: ", l_86, ".")));
	}
	static Object O87_42(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_90 = p0;
		return Rt.arr(Rt.cat("Nobody wrote down why it was built. It was ", rt.at(e.NICE_18, get30_23(e, a_90, "wall")), ", with ", rt.at(e.SHAPE_19, get30_23(e, a_90, "shape")), " in ", rt.at(e.NICE_18, get30_23(e, a_90, "roof")), "."));
	}
	static Object P91_43(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_94 = p0;
		return Rt.arr(Rt.cat(who72_38(e, a_94), " grew up in a house that looked like this, so this one does too."), Rt.cat("It is ", who72_38(e, a_94), "'s house again, near enough, with a different kettle."));
	}
	static Object U195_44(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_98 = p0;
		return Rt.arr((Rt.truthy(a_98) ? Rt.cat(who72_38(e, a_98), " was born, and there was nowhere to put them. They went up.") : "Another baby, and nowhere to put it. They went up instead of out."), "The baby had been sleeping in a drawer. Now there is an upstairs.");
	}
	static Object U299_45(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Too many people in too few rooms, so they put another floor on top.", "Two of them had stopped speaking and needed a ceiling between them.", "There was no room left on either side, so they built upwards.");
	}
	static Object U3102_46(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("There was money for a second floor, and people would be able to see it.", "Things were going well. They added a floor, and mention the stairs.");
	}
	static Object R1105_47(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_108 = p0;
		return Rt.arr((Rt.truthy(a_108) ? Rt.cat(who72_38(e, a_108), " was born, so they built another room.") : "Another baby, so another room."), "The baby had been sleeping in a drawer, so they built a room.");
	}
	static Object R2109_48(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Someone finally asked for their own room.", "A grandparent moved in, with opinions and a chair. They got a room.", "Two of them had stopped speaking and needed a wall.");
	}
	static Object R3112_49(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Things were going well, so they added a room and are deciding what it is for.", "Built on a good room, for visitors. Visitors have been told not to touch it.");
	}
	static Object W115_50(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1194 = Rt.U;
		Object a_118 = p0;
		return Rt.arr((Rt.truthy((t1194 = rt.at(Rt.ob(H1193, "Built a barn. The animals had been in the kitchen.", "Added a shed for axes, and for the wood that does not fit in the woodpile.", "Built a store for tools and interesting stones.", "Built a small forge at home, slightly away from anything that burns.", "Built a workshop. Every other house on the street is unfinished in there.", "Added a room for herbs. Most of them are labelled.", "Built a storeroom, and put a lock on it.", "Added a quiet room with candles.", "Added a room for lessons, on the far side from the bedrooms.", "Built a room for boots, armour and complaints.", "Added a shed for nets."), a_118))) ? t1194 : "Added a workshop."));
	}
	static Object T119_51(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Added a tower. It has no purpose, but you can see everyone from it.", "Added a tower. They say it is for the view.", "Added a tower. The neighbours have opinions.");
	}
	static Object m122_52(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_125 = p0;
		Object b_126 = p1;
		return Rt.arr(Rt.cat("Could finally afford it, so they rebuilt the walls in ", rt.at(e.NICE_18, rt.at(rt.at(rt.at(e.GENE_6, 1), 1), rt.m_indexOf(e.D36_8, a_125))), "."), Rt.cat("Rebuilt the walls in ", rt.at(e.NICE_18, rt.at(rt.at(rt.at(e.GENE_6, 1), 1), rt.m_indexOf(e.D36_8, a_125))), ". The old ones went into other people's sheds."));
	}
	static Object o127_53(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_130 = p0;
		Object n_131 = rt.at(e.NICE_18, rt.at(rt.at(rt.at(e.GENE_6, 3), 1), rt.m_indexOf(e.D36_8, a_130)));
		return Rt.arr(Rt.cat("Replaced the whole roof with ", n_131, ". It no longer leaks."), Rt.cat("Replaced the whole roof with ", n_131, ". They mention what it cost."), Rt.cat("Put on a new roof of ", n_131, ". You can see it from the well."));
	}
	static Object c132_54(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_135 = p0;
		Object b_136 = p1;
		return Rt.arr(Rt.cat("Liked what ", who72_38(e, b_136), " had done and copied it: ", gene76_38(e, a_135), "."), Rt.cat(who72_38(e, b_136), " had ", gene76_38(e, a_135), ". Now there are two."), Rt.cat("Went round to ", who72_38(e, b_136), "'s for dinner and came home wanting ", gene76_38(e, a_135), "."));
	}
	static Object d137_55(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_140 = p0;
		return Rt.arr(Rt.cat("Got tired of looking like everyone else and changed to ", gene76_38(e, a_140), "."), Rt.cat("Nobody else on the street has ", gene76_38(e, a_140), ", which was the reason."));
	}
	static Object u141_56(S3 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_144 = p0;
		Object b_145 = p1;
		return Rt.arr(Rt.cat("Changed to ", gene76_38(e, a_144), ", so that nobody would think they had copied ", who72_38(e, b_145), "."), Rt.cat(who72_38(e, b_145), " has the old kind. They have ", gene76_38(e, a_144), " now, and they are not speaking."));
	}
	static Object p146_57(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Built a porch, so people would stop and talk.", "Built a porch. It was meant for boots, and is mostly used for gossip.");
	}
	static Object l149_58(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Hung lanterns on every corner, to be on the safe side.", "Something groaned outside one night. There are lanterns on every corner now.");
	}
	static Object b152_59(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Put flower boxes under the windows.", "Put out flower boxes. The goat has been spoken to.");
	}
	static Object a155_60(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_158 = p0;
		return Rt.arr((Rt.is(a_158, "trade") ? "Put up a striped awning and started selling things from the window." : "Hung coloured cloth over the door."));
	}
	static Object n159_61(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Put a bench by the door. It is never empty.", "Put out a bench for the older ones, who had been using the wall.");
	}
	static Object h162_62(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Took in some bees. The bees have not complained.");
	}
	static Object w165_62(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Stacked a woodpile against the wall, very neatly.");
	}
	static Object f168_62(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Put up a flag, in case anyone forgot whose street it was.", "Put up a flag in the clan's colours.");
	}
	static Object s171_62(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Hung herbs to dry by the door.");
	}
	static Object g174_63(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_177 = p0;
		return (Rt.same(a_177, 2) ? Rt.arr("Planted flowers. Not to eat, just to have.") : Rt.arr(Rt.cat("Fenced off a patch and planted ", rt.at(Rt.arr("wheat", "cabbage", "", "beetroot"), a_177), "."), Rt.cat("Planted ", rt.at(Rt.arr("wheat", "cabbage", "", "beetroot"), a_177), " by the house. It is a small patch, and it is discussed daily.")));
	}
	static Object G178_64(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Took out the wooden bars and put in glass. A bird found it within the hour.", "Put glass in the windows. It is warmer, and people wave.");
	}
	static Object B181_65(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Got proper beds. The straw went to the goat.");
	}
	static Object N184_66(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_187 = p0;
		return Rt.arr(Rt.cat(who72_38(e, a_187), " moved in and kept most of it as it was."), Rt.cat("The house had stood empty. ", who72_38(e, a_187), " aired it and moved in."));
	}
	static Object A188_67(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_191 = p0;
		return Rt.arr(Rt.cat(who72_38(e, a_191), " has the house now."));
	}
	static Object E192_67(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("The last of the family left, and nobody has moved in yet.", "Nobody lives here at the moment. The door sticks.");
	}
	static Object Z195_68(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Times were hard. They took the top floor down and sold the boards.", "Could not keep all of it up, so they took part of it down.");
	}
	static Object Y198_69(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Times were hard. One room was coming down by itself, so they helped it.");
	}
	static Object D201_70(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_204 = p0;
		return Rt.arr(Rt.cat(who72_38(e, a_204), " ordered every door in town the same colour, so this one matches."));
	}
	static Object S205_70(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("The storm had the roof. This one has more nails in it.", "Put the roof back after the storm.");
	}
	static Object H208_71(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Painted the door red, because their belief asks for it.");
	}
	static Object L211_71(S3 e) {
		final Rt rt = e.rt;
		return Rt.arr("Lightning hit it. They mended the corner and kept the scorched beam to show people.");
	}
	static Object C214_71(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object a_217 = p0;
		return Rt.arr(Rt.cat("Went over to the clan's way of building, with ", gene76_38(e, a_217), "."));
	}
	static Object anonymous218_73(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t1195 = Rt.U;
		S220 s220 = new S220(e);
		s220.k_221 = p0;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t1195 = s220.k_221), (s220.rnd_222 = rt.get(t1195, "rnd"))), (s220.has_223 = rt.get(t1195, "has"))), (s220.pick_224 = rt.get(t1195, "pick"))), (s220.ri_225 = rt.get(t1195, "ri"))), (s220.log_226 = rt.get(t1195, "log"))), (s220.at_227 = rt.get(t1195, "at"))), (s220.because_228 = rt.get(t1195, "because"))), (s220.life_229 = rt.get(t1195, "life"))), (s220.cool_230 = rt.get(t1195, "cool"))), (s220.say_231 = rt.get(t1195, "say"))), (s220.year_232 = rt.get(t1195, "year"))), (s220.age_233 = rt.get(t1195, "age"))), (s220.opin_234 = rt.get(t1195, "opin"))), (s220.seedAt_235 = rt.get(t1195, "seedAt"))), (s220.mix_236 = rt.get(t1195, "mix"))), (s220.clamp_237 = rt.get(t1195, "clamp"))), (s220.W_238 = rt.get(t1195, "W"))), (s220.H_239 = rt.get(t1195, "H"))), t1195));
		s220.fresh_243 = Rt.arr();
		s220.LOOKS_249 = Rt.arr("roof", "shape", "wall", "win", "door", "beams", "col", "frame", "base", "eave");
		s220.DIR_261 = Rt.arr(Rt.arr(Rt.box(1), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box(1)), Rt.arr(Rt.box((-1)), Rt.box(0)), Rt.arr(Rt.box(0), Rt.box((-1))));
		s220.RANGE_271 = Rt.arr(Rt.arr(Rt.box(1), Rt.box(1)), Rt.arr(Rt.box(1), Rt.box(2)), Rt.arr(Rt.box(2), Rt.box(4)), Rt.arr(Rt.box(3), Rt.box(7)));
		s220.why_282 = new Fn(s220, "why", 1, (f, n, a, b, c, r) -> why1036_181((S220) f, a));
		return Rt.ob(H1196, new Fn(s220, "load", 0, (f, n, a, b, c, r) -> load1046_184((S220) f)), new Fn(s220, "built", 2, (f, n, a, b, c, r) -> built1054_185((S220) f, a, b)), new Fn(s220, "month", 0, (f, n, a, b, c, r) -> month1059_186((S220) f)), new Fn(s220, "year", 0, (f, n, a, b, c, r) -> year1067_187((S220) f)), new Fn(s220, "split", 1, (f, n, a, b, c, r) -> split1070_188((S220) f, a)), new Fn(s220, "event", 1, (f, n, a, b, c, r) -> event1091_190((S220) f, a)), s220.why_282, e.GENE_6, new Fn(s220, "decode", 1, (f, n, a, b, c, r) -> decode1128_195((S220) f, a)), Rt.ob(H1197, new Fn(s220, "house", 1, (f, n, a, b, c, r) -> house1138_197((S220) f, a)), new Fn(s220, "person", 1, (f, n, a, b, c, r) -> person1151_198((S220) f, a)), new Fn(s220, "town", 1, (f, n, a, b, c, r) -> town1164_199((S220) f, a)), new Fn(s220, "clan", 1, (f, n, a, b, c, r) -> clan1170_200((S220) f, a)), new Fn(s220, "world", 0, (f, n, a, b, c, r) -> world1175_201((S220) f))));
	}
	static Object get1283_75(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object id_286 = p0;
		return rt.m_get(rt.callM(e.k_221, "idx"), id_286);
	}
	static Object homes287_75(S220 e) {
		final Rt rt = e.rt;
		return rt.get(rt.callM(e.k_221, "S"), "homes");
	}
	static Object hall290_75(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object h_293 = p0;
		return rt.at(rt.get(h_293, "r"), 0);
	}
	static Object note294_76(S220 e, Object p0, Object p1, Object p2, Object p3, Object p4) {
		final Rt rt = e.rt;
		Object t1198 = Rt.U; Object t1199 = Rt.U; Object t1200 = Rt.U; Object t1201 = Rt.U; double t1202 = 0;
		Object h_297 = p0;
		Object code_298 = p1;
		Object a_299 = p2;
		Object b_300 = p3;
		Object e_301 = p4;
		Object w_302 = Rt.arr(rt.call(e.year_232), code_298, (Rt.truthy((t1198 = a_299)) ? t1198 : Rt.box(0)), (Rt.truthy((t1199 = b_300)) ? t1199 : Rt.box(0)), (Rt.truthy((t1200 = e_301)) ? t1200 : Rt.box(0)));
		while (((rt.nlen(w_302) > 2.0) && !(Rt.truthy(rt.at(w_302, (rt.nlen(w_302) - 1.0)))))) {
			Rt.drop(rt.m_pop(w_302));
		}
		Rt.drop(rt.m_push(rt.get(h_297, "w"), w_302));
		while ((rt.nlen(rt.get(h_297, "w")) > 11.0)) {
			Rt.drop(rt.m_splice(rt.get(h_297, "w"), Rt.box(((rt.nlen(rt.get(h_297, "w")) > 4.0) ? 2 : 1)), Rt.box(1)));
		}
		Rt.drop(Rt.last(rt.set(t1201 = h_297, "v", Rt.box((t1202 = Rt.n(rt.get(t1201, "v"))) + 1)), t1202));
		return Rt.U;
	}
	static Object country303_79(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object i_306 = p0;
		Object T_307 = rt.callM(e.k_221, "ter");
		double x_308 = (Rt.n(i_306) % Rt.n(e.W_238));
		int y_309 = (Rt.i32((Rt.n(i_306) / Rt.n(e.W_238))) | 0);
		double dry_310 = 0.0;
		int rock_311 = 0;
		double sea_312 = 0.0;
		int n_313 = 0;
		{
			double b_316 = (double) ((-9));
			for (; (b_316 <= 9.0); Rt.drop((b_316 = (b_316 + (double) (2))))) {
				{
					double a_318 = (double) ((-9));
					for (; (a_318 <= 9.0); Rt.drop((a_318 = (a_318 + (double) (2))))) {
						{
							double X_320 = (x_308 + a_318);
							double Y_321 = ((double) (y_309) + b_316);
							if (((((X_320 < 0.0) || (Y_321 < 0.0)) || (X_320 >= Rt.n(e.W_238))) || (Y_321 >= Rt.n(e.H_239)))) {
								continue;
							}
							Object t_322 = rt.at(rt.get(T_307, "type"), (X_320 + (Y_321 * Rt.n(e.W_238))));
							Rt.drop((n_313++));
							if ((Rt.n(t_322) < 2.0)) {
								Rt.drop((sea_312++));
							} else {
								if (Rt.same(t_322, 2)) {
									Rt.drop((dry_310 = (dry_310 + 0.8)));
								} else {
									if (Rt.same(t_322, 4)) {
										Rt.drop((dry_310 = (dry_310 + (double) (1))));
									} else {
										if ((Rt.same(t_322, 5) || Rt.same(t_322, 6))) {
											Rt.drop((rock_311++));
										}
									}
								}
							}
						}
					}
				}
			}
		}
		Rt.drop((sea_312 = (sea_312 * 1.3)));
		Rt.drop((dry_310 = (dry_310 * 1.2)));
		double m_314 = Num.max(sea_312, dry_310, (double) (rock_311));
		return ((m_314 < ((double) (n_313) * 0.17)) ? "forest" : ((m_314 == sea_312) ? "coast" : ((m_314 == rock_311) ? "hills" : "desert")));
	}
	static Object cheap323_82(S220 e, Object p0, int p1) {
		final Rt rt = e.rt;
		S325 s325 = new S325(e);
		Object L_326 = p0;
		s325.w_327 = p1;
		Object o_328 = rt.m_filter(L_326, new Fn(s325, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous329_82((S325) f, a))));
		return rt.at(rt.call(e.pick_224, (Rt.truthy(rt.len(o_328)) ? o_328 : L_326)), 0);
	}
	static boolean anonymous329_82(S325 e, Object p0) {
		final Rt rt = e.rt;
		Object a_332 = p0;
		return (rt.nat(a_332, 1) <= (double) (e.w_327));
	}
	static Object newTaste333_83(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object land_336 = p0;
		Object L_337 = rt.at(u3.LANDS_11, land_336);
		Object v_338 = Rt.ob(H1203, rt.call(e.pick_224, rt.get(L_337, "frame")), cheap323_82(e, rt.get(L_337, "wall"), 1), rt.call(e.pick_224, rt.get(L_337, "base")), cheap323_82(e, rt.get(L_337, "roof"), 1), rt.call(e.pick_224, rt.get(L_337, "shape")), rt.call(e.pick_224, Rt.arr(Rt.box(0), Rt.box(2), Rt.box(3), Rt.box(3), Rt.box(4))), rt.call(e.ri_225, Rt.box(2)), rt.call(e.pick_224, Rt.arr("small", "tall", "wide", "pair")), Rt.add(Rt.box(1), rt.call(e.ri_225, Rt.box(2))), Rt.box(((double) (3) + (double) ((Rt.truthy(rt.call(e.has_223, Rt.box(0.4))) ? 1 : 0)))), rt.call(e.ri_225, Rt.box(8)), rt.call(e.pick_224, Rt.arr("oak", "spruce", "dark", "red", "blue")));
		Object s_339 = "";
		for (It i340 = rt.iter(u3.GENE_6); i340.next(); ) {
			Object g_341 = i340.v;
			Rt.drop((s_339 = Rt.cat(s_339, rt.at(u3.D36_8, rt.m_indexOf(rt.at(g_341, 1), rt.at(v_338, rt.at(g_341, 0)))))));
		}
		return s_339;
	}
	static Object styleOf342_85(S220 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object c_345 = p0;
		Object i_346 = p1;
		Object S_347 = rt.callM(e.k_221, "S");
		Object q_348 = rt.get(S_347, "homeStyle");
		if (!(Rt.truthy(rt.at(q_348, c_345)))) {
			{
				Object keep_350 = rt.get(S_347, "r");
				Rt.drop(rt.call(e.seedAt_235, c_345, Rt.box(311)));
				Object o_351 = rt.at(rt.get(rt.callM(e.k_221, "S"), "clans"), c_345);
				Rt.drop(rt.put(q_348, c_345, flatFix352_86(e, newTaste333_83(e, (((((Rt.n(c_345) > 1.0) && Rt.truthy(o_351)) && !(Rt.truthy(rt.get(o_351, "from")))) && Rt.truthy(rt.call(e.has_223, Rt.box(0.75)))) ? rt.call(e.pick_224, Rt.arr("forest", "coast", "desert", "desert", "hills")) : country303_79(e, i_346))))));
				Rt.drop(rt.set(S_347, "r", keep_350));
			}
		}
		return rt.at(q_348, c_345);
	}
	static Object flatFix352_86(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object s_355 = p0;
		return ((Rt.is(get30_23(u3, s_355, "shape"), "flat") && (rt.m_indexOf(Rt.arr("mud", "sandstone", "acaroof", "turf"), get30_23(u3, s_355, "roof")) < 0.0)) ? set36_23(u3, s_355, "roof", "mud") : s_355);
	}
	static Object townStyle356_87(S220 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t_359 = p0;
		Object i_360 = p1;
		Object S_361 = rt.callM(e.k_221, "S");
		Object q_362 = rt.get(S_361, "homeStyle");
		Object id_363 = Rt.cat("t", rt.get(t_359, "id"));
		if (Rt.truthy(rt.at(q_362, id_363))) {
			return rt.at(q_362, id_363);
		}
		Object keep_364 = rt.get(S_361, "r");
		Object s_365 = styleOf342_85(e, rt.get(t_359, "clan"), i_360);
		Rt.drop(rt.call(e.seedAt_235, rt.get(t_359, "u"), Rt.box(314)));
		if ((Rt.n(rt.get(t_359, "y0")) > 2.0)) {
			{
				Object n_367 = newTaste333_83(e, country303_79(e, i_360));
				{
					int m_369 = 0;
					for (; ((double) (m_369) < 3.0); Rt.drop((m_369++))) {
						{
							Object g_371 = rt.call(e.pick_224, e.LOOKS_249);
							s_365 = set36_23(u3, s_365, g_371, get30_23(u3, n_367, g_371));
						}
					}
				}
			}
		}
		Rt.drop(rt.set(S_361, "r", keep_364));
		return rt.put(q_362, id_363, flatFix352_86(e, s_365));
	}
	static Object wallFor372_88(S220 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1204 = Rt.U;
		Object m_375 = p0;
		Object s_376 = p1;
		Object u_377 = p2;
		Object F_378 = (Rt.truthy((t1204 = rt.at(u3.FROM_M_12, m_375))) ? t1204 : rt.get(u3.FROM_M_12, "oak"));
		Object w_379 = get30_23(u3, s_376, "wall");
		return ((rt.m_indexOf(F_378, w_379) >= 0.0) ? w_379 : rt.at(F_378, (Math.abs(Rt.n(rt.call(e.mix_236, u_377, Rt.box(313), Rt.box(((rt.nlen(m_375) * 7.0) + rt.m_charCodeAt(m_375, Rt.box(0))))))) % rt.nlen(F_378))));
	}
	static Object mould380_89(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object b_383 = p0;
		Object h_384 = rt.at(homes287_75(e), rt.get(b_383, "id"));
		Object s_385 = rt.at(rt.get(h_384, "k"), rt.at(hall290_75(e, h_384), 4));
		Rt.drop(rt.set(b_383, "m", rt.at(u3.TO_M_14, get30_23(u3, s_385, "wall"))));
		Rt.drop(rt.set(b_383, "r", rt.at(u3.TO_R_16, get30_23(u3, s_385, "roof"))));
		return Rt.U;
	}
	static Object restyle386_90(S220 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		S388 s388 = new S388(e);
		Object h_389 = p0;
		Object g_390 = p1;
		Object v_391 = p2;
		s388.all_392 = Rt.arr();
		for (It i400 = rt.iter(rt.get(h_389, "r")); i400.next(); ) {
			Object r_401 = i400.v;
			{
				int n_403 = 4;
				for (; ((double) (n_403) < rt.nlen(r_401)); Rt.drop((n_403++))) {
					{
						Object s_405 = rt.at(rt.get(h_389, "k"), rt.at(r_401, n_403));
						Rt.drop(rt.put(r_401, n_403, put394_91(s388, (((Rt.same(rt.at(r_401, 2), 2) || Rt.same(rt.at(r_401, 2), 3)) && !Rt.is(g_390, "roof")) ? s_405 : set36_23(u3, s_405, g_390, v_391)))));
					}
				}
			}
		}
		Rt.drop(rt.set(h_389, "k", s388.all_392));
		return Rt.U;
	}
	static Object put394_91(S388 e, Object p0) {
		final Rt rt = e.rt;
		Object s_397 = p0;
		Object n_398 = Rt.box(rt.m_indexOf(e.all_392, s_397));
		if ((Rt.n(n_398) < 0.0)) {
			{
				n_398 = rt.len(e.all_392);
				Rt.drop(rt.m_push(e.all_392, s_397));
			}
		}
		return n_398;
	}
	static Object taste406_92(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object h_409 = p0;
		return rt.at(rt.get(h_409, "k"), rt.at(hall290_75(e, h_409), 4));
	}
	static Object code410_92(S220 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object g_413 = p0;
		Object v_414 = p1;
		return Rt.add(rt.at(u3.D36_8, rt.at(u3.POS_7, g_413)), rt.at(u3.D36_8, rt.m_indexOf(rt.at(rt.at(u3.GENE_6, rt.at(u3.POS_7, g_413)), 1), v_414)));
	}
	static double X0415_95(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object r_418 = p0;
		return (rt.nat(r_418, 0) % 16.0);
	}
	static int Z0419_95(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object r_422 = p0;
		return (Rt.i32(rt.nat(r_422, 0)) >> 4);
	}
	static double WD423_95(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object r_426 = p0;
		return (rt.nat(r_426, 1) % 16.0);
	}
	static int DP427_95(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object r_430 = p0;
		return (Rt.i32(rt.nat(r_430, 1)) >> 4);
	}
	static Object front431_96(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object h_434 = p0;
		return Rt.arr(Rt.add(Rt.box((Rt.n(rt.get(h_434, "p")) % 16.0)), rt.at(rt.at(e.DIR_261, rt.get(h_434, "f")), 0)), Rt.add(Rt.box((Rt.i32(Rt.n(rt.get(h_434, "p"))) >> 4)), rt.at(rt.at(e.DIR_261, rt.get(h_434, "f")), 1)));
	}
	static double units435_97(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object h_438 = p0;
		double n_439 = 0.0;
		for (It i440 = rt.iter(rt.get(h_438, "r")); i440.next(); ) {
			Object r_441 = i440.v;
			if ((rt.nat(r_441, 2) < 2.0)) {
				Rt.drop((n_439 = (n_439 + (rt.nlen(r_441) - 4.0))));
			}
		}
		return n_439;
	}
	static boolean free442_98(S220 e, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5) {
		final Rt rt = e.rt;
		Object t1205 = Rt.U; Object t1206 = Rt.U; Object t1207 = Rt.U; Object t1208 = Rt.U;
		Object h_445 = p0;
		Object x_446 = p1;
		Object z_447 = p2;
		Object w_448 = p3;
		Object d_449 = p4;
		Object lap_450 = p5;
		if (((((Rt.n(x_446) < 2.0) || (Rt.n(z_447) < 2.0)) || (Rt.n(Rt.add(x_446, w_448)) > 14.0)) || (Rt.n(Rt.add(z_447, d_449)) > 14.0))) {
			return false;
		}
		Object ox_451 = Rt.U;
		Object oz_452 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t1205 = rt.row(front431_96(e, h_445))), (ox_451 = rt.at(t1205, 0))), (oz_452 = rt.at(t1205, 1))), t1205));
		double dx_453 = (Rt.n(rt.get(h_445, "p")) % 16.0);
		int dz_454 = (Rt.i32(Rt.n(rt.get(h_445, "p"))) >> 4);
		for (It i455 = rt.iter((Rt.truthy(lap_450) ? Rt.arr(Rt.arr(ox_451, oz_452), Rt.arr(Rt.box(dx_453), Rt.box(dz_454)), Rt.arr(Rt.add(ox_451, rt.at(rt.at(e.DIR_261, rt.get(h_445, "f")), 0)), Rt.add(oz_452, rt.at(rt.at(e.DIR_261, rt.get(h_445, "f")), 1))), Rt.arr(Rt.add(Rt.box(dx_453), rt.at(rt.at(e.DIR_261, rt.get(h_445, "f")), 1)), Rt.add(Rt.box(dz_454), rt.at(rt.at(e.DIR_261, rt.get(h_445, "f")), 0))), Rt.arr(Rt.box((dx_453 - rt.nat(rt.at(e.DIR_261, rt.get(h_445, "f")), 1))), Rt.box(((double) (dz_454) - rt.nat(rt.at(e.DIR_261, rt.get(h_445, "f")), 0))))) : Rt.arr(Rt.arr(ox_451, oz_452), Rt.arr(Rt.add(ox_451, rt.at(rt.at(e.DIR_261, rt.get(h_445, "f")), 0)), Rt.add(oz_452, rt.at(rt.at(e.DIR_261, rt.get(h_445, "f")), 1)))))); i455.next(); ) {
			Object a_456 = Rt.U;
			Object b_457 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t1207 = rt.row(i455.v)), (a_456 = rt.at(t1207, 0))), (b_457 = rt.at(t1207, 1))), t1207));
			if ((((Rt.ge(a_456, x_446) && Rt.ge(b_457, z_447)) && Rt.lt(a_456, Rt.add(x_446, w_448))) && Rt.lt(b_457, Rt.add(z_447, d_449)))) {
				return false;
			}
		}
		if (Rt.truthy(rt.get(h_445, "q"))) {
			{
				double gx_459 = (rt.nat(rt.get(h_445, "q"), 0) % 16.0);
				int gz_460 = (Rt.i32(rt.nat(rt.get(h_445, "q"), 0)) >> 4);
				double gw_461 = (rt.nat(rt.get(h_445, "q"), 1) % 16.0);
				int gd_462 = (Rt.i32(rt.nat(rt.get(h_445, "q"), 1)) >> 4);
				if (((((Rt.n(x_446) < (gx_459 + gw_461)) && (gx_459 < Rt.n(Rt.add(x_446, w_448)))) && (Rt.n(z_447) < ((double) (gz_460) + (double) (gd_462)))) && ((double) (gz_460) < Rt.n(Rt.add(z_447, d_449))))) {
					return false;
				}
			}
		}
		if (!(Rt.truthy(lap_450))) {
			for (It i463 = rt.iter(rt.get(h_445, "r")); i463.next(); ) {
				Object r_464 = i463.v;
				{
					double a_466 = X0415_95(e, r_464);
					int b_467 = Z0419_95(e, r_464);
					double c_468 = WD423_95(e, r_464);
					int e_469 = DP427_95(e, r_464);
					double ox1_470 = (Math.min(Rt.n(Rt.add(x_446, w_448)), (a_466 + c_468)) - Math.max(Rt.n(x_446), a_466));
					double oz1_471 = (Math.min(Rt.n(Rt.add(z_447, d_449)), ((double) (b_467) + (double) (e_469))) - Math.max(Rt.n(z_447), (double) (b_467)));
					if (((ox1_470 > 1.0) && (oz1_471 > 1.0))) {
						return false;
					}
				}
			}
		}
		return true;
	}
	static boolean out472_103(S220 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1209 = Rt.U; Object t1210 = Rt.U; Object t1211 = Rt.U; Object t1212 = Rt.U;
		Object h_475 = p0;
		Object more_476 = p1;
		Object g_477 = Rt.arr();
		{
			int i_483 = 0;
			for (; ((double) (i_483) < 256.0); Rt.drop((i_483++))) {
				Rt.drop(rt.m_push(g_477, Rt.box(0)));
			}
		}
		Object L_478 = (Rt.truthy(more_476) ? rt.m_concat(rt.get(h_475, "r"), Rt.arr(more_476)) : rt.get(h_475, "r"));
		for (It i484 = rt.iter(L_478); i484.next(); ) {
			Object r_485 = i484.v;
			{
				int z_487 = Z0419_95(e, r_485);
				for (; ((double) (z_487) < ((double) (Z0419_95(e, r_485)) + (double) (DP427_95(e, r_485)))); Rt.drop((z_487++))) {
					{
						double x_489 = X0415_95(e, r_485);
						for (; (x_489 < (X0415_95(e, r_485) + WD423_95(e, r_485))); Rt.drop((x_489++))) {
							Rt.drop(rt.nput(g_477, (x_489 + ((double) (z_487) * 16.0)), (double) (1)));
						}
					}
				}
			}
		}
		if (Rt.truthy(rt.get(h_475, "q"))) {
			{
				int z_491 = (Rt.i32(rt.nat(rt.get(h_475, "q"), 0)) >> 4);
				int n_492 = 0;
				for (; ((double) (n_492) < (double) ((Rt.i32(rt.nat(rt.get(h_475, "q"), 1)) >> 4))); Rt.drop((n_492++))) {
					{
						double x_494 = (rt.nat(rt.get(h_475, "q"), 0) % 16.0);
						int m_495 = 0;
						for (; ((double) (m_495) < (rt.nat(rt.get(h_475, "q"), 1) % 16.0)); Rt.drop((m_495++))) {
							Rt.drop(rt.nput(g_477, ((x_494 + (double) (m_495)) + (((double) (z_491) + (double) (n_492)) * 16.0)), (double) (1)));
						}
					}
				}
			}
		}
		Object ox_479 = Rt.U;
		Object oz_480 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t1209 = rt.row(front431_96(e, h_475))), (ox_479 = rt.at(t1209, 0))), (oz_480 = rt.at(t1209, 1))), t1209));
		Object Q_481 = Rt.arr(Rt.add(ox_479, Rt.box((Rt.n(oz_480) * 16.0))));
		if (Rt.truthy(rt.at(g_477, rt.at(Q_481, 0)))) {
			return false;
		}
		Rt.drop(rt.nput(g_477, rt.at(Q_481, 0), (double) (1)));
		{
			int n_497 = 0;
			for (; ((double) (n_497) < rt.nlen(Q_481)); Rt.drop((n_497++))) {
				{
					double x_499 = (rt.nat(Q_481, n_497) % 16.0);
					int z_500 = (Rt.i32(rt.nat(Q_481, n_497)) >> 4);
					if (((((x_499 < 2.0) || ((double) (z_500) < 2.0)) || (x_499 > 13.0)) || ((double) (z_500) > 13.0))) {
						return true;
					}
					for (It i501 = rt.iter(e.DIR_261); i501.next(); ) {
						Object a_502 = Rt.U;
						Object b_503 = Rt.U;
						Rt.drop(Rt.last(Rt.last(Rt.last((t1211 = rt.row(i501.v)), (a_502 = rt.at(t1211, 0))), (b_503 = rt.at(t1211, 1))), t1211));
						{
							Object i_505 = Rt.add(Rt.add(Rt.box(x_499), a_502), Rt.box((Rt.n(Rt.add(Rt.box(z_500), b_503)) * 16.0)));
							if (!(Rt.truthy(rt.at(g_477, i_505)))) {
								{
									Rt.drop(rt.nput(g_477, i_505, (double) (1)));
									Rt.drop(rt.m_push(Q_481, i_505));
								}
							}
						}
					}
				}
			}
		}
		return false;
	}
	static boolean wing507_106(S220 e, Object p0, int p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		Object h_510 = p0;
		int use_511 = p1;
		Object look_512 = p2;
		Object small_513 = p3;
		Object best_514 = (Object) null;
		double bs_515 = (double) ((-99));
		for (It i517 = rt.iter(rt.get(h_510, "r")); i517.next(); ) {
			Object b_518 = i517.v;
			{
				if ((Rt.same(rt.at(b_518, 2), 4) || Rt.same(rt.at(b_518, 2), 2))) {
					continue;
				}
				double bx_520 = X0415_95(e, b_518);
				int bz_521 = Z0419_95(e, b_518);
				double bw_522 = WD423_95(e, b_518);
				int bd_523 = DP427_95(e, b_518);
				{
					int n_525 = 0;
					for (; ((double) (n_525) < 26.0); Rt.drop((n_525++))) {
						{
							Object w_527 = Rt.add(Rt.box((Rt.truthy(small_513) ? 4 : 5)), rt.call(e.ri_225, Rt.box((Rt.truthy(small_513) ? 2 : 3))));
							Object d_528 = Rt.add(Rt.box((Rt.truthy(small_513) ? 4 : 5)), rt.call(e.ri_225, Rt.box((Rt.truthy(small_513) ? 2 : 3))));
							Object e_529 = rt.call(e.ri_225, Rt.box(4));
							int share_530 = (Rt.truthy(rt.call(e.has_223, Rt.box(0.5))) ? 1 : 0);
							if ((Rt.same(e_529, rt.get(h_510, "f")) && Rt.same(b_518, hall290_75(e, h_510)))) {
								continue;
							}
							double off_531 = (Rt.truthy(rt.call(e.has_223, Rt.box(0.4))) ? 0.0 : (Rt.n(rt.call(e.ri_225, Rt.box(5))) - 2.0));
							double x_532 = (Rt.same(e_529, 0) ? ((bx_520 + bw_522) - (double) (share_530)) : (Rt.same(e_529, 2) ? ((bx_520 - Rt.n(w_527)) + (double) (share_530)) : (bx_520 + off_531)));
							double z_533 = (Rt.same(e_529, 1) ? (((double) (bz_521) + (double) (bd_523)) - (double) (share_530)) : (Rt.same(e_529, 3) ? (((double) (bz_521) - Rt.n(d_528)) + (double) (share_530)) : ((double) (bz_521) + off_531)));
							double lap_534 = (((Rt.n(e_529) % 2.0) == 0) ? (Math.min(Rt.n(Rt.add(Rt.box(z_533), d_528)), ((double) (bz_521) + (double) (bd_523))) - Math.max(z_533, (double) (bz_521))) : (Math.min(Rt.n(Rt.add(Rt.box(x_532), w_527)), (bx_520 + bw_522)) - Math.max(x_532, bx_520)));
							if (((lap_534 < 3.0) || !(free442_98(e, h_510, Rt.box(x_532), Rt.box(z_533), w_527, d_528, Rt.U)))) {
								continue;
							}
							double s_535 = ((((((Rt.n(w_527) * Rt.n(d_528)) * 0.16) + ((off_531 == 0) ? 1.2 : 0.0)) + (Rt.same(e_529, (Rt.n(Rt.add(rt.get(h_510, "f"), Rt.box(2))) % 4.0)) ? 1.5 : 0.0)) + (Rt.n(rt.call(e.rnd_222)) * 5.0)) - (double) ((Rt.same(rt.at(b_518, 2), 3) ? 3 : 0)));
							if ((s_535 > bs_515)) {
								{
									Object r_537 = Rt.arr(Rt.box((x_532 + (z_533 * 16.0))), Rt.add(w_527, Rt.box((Rt.n(d_528) * 16.0))), Rt.box(use_511), e_529, Rt.box(0));
									if (out472_103(e, h_510, r_537)) {
										{
											bs_515 = s_535;
											best_514 = r_537;
										}
									}
								}
							}
						}
					}
				}
			}
		}
		if (!(Rt.truthy(best_514))) {
			return false;
		}
		Object n_516 = Rt.box(rt.m_indexOf(rt.get(h_510, "k"), look_512));
		if ((Rt.n(n_516) < 0.0)) {
			{
				n_516 = rt.len(rt.get(h_510, "k"));
				Rt.drop(rt.m_push(rt.get(h_510, "k"), look_512));
			}
		}
		Rt.drop(rt.put(best_514, 4, n_516));
		Rt.drop(rt.m_push(rt.get(h_510, "r"), best_514));
		return true;
	}
	static boolean up540_111(S220 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		S542 s542 = new S542(e);
		s542.h_543 = p0;
		Object look_544 = p1;
		Object c_545 = rt.at(rt.m_sort(rt.m_filter(rt.get(s542.h_543, "r"), new Fn(s542, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous547_112((S542) f, a)))), new Fn(s542, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous551_112((S542) f, a, b)))), 0);
		if (!(Rt.truthy(c_545))) {
			return false;
		}
		Object n_546 = Rt.box(rt.m_indexOf(rt.get(s542.h_543, "k"), look_544));
		if ((Rt.n(n_546) < 0.0)) {
			{
				n_546 = rt.len(rt.get(s542.h_543, "k"));
				Rt.drop(rt.m_push(rt.get(s542.h_543, "k"), look_544));
			}
		}
		Rt.drop(rt.m_push(c_545, n_546));
		return true;
	}
	static boolean anonymous547_112(S542 e, Object p0) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		Object r_550 = p0;
		return ((((rt.nat(r_550, 2) < 2.0) && ((rt.nlen(r_550) - 4.0) < (double) (((units435_97(u220, e.h_543) > 4.0) ? 3 : 2)))) && (WD423_95(u220, r_550) > 4.0)) && ((double) (DP427_95(u220, r_550)) > 4.0));
	}
	static double anonymous551_112(S542 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t1213 = 0;
		Object a_554 = p0;
		Object b_555 = p1;
		return (Rt.truthy((t1213 = (rt.nlen(a_554) - rt.nlen(b_555)))) ? t1213 : (((rt.nat(b_555, 1) % 16.0) * (double) ((Rt.i32(rt.nat(b_555, 1)) >> 4))) - ((rt.nat(a_554, 1) % 16.0) * (double) ((Rt.i32(rt.nat(a_554, 1)) >> 4)))));
	}
	static boolean tower557_113(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1214 = Rt.U; Object t1215 = Rt.U; double t1216 = 0;
		Object h_560 = p0;
		Object b_561 = hall290_75(e, h_560);
		double x_562 = X0415_95(e, b_561);
		int z_563 = Z0419_95(e, b_561);
		double w_564 = WD423_95(e, b_561);
		int d_565 = DP427_95(e, b_561);
		Object C_566 = Rt.arr(Rt.arr(Rt.box((x_562 - 2.0)), Rt.box(((double) (z_563) - 2.0))), Rt.arr(Rt.box(((x_562 + w_564) - 3.0)), Rt.box(((double) (z_563) - 2.0))), Rt.arr(Rt.box((x_562 - 2.0)), Rt.box((((double) (z_563) + (double) (d_565)) - 3.0))), Rt.arr(Rt.box(((x_562 + w_564) - 3.0)), Rt.box((((double) (z_563) + (double) (d_565)) - 3.0))));
		Object s_567 = rt.call(e.ri_225, Rt.box(4));
		{
			int n_569 = 0;
			for (; ((double) (n_569) < 4.0); Rt.drop((n_569++))) {
				{
					Object a_571 = Rt.U;
					Object c_572 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last((t1214 = rt.row(rt.at(C_566, (Rt.n(Rt.add(Rt.box(n_569), s_567)) % 4.0)))), (a_571 = rt.at(t1214, 0))), (c_572 = rt.at(t1214, 1))), t1214));
					if (!(free442_98(e, h_560, a_571, c_572, Rt.box(5), Rt.box(5), Rt.box(1)))) {
						continue;
					}
					Object r_573 = Rt.arr(Rt.add(a_571, Rt.box((Rt.n(c_572) * 16.0))), Rt.box(((double) (5) + (5.0 * 16.0))), Rt.box(4), Rt.box(4));
					if (!(out472_103(e, h_560, r_573))) {
						continue;
					}
					double high_574 = Rt.n(get30_23(u3, taste406_92(e, h_560), "high"));
					double top_575 = 0.0;
					for (It i576 = rt.iter(rt.get(h_560, "r")); i576.next(); ) {
						Object q_577 = i576.v;
						top_575 = Math.max(top_575, ((rt.nlen(q_577) - 4.0) * (high_574 + (double) (1))));
					}
					{
						Object f_579 = rt.call(e.clamp_237, Rt.box(Math.ceil(((top_575 + (double) (4)) / 4.0))), Rt.box(3), Rt.box(5));
						for (; (Rt.n(f_579) > 0.0); Rt.drop(Rt.last(f_579 = Rt.box((t1216 = Rt.n(f_579)) - 1), t1216))) {
							Rt.drop(rt.m_push(r_573, rt.at(b_561, 4)));
						}
					}
					Rt.drop(rt.m_push(rt.get(h_560, "r"), r_573));
					return true;
				}
			}
		}
		return false;
	}
	static boolean garden580_114(S220 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t1217 = Rt.U; Object t1218 = Rt.U;
		Object h_583 = p0;
		Object crop_584 = p1;
		{
			int n_586 = 0;
			for (; ((double) (n_586) < 90.0); Rt.drop((n_586++))) {
				{
					Object w_588 = Rt.add(Rt.box(3), rt.call(e.ri_225, Rt.box(5)));
					Object d_589 = Rt.add(Rt.box(3), rt.call(e.ri_225, Rt.box(4)));
					Object x_590 = Rt.add(Rt.box(2), rt.call(e.ri_225, Rt.box((13.0 - Rt.n(w_588)))));
					Object z_591 = Rt.add(Rt.box(2), rt.call(e.ri_225, Rt.box((13.0 - Rt.n(d_589)))));
					Object g_592 = Rt.arr(Rt.add(x_590, Rt.box((Rt.n(z_591) * 16.0))), Rt.add(w_588, Rt.box((Rt.n(d_589) * 16.0))), crop_584);
					Object ox_593 = Rt.U;
					Object oz_594 = Rt.U;
					Rt.drop(Rt.last(Rt.last(Rt.last((t1217 = rt.row(front431_96(e, h_583))), (ox_593 = rt.at(t1217, 0))), (oz_594 = rt.at(t1217, 1))), t1217));
					boolean ok_595 = (((Rt.n(w_588) * Rt.n(d_589)) > 11.0) && !(((((Rt.n(ox_593) >= (Rt.n(x_590) - 1.0)) && Rt.le(ox_593, Rt.add(x_590, w_588))) && (Rt.n(oz_594) >= (Rt.n(z_591) - 1.0))) && Rt.le(oz_594, Rt.add(z_591, d_589)))));
					if (ok_595) {
						for (It i597 = rt.iter(rt.get(h_583, "r")); i597.next(); ) {
							Object r_598 = i597.v;
							{
								double a_600 = (X0415_95(e, r_598) - 1.0);
								double b_601 = ((double) (Z0419_95(e, r_598)) - 1.0);
								if (((((Rt.n(x_590) < ((a_600 + WD423_95(e, r_598)) + (double) (2))) && (a_600 < Rt.n(Rt.add(x_590, w_588)))) && (Rt.n(z_591) < ((b_601 + (double) (DP427_95(e, r_598))) + (double) (2)))) && (b_601 < Rt.n(Rt.add(z_591, d_589))))) {
									{
										ok_595 = false;
										break;
									}
								}
							}
						}
					}
					if (!(ok_595)) {
						continue;
					}
					Object was_596 = rt.get(h_583, "q");
					Rt.drop(rt.set(h_583, "q", g_592));
					if (out472_103(e, h_583, Rt.U)) {
						return true;
					}
					Rt.drop(rt.set(h_583, "q", was_596));
					if (!(Rt.truthy(was_596))) {
						Rt.drop(rt.del(h_583, "q"));
					}
				}
			}
		}
		return false;
	}
	static Object face603_117(S220 e, double p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		double i_606 = p0;
		Object t_607 = p1;
		Object r4_608 = p2;
		double dx_609 = (Rt.n(rt.get(t_607, "x")) - (i_606 % Rt.n(e.W_238)));
		double dz_610 = (Rt.n(rt.get(t_607, "y")) - (double) ((Rt.i32((i_606 / Rt.n(e.W_238))) | 0)));
		double ax_611 = Math.abs(dx_609);
		double az_612 = Math.abs(dz_610);
		if ((!(Rt.truthy(ax_611)) && !(Rt.truthy(az_612)))) {
			return r4_608;
		}
		return Rt.box(((ax_611 == az_612) ? (Rt.truthy((Rt.n(r4_608) % 2.0)) ? ((dz_610 > 0.0) ? 1 : 3) : ((dx_609 > 0.0) ? 0 : 2)) : ((ax_611 > az_612) ? ((dx_609 > 0.0) ? 0 : 2) : ((dz_610 > 0.0) ? 1 : 3))));
	}
	static Object found613619_120(S615 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		final S3 u3 = e.up.up;
		Object t1219 = Rt.U; Object t1220 = Rt.U; Object t1221 = Rt.U; Object t1222 = Rt.U; Object t1223 = Rt.U;
		e.S_620 = rt.callM(u220.k_221, "S");
		e.t_621 = rt.at(rt.get(e.S_620, "towns"), rt.get(e.b_616, "t"));
		e.p_622 = (Rt.truthy(rt.get(e.b_616, "f")) ? get1283_75(u220, rt.get(e.b_616, "f")) : (Object) null);
		e.keep_623 = rt.get(e.S_620, "r");
		Rt.drop(rt.call(u220.seedAt_235, rt.get(e.b_616, "id"), Rt.box(301)));
		Object land_624 = country303_79(u220, Rt.box(e.i_617));
		Object clan_625 = (Rt.truthy(e.p_622) ? rt.get(e.p_622, "clan") : rt.get(e.t_621, "clan"));
		e.s_626 = townStyle356_87(u220, e.t_621, Rt.box(e.i_617));
		e.par_627 = Rt.box(0);
		if (Rt.truthy(e.p_622)) {
			for (It i647 = rt.iter(Rt.arr(rt.get(e.p_622, "mo"), rt.get(e.p_622, "fa"))); i647.next(); ) {
				Object q_648 = i647.v;
				{
					Object m_650 = get1283_75(u220, q_648);
					Object B_651 = (Rt.truthy((t1220 = (Rt.truthy((t1219 = m_650)) ? Rt.box((Rt.n(rt.get(m_650, "h")) >= 0.0)) : t1219))) ? rt.at(rt.get(e.S_620, "bl"), rt.get(m_650, "h")) : t1220);
					Object o_652 = (Rt.truthy((t1221 = B_651)) ? rt.at(homes287_75(u220), rt.get(B_651, "id")) : t1221);
					if ((Rt.truthy(o_652) && Rt.truthy(rt.call(u220.has_223, Rt.box(0.4))))) {
						{
							e.s_626 = rt.at(rt.get(o_652, "k"), rt.at(rt.at(rt.get(o_652, "r"), 0), 4));
							e.par_627 = q_648;
							break;
						}
					}
				}
			}
		}
		Object wall_628 = wallFor372_88(u220, rt.get(e.b_616, "m"), e.s_626, rt.get(e.t_621, "id"));
		e.s_626 = set36_23(u3, e.s_626, "wall", wall_628);
		Object fr_629 = (Rt.truthy((t1222 = rt.at(u3.FRAME_M_17, rt.get(e.b_616, "m")))) ? t1222 : rt.get(u3.FRAME_M_17, "oak"));
		if ((rt.m_indexOf(fr_629, get30_23(u3, e.s_626, "frame")) < 0.0)) {
			e.s_626 = set36_23(u3, e.s_626, "frame", rt.at(fr_629, (Math.abs(Rt.n(rt.call(u220.mix_236, rt.get(e.t_621, "id"), Rt.box(317)))) % rt.nlen(fr_629))));
		}
		boolean poor_630 = (((Rt.n(rt.get(e.b_616, "z")) < 2.0) || (Rt.n(rt.get(e.b_616, "y")) < 14.0)) || (Rt.n(rt.get(e.t_621, "tool")) < 1.0));
		Object roof_631 = (Rt.truthy((t1223 = rt.at(u3.FROM_R_15, rt.get(e.b_616, "r")))) ? t1223 : get30_23(u3, e.s_626, "roof"));
		if ((((Rt.is(roof_631, "redtile") || Rt.is(roof_631, "slate")) || Rt.is(roof_631, "blueroof")) && (Rt.n(rt.get(e.t_621, "tool")) < 2.0))) {
			roof_631 = (Rt.is(roof_631, "redtile") ? "acaroof" : "darkroof");
		}
		if (Rt.truthy(rt.call(u220.has_223, Rt.box(0.4)))) {
			roof_631 = get30_23(u3, e.s_626, "roof");
		}
		if (((poor_630 && Rt.truthy(rt.call(u220.has_223, Rt.box(0.7)))) && !Rt.is(land_624, "desert"))) {
			roof_631 = "thatch";
		}
		if ((Rt.is(get30_23(u3, e.s_626, "shape"), "flat") && (rt.m_indexOf(Rt.arr("thatch", "redtile", "slate", "darkroof", "sproof", "oakroof", "blueroof", "greentile", "copper2"), roof_631) >= 0.0))) {
			roof_631 = (Rt.is(get30_23(u3, e.s_626, "wall"), "sandstone") ? "sandstone" : "mud");
		}
		e.s_626 = set36_23(u3, e.s_626, "roof", roof_631);
		if ((Rt.n(rt.get(e.b_616, "z")) < 2.0)) {
			e.s_626 = set36_23(u3, set36_23(u3, e.s_626, "high", Rt.box(3)), "foot", Rt.box(1));
		}
		if (Rt.truthy(e.p_622)) {
			{
				if ((Rt.n(rt.get(rt.get(e.p_622, "tr"), "bold")) > 0.75)) {
					e.s_626 = set36_23(u3, e.s_626, "eave", Rt.box(1));
				}
				if ((Rt.n(rt.get(rt.get(e.p_622, "tr"), "curious")) > 0.7)) {
					e.s_626 = set36_23(u3, e.s_626, "win", rt.call(u220.pick_224, Rt.arr("wide", "pair")));
				}
			}
		}
		{
			int m_656 = (Rt.truthy(rt.call(u220.has_223, Rt.box(0.4))) ? 2 : 1);
			for (; ((double) (m_656) > 0.0); Rt.drop((m_656--))) {
				{
					Object g_658 = rt.call(u220.pick_224, Rt.arr("shape", "win", "beams", "high", "foot", "door", "shape", "col", "eave", "base"));
					if (!((Rt.is(g_658, "high") && (Rt.n(rt.get(e.b_616, "z")) < 2.0)))) {
						{
							Object n_660 = get30_23(u3, newTaste333_83(u220, land_624), g_658);
							if ((!Rt.is(g_658, "shape") || (Rt.is(n_660, "flat") == Rt.is(get30_23(u3, e.s_626, "shape"), "flat")))) {
								e.s_626 = set36_23(u3, e.s_626, g_658, n_660);
							}
						}
					}
				}
			}
		}
		return Rt.GO;
	}
	static Object found613632_125(S615 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		Object t1224 = Rt.U; Object t1226 = Rt.U;
		double z_633 = (Rt.n(rt.call(u220.clamp_237, (Rt.truthy((t1224 = rt.get(e.b_616, "z"))) ? t1224 : Rt.box(1)), Rt.box(1), Rt.box(4))) - 1.0);
		Object w0_634 = Rt.add(rt.at(Rt.arr(Rt.box(5), Rt.box(5), Rt.box(6), Rt.box(7)), z_633), rt.call(u220.ri_225, Rt.box((Rt.truthy(z_633) ? 3 : 2))));
		Object d0_635 = Rt.add(Rt.box(5), rt.call(u220.ri_225, Rt.box((Rt.truthy(z_633) ? 3 : 2))));
		Object side_636 = face603_117(u220, e.i_617, e.t_621, rt.get(e.b_616, "r4"));
		Object turn_637 = (Rt.truthy(rt.call(u220.has_223, Rt.box(0.26))) ? Rt.box((Rt.n(Rt.add(side_636, Rt.box((Rt.truthy(rt.call(u220.has_223, Rt.box(0.5))) ? 1 : 3)))) % 4.0)) : side_636);
		Object across_638 = (Rt.truthy((Rt.n(turn_637) % 2.0)) ? rt.call(u220.has_223, Rt.box(0.7)) : rt.call(u220.has_223, Rt.box(0.3)));
		double w_639 = (Rt.truthy(across_638) ? Math.max(Rt.n(w0_634), Rt.n(d0_635)) : Math.min(Rt.n(w0_634), Rt.n(d0_635)));
		double d_640 = (Rt.truthy(across_638) ? Math.min(Rt.n(w0_634), Rt.n(d0_635)) : Math.max(Rt.n(w0_634), Rt.n(d0_635)));
		double back_641 = Math.min(((Rt.truthy(e.p_622) && (Rt.n(rt.get(rt.get(e.p_622, "tr"), "kind")) > 0.6)) ? Rt.n(rt.call(u220.ri_225, Rt.box(2))) : Rt.n(Rt.add(Rt.box(1), rt.call(u220.ri_225, Rt.box(4))))), (12.0 - (Rt.truthy((Rt.n(turn_637) % 2.0)) ? d_640 : w_639)));
		Object x_642 = (Rt.same(turn_637, 0) ? Rt.box(((14.0 - w_639) - back_641)) : (Rt.same(turn_637, 2) ? Rt.box(((double) (2) + back_641)) : Rt.add(Rt.box(2), rt.call(u220.ri_225, Rt.box((13.0 - w_639))))));
		Object y_643 = (Rt.same(turn_637, 1) ? Rt.box(((14.0 - d_640) - back_641)) : (Rt.same(turn_637, 3) ? Rt.box(((double) (2) + back_641)) : Rt.add(Rt.box(2), rt.call(u220.ri_225, Rt.box((13.0 - d_640))))));
		Object al_644 = Rt.add(Rt.box(1), rt.call(u220.ri_225, Rt.box(((Rt.truthy((Rt.n(turn_637) % 2.0)) ? w_639 : d_640) - 2.0))));
		Object h_645 = Rt.ob(H1225, rt.get(e.b_616, "y"), turn_637, (Rt.truthy((Rt.n(turn_637) % 2.0)) ? Rt.add(Rt.add(x_642, al_644), Rt.box(((Rt.same(turn_637, 1) ? (Rt.n(Rt.add(y_643, Rt.box(d_640))) - 1.0) : Rt.n(y_643)) * 16.0))) : Rt.add((Rt.same(turn_637, 0) ? Rt.box((Rt.n(Rt.add(x_642, Rt.box(w_639))) - 1.0)) : x_642), Rt.box((Rt.n(Rt.add(y_643, al_644)) * 16.0)))), Rt.arr(e.s_626), Rt.arr(Rt.arr(Rt.add(x_642, Rt.box((Rt.n(y_643) * 16.0))), Rt.box((w_639 + (d_640 * 16.0))), Rt.box(0), Rt.box(4), Rt.box(0))), "", "", (Rt.truthy(e.p_622) ? rt.get(e.p_622, "j") : ""), Rt.box(0), Rt.box(1), rt.get(e.b_616, "y"), Rt.box(1), Rt.arr());
		Rt.drop(rt.put(homes287_75(u220), rt.get(e.b_616, "id"), h_645));
		{
			int n_662 = 0;
			for (; (((double) (n_662) < 4.0) && (units435_97(u220, h_645) < rt.nat(rt.at(u220.RANGE_271, z_633), 0))); Rt.drop((n_662++))) {
				if ((Rt.truthy(rt.call(u220.has_223, Rt.box(0.5))) ? (!(up540_111(u220, h_645, e.s_626)) && !(wing507_106(u220, h_645, 1, e.s_626, Rt.U))) : (!(wing507_106(u220, h_645, 1, e.s_626, Rt.U)) && !(up540_111(u220, h_645, e.s_626))))) {
					break;
				}
			}
		}
		Object e_646 = (Rt.truthy(e.old_618) ? Rt.box(0) : rt.at(rt.callN(u220.because_228, Rt.many(e.t_621, Rt.box(6), "found", "split", "landed", "start")), 0));
		Rt.drop(rt.m_push(rt.get(h_645, "w"), Rt.arr(rt.get(e.b_616, "y"), ((Rt.truthy(e.old_618) && (Rt.n(rt.get(e.b_616, "y")) < (Rt.n(rt.call(u220.year_232)) - 1.0))) ? "O" : "F"), e.s_626, (Rt.truthy(e.p_622) ? rt.get(e.p_622, "id") : Rt.box(0)), (Rt.truthy((t1226 = e_646)) ? t1226 : Rt.box(0)))));
		if ((Rt.truthy(e.par_627) && Rt.is(rt.at(rt.at(rt.get(h_645, "w"), 0), 1), "F"))) {
			Rt.drop(rt.m_push(rt.get(h_645, "w"), Rt.arr(rt.get(e.b_616, "y"), "P", e.par_627)));
		}
		for (It i663 = rt.iter(rt.get(h_645, "w")); i663.next(); ) {
			Object q_664 = i663.v;
			while (!(Rt.truthy(rt.at(q_664, (rt.nlen(q_664) - 1.0))))) {
				Rt.drop(rt.m_pop(q_664));
			}
		}
		Rt.drop(known665_131(u220, h_645, (Rt.truthy(e.old_618) ? 0.8 : 0.5)));
		Rt.drop(mould380_89(u220, e.b_616));
		Rt.drop(rt.set(e.S_620, "r", e.keep_623));
		return h_645;
	}
	static Object found613_119(S220 e, Object p0, double p1, Object p2) {
		final Rt rt = e.rt;
		S615 s615 = new S615(e);
		s615.b_616 = p0;
		s615.i_617 = p1;
		s615.old_618 = p2;
		found613619_120(s615);
		Object q632 = found613632_125(s615);
		if (q632 != Rt.GO) return q632;
		return Rt.U;
	}
	static int known665_131(S220 e, Object p0, double p1) {
		final Rt rt = e.rt;
		Object t1227 = Rt.U; Object t1228 = Rt.U; Object t1229 = Rt.U;
		Object h_668 = p0;
		double p_669 = p1;
		Object M_670 = rt.get(rt.callM(e.k_221, "S"), "mile");
		int n_671 = 0;
		for (It i672 = rt.iter(Rt.arr(Rt.arr("g", "glass"), Rt.arr("b", "bed"), Rt.arr("s", "write"), Rt.arr("c", "clock"))); i672.next(); ) {
			Object c_673 = Rt.U;
			Object m_674 = Rt.U;
			Rt.drop(Rt.last(Rt.last(Rt.last((t1227 = rt.row(i672.v)), (c_673 = rt.at(t1227, 0))), (m_674 = rt.at(t1227, 1))), t1227));
			if (((Rt.truthy(rt.at(M_670, m_674)) && (rt.m_indexOf(rt.get(h_668, "g"), c_673) < 0.0)) && Rt.truthy(rt.call(e.has_223, Rt.box(p_669))))) {
				{
					Rt.drop(rt.set((t1229 = h_668), "g", Rt.add(rt.get(t1229, "g"), c_673)));
					Rt.drop((n_671++));
				}
			}
		}
		return n_671;
	}
	static Object near676_134(S220 e, double p0, Object p1, int p2) {
		final Rt rt = e.rt;
		double i_679 = p0;
		Object b_680 = p1;
		int R_681 = p2;
		Object S_682 = rt.callM(e.k_221, "S");
		Object o_683 = Rt.arr();
		double x_684 = (i_679 % Rt.n(e.W_238));
		int y_685 = (Rt.i32((i_679 / Rt.n(e.W_238))) | 0);
		{
			double q_687 = (-(double) (R_681));
			for (; (q_687 <= (double) (R_681)); Rt.drop((q_687++))) {
				{
					double p_689 = (-(double) (R_681));
					for (; (p_689 <= (double) (R_681)); Rt.drop((p_689++))) {
						{
							if ((((((!(Rt.truthy(p_689)) && !(Rt.truthy(q_687))) || ((x_684 + p_689) < 0.0)) || (((double) (y_685) + q_687) < 0.0)) || ((x_684 + p_689) >= Rt.n(e.W_238))) || (((double) (y_685) + q_687) >= Rt.n(e.H_239)))) {
								continue;
							}
							Object c_691 = rt.at(rt.get(S_682, "bl"), ((x_684 + p_689) + (((double) (y_685) + q_687) * Rt.n(e.W_238))));
							if ((((((Rt.truthy(c_691) && Rt.is(rt.get(c_691, "k"), "house")) && Rt.truthy(rt.get(c_691, "f"))) && !(Rt.truthy(rt.get(c_691, "ruin")))) && Rt.same(rt.get(c_691, "t"), rt.get(b_680, "t"))) && Rt.truthy(rt.at(homes287_75(e), rt.get(c_691, "id"))))) {
								Rt.drop(rt.m_push(o_683, c_691));
							}
						}
					}
				}
			}
		}
		return o_683;
	}
	static Object better692702_136(S694 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		final S3 u3 = e.up.up;
		Object S_703 = rt.callM(u220.k_221, "S");
		e.s_704 = taste406_92(u220, e.h_695);
		e.land_705 = rt.at(u3.LANDS_11, country303_79(u220, Rt.box(e.i_697)));
		e.o_706 = Rt.arr();
		Object N_707 = near676_134(u220, e.i_697, e.b_696, 3);
		e.lvl_708 = (((e.rich_700 > 38.0) && (Rt.n(rt.get(e.t_698, "tool")) > 1.0)) ? 3 : 2);
		e.T_709 = rt.get(e.p_699, "tr");
		e.dear_712 = rt.m_filter(rt.get(e.land_705, "wall"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous733_137((S694) f, a))));
		e.droof_713 = rt.m_filter(rt.get(e.land_705, "roof"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous737_137((S694) f, a))));
		if (((Rt.truthy(rt.len(e.dear_712)) && !(did741_137(e, "m"))) && (e.rich_700 > 14.0))) {
			Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box(((double) (4) + (e.rich_700 * 0.05))), new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous749_138((S694) f))))));
		}
		if ((((Rt.truthy(rt.len(e.droof_713)) && !(did741_137(e, "o"))) && !Rt.is(get30_23(u3, e.s_704, "shape"), "flat")) && (e.rich_700 > 11.0))) {
			Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box(((double) (4) + (e.rich_700 * 0.05))), new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous753_139((S694) f))))));
		}
		e.adm_715 = (Object) null;
		Object av_716 = Rt.box(25);
		e.foe_717 = (Object) null;
		for (It i757 = rt.iter(N_707); i757.next(); ) {
			Object c_758 = i757.v;
			{
				Object q_760 = get1283_75(u220, rt.get(c_758, "f"));
				if (!(Rt.truthy(q_760))) {
					continue;
				}
				Object v_761 = Rt.add(Rt.add(rt.call(u220.opin_234, e.p_699, rt.get(q_760, "id")), Rt.box((Rt.same(rt.get(e.t_698, "ld"), rt.get(q_760, "id")) ? 35 : 0))), Rt.box(Math.min(30.0, (Rt.nOr(rt.get(q_760, "w"), 0.0) - e.rich_700))));
				if (Rt.gt(v_761, av_716)) {
					{
						av_716 = v_761;
						e.adm_715 = c_758;
					}
				}
				if ((Rt.n(rt.call(u220.opin_234, e.p_699, rt.get(q_760, "id"))) < (double) ((-30)))) {
					e.foe_717 = c_758;
				}
			}
		}
		if ((Rt.truthy(e.adm_715) && (Rt.n(Rt.add(rt.get(e.T_709, "kind"), rt.call(u220.rnd_222))) > 0.8))) {
			{
				S768 s768 = new S768(e);
				s768.a_769 = taste406_92(u220, rt.at(homes287_75(u220), rt.get(e.adm_715, "id")));
				s768.D_770 = rt.m_filter(Rt.arr("shape", "roof", "win", "beams", "wall", "frame", "door", "eave"), new Fn(s768, "anonymous", 1, (f, n, a, b, c, r) -> anonymous771_142((S768) f, a)));
				if (Rt.truthy(rt.len(s768.D_770))) {
					Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box(((double) (5) + (Rt.n(rt.call(u220.rnd_222)) * 5.0))), new Fn(s768, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous775_142((S768) f))))));
				}
			}
		}
		if ((Rt.truthy(e.foe_717) && (Rt.n(rt.get(e.T_709, "kind")) < 0.6))) {
			{
				S780 s780 = new S780(e);
				s780.a_781 = taste406_92(u220, rt.at(homes287_75(u220), rt.get(e.foe_717, "id")));
				s780.D_782 = rt.m_filter(Rt.arr("door", "win", "beams", "wall", "shape"), new Fn(s780, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous783_143((S780) f, a))));
				if (Rt.truthy(rt.len(s780.D_782))) {
					Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box(7), new Fn(s780, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous787_143((S780) f))))));
				}
			}
		}
		if ((((Rt.n(rt.get(e.T_709, "bold")) > 0.62) && Rt.truthy(rt.call(u220.has_223, Rt.box(0.5)))) && (rt.nlen(N_707) > 2.0))) {
			{
				S792 s792 = new S792(e);
				s792.g_793 = rt.call(u220.pick_224, Rt.arr("shape", "win", "wall", "door"));
				s792.v_794 = other836_150(u220, s792.g_793, e.s_704, e.land_705);
				if (((Rt.truthy(s792.v_794) && flatOk763_141(e, s792.g_793, s792.v_794)) && (rt.nlen(rt.m_filter(N_707, new Fn(s792, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous795_144((S792) f, a))))) < 1.0))) {
					Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box(((double) (6) + (Rt.n(rt.call(u220.rnd_222)) * 3.0))), new Fn(s792, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous799_144((S792) f))))));
				}
			}
		}
		if ((((((Rt.n(rt.get(e.T_709, "bold")) > 0.55) && (e.rich_700 > 30.0)) && (Rt.n(rt.get(e.b_696, "z")) > 2.0)) && !(rt.m_some(rt.get(e.h_695, "r"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous802_145((S694) f, a)))))) && (rt.nlen(rt.m_filter(N_707, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous806_145((S694) f, a))))) < ((double) (1) + (rt.nlen(N_707) / 12.0))))) {
			Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box(((double) (7) + (Rt.n(rt.get(e.T_709, "bold")) * 4.0))), new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous814_145((S694) f))))));
		}
		if ((Rt.n(rt.get(e.T_709, "kind")) > 0.5)) {
			Rt.drop(add724_136(e, "p", ((double) (4) + (Rt.n(rt.get(e.T_709, "kind")) * 3.0)), Rt.U));
		}
		return Rt.GO;
	}
	static Object better692719_146(S694 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		final S3 u3 = e.up.up;
		Object t1230 = Rt.U; int t1231 = 0;
		if ((Rt.n(rt.get(e.T_709, "devout")) > 0.5)) {
			Rt.drop(add724_136(e, "l", ((double) (4) + (Rt.n(rt.get(e.T_709, "devout")) * 2.0)), Rt.U));
		}
		if (((Rt.n(rt.get(e.T_709, "kind")) > 0.4) && (Rt.n(rt.call(u220.year_232)) > 10.0))) {
			Rt.drop(add724_136(e, "b", 4.0, Rt.U));
		}
		if ((Rt.is(rt.get(e.h_695, "j"), "trade") || (Rt.n(rt.get(e.T_709, "bold")) > 0.7))) {
			Rt.drop(add724_136(e, "a", (double) ((Rt.is(rt.get(e.h_695, "j"), "trade") ? 9 : 5)), rt.get(e.h_695, "j")));
		}
		if (((Rt.n(rt.get(e.T_709, "kind")) > 0.35) && (Rt.n(rt.get(e.h_695, "n")) > 2.0))) {
			Rt.drop(add724_136(e, "n", 3.5, Rt.U));
		}
		if (Rt.is(rt.get(e.h_695, "j"), "wood")) {
			Rt.drop(add724_136(e, "w", 8.0, Rt.U));
		} else {
			Rt.drop(add724_136(e, "w", 2.5, Rt.U));
		}
		if (((Rt.n(rt.get(e.T_709, "curious")) > 0.6) && !(Rt.truthy(rt.get(e.h_695, "j"))))) {
			Rt.drop(add724_136(e, "h", 4.0, Rt.U));
		}
		if (Rt.is(rt.get(e.h_695, "j"), "heal")) {
			Rt.drop(add724_136(e, "u", 9.0, Rt.U));
		}
		if ((Rt.same(rt.get(e.p_699, "id"), rt.get(e.t_698, "ld")) || Rt.same(rt.get(rt.at(rt.get(rt.callM(u220.k_221, "S"), "clans"), rt.get(e.p_699, "clan")), "lead"), rt.get(e.p_699, "id")))) {
			Rt.drop(add724_136(e, "f", 8.0, Rt.U));
		} else {
			if (((Rt.n(rt.get(e.T_709, "bold")) > 0.8) && (e.rich_700 > 20.0))) {
				Rt.drop(add724_136(e, "f", 4.0, Rt.U));
			}
		}
		if ((!(Rt.truthy(rt.get(e.h_695, "q"))) && !Rt.is(rt.get(e.h_695, "j"), "trade"))) {
			Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box((Rt.truthy(rt.get(e.h_695, "j")) ? 6 : 11)), new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous818_147((S694) f))))));
		}
		if (((Rt.truthy(e.faith_701) && (rt.m_indexOf(rt.get(e.faith_701, "te"), "red") >= 0.0)) && !Rt.is(get30_23(u3, e.s_704, "door"), "red"))) {
			Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box(((double) (8) + (Rt.n(rt.get(e.T_709, "devout")) * 4.0))), new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous822_148((S694) f))))));
		}
		for (It i825 = rt.iter(e.o_706); i825.next(); ) {
			Object q_826 = i825.v;
			Rt.drop(rt.put((t1230 = q_826), (t1231 = 0), Rt.add(rt.at(t1230, t1231), Rt.box(((Rt.n(rt.call(u220.rnd_222)) - Rt.n(rt.call(u220.rnd_222))) * 3.0)))));
		}
		Rt.drop(rt.m_sort(e.o_706, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous827_149((S694) f, a, b)))));
		{
			int n_833 = 0;
			for (; (((double) (n_833) < 3.0) && ((double) (n_833) < rt.nlen(e.o_706))); Rt.drop((n_833++))) {
				{
					Object c_835 = rt.callE(rt.at(e.o_706, n_833), Rt.box(1), new Object[0]);
					if (Rt.truthy(c_835)) {
						return c_835;
					}
				}
			}
		}
		return Rt.box(0);
	}
	static Object better692_135(S220 e, Object p0, Object p1, double p2, Object p3, Object p4, double p5, Object p6) {
		final Rt rt = e.rt;
		S694 s694 = new S694(e);
		s694.h_695 = p0;
		s694.b_696 = p1;
		s694.i_697 = p2;
		s694.t_698 = p3;
		s694.p_699 = p4;
		s694.rich_700 = p5;
		s694.faith_701 = p6;
		better692702_136(s694);
		Object q719 = better692719_146(s694);
		if (q719 != Rt.GO) return q719;
		return Rt.U;
	}
	static boolean has2720_136(S694 e, Object p0) {
		final Rt rt = e.rt;
		Object c_723 = p0;
		return (rt.m_indexOf(rt.get(e.h_695, "x"), c_723) >= 0.0);
	}
	static Object add724_136(S694 e, Object p0, double p1, Object p2) {
		final Rt rt = e.rt;
		S726 s726 = new S726(e);
		s726.c_727 = p0;
		double v_728 = p1;
		s726.a_729 = p2;
		if (!(has2720_136(e, s726.c_727))) {
			Rt.drop(rt.m_push(e.o_706, Rt.arr(Rt.box(v_728), new Fn(s726, "anonymous", 0, (f, n, a, b, c, r) -> Rt.box(anonymous730_136((S726) f))))));
		}
		return Rt.U;
	}
	static int anonymous730_136(S726 e) {
		final Rt rt = e.rt;
		final S694 u694 = e.up;
		final S220 u220 = e.up.up;
		Object t1232 = Rt.U;
		Rt.drop(rt.set((t1232 = u694.h_695), "x", Rt.cat(rt.get(t1232, "x"), e.c_727)));
		Rt.drop(note294_76(u220, u694.h_695, (Rt.is(e.c_727, "u") ? "s" : e.c_727), e.a_729, Rt.U, Rt.U));
		return 1;
	}
	static boolean anonymous733_137(S694 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object a_736 = p0;
		return (((rt.nat(a_736, 1) > 1.0) && (rt.nat(a_736, 1) <= (double) (e.lvl_708))) && !Rt.same(rt.at(a_736, 0), get30_23(u3, e.s_704, "wall")));
	}
	static boolean anonymous737_137(S694 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object a_740 = p0;
		return (((rt.nat(a_740, 1) > 1.0) && (rt.nat(a_740, 1) <= (double) (e.lvl_708))) && !Rt.same(rt.at(a_740, 0), get30_23(u3, e.s_704, "roof")));
	}
	static boolean did741_137(S694 e, Object p0) {
		final Rt rt = e.rt;
		S743 s743 = new S743(e);
		s743.c_744 = p0;
		return rt.m_some(rt.get(e.h_695, "w"), new Fn(s743, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous745_137((S743) f, a))));
	}
	static boolean anonymous745_137(S743 e, Object p0) {
		final Rt rt = e.rt;
		final S220 u220 = e.up.up;
		Object w_748 = p0;
		return (Rt.same(rt.at(w_748, 1), e.c_744) && ((Rt.n(rt.call(u220.year_232)) - rt.nat(w_748, 0)) < 45.0));
	}
	static int anonymous749_138(S694 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		Object v_752 = rt.at(rt.call(u220.pick_224, e.dear_712), 0);
		Rt.drop(restyle386_90(u220, e.h_695, "wall", v_752));
		Rt.drop(mould380_89(u220, e.b_696));
		Rt.drop(note294_76(u220, e.h_695, "m", rt.at(code410_92(u220, "wall", v_752), 1), Rt.U, Rt.U));
		return 6;
	}
	static int anonymous753_139(S694 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		Object v_756 = rt.at(rt.call(u220.pick_224, e.droof_713), 0);
		Rt.drop(restyle386_90(u220, e.h_695, "roof", v_756));
		Rt.drop(mould380_89(u220, e.b_696));
		Rt.drop(note294_76(u220, e.h_695, "o", rt.at(code410_92(u220, "roof", v_756), 1), Rt.U, Rt.U));
		return 5;
	}
	static boolean flatOk763_141(S694 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object g_766 = p0;
		Object v_767 = p1;
		return (Rt.is(g_766, "shape") ? (Rt.is(v_767, "flat") == Rt.is(get30_23(u3, e.s_704, "shape"), "flat")) : (Rt.is(g_766, "roof") ? (!Rt.is(get30_23(u3, e.s_704, "shape"), "flat") || (rt.m_indexOf(Rt.arr("mud", "sandstone", "acaroof", "turf"), v_767) >= 0.0)) : true));
	}
	static Object anonymous771_142(S768 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up.up;
		final S694 u694 = e.up;
		Object t1233 = Rt.U; Object t1234 = Rt.U;
		Object g_774 = p0;
		return (Rt.truthy((t1234 = (Rt.truthy((t1233 = rt.at(u3.say1_20, g_774))) ? Rt.box(!Rt.same(get30_23(u3, e.a_769, g_774), get30_23(u3, u694.s_704, g_774))) : t1233))) ? Rt.box(flatOk763_141(u694, g_774, get30_23(u3, e.a_769, g_774))) : t1234);
	}
	static int anonymous775_142(S768 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up.up;
		final S3 u3 = e.up.up.up;
		final S694 u694 = e.up;
		Object g_778 = rt.call(u220.pick_224, e.D_770);
		Object v_779 = get30_23(u3, e.a_769, g_778);
		Rt.drop(restyle386_90(u220, u694.h_695, g_778, v_779));
		Rt.drop(mould380_89(u220, u694.b_696));
		Rt.drop(note294_76(u220, u694.h_695, "c", code410_92(u220, g_778, v_779), rt.get(u694.adm_715, "f"), Rt.U));
		return (Rt.is(g_778, "wall") ? 6 : ((Rt.is(g_778, "door") || Rt.is(g_778, "win")) ? 1 : 4));
	}
	static boolean anonymous783_143(S780 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up.up;
		final S694 u694 = e.up;
		Object g_786 = p0;
		return Rt.same(get30_23(u3, e.a_781, g_786), get30_23(u3, u694.s_704, g_786));
	}
	static int anonymous787_143(S780 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up.up;
		final S694 u694 = e.up;
		Object g_790 = rt.call(u220.pick_224, e.D_782);
		Object v_791 = other836_150(u220, g_790, u694.s_704, u694.land_705);
		if ((!(Rt.truthy(v_791)) || !(flatOk763_141(u694, g_790, v_791)))) {
			return 0;
		}
		Rt.drop(restyle386_90(u220, u694.h_695, g_790, v_791));
		Rt.drop(mould380_89(u220, u694.b_696));
		Rt.drop(note294_76(u220, u694.h_695, "u", code410_92(u220, g_790, v_791), rt.get(u694.foe_717, "f"), rt.at(rt.call(u220.because_228, u694.t_698, "quarrel"), 0)));
		return 3;
	}
	static boolean anonymous795_144(S792 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up.up;
		final S220 u220 = e.up.up;
		Object c_798 = p0;
		return Rt.same(get30_23(u3, taste406_92(u220, rt.at(homes287_75(u220), rt.get(c_798, "id"))), e.g_793), e.v_794);
	}
	static int anonymous799_144(S792 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up.up;
		final S694 u694 = e.up;
		Rt.drop(restyle386_90(u220, u694.h_695, e.g_793, e.v_794));
		Rt.drop(mould380_89(u220, u694.b_696));
		Rt.drop(note294_76(u220, u694.h_695, "d", code410_92(u220, e.g_793, e.v_794), Rt.U, Rt.U));
		return 3;
	}
	static boolean anonymous802_145(S694 e, Object p0) {
		final Rt rt = e.rt;
		Object r_805 = p0;
		return Rt.same(rt.at(r_805, 2), 4);
	}
	static boolean anonymous806_145(S694 e, Object p0) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		Object c_809 = p0;
		return rt.m_some(rt.get(rt.at(homes287_75(u220), rt.get(c_809, "id")), "r"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous810_145((S694) f, a))));
	}
	static boolean anonymous810_145(S694 e, Object p0) {
		final Rt rt = e.rt;
		Object r_813 = p0;
		return Rt.same(rt.at(r_813, 2), 4);
	}
	static int anonymous814_145(S694 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		if (!(tower557_113(u220, e.h_695))) {
			return 0;
		}
		Object e_817 = Rt.box(0);
		Rt.drop(rt.call(u220.life_229, e.p_699, "built a tower on the house"));
		if (Rt.truthy(rt.call(u220.cool_230, "tower", Rt.box(9)))) {
			e_817 = rt.get(rt.callN(u220.log_226, Rt.many(Rt.box(1), "build", Rt.cat(rt.get(e.p_699, "n"), " of ", rt.get(e.t_698, "n"), " ", rt.call(u220.say_231, "tower", Rt.arr("has added a tower to the house. It has no purpose, but you can see everyone from it", "built a tower. They say it is for the view", "put a tower on the house, and the neighbours have started measuring theirs")), "."), rt.call(u220.at_227, e.t_698, Rt.ob(H1235, "tower", Rt.arr(rt.get(e.p_699, "id")), rt.callN(u220.because_228, Rt.many(e.t_698, "bighouse", "rise", "tower")), Rt.cat(rt.get(e.p_699, "n"), " has ", Rt.str(Num.round(e.rich_700)), " put by. Most people there have far less"))))), "id");
		}
		Rt.drop(note294_76(u220, e.h_695, "T", Rt.box(0), Rt.box(0), e_817));
		return 9;
	}
	static int anonymous818_147(S694 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		Object c_821 = (((Rt.n(rt.get(e.T_709, "kind")) > 0.6) && Rt.truthy(rt.call(u220.has_223, Rt.box(0.4)))) ? Rt.box(2) : rt.call(u220.pick_224, Rt.arr(Rt.box(0), Rt.box(0), Rt.box(1), Rt.box(3))));
		if (!(garden580_114(u220, e.h_695, c_821))) {
			return 0;
		}
		Rt.drop(note294_76(u220, e.h_695, "g", c_821, Rt.U, Rt.U));
		return 1;
	}
	static int anonymous822_148(S694 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		Rt.drop(restyle386_90(u220, e.h_695, "door", "red"));
		Rt.drop(note294_76(u220, e.h_695, "H", Rt.box(0), Rt.box(0), ((rt.at(rt.get(rt.callM(u220.k_221, "S"), "evy"), rt.get(e.faith_701, "e")) != Rt.U) ? rt.get(e.faith_701, "e") : Rt.box(0))));
		return 1;
	}
	static double anonymous827_149(S694 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_830 = p0;
		Object c_831 = p1;
		return (rt.nat(c_831, 0) - rt.nat(a_830, 0));
	}
	static Object other836_150(S220 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		S838 s838 = new S838(e);
		s838.g_839 = p0;
		s838.s_840 = p1;
		Object land_841 = p2;
		Object L_842 = (Rt.is(s838.g_839, "shape") ? rt.get(land_841, "shape") : (Rt.is(s838.g_839, "roof") ? rt.m_map(rt.m_filter(rt.get(land_841, "roof"), new Fn(s838, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous844_150((S838) f, a)))), new Fn(s838, "anonymous", 1, (f, n, a, b, c, r) -> anonymous848_150((S838) f, a))) : (Rt.is(s838.g_839, "wall") ? rt.m_map(rt.m_filter(rt.get(land_841, "wall"), new Fn(s838, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous852_150((S838) f, a)))), new Fn(s838, "anonymous", 1, (f, n, a, b, c, r) -> anonymous856_150((S838) f, a))) : rt.at(rt.at(u3.GENE_6, rt.at(u3.POS_7, s838.g_839)), 1))));
		Object o_843 = rt.m_filter(L_842, new Fn(s838, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous860_150((S838) f, a))));
		return (Rt.truthy(rt.len(o_843)) ? rt.call(e.pick_224, o_843) : (Object) null);
	}
	static boolean anonymous844_150(S838 e, Object p0) {
		final Rt rt = e.rt;
		Object a_847 = p0;
		return (rt.nat(a_847, 1) < 3.0);
	}
	static Object anonymous848_150(S838 e, Object p0) {
		final Rt rt = e.rt;
		Object a_851 = p0;
		return rt.at(a_851, 0);
	}
	static boolean anonymous852_150(S838 e, Object p0) {
		final Rt rt = e.rt;
		Object a_855 = p0;
		return (rt.nat(a_855, 1) < 3.0);
	}
	static Object anonymous856_150(S838 e, Object p0) {
		final Rt rt = e.rt;
		Object a_859 = p0;
		return rt.at(a_859, 0);
	}
	static boolean anonymous860_150(S838 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object v_863 = p0;
		return !Rt.same(v_863, get30_23(u3, e.s_840, e.g_839));
	}
	static Object pay864_151(S220 e, Object p0, double p1, Object p2, Object p3, Object p4) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1236 = Rt.U; double t1237 = 0;
		Object t_867 = p0;
		double i_868 = p1;
		Object b_869 = p2;
		Object h_870 = p3;
		Object n_871 = p4;
		if (!(Rt.truthy(n_871))) {
			return Rt.U;
		}
		Object mat_872 = ((rt.m_indexOf(Rt.arr("cobble", "stone", "stonebrick", "brick", "sandstone", "mud", "terra"), get30_23(u3, taste406_92(e, h_870), "wall")) >= 0.0) ? "stone" : "wood");
		Object g_873 = ((Rt.n(rt.at(t_867, mat_872)) > 6.0) ? mat_872 : (Rt.gt(rt.get(t_867, "wood"), rt.get(t_867, "stone")) ? "wood" : "stone"));
		Rt.drop(rt.nput(t_867, g_873, Math.max(0.0, (Rt.n(rt.at(t_867, g_873)) - (Rt.n(n_871) * 0.1)))));
		Rt.drop(rt.set(h_870, "t", rt.call(e.year_232)));
		Rt.drop(Rt.last(rt.set(t1236 = rt.callM(e.k_221, "S"), "v2", Rt.box((t1237 = Rt.n(rt.get(t1236, "v2"))) + 1)), t1237));
		Rt.drop(rt.callM(e.k_221, "hook", "homeWork", Rt.ob(H1238, Rt.box(i_868), b_869, t_867, g_873, n_871)));
		return Rt.U;
	}
	static Object yearly874887_157(S886 e) {
		final Rt rt = e.rt;
		final S876 u876 = e.up.up;
		final S884 u884 = e.up;
		final S220 u220 = e.up.up.up;
		Object t1240 = Rt.U; Object t1241 = Rt.U; double t1242 = 0; Object t1243 = Rt.U; Object t1244 = Rt.U; double t1245 = 0; Object t1246 = Rt.U; double t1247 = 0; Object t1248 = Rt.U; double t1249 = 0; Object t1250 = Rt.U;
		e.b_888 = rt.at(rt.get(u876.S_877, "bl"), u884.is_885);
		if (!Rt.is(rt.get(e.b_888, "k"), "house")) {
			return Rt.NEXT;
		}
		e.i_889 = Rt.n(u884.is_885);
		Rt.drop(rt.nput(u876.seen_881, rt.get(e.b_888, "id"), (double) (1)));
		e.h_890 = (Rt.truthy((t1240 = rt.at(u876.HM_878, rt.get(e.b_888, "id")))) ? t1240 : found613_119(u220, e.b_888, e.i_889, Rt.U));
		if (Rt.truthy(rt.get(e.b_888, "ruin"))) {
			{
				if (Rt.truthy(rt.get(e.h_890, "n"))) {
					{
						Rt.drop(rt.set(e.h_890, "n", Rt.box(0)));
						Rt.drop(Rt.last(rt.set(t1241 = e.h_890, "v", Rt.box((t1242 = Rt.n(rt.get(t1241, "v"))) + 1)), t1242));
					}
				}
				return Rt.NEXT;
			}
		}
		e.t_891 = rt.at(rt.get(u876.S_877, "towns"), rt.get(e.b_888, "t"));
		e.L_892 = (Rt.truthy((t1243 = rt.at(u876.inn_880, e.i_889))) ? t1243 : Rt.arr());
		e.p_893 = (Rt.truthy(rt.get(e.b_888, "f")) ? get1283_75(u220, rt.get(e.b_888, "f")) : (Object) null);
		Rt.drop(rt.call(u220.seedAt_235, rt.get(e.b_888, "id"), rt.get(u876.S_877, "m"), Rt.box(302)));
		if (!(Rt.truthy(e.p_893))) {
			{
				if ((Rt.truthy(rt.get(e.h_890, "n")) && (!(Rt.truthy(rt.get(e.b_888, "e"))) || ((Rt.n(rt.get(u876.S_877, "m")) - Rt.n(rt.get(e.b_888, "e"))) > 24.0)))) {
					{
						Rt.drop(rt.set(e.h_890, "n", Rt.box(0)));
						Rt.drop(rt.set(e.h_890, "o", Rt.box(0)));
						Rt.drop(note294_76(u220, e.h_890, "E", Rt.U, Rt.U, Rt.U));
					}
				}
				return Rt.NEXT;
			}
		}
		Object sp_894 = get1283_75(u220, rt.get(e.p_893, "sp"));
		e.rich_895 = Math.max(Rt.nOr(rt.get(e.p_893, "w"), 0.0), (Rt.truthy(sp_894) ? Rt.nOr(rt.get(sp_894, "w"), 0.0) : 0.0));
		e.n_896 = Math.max(1.0, rt.nlen(e.L_892));
		if (!Rt.same(rt.get(e.h_890, "o"), rt.get(e.p_893, "id"))) {
			{
				if ((rt.get(e.h_890, "o") != Rt.U)) {
					{
						Object q_913 = (Rt.truthy(rt.get(e.h_890, "o")) ? rt.at(rt.get(u876.S_877, "dead"), rt.get(e.h_890, "o")) : Rt.box(0));
						if (!(Rt.truthy(rt.get(e.h_890, "o")))) {
							Rt.drop(note294_76(u220, e.h_890, "N", rt.get(e.p_893, "id"), Rt.U, Rt.U));
						} else {
							if (!((((Rt.same(rt.get(e.p_893, "sp"), rt.get(e.h_890, "o")) || Rt.same(rt.get(e.p_893, "mo"), rt.get(e.h_890, "o"))) || Rt.same(rt.get(e.p_893, "fa"), rt.get(e.h_890, "o"))) || (Rt.truthy(q_913) && (Rt.same(rt.get(q_913, "mo"), rt.get(e.p_893, "id")) || Rt.same(rt.get(q_913, "fa"), rt.get(e.p_893, "id"))))))) {
								Rt.drop(note294_76(u220, e.h_890, "A", rt.get(e.p_893, "id"), Rt.U, Rt.U));
							}
						}
					}
				}
				Rt.drop(rt.set(e.h_890, "o", rt.get(e.p_893, "id")));
			}
		}
		e.grew_897 = ((e.n_896 > Rt.n(rt.get(e.h_890, "n"))) && (Rt.n(rt.get(e.h_890, "n")) > 0.0));
		if (!Rt.same(rt.get(e.h_890, "n"), e.n_896)) {
			{
				Rt.drop(rt.set(e.h_890, "n", Rt.box(e.n_896)));
				Rt.drop(Rt.last(rt.set(t1244 = e.h_890, "v", Rt.box((t1245 = Rt.n(rt.get(t1244, "v"))) + 1)), t1245));
			}
		}
		if (!Rt.same(rt.get(e.h_890, "j"), rt.get(e.p_893, "j"))) {
			{
				Rt.drop(rt.set(e.h_890, "j", rt.get(e.p_893, "j")));
				Rt.drop(Rt.last(rt.set(t1246 = e.h_890, "v", Rt.box((t1247 = Rt.n(rt.get(t1246, "v"))) + 1)), t1247));
			}
		}
		Object CL_898 = Rt.arr(Rt.box(4), Rt.box(12), Rt.box(30), Rt.box(65));
		int c_899 = 0;
		while ((((double) (c_899) < 4.0) && (e.rich_895 > (rt.nat(CL_898, c_899) * (((double) (c_899) < Rt.n(rt.get(e.h_890, "c"))) ? 0.85 : 1.15))))) {
			Rt.drop((c_899++));
		}
		if (!Rt.same(c_899, rt.get(e.h_890, "c"))) {
			{
				Rt.drop(rt.set(e.h_890, "c", Rt.box(c_899)));
				Rt.drop(Rt.last(rt.set(t1248 = e.h_890, "v", Rt.box((t1249 = Rt.n(rt.get(t1248, "v"))) + 1)), t1249));
			}
		}
		e.z_900 = (Rt.n(rt.call(u220.clamp_237, (Rt.truthy((t1250 = rt.get(e.b_888, "z"))) ? t1250 : Rt.box(1)), Rt.box(1), Rt.box(4))) - 1.0);
		e.u_901 = units435_97(u220, e.h_890);
		e.s_902 = taste406_92(u220, e.h_890);
		return Rt.GO;
	}
	static Object yearly874903_163(S886 e) {
		final Rt rt = e.rt;
		final S220 u220 = e.up.up.up;
		final S876 u876 = e.up.up;
		Object t1251 = Rt.U;
		if ((e.u_901 > rt.nat(rt.at(u220.RANGE_271, e.z_900), 1))) {
			{
				Object e_918 = rt.at(rt.callN(u220.because_228, Rt.many(e.t_891, Rt.box(6), "hungry", "drought", "plague", "fall")), 0);
				Object r_919 = rt.at(rt.m_sort(rt.m_slice(rt.get(e.h_890, "r")), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous921_163((S886) f, a, b)))), 0);
				Object tall_920 = rt.at(rt.m_sort(rt.m_filter(rt.get(e.h_890, "r"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous926_163((S886) f, a)))), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous930_163((S886) f, a, b)))), 0);
				if (Rt.truthy(tall_920)) {
					{
						Rt.drop(rt.m_pop(tall_920));
						Rt.drop(note294_76(u220, e.h_890, "Z", Rt.box(0), Rt.box(0), e_918));
					}
				} else {
					{
						{
							double q_938 = (rt.nlen(rt.get(e.h_890, "r")) - 1.0);
							for (; (q_938 > 0.0); Rt.drop((q_938--))) {
								if (Rt.same(rt.at(rt.at(rt.get(e.h_890, "r"), q_938), 2), 1)) {
									{
										Rt.drop(rt.m_splice(rt.get(e.h_890, "r"), Rt.box(q_938), Rt.box(1)));
										Rt.drop(note294_76(u220, e.h_890, "Y", Rt.box(0), Rt.box(0), e_918));
										break;
									}
								}
							}
						}
					}
				}
				Rt.drop(rt.set(e.h_890, "t", u876.Y_879));
				{
					double q_941 = (rt.nlen(rt.get(e.h_890, "r")) - 1.0);
					for (; (q_941 > 0.0); Rt.drop((q_941--))) {
						if (!(joined964_174(u220, e.h_890, q_941))) {
							Rt.drop(rt.m_splice(rt.get(e.h_890, "r"), Rt.box(q_941), Rt.box(1)));
						}
					}
				}
				return Rt.NEXT;
			}
		}
		Object baby_904 = (e.grew_897 ? rt.m_reduce(e.L_892, new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous942_164((S886) f, a, b)), (Object) null) : (Object) null);
		Object born_905 = ((Rt.truthy(baby_904) && (Rt.n(rt.call(u220.age_233, baby_904)) < 1.6)) ? rt.get(baby_904, "id") : Rt.box(0));
		boolean store_906 = (Rt.n(Rt.add(rt.get(e.t_891, "wood"), rt.get(e.t_891, "stone"))) > 9.0);
		if ((e.u_901 < rt.nat(rt.at(u220.RANGE_271, e.z_900), 0))) {
			{
				if (Rt.truthy(build975_175(u220, e.h_890, e.s_902, 3, Rt.box(0), e.p_893, rt.at(rt.callN(u220.because_228, Rt.many(e.t_891, Rt.box(8), "market", "road", "plenty", "rise")), 0)))) {
					Rt.drop(pay864_151(u220, e.t_891, e.i_889, e.b_888, e.h_890, Rt.box(9)));
				}
				return Rt.NEXT;
			}
		}
		if (((((Rt.n(u876.Y_879) - Rt.n(rt.get(e.h_890, "t"))) < 3.0) || (Rt.n(rt.get(e.t_891, "hungry")) > 1.0)) || !(store_906))) {
			{
				return Rt.NEXT;
			}
		}
		if ((((e.n_896 > (e.u_901 * 2.4)) && (e.u_901 < rt.nat(rt.at(u220.RANGE_271, e.z_900), 1))) && Rt.truthy(rt.call(u220.has_223, Rt.box(0.5))))) {
			{
				if (Rt.truthy(build975_175(u220, e.h_890, e.s_902, (Rt.truthy(born_905) ? 1 : 2), born_905, e.p_893, Rt.box(0)))) {
					{
						Rt.drop(pay864_151(u220, e.t_891, e.i_889, e.b_888, e.h_890, Rt.box(9)));
						return Rt.NEXT;
					}
				}
			}
		}
		if (((((((Rt.n(u876.Y_879) - Rt.n(rt.get(e.b_888, "y"))) > 4.0) && !(rt.m_some(rt.get(e.h_890, "r"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous951_168((S886) f, a)))))) && (Rt.n(rt.get(e.b_888, "z")) > 1.0)) && (e.rich_895 > 9.0)) && Rt.truthy(rt.call(u220.has_223, Rt.box((Rt.truthy(rt.get(e.h_890, "j")) ? 0.22 : 0.05)))))) {
			{
				if (wing507_106(u220, e.h_890, (Rt.truthy(rt.get(e.h_890, "j")) ? 3 : 2), e.s_902, Rt.box(1))) {
					{
						Rt.drop(note294_76(u220, e.h_890, "W", (Rt.truthy((t1251 = rt.get(e.h_890, "j"))) ? t1251 : ""), Rt.U, Rt.U));
						Rt.drop(pay864_151(u220, e.t_891, e.i_889, e.b_888, e.h_890, Rt.box(7)));
						return Rt.NEXT;
					}
				}
			}
		}
		if ((Rt.truthy(rt.call(u220.has_223, Rt.box(0.06))) && ((known665_131(u220, e.h_890, 0.8)) != 0))) {
			{
				Rt.drop(note294_76(u220, e.h_890, (((Rt.truthy(rt.get(rt.get(u876.S_877, "mile"), "glass")) && (rt.m_indexOf(rt.get(e.h_890, "g"), "g") >= 0.0)) && !(rt.m_some(rt.get(e.h_890, "w"), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous958_169((S886) f, a)))))) ? "G" : "B"), Rt.box(0), Rt.box(0), Rt.box(0)));
				Rt.drop(rt.set(e.h_890, "t", u876.Y_879));
				return Rt.NEXT;
			}
		}
		if (((e.rich_895 > 7.0) && Rt.truthy(rt.call(u220.has_223, Rt.box((0.05 + Math.min(0.09, (e.rich_895 * 0.0016)))))))) {
			Rt.drop(pay864_151(u220, e.t_891, e.i_889, e.b_888, e.h_890, better692_135(u220, e.h_890, e.b_888, e.i_889, e.t_891, e.p_893, e.rich_895, rt.at(rt.get(u876.S_877, "faiths"), rt.get(e.p_893, "f")))));
		}
		return Rt.GO;
	}
	static Object yearly874_155(S220 e) {
		final Rt rt = e.rt;
		Object t1239 = Rt.U;
		S876 s876 = new S876(e);
		s876.S_877 = rt.callM(e.k_221, "S");
		s876.HM_878 = homes287_75(e);
		s876.Y_879 = rt.call(e.year_232);
		s876.inn_880 = Rt.ob();
		s876.seen_881 = Rt.ob();
		for (It i882 = rt.iter(rt.get(s876.S_877, "people")); i882.next(); ) {
			Object p_883 = i882.v;
			if ((!(Rt.truthy(rt.get(p_883, "gone"))) && (Rt.n(rt.get(p_883, "h")) >= 0.0))) {
				Rt.drop(rt.m_push(rt.put(s876.inn_880, rt.get(p_883, "h"), (Rt.truthy((t1239 = rt.at(s876.inn_880, rt.get(p_883, "h")))) ? t1239 : Rt.arr())), p_883));
			}
		}
		{
			final Object o884 = rt.get(s876.S_877, "bl");
			for (String i884 : rt.keysIn(o884)) {
				if (!rt.still(o884, i884)) continue;
				S884 s884 = new S884(s876);
				Rt.drop((s884.is_885 = i884));
				{
					S886 s886 = new S886(s884);
					Object q887 = yearly874887_157(s886);
					if (q887 == Rt.NEXT) continue;
					Object q903 = yearly874903_163(s886);
					if (q903 == Rt.NEXT) continue;
				}
			}
		}
		{
			final Object o962 = s876.HM_878;
			for (String i962 : rt.keysIn(o962)) {
				if (!rt.still(o962, i962)) continue;
				Object id_963 = i962;
				if (!(Rt.truthy(rt.at(s876.seen_881, id_963)))) {
					Rt.drop(rt.del(s876.HM_878, id_963));
				}
			}
		}
		if (((Rt.n(s876.Y_879) % 12.0) == 0)) {
			Rt.drop(fashion987_176(e));
		}
		return Rt.U;
	}
	static double anonymous921_163(S886 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_924 = p0;
		Object q_925 = p1;
		return (rt.nlen(q_925) - rt.nlen(a_924));
	}
	static boolean anonymous926_163(S886 e, Object p0) {
		final Rt rt = e.rt;
		Object q_929 = p0;
		return ((rt.nat(q_929, 2) < 2.0) && (rt.nlen(q_929) > 5.0));
	}
	static double anonymous930_163(S886 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_933 = p0;
		Object q_934 = p1;
		return (rt.nlen(q_934) - rt.nlen(a_933));
	}
	static Object anonymous942_164(S886 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_945 = p0;
		Object q_946 = p1;
		return ((!(Rt.truthy(a_945)) || Rt.gt(rt.get(q_946, "b"), rt.get(a_945, "b"))) ? q_946 : a_945);
	}
	static boolean anonymous951_168(S886 e, Object p0) {
		final Rt rt = e.rt;
		Object r_954 = p0;
		return (Rt.same(rt.at(r_954, 2), 2) || Rt.same(rt.at(r_954, 2), 3));
	}
	static boolean anonymous958_169(S886 e, Object p0) {
		final Rt rt = e.rt;
		Object q_961 = p0;
		return Rt.is(rt.at(q_961, 1), "G");
	}
	static boolean joined964_174(S220 e, Object p0, double p1) {
		final Rt rt = e.rt;
		S966 s966 = new S966(e);
		Object h_967 = p0;
		s966.n_968 = p1;
		s966.r_969 = rt.at(rt.get(h_967, "r"), s966.n_968);
		return rt.m_some(rt.get(h_967, "r"), new Fn(s966, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous970_174((S966) f, a, b))));
	}
	static boolean anonymous970_174(S966 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S220 u220 = e.up;
		Object q_973 = p0;
		Object m_974 = p1;
		return (((Rt.n(m_974) < e.n_968) && ((Math.min((X0415_95(u220, e.r_969) + WD423_95(u220, e.r_969)), (X0415_95(u220, q_973) + WD423_95(u220, q_973))) - Math.max(X0415_95(u220, e.r_969), X0415_95(u220, q_973))) >= 0.0)) && ((Math.min(((double) (Z0419_95(u220, e.r_969)) + (double) (DP427_95(u220, e.r_969))), ((double) (Z0419_95(u220, q_973)) + (double) (DP427_95(u220, q_973)))) - Math.max((double) (Z0419_95(u220, e.r_969)), (double) (Z0419_95(u220, q_973)))) >= 0.0));
	}
	static Object build975_175(S220 e, Object p0, Object p1, int p2, Object p3, Object p4, Object p5) {
		final Rt rt = e.rt;
		Object h_978 = p0;
		Object s_979 = p1;
		int why_980 = p2;
		Object a_981 = p3;
		Object p_982 = p4;
		Object e_983 = p5;
		Object go_984 = rt.call(e.has_223, Rt.box((0.3 + (Rt.n(rt.get(rt.get(p_982, "tr"), "bold")) * 0.4))));
		Object ok_985 = (Rt.truthy(go_984) ? (up540_111(e, h_978, s_979) ? "U" : (wing507_106(e, h_978, 1, s_979, Rt.U) ? "R" : "")) : (wing507_106(e, h_978, 1, s_979, Rt.U) ? "R" : (up540_111(e, h_978, s_979) ? "U" : "")));
		if (Rt.truthy(ok_985)) {
			{
				Rt.drop(note294_76(e, h_978, Rt.cat(ok_985, Rt.str((double) (why_980))), a_981, Rt.box(0), e_983));
				Rt.drop(rt.set(h_978, "t", rt.call(e.year_232)));
			}
		}
		return ok_985;
	}
	static Object fashion987_176(S220 e) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		boolean t1252 = false; Object t1253 = Rt.U; Object t1254 = Rt.U; Object t1256 = Rt.U; double t1257 = 0; Object t1258 = Rt.U;
		Object S_990 = rt.callM(e.k_221, "S");
		Object T_991 = Rt.ob();
		{
			final Object o992 = rt.get(S_990, "bl");
			for (String i992 : rt.keysIn(o992)) {
				if (!rt.still(o992, i992)) continue;
				Object i_993 = i992;
				{
					Object b_995 = rt.at(rt.get(S_990, "bl"), i_993);
					Object h_996 = (Rt.truthy((t1253 = ((t1252 = (Rt.is(rt.get(b_995, "k"), "house") && !(Rt.truthy(rt.get(b_995, "ruin"))))) ? rt.get(b_995, "f") : Rt.box(t1252)))) ? rt.at(homes287_75(e), rt.get(b_995, "id")) : t1253);
					if (!(Rt.truthy(h_996))) {
						continue;
					}
					Object s_997 = taste406_92(e, h_996);
					Object a_998 = rt.put(T_991, rt.get(b_995, "t"), (Rt.truthy((t1254 = rt.at(T_991, rt.get(b_995, "t")))) ? t1254 : Rt.ob(H1255, Rt.box(0), rt.m_map(u3.GENE_6, new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> anonymous999_177((S220) f))))));
					Rt.drop(Rt.last(rt.set(t1256 = a_998, "n", Rt.box((t1257 = Rt.n(rt.get(t1256, "n"))) + 1)), t1257));
					{
						int q_1003 = 0;
						for (; ((double) (q_1003) < 12.0); Rt.drop((q_1003++))) {
							Rt.drop(rt.put(rt.at(rt.get(a_998, "g"), q_1003), rt.at(s_997, q_1003), Rt.add((Rt.truthy((t1258 = rt.at(rt.at(rt.get(a_998, "g"), q_1003), rt.at(s_997, q_1003)))) ? t1258 : Rt.box(0)), Rt.box(1))));
						}
					}
				}
			}
		}
		{
			final Object o1004 = T_991;
			for (String i1004 : rt.keysIn(o1004)) {
				if (!rt.still(o1004, i1004)) continue;
				Object id_1005 = i1004;
				{
					S1006 s1006 = new S1006(e);
					s1006.a_1007 = rt.at(T_991, id_1005);
					Object t_1008 = rt.at(rt.get(S_990, "towns"), id_1005);
					Object old_1009 = townStyle356_87(e, t_1008, Rt.add(rt.get(t_1008, "x"), Rt.box((Rt.n(rt.get(t_1008, "y")) * Rt.n(e.W_238)))));
					if ((Rt.n(rt.get(s1006.a_1007, "n")) < 4.0)) {
						continue;
					}
					Object s_1010 = "";
					{
						S1011 s1011 = new S1011(s1006);
						s1011.q_1012 = 0;
						boolean g1011 = false;
						for (; Rt.yes; ) {
							if (g1011) {
								S1011 k1011 = new S1011(s1011.up);
								k1011.q_1012 = s1011.q_1012;
								s1011 = k1011;
								Rt.drop((s1011.q_1012++));
							}
							g1011 = true;
							if (!(((double) (s1011.q_1012) < 12.0))) break;
							{
								Object K_1014 = rt.m_sort(rt.keys(rt.at(rt.get(s1006.a_1007, "g"), s1011.q_1012)), new Fn(s1011, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1015_178((S1011) f, a, b))));
								Rt.drop((s_1010 = Rt.cat(s_1010, ((rt.nat(rt.at(rt.get(s1006.a_1007, "g"), s1011.q_1012), rt.at(K_1014, 0)) < (Rt.n(rt.get(s1006.a_1007, "n")) * 0.5)) ? rt.at(old_1009, s1011.q_1012) : rt.at(K_1014, 0)))));
							}
						}
					}
					Rt.drop(rt.put(rt.get(S_990, "homeStyle"), Rt.cat("t", id_1005), flatFix352_86(e, s_1010)));
					if (Rt.same(rt.get(rt.at(rt.get(S_990, "clans"), rt.get(t_1008, "clan")), "seat"), rt.get(t_1008, "id"))) {
						Rt.drop(rt.put(rt.get(S_990, "homeStyle"), rt.get(t_1008, "clan"), flatFix352_86(e, s_1010)));
					}
				}
			}
		}
		for (It i1020 = rt.iter(rt.keys(T_991)); i1020.next(); ) {
			Object id_1021 = i1020.v;
			{
				S1022 s1022 = new S1022(e);
				Object u_1023 = rt.at(T_991, id_1021);
				Object t_1024 = rt.at(rt.get(S_990, "towns"), id_1021);
				s1022.g_1025 = rt.at(rt.get(u_1023, "g"), 3);
				Object r_1026 = rt.at(rt.m_sort(rt.keys(s1022.g_1025), new Fn(s1022, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous1027_179((S1022) f, a, b)))), 0);
				if ((((Rt.n(rt.get(u_1023, "n")) > 9.0) && (rt.nat(s1022.g_1025, r_1026) > (Rt.n(rt.get(u_1023, "n")) * 0.62))) && !Rt.same(rt.get(t_1024, "roofs"), r_1026))) {
					{
						Object n_1033 = rt.at(u3.NICE_18, rt.at(rt.at(rt.at(u3.GENE_6, 3), 1), rt.m_indexOf(u3.D36_8, r_1026)));
						Rt.drop(rt.call(e.seedAt_235, rt.get(t_1024, "u"), rt.get(S_990, "m"), Rt.box(303)));
						Rt.drop(rt.set(t_1024, "roofs", r_1026));
						if (Rt.truthy(rt.call(e.cool_230, "fashion", Rt.box(30)))) {
							Rt.drop(rt.callN(e.log_226, Rt.many(Rt.box((Rt.truthy(rt.call(e.cool_230, "fashion2", Rt.box(90))) ? 2 : 1)), "build", Rt.cat("Most of ", rt.get(t_1024, "n"), " has ", (Rt.truthy(rt.callM(rt.pattern(R0, "^(red tile|brown tile|green tile|copper|turf|thatch|slate)$", ""), "test", n_1033)) ? n_1033 : Rt.cat(rt.m_replace(n_1033, " board", ""), " board")), " roofs now. ", rt.call(e.say_231, "fashion", Rt.arr("Nobody decided it. They just kept looking at each other's.", "Whoever had the first one has not stopped mentioning it.", "It makes finding the right house harder."))), rt.call(e.at_227, t_1024, Rt.ob(H1259, "fashion", rt.call(e.because_228, t_1024, "newlook", "tower"), Rt.cat(rt.at(s1022.g_1025, r_1026), " of ", rt.get(u_1023, "n"), " houses"))))));
						}
					}
				}
			}
		}
		{
			final Object o1034 = rt.get(S_990, "homeStyle");
			for (String i1034 : rt.keysIn(o1034)) {
				if (!rt.still(o1034, i1034)) continue;
				Object c_1035 = i1034;
				if ((Rt.is(rt.at(c_1035, 0), "t") ? (!(Rt.truthy(rt.at(rt.get(S_990, "towns"), rt.m_slice(c_1035, Rt.box(1))))) || Rt.truthy(rt.get(rt.at(rt.get(S_990, "towns"), rt.m_slice(c_1035, Rt.box(1))), "end"))) : (!(Rt.truthy(rt.at(rt.get(S_990, "clans"), c_1035))) || Rt.truthy(rt.get(rt.at(rt.get(S_990, "clans"), c_1035), "end"))))) {
					Rt.drop(rt.del(rt.get(S_990, "homeStyle"), c_1035));
				}
			}
		}
		return Rt.U;
	}
	static Object anonymous999_177(S220 e) {
		final Rt rt = e.rt;
		return Rt.ob();
	}
	static double anonymous1015_178(S1011 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S1006 u1006 = e.up;
		double t1260 = 0;
		Object x_1018 = p0;
		Object y_1019 = p1;
		return (Rt.truthy((t1260 = (rt.nat(rt.at(rt.get(u1006.a_1007, "g"), e.q_1012), y_1019) - rt.nat(rt.at(rt.get(u1006.a_1007, "g"), e.q_1012), x_1018)))) ? t1260 : (double) ((Rt.lt(x_1018, y_1019) ? (-1) : 1)));
	}
	static double anonymous1027_179(S1022 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t1261 = 0;
		Object a_1030 = p0;
		Object b_1031 = p1;
		return (Rt.truthy((t1261 = (rt.nat(e.g_1025, b_1031) - rt.nat(e.g_1025, a_1030)))) ? t1261 : (double) ((Rt.lt(a_1030, b_1031) ? (-1) : 1)));
	}
	static Object why1036_181(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object t1262 = Rt.U;
		S1038 s1038 = new S1038(e);
		s1038.b_1039 = p0;
		Object h_1040 = (Rt.truthy((t1262 = s1038.b_1039)) ? rt.at(homes287_75(e), rt.get(s1038.b_1039, "id")) : t1262);
		if (!(Rt.truthy(h_1040))) {
			return Rt.arr();
		}
		return rt.m_concat(rt.m_map(rt.get(h_1040, "w"), new Fn(s1038, "anonymous", 1, (f, n, a, b, c, r) -> anonymous1041_181((S1038) f, a))), (Rt.truthy(rt.get(s1038.b_1039, "ruin")) ? Rt.arr(Rt.ob(H1263, rt.get(s1038.b_1039, "ruin"), "The town emptied, and the house has been falling down since.", Rt.box(0))) : Rt.arr()));
	}
	static Object anonymous1041_181(S1038 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object t1264 = Rt.U; Object t1265 = Rt.U; Object t1267 = Rt.U;
		Object w_1044 = p0;
		Object L_1045 = (Rt.truthy(rt.at(u3.WHY_24, rt.at(w_1044, 1))) ? rt.callE(u3.WHY_24, rt.at(w_1044, 1), Rt.many((Rt.truthy((t1264 = rt.at(w_1044, 2))) ? t1264 : (Rt.is(rt.at(w_1044, 1), "W") ? "" : Rt.box(0))), (Rt.truthy((t1265 = rt.at(w_1044, 3))) ? t1265 : Rt.box(0)))) : Rt.arr());
		return Rt.ob(H1263, rt.at(w_1044, 0), rt.at(L_1045, (Math.abs(Rt.u32((Rt.i32(Rt.n(Rt.add(Rt.box((Rt.n(rt.get(e.b_1039, "id")) * 31.0)), rt.at(w_1044, 0)))) * Rt.i32(2654435761.0)) >>> 8)) % rt.nlen(L_1045))), (Rt.truthy((t1267 = rt.at(w_1044, 4))) ? t1267 : Rt.box(0)));
	}
	static Object load1046_184(S220 e) {
		final Rt rt = e.rt;
		Object t1268 = Rt.U; Object t1269 = Rt.U;
		Object S_1049 = rt.callM(e.k_221, "S");
		Rt.drop(rt.set(S_1049, "homes", (Rt.truthy((t1268 = rt.get(S_1049, "homes"))) ? t1268 : Rt.ob())));
		Rt.drop(rt.set(S_1049, "homeStyle", (Rt.truthy((t1269 = rt.get(S_1049, "homeStyle"))) ? t1269 : Rt.ob())));
		e.fresh_243 = Rt.arr();
		{
			final Object o1050 = rt.get(S_1049, "bl");
			for (String i1050 : rt.keysIn(o1050)) {
				if (!rt.still(o1050, i1050)) continue;
				Object i_1051 = i1050;
				{
					Object b_1053 = rt.at(rt.get(S_1049, "bl"), i_1051);
					if ((Rt.is(rt.get(b_1053, "k"), "house") && !(Rt.truthy(rt.at(rt.get(S_1049, "homes"), rt.get(b_1053, "id")))))) {
						Rt.drop(found613_119(e, b_1053, Rt.n(i_1051), Rt.box(1)));
					}
				}
			}
		}
		return Rt.U;
	}
	static Object built1054_185(S220 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object b_1057 = p0;
		Object i_1058 = p1;
		if (Rt.is(rt.get(b_1057, "k"), "house")) {
			Rt.drop(rt.m_push(e.fresh_243, i_1058));
		}
		return Rt.U;
	}
	static Object month1059_186(S220 e) {
		final Rt rt = e.rt;
		Object S_1062 = rt.callM(e.k_221, "S");
		for (It i1063 = rt.iter(e.fresh_243); i1063.next(); ) {
			Object i_1064 = i1063.v;
			{
				Object b_1066 = rt.at(rt.get(S_1062, "bl"), i_1064);
				if (((Rt.truthy(b_1066) && Rt.is(rt.get(b_1066, "k"), "house")) && !(Rt.truthy(rt.at(rt.get(S_1062, "homes"), rt.get(b_1066, "id")))))) {
					Rt.drop(found613_119(e, b_1066, Rt.n(i_1064), Rt.U));
				}
			}
		}
		e.fresh_243 = Rt.arr();
		return Rt.U;
	}
	static Object year1067_187(S220 e) {
		final Rt rt = e.rt;
		Rt.drop(yearly874_155(e));
		return Rt.U;
	}
	static Object split1070_188(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1270 = Rt.U;
		S1072 s1072 = new S1072(e);
		Object from_1073 = Rt.U;
		Object to_1074 = Rt.U;
		Object t_1075 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t1270 = p0), (from_1073 = rt.get(t1270, "from"))), (to_1074 = rt.get(t1270, "to"))), (t_1075 = rt.get(t1270, "t"))), t1270));
		Object S_1076 = rt.callM(e.k_221, "S");
		Object i_1077 = Rt.add(rt.get(t_1075, "x"), Rt.box((Rt.n(rt.get(t_1075, "y")) * Rt.n(e.W_238))));
		s1072.s_1078 = styleOf342_85(e, rt.get(from_1073, "id"), i_1077);
		s1072.was_1079 = s1072.s_1078;
		Rt.drop(rt.call(e.seedAt_235, rt.get(to_1074, "id"), Rt.box(312)));
		Object n_1080 = newTaste333_83(e, country303_79(e, i_1077));
		for (It i1081 = rt.iter(e.LOOKS_249); i1081.next(); ) {
			Object g_1082 = i1081.v;
			if (Rt.truthy(rt.call(e.has_223, Rt.box((Rt.is(g_1082, "col") ? 0.9 : 0.45))))) {
				s1072.s_1078 = set36_23(u3, s1072.s_1078, g_1082, get30_23(u3, n_1080, g_1082));
			}
		}
		if (rt.m_every(Rt.arr("roof", "shape", "wall"), new Fn(s1072, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1083_189((S1072) f, a))))) {
			{
				Object L_1088 = rt.at(u3.LANDS_11, country303_79(e, i_1077));
				Object g_1089 = rt.call(e.pick_224, Rt.arr("roof", "shape", "wall"));
				Object v_1090 = other836_150(e, (Rt.is(g_1089, "roof") ? "roof" : g_1089), s1072.s_1078, L_1088);
				if (Rt.truthy(v_1090)) {
					s1072.s_1078 = set36_23(u3, s1072.s_1078, g_1089, v_1090);
				}
			}
		}
		Rt.drop(rt.put(rt.get(S_1076, "homeStyle"), rt.get(to_1074, "id"), flatFix352_86(e, s1072.s_1078)));
		Rt.drop(rt.del(rt.get(S_1076, "homeStyle"), Rt.cat("t", rt.get(t_1075, "id"))));
		return Rt.U;
	}
	static boolean anonymous1083_189(S1072 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object g_1086 = p0;
		return Rt.same(get30_23(u3, e.s_1078, g_1086), get30_23(u3, e.was_1079, g_1086));
	}
	static Object event1091_190(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object t1271 = Rt.U; Object t1272 = Rt.U;
		S1093 s1093 = new S1093(e);
		s1093.e_1094 = p0;
		s1093.S_1095 = rt.callM(e.k_221, "S");
		if (!(Rt.truthy(rt.get(s1093.S_1095, "homes")))) {
			return Rt.U;
		}
		if ((Rt.is(rt.get(s1093.e_1094, "ty"), "rule") && Rt.truthy(rt.callM(rt.pattern(R1, "every door must be the same colour", ""), "test", rt.get(s1093.e_1094, "t"))))) {
			{
				S1107 s1107 = new S1107(s1093);
				Object t_1108 = rt.at(rt.get(s1093.S_1095, "towns"), rt.at(rt.get(s1093.e_1094, "T"), 0));
				if (!(Rt.truthy(t_1108))) {
					return Rt.U;
				}
				s1107.v_1109 = rt.call(e.pick_224, Rt.arr("red", "blue", "dark", "oak"));
				Rt.drop(each1097_191(s1093, new Fn(s1107, "anonymous", 2, (f, n, a, b, c, r) -> anonymous1110_192((S1107) f, a, b)), rt.get(t_1108, "id")));
			}
		} else {
			if (Rt.truthy(rt.callM(rt.pattern(R2, "^A storm took the roofs off", ""), "test", rt.get(s1093.e_1094, "t")))) {
				{
					S1116 s1116 = new S1116(s1093);
					s1116.n_1117 = 0;
					Rt.drop(each1097_191(s1093, new Fn(s1116, "anonymous", 2, (f, n, a, b, c, r) -> anonymous1118_193((S1116) f, a, b)), rt.at(rt.get(s1093.e_1094, "T"), 0)));
				}
			} else {
				if ((Rt.truthy(rt.callM(rt.pattern(R3, "^Lightning (struck|hit) a house", ""), "test", rt.get(s1093.e_1094, "t"))) && (rt.get(s1093.e_1094, "x") != Rt.U))) {
					{
						Object b_1126 = rt.at(rt.get(s1093.S_1095, "bl"), Rt.add(rt.get(s1093.e_1094, "x"), Rt.box((Rt.n(rt.get(s1093.e_1094, "z")) * Rt.n(e.W_238)))));
						Object h_1127 = (Rt.truthy((t1272 = (Rt.truthy((t1271 = b_1126)) ? Rt.box(Rt.is(rt.get(b_1126, "k"), "house")) : t1271))) ? rt.at(rt.get(s1093.S_1095, "homes"), rt.get(b_1126, "id")) : t1272);
						if (Rt.truthy(h_1127)) {
							Rt.drop(note294_76(e, h_1127, "L", Rt.box(0), Rt.box(0), rt.get(s1093.e_1094, "id")));
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static Object each1097_191(S1093 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		boolean t1273 = false; Object t1274 = Rt.U;
		Object f_1100 = p0;
		Object t_1101 = p1;
		{
			final Object o1102 = rt.get(e.S_1095, "bl");
			for (String i1102 : rt.keysIn(o1102)) {
				if (!rt.still(o1102, i1102)) continue;
				Object i_1103 = i1102;
				{
					Object b_1105 = rt.at(rt.get(e.S_1095, "bl"), i_1103);
					Object h_1106 = (Rt.truthy((t1274 = ((t1273 = ((Rt.is(rt.get(b_1105, "k"), "house") && Rt.same(rt.get(b_1105, "t"), t_1101)) && !(Rt.truthy(rt.get(b_1105, "ruin"))))) ? rt.get(b_1105, "f") : Rt.box(t1273)))) ? rt.at(rt.get(e.S_1095, "homes"), rt.get(b_1105, "id")) : t1274);
					if (Rt.truthy(h_1106)) {
						Rt.drop(rt.call(f_1100, h_1106, b_1105, Rt.box(Rt.n(i_1103))));
					}
				}
			}
		}
		return Rt.U;
	}
	static Object anonymous1110_192(S1107 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S220 u220 = e.up.up;
		final S3 u3 = e.up.up.up;
		final S1093 u1093 = e.up;
		Object t1275 = Rt.U;
		Object h_1113 = p0;
		Object b_1114 = p1;
		Object p_1115 = get1283_75(u220, rt.get(b_1114, "f"));
		if (((!(Rt.truthy(p_1115)) || (Rt.n(rt.get(rt.get(p_1115, "tr"), "bold")) > 0.72)) || Rt.same(get30_23(u3, taste406_92(u220, h_1113), "door"), e.v_1109))) {
			return Rt.U;
		}
		Rt.drop(restyle386_90(u220, h_1113, "door", e.v_1109));
		Rt.drop(note294_76(u220, h_1113, "D", (Rt.truthy((t1275 = rt.at(rt.get(u1093.e_1094, "P"), 0))) ? t1275 : Rt.box(0)), Rt.box(0), rt.get(u1093.e_1094, "id")));
		return Rt.U;
	}
	static Object anonymous1118_193(S1116 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S220 u220 = e.up.up;
		final S3 u3 = e.up.up.up;
		final S1093 u1093 = e.up;
		Object h_1121 = p0;
		Object b_1122 = p1;
		if ((!(Rt.truthy(rt.call(u220.has_223, Rt.box(0.45)))) || ((double) (e.n_1117) > 14.0))) {
			return Rt.U;
		}
		Rt.drop((e.n_1117++));
		Object s_1123 = taste406_92(u220, h_1121);
		if ((((Rt.is(get30_23(u3, s_1123, "roof"), "thatch") && Rt.truthy(get1283_75(u220, rt.get(b_1122, "f")))) && (Rt.n(rt.get(get1283_75(u220, rt.get(b_1122, "f")), "w")) > 8.0)) && !Rt.is(get30_23(u3, s_1123, "shape"), "flat"))) {
			{
				Rt.drop(restyle386_90(u220, h_1121, "roof", rt.call(u220.pick_224, Rt.arr("sproof", "oakroof", "darkroof"))));
				Rt.drop(mould380_89(u220, b_1122));
			}
		}
		Rt.drop(note294_76(u220, h_1121, "S", Rt.box(0), Rt.box(0), rt.get(u1093.e_1094, "id")));
		return Rt.U;
	}
	static Object decode1128_195(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		S1130 s1130 = new S1130(e);
		s1130.s_1131 = p0;
		s1130.o_1132 = Rt.ob();
		Rt.drop(rt.m_forEach(u3.GENE_6, new Fn(s1130, "anonymous", 2, (f, n, a, b, c, r) -> anonymous1133_195((S1130) f, a, b))));
		return s1130.o_1132;
	}
	static Object anonymous1133_195(S1130 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object g_1136 = p0;
		Object i_1137 = p1;
		Rt.drop(rt.put(e.o_1132, rt.at(g_1136, 0), rt.at(rt.at(g_1136, 1), rt.m_indexOf(u3.D36_8, rt.at(e.s_1131, i_1137)))));
		return Rt.U;
	}
	static Object house1138_197(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t1276 = Rt.U; double t1277 = 0; Object t1278 = Rt.U;
		Object b_1141 = p0;
		Object h_1142 = rt.at(homes287_75(e), rt.get(b_1141, "id"));
		if (!(Rt.truthy(h_1142))) {
			return Rt.arr();
		}
		Object s_1143 = taste406_92(e, h_1142);
		Object R_1144 = Rt.arr(Rt.arr("Made of", Rt.cat(rt.at(u3.NICE_18, get30_23(u3, s_1143, "wall")), ", with ", rt.at(u3.SHAPE_19, get30_23(u3, s_1143, "shape")), " in ", rt.at(u3.NICE_18, get30_23(u3, s_1143, "roof")))));
		Object n_1145 = rt.plus(rt.plus(rt.plus(rt.plus(rt.plus(Rt.ob(), "0", Rt.box(0)), "1", Rt.box(0)), "2", Rt.box(0)), "3", Rt.box(0)), "4", Rt.box(0));
		double up1_1146 = 0.0;
		for (It i1148 = rt.iter(rt.get(h_1142, "r")); i1148.next(); ) {
			Object r_1149 = i1148.v;
			{
				Rt.drop(Rt.last(Rt.box(rt.nput(t1276 = n_1145, t1278 = rt.at(r_1149, 2), (t1277 = rt.nat(t1276, t1278)) + 1)), t1277));
				if ((rt.nat(r_1149, 2) < 2.0)) {
					up1_1146 = Math.max(up1_1146, (rt.nlen(r_1149) - 4.0));
				}
			}
		}
		Object a_1147 = Rt.arr(Rt.cat(Rt.add(rt.at(n_1145, 0), rt.at(n_1145, 1)), " room", ((Rt.n(Rt.add(rt.at(n_1145, 0), rt.at(n_1145, 1))) > 1.0) ? "s" : ""), ((up1_1146 > 1.0) ? Rt.cat(" on ", Rt.str(up1_1146), " floors") : "")));
		if (Rt.truthy(rt.at(n_1145, 2))) {
			Rt.drop(rt.m_push(a_1147, "a barn"));
		}
		if (Rt.truthy(rt.at(n_1145, 3))) {
			Rt.drop(rt.m_push(a_1147, "a workshop"));
		}
		if (Rt.truthy(rt.at(n_1145, 4))) {
			Rt.drop(rt.m_push(a_1147, "a tower"));
		}
		if (Rt.truthy(rt.get(h_1142, "q"))) {
			Rt.drop(rt.m_push(a_1147, "a garden"));
		}
		Rt.drop(rt.m_push(R_1144, Rt.arr("It has", rt.m_join(a_1147, ", "))));
		if (Rt.truthy(rt.get(h_1142, "n"))) {
			Rt.drop(rt.m_push(R_1144, Rt.arr("Living there", Rt.str(rt.get(h_1142, "n")))));
		}
		return R_1144;
	}
	static Object person1151_198(S220 e, Object p0) {
		final Rt rt = e.rt;
		boolean t1279 = false; Object t1280 = Rt.U; Object t1281 = Rt.U;
		Object p_1154 = p0;
		Object S_1155 = rt.callM(e.k_221, "S");
		Object b_1156 = ((t1279 = (Rt.n(rt.get(p_1154, "h")) >= 0.0)) ? rt.at(rt.get(S_1155, "bl"), rt.get(p_1154, "h")) : Rt.box(t1279));
		Object h_1157 = (Rt.truthy((t1281 = (Rt.truthy((t1280 = b_1156)) ? Rt.box(Rt.is(rt.get(b_1156, "k"), "house")) : t1280))) ? rt.at(homes287_75(e), rt.get(b_1156, "id")) : t1281);
		if (!(Rt.truthy(h_1157))) {
			return Rt.arr();
		}
		Object L_1158 = rt.m_filter(why1036_181(e, b_1156), new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous1160_198((S220) f, a))));
		Object w_1159 = rt.at(L_1158, (rt.nlen(L_1158) - 1.0));
		return (Rt.truthy(w_1159) ? Rt.arr(Rt.arr("The house", Rt.cat(rt.get(w_1159, "t"), " (year ", rt.get(w_1159, "y"), ")"))) : Rt.arr());
	}
	static boolean anonymous1160_198(S220 e, Object p0) {
		final Rt rt = e.rt;
		Object w_1163 = p0;
		return ((Rt.n(rt.call(e.year_232)) - Rt.n(rt.get(w_1163, "y"))) < 30.0);
	}
	static Object town1164_199(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t_1167 = p0;
		Object S_1168 = rt.callM(e.k_221, "S");
		Object s_1169 = rt.at(rt.get(S_1168, "homeStyle"), Rt.cat("t", rt.get(t_1167, "id")));
		return ((Rt.truthy(s_1169) && !(Rt.truthy(rt.get(t_1167, "end")))) ? Rt.arr(Rt.arr("Most houses", Rt.cat(rt.at(u3.NICE_18, get30_23(u3, s_1169, "wall")), ", ", rt.m_replace(rt.at(u3.SHAPE_19, get30_23(u3, s_1169, "shape")), rt.pattern(R4, "^a ", ""), "")))) : Rt.arr());
	}
	static Object clan1170_200(S220 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object c_1173 = p0;
		Object s_1174 = rt.at(rt.get(rt.callM(e.k_221, "S"), "homeStyle"), rt.get(c_1173, "id"));
		return ((Rt.truthy(s_1174) && !(Rt.truthy(rt.get(c_1173, "end")))) ? Rt.arr(Rt.arr("How they build", Rt.cat(rt.at(u3.NICE_18, get30_23(u3, s_1174, "wall")), ", ", rt.at(u3.SHAPE_19, get30_23(u3, s_1174, "shape")), ", and ", rt.callM(u3.say1_20, "win", get30_23(u3, s_1174, "win"))))) : Rt.arr());
	}
	static Object world1175_201(S220 e) {
		final Rt rt = e.rt;
		return Rt.arr();
	}
}
