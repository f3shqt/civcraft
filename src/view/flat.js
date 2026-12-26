/* Flat: a plain 2D stand-in for Engine (same names), for devices without WebGL and for testing the menus alone. */
{
const W = 96, B = 16, ears = {};
let cv, g, S = null, VW = 1, VH = 1, dpr = 1, last = '', T = { x: 768, z: 768, d: 700 }, C = { ...T }, ins = { right: 0, bottom: 0 }, fol = 0, base = null, baseV = '', bang = null, folk = [], folkT = 0, clock = 0;
const emit = (e, ...a) => (ears[e] || []).forEach(f => f(...a));
const lim = () => { T.d = Math.max(50, Math.min(2600, T.d)); T.x = Math.max(0, Math.min(1535, T.x)); T.z = Math.max(0, Math.min(1535, T.z)); const l = T.d > 620 ? 'far' : T.d > 170 ? 'mid' : 'street'; if (l !== last) { last = l; emit('level', l); } emit('move'); };
const sc = () => VH * .95 / C.d, mx = () => (VW - ins.right) / 2, my = () => (VH - ins.bottom) / 2;
const toScreen = (x, y, z) => { const s = sc(), X = mx() + (x - C.x) * s, Y = my() + (z - C.z) * s; return { x: X, y: Y, vis: X > -80 && Y > -40 && X < VW + 80 && Y < VH + 40, d: C.d }; };
const GROUND = ['#17627f', '#2f8fa6', '#ecd79b', '#79b34c', '#b9b650', '#98999a', '#f3f7f8', '#4aa5bd'], shade = (h, k) => '#' + [1, 3, 5].map(i => Math.max(0, Math.min(255, parseInt(h.slice(i, i + 2), 16) * (1 + k) | 0)).toString(16).padStart(2, '0')).join('');
const KIND = { farm: '#d2b545', well: '#4aa5bd', forge: '#4d4f55', market: '#d8453c', shrine: '#f3f0e4', temple: '#f3f0e4', wonder: '#f2c632' };
function land() { // one square per tile, eight pixels wide, redrawn when something is built
  const v = S().v + '|' + S().v2 + '|' + S().seed; if (base && v === baseV) return base; baseV = v; base = base || Object.assign(document.createElement('canvas'), { width: W * 8, height: W * 8 }); const c = base.getContext('2d'), t = Sim.ter();
  for (let i = 0; i < W * W; i++) { const x = i % W * 8, y = (i / W | 0) * 8, l = t.lvl[i], n = i >= W ? t.lvl[i - W] : l; c.fillStyle = shade(GROUND[t.type[i]], (l - n) * .07 + ((i * 7 + (i / W | 0) * 5) % 5 - 2) * .012); c.fillRect(x, y, 8, 8); if (t.tree[i] && !S().bl[i] && !S().rd[i]) { c.fillStyle = shade('#3f7f36', -.1); c.fillRect(x + 1, y + 1, 4, 4); c.fillRect(x + 4, y + 4, 3, 3); } if (S().rd[i]) { c.fillStyle = '#c9a873'; c.fillRect(x, y + 2, 8, 4); c.fillRect(x + 2, y, 4, 8); }
    const b = S().bl[i]; if (b) { c.fillStyle = b.ruin ? '#8b8f8c' : b.k === 'house' ? (/^#/.test(b.r) ? b.r : '#a8433a') : KIND[b.k] || '#b98d56'; c.fillRect(x + 1, y + 1, 6, 6); c.fillStyle = '#0003'; c.fillRect(x + 1, y + 4, 6, 3); } }
  return base;
}
function people() { if (performance.now() - folkT < 400) return; folkT = performance.now(); folk = []; if (last !== 'street') return; try { const L = [], x = C.x / 16 | 0, z = C.z / 16 | 0; for (let a = -4; a <= 4; a++) for (let b = -4; b <= 4; b++) if (x + a >= 0 && x + a < W && z + b >= 0 && z + b < W) L.push(x + a + (z + b) * W); if (typeof City !== 'undefined') folk = City.people({ i: L, clock }) || []; } catch (e) { folk = []; } }
function frame(now, dt) {
  clock += dt; const k = 1 - Math.exp(-dt * 9); if (fol) { const p = folk.find(p => p.id === fol); if (p) { T.x = p.x; T.z = p.z; } } for (const q in C) C[q] += (T[q] - C[q]) * k; people();
  g.setTransform(dpr, 0, 0, dpr, 0, 0); g.fillStyle = GROUND[0]; g.fillRect(0, 0, VW, VH); g.imageSmoothingEnabled = false; const s = sc(), o = toScreen(0, 0, 0); g.drawImage(land(), o.x, o.y, 1536 * s, 1536 * s);
  for (const p of folk) { const q = toScreen(p.x, p.y, p.z), c = S().clans[(Sim.idx().get(p.id) || {}).clan]; g.fillStyle = '#1a110a'; g.fillRect(q.x - 5, q.y - 9, 10, 14); g.fillStyle = c ? c.col : '#888'; g.fillRect(q.x - 4, q.y - 2, 8, 6); g.fillStyle = '#e0ad7c'; g.fillRect(q.x - 3, q.y - 8, 6, 6); }
  if (bang) { const q = toScreen(bang.x, 0, bang.z), r = (1 - bang.t) * 90; g.globalAlpha = bang.t; g.strokeStyle = '#fffbe0'; g.lineWidth = 5; g.strokeRect(q.x - r, q.y - r, r * 2, r * 2); g.globalAlpha = 1; bang.t -= dt; if (bang.t < 0) bang = null; } emit('frame', dt, now);
}
const Flat = {
  flat: true,
  start(c) { cv = c; g = c.getContext('2d'); S = () => Sim.S(); const size = () => { dpr = Math.min(2, devicePixelRatio || 1); VW = innerWidth; VH = innerHeight; cv.width = VW * dpr; cv.height = VH * dpr; }; size(); addEventListener('resize', size);
    const P = new Map(); let mv = 0, pin = 0; cv.addEventListener('pointerdown', e => { try { cv.setPointerCapture(e.pointerId); } catch (_) {} P.set(e.pointerId, [e.clientX, e.clientY]); if (P.size === 1) mv = 0; pin = 0; });
    cv.addEventListener('pointermove', e => { const p = P.get(e.pointerId); if (!p) return; if (P.size === 1) { mv += Math.hypot(e.clientX - p[0], e.clientY - p[1]); if (mv > 6) { if (fol) emit('follow', fol = 0); T.x -= (e.clientX - p[0]) / sc(); T.z -= (e.clientY - p[1]) / sc(); C.x = T.x; C.z = T.z; lim(); } P.set(e.pointerId, [e.clientX, e.clientY]); } else { mv = 99; P.set(e.pointerId, [e.clientX, e.clientY]); const [a, b] = [...P.values()], d = Math.hypot(a[0] - b[0], a[1] - b[1]); if (pin) { T.d *= pin / d; lim(); } pin = d; } });
    const up = e => { const h = P.delete(e.pointerId); pin = 0; if (h && e.type === 'pointerup' && !P.size && mv < 7) emit('tap', Flat.pick(e.clientX, e.clientY)); }; cv.addEventListener('pointerup', up); cv.addEventListener('pointercancel', up); cv.addEventListener('wheel', e => { e.preventDefault(); T.d *= Math.exp(e.deltaY * .0015); lim(); }, { passive: false }); },
  on(e, f) { (ears[e] = ears[e] || []).push(f); }, refresh() {}, reset() { baseV = ''; folk = []; }, frame, toScreen, stats: () => ({}), set() {}, folk: () => folk,
  pick(sx, sy) { const s = sc(), x = (sx - mx()) / s + C.x, z = (sy - my()) / s + C.z, tile = x < 0 || z < 0 || x >= 1536 || z >= 1536 ? -1 : (x >> 4) + (z >> 4) * W; let y = 64; try { y = City.height(x | 0, z | 0); } catch (e) {} for (const p of folk) { const q = toScreen(p.x, 0, p.z); if (Math.hypot(q.x - sx, q.y - sy) < 14) return { type: 'person', id: p.id, x, y, z, tile, sx, sy }; } return { type: 'block', x: Math.floor(x), y, z: Math.floor(z), tile, sx, sy }; },
  flyTo(o) { if (o.x !== undefined) { T.x = o.x; T.z = o.z; } if (o.d) T.d = o.d; lim(); if (o.ms === 0) Object.assign(C, T); }, follow(id) { fol = typeof id === 'number' ? id : 0; }, cam: () => ({ ...T, yaw: 0, pit: 1.5, level: last }), inset(o) { Object.assign(ins, o); }, at: id => folk.find(p => p.id === id) || null, fx(k, i) { bang = { x: i % W * 16 + 8, z: (i / W | 0) * 16 + 8, t: 1 }; }
};
if (typeof module !== 'undefined') module.exports = Flat; else window.Flat = Flat;
}
