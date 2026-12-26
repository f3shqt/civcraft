/* society.js: plots against leaders, towns known for something, two versions of history, gossip that changes.
   What it stores (all plain JSON, every list capped):
     t.plot   {by, vs, bn, vn, step 0..5, allies [person ids], y, e last event id, why}   at most one per town, three in the world; t.pc = year the last one ended
     t.ks     {g, n} the good a town is working towards being known for, and for how many years so far
     t.known  {good, y, e, n 0..20}   n runs down when the town can't keep it up
     t.craze  {k 'wood'|'stone', y, end, e}   t.worry {y, end, e}   t.sup {s, y, e}   what a rumour left behind
     S.society.plots    finished plots, newest last (10): {t, by, vs, bn, vn, y, end, how, e}   how: 'done' 'found' 'moot' 'gone' 'peace'
     S.society.needs    (36): {t buyer town, on seller town, g good, y, e}
     S.society.tales    (16): {e, y, k 'fight'|'split'|'cooled', a, b clan ids, v, textA, textB, size 1..7, z year last told, last event id}
     S.society.rumours  (12): {id, e original event, ty, k, o origin town, at town, y0, y, hop, seen [town ids], s slots, l steps, t0 first text, t text now, sub person id, c clan id, le last event id, path [[year, town id, text]]}
     S.society.legends  (8): rumours that have finished travelling: {e, o, y0, y, hop, t0, t, path}
   No new buildings. Map marks the UI may like: t.known.good as a small sign by the well; a rumour's path as a dotted line. */
{ const Sim = typeof module !== 'undefined' ? require('./sim.js') : window.Sim;
const KNOWN = { // n: name in a sentence, sign: how the town is described, raw: stock it comes from, from: what the craft is made of
  wood: { n: 'timber', raw: 1, few: 14 }, stone: { n: 'stone', raw: 1, few: 14 }, iron: { n: 'iron', raw: 1, few: 6 }, diamond: { n: 'diamonds', raw: 1, few: 2 }, food: { n: 'grain', raw: 1, few: 0 },
  bells: { n: 'bells', from: 'iron' }, cheese: { n: 'cheese', from: 'food' }, boats: { n: 'boats', from: 'wood' }, beds: { n: 'beds', from: 'wood' }, song: { n: 'singing' } };
const KK = Object.keys(KNOWN);
const GOATS = ['one goat', 'two goats', 'five goats', 'twelve goats', 'forty goats', 'two hundred goats', 'more goats than there was grass'];
const FOLK = ['three of them', 'nine of them', 'thirty of them', 'eighty of them', 'two hundred of them', 'a thousand of them', 'so many of them that the hill sank'];
const SKY = ['a bit damp', 'raining', 'raining sideways', 'blowing a gale', 'hailing stones the size of hens', 'so cold that words froze', 'dark for a month'];
const WAIT = ['an hour', 'a day', 'three days', 'a fortnight', 'a whole winter', 'seven years', 'so long that the bread turned to stone'];
const at7 = (a, s) => a[Math.max(0, Math.min(6, s - 1))];
// Each pair: how a tells it, how b tells it. For a fight, a won. For a split, a was left and b did the leaving. s is how much the story has grown.
const TALES = {
  fight: [
    s => [`We only went to straighten the fence. There were ${at7(FOLK, s)} waiting behind it, and it was ${at7(SKY, s)}.`, `We were mending the fence, as good neighbours do, when ${at7(FOLK, s + 1)} came over the hill. It was ${at7(SKY, s)}.`],
    s => [`They took ${at7(GOATS, s)} from us. We asked for them back politely, and waited ${at7(WAIT, s)} for an answer.`, `We found ${at7(GOATS, s)} wandering about and fed them for ${at7(WAIT, s)}. This was called stealing.`],
    s => [`The border had always been at the stream. We stood there for ${at7(WAIT, s)} to show them, while it was ${at7(SKY, s + 1)}.`, `The border had always been at the big rock. We had gone to polish it when we met ${at7(FOLK, s)}.`]],
  split: [
    s => [`We packed them a lunch and waved. They took ${at7(GOATS, s)} that nobody had offered.`, `We left with ${at7(GOATS, s)}, all of them ours, and nobody came to the gate. It was ${at7(SKY, s)}.`],
    s => [`They had only to ask. We kept the meeting open for ${at7(WAIT, s)}, and they talked through all of it.`, `We asked nicely for ${at7(WAIT, s + 1)}. When we finally left, there were ${at7(FOLK, s)} at the gate, checking our bags for spoons.`],
    s => [`We held the door for them, although it was ${at7(SKY, s)}, and they never thanked us.`, `They held the door open until we went through it. It was ${at7(SKY, s + 1)}, and we had ${at7(GOATS, 1)} between us.`]],
  cooled: [
    s => [`We went to dinner as agreed and waited ${at7(WAIT, s)}. Nobody brought so much as a potato.`, `We cooked for ${at7(FOLK, s)} and waited ${at7(WAIT, s)}. Nobody came, and it was ${at7(SKY, s)}.`],
    s => [`We lent them ${at7(GOATS, s)} and never mentioned it again, except when asked.`, `We returned ${at7(GOATS, s)} in better condition than we got them, and it was ${at7(SKY, s)} at the time.`],
    s => [`We only asked how their well was. They did not speak to us for ${at7(WAIT, s)}.`, `They insulted our well in front of ${at7(FOLK, s)}. We said nothing for ${at7(WAIT, s)}, which was generous.`]] };
/* Rumours. txt has slots in {}, each slot can step along its own ladder when the story is passed on.
   c: what it can do on arrival. who and n and place are handled separately. */
const STORY = {
  ousted: { p: .3, c: 'who', txt: '{who} of {place} was {v}', v: ['thrown out as leader', 'chased out of town', 'chased out of town by geese', 'sold to a man with a boat', 'found living in a barrel'] },
  sacked: { p: .45, c: 'who', txt: '{who} of {place} lost a good job over {v}', v: ['a disagreement', 'sleeping at work', 'selling the tools', 'selling the roof', 'eating the evidence'] },
  plotfound: { p: .5, c: 'who', txt: '{who} of {place} was caught planning to {v}', v: ['replace the leader', 'steal the well', 'sell the town', 'move the sea', 'replace everybody with goats'] },
  fight: { p: .8, c: 'clan', txt: 'the {a} fought the {b} over {v}, {w}', v: ['their border', 'a hedge', 'a cheese', 'who invented bread', 'a very small goat'], w: ['once', 'for three days', 'all winter', 'for nine years', 'and are still at it underground'] },
  secede: { p: .4, c: 'clan', txt: '{place} left the {b} over {v}', v: ['a disagreement', 'a bowl of soup', 'one badly timed sneeze', 'how to say goat', 'a dream somebody had'] },
  cooled: { p: .4, c: 'clan', txt: 'the {a} and the {b} are no longer friends, because of {v}', v: ['one thing and another', 'an unreturned ladder', 'a remark about a hat', 'a stolen wedding cake', 'a duck that knew too much'] },
  plague: { p: .6, c: 'worry', txt: '{v} came to {place} and took {n} people', v: ['a sickness', 'a curse', 'a smell', 'a very angry fog', 'a singing fog'] },
  drought: { p: .2, c: 'worry', txt: 'it did not rain in {place} for {v}', v: ['a season', 'three years', 'thirty years', 'so long that the fish learned to walk'] },
  hungry: { p: .25, c: 'worry', txt: '{place} ran out of food and had to eat {v}', v: ['whatever was left', 'its boots', 'the good furniture', 'its own signposts', 'the town hall'] },
  abandon: { p: .5, c: 'sup', txt: '{place} was left empty {v}', v: ['and nobody lives there now', 'in a single night', 'because the well had started talking', 'and the houses walked off afterwards'] },
  star: { p: .35, c: 'sup', txt: 'a star fell near {place} and {v}', v: ['made a hole', 'set fire to a lake', 'apologised', 'hatched'] },
  creeper: { p: .06, c: 'sup', txt: '{who} of {place} met {v}', v: ['something green that hissed', 'a green bear', 'a hedge with opinions', 'a green king and all his army'] },
  temple: { p: .15, c: 'sup', txt: '{place} built a temple and {v}', v: ['people pray in it', 'the roof sings', 'nobody comes out the same height', 'it has moved two feet on its own'] },
  tool: { p: .12, c: 'stone', txt: 'people in {place} have {v}', v: ['better tools than before', 'an axe that never goes blunt', 'a spade that digs by itself', 'a hammer that does the accounts'] },
  gems: { p: .5, c: 'stone', txt: 'someone in {place} found diamonds {v}', v: ['down a very deep hole', 'with a spoon', 'inside a turnip', 'growing on a bush'] },
  wonder: { p: .7, c: 'stone', txt: '{place} has built something {v}', v: ['that people walk for days to see', 'taller than the clouds', 'that leans over at people it dislikes', 'that knows your name'] },
  known: { p: .5, c: 'wood', txt: 'the {g} of {place} {v}', v: ['is the talk of the road', 'cures a cough', 'made a miner cry', 'can be heard in the dark, thinking'] } };
const SK = Object.keys(STORY);
const SUPS = ['will dig on a Tuesday', 'whistles near water', 'counts goats out loud', 'sits with their back to a well', 'says the word green after dark', 'leaves a boot upside down', 'plants beetroot in a straight line', 'sleeps with the window open'];
const NUM = n => n < 6 ? n * 3 + 1 : n < 60 ? n * 4 : n < 900 ? n * 3 : n;

Sim.use('society', k => {
  const { rnd, ri, pick, has, seedAt, clamp, cap, year, age, yrs, say, cool, log, life, at, because, related, opin, like, relKey, rel, lead, title, install, election, change, sack, liked, work, omen, JOBS } = k;
  const D = () => k.S().society, T = id => k.S().towns[id], C = id => k.S().clans[id], who = id => k.idx().get(id);
  const find = id => { const L = k.S().log; for (let i = L.length - 1; i >= 0; i--) if (L[i].id === id) return L[i]; };
  const alive = ids => ids.filter(id => id && k.S().evy[id] !== undefined);
  const routes = t => { const S = k.S(), o = []; for (const q in S.rt) { const i = q.indexOf('|'), a = +q.slice(0, i), b = +q.slice(i + 1); if (!S.rt[q].ban && (a === t.id || b === t.id)) o.push([T(a === t.id ? b : a), S.rt[q]]); } return o; };
  const byTown = () => { const o = {}; for (const p of k.S().people) if (!p.gone) (o[p.town] = o[p.town] || []).push(p); return o; };
  const list = a => a.length < 2 ? a[0] || '' : a.slice(0, -1).join(', ') + ' and ' + a[a.length - 1];
  const upset = (t, n) => { if (t.ap !== undefined) t.ap = clamp(t.ap + n, 0, 100); };

  /* ---------- plots ---------- */
  function grievance(p, l, L) { // [how strong, why, the relative who got the job]
    if (p === l || p.tr.bold < .45 || related(l, p)) return null; const a = age(p); if (a < 20 || a > 64) return null; const o = opin(p, l.id), Y = year(); if (o > 0) return null;
    for (const [y, s] of p.bio) if (Y - y <= 7 && /^lost the job/.test(s)) return [40 - o, 'sacked', null, y];
    if (!p.j) for (const q of L) if (q.j && q.boss === l.id && q.jy < 6 && related(l, q) && p.tr[JOBS[q.j].t] > q.tr[JOBS[q.j].t] + .15) return [22 - o, 'passed', q];
    return o < -14 ? [12 - o, 'low'] : null;
  }
  function endPlot(t, how, e) { const P = D().plots, q = t.plot; P.push({ t: t.id, by: q.by, vs: q.vs, bn: q.bn, vn: q.vn, y: q.y, end: year(), how, e: e ? e.id : q.e }); if (P.length > 10) P.shift(); delete t.plot; t.pc = year(); }
  function startPlot(t, L) {
    const l = lead(t), Y = year(); if (!l || l.town !== t.id || t.gov === 'none' || L.length < 18 || Y - (t.pc === undefined ? -99 : t.pc) < 14 || Y - t.ly < 2) return false;
    let b = null, g = null; for (const p of L) { const q = grievance(p, l, L); if (q && (!g || q[0] + p.tr.bold * 25 > g[0] + b.tr.bold * 25)) { g = q; b = p; } }
    if (!b || g[0] < 26 || !has(.42)) return false;
    const cz = []; for (const id of because(t, 12, 'sacked', 'nepotism', 'leader', 'quarrel')) { const e = find(id); if (e && (e.P.includes(b.id) && e.P.includes(l.id) || g[2] && e.P.includes(g[2].id) && e.ty === 'nepotism')) cz.push(id); }
    const n = b.n, m = title(t) + l.n, o = opin(b, l.id);
    const s = g[1] === 'sacked' ? say('plot1', [`${n} of ${t.n} has not forgiven ${m} for the sacking, and has started inviting people round after dark.`, `${n} of ${t.n} lost a job and has decided that ${m} should be next.`])
      : g[1] === 'passed' ? say('plot2', [`${n} of ${t.n} wanted the job of ${JOBS[g[2].j].n}. It went to ${g[2].n}, a relative of ${m}, and ${n} has begun keeping a list.`, `${m} of ${t.n} made ${g[2].n} the ${JOBS[g[2].j].n}, being family. ${n} would have been better at it, and is telling people so, quietly.`])
      : say('plot3', [`${n} of ${t.n} cannot stand ${m}, and has started saying so in a lower voice than usual.`, `${n} of ${t.n} thinks ${m} should go, and has bought a lantern and a notebook.`, `${n} of ${t.n} has begun a small plot against ${m}. So far it is mostly sighing.`]);
    const e = log(1, 'gov', s, at(t, { ty: 'plot', P: [b.id, l.id], by: cz, w: g[1] === 'sacked' ? `sacked in year ${g[3]}, and bold` : g[1] === 'passed' ? `better suited to the work than ${g[2].n}, and bold` : `${n}'s opinion of ${l.n} was ${o}, on a scale from -100 to 100` }));
    t.plot = { by: b.id, vs: l.id, bn: n, vn: l.n, step: 0, allies: [], y: Y, e: e.id, why: g[1] }; life(b, `began to plot against ${l.n}`); return true;
  }
  function runPlot(t, L) {
    const q = t.plot, p = who(q.by), l = lead(t), Y = year(), n = q.bn, m = q.vn, o = (ty, ex) => at(t, { ty, P: [q.by, q.vs], by: [q.e], ...ex });
    if (!l || l.id !== q.vs) { const e = log(1, 'gov', say('moot', [`${m} no longer leads ${t.n}, so ${n} has put the plot back in the cupboard.`, `${n} spent ${yrs(Math.max(1, Y - q.y))} plotting against ${m} of ${t.n}, who has gone without any help from anyone.`]), o('plotoff', { by: [q.e, ...because(t, 4, 'ousted', 'leader', 'death').filter(id => { const f = find(id); return f && f.P.includes(q.vs); })] })); return endPlot(t, 'moot', e); }
    if (!p || p.town !== t.id) { const e = log(1, 'gov', p ? `${n} has moved away from ${t.n}, and the plot against ${title(t)}${m} went with the furniture.` : `The plot against ${title(t)}${m} of ${t.n} died with ${n}. Nobody else could read the notes.`, o('plotoff')); return endPlot(t, 'gone', e); }
    if (opin(p, l.id) > 22) { const e = log(1, 'gov', say('peace', [`${n} has given up plotting against ${title(t)}${m} of ${t.n}. They got talking about beetroot, and it turns out they agree.`, `${title(t)}${m} of ${t.n} helped ${n} mend a roof, not knowing about the plot. There is no plot now.`]), o('plotoff', { w: `${n}'s opinion of ${m} had risen to ${opin(p, l.id)}` })); return endPlot(t, 'peace', e); }
    q.allies = q.allies.filter(id => { const a = who(id); return a && a.town === t.id && opin(a, l.id) < 30; });
    if (has(.09 + q.allies.length * .01 + (work(t, 'guard') ? .02 : 0))) return caught(t, L, p, l);
    if (!has(.4 + q.allies.length * .1)) return;
    q.step++; if (q.step >= 5) return topple(t, L, p, l);
    let a = null, s = -999; if (q.allies.length < 4) for (const r of L) if (r !== p && r !== l && age(r) >= 18 && !q.allies.includes(r.id) && !related(l, r) && opin(r, l.id) < 5 && opin(r, p.id) > -15) { const v = opin(r, p.id) - opin(r, l.id) + (related(p, r) ? 15 : 0); if (v > s) { s = v; a = r; } }
    if (a) { q.allies.push(a.id); like(a, p, 8); like(p, a, 8); }
    const N = title(t) + m, line = a ? say('ally' + q.step, [
      [`${a.n} has joined ${n}'s plot against ${N} of ${t.n}, mainly for the company.`, `${n} told ${a.n} about the plan for ${N} of ${t.n}. ${a.n} asked if there would be snacks.`],
      [`${a.n} is in on the plot in ${t.n} now. They meet behind the hay and agree that ${N} must go.`, `${n} and ${a.n} have been seen in ${t.n} discussing turnips for two hours. It was not about turnips.`],
      [`${a.n} brought a second lantern to the plot against ${N} of ${t.n}, and a better handwriting.`, `The plot in ${t.n} has a password now. ${a.n} suggested it, and ${n} keeps forgetting it.`],
      [`${a.n} was the last to join. ${n} has everybody needed to be rid of ${N} of ${t.n}, and a date.`, `With ${a.n} on side, ${n} is only waiting for a dry evening. ${N} of ${t.n} has noticed nothing.`]][q.step - 1])
      : say('alone' + (q.step > 2), q.step > 2 ? [`${n} has written the speech that will finish ${N} of ${t.n}, and has practised it on a cow.`, `${n} has counted the people in ${t.n} who are tired of ${N}. It took both hands.`] : [`${n} has nobody to help with the plot against ${N} of ${t.n}, but is getting on with it.`, `${n} keeps a list of everything ${N} of ${t.n} has done wrong. It is on its second page.`]);
    const e = log(1, 'gov', line, o('plotstep', { P: a ? [q.by, a.id, q.vs] : [q.by, q.vs], w: `step ${q.step} of 5, with ${q.allies.length} ${q.allies.length === 1 ? 'ally' : 'allies'}` })); q.e = e.id;
  }
  function caught(t, L, p, l) {
    const q = t.plot, N = title(t) + l.n; let a = null, s = 5; for (const r of L) if (r !== p && r !== l && !q.allies.includes(r.id) && age(r) > 12 && opin(r, l.id) > s) { s = opin(r, l.id); a = r; }
    const job = p.j ? JOBS[p.j].n : ''; if (job) sack(p, t, `for plotting against ${l.n}`); else like(l, p, -45);
    const out = []; for (const id of q.allies) { const r = who(id); if (r && r.j && has(.5)) { sack(r, t, `for helping ${p.n}`); out.push(r.n); } }
    for (const r of L) if (r !== p && r !== l && !q.allies.includes(r.id) && age(r) > 15) like(r, p, opin(r, l.id) >= 0 ? -14 : 6);
    upset(t, 4); life(p, `was caught plotting against ${l.n}`); if (!p.note) p.note = `who plotted against ${l.n}`;
    const how = a ? say('found', [`${a.n} overheard the lot from behind a hedge.`, `${a.n} found the notes in a loaf of bread.`, `${a.n} had only come to borrow a ladder.`]) : say('found2', ['Somebody had left the plan on the table.', 'The password was written on the door.']);
    const cost = job ? `${p.n} is no longer the ${job}${out.length ? `, and ${list(out)} lost a job too` : ''}.` : out.length ? `${list(out)} lost ${out.length > 1 ? 'their jobs' : 'a job'} over it.` : `People have stopped saving ${p.n} a seat.`;
    const e = log(cool('plotfound', 14) ? 2 : 1, 'gov', `The plot against ${N} of ${t.n} came out. ${how} ${cost}`, at(t, { ty: 'plotfound', P: [p.id, l.id, ...(a ? [a.id] : []), ...q.allies].slice(0, 8), by: [q.e], w: `about 1 chance in ${Math.round(1 / (.09 + q.allies.length * .01 + (work(t, 'guard') ? .02 : 0)))} each year of being found out` })); endPlot(t, 'found', e);
  }
  function topple(t, L, p, l) { // the plot comes off: an early election, or the leader goes, through the ordinary rules
    const S = k.S(), q = t.plot, A = L.filter(r => age(r) >= 18), was = t.gov, N = title(t) + l.n, c = q.allies.length, crowd = c ? `${p.n} and ${c === 1 ? who(q.allies[0]).n : c + ' others'}` : p.n;
    for (const id of q.allies) { const r = who(id); if (r) like(r, l, -20); } upset(t, -10);
    const e = log(cool('plotdone', 12) ? 2 : 1, 'gov', was === 'vote' ? say('done1', [`${crowd} stood up at the meeting in ${t.n} and asked for an election. ${N} had not been expecting one for years.`, `${crowd} rang the bell in ${t.n} at supper time and called an early election. ${N} came out still holding a spoon.`])
      : say('done2', [`${crowd} read out a list of complaints in the middle of ${t.n}. By the ninth, ${N} had gone home.`, `The plot worked. ${crowd} moved the big chair in ${t.n} while ${N} was out, and nobody would say where it was.`, `${crowd} asked everyone in ${t.n} who still listened to ${N} to stand on the left. The left was empty.`]),
      at(t, { ty: 'plotdone', P: [p.id, l.id, ...q.allies].slice(0, 8), by: [q.e], w: `${yrs(Math.max(1, year() - q.y))} of planning, and approval of ${Math.round(t.ap)} out of 100` }));
    if (!p.note) p.note = `who brought down ${l.n}`; life(p, `led the plot against ${l.n}`); const n0 = e.id;
    if (was === 'vote') { if (!election(t, A)) t.ld = 0; }
    else {
      l.w = (l.w || 0) * .6; t.ld = 0; life(l, `was pushed out as leader of ${t.n}`); for (const r of A) if (r.j && r.boss === l.id && related(r, l)) sack(r, t, `when ${l.n} fell`);
      const elder = () => { const B = A.filter(r => r !== l).sort((a, b) => a.b - b.b).slice(0, 5).sort((a, b) => b.tr.kind - a.tr.kind)[0]; if (B) install(t, B); };
      if (was === 'heir' || (was === 'elders' && A.length > 20)) { const v = was === 'elders' || (A.length > 18 && has(.6)); change(t, v ? 'vote' : 'elders', was === 'heir' ? `The chair stayed missing, and so did the chief.` : 'After that, the council thought it safer to ask people.', 0); if (v) { if (!election(t, A)) t.ld = 0; } else elder(); }
      else if (was === 'elders') elder(); else if (liked(p, A) > -8) { install(t, p, `took over ${t.n} after the plot`); } else { const B = A.filter(r => r !== l && r !== p && age(r) > 23 && age(r) < 66).sort((a, b) => liked(b, A) - liked(a, A))[0]; if (B) install(t, B); }
    }
    for (let i = S.log.length - 1; i >= 0 && S.log[i].id > n0; i--) { const f = S.log[i]; if ((f.ty === 'leader' || f.ty === 'gov') && f.T.includes(t.id)) f.by = [n0, ...(f.by || []).filter(x => x !== n0)].slice(0, 4); } // whatever this set off points back here
    endPlot(t, 'done', e);
  }

  /* ---------- known for something ---------- */
  function shore(t) { if (t.sh === undefined) { const ter = k.ter(); let n = 0; for (let b = -5; b <= 5; b++) for (let a = -5; a <= 5; a++) { const x = t.x + a, y = t.y + b; if (x >= 0 && y >= 0 && x < k.W && y < k.H && ter.type[x + y * k.W] < 2) n++; } t.sh = n; } return t.sh; }
  function can(t, g, m) { // is there enough of it to be known for? m below 1 is easier: keeping a name is easier than making one
    const S = k.S();
    switch (g) {
      case 'wood': return t.wood > 50 * m; case 'stone': return t.stone > 50 * m; case 'iron': return t.tool >= 2 && t.iron > 16 * m; case 'diamond': return t.diamond > 4.5 * m; case 'food': return t.food > t.pop * 1.15 * m;
      case 'bells': return !!S.mile.bell && work(t, 'smith') > 0 && t.iron > 5 * m; case 'cheese': return t.tiles > 0 && t.fert / t.tiles > .7 * (m < 1 ? .85 : 1) && t.food > t.pop * .85 * m;
      case 'boats': return shore(t) > 9 && t.tool >= 2 && t.wood > 18 * m; case 'beds': return !!S.mile.bed && work(t, 'build') > 0 && t.wood > 22 * m; case 'song': return !!t.f && work(t, 'priest') + work(t, 'teach') > (m < 1 ? 0 : .9);
    } return false;
  }
  const buys = t => D().needs.filter(n => n.t === t.id), sells = t => D().needs.filter(n => n.on === t.id);
  function shortage(on, g, N, cause, tail) { // everyone who had come to depend on it
    const S = k.S(), B = N.map(n => T(n.t)).filter(t => t && !t.end); D().needs = D().needs.filter(n => !N.includes(n)); if (!B.length) return;
    const G = KNOWN[g].n, names = B.slice(0, 3).map(t => t.n), more = B.length > 3 ? ' and others' : '', w = B.length > 1 || more;
    const e = log(cool('short', 25) ? 2 : 1, 'trade', `${more ? names.join(', ') + more : list(names)} ${w ? 'have' : 'has'} no ${G} without ${on.n}. ${tail || say('short' + (g === 'song'), g === 'song' ? ['It is very quiet.', 'Somebody has tried humming.'] : g === 'food' || g === 'cheese' ? ['Supper is a short conversation now.', 'There is a lot of beetroot.'] : ['Nobody had thought to learn how it was done.', 'People are managing, loudly.', 'There is a queue for the last of it.'])}`,
      at(B[0], { ty: 'shortage', T: [...B.map(t => t.id), on.id].slice(0, 8), by: cause, w: `${B.length} ${B.length === 1 ? 'town' : 'towns'} had come to depend on ${on.n}` }));
    for (const t of B) { upset(t, -6); if (T(on.id).clan !== t.clan) { const r = rel(on.clan, t.clan); if (r && !on.end) r.v = clamp(r.v - 4, -100, 100); } const q = t.known; if (q && KNOWN[q.good].from === g) { q.n -= 9; q.c = e.id; } }
  }
  function renown(t) {
    const Y = year(), S = k.S(); if (t.pop < 16) { if (!t.known) delete t.ks; }
    if (t.known) {
      const q = t.known, g = q.good, ok = can(t, g, .55) && t.pop >= 10; q.n = Math.min(20, q.n + (ok ? 1 : -2)); if (ok && q.n > 12) delete q.c;
      if (g === 'iron') t.iron = Math.min(40, t.iron + .4); else if (g === 'diamond') t.diamond = Math.min(12, t.diamond + .04); else if (KNOWN[g].from) { const f = KNOWN[g].from; t[f] = Math.max(0, t[f] - (f === 'iron' ? .3 : 1)); }
      if (q.n > 0) return; const why = q.c ? alive([q.c]) : because(t, 8, 'plague', 'hungry', 'exodus', 'drought'), G = KNOWN[g].n, had = Y - q.y; delete t.known; t.ks = null; t.kl = { good: g, y: Y };
      const e = log(cool('unknown', 18) ? 2 : 1, 'trade', g === 'song' ? `${t.n} used to be known for its singing. Nobody left there can hold a tune.` : say('unk', [`${t.n} is not known for its ${G} any more. It had been for ${yrs(had)}.`, `${t.n} has stopped making ${G} worth walking for. The sign is still up.`, `Nobody goes to ${t.n} for ${G} now. People there say they were tired of it anyway.`]).replace('making stone', 'cutting stone').replace('making iron', 'digging iron').replace('making diamonds', 'digging diamonds').replace('making grain', 'growing grain').replace('making timber', 'cutting timber'),
        at(t, { ty: 'unknown', by: [...(q.e ? alive([q.e]) : []), ...why].slice(0, 4), w: t.pop < 10 ? `only ${t.pop} ${t.pop === 1 ? 'person' : 'people'} left in ${t.n}` : KNOWN[g].raw ? `${Math.round(t[g])} left in the stores` : KNOWN[g].from ? `not enough ${KNOWN[g].from}, or nobody left to work it` : 'no teacher or priest left to lead it' }));
      const N = sells(t).filter(n => n.g === g); if (N.length) shortage(t, g, N, [e.id]); return;
    }
    if (t.pop < 16) return;
    if (!t.ks) { // each town has its own leanings; it takes up the best of whatever it has plenty of, and prefers what nobody else is known for
      let b = null, bs = -1; KK.forEach((g, i) => { if (!can(t, g, 1) || (t.kl && t.kl.good === g && Y - t.kl.y < 40)) return; let n = 0; for (const u of S.tl) { const h = u.known ? u.known.good : u.ks ? u.ks.g : ''; if (h === g) n += u.clan === t.clan ? 2 : 1; } if (n > 1) return; const s = ((k.mix(t.u, i, 71) >>> 0) % 1000) / 1000 + (KNOWN[g].raw ? 0 : .25) - n * .45; if (s > bs) { bs = s; b = g; } }); if (b) t.ks = { g: b, n: 1 }; return;
    }
    t.ks.n += can(t, t.ks.g, 1) ? 1 : -1; if (t.ks.n <= 0) { t.ks = null; return; } if (t.ks.n < 10 + (k.mix(t.u, 72) >>> 0) % 5 || S.tl.filter(u => u.known).length >= S.tl.length * .6) return; // if everywhere were known for something, nowhere would be
    const g = t.ks.g, G = KNOWN[g].n; t.ks = null; t.known = { good: g, y: Y, n: 14 };
    const L = { wood: [`${t.n} has so much timber that people have started calling it Plank Town. ${t.n} does not mind.`, `${t.n} is known for its timber. There is always somebody shouting a warning.`], stone: [`${t.n} is known for its stone now. They say it is harder than other stone.`, `${t.n} is known for its stone. People go home with a piece of it and are not sure why.`], iron: [`${t.n} is known for its iron. Visitors can hear why from some way off.`, `${t.n} is known for its iron now, and for having opinions about everyone else's.`], diamond: [`${t.n} is known for its diamonds, and for mentioning them.`], food: [`${t.n} has had ten good years of grain and is known for it. The cats are enormous.`, `${t.n} is known for its grain. It has built a second barn to keep the first one company.`],
      bells: [`${t.n} is known for its bells. Its neighbours have asked it to be known for them more quietly.`], cheese: [`${t.n} is known for its cheese. The recipe is a secret and the smell is not.`, `${t.n} is known for its cheese. Carts carrying it are asked to travel last.`], boats: [`${t.n} is known for its boats. Very few of them come back, because people keep them.`, `${t.n} is known for its boats. They float, which has set them apart.`], beds: [`${t.n} is known for its beds. Traders who go there tend to miss the morning.`], song: [`${t.n} is known for its singing. People who can't sing have been asked to stand at the back.`] }[g], line = say('kn' + g, L);
    t.known.e = log(cool('known', 16) ? 2 : 1, 'trade', line, at(t, { ty: 'known', w: KNOWN[g].raw ? `about ten years in a row with more ${G} than ${t.n} needed` : `about ten years in a row with the ${KNOWN[g].from ? KNOWN[g].from + ' and the ' : ''}hands for it` })).id;
  }
  function depend(t) { // partners stop making their own
    const g = t.known.good, Y = year(), N = D().needs, now = sells(t); if (now.length > 5 || N.length > 35) return;
    for (const [u, R] of routes(t)) { if (!u || u.end || R.v < 4 || u.pop < 10 || (u.known && u.known.good === g) || now.some(n => n.t === u.id) || (KNOWN[g].raw && g !== 'food' && u[g] > KNOWN[g].few * 1.5) || (g === 'food' && u.food > u.pop) || buys(u).length > 1 || !has(.07) || N.length > 35) continue;
      const n = { t: u.id, on: t.id, g, y: Y, e: 0 }; N.push(n); const G = KNOWN[g].n, S = k.S(); if (cool('need', 5)) n.e = log(1, 'trade', g === 'song' ? `${u.n} will not hold a wedding now without singers from ${t.n}.` : say('need', [`${u.n} gets all its ${G} from ${t.n} now.`, `Nobody in ${u.n} bothers with ${G} any more. They wait for the cart from ${t.n}.`, `${u.n} has come to rely on ${t.n} for ${G}, and is being very polite to it.`]), at(u, { ty: 'need', T: [t.id], by: alive([t.known.e, R.e]) })).id; }
  }
  function checkNeeds() { // carts that stopped
    const S = k.S(), N = D().needs, stop = {}; if (!N.length) return;
    D().needs = N.filter(n => { const t = T(n.t), u = T(n.on); if (!t || t.end || !u) return false; if (u.end) { (stop[n.on + n.g] = stop[n.on + n.g] || [u, n.g, [], 1]).at(2).push(n); return true; } if (S.rt[relKey(n.t, n.on)] === undefined) return false;
      if (t.clan !== u.clan) { const r = rel(t.clan, u.clan); if (r && r.ban) { const q = n.on + n.g + '|' + t.clan; (stop[q] = stop[q] || [u, n.g, [], 0, r]).at(2).push(n); } } return !!(u.known && u.known.good === n.g); });
    for (const q in stop) { const [u, g, L, gone, r] = stop[q]; shortage(u, g, L, gone ? because(u, 4, 'abandon') : because(r, 'ban'), gone ? 'There is nobody left there to ask.' : `The ${C(u.clan).n} are not selling and the ${C(T(L[0].t).clan).n} are not asking.`); }
  }

  /* ---------- two versions of history ---------- */
  function remember(e, kind, a, b) {
    const L = D().tales; if (!C(a) || !C(b) || a === b || L.some(q => q.e === e.id)) return; const old = L.findIndex(q => q.k === kind && (q.a === a && q.b === b || q.a === b && q.b === a)); if (old >= 0) L.splice(old, 1);
    const v = (k.mix(a, b, year(), 73) >>> 0) % 3, [textA, textB] = TALES[kind][v](1); L.push({ e: e.id, y: year(), k: kind, a, b, v, textA, textB, size: 1, z: year(), last: e.id }); if (L.length > 16) L.shift();
  }
  function tell() {
    const S = k.S(), Y = year(), d = D(); d.tales = d.tales.filter(q => C(q.a) && C(q.b) && !C(q.a).end && !C(q.b).end); if (!d.tales.length) return; let teach = null;
    for (const q of d.tales.slice()) {
      seedAt(q.a, q.b, q.y, S.m, 64); const A = C(q.a), B = C(q.b), r = rel(q.a, q.b), o = (ty, ex) => ({ ty, C: [q.a, q.b], T: S.tl.filter(t => t.clan === q.a || t.clan === q.b).map(t => t.id).slice(0, 6), by: alive([q.last, q.e]), ...ex });
      let end = '', by = []; const wd = r && because(r, 2, 'wedding');
      if (Y - q.y > 12) {
        if (wd && wd.length && has(.06)) { const w = find(wd[0]); if (w && w.P.length > 1) { end = `At the wedding of ${Sim2(w.P[0])} and ${Sim2(w.P[1])}, the`; by = wd; } }
        if (!end && has(.006)) { teach = teach || S.people.filter(p => p.j === 'teach' && !p.gone); const p = teach.find(p => p.clan === q.a || p.clan === q.b); if (p) { end = `${p.n}, who teaches in ${T(p.town).n}, asked both sides to write it down, and the`; } }
        if (!end && S.mile.write && r && r.v > 10 && has(.008)) end = `Somebody made one book out of both stories, and the`;
      }
      if (end) { d.tales.splice(d.tales.indexOf(q), 1); if (r) r.v = clamp(r.v + 7, -100, 100); log(cool('madeup', 20) ? 2 : 1, 'clan', `${end} ${A.n} and the ${B.n} finally agreed about ${{ fight: 'the fight', split: 'why they split', cooled: 'how they fell out' }[q.k]} in year ${q.y}. ${say('agree', ['It had been one goat, and it was nobody\'s goat.', 'Both of them had been a bit damp and a bit rude.', 'It turned out they had been telling the same story from opposite ends of a field.', 'The numbers came down a good deal.'])}`, o('reconcile', { by: [...by, ...alive([q.last, q.e])], w: `the story had been growing for ${yrs(Y - q.y)}` })); continue; }
      if (q.size < 7 && Y - q.z >= 18 && has(.13)) {
        q.size++; q.z = Y; [q.textA, q.textB] = TALES[q.k][q.v](q.size); const f = has(.5), X = f ? A : B, Z = f ? B : A, tx = f ? q.textA : q.textB;
        if (cool('tale', 7)) q.last = log(cool('tale2', 40) ? 2 : 1, 'clan', `The ${X.n} tell it like this now: "${tx}" ${say('tale', [`The ${Z.n} tell it differently.`, `The ${Z.n} would like a word.`, `Among the ${Z.n}, it was the other way round.`, `It was shorter in year ${q.y}.`])}`, o('tale', { w: `the story is ${yrs(Y - q.y)} old and has grown ${['once', 'twice'][q.size - 2] || q.size - 1 + ' times'}` })).id;
      }
    }
  }
  const Sim2 = id => { const p = who(id), d = k.S().dead[id]; return p ? p.n : d ? d.n : 'someone'; };

  /* ---------- gossip ---------- */
  const render = r => STORY[r.k].txt.replace(/\{(\w+)\}/g, (_, q) => r.s[q]);
  function begin(e) {
    const S = k.S(), st = STORY[e.ty], d = D(); if (!st || d.rumours.length > 11) return; let t = T(e.T[0]); if (!t) return; const i = SK.indexOf(e.ty); seedAt(t.u, S.m, i, 65);
    if (d.rumours.some(r => r.o === t.id || (r.k === e.ty && year() - r.y0 < 12)) || !has(st.p)) return;
    const s = { place: t.n }; for (const q of ['v', 'w']) if (st[q]) s[q] = st[q][0]; let sub = 0, c = 0;
    if (st.txt.includes('{who}')) { const p = who(e.P[0]) || S.dead[e.P[0]]; if (!p) return; s.who = p.n; sub = e.P[0]; }
    if (st.txt.includes('{n}')) { const m = /(\d+) people died/.exec(e.t); if (!m) return; s.n = +m[1]; }
    if (st.c === 'clan') { if (!C(e.C[0]) || !C(e.C[1])) return; s.a = C(e.C[0]).n; s.b = C(e.ty === 'secede' ? e.C[0] : e.C[1]).n; c = e.ty === 'secede' ? e.C[0] : e.C[1]; }
    if (e.ty === 'known') { if (!t.known && !t.pop) return; const g = /known for its (\w+)/.exec(e.t); if (!g || g[1] === 'boats' || g[1] === 'bells' || g[1] === 'beds' || g[1] === 'diamonds') return; s.g = g[1]; }
    const r = { id: ++d.rid, e: e.id, ty: e.ty, k: e.ty, o: t.id, at: t.id, y0: year(), y: year(), hop: 0, seen: [t.id], s, l: {}, t0: '', t: '', sub, c, le: 0, path: [] }; r.t0 = r.t = render(r); r.path.push([year(), t.id, r.t]); d.rumours.push(r);
  }
  function mutate(r, to) { // one detail changes per telling
    const S = k.S(), st = STORY[r.k], L = ['v', 'v', 'v', 'w', 'w', 'n', 'n', 'who', 'who', 'place'].filter(q => r.s[q] !== undefined && ((q !== 'v' && q !== 'w') || (r.l[q] || 0) < st[q].length - 1) && !(q === 'place' && r.l.place) && !(q === 'who' && (r.l.who || 0) > 1)); if (!L.length) return 0; const q = pick(L);
    if (q === 'v' || q === 'w') { r.l[q] = Math.min(st[q].length - 1, (r.l[q] || 0) + 1 + (has(.3) ? 1 : 0)); r.s[q] = st[q][r.l[q]]; }
    else if (q === 'n') { r.s.n = NUM(r.s.n); r.l.n = (r.l.n || 0) + 1; }
    else if (q === 'place') { const u = pick(S.tl.filter(u => u.id !== to.id && u.n !== r.s.place)); if (!u) return 0; r.s.place = u.n; r.l.place = 1; }
    else { const l = has(.6) ? lead(to) : lead(pick(S.tl)); if (!l || l.id === r.sub) return 0; r.s.who = l.n; r.s.place = T(l.town).n; r.sub = l.id; r.l.who = (r.l.who || 0) + 1; }
    r.t = render(r); return 1;
  }
  function arrive(r, t, L, via) {
    const S = k.S(), Y = year(), o = T(r.o), st = STORY[r.k], l = lead(t), far = r.hop, gap = Y - r.y0; let ty = 'rumour', tail = '', what = null, P = [], Cc = [];
    const own = st.c === 'who' && l && r.sub === l.id && r.l.who; if (!own && !(far > 1 || has(.3)) || !has(own ? .9 : .4)) return; let sup = '';
    if (own) { ty = 'scandal'; P = [l.id]; what = () => { upset(t, -8); for (const p of L) if (p !== l && age(p) > 14 && has(.35)) like(p, l, -9); }; tail = say('scandal', [`${l.n} has denied it, which was a mistake.`, `${l.n} was at home that day. Nobody has asked.`, `It is hard to govern after that.`]); }
    else if (st.c === 'who') { const p = who(r.sub); if (!p) return; P = [p.id]; what = () => { let n = 0; for (const q of L) if (q !== p && age(q) > 14 && n < 9 && has(.3)) { like(q, p, -11); n++; } if (l && p.town !== t.id && lead(T(p.town)) === p && T(p.town).clan !== t.clan) { const x = rel(T(p.town).clan, t.clan); if (x) x.v = clamp(x.v - 2, -100, 100); } }; tail = say('gos1', [`Most of ${t.n} has never met ${p.n}, and has made up its mind.`, `${p.n} will not be invited.`, 'Opinions have been formed.']); }
    else if (st.c === 'clan') { if (t.clan === r.c || !C(r.c) || C(r.c).end) return; const x = rel(t.clan, r.c); if (!x) return; Cc = [t.clan, r.c]; what = () => { x.v = clamp(x.v - 5, -100, 100); }; tail = `${t.n} thinks a little less of the ${C(r.c).n}.`; }
    else if (st.c === 'worry') { if (t.worry && t.worry.end > Y) return; what = e => { upset(t, -4); t.worry = { y: Y, end: Y + 4, e: e.id }; }; tail = say('gos2', ['People have started hiding turnips.', 'Everyone is planting a little extra.', 'Nobody has slept well.']); }
    else if (st.c === 'sup') { if (t.sup && Y - t.sup.y < 30) return; sup = pick(SUPS); what = e => { t.sup = { s: `nobody ${sup}`, y: Y, e: e.id }; let n = 0; for (const p of L) if (n < 6 && has(.2)) { p.tr.devout = clamp(p.tr.devout + .06, 0, 1); n++; } }; tail = `Nobody there ${sup} now.`; }
    else { if (t.craze && t.craze.end > Y) return; what = e => { t.craze = { k: st.c, y: Y, end: Y + 5, e: e.id }; }; tail = st.c === 'stone' ? say('gos3', ['Half the town has taken up digging.', 'There is not a shovel to be had.', 'Three people have already fallen down the hole.']) : say('gos4', ['Everyone wants to be a carpenter now.', 'There is sawdust in the soup.']); }
    const N = r.t.replace(` of ${t.n} `, r.s.who ? ' ' : ` of ${t.n} `), F = r.t0, start = far > 1 ? `${far} towns back` : 'next door', went = via ? 'came with a wedding party' : 'came with the carts';
    const s = N === F ? `News ${went} to ${t.n}: ${N}. ${tail}` : say('goss', [`Word reached ${t.n} that ${N}. When it left ${o.n} it was only that ${F}. ${tail}`, `${t.n} has heard that ${N}. It began ${start}, in ${o.n}, as the news that ${F}. ${tail}`, `The story in ${t.n} is that ${N}. In ${o.n}, ${gap > 1 ? yrs(gap) + ' earlier' : 'not long before'}, it was only that ${F}. ${tail}`]);
    const ch = Object.values(r.l).reduce((a, b) => a + b, 0), e = log(own && cool('scandal', 25) ? 2 : cool('rumour', 30) ? 2 : 1, own ? 'gov' : 'life', s, at(t, { ty, T: [r.o], P, C: Cc, by: alive([r.le, r.e]), w: `${far} ${far === 1 ? 'town' : 'towns'} passed it on, and the story moved ${ch} ${ch === 1 ? 'step' : 'steps'} from the truth` })); what(e); r.le = e.id;
    if (sup && has(.12)) omen(t, { star: 'star', creeper: 'creeper', temple: 'temple' }[r.k] || 'temple', `The story from ${o.n} would not go away.`);
  }
  function spread(L) {
    const S = k.S(), d = D(), Y = year();
    for (const r of d.rumours.slice()) {
      const here = T(r.at); seedAt(T(r.o).u, r.y0, S.m, 66); let to = null, via = 0; const over = () => { d.rumours.splice(d.rumours.indexOf(r), 1); if (r.hop > 2) { d.legends.push({ e: r.e, o: r.o, y0: r.y0, y: r.y, hop: r.hop, t0: r.t0, t: r.t, path: r.path }); if (d.legends.length > 8) d.legends.shift(); } };
      if (!here || here.end || r.hop >= 6 || Y - r.y > 5) { over(); continue; }
      if (r.mv && T(r.mv) && !T(r.mv).end) { to = T(r.mv); via = 1; } else if (Y > r.y0 && has(.55)) { const N = routes(here).map(q => q[0]).filter(u => u && !u.end && !r.seen.includes(u.id)); if (N.length) to = pick(N); } delete r.mv; if (!to) continue;
      r.hop++; r.y = Y; r.at = to.id; r.seen.push(to.id); mutate(r, to); r.path.push([Y, to.id, r.t]); arrive(r, to, L[to.id] || [], via);
    }
  }

  const say2 = q => ['only an idea', 'someone else knows', 'regular meetings', 'there is a password', 'waiting for the right evening'][q] || 'ready';
  return {
    load() { const S = k.S(), d = S.society = S.society || {}; for (const q of ['plots', 'needs', 'tales', 'rumours', 'legends']) d[q] = d[q] || []; d.rid = d.rid || 0; },
    year() {
      const S = k.S(), L = byTown(); let n = 0; for (const t of S.tl) if (t.plot) n++;
      for (const t of S.tl.slice()) { seedAt(t.u, S.m, 61); const R = L[t.id]; if (!R) continue; if (t.plot) runPlot(t, R); else if (n < 3 && startPlot(t, R)) n++; }
      checkNeeds(); for (const t of S.tl) { seedAt(t.u, S.m, 62); renown(t); if (t.known) depend(t); for (const q of ['craze', 'worry']) if (t[q] && t[q].end <= year()) delete t[q]; if (t.sup && year() - t.sup.y > 60) delete t.sup; }
      tell(); spread(L);
    },
    married(a, b) { if (a.town === b.town) return; for (const r of D().rumours) { if (r.at === a.town && !r.seen.includes(b.town)) r.mv = b.town; else if (r.at === b.town && !r.seen.includes(a.town)) r.mv = a.town; } },
    townEnd(t) { delete t.plot; delete t.ks; delete t.craze; delete t.worry; delete t.sup; },
    fight({ win, lose }) { const S = k.S(); remember({ id: S.ev.fight }, 'fight', win.id, lose.id); },
    event(e) { if (!k.S().society) return; if (e.C.length === 2) { if (e.ty === 'cooled') remember(e, 'cooled', e.C[0], e.C[1]); else if (e.ty === 'secede') remember(e, 'split', e.C[0], e.C[1]); else if (e.ty === 'split') remember(e, 'split', e.C[1], e.C[0]); } begin(e); },
    f: {
      wood(v, { t }) { const g = t.known && t.known.good; return v * (g ? g === 'wood' ? 1.2 : .96 : 1) * (t.craze && t.craze.k === 'wood' ? 1.12 : 1); },
      stone(v, { t }) { const g = t.known && t.known.good; return v * (g ? g === 'stone' ? 1.2 : .96 : 1) * (t.craze && t.craze.k === 'stone' ? 1.12 : 1); },
      crop(v, { t }) { const g = t.known && t.known.good; return v * (g ? g === 'food' ? 1.05 : g === 'cheese' ? 1.02 : .99 : 1) * (t.worry ? 1.02 : 1); },
      relation(v, { A, B }) { const d = D(); let up = 0, dn = 0; for (const n of d.needs) { const a = T(n.t).clan, b = T(n.on).clan; if (a === A.id && b === B.id || a === B.id && b === A.id) up += .22; } for (const q of d.tales) if (q.a === A.id && q.b === B.id || q.a === B.id && q.b === A.id) dn += .1 + q.size * .025; return v + Math.min(.6, up) - Math.min(.4, dn); } },
    info: {
      person(p) { const o = [], t = T(p.town), q = t && t.plot; if (q) { if (q.by === p.id) o.push(['Plotting', `against {p:${q.vs}} since year ${q.y}: ${say2(q.step)}`]); else if (q.vs === p.id) o.push(['Does not know', `{p:${q.by}} is plotting against them`]); else if (q.allies.includes(p.id)) o.push(['In on it', `the plot of {p:${q.by}} against {p:${q.vs}}`]); } const r = D().rumours.find(r => r.sub === p.id && r.hop); if (r) o.push(['What people say', `${cap(r.t)}.`]); return o; },
      town(t) { const o = [], d = D(); if (t.known) { const n = sells(t); o.push(['Known for', `${KNOWN[t.known.good].n}, since year ${t.known.y}`]); if (n.length) o.push(['Relied on by', n.map(x => `{t:${x.t}}`).join(', ')]); } else if (t.kl) o.push(['Once known for', `${KNOWN[t.kl.good].n}, until year ${t.kl.y}`]);
        const b = buys(t); if (b.length) o.push(['Depends on', b.map(x => `{t:${x.on}} for ${KNOWN[x.g].n}`).join(', ')]); if (t.plot) o.push(['Plot', `{p:${t.plot.by}} against {p:${t.plot.vs}}, step ${t.plot.step} of 5: ${say2(t.plot.step)}`]);
        const r = d.rumours.filter(r => r.at === t.id && r.hop).pop(); if (r) o.push(['Talk of the town', `${cap(r.t)}. In {t:${r.o}} it was that ${r.t0}.`]); if (t.sup) o.push(['Superstition', `${cap(t.sup.s)}`]); if (t.craze) o.push(['Craze', t.craze.k === 'stone' ? 'digging, because of a rumour' : 'carpentry, because of a rumour']); if (t.worry) o.push(['Worried', 'by a story from another town']); return o; },
      clan(c) { const o = []; for (const q of D().tales) if (q.a === c.id || q.b === c.id) { const m = q.a === c.id; o.push([`Their story of year ${q.y}`, m ? q.textA : q.textB], [`What the {c:${m ? q.b : q.a}} say`, m ? q.textB : q.textA]); } return o.slice(0, 6); },
      world() { const S = k.S(), d = D(), o = []; for (const r of d.rumours) if (r.hop) o.push(['Rumour', `${cap(r.t)}. It left {t:${r.o}} in year ${r.y0} as: ${r.t0}.`]); for (const t of S.tl) if (t.plot) o.push(['Plot', `{p:${t.plot.by}} against {p:${t.plot.vs}} in {t:${t.id}}`]); for (const t of S.tl) if (t.known) o.push(['Known for', `{t:${t.id}}: ${KNOWN[t.known.good].n}`]); return o; } } };
});
}
