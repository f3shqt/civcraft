/* Land: the sim's 96 x 96 tiles as block terrain, 1536 x 1536. Pure: same saved state, same blocks. No Math.random, no Date.

   Land.attach(Sim) or Land.init(ter, seed) for bare land without people.
   Land.tile(i)   {ground Int16[256] top solid y, index lx + lz*16; top string[256]; under string (next 3 layers, rock below);
                   water Uint8[256]|null; wl Int16[256]|null y of the top water block; blocks: trees, plants, bridge decks}
   Land.sig(i)    changes exactly when tile i looks different (land, roads, lanes, trees; not houses)
   Land.height / walk / wet / surface / road (bx, bz)      Land.plot(i), pad(i), face(i), plaza(i)      Land.far(i)

   How height is made: natural land -> quarry pits -> level building plots -> river valleys -> roads. Each step only bends the one before,
   fades out within 8 blocks and is worked out from world coordinates, so tiles always meet. */
(function () {
const W = 96, N = W * W, SEA = 62, B = W * 16;
const DX = [1, 0, -1, 0], DZ = [0, 1, 0, -1];
// surface materials as small numbers while working
const MAT = ['grass', 'drygrass', 'sand', 'rock', 'snow', 'gravel', 'clay', 'coarse', 'dirt', 'path', 'cobble', 'stonebrick', 'stone', 'ironore', 'diamondore', 'mossy', 'podzol', 'leaflitter'];
const GRASS = 0, DRY = 1, SAND = 2, ROCK = 3, SNOW = 4, GRAVEL = 5, CLAY = 6, COARSE = 7, DIRT = 8, PATH = 9, COBBLE = 10, BRICK = 11, STONE = 12, IRON = 13, DIAMOND = 14, MOSSY = 15, PODZOL = 16;
const UNDER = ['dirt', 'dirt', 'sand', 'rock', 'rock', 'gravel', 'clay', 'dirt', 'dirt', 'dirt', 'dirt', 'dirt', 'rock', 'rock', 'rock', 'rock', 'dirt'];

let Sim = null, T = null, seed = 0, tab = null, S0 = null;
let fl, fm, fd, fk, fs, fy, ft;            // smoothed fields per tile: land height, land or sea, depth, rock, snow, dry, trees
let wood; const kindOf = i => kindT[i] && kindT[i] < 98 ? kindT[i] : wood[i];
let natC, padC, RL, rpar, rsegs, isRiver;  // natural height at tile centres, plot heights, river levels
let cache, trees;                          // tile caches

/* ---------- numbers ---------- */
const clamp = (v, a, b) => v < a ? a : v > b ? b : v;
const smooth = t => t <= 0 ? 0 : t >= 1 ? 1 : t * t * (3 - 2 * t);
function hash(a, b, c) { let h = seed ^ Math.imul(a + 0x1b3, 0x9E3779B1) ^ Math.imul(b + 0x5d7, 0x85EBCA6B) ^ Math.imul(c + 11, 0xC2B2AE35); h = Math.imul(h ^ h >>> 15, 0x2C1B3C6D); h = Math.imul(h ^ h >>> 12, 0x297A2D39); return (h ^ h >>> 15) >>> 0; }
const h1 = (a, b, c) => hash(a, b, c) / 4294967296;
function noise(x, z) { // value noise -1..1, repeats every 128 cells
  const X = Math.floor(x), Z = Math.floor(z); let u = x - X, v = z - Z; u = u * u * (3 - 2 * u); v = v * v * (3 - 2 * v);
  const x0 = X & 127, x1 = X + 1 & 127, z0 = (Z & 127) << 7, z1 = (Z + 1 & 127) << 7, a = tab[x0 + z0], b = tab[x1 + z0], c = tab[x0 + z1], d = tab[x1 + z1];
  return a + (b - a) * u + (c + (d - c) * u - a - (b - a) * u) * v;
}
const W9 = new Float64Array(9), I9 = new Int32Array(9);
function weights(x, z) { // quadratic spline over 3 x 3 tiles: smooth, and strongest on the tile itself
  const tx = x / 16, tz = z / 16, X = Math.floor(tx), Z = Math.floor(tz), f = tx - X, g = tz - Z;
  const a0 = .5 * (1 - f) * (1 - f), a2 = .5 * f * f, a1 = 1 - a0 - a2, b0 = .5 * (1 - g) * (1 - g), b2 = .5 * g * g, b1 = 1 - b0 - b2;
  const x0 = clamp(X - 1, 0, 95), x1 = clamp(X, 0, 95), x2 = clamp(X + 1, 0, 95), z0 = clamp(Z - 1, 0, 95) * W, z1 = clamp(Z, 0, 95) * W, z2 = clamp(Z + 1, 0, 95) * W;
  W9[0] = a0 * b0; W9[1] = a1 * b0; W9[2] = a2 * b0; W9[3] = a0 * b1; W9[4] = a1 * b1; W9[5] = a2 * b1; W9[6] = a0 * b2; W9[7] = a1 * b2; W9[8] = a2 * b2;
  I9[0] = x0 + z0; I9[1] = x1 + z0; I9[2] = x2 + z0; I9[3] = x0 + z1; I9[4] = x1 + z1; I9[5] = x2 + z1; I9[6] = x0 + z2; I9[7] = x1 + z2; I9[8] = x2 + z2;
}
const mix9 = F => W9[0] * F[I9[0]] + W9[1] * F[I9[1]] + W9[2] * F[I9[2]] + W9[3] * F[I9[3]] + W9[4] * F[I9[4]] + W9[5] * F[I9[5]] + W9[6] * F[I9[6]] + W9[7] * F[I9[7]] + W9[8] * F[I9[8]];

/* ---------- natural land ---------- */
let nK = 0, nS = 0, nY = 0, nM = 0; // leftovers of the last nat() call, read by the surface step
function nat(x, z) {
  const a = noise(x / 23 + 5.3, z / 23 + 1.7), b = noise(x / 23 + 61.1, z / 23 + 40.9), c = noise(x / 8 + 17, z / 8 + 3);
  weights(x + a * 7 + c * 2, z + b * 7 - c * 2);
  const K = mix9(fk), m = mix9(fm) + a * .14 + c * .1, big = noise(x / 41 + 9, z / 41 + 77), mid = noise(x / 15 + 31, z / 15 + 8); nK = K; nS = mix9(fs) + c * .12; nY = mix9(fy) + b * .22 + c * .12; nM = m;
  if (m <= 0) { const s = smooth(-m / .75); return SEA - .1 - (1.2 + mix9(fd) * (1 + mid * .25)) * s; }
  let h = mix9(fl) - SEA + (big * 2.6 + mid * 1.3) * (.7 + K);
  if (K > .04) { // mountains: rolling ridges and rocky shoulders, without slicing slopes into sheer terraces
    const r1 = 1 - Math.abs(noise(x / 35 + 3, z / 35 + 55)), r2 = 1 - Math.abs(noise(x / 15 + 71, z / 15 + 13)), k = Math.min(1, K * 1.12);
    h += k * k * (r1 * r1 * 12 + r2 * 2.8 - 3.2) + k * c * .7;
  }
  return SEA + .35 + Math.max(.4, h) * smooth(m / .6 + .06);
}
const natAt = i => { let v = natC[i]; if (v === 0) { const t = T.type[i]; v = t < 2 ? SEA + 1 : Math.max(SEA + 1, nat((i % W) * 16 + 8, (i / W | 0) * 16 + 8)); natC[i] = v; } return v; };
function padF(i) { // the level people choose when they dig out a plot on this tile: like its surroundings, so neighbours are never far apart
  let v = padC[i]; if (v) return v; const x = i % W, z = i / W | 0; let s = 0, w = 0, lo = 0; const low = T.type[i] >= 2 && T.type[i] <= 4;
  for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { const X = x + a, Z = z + b; if (X < 0 || Z < 0 || X >= W || Z >= W) continue; const j = X + Z * W, k = (a ? 1 : 2) * (b ? 1 : 2); if (T.type[j] > 1 && (!low || T.type[j] < 5)) { s += natAt(j) * k; w += k; } if (isRiver[j]) lo = Math.max(lo, RL[j] + 1); }
  v = w ? s / w : SEA + 1; v = Math.max(v, SEA + 1.2, lo); if (T.type[i] === 7) v = RL[i] + 1; padC[i] = v; return v;
}
const padY = i => Math.round(padF(i));

/* ---------- rivers: worked out once, a tree of lines from the mountains to the sea ---------- */
const near4 = (i, r) => { const x = i % W + DX[r], z = (i / W | 0) + DZ[r]; return x < 0 || z < 0 || x >= W || z >= W ? -1 : x + z * W; };
const cross = (i, r, amp, salt) => { // where a line crosses side r of tile i: the same point seen from both tiles
  const x = i % W, z = i / W | 0, vert = r % 2 === 0, ex = r === 0 ? x + 1 : x, ez = r === 1 ? z + 1 : z, o = (h1(ex, ez, salt + (vert ? 1 : 2)) - .5) * 2 * amp;
  return vert ? [ex * 16, z * 16 + 8 + o] : [x * 16 + 8 + o, ez * 16];
};
function curve(out, a, c, b, wa, wc, wb, la, lc, lb) { // from a past c to b, as short straight pieces. Each: x0 z0 x1 z1 w0 w1 l0 l1
  let px = a[0], pz = a[1], pw = wa, pl = la; const n = 6;
  for (let k = 1; k <= n; k++) { const t = k / n, u = 1 - t, x = u * u * a[0] + 2 * u * t * c[0] + t * t * b[0], z = u * u * a[1] + 2 * u * t * c[1] + t * t * b[1], w = t < .5 ? wa + (wc - wa) * t * 2 : wc + (wb - wc) * (t * 2 - 1), l = t < .5 ? la + (lc - la) * t * 2 : lc + (lb - lc) * (t * 2 - 1); out.push([px, pz, x, z, pw, w, pl, l]); px = x; pz = z; pw = w; pl = l; }
}
function rivers() {
  isRiver = new Uint8Array(N); RL = new Int16Array(N); rpar = new Int8Array(N).fill(-1); rsegs = new Array(N).fill(null); const d = new Int16Array(N), Q = [];
  for (let i = 0; i < N; i++) if (T.type[i] === 7) isRiver[i] = 1;
  for (let i = 0; i < N; i++) if (isRiver[i]) for (let r = 0; r < 4; r++) { const j = near4(i, r); if (j >= 0 && T.type[j] < 2 && !d[i]) { d[i] = 1; rpar[i] = r; Q.push(i); } }
  for (let q = 0; q < Q.length; q++) { const i = Q[q]; for (let r = 0; r < 4; r++) { const j = near4(i, r); if (j >= 0 && isRiver[j] && !d[j]) { d[j] = d[i] + 1; rpar[j] = (r + 2) % 4; Q.push(j); } } }
  const kids = {}, flow = new Uint16Array(N);
  for (let q = Q.length - 1; q >= 0; q--) { // from the springs down: water never climbs
    const i = Q[q], v = Math.max(SEA, Math.floor(natAt(i) - 2)); RL[i] = RL[i] ? Math.min(RL[i], v) : v; flow[i]++; const p = near4(i, rpar[i]); if (isRiver[p]) { RL[p] = RL[p] ? Math.min(RL[p], RL[i]) : RL[i]; flow[p] += flow[i]; (kids[p] = kids[p] || []).push(i); } else if (RL[i] > SEA + 2) RL[i] = SEA + 2;
  }
  // a stretch may not drop faster than the land around it can hold: ease the last tiles towards the sea
  const wid = i => 1.8 + Math.min(2.8, flow[i] * .11);
  for (const i of Q) {
    const x = i % W, z = i / W | 0, C = [x * 16 + 8 + (h1(x, z, 31) - .5) * 8, z * 16 + 8 + (h1(x, z, 32) - .5) * 8], out = [], p = near4(i, rpar[i]), sea = !isRiver[p], drop = RL[i] - (sea ? SEA : RL[p]), O = cross(i, rpar[i], 4.2, 40), lo = drop > 4 ? RL[i] : (RL[i] + (sea ? SEA : RL[p])) / 2, w = wid(i), wo = sea ? w + .8 : (w + wid(p)) / 2, L = kids[i] || [];
    if (!L.length) curve(out, C, [(C[0] + O[0]) / 2, (C[1] + O[1]) / 2], O, .7, 1.3, wo, RL[i], RL[i], lo);
    for (const k of L) { const A = cross(k, rpar[k], 4.2, 40), dr = RL[k] - RL[i], la = dr > 4 ? RL[i] : (RL[i] + RL[k]) / 2; curve(out, A, C, O, (w + wid(k)) / 2, w, wo, la, RL[i], lo); }
    if (sea) { const E = [(p % W) * 16 + 8, (p / W | 0) * 16 + 8]; out.push([O[0], O[1], E[0], E[1], wo, wo + 1.5, SEA, SEA]); }
    rsegs[i] = out;
  }
}

/* ---------- start ---------- */
const blur = F => { const o = new Float32Array(N); for (let z = 0; z < W; z++) for (let x = 0; x < W; x++) { let s = 0, w = 0; for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { const X = clamp(x + a, 0, 95), Z = clamp(z + b, 0, 95), k = (a ? 1 : 2) * (b ? 1 : 2); s += F[X + Z * W] * k; w += k; } o[x + z * W] = s / w; } return o; };
function init(ter, sd) {
  T = ter; seed = sd | 0; tab = new Float32Array(16384); for (let k = 0; k < 16384; k++) tab[k] = h1(k & 127, k >> 7, 900) * 2 - 1;
  fl = new Float32Array(N); fm = new Float32Array(N); fd = new Float32Array(N); fk = new Float32Array(N); fs = new Float32Array(N); fy = new Float32Array(N); ft = new Float32Array(N);
  for (let i = 0; i < N; i++) { const t = T.type[i]; fl[i] = t < 2 ? 62.5 : 65.5 + (T.lvl[i] - 1) * 6; fm[i] = t < 2 ? -1 : 1; fd[i] = t === 0 ? 19 : t === 1 ? 4.5 : 0; fk[i] = t === 6 ? 1 : t === 5 ? .72 : 0; fs[i] = t === 6 ? 1 : 0; fy[i] = t === 4 ? 1 : 0; ft[i] = T.tree[i] ? 1 : 0; }
  { const far = new Uint8Array(N); let Q = []; for (let i = 0; i < N; i++) if (fk[i] === 0) Q.push(i); else far[i] = 99; // the deeper into the mountains, the higher
    for (let d = 1; d < 8; d++) { const q = []; for (const i of Q) for (let r = 0; r < 4; r++) { const j = near4(i, r); if (j >= 0 && far[j] === 99) { far[j] = d; q.push(j); } } Q = q; } for (let i = 0; i < N; i++) if (far[i]) { const d = Math.min(far[i], 8); fl[i] += d * 2 + d * d * .45; } }
  wood = new Uint8Array(N); for (let i = 0; i < N; i++) if (T.tree[i]) { const n = noise((i % W) / 6 + 19, (i / W | 0) / 6 + 23); wood[i] = T.tree[i] === 3 ? 3 : n > .3 ? 2 : n < -.42 ? 3 : 1; } // woods of one kind, not a mixture tile by tile
  fl = blur(blur(fl)); fd = blur(fd); natC = new Float32Array(N); padC = new Float32Array(N); rivers(); padC = new Float32Array(N); for (let i = 0; i < N; i++) padF(i);
  for (let k = 0, go = 1; k < 50 && go; k++) { go = 0; for (let i = 0; i < N; i++) if (T.type[i] > 1 && T.type[i] < 6) for (let r = 0; r < 2; r++) { const j = near4(i, r); if (j < 0 || T.type[j] < 2 || T.type[j] >= 6) continue; const lim = T.type[i] === 5 || T.type[j] === 5 ? 4 : 2.5; const d = padC[i] - padC[j], e = Math.abs(d) - lim; if (e > .05) { const a = isRiver[i] ? 0 : isRiver[j] ? 1 : T.type[i] === 5 && T.type[j] < 5 ? .88 : T.type[j] === 5 && T.type[i] < 5 ? .12 : .5, s = d > 0 ? e : -e; padC[i] -= s * a; if (!isRiver[j]) padC[j] += s * (1 - a); go = 1; } } } // plots next to each other stay within an easy climb, without mountains dragging flat ground into the air
  for (let i = 0; i < N; i++) if (T.type[i] > 1 && !isRiver[i]) { const x = i % W, z = i / W | 0; for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { const j = clamp(x + a, 0, 95) + clamp(z + b, 0, 95) * W; if (isRiver[j] && padC[i] < RL[j] + 1) padC[i] = RL[j] + 1; } if (padC[i] < SEA + 1.2) padC[i] = SEA + 1.2; }
  cache = new Array(N).fill(null); trees = new Array(N).fill(null); codes = null; order = []; plotM = new Uint8Array(N); roadT = new Uint8Array(N); wallM = new Uint8Array(N); kindT = new Uint8Array(N); markT = new Int32Array(N); sigs = new Int32Array(N); segR = new Array(N).fill(null); decks = new Uint8Array(N); key = ''; S0 = null; vv = -1; mm = -1; yy = -1; nets = {}; sigs.fill(1);
  return Land;
}
function attach(sim) { Sim = sim; S0 = null; fresh(); return Land; }

/* ---------- what people did to it: plots, roads, lanes. Brought up to date when the world has moved on ---------- */
const spC = new Uint8Array(4 * N), spW = new Float32Array(4 * N), haC = new Uint8Array(8 * N), haW = new Float32Array(8 * N); let codes = null; // road pieces: 4 spokes a tile; half sides, 2 for each middle node
const cutT = new Uint8Array(N), dugT = new Uint8Array(N); let plotM, roadT, wallM, kindT, markT, sigs, segR, decks, key, vv, mm, yy, nets, order = [], seenTer = null; // plotM: 1 plot, 2 farm, 3 plaza (well, market), 4 on water, 5 ruin, 6 a strange place
const PLAZA = { well: 1, market: 1 };
const step = (v, a) => { let k = 0; while (k < a.length && v >= a[k]) k++; return k; };
const townWear = t => t.end ? 0 : step(t.peak || t.pop || 0, [10, 18, 27, 45]); // how used its streets are, 0..4
const paving = (t, use) => { // 1 trodden grass, 2 path, 3 gravel, 4 cobble, 5 cut stone. Tools decide what they can lay, feet decide whether they bother
  const max = t.tool >= 3 ? 5 : t.tool >= 2 ? 4 : t.tool >= 1 ? 3 : 2, w = townWear(t); return clamp(Math.floor((use >= 14 ? 2.6 : use >= 6 ? 1.9 : use >= 3 ? 1.2 : .4) + w * .72), 1, max); };
function fresh() {
  if (!Sim) return; const S = Sim.S(); if (!S) return; if (S !== S0 || Sim.ter() !== seenTer) { const s = Sim; init(Sim.ter(), S.seed); Sim = s; S0 = S; seenTer = T; }
  // the year turns after month 0, because yearly rules run in the first month
  if (S.v === vv && S.m === mm) return; mm = S.m; const y = (S.m + 11) / 12 | 0, W0 = S.walls; let k = S.v + '|' + (W0 ? W0.v : 0) + '|' + (S.places ? S.places.nt : 0) + '|'; for (const t of S.tl) k += t.id + ':' + townWear(t) + t.tool + ',';
  if (k === key && y === yy) return; key = k; vv = S.v; yy = y; sync(S);
}
const faceOf = (i, b, t) => { const dx = t.x - i % W, dz = t.y - (i / W | 0), a = Math.abs(dx), c = Math.abs(dz); if (!a && !c) return 1; const alongX = a === c ? b.r4 % 2 === 0 : a > c; return alongX ? (dx > 0 ? 0 : 2) : (dz > 0 ? 1 : 3); };

/* Lanes. Nodes: 4*i + 0 the tile's corner, 1 middle of its north side, 2 middle of its west side, 3 its centre (free tiles only).
   Everybody walks from their door to the well the easiest way; where many walk, the lane gets wide and gets paved. */
const mids = (i, r) => r === 0 ? 4 * (i + 1) + 2 : r === 1 ? 4 * (i + W) + 1 : r === 2 ? 4 * i + 2 : 4 * i + 1;
const DI = new Int32Array(4 * N), PR = new Int32Array(4 * N), US = new Float32Array(4 * N);
function net(t, homes, ends, S) { // -> [[node, parent, traffic]]
  const done = [], bk = []; let want = 0; const goal = {};
  for (const i of homes) { const b = S.bl[i], n = mids(i, faceOf(i, b, t)); goal[n] = (goal[n] || 0) + (b.k === 'house' ? 1 : b.k === 'farm' ? .5 : 1.5); } for (const n of ends) goal[n] = (goal[n] || 0) + 3; for (const n in goal) want++;
  const R = 15, X0 = Math.max(1, t.x - R), X1 = Math.min(W - 2, t.x + R), Z0 = Math.max(1, t.y - R), Z1 = Math.min(W - 2, t.y + R); for (let z = Z0; z <= Z1 + 1; z++) for (let q = 4 * (X0 + z * W), e = 4 * (X1 + 1 + z * W) + 4; q < e; q++) { DI[q] = 1e6; US[q] = 0; }
  const w = t.x + t.y * W, put = (n, d, p) => { if (d < DI[n]) { DI[n] = d; PR[n] = p; (bk[d] = bk[d] || []).push(n); } }; for (let r = 0; r < 4; r++) put(mids(w, r), 0, -1);
  const side = (i, j) => { // cost of walking half a tile along the border between i and j
    const a = T.type[i], b = T.type[j]; if ((a < 2 || a === 7) && (b < 2 || b === 7)) return 1e5; let c = 8 + Math.abs(padY(i) - padY(j)) * 3; if (a < 2 || b < 2 || a === 7 || b === 7) c += 16; if (wallM[i] && wallM[j]) c += 200; if (a === 6 || b === 6) c += 10; if (!plotM[i] && !plotM[j]) c += 4; return c; };
  const thru = (i, r) => { if (plotM[i]) return 1e5; const a = T.type[i], j = near4(i, r); if (wallM[i] === 1) return 210; if (roadT[i]) return 5; if (a < 2 || a === 7) return 1e5; return (T.tree[i] ? 14 : 9) + (a >= 5 ? 8 : 0) + (j >= 0 ? Math.abs(padY(i) - padY(j)) * 2 : 0); };
  for (let d = 0; d < bk.length && d < 700 && want > 0; d++) { const q = bk[d]; if (q) for (let h = 0; h < q.length; h++) {
    const n = q[h]; if (DI[n] !== d) continue; if (US[n] < 0) continue; US[n] = -1; done.push(n); if (goal[n]) want--; const i = n >> 2, k = n & 3, x = i % W, z = i / W | 0; if (x < X0 || z < Z0 || x > X1 || z > Z1) continue;
    if (k === 0) { put(n + 1, d + side(i, i - W), n); put(n - 4 + 1, d + side(i - 1, i - 1 - W), n); put(n + 2, d + side(i, i - 1), n); put(n - 4 * W + 2, d + side(i - W, i - W - 1), n); }
    else if (k === 1) { const c = d + side(i, i - W); put(4 * i, c, n); put(4 * i + 4, c, n); put(4 * i + 3, d + thru(i, 3), n); put(4 * (i - W) + 3, d + thru(i - W, 1), n); }
    else if (k === 2) { const c = d + side(i, i - 1); put(4 * i, c, n); put(4 * (i + W), c, n); put(4 * i + 3, d + thru(i, 2), n); put(4 * (i - 1) + 3, d + thru(i - 1, 0), n); }
    else for (let r = 0; r < 4; r++) put(mids(i, r), d + thru(i, r), n);
  } }
  for (const n of done) US[n] = goal[n] || 0; const out = []; for (let h = done.length - 1; h >= 0; h--) { const n = done[h], p = PR[n]; if (US[n] > 0 && p >= 0) { US[p] += US[n]; out.push([n, p, US[n]]); } } return out;
}
function nodeAt(n) { // where a node lies in the world. Between houses the lanes only have a 4 block gap to wander in
  const i = n >> 2, k = n & 3, x = i % W, z = i / W | 0; if (k === 0) return [x * 16 + (h1(x, z, 51) - .5) * 1.6, z * 16 + (h1(x, z, 52) - .5) * 1.6];
  if (k === 3) return [x * 16 + 8 + (h1(x, z, 53) - .5) * 5, z * 16 + 8 + (h1(x, z, 54) - .5) * 5];
  const j = k === 1 ? i - W : i - 1, tight = plotM[i] || (j >= 0 && plotM[j]), o = (h1(x, z, 54 + k) - .5) * (tight ? 1.4 : 6), s = (h1(x, z, 57 + k) - .5) * (tight ? 1.2 : 0); return k === 1 ? [x * 16 + 8 + o, z * 16 + s] : [x * 16 + s, z * 16 + 8 + o];
}
const nodeH = n => { const i = n >> 2, k = n & 3; if (k === 3) { if (roadT[i] && isRiver[i]) return RL[i] + 2; if (!plotM[i] && !isRiver[i]) { const p = nodeAt(n); return Math.max(SEA + 1, nat(p[0], p[1])); } return padF(i); } if (k === 0 && i > W) return (nodeH(4 * i + 3) + nodeH(4 * (i - 1) + 3) + nodeH(4 * (i - W) + 3) + nodeH(4 * (i - W - 1) + 3)) / 4; const j = k === 1 ? i - W : i - 1; return j < 0 ? nodeH(4 * i + 3) : (nodeH(4 * i + 3) + nodeH(4 * j + 3)) / 2; };
function sync(S) {
  plotM = new Uint8Array(N); roadT = new Uint8Array(N); wallM = new Uint8Array(N); kindT = new Uint8Array(N); segR = new Array(N).fill(null); decks = new Uint8Array(N); spC.fill(0); haC.fill(0); const code = new Int32Array(N), homes = {}, q = S.places || {}, K = Sim.mod && Sim.mod('stock');
  for (const s in S.bl) { const i = +s, b = S.bl[s], ty = T.type[i]; plotM[i] = ty < 2 || ty === 7 ? 4 : b.k === 'farm' ? 2 : PLAZA[b.k] && !b.ruin ? 3 : b.ruin ? 5 : 1; const t = S.towns[b.t]; if (t && !t.end && !b.ruin) (homes[b.t] = homes[b.t] || []).push(i); }
  for (const o of S.poi || []) { const i = o.x + o.y * W; if (!plotM[i] && !S.rd[i] && T.type[i] > 1 && T.type[i] !== 7) plotM[i] = 6; } // wolf dens, old temples: level, no trees
  for (const s in S.rd) if (!plotM[s] && S.rd[s]) roadT[s] = 1;
  if (S.walls && S.walls.l) { const G = walls(); for (const w of S.walls.l) for (let n = 0; n < w.p.length; n++) { const f = w.f ? w.f[n] : 0, i = w.p[n]; if (f !== 1 && (w.h[n] > 0 || w.s === 'build')) wallM[i] = f > 1 || (G && G.gateAt ? G.gateAt(i) : S.rd[i]) ? 2 : 1; } }
  if (q.trees) for (const s in q.trees) kindT[s] = q.trees[s]; if (q.oaks) for (const o of q.oaks) kindT[o.i] = 99; if (q.golems) for (const o of q.golems) if (!kindT[o.i]) kindT[o.i] = 98;
  cutT.fill(0); dugT.fill(0); if (K && K.mark) for (let i = 0; i < N; i++) { const m = markT[i] = K.mark(i) | 0; if (m) { cutT[i] = Math.min(4, Math.ceil(K.cut(i) * 4 - .02)); dugT[i] = Math.ceil(K.dug(i) * 10); } }
  const link = (i, r, c, w) => { // lay a piece of road from the middle of tile i to its side r
    const q = 4 * i + r; if (!spC[q]) { spC[q] = c; spW[q] = w; } else { if (c > spC[q]) spC[q] = c; if (w > spW[q]) spW[q] = w; } }, ends = {};
  // roads between towns
  const isR = (x, z) => x >= 0 && z >= 0 && x < W && z < W && roadT[x + z * W];
  const cls = i => { let t = S.towns[Sim.own()[i]], d = 0; if (!t || t.end) { let b = 1e9; t = null; for (const o of S.tl) { const e = Math.abs(o.x - i % W) + Math.abs(o.y - (i / W | 0)); if (e < b) { b = e; t = o; } } d = b > 14 ? 2 : 1; } if (!t) return [1, 0]; const w = townWear(t); return [clamp(1 + w - d, 1, Math.min(t.tool >= 3 ? 4 : t.tool >= 2 ? 3 : 2, 4)), Math.min(4, step(year(S) - t.y0, [40, 120]) + (t.tool >= 2 ? 1 : 0) + (t.tool >= 3 ? 1 : 0))]; };
  for (let i = 0; i < N; i++) if (roadT[i]) {
    const x = i % W, z = i / W | 0, c = cls(i); let n = 0; decks[i] = 1 + c[1];
    for (let r = 0; r < 4; r++) if (isR(x + DX[r], z + DZ[r])) { n++; // four road tiles in a square would make a blob: leave out the south side of each square
      if (r % 2 === 0) { const X = r ? x - 1 : x; if (isR(X, z - 1) && isR(X + 1, z - 1)) continue; } link(i, r, c[0], 1.35); }
    if (n < 2) { let b = -1, bd = 1e9; for (let r = 0; r < 4; r++) { const j = near4(i, r); if (j >= 0 && plotM[j] && plotM[j] !== 4 && S.bl[j]) { const o = S.towns[S.bl[j].t], e = Math.abs(o.x - j % W) + Math.abs(o.y - (j / W | 0)); if (e < bd) { bd = e; b = r; } } } if (b >= 0) { link(i, b, c[0], 1.35); const o = S.bl[near4(i, b)].t; (ends[o] = ends[o] || []).push(mids(i, b)); } }
  }
  // lanes in towns
  const keep = {}; for (const t of S.tl) {
    const L = homes[t.id]; if (!L) continue; let h = t.x * 131 + t.y; for (const i of L) h = Math.imul(h ^ i, 0x01000193) + (plotM[i] | (S.bl[i].k === 'house' ? 8 : 0)); for (const n of ends[t.id] || []) h = Math.imul(h ^ n, 0x01000193); for (let b = -16; b <= 16; b++) for (let a = -16; a <= 16; a++) { const x = t.x + a, z = t.y + b; if (x >= 0 && z >= 0 && x < W && z < W) { const j = x + z * W; h = Math.imul(h ^ (roadT[j] + plotM[j] * 2 + wallM[j] * 16), 0x01000193); } }
    const e = nets[t.id] && nets[t.id].h === h ? nets[t.id] : { h, l: net(t, L, ends[t.id] || [], S) }; keep[t.id] = e;
    for (const [n, p, u] of e.l) { const c = paving(t, u), w = Math.min(1.95, 1.05 + u * .05), k = n & 3, m = p & 3, C = k === 3 ? n : m === 3 ? p : -1; if (C >= 0) { const i = C >> 2, o = C === n ? p : n; for (let r = 0; r < 4; r++) if (mids(i, r) === o) link(i, r, c, w); } else { const M = k ? n : p, q = 2 * M + ((k ? p : n) > M ? 1 : 0); if (!haC[q]) { haC[q] = c; haW[q] = w; } else { if (c > haC[q]) haC[q] = c; if (w > haW[q]) haW[q] = w; } } }
    for (const i of L) if (plotM[i] !== 4 && plotM[i] !== 3) { const r = faceOf(i, S.bl[i], t), m = nodeAt(mids(i, r)), x = (i % W) * 16 + 8, z = (i / W | 0) * 16 + 8, l = nodeH(mids(i, r)); (segR[i] = segR[i] || []).push([m[0], m[1], x + DX[r] * 6 + .5 * (r % 2), z + DZ[r] * 6 + .5 * (1 - r % 2), 1.1, 1, l, l, Math.min(3, paving(t, 2)), 1]); }
  } nets = keep;
  for (let q = 0; q < 8 * N; q++) if (haC[q]) { const M = q >> 1, i = M >> 2, V = q & 1 ? ((M & 3) === 1 ? 4 * i + 4 : 4 * (i + W)) : 4 * i, a = nodeAt(V), b = nodeAt(M); (segR[i] = segR[i] || []).push([a[0], a[1], b[0], b[1], haW[q], haW[q], nodeH(V), nodeH(M), haC[q], 1]); }
  for (let i = 0; i < N; i++) { // through free tiles: a bend if there are two ways out, else a small crossroads
    if (!spC[4 * i] && !spC[4 * i + 1] && !spC[4 * i + 2] && !spC[4 * i + 3]) continue; const L = []; for (let r = 0; r < 4; r++) if (spC[4 * i + r]) L.push([mids(i, r), spC[4 * i + r], spW[4 * i + r]]); const C = nodeAt(4 * i + 3), hc = nodeH(4 * i + 3), out = segR[i] = segR[i] || [], tmp = [];
    if (L.length === 2) { const a = L[0], b = L[1], c = Math.max(a[1], b[1]), w = Math.max(a[2], b[2]); curve(tmp, nodeAt(a[0]), C, nodeAt(b[0]), w, w, w, nodeH(a[0]), hc, nodeH(b[0])); for (const g of tmp) { g.push(c, 0); out.push(g); } }
    else for (const a of L) { const p = nodeAt(a[0]); out.push([C[0], C[1], p[0], p[1], a[2], a[2], hc, nodeH(a[0]), a[1], 0]); }
  }
  // sums: what each tile and its eight neighbours look like
  for (let i = 0; i < N; i++) { let h = plotM[i] + wallM[i] * 8 + kindT[i] * 64 + cutT[i] * 8192 + dugT[i] * 65536; if (T.ore[i]) h += 77777 * T.ore[i]; const b = plotM[i] === 3 ? S.bl[i] : 0; if (b) h += 131 * paving(S.towns[b.t] || { tool: 0 }, 14); if (roadT[i]) h = h * 31 + decks[i]; const L = segR[i]; if (L) for (const g of L) for (let k = 0; k < 10; k++) h = Math.imul(h ^ (g[k] * 256 | 0), 0x01000193) + k; code[i] = h | 0; }
  const ns = new Int32Array(sigs); let dirty = null; if (codes) { dirty = new Uint8Array(N); for (let i = 0; i < N; i++) if (code[i] !== codes[i]) for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { const j = i + a + b * W; if (j >= 0 && j < N) dirty[j] = 1; } } codes = code;
  for (let z = 0; z < W; z++) for (let x = 0; x < W; x++) { if (dirty && !dirty[x + z * W]) continue; let h = 7; for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { const X = x + a, Z = z + b; h = Math.imul(h ^ (X < 0 || Z < 0 || X >= W || Z >= W ? 0 : code[X + Z * W]), 0x01000193); h ^= h >>> 13; } ns[x + z * W] = h | 0; } sigs = ns;
}
const year = S => S.m / 12 | 0;

/* ---------- one tile ---------- */
let RQ = 0, RT = 0, RLv = 0, RW = 0, RC = 0, RA = 0, RM = 0;
function nearSeg(L, x, z) { // nearest line: how far outside its edge (negative = on it)
  RQ = 1e9; RM = 0; for (let k = 0; k < L.length; k++) { const g = L[k], dx = g[2] - g[0], dz = g[3] - g[1], l2 = dx * dx + dz * dz; let t = l2 ? ((x - g[0]) * dx + (z - g[1]) * dz) / l2 : 0; t = t < 0 ? 0 : t > 1 ? 1 : t; const ex = x - g[0] - dx * t, ez = z - g[1] - dz * t, w = g[4] + (g[5] - g[4]) * t, d = Math.sqrt(ex * ex + ez * ez) - w; if (d < 1.75) { const l = g[6] + (g[7] - g[6]) * t; if (l > RM) RM = l; } if (d < RQ) { RQ = d; RLv = g[6] + (g[7] - g[6]) * t; RW = w; RC = g[8] || 0; RA = Math.abs(dx) > Math.abs(dz) ? 0 : 1; } }
  return RQ;
}
function gather(A, i, reach) { // lines of this tile and its neighbours that come close enough to matter
  const out = [], x0 = i % W, z0 = i / W | 0, bx = x0 * 16, bz = z0 * 16; for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { const x = x0 + a, z = z0 + b; if (x < 0 || z < 0 || x >= W || z >= W) continue; const L = A[x + z * W]; if (L) for (const g of L) { const r = reach + Math.max(g[4], g[5]); if (Math.max(g[0], g[2]) + r >= bx && Math.min(g[0], g[2]) - r <= bx + 16 && Math.max(g[1], g[3]) + r >= bz && Math.min(g[1], g[3]) - r <= bz + 16) out.push(g); } } return out;
}
const inset = (v) => v < 2 ? 2 - v : v > 13 ? v - 13 : 0;
function geo(i) {
  const c = cache[i]; if (c && c.sig === sigs[i]) return c;
  const X = i % W, Z = i / W | 0, x0 = X * 16, z0 = Z * 16, ground = new Int16Array(256), mat = new Uint8Array(256), rmask = new Uint8Array(256), cl = new Float32Array(256); let wl = null, deck = null;
  const rv = gather(rsegs, i, 11), rd = gather(segR, i, 6), P = [], own = plotM[i];
  for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { const x = X + a, z = Z + b; if (x < 0 || z < 0 || x >= W || z >= W) continue; const p = plotM[x + z * W]; if (p && p !== 4) P.push([x * 16 + 2, z * 16 + 2, padY(x + z * W)]); }
  const flat = own && own !== 4, py = flat ? padY(i) : 0, dug = !own && T.type[i] >= 5 && T.type[i] < 7 ? dugT[i] / 10 : 0, plaza = own === 3 ? paving(S0.towns[S0.bl[i].t] || { tool: 0 }, 14) : 0;
  const ore = T.ore[i], left = ore ? 1 - dugT[i] / 10 : 0;
  for (let lz = 0; lz < 16; lz++) for (let lx = 0; lx < 16; lx++) {
    const k = lx + lz * 16, x = x0 + lx + .5, z = z0 + lz + .5, bx = x0 + lx, bz = z0 + lz; let h = nat(x, z); const kk = nK, sn = nS, dr = nY, m = nM, land = h; let pit = 0, inner = flat && lx > 1 && lx < 14 && lz > 1 && lz < 14;
    if (dug > 0) { const d = Math.max(Math.abs(lx - 7.5), Math.abs(lz - 7.5)) + noise(x / 4, z / 4) * 1.1, s = clamp(Math.floor((8.4 - d) / 1.5), 0, Math.ceil(dug * 5)); if (s > 0 && d < 7.6) { const f = Math.max(SEA + 1.4, h - s * 2.2); if (f < h) { h = f; pit = s; } } }
    // plots
    let hold = 0, Tm = 0; if (inner) { h = py; hold = 1; } else if (P.length) { let s = 0, w = 0, dm = 99; for (let q = 0; q < P.length; q++) { const p = P[q], ax = p[0] - bx > 0 ? p[0] - bx : bx - p[0] - 11 > 0 ? bx - p[0] - 11 : 0, az = p[1] - bz > 0 ? p[1] - bz : bz - p[1] - 11 > 0 ? bz - p[1] - 11 : 0, d2 = ax * ax + az * az; if (d2 >= 256) continue; const u = 1 / Math.sqrt(d2) - 1 / 16; s += p[2] * u; w += u; if (d2 < dm * dm) dm = Math.sqrt(d2); } if (w > 0) { hold = 1 - smooth((dm - 1.5) / 10); if (hold > 0) Tm = s / w; h += (Tm - h) * hold; } }
    // rivers
    let wet = 0, bank = 9, rMax = 0; if (rv.length && !inner && !(m <= 0 && h < SEA - 2)) { const wob = noise(x / 6 + 2, z / 6 + 9) * .5; nearSeg(rv, x, z); rMax = RM; const q = RQ + wob, L = Math.floor(RLv + .02); if (q < 11 && !(m <= 0 && q > 0 && L <= SEA && rMax < SEA + .9 && h < SEA)) { bank = q; if (q <= 0) { const bed = L - .7 - Math.min(2.4, -q * .85); h = L > SEA ? bed : Math.min(h, bed); wet = L; } else { const t = smooth(q / 10.5), b = Math.max(L + .2 + q * .26, SEA + .2); h = b + (Math.max(h, q < 2 ? L + .2 : h) - b) * t; if (q < 1.65 && rMax > 0) h = Math.max(h, Math.floor(rMax + .02) + .1); } } }
    // roads and lanes
    let rc = 0; if (rd.length && !(inner && !rd.length)) { const wx = noise(x / 9 + 40, z / 9 + 4) * .9, wz = noise(x / 9 + 7, z / 9 + 90) * .9, tight = P.length ? .5 : 1.3; nearSeg(rd, x + wx * tight, z + wz * tight); const q = RQ;
      if (q <= 0) { rc = RC; if (rc === 1 && h1(bx, bz, 61) < .3 + (q + 1) * .3) rc = 0; if (wet || h < SEA - .4) { if (roadT[i] || (P.length === 0)) { const y = Math.max(Math.round(nodeH(4 * i + 3)), (wet || SEA) + 1); if (!deck) deck = []; deck.push([lx, lz, y, q > -1 ? 1 : 0, RA]); rmask[k] = 9; } rc = 0; } else rmask[k] = RC; }
      if (!wet && h >= SEA - .4 && q < 6 && !inner) { const f = 1 - smooth(q / 6), v = hold > 0 ? Math.max(RLv, SEA + 1) : Math.max(SEA + 1, h + clamp(RLv - h, -3, 3)); h += (v + (Tm - v) * hold - h) * f; } }
    if (!wet && bank < 1.65 && rMax > 0 && h < Math.floor(rMax + .02) + .1) h = Math.floor(rMax + .02) + .1;
    let y = Math.round(h); if (inner) y = py; if (flat && y < SEA + 1) y = SEA + 1; if (rc && y < SEA + 1) y = SEA + 1;
    if (!wet && y < SEA) wet = SEA; if (wet && y >= wet) y = wet - 1; if (wet) { if (!wl) wl = new Int16Array(256); wl[k] = wet; }
    ground[k] = y; cl[k] = m;
    // surface
    const n1 = noise(x / 5 + 13, z / 5 + 27), rnd = h1(bx, bz, 62); let s;
    if (wet) s = wet > SEA || bank <= 0 ? (n1 > .45 ? CLAY : n1 > -.3 ? GRAVEL : SAND) : y > SEA - 5 ? (n1 > .6 ? CLAY : kk > .5 ? GRAVEL : SAND) : n1 > .15 ? GRAVEL : n1 < -.62 ? CLAY : SAND;
    else if (pit) s = rnd < .16 ? COBBLE : rnd < .3 ? GRAVEL : STONE;
    else { const type = T.type[clampTile(bx + n1 * 5, bz + noise(x / 5 + 81, z / 5 + 7) * 5)];
      if (kk > .42 + n1 * .08) s = sn > .5 || y > 112 + n1 * 5 ? SNOW : rnd < .05 ? GRAVEL : kk < .56 && n1 > .1 && y < 104 ? GRASS : ROCK;
      else if (type === 2 && y < SEA + 7 || (m < .62 + n1 * .2 && y <= SEA + 2)) s = kk > .2 && n1 > 0 ? GRAVEL : SAND;
      else if (bank < 2.2 && n1 > -.25) s = n1 > .48 ? CLAY : n1 > .1 ? GRAVEL : SAND;
      else if (dr > .5 || (dr > .4 && rnd < (dr - .4) * 10)) s = n1 > .62 ? COARSE : DRY; else { const w = ft[i] ? kindOf(i) : 0; s = w && n1 > (w === 3 || w === 6 ? .1 : .72) ? (w === 3 || w === 6 ? PODZOL : COARSE) : GRASS; } }
    if (ore && left > 0 && !wet && !inner && !rc && noise(x / 3.1 + 50, z / 3.1 + 20) > .62 - left * .16 && kk > .3) s = ore === 1 ? IRON : DIAMOND;
    if (plaza && !wet) { const e = Math.max(inset(lx + 0), inset(lz + 0)), d = Math.sqrt((lx - 7.5) * (lx - 7.5) + (lz - 7.5) * (lz - 7.5)) + n1 * 1.2; if ((d < 8.6 && e < 2) || Math.abs(lx - 7.5) < 2 || Math.abs(lz - 7.5) < 2) { rc = Math.max(rc, plaza); rmask[k] = Math.max(rmask[k], plaza); } }
    if (rc) s = rc === 1 ? (rnd < .55 ? PATH : COARSE) : rc === 2 ? (rnd < .08 ? COARSE : PATH) : rc === 3 ? (rnd < .16 ? PATH : GRAVEL) : rc === 4 ? (rnd < .12 ? GRAVEL : rnd < .2 ? MOSSY : COBBLE) : (rnd < .16 ? COBBLE : rnd < .2 ? STONE : BRICK);
    mat[k] = s;
  }
  // steep ground shows its bones
  for (let lz = 0; lz < 16; lz++) for (let lx = 0; lx < 16; lx++) { const k = lx + lz * 16, s = mat[k]; if (s > DRY && s !== SNOW || rmask[k]) continue; const y = ground[k]; let d = 0; if (lx) d = Math.max(d, y - ground[k - 1]); if (lx < 15) d = Math.max(d, y - ground[k + 1]); if (lz) d = Math.max(d, y - ground[k - 16]); if (lz < 15) d = Math.max(d, y - ground[k + 16]); if (d >= 3) mat[k] = s === SNOW ? ROCK : flat ? COARSE : d > 3 ? ROCK : COARSE; }
  let cn = new Uint8Array(20), best = 0; for (let k = 0; k < 256; k++) if (++cn[mat[k]] > cn[best]) best = mat[k]; if (own === 3 || (best >= PATH && best <= BRICK)) best = T.type[i] === 2 ? SAND : T.type[i] === 5 ? ROCK : GRASS;
  const g = { sig: sigs[i], ground, mat, wl, rmask, deck, under: UNDER[best], out: null, coast: cl }; if (!c) { order.push(i); if (order.length > 5000) { const j = order.shift(); if (j !== i) cache[j] = trees[j] = null; } } cache[i] = g; return g;
}
const clampTile = (bx, bz) => clamp(bx >> 4, 0, 95) + clamp(bz >> 4, 0, 95) * W;

/* ---------- trees. Shapes are grown once per kind and variant, then stamped ---------- */
const LOG = ['', 'oaklog', 'birchlog', 'sprucelog', 'cherrylog', 'acacialog', 'darklog'], LEAF = ['', 'leaf', 'birchleaf', 'pine', 'cherryleaf', 'acacialeaf', 'darkleaf'], shapes = {};
function shape(kind, v) { // -> [[x,y,z,0 log | 1 leaf]], y 1 = on the ground
  const id = kind * 16 + v; if (shapes[id]) return shapes[id]; let r = Math.imul(id + 5, 0x9E3779B1) | 0; const R = () => { r = Math.imul(r ^ r >>> 15, 0x2C1B3C6D) + 0x6D2B79F5 | 0; return ((r ^ r >>> 13) >>> 0) / 4294967296; }, m = {}, put = (x, y, z, l) => { const k = x + ',' + y + ',' + z; if (y > 0 && (!m[k] || (m[k][3] && !l))) m[k] = [x, y, z, l]; };
  const blob = (cx, cy, cz, rx, ry) => { const q = Math.ceil(rx); for (let y = -Math.ceil(ry); y <= Math.ceil(ry); y++) for (let z = -q; z <= q; z++) for (let x = -q; x <= q; x++) { const d = (x * x + z * z) / (rx * rx) + y * y / (ry * ry); if (d < .78 || (d < 1.12 && R() < .62)) put(cx + x, cy + y, cz + z, 1); } }, pole = (x, z, a, b) => { for (let y = a; y <= b; y++) put(x, y, z, 0); };
  if (kind === 1) { // oak: round, tall, spreading, or a low bush of a tree
    if (v % 4 === 3) { const h = 6 + v % 3; pole(0, 0, 1, h); blob(0, h, 0, 2.6, 2.1); for (let k = 0; k < 3; k++) { const a = R() * 6.28, x = Math.round(Math.cos(a) * 2), z = Math.round(Math.sin(a) * 2), y = h - 1 - (R() * 2 | 0); put(Math.sign(x), y - 1, Math.sign(z), 0); put(x, y, z, 0); blob(x, y + 1, z, 1.9, 1.5); } }
    else { const h = 4 + v % 3, q = v % 2 ? 2.3 : 2.6; pole(0, 0, 1, h); blob(0, h, 0, q, v % 4 === 1 ? 2.4 : 1.8); if (v % 4 === 2) blob(1, h - 1, 1, 1.8, 1.2); } }
  else if (kind === 2) { const h = 6 + v % 4; pole(0, 0, 1, h); blob(0, h - 1, 0, 1.75, 2.9); put(0, h + 1, 0, 1); put(0, h + 2, 0, 1); } // birch: slim and high
  else if (kind === 3) { const h = 7 + v % 5, fat = v % 3 > 0, Q = [0, 1, 1, 1, 2, 1, 2, fat ? 3 : 1, 2, fat ? 3 : 1, 2]; pole(0, 0, 1, h); for (let y = h + 2, k = 0; y > (v % 2 ? 2 : 1); y--, k++) { const q = Q[k]; for (let z = -q; z <= q; z++) for (let x = -q; x <= q; x++) if (Math.abs(x) + Math.abs(z) <= q + (q > 1 ? 1 : 0)) put(x, y, z, 1); } } // spruce: skirts
  else if (kind === 4) { const h = 5 + v % 2; pole(0, 0, 1, h - 1); for (let k = 0; k < 2 + v % 2; k++) { const a = k * 2.3 + v, x = Math.round(Math.cos(a) * 2), z = Math.round(Math.sin(a) * 2); put(Math.sign(x), h - 1, Math.sign(z), 0); put(x, h, z, 0); blob(x, h + 1, z, 2.3, 1.4); for (let q = 0; q < 4; q++) { const b = R() * 6.28, e = Math.round(x + Math.cos(b) * 2), f = Math.round(z + Math.sin(b) * 2); put(e, h - 1, f, 1); if (R() < .5) put(e, h - 2, f, 1); } } blob(0, h + 2, 0, 2.2, 1.1); } // cherry: wide, trailing
  else if (kind === 5) { const h = 4 + v % 3, a = v * 1.7, sx = Math.round(Math.cos(a)), sz = Math.round(Math.sin(a)) || (sx ? 0 : 1); pole(0, 0, 1, h - 2); let x = 0, z = 0; for (let y = h - 1; y <= h + 1; y++) { x += sx; z += sz; if (Math.abs(x) > 2 || Math.abs(z) > 2) { x -= sx; z -= sz; } put(x, y, z, 0); } blob(x, h + 2, z, 3.1, .8); if (v % 2) { put(-sx, h - 1, -sz, 0); put(-2 * sx, h, -2 * sz, 0); blob(-2 * sx, h + 1, -2 * sz, 2.1, .7); } } // acacia: leaning, flat on top
  else { const h = 6 + v % 3; for (const [x, z] of [[0, 0], [1, 0], [0, 1], [1, 1]]) pole(x, z, 1, h); blob(0, h, 0, 3.4, 1.7); blob(1, h, 1, 3.4, 1.7); blob(0, h + 1, 1, 2.4, 1.6); if (v % 2) { put(-1, h - 2, 0, 0); put(2, h - 1, 1, 0); } put(-1, 1, 0, 0); if (v % 3) put(2, 1, 1, 0); } // dark oak: four trunks thick
  return shapes[id] = Object.keys(m).map(k => m[k]);
}
function treeList(i) { // [x, y, z, kind, variant] with world x z, y of the ground. kind 0 = stump
  const c = trees[i]; if (c && c.sig === sigs[i]) return c.l; const X = i % W, Z = i / W | 0, l = [], own = plotM[i], ty = T.type[i]; trees[i] = { sig: sigs[i], l };
  if (own || ty < 2 || kindT[i] >= 98) return l; let any = kindT[i] || T.tree[i]; for (let b = -1; b <= 1 && !any; b++) for (let a = -1; a <= 1; a++) { const x = X + a, z = Z + b; if (x >= 0 && z >= 0 && x < W && z < W && T.tree[x + z * W]) any = 1; } const lone = h1(X, Z, 70) < .25; if (!any && !lone) return l;
  const g = geo(i), cut = cutT[i] / 4 * .92, wall = nearWall(i) && walls();
  for (let cz = 0; cz < 3; cz++) for (let cx = 0; cx < 3; cx++) {
    const q = hash(X * 3 + cx, Z * 3 + cz, 71), lx = Math.min(15, Math.floor(cx * 5.33 + 1 + (q & 255) / 256 * 3.9)), lz = Math.min(15, Math.floor(cz * 5.33 + 1 + (q >> 8 & 255) / 256 * 3.9)), k = lx + lz * 16, y = g.ground[k], x = X * 16 + lx, z = Z * 16 + lz, p = (q >>> 16 & 1023) / 1024;
    weights(x + .5, z + .5); const near = Math.max(mix9(ft), kindT[i] ? .6 : 0), dens = any ? near * near * 1.35 + (near > .3 ? .12 : 0) + noise(x / 19, z / 19) * .2 * near : 0; const wi = clampTile(x + noise(x / 7 + 3, z / 7) * 6, z + noise(x / 7, z / 7 + 44) * 6); let kind = kindOf(wi) || kindOf(i);
    if (p > dens) { if (!(lone && cx === 1 && cz === 1 && ty > 2 && ty < 5)) continue; }
    if (!kind) { kind = 1; let bw = 0; for (let n = 0; n < 9; n++) if (T.tree[I9[n]] && W9[n] > bw) { bw = W9[n]; kind = kindOf(I9[n]); } if (!bw && ty === 4) kind = 5; }
    if (kind === 1 && (q & 0x3000000) === 0 && !kindT[i]) kind = 2; const s = g.mat[k]; if (g.wl && g.wl[k] || y < SEA + 1 || (s !== GRASS && s !== DRY && s !== COARSE && s !== PODZOL && !(s === SNOW || s === ROCK && kind === 3))) continue;
    if (kind === 3 && y > 116) continue; const R = [0, 4, 2, 3, 5, 5, 5][kind]; let bad = 0; for (let e = 0; e < 9 && !bad; e++) { const u = lx + (e % 3 - 1) * 2, v = lz + ((e / 3 | 0) - 1) * 2; if (u >= 0 && v >= 0 && u < 16 && v < 16 && (g.rmask[u + v * 16] || (e % 2 === 0 && Math.abs(g.ground[u + v * 16] - y) > 3))) bad = 1; } if (bad) continue;
    for (let b = -1; b <= 1 && !bad; b++) for (let a = -1; a <= 1; a++) { const P = X + a, Q = Z + b; if (P < 0 || Q < 0 || P >= W || Q >= W || !plotM[P + Q * W]) continue; const ex = Math.max(P * 16 + 1 - x, x - P * 16 - 14, 0), ez = Math.max(Q * 16 + 1 - z, z - Q * 16 - 14, 0); if (ex <= R && ez <= R) { bad = 1; break; } } if (bad) continue;
    if (wall) for (let b = -6; b <= 6 && !bad; b += 2) for (let a = -6; a <= 6; a += 2) if (wall.has(x + a, z + b)) { bad = 1; break; } if (bad) continue;
    if (h1(x, z, 72) < cut) { if (h1(x, z, 73) < .5) l.push([x, y, z, 0, kind]); else if (h1(x, z, 74) < .5) l.push([x, y, z, -1, kind]); continue; }
    l.push([x, y, z, kind, q >>> 20 & 7]);
  }
  return l;
}
let WL = null; const walls = () => { if (!WL) { if (typeof Walls !== 'undefined') WL = Walls; else if (typeof module !== 'undefined' && typeof require !== 'undefined') try { WL = require('./walls.js'); } catch (e) { WL = {}; } } return WL && WL.has ? WL : null; };
const nearWall = i => { for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) if (wallM[clamp(i % W + a, 0, 95) + clamp((i / W | 0) + b, 0, 95) * W]) return true; return false; };

const taken = new Int32Array(256 * 192); let stamp = 0;
function tile(i) {
  fresh(); const g = geo(i); if (g.out) return g.out; const X = i % W, Z = i / W | 0, x0 = X * 16, z0 = Z * 16, blocks = [], own = plotM[i], G = g.ground, wl = g.wl, M = g.mat; stamp++;
  const add = (lx, y, lz, t, s, r) => { blocks.push({ x: x0 + lx, y, z: z0 + lz, t, s: s || '', r: r || 0 }); if (y >= 0 && y < 192) taken[lx + lz * 16 + y * 256] = stamp; }, free = (lx, y, lz) => y < 192 && y > G[lx + lz * 16] && !(wl && y <= wl[lx + lz * 16]) && taken[lx + lz * 16 + y * 256] !== stamp;
  if (g.deck) bridge(i, g, add);
  // trees whose crowns reach into this tile: trunks first, so leaves never win
  const L = []; for (let b = -1; b <= 1; b++) for (let a = -1; a <= 1; a++) { const x = X + a, z = Z + b; if (x < 0 || z < 0 || x >= W || z >= W) continue; for (const t of treeList(x + z * W)) if (t[0] > x0 - 7 && t[0] < x0 + 22 && t[2] > z0 - 7 && t[2] < z0 + 22) L.push(t); }
  for (let pass = 0; pass < 2; pass++) for (const t of L) { const ox = t[0] - x0, oz = t[2] - z0; if (t[3] <= 0) { if (!pass && ox >= 0 && oz >= 0 && ox < 16 && oz < 16 && free(ox, t[1] + 1, oz)) { if (t[3]) add(ox, t[1] + 1, oz, 'sapling', 'x'); else add(ox, t[1] + 1, oz, LOG[t[4]]); } continue; } const P = shape(t[3], t[4]), name = pass ? LEAF[t[3]] : LOG[t[3]]; for (let k = 0; k < P.length; k++) { const p = P[k]; if (p[3] !== pass) continue; const x = ox + p[0], z = oz + p[2]; if (x < 0 || z < 0 || x > 15 || z > 15) continue; const y = t[1] + p[1]; if (free(x, y, z)) add(x, y, z, name); } }
  // falls
  if (wl) for (let k = 0; k < 256; k++) if (wl[k]) { const x = k & 15, z = k >> 4; let hi = 0; if (x) hi = Math.max(hi, wl[k - 1]); if (x < 15) hi = Math.max(hi, wl[k + 1]); if (z) hi = Math.max(hi, wl[k - 16]); if (z < 15) hi = Math.max(hi, wl[k + 16]); if (!x) hi = Math.max(hi, wlAt(x0 - 1, z0 + z)); if (x === 15) hi = Math.max(hi, wlAt(x0 + 16, z0 + z)); if (!z) hi = Math.max(hi, wlAt(x0 + x, z0 - 1)); if (z === 15) hi = Math.max(hi, wlAt(x0 + x, z0 + 16)); if (hi - wl[k] > 2) for (let y = wl[k] + 1; y <= hi; y++) if (taken[k + y * 256] !== stamp) add(x, y, z, 'water'); }
  // small plants
  const wild = kindOf(i); for (let k = 0; k < 256; k++) {
    const x = k & 15, z = k >> 4, y = G[k] + 1, s = M[k], bx = x0 + x, bz = z0 + z; if (g.rmask[k]) continue; const r = h1(bx, bz, 80), n = noise(bx / 9 + 3, bz / 9 + 70);
    if (wl && wl[k]) { const d = wl[k] - G[k]; if (wl[k] === SEA && d > 1 && d < 8 && r < .05 + (n > .3 ? .16 : 0)) add(x, y, z, 'seagrass', 'x'); else if (d < 4 && n > .35 && r > .9 && still(g, k) && taken[k + (wl[k] + 1) * 256] !== stamp) add(x, wl[k] + 1, z, 'lily', 'fl'); continue; }
    if (own && own !== 5 && x > 1 && z > 1 && x < 14 && z < 14) continue; if (taken[k + y * 256] === stamp || y > 190) continue;
    if (wl && y - 1 <= SEA + 40 && n > .05 && r < .5 && s !== ROCK && s !== SNOW && beside(wl, k, y - 1)) { const h = 2 + (r * 40 & 1); for (let q = 0; q < h; q++) if (taken[k + (y + q) * 256] !== stamp) add(x, y + q, z, 'reed', 'x'); continue; }
    if (s === GRASS) { if (n > .4 && r < .12) { const f = FLOWER[(hash(bx >> 5, bz >> 5, 81) + (r * 50 & 1)) % FLOWER.length], tall = TALL[f]; add(x, y, z, tall && taken[k + (y + 1) * 256] === stamp ? 'yelflower' : f, 'x'); if (tall && taken[k + (y + 1) * 256] !== stamp) add(x, y + 1, z, f + 'top', 'x'); } else if (wild === 3 && r < .13) add(x, y, z, r < .012 ? 'berry' : r < .08 ? 'fern' : 'tallgrass', 'x'); else if (wild === 6 && r < .04) add(x, y, z, r < .01 ? 'redshroom' : r < .02 ? 'brownshroom' : 'fern', 'x'); else if (wild === 4 && r < .16) add(x, y, z, 'petals', 'fl'); else if (r > .9 - Math.max(0, n) * .12) { const h = n > .2 && r > .97 && taken[k + (y + 1) * 256] !== stamp; add(x, y, z, h ? 'meadow' : 'tallgrass', 'x'); if (h) add(x, y + 1, z, 'meadowtop', 'x'); } else if (r > .5 && r < .5007) add(x, y, z, 'mossy'); }
    else if (s === DRY) { if (r < .11 + n * .08) add(x, y, z, 'drytuft', 'x'); else if (r > .9965) add(x, y, z, 'deadbush', 'x'); }
    else if (s === SAND && y > SEA + 2) { if (r < .008) add(x, y, z, 'deadbush', 'x'); else if (r > .988) add(x, y, z, 'drytuft', 'x'); }
    else if (s === PODZOL) { if (r < .1) add(x, y, z, r < .01 ? 'brownshroom' : 'fern', 'x'); else if (r > .8) add(x, y, z, 'leaflitter', 'fl'); }
    else if (s === COARSE && r < .05) add(x, y, z, wild ? 'fern' : 'drytuft', 'x'); else if (s === ROCK && r < .002) add(x, y, z, 'mossy');
  }
  const top = new Array(256); for (let k = 0; k < 256; k++) top[k] = MAT[M[k]]; let water = null; if (wl) { water = new Uint8Array(256); for (let k = 0; k < 256; k++) if (wl[k]) water[k] = 1; }
  return g.out = { ground: G, top, under: g.under, water, wl, blocks };
}
const FLOWER = ['redflower', 'yelflower', 'blueflower', 'whiteflower', 'yelflower', 'lilac', 'peony', 'rosebush', 'sunflower'], TALL = { lilac: 1, peony: 1, rosebush: 1, sunflower: 1 };
const beside = (wl, k, y) => { const x = k & 15, z = k >> 4, a = x ? wl[k - 1] : 0, b = x < 15 ? wl[k + 1] : 0, c = z ? wl[k - 16] : 0, d = z < 15 ? wl[k + 16] : 0; return a && (a === y || a === y - 1) || b && (b === y || b === y - 1) || c && (c === y || c === y - 1) || d && (d === y || d === y - 1); };
const still = (g, k) => { const w = g.wl[k], x = k & 15, z = k >> 4; return x > 0 && z > 0 && x < 15 && z < 15 && w > SEA && (!g.wl[k - 1] || g.wl[k - 1] === w) && (!g.wl[k + 1] || g.wl[k + 1] === w) && (!g.wl[k - 16] || g.wl[k - 16] === w) && (!g.wl[k + 16] || g.wl[k + 16] === w); };
const wlAt = (bx, bz) => { if (bx < 0 || bz < 0 || bx >= B || bz >= B) return 0; const g = geo((bx >> 4) + (bz >> 4) * W); return g.wl ? g.wl[(bx & 15) + (bz & 15) * 16] : 0; };
function bridge(i, g, add) { // older and better equipped towns build better ones: 1 logs, 2 planks, 3 planks with a rail, 4 stone, 5 cut stone with lamps
  const q = decks[i] || 1; for (const [x, z, y, edge, ax] of g.deck) { const w = (g.wl ? g.wl[x + z * 16] : SEA) || SEA, bed = g.ground[x + z * 16], a = ax ? z : x, post = edge && a % 4 === 1;
    if (q <= 1) { add(x, y, z, (x + z * 3) % 7 === 0 ? 'mossy' : 'oaklog'); if (post) for (let h = bed + 1; h < y; h++) add(x, h, z, 'oaklog'); }
    else if (q <= 3) { add(x, y, z, q === 3 && !edge ? 'spruce' : 'oak'); if (post) for (let h = bed + 1; h < y; h++) add(x, h, z, 'oaklog'); if (edge && q === 3) add(x, y + 1, z, 'oak', 'fe'); }
    else { add(x, y, z, q === 5 ? 'stonebrick' : edge ? 'stonebrick' : 'cobble'); if (a % 6 === 1) for (let h = bed + 1; h < y; h++) add(x, h, z, 'cobble'); else if (y - 1 > w && (a % 6 === 0 || a % 6 === 2)) add(x, y - 1, z, 'cobble', 'sl', 1); if (edge) { add(x, y + 1, z, 'stonebrick', a % 6 === 1 ? '' : 'sl'); if (q === 5 && a % 6 === 1) add(x, y + 2, z, 'lantern', 'la'); } } }
}

/* ---------- questions ---------- */
const at = (bx, bz) => { fresh(); bx = clamp(Math.floor(bx), 0, B - 1); bz = clamp(Math.floor(bz), 0, B - 1); K0 = (bx & 15) + (bz & 15) * 16; return geo((bx >> 4) + (bz >> 4) * W); }; let K0 = 0;
const face = i => { fresh(); const S = S0, b = S && S.bl[i], t = b && S.towns[b.t]; return !b ? 1 : plotM[i] === 4 || !t ? b.r4 : faceOf(i, b, t); };
const Land = {
  init, attach, tile, sig: i => { fresh(); return sigs[i]; }, height: (x, z) => at(x, z).ground[K0], water: (x, z) => { const g = at(x, z); return !!(g.wl && g.wl[K0]); }, level: (x, z) => { const g = at(x, z); return g.wl ? g.wl[K0] : 0; }, surface: (x, z) => MAT[at(x, z).mat[K0]], road: (x, z) => at(x, z).rmask[K0] > 0,
  walk(x, z) { const g = at(x, z), k = K0; if (g.deck && g.rmask[k] === 9) for (const d of g.deck) if (d[0] + d[1] * 16 === k) return d[2]; return g.ground[k]; },
  pad: i => { fresh(); return padY(i); }, face, plaza: i => { fresh(); return plotM[i] === 3; },
  plot(i) { const r = face(i), x = (i % W) * 16, z = (i / W | 0) * 16; return { x, z, y: padY(i), r, door: { x: x + (r === 0 ? 14 : r === 2 ? 1 : 8), z: z + (r === 1 ? 14 : r === 3 ? 1 : 8) }, in: { x0: x + 2, z0: z + 2, x1: x + 13, z1: z + 13 } }; },
  far(i) { // one colour and height for the zoomed-out map, no tile building
    fresh(); const t = T.type[i], n = Math.round((h1(i % W, i / W | 0, 95) - .5) * 14); let c, kind = 'land', y = padY(i); const k = kindOf(i);
    if (t === 0) { c = [38, 84, 130]; kind = 'water'; y = SEA; } else if (t === 1) { c = [70, 134, 170]; kind = 'water'; y = SEA; } else if (t === 7) { c = [74, 142, 184]; kind = 'river'; y = RL[i]; } else if (k) { c = [0, [76, 122, 48], [112, 148, 70], [52, 92, 62], [214, 150, 176], [126, 138, 58], [50, 74, 32]][k]; kind = 'wood'; } else c = [0, 0, [222, 208, 158], [122, 164, 78], [186, 172, 98], [136, 138, 140], [236, 242, 246]][t];
    if (roadT[i] && !isRiver[i]) { c = [150, 128, 92]; kind = 'road'; } const e = v => { v = clamp(v + n, 0, 255); return (v < 16 ? '0' : '') + v.toString(16); }; return { y, col: '#' + e(c[0]) + e(c[1]) + e(c[2]), kind }; }
};
Land.wet = Land.water;
if (typeof module !== 'undefined') module.exports = Land; else window.Land = Land;
})();
