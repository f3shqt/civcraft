/* Two Strangers: module 'places'. Seven rules about places and what they keep. See MODULES.md for how modules work.
   1 strange moods  2 houses that rise and fall  3 the last golem  4 homesick forests  5 stacked towns  6 the rediscovery  7 the family oak

   WHAT THE SCREENS SHOULD DRAW (all plain data, nothing here is a new kind in S.bl):
   houses          S.bl[i].lv   0 hut, 1 cottage, 2 house, 3 manor. b.z is always lv + 1, so the present house drawing already works. b.need = what is missing, in plain words ('' when content).
   golems          S.places.golems [{ id, n, i, x, y, t, y0, by, was, alone }]  an iron golem standing on tile i. alone = the year its town emptied (0 while lived in): draw it with moss and a flower.
   replanted trees S.places.trees { tile: kind }  draw instead of terrain's own tree. kinds: 1 oak, 2 birch, 3 spruce, 4 cherry (pink), 5 acacia (flat, orange trunk), 6 dark oak (wide, very dark). Skip tiles with a building or road.
   strata          S.places.strata [{ id, n, x, y, y0, y1, who }]  a low grassy mound with a few stones round (x, y), about 5 tiles wide. Its ruins have gone from S.bl, except wonders. If a living town stands within 8 tiles it is that town's lower layer.
   buried books    S.places.books [{ id, n, x, y, k, f, y0, y1 }]  hidden; at most a small glint at (x, y).
   family oaks     S.places.oaks [{ s, i, x, y, t, a, b, n, y, c, z, br }]  one big oak on tile i. z 1 sapling .. 5 giant. br = boughs [{ n: names, c: living, end: year or 0 }], draw a stump of a branch for each with end.
   golden years    t.gold = the year a town's golden years finish; a warm glow or gold flag while year < t.gold.
   a person in a strange mood has p.md set and an entry in S.places.moods; p.sulk = the month their sulk ends. A masterpiece in S.items has mp: 1 and of: what it was made from. */
{ const Sim = typeof module !== 'undefined' ? require('./sim.js') : window.Sim;
  Sim.use('places', k => {
    const { rnd, has, pick, ri, log, at, because, life, cool, say, year, age, yrs, dist, seedAt, work, W, H, TOOLS, clamp } = k;
    const LV = ['hut', 'cottage', 'house', 'manor'], TREES = ['', 'oak', 'birch', 'spruce', 'cherry', 'acacia', 'dark oak'], OAKS = 24, BOUGHS = 4, SLEEP = 40;
    const P = () => { const S = k.S(); return S.places || (S.places = { moods: [], golems: [], ng: 0, trees: {}, nt: 0, ruins: [], strata: [], books: [], oaks: [], q: [] }); };
    const an = s => (/^[aeiou]/i.test(s) ? 'an ' : 'a ') + s, list = a => a.length < 2 ? a.join('') : a.slice(0, -1).join(', ') + ' and ' + a[a.length - 1];
    const alive = id => k.idx().get(id), name = id => { const p = alive(id), d = k.S().dead[id]; return p ? p.n : d ? d.n : ''; };
    const marked = i => { const q = P(); return q.golems.some(g => g.i === i) || q.oaks.some(o => o.i === i); };
    const open = i => { const S = k.S(); return k.buildable(i) && !S.bl[i] && !S.rd[i] && !marked(i); };
    function corner(t, R) { // a free tile in or beside a town, for something that is not a building
      const own = k.own(); for (let n = 0; n < 80; n++) { const x = t.x + ri(R * 2 + 1) - R, y = t.y + ri(R * 2 + 1) - R; if (x < 1 || y < 1 || x >= W - 1 || y >= H - 1) continue; const i = x + y * W; if (open(i) && (own[i] === t.id || t.end)) return i; } return -1; }
    const put = (o, i) => { o.i = i; o.x = i % W; o.y = i / W | 0; return o; };
    function shift(o) { // somebody built on this spot: move over
      if (!k.S().bl[o.i]) return; for (let r = 1; r < 7; r++) for (let b = -r; b <= r; b++) for (let a = -r; a <= r; a++) { const x = o.x + a, y = o.y + b; if (Math.max(Math.abs(a), Math.abs(b)) === r && x > 0 && y > 0 && x < W && y < H && open(x + y * W)) { put(o, x + y * W); return; } } }

    /* ---------- 1. strange moods ---------- */
    // what they ask for: [name, can this town find it?, take it]
    const has1 = x => !!k.S().mile[x], routes = t => Object.keys(k.S().rt).some(r => !k.S().rt[r].ban && r.split('|').includes('' + t.id));
    const ODDS = [
      ['iron that has been rained on', t => t.iron > 1, t => { t.iron -= 1; }], ['a very flat stone', t => t.stone > 2, t => { t.stone -= 1; }], ['wood from a tree that fell by itself', t => t.wood > 4, t => { t.wood -= 2; }],
      ['a diamond of any size', t => t.diamond > .8, t => { t.diamond -= .4; }], ['blue wool', t => t.tool > 0], ['three left boots', t => t.pop > 30], ['a quiet chicken', t => t.food > t.pop * .8], ['sand from somebody else\'s beach', routes],
      ['a wolf\'s tooth given freely', t => !!t.pet], ['glass with a bubble in it', () => has1('glass')], ['a page nobody has read', () => has1('write')], ['a bell that is out of tune', () => has1('bell')], ['candle ends from the shrine', t => !!t.f],
      ['salt from a stranger', routes], ['soup from a giant mushroom', t => k.S().poi.some(o => o.k === 'mushroom' && o.by[t.clan])], ['clay from the bottom of the well', () => true], ['the longest feather in town', () => true], ['string (but not that string)', () => true] ];
    const THINGS = ['chair', 'spoon', 'door', 'kettle', 'drum', 'lantern', 'bell', 'weathercock', 'ladder', 'chest', 'mask', 'music box'], ADJ = ['singing', 'uncomfortable', 'perfect', 'endless', 'unnecessary', 'glowing', 'three-legged', 'quiet', 'impossible', 'warm', 'honest', 'backward'];
    function moodStart(t, L) {
      const C = L.filter(p => !p.md && age(p) >= 15 && age(p) < 66); if (!C.length) return; let w = 0; for (const p of C) w += p.tr.curious > .6 ? 2 : 1; w *= rnd(); let p = C[0]; for (const q of C) { w -= q.tr.curious > .6 ? 2 : 1; if (w <= 0) { p = q; break; } }
      const need = []; while (need.length < 3) { const i = ri(ODDS.length); if (!need.includes(i)) need.push(i); } p.md = year(); const m = { p: p.id, m0: k.S().m, need, got: [], e: 0 }; P().moods.push(m); life(p, 'was taken by a strange mood');
      if (cool('moodst', 4)) m.e = log(1, 'craft', `${p.n} of ${t.n} ${say('mood', ['has shut the workshop door and will not say why', 'has stopped answering to their name', 'got up in the night and began measuring things', 'has taken over somebody else\'s shed'])}. They want ${list(need.map(i => ODDS[i][0]))}.`, at(t, { ty: 'mood', P: [p.id] })).id;
    }
    function moods() {
      const S = k.S(), q = P(); if (!q.moods.length) return;
      for (const m of q.moods.slice()) {
        const p = alive(m.p), t = p && S.towns[p.town]; if (!p || p.gone || !t || t.end) { q.moods.splice(q.moods.indexOf(m), 1); continue; }
        seedAt(p.u, S.m, 101); for (const i of m.need) if (!m.got.includes(i) && ODDS[i][1](t) && has(.17)) { if (ODDS[i][2]) ODDS[i][2](t); m.got.push(i); }
        if (m.got.length === 3) {
          q.moods.splice(q.moods.indexOf(m), 1); const it = k.heirloom(p, p.k), mats = m.need.map(i => ODDS[i][0]); it.name = `${it.name.split(',')[0]}, the ${pick(ADJ)} ${pick(THINGS)}`; it.mp = 1; it.of = list(mats);
          p.bio[p.bio.length - 1][1] = `made a masterpiece, ${it.name}`; p.sk = 1; p.k = Math.max(p.k, t.tool); p.note = p.note || `who made ${it.name}`; p.w = (p.w || 0) + 4;
          log(cool('master', 22) ? 2 : 1, 'craft', `${p.n} of ${t.n} came out of the workshop with ${it.name}. ${say('master', [`It is made of ${it.of}, and it is the best thing anyone there has seen.`, `It took ${it.of}. Nobody can say how it works, only that it does.`, 'People have been queueing to look at it, and some of them have cried.', 'They slept for two days and have no memory of making it.'])}`, at(t, { ty: 'masterpiece', P: [p.id], by: [m.e] }));
        } else if (S.m - m.m0 >= 12) {
          q.moods.splice(q.moods.indexOf(m), 1); const miss = ODDS[m.need.find(i => !m.got.includes(i))][0]; p.sulk = S.m + 60; life(p, `never got ${miss}, and sulked for years`);
          if (cool('moodno', 6)) log(1, 'craft', `Nobody in ${t.n} could find ${miss}, so ${p.n} has thrown the whole thing down the well and is ${say('sulk', ['not speaking to anyone', 'sitting with their back to the town', 'eating alone, loudly', 'going to be like this for some time'])}.`, at(t, { ty: 'moodfail', P: [p.id], by: [m.e], w: `${m.got.length} of the 3 things found in a year` }));
        }
      }
    }

    /* ---------- 2. houses that rise and fall ---------- */
    // what each level asks for on top of the one below. x = facts about the town, b = the house, o = owner
    function lacks(lv, x, o) { // first thing missing for living at this level, or ''
      if (!o) return 'somebody to live in it'; if (lv > 0 && !x.food) return 'enough to eat'; if (lv > 1 && !x.mat) return 'wood or stone in the stores'; if (lv > 1 && !x.tools) return 'better tools';
      if (lv > 2 && !x.holy) return 'a shrine nearby'; if (lv > 2 && !x.trade) return 'a town to trade with'; if (lv > 2 && o.rich < x.mean * 1.8) return 'a richer owner'; return ''; }
    function houses(by) {
      const S = k.S(), idx = k.idx(), hs = {}, holy = {}, trade = {}; let any = 0;
      for (const i in S.bl) { const b = S.bl[i]; if (b.ruin) continue; if (b.k === 'house') (hs[b.t] = hs[b.t] || []).push(b); else if (b.k === 'shrine' || b.k === 'temple') holy[b.t] = 1; } for (const r in S.rt) if (!S.rt[r].ban) for (const z of r.split('|')) trade[z] = 1;
      for (const t of S.tl) {
        const L = by[t.id], B = hs[t.id]; if (!L || !B) continue; let w = 0, n = 0; for (const p of L) if (age(p) >= 20) { w += p.w || 0; n++; }
        const x = { food: !t.hungry && t.food > t.pop * .12, mat: t.wood + t.stone > 6 + B.length * .9, tools: t.tool >= 2, holy: holy[t.id], trade: trade[t.id], mean: n ? w / n : 0 }; let sum = 0;
        for (const b of B) {
          if (b.lv === undefined || b.z !== b.lv + 1) { b.lv = clamp((b.z || 1) - 1, 0, 3); b.lc = 0; } // it was built, or built up, by its owner
          const p = b.f && idx.get(b.f), s = p && p.sp && idx.get(p.sp), o = p ? { rich: Math.max(p.w || 0, s ? s.w || 0 : 0) } : null; const keep = lacks(b.lv, x, o && { rich: o.rich * 1.25 }), up = b.lv < 3 && !keep ? lacks(b.lv + 1, x, o) : '';
          b.need = keep || up; if (keep) b.lc = Math.min(b.lc || 0, 0) - 1; else b.lc = up || b.lv > 2 ? 0 : Math.max(b.lc || 0, 0) + 1;
          if (b.lc >= 2) { if (b.lv < 1 || t.wood > 9 || t.stone > 9) { if (b.lv > 0) { if (t.wood >= t.stone) t.wood -= 1.5; else t.stone -= 1.5; } b.lv++; b.lc = 0; any = 1; if (b.lv === 3 && p) life(p, 'has the grandest house on the street'); } else b.lc = 2; }
          else if (b.lc <= -3) { b.lc = 0; if (b.lv > 0) { b.lv--; any = 1; } } b.z = b.lv + 1; sum += b.lv; }
        const avg = sum / B.length; if (t.hl === undefined) t.hl = Math.round(avg * 100) / 100; const d = avg - t.hl;
        if (t.pop > 15 && B.length > 5 && Math.abs(d) > .7) { const up = d > 0; t.hl = Math.round(avg * 100) / 100; if (cool('street' + up, 20)) log(cool('streets', 60) ? 2 : 1, 'build', up ? say('rise', [`${t.n} has gone up in the world. There are second floors, and people mention them.`, `Most of ${t.n} has been rebuilt, bigger. The huts are used for hens now.`, `The houses in ${t.n} have got better one by one, until nobody could say when it happened.`]) : say('fall', [`${t.n} is looking tired. Roofs are being mended with other roofs.`, `The good houses in ${t.n} have been let go. Several upstairs are now downstairs.`, `People in ${t.n} have stopped painting their doors.`]),
          at(t, { ty: up ? 'rise' : 'fall', by: up ? because(t, 'market', 'temple', 'tool', 'golden') : because(t, 'hungry', 'plague', 'ban', 'drought', 'lostskill'), w: `on a scale from 0, all huts, to 3, all manors, its homes went from ${(avg - d).toFixed(1)} to ${avg.toFixed(1)}` })); }
      }
      if (any) S.v++;
    }

    /* ---------- 3. the last golem ---------- */
    function golems() {
      const S = k.S(), q = P(), Y = year(); for (const g of q.golems) shift(g); if (q.golems.length >= 16) return;
      for (const t of S.tl) {
        if (t.tool < 3 || t.iron < 20 || t.pop < 16 || t.hungry || Y - t.y0 < 40 || q.golems.some(g => g.t === t.id) || because(t, 'fight').length) continue; seedAt(t.u, S.m, 103); if (!has(.018)) continue; const i = corner(t, 5); if (i < 0) continue;
        const A = S.people.filter(p => p.town === t.id && age(p) > 20 && age(p) < 70), p = A.find(p => p.j === 'smith') || pick(A); if (!p) continue; t.iron -= 16; const n = k.word(S.clans[t.clan].lang, 2).slice(0, 9), first = !q.ng; q.golems.push(put({ id: ++q.ng, n, t: t.id, y0: Y, by: p.n, was: t.n, alone: 0 }, i)); S.v++; life(p, `built ${n}, a golem`); p.note = p.note || `who built ${n} the golem`;
        const e = log(first ? 3 : 2, 'build', `${p.n} of ${t.n} built a golem out of all the spare iron and named it ${n}. ${say('golem', ['It has already picked a flower.', 'It walks round the well once an hour.', 'The children have been told not to climb it. It lets them.', 'Nobody told it what to guard, so it is guarding everything.'])}`, { x: i % W, z: i / W | 0, T: [t.id], P: [p.id], ty: 'golem', by: because(t, 'road', 'market', 'star'), w: `${Math.round(t.iron + 16)} iron in the stores and nothing to be afraid of` }); q.golems[q.golems.length - 1].e = e.id; }
    }

    /* ---------- 4. homesick forests ---------- */
    function treeOf(c) { const S = k.S(); if (!c) return 1; if (!c.tree) { let q = c, n = 0; while (q.from && S.clans[q.from] && !q.tree && n++ < 40) q = S.clans[q.from]; c.tree = q.tree || (q.tree = 1 + (k.mix(q.id, 31) >>> 0) % 6); } return c.tree; } // passed on whenever a clan splits
    function forests() {
      const S = k.S(), q = P(), T = k.ter(), own = k.own(); if (q.nt < 1300) for (const t of S.tl) {
        seedAt(t.u, S.m, 104); const c = S.clans[t.clan], kind = treeOf(c), R = 9; if (t.pop < 8) continue;
        for (let n = 0; n < 9; n++) { const x = t.x + ri(R * 2 + 1) - R, y = t.y + ri(R * 2 + 1) - R; if (x < 0 || y < 0 || x >= W || y >= H) continue; const i = x + y * W, ty = T.type[i]; if ((own[i] && own[i] !== t.id) || (ty !== 3 && ty !== 4) || S.bl[i] || S.rd[i] || q.trees[i] === kind || marked(i) || (T.tree[i] === kind && !q.trees[i])) continue; if (!T.tree[i] && !q.trees[i] && !has(.12)) continue;
          if (!q.trees[i]) q.nt++; q.trees[i] = kind; c.planted = (c.planted || 0) + 1; S.v++; break; }
        if (c.planted >= 45 && !c.grove) { c.grove = year(); log(cool('grove', 40) ? 2 : 1, 'clan', `You can tell ${S.clans[t.clan].n} land from a distance now. ${say('grove', [`They have planted ${TREES[kind]} everywhere, the way it was where they came from.`, `It is all ${TREES[kind]}, and most of the people who planted it had never seen the first wood.`, `Wherever they cut a tree down, ${TREES[kind]} comes up instead.`])}`, at(t, { ty: 'grove', C: [c.id], w: `${c.planted} trees planted` })); }
      }
      if (year() % 10 === 0) { const all = Object.keys(q.trees), free = all.filter(i => S.bl[i] || S.rd[i]); for (const i of free) delete q.trees[i]; q.nt = all.length - free.length; if (q.nt >= 1250) { let n = 200; seedAt(S.m, 105); for (const i of Object.keys(q.trees)) if (n > 0 && !own[i] && has(.6)) { delete q.trees[i]; q.nt--; n--; } for (const i of Object.keys(q.trees)) if (n > 0 && has(.15)) { delete q.trees[i]; q.nt--; n--; } } }
    }

    /* ---------- 5. stacked towns ---------- */
    function addLayer(t, s) { t.layers = t.layers || []; const old = k.S().towns[s.id]; for (const l of [{ id: s.id, n: s.n, y0: s.y0, y1: s.y1 }, ...(old && old.layers || [])]) if (!t.layers.some(q => q.id === l.id)) t.layers.push(l); t.layers.sort((a, b) => b.y1 - a.y1); if (t.layers.length > 5) t.layers.length = 5; } // newest first
    function sink() { // old ruins go under the grass
      const S = k.S(), q = P(), Y = year(); for (const r of q.ruins.slice()) if (Y - r.y >= SLEEP) {
        q.ruins.splice(q.ruins.indexOf(r), 1); const t = S.towns[r.id]; if (!t) continue; const s = { id: t.id, n: t.n, x: t.x, y: t.y, y0: t.y0, y1: t.end || r.y, who: r.who }; q.strata.push(s); if (q.strata.length > 40) q.strata.shift();
        for (const i in S.bl) { const b = S.bl[i]; if (b.t === t.id && b.ruin && b.k !== 'wonder') delete S.bl[i]; } S.v++;
        const u = S.tl.find(u => dist(u, t) <= 8); if (u) addLayer(u, s); log(1, 'town', say('sink', [`The grass has closed over ${t.n}. It is a bumpy field now, and the sheep like it.`, `The last wall of ${t.n} fell over. Nobody was there, so nobody knows which way.`, `There is nothing left of ${t.n} above the ground.`]), at(t, { ty: 'strata', by: because(t, 'abandon') })); }
    }
    function dig(by) { // somebody deepens a cellar
      const S = k.S(), q = P(); for (const t of S.tl) if (t.layers && by[t.id]) {
        seedAt(t.u, S.m, 106); if (!has(.011)) continue; const A = by[t.id].filter(p => age(p) >= 16 && age(p) < 70); if (!A.length) continue; const p = pick(A), ids = t.layers.map(l => l.id), it = S.items.filter(i => !i.h && ids.includes(i.at)), l = pick(t.layers), s = q.strata.find(s => s.id === l.id), book = q.books.find(b => ids.includes(b.id));
        if (book && has(.5)) { read(t, p, book); continue; }
        if (it.length) { const i = pick(it), from = S.towns[i.at]; i.h = p.id; i.at = 0; i.l.push([year(), p.n]); if (i.l.length > 14) i.l.splice(1, 1); life(p, `dug up ${i.name} in a cellar`); log(cool('cellar', 25) ? 2 : 1, 'craft', `${p.n} of ${t.n} was digging a cellar and came up in ${from.n}, or what is left of it. ${i.name} was on a shelf. ${i.by} made it in year ${i.y}.`, at(t, { ty: 'dug', P: [p.id], T: [from.id], by: [...because(from, 'abandon'), ...because(t, 'layers')], w: `${from.n} has been under ${t.n} since year ${l.y1}` })); }
        else if (s && s.who.length) { const w = pick(s.who); life(p, `found an old name in a cellar`); log(cool('cellarname', 30) ? 2 : 1, 'town', `${p.n} of ${t.n} dug a cellar and hit a floor. ${say('floor', [`It belonged to ${l.n}, and somebody called ${w} had scratched their name on it.`, `There was a doorstep from ${l.n} with "${w}" on it. They have put it back in use.`, `Under it was a cup from ${l.n}, marked "${w}, do not touch".`])}`, at(t, { ty: 'cellar', P: [p.id], T: [l.id], by: [...because(S.towns[l.id], 'abandon'), ...because(t, 'layers')] })); } }
    }
    function greet() { // things a new town finds out in its first month, once the founding itself is in the story
      const S = k.S(), q = P(); if (!q.q.length) return; for (const a of q.q) {
        const t = S.towns[a.t]; if (!t || t.end) continue; t.fo = t.ld || S.clans[t.clan].lead || 0; const o = a.o && S.towns[a.o], g = a.g && q.golems.find(g => g.id === a.g); seedAt(t.u, S.m, 107);
        if (g) { log(cool('greet', 60) ? 3 : 2, 'town', `${g.n}, the golem from ${g.was}, was still there when people came to found ${t.n}. ${say('greet', [`It had been alone for ${yrs(a.w)}. It gave the first child it saw a flower.`, `It had kept the paths clear for ${yrs(a.w)}, in case.`, `It followed them round for a week, then stood by the new well as if nothing had happened.`])}`, { x: g.x, z: g.y, T: [t.id, ...(a.o ? [a.o] : [])], ty: 'greet', by: [g.e, ...(o ? because(o, 'abandon') : []), ...because(t, 'found', 'split', 'landed')], w: `${yrs(a.w)} on its own` }); }
        else if (o) log(cool('layers', 40) ? 2 : 1, 'town', `${t.n} stands where ${o.n} used to be. ${say('layers', ['The first cellar came ready dug.', 'The old well was found by somebody\'s goat, and then by the goat\'s owner.', 'Every garden there grows bits of plate.'])}`, at(t, { ty: 'layers', T: [o.id], by: [...because(o, 'abandon', 'strata'), ...because(t, 'found', 'split', 'landed')], w: `${o.n} was left in year ${o.end}` })); }
      q.q = [];
    }

    /* ---------- 6. the rediscovery ---------- */
    function read(t, p, b) {
      const S = k.S(), q = P(), Y = year(); q.books.splice(q.books.indexOf(b), 1); t.gold = Y + 20; const o = S.towns[b.id], old = Y - b.y1; life(p, `found the book of ${b.n}`); p.note = p.note || `who found the book of ${b.n}`;
      const f = b.f.map(i => S.faiths[i]).find(f => f && !S.people.some(q => !q.gone && q.f === f.id)), lv = b.k > t.tool && S.first['t' + (t.tool + 1)] ? t.tool + 1 : 0; let got = say('book', ['It is mostly about drains, and the drains are very good.', 'Half of it is recipes. The other half changed everything.', 'Nobody had thought of doing it that way round.']);
      if (lv) got = `It explains ${TOOLS[lv]} tools, with drawings.`; else if (f) got = `It sets out ${k.the(f.n)}, which nobody had believed in for ${yrs(Math.max(1, Y - (f.end || Y - 1)))}. Some of them do now.`;
      const e = log(cool('redisc', 60) ? 3 : 2, 'craft', `${p.n} of ${t.n} dug up the book of ${b.n}, buried for ${yrs(old)}. ${got}`, at(t, { ty: 'rediscovery', P: [p.id], T: [b.id], by: o ? because(o, 'abandon', 'strata') : [], w: `everything ${b.n} knew when it was left in year ${b.y1}` }));
      if (lv) k.learn(t, p, lv, `${t.n} got ${TOOLS[lv]} tools back out of a book.`); else if (f) { p.f = f.id; let n = 0; for (const r of S.people) if (r.town === t.id && !r.gone && age(r) > 14 && r.tr.devout > .45 && n < 12 && has(.5)) { r.f = f.id; n++; } f.c = n + 1; f.end = 0; f.again = Y; }
      t.ge = e.id; t.gb = b.n;
    }
    function books(by) {
      const S = k.S(), q = P(), Y = year(); for (const t of S.tl) { if (work(t, 'teach') > 0) { const b = t.bk || (t.bk = { y: Y, k: 0, f: [] }); b.k = Math.max(b.k, t.tool); if (t.f && !b.f.includes(t.f)) { b.f.push(t.f); if (b.f.length > 4) b.f.shift(); } }
        else if (!t.bk) { seedAt(t.u, S.m, 111); if (has(.12)) { const u = S.tl.find(u => u.bk && work(u, 'teach') > 0 && S.rt[k.relKey(u.id, t.id)] && !S.rt[k.relKey(u.id, t.id)].ban); if (u) t.bk = { y: Y, k: Math.min(u.bk.k, t.tool + 1), f: u.bk.f.slice() }; } } // a copy comes down the road
        if (t.gold && Y >= t.gold) { t.gold = 0; log(1, 'town', `The golden years in ${t.n} are over. ${say('over', ['People had got used to them.', 'Nobody noticed until the bread went back to normal.', 'They have kept the hats.'])}`, at(t, { ty: 'goldend', by: [t.ge] })); } }
      for (const b of q.books.slice()) if (Y - b.y1 >= 25) { seedAt(b.id, S.m, 108); if (!has(.05)) continue; const T = S.tl.filter(t => by[t.id] && !t.gold && dist(t, b) < 16 + t.tool * 5); if (!T.length) continue; T.sort((a, c) => dist(a, b) - dist(c, b)); const t = T[ri(Math.min(3, T.length))], A = by[t.id].filter(p => age(p) >= 16 && age(p) < 66).sort((a, b) => b.tr.curious - a.tr.curious); if (A.length) read(t, A[ri(Math.min(5, A.length))], b); }
    }

    /* ---------- 7. the family oak ---------- */
    // p.oa = 4 numbers, one per bough; bit s is set when the person descends from that bough of the oak in slot s. Two families joining is just an OR.
    const mark = (p, s, b) => { const o = p.oa || (p.oa = [0, 0, 0, 0]); o[b] |= 1 << s; };
    function bough(o, p) { let b = o.br.length < BOUGHS ? o.br.push({ n: p.n, c: 1, end: 0 }) - 1 : o.br.findIndex(q => q.end); if (b < 0) { b = 0; for (let j = 1; j < BOUGHS; j++) if (o.br[j].c < o.br[b].c) b = j; if (!o.br[b].n.includes(' and ')) o.br[b].n += ' and ' + p.n; } else if (o.br[b].end) { o.br[b].n = p.n; o.br[b].end = 0; o.br[b].c = 1; } return b; }
    function under(p, s, b, n) { mark(p, s, b); if (n < 6) for (const c of p.kids) { const q = alive(c); if (q) under(q, s, b, n + 1); } }
    const size = c => c < 4 ? 1 : c < 14 ? 2 : c < 45 ? 3 : c < 140 ? 4 : 5;
    function plant(t, by) {
      const S = k.S(), q = P(); if (t.ok || q.oaks.length >= OAKS || !by[t.id]) return; const L = by[t.id], fo = alive(t.fo), busy = p => q.oaks.some(o => o.a === p.id || o.b === p.id); let a = null;
      if (fo && fo.town === t.id && age(fo) < 60 && !busy(fo)) { if (!fo.sp) return; a = fo; } else a = L.find(p => p.s === 0 && p.sp && !busy(p) && !busy(alive(p.sp) || p)); const b = a && alive(a.sp); if (!b) return;
      const i = corner(t, 6); if (i < 0) return; let s = 0; while (q.oaks.some(o => o.s === s)) s++; t.ok = 1; const o = put({ s, t: t.id, a: a.id, b: b.id, n: [a.n, b.n], y: year(), c: 0, z: 1, br: [] }, i); q.oaks.push(o); S.v++; for (const c of [...new Set([...a.kids, ...b.kids])]) { const p = alive(c); if (p) under(p, s, bough(o, p), 0); } count(o); life(a, 'planted the family oak'); life(b, 'planted the family oak');
      o.e = log(cool('oak', 1e6) ? 2 : 1, 'life', `${a.n} and ${b.n} planted an oak in ${t.n}. ${say('oak', ['It is for the family, once there is more of one.', 'It is about as tall as a boot.', 'They argued about where, and then about which way up.', 'Goats have been asked to leave it alone.'])}`, { x: o.x, z: o.y, T: [t.id], P: [a.id, b.id], ty: 'oak', by: because(t, 'found', 'split', 'landed') }).id;
    }
    function count(o) { let all = 0; const n = [0, 0, 0, 0], bit = 1 << o.s; for (const p of k.S().people) { const a = p.oa; if (!a || p.gone) continue; let any = 0; for (let j = 0; j < BOUGHS; j++) if (a[j] & bit) { n[j]++; any = 1; } all += any; } o.c = all; o.br.forEach((b, j) => { b.c = n[j]; }); return all; }
    function oaks(by) {
      const S = k.S(), q = P(), Y = year(); for (const t of S.tl) if (!t.ok) { seedAt(t.u, S.m, 109); if (has(.5)) plant(t, by); }
      for (const o of q.oaks.slice()) {
        shift(o); if ((Y + o.s) % 4) continue; seedAt(o.a, S.m, 110); const t = S.towns[o.t], z = o.z; count(o); o.z = size(o.c); if (z !== o.z) S.v++; const head = alive(o.a) || alive(o.b), where = t.end ? `where ${t.n} used to be` : `in ${t.n}`, spot = { x: o.x, z: o.y, T: [t.id] };
        if (!o.c && !head) { q.oaks.splice(q.oaks.indexOf(o), 1); S.v++; log(cool('oakfall', 30) ? 2 : 1, 'life', `The oak ${o.n[0]} and ${o.n[1]} planted ${where} came down in the night. ${say('oakfall', ['There was nobody left to inherit it.', 'It had outlived the whole family, and made very good benches.', 'The family had already gone.'])}`, { ...spot, ty: 'oakfall', by: [o.e, o.le], w: 'no living descendants' }); continue; }
        for (const b of o.br) if (!b.c && !b.end) { b.end = Y; S.v++; if (cool('bough', 8)) o.le = log(1, 'life', `The oak ${o.n[0]} and ${o.n[1]} planted ${where} dropped a branch. ${say('bough', [`There is nobody left on ${b.n}'s side.`, `It was the one people called ${b.n}'s.`, `${b.n}'s line had ended, though the tree was not told.`])}`, { ...spot, ty: 'bough', by: [o.e], w: `${o.c} living descendants` }).id; } }
    }

    return {
      load() { const S = k.S(), q = P(); for (const i in S.bl) { const b = S.bl[i]; if (b.k === 'house' && b.lv === undefined) { b.lv = clamp((b.z || 1) - 1, 0, 3); b.lc = 0; b.need = ''; } }
        for (const t of Object.values(S.towns)) if (t.end && !q.ruins.some(r => r.id === t.id) && !q.strata.some(s => s.id === t.id) && !t.sunk) { t.sunk = 1; q.ruins.push({ id: t.id, y: t.end, who: [] }); } },
      month() { greet(); moods(); },
      year() {
        const S = k.S(), by = {}; for (const p of S.people) if (!p.gone) (by[p.town] = by[p.town] || []).push(p);
        sink(); for (const t of S.tl) if (t.pop >= 20 && by[t.id]) { seedAt(t.u, S.m, 102); if (has(.03)) moodStart(t, by[t.id]); }
        houses(by); golems(); forests(); dig(by); books(by); oaks(by);
      },
      built(b) { if (b.k === 'house') { b.lv = clamp((b.z || 1) - 1, 0, 3); b.lc = 0; b.need = ''; } },
      born(b, m, fa) { if (m.oa || fa.oa) { const x = m.oa || [0, 0, 0, 0], y = fa.oa || [0, 0, 0, 0]; b.oa = x.map((v, j) => v | y[j]); } for (const o of P().oaks) if (o.a === m.id || o.b === m.id || o.a === fa.id || o.b === fa.id) mark(b, o.s, bough(o, b)); },
      died(p, t) { if (p.note && t) { t.nm = t.nm || []; if (t.nm.length < 5) t.nm.push(p.n); else t.nm[p.id % 5] = p.n; } },
      townStart(t) {
        const S = k.S(), q = P(), s = q.strata.filter(s => dist(s, t) <= 8).sort((a, b) => dist(a, t) - dist(b, t)), g = q.golems.filter(g => g.alone && dist(g, t) <= 12)[0]; for (const l of s) addLayer(t, l); const o = s[0] ? S.towns[s[0].id] : null, a = { t: t.id, o: o ? o.id : g ? g.t : 0, g: g ? g.id : 0, w: g ? Math.max(1, year() - g.alone) : 0 };
        const src = g ? S.towns[g.t] : o; if (src && (g || has(.5))) { const base = src.n.replace(/^(New|Upper|Little|Old) /, ''), nm = ['New', 'Upper', 'Little', 'Old'].map(w => w + ' ' + base).find(n => !Object.values(S.towns).some(u => u.n === n)); if (nm) { t.n = nm; t.named = src.id; } }
        if (g) { g.t = t.id; g.alone = 0; t.gol = year() + 30; } q.q.push(a);
      },
      townEnd(t) {
        const S = k.S(), q = P(), Y = year(), who = [...new Set([name(t.lastld), ...(t.nm || [])])].filter(Boolean).slice(0, 5); t.sunk = 1; q.ruins.push({ id: t.id, y: Y, who }); if (t.bk) { q.books.push({ id: t.id, n: t.n, x: t.x, y: t.y, k: t.bk.k, f: t.bk.f, y0: t.bk.y, y1: Y }); if (q.books.length > 24) q.books.shift(); }
        for (const g of q.golems) if (g.t === t.id && !g.alone) { g.alone = Y; log(2, 'town', `${g.n} the golem did not leave ${t.n} with the others. ${say('stay', ['It is still doing its rounds.', 'Somebody explained it twice.', 'It was last seen watering a window box.'])}`, { x: g.x, z: g.y, T: [t.id], ty: 'golemstay', by: [g.e] }); }
      },
      f: {
        opinion(v, { p, o }) { const m = k.S().m; return p.sulk > m || o.sulk > m ? v - 3 : v; },
        discover(v, { p, t }) { if (t.gold > year()) v *= 1.7; return p.sulk > k.S().m ? v * .2 : v; },
        crop(v, { t }) { return t.gold > year() ? v * 1.06 : v; }, wood(v, { t }) { return t.gold > year() ? v * 1.12 : v; }, stone(v, { t }) { return t.gold > year() ? v * 1.12 : v; },
        loyalty(why, { t }) { if (t.gol > year()) why['the golem that waited'] = 1.5; return why; },
        free(v, { i }) { return v && !marked(i); }, // no building on top of an oak or a golem
        site(v, { x, y }) { const q = P(); if (q.golems.some(g => g.alone && Math.hypot(g.x - x, g.y - y) < 9)) return v + 40; return q.strata.some(s => Math.hypot(s.x - x, s.y - y) < 6) ? v + 16 : v; } // old places were chosen for a reason
      },
      info: {
        person(p) { const S = k.S(), R = [], q = P(), m = q.moods.find(m => m.p === p.id); if (m) R.push(['Strange mood', `wants ${list(m.need.filter(i => !m.got.includes(i)).map(i => ODDS[i][0]))}`]); if (p.sulk > S.m) R.push(['Sulking', `for another ${yrs(Math.ceil((p.sulk - S.m) / 12))}`]);
          const b = p.h >= 0 && S.bl[p.h]; if (b && b.k === 'house' && b.lv !== undefined) R.push(['Home', `${an(LV[b.lv])}${b.need ? `, which needs ${b.need}` : ''}`]); const mine = q.oaks.filter(o => o.a === p.id || o.b === p.id)[0] || (p.oa && q.oaks.filter(o => p.oa.some(v => v & 1 << o.s)).sort((a, b) => a.c - b.c)[0]); if (mine) R.push(['Family oak', mine.a === p.id || mine.b === p.id ? `planted it in year ${mine.y}` : `the one {p:${mine.a}} and {p:${mine.b}} planted in {t:${mine.t}}`]); return R; },
        town(t) { const S = k.S(), q = P(), R = [], Y = year(), n = [0, 0, 0, 0], need = {}; if (!t.end) { for (const i in S.bl) { const b = S.bl[i]; if (b.t === t.id && b.k === 'house' && !b.ruin) { n[b.lv || 0]++; if (b.need) need[b.need] = (need[b.need] || 0) + 1; } } const w = Object.keys(need).sort((a, b) => need[b] - need[a])[0]; if (n.some(Boolean)) R.push(['Homes', n.map((c, j) => c ? `${c} ${LV[j]}${c > 1 ? 's' : ''}` : '').filter(Boolean).join(', ')]); if (w) R.push(['Homes want', w]); }
          if (t.gold > Y) R.push(['Golden years', `until year ${t.gold}, thanks to the book of ${t.gb}`]); const g = q.golems.find(g => g.t === t.id); if (g) R.push(['Golem', g.alone ? `${g.n}, alone since year ${g.alone}` : `${g.n}, built by ${g.by} in year ${g.y0}`]); if (t.layers) R.push(['Underneath', t.layers.map(l => `{t:${l.id}} (years ${l.y0} to ${l.y1})`).join(', ')]);
          const o = q.oaks.filter(o => o.t === t.id)[0]; if (o) R.push(['Family oak', `${o.n[0]} and ${o.n[1]}'s, ${o.c} living descendant${o.c === 1 ? '' : 's'}`]); if (t.bk && !t.end) R.push(['Book of the town', `kept since year ${t.bk.y}`]); return R; },
        clan(c) { return c.planted ? [['Their tree', `${TREES[treeOf(c)]}, ${c.planted} planted`]] : []; },
        world() { const q = P(), R = [], lone = q.golems.filter(g => g.alone).length; if (q.golems.length) R.push(['Golems', `${q.golems.length}${lone ? `, ${lone} of them alone` : ''}`]); if (q.oaks.length) R.push(['Family oaks', `${q.oaks.length}`]); if (q.strata.length) R.push(['Towns under the grass', `${q.strata.length}`]); if (q.books.length) R.push(['Books still buried', `${q.books.length}`]); return R; },
        house(b) { return b.lv === undefined ? [] : [['Home', LV[b.lv]], ...(b.need ? [['Needs', b.need]] : [])]; }
      }
    }; }); }
