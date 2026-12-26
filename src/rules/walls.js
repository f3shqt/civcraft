/* walls.js: towns that get a fright argue about a wall, vote, and then spend years carrying it.
   STORED (S.walls): v goes up whenever any wall changes shape. l = walls, c = {town id: year of the last debate}.
   A wall: {id, t town, y started, end year finished (0 before that), s state, m material wanted, fr how frightened people still are 0..100, who, against clan id,
     p tile ids in order round the town (the last joins the first), h built 0..9 per tile, d damage 0..9 per tile, q material per tile,
     f per tile: 0 wall, 1 nothing (the sea or a long stretch of river does the job), 2 water gate, 3 planned gate. Any tile with a road in S.rd is a gate too.
     o: 1 = a leftover piece of an older ring, not joined up; a and b are the tiles its ends used to join (-1 if none). why = [[year, text, event id]], sl years stuck, k last year of repairs, x year the town ended}
   s: 'build' 'up' 'left' (given up half way) 'down' (being pulled down). m, q: 1 palisade, 2 rough stone, 3 cut stone, 4 sandstone.
   No building may stand on a wall tile: the 'free' filter says so. MAP: draw a dot or line through the tiles of p where h > 0. */
{
const Sim = typeof module !== 'undefined' ? require('./sim.js') : window.Sim;
const MAT = ['', 'palisade', 'rough stone wall', 'cut stone wall', 'sandstone wall'], COST = [0, .1, .17, .24, .19], ROT = [0, .1, .03, .016, .024];
const NOTIN = { farm: 1, dock: 1, mill: 1, watermill: 1, light: 1, mine: 1, graves: 1, oak: 1 };
Sim.use('walls', k => {
  const { W, H, N, rnd, ri, pick, has, seedAt, clamp, log, at, because, year, age, say, cool, dist, lead, work, residents, opin, rel, built, life, yrs, title } = k;
  let bs = null, bw = null, bv = -1, bk = null; // tiles taken by walls, remembered until something changes
  const D = () => k.S().walls, touch = () => { D().v++; }, main = t => D().l.find(w => w.t === t.id && !w.o && !w.x);
  function taken() { const S = k.S(), d = S.walls; if (bs !== S || bw !== d || bv !== d.v) { bs = S; bw = d; bv = d.v; bk = new Uint8Array(N); for (const w of d.l) w.p.forEach((i, n) => { if (w.f[n] !== 1 && (w.h[n] > 0 || w.s === 'build')) bk[i] = 1; }); } return bk; }
  const avg = a => a.reduce((x, y) => x + y, 0) / Math.max(1, a.length);
  const past = (w, ...i) => i.map(q => w.why[q < 0 ? w.why.length + q : q]).map(q => q && q[2]).filter(id => id && k.S().evy[id] !== undefined); // events this wall remembers that the log still has
  const note = (w, e, t) => { w.why.push([year(), t, e ? e.id : 0]); if (w.why.length > 8) w.why.splice(1, 1); };

  /* ---------- where it goes ---------- */
  function fill(E, x0, y0, n) { // everything the outside cannot reach
    const out = new Uint8Array(n * n), q = [0]; out[0] = 1; while (q.length) { const c = q.pop(), x = c % n, y = c / n | 0; for (const [a, b] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) { const X = x + a, Y = y + b, j = X + Y * n; if (X >= 0 && Y >= 0 && X < n && Y < n && !out[j] && !E[j]) { out[j] = 1; q.push(j); } } } for (let j = 0; j < n * n; j++) E[j] = out[j] ? 0 : 1;
  }
  function inside(w) { // Set of tiles within a ring
    const xs = w.p.map(i => i % W), ys = w.p.map(i => i / W | 0), x0 = Math.min(...xs) - 1, y0 = Math.min(...ys) - 1, n = Math.max(Math.max(...xs) - x0, Math.max(...ys) - y0) + 2, E = new Uint8Array(n * n), R = new Set(w.p), o = new Set(); for (const i of w.p) E[(i % W - x0) + ((i / W | 0) - y0) * n] = 1; fill(E, x0, y0, n); for (let j = 0; j < n * n; j++) if (E[j]) { const i = (j % n + x0) + ((j / n | 0) + y0) * W; if (!R.has(i)) o.add(i); } return o;
  }
  function plan(t, old) { // the ring round whatever stands there this year; old = tiles that must stay inside
    const S = k.S(), ter = k.ter(), B = built(t).filter(i => S.bl[i] && !NOTIN[S.bl[i].k] && !S.bl[i].ruin), far = i => Math.max(Math.abs(i % W - t.x), Math.abs((i / W | 0) - t.y)); if (B.length < 6) return null;
    const ds = B.map(far).sort((a, b) => a - b), lim = Math.min(10, ds[Math.floor((ds.length - 1) * .85)] + 1), M = lim + 9, n = M * 2 + 1, x0 = t.x - M, y0 = t.y - M, E = new Uint8Array(n * n), C = i => (i % W - x0) + ((i / W | 0) - y0) * n;
    E[M + M * n] = 1; for (const i of B) if (far(i) <= lim) E[C(i)] = 1; if (old) for (const i of old) { const c = i % W - x0, r = (i / W | 0) - y0; if (c < 2 || r < 2 || c > n - 3 || r > n - 3) return null; E[c + r * n] = 1; }
    const grow = (A, v) => { const o = A.slice(); for (let y = 1; y < n - 1; y++) for (let x = 1; x < n - 1; x++) if (A[x + y * n] === v) for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) o[x + a + (y + b) * n] = v; return o; };
    let Z = grow(grow(E, 1), 1); Z = grow(grow(Z, 0), 0); for (let j = 0; j < n * n; j++) if (Z[j]) E[j] = 1;
    // keep the part with the well in it
    const part = new Uint8Array(n * n), q = [M + M * n]; part[q[0]] = 1; while (q.length) { const c = q.pop(); for (const j of [c + 1, c - 1, c + n, c - n]) if (E[j] && !part[j]) { part[j] = 1; q.push(j); } }
    E.set(part); let ring = null;
    for (let go = 0; go < 60; go++) { // move outwards until every tile of the ring is free and has exactly two neighbours
      fill(E, x0, y0, n); ring = []; const R = new Uint8Array(n * n); let bad = 0;
      for (let y = 1; y < n - 1; y++) for (let x = 1; x < n - 1; x++) { const j = x + y * n; if (E[j]) { if (x < 3 || y < 3 || x > n - 4 || y > n - 4) return null; continue; } let e = 0; for (let b = -1; b <= 1 && !e; b++) for (let a = -1; a <= 1; a++) if (E[j + a + b * n]) { e = 1; break; } if (e) { R[j] = 1; ring.push(j); } }
      for (const j of ring) { const X = j % n + x0, Y = (j / n | 0) + y0; if (X < 1 || Y < 1 || X >= W - 1 || Y >= H - 1) return null; const b = S.bl[X + Y * W]; if ((b && b.k !== 'farm' && b.k !== 'dock') || R[j + 1] + R[j - 1] + R[j + n] + R[j - n] !== 2) { E[j] = 1; bad = 1; } }
      if (!bad) break; ring = null;
    }
    if (!ring || ring.length < 16 || ring.length > 96) return null;
    const R = new Uint8Array(n * n), p = [ring[0]]; for (const j of ring) R[j] = 1; R[ring[0]] = 0; for (let c = ring[0]; ;) { const j = [c + 1, c + n, c - 1, c - n].find(j => R[j]); if (j === undefined) break; R[j] = 0; p.push(j); c = j; } if (p.length !== ring.length) return null;
    const P = p.map(j => (j % n + x0) + ((j / n | 0) + y0) * W); // with y down, a positive area means the inside is on the right hand of anyone walking along it
    let A = 0; for (let c = 0; c < P.length; c++) { const a = P[c], b = P[(c + 1) % P.length]; A += (a % W) * (b / W | 0) - (b % W) * (a / W | 0); } if (A < 0) P.reverse();
    return { p: P, f: marks(t, P) };
  }
  function marks(t, P) { // sea, rivers, gates
    const S = k.S(), ter = k.ter(), n = P.length, wet = i => ter.type[i] < 2, riv = i => ter.type[i] === 7, f = P.map((i, c) => wet(i) ? 1 : riv(i) ? riv(P[(c + 1) % n]) || riv(P[(c + n - 1) % n]) ? 1 : 2 : 0);
    const straight = c => { const a = P[(c + n - 1) % n], b = P[(c + 1) % n]; return Math.abs(a - b) === 2 || Math.abs(a - b) === 2 * W; }, gap = (a, b) => Math.min((a - b + n) % n, (b - a + n) % n), ok = c => !f[c] && straight(c) && !f[(c + 1) % n] && !f[(c + n - 1) % n] && !S.rd[P[c]];
    let fx = 0, fy = 0, m = 0; for (const i of built(t)) if (S.bl[i] && S.bl[i].k === 'farm') { fx += i % W; fy += i / W | 0; m++; } const G = [], on = new Set(P); P.forEach((i, c) => { if (S.rd[i] && f[c] !== 1 && [1, -1, W, -W].some(q => S.rd[i + q] && !on.has(i + q)) && !G.some(g => gap(g, c) < 3)) G.push(c); });
    const want = n > 34 ? 3 : 2; let aim = m ? Math.atan2(fy / m - t.y, fx / m - t.x) : 0;
    for (let g = 0; g < 3 && G.length < want; g++) { let b = -1, s0 = -9; for (let c = 0; c < n; c++) { if (!ok(c) || G.some(g => gap(g, c) < 5)) continue; const x = P[c] % W - t.x, y = (P[c] / W | 0) - t.y, s = G.length ? Math.min(...G.map(g => gap(g, c))) / n : Math.cos(Math.atan2(y, x) - aim); if (s > s0) { s0 = s; b = c; } } if (b < 0) break; f[b] = 3; G.push(b); } return f;
  }
  const outer = (w, t) => { const S = k.S(), I = inside(w); let n = 0, all = 0; for (const i of built(t)) if (S.bl[i] && S.bl[i].k === 'house') { all++; if (!I.has(i)) n++; } return [n, all]; };
  function stuff(t) { // what it will be made of: tools, land, and what is in the store
    const ter = k.ter(); let dry = 0, all = 0; for (let b = -5; b <= 5; b++) for (let a = -5; a <= 5; a++) { const x = t.x + a, y = t.y + b; if (x < 0 || y < 0 || x >= W || y >= H) continue; const T = ter.type[x + y * W]; if (T > 1) { all++; if (T === 2 || T === 4) dry++; } }
    if (t.tool < 1 || (t.stone < 16 && t.st < 3)) return 1; if (dry > all * .5) return 4; return t.tool >= 3 && t.pop > 24 ? 3 : t.tool < 2 && has(.4) ? 1 : 2;
  }

  /* ---------- a fright ---------- */
  function scare(t) { // [strength, sentence, causes, clan it is about]
    const S = k.S(), Y = year(), l = lead(t), d = S.society || {}; const f = because(t, 3, 'fight');
    if (f.length && has(.5)) { const e = Sim.event(f[0]), c = e && e.C.find(c => c !== t.clan); return [30, say('wfight', ['The fighting had been one valley away, and it is not a large valley.', 'Everyone had heard the fighting, and nobody had liked it.', 'After the fighting, people had begun sleeping with a shovel.']), f, c || 0]; }
    for (const u of S.tl) if (u.clan !== t.clan && dist(u, t) < 19) { const r = rel(t.clan, u.clan); if (r && r.ban && r.v < -30 && has(.034)) return [17, say('wban', [`People from ${u.n} had been seen on the hill, counting.`, `Nobody was speaking to ${u.n}, and ${u.n} was not speaking back quite loudly.`, `Somebody took the good cart in the night, and ${u.n} was mentioned.`]), because(r, 'ban', 'fight'), u.clan]; }
    if (!t.pet && S.poi.some(o => o.k === 'wolves' && Math.hypot(o.x - t.x, o.y - t.y) < 13) && has(.014)) { const e = log(1, 'wild', `Wolves got into the barns at ${t.n}. ${say('wolfb', ['They left the turnips.', 'One of them was still there at breakfast.', 'The hens have asked for changes.'])}`, at(t, { ty: 'wolfbarn' })); return [15, 'Wolves had got into the barns.', [e.id], 0]; }
    const ru = (d.rumours || []).find(r => r.at === t.id && r.hop > 0), wy = t.worry && t.worry.end >= Y ? t.worry : null; if ((ru || wy) && has(.03)) return [12, wy || !ru ? 'There was talk, and none of it was good.' : `The story from ${(S.towns[ru.o] || t).n} had got worse on the way.`, [(wy && wy.e) || (ru && (ru.le || ru.e))].filter(Boolean), 0];
    if (l && l.tr.bold > .74 && t.ap > 58 && has(.008)) return [9, `${title(t)}${l.n} wanted a wall, and had already drawn it.`, because(t, 'leader'), 0]; return null;
  }
  function ballot(t, base) { // every adult: how frightened, how fond of whoever is asking, how much they mind carrying stone
    const l = lead(t), A = residents(t).filter(p => age(p) >= 18); let y = 0; const S = k.S(); for (const p of A) { const h = p.h >= 0 ? Math.max(Math.abs(p.h % W - t.x), Math.abs((p.h / W | 0) - t.y)) : 0; if (base + (.5 - p.tr.bold) * 34 + (l && l !== p ? opin(p, l.id) * .12 : l === p ? 9 : 0) + Math.min(5, h) * 1.6 - p.tr.kind * 9 - (t.hungry > 1 ? 16 : 0) + (rnd() - .5) * 34 > 0) y++; } return [y, A.length - y, l, A];
  }
  function debate(t, sc) {
    const S = k.S(), Y = year(); D().c[t.id] = Y; const P = plan(t); if (!P) return; let [y, no, l, A] = ballot(t, sc[0] - 13); if (A.length < 8) return;
    const by = sc[2].filter(Boolean), chief = t.gov === 'heir' && l && l.tr.bold > .6 && y <= no, m = stuff(t), w0 = `${y} for, ${no} against`;
    if (y <= no && !chief) { log(cool('wallno', 40) ? 2 : 1, 'vote', `${sc[1]} ${t.n} argued about a wall ${y === no ? `and split ${y} to ${no}, so there is no wall` : `and voted ${no} to ${y} to go without`}. ${say('wallno', ['The goats would only have climbed it.', 'Too much stone, was the feeling.', 'They have bought a louder dog.', 'The gate alone took up two evenings.', 'It would have spoiled the view.', 'They will keep an eye out instead, in turns, until about Thursday.'])}`, at(t, { ty: 'wallno', P: l ? [l.id] : [], C: sc[3] ? [t.clan, sc[3]] : [], by, w: w0 })); return; }
    let farms = 0; for (const i of P.p) if (S.bl[i] && S.bl[i].k === 'farm') { delete S.bl[i]; farms++; } if (farms) S.v++; const first = !S.first.wall; if (first) S.first.wall = Y;
    const what = { 1: 'a palisade', 2: 'a stone wall', 3: 'a proper wall of cut stone', 4: 'a sandstone wall' }[m], e = log(first ? 3 : 2, 'vote', `${sc[1]} ${chief ? `${t.n} voted ${no} to ${y} against ${what}, and ${title(t)}${l.n} is building it anyway.` : `${t.n} voted ${y} to ${no} to build ${what}.`}${farms > 1 ? ` ${farms} fields were in the way. They are not fields now.` : ''}`, at(t, { ty: 'wallvote', P: l ? [l.id] : [], C: sc[3] ? [t.clan, sc[3]] : [], by, w: w0 })); if (chief) t.ap = clamp(t.ap - 9, 0, 100);
    const n = P.p.length, z = v => P.p.map(() => v), w = { id: ++D().id, t: t.id, y: Y, end: 0, s: 'build', m, fr: 40 + sc[0], who: l ? l.id : 0, ag: sc[3] || 0, p: P.p, h: z(0), d: z(0), q: z(m), f: P.f, why: [], sl: 0, k: Y }; if (l) life(l, `talked ${t.n} into a wall`);
    note(w, e, `${sc[1]} ${chief ? `Voted down ${no} to ${y}, and built anyway.` : `Voted for, ${y} to ${no}.`}`); D().l.push(w); touch();
    const gone = D().l.filter(q => q.x && q.p.some(i => P.p.includes(i))); if (gone.length) D().l = D().l.filter(q => !gone.includes(q)); // an older town's wall was in the same place: it goes into the new one
  }

  /* ---------- carrying it ---------- */
  const needs = (w, c) => w.f[c] !== 1 && (w.h[c] < 9 || w.q[c] !== w.m);
  function carry(w, t) { // one year of work
    const n = w.p.length, wood = w.m === 1, g = wood ? 'wood' : 'stone', keep = wood ? 7 : 4, start = Math.max(0, w.f.indexOf(3)); let u = 5 + t.pop * .5 + work(t, 'build') * 5 + t.tool * 2, did = 0; if (t.hungry > 1) u *= .3;
    for (let r = 0; r < n && u >= 1; r++) { const c = (start + (r % 2 ? (r + 1) / 2 : n - r / 2)) % n; if (!needs(w, c)) continue; if (w.q[c] !== w.m) { w.q[c] = w.m; w.h[c] = Math.min(w.h[c], 1); w.d[c] = 0; }
      while (w.h[c] < 9 && u >= 1 && t[g] - COST[w.m] > keep) { w.h[c]++; u--; t[g] -= COST[w.m]; did++; } if (t[g] - COST[w.m] <= keep) break; }
    if (did) touch(); return did;
  }
  function building(w, t) {
    const Y = year(), did = carry(w, t), left = w.p.filter((i, c) => needs(w, c)).length, wood = w.m === 1, g = wood ? 'wood' : 'stone';
    if (!left) { const redo = w.end; w.end = Y; w.s = 'up'; w.k = Y; w.sl = 0; touch(); const took = Y - (w.y2 || w.y), first = !S1('walldone'), e = log(first ? 3 : cool('walldone', 12) ? 2 : 1, 'build', `${t.n} finished its ${MAT[w.m]}${took > 0 ? ` after ${yrs(took)}` : ''}. ${say('walldone', ['Nobody has tried it yet.', 'It keeps the goats in, which nobody had planned.', 'Everyone walked round it once and went home.', 'It leans a little, but outwards.', 'The gate squeaks. This is considered a feature.', 'Children are already walking along the top.'])}`, at(t, { ty: 'walldone', by: past(w, -1, 0), w: `${w.p.length - w.f.filter(x => x === 1).length} stretches of wall${w.f.includes(1) ? ', and water for the rest' : ''}` })); note(w, e, redo ? `The new ${MAT[w.m]} was finished.` : `Finished, after ${yrs(Math.max(1, took))}.`); return; }
    if (did >= 2) { if (w.sl > 2 && w.told) { const e = log(1, 'build', `Work on the wall at ${t.n} has started again.`, at(t, { ty: 'wallon', by: because(t, 'wallstall') })); note(w, e, 'Work started again.'); } w.sl = 0; w.told = 0; return; }
    w.sl++; if (w.sl === 3) { w.told = 1; const e = log(cool('wallstall', 20) ? 2 : 1, 'build', `The wall at ${t.n} has stopped ${say('wallstall', ['at about knee height in places', 'just short of the bit that mattered', 'where the cart broke', 'at an awkward corner'])}. ${t.hungry > 1 ? 'Everyone is in the fields, looking for lunch.' : `There is no ${g} left to put on it.`}`, at(t, { ty: 'wallstall', by: t.hungry > 1 ? because(t, 'hungry', 'wallvote') : because(t, 'wallvote', 'shortage'), w: t.hungry > 1 ? `${t.hungry} months with empty stores` : `${Math.round(t[g])} ${g} in the store, ${Math.ceil(left * 9 * COST[w.m])} still needed` })); note(w, e, t.hungry > 1 ? 'Work stopped. There was nothing to eat.' : `Work stopped for lack of ${g}.`); }
    if (w.sl > 11 && has(.2)) { w.s = 'left'; const e = log(cool('wallleft', 20) ? 2 : 1, 'build', `${t.n} has given up on its wall. ${say('wallleft', ['It is now officially a bench.', 'What there is of it will be described as a feature.', 'It is very good at stopping people who come from the one direction.'])}`, at(t, { ty: 'wallleft', by: because(t, 'wallstall', 'wallvote'), w: `${yrs(w.sl)} without a stone laid` })); note(w, e, 'Given up, unfinished.'); }
  }
  const S1 = n => { const S = k.S(); if (S.first[n]) return true; S.first[n] = year(); return false; };
  const friendly = t => { const S = k.S(); return !S.tl.some(u => u.clan !== t.clan && dist(u, t) < 24 && (rel(t.clan, u.clan) || { v: 0 }).v < -15); };

  function standing(w, t) { // years with a wall already there
    const S = k.S(), Y = year(), old = Y - (w.end || w.y); w.fr = Math.max(0, w.fr * .965 - .3); const mean = avg(w.d);
    if (w.fr > 24 && mean > .6 && w.s === 'up') { const g = w.m === 1 ? 'wood' : 'stone'; let n = 0; for (let c = 0; c < w.p.length && t[g] > 10; c++) if (w.d[c]) { w.d[c] = Math.max(0, w.d[c] - 3); t[g] -= .4; n++; } if (n) { touch(); w.moss = 0; w.k = Y; if (n > 6 && cool('wallfix' + t.id, 25)) { const e = log(1, 'build', `${t.n} has patched its wall. ${say('wallfix', ['Some of the holes had been in use.', 'Two families lost a short cut.', 'The new bits do not match, and have been called the new bits.'])}`, at(t, { ty: 'wallfix', by: because(t, 12, 'fight', 'ban', 'wolfbarn', 'rumour', 'wallfear') })); note(w, e, 'Patched up again.'); } } }
    else if (w.fr < 24) { let n = 0; for (let c = 0; c < w.p.length; c++) if (w.h[c] && w.d[c] < 8 && has(ROT[w.q[c]])) { w.d[c]++; n = 1; } if (n) touch();
      if (!w.moss && mean > 2 && old > 20) { w.moss = 1; const e = log(cool('wallmoss', 40) ? 2 : 1, 'town', `Nobody looks after the wall at ${t.n} any more. ${say('wallmoss', ['There is a tree growing out of the good side.', 'The moss is doing most of the work.', 'The last guard was a hen.', 'It has been a while since anything happened to it.'])}`, at(t, { ty: 'wallmoss', by: [...past(w, -1), ...because(t, 'ally', 'peace')], w: `${yrs(Y - w.k)} since the last repair` })); note(w, e, 'Neglected. Moss moved in.'); } }
    // stone for the taking
    if (w.m > 1 && w.fr < 14 && old > 25 && t.stone < 16 && has(.22)) { const L = w.p.map((i, c) => c).filter(c => w.h[c] && w.f[c] !== 1 && w.d[c] < 9 && w.d[c] > 0); if (L.length) { const c = L[ri(L.length)]; w.d[c] = Math.min(9, w.d[c] + 4); t.stone += 2.5; touch(); w.rob = (w.rob || 0) + 1; if (cool('wallrob' + t.id, 45)) { const ps = residents(t).filter(p => age(p) > 20 && p.h >= 0), p = ps.length ? pick(ps) : null, e = log(cool('wallrob', 25) ? 2 : 1, 'build', `${p ? `${p.n}'s house in ${t.n} has a very nice new corner` : `A house in ${t.n} has a very nice new corner`}, and the town wall has a hole of about the same size.`, at(t, { ty: 'wallrob', P: p ? [p.id] : [], by: [...past(w, -1), ...because(t, 'shortage')], w: `${Math.round(t.stone)} stone in the store, and a whole wall doing nothing` })); note(w, e, 'People began taking stone for their houses.'); } } }
    if (w.s === 'left' && t.stone > 40 && w.fr > 20 && has(.1)) { w.s = 'build'; w.sl = 0; w.y2 = Y; touch(); }
    if (w.s !== 'up') { if (w.s === 'left' && old > 40 && avg(w.h) < 2 && has(.05)) { D().l = D().l.filter(q => q !== w); touch(); } else if (w.s === 'left' && friendly(t) && old > 45 && has(.015)) pull(w, t); return; }
    if (w.m === 1 && old > 16 && t.tool >= 1 && t.stone > 34 && (mean > 2.5 || w.fr > 30) && has(.1)) { const m = stuff(t); if (m > 1) { const [y, no, l] = ballot(t, w.fr * .3); if (y > no) { w.m = m; w.s = 'build'; w.y2 = Y; w.sl = 0; touch(); const e = log(cool('wallstone', 25) ? 2 : 1, 'vote', `The palisade at ${t.n} has gone soft. The town voted ${y} to ${no} to do it again in stone.`, at(t, { ty: 'wallstone', P: l ? [l.id] : [], by: past(w, -1, 0), w: `${Math.round(t.stone)} stone in the store` })); note(w, e, `Voted ${y} to ${no} to replace the palisade with stone.`); return; } } }
    if (old > 22 && has(.09)) { const [n, all] = outer(w, t); if (n >= Math.max(3, all * .24) && extend(w, t, n, all)) return; }
    if (old > 45 && w.fr < 10 && friendly(t) && has(.011)) pull(w, t);
  }
  function extend(w, t, n, all) {
    const Y = year(), S = k.S(), last = D().c['x' + t.id]; if (last && Y - last < 25) return 0; D().c['x' + t.id] = Y; const P = plan(t, inside(w)); if (!P || P.p.length < w.p.length + 2) return 0; const add = P.p.filter(i => !w.p.includes(i)).length; if (add < 5) return 0;
    const [y, no, l] = ballot(t, w.fr * .35 + n / all * 26 - 7); if (y <= no) { log(1, 'vote', `${n} houses in ${t.n} stand outside the wall. The town ${y === no ? `split ${y} to ${no}, so there they stay` : `voted ${no} to ${y} to leave them there`}. ${say('wallout', ['They have been told it is quieter.', 'The people inside voted no, on the whole.'])}`, at(t, { ty: 'wallout', by: past(w, -1, 0), w: `${n} of ${all} houses outside` })); return 0; }
    let farms = 0; for (const i of P.p) if (S.bl[i] && S.bl[i].k === 'farm') { delete S.bl[i]; farms++; } if (farms) S.v++;
    const L = w.p.length, on = i => P.p.includes(i), pos = {}; w.p.forEach((i, c) => { pos[i] = c; });
    let s0 = w.p.findIndex((i, c) => on(i) && !on(w.p[(c + 1) % L])); if (s0 < 0) s0 = 0; let run = null; const runs = []; // what is left of the old ring, in pieces
    for (let r = 1; r <= L; r++) { const c = (s0 + r) % L; if (on(w.p[c])) { if (run) { run.b = w.p[c]; runs.push(run); run = null; } continue; } if (!run) run = { a: w.p[(c + L - 1) % L], c: [], b: -1 }; run.c.push(c); } if (run) runs.push(run);
    for (const r of runs) if (r.c.some(c => w.h[c])) D().l.push({ id: ++D().id, t: t.id, y: w.y, end: w.end, s: 'up', m: w.m, fr: 0, who: w.who, ag: 0, o: 1, a: r.a, b: r.b, p: r.c.map(c => w.p[c]), h: r.c.map(c => w.h[c]), d: r.c.map(c => w.d[c]), q: r.c.map(c => w.q[c]), f: r.c.map(c => w.f[c]), why: [w.why[0], [Y, 'The town grew past it, and a new wall went up further out.', 0]], sl: 0, k: Y });
    const get = (a, i, z) => pos[i] === undefined ? z : w[a][pos[i]]; const m = Math.max(w.m, stuff(t)); if (w.m > 1 && m !== w.m) w.m = w.m; else w.m = m; w.h = P.p.map(i => get('h', i, 0)); w.d = P.p.map(i => get('d', i, 0)); w.q = P.p.map(i => get('q', i, w.m)); const kept = P.p.map(i => pos[i] !== undefined && w.f[pos[i]] === 3), m2 = P.p.length, close = c => { for (let q = -4; q <= 4; q++) if (kept[(c + q + m2) % m2]) return true; return false; }; w.f = P.p.map((i, c) => kept[c] && P.f[c] !== 1 && P.f[c] !== 2 ? 3 : P.f[c] === 3 && close(c) ? 0 : P.f[c]); // old gates stay where people are used to them w.p = P.p; w.s = 'build'; w.y2 = Y; w.sl = 0; touch();
    const e = log(cool('wallext', 20) ? 2 : 1, 'vote', `${t.n} had outgrown its wall. ${n} houses stood outside it, complaining. The town voted ${y} to ${no} to move it.`, at(t, { ty: 'wallext', P: l ? [l.id] : [], by: past(w, -1, 0), w: `${n} of ${all} houses outside` })); note(w, e, `Moved outwards. ${n} houses had been left outside.`); return 1;
  }
  function pull(w, t) {
    const [y, no, l] = ballot(t, 9 - w.fr + (t.stone < 20 ? 8 : 0) - 2); if (y <= no) { if (cool('wallkeep' + t.id, 60)) { const e = log(1, 'vote', `${t.n} ${y === no ? `split ${y} to ${no} over pulling down its old wall, so it stays` : `voted ${no} to ${y} to keep its old wall`}. ${say('wallkeep', ['People have got used to leaning on it.', 'It is where everybody dries the washing.', 'Nobody could say what it was for, but nobody wanted it gone.'])}`, at(t, { ty: 'wallkeep', by: past(w, -1, 0), w: `${yrs(year() - w.y)} old` })); note(w, e, y === no ? `Split ${y} to ${no}, so it stayed.` : `Voted ${no} to ${y} to keep it.`); } return; }
    w.s = 'down'; w.y2 = year(); touch(); const S = k.S(), r = Object.values(S.rel).find(r => r.ally && r.ev && r.ev.ally), e = log(cool('wallpull', 30) ? 2 : 1, 'vote', `${t.n} voted ${y} to ${no} to pull down its wall. ${say('wallpull', ['Nobody could remember who it was for.', 'The neighbours have offered to help, which rather proved the point.', 'It was mostly in the way of the carts.', 'The stone is spoken for already.'])}`, at(t, { ty: 'wallpull', P: l ? [l.id] : [], by: [...past(w, -1, 0), ...because(t, 'peace'), ...because(r, 'ally')], w: `no trouble with the neighbours, and ${yrs(year() - w.y)} since it was begun` })); note(w, e, `Voted ${y} to ${no} to pull it down.`);
  }
  function unbuild(w, t) { let u = 6 + t.pop * .7, n = w.p.length; for (let c = 0; c < n && u > 0; c++) while (w.h[c] > 0 && u > 0) { w.h[c]--; u--; if (w.q[c] === 1) t.wood = Math.min(90, t.wood + .04); else t.stone = Math.min(90, t.stone + .08); } touch(); if (w.h.some(v => v > 0)) return; D().l = D().l.filter(q => q !== w); log(1, 'build', `The last of the wall at ${t.n} has gone. ${say('wallgone', ['Several houses look a good deal sturdier.', 'You can see the hills again, and they can see you.', 'The gate was kept, and stands on its own, being a gate.'])}`, at(t, { ty: 'wallgone', by: past(w, -1) })); }

  return {
    load() { const S = k.S(), d = S.walls = S.walls || {}; d.v = d.v || 0; d.id = d.id || 0; d.l = d.l || []; d.c = d.c || {}; bs = null; },
    townEnd(t) { for (const w of D().l) if (w.t === t.id && !w.x) { w.x = year(); if (w.s === 'build' || w.s === 'down') w.s = 'left'; w.fr = 0; note(w, null, `${t.n} was abandoned.`); } touch(); },
    year() {
      const S = k.S(), Y = year(), d = D();
      for (const w of d.l) for (let c = 0; c < w.p.length; c++) if (w.h[c] || w.s === 'build') { const b = S.bl[w.p[c]]; if (b && !b.ruin && b.k !== 'farm' && b.k !== 'dock' && w.f[c] !== 1) { w.f[c] = 1; w.h[c] = 0; touch(); } } // somebody built there regardless
      for (const w of d.l.slice()) { if (!w.x && !w.o) continue; seedAt(w.id, S.m, 71); const t = S.towns[w.t]; let hit = 0; for (let c = 0; c < w.p.length; c++) if (w.h[c]) { if (has(w.o && !w.x ? .07 : ROT[w.q[c]] * 1.2)) { w.d[c] += w.o ? 2 : 1; hit = 1; if (w.o && !w.x && w.q[c] > 1) t.stone = Math.min(90, t.stone + .8); if (w.d[c] > 9) { w.d[c] = 9; w.h[c] = 0; } } } if (hit) touch(); if (!w.h.some(v => v > 0) || (w.x && Y - w.x > 260)) { d.l = d.l.filter(q => q !== w); touch(); } }
      for (const t of S.tl.slice()) {
        seedAt(t.u, S.m, 70); const w = main(t); if (w && w.s === 'down') { unbuild(w, t); continue; }
        if (!w && (t.pop < 17 || Y - t.y0 < 14 || t.hungry > 1 || Y - (d.c[t.id] === undefined ? -99 : d.c[t.id]) < 24)) continue;
        const sc = scare(t); if (!w) { if (sc) debate(t, sc); continue; }
        if (sc) { const b = w.fr; w.fr = Math.min(100, w.fr + sc[0] * 1.6); if (b < 24 && w.fr >= 24 && w.s === 'up' && sc[0] > 14) log(1, 'town', `${sc[1]} ${t.n} has remembered it has a wall.`, at(t, { ty: 'wallfear', by: sc[2].filter(Boolean) })); }
        if (w.s === 'build') building(w, t); else standing(w, t);
      }
      if (d.l.length > 40) { const x = d.l.find(w => w.x) || d.l.find(w => w.o); if (x) { d.l.splice(d.l.indexOf(x), 1); touch(); } }
    },
    f: {
      free(v, { i }) { return v && !taken()[i]; },
      crop(v, { t }) { const w = main(t); return w && w.s === 'build' && !w.sl ? v * .95 : v; }, // some of them are carrying stone
      approval(v, { t }) { const w = main(t); return w ? v + (w.s === 'build' && w.sl > 2 ? -.8 : w.s === 'up' && w.fr > 24 ? .7 : 0) : v; },
      relation(v, { A, B }) { for (const w of D().l) if (w.s === 'build' && w.ag && !w.x) { const t = k.S().towns[w.t]; if ((w.ag === A.id && t.clan === B.id) || (w.ag === B.id && t.clan === A.id)) return v - .3; } return v; } },
    at(i) { for (const w of D().l) { const c = w.p.indexOf(i); if (c >= 0 && (w.h[c] || w.s === 'build') && w.f[c] !== 1) return { w, c }; } return null; }, main, inside, MAT,
    info: {
      town(t) { const w = main(t), o = []; if (w) { const Y = year(), done = w.p.filter((i, c) => w.f[c] !== 1), pc = Math.round(100 * done.filter(i => w.h[w.p.indexOf(i)] >= 9).length / Math.max(1, done.length)), D9 = avg(w.d); o.push(['Wall', w.s === 'build' ? `A ${MAT[w.m]}, ${pc}% built${w.sl > 2 ? ', stuck' : ''}` : w.s === 'left' ? `Unfinished since year ${w.why[w.why.length - 1][0]}` : w.s === 'down' ? 'Being pulled down, on purpose' : `A ${MAT[w.m]}, finished in year ${w.end}${D9 > 4 ? ', mostly holes' : D9 > 2 ? ', mossy' : ''}`]); if (w.why[0]) o.push(['Why a wall', w.why[0][1]]); } return o; },
      world() { const n = D().l.filter(w => !w.o && !w.x && w.s === 'up').length; return n ? [['Towns with a wall', String(n)]] : []; } } };
});
if (typeof module !== 'undefined') module.exports = Sim;
}
