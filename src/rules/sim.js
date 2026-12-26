// Two Strangers: the simulation core. No graphics in here, so it can run in a browser or in Node.
// One step = one month. Everything random comes from S.r, so the same seed gives the same history.
(function (root) {
const MODS = []; // modules add themselves here with Sim.use(name, kit => hooks)
function make() {
const W = 96, H = 96, N = W * H;
const TOOLS = ['bare hands', 'wooden', 'stone', 'iron', 'diamond', 'netherite'];
const GOODS = ['wood', 'stone', 'iron', 'diamond'];
const COLORS = ['#e0483e', '#3f7fe0', '#f2b632', '#8d55d6', '#18a598', '#f07f2e', '#e66bb0', '#7a5138', '#5f6b7d', '#a3c62e', '#23407f', '#8f1f45'];
const TASTE_MAT = ['oak', 'birch', 'spruce', 'cobble', 'brick', 'sandstone'];
const ROOFS = ['#a8433a', '#3f5f8a', '#5f7f3d', '#6b4a35', '#d09a3c', '#4a4a58', '#8a4a80', '#2f8078'];
const TRAITS = { bold: ['timid', 'bold'], curious: ['set in their ways', 'curious'], kind: ['prickly', 'warm'], devout: ['sceptical', 'superstitious'] };
const GOALS = {
  house: 'wants the biggest house around', ocean: 'wants to see the ocean', family: 'wants a big family',
  town: 'wants to start their own town', craft: 'wants to make something that outlives them',
  friends: 'wants to be liked by everyone', explore: 'wants to know what is out there' };
const TENETS = {
  fish: 'never eat fish', share: 'share food with strangers', own: 'marry only within the faith', rest: 'rest one day in five',
  tree: 'ask a tree before cutting it', high: 'build on high ground', dead: 'keep the names of the dead', wolf: 'feed the wolves in winter',
  quiet: 'stay silent at sunrise', red: 'paint the door red', walk: 'walk to the holy place once in a lifetime', gift: 'give away your first tool' };
const MOBS = {
  wolves: ['a wolf den', 'came back with a wolf pup that never left their side'],
  villagers: ['a village of silent, long-nosed people', 'swapped a handful of wheat for a green stone'],
  portal: ['a broken black gate that hummed', 'would not say what was on the other side'],
  creeper: ['a green thing that hissed', 'came home without eyebrows'],
  mushroom: ['a valley of giant mushrooms', 'said the cows there were red'],
  temple: ['an old temple nobody built', 'walked its halls until the torch burned out'] };

const AGAIN = { // later finds of the same kind of place
  wolves: ['came across a wolf den, sat very still, and was adopted', 'fed a stray wolf once and now has nine', 'found a wolf den and named every wolf in it'],
  villagers: ['met the long-nosed people and was charged an outrageous price for bread', 'found the village of the long-nosed people and lost a staring contest', 'traded a stack of paper to the long-nosed people and still feels clever about it'],
  portal: ['found a broken black gate and threw a stone through it. Something threw it back', 'found a black gate that hummed and walked home the long way'],
  mushroom: ['came back from the giant mushrooms with soup', 'slept under a giant mushroom and overslept'],
  temple: ['walked the old temple and came out by a different door', 'found the old temple and left a sandwich there, in case'],
  creeper: ['met something green'] };

let S, idx, own, ter; // state, id -> living person, tile owner (town id), terrain
const rnd = () => { S.r = (S.r + 0x6D2B79F5) | 0; let t = Math.imul(S.r ^ S.r >>> 15, 1 | S.r); t = t + Math.imul(t ^ t >>> 7, 61 | t) ^ t; return ((t ^ t >>> 14) >>> 0) / 4294967296; };
const mix = (...a) => { let h = S.seed | 0; for (const v of a) { h = Math.imul(h ^ (v | 0), 0x9E3779B1); h ^= h >>> 15; h = Math.imul(h, 0x85EBCA6B); h ^= h >>> 13; } return h | 0; };
const seedAt = (...a) => { S.r = mix(...a); }; // from here on, chance depends only on these numbers and the world's seed
const ri = n => Math.floor(rnd() * n), pick = a => a[ri(a.length)], has = p => rnd() < p;
const clamp = (v, a, b) => v < a ? a : v > b ? b : v;
const cap = s => s[0].toUpperCase() + s.slice(1);
const year = () => Math.floor(S.m / 12) + 1;
const age = p => (S.m - p.b) / 12;
const yrs = n => n === 1 ? '1 year' : n + ' years';
const others = n => n === 1 ? '1 other' : n + ' others';
const the = n => n.replace(/^The /, 'the '); // names of beliefs in the middle of a sentence
const say = (k, a) => { let i = ri(a.length); if (a.length > 1 && S.say[k] === i) i = (i + 1 + ri(a.length - 1)) % a.length; S.say[k] = i; return a[i]; }; // never the same wording twice running
const cool = (k, n) => { if (S.cd[k] !== undefined && year() - S.cd[k] < n) return false; S.cd[k] = year(); return true; }; // true at most once every n years
const dist = (a, b) => Math.hypot(a.x - b.x, a.y - b.y);

/* ---------- land ---------- */
function makeTerrain(seed) {
  let r = seed | 0; const rr = () => { r = (r + 0x6D2B79F5) | 0; let t = Math.imul(r ^ r >>> 15, 1 | r); t = t + Math.imul(t ^ t >>> 7, 61 | t) ^ t; return ((t ^ t >>> 14) >>> 0) / 4294967296; };
  const noise = () => { const g = Array.from({ length: 40 * 40 }, rr); return (x, y) => { const X = Math.floor(x), Y = Math.floor(y), a = x - X, b = y - Y, u = a * a * (3 - 2 * a), v = b * b * (3 - 2 * b), q = (i, j) => g[(i % 40) + (j % 40) * 40]; return (q(X, Y) * (1 - u) + q(X + 1, Y) * u) * (1 - v) + (q(X, Y + 1) * (1 - u) + q(X + 1, Y + 1) * u) * v; }; };
  const fb = f => (x, y) => (f(x / 24, y / 24) * .55 + f(x / 11 + 7, y / 11 + 3) * .3 + f(x / 5 + 13, y / 5 + 9) * .15);
  const e = fb(noise()), w = fb(noise()), el = new Float32Array(N), type = new Uint8Array(N), lvl = new Uint8Array(N), tree = new Uint8Array(N), ore = new Uint8Array(N);
  for (let y = 0; y < H; y++) for (let x = 0; x < W; x++) {
    const d = Math.max(Math.abs(x - W / 2) / (W / 2), Math.abs(y - H / 2) / (H / 2)), edge = Math.pow(d, 5) * .55;
    el[x + y * W] = e(x, y) * 1.25 - edge - .04;
  }
  const sorted = Array.from(el).sort((a, b) => a - b), sea = sorted[Math.floor(N * .36)], hill = sorted[Math.floor(N * .86)], peak = sorted[Math.floor(N * .955)];
  for (let i = 0; i < N; i++) {
    const x = i % W, y = i / W | 0, h = el[i], m = w(x, y);
    // 0 deep, 1 shallow, 2 sand, 3 grass, 4 dry grass, 5 rock, 6 snow
    type[i] = h < sea - .09 ? 0 : h < sea ? 1 : h < sea + .022 ? 2 : h > peak ? 6 : h > hill ? 5 : m < .39 ? 4 : 3;
    lvl[i] = h < sea ? 0 : 1 + Math.min(6, Math.floor((h - sea) / (sorted[N - 1] - sea) * 7.5));
    if (type[i] === 3 && m > .53 && rr() < .72) tree[i] = 1 + (rr() * 2 | 0);
    else if ((type[i] === 3 && rr() < .07) || (type[i] === 5 && rr() < .12)) tree[i] = type[i] === 5 ? 3 : 1;
    else if (type[i] === 4 && rr() < .05) tree[i] = 2;
  }
  for (let k = 0, tries = 0; k < 5 && tries < 200; tries++) { // rivers run downhill to the sea
    let i = rr() * N | 0; if (type[i] !== 5) continue; const path = [], seen = new Set();
    for (let s = 0; s < 160; s++) {
      seen.add(i); path.push(i); const x = i % W, y = i / W | 0; let best = -1, bh = 9;
      for (const [a, b] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) { const X = x + a, Y = y + b, j = X + Y * W; if (X < 0 || Y < 0 || X >= W || Y >= H || seen.has(j)) continue; if (el[j] < bh) { bh = el[j]; best = j; } }
      if (best < 0) break; i = best; if (type[i] < 2) break;
    }
    if (type[i] < 2 && path.length > 10) { k++; let L = 9; for (const j of path) { L = Math.min(L, lvl[j]); type[j] = 7; lvl[j] = L; tree[j] = 0; } }
  }
  const nearW = new Uint8Array(N);
  for (let i = 0; i < N; i++) if (type[i] < 2 || type[i] === 7) for (let b = -2; b <= 2; b++) for (let a = -2; a <= 2; a++) { const X = i % W + a, Y = (i / W | 0) + b; if (X >= 0 && Y >= 0 && X < W && Y < H) nearW[X + Y * W] = 1; }
  for (let i = 0; i < N; i++) if (type[i] === 5 || type[i] === 6) { const q = rr(); if (q < .045) ore[i] = 1; else if (q < (type[i] === 6 ? .062 : .05)) ore[i] = 2; }
  const fert = new Float32Array(N);
  for (let i = 0; i < N; i++) fert[i] = type[i] === 3 ? (tree[i] ? .65 : 1) + nearW[i] * .35 : type[i] === 4 ? .55 + nearW[i] * .4 : type[i] === 2 ? .3 : type[i] === 5 ? .12 : 0;
  // main landmasses, so nobody is placed on a rock in the sea
  const comp = new Int16Array(N), size = [0]; let c = 0;
  for (let i = 0; i < N; i++) if (!comp[i] && type[i] > 1) { c++; let n = 0; const q = [i]; comp[i] = c; while (q.length) { const j = q.pop(); n++; const x = j % W, y = j / W | 0; for (const [a, b] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) { const X = x + a, Y = y + b, k = X + Y * W; if (X >= 0 && Y >= 0 && X < W && Y < H && !comp[k] && type[k] > 1) { comp[k] = c; q.push(k); } } } size[c] = n; }
  return { type, lvl, tree, ore, fert, comp, size, nearW };
}
const buildable = i => { const t = ter.type[i]; return t === 2 || t === 3 || t === 4 || t === 5; };

/* ---------- words ---------- */
function newLang() {
  const C = ['b', 'd', 'f', 'g', 'h', 'k', 'l', 'm', 'n', 'p', 'r', 's', 't', 'v', 'w', 'j', 'th', 'sh', 'br', 'tr'], V = ['a', 'e', 'i', 'o', 'u', 'a', 'e', 'o', 'ia', 'ei'], E = ['n', 'r', 'l', 's', 'm', 'th', 'k', '', '', ''];
  const some = (a, n) => { const o = []; for (let g = 0; o.length < n; g++) { const v = pick(a); if (g > 60 || !o.includes(v)) o.push(v); } return o; };
  return { c: some(C, 11), v: some(V, 4), e: some(E, 5), p: some(['ford', 'holm', 'by', 'wick', 'stead', 'ness', 'dal', 'mere', 'ton', 'garth'], 4) };
}
function drift(l) {
  const n = JSON.parse(JSON.stringify(l)), sw = { b: 'v', d: 't', f: 'v', g: 'k', h: 'w', k: 'g', l: 'r', m: 'n', n: 'm', p: 'b', r: 'l', s: 'sh', t: 'd', v: 'f', w: 'v', th: 't', sh: 's', br: 'b', tr: 't', kr: 'k' }, vs = { a: 'o', e: 'i', i: 'e', o: 'u', u: 'a', ae: 'e', ia: 'ei', ei: 'ae' };
  for (let k = 0; k < 3; k++) { const i = ri(n.c.length); n.c[i] = sw[n.c[i]] || 'k'; }
  const j = ri(4); n.v[j] = vs[n.v[j]] || 'a'; n.p[ri(4)] = pick(['ford', 'holm', 'by', 'wick', 'stead', 'ness', 'dal', 'mere', 'ton', 'garth']);
  return n;
}
const PLAIN = /^(satan|pus|them|there|then|this|that|they|the|he|she|his|her|him|was|were|not|no|so|to|be|do|go|me|we|us|god|jesus|allah|dead|die|hell|kill|poo|pee|bum|piss|sex|gun|war|mum|dad|son|man|men|one|two|ten|here|where|when|who|what|why|and|but|for|are|has|had|did|made|make|said|came|went|took|gave|born|name|good|bad|big|old|new|day|kin|far|near|well|wall|hall|mill|dock|mine|road|home|land|wood|iron|gold|from|with|into|over|live|died|fell|kept|held|lost)$/i; // real words that make a sentence hard to read
const RUDE = /^(ass|tit|rap|cum|nig|fag|dik|kik|gook|wog|shit|dyk|pis|jap|pak|homo|slut|whor|coon|nazi|hitl|poo)|shit|fuk|kunt|nig|fag|cunt|rape|penis|anus/i;
const word = (l, n) => { let w, k = 0; do w = word1(l, n); while ((RUDE.test(w) || PLAIN.test(w)) && k++ < 20); return w; };
const word1 = (l, n) => { let s = '', c = '', q; for (let i = 0; i < n; i++) { do q = pick(l.c); while (q === c); c = q; s += q + pick(l.v); } s += pick(l.e); return cap(s.length < 3 ? s + 'n' : s); };
const pname = l => { let w, k = 0; do w = word(l, has(.25) ? 1 : 2).slice(0, 9); while (k++ < 6 && S.people.some(p => p.n === w)); return w; };
const taken = w => Object.values(S.clans).some(c => c.n.includes(w) || w.includes(c.n)) || Object.values(S.towns).some(t => t.n === w || t.n.includes(w));
const fresh = f => { let w, k = 0; do w = f(); while (k++ < 12 && (taken(w) || RUDE.test(w))); return w; };

/* ---------- log ---------- */
/* An event: id, y year, m month, i importance 1..3, k kind (story filter), ty exact type, t the sentence, x z place,
   P people, T towns, C clans (all ids), by = ids of the events that led to it, w = the number that tipped it, in words. */
function log(i, k, t, o) {
  const e = { id: ++S.eid, y: year(), m: S.m % 12, i, k, ty: k, t, ...(o || {}) }; if (!e.T) e.T = []; if (!e.P) e.P = []; if (!e.C) e.C = []; if (e.by) e.by = [...new Set(e.by)].filter(x => x && x !== e.id).slice(0, 4);
  S.log.push(e); if (i > 1) S.big = year();
  for (const n of e.T) if (S.towns[n]) (S.towns[n].ev = S.towns[n].ev || {})[e.ty] = e.id; for (const n of e.C) if (S.clans[n]) (S.clans[n].ev = S.clans[n].ev || {})[e.ty] = e.id; S.ev[e.ty] = e.id; S.evy[e.id] = e.y; if (e.C.length === 2 && rel(e.C[0], e.C[1])) { const r = rel(e.C[0], e.C[1]); (r.ev = r.ev || {})[e.ty] = e.id; } // what happened between two clans is kept with their relation
  if (S.log.length > 1450) { // forget small things first, but keep what later events point back to
    const used = new Set(); for (const q of S.log) if (q.by) for (const b of q.by) used.add(b); let drop = 450; S.log = S.log.filter((q, n) => !(drop > 0 && n < 950 && q.i === 1 && !used.has(q.id) && drop--)); if (S.log.length > 1300) { drop = 260; S.log = S.log.filter((q, n) => !(n > 60 && q.i < 3 && drop > 0 && drop--)); } if (S.log.length > 1350) S.log.splice(60, 260);
    const live = {}; for (const q of S.log) live[q.id] = q.y; S.evy = live;
  }
  emit('event', e); hook('event', e); return e;
}
const because = (o, ...ty) => { const n = typeof ty[0] === 'number' ? ty.shift() : 40; return o && o.ev ? ty.map(k => o.ev[k]).filter(id => id && S.evy[id] !== undefined && year() - S.evy[id] < n) : []; }; // recent events of these types in a town, a clan, a relation, or S itself; an optional first number is how many years count as recent
const known = (...ids) => ids.filter(id => id && S.evy[id] !== undefined); // of these event ids, the ones still remembered
const ears = []; const emit = (type, d) => { for (const g of ears) g(type, d); }; // every raw change, for whoever draws the world
let mods = null; const str = n => { let h = 7; for (const c of n) h = Math.imul(h, 31) + c.charCodeAt(0) | 0; return h; };
function hook(name, ...a) { if (!mods) return; for (const n in mods) { const g = mods[n][name]; if (!g) continue; const keep = S.r; S.r = mix(str(n + name), S.m, a[0] && a[0].u || 0); g(...a); S.r = keep; } }
function flt(name, v, ctx) { if (!mods) return v; for (const n in mods) { const g = mods[n].f && mods[n].f[name]; if (g) { const q = g(v, ctx); if (q !== undefined) v = q; } } return v; } // modules may change a number on its way through; no randomness in here
const life = (p, t) => { p.bio.push([year(), t]); if (p.bio.length > 12) p.bio.splice(1, 1); };
const at = (t, o) => { const e = { x: t.x, z: t.y, T: [t.id], ...o }; if (o && o.T) e.T = [t.id, ...o.T.filter(x => x !== t.id)]; return e; };

/* ---------- people ---------- */
function person(o) {
  const l = S.clans[o.clan].lang, id = ++S.nid, inh = k => o.mo ? clamp((o.mo.tr[k] + o.fa.tr[k]) / 2 + (rnd() - .5) * .6, 0, 1) : rnd();
  const from = o.mo ? [o.mo.ta, o.fa.ta] : null, ht = (k, f) => from && has(.8) ? pick(from)[k] : f();
  const p = {
    id, u: o.u ?? ri(2147483647), n: o.n || pname(l), s: o.s ?? (has(.5) ? 1 : 0), b: S.m - Math.round((o.age || 0) * 12), clan: o.clan, town: o.town, f: o.f || 0, sp: 0,
    mo: o.mo ? o.mo.id : 0, fa: o.fa ? o.fa.id : 0, gp: o.mo ? [o.mo.mo, o.mo.fa, o.fa.mo, o.fa.fa].filter(Boolean) : [], kids: [],
    tr: { bold: inh('bold'), curious: inh('curious'), kind: inh('kind'), devout: inh('devout') },
    ta: { m: ht('m', () => pick(TASTE_MAT)), r: ht('r', () => pick(ROOFS)), z: ht('z', () => 1 + ri(3)) },
    k: o.k || 0, j: '', jy: 0, sk: 0, w: 0, g: pick(Object.keys(GOALS)), gd: 0, op: [], bio: [], h: -1 };
  S.people.push(p); idx.set(id, p); return p;
}
const anc = p => [p.id, p.mo, p.fa, ...p.gp].filter(Boolean);
const kin = (a, b) => { const A = anc(a); return anc(b).some(i => A.includes(i)); };
const opin = (a, id) => { const o = a.op; for (let i = 0; i < o.length; i += 2) if (o[i] === id) return o[i + 1]; return 0; };
const like = (a, b, d) => { const o = a.op; let w = 0; for (let i = 0; i < o.length; i += 2) { if (o[i] === b.id) { o[i + 1] = Math.round(clamp(o[i + 1] + d, -100, 100)); return; } if (Math.abs(o[i + 1]) < Math.abs(o[w + 1])) w = i; } d = Math.round(d); if (o.length < 16) o.push(b.id, d); else { o[w] = b.id; o[w + 1] = d; } };
const residents = t => S.people.filter(p => p.town === t.id && !p.gone);

function die(p, why) {
  const t = S.towns[p.town], c = S.clans[p.clan], a = Math.floor(age(p));
  const it = S.items.filter(i => i.h === p.id), heirs = p.kids.map(k => idx.get(k)).filter(Boolean), sp = idx.get(p.sp);
  for (const i of it) { const to = heirs[0] || sp; if (to) { i.h = to.id; i.n2++; i.l.push([year(), to.n]); if (i.l.length > 14) i.l.splice(1, 1); if (i.n2 === 6) log(cool('hand', 45) ? 2 : 1, 'craft', `${i.name}, made by ${i.by} in year ${i.y}, has now been handed down six times.`, at(t, { ty: 'heirloom', P: [p.id] })); } else { i.h = 0; i.at = t.id; i.l.push([year(), 'lost']); } }
  if (p.id === t.ld) { t.ld = 0; t.lastld = p.id; }
  if (sp) { sp.sp = 0; life(sp, `lost ${p.n}`); }
  life(p, `died ${why}, aged ${a}`);
  const notable = p.note || p.bio.length > 6 || p.id <= 2;
  S.dead[p.id] = { n: p.n, b: p.b, d: S.m, mo: p.mo, fa: p.fa, c: p.clan, s: p.s, ...(notable ? (p.note ? { bio: p.bio, note: p.note } : { bio: p.bio }) : {}) };
  if (p.w > 0) { const H = sp ? [sp] : heirs; for (const h of H) h.w = (h.w || 0) + p.w * .6 / H.length; }
  S.nd++; hook('died', p, t, why); emit('death', { p, why }); idx.delete(p.id); p.gone = 1;
  if (p.id <= 2) log(3, 'life', `${p.n}, one of the first two, died ${why} at ${a}.`, at(t, { ty: 'death', P: [p.id] }));
  else if (p.note) log(/^who (made|split|first)/.test(p.note) && cool('note', 6) ? 2 : 1, 'life', `${p.n}, ${p.note}, died at ${a}.`, at(t, { ty: 'death', P: [p.id], by: why === 'of hunger' ? because(t, 'hungry') : why === 'of the sickness' ? because(t, 'plague') : [] }));
  else if (c.lead === p.id || t.ld === p.id) log(1, 'life', `${p.n} of ${t.n} died ${why} at ${a}.`, at(t, { ty: 'death', P: [p.id] }));
  if (p.k >= 2 && p.k === t.tool) { // was that the last person who knew how?
    let best = 0; for (const q of S.people) if (!q.gone && q.town === t.id && q.k > best) best = q.k;
    if (best < p.k) { t.tool = best; const all = !S.people.some(q => !q.gone && q.k >= p.k); log(all ? 3 : cool('lost', 25) ? 2 : 1, 'lost', all ? `${p.n} died without teaching anyone, and now nobody alive can make ${TOOLS[p.k]} tools.` : `${p.n} died without teaching anyone. ${t.n} has forgotten how to make ${TOOLS[p.k]} tools.`, at(t, { ty: 'lostskill', P: [p.id], by: because(t, 'death', 'plague', 'hungry') })); }
  }
}

/* ---------- clans and towns ---------- */
const relKey = (a, b) => a < b ? a + '|' + b : b + '|' + a;
const rel = (a, b) => S.rel[relKey(a, b)];
function newClan(lang, from) {
  const id = ++S.ncl, used = Object.values(S.clans).filter(c => !c.end).map(c => c.col), free = COLORS.filter(c => !used.includes(c));
  const c = { id, lang, n: fresh(() => word(lang, 2).slice(0, 8)), col: free.length ? free[(id - 1) % free.length] : COLORS[id % COLORS.length], y: year(), from: from || 0, lead: 0 };
  S.clans[id] = c; return c;
}
const at4 = (x, y) => [[x + 1, y], [x - 1, y], [x, y + 1], [x, y - 1]].filter(([a, b]) => a >= 0 && b >= 0 && a < W && b < H).map(([a, b]) => a + b * W);
function siteScore(i, near) {
  if (!buildable(i) || own[i] || ter.type[i] === 5 || S.bl[i]) return -1; const x = i % W, y = i / W | 0; if (x < 5 || y < 5 || x > W - 6 || y > H - 6) return -1; if (ter.size[ter.comp[i]] < 120) return -1;
  for (const t of S.tl) if (Math.hypot(t.x - x, t.y - y) < 10) return -1;
  let f = 0, st = 0, or = 0, wd = 0;
  for (let b = -4; b <= 4; b++) for (let a = -4; a <= 4; a++) { const j = x + a + (y + b) * W; if (own[j]) f -= .4; f += ter.fert[j]; if (ter.type[j] === 5) st++; if (ter.ore[j]) or++; if (ter.tree[j]) wd++; }
  return f + Math.min(st, 6) * 1.5 + or * 5 + Math.min(wd, 14) * .8 + ter.nearW[i] * 9 - (near ? Math.abs(Math.hypot(near.x - x, near.y - y) - 15) * 1.3 : 0);
}
function inherit(n, c) { // a clan that breaks away already knows everyone its parent knew
  for (const k of Object.keys(S.rel)) { const q = k.split('|').map(Number); if (!q.includes(c)) continue; const o = q[0] === c ? q[1] : q[0]; if (o !== n && !rel(n, o)) S.rel[relKey(n, o)] = { v: S.rel[k].v * .4, y: year() }; }
}
function findSite(near, R) {
  let best = -1, bs = 0; for (let k = 0; k < 260; k++) { let x = ri(W), y = ri(H); if (near) { x = near.x + ri(R * 2 + 1) - R; y = near.y + ri(R * 2 + 1) - R; } if (x < 0 || y < 0 || x >= W || y >= H) continue; let s = siteScore(x + y * W, near); if (s > 0) s += flt('site', 0, { x, y }); if (s > bs) { bs = s; best = x + y * W; } }
  return best;
}
function build(i, o) { const b = { ...o, id: ++S.bid, d: S.m, r4: Math.abs(mix(i, 77)) % 4, sz: o.k === 'wonder' || o.k === 'temple' ? 2 : 1 }; if (b.y === undefined) b.y = year(); S.bl[i] = b; S.v++; emit('build', { i, b }); hook('built', b, i); return b; } // id, d month built, r4 which way it faces, sz plot size in tiles
function newTown(i, clan) {
  const id = ++S.nt, l = S.clans[clan].lang, t = { id, u: mix(i, S.m), x: i % W, y: i / W | 0, n: fresh(() => (word(l, 1) + (has(.75) ? pick(l.p) : pick(l.v))).slice(0, 11)), clan, y0: year(), food: 0, wood: 6, stone: 0, iron: 0, diamond: 0, tool: 0, pop: 0, tiles: 0, fert: 0, wt: 0, st: 0, io: 0, di: 0, hungry: 0, peak: 0, pet: 0 };
  S.towns[id] = t; S.tl.push(t); hook('townStart', t, i); emit('town', { id }); own[i] = id; for (let b = -2; b <= 2; b++) for (let a = -2; a <= 2; a++) { const j = clamp(t.x + a, 0, W - 1) + clamp(t.y + b, 0, H - 1) * W; if (!own[j] && ter.type[j] > 1) own[j] = id; }
  build(i, { k: 'well', t: id }); census(); return t;
}
function census() { // count what each town owns
  for (const t of S.tl) t.tiles = t.fert = t.wt = t.st = t.io = t.di = 0;
  for (let i = 0; i < N; i++) if (own[i]) { const t = S.towns[own[i]]; if (!t || t.end) { own[i] = 0; continue; } t.tiles++; t.fert += ter.fert[i]; if (ter.tree[i]) t.wt++; if (ter.type[i] === 5) t.st++; if (ter.ore[i] === 1) t.io++; if (ter.ore[i] === 2) t.di++; }
}
let bc = null, bv = -1;
function built(t) { if (bv !== S.v || !bc) { bc = {}; bv = S.v; for (const i in S.bl) { const b = S.bl[i]; if (!b.ruin) (bc[b.t] = bc[b.t] || []).push(+i); } } return bc[t.id] || []; }
function spot(t, far) { // a free tile near the middle of town
  let best = -1, bd = 1e9;
  for (let r = 1; r < 9 && best < 0; r++) for (let b = -r; b <= r; b++) for (let a = -r; a <= r; a++) {
    if (Math.max(Math.abs(a), Math.abs(b)) !== r) continue; const x = t.x + a, y = t.y + b; if (x < 1 || y < 1 || x >= W - 1 || y >= H - 1) continue; const i = x + y * W;
    if (own[i] !== t.id || S.bl[i] || S.rd[i] || !buildable(i) || !flt('free', true, { i })) continue; if (far ? r < 3 : (a % 2 === 0 && b % 2 === 0 && r > 1)) continue;
    const d = Math.hypot(a, b) + rnd() * 1.6 + (far ? (1.4 - ter.fert[i]) * 4 : 0); if (d < bd) { bd = d; best = i; }
  } return best;
}
function endTown(t, why) {
  hook('townEnd', t); emit('townEnd', { id: t.id });
  t.end = year(); S.tl = S.tl.filter(q => q !== t);
  for (let i = 0; i < N; i++) if (own[i] === t.id) own[i] = 0;
  for (const i in S.bl) { const b = S.bl[i]; if (b.t === t.id) { if (b.k === 'farm') delete S.bl[i]; else { b.ruin = year(); } } }
  for (const k in S.rt) { const [a, b] = k.split('|').map(Number); if (a === t.id || b === t.id) delete S.rt[k]; }
  S.v++; log(t.peak > 30 ? 3 : 2, 'town', `${t.n} was abandoned ${why}. ${say('ended', [`${t.peak} people lived there once.`, `It had stood for ${yrs(year() - t.y0)}.`, 'They left the doors open.', `The well still works, if anyone is passing.`])}`, at(t, { ty: 'abandon', by: because(t, 'hungry', 'plague', 'drought', 'fight', 'veinend') }));
  if (!S.tl.some(q => q.clan === t.clan)) endClan(S.clans[t.clan], 'scattered');
}
function endClan(c, how) { if (c.end) return; c.end = year(); if (how) log(3, 'clan', `The ${c.n} clan is no more. Its people ${how} after ${yrs(year() - c.y)}.`, { ty: 'clanend', C: [c.id], by: because(c, 'fight', 'secede') }); }
function moveTo(p, t) { if (p.town !== t.id) { const o = S.towns[p.town]; if (o && o.ld === p.id) o.ld = 0; if (p.j) { p.lj = p.j; p.j = ''; } } const from = p.town; p.town = t.id; p.h = -1; if (from !== t.id) { hook('moved', p, S.towns[from], t); emit('move', { id: p.id, from, to: t.id }); } p.clan = t.clan; for (const k of p.kids) { const c = idx.get(k); if (c && age(c) < 16) { c.town = t.id; c.clan = t.clan; c.h = -1; } } }

function settle(from, group, i, split) {
  let clan = from.clan, fc = S.clans[clan]; if (split) { const c = newClan(drift(fc.lang), clan); clan = c.id; S.rel[relKey(c.id, from.clan)] = { v: -5 - ri(25), y: year() }; inherit(c.id, from.clan); hook('split', { from: fc, to: c, t: from }); }
  const t = newTown(i, clan), share = Math.min(from.food * .4, group.length * 1.6); from.food -= share; t.food = share + group.length * .8;
  for (const p of group) moveTo(p, t); t.pop = group.length; from.pop -= group.length; let k = 0; for (const p of group) k = Math.max(k, p.k); t.tool = k; if (from.pop < 1) from.pop = 0; group[0].note = group[0].note || `who founded ${t.n}`; life(group[0], `founded ${t.n}`); if (group[0].g === 'town') group[0].gd = 1;
  S.clans[clan].lead = S.clans[clan].lead || group[0].id; t.gov = 'big'; t.ld = t.lastld = group[0].id; t.ly = t.gy = year(); t.ap = 68; t.loy = 72; t.run = 1; if (split) S.clans[clan].seat = t.id;
  const n = group[0].n, crowd = others(group.length - 1), cn = S.clans[clan].n;
  log(split || S.tl.length < 4 || cool('found', 15) ? 3 : 2, 'town', split ? say('split', [
    `${n} and ${crowd} walked out of ${from.n} to found ${t.n}. They call themselves the ${cn} now.`,
    `After a long argument about ${pick(['the well', 'whose hill it was', 'the right way to stack hay', 'who should speak first', 'goats'])}, ${n} took ${crowd} out of ${from.n} and founded ${t.n}. They are the ${cn} now.`,
    `${n} and ${crowd} had had enough of ${from.n}. They founded ${t.n} and named themselves the ${cn}.`,
    `The ${cn} are a new clan. ${n} led them out of ${from.n} and stopped walking at ${t.n}.`]) : say('found', [
    `${n} and ${crowd} left ${from.n} to found ${t.n}.`,
    `${from.n} was getting crowded, so ${n} and ${crowd} went off and built ${t.n}.`,
    `${n} liked the look of an empty valley. ${cap(crowd)} from ${from.n} came along, and now it is called ${t.n}.`,
    `${t.n} was founded by ${n} and ${crowd}, all from ${from.n}.`]), at(t, { ty: split ? 'split' : 'found', T: [from.id], P: group.map(q => q.id).slice(0, 8), C: split ? [clan, fc.id] : [clan], by: because(from, 'hungry', 'quarrel', 'ousted', 'schism'), w: from.cap ? `${from.n} had ${from.pop + group.length} people and land for about ${Math.round(from.cap)}` : '' }));
  return t;
}
function emigrants(t, n) {
  const ad = residents(t).filter(p => age(p) >= 18 && age(p) < 55), g = new Set(); if (!ad.length) return []; ad.sort((a, b) => (b.tr.bold + (b.g === 'town' ? .7 : 0)) - (a.tr.bold + (a.g === 'town' ? .7 : 0)));
  for (const p of ad) { if (g.size >= n) break; g.add(p); const s = idx.get(p.sp); if (s && s.town === t.id) g.add(s); for (const k of p.kids) { const c = idx.get(k); if (c && c.town === t.id && age(c) < 16) g.add(c); } } return [...g];
}

/* ---------- beliefs ---------- */
const SUBJ = {
  lightning: ['the Struck Hill', 'the sky chose this place'], harvest: ['the Full Field', 'the ground can hear them'], wolf: ['the Grey Friends', 'wolves carry the dead home'],
  gate: ['the Humming Gate', 'the dead live behind the black gate'], creeper: ['the Quiet Green One', 'it only comes for those who boast'], plague: ['the Long Breath', 'sickness is a debt being paid'],
  star: ['the Falling Star', 'someone up there dropped it on purpose'], cow: ['the Great Cow', 'the world was milked into being'], stranger: ['the Two Strangers', 'the first two never really died'],
  sea: ['the Patient Sea', 'everything the sea takes, it gives back'], tree: ['the Oldest Oak', 'roots connect every family'], villager: ['the Silent Folk', 'the long-nosed people know the answer'], drought: ['the Dry Mouth', 'the sky must be asked nicely'], temple: ['the Empty Temple', 'somebody was here before'] };
function believe(p, s, why, i, self, cz) {
  const [title, creed] = SUBJ[s], id = ++S.nf, ks = Object.keys(TENETS), te = []; while (te.length < 3) { const k = pick(ks); if (!te.includes(k)) te.push(k); }
  const dup = Object.values(S.faiths).filter(f => f.s === s).length, t = S.towns[p.town];
  let nm = cap(dup ? `${title} of ${t.n}` : title); if (Object.values(S.faiths).some(q => q.n === nm)) nm = cap(`${title} of ${p.n}`);
  const f = { id, n: nm, s, creed, te, y: year(), by: p.n, bi: p.id, why, at: i ?? (t.x + t.y * W), c: 1, max: 1, col: COLORS[(id * 5) % COLORS.length] };
  S.faiths[id] = f; p.f = id; p.note = p.note || `who first spoke of ${the(f.n)}`; life(p, `began to preach that ${creed}`);
  const end = say('believe', ['Some believed it.', 'Nobody laughed.', 'A few people nodded.', 'By winter there were candles.', 'It made sense at the time.', 'The neighbours came round to listen.', 'It was a slow week, and it caught on.']);
  f.e = log(2, 'faith', self ?`${why} After that, ${p.n} told anyone who would listen that ${creed}. ${end}` : `${why} ${p.n} told everyone that ${creed}. ${end}`, at(t, { ty: 'belief', P: [p.id], by: cz || [] })).id; return f;
}
function omen(t, s, why, i, sure, who) { if (!t || t.end) return; const c = residents(t).filter(p => age(p) > 14 && p.tr.devout > .5).sort((a, b) => b.tr.devout - a.tr.devout); if (!c.length) return; const live = Object.values(S.faiths).filter(f => f.c > 0); if (live.length > 8 || (!sure && live.some(f => f.s === s) && !has(.12))) return; if (sure || has(live.length < 4 ? .8 : live.length < 6 ? .3 : .1)) { const e = S.log[S.log.length - 1], cz = e && e.y === year() && e.T.includes(t.id) ? [e.id] : []; if (who && !who.gone && who.tr.devout > .3) believe(who, s, why, i, 1, cz); else believe(c[ri(Math.min(3, c.length))], s, why, i, 0, cz); } }
function schism(f) {
  const fol = S.people.filter(p => p.f === f.id && age(p) > 18), by = {}; for (const p of fol) by[p.town] = (by[p.town] || 0) + 1; const far = Object.keys(by).filter(t => by[t] > 5 && +t !== own[f.at]); if (!far.length) return;
  const t = S.towns[pick(far)], p = pick(fol.filter(q => q.town === t.id)), id = ++S.nf, te = f.te.slice(), k = ri(3), old = te[k]; do te[k] = pick(Object.keys(TENETS)); while (f.te.includes(te[k]));
  const g = { ...f, id, n: `The ${pick(['Old', 'True', 'New', 'Plain', 'Quiet', 'Bright'])} ${f.n.replace(/^The /, '').replace(/^(Old|True|New|Plain|Quiet|Bright) /, '')}`, te, y: year(), by: p.n, bi: p.id, why: `Split from ${the(f.n)} after an argument about the rule to ${TENETS[old]}.`, from: f.id, c: 0, max: 1, col: COLORS[(id * 5) % COLORS.length] };
  if (Object.values(S.faiths).some(q => q.n === g.n && q.c > 0)) return;
  S.faiths[id] = g; for (const q of fol) if (q.town === t.id && has(.8)) q.f = id; p.f = id; p.note = p.note || `who split from ${the(f.n)}`;
  const nw = TENETS[te[k]], od = TENETS[old];
  g.e = log(cool('schism', 30) ? 3 : 2, 'faith', say('schism', [
    `Believers in ${t.n} broke away from ${the(f.n)}. They have dropped the rule to ${od}. ${p.n} has given them a new one: ${nw}.`,
    `${cap(the(f.n))} has split. ${p.n} of ${t.n} came up with a new rule, ${nw}, and half of them wouldn't have it.`,
    `${p.n} of ${t.n} stopped agreeing with ${the(f.n)} about the rule to ${od}. Those who agree are ${the(g.n)} now.`]), at(t, { ty: 'schism', P: [p.id], by: known(f.e) })).id;
}

/* ---------- making things ---------- */
function heirloom(p, lv) {
  const t = S.towns[p.town], kind = pick(['pickaxe', 'axe', 'shovel', 'hoe', 'lantern', 'bell']), l = S.clans[p.clan].lang, nm = word(l, 2).slice(0, 8);
  const it = { id: ++S.ni, name: `${nm}, the ${lv > 0 ? TOOLS[lv] : 'carved'} ${kind}`, by: p.n, y: year(), h: p.id, n2: 0, l: [[year(), p.n]] }; S.items.push(it); if (S.items.length > 60) { const k = S.items.findIndex(i => !i.h && i.n2 < 3); S.items.splice(k < 0 ? 0 : k, 1); }
  life(p, `made ${it.name}`); if (p.g === 'craft') p.gd = 1; return it;
}
const canMake = (t, nx) => nx === 1 ? t.wt > 0 || t.wood > 3 : nx === 2 ? t.st > 0 || t.stone > 4 || t.y0 + 6 < year() : nx === 3 ? t.iron > 2 : nx === 4 ? t.diamond > .6 : !!S.first.gate && t.diamond > .6;
function breakthrough() { // the first iron, diamond and netherite tools wait for the world to be ready for them
  let lv = 0; for (let k = 1; k < 6; k++) if (S.first['t' + k]) lv = k; if (lv < 2 || lv > 4) return;
  const wait = year() - S.first['t' + lv], gap = { 2: 14, 3: 80, 4: 105 }[lv]; if (wait < gap || !has({ 2: .08, 3: .025, 4: .028 }[lv] * (wait > gap * 1.7 ? 3 : 1))) return;
  const T = S.tl.filter(t => t.tool === lv && canMake(t, lv + 1)); if (!T.length) return; const t = pick(T), P = residents(t).filter(p => p.k === lv && age(p) > 16 && age(p) < 70).sort((a, b) => b.tr.curious - a.tr.curious); if (P.length) learn(t, P[ri(Math.min(3, P.length))], lv + 1);
}
function skills() { // people move about, so check what each town can still make
  const best = {}, who = {}; for (const p of S.people) if (!(best[p.town] >= p.k)) { best[p.town] = p.k; who[p.town] = p; }
  for (const t of S.tl) { const k = best[t.id] || 0; if (k > t.tool) { t.tool = k; log(1, 'tool', `${who[t.id].n} brought ${TOOLS[k]} tools to ${t.n}.`, at(t)); } else if (k < t.tool && best[t.id] !== undefined) { log(1, 'lost', `Nobody left in ${t.n} knows how to make ${TOOLS[t.tool]} tools.`, at(t, { ty: 'lostskill', by: because(t, 'plague', 'death') })); t.tool = k; } }
}
function learn(t, p, lv, how) {
  p.k = Math.max(p.k, lv); if (lv > t.tool) { t.tool = lv; const first = !S.first['t' + lv]; if (first) { S.first['t' + lv] = year(); p.note = `who made the first ${TOOLS[lv]} tools`; life(p, p.note.slice(4)); heirloom(p, lv); }
    log(first ? 3 : lv > 1 && cool('tool' + lv, 40) ? 2 : 1, 'tool', first ? `${p.n} of ${t.n} made the world's first ${TOOLS[lv]} tools.${['', '', ' Things got quicker after that.', ' It took a whole night and most of the firewood.', ' They were blue, and nobody else was allowed to touch them.', ' They came out black and would not burn.'][lv]}` : how || `${t.n} worked out ${TOOLS[lv]} tools.`, at(t, { ty: 'tool', P: [p.id], by: because(t, 'road', 'gems', 'star') })); }
}
function house(p) {
  const t = S.towns[p.town], c = S.clans[p.clan]; const free = built(t).find(i => S.bl[i] && S.bl[i].k === 'house' && !S.bl[i].f);
  let i = free === undefined ? -1 : +free; if (i < 0) { p.hw = S.m + 9; if (t.wood < 3) return; i = spot(t); if (i < 0) return; t.wood -= work(t, 'build') ? 2 : 3; const heavy = ['cobble', 'brick', 'sandstone'].includes(p.ta.m), m = heavy && (t.stone < 3 || t.tool < 1) ? 'oak' : p.ta.m; if (heavy && m !== 'oak') t.stone -= 3; const z = clamp(p.ta.z - (year() < 8 ? 1 : 0) + (p.g === 'house' && t.wood > 10 ? 1 : 0), 1, 4); build(i, { k: 'house', t: t.id, y: year(), m, r: p.ta.r, z }); if (z === 4) { p.gd = 1; life(p, 'built the house they always wanted'); if (!t.big) { t.big = 1; log(1, 'build', `${p.n} built the biggest house in ${t.n}. The neighbours have opinions.`, at(t, { ty: 'bighouse', P: [p.id] })); } } else life(p, `built a ${m} house`); S.v++; }
  const b = S.bl[i]; b.f = p.id; const s = idx.get(p.sp); p.h = i; if (s) s.h = i; for (const k of p.kids) { const q = idx.get(k); if (q && age(q) < 18 && q.town === t.id) q.h = i; }
}
const PLACE = { smith: 'forge', trade: 'market', priest: 'shrine', heal: 'well', teach: 'well', guard: 'well', build: 'house' };
function workplace(p) { // the tile where someone spends their day
  const t = S.towns[p.town], c = t.x + t.y * W; if (age(p) < 12 || age(p) > 70) return p.h >= 0 ? p.h : c; const k = PLACE[p.j]; if (k) { const L = built(t).filter(i => S.bl[i] && (S.bl[i].k === k || (k === 'shrine' && S.bl[i].k === 'temple'))); return L.length ? L[p.id % L.length] : c; }
  if (p.j === 'wood' || p.j === 'mine') { for (let r = 2; r < 12; r++) for (let q = 0; q < 14; q++) { const x = t.x + Math.round(Math.cos(q * .45 + p.id) * r), y = t.y + Math.round(Math.sin(q * .45 + p.id) * r), i = x + y * W; if (x >= 0 && y >= 0 && x < W && y < H && !S.bl[i] && (p.j === 'wood' ? ter.tree[i] : ter.type[i] === 5)) return i; } return c; }
  const F = built(t).filter(i => S.bl[i] && S.bl[i].k === 'farm'); return F.length ? F[p.id % F.length] : c;
}
function road(a, b) { // cheapest walk between two towns
  const s = a.x + a.y * W, g = b.x + b.y * W, D = new Float32Array(N).fill(1e9), pr = new Int32Array(N).fill(-1), bk = [[s]]; D[s] = 0;
  for (let c = 0; c < bk.length && c < 900; c++) { const q = bk[c]; if (!q) continue; for (const i of q) { if (D[i] < c - .5) continue; if (i === g) { let j = g, n = 0; const P = []; while (j !== s && j >= 0) { P.push(j); if (!S.bl[j]) S.rd[j] = ter.type[j] === 7 ? 2 : 1; j = pr[j]; n++; } P.push(s); S.v++; return P; } for (const j of at4(i % W, i / W | 0)) { const T = ter.type[j]; if (T < 2) continue; const w = S.rd[j] ? 2 : (T === 7 ? 14 : T === 6 ? 16 : T === 5 ? 10 : ter.tree[j] ? 7 : 5) + Math.abs(ter.lvl[i] - ter.lvl[j]) * 4 + (S.bl[j] && j !== g ? 30 : 0); if (c + w < D[j]) { D[j] = c + w; pr[j] = i; (bk[c + w] = bk[c + w] || []).push(j); } } } }
  return null;
}

/* ---------- a month of ordinary life ---------- */
function monthly() {
  const mo = S.m % 12;
  for (const t of S.tl) t.pop = 0; for (const p of S.people) S.towns[p.town].pop++;
  for (const t of S.tl) {
    const share = S.faithShare && S.faithShare[t.id]; t.food -= t.pop / 12 * .85 * (share ? .95 : 1); t.peak = Math.max(t.peak, t.pop);
    if (t.food < 0) { t.food = 0; t.hungry++; if (t.hungry === 2) log(t.pop > 10 && cool('empty', 10) ? 2 : 1, 'hard', `The stores in ${t.n} are empty.`, at(t, { ty: 'hungry', by: because(t, 'drought', 'ban', 'plague'), w: `${t.pop} people, and land that feeds about ${Math.round(t.cap || t.pop)}` })); } else t.hungry = Math.max(0, t.hungry - 1);
  }
  const list = S.people.slice(), byTown = {}, nearby = {}; for (const p of list) (byTown[p.town] = byTown[p.town] || []).push(p);
  for (const p of list) {
    if (p.gone) continue; seedAt(p.u, S.m, 1); const t = S.towns[p.town], a = age(p), q = byTown[p.town];
    const old = (work(t, 'heal') ? .93 : 1) * (a > 40 ? .00035 * Math.exp((a - 40) * .098) : a < 3 ? .0016 : .0003);
    if (has(flt('death', old + (t.hungry > 1 ? (a < 6 || a > 60 ? .022 : .006) : 0), { p, t, a }))) { die(p, t.hungry > 1 ? 'of hunger' : a > 58 ? 'of old age' : a < 3 ? 'very young' : pick(['of a fever', 'after a fall', 'in the cold', 'out in the wild'])); continue; }
    if (a < 14) continue;
    const o = pick(q); // someone they ran into
    if (o !== p && !o.gone && age(o) > 12) {
      const m = 1 - Math.abs(p.tr.bold - o.tr.bold) - Math.abs(p.tr.curious - o.tr.curious) * .5, d = (m * .5 + (p.tr.kind + o.tr.kind) * .55 - .42 + (p.f && p.f === o.f ? .15 : 0)) * 14 + (rnd() - .5) * 12;
      const was = opin(p, o.id); like(p, o, flt('opinion', d, { p, o })); like(o, p, flt('opinion', d * .8, { p: o, o: p }));
      if (was > -45 && opin(p, o.id) <= -45 && t.pop > 6 && has(.12)) log(1, 'life', `${p.n} and ${o.n} fell out over ${pick(['a fence', 'a goat', 'a borrowed axe', 'whose turn it was', 'a song', 'a bad haircut', 'a boat', 'some beetroot'])}.`, at(t, { ty: 'quarrel', P: [p.id, o.id] }));
      if (o.k < p.k && age(o) < 60 && has((.05 + p.tr.kind * .05) * [1, 1, 1, .7, .42, .3][o.k + 1])) o.k++;
      if (p.f && o.f !== p.f && has((o.f ? .012 : .085) * (.4 + o.tr.devout) * (opin(p, o.id) > 20 ? 1.8 : 1) * (t.hungry ? .6 : 1))) o.f = p.f;
    }
    if (p.f && has(.0028 * (1.25 - p.tr.devout))) p.f = 0;
    if (!p.sp && a >= 18 && a < 50) {
      let c = o; if (has(.1)) c = pick(q); if (has(.45)) { const near = nearby[t.id] || (nearby[t.id] = S.tl.filter(u => { if (u === t) return false; const r = S.rt[relKey(u.id, t.id)]; return r ? !r.ban : u.clan === t.clan; })); if (near.length) { const L = byTown[pick(near).id]; if (L) c = pick(L); } }
      const strict = x => x.f && S.faiths[x.f].te.includes('own');
      if (c !== p && !c.gone && !c.sp && c.s !== p.s && age(c) >= 18 && age(c) < 50 && Math.abs(age(c) - a) < 14 && !kin(p, c) && opin(p, c.id) > -20 && flt('marry', true, { p, c }) && !((strict(p) || strict(c)) && p.f !== c.f) && has(.4)) {
        p.sp = c.id; c.sp = p.id; hook('married', p, c); emit('wedding', { a: p.id, b: c.id }); like(p, c, 50); like(c, p, 50); life(p, `married ${c.n}`); life(c, `married ${p.n}`);
        if (c.town !== p.town) { const A = c.clan, B = p.clan; if (A !== B) { const r = rel(A, B); if (r) r.v = clamp(r.v + 9, -100, 100); log(1, 'life', `${p.n} of ${t.n} married ${c.n} of ${S.towns[c.town].n}, so the ${S.clans[B].n} and the ${S.clans[A].n} are family now.`, at(t, { ty: 'wedding', P: [p.id, c.id], T: [c.town], C: [A, B], by: known((S.rt[relKey(p.town, c.town)] || {}).e) })); } const ot = S.towns[c.town]; if (ot.pop < t.pop && ot.pop > 3) moveTo(p, ot); else moveTo(c, t); }
      }
    }
    if (p.s === 0 && p.sp && a < 43 && p.kids.length < 7) {
      const fa = idx.get(p.sp), room = t.cap ? clamp(1.25 - t.pop / t.cap, .04, 1) : 1;
      if (fa && has(flt('birth', .043 * room * (t.hungry ? .15 : 1) * (S.people.length < 40 ? 1.35 : 1) * (S.m - (p.lb || -99) < 14 ? 0 : 1), { p, t }))) {
        p.lb = S.m; const b = person({ mo: p, fa, clan: p.clan, town: p.town, f: has(.85) ? (has(.5) ? p.f : fa.f) || p.f : 0 }); b.h = p.h; p.kids.push(b.id); fa.kids.push(b.id); life(b, `born in ${t.n} to ${p.n} and ${fa.n}`); hook('born', b, p, fa); emit('birth', { id: b.id });
        if (!S.first.birth) { S.first.birth = year(); b.note = 'the first child born here'; log(3, 'life', `${p.n} and ${fa.n} had ${b.n}, the first child of the new world.`, at(t, { ty: 'birth', P: [b.id, p.id, fa.id] })); }
        if (p.kids.length === 5) for (const w of [p, fa]) if (w.g === 'family' && !w.gd) { w.gd = 1; life(w, 'got the big family they wanted'); }
      }
    }
    if (a >= 18 && !(p.hw > S.m) && (p.h < 0 || !S.bl[p.h] || S.bl[p.h].k !== 'house' || S.bl[p.h].ruin || S.bl[p.h].t !== t.id || (p.sp && S.bl[p.h].f !== p.id && S.bl[p.h].f !== p.sp)) && has(p.sp ? .25 : .05)) house(p);
    if (a > 16 && t.tool < 5 && p.k === t.tool && has(.0016 * (.3 + p.tr.curious * 1.4) * flt('discover', [30, 7, .16, .016, .008][t.tool], { p, t })) && (t.tool < 2 || S.first['t' + (t.tool + 1)])) { // work out the next kind of tool
      const nx = t.tool + 1, ok = canMake(t, nx); if (ok) learn(t, p, nx);
    }
    if (a > 16 && a < 60 && p.tr.curious > .45 && has(p.g === 'explore' ? .004 : .0011)) explore(p, t);
    if (!p.gd && a > 22 && has(.004)) goal(p, t);
  }
  if (mo % 3 === 0) { const live = {}; for (const p of S.people) if (!p.gone && p.h >= 0) { const b = S.bl[p.h]; if (!b || b.k !== 'house' || b.ruin) p.h = -1; else if (age(p) > 16) live[p.h] = p.id; } for (const i in S.bl) { const b = S.bl[i]; if (b.f && !idx.has(b.f)) { b.f = live[i] || 0; if (!b.f) b.e = S.m; } else if (b.f && idx.get(b.f).h !== +i) { b.f = live[i] || 0; if (!b.f) b.e = S.m; } } }
  S.people = S.people.filter(p => !p.gone);
  if (mo === 8) harvest(); if (mo === 0) yearly(); hook('month'); if (mo === 0) hook('year'); S.people = S.people.filter(p => !p.gone); S.m++; emit('month', S.m);
}
function goal(p, t) {
  if (p.g === 'ocean') { if (p.tr.bold + p.tr.curious > .7) { p.gd = 1; life(p, 'saw the ocean'); if (has(.25)) log(1, 'life', `${p.n} of ${t.n} walked to the sea and back. Said it was bigger than expected.`, at(t, { ty: 'goal', P: [p.id] })); if (p.tr.devout > .75) omen(t, 'sea', `${p.n} sat by the sea for ${say('sea', ['nine days', 'a whole winter', 'three days without speaking', 'a week in the rain'])}.`, undefined, 0, p); } }
  else if (p.g === 'craft') { heirloom(p, p.k); if (has(.4)) log(1, 'craft', `${p.n} of ${t.n} finished ${S.items[S.items.length - 1].name}.`, at(t, { ty: 'craft', P: [p.id] })); }
  else if (p.g === 'friends') { const v = p.op.filter((x, i) => i % 2 && x > 40).length; if (v > 5) { p.gd = 1; life(p, 'was liked by nearly everyone'); } }
  else if (p.g === 'house' && t.wood > 14 && p.h >= 0 && S.bl[p.h] && S.bl[p.h].z < 4) { S.bl[p.h].z++; t.wood -= 5; S.v++; if (S.bl[p.h].z === 4) { p.gd = 1; life(p, 'finished the biggest house on the street'); } }
}
function explore(p, t) {
  const R = 14 + t.tool * 5 + Math.min(20, (year() - t.y0) / 10), near = S.poi.filter(o => !o.by[p.clan] && dist(o, t) < R);
  const ruins = S.items.filter(i => !i.h && i.at && S.towns[i.at] && dist(S.towns[i.at], t) < R); if (ruins.length && has(.12)) { const i = pick(ruins); i.h = p.id; i.at = 0; i.l.push([year(), p.n]); life(p, `found ${i.name}`); log(year() - i.y > 120 && cool('dug', 45) ? 2 : 1, 'craft', `${p.n} dug up ${i.name}, lost since ${i.l[i.l.length - 2][0]}. ${i.by} made it ${yrs(year() - i.y)} ago.`, at(t, { ty: 'dug', P: [p.id] })); return; }
  if (!near.length) { if (has(.05)) { S.first.creep = S.first.creep || year(); log(1, 'wild', `${p.n} of ${t.n} met ${MOBS.creeper[0]} and ${MOBS.creeper[1]}.`, at(t, { ty: 'creeper', P: [p.id] })); omen(t, 'creeper', `Something green hissed at ${p.n} by the trees.`, undefined, 0, p); } return; }
  const o = pick(near), first = !Object.keys(o.by).length; o.by[p.clan] = year(); if (!p.note && first) p.note = `who found ${MOBS[o.k][0]}`; life(p, `found ${MOBS[o.k][0]}`); if (p.g === 'explore') p.gd = 1;
  const kind = !S.cd['poi' + o.k]; S.cd['poi' + o.k] = year(); log(first ? kind ? 3 : 2 : 1, 'wild', `${p.n} of ${t.n} ${kind ? `found ${MOBS[o.k][0]} and ${MOBS[o.k][1]}` : say(o.k, AGAIN[o.k])}.`, { x: o.x, z: o.y });
  if (o.k === 'portal') S.first.gate = S.first.gate || year(); if (o.k === 'wolves') for (const u of S.tl) if (u.clan === p.clan) u.pet = 1; if (o.k === 'villagers') { t.food += 6; t.iron += 4; }
  omen(t, { wolves: 'wolf', villagers: 'villager', portal: 'gate', mushroom: 'cow', temple: 'temple' }[o.k], `${p.n} went off into the wild and came home different.`, o.x + o.y * W, 0, p);
}

/* ---------- once a year ---------- */
function harvest() {
  for (const t of S.tl) {
    seedAt(t.u, S.m, 2); let lab = 0; for (const p of S.people) if (p.town === t.id && age(p) > 11 && age(p) < 70) lab += p.j ? .6 : 1; const land = t.fert * S.K * (1 + t.tool * .17); t.cap = Math.max(6, land * 1.02); // people this land can feed
    let w = .92 + rnd() * .3; if (S.dry && Math.hypot(S.dry.x - t.x, S.dry.y - t.y) < S.dry.r) w *= .45; if (t.bless) { w *= 1.6; t.bless = 0; }
    const rest = S.faithRest && S.faithRest[t.id] ? .95 : 1, crop = land * (1 - Math.exp(-lab * 2.3 / Math.max(1, land))) * w * rest * 1.25 * flt('crop', 1, { t }); t.food = Math.min(t.food + crop, t.pop * 1.9 + 6);
    if (w > 1.19 && has(.06)) omen(t, pick(['harvest', 'cow', 'tree']), `The harvest in ${t.n} was the best anyone could remember.`);
  }
  S.dry = null;
}
const WAN = [1, 72, 1.15]; // how many people the world tends towards while it is young
function yearly() {
  const Y = year(); census(); S.faithShare = {}; S.faithRest = {};
  const ft = {}; for (const f of Object.values(S.faiths)) f.c = 0; for (const p of S.people) if (p.f) { S.faiths[p.f].c++; const k = p.town + '|' + p.f; ft[k] = (ft[k] || 0) + 1; }
  const nl = Object.values(S.faiths).filter(f => f.c).length; for (const f of Object.values(S.faiths)) { if (f.c > f.max) f.max = f.c; if (!f.c && !f.end && f.y < Y) { f.end = Y; if (f.max > 8) log(2, 'faith', `The last believer in ${the(f.n)} is gone. It lasted ${yrs(Y - f.y)}.`, { ty: 'faithend', by: known(f.e) }); } if (f.c) f.end = 0; if (f.c > 28 && Y - f.y > 45 && nl < 9 && has(nl < 5 ? .02 : .008)) schism(f); }
  seedAt(11, S.m);
  // newcomers keep the start quick and stop the world going quiet
  const n = S.people.length, low = Y < 50 ? 24 + Y * WAN[0] : Math.min(420, WAN[1] + (Y - 50) * WAN[2]); if (n < 24 && Y < 60 ? has(.95) : n < 14 ? has(.8) : has(n < low * .6 ? .75 : n < low ? .4 : .02)) wanderers(n < 24 ? 2 + ri(2) : 1 + ri(3));
  const live = new Set(S.tl.map(t => t.clan)); if (Y > 18 && live.size < 6 && S.tl.length < 15 && has(live.size < 3 ? .085 : .014)) arrivals();
  for (const t of S.tl) t.pop = 0; for (const p of S.people) S.towns[p.town].pop++;
  for (const t of S.tl.slice()) {
    seedAt(t.u, S.m, 3); const c = S.clans[t.clan]; if (!t.pop) { t.pop = residents(t).length; if (!t.pop) { endTown(t, 'and went quiet'); continue; } }
    if (t.pop < 5 && Y - t.y0 > 15 && S.tl.length > 1 && has(.3)) { const near = S.tl.filter(u => u !== t).sort((a, b) => dist(a, t) - dist(b, t))[0]; for (const p of residents(t)) moveTo(p, near); endTown(t, `when its last families moved to ${near.n}`); continue; }
    // gather
    const had = { wood: t.wood, stone: t.stone, iron: t.iron, diamond: t.diamond }, lab = Math.min(t.pop, 60) * .2, m = 1 + t.tool * .35; t.wood = Math.min(90, t.wood + Math.min(lab, t.wt * .35 + .5) * m * (.8 + Math.min(.6, work(t, 'wood') * .25)) * flt('wood', 1, { t })); t.stone = Math.min(90, t.stone + (t.tool > 0 ? Math.min(lab * .6, t.st * .3) * m * (.8 + Math.min(.6, work(t, 'mine') * .25)) * flt('stone', 1, { t }) : 0)); if (t.tool >= 2) t.iron = Math.min(40, t.iron + flt('iron', Math.min(2, t.io * .3), { t })); if (t.tool >= 3) { t.iron = Math.max(0, t.iron - .15); t.diamond = Math.min(12, t.diamond + flt('diamond', t.di * .07, { t })); if (!t.di && t.diamond < .7 && has(.02)) { t.diamond += 1; log(1, 'wild', `Someone from ${t.n} came up out of a very deep hole with a handful of diamonds.`, at(t, { ty: 'gems' })); } }
    hook('gather', t, had);
    // claim land
    const want = Math.min(S.maxTiles, 26 + t.pop * 3.4), R = 5 + Math.sqrt(t.pop) * 1.45; for (let k = 0, got = 0; k < 90 && t.tiles < want && got < 12; k++) { const a = rnd() * 6.283, d = Math.sqrt(rnd()) * R, x = Math.round(t.x + Math.cos(a) * d), y = Math.round(t.y + Math.sin(a) * d); if (x < 0 || y < 0 || x >= W || y >= H) continue; const i = x + y * W; if (own[i] || ter.type[i] < 2) continue; if (at4(x, y).some(j => own[j] === t.id)) { own[i] = t.id; t.tiles++; got++; S.v2++; } }
    if (t.tiles > want * 1.5) for (let k = 0; k < 40; k++) { const x = clamp(t.x + ri(31) - 15, 0, W - 1), y = clamp(t.y + ri(31) - 15, 0, H - 1), i = x + y * W; if (own[i] === t.id && Math.hypot(x - t.x, y - t.y) > R && !S.bl[i]) { own[i] = 0; S.v2++; } }
    // build
    const mine = built(t).slice(), cnt = k => mine.filter(i => S.bl[i] && S.bl[i].k === k).length, put = (k, far, o) => { const i = spot(t, far); if (i < 0) return -1; build(i, { k, t: t.id, y: Y, ...(o || {}) }); return i; };
    const farms = cnt('farm'), wf = Math.ceil(t.pop / 4); if (farms < wf) { put('farm', 1); if (farms + 2 < wf) put('farm', 1); } else if (farms > wf + 4) { delete S.bl[mine.find(i => S.bl[i] && S.bl[i].k === 'farm')]; S.v++; }
    if (t.tool >= 2 && t.pop > 11 && !cnt('forge')) put('forge'); if (t.pop > 17 && !cnt('market') && Object.keys(S.rt).some(k => k.split('|').includes('' + t.id))) { put('market'); log(1, 'build', `${t.n} opened a market.`, at(t, { ty: 'market', by: because(t, 'road') })); }
    let top = 0, tn = 0; for (const f of Object.values(S.faiths)) { const k = ft[t.id + '|' + f.id] || 0; if (k > tn) { tn = k; top = f.id; } } t.f = tn > t.pop * .35 ? top : 0;
    if (t.f) { const f = S.faiths[t.f]; if (f.te.includes('share')) S.faithShare[t.id] = 1; if (f.te.includes('rest')) S.faithRest[t.id] = 1; const sh = mine.find(i => S.bl[i] && (S.bl[i].k === 'shrine' || S.bl[i].k === 'temple') && S.bl[i].f2 === t.f); if (!sh) { if (tn > 5 && t.wood > 6 && has(.3)) { t.wood -= 5; put('shrine', 0, { f2: t.f }); } } else if (S.bl[sh].k === 'shrine' && tn > 26 && t.stone > 24) { t.stone -= 20; S.bl[sh].k = 'temple'; S.bl[sh].y = Y; S.v++; log(cool('temple', 25) ? 2 : 1, 'faith', `${t.n} raised a temple to ${the(f.n)}.${say('temple', ['', ' It took three tries.', ' The roof leaks, but nobody mentions it.', ' You can see it from the road.'])}`, at(t, { ty: 'temple', by: known(f.e) })); } }
    if (t.pop > 40 && t.tool >= 3 && t.stone > 60 && !cnt('wonder') && Y - (S.lastW || 0) > 45 && has(.03)) { t.stone -= 50; S.lastW = Y; const nm = `the ${pick(['Great', 'Long', 'Leaning', 'Singing', 'Twin', 'Last'])} ${pick(['Tower', 'Lighthouse', 'Stair', 'Arch', 'Clock', 'Beacon'])} of ${t.n}`; put('wonder', 0, { nm }); log(3, 'build', `${t.n} finished ${nm.replace(/ of .*/, '')}. People walk for days to look at it.`, at(t, { ty: 'wonder', by: because(t, 'road', 'market') })); }
    for (const i of mine) { const b = S.bl[i]; if (b && b.k === 'house' && !b.f && b.e && S.m - b.e > 180 && has(.3)) { delete S.bl[i]; S.v++; } }
    // leave to start somewhere new
    const full = t.cap ? t.pop / t.cap : 0, lim = S.tl.length < 17; if (lim && t.pop > 24 && (full > .78 ? has(.13) : t.pop > 30 && has(.03))) { const i = findSite(t, 26); if (i >= 0) { const g = emigrants(t, 6 + ri(5)); if (g.length > 3 && g.length < t.pop * .6) { const deep = t.f && g[0].f && g[0].f !== t.f, sp = has(((S.tl.filter(u => u.clan === t.clan).length > 2 ? .6 : .22) + (deep ? .3 : 0)) * (live.size > 6 ? .15 : live.size > 4 ? .6 : 1)); settle(t, g, i, sp); } } }
    if (t.hungry > 4 && t.pop > 5) { const u = S.tl.filter(u => u !== t && u.food > u.pop && u.pop < (u.cap || 20)).sort((a, b) => dist(a, t) - dist(b, t))[0]; if (u) { const g = emigrants(t, 5); for (const p of g) moveTo(p, u); if (g.length) log(cool('left', 8) ? 2 : 1, 'hard', `${g.length === 1 ? '1 person' : g.length + ' people'} left hungry ${t.n} for ${u.n}.`, at(t, { ty: 'exodus', T: [u.id], P: g.map(p => p.id).slice(0, 8), by: because(t, 'hungry', 'drought'), w: `${t.hungry} months with empty stores` })); } }
    if (t.tool >= 1 && has(.0035)) { omen(t, 'lightning', `Lightning hit a house in ${t.n} and nobody was hurt.`); }
    if (t.pop > 26 && Y - (S.lastP || 0) > 25 && has(flt('disaster', .002, { kind: 'plague', t }))) { S.lastP = Y; plague(t); }
  }
  seedAt(12, S.m); leave(); for (const t of S.tl.slice()) if (t.pop) { seedAt(t.u, S.m, 4); govern(t); } seedAt(13, S.m); hold(); seedAt(14, S.m); skills(); breakthrough(); trade(); clans(); seedAt(15, S.m); happenings(); seedAt(16, S.m);
  seedAt(17, S.m); if (has(flt('disaster', .016, { kind: 'drought' })) && S.tl.length) { const t = pick(S.tl); S.dry = { x: t.x, y: t.y, r: 14 + ri(16) }; log(2, 'hard', `No rain around ${t.n}. ${say('dry', ['The fields are cracking.', 'The well is down to mud.', 'People have started being polite to clouds.', 'Even the cactus looks worried.'])}`, at(t, { ty: 'drought', T: S.tl.filter(u => dist(u, t) < S.dry.r).map(u => u.id) })); omen(t, 'drought', 'The rain stopped.'); }
  seedAt(18, S.m); if (has(flt('disaster', .007, { kind: 'star' })) && S.tl.length) { const t = pick(S.tl); log(2, 'wild', `A star fell near ${t.n} ${say('star', ['in broad daylight', 'and set fire to a hedge', 'and was still warm a week later', 'and missed the goats by a hand'])}.`, at(t, { ty: 'star' })); t.iron += 6; omen(t, 'star', 'A star fell out of the sky.'); }
  if (Y > 120 && S.tl.length && has(.004) && !Object.values(S.faiths).some(f => f.s === 'stranger')) omen(pick(S.tl), 'stranger', `An old song about ${S.found.join(' and ')} was sung again.`, S.home, 1);
  for (const c of Object.values(S.clans)) if (!c.end && has(.012)) { const o = c.lang.c.join(); c.lang = drift(c.lang); if (has(.25) && o !== c.lang.c.join()) log(1, 'clan', `Old folk complain that ${c.n} children don't talk properly any more.`, { ty: 'language', C: [c.id] }); }
  if (Y % 10 === 0) { const ids = Object.keys(S.dead); let k = ids.length - 2600, b = ids.filter(id => S.dead[id].bio).length - 260; for (const id of ids) if (b > 0 && +id > 2 && S.dead[id].bio) { delete S.dead[id].bio; b--; } for (const id of ids) { if (k <= 0) break; if (!S.dead[id].bio) { delete S.dead[id]; k--; } } }
  for (const [k, s] of [[50, 'Fifty'], [100, 'A hundred'], [200, 'Two hundred'], [300, 'Three hundred'], [400, 'Four hundred'], [500, 'Five hundred']]) if (S.people.length >= k && !S.first['p' + k]) { S.first['p' + k] = Y; log(k < 300 ? 3 : 2, 'life', `${s} people are alive at once for the first time.`); }
  if (Y % 10 === 0) snap();
}
function plague(t) {
  const hit = [t, ...S.tl.filter(u => u !== t && S.rt[relKey(u.id, t.id)] && has(.35))]; let k = 0; for (const u of hit) for (const p of residents(u)) if (has((age(p) > 55 || age(p) < 5 ? .26 : .1) * (work(u, 'heal') ? .6 : .85))) { die(p, 'of the sickness'); k++; }
  S.people = S.people.filter(p => !p.gone); if (k) { log(k > 7 ? 3 : 2, 'hard', `A sickness came to ${hit.map(u => u.n).slice(0, 3).join(', ')}${hit.length > 3 ? ' and beyond' : ''}. ${k} ${k === 1 ? 'person' : 'people'} died.`, at(t, { ty: 'plague', T: hit.map(u => u.id), by: known(...hit.slice(1).map(u => S.rt[relKey(u.id, t.id)].e)), w: `${hit.length} ${hit.length === 1 ? 'town' : 'towns joined by trade'}` })); omen(t, 'plague', 'The sickness passed.'); }
}
function trade() {
  for (let a = 0; a < S.tl.length; a++) for (let b = a + 1; b < S.tl.length; b++) {
    seedAt(S.tl[a].u, S.tl[b].u, S.m); const A = S.tl[a], B = S.tl[b], d = dist(A, B), k = relKey(A.id, B.id); if (d > 17 + Math.max(A.tool, B.tool) * 6 || A.pop < 6 || B.pop < 6) continue;
    if (A.clan !== B.clan && !rel(A.clan, B.clan)) { S.rel[relKey(A.clan, B.clan)] = { v: ri(30) - 8, y: year() }; log(cool('meet1', 1e6) ? 3 : cool('meet', 12) ? 2 : 1, 'clan', `The ${S.clans[A.clan].n} and the ${S.clans[B.clan].n} met for the first time, near ${A.n}. ${say('meet', ['Both sides brought bread.', 'Nobody could understand anybody.', 'There was a lot of pointing.', 'It went better than expected.', 'Each thought the other dressed oddly.', 'They swapped hats.', 'Everyone was very careful about the word for goat.'])}`, at(A)); }
    const r = A.clan === B.clan ? { v: 60 } : rel(A.clan, B.clan), R = S.rt[k]; if (r.ban) { if (R) R.ban = 1; continue; } if (R) R.ban = 0;
    let v = 0; const need = { wood: 14, stone: 12, iron: 5, diamond: 1.2 };
    for (const g of GOODS) for (const [u, w] of [[A, B], [B, A]]) if (u[g] > need[g] * 1.5 && w[g] < need[g]) { const q = Math.min(u[g] - need[g], need[g] - w[g]) * .5; u[g] -= q; w[g] += q; v += 1; const pay = Math.min(q * .3, w.food * .05); w.food -= pay; u.food += pay; if (!R || !R.g || R.g !== g) { if (S.rt[k]) S.rt[k].g = g; } }
    for (const [u, w] of [[A, B], [B, A]]) { if (u.food > u.pop * 1.2 && w.food < w.pop * .4) { const q = Math.min(u.food - u.pop, w.pop * .5); u.food -= q; w.food += q; v += 2; } if (u.tool > w.tool && r.v > 5 && has(.035)) { const p = pick(residents(w).filter(p => age(p) > 15 && age(p) < 60)); if (p) learn(w, p, w.tool + 1, `${w.n} learned ${TOOLS[w.tool + 1]} tools from ${u.n}.`); } }
    if (v || R) { const q = R || (S.rt[k] = { v: 0, y: year() }); q.v = Math.min(60, q.v + v - .12); if (v && (work(A, 'trade') || work(B, 'trade'))) { if (A.clan !== B.clan) r.v = Math.min(100, r.v + .35); q.v += .3; } if (r !== undefined && A.clan !== B.clan) r.v = clamp(r.v + Math.min(1.6, v * .5), -100, 100); if (q.v > 9 && !q.rd && Object.keys(S.rt).filter(x => S.rt[x].rd && x.split('|').some(z => +z === A.id || +z === B.id)).length < 5) { q.rd = 1; const len = road(A, B); if (len) q.p = len; if (len) q.e = log(cool('road1', 1e6) ? 3 : cool('road', 22) ? 2 : 1, 'trade', `A road now joins ${A.n} and ${B.n}${q.g ? `, worn in by carts full of ${q.g === 'diamond' ? 'diamonds' : q.g}` : ''}.`, at(A, { ty: 'road', T: [B.id], by: because(A, 'market', 'wedding', 'unban') })).id; else { q.sea = 1; q.e = log(cool('boat', 22) ? 2 : 1, 'trade', `Boats now run between ${A.n} and ${B.n}.`, at(A, { ty: 'road', T: [B.id], by: because(r, 'unban') })).id; } } if (q.v < 0) delete S.rt[k]; }
  }
  const fa = {}; for (const p of S.people) if (p.f && has(.004)) { const t = S.towns[p.town], n = S.tl.filter(u => S.rt[relKey(u.id, t.id)] && !S.rt[relKey(u.id, t.id)].ban); if (n.length) { const c = residents(pick(n)).filter(q => !q.f || has(.2)); if (c.length) pick(c).f = p.f; } }
}
function clans() {
  const live = [...new Set(S.tl.map(t => t.clan))], touch = new Set(), big = {};
  for (let i = 0; i < N; i++) if (own[i]) { const a = S.towns[own[i]].clan; if (i % W < W - 1 && own[i + 1]) { const b = S.towns[own[i + 1]].clan; if (a !== b) touch.add(relKey(a, b)); } if (i < N - W && own[i + W]) { const b = S.towns[own[i + W]].clan; if (a !== b) touch.add(relKey(a, b)); } }
  for (const c of live) { const n = {}; for (const t of S.tl) if (t.clan === c && t.f) n[t.f] = (n[t.f] || 0) + t.pop; big[c] = +Object.keys(n).sort((a, b) => n[b] - n[a])[0] || 0; }
  for (const k in S.rel) {
    seedAt(S.rel[k].y, ...k.split('|').map(Number), S.m); const [a, b] = k.split('|').map(Number), r = S.rel[k], A = S.clans[a], B = S.clans[b]; if (A.end || B.end) { delete S.rel[k]; continue; }
    r.v = clamp(r.v * .965 + (rnd() - .5) * 17 - (touch.has(k) ? 1.3 : 0) + (big[a] && big[a] === big[b] ? .7 : big[a] && big[b] ? -.55 : 0) + .1 + flt('relation', 0, { A, B, r }), -100, 100);
    if (!r.ban && r.v < -42) { r.ban = 1; log(cool('ban', 14) ? 2 : 1, 'clan', `The ${A.n} and the ${B.n} are not speaking. ${say('ban', ['All trade between them has stopped.', 'It started with a goat.', 'Nobody will say why.', 'The carts have turned back.', 'Both of them say the other one started it.'])}`, { ty: 'ban', C: [a, b], T: S.tl.filter(t => t.clan === a || t.clan === b).map(t => t.id), by: because(r, 'fight', 'secede', 'split', 'cooled'), w: `relations at ${Math.round(r.v)}, on a scale from -100 to 100` }); } else if (r.ban && r.v > -22) { r.ban = 0; log(cool('unban', 14) ? 2 : 1, 'clan', `The ${A.n} and the ${B.n} are trading again.`, { ty: 'unban', C: [a, b], by: because(r, 'ban', 'wedding', 'reconcile') }); }
    if (!r.ally && r.v > 58 && ![a, b].some(z => Object.keys(S.rel).filter(q => S.rel[q].ally && q.split('|').includes('' + z)).length > 1)) { r.ally = 1; const again = r.sworn; r.sworn = 1; log(again ? 1 : cool('ally', 45) ? 3 : cool('ally2', 12) ? 2 : 1, 'clan', again ? `The ${A.n} and the ${B.n} have made up again.` : `The ${A.n} and the ${B.n} swore friendship${say('ally', ['', ' and planted a tree on it', '. There was cake', ', and swapped their second best bells', ' after a very long dinner'])}.`, { ty: 'ally', C: [a, b], by: because(r, 'wedding', 'unban', 'reconcile') }); } else if (r.ally && r.v < 12) { r.ally = 0; log(cool('cooled', 20) ? 2 : 1, 'clan', `The friendship between the ${A.n} and the ${B.n} has cooled.`, { ty: 'cooled', C: [a, b], by: because(r, 'ally') }); }
    if (S.fight && r.v < -46 && touch.has(k) && year() - (r.w || -99) > 35 && year() - (S.cd.fight || -99) > 40 && has(flt('disaster', .08, { kind: 'fight' }))) { S.cd.fight = year(); skirmish(A, B, r); }
    const pa = S.tl.filter(t => t.clan === a), pb = S.tl.filter(t => t.clan === b); if (r.ally && r.v > 66 && pa.length && pb.length && Math.min(pa.length, pb.length) < 2 && has(.012)) { const [w, l] = pa.length >= pb.length ? [A, B] : [B, A]; for (const t of S.tl) if (t.clan === l.id) t.clan = w.id; for (const p of S.people) if (p.clan === l.id) p.clan = w.id; log(3, 'clan', `${say('join', ['After a big wedding', 'After years of sharing a well', 'After one good dinner too many'])}, the ${l.n} joined the ${w.n}. ${say('join2', ['No one was forced.', 'The flag took longer to agree than the rest of it.', 'Half of them were cousins by then anyway.'])}`, { ty: 'merge', C: [a, b], by: because(r, 'ally', 'wedding') }); endClan(l); S.v2++; }
  }
}
function skirmish(A, B, r) {
  const pw = c => S.people.filter(p => p.clan === c.id && age(p) > 16 && age(p) < 50).length * (1 + Math.max(0, ...S.tl.filter(t => t.clan === c.id).map(t => t.tool)) * .2) * (.6 + rnd() * .8); const [w, l] = pw(A) > pw(B) ? [A, B] : [B, A]; let k = 0;
  for (const [c, n] of [[l, 1 + ri(3)], [w, ri(3)]]) { const m = S.people.filter(p => p.clan === c.id && age(p) > 17 && age(p) < 50 && !p.gone).sort((a, b) => b.tr.bold - a.tr.bold).slice(0, 12); for (let i = 0; i < n && m.length > 5; i++) { const p = m.splice(ri(m.length), 1)[0]; die(p, 'in the fighting'); k++; } } S.people = S.people.filter(p => !p.gone);
  const low = r.v; r.w = year(); r.v = -30; r.ban = 1; let moved = 0; for (let i = 0; i < N; i++) if (own[i] && S.towns[own[i]].clan === l.id && !S.bl[i]) { const j = at4(i % W, i / W | 0).find(j => own[j] && S.towns[own[j]].clan === w.id); if (j !== undefined && has(.5)) { own[i] = own[j]; moved++; } } S.v2++;
  log(3, 'clan', `The ${A.n} and the ${B.n} came to blows over their border. ${k ? `${k === 1 ? 'One person' : k + ' people'} died` : 'Nobody died'} and the ${w.n} moved the line. ${say('fight', ['Everyone agreed not to do it again.', 'Nobody has sung about it.', 'It was over by lunch, and nobody felt better.', 'Both sides went home quieter than they came.'])}`, { ty: 'fight', C: [A.id, B.id], T: S.tl.filter(t => t.clan === A.id || t.clan === B.id).map(t => t.id), by: because(r, 'ban', 'secede', 'split', 'fight'), w: `relations had fallen to ${Math.round(low)}` });
  hook('fight', { A, B, win: w, lose: l, dead: k });
}
function wanderers(n, to) {
  const T = S.tl.slice().sort((a, b) => a.pop / (a.cap || 20) - b.pop / (b.cap || 20)); if (!T.length) { arrivals(); return; } const t = to || (has(.5) ? T[0] : pick(T)), ns = []; for (let i = 0; i < n; i++) { const l = newLang(), p = person({ clan: t.clan, town: t.id, age: 17 + ri(14), n: pname(l), s: i % 2 ? 1 : ri(2), k: has(.5) ? Math.min(1, t.tool + 1) : t.tool }); life(p, `walked into ${t.n} from somewhere else`); ns.push(p.n); t.pop++; t.food += 1.4; if (p.k > t.tool) learn(t, p, p.k); }
  log(1, 'life', `${ns.length > 1 ? ns.slice(0, -1).join(', ') + ' and ' + ns[ns.length - 1] : ns[0]} turned up at ${t.n} and stayed.`, at(t, { ty: 'arrive', P: S.people.slice(-n).map(q => q.id) }));
}
function arrivals(i) { if (i === undefined) i = findSite(); if (i < 0) return; const c = newClan(newLang()), t = newTown(i, c.id), n = 7 + ri(4); t.food = n * 2.2; let f; for (let j = 0; j < n; j++) { const p = person({ clan: c.id, town: t.id, age: 18 + ri(16), s: j % 2, k: 1 }); life(p, 'came with the boats'); f = f || p; } t.tool = 1; t.pop = n; c.lead = f.id; f.note = `who led the ${c.n} here`; log(3, 'clan', say('land', [`Strangers landed. ${f.n} and ${others(n - 1)}, the ${c.n}, settled at ${t.n}.`, `Boats came in out of the fog. The ${c.n} got out, ${n} of them, and ${f.n} picked a spot to call ${t.n}.`, `The ${c.n} arrived by sea with ${n} people and a lot of chickens. They have built ${t.n} and seem to be staying.`, `Smoke was seen where nobody lived. It was the ${c.n}, ${n} strangers led by ${f.n}, and the place is called ${t.n} now.`]), at(t, { ty: 'landed', P: [f.id], C: [c.id] })); return t; }

function leave() { // now and then a whole town packs up, household by household, and the land goes back to grass
  if (S.tl.length < 8 || year() - (S.cd.leave || 0) < 60 || !has(.02)) return; const T = S.tl.filter(t => year() - t.y0 > 60 && t.y0 > 1 && S.tl.some(u => u !== t && u.clan === t.clan)).sort((a, b) => a.pop - b.pop); if (!T.length) return;
  const t = T[ri(Math.min(4, T.length))], near = S.tl.filter(u => u !== t).sort((a, b) => dist(a, t) - dist(b, t)).slice(0, 4), done = new Set(); S.cd.leave = year();
  for (const p of residents(t)) if (age(p) >= 16 && !done.has(p.id)) { const u = pick(near), sp = idx.get(p.sp); moveTo(p, u); done.add(p.id); if (sp) { if (sp.town !== u.id) moveTo(sp, u); done.add(sp.id); } }
  for (const p of residents(t)) moveTo(p, near[0]);
  endTown(t, say('leave', [because(t, 60, 'veinend').length ? 'after the mine ran dry' : 'after the well went bad', 'after three bad winters in a row', 'when the river changed its mind about where to be', 'because of a noise under the ground', 'one family at a time']));
}

/* ---------- odd things that happen ---------- */
// Things the world only works out once. [key, tool level needed, years before it can happen, text]
const MILES = [
  ['bread', 0, 6, (p, t) => `${p.n} of ${t.n} left some wheat paste by the fire and invented bread. Mornings have improved.`],
  ['bed', 1, 12, (p, t) => `${p.n} of ${t.n} put wool on some planks and invented the bed. Nobody got up until noon.`],
  ['write', 1, 45, (p, t) => `${p.n} of ${t.n} began writing things down. The first thing written was a list of who owes them eggs.`],
  ['sail', 2, 60, (p, t) => `${p.n} of ${t.n} put a bedsheet on a boat and got home before dinner. Everyone wants a sail now.`],
  ['bell', 2, 80, (p, t) => `${t.n} hung up the first bell. ${p.n} rings it at noon, or thereabouts.`],
  ['rail', 3, 110, (p, t) => `${p.n} of ${t.n} laid two iron bars on the ground and rode a cart down them, screaming. It is called a railway.`],
  ['glass', 2, 95, (p, t) => `${p.n} of ${t.n} melted sand and got a window. Two birds have already found it.`],
  ['school', 3, 150, (p, t) => `${p.n} opened a school in ${t.n}. The children have asked for it to be closed.`],
  ['enchant', 4, 190, (p, t) => `${p.n} of ${t.n} taught a pickaxe to glow. The letters on it mean nothing to anyone.`],
  ['potion', 4, 230, (p, t) => `${p.n} of ${t.n} brewed something pink, drank it, and could not be seen until Thursday.`],
  ['redstone', 3, 260, (p, t) => `${p.n} of ${t.n} built a door that opens by itself. It also closes by itself, which was the problem.`],
  ['clock', 4, 300, (p, t) => `${p.n} of ${t.n} built a clock. People there are now late, which was not possible before.`],
  ['beacon', 5, 330, (p, t) => `${t.n} lit a beacon that goes all the way up. ${p.n} says it is for finding the way home.`],
  ['wings', 5, 370, (p, t) => `${p.n} of ${t.n} jumped off the roof with a pair of grey wings and did not come down for an hour.`],
  ['dragon', 5, 410, (p, t) => `${p.n} of ${t.n} went through the last gate and came back with a very large egg. Nobody has asked what laid it.`]];
// Things that can happen again. Each returns the line to log, or nothing if it doesn't fit just now.
const ODD = {
  feast: (t, p) => { if (t.food < t.pop * 1.1) return; t.food -= t.pop * .2; return [`${t.n} held a feast that went on for three days. Nobody can agree who paid for it.`, `${t.n} held a feast. ${p.n} made a speech, and then made it again.`]; },
  pumpkin: (t, p) => [`${p.n} of ${t.n} grew a pumpkin too big to fit through the door. They have moved the door.`, `${p.n} of ${t.n} grew a beetroot shaped like ${pick(['a duck', 'a boot', 'somebody everyone knows'])}. People came from two towns away.`],
  game: (t, p) => [`${p.n} of ${t.n} invented a game with a ball and no rules. It has been going since spring.`, `${t.n} played its neighbours at throwing snowballs. ${p.n} is not allowed to be in charge next year.`],
  law: (t, p) => [`${t.n} agreed on a new law: ${pick(['no shouting after dark', 'goats must be tied up', 'whoever breaks a fence mends it', 'no digging under other people\'s houses', 'everyone gets a turn with the good boat', 'no bells before breakfast'])}. ${p.n} had it carved on a rock.`],
  storm: (t, p) => { t.wood = Math.max(0, t.wood - 12); return [`A storm took the roofs off half of ${t.n}. ${p.n}'s turned up in the next valley.`, `It rained on ${t.n} for forty days. The cellars have fish in them.`]; },
  fire: (t, p) => { const h = built(t).filter(i => S.bl[i] && S.bl[i].k === 'house'); if (h.length < 5) return; const i = pick(h); delete S.bl[i]; for (const q of S.people) if (q.h === i) q.h = -1; S.v++; return [`A house in ${t.n} burned down. Everyone got out, and ${p.n} has some explaining to do about a lantern.`, `Fire took a house in ${t.n}. The whole town passed buckets, and it will be rebuilt further from the forge.`]; },
  lost: t => { const c = residents(t).filter(q => age(q) >= 5 && age(q) < 12); if (!c.length) return; const k = pick(c), a = Math.floor(age(k)); life(k, 'got lost for four days and came back'); return [`${k.n}, aged ${a}, wandered off from ${t.n} and was gone for four days. They came back with a cat.`, `Everyone in ${t.n} spent two nights looking for ${k.n}, aged ${a}, who was asleep in a hay cart.`]; },
  trader: (t, p) => { t.food += 3; return [`A stranger in a blue robe came through ${t.n} with two llamas, sold ${p.n} a cactus and left.`, `A trader came to ${t.n} with two llamas. ${p.n} bought one bucket of fish and has regretted it since.`]; },
  feud: t => { for (const p of residents(t)) for (let i = 0; i < p.op.length; i += 2) if (p.op[i + 1] < -70) { const q = idx.get(p.op[i]); if (q && !q.gone && q.town === t.id && q.sp !== p.id && age(q) > 25 && age(p) > 25) return [`${p.n} and ${q.n} have divided ${t.n} down the middle over ${pick(['a gate', 'a missing hen', 'the height of a hedge', 'something said at a wedding'])}. There are two bakeries now.`, `${t.n} has given up seating ${p.n} anywhere near ${q.n}.`]; } },
  oldest: () => { const p = S.people.filter(q => !q.gone && age(q) >= 88).sort((a, b) => a.b - b.b)[0]; if (!p) return; const u = S.towns[p.town], o = S.tl.filter(q => q !== u); life(p, 'became the oldest person anyone knew'); return [`${p.n} of ${u.n} is ${Math.floor(age(p))}, the oldest person alive. ${o.length ? `They put it down to never visiting ${pick(o).n}.` : 'They put it down to beetroot.'}`, `${p.n} of ${u.n} turned ${Math.floor(age(p))} and was given a chair. They wanted a goat.`]; },
  cave: (t, p) => { t.stone = Math.min(90, t.stone + 20); t.iron += 3; return [`${p.n} found a cave under ${t.n} that goes down further than any rope they own.`, `A cow fell through the ground near ${t.n}. ${p.n} went in after it and found a cave full of iron.`]; },
  gems: (t, p) => { if (t.tool < 3) return; t.diamond = Math.min(12, t.diamond + 2); return [`${p.n} followed a crack in the rock below ${t.n} and came up with a pocketful of diamonds.`, `${p.n} of ${t.n} dug straight down, which everyone says not to do, and landed on diamonds.`]; },
  horse: (t, p) => [`${p.n} of ${t.n} learned to ride a horse. The horse was the last to agree.`, `${t.n} held a horse race. It was won by a pig with ${p.n} on it.`],
  cat: (t, p) => [`A cat moved into ${t.n}. By spring there were eleven.`, `${p.n} of ${t.n} taught a parrot to say one word. The word has been discussed at length.`],
  night: (t, p) => [`Something groaned outside ${t.n} all night. In the morning there were footprints and nobody missing.`, `Rattling was heard outside ${t.n} after dark. ${p.n} found arrows in the shutters and has put up more torches.`],
  boom: (t, p) => [`Something green got as far as the middle of ${t.n}. There is a pond there now.`, `Something hissed behind ${p.n} in ${t.n}. ${p.n} is fine. The shed is not.`],
  tall: (t, p) => [`A tall thin figure stood outside ${t.n}, picked up one block of dirt and left. ${p.n} would like it back.`, `A tall thin figure was seen near ${t.n}. ${p.n} looked it in the eye, and advises against it.`],
  map: (t, p) => [`${p.n} drew a map of everything the ${S.clans[t.clan].n} know about. ${t.n} is very large on it.`],
  book: (t, p) => { if (!S.mile.write) return; life(p, `wrote the history of ${t.n}`); return [`${p.n} finished writing the history of ${t.n}. Most of it is about a flood and somebody's goat.`, `${p.n} of ${t.n} wrote a book about ${S.found[0]} and ${S.found[1]}. Hardly any of it is true, and everyone has read it.`]; },
  voyage: (t, p) => { life(p, 'sailed off the edge of the map and came back'); return [`${p.n} of ${t.n} sailed out to see where the sea stops. They came back two years later and said it doesn't.`, `${p.n} of ${t.n} was given up for lost at sea, and walked in halfway through the funeral.`]; },
  song: (t, p) => [`${p.n} made up a tune on a hollow log. Nobody in ${t.n} can get rid of it.`, `${t.n} has a song about ${p.n} now. ${p.n} has asked them to stop.`],
  speak: t => { const l = idx.get(S.clans[t.clan].lead); if (!l || l.gone) return; return [`The ${S.clans[t.clan].n} argued for a week about who should speak for them. ${l.n} won by being the only one still awake.`]; },
  fish: (t, p) => { t.food += t.pop * .2; return [`${p.n} of ${t.n} caught a fish as long as a boat. It fed everyone for a week, and the story has fed them since.`]; },
  snow: t => [`Snow buried ${t.n} up to the windowsills. People dug tunnels between the houses, and have kept a few.`, `The winter in ${t.n} was so long that they named it.`],
  bees: (t, p) => { t.food += 2; return [`${p.n} of ${t.n} made friends with some bees. There is honey now, and a certain amount of running.`]; },
  statue: t => { const c = S.clans[t.clan], n = t.clan === 1 ? pick(S.found) : c.n; return year() < 90 || t.stone < 20 ? undefined : (t.stone -= 15, [t.clan === 1 ? `${t.n} put up a statue of ${n}, one of the first two. Nobody alive knows what they looked like, so it has a hat.` : `${t.n} put up a statue in honour of the ${n}. It is pointing at something, and nobody is sure what.`]); },
  fair: t => { const k = Object.keys(S.rel).filter(k => S.rel[k].v > 15 && !S.rel[k].ban && k.split('|').includes('' + t.clan) && k.split('|').every(c => !S.clans[c].end)); if (!k.length) return; const r = pick(k), [a, b] = r.split('|'); S.rel[r].v = Math.min(100, S.rel[r].v + 8); return [`The ${S.clans[a].n} and the ${S.clans[b].n} held a fair near ${t.n}. Several marriages and one broken arm came of it.`, `The ${S.clans[a].n} and the ${S.clans[b].n} built a bridge together near ${t.n}. It nearly meets in the middle.`]; },
  ghost: t => { const o = Object.values(S.towns).filter(q => q.end && year() - q.end > 15 && dist(q, t) < 40); if (!o.length) return; return [`Children from ${t.n} say there is a light on in ${pick(o).n}, where nobody has lived for years.`, `People from ${t.n} went to look at the ruins of ${pick(o).n} and came back with a door.`]; },
  sheep: (t, p) => [`Every sheep in ${t.n} turned up blue one morning. ${p.n} has blue hands and no comment.`, `${p.n} of ${t.n} counted the sheep, fell asleep, and lost forty of them.`] };
function happenings() { // the longer nothing has happened, the likelier something odd is
  const Y = year(), T = S.tl.filter(t => t.pop > 7); if (!T.length) return; const adult = t => { const r = residents(t).filter(p => age(p) >= 18 && age(p) < 75); return r.length ? pick(r) : null; };
  const m = MILES.find(m => !S.mile[m[0]] && Y >= m[2] && T.some(t => t.tool >= m[1])); if (m && has(.07)) { const t = pick(T.filter(t => t.tool >= m[1])), p = adult(t); if (p) { S.mile[m[0]] = Y; p.note = p.note || `who gave the world ${{ bread: 'bread', bed: 'the bed', write: 'writing', sail: 'the sail', bell: 'the bell', rail: 'the railway', glass: 'windows', school: 'school', enchant: 'glowing pickaxes', potion: 'potions', redstone: 'the automatic door', clock: 'the clock', beacon: 'the beacon', wings: 'wings', dragon: 'a dragon egg' }[m[0]]}`; life(p, p.note.replace(/^who /, '')); log(3, 'craft', m[3](p, t), at(t)); return; } }
  const quiet = Y - S.big; if (Y < 5 || !has(quiet > 3 ? (quiet - 2) * .13 : .05)) return;
  const old = Object.keys(ODD).filter(k => !(Y - S.cd['odd' + k] < 70)); for (let n = 0; n < 6 && old.length; n++) { const k = old.splice(ri(old.length), 1)[0], t = pick(T), p = adult(t); if (!p) continue; const L = ODD[k](t, p); if (!L) continue; S.cd['odd' + k] = Y; log(2, { storm: 'hard', fire: 'hard', cave: 'wild', night: 'wild', boom: 'wild', tall: 'wild', gems: 'wild', fair: 'clan', speak: 'clan', law: 'town', ghost: 'town', statue: 'build' }[k] || 'life', say('odd' + k, L), at(t)); return; }
}

/* ---------- jobs, leaders, votes and loyalty ----------
   Rules of thumb come from research on small societies: no single ladder of governments, any kind can turn into any other,
   leaders last as long as people put up with them, and the bigger and more spread out a clan is, the harder it is to hold. */
const JOBS = { // t: trait that suits it, w: pay
  wood: { n: 'woodcutter', t: 'bold', w: 1.1 }, mine: { n: 'miner', t: 'bold', w: 1.3 }, smith: { n: 'smith', t: 'curious', w: 1.8 }, build: { n: 'builder', t: 'bold', w: 1.4 },
  heal: { n: 'healer', t: 'kind', w: 1.4 }, trade: { n: 'trader', t: 'curious', w: 2 }, priest: { n: 'priest', t: 'devout', w: 1.4 }, teach: { n: 'teacher', t: 'kind', w: 1.3 }, guard: { n: 'guard', t: 'bold', w: 1.2 } };
const GOV = {
  none: ['nobody in charge', 'talk it over until someone gets hungry', 'adviser'], big: ['whoever people listen to', 'follow whoever gives the most away', 'headman'],
  elders: ['a council of elders', 'leave it to the oldest heads', 'elder'], vote: ['elections', 'vote every five years', 'mayor'], heir: ['a ruling family', 'let one family run things', 'chief'] };
const lead = t => idx.get(t.ld), title = t => t.gov === 'heir' ? 'Chief ' : t.gov === 'vote' ? 'Mayor ' : t.gov === 'elders' ? 'Elder ' : '';
const heads = L => L.filter(p => p.s === 1 && p.sp || !p.sp); // roughly one per household
function gini(L) { const a = L.map(p => p.w || 0).sort((x, y) => x - y), n = a.length; let s = 0, c = 0; for (let i = 0; i < n; i++) { s += a[i]; c += (i + 1) * a[i]; } return n > 3 && s > 0 ? clamp(2 * c / (n * s) - (n + 1) / n, 0, 1) : 0; }
const related = (a, b) => a.id === b.id || a.sp === b.id || kin(a, b);
const work = (t, k) => t.wk && t.wk[k] || 0; // total skill of the people doing a job, read by the rest of the simulation

function slots(t) { // which jobs a town of this size can carry
  const n = t.pop, o = {}; if (n >= 8) o.wood = Math.ceil(n / 24); if (n >= 12 && t.tool > 0 && t.st > 0) o.mine = Math.ceil(n / 28);
  if (n >= 18 && t.tool >= 2) o.smith = n >= 55 ? 2 : 1; if (n >= 20) { o.heal = 1; o.build = 1; } if (n >= 26 && t.f) o.priest = 1;
  if (n >= 30 && Object.keys(S.rt).some(k => k.split('|').includes('' + t.id))) o.trade = n >= 55 ? 2 : 1; if (n >= 38) o.teach = 1; if (n >= 45) o.guard = 1; return o;
}
function suits(p, k, t, l) { const j = JOBS[k]; return p.tr[j.t] + (p.sk || 0) * (p.lj === k ? 1.1 : .25) + (k === 'smith' ? p.k * .22 : 0) + (k === 'priest' ? (p.f === t.f ? .6 : -2) : 0) + (l ? opin(l, p.id) / 170 + (related(l, p) ? { heir: .75, big: .45, elders: .25, vote: .12, none: 0 }[t.gov] : 0) : 0) + flt('hire', 0, { p, k, t, l }) + rnd() * .35; }
function sack(p, t, why) { life(p, `lost the job of ${JOBS[p.j].n}${why ? ' ' + why : ''}`); p.lj = p.j; p.j = ''; const l = lead(t); if (l && l !== p) like(p, l, -45); }
function employ(t, L) {
  const l = lead(t), want = slots(t), have = {}; t.wk = {};
  for (const p of L) if (p.j) {
    const a = age(p); if (!want[p.j] || a > 68 || (have[p.j] || 0) >= want[p.j]) { p.lj = p.j; p.j = ''; continue; }
    if (l && l !== p && p.jy > 1) { // reasons to let someone go
      const o = opin(l, p.id), bad = p.sk < .42 && p.jy > 3; if ((o < -26 && has(.45)) || (bad && has(.25))) { const k = p.j, fair = bad; sack(p, t, fair ? 'for being no good at it' : `after falling out with ${l.n}`); if (!fair) t.ap -= 3; if (cool('sack' + t.id, 12)) log(cool('sack', 18) ? 2 : 1, 'job', `${title(t)}${l.n} of ${t.n} sacked ${p.n} as ${JOBS[k].n}. ${fair ? say('bad', ['Nobody argued.', 'The work speaks for itself, mostly by falling over.', 'It had been a long three years.', `${p.n} says the tools were wrong.`]) : say('unfair', ['It was not about the work.', 'Half the town took sides.', `${p.n} has started telling everyone why.`, 'They had not spoken since the spring.'])}`, at(t, { ty: 'sacked', P: [p.id, l.id], by: because(t, 'quarrel', 'leader'), w: fair ? `skill of ${Math.round(p.sk * 10)} out of 10` : `${l.n}'s opinion of ${p.n} was ${Math.round(o)}` })); continue; }
    }
    have[p.j] = (have[p.j] || 0) + 1; p.jy++; p.sk = Math.min(1, p.sk + .05 + p.tr[JOBS[p.j].t] * .05);
  }
  let free = null; for (const k in want) for (let n = have[k] || 0; n < want[k]; n++) {
    free = free || L.filter(p => !p.j && p !== l && age(p) >= 16 && age(p) < 58); if (free.length < 3) break; let b = null, bs = -9; for (const p of free) { const s = suits(p, k, t, l); if (s > bs) { bs = s; b = p; } }
    if (!b) break; if (b.lj !== k) b.sk = .15 + b.tr[JOBS[k].t] * .25; b.j = k; b.jy = 0; b.boss = l ? l.id : 0; free = free.filter(p => p !== b); life(b, `became ${/^[aeiou]/.test(JOBS[k].n) ? 'an' : 'a'} ${JOBS[k].n} in ${t.n}`); if (l) like(b, l, 14);
    if (l && l !== b && related(l, b) && b.sk < .32 && has(.5)) { t.ap -= 4; if (JOBS[k].w > 1.25 && cool('kin', 22)) log(1, 'job', `${title(t)}${l.n} of ${t.n} gave a relative, ${b.n}, the job of ${JOBS[k].n}. ${say('kin', ['It has been noticed.', 'There were better people. They were not invited.', 'The interview was held at dinner.'])}`, at(t, { ty: 'nepotism', P: [l.id, b.id], by: because(t, 'leader') })); }
  }
  for (const p of L) if (p.j) t.wk[p.j] = (t.wk[p.j] || 0) + .5 + p.sk * .8;
}
const liked = (p, L) => { let s = 0; for (const q of L) s += opin(q, p.id); return s / Math.max(6, L.length); };
function install(t, p, how) {
  const old = lead(t); if (p.j) { p.lj = p.j; p.j = ''; } t.ld = p.id; t.ly = year(); t.ap = 55 + p.tr.kind * 14; const fam = old && related(old, p) ? 1 : 0; t.run = fam || p.id === t.lastld ? (t.run || 0) + 1 : 1; t.lastld = p.id;
  life(p, how || `became ${title(t).trim().toLowerCase() || 'the one people listen to'} of ${t.n}`); if (!p.note && t.pop > 20) p.note = `who led ${t.n}`;
}
function election(t, A) { // everyone grown up gets one vote
  const old = lead(t), C = A.filter(p => age(p) > 25 && age(p) < 72 && (p.tr.bold > .4 || p.id === t.ld)).sort((a, b) => liked(b, A) + b.tr.bold * 9 + (b.w || 0) * .4 + b.sk * 6 - liked(a, A) - a.tr.bold * 9 - (a.w || 0) * .4 - a.sk * 6).slice(0, 2); if (old && !C.includes(old) && age(old) < 74) { if (C.length < 2) C.push(old); else C[1] = old; } if (!C.length) return false;
  const v = [0, 0]; if (C.length > 1) for (const p of A) { const s = c => opin(p, c.id) + (p === c ? 300 : related(p, c) ? 45 : 0) + (p.f && p.f === c.f ? 9 : 0) + c.tr.kind * 12 + (c === old ? (t.ap - 50) * .7 : 0) + flt('vote', 0, { p, c, t }) + (rnd() - .5) * 55; v[s(C[0]) >= s(C[1]) ? 0 : 1]++; } else v[0] = A.length;
  const w = v[0] >= v[1] ? 0 : 1, p = C[w], q = C[1 - w], same = old === p; const run = t.run; if (!same) install(t, p, `was elected mayor of ${t.n}, ${v[w]} votes to ${v[1 - w]}`); else { t.ly = year(); t.run = run + 1; t.ap = Math.max(t.ap, 52); life(p, `won another election, ${v[w]} votes to ${v[1 - w]}`); }
  if (q) { like(q, p, -12); const close = Math.abs(v[0] - v[1]) < 3; log(cool('vote', close ? 12 : 26) ? 2 : 1, 'vote', same ? `${p.n} was re-elected mayor of ${t.n}, beating ${q.n} by ${v[w]} votes to ${v[1 - w]}.` : `${t.n} elected ${p.n} over ${q.n}, ${v[w]} votes to ${v[1 - w]}.${close ? say('close', [' They counted three times.', ' One ballot was a drawing of a duck.', ` ${q.n} has asked to see the box.`]) : ''}`, at(t, { ty: 'leader', P: [p.id, q.id], by: because(t, 'rule', 'hungry', 'gov'), w: same ? `approval of ${Math.round(t.ap)} out of 100` : '' })); } return true;
}
function change(t, g, why, i) {
  const was = t.gov; if (was === g) return; t.gov = g; t.gy = year(); t.run = 0; if (was === 'heir') t.never = year(); const first = !S.first['g' + g] && g !== 'none' && g !== 'big'; if (first) S.first['g' + g] = year();
  log(first ? 3 : i || (cool('gov', 14) ? 2 : 1), 'gov', `${why} ${first ? `${t.n} is the first town to ${GOV[g][1]}.` : `${t.n} will now ${GOV[g][1]}.`}`, at(t, { ty: 'gov', by: because(t, 'ousted', 'hungry', 'nepotism', 'leader'), w: g === 'heir' ? 'one family held far more than the rest' : '' }));
}
function choose(t, L, A, prev) { // find someone to lead, in whatever way this town does it
  let p = null; if (t.gov === 'none') { t.ld = 0; return; } if (t.gov === 'vote') { if (!election(t, A)) t.ld = 0; return; }
  if (t.gov === 'heir') { const d = prev || {}, kids = A.filter(q => (q.mo === t.lastld || q.fa === t.lastld)).sort((a, b) => a.b - b.b), fam = A.filter(q => q.gp.includes(t.lastld) || q.sp === t.lastld || (d.mo && q.mo === d.mo)); p = kids[0] || fam[0]; if (!p || (liked(p, A) < -9 && has(.6))) { const bad = p; change(t, A.length > 20 && has(.6) ? 'vote' : 'elders', bad ? `Nobody could face being ruled by ${bad.n}.` : 'The ruling family has run out of people.', 0); return choose(t, L, A); } }
  else if (t.gov === 'elders') p = A.slice().sort((a, b) => a.b - b.b).slice(0, 5).sort((a, b) => b.tr.kind - a.tr.kind)[0]; else p = A.filter(q => age(q) > 23 && age(q) < 66).sort((a, b) => liked(b, A) + b.tr.bold * 8 + b.tr.kind * 6 + (b.w || 0) * .5 - liked(a, A) - a.tr.bold * 8 - a.tr.kind * 6 - (a.w || 0) * .5)[0];
  if (p) { const kid = t.gov === 'heir' && prev !== undefined; install(t, p); if (kid && cool('heir', 15)) log(2, 'gov', `${p.n} is chief of ${t.n} now, mostly by being ${p.s ? 'the son' : 'the daughter'} of the right person.`.replace(/the (son|daughter) of/, p.mo === t.oldld || p.fa === t.oldld ? `the $1 of` : 'a relation of'), at(t, { ty: 'leader', P: [p.id], by: because(t, 'death', 'gov') })); } else t.ld = 0;
}
const RULES = [ // decrees and votes: [text, approval, effect]
  ['that every door must be the same colour', -6], ['a day off for everyone, including the goats', 9], ['that nobody may whistle after dark', -5], ['six more benches', 4], ['a tax of one plank per house', -8, t => { t.wood += 10; }],
  ['a big shared dinner', 10, t => { t.food *= .93; }], ['a statue of a cow', 3], ['that all meetings end by sunset', 6], ['a second well, slightly nicer than the first', 5], ['a stone wall that keeps nothing out', -3, t => { t.stone = Math.max(0, t.stone - 6); }],
  ['that chickens may use the road', 2], ['that the stores be counted twice', 3], ['that everyone help the oldest house with its roof', 7], ['a ban on the word "nice"', -4], ['that the smith start later in the morning', 5], ['a yearly race around the pond', 6] ];
function govern(t) {
  const Y = year(), L = residents(t), A = L.filter(p => age(p) >= 18); t.gov = t.gov || 'none'; if (t.ap === undefined) t.ap = 55;
  for (const p of L) { if (p.w === undefined) { p.w = 0; p.sk = p.sk || 0; } if (age(p) >= 16) p.w = p.w * .95 + (p.j ? JOBS[p.j].w * (.6 + p.sk) : .8) * (p.id === t.ld ? 1 : .8 + p.tr.bold * .4) + (p.id === t.ld ? { heir: 5, big: .4, elders: .8, vote: 1, none: 0 }[t.gov] + (1 - p.tr.kind) * (t.gov === 'heir' ? 4 : 1) : 0); }
  t.gini = gini(heads(A)); let l = lead(t); const stock = t.pop ? t.food / t.pop : 0, crisis = t.hungry > 1;
  if (l && (l.town !== t.id)) { t.ld = 0; l = null; }
  if (!l && t.gov !== 'none' && A.length > 3) { const d = S.dead[t.lastld]; t.oldld = t.lastld; choose(t, L, A, d); l = lead(t); }
  // how people feel about it
  if (l) { t.ap = clamp(t.ap + (52 + l.tr.kind * 18 + (l.tr.curious - .5) * 6 - t.ap) * .12 + (crisis ? -9 : stock > 1.2 ? 1.2 : 0) + (t.gini > .45 ? -1.6 : 0) + (rnd() - .5) * 13 - Math.max(0, Y - t.ly - 18) * .25 + flt('approval', 0, { t, l }), 0, 100); for (const p of A) if (p !== l && has(.12)) like(p, l, (t.ap - 50) * .35 + (rnd() - .5) * 8); }
  if (l && has(.045) && t.pop > 14) { const r = pick(RULES), voted = t.gov === 'vote' || t.gov === 'elders', y = Math.round(A.length * (.5 + rnd() * .4)), no = A.length - y; t.ap = clamp(t.ap + r[1], 0, 100); if (r[2]) r[2](t); if (cool('rule', 5)) log(cool('rule2', 30) ? 2 : 1, voted ? 'vote' : 'gov', voted ? `${t.n} voted ${y} to ${no} ${/^that /.test(r[0]) ? '' : 'for '}${r[0]}.` : `${title(t)}${l.n} of ${t.n} ordered ${r[0]}.${r[1] < -4 ? say('grum', [' People are doing it slowly.', ' There has been muttering.', ' It is mostly being ignored.']) : ''}`, at(t, { ty: 'rule', P: [l.id], by: because(t, 'leader') })); }
  if (l && t.gov !== 'none' && t.ap < 24 && has(.5)) { // out they go
    const n = l.n, was = t.gov, T = title(t); l.w *= .6; t.ld = 0; life(l, `was thrown out as leader of ${t.n}`); for (const p of A) if (p.j && p.boss === l.id && related(p, l)) sack(p, t, `when ${n} fell`);
    log(cool('oust', 9) ? was === 'heir' ? 3 : 2 : 1, 'gov', was === 'vote' ? `${t.n} voted ${T}${n} out early.` : was === 'heir' ? `${t.n} stopped doing what ${T}${n} said. After a week of that, there was nothing to be chief of.` : `${t.n} stopped listening to ${n}.`, at(t, { ty: 'ousted', P: [l.id], by: [...because(t, 6, 'scandal', 'shortage'), ...because(t, 'hungry', 'rule', 'nepotism', 'sacked')], w: `approval fell to ${Math.round(t.ap)} out of 100` }));
    if (was === 'heir') change(t, A.length > 18 && has(.65) ? 'vote' : 'elders', 'They were done with ruling families.', 1); else if (was === 'big' && t.pop > 24) change(t, has(.5) ? 'elders' : 'vote', 'One person deciding everything had not gone well.', 1); choose(t, L, A); l = lead(t);
  }
  const mult = crisis || !l ? 3 : 1, no = Y - (t.never || -99) < 40; // changing how things are run
  if (t.gov === 'none') { if (t.pop > 13 && has(.12 * mult)) { change(t, t.pop > 26 && has(.5) ? 'elders' : 'big', say('up', ['There were too many people to agree on anything.', 'Three meetings in a row ended in a shouting match.', 'Somebody had to decide about the well.']), 1); choose(t, L, A); } }
  else if (t.pop < 8 && has(.3)) { t.gov = 'none'; t.ld = 0; }
  else if (Y - (t.gy || 0) > 14) {
    if (t.gov === 'big' && t.pop > 24 && has(.07 * mult)) { change(t, t.gini < .43 && has(.5) ? 'vote' : 'elders', 'The town got too big for one person to know everybody.', 0); choose(t, L, A); }
    else if (t.gov === 'big' && !no && t.gini > .37 && stock > .8 && has(.022)) { change(t, 'heir', l ? `${l.n} had the most of everything, and the children were used to it.` : 'One family had the most of everything.', 0); if (l) { t.lastld = l.id; t.run = 1; t.ld = l.id; } }
    else if (t.gov === 'elders' && A.length > 20 && t.gini < .46 && has(.045 * mult)) { change(t, 'vote', say('young', ['The young ones wanted a say.', 'The elders fell asleep during an important bit.', 'Nobody could remember who the council was.']), 0); choose(t, L, A); }
    else if ((t.gov === 'elders' || t.gov === 'vote') && !no && (t.gini > .4 || t.run > 3) && l && t.ap > 58 && has(t.run > 3 ? .045 : .014)) { change(t, 'heir', `${l.n} was asked to stay on, and then to stay on for good.`, 0); t.lastld = l.id; t.ld = l.id; t.run = 1; }
    else if (t.gov === 'heir' && t.run > 1 && t.gini < .4 && has(.05)) { change(t, 'vote', 'The chief did not have much more than anyone else, and people noticed.', 0); choose(t, L, A); }
  }
  if (t.gov === 'vote' && lead(t) && Y - t.ly >= 5) election(t, A);
  if (t.ld !== t.jl) { if (t.jl && lead(t)) for (const p of L) if (p.j && opin(lead(t), p.id) < -15 && has(.4)) sack(p, t, `when ${lead(t).n} took over`); t.jl = t.ld; }
  employ(t, L);
  if (work(t, 'smith')) for (const p of L) if (p.j === 'smith') { const s = pick(A); if (s && s.k < p.k && has(.4)) s.k++; }
  if (work(t, 'teach') && has(.5)) { const s = pick(L); if (s.k < t.tool && age(s) > 11 && s.k < 3) s.k++; }
  if (work(t, 'priest')) { const p = L.find(q => q.j === 'priest'), s = pick(L); if (p && !s.f && has(.4)) s.f = p.f; }
}
/* clans: the leader of the biggest town speaks for everyone, and every other town decides whether that is still worth it */
function hold() {
  const by = {}; for (const t of S.tl) (by[t.clan] = by[t.clan] || []).push(t); let alive = Object.keys(by).length;
  for (const id in by) {
    const T = by[id], c = S.clans[id], seat = T.find(t => t.id === c.seat), big = T.slice().sort((a, b) => b.pop - a.pop)[0]; if (!seat || big.pop > seat.pop * 1.7) { if (seat && T.length > 2 && cool('seat', 20)) log(1, 'clan', `The ${c.n} do their deciding in ${big.n} now, not ${seat.n}.`, at(big, { ty: 'seat', T: [seat.id], C: [c.id] })); c.seat = big.id; }
    const s = S.towns[c.seat], sl = lead(s); if (sl) c.lead = sl.id; const people = T.reduce((a, t) => a + t.pop, 0);
    for (const t of T) {
      if (t === s) { t.loy = 100; continue; } seedAt(t.u, S.m, 5); if (t.loy === undefined) t.loy = 65;
      const why = { 'the distance': -dist(t, s) / 11, 'a different faith': t.f && s.f ? t.f === s.f ? 1.6 : -2.2 : 0, 'the clan being too big': -Math.max(0, people - 110) / 55 - Math.max(0, T.length - 3) * .7, 'the leader': sl ? (s.ap - 50) / 11 : -1, 'going hungry without help': t.hungry > 1 && s.food > s.pop ? -5 : 0 };
      const rt = S.rt[relKey(t.id, s.id)]; t.loy = clamp(t.loy + 2.6 + (rt && rt.rd ? 1.3 : 0) + Object.values(flt('loyalty', why, { t, s })).reduce((a, b) => a + b, 0) + (rnd() - .5) * 6, 0, 100); t.why = Object.keys(why).sort((a, b) => why[a] - why[b])[0];
      if (t.loy < 18 && t.pop > 12 && Y0(t) && has(.22)) {
        const A = residents(t).filter(p => age(p) >= 18), low = t.loy, y = A.filter(p => rnd() * 100 > t.loy + 18 + (sl && related(p, sl) ? 40 : 0)).length, no = A.length - y; t.lv = year();
        if (y <= no) { t.loy = 38; log(1, 'vote', `${t.n} voted on leaving the ${c.n} and stayed, ${no} to ${y}.`, at(t, { ty: 'stayed', C: [c.id] })); continue; }
        const near = S.tl.filter(u => u.clan !== t.clan && dist(u, t) < 20).map(u => S.clans[u.clan]).filter(o => { const r = rel(o.id, c.id); return S.tl.filter(u => u.clan === o.id).length < 3 && !(r && r.ally); })[0];
        if ((alive > 8 || (near && has(.35))) && near) { t.clan = near.id; log(3, 'vote', `${t.n} voted ${y} to ${no} to leave the ${c.n} over ${t.why}, and joined the ${near.n} instead.`, at(t, { ty: 'secede', C: [c.id, near.id], by: [...because(t, 'stayed'), ...(t.why === 'the leader' ? because(s, 'leader', 'ousted', 'rule') : t.why === 'a different faith' ? known((S.faiths[t.f] || {}).e, (S.faiths[s.f] || {}).e) : t.why === 'going hungry without help' ? because(t, 'hungry') : t.why === 'the clan being too big' ? because(c, 'found', 'merge') : [])], w: `loyalty had fallen to ${Math.round(low)} out of 100, mostly because of ${t.why}` })); t.loy = 70; }
        else if (alive < 9) { const n = newClan(drift(c.lang), c.id); alive++; n.seat = t.id; t.clan = n.id; t.loy = 100; S.rel[relKey(n.id, c.id)] = { v: -8 - ri(22), y: year() }; inherit(n.id, c.id); hook('split', { from: c, to: n, t }); log(3, 'vote', `${t.n} voted ${y} to ${no} to leave the ${c.n}. The reason given was ${t.why}. They are the ${n.n} now.`, at(t, { ty: 'secede', C: [c.id, n.id], by: [...because(t, 'stayed'), ...(t.why === 'the leader' ? because(s, 'leader', 'ousted', 'rule') : t.why === 'a different faith' ? known((S.faiths[t.f] || {}).e, (S.faiths[s.f] || {}).e) : t.why === 'going hungry without help' ? because(t, 'hungry') : t.why === 'the clan being too big' ? because(c, 'found', 'merge') : [])], w: `loyalty had fallen to ${Math.round(low)} out of 100, mostly because of ${t.why}` })); }
        else { t.loy = 40; continue; } for (const p of residents(t)) p.clan = t.clan; S.v2++;
      }
    }
  }
}
const Y0 = t => year() - (t.lv || -99) > 15 && year() - t.y0 > 12;

/* ---------- history snapshots ---------- */
function rle(a) { const o = []; let v = a[0], n = 0; for (let i = 0; i < a.length; i++) if (a[i] === v) n++; else { o.push(v, n); v = a[i]; n = 1; } o.push(v, n); return o; }
function unrle(o) { const a = new Uint16Array(N); let i = 0; for (let k = 0; k < o.length; k += 2) { a.fill(o[k], i, i + o[k + 1]); i += o[k + 1]; } return a; }
function snap() { const a = new Uint16Array(N); for (let i = 0; i < N; i++) if (own[i]) a[i] = S.towns[own[i]].clan; S.sn.push({ y: year(), p: S.people.length, o: rle(a), t: S.tl.map(t => [t.x, t.y, t.clan, t.pop, t.n]) }); if (S.sn.length > 68) S.sn = S.sn.filter((s, i) => i % 2 === 0 || i > 46); }

/* ---------- outside world ---------- */
const VER = 2, UP = { // one step per save version, so old worlds keep opening
  1: S => { S.eid = 0; S.bid = 0; S.ev = {}; S.evy = {}; S.gen = 1; for (const e of S.log) { e.id = ++S.eid; e.m = 0; e.ty = e.k; e.P = []; e.T = []; e.C = []; S.evy[e.id] = e.y; for (const t of Object.values(S.towns)) if (e.x === t.x && e.z === t.y) e.T = [t.id]; }
    for (const i in S.bl) { const b = S.bl[i]; b.id = ++S.bid; b.d = (b.y - 1) * 12; b.r4 = b.id % 4; b.sz = b.k === 'wonder' || b.k === 'temple' ? 2 : 1; } for (const p of S.people) p.u = p.id * 7919; for (const t of Object.values(S.towns)) t.u = t.id * 104729; } };
function create(seed, legacy) {
  start();
  S = { ver: VER, gen: 1, seed, r: seed ^ 0x5bd1e995, eid: 0, bid: 0, ev: {}, evy: {}, m: 0, nid: 0, ncl: 0, nt: 0, nf: 0, ni: 0, nd: 0, v: 0, v2: 0, K: .175, maxTiles: 185, fight: 1, people: [], dead: {}, clans: {}, towns: {}, tl: [], faiths: {}, items: [], bl: {}, rd: {}, rt: {}, rel: {}, log: [], sn: [], first: {}, poi: [], say: {}, cd: {}, mile: {}, big: 1 };
  bc = null; bv = -1;
  idx = new Map(); own = new Uint16Array(N); ter = makeTerrain(seed);
  let i = -1, bs = -1; for (let k = 0; k < 900; k++) { const j = ri(N), s = siteScore(j) - Math.hypot(j % W - W / 2, (j / W | 0) - H / 2) * .5 + (ter.size[ter.comp[j]] > 900 ? 20 : 0); if (siteScore(j) > 0 && s > bs) { bs = s; i = j; } }
  const c = newClan(newLang()), t = newTown(i, c.id); t.food = 5; S.home = i;
  for (const k of Object.keys(MOBS)) if (k !== 'creeper') for (let n = k === 'wolves' || k === 'villagers' ? 3 : k === 'portal' ? 2 : 1; n--;) for (let q = 0; q < 200; q++) { const j = ri(N); if (ter.type[j] > 2 && ter.type[j] < 6 && Math.hypot(j % W - t.x, (j / W | 0) - t.y) > 9 && S.poi.every(o => Math.hypot(o.x - j % W, o.y - (j / W | 0)) > 9)) { S.poi.push({ k, x: j % W, y: j / W | 0, by: {} }); break; } }
  const a = person({ clan: c.id, town: t.id, age: 21, s: 0 }), b = person({ clan: c.id, town: t.id, age: 23, s: 1, n: pname(newLang()) }); for (const p of [a, b]) { p.note = 'one of the first two'; life(p, 'arrived with nothing'); } S.found = [a.n, b.n]; c.lead = a.id;
  log(3, 'life', `${a.n} and ${b.n}, two strangers, met on an empty shore and decided to call it ${t.n}.`, at(t, { ty: 'start', P: [a.id, b.id] })); hook('create', legacy); hook('load'); return S;
}
function save() { return JSON.stringify({ ...S, tl: S.tl.map(t => t.id), own: rle(own) }); }
function load(json) { bc = null; bv = -1; const o = typeof json === 'string' ? JSON.parse(json) : json; start(); S = o; if ((S.ver || 1) > VER) throw new Error('This world was saved by a newer version.'); for (let v = S.ver || 1; v < VER; v++) UP[v](S); S.ver = VER; S.say = S.say || {}; S.cd = S.cd || {}; S.mile = S.mile || {}; S.big = S.big || 1; for (const p of S.people) if (p.j === undefined) { p.j = ''; p.jy = 0; p.sk = 0; p.w = 0; if (!Array.isArray(p.op)) p.op = []; } own = unrle(o.own); delete S.own; S.tl = S.tl.map(i => S.towns[i]); ter = makeTerrain(S.seed); idx = new Map(S.people.map(p => [p.id, p])); hook('load'); return S; }
const power = {
  lightning(i) { const x = i % W, y = i / W | 0, b = S.bl[i], t = S.towns[own[i]] || S.tl.slice().sort((a, c) => Math.hypot(a.x - x, a.y - y) - Math.hypot(c.x - x, c.y - y))[0]; if (!t) return 'Nobody was there to see it.'; if (b && b.k === 'house') { log(2, 'god', `Lightning struck a house in ${t.n} out of a clear sky. Everyone inside walked out.`, { x, z: y, T: [t.id], ty: 'nudge', P: b.f ? [b.f] : [] }); omen(t, 'lightning', `Lightning hit a house in ${t.n} and nobody was hurt.`, i, 1); } else { log(1, 'god', `Lightning struck near ${t.n}.`, { x, z: y, T: [t.id], ty: 'nudge' }); omen(t, 'lightning', `Lightning struck out of a clear sky near ${t.n}.`, i, has(.45)); } return `Seen from ${t.n}.`; },
  harvest(i) { const t = S.towns[own[i]]; if (!t) return 'Pick land that belongs to a town.'; if (t.bless) return `${t.n} is already due a good year.`; t.bless = 1; t.food += t.pop * .5; log(1, 'god', `The fields around ${t.n} came up thick and early.`, at(t, { ty: 'nudge' })); return `${t.n} will eat well this year.`; },
  people(i) { const x = i % W, y = i / W | 0; if (own[i]) { const t = S.towns[own[i]]; if (t.cap && t.pop > t.cap * 1.5) return `${t.n} is already too crowded to feed.`; wanderers(3, t); return `Three wanderers walked into ${t.n}.`; } if (!buildable(i)) return 'They need dry, open land.'; if (S.tl.some(t => Math.hypot(t.x - x, t.y - y) < 7)) return 'Too close to another town.'; if (S.tl.length >= 22) return 'The land is full. There is no room for another town.'; const t = arrivals(i); return `A new clan settled at ${t.n}.`; },
  settle(i) { const x = i % W, y = i / W | 0; if (!buildable(i)) return 'They need dry, open land.'; if (own[i] || S.tl.some(t => Math.hypot(t.x - x, t.y - y) < 7)) return 'Someone already lives too close to there.'; if (S.tl.length >= 22) return 'The land is full. There is no room for another town.'; const T = S.tl.filter(t => t.pop > 9).sort((a, b) => Math.hypot(a.x - x, a.y - y) - Math.hypot(b.x - x, b.y - y))[0]; if (!T) return 'No town has enough people to spare. They need at least 10.'; const g = emigrants(T, 5); if (g.length < 2 || g.length >= residents(T).length - 2) return `${T.n} can't spare anyone.`; const t = settle(T, g, i, 0); t.pop = residents(t).length; T.pop = residents(T).length; return `${g.length} people from ${T.n} founded ${t.n}.`; },
  star(i) { const x = i % W, y = i / W | 0, t = S.tl.slice().sort((a, c) => Math.hypot(a.x - x, a.y - y) - Math.hypot(c.x - x, c.y - y))[0]; if (!t) return 'Nobody saw it.'; t.iron = Math.min(60, t.iron + 8); log(2, 'god', `A star fell near ${t.n}. It was made of iron.`, { x, z: y, T: [t.id], ty: 'star' }); omen(t, 'star', 'A star fell out of the sky.', i, has(.5)); return `${t.n} got a lump of iron and some questions.`; } };
for (const k in power) wrap(k);
function wrap(k) { const g = power[k]; power[k] = i => { if (!Number.isInteger(i) || i < 0 || i >= N) return 'That is off the edge of the world.'; const keep = S.r, n0 = S.eid; hook('before', { k, i, r: keep }); seedAt(999, S.m, i); const x = i % W, y = i / W | 0, t = S.towns[own[i]] || S.tl.slice().sort((a, b) => Math.hypot(a.x - x, a.y - y) - Math.hypot(b.x - x, b.y - y))[0]; const m = g(i); hook('nudge', { k, i, t, m, ev: S.log.filter(e => e.id > n0).map(e => e.id) }); S.r = keep; return m; }; }
/* What a module gets. Things that change (S, idx, own, ter) are read through functions, because loading a world replaces them. */
function kit(n) { return { name: n, S: () => S, idx: () => idx, own: () => own, ter: () => ter, W, H, N, TOOLS, GOODS, JOBS, GOV, TENETS, GOALS, MOBS, COLORS, rnd, ri, pick, has, mix, seedAt, clamp, cap, year, age, yrs, others, the, say, cool, dist, buildable, word, pname, newLang, drift, log, life, at, because, person, anc, kin, related, opin, like, residents, die, relKey, rel, newClan, at4, findSite, newTown, build, built, spot, endTown, moveTo, settle, emigrants, believe, omen, schism, heirloom, learn, house, road, wanderers, arrivals, lead, title, install, election, change, sack, liked, work, workplace, gini, save, power: (k, g) => { if (!power[k]) { power[k] = g; wrap(k); } }, emit, hook, flt}; }
function start() { if (mods) return; mods = {}; for (const m of MODS) mods[m.n] = m.f(kit(m.n)); }
const api = { use: (n, f) => { if (!MODS.some(m => m.n === n)) MODS.push({ n, f }); }, make, on: f => { ears.push(f); return () => { ears.splice(ears.indexOf(f), 1); }; }, workplace, because, event: id => S.log.find(e => e.id === id), mod: n => mods[n], W, H, N, JOBS, GOV, title, TOOLS, TRAITS, GOALS, TENETS, MOBS, create, load, save, step: monthly, power, unrle, year, age, idx: () => idx, own: () => own, ter: () => ter, S: () => S,
  name: id => { const p = idx.get(id); return p ? p.n : S.dead[id] ? S.dead[id].n : 'someone forgotten'; } };
return api;
}
const Sim = make();
if (typeof module !== 'undefined') { module.exports = Sim; const fs = require('fs'), path = require('path'); for (const f of ['places', 'gods', 'families', 'society', 'stock', 'homes', 'works', 'walls', 'trails']) if (fs.existsSync(path.join(__dirname, f + '.js'))) require('./' + f + '.js'); } else root.Sim = Sim;
})(typeof window !== 'undefined' ? window : globalThis);
