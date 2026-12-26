// City: turns the saved history into blocks, one tile (16 x 16 columns) at a time. Owner GLUE.
// It only joins the parts together: Land, House, Works, Walls, Life. Every part is optional. If one is missing or throws, that tile gets a plain stand-in and the fault is noted once in City.faults.
/* Facts other files rely on
   ground[c] = y of the top solid block of column c = dx + dz * 16. top[c] = its material. under = material below it. Where water[c] is set, water fills ground + 1 .. wl[c] (the top water block: 62 at sea, rivers run downhill). No wl means 62 everywhere.
   No block ever leaves its own tile: anything outside the 16 x 16 columns is cut off here, so a tile can be painted as one chunk on its own.
   Two blocks never share a place: walls beat buildings, buildings beat roads, roads beat plants.
   tile() also gives parts (moving pieces, see works.js), smoke [[x, y, z]], fx (smoke and sails together) and sig. Do not change what it returns: it is kept for the next caller.
   City.info ids: house, farm and so on use the building's id (S.bl[i].id); road, land and water use the tile number; i, t and people are always there when known. */
{ const W = 96, H = 96, N = W * H, T = 16, SEA = 62;
  const node = typeof module !== 'undefined' && typeof require === 'function';
  const need = (n, f) => { if (node) { try { return require(f); } catch (e) { if (!(e && e.code === 'MODULE_NOT_FOUND' && String(e.message).indexOf(f.replace(/^.*\//, '')) >= 0)) fault(n, 'load', e); return null; } } const g = typeof window !== 'undefined' ? window : globalThis; return g[n] || null; };
  const faults = {}, log = typeof console !== 'undefined' ? console : null;
  function fault(part, where, e) { const m = part + ': ' + (e && e.message || e), q = faults[m]; if (q) { q.n++; return; } faults[m] = { part, where: String(where), msg: String(e && e.message || e), stack: String(e && e.stack || '').split('\n').slice(0, 4).join('\n'), n: 1 }; if (log && log.warn) log.warn('City: ' + m + ' (' + where + ')'); }
  let Sim = null, S = null, ter = null, P = {};

  /* ---------- small tools ---------- */
  const hash = (a, b, c) => { let h = Math.imul(a | 0, 0x9E3779B1) ^ Math.imul((b | 0) + 77, 0x85EBCA6B) ^ Math.imul((c | 0) + 5, 0xC2B2AE35); h ^= h >>> 15; h = Math.imul(h, 0x2C1B3C6D); return (h ^ h >>> 13) >>> 0; };
  const r01 = (a, b, c) => hash(a, b, c) / 4294967296;
  const now = () => ({ m: S.m, y: Math.floor(S.m / 12) + 1, mo: S.m % 12, season: Math.floor(S.m % 12 / 3) }); // season 0 spring, 1 summer, 2 autumn, 3 winter
  const town = b => b && S.towns[b.t] || null;
  function face(i, b) { // doors look towards the middle of town, along whichever street is nearest. Never changes once built.
    const t = town(b), r = b && b.r4 || 0; if (!t) return r; const dx = t.x - i % W, dz = t.y - (i / W | 0); if (!dx && !dz) return r; const ax = Math.abs(dx), az = Math.abs(dz); if (ax === az) return r % 2 ? (dz > 0 ? 1 : 3) : (dx > 0 ? 0 : 2); return ax > az ? (dx > 0 ? 0 : 2) : (dz > 0 ? 1 : 3); }

  /* ---------- stand-in land: rolling, flat where something is built ---------- */
  const base = i => { const y = ter.type[i]; return y === 0 ? 48 : y === 1 ? 57 : y === 7 ? 60 : 58 + ter.lvl[i] * 6; };
  const flatAt = i => S.bl[i] || S.rd[i];
  function landH(bx, bz) {
    const tx = bx >> 4, tz = bz >> 4, i = tx + tz * W; if (flatAt(i) && ter.type[i] > 1) return base(i);
    const fx = (bx - 7.5) / T, fz = (bz - 7.5) / T, X = Math.floor(fx), Z = Math.floor(fz), a = fx - X, b = fz - Z, q = (x, z) => base(Math.min(W - 1, Math.max(0, x)) + Math.min(H - 1, Math.max(0, z)) * W);
    let h = Math.round((q(X, Z) * (1 - a) + q(X + 1, Z) * a) * (1 - b) + (q(X, Z + 1) * (1 - a) + q(X + 1, Z + 1) * a) * b); if (ter.type[i] > 1 && ter.type[i] !== 7) h = Math.max(63, h); if (ter.type[i] === 7) h = Math.min(60, h); return h; }
  const TOP = ['gravel', 'sand', 'sand', 'grass', 'grass', 'stone', 'snow', 'gravel'];
  const standLand = {
    pad: i => base(i), height: landH,
    sig: i => { let n = 0; if (ter.type[i] > 1) n = (flatAt(i) ? 1 : 0) + (S.rd[i] || 0) * 2; const p = S.places && S.places.trees && S.places.trees[i]; return n + (p ? 't' + p : ''); },
    tile(i) {
      const x0 = i % W * T, z0 = (i / W | 0) * T, ground = new Int16Array(256), top = [], ty = ter.type[i], blocks = [], wet = ty < 2 || ty === 7, water = []; let any = false;
      for (let c = 0; c < 256; c++) { const y = landH(x0 + c % 16, z0 + (c >> 4)); ground[c] = y; const w = y < SEA; any = any || w; water.push(w); top.push(S.rd[i] === 1 && !wet ? 'path' : TOP[ty]); }
      if (S.rd[i] === 2) for (let c = 0; c < 256; c++) if ((c >> 4) > 5 && (c >> 4) < 10) blocks.push({ x: x0 + c % 16, y: 63, z: z0 + (c >> 4), t: 'oak', s: 'sl', r: 0 });
      const kind = S.places && S.places.trees && S.places.trees[i], n = flatAt(i) || wet ? 0 : kind ? 2 : ter.tree[i];
      for (let k = 0; k < n; k++) { const dx = 3 + (hash(i, k, 1) % 10), dz = 3 + (hash(i, k, 2) % 10), y = ground[dx + dz * 16], h = 4 + hash(i, k, 3) % 3, pine = ter.tree[i] === 3 || kind === 3; for (let a = 1; a <= h; a++) blocks.push({ x: x0 + dx, y: y + a, z: z0 + dz, t: pine ? 'sprucelog' : 'oaklog' }); for (let a = h - 1; a <= h + 2; a++) { const R = a > h ? 1 : 2; for (let p = -R; p <= R; p++) for (let q = -R; q <= R; q++) if ((p || q || a > h) && Math.abs(p) + Math.abs(q) < R * 2) blocks.push({ x: x0 + dx + p, y: y + a, z: z0 + dz + q, t: pine ? 'pine' : 'leaf' }); } }
      return { ground, top, under: ty === 2 ? 'sand' : ty > 4 ? 'stone' : 'dirt', water: any ? water : null, blocks }; } };

  /* ---------- stand-in buildings: honest boxes ---------- */
  const MAT = { oak: 'oak', birch: 'birch', spruce: 'spruce', cobble: 'cobble', brick: 'brick', sandstone: 'sandstone' };
  function box(p, a, b, h, wall, roof, cloth) { // a x a room with a door in the side that faces r
    const o = [], y = p.y, c0 = a, c1 = b, put = (dx, dy, dz, t, s, r, c) => { const q = { x: p.x0 + dx, y: y + dy, z: p.z0 + dz, t }; if (s) { q.s = s; q.r = r || 0; } if (c) q.c = c; o.push(q); }, m = (a + b) >> 1, D = [[c1, m], [m, c1], [c0, m], [m, c0]][p.r];
    for (let z = c0; z <= c1; z++) for (let x = c0; x <= c1; x++) { const e = x === c0 || z === c0 || x === c1 || z === c1; put(x, 0, z, 'cobble'); if (e) for (let k = 1; k <= h; k++) { if (x === D[0] && z === D[1] && k < 3) { if (k === 1) put(x, 1, z, 'door', 'do', p.r); continue; } const mid = (x === m || z === m) && k % 4 === 2; put(x, k, z, mid ? 'glass' : wall, mid ? 'pl' : '', z === c0 || z === c1 ? 0 : 1); } }
    for (let k = 0; c0 + k <= c1 - k; k++) for (let z = c0 + k; z <= c1 - k; z++) for (let x = c0 + k; x <= c1 - k; x++) if (x === c0 + k || z === c0 + k || x === c1 - k || z === c1 - k) put(x, h + 1 + (k >> 1), z, cloth ? 'wool' : roof, '', 0, cloth);
    return o; }
  function standBuild(kind, p) {
    const b = p.b, ruin = b.ruin, o = []; let q;
    if (kind === 'house') q = box(p, 4 - (b.lv > 1 ? 1 : 0), 11 + (b.lv > 1 ? 1 : 0), 3 * Math.max(1, Math.min(3, b.z || 1)), MAT[b.m] || 'oak', 'oakroof');
    else if (kind === 'farm') { for (let z = 1; z < 15; z++) for (let x = 1; x < 15; x++) { const w = x === 8; o.push({ x: p.x0 + x, y: p.y, z: p.z0 + z, t: w ? 'water' : 'farmland', s: 'lo', r: 0 }); if (!w) o.push({ x: p.x0 + x, y: p.y + 1, z: p.z0 + z, t: 'wheat', s: 'x', r: 0 }); } return o; }
    else if (kind === 'well') { for (let z = 6; z < 10; z++) for (let x = 6; x < 10; x++) { const e = x === 6 || z === 6 || x === 9 || z === 9; o.push({ x: p.x0 + x, y: p.y + (e ? 1 : 0), z: p.z0 + z, t: e ? 'cobble' : 'water', ...(e ? {} : { s: 'lo', r: 0 }) }); } return o; }
    else if (kind === 'forge') q = box(p, 3, 12, 4, 'stone', 'slate');
    else if (kind === 'market') q = box(p, 3, 12, 3, 'oak', 'oakroof', '#c8453b');
    else if (kind === 'temple') q = box(p, 2, 13, 9, 'stonebrick', 'slate');
    else if (kind === 'wonder') q = box(p, 4, 11, 30, 'stonebrick', 'slate');
    else if (kind === 'shrine') q = box(p, 5, 10, 3, 'stonebrick', 'slate');
    else q = box(p, 4, 11, 4, 'cobble', 'oakroof');
    return ruin ? q.filter(k => k.y - p.y < 1 + hash(k.x, k.z, 3) % 4) : q; }

  /* ---------- which part does what ---------- */
  const L = () => P.Land || standLand;
  const safe = (part, where, f, alt) => { if (part) try { const v = f(part); if (v !== undefined && v !== null) return v; } catch (e) { fault(part.__n || where, where, e); } return alt(); };
  const land = (f, i) => safe(P.Land && P.Land[f] ? P.Land : null, 'Land.' + f + ' ' + i, p => p[f](i), () => standLand[f](i));
  const pad = i => safe(P.Land && P.Land.plot ? P.Land : null, 'Land.plot ' + i, p => p.plot(i).y, () => P.Land && P.Land.height ? height(i % W * T + 8, (i / W | 0) * T + 8) : base(i));
  const height = (bx, bz) => { bx = bx < 0 ? 0 : bx > 1535 ? 1535 : bx | 0; bz = bz < 0 ? 0 : bz > 1535 ? 1535 : bz | 0; return safe(P.Land && P.Land.height ? P.Land : null, 'Land.height', p => p.height(bx, bz), () => landH(bx, bz)); };
  const plot = (i, b) => ({ i, x: i % W, z: i / W | 0, tx: i % W, tz: i / W | 0, x0: i % W * T, z0: (i / W | 0) * T, y: pad(i), r: face(i, b), b, t: town(b), w: T, d: T, h: height, level });
  const level = (bx, bz) => P.Land && P.Land.level ? P.Land.level(bx, bz) : SEA;
  const homeOf = b => S.homes && S.homes[b.id] || null;
  function facts(i, b, k) { const t = town(b), c = t && S.clans[t.clan]; return { b, t, S, Sim, now: now(), col: c ? c.col : '#c8453b', tool: t ? t.tool : 0, faith: b && b.f2 ? S.faiths[b.f2] : null, ruin: b && b.ruin || 0, nm: b && b.nm || '', kind: k }; }

  /* ---------- things that stand on a tile without being in S.bl ---------- */
  let extra = null, m0 = -1, v0 = -1, v1 = -1, e0 = -1, b0 = -1;
  function fresh() { // rebuilt only when the world has moved on
    const S1 = Sim.S(); if (S1 !== S) begin(); if (S.m === m0 && S.v === v0 && S.eid === e0 && S.v2 === v1 && S.bid === b0) return; m0 = S.m; v0 = S.v; v1 = S.v2; e0 = S.eid; b0 = S.bid; extra = {}; NOW = now(); K = Sim.mod ? Sim.mod('stock') : null; if (K && !K.mark) K = null;
    const q = S.places || {}, add = (i, kind, o) => { if (i >= 0 && i < N) (extra[i] = extra[i] || []).push({ kind, o }); };
    for (const g of q.golems || []) add(g.i, 'golem', g); for (const o of q.oaks || []) add(o.i, 'oak', o); }
  function begin() { keep.clear(); S = Sim.S(); ter = Sim.ter(); m0 = -1; extra = null; for (const n in P) { const p = P[n]; if (!p) continue; try { if (p.init) p.init(ter, S.seed, Sim); if (p.attach) p.attach(Sim, City); } catch (e) { fault(n, 'start', e); if (n === 'Land') P.Land = null; } } }

  /* ---------- signature ---------- */
  // Asked for thousands of tiles at a time, so whatever is the same for all of them is worked out once per stamp.
  let K = null, NOW = null; const none = () => '';
  const sLand = p => p.sig(at), sWorks = p => p.sig(Sim, at) || '', sWalls = p => p.sig(at) || '', sHouse = p => p.sig(S.bl[at], homeOf(S.bl[at]), NOW), sMark = p => p.mark(at) || 0; let at = 0;
  const slow = { Land: () => standLand.sig(at) };
  function call(part, name, f, alt) { try { const v = f(part); return v === undefined || v === null ? alt() : v; } catch (e) { fault(part.__n || name, name + ' ' + at, e); return alt(); } }
  function sig(i) {
    fresh(); at = i; const b = S.bl[i]; let s = P.Land && P.Land.sig ? call(P.Land, 'Land.sig', sLand, slow.Land) : standLand.sig(i), v;
    if (K && (v = call(K, 'stock.mark', sMark, none))) s += '*' + v;
    if (b) { s += '|' + b.k + b.id + (b.ruin ? 'R' : ''); if (b.k === 'house') { v = P.House && P.House.sig ? call(P.House, 'House.sig', sHouse, none) : ''; s += v !== '' ? ':' + v : ',' + (b.lv || 0) + (b.z || 0) + (b.m || ''); } }
    if (P.Works && P.Works.sig) { if (v = call(P.Works, 'Works.sig', sWorks, none)) s += '+' + v; } else if (extra[i]) for (const e of extra[i]) s += '+' + e.kind + (e.o.id || 0);
    if (P.Walls && P.Walls.sig && (v = call(P.Walls, 'Walls.sig', sWalls, none))) s += '#' + v;
    return typeof s === 'string' ? s : '' + s; }

  /* ---------- blocks ---------- */
  const NB = 384 * 256, stampA = new Int32Array(NB), slot = new Int32Array(NB); let tick = 0;
  function put(list, src, x0, z0, over, cut) { for (let n = 0; n < src.length; n++) { const b = src[n], dx = b.x - x0, dz = b.z - z0; if (!(dx >= 0 && dz >= 0 && dx < 16 && dz < 16 && b.y > -64 && b.y < 320)) { if (cut) cut.n++; continue; } const k = (b.y + 64) * 256 + dz * 16 + dx; if (stampA[k] === tick) { if (over) list[slot[k]] = b; } else { stampA[k] = tick; slot[k] = list.length; list.push(b); } } }
  function parts(i) { // [[owner, blocks, kind]] strongest first
    const b = S.bl[i], o = [], stand = (k, p) => { const q = standBuild(k, p); q.stand = 1; return q; };
    if (P.Walls) { const w = safe(P.Walls, 'Walls.tile ' + i, p => p.tile(i), () => []); if (w && w.length) o.push(['Walls', w, 'wall']); }
    if (b && b.k === 'house') { const p = plot(i, b); o.push(['House', safe(P.House, 'House.build ' + i, q => q.build(p, homeOf(b), NOW), () => stand('house', p)), 'house']); }
    const list = P.Works && P.Works.at ? safe(P.Works, 'Works.at ' + i, p => p.at(Sim, i) || [], () => null) : null;
    if (list) for (const e of list) { const p = plot(i, b || { t: e.facts && e.facts.t && e.facts.t.id || Sim.own()[i], r4: hash(i, 9, 0) % 4 }); o.push(['Works', safe(P.Works, 'Works.build ' + e.kind + ' ' + i, q => q.build(e.kind, p, e.facts), () => b && b.k !== 'house' ? stand(b.k, p) : []), e.kind]); }
    else if (b && b.k !== 'house') o.push(['Works', stand(b.k, plot(i, b)), b.k]);
    return o; }
  const keep = new Map(), KEEP = 260; // the last few tiles asked for, so the view and the people do not build the same one twice. Treat results as read-only.
  function tile(i) {
    const s = sig(i), old = keep.get(i); if (old && old.sig === s) return old; const l = land('tile', i), x0 = i % W * T, z0 = (i / W | 0) * T, out = [], cut = { n: 0 }, mv = [], fx = [], sp = []; const ps = parts(i); tick++;
    const smoke = (q, k) => { for (const e of q || []) fx.push(Array.isArray(e) ? { k, x: e[0], y: e[1], z: e[2] } : { ...e, k: e.k || k }); };
    for (const p of ps) { const q = p[1]; put(out, q, x0, z0, false, cut); if (q.parts) for (const e of q.parts) mv.push(e); if (q.spots) for (const e of q.spots) sp.push(e); else if (q.facts && q.facts.spots) for (const e of q.facts.spots) sp.push(e); smoke(q.smoke && typeof q.smoke[0] === 'number' ? [q.smoke] : q.smoke, 'smoke'); smoke(q.sails, 'sail'); smoke(q.fx, 'smoke'); } put(out, l.blocks || [], x0, z0, false, cut);
    const o = { ground: l.ground, top: l.top, under: l.under, water: l.water || null, blocks: out, wl: l.wl || null, parts: mv, fx, smoke: fx.filter(e => e.k === 'smoke').map(e => [e.x, e.y, e.z]), spots: sp.length ? sp : null, cut: cut.n, sig: s };
    if (keep.size >= KEEP) keep.delete(keep.keys().next().value); keep.set(i, o); return o; }

  /* ---------- far away ---------- */
  const FAR = { deep: '#2c4f8f', shallow: '#3f76b8', sand: '#dbcf9a', grass: '#7fa04c', dry: '#a9a158', rock: '#8a8a88', snow: '#eef2f4', river: '#4a83c4', tree: '#4d7436', road: '#a58a5c', farm: '#c9a944', house: '#8d6a45', other: '#8c8c90', forge: '#6f6f76', shrine: '#c9c4b4', temple: '#d8d2c0', wonder: '#e6e0cc', well: '#8f9aa3', market: '#c8453b', dock: '#8a6a43', mine: '#6d675f', mill: '#e2dccb', watermill: '#8a6a43', store: '#a07f4c', tavern: '#a8623a', school: '#b0533f', hall: '#c2a878', light: '#f0ece0', graves: '#7f8f70', wall: '#8f8d86' };
  const KIND = ['deep', 'shallow', 'sand', 'grass', 'dry', 'rock', 'snow', 'river'];
  function far(i) {
    fresh(); const alt = () => { const k = KIND[ter.type[i]]; return { y: ter.type[i] < 2 || ter.type[i] === 7 ? SEA : pad(i), col: ter.tree[i] ? FAR.tree : FAR[k], kind: ter.tree[i] ? 'tree' : k }; };
    const b = S.bl[i], o = P.Land && P.Land.far ? safe(P.Land, 'Land.far ' + i, p => p.far(i), alt) : alt(), q = { y: o.y, col: o.col, kind: o.kind };
    if (b) { q.kind = b.k; q.col = b.k === 'house' ? b.r || FAR.house : FAR[b.k] || FAR.other; if (b.k !== 'farm') q.y += b.k === 'wonder' ? 24 : 5; if (b.ruin) q.col = '#77796c'; } else if (S.rd[i]) { q.kind = 'road'; q.col = FAR.road; } at = i; if (P.Walls && P.Walls.sig && call(P.Walls, 'Walls.sig', sWalls, none)) { q.kind = 'wall'; q.col = FAR.wall; q.y = o.y + 5; } return q; }

  /* ---------- people ---------- */
  function people(tm) {
    fresh(); tm = tm || {}; return safe(P.Life && P.Life.people ? P.Life : null, 'Life.people', p => p.people(tm), () => {
      const want = tm.i ? new Set(tm.i) : null, o = [], c = tm.clock || 0;
      for (const p of S.people) { const t = S.towns[p.town], i = p.h >= 0 ? p.h : t.x + t.y * W; if (want && !want.has(i)) continue; const a = r01(p.id, 1, 0) * 6.283 + c * .15 * (r01(p.id, 2, 0) > .5 ? 1 : -1), x = i % W * T + 8 + Math.cos(a) * 6.9, z = (i / W | 0) * T + 8 + Math.sin(a) * 6.9; o.push({ id: p.id, x, y: height(x, z) + 1, z, a: a + 1.57, act: 'walk', say: '' }); } return o; }); }

  /* ---------- what is this, and why is it here ---------- */
  const NAMES = { well: 'The well', farm: 'A field', forge: 'The forge', market: 'The market', shrine: 'A shrine', temple: 'A temple', wonder: 'A wonder', dock: 'The dock', mill: 'The mill', hall: 'The hall', lighthouse: 'The lighthouse', mine: 'The mine', storehouse: 'The storehouse' };
  const LANDN = ['Deep water', 'Shallow water', 'Sand', 'Grassland', 'Dry grass', 'Bare rock', 'Snow', 'A river'];
  const cap = s => s[0].toUpperCase() + s.slice(1);
  function info(bx, by, bz) {
    fresh(); const tx = Math.floor(bx / T), tz = Math.floor(bz / T); if (!(tx >= 0 && tz >= 0 && tx < W && tz < H)) return null; const i = tx + tz * W, b = S.bl[i], own = Sim.own()[i], why = [], x = extra[i], ids = new Set();
    const add = (y, t, e) => { if (t && !(e && ids.has(e))) { if (e) ids.add(e); why.push({ y, t, e: e || 0 }); } }, merge = (part, name, f) => { const w = safe(part && part.why ? part : null, name, f, () => null); if (w) for (const q of w) add(q.y, q.t, q.e); };
    if (P.Walls && P.Walls.info) { const w = safe(P.Walls, 'Walls.info', p => p.info(bx, by, bz) || false, () => null); if (w) { for (const q of w.why || []) add(q.y, q.t, q.e); return { kind: 'wall', id: w.id || own, title: w.title || 'The town wall', i, t: w.t || w.id || own, people: [], why }; } }
    const here = (y0, ks) => { for (const e of S.log) if (e.x === tx && e.z === tz && e.y >= y0 && (!ks || ks.indexOf(e.ty) >= 0)) add(e.y, e.t, e.id); };
    if (P.Works && P.Works.about && (!b || b.k !== 'house')) { const L = safe(P.Works, 'Works.at', p => p.at(Sim, i), () => []); for (const e of L) { if (b && e.kind !== b.k) continue; const q = safe(P.Works, 'Works.about', p => p.about(Sim, i, e.kind), () => null); if (q && q.title) { const seenE = {}; return { kind: q.kind || e.kind, id: q.id || i, title: q.title, i, t: b ? b.t : own, people: q.people || [], why: (q.why || []).filter(w => w.t && !(w.e && seenE[w.e]) && (seenE[w.e] = 1)).map(w => ({ y: w.y, t: w.t, e: w.e || 0 })).sort((a, c) => a.y - c.y) }; } } }
    if (!b && x) { const e = x[0], o = e.o, t = S.towns[o.t]; if (e.kind === 'golem') add(o.y0, `${o.by ? o.by + ' built it' : 'It was built'}${t ? ' in ' + t.n : ''}.`, o.e); else add(o.y, `Planted by ${o.n || 'a family'}${t ? ' of ' + t.n : ''}.`, o.e); return { kind: e.kind, id: o.id || o.s || i, title: e.kind === 'golem' ? o.n || 'A golem' : `The ${o.n || 'family'} oak`, i, t: o.t, people: [], why }; }
    if (b) {
      const t = town(b), who = []; if (b.k === 'house') for (const p of S.people) if (p.h === i && !p.gone) who.push(p); who.sort((p, q) => p.b - q.b); const head = b.f ? Sim.idx().get(b.f) : null, home = homeOf(b);
      let title = b.nm ? cap(b.nm) : (NAMES[b.k] || cap(b.k)) + (t ? (b.k === 'farm' ? ' outside ' : ' of ') + t.n : ''); if (b.k === 'house') title = head ? `${head.n}'s house` : b.ruin ? `An old house in ${t ? t.n : 'nowhere'}` : `An empty house in ${t ? t.n : 'nowhere'}`; else if (b.f2 && S.faiths[b.f2]) title = `${NAMES[b.k] || cap(b.k)} to ${S.faiths[b.f2].n.replace(/^The /, 'the ')}`; else if (b.ruin) title = 'What is left of ' + title.replace(/^The /, 'the ').replace(/^A /, 'a ');
      if (b.k === 'house') merge(P.House, 'House.why', p => p.why(b, home)); else merge(P.Works, 'Works.why', p => p.why(b.k, plot(i, b), facts(i, b, b.k)));
      if (!why.length) add(b.y, b.k === 'house' ? 'Built by a family that needed a roof.' : b.k === 'farm' ? `Ploughed because ${t ? t.n : 'the town'} had more mouths than wheat.` : `Built by the people of ${t ? t.n : 'the town'}.`);
      const ty = { market: ['market'], temple: ['temple'], shrine: ['belief'], wonder: ['wonder'], well: ['start', 'found', 'split', 'landed'] }[b.k]; if (ty) for (const e of S.log) if (ty.indexOf(e.ty) >= 0 && e.T.indexOf(b.t) >= 0 && (e.y === b.y || b.k === 'well')) add(e.y, e.t, e.id);
      if (!t || t.x !== tx || t.y !== tz) here(b.y);
      if (b.ruin) { const e = t && t.ev && t.ev.abandon && Sim.event(t.ev.abandon); add(b.ruin, e ? e.t : 'Nobody has lived here since.', e ? e.id : 0); }
      why.sort((p, q) => p.y - q.y); return { kind: b.k, id: b.id, title, i, t: b.t, people: who.map(p => p.id), why }; }
    if (S.rd[i]) { for (const k in S.rt) { const r = S.rt[k]; if (r.p && r.p.indexOf(i) >= 0) { const e = r.e && Sim.event(r.e), n = k.split('|').map(q => S.towns[q].n); add(e ? e.y : r.y, e ? e.t : `The road between ${n[0]} and ${n[1]}.`, e ? e.id : 0); } } if (!why.length) add(0, 'An old road. The towns that wore it in have stopped using it.'); return { kind: S.rd[i] === 2 ? 'bridge' : 'road', id: i, title: S.rd[i] === 2 ? 'A bridge' : 'A road', i, t: own, people: [], why }; }
    merge(P.Land, 'Land.why', p => p.why(i, bx, by, bz)); here(0); const ty = ter.type[i], wet = ty < 2 || ty === 7; return { kind: wet ? 'water' : 'land', id: i, title: (ter.ore[i] === 1 ? 'Rock with iron in it' : ter.ore[i] === 2 ? 'Rock with diamonds in it' : ter.tree[i] && !wet ? 'Woodland' : LANDN[ty]) + (own && S.towns[own] ? `, ${S.towns[own].n}` : ''), i, t: own, people: [], why }; }

  const City = { calm: v => { for (const n of ['Works', 'Land', 'House']) if (P[n]) P[n].calm = !!v; }, // true while years fly past: fields and gardens stop changing with the season
    W, H, N, TILE: T, SEA, faults, sig, tile, height, far, people, info, now: () => { fresh(); return now(); }, face: i => face(i, S.bl[i]), plot: i => { fresh(); return plot(i, S.bl[i] || null); }, parts: i => { fresh(); return parts(i); }, forget: i => { keep.delete(i); }, using: () => Object.keys(P).filter(n => P[n]),
    attach(sim, only) { // only: optional { Land: null } to force a stand-in, for tests
      Sim = sim; P = {}; for (const n of ['Blocks', 'Walls', 'Land', 'House', 'Works', 'Life']) { const p = only && n in only ? only[n] : need(n, './' + n.toLowerCase() + '.js'); if (p) { P[n] = p; try { p.__n = n; } catch (e) { /* frozen */ } } } begin(); return City; } };
  if (typeof module !== 'undefined') module.exports = City; else window.City = City; }
