/* Walls: turns S.walls (src/rules/walls.js) into blocks. Pure: same saved state, same blocks.

   Walls.attach(Sim)         after Sim.create or Sim.load
   Walls.sig(i)              '' where there is no wall, else a short string that changes when the wall in tile i looks different
   Walls.tile(i)             Block[] standing in tile i (never outside its 16 x 16 columns)
   Walls.gates(townId)       [{x, z, ax, tile}] middle block of every opening; ax 0 = you walk through along x, 1 = along z. Openings are 3 wide, 4 high
   Walls.has(bx, bz)         is there wall, tower or gatehouse on this column     Walls.near(bx, bz)  the same, or within 3 blocks of it
   Walls.gateAt(i)           false where the wall in tile i has no opening, true where it has one (or has no wall)
   Walls.walk(townId)        [[x, y, z]] the walkway, in order, where feet go; only finished parts
   Walls.info(bx, by, bz)    {kind: 'wall', id town, title, why: [{y, t, e}]} or null
   gates, has and near never ask Land anything, so Land may call them.

   How: the ring of tiles becomes one smooth line that crosses each tile edge at a point both tiles agree on. Everything (height of the walkway,
   battlements, damage) is worked out along that line for the whole ring at once, so tiles always meet. */
(function () {
const W = 96, M = 16; let Sim = null, S0 = null, wv = -1, sv = -1, mm = -1, TI = {}, GEO = {}, SEEN = new Uint8Array(W * W);
const land = () => { if (typeof Land !== 'undefined') return Land; if (typeof module !== 'undefined' && typeof require === 'function') { try { return require('./land.js'); } catch (e) { return null; } } return null; };
let L = null; const height = (x, z) => { try { return L ? L.height(x, z) : 64; } catch (e) { return 64; } }, wetAt = (x, z) => { try { return !!(L && L.water && L.water(x, z)); } catch (e) { return false; } }, level = (x, z) => { try { return L && L.level ? L.level(x, z) : 62; } catch (e) { return 62; } };
const hash = (a, b, c) => { let h = Math.imul(a | 0, 0x9E3779B1) ^ Math.imul((b | 0) + 0x5bd1, 0x85EBCA6B) ^ Math.imul((c | 0) + 77, 0xC2B2AE35); h ^= h >>> 15; h = Math.imul(h, 0x2C1B3C6D); h ^= h >>> 13; return (h >>> 0) / 4294967296; };
const soft = (x, z, k) => { const X = Math.floor(x / 4), Z = Math.floor(z / 4), a = x / 4 - X, b = z / 4 - Z; return (hash(X, Z, k) * (1 - a) + hash(X + 1, Z, k) * a) * (1 - b) + (hash(X, Z + 1, k) * (1 - a) + hash(X + 1, Z + 1, k) * a) * b; };
const clamp = (v, a, b) => v < a ? a : v > b ? b : v, HIGH = [0, 4, 5, 6, 6], HALF = [0, .73, 1.55, 1.55, 1.55], DX = [1, 0, -1, 0], DZ = [0, 1, 0, -1];

/* ---------- the line, without asking about the land ---------- */
const drawn = (w, c) => w.f[c] !== 1 && (w.h[c] > 0 || w.s === 'build');
function fresh() {
  if (!Sim) { if (typeof window !== 'undefined' && window.Sim) Sim = window.Sim; else if (typeof module !== 'undefined' && typeof require === 'function') try { Sim = require('../rules/sim.js'); } catch (e) { return false; } } // Land may ask before anybody attached us
  const S = Sim && Sim.S(); if (!S || !S.walls) { TI = {}; S0 = null; return false; } if (S === S0 && S.walls.v === wv && S.v === sv) return true;
  const again = S !== S0; S0 = S; wv = S.walls.v; sv = S.v; mm = -1; TI = {}; SEEN.fill(0); const keep = again ? {} : GEO; GEO = {};
  for (const w of S.walls.l) { let key = w.s; for (const i of w.p) key += (S.rd[i] || 0) + '' + (S.rd[i + 1] ? 1 : 0) + (S.rd[i - 1] ? 1 : 0) + (S.rd[i + W] ? 1 : 0) + (S.rd[i - W] ? 1 : 0) + (S.bl[i] ? 'b' : ''); key += w.f.join(''); const o = keep[w.id]; GEO[w.id] = o && o.w === w && o.p === w.p && o.key === key ? o : line(w, key, S); GEO[w.id].tops = o && GEO[w.id] === o ? o.tops : null; w.p.forEach((i, c) => { const near = drawn(w, c) || (w.f[c] === 1 && !S.bl[i] && ((w.p.length > 1 && (nb(w, c, 1) >= 0 && drawn(w, nb(w, c, 1)))) || (nb(w, c, -1) >= 0 && drawn(w, nb(w, c, -1))))); if (near) { SEEN[i] = 1; (TI[i] = TI[i] || []).push([w, c]); } }); }
  return true;
}
const nb = (w, c, d) => { const n = w.p.length; if (w.o) return c + d < 0 || c + d >= n ? -1 : c + d; return (c + d + n) % n; };
function line(w, key, S) {
  const n = w.p.length, P = w.p, rd = i => S.rd[i] ? 1 : 0, tileAt = c => w.o ? (c < 0 ? w.a : c >= n ? w.b : P[c]) : P[(c + n) % n], side = (i, j) => j === i + 1 ? 0 : j === i + W ? 1 : j === i - 1 ? 2 : j === i - W ? 3 : -1;
  const X = [], Z = [], R = [], D = [], gates = [];
  const out = c => side(P[c], tileAt(c + 1)), into = c => side(tileAt(c - 1), P[c]); // directions of travel, -1 at a loose end
  const leaves = []; // per tile: sides on which a road goes out through the line; null where there is no road
  for (let c = 0; c < n; c++) { const i = P[c]; if (!rd(i)) { leaves.push(null); continue; } let a = into(c), b = out(c); if (a < 0) a = b; if (b < 0) b = a; const J = [i + 1, i + W, i - 1, i - W], o = b === a ? [(a + 3) % 4] : b === (a + 1) % 4 ? [a, (a + 3) % 4] : [], G = o.filter(r => rd(J[r])); let all = 0; for (const j of J) if (rd(j)) all++; // on a left turn both free sides are inside
    if (!G.length && all < 2) for (const r of o) if (S.bl[J[r]] && !G.length) G.push(r); leaves.push(G); } // the road went on through somebody's plot
  let F = w.f; if (!w.o && !F.some((f, c) => f === 3 || (f !== 1 && leaves[c] && leaves[c].length))) { let b = -1, bs = -1; for (let c = 0; c < n; c++) if (!F[c] && !F[(c + 1) % n] && !F[(c + n - 1) % n] && !leaves[c] && into(c) === out(c)) { const s = hash(P[c], 6, 1); if (s > bs) { bs = s; b = c; } } if (b >= 0) { F = F.slice(); F[b] = 3; } } // the only road was moved: everybody still needs a way out
  const cross = (c, r) => { // where the line crosses from tile c to the next, 0..15 along the shared edge
    const i = tileAt(c), j = tileAt(c + 1), ax = r % 2, o = r === 0 || r === 3 ? -1 : 1; // the outside is on the left hand: -z going +x, +x going +z, +z going -x, -x going -z
    const push = q => { const m = w.o ? q : (q + n) % n; return m >= 0 && m < n && leaves[m] && !leaves[m].length; }; if ((rd(i) && rd(j)) || push(c) || push(c + 1)) return ax === 0 ? (r === 0 ? 3 : 12) : (r === 1 ? 12 : 3); // a road runs the same way: keep to the outside of it
    const st = q => { const m = w.o ? q : (q + n) % n; if (m < 0 || m >= n) return 0; const a = side(tileAt(m - 1), P[m]), b = side(P[m], tileAt(m + 1)); return a === b && (F[m] === 3 || (leaves[m] && leaves[m].length)); }; if (st(c) || st(c + 1)) return 8;
    return 5 + Math.floor(hash(Math.min(i, j), Math.max(i, j), 5) * 6); };
  for (let c = 0; c < n; c++) {
    let b = out(c), a = into(c); if (a < 0 && b < 0) a = b = 0; else if (a < 0) a = b; else if (b < 0) b = a; const x0 = P[c] % W * M, z0 = (P[c] / W | 0) * M, edge = (r, u, end) => r === 0 ? [end ? M : 0, u + .5] : r === 2 ? [end ? 0 : M, u + .5] : r === 1 ? [u + .5, end ? M : 0] : [u + .5, end ? 0 : M];
    const pa = tileAt(c - 1) >= 0 && into(c) >= 0 ? cross(c - 1, a) : 8, pb = tileAt(c + 1) >= 0 && out(c) >= 0 ? cross(c, b) : 8, A = edge(a, pa, 0), E = edge(b, pb, 1), k = a === b ? 6 : 6.5, C = [A[0] + DX[a] * k, A[1] + DZ[a] * k], F = [E[0] - DX[b] * k, E[1] - DZ[b] * k];
    for (let q = 0; q < 24; q++) { const t = (q + .5) / 24, s = 1 - t, m0 = s * s * s, m1 = 3 * s * s * t, m2 = 3 * s * t * t, m3 = t * t * t; X.push(x0 + A[0] * m0 + C[0] * m1 + F[0] * m2 + E[0] * m3); Z.push(z0 + A[1] * m0 + C[1] * m1 + F[1] * m2 + E[1] * m3); }
  }
  const N = X.length, at = q => w.o ? clamp(q, 0, N - 1) : (q + N) % N, TX = [], TZ = []; let run = 0; for (let q = 0; q < N; q++) { const a = at(q - 1), b = at(q + 1), dx = X[b] - X[a], dz = Z[b] - Z[a], l = Math.hypot(dx, dz) || 1; TX.push(dx / l); TZ.push(dz / l); if (q) run += Math.hypot(X[q] - X[q - 1], Z[q] - Z[q - 1]); R.push(run); }
  for (let c = 0; c < n; c++) { // openings: where a road leaves through the line, or where people said a gate should be
    const i = P[c], x0 = i % W * M, z0 = (i / W | 0) * M, a = into(c), b = out(c); if (w.f[c] === 1) continue; let g = null;
    if (rd(i)) { const arms = leaves[c];
      let bd = 1.3; for (const slack of [.6, .8]) if (!g) for (const r of arms) for (let s = -4; s <= 8; s += .5) { const x = 8.5 + DX[r] * s, z = 8.5 + DZ[r] * s; for (let q = c * 24; q < c * 24 + 24; q++) { const al = Math.abs(TX[q] * DX[r] + TZ[q] * DZ[r]); if (al > slack) continue; const d = Math.hypot(X[q] - x0 - x, Z[q] - z0 - z) + al * .5; if (d < bd) { bd = d; g = { x: x0 + Math.floor(x), z: z0 + Math.floor(z), ax: r % 2 }; } } } }
    else if (F[c] === 3) g = { x: x0 + 8, z: z0 + 8, ax: (b < 0 ? a : b) % 2 ? 0 : 1 };
    if (g) { const lx = clamp(g.x - x0, 5, 10), lz = clamp(g.z - z0, 5, 10); if (g.ax) { g.x = g.x; g.wide = Math.min(4, g.x - x0, 15 - (g.x - x0)); g.z = z0 + clamp(g.z - z0, 2, 13); } else { g.wide = Math.min(4, g.z - z0, 15 - (g.z - z0)); g.x = x0 + clamp(g.x - x0, 2, 13); } g.c = c; g.tile = i; g.wide = Math.max(2, g.wide); gates.push(g); }
  }
  // towers stand at bends and now and then along the straight, never two together
  const isG = c => gates.some(g => g.c === c), score = c => { const m = w.o ? c : (c + n) % n; if (m < 0 || m >= n || w.f[m] || rd(P[m]) || isG(m)) return -1; const l = nb(w, m, -1), r = nb(w, m, 1); return hash(P[m], 3, 9) + (into(m) !== out(m) ? .35 : 0) + ((l >= 0 && w.f[l] === 1) || (r >= 0 && w.f[r] === 1) ? 2 : 0); }, tow = {};
  for (let c = 0; c < n; c++) { const s = score(c); if (s > .45 && s > score(c - 1) && s >= score(c + 1)) { const q = c * 24 + 12; tow[c] = { x: Math.floor(X[q]), z: Math.floor(Z[q]), q }; } }
  return { w, p: w.p, key, n, N, X, Z, TX, TZ, R, gates, gc: gates.reduce((o, g) => { o[g.c] = g; return o; }, {}), tow, tops: null, at };
}
const val = (G, a, q) => { // a value kept per tile, eased from the middle of one tile to the middle of the next
  const w = G.w, c = Math.floor(q / 24), f = (q % 24 + .5) / 24 - .5, m = nb(w, c, f < 0 ? -1 : 1), v = a[c]; if (m < 0) return v; const o = w.f[m] === 1 ? v : a[m]; return v + (o - v) * Math.abs(f); };

/* ---------- how high, once the land is known ---------- */
function tops(G) {
  const key = lkey(G); if (G.tops && G.tops.key === key) return G.tops; const { N, X, Z, TX, TZ, w, at } = G, T = new Float64Array(N), on = new Uint8Array(N), lo = new Float64Array(N);
  for (let q = 0; q < N; q++) { const c = Math.floor(q / 24), x = X[q], z = Z[q], nx = -TZ[q] * 1.6, nz = TX[q] * 1.6; let g = -99, l = 999; for (const s of [-1, 0, 1]) { const bx = Math.floor(x + nx * s), bz = Math.floor(z + nz * s); let v = height(bx, bz); l = Math.min(l, v); if (wetAt(bx, bz)) v = Math.max(v, level(bx, bz)); g = Math.max(g, v); } T[q] = g + HIGH[w.m]; lo[q] = l; on[q] = drawn(w, c) ? 1 : 0; }
  for (const g of G.gates) { let gy = -99; for (let b = -3; b <= 3; b++) for (let a = -1; a <= 1; a++) gy = Math.max(gy, height(g.x + (g.ax ? a : b), g.z + (g.ax ? b : a))); g.y = gy; for (let q = g.c * 24; q < g.c * 24 + 24; q++) if (Math.hypot(X[q] - g.x - .5, Z[q] - g.z - .5) < 6) T[q] = Math.max(T[q], gy + 6); }
  for (let c = 0; c < G.n; c++) if (w.f[c] === 1 && !(S0.bl[w.p[c]])) for (const d of [-1, 1]) { const m = nb(w, c, d); if (m < 0 || !drawn(w, m)) continue; let wet = 0; for (let s = 0; s < 24 && wet < 4; s++) { const q = c * 24 + (d < 0 ? s : 23 - s); if (wetAt(Math.floor(X[q]), Math.floor(Z[q]))) wet++; on[q] = 1; } } // carry on into the sea's tile until feet get wet
  const K = .5; for (let r = 0; r < (w.o ? 1 : 2); r++) { for (let q = w.o ? 1 : 0; q < N; q++) { const a = at(q - 1), d = Math.hypot(X[q] - X[a], Z[q] - Z[a]) * K; if (T[a] - d > T[q]) T[q] = T[a] - d; } for (let q = N - (w.o ? 2 : 1); q >= 0; q--) { const a = at(q + 1), d = Math.hypot(X[q] - X[a], Z[q] - Z[a]) * K; if (T[a] - d > T[q]) T[q] = T[a] - d; } }
  for (let q = 0; q < N; q++) T[q] = Math.round(T[q] * 2) / 2;
  const sum = []; for (let c = 0; c < G.n; c++) { let h = 7; for (let q = c * 24; q < c * 24 + 24; q++) h = Math.imul(h, 31) + T[q] * 2 + on[q] * 999 | 0; for (const q of [0, 8, 16, 23]) h = Math.imul(h, 31) + Math.round(X[c * 24 + q] * 16) + Math.round(Z[c * 24 + q] * 16) * 7 | 0; const t = G.tow[c]; if (t) h = Math.imul(h, 31) + t.q | 0; const g = G.gc[c]; if (g) h = Math.imul(h, 31) + g.x * 7 + g.z * 131 + g.ax + g.y | 0; sum.push(h); }
  return G.tops = { key, T, on, lo, sum };
}
function lkey(G) { if (G.lk !== undefined && G.lm === sv + '/' + S0.m) return G.lk; let h = 7; if (L && L.sig) for (const i of G.p) { const s = String(L.sig(i)); for (let k = 0; k < s.length; k++) h = Math.imul(h, 31) + s.charCodeAt(k) | 0; } G.lm = sv + '/' + S0.m; return G.lk = h; }

const old = w => w.s === 'up' || w.s === 'left' ? Math.floor(clamp((S0.m / 12 - (w.k || w.y)) / 20, 0, 5)) : 0; // moss comes in steps of twenty years, so tiles are not repainted every month

/* ---------- blocks ---------- */
function near(i, bx, bz, G, c, out) { // closest point of the line: fills out = [distance, sample, side: + is outside]
  let bd = 1e6, bq = -1; const { X, Z, w } = G; for (let d = -1; d <= 1; d++) { const m = d ? nb(w, c, d) : c; if (m < 0) continue; for (let q = m * 24 + 1, e = q + 23; q < e; q += 3) { const dx = X[q] - bx, dz = Z[q] - bz, v = dx * dx + dz * dz; if (v < bd) { bd = v; bq = q; } } } // every third point first
  if (bq < 0 || bd > 64) return false; for (const q of [bq - 1, bq + 1]) { const dx = X[q] - bx, dz = Z[q] - bz, v = dx * dx + dz * dz; if (v < bd) { bd = v; bq = q; } }
  if (bq < 0) return false; out[0] = Math.sqrt(bd); out[1] = bq; out[2] = (bx - X[bq]) * G.TZ[bq] - (bz - Z[bq]) * G.TX[bq]; return true;
}
const PAL = { // [body, body, body, moss, broken, stairs, slab, pillar]
  2: ['cobble', 'cobble', 'andesite', 'mossy', 'mossy', 'cobble', 'cobble', 'cobble'], 3: ['stonebrick', 'stonebrick', 'stonebrick', 'mossbrick', 'crackbrick', 'stonebrick', 'stonebrick', 'polandesite'], 4: ['sandstone', 'sandstone', 'smoothsand', 'sandstone', 'sand', 'sandstone', 'cutsand', 'cutsand'] };
function tile(i) {
  if (!fresh() || !TI[i]) return []; if (!L) L = land(); const out = [], used = {}; for (const [w, c] of TI[i]) one(i, w, c, out, used); return out;
}
function one(i, w, c, out, used) {
  const G = GEO[w.id], K = tops(G), { T, on } = K, S = S0, x0 = i % W * M, z0 = (i / W | 0) * M, mat = w.q[c] || w.m, P = PAL[mat], wood = mat === 1, hw = HALF[mat], tower = w.h[c] >= 9 && G.tow[c], gate = G.gc[c], r = [0, 0, 0], age = old(w) * 20, clan = S.clans[(S.towns[w.t] || {}).clan], col = clan && !w.x ? clan.col : null;
  const mossy = clamp((age - 12) / 160, 0, .45), log = ['oaklog', 'sprucelog', 'darklog'][w.id % 3], plank = ['oak', 'spruce', 'dark'][w.id % 3];
  const B = {}, put = (x, y, z, t, s, q, cc) => { if (x < x0 || z < z0 || x > x0 + 15 || z > z0 + 15) return; const b = { x, y, z, t, s: s || '', r: q || 0 }; if (cc) b.c = cc; B[x + ',' + y + ',' + z] = b; }, get = (x, y, z) => B[x + ',' + y + ',' + z], del = (x, y, z) => { delete B[x + ',' + y + ',' + z]; };
  const skin = (x, y, z, d) => { const h = hash(x, y, z), m = mossy + d * .045 * (h > .5 ? 1.4 : .7); return hash(x, z, y + 9) < m ? (hash(y, x, z) < .7 ? P[3] : P[4]) : P[h < .4 ? 0 : h < .78 ? 1 : 2]; };
  const horiz = q => Math.abs(G.TX[q]) >= Math.abs(G.TZ[q]), arc = q => G.R[q];
  const dmg = q => val(G, w.d, q), lev = q => w.f[c] === 1 ? 9 : val(G, w.h, q);
  const topOf = (x, z, q, g) => { const l = lev(q), d = dmg(q), full = T[q]; let t = full; if (l < 8.95) t = g + (full - g) * Math.max(0, l / 9 + (soft(x, z, 3) - .5) * .16); if (d > 1.5) { const s = soft(x, z, 11); t -= Math.max(0, (d - 1.5) / 7.5 - s * .75) * (full - g) * 1.9; } return t; };
  // the body
  for (let z = z0; z < z0 + M; z++) for (let x = x0; x < x0 + M; x++) {
    if (!near(i, x + .5, z + .5, G, c, r)) continue; const [d, q, side] = r; if (d > hw + 1.35 || !on[q]) continue; if ((w.o && (q === 0 || q === G.N - 1)) && d > hw) continue; const g = height(x, z), wet = wetAt(x, z), wl = wet ? level(x, z) : g;
    if (d > hw) { // just inside or outside: firing step for a palisade, scaffolding while it goes up
      if (wood && side < 0 && lev(q) > 8.95 && dmg(q) < 4 && !(gate && Math.abs(gate.ax ? x - gate.x : z - gate.z) < 3)) { const y = Math.floor(T[q]) - 2; if (y > g + 1) { put(x, y, z, plank, 'sl', 1); if (Math.floor(arc(q)) % 5 === 0 && d > hw + .5) for (let v = g + 1; v < y; v++) put(x, v, z, plank, 'fe'); } }
      else if (!wood && w.s === 'build' && w.h[c] > 0 && w.h[c] < 9 && side < 0 && d < hw + 1.05) { const y = Math.floor(g + (T[q] - g) * clamp(lev(q) / 9, 0, 1)); if (y > g + 1) { put(x, y, z, 'spruce', 'sl', 1); if (Math.floor(arc(q)) % 4 === 0) for (let v = g + 1; v < y; v++) put(x, v, z, 'spruce', 'fe'); } } continue; }
    if (lev(q) < .4) { if (w.s === 'build' && Math.floor(arc(q)) % 6 === 0 && d < .5) { put(x, g + 1, z, 'oak', 'fe'); } continue; }
    const t = topOf(x, z, q, g), D = dmg(q), whole = lev(q) > 8.95 && t >= T[q] - .01; let y1 = Math.floor(t); if (whole && y1 < g + 2) y1 = g + 2; const y0 = g + 1;
    if (wood) { const tip = whole ? y1 + (hash(Math.floor(arc(q)), w.id, 2) < .5 ? 0 : -1) : y1; for (let y = y0; y <= tip; y++) put(x, y, z, hash(x, z, 4) < D * .05 ? 'darklog' : log); if (whole && D < 5) put(x, tip + 1, z, plank, 'fe'); continue; }
    for (let y = y0; y <= y1; y++) put(x, y, z, y === y0 && mat === 3 ? (hash(x, y, z) < .3 ? 'cobble' : skin(x, y, z, D)) : skin(x, y, z, D));
    if (whole) { const half = T[q] - Math.floor(T[q]) >= .5; if (side > .6) { put(x, y1 + 1, z, skin(x, y1 + 1, z, D)); if (Math.floor(arc(q) / 2) % 2 === 0) put(x, y1 + 2, z, mat === 2 ? P[6] : skin(x, y1 + 2, z, D), mat === 2 ? 'sl' : ''); else if (half) put(x, y1 + 2, z, P[6], 'sl'); } else if (half) put(x, y1 + 1, z, P[6], 'sl'); }
    else if (t - y1 > .5 && y1 >= y0) put(x, y1 + 1, z, P[6], 'sl');
    if (D > 3 && y1 - y0 < 2 && hash(x, z, 21) < .3) put(x, y1 + 1, z, 'tallgrass', 'x');
  }
  // a water gate: open below, with bars, so the river does not notice
  if (w.f[c] === 2) { const J = Object.keys(B).map(k => B[k]); for (const b of J) if (wetAt(b.x, b.z)) { const wl = level(b.x, b.z); if (b.y <= wl + 2) { if (near(i, b.x + .5, b.z + .5, G, c, r) && r[0] < .72 && lev(r[1]) > 8.9 && b.y > wl - 2) put(b.x, b.y, b.z, 'bars', 'pl', horiz(r[1]) ? 0 : 1); else del(b.x, b.y, b.z); } } }
  // steps up to the walkway, on the inside
  const pv = nb(w, c, -1), stairs = !gate && !tower && !wood && w.f[c] === 0 && w.h[c] >= 9 && w.d[c] < 5 && !w.o && ((pv >= 0 && G.gc[pv]) || hash(i, 8, 8) < .2);
  if (stairs) { let q0 = c * 24 + 3, H = Math.floor(T[q0]); for (let z = z0; z < z0 + M; z++) for (let x = x0; x < x0 + M; x++) { if (!near(i, x + .5, z + .5, G, c, r)) continue; const [d, q, side] = r; if (side >= 0 || d <= hw || d > hw + 1.75 || q < q0 || q >= c * 24 + 24) continue; const g = height(x, z), f = (arc(q) - arc(q0)), y = Math.min(Math.floor(T[q]), H - Math.floor(f)); if (y <= g || wetAt(x, z)) continue; for (let v = g + 1; v < y; v++) put(x, v, z, skin(x, v, z, 0)); const h = horiz(q); put(x, y, z, P[5], Math.max(Math.abs(G.TX[q]), Math.abs(G.TZ[q])) > .93 ? 'st' : '', h ? (G.TX[q] > 0 ? 2 : 0) : (G.TZ[q] > 0 ? 3 : 1)); } }
  // towers
  if (tower) { const D = w.d[c], R = wood ? 1 : 3, round = mat === 2, q = tower.q, base = Math.floor(T[q]), up = wood ? 3 : 4, X = clamp(tower.x, x0 + R, x0 + 15 - R), Z = clamp(tower.z, z0 + R, z0 + 15 - R), into = (x, z) => !round || (x - X) * (x - X) + (z - Z) * (z - Z) <= 11, ruin = Math.max(0, D - 3) * 1.1;
    for (let z = Z - R; z <= Z + R; z++) for (let x = X - R; x <= X + R; x++) { if (!into(x, z)) continue; const g = height(x, z), edge = Math.abs(x - X) === R || Math.abs(z - Z) === R || !into(x + 1, z) || !into(x - 1, z) || !into(x, z + 1) || !into(x, z - 1), corner = Math.abs(x - X) === R && Math.abs(z - Z) === R, topY = base + up - Math.floor(ruin * (.5 + soft(x, z, 31)));
      if (wood) { for (let y = g + 1; y <= base + 1; y++) if (corner || y === base + 1 || get(x, y, z)) put(x, y, z, y === base + 1 ? plank : log); if (D < 5) { if (edge) put(x, base + 2, z, plank, 'fe'); if (corner) { put(x, base + 3, z, plank, 'fe'); put(x, base + 4, z, plank, 'fe'); } put(x, base + 5, z, plank, 'sl'); } continue; }
      for (let y = g + 1; y <= topY; y++) { let wall = edge || y <= base; if (y > base && y <= base + 2 && edge && near(i, x + .5, z + .5, G, c, r) && r[0] < 1.1 && D < 6) { wall = false; } if (y === base + up) wall = true; if (wall) put(x, y, z, corner && mat !== 2 ? P[7] : skin(x, y, z, D)); else del(x, y, z); }
      if (D < 4) { if (edge && (corner || (x + z) % 2 === 0)) put(x, topY + 1, z, round ? P[6] : skin(x, topY + 1, z, D), round ? 'sl' : ''); }
      if (edge && !corner && D < 5 && (x === X || z === Z)) { const y = base - 2; if (y > g + 2) { del(x, y, z); put(x, y, z, 'bars', 'pl', x === X ? 0 : 1); } } }
    if (!wood && D < 4) { put(X, base + 1, Z, 'lantern', 'la'); if (col) { for (let y = 1; y <= 3; y++) put(X, base + up + y, Z, 'oak', 'fe'); put(X + 1, base + up + 3, Z, 'wool', 'pl', 0, col); put(X + 2, base + up + 3, Z, 'wool', 'pl', 0, col); put(X + 1, base + up + 2, Z, 'wool', 'pl', 0, col); } } }
  for (const e of [-1, 1]) { const m = nb(w, c, e), g = m >= 0 && m !== c ? G.gc[m] : null; if (g) for (let a = -1; a <= 1; a++) for (let b = -4; b <= 4; b++) { const x = g.x + (g.ax ? a : b), z = g.z + (g.ax ? b : a); if (x < x0 || z < z0 || x > x0 + 15 || z > z0 + 15) continue; for (let y = height(x, z) + 1; y <= g.y + 4; y++) del(x, y, z); } } // a gate close to the edge of the next tile
  // the gatehouse
  if (gate) gatehouse();
  function gatehouse() {
    const l = w.h[c], D = w.d[c], g = gate, y = g.y, wide = g.wide, deep = wood ? 0 : 2, at = (a, b) => g.ax ? [g.x + a, g.z + b] : [g.x + b, g.z + a], sill = y + 5, roof = wood ? sill : Math.max(sill + 1, Math.floor(T[g.c * 24 + 12])), full = l >= 9;
    for (let a = -1; a <= 1; a++) for (let b = -8; b <= 8; b++) { const [x, z] = at(a, b); for (let v = 1; v < 60; v++) { const h = height(x, z); if (h + v > (full ? y + 4 : y + 40)) break; if (Math.abs(b) <= 4 || get(x, h + v, z)) del(x, h + v, z); } } // nothing in the way of the cart
    const tall = roof + 2, rise = v => y + 1 + (v - y) * l / 9;
    for (let a = -wide; a <= wide; a++) for (let b = -deep; b <= deep; b++) { const [x, z] = at(a, b), gr = height(x, z), post = Math.abs(a) >= 2; const cap = Math.floor(full ? (post && wide > 2 && Math.abs(b) === deep ? tall : roof) : rise(roof)) - (D > 3 ? Math.floor((D - 3) * soft(x, z, 40) * 1.6) : 0);
      if (wood) { if (Math.abs(a) === 2) { for (let v = gr + 1; v <= Math.min(cap, sill + 1); v++) put(x, v, z, log); if (full) put(x, sill + 2, z, 'lantern', 'la'); } else if (Math.abs(a) < 2 && full && D < 6) { put(x, sill, z, log, '', g.ax ? 1 : 2); if (a) put(x, sill + 1, z, plank, 'fe'); } continue; }
      if (post) for (let v = gr + 1; v <= cap; v++) put(x, v, z, Math.abs(a) === wide && Math.abs(b) === deep && mat !== 2 ? P[7] : skin(x, v, z, D)); else if (full && D < 8) { for (let v = sill; v <= cap; v++) put(x, v, z, skin(x, v, z, D)); if (a && D < 6) put(x, sill - 1, z, P[5], 'st', (g.ax ? (a < 0 ? 2 : 0) : (a < 0 ? 3 : 1)) + 4); if (b === 0 && !a) put(x, sill - 1, z, 'bars', 'pl', g.ax ? 0 : 1); }
      if (full && D < 4 && (Math.abs(b) === deep || Math.abs(a) === wide) && (a + b + 16) % 2 === 0) put(x, cap + 1, z, mat === 2 ? P[6] : skin(x, cap + 1, z, D), mat === 2 ? 'sl' : ''); }
    if (full && !wood && D < 5) for (const e of [-1, 1]) { const f = g.ax ? (e < 0 ? 3 : 1) : (e < 0 ? 2 : 0); for (const a of [-2, 2]) { const [x, z] = at(a, e * (deep + 1)); if (wide > 2 && col && !get(x, y + 5, z)) put(x, y + 5, z, 'banner', '', f, col); if (!get(x, y + 3, z)) put(x, y + 3, z, 'walltorch', '', f); } }
  }
  for (const k in B) if (!used[k]) { used[k] = 1; out.push(B[k]); }
}

/* ---------- questions ---------- */
function hit(bx, bz, more) { if (!fresh()) return false; const i = (bx >> 4) + (bz >> 4) * W, A = TI[i]; if (!A) return false; const r = [0, 0, 0]; for (const [w, c] of A) { if (w.f[c] === 1) continue; const G = GEO[w.id], t = G.tow[c], g = G.gc[c]; if (near(i, bx + .5, bz + .5, G, c, r) && r[0] <= HALF[w.m] + more) return true; if (t && Math.max(Math.abs(bx - t.x), Math.abs(bz - t.z)) <= 3 + more) return true; if (g && Math.abs(g.ax ? bx - g.x : bz - g.z) <= g.wide + more && Math.abs(g.ax ? bz - g.z : bx - g.x) <= 2 + more) return true; } return false; }
const Walls = {
  attach(sim) { Sim = sim; S0 = null; GEO = {}; TI = {}; L = land(); return Walls; },
  sig(i) { if (!fresh() || !SEEN[i]) return ''; const A = TI[i]; if (!A) return ''; if (!L) L = land(); let s = ''; for (const [w, c] of A) { const G = GEO[w.id], K = tops(G); s += w.id + w.s + (w.x ? 'x' : (S0.clans[S0.towns[w.t].clan] || {}).col) + old(w); for (const d of [-1, 0, 1]) { const m = d ? nb(w, c, d) : c; if (m >= 0) s += ',' + w.h[m] + w.d[m] + w.q[m] + K.sum[m]; } } return s; },
  tile, has: (x, z) => hit(x, z, .2), near: (x, z) => hit(x, z, 3),
  gates(t) { const o = []; if (!fresh()) return o; for (const w of S0.walls.l) if (w.t === t && !w.o) for (const g of GEO[w.id].gates) if (drawn(w, g.c)) o.push({ x: g.x, z: g.z, ax: g.ax, tile: g.tile }); return o; },
  gateAt(i) { if (!fresh() || !TI[i]) return false; for (const [w, c] of TI[i]) if (w.f[c] !== 1 && !GEO[w.id].gc[c]) return false; return true; }, // may a lane cross the wall here
  walk(t) { const o = []; if (!fresh()) return o; if (!L) L = land(); for (const w of S0.walls.l) if (w.t === t && !w.o && !w.x && w.m !== 1) { const G = GEO[w.id], K = tops(G); for (let q = 0; q < G.N; q += 3) { const c = Math.floor(q / 24); if (K.on[q] && w.h[c] >= 9 && w.d[c] < 3) o.push([Math.floor(G.X[q]), Math.ceil(K.T[q]) + 1, Math.floor(G.Z[q])]); } } return o; },
  info(bx, by, bz) { if (!hit(bx, bz, .9)) return null; const [w] = TI[(bx >> 4) + (bz >> 4) * W][0], t = S0.towns[w.t] || {}, nm = ['', 'palisade', 'wall', 'wall', 'wall'][w.m]; return { kind: 'wall', id: w.t, title: w.x ? `What is left of the ${nm} at ${t.n}` : w.o ? `The old ${nm} of ${t.n}` : w.s === 'build' ? `The ${nm} of ${t.n}, unfinished` : `The ${nm} of ${t.n}`, why: w.why.filter(Boolean).map(q => ({ y: q[0], t: q[1], e: q[2] })) }; },
  _geo: id => GEO[id], _tops: id => { if (!L) L = land(); return tops(GEO[id]); } };
if (typeof module !== 'undefined') module.exports = Walls; else window.Walls = Walls;
})();
