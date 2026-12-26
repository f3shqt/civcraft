/* ties.js: how everything is connected.
   TOP HALF is plain data. No browser, nothing that changes the world, runs in Node and in the mod's Rhino:
     Ties.of(townId)            -> [{k:'trade'|'quarrel'|'family'|'faith'|'roots', t: other town, s: strength 0..1, word: label, say: sentence, e: event id or 0}]
     Ties.routes()              -> [{key, a, b, v 0..60, g goods, kind 'road'|'sea'|'foot', ban, p: tiles to walk along or null, e}]
     Ties.LOOK, Ties.lens(mode) -> {townId: {col, word}}, Ties.key(mode) -> [[col, word]], Ties.reasons(townId, mode) -> [heading, [[1|-1, sentence]]] (three at most)
     Ties.ribbon(familyId)      -> {id, name, y0, y1, rows: [{y, h: {townId: heads}}], lanes: [townId], moves: [{y, from, to, n}], since}
     Ties.rumours()             -> [{id, o, live, path: [[year, town, text]], e}]
   BOTTOM HALF draws it on ENGINE's scene:
     Ties.init(Engine), Ties.frame(now, dt), Ties.look(mode, lens), Ties.show({routes, talk, borders, rumours}), Ties.inset({left, right, top, bottom} px covered by panels)
     Ties.town(id or 0) threads; Ties.family(id or 0) time ribbon; Ties.rumour(id) play one; Ties.past({o, t}|null) old borders; Ties.tap(sx, sy) -> true if used; Ties.labels() -> Set of towns I am labelling; Ties.stats()
   BUDGET: 8 draw calls, 40,000 triangles, 0.6 ms a frame of script on a desktop. Paths, borders and heights are worked out once and kept. */
{ const inNode = typeof module !== 'undefined' && typeof require === 'function';
const Sim = inNode ? require('../rules/sim.js') : window.Sim;
const { W, H, N } = Sim, T16 = 16;
let K = null; try { Sim.use('tiesview', k => { K = K || k; return {}; }); } catch (e) {} // the first kit belongs to the world on screen; only its read-only filters are used
const S_ = () => Sim.S();
const list = L => L.length > 1 ? L.slice(0, -1).join(', ') + ' and ' + L[L.length - 1] : L[0] || '', nS = (n, w) => `${n} ${w}${n === 1 ? '' : 's'}`, clamp = (v, a, b) => v < a ? a : v > b ? b : v;
const mod = n => { try { return Sim.mod(n) || null; } catch (e) { return null; } };
const nm = id => { const S = S_(); try { const f = mod('families'), p = Sim.idx().get(id) || (S.dead[id] && Object.assign({}, S.dead[id], { id })), n = f && f.full && p && f.full(p); if (typeof n === 'string' && n) return n; } catch (e) {} return Sim.name(id); };
const mid = n => n.replace(/^The /, 'the '), good = g => g === 'diamond' ? 'diamonds' : g || 'odds and ends';
const plain = t => { const S = S_(); return String(t).replace(/\{([ptcf]):(\d+)\}/g, (_, k, id) => k === 'p' ? nm(+id) : k === 't' ? S.towns[id] ? S.towns[id].n : 'a lost town' : k === 'c' ? S.clans[id] ? S.clans[id].n : 'a lost clan' : S.faiths[id] ? S.faiths[id].n : 'a lost belief'); };
const alive = id => { if (!id) return 0; try { return Sim.event(id) ? id : 0; } catch (e) { return 0; } };
const pair = k => { const i = k.indexOf('|'); return [+k.slice(0, i), +k.slice(i + 1)]; };
const rkey = (a, b) => a < b ? a + '|' + b : b + '|' + a;
const dist = (a, b) => Math.hypot(a.x - b.x, a.y - b.y);

/* ---------- ways to go: the sim keeps the tiles of a road; boats and footpaths need their own ---------- */
const wayC = new Map(); let wayS = null;
function findWay(A, B, sea) { // shortest way by water or by land, plain breadth first with a rounder corner; about 1 ms, kept for good
  const ty = Sim.ter().type, ok = i => sea ? ty[i] < 2 || ty[i] === 7 : ty[i] > 1, near = t => { // where to set off from
    if (!sea) return t.x + t.y * W; let b = -1, bd = 1e9; for (let z = Math.max(0, t.y - 9); z <= Math.min(H - 1, t.y + 9); z++) for (let x = Math.max(0, t.x - 9); x <= Math.min(W - 1, t.x + 9); x++) { const d = Math.hypot(x - t.x, z - t.y); if (d < bd && ok(x + z * W)) { bd = d; b = x + z * W; } } return b; };
  const s = near(A), g = near(B); if (s < 0 || g < 0) return null;
  const D = new Float32Array(N).fill(1e9), from = new Int32Array(N).fill(-1), heap = [[0, s]]; D[s] = 0; let done = 0;
  while (heap.length && done++ < 9000) { // small binary heap
    const [c, i] = heap[0], last = heap.pop(); if (heap.length) { heap[0] = last; let n = 0; for (;;) { let m = 2 * n + 1; if (m >= heap.length) break; if (m + 1 < heap.length && heap[m + 1][0] < heap[m][0]) m++; if (heap[n][0] <= heap[m][0]) break; const q = heap[n]; heap[n] = heap[m]; heap[m] = q; n = m; } }
    if (i === g) break; if (c > D[i] + Math.hypot(i % W - g % W, (i / W | 0) - (g / W | 0)) + .01) continue; const x = i % W, z = i / W | 0;
    for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { if (!a && !b || x + a < 0 || x + a >= W || z + b < 0 || z + b >= H) continue; const j = i + a + b * W; if (!ok(j) || a && b && (!ok(i + a) || !ok(i + b * W))) continue;
      const d = D[i] + (a && b ? 1.414 : 1) + (sea ? ty[j] === 1 ? .3 : ty[j] === 7 ? 2 : 0 : Math.abs(Sim.ter().lvl[i] - Sim.ter().lvl[j]) * 2 + (S_().rd[j] ? -.4 : 0)); if (d < D[j] - .001) { D[j] = d; from[j] = i; let n = heap.push([d + Math.hypot(j % W - g % W, (j / W | 0) - (g / W | 0)), j]) - 1; while (n) { const m = n - 1 >> 1; if (heap[m][0] <= heap[n][0]) break; const q = heap[n]; heap[n] = heap[m]; heap[m] = q; n = m; } } } }
  if (D[g] > 1e8) return null; const o = [g]; for (let i = g; i !== s;) { i = from[i]; if (i < 0) return null; o.push(i); } return o.reverse();
}
function way(key, sea) { const S = S_(); if (wayS !== S) { wayC.clear(); wayS = S; } const k = key + (sea ? 's' : 'f'); if (!wayC.has(k)) { const [a, b] = pair(key); wayC.set(k, findWay(S.towns[a], S.towns[b], sea)); } return wayC.get(k); }
function routes(finds) { // finds: how many new ways may be worked out in this call (all, if left out)
  let left = finds === undefined ? 1e9 : finds; const known = key => { if (wayS !== S_()) { wayC.clear(); wayS = S_(); } return wayC.has(key) || left-- > 0; };
  const S = S_(), o = []; for (const key in S.rt) { const [a, b] = pair(key), A = S.towns[a], B = S.towns[b], q = S.rt[key]; if (!A || !B || A.end || B.end) continue;
    const kind = q.p ? 'road' : q.sea ? 'sea' : 'foot'; o.push({ key, a, b, v: q.v, g: q.g || '', kind, ban: q.ban ? 1 : 0, p: q.p || (known(key + (q.sea ? 's' : 'f')) ? way(key, kind === 'sea') : null), e: alive(q.e) }); } return o;
}

/* ---------- what ties one town to the others ---------- */
const KIND = { trade: ['Trade', '#f2b632'], quarrel: ['Quarrels', '#e0483e'], family: ['Family', '#ef8fc0'], faith: ['Belief', '#a58bff'], roots: ['Roots', '#5fcf7a'] };
function roots() { // town -> [town it was settled from, event]
  const S = S_(), o = {}; for (const e of S.log) if ((e.ty === 'found' || e.ty === 'split') && e.T.length > 1) o[e.T[0]] = [e.T[1], e.id]; return Object.assign(o, S.trails && S.trails.r); }
function of(tid) {
  const S = S_(), t = S.towns[tid], o = []; if (!t || t.end) return o; const c = S.clans[t.clan];
  const shut = {}; // trade, and trade that has stopped
  for (const key in S.rt) { const [a, b] = pair(key); if (a !== tid && b !== tid) continue; const u = S.towns[a === tid ? b : a], q = S.rt[key]; if (!u || u.end) continue; if (q.ban) { shut[u.id] = q; continue; }
    const by = q.p ? 'by road' : q.sea ? 'by boat' : 'on foot'; o.push({ k: 'trade', t: u.id, s: clamp(q.v / 60, .08, 1), word: q.g ? `trades ${good(q.g)}` : 'trades', say: `${q.g ? good(q.g).replace(/^./, x => x.toUpperCase()) : 'Bits of everything'} ${q.g === 'diamond' ? 'go' : 'goes'} ${by}. ${q.v > 40 ? 'It is always busy' : q.v > 15 ? 'It is fairly busy' : 'It is quiet'}, since year ${q.y}.`, e: alive(q.e) }); }
  for (const key in S.rel) { const [a, b] = pair(key), r = S.rel[key]; if (a !== t.clan && b !== t.clan || !(r.ban || r.v < -18)) continue; const d = S.clans[a === t.clan ? b : a]; if (!d || d.end) continue; const their = S.tl.filter(u => u.clan === d.id); if (!their.length) continue;
    let L = their.filter(u => shut[u.id]); if (!L.length) L = [their.reduce((x, y) => dist(x, t) <= dist(y, t) ? x : y)]; const ev = r.ev || {}, e = r.ban ? alive(ev.ban) || alive(ev.fight) || alive(ev.cooled) : alive(ev.fight) || alive(ev.cooled) || alive(ev.tale) || alive(ev.rumour);
    for (const u of L) o.push({ k: 'quarrel', t: u.id, s: clamp(-r.v / 80, .15, 1), word: r.ban ? 'not speaking' : 'on edge', say: r.ban ? `The ${c.n} and the ${d.n} are not speaking, so nothing moves between them.` : `The ${c.n} and the ${d.n} get on each other's nerves.`, e }); }
  const kin = {}, wed = {}, idx = Sim.idx(), here = []; for (const p of S.people) if (p.town === tid && !p.gone) here.push(p); // relatives living elsewhere, and weddings remembered
  for (const p of here) { const R = p.kids.concat([p.mo, p.fa]); for (const i of R) { const q = i && idx.get(i); if (q && q.town !== tid && !q.gone) kin[q.town] = (kin[q.town] || 0) + 1; } }
  for (const e of S.log) if (e.ty === 'wedding' && e.T.length > 1 && (e.T[0] === tid || e.T[1] === tid)) { const u = e.T[0] === tid ? e.T[1] : e.T[0]; (wed[u] = wed[u] || []).push(e); }
  for (const u of S.tl) { if (u.id === tid) continue; const k = kin[u.id] || 0, w = wed[u.id] || []; if (!k && !w.length) continue; const l = w[w.length - 1]; o.push({ k: 'family', t: u.id, s: clamp((k + w.length * 2) / 24, .06, 1), word: w.length ? nS(w.length, 'wedding') : k > 2 ? 'close family' : 'some family', say: w.length ? `${nS(w.length, 'wedding')} remembered between them, the last in year ${l.y}.${k ? ` ${k > 1 ? 'Close relatives still visit' : 'One close relative still visits'}.` : ''}` : `People in one have parents or children in the other.`, e: l ? l.id : 0 }); }
  const f = t.f && S.faiths[t.f]; if (f) for (const u of S.tl) if (u.id !== tid && u.f === t.f) { const sh = x => share(x, t.f); o.push({ k: 'faith', t: u.id, s: clamp(sh(t) * sh(u), .08, 1), word: 'same belief', say: `Both believe in ${mid(f.n)}.`, e: alive(f.e) }); }
  const R = roots(); for (const u of S.tl) { if (u.id === tid) continue; const up = R[tid] && R[tid][0] === u.id, dn = R[u.id] && R[u.id][0] === tid; if (up || dn) { const n = up ? t : u, m = up ? u : t; o.push({ k: 'roots', t: u.id, s: .6, word: up ? 'they came from here' : 'they settled it', say: `People from ${m.n} founded ${n.n} in year ${n.y0}.`, e: alive((up ? R[tid] : R[u.id])[1]) }); } }
  return o;
}
let shT = null, shO = null, shM = -1; function share(t, f) { const S = S_(); if (shT !== S || shM !== S.m) { shT = S; shM = S.m; shO = {}; for (const p of S.people) { const o = shO[p.town] = shO[p.town] || { n: 0 }; o.n++; o[p.f || 0] = (o[p.f || 0] || 0) + 1; } } const o = shO[t.id]; return o ? (o[f] || 0) / o.n : 0; }

/* ---------- map views: one colour, one word and three reasons for every town (from the 2D page, plus wealth) ---------- */
const GOOD = '#18a598', OK = '#4a90d9', WARN = '#f2b632', HOT = '#f07f2e', BAD = '#e0483e', NONE = '#8b9499';
const LOOK = [['clans', 'Clans', 'Colours show which clan holds the land.'], ['loyal', 'Loyalty', 'Teal towns are happy in their clan. Red ones may leave it. Tap a town to see why.'], ['faith', 'Beliefs', 'Each colour is a belief. Grey towns have not made up their minds.'],
  ['trade', 'Trade', 'Lines are trade: thicker is busier, red dashes mean it has stopped. Tap a town to see why.'], ['needs', 'Needs', 'Teal towns have what they need. Red ones are hungry. Tap a town to see why.'], ['wealth', 'Wealth', 'Teal towns are well off, compared with everyone else alive now. Tap a town to see why.']];
const KEYS = { loyal: [[GOOD, 'happy'], [OK, 'fine'], [WARN, 'restless'], [BAD, 'may leave']], trade: [[GOOD, 'with most towns'], [OK, 'with about half'], [WARN, 'with a few'], [BAD, 'with nobody']], needs: [[GOOD, 'fine'], [WARN, 'short of something'], [HOT, 'food or space'], [BAD, 'hungry']], wealth: [[GOOD, 'well off'], [OK, 'comfortable'], [WARN, 'getting by'], [BAD, 'poor']] };
function key(m) { const S = S_(); if (KEYS[m]) return KEYS[m]; const n = {}; for (const t of S.tl) { const x = m === 'faith' ? t.f || 0 : t.clan; n[x] = (n[x] || 0) + t.pop; } return Object.keys(n).sort((a, b) => n[b] - n[a]).slice(0, 6).map(i => m === 'faith' ? +i && S.faiths[i] ? [S.faiths[i].col, S.faiths[i].n.replace(/^The /, '')] : [NONE, 'undecided'] : [S.clans[i].col, S.clans[i].n]); }
const months = t => t.pop ? t.food / t.pop / .85 * 12 : 0, wait = () => (20 - S_().m % 12) % 12 || 12;
const mood = v => v > 75 ? 'happy to belong' : v > 50 ? 'fine with it' : v > 30 ? 'restless' : 'thinking of leaving', feel = v => v > 75 ? 'well loved' : v > 58 ? 'liked' : v > 42 ? 'put up with' : v > 28 ? 'grumbled about' : 'close to being thrown out';
function deals(t) { const S = S_(), o = []; for (const k in S.rt) { const [a, b] = pair(k); if (a === t.id || b === t.id) { const u = S.towns[a === t.id ? b : a]; if (u && !u.end) o.push([u, S.rt[k]]); } } return o.sort((x, y) => y[1].v - x[1].v); }
function needs(t) {
  const L = [], m = months(t), w = wait(), full = t.cap ? t.pop / t.cap : 0;
  if (t.hungry > 1) L.push([100, 'hungry', `The stores have been empty for ${nS(t.hungry, 'month')}.`]); else L.push([m < w ? 55 + (w - m) * 4 : m < w + 3 ? 25 : 0, m < w ? 'short of food' : 'fine', `There is food for ${nS(Math.floor(m), 'month')}, and the next harvest is ${nS(w, 'month')} away.`]);
  if (t.cap) L.push([full > 1 ? 50 + Math.min(40, (full - 1) * 90) : full > .85 ? 28 : 0, full > 1 ? 'crowded' : 'fine', `The land feeds about ${Math.round(t.cap)} people, and ${t.pop} live here.`]);
  for (const [g, n, ok] of [['wood', 14, 1], ['stone', 12, t.tool > 0], ['iron', 5, t.tool > 1]]) if (ok) L.push([t[g] < n * .8 ? 30 + (1 - t[g] / n) * 15 : 0, t[g] < n * .8 ? 'needs ' + g : 'fine', t[g] < n * .8 ? `They have ${Math.floor(t[g])} ${g} and want ${n}.` : `They have enough ${g} (${Math.floor(t[g])}).`]);
  if (t.gov && t.gov !== 'none' && !t.ld) L.push([40, 'needs a leader', 'Nobody is in charge.']); return L.sort((a, b) => b[0] - a[0]);
}
function loyalty(t) { // the same sum the simulation does every January, read again for the screen
  const S = S_(), c = S.clans[t.clan], s = S.towns[c.seat]; if (!s || s === t || s.end) return null; const T = S.tl.filter(u => u.clan === c.id), n = T.reduce((a, u) => a + u.pop, 0), l = Sim.idx().get(s.ld), far = dist(t, s);
  let why = { 'the distance': -far / 11, 'a different faith': t.f && s.f ? t.f === s.f ? 1.6 : -2.2 : 0, 'the clan being too big': -Math.max(0, n - 110) / 55 - Math.max(0, T.length - 3) * .7, 'the leader': l ? (s.ap - 50) / 11 : -1, 'going hungry without help': t.hungry > 1 && s.food > s.pop ? -5 : 0 };
  if (K && K.S() === S) try { why = K.flt('loyalty', why, { t, s }) || why; } catch (e) {}
  const r = S.rt[rkey(t.id, s.id)]; if (r && r.rd && !r.ban) why.road = 1.3;
  const TIE = { 'the distance': () => `${s.n} decides things, and it is ${Math.round(far)} tiles away.`, 'a different faith': v => v > 0 ? `They believe the same things as ${s.n}.` : `They believe in ${S.faiths[t.f] ? mid(S.faiths[t.f].n) : 'something else'}, and ${s.n} does not.`, 'the clan being too big': () => `The clan has grown to ${nS(T.length, 'town')} and ${n} people. They feel lost in it.`, 'the leader': () => l ? `${nm(l.id)}, who leads the clan, is ${feel(s.ap)}.` : `Nobody leads the clan from ${s.n}.`, 'going hungry without help': () => `They are hungry while ${s.n} has food to spare.`, road: () => `${r.p ? 'A road joins' : 'Boats join'} them to ${s.n}.` };
  return Object.keys(why).filter(k => Math.abs(why[k]) > .05).sort((a, b) => Math.abs(why[b]) - Math.abs(why[a])).map(k => [why[k], TIE[k] ? TIE[k](why[k]) : `${why[k] > 0 ? 'Holding them close' : 'Pushing them away'}: ${k}.`]);
}
function wealthOf() { const S = S_(), o = {}, all = []; for (const p of S.people) if (p.w !== undefined && (S.m - p.b) / 12 >= 16) { const q = o[p.town] = o[p.town] || { w: 0, n: 0, top: null }; q.w += p.w; q.n++; if (!q.top || p.w > q.top.w) q.top = p; } for (const i in o) { o[i].a = o[i].w / o[i].n; all.push(o[i].a); } all.sort((a, b) => a - b); o.mid = all.length ? all[all.length >> 1] || 1 : 1; return o; }
function reasons(id, k) {
  const S = S_(), t = S.towns[id], R = []; let h = ''; if (!t || t.end) return ['', []];
  if (k === 'clans') { const c = S.clans[t.clan], n = S.tl.filter(u => u.clan === c.id).length, r = roots()[t.id]; h = `Why ${t.n} is ${/^[AEIOU]/.test(c.n) ? 'an' : 'a'} ${c.n} town`; const g = c.ev && alive(c.ev.secede), e = g && Sim.event(g); R.push([1, c.seat === t.id ? 'The clan decides things here.' : `The clan decides things in ${S.towns[c.seat] ? S.towns[c.seat].n : 'nowhere in particular'}.`]); if (e && e.T[0] === t.id) R.push([-1, `They voted to leave the ${S.clans[c.from] ? S.clans[c.from].n : 'others'} in year ${e.y}.`]); else if (r) R.push([1, `People from ${S.towns[r[0]].n} founded it in year ${t.y0}.`]); R.push([1, n > 1 ? `It is one of ${n} towns in the clan.` : 'It is the only town in the clan.']); }
  if (k === 'loyal') { const c = S.clans[t.clan], L = loyalty(t); if (!L) return [`The ${c.n} are run from here`, [[1, 'This is where the clan decides things, so there is nobody to leave.']]]; const v = t.loy === undefined ? 65 : t.loy; h = `Why ${t.n} is ${mood(v)}`; L.push([2.6, 'They have always belonged, and leaving is a lot of work.']); const up = v > 50 ? -1 : 1; R.push(...L.sort((a, b) => up * (a[0] - b[0]))); }
  if (k === 'faith') {
    const n = {}; let all = 0; for (const p of S.people) if (p.town === t.id) { all++; n[p.f || 0] = (n[p.f || 0] || 0) + 1; } const none = n[0] || 0, L = Object.keys(n).filter(q => +q && S.faiths[q]).map(q => [S.faiths[q], n[q]]).sort((a, b) => b[1] - a[1]), f = S.faiths[t.f];
    h = f ? `Why ${t.n} believes in ${mid(f.n)}` : `Why ${t.n} believes nothing in particular`;
    if (f) { const b = Object.values(S.bl).find(b => b.t === t.id && b.f2 === f.id && !b.ruin), pr = S.people.find(p => p.town === t.id && p.j === 'priest'), near = deals(t).filter(x => !x[1].ban && x[0].f === f.id); R.push([1, `${n[f.id] || 0} of ${all} people believe it.`]); if (S.towns[Sim.own()[f.at]] === t) R.push([1, `It began here in year ${f.y}. ${f.why}`]); if (pr) R.push([1, `${nm(pr.id)} is priest here and talks about it a good deal.`]); if (b) R.push([1, `They built ${b.k === 'temple' ? 'a temple' : 'a shrine'} to it.`]); if (near.length) R.push([1, `They trade with ${near.slice(0, 2).map(x => x[0].n).join(' and ')}, who believe the same.`]); if (L[1]) R.push([-1, `${L[1][1]} would rather have ${mid(L[1][0].n)}.`]); }
    else { if (L[0]) R.push([-1, `The biggest belief is ${mid(L[0][0].n)}, with ${L[0][1]} of ${all}. It takes about a third of the town.`]); R.push([-1, `${none} of ${all} believe in nothing.`]); if (L.length > 1) R.push([-1, `The rest are split between ${L.length} beliefs.`]); if (!L.length) R.push([-1, 'Nothing strange enough has happened here yet.']); }
  }
  if (k === 'trade') {
    const D = deals(t), on = D.filter(x => !x[1].ban), off = D.filter(x => x[1].ban), need = { wood: 14, stone: 12, iron: 5, diamond: 1.2 }, G = Object.keys(need), spare = G.filter(g => t[g] > need[g] * 1.5), low = G.filter(g => t[g] < need[g] * .8 && (g !== 'iron' || t.tool > 1) && (g !== 'diamond' || t.tool > 2)).map(good); h = on.length ? `Why ${t.n} trades with ${on.length === 1 ? on[0][0].n : on.length + ' towns'}` : `Why nobody trades with ${t.n}`;
    if (on[0]) R.push([1, `The busiest route is ${on[0][1].rd ? on[0][1].p ? 'the road' : 'the boat' : 'the footpath'} to ${on[0][0].n}${on[0][1].g ? `, mostly for ${good(on[0][1].g)}` : ''}.`]); if (off.length) R.push([-1, `Nothing moves to or from ${off.slice(0, 2).map(x => x[0].n).join(' and ')}. The clans are not speaking.`]); if (t.pop < 6) R.push([-1, 'It takes 6 people before anyone bothers to come.']);
    if (spare.length || low.length) R.push([low.length ? -1 : 1, `${spare.length ? `They have ${list(spare.map(good))} to spare` : 'They have nothing to spare'}${low.length ? ` and are short of ${list(low)}` : ''}.`]); const w = S.people.filter(p => p.town === t.id && p.j === 'trade'); if (w.length) R.push([1, `${w.map(p => nm(p.id)).join(' and ')} ${w.length > 1 ? 'work as traders' : 'works as a trader'}.`]); else if (on.length) R.push([-1, 'Nobody here does it for a living, so friendships grow slowly.']); if (!D.length) R.push([-1, 'No other town is close enough, or wants what they have.']);
  }
  if (k === 'needs') { const L = needs(t); h = L[0][0] < 20 ? `${t.n} is doing fine` : `What ${t.n} needs`; R.push(...L.map(x => [x[0] < 20 ? 1 : -1, x[2]])); }
  if (k === 'wealth') { const M = wealthOf(), q = M[t.id], r = q ? q.a / M.mid : 0, l = wealthWord(r), D = deals(t).filter(x => !x[1].ban), J = {}; for (const p of S.people) if (p.town === t.id && p.j) J[p.j] = 1; h = `Why ${t.n} is ${l[1]}`; if (q) { const pc = Math.round((r - 1) * 100); R.push([r >= .95 ? 1 : -1, Math.abs(pc) < 6 ? 'Households here own about what everyone else does.' : `Households own ${Math.abs(pc)}% ${pc > 0 ? 'more' : 'less'} than in a middling town.`]); if (t.gini > .33) R.push([-1, `${t.gini > .46 ? 'Most of it is in a few hands' : 'It is shared unevenly'}. ${nm(q.top.id)} has the most.`]); }
    const jobs = Object.keys(J).length; R.push([jobs > 3 ? 1 : -1, jobs ? `${nS(jobs, 'kind')} of work pay better than farming.` : 'Everyone farms, and farming pays little.']); if (D.length > 2) R.push([1, `Goods come in from ${D.length} towns.`]); if (t.hungry > 1) R.push([-1, 'They are hungry, and spending what they saved.']); }
  return [h, R.slice(0, 3)];
}
const wealthWord = r => r > 1.25 ? [GOOD, 'well off'] : r > .92 ? [OK, 'comfortable'] : r > .7 ? [WARN, 'getting by'] : [BAD, 'poor'];
function lens(k) {
  const S = S_(), o = {}, M = k === 'wealth' ? wealthOf() : null, cnt = {}; if (k === 'trade') for (const q in S.rt) if (!S.rt[q].ban) for (const i of pair(q)) cnt[i] = (cnt[i] || 0) + 1;
  for (const t of S.tl) {
    if (k === 'clans') { const c = S.clans[t.clan]; o[t.id] = { col: c.col, word: '' }; }
    if (k === 'loyal') { const v = t.loy === undefined ? 65 : t.loy, seat = S.clans[t.clan].seat === t.id; o[t.id] = seat ? { col: GOOD, word: 'in charge' } : v > 75 ? { col: GOOD, word: 'happy' } : v > 50 ? { col: OK, word: 'fine' } : v > 30 ? { col: WARN, word: 'restless' } : { col: BAD, word: 'may leave' }; }
    if (k === 'faith') { const f = S.faiths[t.f]; o[t.id] = f ? { col: f.col, word: f.n.replace(/^The /, '') } : { col: NONE, word: 'undecided' }; }
    if (k === 'trade') { const n = cnt[t.id] || 0, q = n / Math.max(1, S.tl.length - 1); o[t.id] = { col: q > .66 ? GOOD : q > .4 ? OK : n ? WARN : BAD, word: n ? nS(n, 'partner') : 'alone' }; }
    if (k === 'needs') { const n = needs(t)[0]; o[t.id] = { col: n[0] >= 90 ? BAD : n[0] >= 50 ? HOT : n[0] >= 30 ? WARN : GOOD, word: n[1] }; }
    if (k === 'wealth') { const q = M[t.id], w = wealthWord(q ? q.a / M.mid : 0); o[t.id] = { col: w[0], word: w[1] }; }
  } return o;
}

/* ---------- one family through time ---------- */
function ribbon(fm) {
  const S = S_(), Y = Sim.year(), T = S.trails && S.trails.f && S.trails.f[fm] || [], rows = [], L = S.people.filter(p => p.fm === fm && !p.gone); if (!L.length && !T.length) return null;
  const first = T.length ? T[0][0] : Y; // before the record began, work back from where living members were born
  const byName = {}; for (const i in S.towns) byName[S.towns[i].n] = +i; if (first - 10 > 0 && first > 20) { const B = L.map(p => { const b = p.bio && p.bio[0], g = b && /^born in (\S+?)(?: |$)/.exec(b[1]); return [Math.floor(p.b / 12) + 1, g && byName[g[1]] || 0]; }).filter(x => x[1] && x[0] < first).sort((a, b) => a[0] - b[0]); const h = {}; let y = 0; for (const [b, t] of B) { h[t] = (h[t] || 0) + 1; const d = Math.floor(b / 10) * 10; if (d !== y || !rows.length) { rows.push({ y: b, h: Object.assign({}, h), guess: 1 }); y = d; } else rows[rows.length - 1].h = Object.assign({}, h); } }
  for (const r of T) { const h = {}; for (let i = 1; i < r.length; i += 2) h[r[i]] = r[i + 1]; rows.push({ y: r[0], h }); }
  if (L.length) { const h = {}; for (const p of L) h[p.town] = (h[p.town] || 0) + 1; if (rows.length && rows[rows.length - 1].y >= Y) rows.pop(); rows.push({ y: Y, h }); }
  const sum = {}, seen = {}, moves = []; let was = null; for (const r of rows) { for (const t in r.h) { sum[t] = (sum[t] || 0) + r.h[t]; if (seen[t] === undefined) seen[t] = r.y; if (was && !was.h[t]) { let b = 0, bn = 0; const rt = roots()[t]; for (const u in was.h) { const v = was.h[u] + (rt && rt[0] === +u ? 100 : 0); if (+u !== +t && v > bn) { bn = v; b = +u; } } if (b) moves.push({ y: r.y, y0: was.y, from: b, to: +t, n: r.h[t], e: rt && Math.abs(S.towns[t].y0 - r.y) <= 10 ? alive(rt[1]) : 0 }); } } was = r; }
  const lanes = Object.keys(sum).map(Number).filter(t => S.towns[t]).sort((a, b) => sum[b] - sum[a]).slice(0, 7).sort((a, b) => seen[a] - seen[b] || a - b), nmz = S.families && S.families.names && S.families.names[fm];
  return { id: fm, name: nmz ? nmz.n : nm(fm), named: !!nmz, y0: rows[0].y, y1: rows[rows.length - 1].y, rows, lanes, moves, n: L.length, since: T.length && !rows[0].guess ? 0 : first };
}
function rumours() { const d = S_().society; if (!d) return []; const o = []; for (const r of d.rumours || []) o.push({ id: 'r' + r.id, o: r.o, live: 1, path: r.path, e: alive(r.le) || alive(r.e), t0: r.t0, t: r.t }); for (const r of d.legends || []) o.push({ id: 'l' + r.e, o: r.o, live: 0, path: r.path, e: alive(r.e), t0: r.t0, t: r.t }); return o.filter(r => r.path && r.path.length); }
function changed(a, b) { // which words of b were not in a: [[text, 1 if new]]
  const A = a.split(' '), B = b.split(' '); let i = 0, j = 0; while (i < A.length && i < B.length && A[i] === B[i]) i++; while (j < A.length - i && j < B.length - i && A[A.length - 1 - j] === B[B.length - 1 - j]) j++; return [[B.slice(0, i).join(' '), 0], [B.slice(i, B.length - j).join(' '), 1], [B.slice(B.length - j).join(' '), 0]].filter(x => x[0]);
}
const Ties = { KIND, LOOK, key, lens, reasons, of, routes, ribbon, rumours, roots, changed, plain, version: 1 };

if (!inNode && typeof document !== 'undefined') {
let E = null, THREE = null, root = null, on = { routes: 1, talk: 1, borders: 1, rumours: 1 }, mode = 'clans', ins = { left: 0, right: 0, top: 0, bottom: 0 }, small = false, VW = 1, VH = 1, worldS = null, past = null;
let rB = null, rR = null, rT = null; // ribbons: borders, routes, threads
const cost = { ms: 0, n: 0, tris: 0, calls: 0 };
const open = (k, id) => { const G = window.Gui; if (G && G.open) G.open(k, id); else if (Ties.open) Ties.open(k, id); };
const esc = s => String(s).replace(/[&<>"']/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));

/* ---------- where things are ---------- */
const HC = new Float32Array(384 * 384); // height, one sample per 4 blocks, filled as needed
const raw = (x, z) => { x = clamp(x | 0, 0, 1535); z = clamp(z | 0, 0, 1535); let y = NaN; const L = window.Land; try { if (L && L.walk) y = Math.max(L.walk(x, z), L.level && L.level(x, z) || 0); else y = E.height ? E.height(x, z) : NaN; } catch (e) {} if (!(y > -99)) try { y = window.City.height(x, z); } catch (e) {} if (!(y > -99)) y = 58 + Sim.ter().lvl[(x >> 4) + (z >> 4) * W] * 6; return y; };
const hi = (x, z) => { const i = clamp(x >> 2, 0, 383) + clamp(z >> 2, 0, 383) * 384; let y = HC[i]; if (y !== y) y = HC[i] = Math.max(62, raw((x >> 2) * 4 + 2, (z >> 2) * 4 + 2)); return y; };
const cx = t => t.x * T16 + 8, cz = t => t.y * T16 + 8;
const cam = () => E.camera, P = { x: 0, y: 0, d: 0, vis: false }; let pv = null, camX = 0, camY = 0, camZ = 0, wpp = .001; // pv: projection times view, once a frame
function lookAtCam() { const c = cam(); if (!c) return false; const m = c.matrixWorldInverse; c.updateMatrixWorld(); m.copy(c.matrixWorld).invert(); pv.multiplyMatrices(c.projectionMatrix, m); const e = c.matrixWorld.elements; camX = e[12]; camY = e[13]; camZ = e[14]; const cv = E.canvas || (E.renderer && E.renderer.domElement); VW = cv && cv.clientWidth || innerWidth; VH = cv && cv.clientHeight || innerHeight; small = Math.min(VW, VH) < 600; wpp = 2 * Math.tan((c.fov || 45) * Math.PI / 360) / (c.zoom || 1) / VH; return true; }
function scr(x, y, z) { const e = pv.elements, w = e[3] * x + e[7] * y + e[11] * z + e[15]; P.d = Math.hypot(x - camX, y - camY, z - camZ); if (w <= .1) { P.vis = false; P.x = P.y = -9999; return P; } P.x = ((e[0] * x + e[4] * y + e[8] * z + e[12]) / w + 1) * VW / 2; P.y = (1 - (e[1] * x + e[5] * y + e[9] * z + e[13]) / w) * VH / 2; P.vis = P.x > -40 && P.x < VW + 40 && P.y > -40 && P.y < VH + 40; return P; }
let camD = 900; const midPt = { x: 768, z: 768 };
function where() { let c = null; try { c = E.cam && E.cam(); } catch (e) {} if (c && c.d) { camD = c.d; midPt.x = c.x; midPt.z = c.z; return; } const m = cam().matrixWorld.elements, k = m[9] > .02 ? (camY - 66) / m[9] : 900; camD = clamp(k, 10, 4000); midPt.x = camX - m[8] * camD; midPt.z = camZ - m[10] * camD; }

/* ---------- a ribbon: many lines of steady width on screen, one draw call ---------- */
const VS = `attribute vec3 pv;attribute vec3 nx;attribute vec4 dt;attribute vec4 cl;attribute vec2 fl;uniform vec2 res;uniform float px;uniform float bias;varying vec4 vC;varying vec3 vS;varying vec2 vF;
#include <common>
#include <logdepthbuf_pars_vertex>
vec4 pr(vec3 p){vec4 m=modelViewMatrix*vec4(p,1.);float l=length(m.xyz);m.xyz*=1.-min(bias+l*.012*step(.01,bias),l*.4)/l;return projectionMatrix*m;}
void main(){vec4 c=pr(position),a=pr(pv),b=pr(nx);vec2 s=c.xy/max(c.w,.1),d=(b.w<.2?s:b.xy/b.w)-(a.w<.2?s:a.xy/a.w);d*=res;float l=length(d);d=l<1e-4?vec2(1.,0.):d/l;
float w=dt.y*px;c.xy+=vec2(-d.y,d.x)*(dt.x*(w*.5+1.)+dt.z*px)*2./res*c.w;vC=cl;vS=vec3(dt.x*(w*.5+1.),w*.5,dt.w);vF=fl;gl_Position=c;
#include <logdepthbuf_vertex>
}`;
const FS = `uniform float time;uniform float grow;varying vec4 vC;varying vec3 vS;varying vec2 vF;
#include <common>
#include <logdepthbuf_pars_fragment>
void main(){
#include <logdepthbuf_fragment>
float e=abs(vS.x),a=vC.a*smoothstep(vS.y+.6,vS.y-.6,e);vec3 c=vC.rgb;if(vF.x>0.){float q=fract(vS.z/vF.x-time*vF.y);a*=smoothstep(.0,.06,q)*smoothstep(.62,.56,q);}else if(vF.y!=0.){float q=fract(vS.z/90.-time*vF.y);c=mix(c,vec3(1.),.55*smoothstep(.0,.12,q)*smoothstep(.3,.12,q));}
if(vS.y>1.2)c*=mix(1.,.45,smoothstep(vS.y-1.1,vS.y+.2,e));if(a<.01||vS.z>grow)discard;gl_FragColor=vec4(c,a);}`;
function Ribbon(bias, order) {
  const u = { res: { value: new THREE.Vector2(1, 1) }, px: { value: 1 }, bias: { value: bias }, time: { value: 0 }, grow: { value: 1e9 } };
  const m = new THREE.ShaderMaterial({ uniforms: u, vertexShader: VS, fragmentShader: FS, transparent: true, depthWrite: false, depthTest: bias > 0, side: THREE.DoubleSide });
  const mesh = new THREE.Mesh(new THREE.BufferGeometry(), m); mesh.frustumCulled = false; mesh.renderOrder = order; mesh.visible = false; mesh.raycast = () => {}; mesh.name = 'ties'; E.add ? E.add(mesh) : E.scene.add(mesh);
  return { mesh, u, tris: 0, set(L) {
    let n = 0, s = 0; for (const l of L) { n += l.pts.length / 3 * 2; s += l.pts.length / 3 - 1; } mesh.geometry.dispose(); mesh.visible = n > 0; this.tris = s * 2; if (!n) return;
    const p = new Float32Array(n * 3), a = new Float32Array(n * 3), b = new Float32Array(n * 3), d = new Float32Array(n * 4), c = new Float32Array(n * 4), f = new Float32Array(n * 2), ix = new Uint32Array(s * 6); let v = 0, q = 0;
    for (const l of L) { const P = l.pts, k = P.length / 3, C = rgb(l.col); let al = 0; for (let i = 0; i < k; i++) {
      const o = i * 3, pr = (l.loop ? (i ? i - 1 : k - 2) : Math.max(0, i - 1)) * 3, ne = (l.loop ? (i < k - 1 ? i + 1 : 1) : Math.min(k - 1, i + 1)) * 3; if (i) al += Math.hypot(P[o] - P[o - 3], P[o + 1] - P[o - 2], P[o + 2] - P[o - 1]);
      for (let e = 0; e < 2; e++) { const j = v * 3, r = v * 4; for (let g = 0; g < 3; g++) { p[j + g] = P[o + g]; a[j + g] = P[pr + g]; b[j + g] = P[ne + g]; c[r + g] = C[g]; } c[r + 3] = l.a * (l.as ? l.as[i] : 1); d[r] = e ? 1 : -1; d[r + 1] = l.w; d[r + 2] = l.off || 0; d[r + 3] = al; f[v * 2] = l.dash || 0; f[v * 2 + 1] = l.flow || 0; v++; }
      if (i) { ix[q++] = v - 4; ix[q++] = v - 3; ix[q++] = v - 2; ix[q++] = v - 2; ix[q++] = v - 3; ix[q++] = v - 1; } } }
    const g = new THREE.BufferGeometry(), A = (n, x, z) => g.setAttribute(n, new THREE.BufferAttribute(x, z)); A('position', p, 3); A('pv', a, 3); A('nx', b, 3); A('dt', d, 4); A('cl', c, 4); A('fl', f, 2); g.setIndex(new THREE.BufferAttribute(ix, 1)); mesh.geometry = g; } };
}
const rgbC = {}; const rgb = h => rgbC[h] || (rgbC[h] = [1, 3, 5].map(i => parseInt(h.slice(i, i + 2), 16) / 255));

/* ---------- borders: tile edges, joined into loops, rounded, laid on the land ---------- */
let bSig = 0, bT = -1e9;
let f0 = 0, later = 0, job = null; const spare = ms => performance.now() - f0 < ms; // slow first-time work is spread over frames
function groups() { const S = S_(), own = Sim.own(); if (past) return i => past.o[i]; const c = []; for (const id in S.towns) c[id] = S.towns[id].clan; return i => own[i] ? c[own[i]] || 0 : 0; }
function borders() {
  const g = groups(), G = new Uint16Array(N); let h = 7; for (let i = 0; i < N; i++) { G[i] = g(i); h = (Math.imul(h, 31) + G[i]) | 0; } if (h === bSig) return false; bSig = h;
  const S = S_(), ty = Sim.ter().type, CW = W + 1, wet = i => ty[i] < 2, by = {}, L = [];
  const add = (c, x0, z0, x1, z1, o) => { const m = by[c] = by[c] || new Map(), k = x0 + z0 * CW, e = { x0, z0, x1, z1, a: o < 0 ? 0 : G[o] ? 1 : wet(o) ? 0 : .5, used: 0 }; m.has(k) ? m.get(k).push(e) : m.set(k, [e]); };
  for (let z = 0; z < H; z++) for (let x = 0; x < W; x++) { const i = x + z * W, c = G[i]; if (!c || wet(i)) continue; const q = (a, b) => x + a < 0 || x + a >= W || z + b < 0 || z + b >= H ? -1 : i + a + b * W, t = q(0, -1), r = q(1, 0), b = q(0, 1), l = q(-1, 0), df = j => j < 0 || G[j] !== c || wet(j); if (df(t)) add(c, x, z, x + 1, z, t); if (df(r)) add(c, x + 1, z, x + 1, z + 1, r); if (df(b)) add(c, x + 1, z + 1, x, z + 1, b); if (df(l)) add(c, x, z + 1, x, z, l); }
  for (const c in by) { const col = S.clans[c] ? S.clans[c].col : '#ffffff', m = by[c]; for (const E0 of m.values()) for (const s of E0) { if (s.used) continue; const loop = []; let e = s; while (e && !e.used) { e.used = 1; loop.push(e); const nx = (m.get(e.x1 + e.z1 * CW) || []).filter(q => !q.used), dx = e.x1 - e.x0, dz = e.z1 - e.z0; e = nx.length > 1 ? nx.find(q => q.x1 - q.x0 === -dz && q.z1 - q.z0 === dx) || nx[0] : nx[0]; } // turn right first: keeps corners that only touch apart
    if (loop.length < 9 || !loop.some(e => e.a)) continue; let pts = loop.map(e => [(e.x0 + e.x1) * 8, (e.z0 + e.z1) * 8, e.a]); for (let k = 0; k < 1; k++) { const o = []; for (let i = 0; i < pts.length; i++) { const a = pts[i], b = pts[(i + 1) % pts.length]; o.push([a[0] * .75 + b[0] * .25, a[1] * .75 + b[1] * .25, a[2] * .75 + b[2] * .25], [a[0] * .25 + b[0] * .75, a[1] * .25 + b[1] * .75, a[2] * .25 + b[2] * .75]); } pts = o; }
    pts.push(pts[0]); const n = pts.length, X = new Float32Array(n * 3), as = new Float32Array(n); for (let i = 0; i < n; i++) { const a = pts[i ? i - 1 : n - 2], b = pts[i < n - 1 ? i + 1 : 1], dx = b[0] - a[0], dz = b[1] - a[1], l = Math.hypot(dx, dz) || 1, x = pts[i][0] - dz / l * 1.4, z = pts[i][1] + dx / l * 1.4; X[i * 3] = x; X[i * 3 + 1] = NaN; X[i * 3 + 2] = z; as[i] = pts[i][2] < .02 ? 0 : pts[i][2]; }
    L.push({ pts: X, as, col, a: .16, w: 11, off: -5, loop: 1 }, { pts: X, as, col, a: .95, w: 2.6, loop: 1 }); } }
  job = { L, l: 0, i: 0 }; return true;
}
function lay() { // give the borders their heights, a few milliseconds at a time
  const j = job; for (; j.l < j.L.length; j.l += 2, j.i = 0) { const X = j.L[j.l].pts, n = X.length / 3; for (; j.i < n; j.i++) { if (!spare(2.5)) return; const o = j.i * 3, x = X[o], z = X[o + 2]; X[o + 1] = Math.max(hi(x - 3, z), hi(x + 3, z), hi(x, z - 3), hi(x, z + 3)) + 1.5; } } rB.set(j.L); job = null;
}

/* ---------- carts, pack animals and boats ---------- */
const GOODCOL = { wood: '#9a6b3c', stone: '#a9adb1', iron: '#e0b194', diamond: '#5fe0e0', '': '#e9c64e' }, paths = new Map(), wag = new Map(); let mesh3 = null, rtList = [], rtT = -1e9, rtSig = '', wob = 0;
function boxes(L) { // [w, h, d, x, y, z, colour] -> one geometry
  const P = [], Nn = [], C = [], I = []; for (const [w, h, d, x, y, z, c] of L) { const g = new THREE.BoxGeometry(w, h, d), p = g.attributes.position.array, n = g.attributes.normal.array, i = g.index.array, k = P.length / 3, q = new THREE.Color(c); if (E.renderer && E.renderer.outputEncoding === THREE.sRGBEncoding) q.convertSRGBToLinear(); for (let a = 0; a < p.length; a += 3) { P.push(p[a] + x, p[a + 1] + y, p[a + 2] + z); Nn.push(n[a], n[a + 1], n[a + 2]); C.push(q.r, q.g, q.b); } for (const a of i) I.push(a + k); g.dispose(); }
  const g = new THREE.BufferGeometry(); g.setAttribute('position', new THREE.Float32BufferAttribute(P, 3)); g.setAttribute('normal', new THREE.Float32BufferAttribute(Nn, 3)); g.setAttribute('color', new THREE.Float32BufferAttribute(C, 3)); g.setIndex(I); return g; }
const animal = (x, c, d) => [[1.3, .7, .7, x, 1.05, 0, c], [.5, .5, .5, x + .85, 1.6, 0, c], [.12, .3, .1, x + .72, 1.98, .15, d], [.12, .3, .1, x + .72, 1.98, -.15, d], [.2, .75, .2, x + .5, .37, .22, d], [.2, .75, .2, x + .5, .37, -.22, d], [.2, .75, .2, x - .5, .37, .22, d], [.2, .75, .2, x - .5, .37, -.22, d]];
const wheel = (x, z) => [[.9, .22, .12, x, .5, z, '#4b3322'], [.22, .9, .12, x, .5, z, '#4b3322'], [.64, .64, .08, x, .5, z, '#6b4a30']];
const CAP = () => small ? 60 : 110;
function carts() {
  const mk = (g, n, tint) => { const m = new THREE.InstancedMesh(g, new THREE.MeshLambertMaterial({ vertexColors: true }), n); if (tint) for (let i = 0; i < n; i++) m.setColorAt(i, new THREE.Color('#ffffff')); m.count = 0; m.frustumCulled = false; m.castShadow = false; m.raycast = () => {}; E.add ? E.add(m) : E.scene.add(m); return m; };
  const cart = boxes([[2.2, .2, 1.3, -.7, .85, 0, '#8a6238'], [2.2, .5, .12, -.7, 1.15, .62, '#a57b4d'], [2.2, .5, .12, -.7, 1.15, -.62, '#a57b4d'], [.12, .5, 1.3, -1.8, 1.15, 0, '#8a6238'], [1.4, .1, .1, .9, .9, .4, '#6b4a30'], [1.4, .1, .1, .9, .9, -.4, '#6b4a30'], ...wheel(-.8, .74), ...wheel(-.8, -.74), ...animal(1.6, '#8d7a69', '#5c4d42')]);
  const pack = boxes([...animal(0, '#c9a778', '#8f7350'), [.5, .5, .24, -.1, 1.05, .46, '#7a4a2c'], [.5, .5, .24, -.1, 1.05, -.46, '#7a4a2c'], [.4, .7, .35, 1.7, 1.05, .3, '#4f6fa8'], [.36, .36, .36, 1.7, 1.6, .3, '#d9a06f'], [.3, .7, .3, 1.7, .35, .3, '#3a3f48']]);
  const boat = boxes([[4.2, .5, 1.6, 0, .1, 0, '#7a5735'], [3.2, .4, 2, 0, .35, 0, '#8a6238'], [.8, .5, .9, 2.3, .35, 0, '#7a5735'], [.16, 4.2, .16, .3, 2.4, 0, '#4b3322'], [.12, 2.5, 2.4, .42, 2.9, 0, '#f3efe2'], [.14, .5, 2.4, .43, 2.9, 0, '#c8453b']]);
  const load = boxes([[.75, .6, .55, .42, .3, .28, '#ffffff'], [.75, .6, .55, .42, .3, -.3, '#e4e4e4'], [.75, .6, .55, -.42, .3, .28, '#ededed'], [.75, .6, .55, -.42, .3, -.3, '#ffffff'], [.75, .5, .6, 0, .85, 0, '#f4f4f4']]);
  mesh3 = { road: mk(cart, 112), foot: mk(pack, 60), sea: mk(boat, 60), load: mk(load, 112, 1) };
}
function pathOf(r) { // blocks along the way, with heights; kept until its turn to be looked at again
  let q = paths.get(r.key); if (q && q.n === r.p.length && q.kind === r.kind && !q.old) return q; const p = r.p; if (p.length < 2) return null;
  let j = making.get(r.key); if (!j) { const L = [], add = (x, z) => L.push(x, 0, z); for (let i = 0; i < p.length - 1; i++) { const x = p[i] % W * 16 + 8, z = (p[i] / W | 0) * 16 + 8, X = p[i + 1] % W * 16 + 8, Z = (p[i + 1] / W | 0) * 16 + 8, n = 8; for (let k = 0; k < n; k++) add(x + (X - x) * k / n, z + (Z - z) * k / n); } const e = p[p.length - 1]; add(e % W * 16 + 8, (e / W | 0) * 16 + 8); making.set(r.key, j = { P: new Float32Array(L), i: 0 }); }
  const P = j.P, k = P.length / 3; for (; j.i < k; j.i++) { if (!spare(2.5)) { later = 1; return q && q.n === p.length && q.kind === r.kind ? q : null; } const o = j.i * 3, x = P[o], z = P[o + 2]; let y; if (r.kind === 'sea') { y = 62; try { y = window.Land.level(x | 0, z | 0) || 62; } catch (e) {} y += .7; } else y = Math.max(62, raw(x, z)) + 1; P[o + 1] = y; }
  making.delete(r.key); const C = new Float32Array(k); for (let pass = 0; pass < 2 && r.kind !== 'sea'; pass++) for (let i = 1; i < k - 1; i++) { const m = (P[i * 3 - 2] + P[i * 3 + 4]) / 2; if (m > P[i * 3 + 1]) P[i * 3 + 1] = Math.min(m, P[i * 3 + 1] + .5); } for (let i = 1; i < k; i++) C[i] = C[i - 1] + Math.hypot(P[i * 3] - P[i * 3 - 3], P[i * 3 + 2] - P[i * 3 - 1]);
  q = { P, C, len: C[k - 1], k, n: p.length, kind: r.kind }; paths.set(r.key, q); return q;
}
const making = new Map();
const at = { x: 0, y: 0, z: 0 }; function along(q, u) { u = clamp(u, 0, q.len); let a = 0, b = q.k - 1; while (b - a > 1) { const m = a + b >> 1; if (q.C[m] <= u) a = m; else b = m; } const f = (u - q.C[a]) / (q.C[b] - q.C[a] || 1), P = q.P; at.x = P[a * 3] + (P[b * 3] - P[a * 3]) * f; at.y = P[a * 3 + 1] + (P[b * 3 + 1] - P[a * 3 + 1]) * f; at.z = P[a * 3 + 2] + (P[b * 3 + 2] - P[a * 3 + 2]) * f; return at; }
function listRoutes(now) { if (now - rtT < 1500) return; rtT = now; rtList = routes(3).filter(r => r.p && r.p.length > 1).sort((a, b) => b.v - a.v); let s = mode + (small ? 1 : 0); for (const r of rtList) s += '|' + r.key + r.ban + r.g + (r.v / 6 | 0); if (s !== rtSig) { rtSig = s; drawRoutes(); }
  if (rtList.length && wob++ % 3 === 0) { const r = rtList[(wob / 3 | 0) % rtList.length]; const q = paths.get(r.key); if (q) q.old = 1; } const live = new Set(rtList.map(r => r.key)); for (const k of wag.keys()) if (!live.has(k)) wag.delete(k); }
function drawRoutes() { if (mode !== 'trade' || !on.routes) { rR.set([]); return; } later = 0; const L = []; let foot = 0; for (const r of rtList) { if (r.kind === 'foot' && (r.ban || foot++ >= (small ? 6 : 14))) continue; const q = pathOf(r); if (!q) continue; const up = new Float32Array(q.P); for (let i = 1; i < up.length; i += 3) up[i] += 1.2; L.push(r.ban ? { pts: up, col: '#ff5a4d', a: .95, w: 3, dash: 34 } : { pts: up, col: r.kind === 'sea' ? '#8fe0f0' : r.kind === 'foot' ? '#e8d9b0' : '#ffd766', a: r.kind === 'foot' ? .7 : .95, w: 1.8 + r.v / 11, flow: .35 }); } if (later) redo = 1; else redo = 0; rR.set(L); }
let redo = 0;
const V = { road: 0, foot: 0, sea: 0, load: 0 }; const rnd = n => { n = Math.imul(n ^ n >>> 15, 0x2C1B3C6D); n = Math.imul(n ^ n >>> 12, 0x297A2D39); return ((n ^ n >>> 15) >>> 0) / 4294967296; };
const tone = {}; function put(m, i, x, y, z, dx, dz, s, sy) { const a = m.instanceMatrix.array, o = i * 16; a[o] = dx * s; a[o + 1] = 0; a[o + 2] = dz * s; a[o + 3] = 0; a[o + 4] = 0; a[o + 5] = sy; a[o + 6] = 0; a[o + 7] = 0; a[o + 8] = -dz * s; a[o + 9] = 0; a[o + 10] = dx * s; a[o + 11] = 0; a[o + 12] = x; a[o + 13] = y; a[o + 14] = z; a[o + 15] = 1; }
function traffic(dt) {
  V.road = V.foot = V.sea = V.load = 0; const S = S_(); let all = 0, nf = 0; if (on.routes && !past) for (const r of rtList) {
    const want = r.kind === 'foot' ? (r.v > 12 ? 2 : 1) : r.v < 8 ? 1 : r.v < 25 ? 2 : r.v < 45 ? 3 : 4; let G = wag.get(r.key); if (!G) { G = { ban: r.ban, L: [], t: 0 }; wag.set(r.key, G); } if (all >= CAP()) break; if (r.kind === 'foot' && nf++ >= (small ? 14 : 26)) continue; const q = pathOf(r); if (!q || q.len < 24) continue;
    if (r.ban && !G.ban) { G.t = 9; const b = G.L[0]; if (b) { along(q, b.u); const A = S.towns[r.a], B = S.towns[r.b], rl = S.rel[rkey(A.clan, B.clan)]; note(at.x, at.y + 6, at.z, 'Turned back', `The ${S.clans[A.clan].n} and the ${S.clans[B.clan].n} are not speaking.`, rl && rl.ev && alive(rl.ev.ban), 9); } } G.ban = r.ban; if (G.t > 0) G.t -= dt;
    if (!r.ban) while (G.L.length < want) { const h = r.a * 7919 + r.b * 104729 + G.L.length * 31, f = rnd(h); G.L.push({ u: ((G.L.length + f * .7) / want) * q.len, d: rnd(h + 5) > .5 ? 1 : -1, w: 0 }); } if (G.L.length > want) G.L.length = want;
    const sell = r.g ? (S.towns[r.a][r.g] >= S.towns[r.b][r.g] ? 1 : -1) : 1, vol = .7 + r.v / 60 * .6; let gone = 0;
    for (const w of G.L) { if (w.gone) { if (r.ban) { gone++; continue; } w.gone = 0; } along(q, w.u); const d = Math.hypot(at.x - camX, at.y - camY, at.z - camZ), s = clamp((small ? 9 : 13) * wpp * d / 4, 1, 14);
      if (r.ban) { if (G.t <= 0) { w.d = w.u < q.len / 2 ? -1 : 1; w.w = 0; w.u += w.d * dt * 4 * Math.sqrt(s); if (w.u <= 0 || w.u >= q.len) { w.gone = 1; w.u = clamp(w.u, 0, q.len); } } } else if (w.w > 0) w.w -= dt; else { w.u += w.d * dt * (r.kind === 'sea' ? 4.6 : r.kind === 'road' ? 3.8 : 2.6) * Math.sqrt(s); if (w.u <= 0 || w.u >= q.len) { w.u = clamp(w.u, 0, q.len); w.d = -w.d; w.w = 3 + rnd(w.u * 13 | 0) * 5; } }
      if (all++ >= CAP()) break; const M = mesh3[r.kind], i = V[r.kind]; if (i >= M.instanceMatrix.count) continue; const lim = 4 + 3 * s; along(q, w.u - lim * .5); const ax = at.x, az = at.z, ay = at.y; along(q, w.u + lim * .5); let dx = (at.x - ax) * w.d, dz = (at.z - az) * w.d, l = Math.hypot(dx, dz) || 1; dx /= l; dz /= l; const py = (ay + at.y) / 2; along(q, w.u); const off = (r.kind === 'sea' ? 2.4 : 1.1) * Math.min(s, 3), x = at.x - dz * off, z = at.z + dx * off, y = Math.max(at.y, py) + (r.kind === 'sea' ? Math.sin(w.u * .4 + r.a) * .12 : 0);
      put(M, i, x, y, z, dx, dz, s, s); V[r.kind]++; const g = w.d === sell ? r.g : '', c = tone[g] || (tone[g] = lin(GOODCOL[g])), k = V.load++, b = s * (r.kind === 'foot' ? .62 : r.kind === 'sea' ? 1.05 : .95) * vol, back = r.kind === 'sea' ? -1.1 : r.kind === 'foot' ? -.05 : -.75; put(mesh3.load, k, x + dx * back * s, y + (r.kind === 'sea' ? .5 : r.kind === 'foot' ? 1.35 : .92) * s, z + dz * back * s, dx, dz, b, b); const C = mesh3.load.instanceColor.array; C[k * 3] = c.r; C[k * 3 + 1] = c.g; C[k * 3 + 2] = c.b; }
  }
  for (const k in mesh3) { const m = mesh3[k]; m.count = V[k]; m.visible = V[k] > 0; if (V[k]) { m.instanceMatrix.updateRange.count = V[k] * 16; m.instanceMatrix.needsUpdate = true; if (k === 'load') m.instanceColor.needsUpdate = true; } }
}
const lin = h => { const c = new THREE.Color(h); if (E.renderer && E.renderer.outputEncoding === THREE.sRGBEncoding) c.convertSRGBToLinear(); return c; };

/* ---------- words on screen ---------- */
const CSS = `#ties{--pg:var(--page,#f4eedd);--in:var(--ink,#251c14);--dm:var(--dim,#665542);--ht:var(--hot,#a3261c);--sf:var(--soft,#e6dcc3);--hd:var(--px,"Jersey 15","Alegreya Sans",system-ui,sans-serif);position:fixed;inset:0;pointer-events:none;z-index:1;overflow:hidden;font:700 15px/1.25 "Alegreya Sans",system-ui,sans-serif;color:var(--in)}#ties.top{z-index:3}#ties *{box-sizing:border-box}#ties [hidden]{display:none!important}
#ties button{font:inherit;color:inherit;background:none;border:0;cursor:pointer;pointer-events:auto;text-align:left;margin:0;min-height:0}#ties button:focus-visible{outline:3px solid var(--ht);outline-offset:1px}#ties i{flex:none;width:11px;height:11px;box-shadow:0 0 0 1px #0007}
#ties .tl{position:absolute;left:0;top:0;padding:5px 0;will-change:transform}#ties .tl span{display:flex;align-items:center;gap:5px;background:var(--pg);padding:3px 8px 4px;white-space:nowrap;box-shadow:0 0 0 2px #1a110a,0 4px 0 2px #0004}#ties .tl b{font:400 18px/1.2 var(--hd)}#ties .tl i{width:9px;height:9px}
#ties .chips{position:absolute;display:flex;gap:7px;overflow-x:auto;scrollbar-width:none;pointer-events:auto;padding:5px 10px 8px}#ties .chips::-webkit-scrollbar{display:none}#ties .chips button{flex:none;min-height:44px;padding:0 12px;background:var(--pg);display:flex;align-items:center;gap:7px;box-shadow:0 0 0 2px #1a110a}#ties .chips button[aria-pressed=true]{background:var(--in);color:var(--pg)}
#ties .card,#ties .fam{position:absolute;background:var(--pg);box-shadow:inset 0 0 0 3px var(--cover,#1f5e6b),0 0 0 2px #1a110a,0 6px 0 2px #0004;padding:8px 14px 12px;pointer-events:auto;font-weight:500;font-size:16px}#ties .card{width:min(340px,calc(100vw - 20px));max-height:min(60vh,440px);overflow:auto}#ties h3{margin:0;font:400 24px/1.05 var(--hd)}
#ties .hd{display:flex;justify-content:space-between;align-items:center;gap:8px}#ties .x{min-width:44px;min-height:44px;font-weight:700;text-align:right;color:var(--ht)}#ties .row{display:grid;grid-template-columns:12px 1fr auto;gap:10px;align-items:start;padding:7px 0;border:0;border-top:1px solid var(--line,#d3c6a8);line-height:1.3}#ties .row>i{margin-top:5px}#ties .row small{display:block;font-size:14px;color:var(--dm);font-weight:700}#ties .why{min-height:44px;min-width:48px;font-weight:700;color:var(--ht);text-align:right}
#ties .say{position:absolute;left:0;top:0;max-width:190px;background:#fffdf4;color:#1d1a14;padding:4px 9px 5px;font-weight:700;box-shadow:0 0 0 2px #1a110a;transition:opacity .25s;text-align:center}#ties .say:after{content:"";position:absolute;left:50%;top:100%;width:6px;height:6px;margin:0 0 0 -3px;background:#fffdf4;box-shadow:0 2px 0 #1a110a,-2px 0 0 #1a110a,2px 0 0 #1a110a}
#ties .note{position:absolute;left:0;top:0;width:max-content;max-width:min(260px,72vw);background:var(--pg);padding:5px 11px 7px;font-weight:500;font-size:16px;box-shadow:0 0 0 2px #1a110a,0 5px 0 2px #0004}#ties .note small{display:block;font:400 17px/1.25 var(--hd);color:var(--dm)}#ties mark{background:light-dark(#ffd98a,#7a4d12);color:inherit;padding:0 2px}
#ties .fam p{margin:0 0 6px;min-height:2.6em;line-height:1.3}#ties .fam canvas{display:block;width:100%;touch-action:none;cursor:ew-resize}#ties .fam input{width:100%;height:36px;margin:0;accent-color:var(--ht)}
@media(prefers-reduced-motion:reduce){#ties .say{transition:none}}`;
const el = (t, c, h) => { const e = document.createElement(t); if (c) e.className = c; if (h !== undefined) e.innerHTML = h; root.appendChild(e); return e; };
const move = (e, x, y) => { e.style.transform = `translate(${Math.round(x)}px,${Math.round(y)}px)`; };
let topT = -1e9, topH = 0; const box = () => { if (f0 - topT > 900) { topT = f0; topH = 0; const t = document.getElementById('top'); if (t) for (const c of t.children) { const q = c.getBoundingClientRect(); if (q.height) topH = Math.max(topH, q.bottom + 6); } } return { l: ins.left, r: VW - ins.right, t: Math.max(ins.top, topH), b: VH - ins.bottom }; }; // keep clear of the panels and of the signs along the top

/* ---------- threads from a tapped town ---------- */
let tid = 0, tie = [], kind = 'all', strands = [], pills = [], chips = null, card = null, growT = 0, tieT = 0;
const arc = (x0, y0, z0, x1, y1, z1, n) => { const d = Math.hypot(x1 - x0, z1 - z0), up = clamp(d * .55, 40, 330), o = new Float32Array((n + 1) * 3); for (let i = 0; i <= n; i++) { const f = i / n; o[i * 3] = x0 + (x1 - x0) * f; o[i * 3 + 1] = y0 + (y1 - y0) * f + up * 2 * f * (1 - f); o[i * 3 + 2] = z0 + (z1 - z0) * f; } return o; };
function town(id) { id = +id || 0; const S = S_(); if (id && (!S.towns[id] || S.towns[id].end)) id = 0; if (id && fam) family(0); if (id !== tid) { kind = 'all'; growT = 0; } tid = id; shutCard(); build(); }
function build() {
  const S = S_(); for (const p of pills) p.el.remove(); pills = []; strands = []; if (!tid || !S.towns[tid]) { tid = 0; if (chips) chips.hidden = true; if (!fam && !play) rT.set([]); return; }
  const t = S.towns[tid]; tie = of(tid); tieT = S.m; const by = {}, cnt = { all: 0 }; for (const x of tie) { cnt[x.k] = (cnt[x.k] || 0) + 1; if (kind !== 'all' && x.k !== kind) continue; (by[x.t] = by[x.t] || []).push(x); }
  const L = [], y0 = hi(cx(t), cz(t)) + 10, order = Object.keys(KIND), list = Object.keys(by).map(u => ({ u: +u, x: by[u].sort((a, b) => order.indexOf(a.k) - order.indexOf(b.k)), s: by[u].reduce((a, q) => a + q.s * (q.k === 'faith' ? .4 : q.k === 'quarrel' ? 1.5 : 1), 0) })).sort((a, b) => b.s - a.s), max = small ? 6 : 12;
  list.forEach((q, n) => { const u = S.towns[q.u], y1 = hi(cx(u), cz(u)) + 10, pts = arc(cx(t), y0, cz(t), cx(u), y1, cz(u), 26); let w = 0; const ws = q.x.map(x => 1.6 + x.s * 4.6), tot = ws.reduce((a, b) => a + b + 1.6, -1.6); q.x.forEach((x, i) => { L.push({ pts, col: KIND[x.k][1], a: n < max ? .95 : .4, w: ws[i], off: w + ws[i] / 2 - tot / 2, dash: x.k === 'quarrel' ? 26 : 0, flow: x.k === 'trade' ? .4 : 0 }); w += ws[i] + 1.6; });
    strands.push({ u: q.u, pts, x: q.x }); { const top = q.x.slice().sort((a, b) => rank(b) - rank(a))[0], e = el('button', 'tl', `<span>${q.x.map(x => `<i style="background:${KIND[x.k][1]}"></i>`).join('')}<b>${esc(u.n)}</b> ${esc(top.word)}</span>`); e.setAttribute('aria-label', `${u.n}: ${q.x.map(x => x.word).join(', ')}`); e.onclick = () => showCard(q.u); pills.push({ el: e, u: q.u, x: cx(u), y: y1, z: cz(u), w: 0, on: 1 }); } });
  layT = 0; rT.set(L); if (!chips) { chips = el('div', 'chips'); chips.setAttribute('role', 'group'); chips.setAttribute('aria-label', 'Which ties to show'); chips.onclick = e => { const b = e.target.closest('button'); if (!b) return; if (b.dataset.k === 'x') { town(0); return; } kind = b.dataset.k; growT = 0; shutCard(); build(); const G = window.Gui; if (small && G && G.peek) G.peek(); topT = -1e9; frameAll(); }; }
  chips.hidden = false; chips.innerHTML = `<button data-k="x" aria-label="Hide the threads">Close</button><button data-k="all" aria-pressed="${kind === 'all'}">All ties</button>` + order.filter(k => cnt[k]).map(k => `<button data-k="${k}" aria-pressed="${kind === k}"><i style="background:${KIND[k][1]}"></i>${KIND[k][0]} ${cnt[k]}</button>`).join('');
}
function frameAll() { // step back far enough to see where the threads go
  if (!E.flyTo || !strands.length) return; const S = S_(), t = S.towns[tid]; let l = 1e9, r = -1e9, a = 1e9, b = -1e9; for (const x of [t].concat(strands.map(s => S.towns[s.u]))) { l = Math.min(l, cx(x)); r = Math.max(r, cx(x)); a = Math.min(a, cz(x)); b = Math.max(b, cz(x)); } const B = box(), w = Math.hypot(r - l, b - a), d = clamp(w / (2 * Math.tan((cam().fov || 45) * Math.PI / 360) * Math.min(1, (B.r - B.l) / Math.max(200, B.b - B.t)) * (B.b - B.t) / VH) * .95, 420, small ? 2200 : 1500); E.flyTo({ x: (l + r) / 2, z: (a + b) / 2, d }); }
const rank = x => ({ quarrel: 2, roots: 1.2, trade: 1, family: .9, faith: .1 }[x.k]) + x.s;
function shutCard() { if (card) { card.remove(); card = null; } }
function showCard(u) { const S = S_(), q = strands.find(s => s.u === u); shutCard(); if (!q) return; card = el('div', 'card', `<div class="hd"><h3>${esc(S.towns[tid].n)} and ${esc(S.towns[u].n)}</h3><button class="x" aria-label="Close">Close</button></div>` + q.x.slice().sort((a, b) => rank(b) - rank(a)).map(x => `<div class="row"><i style="background:${KIND[x.k][1]}"></i><span><small>${KIND[x.k][0]}</small>${esc(x.say)}</span>${x.e ? `<button class="why" data-e="${x.e}">Why?</button>` : '<span></span>'}</div>`).join('') + `<button class="why" data-t="${u}">Go to ${esc(S.towns[u].n)}</button>`);
  card.onclick = e => { const b = e.target.closest('button'); if (!b) return; if (b.dataset.e) open('why', +b.dataset.e); else if (b.dataset.t) { const t = S.towns[+b.dataset.t]; if (E.flyTo) E.flyTo({ x: cx(t), z: cz(t) }); open('t', t.id); town(t.id); return; } shutCard(); }; const B = box(); card.style.left = Math.max(10, B.l + (B.r - B.l - card.offsetWidth) / 2) + 'px'; card.style.bottom = VH - B.b + 64 + 'px'; }
let layT = 0; function layPills(now) { // strongest first; a label that would touch another waits until there is room; towns off the screen get a label at the edge, a few at most
  const B = box(), relay = now - layT > 220; if (relay) { layT = now; const used = [], place = (p, x, y) => { const free = yy => yy > B.t + 4 && yy + p.h < B.b - 56 && !used.some(u => x < u[0] + u[2] + 6 && x + p.w + 6 > u[0] && yy < u[1] + u[3] + 2 && yy + p.h + 2 > u[1]); const Y = [y, y - p.h - 14, y + p.h].find(free); if (Y === undefined) return false; used.push([x, Y, p.w, p.h]); p.dx = x; p.dy = Y; return true; };
    let left = small ? 6 : 12, edge = fam ? 0 : B.b - B.t < 330 ? 2 : small ? 3 : 5; const out = []; for (const p of pills) { if (!p.w) { p.w = p.el.offsetWidth; p.h = p.el.offsetHeight; } scr(p.x, p.y, p.z); const px = P.x, py = P.y; let ok = 0; p.pin = 0; if (px > B.l + 10 && px < B.r - 10 && py > B.t + 20 && py < B.b - 60) { if (left > 0 && place(p, clamp(px - p.w / 2, B.l + 6, B.r - p.w - 6), py + 6)) { ok = 1; left--; p.dx -= px; p.dy -= py; } } else out.push(p); p.ok = ok; }
    if (edge && tid) { const t = S_().towns[tid]; scr(cx(t), hi(cx(t), cz(t)) + 10, cz(t)); const tx = P.x, ty = P.y; if (P.vis) for (const p of out) { if (!edge) break; const e = pv.elements, w = e[3] * p.x + e[7] * p.y + e[11] * p.z + e[15]; scr(p.x, p.y, p.z); if (w <= .1) continue; const dx = P.x - tx, dy = P.y - ty, mx = dx > 0 ? (B.r - 8 - p.w / 2 - tx) / dx : dx < 0 ? (B.l + 8 + p.w / 2 - tx) / dx : 9, my = dy > 0 ? (B.b - 100 - ty) / dy : dy < 0 ? (B.t + 24 - ty) / dy : 9, f = Math.min(mx, my, 1); if (f < 0) continue; if (place(p, clamp(tx + dx * f - p.w / 2, B.l + 6, B.r - p.w - 6), ty + dy * f - p.h / 2)) { p.ok = p.pin = 1; edge--; } } }
    for (const p of pills) if (p.on !== p.ok) { p.on = p.ok; p.el.style.visibility = p.ok ? '' : 'hidden'; }
    if (chips && !chips.hidden) { chips.style.left = B.l + 'px'; chips.style.maxWidth = B.r - B.l + 'px'; chips.style.bottom = VH - B.b + 6 + 'px'; } }
  for (const p of pills) if (p.on) { if (p.pin) { move(p.el, p.dx, p.dy); continue; } scr(p.x, p.y, p.z); move(p.el, P.x + p.dx, P.y + p.dy); } }

/* ---------- short notes that hang over a place ---------- */
const notes = []; function note(x, y, z, head, text, e, secs) { while (notes.length > 1) notes.shift().el.remove(); const b = el('button', 'note', `<small>${esc(head)}</small>${esc(text)}`); b.onclick = () => { if (e) open('why', e); }; notes.push({ el: b, x, y, z, t: secs, w: 0 }); }
function hang(q) { if (!q.w) { q.w = q.el.offsetWidth; q.h = q.el.offsetHeight; } scr(q.x, q.y, q.z); const B = box(), s = P.vis && P.x > B.l && P.x < B.r && P.y > B.t && P.y < B.b; q.el.style.visibility = s ? '' : 'hidden'; if (s) move(q.el, clamp(P.x - q.w / 2, B.l + 6, B.r - q.w - 6), clamp(P.y - q.h - 10, B.t + 4, B.b - q.h - 4)); }

/* ---------- rumours, walking from town to town ---------- */
let play = null, seenHop = null, idleT = 12;
function rumour(id, last) { const r = rumours().find(r => r.id === id); if (!r || r.path.length < 2) return false; if (play) stopRumour(); if (tid && !last) town(0); play = { r, i: last ? r.path.length - 2 : 0, u: 0, hold: last ? 0 : 3, el: el('button', 'note'), x: 0, y: 0, z: 0, w: 0, q: null }; play.el.onclick = () => { if (r.e) open('why', r.e); }; sayRumour(); return true; }
function stopRumour() { if (!play) return; play.el.remove(); play = null; if (!tid && !fam) rT.set([]); }
function sayRumour() { const S = S_(), { r, i } = play, a = r.path[i], b = r.path[i - 1], t = S.towns[a[1]]; play.el.innerHTML = `<small>${i ? 'Told in' : 'It began in'} ${esc(t ? t.n : 'a lost town')}, year ${a[0]}</small>${(b ? changed(b[2], a[2]) : [[a[2], 0]]).map(([s, n]) => n ? `<mark>${esc(s)}</mark>` : esc(s)).join(' ')}`; play.w = 0; if (t) { play.x = cx(t); play.z = cz(t); play.y = hi(play.x, play.z) + 12; } trail(); }
function legOf(a, b) { const S = S_(), A = S.towns[a], B = S.towns[b]; if (!A || !B) return null; const r = rtList.find(r => r.key === rkey(a, b)), q = r && pathOf(r); if (q) return { q, d: a < b ? 1 : -1 }; const P = arc(cx(A), hi(cx(A), cz(A)) + 4, cz(A), cx(B), hi(cx(B), cz(B)) + 4, cz(B), 20), C = new Float32Array(21); for (let i = 1; i < 21; i++) C[i] = C[i - 1] + Math.hypot(P[i * 3] - P[i * 3 - 3], P[i * 3 + 2] - P[i * 3 - 1]); return { q: { P, C, len: C[20], k: 21 }, d: 1 }; }
function trail() { if (tid || fam) return; const L = []; for (let i = 0; i < Math.min(play.r.path.length - 1, play.i + 1); i++) { const g = legOf(play.r.path[i][1], play.r.path[i + 1][1]); if (g) { const up = new Float32Array(g.q.P); for (let k = 1; k < up.length; k += 3) up[k] += 2; L.push({ pts: up, col: '#fff3c4', a: i === play.i ? .95 : .5, w: 3, dash: 22, flow: 0 }); } } rT.set(L); rT.u.grow.value = 1e9; }
function gossip(dt) {
  const R = Ties._rum; if (!play) { if (R && !tid && !fam && !past && on.rumours && camD > 260 && mode === 'clans') { idleT -= dt; const S = seenHop; for (const r of R) { const n = r.path.length; if (r.live && S && S[r.id] && n > S[r.id]) { S[r.id] = n; rumour(r.id, 1); return; } } if (idleT < 0) { idleT = 45; const L = R.filter(r => r.live && r.path.length > 1); if (L.length) rumour(L[Math.random() * L.length | 0].id); } } return; }
  if (play.hold > 0) { play.hold -= dt; hang(play); if (play.hold <= 0) { if (play.i >= play.r.path.length - 1) { stopRumour(); return; } play.u = 0; play.leg = null; } return; }
  if (!play.leg) { play.leg = legOf(play.r.path[play.i][1], play.r.path[play.i + 1][1]); if (!play.leg) { play.i++; play.hold = 4; sayRumour(); return; } trail(); const t = S_().towns[play.r.path[play.i + 1][1]]; play.el.innerHTML = `<small>On its way to ${esc(t ? t.n : 'somewhere')}</small>`; play.w = 0; }
  play.u += dt / clamp(play.leg.q.len / 120, 2.2, 5); along(play.leg.q, (play.leg.d > 0 ? Math.min(1, play.u) : 1 - Math.min(1, play.u)) * play.leg.q.len); play.x = at.x; play.y = at.y + 6; play.z = at.z; hang(play); if (play.u >= 1) { play.i++; play.leg = null; play.hold = play.i >= play.r.path.length - 1 ? 6.5 : 4; sayRumour(); }
}

/* ---------- talk: few bubbles, the ones that matter most, held long enough to read ---------- */
const talk = []; let talkT = 0, folkL = null, folkT = -1e9;
function folk(now) { try { if (E.folk) return E.folk() || []; } catch (e) {} if (now - folkT > 900) { folkT = now; const x = midPt.x >> 4, z = midPt.z >> 4, i = []; for (let b = -3; b <= 3; b++) for (let a = -3; a <= 3; a++) if (x + a >= 0 && z + b >= 0 && x + a < W && z + b < H) i.push(x + a + (z + b) * W); try { folkL = window.City.people({ i, clock: now / 1000 }); } catch (e) { folkL = []; } } return folkL || []; }
function chat(now, dt) {
  const show = on.talk && !past && camD < 150 && !fam; if (show && now - talkT > 350) { talkT = now; const B = box(), max = small ? 3 : 6, mx = (B.l + B.r) / 2, my = (B.t + B.b) / 2, fol = (E.following && E.following()) || 0, L = [];
    for (const p of folk(now)) { const s = p.say; if (!s) continue; const t = typeof s === 'string' ? s : s.t; if (!t) continue; scr(p.x, p.y + 2.3, p.z); if (P.x < B.l + 20 || P.x > B.r - 20 || P.y < B.t + 50 || P.y > B.b - 10) continue; const have = talk.find(b => b.id === p.id); L.push({ id: p.id, p, t, e: s.e || 0, sx: P.x, sy: P.y, d: P.d, v: (p.id === fol ? 1e4 : 0) + (s.e ? 60 : 0) + (have ? 260 : 0) - Math.hypot(P.x - mx, P.y - my) - P.d }); }
    L.sort((a, b) => b.v - a.v); const keep = []; for (const q of L) { if (keep.length >= max) break; const w = Math.min(190, 24 + q.t.length * 7.2) + 10, h = 34 + Math.floor(q.t.length * 7.2 / 172) * 18; if (keep.some(k => Math.abs(k.sx - q.sx) < (k.bw + w) / 2 && q.sy - h < k.sy + 6 && k.sy - k.bh < q.sy + 6)) continue; q.bw = w; q.bh = h; keep.push(q); }
    for (const b of talk) { const k = keep.find(q => q.id === b.id); b.p = k ? k.p : b.p; b.e = k ? k.e : b.e; if (k && k.t !== b.txt && b.age > 2.5) { b.txt = k.t; b.el.textContent = k.t; b.w = 0; b.age = 0; } if (!k) b.off = 1; else { b.off = 0; k.old = 1; } }
    for (const q of keep) if (!q.old && talk.filter(b => !b.off).length < max) { const e = el('button', 'say'); e.textContent = q.t; e.style.opacity = 0; const b = { id: q.id, p: q.p, e: q.e, txt: q.t, el: e, w: 0, age: 0, off: 0 }; e.onclick = () => b.e ? open('why', b.e) : open('p', b.id); talk.push(b); } }
  for (let i = talk.length; i--;) { const b = talk[i]; b.age += dt; if (!show || b.off && b.age > 1.2) { b.fade = (b.fade || 0) + dt; b.el.style.opacity = 0; if (b.fade > .3) { b.el.remove(); talk.splice(i, 1); } continue; } if (!b.w) { b.w = b.el.offsetWidth; b.h = b.el.offsetHeight; b.el.style.opacity = 1; } b.fade = 0; let p = b.p; if (E.personAt) try { p = E.personAt(b.id) || p; } catch (e) {} scr(p.x, p.y + 2.3, p.z); b.el.style.visibility = P.vis ? '' : 'hidden'; if (P.vis) move(b.el, P.x - b.w / 2, P.y - b.h - 7); }
}

/* ---------- one family across the generations ---------- */
let fam = null; const FY = y => (y - fam.y0) / Math.max(1, fam.y1 - fam.y0);
function family(id) { if (fam) { fam.el.remove(); for (const p of fam.tags) p.el.remove(); fam = null; if (!tid) rT.set([]); } if (!id) return false; const r = ribbon(+id); if (!r) return false; if (tid) town(0); stopRumour(); fam = Object.assign(r, { at: r.y1, tags: [], sg: '' });
  const e = fam.el = el('section', 'fam', `<div class="hd"><h3>${r.named ? 'The ' + esc(r.name) + ' family' : 'The family of ' + esc(r.name)}</h3><button class="x" aria-label="Close">Close</button></div><p></p><canvas></canvas><input type="range" min="${r.y0}" max="${r.y1}" value="${r.y1}" aria-label="Year">`); e.querySelector('.x').onclick = () => family(0); const R = e.querySelector('input'), C = e.querySelector('canvas'); R.oninput = () => { fam.at = +R.value; famAt(); };
  let dn = 0; const pick = q => { const b = C.getBoundingClientRect(); fam.at = Math.round(fam.y0 + clamp((q.clientX - b.left - 8) / (b.width - 16), 0, 1) * (fam.y1 - fam.y0)); R.value = fam.at; famAt(); }; C.onpointerdown = q => { dn = 1; try { C.setPointerCapture(q.pointerId); } catch (x) {} pick(q); }; C.onpointermove = q => { if (dn) pick(q); }; C.onpointerup = C.onpointercancel = () => { dn = 0; }; famLay(); famAt(); return true; }
function famLay() { const B = box(), w = Math.min(B.r - B.l - 16, 620); fam.el.style.width = w + 'px'; fam.el.style.left = B.l + (B.r - B.l - w) / 2 + 'px'; fam.el.style.bottom = VH - B.b + 8 + 'px'; fam.lay = B.l + '|' + B.r + '|' + B.b; }
const rowAt = y => { let r = fam.rows[0]; for (const q of fam.rows) if (q.y <= y) r = q; return r; };
function famAt() { const S = S_(), r = rowAt(fam.at), T = Object.keys(r.h).map(Number).filter(t => S.towns[t]).sort((a, b) => r.h[b] - r.h[a]), m = fam.moves.filter(m => m.y <= fam.at).pop(), s = T.slice(0, 3).map(t => `${r.h[t]} in ${S.towns[t].n}`), more = T.slice(3).reduce((a, t) => a + r.h[t], 0);
  fam.el.querySelector('p').textContent = `Year ${fam.at}: ${s.join(', ')}${more ? ` and ${more} elsewhere` : ''}.${m && fam.at - m.y < 25 ? ` ${m.n > 1 ? m.n + ' of them' : 'One of them'} went from ${S.towns[m.from].n} to ${S.towns[m.to].n} around year ${m.y}.` : ''}`; famDraw(); 
  const sg = r.y + '|' + fam.moves.filter(m => m.y <= fam.at).length; if (sg === fam.sg) return; fam.sg = sg; for (const p of fam.tags) p.el.remove(); fam.tags = T.slice(0, small ? 5 : 8).map(t => { const u = S.towns[t], e = el('button', 'tl', `<span><i style="background:${S.clans[u.clan].col}"></i><b>${esc(u.n)}</b> ${r.h[t]}</span>`); e.onclick = () => open('t', t); return { el: e, u: t, x: cx(u), y: hi(cx(u), cz(u)) + 10, z: cz(u), w: 0, on: 1 }; }); layT = 0;
  const L = []; for (const q of fam.moves) if (q.y <= fam.at) { const a = S.towns[q.from], b = S.towns[q.to]; L.push({ pts: arc(cx(a), hi(cx(a), cz(a)) + 10, cz(a), cx(b), hi(cx(b), cz(b)) + 10, cz(b), 24), col: S.clans[b.clan].col, a: q === m ? 1 : .6, w: 2 + Math.min(5, q.n / 3), flow: q === m ? .5 : 0 }); } rT.u.grow.value = 1e9; rT.set(L); }
function famDraw() {
  const S = S_(), C = fam.el.querySelector('canvas'), w = C.clientWidth || 300, n = fam.lanes.length, lh = small ? Math.min(36, 216 / n) : 42, h = n * lh + 24, d = Math.min(3, devicePixelRatio || 1); C.style.height = h + 'px'; C.width = w * d; C.height = h * d; const g = C.getContext('2d'); g.scale(d, d); const X = y => 8 + FY(y) * (w - 16), Y = t => fam.lanes.indexOf(t) * lh + lh * .62; const st0 = getComputedStyle(fam.el), INK = st0.color, PG = st0.backgroundColor; let mx = 1; for (const r of fam.rows) for (const t in r.h) mx = Math.max(mx, r.h[t]); const T = v => v ? 1.2 + v / mx * lh * .24 : 0, col = t => S.clans[S.towns[t].clan].col;
  g.strokeStyle = INK; g.fillStyle = INK; g.font = '700 12px "Alegreya Sans",system-ui,sans-serif'; g.textAlign = 'center'; const sp = fam.y1 - fam.y0, st = [10, 20, 50, 100, 200, 500, 1000].find(s => sp / s <= (small ? 5 : 8)) || 2000; for (let y = Math.ceil(fam.y0 / st) * st; y <= fam.y1; y += st) { g.beginPath(); g.moveTo(X(y), 0); g.lineTo(X(y), h - 18); g.globalAlpha = .15; g.lineWidth = 1; g.stroke(); g.globalAlpha = .8; g.fillText(y, clamp(X(y), 14, w - 14), h - 5); }
  g.globalAlpha = 1; for (const m of fam.moves) { if (fam.lanes.indexOf(m.from) < 0 || fam.lanes.indexOf(m.to) < 0) continue; const x0 = X(m.y0), x1 = Math.max(x0 + 6, X(m.y)), a = Y(m.from), b = Y(m.to); g.strokeStyle = col(m.to); g.lineWidth = Math.max(1.5, T(m.n)); g.globalAlpha = .6; g.beginPath(); g.moveTo(x0, a); g.bezierCurveTo((x0 + x1) / 2, a, (x0 + x1) / 2, b, x1, b); g.stroke(); } g.globalAlpha = 1;
  for (const t of fam.lanes) { const y = Y(t); g.fillStyle = col(t); for (let i = 0; i < fam.rows.length; i++) { const a = fam.rows[i].h[t] || 0, q = fam.rows[i + 1], b = q ? q.h[t] || 0 : a; if (!a && !b || !a) continue; const x0 = X(fam.rows[i].y), x1 = q ? X(q.y) : x0 + 4, u = T(a), v = b ? T(b) : 0; g.beginPath(); g.moveTo(x0, y - u); g.lineTo(x1 + .5, y - v); g.lineTo(x1 + .5, y + v); g.lineTo(x0, y + u); g.fill(); } const f = fam.rows.find(r => r.h[t]); g.textAlign = 'left'; g.font = '800 13px "Alegreya Sans",system-ui,sans-serif'; const s = S.towns[t].n, tw = g.measureText(s).width, x = clamp(X(f.y), 2, w - tw - 4); g.lineWidth = 3; g.strokeStyle = PG; g.strokeText(s, x, y - lh * .36); g.fillStyle = INK; g.fillText(s, x, y - lh * .36); }
  const x = X(fam.at); g.strokeStyle = '#a8433a'; g.lineWidth = 2; g.beginPath(); g.moveTo(x, 0); g.lineTo(x, h - 18); g.stroke();
}
let famKeep = null; function layFam(now) { const B = box(); if (B.l + '|' + B.r + '|' + B.b !== fam.lay) { famLay(); famDraw(); } const p = pills, c = chips; pills = fam.tags; const b = ins.bottom; ins.bottom += fam.el.offsetHeight + 8; layPills(now); ins.bottom = b; pills = p; }

/* ---------- colouring the land ---------- */
let washSig = ''; function wash(now, given) { if (!E.overlay || past && E.past) return; let L = null, s = mode + (past ? 'p' : '') + on.borders; if (mode !== 'clans') { L = given || lens(mode); for (const i in L) s += i + L[i].col; s += bSig; } else s += bSig; if (s === washSig) return; washSig = s; const g = groups(), own = Sim.own(), S = S_(), ty = Sim.ter().type; try { if (mode === 'clans' && !on.borders) E.overlay(null); else if (mode === 'clans') E.overlay(i => { const c = g(i); return c && ty[i] > 1 && S.clans[c] ? S.clans[c].col : null; }, .16, { edges: false }); else E.overlay(i => { const o = own[i]; return o && ty[i] > 1 ? (L[o] || { col: NONE }).col : null; }, .55, { edges: false }); } catch (e) {} }

/* ---------- the hooks ---------- */
let washT = 0, given = null, seenM = -1, sumT = -1e9; const err = {};
const safe = (n, f) => { try { f(); } catch (e) { if (!err[n]) { err[n] = e; console.warn('Ties: ' + n, e); } } };
Object.assign(Ties, {
  init(engine) { if (root) return Ties; E = engine; THREE = window.THREE; pv = new THREE.Matrix4(); HC.fill(NaN); if (!document.getElementById('ties-css')) { const s = document.createElement('style'); s.id = 'ties-css'; s.textContent = CSS; document.head.appendChild(s); } root = document.createElement('div'); root.id = 'ties'; document.body.appendChild(root); lookAtCam(); rB = Ribbon(2.5, 5); rR = Ribbon(2.5, 6); rT = Ribbon(0, 20); carts(); return Ties; },
  frame(now, dt) {
    if (!root || !S_() || !cam()) return; const t0 = f0 = performance.now(); dt = Math.min(dt > 1 ? dt / 1000 : dt || 0, .1); if (worldS !== S_()) { worldS = S_(); Ties.reset(); } if (!lookAtCam()) return; where(); const S = S_();
    for (const r of [rB, rR, rT]) { r.u.res.value.set(VW, VH); r.u.time.value = now / 1000 % 3600; } rB.u.px.value = small ? .85 : 1; rR.u.px.value = small ? .8 : 1; rT.u.px.value = small ? .8 : 1.1; rB.mesh.visible = !!on.borders && rB.tris > 0;
    safe('borders', () => { if (now - bT > 1200) { bT = now; borders(); } }); safe('wash', () => { if (now - washT > 700) { washT = now; wash(now, given); } }); if (now - sumT > 1000) { sumT = now; safe('rumours', () => { const R = Ties._rum = rumours(), s = {}; for (const r of R) s[r.id] = seenHop && seenHop[r.id] || r.path.length; seenHop = s; }); }
    safe('borders', () => { if (job && spare(3)) lay(); }); safe('routes', () => { listRoutes(now); if (redo && now - rtT > 250) { rtT = now - 1000; drawRoutes(); } }); safe('traffic', () => traffic(dt)); if (tid && growT < 1) { growT = Math.min(1, growT + dt * 1.6); rT.u.grow.value = growT < 1 ? growT * 1700 : 1e9; } if (tid) { safe('threads', () => { if (S.towns[tid].end) town(0); else if (S.m - tieT >= 12) build(); layPills(now); }); }
    safe('gossip', () => gossip(dt)); for (let i = notes.length; i--;) { notes[i].t -= dt; if (notes[i].t <= 0) { notes[i].el.remove(); notes.splice(i, 1); } else hang(notes[i]); } safe('talk', () => chat(now, dt)); if (fam) safe('family', () => layFam(now)); const ms = performance.now() - t0; cost.ms = cost.ms * .95 + ms * .05; cost.max = Math.max(ms, (cost.max || 0) * .99);
  },
  reset() { HC.fill(NaN); paths.clear(); making.clear(); wag.clear(); wayC.clear(); bSig = 0; job = null; bT = rtT = sumT = -1e9; washSig = rtSig = ''; seenHop = null; past = null; if (root) { town(0); family(0); stopRumour(); while (notes.length) notes.pop().el.remove(); } },
  look(m, l) { mode = LOOK.some(q => q[0] === m) ? m : 'clans'; given = null; if (l && Object.keys(l).length) given = null; washSig = ''; washT = rtT = -1e9; rtSig = ''; if (mode !== 'clans') stopRumour(); },
  show(o) { Object.assign(on, o); rtSig = ''; rtT = -1e9; if (!on.rumours) stopRumour(); }, inset(o) { Object.assign(ins, o); layT = 0; }, town, family, rumour: id => rumour(id), past(p) { past = p && p.o ? p : null; bT = -1e9; washSig = ''; if (past) { town(0); family(0); stopRumour(); } },
  tap(sx, sy) { if (!tid) return false; let best = null, bd = small ? 20 : 12; for (const s of strands) for (let i = 4; i < 24; i++) { scr(s.pts[i * 3], s.pts[i * 3 + 1], s.pts[i * 3 + 2]); const x = P.x, y = P.y, v = P.vis; if (!v) continue; scr(s.pts[i * 3 + 3], s.pts[i * 3 + 4], s.pts[i * 3 + 5]); const a = P.x - x, b = P.y - y, f = clamp(((sx - x) * a + (sy - y) * b) / (a * a + b * b || 1), 0, 1), d = Math.hypot(x + a * f - sx, y + b * f - sy); if (d < bd) { bd = d; best = s; } } if (best) { showCard(best.u); return true; } if (card) { shutCard(); return true; } return false; },
  labels: () => new Set((fam ? fam.tags : pills).filter(p => p.on).map(p => p.u)), boxes: () => (fam ? fam.tags : pills).filter(p => p.on).map(p => { if (p.pin) return [p.dx, p.dy, p.w, p.h]; scr(p.x, p.y, p.z); return [P.x + p.dx, P.y + p.dy, p.w, p.h]; }), busy: () => tid ? 'town' : fam ? 'family' : '', mode: () => mode, open: null,
  stats() { const c = [rB, rR, rT].filter(r => r.mesh.visible), m = Object.values(mesh3).filter(m => m.visible); return { ms: +cost.ms.toFixed(3), max: +cost.max.toFixed(2), calls: c.length + m.length, tris: c.reduce((a, r) => a + r.tris, 0) + m.reduce((a, q) => a + q.geometry.index.count / 3 * q.count, 0), carts: V.road, packs: V.foot, boats: V.sea, labels: pills.filter(p => p.on).length, bubbles: talk.length, camD, errors: Object.keys(err).map(k => k + ': ' + err[k].message) }; }
});
}

if (inNode) module.exports = Ties; else window.Ties = Ties;
}
