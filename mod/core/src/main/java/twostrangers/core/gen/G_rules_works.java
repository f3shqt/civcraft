// Made by mod/core/tools/aot.js from src/rules/works.js. Do not edit: change the JavaScript and run mod/core/sync.sh.
package twostrangers.core.gen;

import twostrangers.core.rt.*;

public final class G_rules_works {
	public static final String FROM = "src/rules/works.js", HASH = "dd20536b5deb30c6";
	static final Shape H506 = Rt.shape("dock", "mill", "watermill", "hall", "light", "store", "school", "tavern", "statue", "mine");
	static final Shape H507 = Rt.shape("dock", "mill", "watermill", "store", "hall", "light", "school", "tavern", "statue", "mine");
	static final Shape H509 = Rt.shape("dock", "mill", "hall", "light", "store", "school", "tavern", "statue", "mine");
	static final Shape H512 = Rt.shape("dock", "mill", "watermill", "hall", "light", "store", "school", "mine", "tavern");
	static final Shape H513 = Rt.shape("load", "built", "died", "townEnd", "year", "month", "f", "info", "site");
	static final Shape H514 = Rt.shape("crop", "stone", "approval", "discover", "loyalty");
	static final Shape H515 = Rt.shape("town", "world");
	static final Shape H517 = Rt.shape("shy", "g", "n", "no");
	static final Shape H522 = Rt.shape("m", "roof", "land", "tool", "rich");
	static final Shape H527 = Rt.shape("i");
	static final Shape H528 = Rt.shape("dock", "river", "high", "coast", "mine");
	static final Shape H529 = Rt.shape("i", "r");
	static final Shape H531 = Rt.shape("i", "vi", "ore");
	static final Shape H540 = Rt.shape("n", "p", "by", "why", "w");
	static final Shape H546 = Rt.shape("vote", "elders", "heir", "big");
	static final Shape H551 = Rt.shape("n", "p", "by", "why", "w", "who");
	static final Shape H552 = Rt.shape("kind");
	static final Shape H562 = Rt.shape("ty", "P", "by", "w");
	static final Shape H565 = Rt.shape("k", "t", "y", "done");
	static final int R0 = Rt.slot();
	static final int R1 = Rt.slot();
	static final int R2 = Rt.slot();
	static final Shape H571 = Rt.shape("id", "n", "w", "d", "job", "s", "arm", "hat");
	static final int R3 = Rt.slot();
	static final Shape H583 = Rt.shape("routes", "have", "busy", "hero");
	static final int R4 = Rt.slot();
	static final Shape H592 = Rt.shape("ty", "by");
	static final Shape H599 = Rt.shape("k", "t", "y", "f2", "g");
	static final Shape H601 = Rt.shape("ty", "w");
	static final Shape H603 = Rt.shape("ty", "by", "w");
	static final Shape H611 = Rt.shape("st", "q");
	static final class S2 extends Frame {  S2(Rt rt) { super(rt); } }
	static final class S3 extends Frame { final S2 up; Object Sim_4 = Rt.U; Object City_5 = Rt.U; Object LAND_7 = Rt.U; Object OURS_8 = Rt.U; Object NAME_9 = Rt.U; Object COST_10 = Rt.U; Object PULL_11 = Rt.U; Object AGAINST_12 = Rt.U; Object TAV_13 = Rt.U; S3(S2 up) { super(up.rt); this.up = up; } }
	static final class S27 extends Frame { final S3 up; Object k_28 = Rt.U; Object has_29 = Rt.U; Object pick_30 = Rt.U; Object ri_31 = Rt.U; Object log_32 = Rt.U; Object at_33 = Rt.U; Object because_34 = Rt.U; Object life_35 = Rt.U; Object cool_36 = Rt.U; Object say_37 = Rt.U; Object year_38 = Rt.U; Object age_39 = Rt.U; Object yrs_40 = Rt.U; Object seedAt_41 = Rt.U; Object work_42 = Rt.U; Object W_43 = Rt.U; Object H_44 = Rt.U; Object clamp_45 = Rt.U; Object opin_46 = Rt.U; Object DONE_61 = Rt.U; S27(S3 up) { super(up.rt); this.up = up; } }
	static final class S87 extends Frame { final S27 up; Object by_88 = Rt.U; S87(S27 up) { super(up.rt); this.up = up; } }
	static final class S108 extends Frame { final S27 up; Object o_109 = Rt.U; S108(S27 up) { super(up.rt); this.up = up; } }
	static final class S127 extends Frame { final S27 up; Object T_129 = Rt.U; S127(S27 up) { super(up.rt); this.up = up; } }
	static final class S199 extends Frame { final S27 up; Object t_200 = Rt.U; Object c_201 = Rt.U; Object L_202 = Rt.U; Object st_203 = Rt.U; Object S_205 = Rt.U; Object Y_206 = Rt.U; Object O_207 = Rt.U; Object n_208 = Rt.U; Object r_209 = Rt.U; Object h_212 = Rt.U; S199(S27 up) { super(up.rt); this.up = up; } }
	static final class S253 extends Frame { final S27 up; Object t_254 = Rt.U; Object x_255 = Rt.U; Object L_256 = Rt.U; Object y_261 = Rt.U; Object n_262 = Rt.U; Object l_263 = Rt.U; Object P_264 = Rt.U; Object what_265 = Rt.U; Object o_270 = Rt.U; boolean first_271; Object how_272 = Rt.U; S253(S27 up) { super(up.rt); this.up = up; } }
	static final class S322 extends Frame { final S27 up; Object S_324 = Rt.U; Object q_325 = Rt.U; Object Y_326 = Rt.U; Object c_328 = Rt.U; Object live_329 = Rt.U; S322(S27 up) { super(up.rt); this.up = up; } }
	static final class S433 extends Frame { final S27 up; Object Y_436 = Rt.U; S433(S27 up) { super(up.rt); this.up = up; } }
	static final class S482 extends Frame { final S27 up; Object S_484 = Rt.U; S482(S27 up) { super(up.rt); this.up = up; } }
	public static Object main(Rt rt) {
		S2 s2 = new S2(rt);
		{
			S3 s3 = new S3(s2);
			s3.Sim_4 = (!Rt.is(rt.typeofGlob("module"), "undefined") ? rt.call(rt.glob("require"), "./sim.js") : rt.get(rt.glob("window"), "Sim"));
			s3.City_5 = (Object) null;
			s3.LAND_7 = Rt.arr("snow", "sand", "sand", "grass", "dry", "rock", "snow", "grass");
			s3.OURS_8 = Rt.arr("dock", "mill", "watermill", "hall", "light", "store", "school", "tavern", "statue", "mine");
			s3.NAME_9 = Rt.ob(H506, "a dock", "a windmill", "a watermill", "a meeting hall", "a lighthouse", "a storehouse", "a school", "a tavern", "a statue", "a proper mine");
			s3.COST_10 = Rt.ob(H507, Rt.arr(Rt.box(18), Rt.box(0), Rt.box(1)), Rt.arr(Rt.box(16), Rt.box(8), Rt.box(2)), Rt.arr(Rt.box(18), Rt.box(10), Rt.box(2)), Rt.arr(Rt.box(20), Rt.box(5), Rt.box(1)), Rt.arr(Rt.box(22), Rt.box(26), Rt.box(3)), Rt.arr(Rt.box(10), Rt.box(36), Rt.box(4)), Rt.arr(Rt.box(16), Rt.box(12), Rt.box(1)), Rt.arr(Rt.box(18), Rt.box(8), Rt.box(1)), Rt.arr(Rt.box(0), Rt.box(18), Rt.box(1)), Rt.arr(Rt.box(16), Rt.box(0), Rt.box(1)));
			s3.PULL_11 = Rt.ob(H506, "bold", "curious", "curious", "kind", "kind", "devout", "curious", "kind", "devout", "bold");
			s3.AGAINST_12 = Rt.ob(H509, Rt.arr("They do not trust the water.", "Two people said they could swim, and that was taken as an answer.", "The fish have been told."), Rt.arr("Too noisy, apparently, and it looks at people.", "Grinding by hand builds character, said people who do not do the grinding.", "Nobody wanted it upwind of them."), Rt.arr("It was a very long meeting, held outdoors, in the rain.", "They agreed they did not need somewhere to disagree.", "Everyone liked it except for the part where they build it."), Rt.arr("The boats should look where they are going.", "People wanted to know who would climb the stairs.", "It would keep the hens awake."), Rt.arr("Everyone would rather keep their own turnips where they can see them.", "Nobody could agree on who gets the key.", "It was pointed out that mice can also find a large building."), Rt.arr("The children were not allowed to vote, and are pleased anyway.", "Somebody asked what is wrong with learning things by accident.", "The older ones managed without, and said so for an hour."), Rt.arr("It passed quietly among those who go to bed early.", "They would like to, but not next to their own house.", "It was put to them that they can be loud at home."), Rt.arr("They could not agree on the nose.", "Somebody asked whether it was a joke.", "They have named a goat instead."), Rt.arr("Something might be in there.", "It was agreed that the hill had done nothing wrong.", "Everyone was for it until somebody asked who goes first."));
			Rt.drop(rt.set(s3.AGAINST_12, "watermill", rt.get(s3.AGAINST_12, "mill")));
			s3.TAV_13 = Rt.arr(Rt.arr("Quiet", "Second", "Honest", "Leaning", "Three-legged", "Surprised", "Last", "Wet", "Patient", "Borrowed", "Other", "Lost"), Rt.arr("Goose", "Kettle", "Boot", "Goat", "Lantern", "Turnip", "Anvil", "Ladder", "Bucket", "Badger", "Spoon", "Pumpkin"));
			Rt.drop(rt.callM(s3.Sim_4, "use", "works", new Fn(s3, "anonymous", 1, (f, n, a, b, c, r) -> anonymous25_21((S3) f, a))));
		}
		return Rt.U;
	}
	static Object styleOf14_13(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t510 = Rt.U;
		Object o_17 = p0;
		if (!(Rt.truthy(e.City_5))) {
			e.City_5 = (!Rt.is(rt.typeofGlob("module"), "undefined") ? rt.call(new Fn(e, "anonymous", 0, (f, n, a, b, c, r) -> anonymous18_13((S3) f))) : (Rt.truthy((t510 = rt.get(rt.glob("window"), "Works"))) ? t510 : Rt.ob()));
		}
		return (Rt.truthy(rt.get(e.City_5, "style")) ? rt.callM(e.City_5, "style", o_17) : "");
	}
	static Object anonymous18_13(S3 e) {
		final Rt rt = e.rt;
		try {
			{
				return rt.call(rt.glob("require"), "../city/works.js");
			}
		} catch (RuntimeException | StackOverflowError x22) {
			Object e_23 = Rt.U;
			Rt.drop((e_23 = rt.caught(x22)));
			{
				return Rt.ob();
			}
		}
	}
	static Object anonymous25_21(S3 e, Object p0) {
		final Rt rt = e.rt;
		Object t511 = Rt.U;
		S27 s27 = new S27(e);
		s27.k_28 = p0;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last(Rt.last((t511 = s27.k_28), (s27.has_29 = rt.get(t511, "has"))), (s27.pick_30 = rt.get(t511, "pick"))), (s27.ri_31 = rt.get(t511, "ri"))), (s27.log_32 = rt.get(t511, "log"))), (s27.at_33 = rt.get(t511, "at"))), (s27.because_34 = rt.get(t511, "because"))), (s27.life_35 = rt.get(t511, "life"))), (s27.cool_36 = rt.get(t511, "cool"))), (s27.say_37 = rt.get(t511, "say"))), (s27.year_38 = rt.get(t511, "year"))), (s27.age_39 = rt.get(t511, "age"))), (s27.yrs_40 = rt.get(t511, "yrs"))), (s27.seedAt_41 = rt.get(t511, "seedAt"))), (s27.work_42 = rt.get(t511, "work"))), (s27.W_43 = rt.get(t511, "W"))), (s27.H_44 = rt.get(t511, "H"))), (s27.clamp_45 = rt.get(t511, "clamp"))), (s27.opin_46 = rt.get(t511, "opin"))), t511));
		s27.DONE_61 = Rt.ob(H512, Rt.arr("The first person off it fell in.", "Someone has already carved their name into it.", "The fish were better before, but nobody can prove it."), Rt.arr("The first loaf was mostly dust.", "It creaks, and everyone says they do not notice.", "The sails can be seen from the next valley."), Rt.arr("It has not stopped since, because nobody knows how.", "The ducks are using it.", "The bread is better and the river is slightly slower."), Rt.arr("The first meeting was about the hall.", "It has a bell, and one person who may ring it.", "The roof was higher than the drawing, because the drawing was upside down."), Rt.arr("Moths have come from three towns away.", "The keeper likes the quiet and has asked people to stop visiting.", "You can read by it, if you do not mind being outside."), Rt.arr("There is one key and four people who have it.", "The mice were told last, and moved in first.", "Everything in it has been counted twice, with two answers."), Rt.arr("The children gave it a week.", "The first lesson was about sitting down.", "Nobody has learned where the teacher goes in summer."), Rt.arr("The hole is deeper than the ladder.", "Everybody has been told to wear a hat.", "The first cart came up with a boot in it."), Rt.arr("It was full before the roof was on.", "The first argument was about the name.", "It closes when the candle does."));
		return Rt.ob(H513, new Fn(s27, "load", 0, (f, n, a, b, c, r) -> load290_74((S27) f)), new Fn(s27, "built", 1, (f, n, a, b, c, r) -> built294_75((S27) f, a)), new Fn(s27, "died", 2, (f, n, a, b, c, r) -> died299_76((S27) f, a, b)), new Fn(s27, "townEnd", 1, (f, n, a, b, c, r) -> townEnd315_78((S27) f, a)), new Fn(s27, "year", 0, (f, n, a, b, c, r) -> year320_79((S27) f)), new Fn(s27, "month", 0, (f, n, a, b, c, r) -> month391_96((S27) f)), Rt.ob(H514, new Fn(s27, "crop", 2, (f, n, a, b, c, r) -> Rt.box(crop403_99((S27) f, a, b))), new Fn(s27, "stone", 2, (f, n, a, b, c, r) -> stone409_99((S27) f, a, b)), new Fn(s27, "approval", 2, (f, n, a, b, c, r) -> approval414_99((S27) f, a, b)), new Fn(s27, "discover", 2, (f, n, a, b, c, r) -> Rt.box(discover420_99((S27) f, a, b))), new Fn(s27, "loyalty", 2, (f, n, a, b, c, r) -> loyalty426_99((S27) f, a, b))), Rt.ob(H515, new Fn(s27, "town", 1, (f, n, a, b, c, r) -> town431_101((S27) f, a)), new Fn(s27, "world", 0, (f, n, a, b, c, r) -> world454_102((S27) f))), new Fn(s27, "site", 1, (f, n, a, b, c, r) -> site464_103((S27) f, a)));
	}
	static Object Q65_23(S27 e) {
		final Rt rt = e.rt;
		Object t516 = Rt.U;
		Object S_68 = rt.callM(e.k_28, "S");
		return (Rt.truthy((t516 = rt.get(S_68, "works"))) ? t516 : rt.set(S_68, "works", Rt.ob(H517, Rt.ob(), Rt.ob(), Rt.ob(), Rt.box(0))));
	}
	static Object rich69_23(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object t_72 = p0;
		return rt.call(e.clamp_45, Rt.box(Num.round((((Rt.nOr(rt.get(t_72, "tool"), 0.0) * 0.45) + (Rt.nOr(rt.get(t_72, "hl"), 0.0) * 0.5)) - 0.2))), Rt.box(0), Rt.box(3));
	}
	static Object known73_24(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object a_76 = p0;
		return rt.m_filter(a_76, new Fn(e, "anonymous", 1, (f, n, a, b, c, r) -> anonymous77_24((S27) f, a)));
	}
	static Object anonymous77_24(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object t518 = Rt.U;
		Object id_80 = p0;
		return (Rt.truthy((t518 = id_80)) ? Rt.box((rt.at(rt.get(rt.callM(e.k_28, "S"), "evy"), id_80) != Rt.U)) : t518);
	}
	static Object lead81_24(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object t_84 = p0;
		return rt.m_get(rt.callM(e.k_28, "idx"), rt.get(t_84, "ld"));
	}
	static Object inTown85_24(S27 e, Object p0) {
		final Rt rt = e.rt;
		S87 s87 = new S87(e);
		s87.by_88 = p0;
		return new Fn(s87, "anonymous", 1, (f, n, a, b, c, r) -> anonymous89_24((S87) f, a));
	}
	static Object anonymous89_24(S87 e, Object p0) {
		final Rt rt = e.rt;
		Object t519 = Rt.U;
		Object t_92 = p0;
		return (Rt.truthy((t519 = rt.at(e.by_88, rt.get(t_92, "id")))) ? t519 : Rt.arr());
	}
	static Object taste93_25(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t520 = Rt.U; Object t521 = Rt.U; Object t523 = Rt.U; Object t524 = Rt.U;
		Object t_96 = p0;
		Object L_97 = p1;
		Object m_98 = Rt.ob();
		Object r_99 = Rt.ob();
		for (It i102 = rt.iter(L_97); i102.next(); ) {
			Object p_103 = i102.v;
			{
				if ((Rt.n(rt.call(e.age_39, p_103)) < 16.0)) {
					continue;
				}
				int w_105 = (Rt.same(rt.get(p_103, "id"), rt.get(t_96, "ld")) ? 4 : 1);
				Rt.drop(rt.put(m_98, rt.get(rt.get(p_103, "ta"), "m"), Rt.add((Rt.truthy((t520 = rt.at(m_98, rt.get(rt.get(p_103, "ta"), "m")))) ? t520 : Rt.box(0)), Rt.box(w_105))));
				Rt.drop(rt.put(r_99, rt.get(rt.get(p_103, "ta"), "r"), Rt.add((Rt.truthy((t521 = rt.at(r_99, rt.get(rt.get(p_103, "ta"), "r")))) ? t521 : Rt.box(0)), Rt.box(w_105))));
			}
		}
		Object T_101 = rt.callM(e.k_28, "ter");
		return Rt.ob(H522, (Rt.truthy((t523 = top106_26(e, m_98))) ? t523 : "oak"), (Rt.truthy((t524 = top106_26(e, r_99))) ? t524 : "#d09a3c"), rt.at(u3.LAND_7, rt.at(rt.get(T_101, "type"), Rt.add(rt.get(t_96, "x"), Rt.box((Rt.n(rt.get(t_96, "y")) * Rt.n(e.W_43)))))), rt.get(t_96, "tool"), rich69_23(e, t_96));
	}
	static Object top106_26(S27 e, Object p0) {
		final Rt rt = e.rt;
		S108 s108 = new S108(e);
		s108.o_109 = p0;
		return rt.at(rt.m_sort(rt.keys(s108.o_109), new Fn(s108, "anonymous", 2, (f, n, a, b, c, r) -> Rt.box(anonymous110_26((S108) f, a, b)))), 0);
	}
	static double anonymous110_26(S108 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		double t525 = 0;
		Object a_113 = p0;
		Object b_114 = p1;
		return (Rt.truthy((t525 = (rt.nat(e.o_109, b_114) - rt.nat(e.o_109, a_113)))) ? t525 : (double) ((Rt.lt(a_113, b_114) ? (-1) : 1)));
	}
	static Object dress115_27(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object b_118 = p0;
		Object t_119 = p1;
		Rt.drop(rt.set(b_118, "q", rich69_23(e, t_119)));
		if (Rt.truthy(rt.get(t_119, "wst"))) {
			Rt.drop(rt.set(b_118, "st", rt.get(t_119, "wst")));
		}
		return Rt.U;
	}
	static Object free120_28(S27 e, Object p0) {
		final Rt rt = e.rt;
		boolean t526 = false;
		Object i_123 = p0;
		Object S_124 = rt.callM(e.k_28, "S");
		return ((t526 = (!(Rt.truthy(rt.at(rt.get(S_124, "bl"), i_123))) && !(Rt.truthy(rt.at(rt.get(S_124, "rd"), i_123))))) ? rt.callM(e.k_28, "flt", "free", Rt.box(true), Rt.ob(H527, i_123)) : Rt.box(t526));
	}
	static Object sites125_31(S27 e, Object p0) {
		final Rt rt = e.rt;
		S127 s127 = new S127(e);
		Object t_128 = p0;
		s127.T_129 = rt.callM(e.k_28, "ter");
		Object own_130 = rt.callM(e.k_28, "own");
		Object o_131 = Rt.ob(H528, (Object) null, (Object) null, (Object) null, (Object) null, (Object) null);
		int R_132 = 9;
		double bd_133 = (double) ((-1000000000));
		double br_134 = (double) ((-1000000000));
		double bh_135 = (double) ((-1000000000));
		double bc_136 = (double) ((-1000000000));
		double bm_137 = (double) ((-1000000000));
		{
			double b_139 = (-(double) (R_132));
			for (; (b_139 <= (double) (R_132)); Rt.drop((b_139++))) {
				{
					double a_141 = (-(double) (R_132));
					for (; (a_141 <= (double) (R_132)); Rt.drop((a_141++))) {
						{
							Object x_143 = Rt.add(rt.get(t_128, "x"), Rt.box(a_141));
							Object y_144 = Rt.add(rt.get(t_128, "y"), Rt.box(b_139));
							if (((((Rt.n(x_143) < 2.0) || (Rt.n(y_144) < 2.0)) || (Rt.n(x_143) >= (Rt.n(e.W_43) - 2.0))) || (Rt.n(y_144) >= (Rt.n(e.H_44) - 2.0)))) {
								continue;
							}
							Object i_145 = Rt.add(x_143, Rt.box((Rt.n(y_144) * Rt.n(e.W_43))));
							double d_146 = Num.hypot(a_141, b_139);
							if (((d_146 > (double) (R_132)) || (d_146 < 1.5))) {
								continue;
							}
							Object ty_147 = rt.at(rt.get(s127.T_129, "type"), i_145);
							boolean wet_148 = (Rt.same(ty_147, 1) || Rt.same(ty_147, 7));
							if (wet_148) {
								{
									if (!(Rt.truthy(free120_28(e, i_145)))) {
										continue;
									}
									int r_155 = (-1);
									{
										int q_158 = 0;
										for (; ((double) (q_158) < 4.0); Rt.drop((q_158++))) {
											{
												Object j_160 = Rt.add(i_145, rt.at(Rt.arr(Rt.box(1), e.W_43, Rt.box((-1)), Rt.box((-Rt.n(e.W_43)))), q_158));
												if ((Rt.same(rt.at(own_130, j_160), rt.get(t_128, "id")) && Rt.truthy(rt.callM(e.k_28, "buildable", j_160)))) {
													{
														Object back_162 = rt.at(rt.get(s127.T_129, "type"), (Rt.n(i_145) - rt.nat(Rt.arr(Rt.box(1), e.W_43, Rt.box((-1)), Rt.box((-Rt.n(e.W_43)))), q_158)));
														if ((((Rt.n(back_162) < 2.0) || Rt.same(back_162, 7)) && (((double) (r_155) < 0.0) || !(Rt.truthy(rt.at(rt.get(rt.callM(e.k_28, "S"), "bl"), j_160)))))) {
															r_155 = q_158;
														}
													}
												}
											}
										}
									}
									if (((double) (r_155) < 0.0)) {
										continue;
									}
									double s_156 = ((-d_146) + (Rt.same(ty_147, 1) ? 1.5 : 0.0));
									if ((s_156 > bd_133)) {
										{
											bd_133 = s_156;
											Rt.drop(rt.set(o_131, "dock", Rt.ob(H529, i_145, Rt.box(r_155))));
										}
									}
									continue;
								}
							}
							if (((!Rt.same(rt.at(own_130, i_145), rt.get(t_128, "id")) || !(Rt.truthy(rt.callM(e.k_28, "buildable", i_145)))) || !(Rt.truthy(free120_28(e, i_145))))) {
								continue;
							}
							Object N_149 = Rt.arr(Rt.add(i_145, Rt.box(1)), Rt.add(i_145, e.W_43), Rt.box((Rt.n(i_145) - 1.0)), Rt.box((Rt.n(i_145) - Rt.n(e.W_43))));
							Object sea_150 = rt.len(rt.m_filter(N_149, new Fn(s127, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous164_35((S127) f, a)))));
							double riv_151 = rt.m_findIndex(N_149, new Fn(s127, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous168_35((S127) f, a))));
							Object tree_152 = rt.len(rt.m_filter(N_149, new Fn(s127, "anonymous", 1, (f, n, a, b, c, r) -> anonymous172_35((S127) f, a))));
							if (((riv_151 >= 0.0) && ((-d_146) > br_134))) {
								{
									br_134 = (-d_146);
									Rt.drop(rt.set(o_131, "river", Rt.ob(H529, i_145, Rt.box(((riv_151 + (double) (2)) % 4.0)))));
								}
							}
							if ((Rt.same(rt.at(rt.get(s127.T_129, "type"), i_145), 5) && !(Rt.truthy(rt.at(rt.get(s127.T_129, "ore"), i_145))))) {
								for (It i177 = rt.iter(rt.plus(rt.plus(rt.plus(rt.plus(rt.more(Rt.arr(), N_149), Rt.add(Rt.add(i_145, e.W_43), Rt.box(1))), Rt.box((Rt.n(Rt.add(i_145, e.W_43)) - 1.0))), Rt.box(((Rt.n(i_145) - Rt.n(e.W_43)) + (double) (1)))), Rt.box(((Rt.n(i_145) - Rt.n(e.W_43)) - 1.0)))); i177.next(); ) {
									Object j_178 = i177.v;
									if (((Rt.truthy(rt.at(rt.get(s127.T_129, "ore"), j_178)) && Rt.same(rt.at(own_130, j_178), rt.get(t_128, "id"))) && !(spent186_38(e, j_178)))) {
										{
											double s_180 = ((-d_146) + (rt.nat(rt.get(s127.T_129, "ore"), j_178) * 2.0));
											if ((s_180 > bm_137)) {
												{
													bm_137 = s_180;
													Rt.drop(rt.set(o_131, "mine", Rt.ob(H531, i_145, j_178, rt.at(Rt.arr("", "iron", "diamond"), rt.at(rt.get(s127.T_129, "ore"), j_178)))));
												}
											}
										}
									}
								}
							}
							double h_153 = (((rt.nat(rt.get(s127.T_129, "lvl"), i_145) * 1.6) - (Math.abs((d_146 - 4.0)) * 0.8)) - (Rt.n(tree_152) * 0.7));
							if ((h_153 > bh_135)) {
								{
									bh_135 = h_153;
									Rt.drop(rt.set(o_131, "high", Rt.ob(H527, i_145)));
								}
							}
							if (Rt.truthy(sea_150)) {
								{
									double c_184 = (Rt.n(Rt.add(Rt.box((Rt.n(sea_150) * 2.0)), rt.at(rt.get(s127.T_129, "lvl"), i_145))) - (Math.abs((d_146 - 5.0)) * 0.3));
									if ((c_184 > bc_136)) {
										{
											bc_136 = c_184;
											Rt.drop(rt.set(o_131, "coast", Rt.ob(H527, i_145)));
										}
									}
								}
							}
						}
					}
				}
			}
		}
		return o_131;
	}
	static boolean anonymous164_35(S127 e, Object p0) {
		final Rt rt = e.rt;
		Object j_167 = p0;
		return (rt.nat(rt.get(e.T_129, "type"), j_167) < 2.0);
	}
	static boolean anonymous168_35(S127 e, Object p0) {
		final Rt rt = e.rt;
		Object j_171 = p0;
		return Rt.same(rt.at(rt.get(e.T_129, "type"), j_171), 7);
	}
	static Object anonymous172_35(S127 e, Object p0) {
		final Rt rt = e.rt;
		Object j_175 = p0;
		return rt.at(rt.get(e.T_129, "tree"), j_175);
	}
	static boolean spent186_38(S27 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t534 = Rt.U; Object t535 = Rt.U; Object t536 = Rt.U;
		Object i_189 = p0;
		Object K_190 = (Rt.truthy((t534 = rt.get(u3.Sim_4, "mod"))) ? rt.callM(u3.Sim_4, "mod", "stock") : t534);
		Object v_191 = (Rt.truthy((t536 = (Rt.truthy((t535 = K_190)) ? rt.get(K_190, "vein") : t535))) ? rt.callM(K_190, "vein", i_189) : t536);
		return !(!((Rt.truthy(v_191) && (Rt.truthy(rt.get(v_191, "end")) || (Rt.n(rt.get(v_191, "left")) <= 0.0)))));
	}
	static Object middle192_39(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object t_195 = p0;
		Object i_196 = rt.callM(e.k_28, "spot", t_195);
		return ((Rt.n(i_196) < 0.0) ? (Object) null : Rt.ob(H527, i_196));
	}
	static Object wants197204_44(S199 e) {
		final Rt rt = e.rt;
		final S27 u27 = e.up;
		Object t538 = Rt.U; Object t539 = Rt.U; Object t542 = Rt.U; Object t547 = Rt.U;
		e.S_205 = rt.callM(u27.k_28, "S");
		e.Y_206 = rt.call(u27.year_38);
		e.O_207 = Rt.arr();
		e.n_208 = rt.get(e.t_200, "pop");
		e.r_209 = (Rt.truthy((t538 = rt.at(rt.get(e.c_201, "routes"), rt.get(e.t_200, "id")))) ? t538 : Rt.box(0));
		Object hunger_211 = rt.callN(u27.because_34, Rt.many(e.t_200, Rt.box(60), "hungry", "drought", "exodus"));
		e.h_212 = (Rt.truthy((t539 = rt.at(rt.get(e.c_201, "have"), rt.get(e.t_200, "id")))) ? t539 : Rt.ob());
		if ((((Rt.n(e.n_208) > 13.0) && (Rt.n(rt.get(e.t_200, "tool")) > 0.0)) && need220_45(e, "dock"))) {
			Rt.drop(add215_44(e, "dock", Rt.ob(H540, Rt.box(((0.35 + (Rt.truthy(rt.len(hunger_211)) ? 0.3 : 0.0)) + Math.min(0.3, (Rt.n(e.r_209) * 0.1)))), rt.get(e.st_203, "dock"), (Rt.truthy(rt.len(hunger_211)) ? hunger_211 : rt.call(u27.because_34, e.t_200, "road", "market")), (Rt.truthy(rt.len(hunger_211)) ? "The fields had let them down before, and the water was full of fish." : (Rt.truthy(e.r_209) ? "Traders kept asking where to put the boat." : "They were tired of wading.")), (Rt.truthy(rt.len(hunger_211)) ? "hunger within living memory" : (Rt.truthy(e.r_209) ? Rt.cat(e.r_209, " ", (Rt.same(e.r_209, 1) ? "town" : "towns"), " trading with them") : "")))));
		}
		if ((((((Rt.n(e.n_208) > 19.0) && (Rt.n(rt.get(e.t_200, "tool")) > 1.0)) && (Rt.nOr(rt.get(e.h_212, "farm"), 0.0) > 4.0)) && !(Rt.truthy(rt.get(e.h_212, "mill")))) && !(Rt.truthy(rt.get(e.h_212, "watermill"))))) {
			{
				Object kind_225 = (Rt.truthy(rt.get(e.st_203, "river")) ? "watermill" : "mill");
				if (need220_45(e, kind_225)) {
					Rt.drop(add215_44(e, kind_225, Rt.ob(H540, Rt.box((0.3 + Math.min(0.3, (Rt.n(rt.get(e.h_212, "farm")) * 0.02)))), (Rt.truthy((t542 = rt.get(e.st_203, "river"))) ? t542 : rt.get(e.st_203, "high")), rt.call(u27.because_34, e.t_200, "plenty", "tool"), (Rt.truthy(rt.get(e.st_203, "river")) ? "The river was going past anyway." : "Grinding by hand had stopped being funny."), Rt.cat(rt.get(e.h_212, "farm"), " fields to grind for"))));
				}
			}
		}
		if (((Rt.n(e.n_208) > 21.0) && need220_45(e, "store"))) {
			{
				boolean full_227 = (((Rt.n(rt.get(e.t_200, "wood")) > 66.0) || (Rt.n(rt.get(e.t_200, "stone")) > 66.0)) || (Rt.n(rt.get(e.t_200, "food")) > (Rt.n(e.n_208) * 1.5)));
				if ((full_227 || Rt.truthy(rt.len(hunger_211)))) {
					Rt.drop(add215_44(e, "store", Rt.ob(H540, Rt.box((Rt.truthy(rt.len(hunger_211)) ? 0.7 : 0.35)), (Rt.truthy(rt.get(e.h_212, "store")) ? (Object) null : middle192_39(u27, e.t_200)), hunger_211, (Rt.truthy(rt.len(hunger_211)) ? "Nobody wanted another winter like that one." : "There were things in heaps everywhere, and people kept falling over them."), (Rt.truthy(rt.len(hunger_211)) ? "they had gone hungry before" : Rt.cat(Rt.str(Num.round(Rt.n(rt.get(e.t_200, "wood")))), " loads of wood and ", Rt.str(Num.round(Rt.n(rt.get(e.t_200, "stone")))), " of stone lying about")))));
				}
			}
		}
		if (((((Rt.n(e.n_208) > 12.0) && (Rt.n(rt.get(e.t_200, "tool")) > 1.0)) && Rt.truthy(rt.get(e.st_203, "mine"))) && need220_45(e, "mine"))) {
			Rt.drop(add215_44(e, "mine", Rt.ob(H540, Rt.box((0.4 + ((Rt.n(rt.get(e.t_200, "iron")) < 4.0) ? 0.2 : 0.0))), rt.get(e.st_203, "mine"), rt.callN(u27.because_34, Rt.many(e.t_200, "gems", "tool", "shortage")), (Rt.is(rt.get(rt.get(e.st_203, "mine"), "ore"), "diamond") ? "Something blue had been seen at the bottom of a crack." : "Someone hit the hill with a pick and it sounded hollow."), ((Rt.n(rt.get(e.t_200, "iron")) < 4.0) ? "hardly any iron left in the stores" : Rt.cat(rt.get(rt.get(e.st_203, "mine"), "ore"), " in the rock next door")))));
		}
		if (((((Rt.n(e.n_208) > 30.0) && Rt.truthy(rt.get(e.t_200, "gov"))) && !Rt.is(rt.get(e.t_200, "gov"), "none")) && need220_45(e, "hall"))) {
			Rt.drop(add215_44(e, "hall", Rt.ob(H540, Rt.box((0.4 + (Rt.is(rt.get(e.t_200, "gov"), "vote") ? 0.2 : 0.0))), middle192_39(u27, e.t_200), rt.call(u27.because_34, e.t_200, "gov", "leader"), (Rt.truthy((t547 = rt.at(Rt.ob(H546, "They were counting votes in a barn, and the barn had opinions.", "The elders wanted somewhere warm to disagree.", "The family in charge had run out of room for visitors.", "There were too many people to shout at from a doorstep."), rt.get(e.t_200, "gov")))) ? t547 : "Meetings had got too big for a barn."), Rt.cat(e.n_208, " people and nowhere to put them all"))));
		}
		return Rt.GO;
	}
	static Object wants197214_51(S199 e) {
		final Rt rt = e.rt;
		final S27 u27 = e.up;
		if (((((Rt.n(e.n_208) > 33.0) && (Rt.n(rt.get(e.t_200, "tool")) > 1.0)) && Rt.truthy(rt.get(e.h_212, "dock"))) && need220_45(e, "light"))) {
			Rt.drop(add215_44(e, "light", Rt.ob(H540, Rt.box((0.35 + (Rt.n(e.r_209) * 0.06))), rt.get(e.st_203, "coast"), rt.call(u27.because_34, e.t_200, Rt.box(60), "worked"), "A boat came home by hitting the beach.", Rt.str((Rt.truthy(e.r_209) ? Rt.cat(e.r_209, (Rt.same(e.r_209, 1) ? " town" : " towns"), " sending boats") : "a dock, and no way to find it in the dark")))));
		}
		if (((((Rt.n(e.n_208) > 36.0) && (Rt.n(rt.get(e.t_200, "tool")) > 1.0)) && ((Rt.n(rt.call(u27.work_42, e.t_200, "teach")) > 0.0) || Rt.truthy(rt.get(rt.get(e.S_205, "mile"), "school")))) && need220_45(e, "school"))) {
			{
				int kids_229 = 0;
				for (It i230 = rt.iter(e.L_202); i230.next(); ) {
					Object p_231 = i230.v;
					if ((Rt.n(rt.call(u27.age_39, p_231)) < 15.0)) {
						Rt.drop((kids_229++));
					}
				}
				if (((double) (kids_229) > 5.0)) {
					Rt.drop(add215_44(e, "school", Rt.ob(H540, Rt.box((0.25 + Math.min(0.4, ((double) (kids_229) * 0.02)))), middle192_39(u27, e.t_200), rt.more(rt.more(Rt.arr(), rt.call(u27.because_34, e.t_200, "lostskill")), known73_24(u27, Rt.arr(rt.get(rt.get(e.S_205, "ev"), "school")))), (Rt.truthy(rt.len(rt.call(u27.because_34, e.t_200, "lostskill"))) ? "They had forgotten how to make something once, and did not enjoy it." : "The children had started asking questions nobody could answer."), Rt.cat(Rt.str((double) (kids_229)), " children"))));
				}
			}
		}
		if ((((Rt.n(e.n_208) > 25.0) && (Rt.truthy(e.r_209) || Rt.truthy(rt.get(e.h_212, "market")))) && need220_45(e, "tavern"))) {
			Rt.drop(add215_44(e, "tavern", Rt.ob(H540, Rt.box((0.3 + Math.min(0.2, (Rt.n(e.r_209) * 0.05)))), middle192_39(u27, e.t_200), rt.call(u27.because_34, e.t_200, "market", "road"), ((Rt.n(e.r_209) > 1.0) ? "Strangers kept turning up at supper time." : "People wanted somewhere to go that was not home."), (Rt.truthy(e.r_209) ? Rt.cat(e.r_209, " ", (Rt.same(e.r_209, 1) ? "road" : "roads"), " leading in") : ""))));
		}
		if ((((Rt.n(e.n_208) > 28.0) && need220_45(e, "statue")) && Rt.truthy(rt.at(rt.get(e.c_201, "hero"), rt.get(e.t_200, "id"))))) {
			{
				Object w_233 = rt.at(rt.get(e.c_201, "hero"), rt.get(e.t_200, "id"));
				Rt.drop(add215_44(e, "statue", Rt.ob(H551, Rt.box(0.5), middle192_39(u27, e.t_200), Rt.arr(), Rt.cat("People still talk about ", rt.get(w_233, "n"), ", ", rt.get(w_233, "w"), "."), Rt.cat(rt.call(u27.yrs_40, Rt.box(Math.max(1.0, (Rt.n(e.Y_206) - Rt.n(rt.get(w_233, "d")))))), " since they died"), w_233)));
			}
		}
		return e.O_207;
	}
	static Object wants197_43(S27 e, Object p0, Object p1, Object p2, Object p3) {
		final Rt rt = e.rt;
		S199 s199 = new S199(e);
		s199.t_200 = p0;
		s199.c_201 = p1;
		s199.L_202 = p2;
		s199.st_203 = p3;
		wants197204_44(s199);
		Object q214 = wants197214_51(s199);
		if (q214 != Rt.GO) return q214;
		return Rt.U;
	}
	static Object add215_44(S199 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object kind_218 = p0;
		Object x_219 = p1;
		if ((Rt.truthy(x_219) && Rt.truthy(rt.get(x_219, "p")))) {
			Rt.drop(rt.m_push(e.O_207, rt.spread(Rt.ob(H552, kind_218), x_219)));
		}
		return Rt.U;
	}
	static boolean need220_45(S199 e, Object p0) {
		final Rt rt = e.rt;
		final S27 u27 = e.up;
		final S3 u3 = e.up.up;
		Object t553 = Rt.U; Object t554 = Rt.U;
		Object kind_223 = p0;
		return (((!(Rt.truthy(rt.at(e.h_212, kind_223))) && Rt.le((Rt.truthy((t554 = rt.at((Rt.truthy((t553 = rt.at(rt.get(Q65_23(u27), "shy"), rt.get(e.t_200, "id")))) ? t553 : Rt.ob()), kind_223))) ? t554 : Rt.box(0)), e.Y_206)) && Rt.ge(rt.get(e.t_200, "wood"), Rt.add(rt.at(rt.at(u3.COST_10, kind_223), 0), Rt.box(5)))) && Rt.ge(rt.get(e.t_200, "stone"), Rt.add(rt.at(rt.at(u3.COST_10, kind_223), 1), Rt.box(3))));
	}
	static Object vote234_58(S27 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t555 = Rt.U; Object t556 = Rt.U;
		Object t_237 = p0;
		Object x_238 = p1;
		Object L_239 = p2;
		Object l_240 = lead81_24(e, t_237);
		Object w_241 = Rt.U;
		Object s_242 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last((t555 = rt.row(rt.at(u3.COST_10, rt.get(x_238, "kind")))), (w_241 = rt.at(t555, 0))), (s_242 = rt.at(t555, 1))), t555));
		double dear_243 = (((Rt.n(w_241) / Math.max(20.0, Rt.n(rt.get(t_237, "wood")))) + (Rt.n(s_242) / Math.max(20.0, Rt.n(rt.get(t_237, "stone"))))) * 0.5);
		double air_244 = ((Rt.n(Rt.add(rt.callM(e.k_28, "rnd"), rt.callM(e.k_28, "rnd"))) - 1.0) * 0.95);
		int y_245 = 0;
		int n_246 = 0;
		for (It i247 = rt.iter(L_239); i247.next(); ) {
			Object p_248 = i247.v;
			{
				if ((Rt.n(rt.call(e.age_39, p_248)) < 18.0)) {
					continue;
				}
				double v_250 = (((((((((Rt.n(rt.get(x_238, "n")) * 0.8) - 0.22) + air_244) - (dear_243 * 0.75)) + ((rt.nat(rt.get(p_248, "tr"), rt.at(u3.PULL_11, rt.get(x_238, "kind"))) - 0.5) * 0.7)) + ((Rt.truthy(l_240) && !Rt.same(l_240, p_248)) ? (Rt.n(rt.call(e.opin_46, p_248, rt.get(l_240, "id"))) / 260.0) : (Rt.truthy(l_240) ? 0.4 : 0.0))) + ((rt.get(t_237, "ap") == Rt.U) ? 0.0 : ((Rt.n(rt.get(t_237, "ap")) - 50.0) / 260.0))) + ((((Rt.n(rt.get(t_237, "hungry")) > 1.0) && !Rt.is(rt.get(x_238, "kind"), "store")) && !Rt.is(rt.get(x_238, "kind"), "dock")) ? (-0.5) : 0.0)) + ((Math.min(1.0, Rt.n(Rt.add(rt.callM(e.k_28, "rnd"), Rt.box((Rt.n(rt.callM(e.k_28, "rnd")) * 0.2))))) - 0.5) * 0.8));
				if ((v_250 > 0.0)) {
					Rt.drop((y_245++));
				} else {
					Rt.drop((n_246++));
				}
			}
		}
		return Rt.arr(Rt.box(y_245), Rt.box(n_246));
	}
	static Object ask251257_61(S253 e) {
		final Rt rt = e.rt;
		final S27 u27 = e.up;
		final S3 u3 = e.up.up;
		Object t557 = Rt.U; Object t558 = Rt.U; Object t559 = Rt.U; Object t560 = Rt.U; double t561 = 0; Object t563 = Rt.U; Object t564 = Rt.U; Object t566 = Rt.U; Object t567 = Rt.U; Object t568 = Rt.U;
		Object S_258 = rt.callM(u27.k_28, "S");
		Object q_259 = Q65_23(u27);
		Object Y_260 = rt.call(u27.year_38);
		Rt.drop(Rt.last(Rt.last(Rt.last((t557 = rt.row(vote234_58(u27, e.t_254, e.x_255, e.L_256))), (e.y_261 = rt.at(t557, 0))), (e.n_262 = rt.at(t557, 1))), t557));
		e.l_263 = lead81_24(u27, e.t_254);
		e.P_264 = (Rt.truthy(e.l_263) ? Rt.arr(rt.get(e.l_263, "id")) : Rt.arr());
		e.what_265 = (Rt.is(rt.get(e.x_255, "kind"), "statue") ? Rt.cat("a statue of ", rt.get(rt.get(e.x_255, "who"), "n")) : rt.at(u3.NAME_9, rt.get(e.x_255, "kind")));
		if ((Rt.n(Rt.add(e.y_261, e.n_262)) < 5.0)) {
			return Rt.U;
		}
		if (Rt.le(e.y_261, e.n_262)) {
			{
				Rt.drop(rt.put(rt.put(rt.get(q_259, "shy"), rt.get(e.t_254, "id"), (Rt.truthy((t559 = rt.at(rt.get(q_259, "shy"), rt.get(e.t_254, "id")))) ? t559 : Rt.ob())), rt.get(e.x_255, "kind"), Rt.add(Rt.add(Y_260, Rt.box(9)), rt.call(u27.ri_31, Rt.box(20)))));
				Rt.drop(Rt.last(rt.set(t560 = q_259, "no", Rt.box((t561 = Rt.n(rt.get(t560, "no"))) + 1)), t561));
				if (((rt.get(e.t_254, "ap") != Rt.U) && Rt.truthy(e.l_263))) {
					Rt.drop(rt.set(e.t_254, "ap", rt.call(u27.clamp_45, Rt.box((Rt.n(rt.get(e.t_254, "ap")) - 1.5)), Rt.box(0), Rt.box(100))));
				}
				if (Rt.truthy(rt.call(u27.cool_36, "voteno", Rt.box(7)))) {
					Rt.drop(rt.callN(u27.log_32, Rt.many(Rt.box((Rt.truthy(rt.call(u27.cool_36, "voteno2", Rt.box(45))) ? 2 : 1)), "vote", Rt.cat((Rt.same(e.y_261, e.n_262) ? Rt.cat("The vote in ", rt.get(e.t_254, "n"), " on building ", e.what_265, " was a tie, ", e.y_261, " each, so nothing happened.") : Rt.cat(rt.get(e.t_254, "n"), " voted ", e.n_262, " to ", e.y_261, " against building ", e.what_265, ".")), " ", rt.call(u27.say_37, Rt.cat("no", rt.get(e.x_255, "kind")), rt.at(u3.AGAINST_12, rt.get(e.x_255, "kind")))), rt.call(u27.at_33, e.t_254, Rt.ob(H562, "voteno", e.P_264, rt.get(e.x_255, "by"), rt.get(e.x_255, "w"))))));
				}
				return Rt.U;
			}
		}
		Object w_266 = Rt.U;
		Object s_267 = Rt.U;
		Object yr_268 = Rt.U;
		Rt.drop(Rt.last(Rt.last(Rt.last(Rt.last((t563 = rt.row(rt.at(u3.COST_10, rt.get(e.x_255, "kind")))), (w_266 = rt.at(t563, 0))), (s_267 = rt.at(t563, 1))), (yr_268 = rt.at(t563, 2))), t563));
		Object b_269 = Rt.ob(H565, rt.get(e.x_255, "kind"), rt.get(e.t_254, "id"), Y_260, Rt.add(Y_260, yr_268));
		Rt.drop(rt.set((t566 = e.t_254), "wood", Rt.box((Rt.n(rt.get(t566, "wood")) - Rt.n(w_266)))));
		Rt.drop(rt.set((t567 = e.t_254), "stone", Rt.box((Rt.n(rt.get(t567, "stone")) - Rt.n(s_267)))));
		if (Rt.is(rt.get(e.x_255, "kind"), "tavern")) {
			Rt.drop(rt.set(b_269, "nm", Rt.cat("the ", rt.call(u27.pick_30, rt.at(u3.TAV_13, 0)), " ", rt.call(u27.pick_30, rt.at(u3.TAV_13, 1)))));
		}
		if (Rt.is(rt.get(e.x_255, "kind"), "hall")) {
			Rt.drop(rt.set(b_269, "gov", rt.get(e.t_254, "gov")));
		}
		if (Rt.is(rt.get(e.x_255, "kind"), "store")) {
			Rt.drop(rt.set(b_269, "sv", Rt.box(0)));
		}
		if (Rt.is(rt.get(e.x_255, "kind"), "statue")) {
			{
				Rt.drop(rt.set(b_269, "who", rt.get(e.x_255, "who")));
				Rt.drop(rt.set(b_269, "nm", Rt.cat("the statue of ", rt.get(rt.get(e.x_255, "who"), "n"))));
			}
		}
		e.o_270 = rt.callM(u27.k_28, "build", rt.get(rt.get(e.x_255, "p"), "i"), b_269);
		if ((rt.get(rt.get(e.x_255, "p"), "r") != Rt.U)) {
			Rt.drop(rt.set(e.o_270, "r4", rt.get(rt.get(e.x_255, "p"), "r")));
		}
		if (Rt.is(rt.get(e.x_255, "kind"), "mine")) {
			{
				Rt.drop(rt.set(e.o_270, "vi", rt.get(rt.get(e.x_255, "p"), "vi")));
				Rt.drop(rt.set(e.o_270, "ore", rt.get(rt.get(e.x_255, "p"), "ore")));
			}
		}
		Rt.drop(rt.set(e.o_270, "why", rt.get(e.x_255, "why")));
		Rt.drop(rt.set(e.o_270, "v", Rt.arr(e.y_261, e.n_262)));
		e.first_271 = !(Rt.truthy(rt.at(rt.get(q_259, "n"), rt.get(e.x_255, "kind"))));
		Rt.drop(rt.put(rt.get(q_259, "n"), rt.get(e.x_255, "kind"), Rt.add((Rt.truthy((t568 = rt.at(rt.get(q_259, "n"), rt.get(e.x_255, "kind")))) ? t568 : Rt.box(0)), Rt.box(1))));
		e.how_272 = ((Rt.n(yr_268) > 1.0) ? Rt.cat("It will take ", rt.call(u27.yrs_40, yr_268), ".") : "");
		return Rt.GO;
	}
	static Object ask251273_65(S253 e) {
		final Rt rt = e.rt;
		final S27 u27 = e.up;
		Rt.drop(rt.set(e.o_270, "e", rt.get(rt.callN(u27.log_32, Rt.many(Rt.box(((e.first_271 || Rt.truthy(rt.call(u27.cool_36, Rt.cat("work", rt.get(e.x_255, "kind")), Rt.box(70)))) ? 2 : 1)), "build", (Rt.is(rt.get(e.x_255, "kind"), "statue") ? Rt.cat(rt.get(e.t_254, "n"), " voted ", e.y_261, " to ", e.n_262, " for ", e.what_265, ", ", rt.get(rt.get(e.x_255, "who"), "w"), ". ", rt.call(u27.say_37, "statue", Rt.arr("It looks nothing like them, and everybody has been very kind about it.", "The first one had too many fingers.", "It is facing the wrong way, which people say is just like them.", "Birds have been informed."))) : rt.m_trim(rt.call(u27.say_37, Rt.cat("yes", rt.get(e.x_255, "kind")), Rt.arr(Rt.cat(rt.get(e.x_255, "why"), " ", rt.get(e.t_254, "n"), " voted ", e.y_261, " to ", e.n_262, " to build ", e.what_265, ". ", e.how_272), Rt.cat(rt.get(e.t_254, "n"), " is going to have ", e.what_265, ". ", rt.get(e.x_255, "why"), " The vote was ", e.y_261, " to ", e.n_262, "."))))), rt.plus(rt.plus(rt.spread(Rt.ob(), rt.call(u27.at_33, e.t_254, Rt.ob(H562, (Rt.is(rt.get(e.x_255, "kind"), "statue") ? "statue" : "work"), (Rt.truthy(rt.get(e.x_255, "who")) ? rt.plus(rt.more(Rt.arr(), e.P_264), rt.get(rt.get(e.x_255, "who"), "id")) : e.P_264), rt.get(e.x_255, "by"), rt.get(e.x_255, "w")))), "x", Rt.box((Rt.n(rt.get(rt.get(e.x_255, "p"), "i")) % Rt.n(u27.W_43)))), "z", Rt.box((Rt.i32((Rt.n(rt.get(rt.get(e.x_255, "p"), "i")) / Rt.n(u27.W_43))) | 0))))), "id")));
		if ((Rt.truthy(e.l_263) && (rt.nlen(rt.get(e.l_263, "bio")) < 11.0))) {
			Rt.drop(rt.call(u27.life_35, e.l_263, Rt.cat("got ", rt.get(e.t_254, "n"), " to build ", e.what_265)));
		}
		return Rt.GO;
	}
	static Object ask251_60(S27 e, Object p0, Object p1, Object p2) {
		final Rt rt = e.rt;
		S253 s253 = new S253(e);
		s253.t_254 = p0;
		s253.x_255 = p1;
		s253.L_256 = p2;
		Object q257 = ask251257_61(s253);
		if (q257 != Rt.GO) return q257;
		ask251273_65(s253);
		return Rt.U;
	}
	static Object heroes277_70(S27 e) {
		final Rt rt = e.rt;
		Object t570 = Rt.U;
		Object S_280 = rt.callM(e.k_28, "S");
		Object o_281 = Rt.ob();
		Object Y_282 = rt.call(e.year_38);
		if ((Rt.n(rt.get(S_280, "nd")) < 20.0)) {
			return o_281;
		}
		{
			final Object o283 = rt.get(S_280, "dead");
			for (String i283 : rt.keysIn(o283)) {
				if (!rt.still(o283, i283)) continue;
				Object id_284 = i283;
				{
					Object d_286 = rt.at(rt.get(S_280, "dead"), id_284);
					if ((!(Rt.truthy(rt.get(d_286, "note"))) || !(Rt.truthy(rt.get(d_286, "bio"))))) {
						continue;
					}
					double y_287 = (Math.floor((Rt.n(rt.get(d_286, "d")) / 12.0)) + (double) (1));
					if ((((Rt.n(Y_282) - y_287) < 2.0) || ((Rt.n(Y_282) - y_287) > 45.0))) {
						continue;
					}
					int s_288 = (Rt.truthy(rt.callM(rt.pattern(R0, "first|made", ""), "test", rt.get(d_286, "note"))) ? 4 : (Rt.truthy(rt.callM(rt.pattern(R1, "founded", ""), "test", rt.get(d_286, "note"))) ? 3 : (Rt.truthy(rt.callM(rt.pattern(R2, "led|spoke", ""), "test", rt.get(d_286, "note"))) ? 2 : 1)));
					Object q_289 = (Rt.truthy((t570 = rt.get(Q65_23(e), "at"))) ? rt.at(rt.get(Q65_23(e), "at"), id_284) : t570);
					if (!(Rt.truthy(q_289))) {
						continue;
					}
					if ((!(Rt.truthy(rt.at(o_281, rt.at(q_289, 0)))) || ((double) (s_288) > Rt.n(rt.get(rt.at(o_281, rt.at(q_289, 0)), "s"))))) {
						Rt.drop(rt.put(o_281, rt.at(q_289, 0), Rt.ob(H571, Rt.box(Rt.n(id_284)), rt.get(d_286, "n"), rt.get(d_286, "note"), Rt.box(y_287), rt.at(q_289, 1), Rt.box(s_288), (Rt.truthy(rt.callM(rt.pattern(R3, "first|founded", ""), "test", rt.get(d_286, "note"))) ? "up" : ""), (((Rt.n(id_284) <= 2.0) || ((Rt.n(id_284) % 3.0) == 0)) ? "dark" : ""))));
					}
				}
			}
		}
		return o_281;
	}
	static Object load290_74(S27 e) {
		final Rt rt = e.rt;
		Object t572 = Rt.U; Object t573 = Rt.U; Object t574 = Rt.U; Object t575 = Rt.U; Object t576 = Rt.U;
		Rt.drop(Q65_23(e));
		Object q_293 = rt.get(rt.callM(e.k_28, "S"), "works");
		Rt.drop(rt.set(q_293, "shy", (Rt.truthy((t572 = rt.get(q_293, "shy"))) ? t572 : Rt.ob())));
		Rt.drop(rt.set(q_293, "g", (Rt.truthy((t573 = rt.get(q_293, "g"))) ? t573 : Rt.ob())));
		Rt.drop(rt.set(q_293, "n", (Rt.truthy((t574 = rt.get(q_293, "n"))) ? t574 : Rt.ob())));
		Rt.drop(rt.set(q_293, "no", (Rt.truthy((t575 = rt.get(q_293, "no"))) ? t575 : Rt.box(0))));
		Rt.drop(rt.set(q_293, "at", (Rt.truthy((t576 = rt.get(q_293, "at"))) ? t576 : Rt.ob())));
		return Rt.U;
	}
	static Object built294_75(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object b_297 = p0;
		Object t_298 = rt.at(rt.get(rt.callM(e.k_28, "S"), "towns"), rt.get(b_297, "t"));
		if (((!Rt.is(rt.get(b_297, "k"), "house") && !Rt.is(rt.get(b_297, "k"), "farm")) && Rt.truthy(t_298))) {
			Rt.drop(dress115_27(e, b_297, t_298));
		}
		return Rt.U;
	}
	static Object died299_76(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		boolean t577 = false; Object t578 = Rt.U; double t579 = 0; Object t580 = Rt.U; Object t581 = Rt.U; Object t582 = Rt.U;
		Object p_302 = p0;
		Object t_303 = p1;
		if (!(Rt.truthy(t_303))) {
			return Rt.U;
		}
		Object S_304 = rt.callM(e.k_28, "S");
		Object q_305 = Q65_23(e);
		Object y_306 = rt.call(e.year_38);
		Object g_307 = Rt.arr(rt.get(p_302, "n"), Rt.box((Math.floor((Rt.n(rt.get(p_302, "b")) / 12.0)) + (double) (1))), y_306);
		Object i_308 = rt.get(t_303, "gr");
		Object b_309 = ((t577 = (i_308 != Rt.U)) ? rt.at(rt.get(S_304, "bl"), i_308) : Rt.box(t577));
		if ((((Rt.truthy(b_309) && Rt.is(rt.get(b_309, "k"), "graves")) && Rt.same(rt.get(b_309, "t"), rt.get(t_303, "id"))) && !(Rt.truthy(rt.get(b_309, "ruin"))))) {
			{
				Rt.drop(rt.m_push(rt.get(b_309, "g"), g_307));
				if ((rt.nlen(rt.get(b_309, "g")) > 24.0)) {
					Rt.drop(rt.m_shift(rt.get(b_309, "g")));
				}
				Rt.drop(Rt.last(rt.set(t578 = S_304, "v", Rt.box((t579 = Rt.n(rt.get(t578, "v"))) + 1)), t579));
			}
		} else {
			{
				Object L_312 = rt.put(rt.get(q_305, "g"), rt.get(t_303, "id"), (Rt.truthy((t580 = rt.at(rt.get(q_305, "g"), rt.get(t_303, "id")))) ? t580 : Rt.arr()));
				Rt.drop(rt.m_push(L_312, g_307));
				if ((rt.nlen(L_312) > 12.0)) {
					Rt.drop(rt.m_shift(L_312));
				}
			}
		}
		if ((Rt.truthy(rt.get(p_302, "note")) && (Rt.n(rt.call(e.age_39, p_302)) > 15.0))) {
			{
				Rt.drop(rt.put(rt.get(q_305, "at"), rt.get(p_302, "id"), Rt.arr(rt.get(t_303, "id"), (Rt.truthy((t582 = (Rt.truthy((t581 = rt.get(p_302, "j"))) ? t581 : rt.get(p_302, "lj")))) ? t582 : ""))));
				Object ids_314 = rt.keys(rt.get(q_305, "at"));
				if ((rt.nlen(ids_314) > 90.0)) {
					Rt.drop(rt.del(rt.get(q_305, "at"), rt.at(ids_314, 0)));
				}
			}
		}
		return Rt.U;
	}
	static Object townEnd315_78(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object t_318 = p0;
		Object q_319 = Q65_23(e);
		Rt.drop(rt.del(rt.get(q_319, "shy"), rt.get(t_318, "id")));
		Rt.drop(rt.del(rt.get(q_319, "g"), rt.get(t_318, "id")));
		return Rt.U;
	}
	static Object year320323_80(S322 e) {
		final Rt rt = e.rt;
		final S27 u27 = e.up;
		final S3 u3 = e.up.up;
		Object t584 = Rt.U; Object t585 = Rt.U; Object t586 = Rt.U; Object t587 = Rt.U; Object t588 = Rt.U; double t589 = 0; Object t590 = Rt.U; double t591 = 0; Object t593 = Rt.U;
		e.S_324 = rt.callM(u27.k_28, "S");
		e.q_325 = Q65_23(u27);
		e.Y_326 = rt.call(u27.year_38);
		Object by_327 = Rt.ob();
		e.c_328 = Rt.ob(H583, Rt.ob(), Rt.ob(), Rt.ob(), (Object) null);
		for (It i332 = rt.iter(rt.get(e.S_324, "people")); i332.next(); ) {
			Object p_333 = i332.v;
			if (!(Rt.truthy(rt.get(p_333, "gone")))) {
				Rt.drop(rt.m_push(rt.put(by_327, rt.get(p_333, "town"), (Rt.truthy((t584 = rt.at(by_327, rt.get(p_333, "town")))) ? t584 : Rt.arr())), p_333));
			}
		}
		e.live_329 = inTown85_24(u27, by_327);
		{
			final Object o334 = rt.get(e.S_324, "rt");
			for (String i334 : rt.keysIn(o334)) {
				if (!rt.still(o334, i334)) continue;
				Object r_335 = i334;
				if (!(Rt.truthy(rt.get(rt.at(rt.get(e.S_324, "rt"), r_335), "ban")))) {
					for (It i336 = rt.iter(rt.m_split(r_335, "|")); i336.next(); ) {
						Object z_337 = i336.v;
						Rt.drop(rt.put(rt.get(e.c_328, "routes"), z_337, Rt.add((Rt.truthy((t585 = rt.at(rt.get(e.c_328, "routes"), z_337))) ? t585 : Rt.box(0)), Rt.box(1))));
					}
				}
			}
		}
		Object bare_330 = Rt.arr();
		{
			final Object o338 = rt.get(e.S_324, "bl");
			for (String i338 : rt.keysIn(o338)) {
				if (!rt.still(o338, i338)) continue;
				Object i_339 = i338;
				{
					Object b_341 = rt.at(rt.get(e.S_324, "bl"), i_339);
					if ((Rt.is(rt.get(b_341, "k"), "house") || Rt.truthy(rt.get(b_341, "ruin")))) {
						continue;
					}
					Object h_342 = rt.put(rt.get(e.c_328, "have"), rt.get(b_341, "t"), (Rt.truthy((t586 = rt.at(rt.get(e.c_328, "have"), rt.get(b_341, "t")))) ? t586 : Rt.ob()));
					Rt.drop(rt.put(h_342, rt.get(b_341, "k"), Rt.add((Rt.truthy((t587 = rt.at(h_342, rt.get(b_341, "k")))) ? t587 : Rt.box(0)), Rt.box(1))));
					if (((rt.get(b_341, "st") == Rt.U) && !Rt.is(rt.get(b_341, "k"), "farm"))) {
						Rt.drop(rt.m_push(bare_330, b_341));
					}
					if ((((Rt.is(rt.get(b_341, "k"), "mine") && (rt.get(b_341, "left") == Rt.U)) && (rt.get(b_341, "vi") != Rt.U)) && spent186_38(u27, rt.get(b_341, "vi")))) {
						{
							Rt.drop(rt.set(b_341, "left", Rt.box(0)));
							Rt.drop(Rt.last(rt.set(t588 = e.S_324, "v", Rt.box((t589 = Rt.n(rt.get(t588, "v"))) + 1)), t589));
						}
					}
					if ((rt.get(b_341, "done") != Rt.U)) {
						{
							if (Rt.gt(rt.get(b_341, "done"), e.Y_326)) {
								Rt.drop(rt.nput(rt.get(e.c_328, "busy"), rt.get(b_341, "t"), (double) (1)));
							} else {
								if ((Rt.same(rt.get(b_341, "done"), e.Y_326) && Rt.truthy(rt.at(u27.DONE_61, rt.get(b_341, "k"))))) {
									{
										Object t_346 = rt.at(rt.get(e.S_324, "towns"), rt.get(b_341, "t"));
										Rt.drop(Rt.last(rt.set(t590 = e.S_324, "v", Rt.box((t591 = Rt.n(rt.get(t590, "v"))) + 1)), t591));
										if ((Rt.truthy(t_346) && !(Rt.truthy(rt.get(t_346, "end"))))) {
											{
												Object n_348 = (Rt.truthy(rt.get(b_341, "nm")) ? Rt.cat(rt.get(b_341, "nm"), ", its tavern") : rt.m_replace(rt.at(u3.NAME_9, rt.get(b_341, "k")), rt.pattern(R4, "^an? ", ""), "its "));
												Rt.drop(rt.callN(u27.log_32, Rt.many(Rt.box(1), "build", Rt.cat(rt.get(t_346, "n"), " finished ", n_348, ". ", rt.call(u27.say_37, Rt.cat("done", rt.get(b_341, "k")), rt.at(u27.DONE_61, rt.get(b_341, "k")))), rt.plus(rt.plus(rt.spread(Rt.ob(), rt.call(u27.at_33, t_346, Rt.ob(H592, "worked", known73_24(u27, Rt.arr(rt.get(b_341, "e")))))), "x", Rt.box((Rt.n(i_339) % Rt.n(u27.W_43)))), "z", Rt.box((Rt.i32((Rt.n(i_339) / Rt.n(u27.W_43))) | 0))))));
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
		for (It i349 = rt.iter(rt.get(e.S_324, "tl")); i349.next(); ) {
			Object t_350 = i349.v;
			{
				Object L_352 = rt.call(e.live_329, t_350);
				if (!(Rt.truthy(rt.len(L_352)))) {
					continue;
				}
				if ((!(Rt.truthy(rt.get(t_350, "wst"))) || ((Rt.n(e.Y_326) % 15.0) == (Rt.n(rt.get(t_350, "id")) % 15.0)))) {
					Rt.drop(rt.set(t_350, "wst", (Rt.truthy((t593 = styleOf14_13(u3, rt.plus(rt.spread(Rt.ob(), taste93_25(u27, t_350, L_352)), "seed", rt.get(t_350, "u"))))) ? t593 : rt.get(t_350, "wst"))));
				}
			}
		}
		for (It i353 = rt.iter(bare_330); i353.next(); ) {
			Object b_354 = i353.v;
			if (Rt.truthy(rt.at(rt.get(e.S_324, "towns"), rt.get(b_354, "t")))) {
				Rt.drop(dress115_27(u27, b_354, rt.at(rt.get(e.S_324, "towns"), rt.get(b_354, "t"))));
			}
		}
		Rt.drop(rt.set(e.c_328, "hero", (((Rt.n(e.Y_326) % 3.0) == 0) ? heroes277_70(u27) : Rt.ob())));
		return Rt.GO;
	}
	static Object year320331_87(S322 e) {
		final Rt rt = e.rt;
		final S27 u27 = e.up;
		Object t594 = Rt.U; Object t595 = Rt.U; Object t596 = Rt.U; double t597 = 0; Object t598 = Rt.U; Object t600 = Rt.U;
		for (It i355 = rt.iter(rt.get(e.S_324, "tl")); i355.next(); ) {
			Object t_356 = i355.v;
			{
				Object L_358 = rt.call(e.live_329, t_356);
				if ((!(Rt.truthy(rt.len(L_358))) || ((Rt.n(e.Y_326) - Rt.n(rt.get(t_356, "y0"))) < 5.0))) {
					continue;
				}
				Rt.drop(rt.call(u27.seedAt_41, rt.get(t_356, "u"), rt.get(e.S_324, "m"), Rt.box(601)));
				Object h_359 = (Rt.truthy((t594 = rt.at(rt.get(e.c_328, "have"), rt.get(t_356, "id")))) ? t594 : Rt.ob());
				if (Rt.truthy(rt.get(h_359, "store"))) {
					for (It i365 = rt.iter(rt.callM(u27.k_28, "built", t_356)); i365.next(); ) {
						Object i_366 = i365.v;
						{
							Object b_368 = rt.at(rt.get(e.S_324, "bl"), i_366);
							if (((Rt.truthy(b_368) && Rt.is(rt.get(b_368, "k"), "store")) && Rt.le(rt.get(b_368, "done"), e.Y_326))) {
								{
									double room_370 = ((Rt.n(rt.get(t_356, "pop")) * 0.35) - Rt.nOr(rt.get(b_368, "sv"), 0.0));
									if (((!(Rt.truthy(rt.get(t_356, "hungry"))) && (Rt.n(rt.get(t_356, "food")) > (Rt.n(rt.get(t_356, "pop")) * 1.1))) && (room_370 > 0.0))) {
										{
											double n_372 = Math.min(room_370, (Rt.n(rt.get(t_356, "pop")) * 0.08));
											Rt.drop(rt.set((t595 = t_356), "food", Rt.box((Rt.n(rt.get(t595, "food")) - n_372))));
											Rt.drop(rt.set(b_368, "sv", Rt.box((Num.round((Rt.n(Rt.add(rt.get(b_368, "sv"), Rt.box(n_372))) * 10.0)) / 10.0))));
										}
									}
								}
							}
						}
					}
				}
				if ((Rt.truthy(rt.get(h_359, "school")) && Rt.truthy(rt.call(u27.has_29, Rt.box(0.3))))) {
					{
						Object s_374 = rt.call(u27.pick_30, L_358);
						if (((((Rt.n(rt.call(u27.age_39, s_374)) > 7.0) && (Rt.n(rt.call(u27.age_39, s_374)) < 20.0)) && Rt.lt(rt.get(s_374, "k"), rt.get(t_356, "tool"))) && (Rt.n(rt.get(s_374, "k")) < 3.0))) {
							Rt.drop(Rt.last(rt.set(t596 = s_374, "k", Rt.box((t597 = Rt.n(rt.get(t596, "k"))) + 1)), t597));
						}
					}
				}
				if (Rt.truthy(rt.get(h_359, "tavern"))) {
					{
						int n_376 = 0;
						for (; ((double) (n_376) < 2.0); Rt.drop((n_376++))) {
							{
								Object a_378 = rt.call(u27.pick_30, L_358);
								Object b_379 = rt.call(u27.pick_30, L_358);
								if (((!Rt.same(a_378, b_379) && (Rt.n(rt.call(u27.age_39, a_378)) > 16.0)) && (Rt.n(rt.call(u27.age_39, b_379)) > 16.0))) {
									{
										Rt.drop(rt.callM(u27.k_28, "like", a_378, b_379, Rt.box(5)));
										Rt.drop(rt.callM(u27.k_28, "like", b_379, a_378, Rt.box(5)));
									}
								}
							}
						}
					}
				}
				Object names_360 = (Rt.truthy((t598 = rt.at(rt.get(e.q_325, "g"), rt.get(t_356, "id")))) ? t598 : Rt.arr());
				if ((((!(Rt.truthy(rt.get(h_359, "graves"))) && (rt.nlen(names_360) > 5.0)) && (Rt.n(rt.get(t_356, "pop")) > 9.0)) && (Rt.n(rt.get(t_356, "wood")) > 3.0))) {
					{
						Object i_382 = quiet480_106(u27, t_356);
						if ((Rt.n(i_382) >= 0.0)) {
							{
								Object b_384 = rt.callM(u27.k_28, "build", i_382, Rt.ob(H599, "graves", rt.get(t_356, "id"), e.Y_326, (Rt.truthy((t600 = rt.get(t_356, "f"))) ? t600 : Rt.box(0)), names_360));
								Rt.drop(rt.del(rt.get(e.q_325, "g"), rt.get(t_356, "id")));
								Rt.drop(rt.set(t_356, "gr", i_382));
								Rt.drop(rt.set(b_384, "why", "There were enough of them by then to need a place of their own."));
								if (Rt.truthy(rt.call(u27.cool_36, "graves", Rt.box(12)))) {
									Rt.drop(rt.set(b_384, "e", rt.get(rt.callN(u27.log_32, Rt.many(Rt.box(1), "town", Rt.cat(rt.get(t_356, "n"), " fenced off a quiet corner for its dead. ", rt.call(u27.say_37, "graves", Rt.arr("The names are spelled the way they would have wanted, mostly.", Rt.cat(rt.at(rt.at(names_360, 0), 0), " went first, as usual."), "It has the best view in town, which people have pointed out."))), rt.plus(rt.plus(rt.spread(Rt.ob(), rt.call(u27.at_33, t_356, Rt.ob(H601, "graves", Rt.cat(rt.len(names_360), " names to keep")))), "x", Rt.box((Rt.n(i_382) % Rt.n(u27.W_43)))), "z", Rt.box((Rt.i32((Rt.n(i_382) / Rt.n(u27.W_43))) | 0))))), "id")));
								}
							}
						}
					}
				}
				if (((Rt.truthy(rt.at(rt.get(e.c_328, "busy"), rt.get(t_356, "id"))) || (Rt.n(rt.get(t_356, "pop")) < 14.0)) || ((Rt.n(rt.get(t_356, "hungry")) > 2.0) && !(Rt.truthy(rt.len(rt.call(u27.because_34, t_356, "hungry"))))))) {
					continue;
				}
				double talk_361 = (0.2 + (Rt.is(rt.get(t_356, "gov"), "vote") ? 0.05 : 0.0));
				if (!(Rt.truthy(rt.call(u27.has_29, Rt.box(talk_361))))) {
					continue;
				}
				Object O_362 = wants197_43(u27, t_356, e.c_328, L_358, sites125_31(u27, t_356));
				if (!(Rt.truthy(rt.len(O_362)))) {
					continue;
				}
				Object w_363 = Rt.box(0);
				for (It i385 = rt.iter(O_362); i385.next(); ) {
					Object x_386 = i385.v;
					Rt.drop((w_363 = Rt.add(w_363, rt.get(x_386, "n"))));
				}
				Rt.drop((w_363 = Rt.box((Rt.n(w_363) * Rt.n(rt.callM(u27.k_28, "rnd"))))));
				Object x_364 = rt.at(O_362, 0);
				for (It i387 = rt.iter(O_362); i387.next(); ) {
					Object z_388 = i387.v;
					{
						Rt.drop((w_363 = Rt.box((Rt.n(w_363) - Rt.n(rt.get(z_388, "n"))))));
						if ((Rt.n(w_363) <= 0.0)) {
							{
								x_364 = z_388;
								break;
							}
						}
					}
				}
				if (Rt.truthy(rt.call(u27.has_29, Rt.box((0.25 + (Rt.n(rt.get(x_364, "n")) * 0.6)))))) {
					Rt.drop(ask251_60(u27, t_356, x_364, L_358));
				}
			}
		}
		return Rt.GO;
	}
	static Object year320_79(S27 e) {
		final Rt rt = e.rt;
		S322 s322 = new S322(e);
		year320323_80(s322);
		year320331_87(s322);
		return Rt.U;
	}
	static Object month391_96(S27 e) {
		final Rt rt = e.rt;
		Object t602 = Rt.U;
		Object S_394 = rt.callM(e.k_28, "S");
		if (Rt.truthy((Rt.n(rt.get(S_394, "m")) % 3.0))) {
			return Rt.U;
		}
		for (It i395 = rt.iter(rt.get(S_394, "tl")); i395.next(); ) {
			Object t_396 = i395.v;
			if ((Rt.n(rt.get(t_396, "hungry")) > 0.0)) {
				for (It i397 = rt.iter(rt.callM(e.k_28, "built", t_396)); i397.next(); ) {
					Object i_398 = i397.v;
					{
						Object b_400 = rt.at(rt.get(S_394, "bl"), i_398);
						if (((Rt.truthy(b_400) && Rt.is(rt.get(b_400, "k"), "store")) && (Rt.n(rt.get(b_400, "sv")) > 1.0))) {
							{
								double n_402 = Math.min(Rt.n(rt.get(b_400, "sv")), (Rt.n(rt.get(t_396, "pop")) * 0.12));
								Rt.drop(rt.set(b_400, "sv", Rt.box((Num.round(((Rt.n(rt.get(b_400, "sv")) - n_402) * 10.0)) / 10.0))));
								Rt.drop(rt.set((t602 = t_396), "food", Rt.add(rt.get(t602, "food"), Rt.box(n_402))));
								if (Rt.truthy(rt.call(e.cool_36, "opened", Rt.box(25)))) {
									Rt.drop(rt.callN(e.log_32, Rt.many(Rt.box(1), "town", Rt.cat(rt.get(t_396, "n"), " ran short and opened the storehouse. ", rt.call(e.say_37, "opened", Rt.arr("Everybody got a turnip.", "It turns out four people do have the key.", "It was agreed that voting for it had been a good idea all along."))), rt.call(e.at_33, t_396, Rt.ob(H603, "opened", known73_24(e, Rt.arr(rt.get(b_400, "e"))), Rt.cat(Rt.str(Num.round(n_402)), " meals from the shelves"))))));
								}
								break;
							}
						}
					}
				}
			}
		}
		return Rt.U;
	}
	static double crop403_99(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t604 = Rt.U;
		Object v_406 = p0;
		Object t_407 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t604 = p1), (t_407 = rt.get(t604, "t"))), t604));
		Object h_408 = hasNow469_105(e, t_407);
		return ((Rt.n(v_406) * ((Rt.truthy(rt.get(h_408, "mill")) || Rt.truthy(rt.get(h_408, "watermill"))) ? 1.025 : 1.0)) * (Rt.truthy(rt.get(h_408, "dock")) ? 1.02 : 1.0));
	}
	static Object stone409_99(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t605 = Rt.U;
		Object v_412 = p0;
		Object t_413 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t605 = p1), (t_413 = rt.get(t605, "t"))), t605));
		return (Rt.truthy(rt.get(hasNow469_105(e, t_413), "mine")) ? Rt.box((Rt.n(v_412) * 1.05)) : v_412);
	}
	static Object approval414_99(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t606 = Rt.U;
		Object v_417 = p0;
		Object t_418 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t606 = p1), (t_418 = rt.get(t606, "t"))), t606));
		Object h_419 = hasNow469_105(e, t_418);
		return Rt.add(Rt.add(v_417, Rt.box((Rt.truthy(rt.get(h_419, "hall")) ? 0.35 : 0.0))), Rt.box((Rt.truthy(rt.get(h_419, "tavern")) ? 0.25 : 0.0)));
	}
	static double discover420_99(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t607 = Rt.U;
		Object v_423 = p0;
		Object t_424 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t607 = p1), (t_424 = rt.get(t607, "t"))), t607));
		Object h_425 = hasNow469_105(e, t_424);
		return ((Rt.n(v_423) * (Rt.truthy(rt.get(h_425, "school")) ? 1.06 : 1.0)) * (Rt.truthy(rt.get(h_425, "light")) ? 1.02 : 1.0));
	}
	static Object loyalty426_99(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object t608 = Rt.U;
		Object why_429 = p0;
		Object t_430 = Rt.U;
		Rt.drop(Rt.last(Rt.last((t608 = p1), (t_430 = rt.get(t608, "t"))), t608));
		if (Rt.truthy(rt.get(hasNow469_105(e, t_430), "light"))) {
			Rt.drop(rt.set(why_429, "a light to steer home by", Rt.box(0.4)));
		}
		return why_429;
	}
	static Object town431_101(S27 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up;
		Object t609 = Rt.U; Object t610 = Rt.U;
		S433 s433 = new S433(e);
		Object t_434 = p0;
		Object S_435 = rt.callM(e.k_28, "S");
		s433.Y_436 = rt.call(e.year_38);
		Object have_437 = Rt.arr();
		Object soon_438 = Rt.arr();
		{
			final Object o441 = rt.get(S_435, "bl");
			for (String i441 : rt.keysIn(o441)) {
				if (!rt.still(o441, i441)) continue;
				Object i_442 = i441;
				{
					Object b_444 = rt.at(rt.get(S_435, "bl"), i_442);
					if ((!Rt.same(rt.get(b_444, "t"), rt.get(t_434, "id")) || !(rt.m_includes(u3.OURS_8, rt.get(b_444, "k"))))) {
						continue;
					}
					Object n_445 = (Rt.truthy((t609 = rt.get(b_444, "nm"))) ? t609 : rt.at(u3.NAME_9, rt.get(b_444, "k")));
					if ((Rt.gt(rt.get(b_444, "done"), s433.Y_436) && !(Rt.truthy(rt.get(b_444, "ruin"))))) {
						Rt.drop(rt.m_push(soon_438, Rt.cat(n_445, ", finished in year ", rt.get(b_444, "done"))));
					} else {
						Rt.drop(rt.m_push(have_437, n_445));
					}
				}
			}
		}
		Object R_439 = Rt.arr();
		if (Rt.truthy(rt.len(have_437))) {
			Rt.drop(rt.m_push(R_439, Rt.arr("Built together", rt.m_join(have_437, ", "))));
		}
		if (Rt.truthy(rt.len(soon_438))) {
			Rt.drop(rt.m_push(R_439, Rt.arr("Being built", rt.m_join(soon_438, ", "))));
		}
		Object no_440 = rt.m_map(rt.m_filter(rt.entries((Rt.truthy((t610 = rt.at(rt.get(Q65_23(e), "shy"), rt.get(t_434, "id")))) ? t610 : Rt.ob())), new Fn(s433, "anonymous", 1, (f, n, a, b, c, r) -> Rt.box(anonymous446_101((S433) f, a)))), new Fn(s433, "anonymous", 1, (f, n, a, b, c, r) -> anonymous450_101((S433) f, a)));
		if (Rt.truthy(rt.len(no_440))) {
			Rt.drop(rt.m_push(R_439, Rt.arr("Voted down", rt.m_join(no_440, ", "))));
		}
		return R_439;
	}
	static boolean anonymous446_101(S433 e, Object p0) {
		final Rt rt = e.rt;
		Object e_449 = p0;
		return Rt.gt(rt.at(e_449, 1), e.Y_436);
	}
	static Object anonymous450_101(S433 e, Object p0) {
		final Rt rt = e.rt;
		final S3 u3 = e.up.up;
		Object e_453 = p0;
		return rt.at(u3.NAME_9, rt.at(e_453, 0));
	}
	static Object world454_102(S27 e) {
		final Rt rt = e.rt;
		Object q_457 = Q65_23(e);
		Object n_458 = rt.m_reduce(rt.values(rt.get(q_457, "n")), new Fn(e, "anonymous", 2, (f, n, a, b, c, r) -> anonymous459_102((S27) f, a, b)), Rt.box(0));
		return (Rt.truthy(n_458) ? Rt.arr(Rt.arr("Built by vote", Rt.cat(n_458, ", and ", rt.get(q_457, "no"), " voted down"))) : Rt.arr());
	}
	static Object anonymous459_102(S27 e, Object p0, Object p1) {
		final Rt rt = e.rt;
		Object a_462 = p0;
		Object b_463 = p1;
		return Rt.add(a_462, b_463);
	}
	static Object site464_103(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object i_467 = p0;
		Object b_468 = rt.at(rt.get(rt.callM(e.k_28, "S"), "bl"), i_467);
		return (Rt.truthy(b_468) ? Rt.ob(H611, rt.get(b_468, "st"), rt.get(b_468, "q")) : (Object) null);
	}
	static Object hasNow469_105(S27 e, Object p0) {
		final Rt rt = e.rt;
		Object t_472 = p0;
		Object S_473 = rt.callM(e.k_28, "S");
		Object Y_474 = rt.call(e.year_38);
		Object o_475 = Rt.ob();
		for (It i476 = rt.iter(rt.callM(e.k_28, "built", t_472)); i476.next(); ) {
			Object i_477 = i476.v;
			{
				Object b_479 = rt.at(rt.get(S_473, "bl"), i_477);
				if (((Rt.truthy(b_479) && (rt.get(b_479, "done") != Rt.U)) && Rt.le(rt.get(b_479, "done"), Y_474))) {
					Rt.drop(rt.nput(o_475, rt.get(b_479, "k"), (double) (1)));
				}
			}
		}
		return o_475;
	}
	static Object quiet480_106(S27 e, Object p0) {
		final Rt rt = e.rt;
		S482 s482 = new S482(e);
		Object t_483 = p0;
		s482.S_484 = rt.callM(e.k_28, "S");
		Object own_485 = rt.callM(e.k_28, "own");
		Object sh_486 = rt.m_find(rt.callM(e.k_28, "built", t_483), new Fn(s482, "anonymous", 1, (f, n, a, b, c, r) -> anonymous491_107((S482) f, a)));
		Object sx_487 = ((sh_486 == Rt.U) ? rt.get(t_483, "x") : Rt.box((Rt.n(sh_486) % Rt.n(e.W_43))));
		Object sy_488 = ((sh_486 == Rt.U) ? rt.get(t_483, "y") : Rt.box((Rt.i32((Rt.n(sh_486) / Rt.n(e.W_43))) | 0)));
		Object best_489 = Rt.box((-1));
		Object bs_490 = Rt.box(1000000000);
		{
			int b_496 = (-6);
			for (; ((double) (b_496) <= 6.0); Rt.drop((b_496++))) {
				{
					int a_498 = (-6);
					for (; ((double) (a_498) <= 6.0); Rt.drop((a_498++))) {
						{
							Object x_500 = Rt.add(rt.get(t_483, "x"), Rt.box(a_498));
							Object y_501 = Rt.add(rt.get(t_483, "y"), Rt.box(b_496));
							if (((((Rt.n(x_500) < 1.0) || (Rt.n(y_501) < 1.0)) || (Rt.n(x_500) >= (Rt.n(e.W_43) - 1.0))) || (Rt.n(y_501) >= (Rt.n(e.H_44) - 1.0)))) {
								continue;
							}
							Object i_502 = Rt.add(x_500, Rt.box((Rt.n(y_501) * Rt.n(e.W_43))));
							double d_503 = Num.hypot((double) (a_498), (double) (b_496));
							if ((((!Rt.same(rt.at(own_485, i_502), rt.get(t_483, "id")) || (d_503 < 2.5)) || !(Rt.truthy(rt.callM(e.k_28, "buildable", i_502)))) || !(Rt.truthy(free120_28(e, i_502))))) {
								continue;
							}
							Object s_504 = Rt.add(Rt.box((Math.abs((d_503 - 4.0)) + (Num.hypot((Rt.n(x_500) - Rt.n(sx_487)), (Rt.n(y_501) - Rt.n(sy_488))) * 0.4))), rt.callM(e.k_28, "rnd"));
							if (Rt.lt(s_504, bs_490)) {
								{
									bs_490 = s_504;
									best_489 = i_502;
								}
							}
						}
					}
				}
			}
		}
		return best_489;
	}
	static Object anonymous491_107(S482 e, Object p0) {
		final Rt rt = e.rt;
		Object t612 = Rt.U;
		Object i_494 = p0;
		return (Rt.truthy((t612 = rt.at(rt.get(e.S_484, "bl"), i_494))) ? Rt.box((Rt.is(rt.get(rt.at(rt.get(e.S_484, "bl"), i_494), "k"), "shrine") || Rt.is(rt.get(rt.at(rt.get(e.S_484, "bl"), i_494), "k"), "temple"))) : t612);
	}
}
