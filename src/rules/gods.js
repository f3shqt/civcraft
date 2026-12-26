/* gods.js: what the player does to them, and what they make of it.
   1 storyteller pacing, 2 prayers, 3 wrong lessons, 4 without you, 5 the world before.

   DATA (all plain JSON)
   S.gods.ten       0..100, tension. High means it has been quiet for too long.
   S.gods.prayers   [{ id, t: town id, p: person id, n: their name, text, want: 'lightning'|'harvest'|'people'|'settle'|'star', r: reason, y: year asked, until: last year it can be answered,
                       state: 'open'|'answered'|'ignored'|'luck'|'gone', e: event id }]     newest last, at most 3 open, 24 kept
   S.gods.old       null, or what a former world left: { y, seed, items: [{ name, by, y, x, z, found }], towns: [{ n, x, z, found }], faith: {...}|null, who: [{ n, w }] }   found = year, or 0 while still buried
   t.laws2          [{ text, y: year passed, e: event id, a: activity key, d: 1 do it | -1 banned, s: year it last seemed proven (may be missing), x: ['crop'|'wood'|'stone'|'approval'|'discover'|'loyalty', amount] }], at most 4
   t.god            { les: [{ a, d, v: times seen, y, e }], slack: year, self: year, dev: 0..100, ask: year, hint: { lv, until }, vote: { p, until } }  (any part may be missing)
   MAP: a dug-up old ruin is an entry in S.gods.old.towns with found > 0. Draw a few mossy broken walls at x, z with n as its label. Undug ones must stay invisible. */
{ const Sim = typeof module !== 'undefined' ? require('./sim.js') : window.Sim;
const PRAY = 24, LAWS = 4;
const AID = { lightning: 'a sign', harvest: 'a good harvest', people: 'new faces', settle: 'a new town', star: 'something from the sky' };
/* What people might be up to: [key, who fits (person, age), doing, law if it seems to work, law if it seems to be the problem, effect of the first, effect of the second] */
const J = k => p => p.j === k, G = k => (p, a) => a >= 16 && p.g === k && !p.j, any = (p, a) => a >= 12, C = ['crop', 1.02], W = ['wood', 1.05], ST = ['stone', 1.05], A = ['approval', .5], B = ['approval', -.4], D = ['discover', 1.08], L = ['loyalty', .3], c = ['crop', .985], w = ['wood', .96], s = ['stone', .96];
const ACTS = [
  ['stump', J('wood'), 'chopping a stump that had already been chopped', 'Every stump gets chopped twice', 'Stumps are to be left alone', W, w],
  ['timber', J('wood'), 'shouting at a tree', 'Trees must be shouted at before cutting', 'Nobody may raise their voice to a tree', w, W],
  ['down', J('mine'), 'digging straight down', 'All holes go straight down', 'All holes must have at least one bend in them', ST, s],
  ['knock', J('mine'), 'knocking on a rock and waiting for an answer', 'Rocks are knocked on before digging', 'Nobody knocks on rocks, in case', s, ST],
  ['spoon', J('smith'), 'hammering a spoon flat', 'Spoons must be flat', 'Spoons may not be hammered', B, A],
  ['anvil', J('smith'), 'having lunch off the anvil', 'Lunch is served on the anvil', 'Sandwiches stay away from the anvil', A, D],
  ['roof', J('build'), 'putting a roof on upside down', 'One roof a year goes on upside down', 'Roofs go on the top, pointing up', w, W],
  ['ladder', J('build'), 'holding a ladder with nobody on it', 'Somebody must be holding a ladder at all times', 'Ladders may not be held without a reason', c, A],
  ['socks', J('heal'), 'boiling socks', 'Socks are boiled weekly', 'Socks and soup need separate pots', A, A],
  ['soup', J('heal'), 'giving soup to somebody who was not ill', 'Everyone gets soup, ill or not', 'Soup is for the ill, and they must prove it', A, B],
  ['egg', J('trade'), 'haggling over one egg', 'Eggs may not be sold without an argument', 'Eggs have one price and that is that', D, L],
  ['turnip', J('trade'), 'counting the turnips for the third time', 'Turnips are counted three times', 'Turnips are counted once, quickly', C, c],
  ['sky', J('priest'), 'asking the sky a question', 'The sky gets asked a question every morning', 'Nobody asks the sky anything it might answer', A, L],
  ['solemn', J('priest'), 'practising a solemn face in a bucket of water', 'Solemn faces are worn on the first of the month', 'Buckets are for water, not for faces', B, C],
  ['nine', J('teach'), 'teaching the children to count past nine', 'Everyone learns the numbers after nine', 'Counting stops at nine', D, ['discover', .94]],
  ['chalk', J('teach'), 'washing chalk off a goat', 'The goat gets a wash on Fridays', 'Goats are not to be written on', A, D],
  ['nap', J('guard'), 'asleep on watch', 'The guard must be asleep by midnight', 'The guard must stay awake, and be asked to prove it', B, A],
  ['hedge', J('guard'), 'asking a hedge who goes there', 'All hedges must give their names', 'Hedges are to be let past', L, A],
  ['bucket', (p, a) => a >= 5 && a < 14, 'wearing a bucket as a hat', 'Children wear buckets on market day', 'Buckets are not hats', A, C],
  ['chicken', (p, a) => a >= 5 && a < 14, 'chasing a chicken backwards', 'Chickens are to be chased backwards only', 'Chickens have right of way', c, C],
  ['gatepost', (p, a) => a >= 4 && a < 12, 'licking a gatepost', 'The gatepost is licked once a year, by a volunteer', 'Nobody licks the gatepost', B, A],
  ['long', (p, a) => a >= 60, 'telling a long story about a ladder', 'The story about the ladder is told every winter, all of it', 'Stories must have an end', L, D],
  ['wind', (p, a) => a >= 60, 'complaining about the wind', 'One complaint about the wind per household per day', 'The wind is not to be criticised', A, B],
  ['sit', (p, a) => a >= 60, 'sitting down very slowly', 'Everyone sits down slowly', 'Sitting down must be over with by noon', c, C],
  ['measure', G('house'), 'measuring the house next door', 'Every house is measured by a neighbour', 'Nobody measures a house that is not theirs', W, L],
  ['puddle', G('ocean'), 'standing in a puddle and calling it the sea', 'The big puddle is officially the sea', 'Puddles are puddles', L, D],
  ['hat', G('family'), 'knitting a very small hat', 'A small hat is knitted for every newcomer', 'Hats must fit somebody', L, C],
  ['speech', G('town'), 'giving a speech to some cows', 'The cows hear all speeches first', 'Cows are not to be addressed in groups', B, C],
  ['duck', G('craft'), 'carving a wooden duck', 'Every house keeps a wooden duck', 'Wooden ducks are banned', w, W],
  ['wave', G('friends'), 'waving at everybody twice', 'Everyone waves twice', 'One wave is enough', L, B],
  ['circle', G('explore'), 'walking in a circle with a map', 'Maps must be walked around before use', 'Nobody walks in circles without a note', D, C],
  ['fork', any, 'eating soup with a fork', 'Soup is eaten with a fork', 'Forks are kept away from soup', c, A],
  ['goose', any, 'losing an argument with a goose', 'The goose gets the last word', 'Nobody argues with the goose', L, A],
  ['whistle', any, 'whistling the same four notes', 'The four notes are whistled at breakfast', 'Whistling is banned, and so is humming', A, B],
  ['back', any, 'walking home backwards', 'People walk home backwards on Tuesdays', 'Walking is done forwards', c, L],
  ['hay', any, 'stacking hay in the shape of a horse', 'Hay is stacked in the shape of a horse', 'Hay may not be stacked as anything but hay', c, C],
  ['bootless', any, 'looking for a missing boot', 'One boot must be missing at all times', 'Boots are tied together at night', B, A] ];
const ACT = {}; for (const a of ACTS) ACT[a[0]] = a;
const WHEN = { lightning: 'the lightning came down', harvest: 'the fields came up early', people: 'the strangers walked in', settle: 'the others packed up and left', star: 'the star fell', drought: 'the rain stopped' };
const SUBJECTS = ['lightning', 'harvest', 'wolf', 'gate', 'creeper', 'plague', 'star', 'cow', 'stranger', 'sea', 'tree', 'villager', 'drought', 'temple'];
const lower = q => q[0].toLowerCase() + q.slice(1), first = q => q[0].toUpperCase() + q.slice(1);
const clean = (q, n) => String(q === undefined || q === null ? '' : q).replace(/[<>{}\[\]\u2014]/g, '').replace(/\s+/g, ' ').trim().slice(0, n);
const LV = { wooden: 1, stone: 2, iron: 3, diamond: 4, netherite: 5 };

Sim.use('gods', k => {
  const { rnd, ri, has, pick, log, at, because, life, say, cool, seedAt, clamp, dist, age, yrs } = k, year = k.year;
  let last = null, pend = null, odd = []; // never saved: the copy from before the latest nudge, and natural oddities waiting for the end of this month
  const G = () => k.S().gods, god = t => t.god || (t.god = {}), open = () => G().prayers.filter(q => q.state === 'open');
  const setup = () => { const S = k.S(), g = S.gods = S.gods || {}; if (g.ten === undefined) g.ten = 20; g.prayers = g.prayers || []; g.nid = g.nid || 0; g.miss = g.miss || 0; g.old = g.old || null; g.bad = g.bad === undefined ? -99 : g.bad; return g; };

  /* ---------- 1. storyteller ---------- */
  const EASE = { plague: 40, fight: 35, drought: 22, abandon: 12, secede: 8, hungry: 5, exodus: 5, lostskill: 3, star: 5, ousted: 3 };
  const young = () => { const S = k.S(), Y = year(); return Y < 90 && (S.people.length < 45 || S.tl.filter(t => t.hungry > 1).length * 2 >= S.tl.length); };
  const resting = () => year() - G().bad <= 3;
  function disaster(v, { kind }) {
    const lean = .4 + G().ten / 83; if (kind === 'star') return v * (.7 + G().ten / 160); // a star is only odd, so it needs no rest
    return resting() || young() ? 0 : kind === 'fight' ? v : v * lean;
  }
  function pace() {
    const S = k.S(), g = G(), Y = year(), quiet = Y - S.big; g.ten = Math.round(clamp(g.ten + (1.6 + Math.min(5, quiet * 1.2)) * (1 - g.ten / 130), 0, 100) * 10) / 10;
    if (Y - g.bad <= 2 && Y > g.bad && has(.35)) { // after something bad, somebody is kind
      const hit = S.tl.filter(t => t.food < t.pop * .5 && t.pop > 4), t = hit[0] && hit.sort((a, b) => a.food / a.pop - b.food / b.pop)[0]; if (!t) return;
      const u = S.tl.filter(o => o !== t && o.food > o.pop * 1.1 && dist(o, t) < 34).sort((a, b) => dist(a, t) - dist(b, t))[0]; if (!u || !cool('godaid', 12)) return;
      const q = Math.min(u.food * .15, t.pop * .5); u.food -= q; t.food += q; const r = u.clan !== t.clan && k.rel(u.clan, t.clan); if (r) r.v = Math.min(100, r.v + 6);
      log(2, 'trade', say('godaid', [`A cart of bread from ${u.n} turned up in ${t.n} with no note.`, `${u.n} sent ${t.n} a cart of food and pretended it was a mistake.`, `${t.n} was having a bad year, so ${u.n} sent over its second best potatoes.`]), at(t, { ty: 'aid', T: [u.id], C: [...new Set([u.clan, t.clan])], by: because(t, 'plague', 'drought', 'hungry'), w: `food for ${Math.round(q)} people for a year` }));
    }
  }

  /* ---------- 2. prayers ---------- */
  const WHY = {
    hungry: ['harvest', (p, t) => [`${p} of ${t} asks for one good harvest. The stores are empty and so is the soup.`, `${p} of ${t} stood in an empty barn and asked for a harvest, any harvest.`, `${t} has nothing left but beetroot tops. ${p} asks whoever is listening for a good harvest.`]],
    dry: ['harvest', (p, t) => [`There has been no rain in ${t}. ${p} asks for a decent harvest anyway, if that is not too much trouble.`, `${p} of ${t} has asked the sky for a harvest, and apologised for what was said to it last week.`]],
    sick: ['people', (p, t) => [`${t} is too quiet since the sickness. ${p} asks for a few new faces.`, `${p} of ${t} has laid three extra places at the table and asks for somebody to fill them.`]],
    vote: ['lightning', (p, t) => [`${t} votes soon. ${p} asks for a sign, preferably a loud one.`, `${p} would like to be mayor of ${t} and asks for lightning. Nobody is to be hurt.`]],
    wed: ['people', (p, t) => [`${p} of ${t} has met everyone there is to meet, and is related to most of them. They ask for some strangers.`, `${p} of ${t} would like to get married, and asks for somebody to turn up.`, `${p} of ${t} asks for new people. Tall would be nice, but they are not fussy.`]],
    skill: ['star', (p, t) => [`Nobody in ${t} remembers how to make the good tools. ${p} asks for something from the sky to start from.`, `${p} of ${t} has been hitting a rock with another rock, and asks for a lump of iron.`]],
    leave: ['settle', (p, t) => [`${p} of ${t} wants to found a town and asks to be shown where.`, `${p} is tired of hearing ${t} through the wall and asks for an empty valley.`]],
    craft: ['star', (p, t) => [`${p} of ${t} wants to make something that lasts, and asks for a bit of falling star to make it from.`, `${p} of ${t} asks for a star. A small one would do.`]],
    sign: ['lightning', (p, t) => [`${p} of ${t} has stood on a hill all night and asks for a sign.`, `${p} of ${t} would like some lightning, to settle an argument about whether anybody is up there.`]] };
  function ask() {
    const S = k.S(), g = G(), Y = year(); const gap = Y - (g.asked || 0), calm = gap >= (g.miss > 4 ? 10 : 6); if (Y < 8 || open().length >= 3 || gap < 3 || !has(.45)) return; // people who are never answered ask less
    const free = S.tl.filter(t => t.pop > 6 && Y - (t.god && t.god.ask || -99) > 22 && !g.prayers.some(q => q.state === 'open' && q.t === t.id)); if (!free.length) return;
    const recent = (t, ty, n) => because(t, ty).some(id => Y - S.evy[id] <= n), L = [], room = t => !t.cap || t.pop < t.cap * 1.3;
    for (const t of free) {
      if (t.hungry > 1 && !t.bless) L.push([t, 'hungry', 5]); if (S.dry && !t.bless && Math.hypot(S.dry.x - t.x, S.dry.y - t.y) < S.dry.r) L.push([t, 'dry', 3]);
      if (recent(t, 'plague', 2) && room(t)) L.push([t, 'sick', 3]); if (recent(t, 'lostskill', 4) && t.tool < 4) L.push([t, 'skill', 3]);
    }
    const u = pick(free), R = k.residents(u), one = f => { const c = R.filter(f); return c.length ? pick(c) : null; }; let who = {}; if (!calm && !L.length) return; // real trouble doesn't wait for a polite gap
    const single = one(p => !p.sp && age(p) >= 24 && age(p) < 42 && !R.some(c => !c.sp && c.s !== p.s && age(c) >= 18 && age(c) < 50 && Math.abs(age(c) - age(p)) < 14 && !k.kin(p, c))); if (single && calm && room(u)) { who.wed = single; L.push([u, 'wed', 1]); }
    if (calm && has(.75)) { if (u.gov === 'vote' && u.ld && Y - u.ly === 3) L.push([u, 'vote', 1]); const a = one(p => p.g === 'town' && !p.gd && age(p) > 20 && age(p) < 50); if (a && u.pop > 14 && S.tl.length < 20) { who.leave = a; L.push([u, 'leave', 1]); } const b = one(p => p.g === 'craft' && !p.gd && age(p) > 25 && age(p) < 60); if (b) { who.craft = b; L.push([u, 'craft', .7]); } const d = one(p => p.tr.devout > .75 && age(p) > 16); if (d) { who.sign = d; L.push([u, 'sign', .7]); } }
    if (!L.length) return; let q = rnd() * L.reduce((a, l) => a + l[2], 0), l = L[0]; for (l of L) { q -= l[2]; if (q <= 0) break; } const [t, r] = l;
    let p = t === u && who[r]; if (!p) { const c = k.residents(t).filter(p => age(p) > 16 && (r !== 'vote' || (p.id !== t.ld && age(p) > 25 && p.tr.bold > .4))).sort((a, b) => b.tr.devout - a.tr.devout); if (!c.length) return; p = c[ri(Math.min(4, c.length))]; }
    const [want, tx] = WHY[r], text = say('pray' + r, tx(p.n, t.n)), until = r === 'vote' ? t.ly + 4 : r === 'dry' ? Y + 1 : Y + 3 + ri(3); g.asked = Y; god(t).ask = Y;
    const e = log(1, 'god', text, at(t, { ty: 'prayer', P: [p.id], by: because(t, { hungry: 'hungry', dry: 'drought', sick: 'plague', skill: 'lostskill', vote: 'leader' }[r] || 'prayer'), w: `they will wait until year ${until}` }));
    g.prayers.push({ id: ++g.nid, t: t.id, p: p.id, n: p.n, text, want, r, y: Y, until, state: 'open', e: e.id }); while (g.prayers.length > PRAY) { const i = g.prayers.findIndex(q => q.state !== 'open'); g.prayers.splice(i, 1); }
  }
  const THANKS = {
    lightning: ['They have asked for a slightly smaller one next time.', 'Three people fainted and one of them did it twice.', 'The hill has been swept and given a chair.'], harvest: ['The first loaf was left on a wall, for whoever it was.', 'A turnip has been set aside in gratitude.', 'They cheered at a field for some time.'],
    people: ['The newcomers were given cake and a great many questions.', 'Everybody has put on a clean shirt.', 'A thank you note was left out in the rain, where it could be read.'], settle: ['The first chimney was built facing up, as a courtesy.', 'They took the good kettle with them, and said thank you to the sky.'], star: ['It has been polished daily.', 'A thank you was shouted upwards, loudly, in case of distance.', 'It has its own cushion.'] };
  function answer(q, ev, luck) {
    const S = k.S(), t = S.towns[q.t], g = god(t), p = k.idx().get(q.p), Y = year(); q.state = luck ? 'luck' : 'answered'; g.dev = Math.round(clamp((g.dev || 0) + (luck ? 10 : 30), 0, 100)); if (!luck) G().miss = 0; let n = 0;
    const f = p && p.f || t.f; for (const o of k.residents(t)) if (age(o) > 10) { if (has(.5)) o.tr.devout = clamp(o.tr.devout + (luck ? .01 : .03), 0, 1); if (f && !o.f && n < (luck ? 1 : 5) && o.tr.devout > .45 && has(.4)) { o.f = f; n++; } }
    if (luck) { log(1, 'god', say('luck', [`${t.n} got through it without any help, and has thanked the sky anyway.`, `The stores in ${t.n} filled up by themselves. ${q.n} is taking the credit for asking.`]), at(t, { ty: 'luck', P: [q.p], by: [q.e] })); return; }
    g.slack = Y + 6; if (q.r === 'skill') g.hint = { lv: Math.min(3, t.tool + 1), until: Y + 10 }; if (q.r === 'vote') g.vote = { p: q.p, until: Y + 3 }; if (p) life(p, `asked for ${AID[q.want]} and got it`);
    log(cool('answered', 4) ? 2 : 1, 'god', `${say('ans', [`${q.n} asked for ${AID[q.want]} and got it.`, `${t.n} got what ${q.n} asked for.`, `Somebody was listening to ${q.n} after all.`])} ${say('thx' + q.want, THANKS[q.want])}${has(.35) ? ` Work in ${t.n} has slowed down a little, now that asking is an option.` : ''}`, at(t, { ty: 'answered', P: [q.p], by: [q.e, ...ev], w: n ? `${n} more ${n === 1 ? 'person believes' : 'people believe'} now` : '' }));
  }
  function overdue() {
    const S = k.S(), Y = year();
    for (const q of G().prayers) if (q.state === 'open') {
      const t = S.towns[q.t]; if (!t || t.end) { q.state = 'gone'; continue; } if (Y <= q.until) continue;
      if ((q.r === 'hungry' || q.r === 'dry') && !t.hungry && t.food > t.pop * .8) { answer(q, [], 1); continue; }
      q.state = 'ignored'; G().miss++; const g = god(t), R = k.residents(t).filter(p => p.f && age(p) > 12);
      const lose = R.length < 4 || has(.62) ? [] : R.filter(p => has(.28 * (1.3 - p.tr.devout))).slice(0, 8);
      if (!lose.length) { g.self = Y + 10; log(1, 'god', say('cope', [`Nothing came, so ${t.n} rolled up its sleeves.`, `${q.n} of ${t.n} got no answer, and has started a list of things to do instead.`, `${t.n} waited for ${AID[q.want]} until it got bored, and then went back to work.`, `Nobody answered ${q.n}. ${t.n} is managing, rather smugly.`]), at(t, { ty: 'unanswered', P: [q.p], by: [q.e], w: 'they work slightly harder for ten years' })); }
      else { const n = lose.length; for (const p of lose) p.f = 0; g.dev = Math.max(0, (g.dev || 0) - 15); log(1, 'god', say('doubt', [`${q.n} of ${t.n} got no answer, and some people have stopped asking.`, `There was no reply in ${t.n}. A few candles have been put back in the drawer.`, `${t.n} asked for ${AID[q.want]} and got weather. Some have drawn conclusions.`]), at(t, { ty: 'unanswered', P: [q.p], by: [q.e], w: `${n} ${n === 1 ? 'person' : 'people'} stopped believing` })); }
    }
  }

  /* ---------- 3. wrong lessons ---------- */
  function near(t, i) { // the few people closest to where it happened
    const S = k.S(), x = i % k.W, y = i / k.W | 0, b = S.bl[i], R = k.residents(t).filter(p => age(p) >= 4), o = []; if (R.length > 90) R.length = 90;
    for (const p of R) { const j = p.h >= 0 && !p.j ? p.h : p.j ? k.workplace(p) : t.x + t.y * k.W; o.push([b && b.f === p.id ? -1 : Math.hypot(j % k.W - x, (j / k.W | 0) - y) + (p.id % 7) * .1, p]); }
    return o.sort((a, b) => a[0] - b[0]).slice(0, 10).map(a => a[1]);
  }
  const doing = p => { const a = age(p), own = ACTS.filter(q => q[1] !== any && q[1](p, a)), used = G().used || [], new1 = L => L.filter(q => !used.includes(q[0])), all = ACTS.filter(q => q[1](p, a)), L = new1(own).length && has(.8) ? new1(own) : new1(all).length ? new1(all) : all; return L.length ? pick(L) : null; }; // prefer something nobody has been caught doing lately
  function lesson(t, i, kind, ev) {
    if (!t || t.end) return; const g = god(t), Y = year(), N = near(t, i); if (N.length < 3) return; const les = g.les = (g.les || []).filter(l => Y - l.y < 60);
    let p = N[0], a = null, l = null; // people look hardest for what they already believe
    if (les.length && has(.75)) for (const q of N) { l = les.find(l => ACT[l.a] && ACT[l.a][1](q, age(q))); if (l) { p = q; a = ACT[l.a]; break; } }
    if (!a) { a = doing(p); if (!a) { p = N.find(q => age(q) >= 12); if (!p) return; a = doing(p); } l = les.find(l => l.a === a[0]); }
    const when = WHEN[kind], T = t.n, n = p.n, d = l ? l.d : has(kind === 'lightning' || kind === 'drought' ? .3 : .8) ? 1 : -1, by = [...ev.slice(0, 2)]; life(p, `was ${a[2]} when ${when}`);
    const law = (t.laws2 || []).find(q => q.a === a[0]);
    if (law) { law.s = Y; log(1, 'god', say('proof', [`${n} of ${T} was ${a[2]} when ${when}. ${T} considers its law about that fully proven.`, `When ${when}, ${n} was ${a[2]}. People in ${T} nodded at each other for the rest of the day.`]), at(t, { ty: 'lesson', P: [p.id], by: [...by, law.e], w: 'the same coincidence again' })); return; }
    if (l) { l.v++; l.y = Y; if (has(l.v > 2 ? 1 : .8)) { pass(t, l, a, p, when, by); return; } } else { l = { a: a[0], d, v: 1, y: Y, e: 0 }; les.push(l); if (les.length > 5) les.shift(); const U = G().used = G().used || []; U.push(a[0]); if (U.length > 14) U.shift(); }
    const e = log(cool('lesson', 7) ? 2 : 1, 'god', d > 0 ? say('more', [
      `${n} of ${T} was ${a[2]} when ${when}. By evening there was a queue to try it.`,
      `When ${when}, ${n} of ${T} happened to be ${a[2]}. ${T} has decided that one caused the other.`,
      `${n} was ${a[2]} in ${T} when ${when}. Nobody can prove it wasn't that, so they are all doing it now.`,
      `Just as ${when}, ${n} of ${T} was ${a[2]}. ${n} has been asked to keep going.`,
      `Asked what they were doing when ${when}, ${n} of ${T} admitted to ${a[2]}. Lessons are available.`,
      `${T} has looked into it carefully. ${n} was ${a[2]} when ${when}, and that is good enough for ${T}.`,
      `${n} of ${T} was ${a[2]} when ${when}, and has been bought dinner by several people who would like it to happen again.`]) : say('ban', [
      `${n} of ${T} was ${a[2]} when ${when}. They have been asked not to do it again.`,
      `When ${when}, ${n} of ${T} was ${a[2]}. Everybody remembers looking at ${n}.`,
      `${n} was ${a[2]} in ${T} when ${when}. ${n} says it was a coincidence, which is what they would say.`,
      `Just as ${when}, ${n} of ${T} was ${a[2]}. Mothers now use this as an example.`,
      `${T} needed somebody to blame when ${when}. ${n} was ${a[2]} at the time, so that settled it.`,
      `${n} of ${T} was ${a[2]} when ${when}, and has promised to take up something quieter.`]), at(t, { ty: 'lesson', P: [p.id], by: [...by, l.e], w: l.v > 1 ? `the same coincidence, ${l.v} times now` : 'one coincidence' }));
    l.e = e.id;
  }
  function pass(t, l, a, p, when, by) {
    const text = a[l.d > 0 ? 3 : 4], T = t.n, n = p.n, X = t.laws2 = t.laws2 || []; if (X.length >= LAWS) repeal(t, X.slice().sort((a, b) => a.y - b.y)[0], 1);
    const e = log(cool('oddlaw', 8) ? 2 : 1, 'town', say('oddlaw', [
      `${n} of ${T} was ${a[2]} when ${when}. That makes ${l.v === 2 ? 'twice' : l.v + ' times'}, so it is the law now: ${lower(text)}.`,
      `It happened again. ${n} was ${a[2]} when ${when}, and ${T} has written it down as law. ${text}.`,
      `Once is chance, and ${T} doesn't believe in chance twice. ${n} was ${a[2]} when ${when}, and there is a new law. ${text}.`,
      `${T} held a short meeting about ${n}, who was ${a[2]} when ${when}. New law: ${lower(text)}.`]), at(t, { ty: 'oddlaw', P: [p.id], by: [...by, l.e], w: `the same coincidence ${l.v === 2 ? 'twice' : l.v + ' times'}` }));
    X.push({ text, y: year(), e: e.id, a: a[0], d: l.d, x: a[l.d > 0 ? 5 : 6].slice() }); t.god.les = t.god.les.filter(q => q !== l);
  }
  function repeal(t, q, full) {
    t.laws2 = t.laws2.filter(o => o !== q); const x = lower(q.text), T = t.n, age = year() - q.y;
    log(cool('repeal', 25) ? 2 : 1, 'town', full ? `${T} ran out of room on the law stone and scratched out an old one: ${x}.` : say('repeal', [`${T} has dropped an old law, that ${x}. Nobody could remember why it was there.`, `After ${yrs(age)}, ${T} no longer insists that ${x}. Nothing happened. They waited a week to be sure.`, `Somebody in ${T} asked why ${x}. There was a long silence, and then there was one law fewer.`]), at(t, { ty: 'repeal', by: [q.e], w: `it had stood for ${yrs(age)}` }));
  }
  const eff = (t, key, v, add) => { if (t.laws2) for (const q of t.laws2) if (q.x && q.x[0] === key) v = add ? v + q.x[1] : v * q.x[1]; return v; };
  const effort = (t, a, b) => { const g = t.god; if (!g) return 1; const Y = year(); return (g.slack >= Y ? a : 1) * (g.self >= Y ? b : 1); };

  /* ---------- 4. without you ---------- */
  function view(S, idx, base) { // everything the comparison needs, copied out so the world can carry on
    const o = { y: Math.floor(S.m / 12) + 1, m: S.m, pop: S.people.length, towns: new Map(), clans: [], faiths: [], people: new Map(), dead: {}, gone: new Set() };
    const u = id => { const p = idx.get(id); return p ? p.u : 0; }, N = id => { const p = idx.get(id); return p ? p.n : ''; };
    for (const t of Object.values(S.towns)) o.towns.set(t.u, { n: t.n, x: t.x, y: t.y, y0: t.y0, end: t.end || 0, pop: t.pop, peak: t.peak, clan: S.clans[t.clan] ? S.clans[t.clan].n : '', ld: u(t.ld), ldn: N(t.ld) });
    const pop = {}; for (const p of S.people) pop[p.town] = (pop[p.town] || 0) + 1; for (const t of S.tl) o.towns.get(t.u).pop = pop[t.id] || 0;
    for (const c of Object.values(S.clans)) if (!c.end) o.clans.push(c.n); const f = {}; for (const p of S.people) if (p.f) f[p.f] = 1; for (const i in f) o.faiths.push(S.faiths[i].n);
    for (const p of S.people) o.people.set(p.u, { n: p.n, b: p.b, s: p.s, town: S.towns[p.town].n, sp: u(p.sp), spn: N(p.sp), kids: p.kids.length, note: p.note || '', j: p.j });
    for (const id in S.dead) { const d = S.dead[id]; o.gone.add(d.n + '|' + d.b); if (base[id]) o.dead[base[id]] = { n: d.n, b: d.b, d: d.d, note: d.note || '' }; } return o;
  }
  function compare(A, B) { // A is what happened, B is the world left alone
    const L = [], add = (g, v, q) => L.push([g, v, q]), only = (a, b) => a.filter(n => !b.includes(n)), liveT = o => [...o.towns.entries()].filter(e => !e[1].end), z = {};
    const tA = liveT(A), tB = liveT(B), near = (t, o) => { const c = o.map(e => e[1]).filter(q => q.n !== t.n).sort((a, b) => dist(a, t) - dist(b, t))[0]; return c ? ` near ${c.n}` : ''; }, towns = { onlyHere: [], onlyThere: [], clan: [] }, leaders = [], people = { onlyHere: 0, onlyThere: 0, both: 0 };
    for (const [u, t] of tA) { const o = B.towns.get(u); if (!o) { towns.onlyHere.push(t.n); add('t', 50 + t.pop / 4, `${t.n}, home to ${t.pop} ${t.pop === 1 ? 'person' : 'people'}, would never have been founded.`); } else if (o.end) { towns.onlyHere.push(t.n); add('t', 60 + t.pop / 4, `${t.n} would have been empty since year ${o.end}.`); }
      else { if (o.clan !== t.clan) { towns.clan.push({ n: t.n, here: t.clan, there: o.clan }); add('c', 34, `${t.n} would belong to the ${o.clan}, not the ${t.clan}.`); } if (t.ld !== o.ld && (t.ldn || o.ldn)) { leaders.push({ town: t.n, here: t.ldn, there: o.ldn }); add('l', 30 + t.pop / 5, !o.ldn ? `Nobody would be in charge of ${t.n}. Here it is ${t.ldn}.` : !t.ldn ? `${o.ldn} would be in charge of ${t.n}, where nobody is now.` : `${o.ldn} would lead ${t.n} instead of ${t.ldn}.`); } } }
    for (const [u, t] of tB) { const o = A.towns.get(u); if (o && !o.end) continue; towns.onlyThere.push(t.n); add('t', 52 + t.pop / 4, o ? `${t.n} would still be standing, with ${t.pop} ${t.pop === 1 ? 'person' : 'people'} in it.` : `There would be a town called ${t.n}${near(t, tA)}, founded in year ${t.y0}.`); }
    const yr = m => Math.floor(m / 12), ag = (p, m) => yr(m - p.b), star = p => /first two|first |founded|led|gave|split|spoke/.test(p.note) ? 25 : p.note ? 14 : 0;
    for (const [u, p] of A.people) { const q = B.people.get(u); if (!q) { people.onlyHere++; const d = B.dead[u]; if (d) add('p', 40 + star(p) + Math.max(0, 50 - yr(d.d - d.b)) / 3, `${p.n} of ${p.town} is alive at ${ag(p, A.m)}, but would have died in year ${yr(d.d) + 1}, aged ${yr(d.d - d.b)}.`); else if (p.note && !B.gone.has(p.n + '|' + p.b)) add('b', 22 + star(p), `${p.note.includes(p.town) ? p.n : `${p.n} of ${p.town}`}, ${p.note}, would never have been born.`); }
      else { people.both++; if (p.s && p.sp !== q.sp && (p.sp || q.sp)) add('w', 20 + star(p) + p.kids, p.sp && q.sp ? `${p.n} of ${p.town} would have married ${q.spn}, not ${p.spn}.` : p.sp ? `${p.n} of ${p.town} would not have ${p.spn} to come home to.` : `${p.n} of ${p.town} would be married to ${q.spn}.`); else if (p.town !== q.town) add('m', 14 + star(p), `${p.n} would be living in ${q.town} rather than ${p.town}.`); } }
    for (const [u, p] of B.people) if (!A.people.has(u)) { people.onlyThere++; const d = A.dead[u]; if (d) add('p', 42 + star(p) + Math.max(0, 50 - yr(d.d - d.b)) / 3, `${p.n}, who died in year ${yr(d.d) + 1}, would still be alive at ${ag(p, B.m)}${p.town ? `, living in ${p.town}` : ''}.`); }
    for (const u in A.dead) { const a = A.dead[u], b = B.dead[u]; if (b && Math.abs(a.d - b.d) > 119) add('p', 24 + star(a) + Math.abs(a.d - b.d) / 40, `${a.n} died at ${yr(a.d - a.b)}, and would have ${a.d > b.d ? 'only got to' : 'lived to'} ${yr(b.d - b.b)}.`); }
    const clans = { onlyHere: only(A.clans, B.clans), onlyThere: only(B.clans, A.clans) }, faiths = { onlyHere: only(A.faiths, B.faiths), onlyThere: only(B.faiths, A.faiths) };
    for (const n of clans.onlyHere) add('c', 48, `There would be no ${n} clan.`); for (const n of clans.onlyThere) add('c', 47, `There would be a clan called the ${n}.`); for (const n of faiths.onlyHere) add('f', 38, `Nobody would believe in ${k.the(n)}.`); for (const n of faiths.onlyThere) add('f', 37, `Some people would believe in ${k.the(n)}.`);
    const lines = []; if (Math.abs(A.pop - B.pop) > Math.max(9, A.pop * .06)) lines.push(`There would be ${B.pop} people instead of ${A.pop}.`);
    for (const cap of [1, 2, 6]) for (const [g, , q] of L.slice().sort((a, b) => b[1] - a[1] || (a[2] < b[2] ? -1 : 1))) if (lines.length < 6 && (z[g] || 0) < cap && !lines.includes(q)) { z[g] = (z[g] || 0) + 1; lines.push(q); }
    const sum = o => ({ pop: o.pop, towns: [...o.towns.values()].filter(t => !t.end).length, clans: o.clans.length, faiths: o.faiths.length });
    if (!lines.length) lines.push('Nothing would be any different. They hardly noticed.');
    return { y: A.y, here: sum(A), there: sum(B), same: !L.length && A.pop === B.pop, towns, clans, faiths, leaders, people, lines };
  }
  function without(json, years, onDone, opts) {
    const O = opts || {}, from = last && (!json || json === last.json) ? last : null; json = json || (last && last.json); const fail = e => { if (onDone) onDone(null, e); return { cancel() {}, done: true, result: null }; }; if (!json) return fail(new Error('Nothing has been nudged yet.'));
    let base, A, end, here = null, there = null, now = null, live; const more = clamp(Math.round(+years || 0), 0, 500) * 12;
    try { base = typeof json === 'string' ? JSON.parse(json) : JSON.parse(JSON.stringify(json)); const S = k.S(); end = S.m + more; if (base.seed !== S.seed || base.m > S.m) return fail(new Error('That copy is from another world.')); const ids = {}; for (const p of base.people) ids[p.id] = p.u; live = ids; if (more) now = k.save(); else A = view(S, k.idx(), ids); } catch (e) { return fail(e); }
    const h = { done: false, progress: 0, result: null, cancel() { h.done = true; } }, m0 = base.m, total = Math.max(1, end - m0 + more); let did = 0; // opening a world is the slowest single step, so each gets a turn of its own
    const prep = () => { if (!there) { there = Sim.make(); there.load(base); return true; } if (now) { here = Sim.make(); here.load(now); now = null; return true; } return false; };
    const one = () => { if (there.S().m < end) { there.step(); did++; return true; } if (here && here.S().m < end) { here.step(); did++; return true; } return false; };
    const fin = () => { h.result = compare(A || view(here.S(), here.idx(), live), view(there.S(), there.idx(), live)); h.result.from = from ? { k: from.k, y: from.y, m: from.m, town: from.town, text: from.text } : { y: Math.floor(m0 / 12) + 1 }; h.progress = 1; h.done = true; if (onDone) onDone(h.result); };
    if (O.sync) { while (prep()); while (one()); fin(); return h; }
    const tick = () => { if (h.done) return; try { if (prep()) { setTimeout(tick, 0); return; } const t0 = Date.now(); let on = true; while ((on = one()) && Date.now() - t0 < (O.slice || 12)); h.progress = did / total; if (O.onProgress) O.onProgress(h.progress); if (on) setTimeout(tick, 0); else fin(); } catch (e) { h.done = true; if (onDone) onDone(null, e); } };
    setTimeout(tick, 0); return h;
  }

  /* ---------- 5. the world before ---------- */
  function legacy() {
    const S = k.S(), Y = year(); if (Y < 100) return null; const T = Object.values(S.towns), id = k.idx();
    const items = S.items.slice().sort((a, b) => (b.h ? 0 : 8) + b.n2 * 2 + (Y - b.y) / 100 - (a.h ? 0 : 8) - a.n2 * 2 - (Y - a.y) / 100 || a.id - b.id).slice(0, 5).map(i => { const p = i.h && id.get(i.h), t = S.towns[p ? p.town : i.at]; return { name: clean(i.name, 60), by: clean(i.by, 20), y: i.y, x: t ? t.x : 48, z: t ? t.y : 48 }; });
    const towns = [...T.filter(t => t.end).sort((a, b) => b.peak - a.peak || a.id - b.id).slice(0, 3), ...S.tl.slice().sort((a, b) => b.peak - a.peak || a.id - b.id)].slice(0, 6).map(t => ({ n: clean(t.n, 20), x: t.x, z: t.y }));
    const f = Object.values(S.faiths).sort((a, b) => b.max - a.max || a.id - b.id)[0], seen = new Set(S.found), who = S.found.slice(0, 1).map(n => ({ n: clean(n, 20), w: 'one of the first two' }));
    const rank = p => /first/.test(p.note) ? 2 : /founded|gave/.test(p.note) ? 1 : 0; for (const p of [...S.people, ...Object.values(S.dead)].filter(p => p.note && !/made it|dead/.test(p.note)).sort((a, b) => rank(b) - rank(a) || b.b - a.b)) if (who.length < 3 && !seen.has(p.n)) { seen.add(p.n); who.push({ n: clean(p.n, 20), w: clean(p.note, 60) }); }
    return { v: 1, seed: S.seed, y: Y, items, towns, faith: f ? { s: f.s, n: clean(f.n, 50), creed: clean(f.creed, 80) } : null, who };
  }
  function bury(L) {
    if (typeof L === 'string') { try { L = JSON.parse(L); } catch (e) { return; } } if (!L || typeof L !== 'object' || !(L.y >= 1)) return; const S = k.S(), ter = k.ter(), W = k.W, list = a => Array.isArray(a) ? a.slice(0, 6) : [], used = [], int = (v, d) => Number.isFinite(+v) ? Math.round(+v) : d; seedAt(7301);
    const spot = o => { const X = clamp(int(o.x, 48), 0, W - 1), Z = clamp(int(o.z, 48), 0, k.H - 1), ok = i => k.buildable(i) && ter.size[ter.comp[i]] > 120 && Math.hypot(i % W - S.tl[0].x, (i / W | 0) - S.tl[0].y) > 7 && used.every(j => Math.hypot(i % W - j % W, (i / W | 0) - (j / W | 0)) > 3); let i = X + Z * W, r = 2; for (let n = 0; n < 900 && !ok(i); n++) { r += .06; i = clamp(X + Math.round((rnd() - .5) * 2 * r), 0, W - 1) + clamp(Z + Math.round((rnd() - .5) * 2 * r), 0, k.H - 1) * W; } if (!ok(i)) return null; used.push(i); return { x: i % W, z: i / W | 0 }; };
    const put = (a, f) => a.map(o => { const q = o && spot(o); return q ? { ...f(o), ...q, found: 0 } : null; }).filter(q => q && (q.n || q.name)), fa = L.faith;
    G().old = { y: int(L.y, 100), seed: int(L.seed, 0), towns: put(list(L.towns), o => ({ n: clean(o.n, 20) })), items: put(list(L.items).slice(0, 5), o => ({ name: clean(o.name, 60), by: clean(o.by, 20) || 'nobody', y: int(o.y, 1) })),
      faith: fa && SUBJECTS.includes(fa.s) ? { s: fa.s, n: /^The [A-Z][\w' -]+$/.test(clean(fa.n, 50)) ? clean(fa.n, 50) : '', creed: clean(fa.creed, 80), found: 0 } : null, who: list(L.who).slice(0, 3).map(o => ({ n: clean(o && o.n, 20), w: clean(o && o.w, 60) })).filter(o => o.n) };
  }
  function dig() {
    const S = k.S(), o = G().old, Y = year(); if (!o || Y < 12 || Y - (o.last || 0) < 7) return; const left = [...o.towns, ...o.items].filter(q => !q.found); if (!left.length) return;
    for (const q of left) {
      const at0 = { x: q.x, y: q.z }, t = S.tl.slice().sort((a, b) => dist(a, at0) - dist(b, at0))[0]; if (!t || t.pop < 6 || dist(t, at0) > 14 + t.tool * 5 + Math.min(20, (Y - t.y0) / 10) || !has(dist(t, at0) < 5 ? .2 : .022)) continue;
      const c = k.residents(t).filter(p => age(p) > 15 && age(p) < 62).sort((a, b) => b.tr.curious - a.tr.curious); if (!c.length) continue; const p = c[ri(Math.min(5, c.length))]; q.found = Y; o.last = Y; if (p.g === 'explore') p.gd = 1;
      const big = cool('oldworld', 1e6) ? 3 : 2, spotAt = { x: q.x, z: q.z, P: [p.id], by: because(t, 'oldfind') };
      if (q.name) {
        const lv = LV[(q.name.match(/the (\w+) \w+$/) || [])[1]] || 0, it = { id: ++S.ni, name: q.name, by: q.by, y: q.y - o.y, h: p.id, n2: 0, l: [[Y, p.n]], old: 1 }; S.items.push(it); if (S.items.length > 60) { const i = S.items.findIndex(i => !i.h && i.n2 < 3); S.items.splice(i < 0 ? 0 : i, 1); }
        life(p, `dug up ${q.name}, which is older than anyone`); p.note = p.note || 'who dug up something older than the world'; const smart = lv > t.tool; if (smart) god(t).hint = { lv, until: Y + 20 };
        log(big, 'craft', `${say('olditem', [`${p.n} of ${t.n} dug up ${q.name}. It says ${q.by} made it. Nobody has ever heard of ${q.by}.`, `${p.n} of ${t.n} hit something with a spade. It was ${q.name}, and it is older than the oldest story anybody knows.`, `Something old came out of the ground near ${t.n}: ${q.name}. ${p.n} has asked everybody who ${q.by} was, twice.`])}${smart ? ' People have been turning it over to see how it was made.' : ''}`, at(t, { ...spotAt, ty: 'oldfind', w: smart ? `${t.n} may work out better tools sooner` : `made ${yrs(Y + o.y - q.y)} ago, before there was anybody` }));
      } else {
        const w = o.who.length ? o.who[o.towns.indexOf(q) % o.who.length] : null, nm = w ? [` ${w.n} is carved over one door, with the words "${w.w}". That can't be right.`, ` One stone is about ${w.n}, ${w.w}. Nobody can place them.`] : [' There is a well, and somebody has left a cup on it.'];
        life(p, `found the ruins of ${q.n}`); p.note = p.note || `who found the ruins of ${q.n}`;
        const e = log(big, 'wild', `${say('oldruin', [`${p.n} of ${t.n} found walls under the grass, and a sign that says ${q.n}. Nobody has ever lived there, as far as anyone knows.`, `There are ruins near ${t.n} that nobody built. ${p.n} scraped the moss off a stone and read the name ${q.n}.`, `${p.n} of ${t.n} fell into a cellar in an empty field. The place was called ${q.n}, by somebody.`])}${say('oldname', nm)}`, at(t, { ...spotAt, ty: 'oldfind', w: 'left over from a world before this one' }));
        const f = o.faith; if (f && !f.found) { const b = c.slice().sort((a, b) => b.tr.devout - a.tr.devout)[0], old = Object.values(S.faiths).some(x => x.c > 0 && x.s === f.s); f.found = Y; if (!old) { const x = k.believe(b, f.s, `There were words on a wall in ${q.n}.`, q.x + q.z * k.W, 0, [e.id]); if (f.n && !Object.values(S.faiths).some(z => z !== x && z.n === f.n)) { if (b.note) b.note = b.note.replace(k.the(x.n), k.the(f.n)); x.n = f.n; } x.old = 1; } else { const x = Object.values(S.faiths).find(x => x.c > 0 && x.s === f.s); for (const o of c) if (!o.f && has(.5)) o.f = x.id; } }
      }
      return;
    }
  }

  /* ---------- hooks ---------- */
  return {
    create(L) { setup(); if (L) bury(L); }, load() { setup(); last = pend = null; odd = []; },
    event(e) { const g = k.S().gods; if (!g || e.k === 'god') return; const v = EASE[e.ty]; if (v) g.ten = Math.max(0, g.ten - v); else if (e.k === 'hard') g.ten = Math.max(0, g.ten - (e.i > 1 ? 8 : 2)); if (e.ty === 'plague' || e.ty === 'drought' || e.ty === 'fight') g.bad = year(); if ((e.ty === 'star' || e.ty === 'drought') && e.T.length) odd.push([e.ty, e.T[0], e.id]); },
    died(p, t, why) { if (why !== 'of old age') { const g = G(); g.ten = Math.max(0, g.ten - Math.min(3, 60 / k.S().people.length)); } },
    before({ k: key, i, r }) { const S = k.S(); if (last && last.at === S.m || pend && pend.at === S.m) return; S.r = r; pend = { json: k.save(), at: S.m, i }; }, // several nudges in one month count as one
    nudge({ k: key, i, t, m, ev }) {
      if (!ev.length) return; const S = k.S(); if (pend && pend.at === S.m) { last = pend; pend = null; } if (last && last.at === S.m) { last.k = key; last.i = i; last.y = year(); last.m = S.m; last.town = t ? t.n : ''; last.text = m; }
      const T = new Set(t ? [t.id] : []); for (const e of S.log.slice(-60)) if (ev.includes(e.id)) for (const n of e.T) T.add(n); seedAt(i, S.m, 71);
      const q = open().find(q => q.want === key && T.has(q.t)), g = G(); if (q && !S.towns[q.t].end) answer(q, ev);
      const of = S.log.slice(-60).find(e => e.ty === 'found' && ev.includes(e.id)), u = key === 'settle' && of ? S.towns[of.T[1]] : t; if (u && (g.lm !== S.m || g.lt !== u.id)) { g.lm = S.m; g.lt = u.id; lesson(u, i, key, ev); }
    },
    townStart(t) { const o = G() && G().old; if (!o) return; const q = o.towns.find(q => q.found && !q.used && Math.hypot(q.x - t.x, q.z - t.y) < 7); if (q && !Object.values(k.S().towns).some(u => u.n === q.n)) { q.used = 1; t.n = q.n; } },
    townEnd(t) { delete t.god; delete t.laws2; },
    year() {
      const S = k.S(); setup(); seedAt(7101, S.m); pace(); for (const [ty, id, ev] of odd.splice(0)) { const t = S.towns[id]; if (t && !t.end) { seedAt(t.u, S.m, 72); lesson(t, t.x + t.y * k.W, ty, [ev]); } }
      seedAt(7102, S.m); overdue(); seedAt(7103, S.m); ask(); seedAt(7104, S.m); dig();
      for (const t of S.tl) { const g = t.god; if (g && g.dev) g.dev = g.dev < 2 ? 0 : Math.round(g.dev * .95); if (t.laws2 && t.laws2.length) { seedAt(t.u, S.m, 73); const q = t.laws2[0]; if (year() - (q.s || q.y) > 25 && has(.03)) repeal(t, q); } }
    },
    f: { disaster,
      crop: (v, { t }) => { const old = young() ? 1.05 : 1; return eff(t, 'crop', v, 0) * effort(t, .97, 1.015) * old; }, wood: (v, { t }) => eff(t, 'wood', v, 0) * effort(t, .93, 1.04), stone: (v, { t }) => eff(t, 'stone', v, 0) * effort(t, .93, 1.04),
      discover: (v, { t }) => { const h = t.god && t.god.hint; return eff(t, 'discover', v, 0) * (.9 + G().ten / 500) * (h && h.lv > t.tool && h.until >= year() ? 1.6 : 1); },
      approval: (v, { t }) => eff(t, 'approval', v, 1), vote: (v, { p, c, t }) => { const g = t.god && t.god.vote; return g && g.p === c.id && g.until >= year() ? v + 14 : v; },
      loyalty: (why, { t }) => { const v = eff(t, 'loyalty', 0, 1); if (v) why['its odd laws'] = v; return why; } },
    last: () => last, without, legacy,
    prayers: () => open(),
    info: {
      person(p) { const o = []; for (const q of G().prayers) if (q.p === p.id && q.state === 'open') o.push(['Asking for', `${AID[q.want]}, before year ${q.until + 1}`]); return o; },
      town(t) {
        const o = [], g = t.god, Y = year(); for (const q of G().prayers) if (q.t === t.id && q.state === 'open') o.push(['Prayer', q.text + ` They will wait until the end of year ${q.until}.`]); for (const q of t.laws2 || []) o.push(['Odd law', `${q.text}, since year ${q.y}.`]);
        if (g) { for (const l of (g.les || []).slice(-2)) if (ACT[l.a]) o.push(['Suspects', `${first(ACT[l.a][2])} ${l.d > 0 ? 'brings luck' : 'brings trouble'}.`]); if (g.slack >= Y) o.push(['Mood', 'Leaving some of the work to you.']); else if (g.self >= Y) o.push(['Mood', 'Getting on with it without you.']); if (g.dev > 24) o.push(['You', g.dev > 60 ? 'They are sure somebody is up there.' : 'They think somebody might be up there.']); } return o;
      },
      clan() { return []; },
      world() {
        const g = G(), n = open().length, o = [['Pace', resting() ? 'Getting over the last bad thing. No new disasters for now.' : young() ? 'Too young to be picked on.' : g.ten < 30 ? 'Eventful enough.' : g.ten < 70 ? 'Ticking along.' : 'Too quiet. Something is probably coming.']]; if (n) o.push(['Prayers', `${n} waiting for an answer.`]);
        if (g.old) { const a = [...g.old.towns, ...g.old.items], f = a.filter(q => q.found).length; if (f) o.push(['The world before', `${f} of its traces dug up so far.`]); } return o;
      } } };
}); }
