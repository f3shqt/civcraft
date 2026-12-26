{
const { W, H, N, TOOLS } = Sim, KEY = 'two-strangers-1', $ = id => document.getElementById(id), cv = $('map'), cx = cv.getContext('2d');
const esc = s => String(s).replace(/[&<>"']/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
const MON = ['January', 'February', 'March', 'April', 'May', 'June', 'July', 'August', 'September', 'October', 'November', 'December'];
const SPEED = [['pause', 'Pause', 0], ['slow', '1 min', 60], ['mid', '10 s', 10], ['fast', '1 s', 1]];
let S, ui = { sp: 'slow', away: 1, bord: 1, big: 1, at: 0, mark: null }, tab = '', sel = null, follow = 0, god = '', view = null, acc = 0, busy = false;

/* ---------- saving ---------- */
function tally() { const S = Sim.S(); return { y: Sim.year(), pop: S.people.length, nid: S.nid, nd: S.nd, tl: S.tl.length, cl: new Set(S.tl.map(t => t.clan)).size, tool: Math.max(0, ...S.tl.map(t => t.tool)) }; }
let saveBad = false;
function save() { if (busy || !S) return; ui.at = Date.now(); try { localStorage.setItem(KEY, Sim.save()); localStorage.setItem(KEY + '-ui', JSON.stringify(ui)); saveBad = false; } catch (e) { saveBad = true; } }
function begin(seed, legacy) { S = legacy ? Sim.create(seed, legacy) : Sim.create(seed); S.tl[0].pop = 2; ui.mark = tally(); ui.at = Date.now(); trail.length = 0; godOpen = lookOpen = false; if (undone && undone.h) undone.h.cancel(); undone = null; $('after').hidden = true; ask = 0; vis.clear(); view = null; sel = null; follow = 0; acc = 0; flash = null; god = ''; idle = Date.now(); idleMark = tally(); dirty = true; home(); }

/* ---------- sprites: drawn once at 4x, stamped many times ---------- */
const Q = 4, sprites = {};
function spr(key, w, h, ax, ay, fn) { if (sprites[key]) return sprites[key]; const c = document.createElement('canvas'); c.width = w * Q; c.height = h * Q; const g = c.getContext('2d'); g.scale(Q, Q); g.translate(ax, ay); fn(g); return sprites[key] = { c, w, h, ax, ay }; }
const put = (g, s, x, y) => g.drawImage(s.c, x - s.ax, y - s.ay, s.w, s.h);
const poly = (g, col, ...p) => { g.fillStyle = col; g.beginPath(); for (let i = 0; i < p.length; i += 2) g.lineTo(p[i], p[i + 1]); g.closePath(); g.fill(); };
const shade = (hex, k) => { const n = parseInt(hex.slice(1), 16), f = v => Math.max(0, Math.min(255, Math.round(k > 0 ? v + (255 - v) * k : v * (1 + k)))); return `rgb(${f(n >> 16)},${f(n >> 8 & 255)},${f(n & 255)})`; };
const GROUND = ['#17627f', '#2f8fa6', '#ecd79b', '#79b34c', '#b9b650', '#98999a', '#f3f7f8', '#4aa5bd'];
const tile = (t, h, v) => spr('g' + t + h + v, 34, 60, 17, 9, g => { // top face plus cliff sides
  const c = GROUND[t], b = h * 7 + 1, side = t === 3 || t === 4 ? '#8d6a45' : t < 2 || t === 7 ? c : c;
  if (b > 1) { poly(g, shade(side, -.22), -16.3, 0, 0, 8.2, 0, 8.2 + b, -16.3, b); poly(g, shade(side, -.38), 16.3, 0, 0, 8.2, 0, 8.2 + b, 16.3, b); if (t === 3 || t === 4) { poly(g, shade(c, -.12), -16.3, 0, 0, 8.2, 0, 10.2, -16.3, 2); poly(g, shade(c, -.26), 16.3, 0, 0, 8.2, 0, 10.2, 16.3, 2); } }
  poly(g, shade(c, [0, .05, -.035][v]), 0, -8.3, 16.5, 0, 0, 8.3, -16.5, 0);
  if (t === 3 && v) { g.fillStyle = shade(c, -.14); g.fillRect(-6, -1, 1.6, 1); g.fillRect(4, 2, 1.6, 1); } if (t === 5) poly(g, shade(c, .22), -6, -2, 1, -5, 5, -1, -1, 1);
});
const tree = k => spr('tr' + k, 26, 34, 13, 28, g => { g.fillStyle = '#0002'; g.beginPath(); g.ellipse(3, 1, 8, 3.4, 0, 0, 7); g.fill(); g.fillStyle = '#6b4a30'; g.fillRect(-1.3, -7, 2.6, 8);
  if (k === 3 || k === 2) for (const [y, r] of [[-5, 7.5], [-11, 6], [-17, 4]]) { const c = k === 3 ? '#4f7d6b' : '#2f7350'; poly(g, c, -r, y, 0, y - 9, 0, y + 1.6); poly(g, shade(c, -.25), r, y, 0, y - 9, 0, y + 1.6); }
  else { g.fillStyle = '#3f7f36'; g.beginPath(); g.ellipse(0, -13, 8, 7.6, 0, 0, 7); g.fill(); g.fillStyle = '#5b9c45'; g.beginPath(); g.ellipse(-2, -15.5, 5, 4.4, 0, 0, 7); g.fill(); } });
const shade6 = (hex, k) => '#' + [1, 3, 5].map(i => Math.max(0, Math.min(255, Math.round(parseInt(hex.slice(i, i + 2), 16) * (1 + k)))).toString(16).padStart(2, '0')).join('');
const MAT = { oak: '#b98d56', birch: '#e2d3a2', spruce: '#7a5735', cobble: '#9b9ea1', brick: '#b5654e', sandstone: '#e4cd8f' };
function box(g, w, h, c, oy = 0) { poly(g, shade(c, -.06), -w, oy, 0, oy + w / 2, 0, oy + w / 2 - h, -w, oy - h); poly(g, shade(c, -.27), w, oy, 0, oy + w / 2, 0, oy + w / 2 - h, w, oy - h); poly(g, shade(c, .16), 0, oy - w / 2 - h, w, oy - h, 0, oy + w / 2 - h, -w, oy - h); }
function roof(g, w, y, h, c) { poly(g, shade(c, .08), -w, y, 0, y + w / 2, 0, y - h); poly(g, shade(c, -.22), w, y, 0, y + w / 2, 0, y - h); }
const house = b => { const z = Math.max(1, Math.min(4, b.lv === undefined ? b.z || 1 : b.lv + 1)), hut = b.lv === 0, big = z > 3; return spr('h' + b.m + b.r + z + hut, 48, 56, 24, 44, g => { const w = hut ? 7 : Math.min(12, 7 + z * 1.5), h = hut ? 5 : Math.min(12, 5 + z * 2); g.fillStyle = '#0002'; g.beginPath(); g.ellipse(4, 2, w + 2, w / 2 + 1, 0, 0, 7); g.fill();
  if (big) { g.save(); g.translate(6.5, -5); box(g, 7, 15, shade6(MAT[b.m], -.1)); roof(g, 8.5, -15, 9, b.r); g.fillStyle = '#6b4a30'; g.fillRect(-.5, -31, 1, 8); poly(g, '#f2b632', .5, -31, 6, -29, .5, -27); g.restore(); g.translate(-2.5, 1); }
  box(g, w, h, MAT[b.m]);
  poly(g, '#4b3322', -w * .62, w * .19 + .3, -w * .32, w * .34 + .3, -w * .32, w * .34 - 5 + hut, -w * .62, w * .19 - 5 + hut); if (!hut) poly(g, '#ffe9a6', w * .3, w * .35 - 3, w * .62, w * .19 - 3, w * .62, w * .19 - 6, w * .3, w * .35 - 6); if (z > 2) poly(g, '#ffe9a6', w * .3, w * .35 - 8.4, w * .62, w * .19 - 8.4, w * .62, w * .19 - 10.8, w * .3, w * .35 - 10.8);
  roof(g, w + 2, -h, hut ? 7 : 6 + Math.min(3, z) * 1.7, hut ? '#b89c5a' : b.r); if (z > 1) { g.fillStyle = '#84695a'; g.fillRect(w * .35, -h - 7 - Math.min(3, z), 2.4, 6); } }); };
const farm = m => { const s = m < 2 || m > 10 ? 0 : m < 5 ? 1 : m < 8 ? 2 : 3; return spr('f' + s, 34, 20, 17, 10, g => { poly(g, '#8a6238', 0, -7.6, 15, 0, 0, 7.6, -15, 0); g.strokeStyle = ['#a57b4d', '#7fb04a', '#c8b83c', '#efc443'][s]; g.lineWidth = 1.9; for (let k = -3; k <= 3; k++) { g.beginPath(); g.moveTo(k * 2.1 - 6.4, k * 1.05 + 3.2); g.lineTo(k * 2.1 + 6.4, k * 1.05 - 3.2); g.stroke(); } }); };
const other = (k, col) => spr('o' + k + (col || ''), 44, 70, 22, 58, g => {
  if (k === 'well') { box(g, 6, 4, '#9b9ea1'); poly(g, '#2f8fa6', 0, -6, 4, -4, 0, -2, -4, -4); g.fillStyle = '#6b4a30'; g.fillRect(-5, -13, 1.4, 10); g.fillRect(3.6, -13, 1.4, 10); roof(g, 7, -13, 4, '#a8433a'); }
  if (k === 'forge') { box(g, 11, 8, '#74777c'); roof(g, 12, -8, 5, '#3c3f47'); poly(g, '#ff9a3d', -7, 1.6, -3, 3.6, -3, -1.4, -7, -3.4); g.fillStyle = '#5a5d63'; g.fillRect(4, -22, 4, 13); g.fillStyle = '#ffffff66'; g.beginPath(); g.arc(7, -26, 3, 0, 7); g.arc(10, -31, 4, 0, 7); g.fill(); }
  if (k === 'market') for (const [x, y, c] of [[-5, -3, '#e0483e'], [6, -2, '#f2b632'], [0, 3, '#3f7fe0']]) { g.fillStyle = '#6b4a30'; g.fillRect(x - 4, y - 7, 1, 8); g.fillRect(x + 3, y - 7, 1, 8); poly(g, c, x - 6, y - 7, x, y - 4, x + 6, y - 7, x, y - 11); poly(g, '#fff', x - 2, y - 9.4, x + 1, y - 10.4, x + 4, y - 6, x + 1, y - 4.6); }
  if (k === 'shrine') { box(g, 6, 3, '#c9ccce'); g.fillStyle = '#c9ccce'; g.fillRect(-2, -17, 4, 13); g.fillStyle = col; g.beginPath(); g.arc(0, -19, 4, 0, 7); g.fill(); }
  if (k === 'temple') { box(g, 15, 3, '#d9d6cc'); box(g, 12, 13, '#eeebe0', -3); g.fillStyle = shade('#eeebe0', -.4); for (const x of [-9, -5.5, -2]) g.fillRect(x, -12 + (x + 12) / 2, 1.2, 10); roof(g, 14, -16, 11, col); g.fillStyle = '#fff'; g.beginPath(); g.arc(0, -29, 2.4, 0, 7); g.fill(); }
  if (k === 'wonder') { box(g, 13, 5, '#bcb7aa'); box(g, 9, 17, '#ddd8ca', -5); box(g, 6, 15, '#efeadd', -22); roof(g, 7.5, -37, 12, '#2f8078'); g.fillStyle = '#f2b632'; g.beginPath(); g.arc(-3, -29, 2.4, 0, 7); g.fill(); }
  if (k === 'ruin') { poly(g, '#8b8f8c', -9, 0, 0, 4.5, 0, -1, -3, -4, -6, -2, -9, -8); poly(g, '#696d6b', 9, 0, 0, 4.5, 0, -1, 4, -6, 6, -1, 9, -3); g.fillStyle = '#5b9c45'; g.fillRect(-6, 0, 3, 2); g.fillRect(3, 1, 3, 2); }
  if (k === 'portal') { g.fillStyle = '#2a2036'; g.fillRect(-8, -22, 4, 23); g.fillRect(4, -22, 4, 15); g.fillRect(-8, -24, 14, 4); g.fillStyle = '#9b4ff0aa'; g.fillRect(-4, -20, 8, 20); }
  if (k === 'villagers') for (const [x, y] of [[-8, -2], [8, -1], [0, 5]]) { g.save(); g.translate(x, y); box(g, 5, 5, '#cbb387'); roof(g, 6, -5, 5, '#8a6238'); g.restore(); }
  if (k === 'mushroom') for (const [x, y, r] of [[-5, 0, 7], [6, 3, 5]]) { g.fillStyle = '#efe6d5'; g.fillRect(x - 1.5, y - r * 1.6, 3, r * 1.6); g.fillStyle = '#d13f3b'; g.beginPath(); g.ellipse(x, y - r * 1.6, r, r * .62, 0, Math.PI, 0); g.fill(); g.fillStyle = '#fff'; g.fillRect(x - 2, y - r * 1.95, 2, 1.4); }
  if (k === 'temple0') { box(g, 14, 5, '#8f9a78'); box(g, 9, 5, '#a1ab88', -5); box(g, 5, 5, '#b2bb98', -10); }
  if (k === 'wolves') { poly(g, '#7c8083', -10, 1, -4, -10, 5, -9, 10, 1, 0, 6); poly(g, '#23282b', -4, 3, -2, -4, 3, -4, 5, 3); }
});
/* what the plug-in files leave lying about: see the top of places.js and gods.js */
const planted = k => k === 1 || k === 3 ? tree(k) : spr('pt' + k, 34, 38, 17, 32, g => { g.fillStyle = '#0002'; g.beginPath(); g.ellipse(3, 1, 9, 3.6, 0, 0, 7); g.fill(); const blob = (c, x, y, a, b) => { g.fillStyle = c; g.beginPath(); g.ellipse(x, y, a, b, 0, 0, 7); g.fill(); };
  if (k === 2) { g.fillStyle = '#e9e6da'; g.fillRect(-1.1, -10, 2.2, 11); g.fillStyle = '#3d3d38'; g.fillRect(-1.1, -7, 1.2, .8); g.fillRect(0, -4, 1.1, .8); blob('#7ba84e', 0, -16, 6, 8); blob('#9bc665', -1.6, -18, 3.6, 5); }
  else if (k === 4) { g.fillStyle = '#5a3a3a'; g.fillRect(-1.3, -8, 2.6, 9); blob('#e08fb0', 0, -14, 9, 6.6); blob('#f6bcd2', -2.4, -16, 5.4, 4); g.fillStyle = '#f6bcd2'; g.fillRect(-7, 0, 1.6, 1); g.fillRect(5, 2, 1.6, 1); }
  else if (k === 5) { poly(g, '#c06a34', -1.4, 1, 1.4, 1, 4.4, -12, 2, -12, 0, -5, -4, -12, -6, -12); blob('#6f8f2f', -4, -13, 7.5, 2.8); blob('#8fae3f', 4, -16, 8, 3); }
  else { g.fillStyle = '#3d2a1a'; g.fillRect(-2.6, -8, 5.2, 9); blob('#264d22', 0, -13, 11.5, 7); blob('#376a30', -3, -16, 6.5, 4); } });
const mark = (k, v = 0) => spr('m' + k + v, 60, 70, 30, 58, g => { const dot = (c, x, y, a, b) => { g.fillStyle = c; g.beginPath(); g.ellipse(x, y, a, b ?? a, 0, 0, 7); g.fill(); };
  if (k === 'golem') { dot('#0003', 1, .6, 7, 3); const c = '#c9c4ba'; g.fillStyle = shade(c, -.3); g.fillRect(-3.4, -6, 2.8, 6.4); g.fillRect(.8, -6, 2.8, 6.4); g.fillStyle = c; g.fillRect(-5, -14, 10, 8.4); g.fillStyle = shade(c, -.2); g.fillRect(2.4, -14, 2.6, 8.4); g.fillRect(-7.6, -14, 2.6, 11); g.fillRect(5, -14, 2.6, 11); g.fillStyle = c; g.fillRect(-2.4, -19, 4.8, 5); g.fillStyle = '#a8433a'; g.fillRect(-1.6, -17.4, 1, 1); g.fillRect(.7, -17.4, 1, 1); g.fillStyle = shade(c, -.34); g.fillRect(-.5, -16.6, 1, 2.2);
    if (v) { g.fillStyle = '#5b9c45'; g.fillRect(-5, -14, 4.4, 2); g.fillRect(-7.6, -9, 2.6, 3); g.fillRect(1, -8, 4, 2.4); g.fillRect(-2.4, -19.6, 3, 1.4); g.fillStyle = '#3f7f36'; g.fillRect(6, -6, 1, 4); dot('#e0483e', 6.5, -7, 1.7); dot('#f2b632', 6.5, -7, .7); } }
  if (k === 'oak') { const z = v % 10, cutb = v / 10 | 0, q = [.4, .7, 1, 1.35, 1.7][z - 1] || 1; g.scale(q, q); dot('#0002', 4, 1, 13, 5); poly(g, '#5f422b', -3.4, 1.6, 3.4, 1.6, 2, -12, -2, -12); poly(g, '#4b3322', .6, 1.8, 3.4, 1.6, 2, -12, .4, -12); g.strokeStyle = '#5f422b'; g.lineWidth = 2; g.beginPath(); g.moveTo(0, -8); g.lineTo(-9, -15); g.moveTo(0, -9); g.lineTo(9, -16); g.stroke(); const B = [[-8, -17, 7.5], [8, -18, 7.5], [0, -25, 7], [0, -17, 8]].slice(0, 4); B.forEach(([x, y, a], i) => { if (i < cutb) return; dot('#3a7431', x, y, a, a * .84); dot('#569440', x - 1.8, y - 2.2, a * .62, a * .5); }); for (let i = 0; i < Math.min(2, cutb); i++) dot('#d9b98a', i ? 9.6 : -9.6, i ? -16.6 : -15.6, 1.6, 1.3); }
  if (k === 'flag') { g.fillStyle = '#6b4a30'; g.fillRect(7, -30, 1.4, 26); poly(g, '#f2b632', 8.4, -30, 20, -27.5, 15.5, -25, 20, -21.5, 8.4, -20); poly(g, '#fff3', 8.4, -30, 20, -27.5, 8.4, -27); }
  if (k === 'mound') { poly(g, '#6fa348', 0, -11, 16, -1.4, 0, 7.4, -16, -1.4); poly(g, '#8cc05c', 0, -11, 11, -4.6, 0, 1, -11, -4.6); if (v) for (const [x, y] of v === 1 ? [[-6, -2], [4, -5]] : [[6, 0], [-2, -6], [-9, -1]]) { poly(g, '#a3a7a4', x - 2.6, y, x, y + 1.3, x, y - 1.7, x - 2.6, y - 3); poly(g, '#777c79', x + 2.6, y, x, y + 1.3, x, y - 1.7, x + 2.6, y - 3); } }
  if (k === 'glint') { poly(g, '#fff8d0', 0, -7, 1, -4, 4, -3, 1, -2, 0, 1, -1, -2, -4, -3, -1, -4); }
  if (k === 'older') { poly(g, '#7f8784', -12, 0, -2, 5, -2, -7, -5, -5, -7, -12, -10, -9, -12, -10); poly(g, '#5f6764', 12, 0, 1, 5.5, 1, -3, 5, -9, 8, -6, 10, -12, 12, -11); poly(g, '#8f9794', -4, -6, 4, -10, 4, -15, 0, -12, -4, -13); g.fillStyle = '#4f8a3d'; g.fillRect(-12, -2, 4, 2.4); g.fillRect(-6, -7, 3, 1.6); g.fillRect(6, -1, 4, 2.4); g.fillRect(-1, -13, 3, 1.4); g.fillRect(-3, 3, 3, 1.4); } });
let mkV = null, mkT = 0, mkS = null;
function marks() { // tile -> what stands on it, gathered twice a second
  const now = performance.now(); if (mkV && mkS === S && now - mkT < 500) return mkV; const M = {}, Y = Sim.year(), q = S.places, add = (i, s, over) => { if (Number.isInteger(i) && i >= 0 && i < N) (M[i] = M[i] || []).push([s, over]); }; let sig = '';
  try { if (q) { for (const o of q.strata || []) { sig += 's' + o.id; for (let b = -2; b <= 2; b++) for (let a = -2; a <= 2; a++) { const x = o.x + a, y = o.y + b; if (a * a + b * b > 5 || x < 0 || y < 0 || x >= W || y >= H) continue; if (Sim.ter().type[x + y * W] > 1) add(x + y * W, mark('mound', a * a + b * b > 3 ? 0 : 1 + (x * 3 + y * 5) % 2)); } }
    for (const o of q.books || []) { sig += 'b' + o.id; add(Math.round(o.x) + Math.round(o.y) * W, mark('glint')); } for (const o of q.oaks || []) { const z = Math.max(1, Math.min(5, o.z || 1)), c = Math.min(3, (o.br || []).filter(b => b.end).length); sig += 'o' + o.i + z + c; add(o.i, mark('oak', z + c * 10), 1); } for (const o of q.golems || []) { sig += 'g' + o.i + (o.alone ? 1 : 0); add(o.i, mark('golem', o.alone ? 1 : 0), 1); } sig += 't' + (q.nt || 0) + Object.keys(q.trees || {}).length; } } catch (e) {}
  for (const t of S.tl) if (t.gold > Y) { sig += 'f' + t.id; add(t.x + t.y * W, mark('flag'), 1); } if (S.gods && S.gods.old) for (const o of S.gods.old.towns || []) if (o.found) { sig += 'r' + o.x + o.z; add(o.x + o.z * W, mark('older')); }
  M.sig = sig; mkV = M; mkT = now; mkS = S; return M;
}
const tint = (c, a = .3) => spr('t' + c + a, 34, 18, 17, 9, g => { g.globalAlpha = a; poly(g, c, 0, -8, 16, 0, 0, 8, -16, 0); });
const ore = k => spr('or' + k, 14, 10, 7, 5, g => { g.fillStyle = k === 1 ? '#d9a27c' : '#5fe0e0'; for (const [x, y] of [[-4, 0], [0, -2], [3, 1], [-1, 2]]) g.fillRect(x, y, 2, 1.6); });
const SKIN = ['#f0c8a0', '#d9a06f', '#a86f45', '#7a4a2c', '#eab68a'];
const fig = (c, sk, kid) => spr('p' + c + sk + kid, 12, 18, 6, 15, g => { const s = kid ? .68 : 1; g.scale(s, s); g.fillStyle = '#0003'; g.beginPath(); g.ellipse(0, .5, 3.6, 1.6, 0, 0, 7); g.fill(); g.fillStyle = '#2b3440'; g.fillRect(-1.9, -3.6, 1.7, 3.8); g.fillRect(.2, -3.6, 1.7, 3.8); g.fillStyle = c; g.fillRect(-2.6, -8, 5.2, 4.8); g.fillStyle = shade(c, -.25); g.fillRect(1.2, -8, 1.4, 4.8); g.fillStyle = SKIN[sk]; g.fillRect(-2, -11.8, 4, 3.9); g.fillStyle = ['#3b2a1c', '#1e1a18', '#8a5a2c'][sk % 3]; g.fillRect(-2.1, -12.6, 4.2, 1.6); });

/* ---------- painting the land ---------- */
const OX = W * 16, OY = 90, WW = W * 32, WH = W * 16 + 130;
const lv = (x, y) => { const T = Sim.ter(); return T.lvl[Math.max(0, Math.min(W - 1, x | 0)) + Math.max(0, Math.min(H - 1, y | 0)) * W]; };
const px = (x, y) => OX + (x - y) * 16, py = (x, y, l) => OY + (x + y) * 8 - l * 7;
const clanAt = i => { if (view) return view.o[i]; const o = Sim.own()[i]; return o ? S.towns[o].clan : 0; };
function paint(g, r, folk) { // r: visible world rectangle, folk: people grouped by tile, so they pass behind houses
  const lk = mode(), ln = lk === 'clans' ? null : lens(), reg = ln ? i => Sim.own()[i] : clanAt, colOf = c => ln ? (ln[c] || NOBODY).col : S.clans[c].col;
  const T = Sim.ter(), m = S.m % 12, bl = view ? {} : S.bl, poi = {}, mk = view ? {} : marks(), pt = !view && S.places && S.places.trees || {}; for (const o of S.poi) if (Object.keys(o.by).length) poi[o.x + o.y * W] = o.k;
  for (let d = 0; d < W + H - 1; d++) {
    const yy = OY + d * 8; if (yy - 60 > r.b || yy + 60 < r.t) continue;
    for (let x = Math.max(0, d - H + 1), e = Math.min(W - 1, d); x <= e; x++) {
      const y = d - x, X = OX + (x - y) * 16; if (X < r.l - 24 || X > r.r + 24) continue;
      const i = x + y * W, t = T.type[i], l = T.lvl[i], Y = yy - l * 7; if (t === 0 && l === 0) continue;
      const dl = Math.max(0, l - (y < H - 1 ? T.lvl[i + W] : 0), l - (x < W - 1 ? T.lvl[i + 1] : 0)); put(g, tile(t, Math.min(6, dl), (x * 7 + y * 13 + (x * y) % 5) % 3), X, Y);
      const b = bl[i], rd = !view && S.rd[i];
      if (rd) { g.strokeStyle = rd === 2 ? '#8a6238' : '#c9a873'; g.lineWidth = 5; g.lineCap = 'round'; g.beginPath(); let k = 0; for (const [a, c] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) { const j = i + a + c * W; if (x + a < 0 || x + a >= W || y + c < 0 || y + c >= H) continue; if (S.rd[j] || (bl[j] && bl[j].k === 'well')) { g.moveTo(X, Y); g.lineTo(X + (a - c) * 8, Y + (a + c) * 4); k++; } } if (!k) { g.moveTo(X, Y); g.lineTo(X + .1, Y); } g.stroke(); }
      if (ui.bord || view || ln) { const c = reg(i); if (c && t > 1) { const col = colOf(c); put(g, tint(col, ln ? .58 : .3), X, Y); if (ln) g.globalAlpha = .85; g.strokeStyle = col; g.lineWidth = 2; g.lineCap = 'butt'; g.beginPath(); if (x < W - 1 && reg(i + 1) !== c) { g.moveTo(X + 15, Y); g.lineTo(X, Y + 7.5); } if (x && reg(i - 1) !== c) { g.moveTo(X - 15, Y); g.lineTo(X, Y - 7.5); } if (y < H - 1 && reg(i + W) !== c) { g.moveTo(X - 15, Y); g.lineTo(X, Y + 7.5); } if (y && reg(i - W) !== c) { g.moveTo(X + 15, Y); g.lineTo(X, Y - 7.5); } g.stroke(); g.globalAlpha = 1; } }
      const mks = mk[i]; if (mks && !b && !rd) for (const q of mks) if (!q[1]) put(g, q[0], X, Y);
      if (b) { if (b.ruin) { if (Sim.year() - b.ruin < 220) put(g, other('ruin'), X, Y); } else if (b.k === 'house') put(g, house(b), X, Y); else if (b.k === 'farm') put(g, farm(m), X, Y); else put(g, other(b.k, b.f2 ? S.faiths[b.f2].col : ''), X, Y); }
      else if (poi[i]) put(g, other(poi[i] === 'temple' ? 'temple0' : poi[i]), X, Y); else if (mks && !b && (mks.some(q => q[1]) || i % 3)) ; else if ((pt[i] || T.tree[i]) && !rd) put(g, pt[i] ? planted(pt[i]) : tree(T.tree[i]), X + (i * 7 % 7 - 3), Y + (i * 5 % 3 - 1)); else if (T.ore[i]) put(g, ore(T.ore[i]), X, Y);
      if (mks) for (const q of mks) if (q[1]) put(g, q[0], X, Y);
      if (folk && folk[i]) for (const q of folk[i]) q();
    }
  }
}
const mobile = Math.min(screen.width, screen.height) < 700, SC = mobile ? 1.4 : 2; let bake = null, bakeV = '', bakeT = 0, dirty = true;
let hsT = 0, hsV = '', hsS = null; const houseSig = () => { const n = performance.now(); if (hsS === S && n - hsT < 1500) return hsV; let h = 0; for (const i in S.bl) { const b = S.bl[i]; if (b.k === 'house') h = (h * 31 + (b.lv || 0) * 7 + (b.z || 1) + +i) | 0; } hsT = n; hsS = S; return hsV = '' + h; }; // houses go up and down in the world without being rebuilt
function rebake(now) { const v = lensKey() + '|' + (view ? '' : marks().sig + '|' + houseSig()) + '|' + S.v + '|' + S.v2 + '|' + ui.bord + '|' + (view ? view.y : '') + '|' + (S.m % 12 / 3 | 0); if (!dirty && (v === bakeV || now - bakeT < 1300)) return; if (!bake) { bake = document.createElement('canvas'); bake.width = WW * SC; bake.height = WH * SC; } const g = bake.getContext('2d'); g.setTransform(1, 0, 0, 1, 0, 0); g.clearRect(0, 0, bake.width, bake.height); g.scale(SC, SC); paint(g, { l: 0, t: 0, r: WW, b: WH }); bakeV = v; bakeT = now; dirty = false; }

/* ---------- people walking about (for show: the simulation only knows which town they are in) ---------- */
const vis = new Map(), workOf = p => { try { const i = Sim.workplace(p); return Number.isInteger(i) && i >= 0 && i < N && Math.hypot(i % W - S.towns[p.town].x, (i / W | 0) - S.towns[p.town].y) < 14 ? i : -1; } catch (e) { return -1; } };
function wander(dt, r) {
  const idx = Sim.idx(); for (const id of vis.keys()) if (!idx.has(id)) vis.delete(id);
  for (const p of S.people) {
    const t = S.towns[p.town]; let v = vis.get(p.id); if (!v) vis.set(p.id, v = { x: t.x + Math.random() * 3 - 1.5, y: t.y + Math.random() * 3 - 1.5, w: Math.random() * 4, tw: t.id }); 
    if (p.id !== follow) { const X = px(t.x, t.y), Y = py(t.x, t.y, 1); if (X < r.l - 260 || X > r.r + 260 || Y < r.t - 190 || Y > r.b + 190) { if (v.tw !== t.id) { v.x = t.x; v.y = t.y; v.tw = t.id; v.gx = undefined; } continue; } }
    if (v.tw !== t.id) { v.tw = t.id; v.gx = t.x; v.gy = t.y; v.w = 0; v.fast = 1; }
    if (v.w > 0) { v.w -= dt; continue; }
    if (v.gx === undefined) { const q = Math.random(), h = p.h, R = 2 + Math.sqrt(t.pop) * .8; const job = q > .66 && workOf(p); if (q < .36 && h >= 0) { v.gx = h % W + .5; v.gy = (h / W | 0) + .55; } else if (job >= 0 && job !== false) { v.gx = job % W + .3 + Math.random() * .4; v.gy = (job / W | 0) + .55; } else { v.gx = t.x + (Math.random() * 2 - 1) * R; v.gy = t.y + (Math.random() * 2 - 1) * R; } if (Sim.ter().type[Math.round(v.gx) + Math.round(v.gy) * W] < 2) { v.gx = undefined; v.w = .3; continue; } }
    const dx = v.gx - v.x, dy = v.gy - v.y, d = Math.hypot(dx, dy), s = (v.fast ? 5 : .75) * dt; if (d <= s) { v.x = v.gx; v.y = v.gy; v.gx = undefined; v.fast = 0; v.w = 1 + Math.random() * 6; } else { const nx = v.x + dx / d * s, ny = v.y + dy / d * s, wet = (x, y) => Sim.ter().type[Math.round(x) + Math.round(y) * W] < 2; if (!v.fast && wet(nx, ny) && !wet(v.x, v.y)) { v.gx = undefined; v.w = .5; } else { v.x = nx; v.y = ny; } }
  }
}
const spotOf = (x, y) => { const X = Math.round(x), Y = Math.round(y); return [px(x, y), py(x, y, lv(X, Y))]; };

/* ---------- camera ---------- */
const cam = { x: WW / 2, y: WH / 2, z: 1 }; let dpr = 1, VW = 1, VH = 1, cool = 0;
function size() { dpr = Math.min(3, devicePixelRatio || 1); VW = innerWidth; VH = innerHeight; cv.width = VW * dpr; cv.height = VH * dpr; }
const wide = () => VW >= 900, midX = () => wide() ? (VW - 392) / 2 : VW / 2, midY = () => wide() || !tab ? VH / 2 : VH * .3;
const minZ = () => Math.min(.42, VW / WW * .95);
function go(x, y, z) { [cam.x, cam.y] = spotOf(x, y); if (z) cam.z = Math.max(cam.z, z); }
function home() { const t = S.tl[0] || { x: 48, y: 48 }; cam.z = 0; go(t.x, t.y, mobile ? 1.7 : 2.1); }
const toW = (sx, sy) => [(sx - midX()) / cam.z + cam.x, (sy - midY()) / cam.z + cam.y];
function zoom(k, sx, sy) { const [a, b] = toW(sx, sy); cam.z = Math.max(minZ(), Math.min(5, cam.z * k)); cam.x = a - (sx - midX()) / cam.z; cam.y = b - (sy - midY()) / cam.z; clampCam(); }
function clampCam() { cam.x = Math.max(100, Math.min(WW - 100, cam.x)); cam.y = Math.max(60, Math.min(WH - 60, cam.y)); }
function pickTile(sx, sy) { const [a, b] = toW(sx, sy); let best = -1; for (let l = 7; l >= 0; l--) { const u = (a - OX) / 16, w = (b - OY + l * 7) / 8, x = Math.round((u + w) / 2), y = Math.round((w - u) / 2); if (x < 0 || y < 0 || x >= W || y >= H) continue; if (Sim.ter().lvl[x + y * W] === l) { best = x + y * W; break; } } return best; }
const ptr = new Map(); let moved = 0, pinch = 0;
cv.addEventListener('pointerdown', e => { try { cv.setPointerCapture(e.pointerId); } catch (_) {} ptr.set(e.pointerId, [e.clientX, e.clientY]); if (ptr.size === 1) moved = 0; pinch = 0; touchTime(); });
cv.addEventListener('pointermove', e => { const p = ptr.get(e.pointerId); if (!p) return; const nx = e.clientX, ny = e.clientY; if (ptr.size === 1) { moved += Math.hypot(nx - p[0], ny - p[1]); if (moved > 6) { cam.x -= (nx - p[0]) / cam.z; cam.y -= (ny - p[1]) / cam.z; follow = 0; clampCam(); } } else { moved = 99; p[0] = nx; p[1] = ny; const [a, b] = [...ptr.values()], d = Math.hypot(a[0] - b[0], a[1] - b[1]); if (pinch) zoom(d / pinch, (a[0] + b[0]) / 2, (a[1] + b[1]) / 2); pinch = d; } p[0] = nx; p[1] = ny; });
const up = e => { const had = ptr.delete(e.pointerId); pinch = 0; if (had && e.type === 'pointerup' && !ptr.size && moved < 7) tap(e.clientX, e.clientY); };
cv.addEventListener('pointerup', up); cv.addEventListener('pointercancel', up);
cv.addEventListener('wheel', e => { e.preventDefault(); zoom(Math.exp(-e.deltaY * .0016), e.clientX, e.clientY); }, { passive: false });
addEventListener('keydown', e => { touchTime(); if (/INPUT/.test(e.target.tagName)) return; const s = 60 / cam.z, k = { ArrowLeft: [-s, 0], ArrowRight: [s, 0], ArrowUp: [0, -s], ArrowDown: [0, s] }[e.key]; if (k) { cam.x += k[0]; cam.y += k[1]; follow = 0; clampCam(); } else if (e.key === '+' || e.key === '=') zoom(1.2, midX(), midY()); else if (e.key === '-') zoom(1 / 1.2, midX(), midY()); else if (e.key === 'Escape') { god = ''; bars(); } });
function tap(sx, sy) {
  if (busy) return; const i = pickTile(sx, sy);
  if (god) { if (i < 0) { toast('That is past the edge of the world.'); return; } if (Date.now() < nudgeAt) { toast('Give it a moment. They are still talking about the last one.'); return; } nudgeAt = Date.now() + 4000; const g = god, before = S.eid; let m = Sim.power[god](i); if (typeof m !== 'string') m = 'Done.'; afterNudge(before); if (g === 'lightning' || g === 'star') flash = { i, t: 1, g }; toast(m); god = ''; if (!wide()) godOpen = false; dirty = true; bars(); refresh(1); save(); return; }
  if (view) return; let best = null, bd = 18; if (cam.z > .8 && mode() === 'clans') for (const p of S.people) { const v = vis.get(p.id); if (!v) continue; const [a, b] = spotOf(v.x, v.y), d = Math.hypot((a - cam.x) * cam.z + midX() - sx, (b - 5 - cam.y) * cam.z + midY() - sy); if (d < bd) { bd = d; best = p; } }
  if (best) return open('p', best.id); if (i < 0) return; const b = S.bl[i]; if (mode() !== 'clans' && Sim.own()[i]) return open('t', Sim.own()[i]); if (b && b.k === 'house' && b.f && Sim.idx().has(b.f) && !b.ruin) return open('p', b.f); if (b && b.f2) return open('f', b.f2); const note = notes(i); if (note) toast(note); const o = Sim.own()[i]; if (o) return open('t', o); if (sel) { sel = null; refresh(1); } else if (!wide() && tab) { tab = ''; refresh(1); }
}
function notes(i) { // a word about whatever was tapped
  const x = i % W, y = i / W | 0, q = S.places, near = (o, d) => Math.max(Math.abs(o.x - x), Math.abs((o.y ?? o.z) - y)) <= d; if (S.gods && S.gods.old) { const o = (S.gods.old.towns || []).find(o => o.found && Math.max(Math.abs(o.x - x), Math.abs(o.z - y)) < 2); if (o) return `The ruins of ${o.n}, from the world before this one.`; } if (!q) return '';
  const g = (q.golems || []).find(o => near(o, 1)); if (g) return g.alone ? `${g.n}, a golem. It has been looking after an empty town since year ${g.alone}.` : `${g.n}, a golem${g.by ? `, built by ${g.by} in year ${g.y0}` : ''}.`; const o = (q.oaks || []).find(o => near(o, 1)); if (o) return `The oak of ${(o.n || []).join(' and ')}, planted in year ${o.y}. ${nS(o.c, 'living descendant')}.`; const s = (q.strata || []).find(o => near(o, 2)); return s && !S.bl[i] ? `${s.n} is under here. People lived in it from year ${s.y0} to ${s.y1}.` : '';
}
let flash = null, nudgeAt = 0;

/* ---------- each frame ---------- */
let skips = 0, slow = 16, heavy = 0, last = 0, uiT = 0, saveT = 0, idle = Date.now(), idleMark = null;
function touchTime() { const n = Date.now(); if (n - idle > 12e5 && idleMark && !busy && Sim.year() - idleMark.y >= 5) report(idleMark, 'While you were gone'); idle = n; idleMark = tally(); }
function frame(now) {
  requestAnimationFrame(frame); if (undone && !undone.res && !undone.bad && ++skips % 4) return; const dt = Math.min(.1, (now - last) / 1000 || 0), real = Math.min(2, (now - last) / 1000 || 0); last = now; if (busy) return;
  const sp = SPEED.find(s => s[0] === ui.sp)[2]; if (sp && !view && $('rep').hidden) { acc += real * 12 / sp; const t0 = performance.now(); while (acc >= 1) { Sim.step(); acc--; if (performance.now() - t0 > 24) { acc = Math.min(acc, 1); break; } } }
  if (follow) { const v = vis.get(follow); if (v && Sim.idx().has(follow)) { const [a, b] = spotOf(v.x, v.y); cam.x += (a - cam.x) * Math.min(1, dt * 5); cam.y += (b - cam.y) * Math.min(1, dt * 5); } else follow = 0; }
  const z = cam.z * dpr, mx = midX(), my = midY(), r = { l: cam.x - mx / cam.z, t: cam.y - my / cam.z, r: cam.x + (VW - mx) / cam.z, b: cam.y + (VH - my) / cam.z };
  if (!view) wander(dt, r); cx.setTransform(1, 0, 0, 1, 0, 0); cx.fillStyle = GROUND[0]; cx.fillRect(0, 0, cv.width, cv.height); cx.setTransform(z, 0, 0, z, mx * dpr - cam.x * z, my * dpr - cam.y * z);
  if (!undone || undone.res || undone.bad) slow = slow * .96 + real * 1000 * .04; if (slow > 45 && now > 6000 && !heavy) heavy = 1; // struggling device: use the pre-drawn map at every zoom
  const near = !heavy && cam.z > (mobile ? 1.15 : 1.5), folk = {};
  if (!view && cam.z > .55) for (const p of S.people) { const v = vis.get(p.id); if (!v) continue; const [a, b] = spotOf(v.x, v.y); if (a < r.l - 9 || a > r.r + 9 || b < r.t - 9 || b > r.b + 20) continue; const f = () => { if (sel && sel.k === 'p' && sel.id === p.id) { cx.strokeStyle = '#fff'; cx.lineWidth = 1.6; cx.beginPath(); cx.ellipse(a, b, 6, 3, 0, 0, 7); cx.stroke(); } put(cx, fig(S.clans[p.clan].col, p.id % 5, Sim.age(p) < 14 ? 1 : 0), a, b - (v.gx !== undefined && v.w <= 0 ? Math.abs(Math.sin(now / 110 + p.id)) * .9 : 0)); }; const k = Math.round(v.x) + Math.round(v.y) * W; (folk[k] = folk[k] || []).push(f); }
  if (near) paint(cx, r, folk); else { rebake(now); cx.drawImage(bake, 0, 0, WW, WH); for (const k in folk) for (const f of folk[k]) f(); }
  if (!view) { if (mode() === 'trade') routes(); traffic(now); }
  if (flash) { const x = flash.i % W, y = flash.i / W | 0, [a, b] = spotOf(x, y); cx.globalAlpha = flash.t; if (flash.g === 'lightning') { cx.strokeStyle = '#fffbe0'; cx.lineWidth = 3; cx.beginPath(); cx.moveTo(a + 14, b - 150); cx.lineTo(a - 6, b - 80); cx.lineTo(a + 8, b - 76); cx.lineTo(a, b); cx.stroke(); } else { cx.strokeStyle = '#ffd98a'; cx.lineWidth = 5; cx.beginPath(); cx.moveTo(a + 130 * flash.t, b - 170 * flash.t); cx.lineTo(a + 190 * flash.t, b - 250 * flash.t); cx.stroke(); } cx.beginPath(); cx.fillStyle = '#fff'; cx.ellipse(a, b, 26 * (1 - flash.t), 13 * (1 - flash.t), 0, 0, 7); cx.fill(); cx.globalAlpha = 1; flash.t -= dt * 1.1; if (flash.t <= 0) flash = null; }
  const mo = S.m % 12; cx.setTransform(dpr, 0, 0, dpr, 0, 0); if ((mo < 2 || mo === 11) && ui.sp !== 'fast' && !view) { cx.fillStyle = 'rgba(214,234,246,.16)'; cx.fillRect(0, 0, VW, VH); }
  labels(mx, my); if (now - uiT > 700) { uiT = now; refresh(); } if (now - saveT > 25000) { saveT = now; save(); }
}
function traffic(now) { // carts and boats on trade routes
  const d = spr('cart', 14, 12, 7, 8, g => { g.fillStyle = '#7a5735'; g.fillRect(-5, -5, 9, 4); g.fillStyle = '#efc443'; g.fillRect(-4, -7, 7, 2.4); g.fillStyle = '#2b3440'; g.beginPath(); g.arc(-3, 0, 1.6, 0, 7); g.arc(3, 0, 1.6, 0, 7); g.fill(); }), bt = spr('boat', 16, 20, 8, 15, g => { poly(g, '#7a5735', -7, -2, 7, -2, 4, 2, -4, 2); poly(g, '#fff', 0, -13, 6, -4, 0, -4); g.fillStyle = '#4b3322'; g.fillRect(-.8, -13, 1, 11); });
  for (const k in S.rt) { const q = S.rt[k]; if (!q.rd || q.ban) continue; const [i, j] = k.split('|').map(Number), A = S.towns[i], B = S.towns[j]; if (q.p) { const n = q.p.length - 1, u = (now / 1400 + i * 9) % (n * 2), w = u > n ? n * 2 - u : u, a = q.p[Math.floor(w)], b = q.p[Math.min(n, Math.ceil(w))], f = w % 1, [x, y] = spotOf(a % W, a / W | 0), [X, Y] = spotOf(b % W, b / W | 0); put(cx, d, x + (X - x) * f, y + (Y - y) * f); } else if (q.sea) { const u = (now / 26000 + i * .3) % 2, f = u > 1 ? 2 - u : u, x = A.x + (B.x - A.x) * f, y = A.y + (B.y - A.y) * f; if (Sim.ter().type[Math.round(x) + Math.round(y) * W] < 2) put(cx, bt, px(x, y), py(x, y, 0)); } }
}
function labels(mx, my) {
  const ln = mode() === 'clans' ? null : lens();
  const L = view ? view.t.map(t => ({ x: t[0], y: t[1], c: t[2], p: t[3], n: t[4] })) : S.tl.map(t => ({ x: t.x, y: t.y, c: t.clan, p: t.pop, n: t.n, w: ln && (ln[t.id] || NOBODY) })), used = []; L.sort((a, b) => b.p - a.p); cx.textAlign = 'center'; cx.textBaseline = 'middle';
  for (const t of L) { const [a, b] = spotOf(t.x, t.y), X = (a - cam.x) * cam.z + mx, Y = (b - cam.y) * cam.z + my - 22 * Math.min(1.8, cam.z) - 12; cx.font = '700 14px "Alegreya Sans",sans-serif'; const s = t.n + '  ' + (t.w ? t.w.word : t.p), w = cx.measureText(s).width + 24; if (X < -60 || X > VW + 60 || Y < -20 || Y > VH + 20 || used.some(u => Math.abs(u[0] - X) < (u[2] + w) / 2 && Math.abs(u[1] - Y) < 22)) continue; used.push([X, Y, w]); cx.fillStyle = '#0c2430e0'; cx.beginPath(); cx.roundRect(X - w / 2, Y - 11, w, 22, 6); cx.fill(); cx.fillStyle = t.w ? t.w.col : S.clans[t.c].col; cx.beginPath(); cx.roundRect(X - w / 2 + 5, Y - 5, 10, 10, 3); cx.fill(); cx.fillStyle = '#fff'; cx.fillText(s, X + 6, Y + .5); }
  if (sel && sel.k === 'p' && !view) { const v = vis.get(sel.id); if (v && Sim.idx().has(sel.id)) { const [a, b] = spotOf(v.x, v.y); cx.font = '800 15px "Alegreya Sans",sans-serif'; cx.lineWidth = 4; cx.strokeStyle = '#0c2430'; cx.fillStyle = '#fff'; const X = (a - cam.x) * cam.z + mx, Y = (b - 17 - cam.y) * cam.z + my; cx.strokeText(Sim.name(sel.id), X, Y); cx.fillText(Sim.name(sel.id), X, Y); } }
}

/* ---------- controls and panels ---------- */
const GOD = [['lightning', 'Lightning', 'Tap somewhere to strike it.'], ['harvest', 'Good harvest', 'Tap a town to bless its fields.'], ['people', 'Send people', 'Tap a town for wanderers, or empty land for a new clan.'], ['settle', 'Settle here', 'Tap empty land. The nearest town will send families.'], ['star', 'Falling star', 'Tap where it should land.']];
let godOpen = false, toastT = 0;
function toast(t) { $('toast').textContent = t; $('toast').style.top = $('top').getBoundingClientRect().bottom + 8 + 'px'; $('toast').hidden = false; clearTimeout(toastT); toastT = setTimeout(() => $('toast').hidden = true, 3800); }
let praying = 0;
function bars() {
  praying = S ? prayers().length : 0;
  $('speed').innerHTML = SPEED.map(s => `<button data-sp="${s[0]}" aria-pressed="${ui.sp === s[0]}" ${s[2] ? `aria-label="${s[1]} per year" title="${s[1]} per year"` : ''}>${s[1]}</button>`).join('');
  $('god').innerHTML = `<button data-god="" aria-expanded="${godOpen}">${godOpen ? 'Close' : 'Nudge' + (praying ? `<span class="badge" aria-label="${praying} asking for something">${praying}</span>` : '')}</button>` + (godOpen ? gods().map(g => `<button data-god="${g[0]}" aria-pressed="${god === g[0]}">${g[1]}</button>`).join('') + (praying && !god && !wide() ? `<div class="asks">${prayers().slice(-2).reverse().map(prayRow).join('')}</div>` : '') : '');
  lookBar();
  $('tabs').innerHTML = [['story', 'Story'], ['clans', 'Clans'], ['people', 'People'], ['faith', 'Beliefs'], ['world', 'World']].map(t => `<button role="tab" data-tab="${t[0]}" aria-selected="${tab === t[0]}">${t[1]}</button>`).join('');
}
function open(k, id) { if (sel && !(sel.k === k && sel.id === id)) { trail.push(sel); if (trail.length > 30) trail.shift(); } else if (!sel) trail.length = 0; sel = { k, id }; if (!tab) tab = 'story'; if (!wide()) { godOpen = lookOpen = false; god = ''; } if (k === 'p' && id !== follow) { follow = 0; const v = vis.get(id), p = Sim.idx().get(id); if (p) { const t = S.towns[p.town]; if (v && v.tw === t.id) go(v.x, v.y, 1.4); else go(t.x, t.y, 1.4); } } if (k === 't') { const t = S.towns[id]; if (!t.end) go(t.x, t.y); follow = 0; } bars(); refresh(1); $('body').scrollTop = 0; }
const P = id => id && (Sim.idx().has(id) || S.dead[id]) ? `<button class="lk" data-o="p" data-id="${id}">${esc(nm(id))}</button>` : id ? 'someone forgotten' : '';
const TW = id => S.towns[id] ? `<button class="lk" data-o="t" data-id="${id}">${esc(S.towns[id].n)}</button>` : '';
const FA = id => S.faiths[id] ? `<button class="lk" data-o="f" data-id="${id}">${esc(S.faiths[id].n)}</button>` : 'nothing in particular';
const hasWhy = e => !!(e.id && (e.w || (e.by && e.by.length)));
const flyTo = e => e.x !== undefined ? `data-x="${e.x}" data-z="${e.z}"` : '';
const evs = (L, max) => `<ul>${L.slice(0, max).map(e => `<li class="evl"><button class="ev ${e.i > 2 ? 'b' : ''}" ${flyTo(e)}><i>${e.y}</i><span>${esc(plain(e.t))}</span></button>${hasWhy(e) ? `<button class="why" data-why="${e.id}" aria-label="Why? ${esc(plain(e.t)).slice(0, 80)}">Why?</button>` : ''}</li>`).join('')}</ul>`;
const dlist = o => { const by = new Map(); for (const [a, b] of o) if (b) by.set(a, by.has(a) ? by.get(a) + '<br>' + b : b); o = [...by]; return o.length ? `<dl>${o.map(([a, b]) => `<dt>${a}</dt><dd>${b}</dd>`).join('')}</dl>` : ''; };
const clanRow = c => { const T = S.tl.filter(t => t.clan === c.id); return `<button class="row" data-o="c" data-id="${c.id}"><span class="sw" style="background:${c.col}"></span><span><b>${esc(c.n)}</b><small>${T.map(t => esc(t.n)).join(', ')}</small></span><em>${T.reduce((a, t) => a + t.pop, 0)}</em></button>`; };
function detail() {
  const back = '<button class="btn" data-back="1">Back</button>', Y = Sim.year();
  if (sel.k === 'why') return whyView(back); if (sel.k === 'wo') return withoutView(back);
  if (sel.k === 'p') {
    const p = Sim.idx().get(sel.id), d = S.dead[sel.id]; if (!p && !d) return `<div class="head"><h2>Forgotten</h2>${back}</div><p>Nobody remembers this person any more.</p>`;
    if (!p) { const kids = [...Sim.idx().values()].filter(q => q.mo === sel.id || q.fa === sel.id).map(q => q.id).concat(Object.keys(S.dead).filter(i => S.dead[i].mo === sel.id || S.dead[i].fa === sel.id).map(Number)); return `<div class="head"><h2>${esc(nm(sel.id))}</h2>${back}</div><p class="dim">${d.away ? `Went out in year ${Math.floor(d.d / 12) + 1} and has not come back yet. Born in year ${Math.max(1, Math.floor(d.b / 12) + 1)}` : `Lived from year ${Math.max(1, Math.floor(d.b / 12) + 1)} to ${Math.floor(d.d / 12) + 1}`}${d.b < 0 ? ', and arrived grown up' : ''}. ${esc(S.clans[d.c].n)} clan.${d.note ? ' Remembered as ' + esc(d.note.replace(/^who/, 'the one who')) + '.' : ''}</p>${dlist([['Parents', [d.mo, d.fa].filter(Boolean).map(P).join(' and ')], ['Children', kids.slice(0, 9).map(P).join(', ')], ...rows('person', { ...d, id: sel.id, away: Array.isArray(d.away) ? d.away : undefined })])}${d.bio ? `<h3>Life</h3>${evs(lifeOf(sel.id, d.bio), 20)}` : ''}`; }
    const tr = Object.keys(Sim.TRAITS).filter(k => p.tr[k] < .3 || p.tr[k] > .68).map(k => Sim.TRAITS[k][p.tr[k] > .5 ? 1 : 0]), o = []; for (let i = 0; i < p.op.length; i += 2) if (Sim.idx().has(p.op[i])) o.push([p.op[i], p.op[i + 1]]); o.sort((a, b) => b[1] - a[1]); const it = S.items.filter(i => i.h === p.id);
    return `<div class="head"><h2>${esc(nm(p.id))}</h2>${back}</div><p class="dim">${Math.floor(Sim.age(p))} years old. ${tr.length ? tr.join(', ').replace(/^./, c => c.toUpperCase()) + '.' : 'Even-tempered.'} ${esc(Sim.GOALS[p.g].replace(/^./, c => c.toUpperCase()))}${p.gd ? ', and managed it' : ''}.</p><div class="bar"><button class="btn ${follow === p.id ? 'x' : ''}" data-fol="${p.id}">${follow === p.id ? 'Following' : 'Follow'}</button></div>${dlist([['Home', TW(p.town)], ['Work', job(p)], ['Clan', `<button class="lk" data-o="c" data-id="${p.clan}">${esc(S.clans[p.clan].n)}</button>`], ['Partner', P(p.sp)], ['Parents', [p.mo, p.fa].filter(Boolean).map(P).join(' and ')], ['Children', p.kids.map(P).join(', ')], ['Likes', o.filter(x => x[1] > 25 && x[0] !== p.sp).slice(0, 4).map(x => P(x[0])).join(', ')], ["Can't stand", o.filter(x => x[1] < -30).slice(-3).map(x => P(x[0])).join(', ')], ['Believes in', FA(p.f)], ['Can make', p.k ? TOOLS[p.k] + ' tools' : 'very little'], ['Taste', p.ta.m + ' houses'], ['Carries', it.map(i => `${esc(i.name)} (made by ${esc(i.by)}, year ${i.y})`).join('; ')], ...rows('person', p)])}<h3>Life so far</h3>${evs(lifeOf(sel.id, p.bio).reverse(), 14)}`;
  }
  if (sel.k === 't') { const t = S.towns[sel.id], c = S.clans[t.clan]; if (t.end) return `<div class="head"><h2>${esc(t.n)}</h2>${back}</div><p>Abandoned in year ${t.end}. ${t.peak} people lived there at its height.</p>${dlist(rows('town', t))}${happened(e => e.T && e.T.includes(t.id), 'What happened here', 20)}`;
    const R = S.people.filter(p => p.town === t.id).sort((a, b) => (b.note ? 1 : 0) - (a.note ? 1 : 0) || a.b - b.b), tr = Object.keys(S.rt).filter(k => k.split('|').map(Number).includes(t.id)).map(k => [k.split('|').map(Number).find(x => x !== t.id), S.rt[k]]);
    return `<div class="head"><h2>${esc(t.n)}</h2>${back}</div><p class="dim">${t.pop} people, founded in year ${t.y0}.${t.hungry > 1 ? ' They are going hungry.' : ''}</p>${reasonBox(t)}${dlist([['Run by', t.gov ? Sim.GOV[t.gov][0] : ''], ['Leader', t.ld ? P(t.ld) : 'nobody'], ['Clan', `<button class="lk" data-o="c" data-id="${c.id}">${esc(c.n)}</button>${c.seat === t.id ? ', who decide things here' : ''}`], ['Tools', TOOLS[t.tool]], ['Mostly believes', FA(t.f)], ['Food', t.pop ? `${(t.food / t.pop / .85 * 12).toFixed(0)} months in store` : ''], ['Stores', ['wood', 'stone', 'iron', 'diamond'].map(g => Math.floor(t[g]) + ' ' + g).join(', ')], ['Trades with', tr.map(x => TW(x[0]) + (x[1].ban ? ' (stopped)' : '')).join(', ')], ...rows('town', t)])}${t.ld ? meter('The leader is', t.ap, feel(t.ap)) : ''}${c.seat !== t.id && t.loy !== undefined ? meter(`About the ${esc(c.n)}, they are`, t.loy, mood(t.loy)) : ''}${t.gini > .02 ? meter('Wealth is', 100 - Math.min(100, t.gini * 150), t.gini > .46 ? 'mostly in a few hands' : t.gini > .33 ? 'uneven' : 'shared fairly evenly') : ''}${prayers().some(p => p.t === t.id) ? prayerBox(prayers().filter(p => p.t === t.id)) : ''}${lawBox(t)}${happened(e => e.T && e.T.includes(t.id), 'What happened here', 10)}${jl(R)}<h3>Who lives here</h3>${R.slice(0, 30).map(pr).join('')}`; }
  if (sel.k === 'c') { const c = S.clans[sel.id], T = S.tl.filter(t => t.clan === c.id), rl = Object.keys(S.rel).filter(k => k.split('|').map(Number).includes(c.id)).map(k => [S.clans[k.split('|').map(Number).find(x => x !== c.id)], S.rel[k]]).filter(x => !x[0].end).sort((a, b) => b[1].v - a[1].v), w = r => r.ally ? 'sworn friends' : r.ban ? 'not speaking' : r.v > 25 ? 'friendly' : r.v < -18 ? 'tense' : 'polite';
    return `<div class="head"><h2>The ${esc(c.n)}</h2>${back}</div><p class="dim">Since year ${c.y}${c.from ? `, split from the ${esc(S.clans[c.from].n)}` : ''}.${c.end ? ` Gone since year ${c.end}.` : ''}</p>${dlist([['Speaks for them', P(c.lead)], ['Decided in', !c.end && c.seat ? TW(c.seat) : ''], ['Towns', T.map(t => TW(t.id)).join(', ')], ...rows('clan', c)])}${T.length > 1 ? '<h3>Do the towns want to stay?</h3>' + T.filter(t => t.id !== c.seat).map(t => meter(TW(t.id), t.loy ?? 65, mood(t.loy ?? 65))).join('') : ''}${tales().some(q => q.a === c.id || q.b === c.id) ? '<h3>Two sides of the story</h3>' + taleList(c.id) : ''}${rl.length ? '<h3>Neighbours</h3>' + rl.map(([o, r]) => `<button class="row" data-o="c" data-id="${o.id}"><span class="sw" style="background:${o.col}"></span><span><b>${esc(o.n)}</b></span><em>${w(r)}</em></button>`).join('') : ''}${happened(e => e.C && e.C.includes(c.id) || e.t.includes(c.n), 'What happened to them', 25)}`; }
  const f = S.faiths[sel.id]; if (!f) return `<div class="head"><h2>Forgotten</h2>${back}</div>`; const P2 = f.from && S.faiths[f.from]; return `<div class="head"><h2>${esc(f.n)}</h2>${back}</div><p>They say ${esc(f.creed)}.</p>${dlist([['Began', `year ${f.y}, with ${P(f.bi) || esc(f.by)}`], ['Because', esc(f.why)], ['Came from', P2 ? FA(P2.id) : ''], ['Believers', f.c + (f.max > f.c ? `, once ${f.max}` : '')], ['Rules', f.te.map(t => esc(Sim.TENETS[t].replace(/^./, c => c.toUpperCase()))).join('<br>')]])}<div class="bar"><button class="btn" data-x="${f.at % W}" data-z="${f.at / W | 0}">See where it began</button></div>`;
}
const job = p => { const t = S.towns[p.town], a = Sim.age(p), l = p.boss && Sim.name(p.boss); if (t.ld === p.id) return `${Sim.GOV[t.gov][2].replace(/^./, c => c.toUpperCase())} of ${esc(t.n)}, ${feel(t.ap)}`; if (p.j) return `${Sim.JOBS[p.j].n.replace(/^./, c => c.toUpperCase())}, ${p.sk > .75 ? 'very good at it' : p.sk > .45 ? 'good at it' : p.sk > .3 ? 'getting there' : 'not very good yet'}${l ? `. Hired by ${P(p.boss)}` : ''}`; return a < 14 ? 'Being a child' : a > 68 ? 'Resting, mostly' : 'Farming'; };
const feel = v => v > 75 ? 'well loved' : v > 58 ? 'liked' : v > 42 ? 'put up with' : v > 28 ? 'grumbled about' : 'close to being thrown out';
const mood = v => v > 75 ? 'happy to belong' : v > 50 ? 'fine with it' : v > 30 ? 'restless' : 'thinking of leaving';
const meter = (n, v, w) => `<div class="mt"><span>${n}</span><span>${w}</span><i><b style="width:${Math.round(v)}%;${v < 30 ? 'background:var(--hot)' : ''}"></b></i></div>`;
const pr = p => `<button class="row" data-o="p" data-id="${p.id}"><span class="sw" style="background:${S.clans[p.clan].col}"></span><span><b>${esc(nm(p.id))}</b><small>${p.note ? esc(p.note.replace(/^who /, '').replace(/^./, c => c.toUpperCase())) : esc(Sim.GOALS[p.g].replace(/^./, c => c.toUpperCase()))}</small></span><em>${Math.floor(Sim.age(p))}</em></button>`;
const jl = R => { const J = Object.keys(Sim.JOBS).map(k => [k, R.filter(p => p.j === k)]).filter(x => x[1].length); return J.length ? `<h3>Jobs</h3>${dlist(J.map(([k, L]) => [Sim.JOBS[k].n.replace(/^./, c => c.toUpperCase()), L.map(p => P(p.id)).join(', ')]))}<p class="dim">Everyone else farms.</p>` : ''; };

/* ---------- things the plug-in files may or may not know about ---------- */
const mod = n => { try { return Sim.mod(n) || null; } catch (e) { return null; } };
const PLUGS = ['places', 'gods', 'families', 'society'];
const nm = id => { try { const f = mod('families'), p = Sim.idx().get(id) || (S.dead[id] && { ...S.dead[id], id }), n = f && f.full && p && f.full(p); if (typeof n === 'string' && n) return n; } catch (e) {} return Sim.name(id); };
const TOKEN = /\{([ptcf]):(\d+)\}/g, CL = id => S.clans[id] ? `<button class="lk" data-o="c" data-id="${id}">${esc(S.clans[id].n)}</button>` : 'a lost clan';
const plain = t => String(t).replace(TOKEN, (_, k, id) => k === 'p' ? nm(+id) : k === 't' ? S.towns[id] ? S.towns[id].n : 'a lost town' : k === 'c' ? S.clans[id] ? S.clans[id].n : 'a lost clan' : S.faiths[id] ? S.faiths[id].n : 'a lost belief');
const rich = t => esc(t).replace(TOKEN, (_, k, id) => k === 'p' ? P(+id) : k === 't' ? TW(+id) || 'a lost town' : k === 'c' ? CL(+id) : FA(+id));
const SKIP = { town: /^(Prayer|Odd law)$/, clan: /^(Their story of|What the \{c:)/, world: /^Prayers$/ };
function rows(kind, o) { const out = []; for (const n of PLUGS) try { const f = mod(n), g = f && f.info && f.info[kind], L = g && g(o); if (Array.isArray(L)) for (const r of L) if (Array.isArray(r) && r[0] && !(SKIP[kind] && SKIP[kind].test(r[0])) && r[1] !== undefined && r[1] !== null && r[1] !== '') out.push([esc(r[0]), rich(r[1])]); } catch (e) {} return out; }
const happened = (f, title, n) => { const L = []; for (let i = S.log.length; i-- && L.length < n;) if (f(S.log[i])) L.push(S.log[i]); return L.length ? `<h3>${title}</h3>${evs(L, n)}` : ''; };

/* life lists hold only a year and a sentence: find the event it came from, so that it can answer "Why?" too */
const words = t => new Set(plain(t).toLowerCase().match(/[\p{L}]{4,}/gu) || []);
function lifeOf(id, bio) {
  const by = {}; for (const e of S.log) if (e.P && e.P.includes(id) && hasWhy(e)) (by[e.y] = by[e.y] || []).push(e); const used = new Set();
  return bio.map(b => { const o = { y: b[0], t: b[1][0].toUpperCase() + b[1].slice(1), i: 1 }; let best = null, bs = 0; if (by[b[0]]) { const w = words(b[1]); for (const e of by[b[0]]) { if (used.has(e)) continue; let n = 0; for (const x of words(e.t)) if (w.has(x)) n++; if (n > bs) { bs = n; best = e; } } } if (best) { used.add(best); o.id = best.id; o.by = best.by; o.w = best.w; o.x = best.x; o.z = best.z; } return o; });
}

/* ---------- why did that happen? ---------- */
function chain(id) {
  let e = Sim.event(id), h = ''; const seen = new Set(), end = t => `<li class="end"><p class="tip" style="padding-top:8px">${t}</p></li>`, step = e => `<button class="st" ${flyTo(e)}><small>Year ${e.y}</small>${esc(plain(e.t))}</button>`;
  if (!e) return `<ul class="chain">${end('The rest is lost to time.')}</ul>`;
  for (let n = 0; n <= 6; n++) {
    seen.add(e.id); const all = (e.by || []).filter(x => !seen.has(x)), L = all.map(x => Sim.event(x)).filter(Boolean), stop = n === 6 || !L.length;
    h += `<li>${step(e)}${e.w ? `<p class="tip">What tipped it: ${esc(plain(e.w))}.</p>` : ''}${!stop && L.length > 1 ? '<p class="tip">More than one thing led here. The first is next. Also:</p>' + L.slice(1).map(x => `<div class="also">${step(x)}${hasWhy(x) ? `<button class="why" style="padding:0" data-why="${x.id}">Why?</button>` : ''}</div>`).join('') : ''}</li>`;
    if (stop) { h += all.length > L.length || (e.by && e.by.length && !all.length) ? end('The rest is lost to time.') : L.length ? end(`It goes back further than this. <button class="lk" data-why="${L[0].id}">Keep going</button>`) : n || !e.w ? end('Nothing earlier explains it.') : ''; break; }
    e = L[0];
  }
  return `<ul class="chain">${h}</ul>`;
}
const whyView = back => `<div class="head"><h2>Why did that happen?</h2>${back}</div><p class="dim">Newest first. Tap a line to go there.</p>${chain(sel.id)}`;
let repHtml = '';
function repWhy(id) { const r = $('rep').firstElementChild; if (!id) { r.innerHTML = repHtml; repHtml = ''; } else { if (!repHtml) repHtml = r.innerHTML; r.innerHTML = `<h2>Why did that happen?</h2><p class="dim">Newest first. Tap a line to go there.</p>${chain(id)}<div class="bar"><button class="btn x" data-repback="1">Back to the report</button></div>`; } r.scrollTop = 0; }

/* ---------- what the map shows: one colour, one word and a few reasons for every town ---------- */
let K = null; try { Sim.use('screen', k => { K = K || k; return {}; }); } catch (e) {} // the first kit belongs to the world on screen; used only for the read-only number filters
const LOOK = [['clans', 'Clans'], ['loyal', 'Loyalty'], ['faith', 'Beliefs'], ['trade', 'Trade'], ['needs', 'Needs']], GOOD = '#18a598', OK = '#4a90d9', WARN = '#f2b632', BAD = '#e0483e', NOBODY = { col: '#8b9499', word: '' };
const mode = () => view || !LOOK.some(l => l[0] === ui.look) ? 'clans' : ui.look;
const mid = n => n.replace(/^The /, 'the '); const nS = (n, w) => `${n} ${w}${n === 1 ? '' : 's'}`;
const months = t => t.pop ? t.food / t.pop / .85 * 12 : 0, wait = () => (20 - S.m % 12) % 12 || 12;
function deals(t) { const o = []; for (const k in S.rt) { const [a, b] = k.split('|').map(Number); if (a === t.id || b === t.id) { const u = S.towns[a === t.id ? b : a]; if (u && !u.end) o.push([u, S.rt[k]]); } } return o.sort((x, y) => y[1].v - x[1].v); }
function needs(t) { // [how bad out of 100, word for the label, sentence]
  const L = [], m = months(t), w = wait(), full = t.cap ? t.pop / t.cap : 0; 
  if (t.hungry > 1) L.push([100, 'hungry', `The stores have been empty for ${nS(t.hungry, 'month')}.`]);
  else L.push([m < w ? 55 + (w - m) * 4 : m < w + 3 ? 25 : 0, m < w ? 'short of food' : 'fine', `There is food for ${nS(Math.floor(m), 'month')}, and the next harvest is ${nS(w, 'month')} away.`]);
  if (t.cap) L.push([full > 1 ? 50 + Math.min(40, (full - 1) * 90) : full > .85 ? 28 : 0, full > 1 ? 'crowded' : 'fine', `The land feeds about ${Math.round(t.cap)} people, and ${t.pop} live here.`]);
  for (const [g, n, ok] of [['wood', 14, 1], ['stone', 12, t.tool > 0], ['iron', 5, t.tool > 1]]) if (ok) L.push([t[g] < n ? 30 + (1 - t[g] / n) * 15 : 0, t[g] < n ? 'needs ' + g : 'fine', t[g] < n ? `They have ${Math.floor(t[g])} ${g} and want ${n}.` : `They have plenty of ${g} (${Math.floor(t[g])}).`]);
  if (t.gov && t.gov !== 'none' && !t.ld) L.push([40, 'needs a leader', 'Nobody is in charge.']); return L.sort((a, b) => b[0] - a[0]);
}
const TIE = { 'the distance': (t, s) => `${s.n} decides things, and it is ${Math.round(Math.hypot(t.x - s.x, t.y - s.y))} tiles away.`, 'a different faith': (t, s, v) => v > 0 ? `They believe the same things as ${s.n}.` : `They believe in ${S.faiths[t.f] ? mid(S.faiths[t.f].n) : 'something else'}, and ${s.n} does not.`, 'the clan being too big': () => { const c = clanBig; return `The clan has grown to ${nS(c[1], 'town')} and ${c[0]} people. They feel lost in it.`; }, 'the leader': (t, s, v) => { const l = Sim.idx().get(s.ld); return l ? `${nm(l.id)}, who leads the clan, is ${feel(s.ap)}.` : `Nobody leads the clan from ${s.n}.`; }, 'going hungry without help': (t, s) => `They are hungry while ${s.n} has food to spare.` };
let clanBig = [0, 0];
function ties(t) { // the same sum the simulation does every January, read again for the screen
  const c = S.clans[t.clan], s = S.towns[c.seat]; if (!s || s === t || s.end) return null; const T = S.tl.filter(u => u.clan === c.id), n = T.reduce((a, u) => a + u.pop, 0), l = Sim.idx().get(s.ld); clanBig = [n, T.length];
  let why = { 'the distance': -Math.hypot(t.x - s.x, t.y - s.y) / 11, 'a different faith': t.f && s.f ? t.f === s.f ? 1.6 : -2.2 : 0, 'the clan being too big': -Math.max(0, n - 110) / 55 - Math.max(0, T.length - 3) * .7, 'the leader': l ? (s.ap - 50) / 11 : -1, 'going hungry without help': t.hungry > 1 && s.food > s.pop ? -5 : 0 };
  if (K && K.S() === S) try { why = K.flt('loyalty', why, { t, s }) || why; } catch (e) {}
  const r = S.rt[Math.min(t.id, s.id) + '|' + Math.max(t.id, s.id)]; if (r && r.rd && !r.ban) why.road = 1.3;
  return Object.entries(why).filter(x => Math.abs(x[1]) > .05).sort((a, b) => Math.abs(b[1]) - Math.abs(a[1])).map(([k, v]) => [v, k === 'road' ? `${r.p ? 'A road joins' : 'Boats join'} them to ${s.n}.` : TIE[k] ? TIE[k](t, s, v) : `${v > 0 ? 'Holding them close' : 'Pushing them away'}: ${k}.`]);
}
function faithIn(t) { const n = {}; let all = 0; for (const p of S.people) if (p.town === t.id) { all++; n[p.f || 0] = (n[p.f || 0] || 0) + 1; } return { all, none: n[0] || 0, L: Object.keys(n).filter(k => +k && S.faiths[k]).map(k => [S.faiths[k], n[k]]).sort((a, b) => b[1] - a[1]) }; }
function reasons(t) { // [heading, [[good or bad, sentence]]]: three at most
  const k = mode(), R = []; let h = '';
  if (k === 'loyal') { const c = S.clans[t.clan], L = ties(t); if (!L) return [`The ${c.n} are run from here`, [[1, 'This is where the clan decides things, so there is nobody to leave.']]]; h = `Why ${t.n} is ${mood(t.loy ?? 65)}`; L.push([2.6, 'They have always belonged, and leaving is a lot of work.']); const up = (t.loy ?? 65) > 50 ? -1 : 1; R.push(...L.sort((a, b) => up * (a[0] - b[0]))); }
  if (k === 'faith') {
    const { all, none, L } = faithIn(t), f = S.faiths[t.f]; h = f ? `Why ${t.n} believes in ${mid(f.n)}` : `Why ${t.n} believes nothing in particular`; if (f) { const n = (L.find(x => x[0] === f) || [0, 0])[1], b = Object.values(S.bl).find(b => b.t === t.id && b.f2 === f.id && !b.ruin), pr = S.people.find(p => p.town === t.id && p.j === 'priest'), near = deals(t).filter(x => !x[1].ban && x[0].f === f.id); R.push([1, `${n} of ${all} people believe it.`]); if (S.towns[Sim.own()[f.at]] === t) R.push([1, `It began here in year ${f.y}. ${f.why}`]); if (pr) R.push([1, `${nm(pr.id)} is priest here and talks about it a good deal.`]); if (b) R.push([1, `They built ${b.k === 'temple' ? 'a temple' : 'a shrine'} to it.`]); if (near.length) R.push([1, `They trade with ${near.slice(0, 2).map(x => x[0].n).join(' and ')}, who believe the same.`]); if (L[1]) R.push([-1, `${L[1][1]} would rather have ${mid(L[1][0].n)}.`]); }
    else { if (L[0]) R.push([-1, `The biggest belief is ${mid(L[0][0].n)}, with ${L[0][1]} of ${all}. It takes about a third of the town.`]); R.push([-1, `${none} of ${all} believe in nothing.`]); if (L.length > 1) R.push([-1, `The rest are split between ${L.length} beliefs.`]); if (!L.length) R.push([-1, 'Nothing strange enough has happened here yet.']); }
  }
  if (k === 'trade') {
    const D = deals(t), on = D.filter(x => !x[1].ban), off = D.filter(x => x[1].ban), G = ['wood', 'stone', 'iron', 'diamond'], need = { wood: 14, stone: 12, iron: 5, diamond: 1.2 }, spare = G.filter(g => t[g] > need[g] * 1.5), many = g => g === 'diamond' ? 'diamonds' : g, low = G.filter(g => t[g] < need[g] && (g !== 'iron' || t.tool > 1) && (g !== 'diamond' || t.tool > 2)).map(many); h = on.length ? `Why ${t.n} trades with ${on.length === 1 ? on[0][0].n : on.length + ' towns'}` : `Why nobody trades with ${t.n}`;
    if (on[0]) R.push([1, `The busiest route is ${on[0][1].rd ? on[0][1].p ? 'the road' : 'the boat' : 'the footpath'} to ${on[0][0].n}${on[0][1].g ? `, mostly for ${on[0][1].g === 'diamond' ? 'diamonds' : on[0][1].g}` : ''}.`]); if (off.length) R.push([-1, `Nothing moves to or from ${off.slice(0, 2).map(x => x[0].n).join(' and ')}. The clans are not speaking.`]); if (t.pop < 6) R.push([-1, 'It takes 6 people before anyone bothers to come.']);
    if (spare.length || low.length) R.push([low.length ? -1 : 1, `${spare.length ? `They have ${spare.map(many).join(' and ')} to spare` : 'They have nothing to spare'}${low.length ? ` and are short of ${low.join(' and ')}` : ''}.`]); const w = S.people.filter(p => p.town === t.id && p.j === 'trade'); if (w.length) R.push([1, `${w.map(p => nm(p.id)).join(' and ')} ${w.length > 1 ? 'work as traders' : 'works as a trader'}.`]); else if (on.length) R.push([-1, 'Nobody here does it for a living, so friendships grow slowly.']); if (!D.length) R.push([-1, 'No other town is close enough, or wants what they have.']);
  }
  if (k === 'needs') { const L = needs(t); h = L[0][0] < 20 ? `${t.n} is doing fine` : `What ${t.n} needs`; R.push(...L.map(x => [x[0] < 20 ? 1 : -1, x[2]])); }
  return [h, R.slice(0, 3)];
}
const reasonBox = t => { if (mode() === 'clans') return ''; let r; try { r = reasons(t); } catch (e) { return ''; } return `<div class="card"><h3>${esc(r[0])}</h3><ol>${r[1].map(([v, s]) => `<li><i class="${v > 0 ? '' : 'no'}" aria-label="${v > 0 ? 'For' : 'Against'}">${v > 0 ? '+' : '\u2212'}</i><span>${esc(plain(s))}</span></li>`).join('')}</ol></div>`; };
const lc = { k: '', S: null, t: -1e9, o: {} };
function lens() {
  const k = mode(), now = performance.now(); if (lc.k === k && lc.S === S && now - lc.t < 600) return lc.o; const o = {};
  for (const t of S.tl) {
    if (k === 'loyal') { const v = t.loy ?? 65, seat = S.clans[t.clan].seat === t.id; o[t.id] = seat ? { col: GOOD, word: 'in charge' } : v > 75 ? { col: GOOD, word: 'happy' } : v > 50 ? { col: OK, word: 'fine' } : v > 30 ? { col: WARN, word: 'restless' } : { col: BAD, word: 'may leave' }; }
    if (k === 'faith') { const f = S.faiths[t.f]; o[t.id] = f ? { col: f.col, word: f.n.replace(/^The /, '') } : { col: NOBODY.col, word: 'undecided' }; }
    if (k === 'trade') { const D = deals(t), n = D.filter(x => !x[1].ban).length; o[t.id] = { col: n > 5 ? GOOD : n > 2 ? OK : n ? WARN : BAD, word: n ? nS(n, 'partner') : 'alone' }; }
    if (k === 'needs') { const n = needs(t)[0]; o[t.id] = { col: n[0] >= 90 ? BAD : n[0] >= 50 ? '#f07f2e' : n[0] >= 30 ? WARN : GOOD, word: n[1] }; }
  }
  Object.assign(lc, { k, S, t: now, o }); return o;
}
const lensKey = () => { const k = mode(); if (k === 'clans') return k; const o = lens(); let s = k; for (const i in o) s += i + o[i].col; return s; };
const KEYS = { loyal: [[GOOD, 'happy'], [OK, 'fine'], [WARN, 'restless'], [BAD, 'may leave']], trade: [[GOOD, '6 or more partners'], [OK, '3 to 5'], [WARN, '1 or 2'], [BAD, 'none']], needs: [[GOOD, 'fine'], [WARN, 'short of something'], ['#f07f2e', 'food or space'], [BAD, 'hungry']] };
let lookOpen = false;
const TELL = { clans: 'Colours show which clan holds the land.', loyal: 'Teal towns are happy in their clan. Red ones may leave it. Tap a town to see why.', faith: 'Each colour is a belief. Grey towns have not made up their minds.', trade: 'Lines are trade: thicker is busier, red dots mean it has stopped. Tap a town to see why.', needs: 'Teal towns have what they need. Red ones are hungry. Tap a town to see why.' };
function lookBar() { const k = mode(), L = LOOK.find(l => l[0] === k); $('look').innerHTML = `<button data-lookopen="1" aria-expanded="${lookOpen}">${lookOpen ? 'Close' : 'Map: ' + L[1]}</button>` + (lookOpen ? LOOK.map(l => `<button data-look="${l[0]}" aria-pressed="${l[0] === k}">${l[1]}</button>`).join('') + (KEYS[k] ? `<div class="key">${KEYS[k].map(x => `<span><i style="background:${x[0]}"></i>${x[1]}</span>`).join('')}</div>` : '') : ''); }
function routes() { // who trades with whom, drawn over the land
  cx.lineCap = 'round'; for (const k in S.rt) { const q = S.rt[k], [i, j] = k.split('|').map(Number), A = S.towns[i], B = S.towns[j]; if (!A || !B || A.end || B.end) continue; const [a, b] = spotOf(A.x, A.y), [c, d] = spotOf(B.x, B.y); cx.beginPath(); cx.moveTo(a, b); cx.quadraticCurveTo((a + c) / 2, (b + d) / 2 - Math.hypot(a - c, b - d) * .16, c, d); cx.setLineDash(q.ban ? [3, 9] : []); cx.strokeStyle = '#0c2430'; const lw = (q.ban ? 4 : 2 + Math.min(5, q.v / 9)) / Math.max(1, cam.z); cx.lineWidth = lw + 2.5 / Math.max(1, cam.z); cx.globalAlpha = .45; cx.stroke(); cx.globalAlpha = 1; cx.strokeStyle = q.ban ? '#ff6a5e' : q.sea ? '#8fe0f0' : '#ffe9a6'; cx.lineWidth = lw; cx.stroke(); } cx.setLineDash([]);
}

/* ---------- prayers, laws, tales ---------- */
const MORE = {}; // extra nudges the other files may add: [button, instruction]
const gods = () => GOD.concat(Object.keys(MORE).filter(k => Sim.power[k] && !GOD.some(g => g[0] === k)).map(k => [k, ...MORE[k]]));
const prayers = () => { const L = S.gods && S.gods.prayers; return Array.isArray(L) ? L.filter(p => p && p.text && p.state === 'open' && S.towns[p.t] && !S.towns[p.t].end && !(p.until < Sim.year())) : []; };
const prayRow = p => `<button class="row" data-pray="${p.id}"><span class="sw" style="background:${S.clans[S.towns[p.t].clan].col}"></span><span>${esc(plain(p.text))}<small>${esc(S.towns[p.t].n)}${p.until ? `, until the end of year ${p.until}` : ''}. Tap to answer.</small></span></button>`;
const prayerBox = L => { L = L || prayers(); return L.length ? `<div class="card"><h3>${L.length > 1 ? 'They are asking for things' : 'They are asking for something'}</h3>${L.slice(-4).reverse().map(prayRow).join('')}</div>` : ''; };
const lawBox = t => { const L = Array.isArray(t.laws2) ? t.laws2.filter(l => l && (l.text || typeof l === 'string')) : []; return L.length ? `<h3>Odd laws</h3><ul>${L.slice(-6).reverse().map(l => `<li class="evl"><span class="ev"><i>${l.y || ''}</i><span>${rich(l.text || l)}</span></span></li>`).join('')}</ul>` : ''; };
const tales = () => { const L = S.society && S.society.tales; return Array.isArray(L) ? L.filter(t => t && t.textA) : []; };
const taleList = c => tales().filter(t => !c || t.a === c || t.b === c).slice(-12).reverse().map(t => `<p class="dim">${t.k === 'fight' ? 'The fight' : t.k === 'split' ? 'The parting' : 'The falling out'} of year ${t.y}, told twice</p><div class="two">${[[t.a, t.textA], [t.b, t.textB]].filter(x => x[1]).map(([k, x]) => `<div class="card"><b>The ${S.clans[k] ? CL(k) : 'others'} say</b><p>${rich(x)}</p></div>`).join('')}</div>`).join('');

/* ---------- without you ---------- */
let undone = null, afterT = 0; // undone: the comparison being worked out, or the last one finished
const lastNudge = () => { const g = mod('gods'); try { return g && g.without && g.last && g.last() || null; } catch (e) { return null; } };
const godName = k => { const g = gods().find(g => g[0] === k); return g ? g[1] : 'A nudge'; };
function afterNudge(before) { const l = lastNudge(); if (!l || S.eid === before) return; if (undone && undone.h) undone.h.cancel(); undone = null; $('after').innerHTML = '<button data-without="20">What if you had not?</button>'; $('after').hidden = false; clearTimeout(afterT); afterT = setTimeout(() => $('after').hidden = true, 12000); }
function runWithout(years) {
  const g = mod('gods'); if (undone && undone.h) undone.h.cancel(); const u = undone = { years, prog: 0, res: null, bad: '', h: null }; $('after').hidden = true;
  const done = (r, e) => { if (undone !== u) return; if (r) u.res = r; else u.bad = e && e.message || 'It did not work.'; u.prog = 1; refresh(1); };
  try { u.h = g.without(null, years, done, { onProgress: p => { u.prog = p; const b = document.querySelector('#wop'); if (b) b.value = p; }, slice: 36 }); } catch (e) { done(null, e); }
}
const WO = [[0, 'Now'], [20, '20 years on'], [100, '100 years on']];
const woBar = () => `<div class="bar">${WO.map(([y, t]) => `<button class="btn" data-without="${y}" aria-pressed="${!!undone && undone.years === y}">${t}</button>`).join('')}</div>`;
const withoutBox = () => { const l = lastNudge(); return l ? `<div class="card"><h3>Without you</h3><p>See how things would have gone if you had left ${esc(l.town || 'them')} alone in year ${l.y}.</p>${woBar()}</div>` : ''; };
function withoutView(back) {
  const l = lastNudge(), u = undone, r = u && u.res, f = r && r.from || l || {}, head = `<div class="head"><h2>Without you</h2>${back}</div><p class="dim">${f.k ? `${esc(godName(f.k))}${f.town ? ' near ' + esc(f.town) : ''}, year ${f.y}. ` : ''}The same world, run again from just before.</p>`;
  if (!u) return head + (l ? woBar() : '<p>The copy from before your last nudge is gone. Nudge something and it will be kept.</p>');
  if (u.bad) return `${head}<p>${esc(u.bad)}</p>`; if (!r) return `${head}<p>Living through it a second time.</p><progress id="wop" max="1" value="0"></progress>`;
  const a = r.here || {}, b = r.there || {}, L = [['People', a.pop, b.pop], ['Towns', a.towns, b.towns], ['Clans', a.clans, b.clans], ['Beliefs', a.faiths, b.faiths]], names = (t, o) => { if (o && ((o.onlyHere || []).length || (o.onlyThere || []).length)) L.push([t, (o.onlyHere || []).slice(0, 5).join(', ') || 'none', (o.onlyThere || []).slice(0, 5).join(', ') || 'none']); };
  names('Towns only here', r.towns); names('Clans only here', r.clans); names('Beliefs only here', r.faiths); for (const q of (r.leaders || []).slice(0, 3)) L.push(['Leads ' + q.town, q.here || 'nobody', q.there || 'nobody']);
  return `${head}${l ? woBar() : ''}<table class="cmp"><thead><tr><th>Year ${r.y}</th><th>With you</th><th>Without you</th></tr></thead><tbody>${L.filter(x => x[1] !== undefined).map(x => `<tr><th scope="row">${esc(x[0])}</th><td>${esc(x[1])}</td><td${x[1] !== x[2] ? ' class="df"' : ''}>${esc(x[2])}</td></tr>`).join('')}</tbody></table><h3>Without you</h3><ul class="dots">${(r.lines || []).map(x => `<li>${esc(plain(x))}</li>`).join('')}</ul>`;
}
const canBury = () => { const g = mod('gods'); return !!(g && g.legacy); };
const buryBox = () => !canBury() ? '' : ask === 3 ? '<p>This world ends here. A few of its ruins and belongings will turn up under the next one.</p><div class="bar"><button class="btn x" data-bury="1">Yes, bury it</button><button class="btn" data-new="0">Keep it</button></div>' : Sim.year() < 100 ? '<p class="dim">After year 100 you can also start a new world with this one buried under it.</p>' : ask ? '' : '<div class="bar"><button class="btn" data-new="3">Start a new world with this one buried under it</button></div>';
function bury() { let L = null; try { L = mod('gods').legacy(); } catch (e) {} if (!L) { ask = 0; toast('There is not enough here to bury yet.'); refresh(1); return; } begin(Math.random() * 1e6 | 0, L); tab = wide() ? 'story' : ''; bars(); refresh(1); save(); toast(`${S.found[0]} and ${S.found[1]} have just met. They do not know what is under them.`); }
function answerPrayer(id) { const p = prayers().find(p => p.id === id), t = p && S.towns[p.t], g = p && gods().find(g => g[0] === p.want); if (!t) return; if (view) { view = null; dirty = true; } sel = null; trail.length = 0; follow = 0; if (!wide()) tab = ''; go(t.x, t.y, 1.4); lookOpen = false; if (g) { godOpen = true; god = g[0]; toast(g[0] === 'settle' ? `Tap empty land near ${t.n}.` : `${g[1]} is ready. Tap ${t.n} to answer.`); } bars(); refresh(1); }
function extraClick(d) {
  if (d.why) { open('why', +d.why); return 1; } if (d.pray) { answerPrayer(+d.pray); return 1; } if (d.bury) { bury(); return 1; }
  if (d.without !== undefined) { runWithout(+d.without); open('wo', 0); return 1; }
  if (d.lookopen) { lookOpen = !lookOpen; if (lookOpen) { godOpen = false; god = ''; } bars(); return 1; }
  if (d.look) { ui.look = d.look; if (view) view = null; dirty = true; lc.t = -1e9; if (!wide()) lookOpen = false; bars(); toast(TELL[d.look]); refresh(1); save(); return 1; }
}
const trail = [];

let q = '', htmlWas = '';
function body() {
  if (sel) return detail(); const Y = Sim.year();
  if (tab === 'story') { const F = [['big', 'Big moments', e => e.i > 1], ['pol', 'Politics', e => ['vote', 'gov', 'job', 'clan'].includes(e.k)], ['faith', 'Beliefs', e => e.k === 'faith'], ['life', 'People', e => ['life', 'craft', 'job'].includes(e.k)], ['all', 'Everything', () => 1]]; if (tales().length) F.push(['tales', 'Tales', () => 0]); const f = F.find(x => x[0] === ui.fil) || F[0], L = S.log.filter(f[2]).slice(-70).reverse(); return `<h2>The story so far</h2>${prayerBox()}<div class="bar chips">${F.map(x => `<button class="btn" data-fil="${x[0]}" aria-pressed="${x === f}">${x[1]}</button>`).join('')}</div>${f[0] === 'tales' ? taleList() : ''}${evs(L, 70) || ''}${L.length || f[0] === 'tales' ? '' : '<p class="dim">Nothing yet.</p>'}`; }
  if (tab === 'clans') { const l = [...new Set(S.tl.map(t => t.clan))].map(i => S.clans[i]), n = c => S.tl.filter(t => t.clan === c.id).reduce((a, t) => a + t.pop, 0); return `<h2>Clans</h2>${l.sort((a, b) => n(b) - n(a)).map(clanRow).join('')}<h3>Gone</h3>${Object.values(S.clans).filter(c => c.end).slice(-12).reverse().map(c => `<button class="row" data-o="c" data-id="${c.id}"><span class="sw" style="background:${c.col};opacity:.45"></span><span>${esc(c.n)}</span><em>${c.y} to ${c.end}</em></button>`).join('') || '<p class="dim">Every clan that ever lived is still here.</p>'}`; }
  if (tab === 'people') { const s = q.toLowerCase(), L = S.people.filter(p => !s || p.n.toLowerCase().startsWith(s)).sort((a, b) => (b.note ? 1 : 0) - (a.note ? 1 : 0) || a.b - b.b); return `<h2>People</h2><p class="dim">${S.nid} have lived here. Start with the two who came first: ${P(1)} and ${P(2)}.</p><input id="who" type="text" placeholder="Find someone by name" aria-label="Find someone by name" autocomplete="off" value="${esc(q)}"><div id="found">${L.slice(0, 40).map(pr).join('')}</div>`; }
  if (tab === 'faith') { const L = Object.values(S.faiths), row = f => `<button class="row" data-o="f" data-id="${f.id}"><span class="sw" style="background:${f.col};border-radius:50%"></span><span><b>${esc(f.n)}</b><small>${esc(f.creed.replace(/^./, c => c.toUpperCase()))}</small></span><em>${f.c || 'gone'}</em></button>`; return `<h2>Beliefs</h2>${L.filter(f => f.c).sort((a, b) => b.c - a.c).map(row).join('') || '<p class="dim">Nobody believes in anything yet. Something strange has to happen first, and you have lightning.</p>'}${L.some(f => !f.c) ? '<h3>Forgotten</h3>' + L.filter(f => !f.c).slice(-12).reverse().map(row).join('') : ''}`; }
  const n = S.sn.length; return `<h2>World</h2>${withoutBox()}<h3>Replay the borders</h3>${n ? `<input id="past" type="range" min="0" max="${n}" value="${view ? view.k : n}" aria-label="Year shown on the map"><p class="dim" id="pastl">${view ? `Showing year ${view.y}: ${view.p} people in ${view.t.length} ${view.t.length === 1 ? 'town' : 'towns'}. Time is stopped while you look.` : 'Showing now. Drag left to go back.'}</p>` : '<p class="dim">The first map is kept in year 10.</p>'}
  <h3>Time</h3><p>At 1 minute per year, 8 hours is about 480 years.</p><div class="bar"><button class="btn" data-skip="10">Skip 10 years</button><button class="btn" data-skip="100">Skip 100 years</button></div>
  <label class="t"><input id="away" type="checkbox" ${ui.away ? 'checked' : ''}><span>Keep living while this is closed (up to 1,000 years at a time)</span></label><label class="t"><input id="fight" type="checkbox" ${S.fight ? 'checked' : ''}><span>Let clans fight if it ever comes to that</span></label><label class="t"><input id="bord" type="checkbox" ${ui.bord ? 'checked' : ''}><span>Show borders on the map</span></label>
  ${(w => w.length ? '<h3>What there is to know</h3>' + dlist(w) : '')(rows('world'))}<h3>Start again</h3><p class="dim">This is world number ${S.seed}. ${saveBad ? 'This browser is refusing to save it, so it will be lost when you leave.' : 'It is saved in this browser only.'}</p><div class="bar">${ask === 1 ? '<button class="btn x" data-new="2">Yes, end this world</button><button class="btn" data-new="0">Keep it</button>' : ask ? '' : '<button class="btn" data-new="1">New world</button>'}</div>${buryBox()}`;
}
let ask = 0, down = false, scrollT = -1e4; $('body').addEventListener('scroll', () => { scrollT = performance.now(); }, { passive: true }); // redrawing mid-scroll would stop a flick
const date = () => { $('date').innerHTML = view ? `<b>Year ${view.y}</b><span>looking back</span>` : `<b>Year ${Sim.year()}</b><span>${MON[S.m % 12]}, ${S.people.length} people</span>`; };
function refresh(force) {
  if (!S) return; date(); if (prayers().length !== praying) bars();
  const b = $('body'); b.hidden = !tab; if (!tab || (!force && (down || performance.now() - scrollT < 250 || b.contains(document.activeElement) && document.activeElement.tagName === 'INPUT'))) return; const h = body(); if (h !== htmlWas || force) { const s = b.scrollTop; b.innerHTML = h; b.scrollTop = s; htmlWas = h; }
}
addEventListener('pointerdown', () => { down = true; }, true); for (const e of ['pointerup', 'pointercancel']) addEventListener(e, () => setTimeout(() => down = false, 60), true);
document.addEventListener('click', e => {
  const b = e.target.closest('button'); if (!b || busy) return; const d = b.dataset; if (b.closest('#rep')) { if (d.why) { repWhy(+d.why); return; } if (d.repback) { repWhy(0); return; } if (d.close || d.x) { $('rep').hidden = true; repFrom = null; ui.mark = tally(); save(); refresh(1); if (d.x) { touchTime(); go(+d.x, +d.z, 1.4); } } return; } touchTime();
  if (extraClick(d)) return;
  if (d.sp) { ui.sp = d.sp; if (view) { view = null; dirty = true; refresh(1); } bars(); if (d.sp !== 'pause') toast(`One year every ${{ slow: 'minute', mid: '10 seconds', fast: 'second' }[d.sp]}`); save(); }
  else if (d.god !== undefined) { if (!d.god) { godOpen = !godOpen; god = ''; lookOpen = false; } else { god = god === d.god ? '' : d.god; bars(); if (god) toast(gods().find(g => g[0] === god)[2]); if (view) { view = null; dirty = true; refresh(1); } } bars(); }
  else if (d.tab) { trail.length = 0; if (!wide()) { godOpen = lookOpen = false; god = ''; } if (sel) { sel = null; tab = d.tab; } else tab = tab === d.tab && !wide() ? '' : d.tab; if (tab !== 'world' && view) { view = null; dirty = true; } ask = 0; bars(); refresh(1); $('body').scrollTop = 0; }
  else if (d.back) { sel = trail.pop() || null; follow = 0; refresh(1); $('body').scrollTop = 0; } else if (d.o) open(d.o, +d.id); else if (d.fol) { follow = follow === +d.fol ? 0 : +d.fol; if (follow) cam.z = Math.max(cam.z, 2); refresh(1); } else if (d.x) { follow = 0; go(+d.x, +d.z, 1.1); }
  else if (d.fil) { ui.fil = d.fil; refresh(1); $('body').scrollTop = 0; } else if (d.skip) { const m = tally(); live(+d.skip, () => report(m, `${d.skip} years later`)); }
  else if (d.new !== undefined) { if (d.new === '2') { ask = 0; begin(Math.random() * 1e6 | 0); tab = wide() ? 'story' : ''; bars(); save(); toast(`${S.found[0]} and ${S.found[1]} have just met.`); } else ask = +d.new; refresh(1); }
});
document.addEventListener('input', e => { const t = e.target; touchTime(); if (t.id === 'who') { q = t.value.trim(); const d = document.createElement('div'); d.innerHTML = body(); $('found').innerHTML = d.querySelector('#found').innerHTML || '<p class="dim">Nobody alive has that name.</p>'; return; } if (t.id === 'past') { const k = +t.value, s = k < +t.max ? S.sn[k] : null; view = s ? { k, y: s.y, p: s.p, t: s.t, o: Sim.unrle(s.o) } : null; if (view) { const room = $('panel').getBoundingClientRect().top - $('top').getBoundingClientRect().bottom; cam.z = wide() ? Math.max(minZ(), (VW - 392) / WW) : Math.max(.05, Math.min(VW / WW, room / WH)); cam.x = WW / 2; cam.y = WH / 2 + (wide() ? 0 : midY() - ($('top').getBoundingClientRect().bottom + $('panel').getBoundingClientRect().top) / 2) / cam.z; follow = 0; } dirty = true; date(); $('pastl').textContent = view ? `Showing year ${s.y}: ${s.p} people in ${s.t.length} ${s.t.length === 1 ? 'town' : 'towns'}. Time is stopped while you look.` : 'Showing now. Drag left to go back.'; } if (t.id === 'away') { ui.away = +t.checked; save(); } if (t.id === 'fight') { S.fight = +t.checked; save(); } if (t.id === 'bord') { ui.bord = +t.checked; dirty = true; save(); } });

/* ---------- living through a long stretch, then telling you about it ---------- */
function live(years, done) {
  busy = true; const total = Math.round(years * 12); let n = 0; view = null; const r = $('rep'); r.hidden = false; r.firstElementChild.innerHTML = '<h2></h2><p>Living through the years you missed.</p><progress max="1" value="0"></progress>';
  const go = () => { const t = performance.now(); while (n < total && performance.now() - t < 45) { Sim.step(); n++; } r.querySelector('h2').textContent = `Year ${Sim.year()}`; r.querySelector('progress').value = n / total; if (n < total) setTimeout(go, 0); else { busy = false; dirty = true; acc = 0; vis.clear(); r.hidden = true; if (sel) sel = null; trail.length = 0; ui.at = idle = Date.now(); idleMark = tally(); save(); done(); refresh(1); } }; go();
}
let repFrom = null; // an unread report grows instead of being replaced
function report(m, title) {
  repFrom = m;
  const n = tally(), Y = n.y - m.y, E = S.log.filter(e => e.y >= m.y && e.i > 1), seen = {}, L = []; // the best moment from each stretch of time, leaning away from repeats
  const span = Math.max(1, Y) / 9; for (let k = 0; k < 9; k++) { let best = null, bs = 0; for (const e of E) { if (e.y < m.y + k * span || (k < 8 && e.y >= m.y + (k + 1) * span) || L.includes(e)) continue; const w = (e.i > 2 ? 3 : 1.4) * (/met for the first/.test(e.t) ? .25 : 1) / (1 + (seen[e.k] || 0) * .7); if (w > bs) { bs = w; best = e; } } if (best) { L.push(best); seen[best.k] = (seen[best.k] || 0) + 1; } } L.sort((a, b) => a.y - b.y);
  const df = n.pop - m.pop, r = $('rep'); r.firstElementChild.innerHTML = `<h2>${esc(title)}</h2><p class="dim">Year ${m.y} to year ${n.y}</p><div class="nums"><div><b>${n.pop}</b><span>people, ${df >= 0 ? 'up' : 'down'} ${Math.abs(df)}</span></div><div><b>${n.tl}</b><span>towns, from ${m.tl}</span></div><div><b>${n.cl}</b><span>clans, from ${m.cl}</span></div></div><p>${n.nid - m.nid} people were born or arrived and ${n.nd - m.nd} died.${n.tool > m.tool ? ` They went from ${TOOLS[m.tool]} to ${TOOLS[n.tool]}${n.tool ? ' tools' : ''}.` : ''}</p>${L.length ? evs(L, 9) : '<p>It was quiet. Nothing much happened.</p>'}<div class="bar"><button class="btn x" data-close="1">Back to the world</button></div>`; r.hidden = false; r.firstElementChild.scrollTop = 0;
}
function catchUp() { const sp = SPEED.find(s => s[0] === ui.sp)[2], gap = (Date.now() - ui.at) / 1000; if (!ui.away || !sp || busy || !ui.at || gap < 4) return; const y = Math.min(1000, gap / sp); if (y < .1) return; const m = !$('rep').hidden && repFrom || tally(); if (y < 3) { for (let k = 0; k < y * 12; k++) Sim.step(); return; } live(y, () => { if (Sim.year() - m.y >= 5) report(m, 'While you were away'); else repFrom = null; }); }
document.addEventListener('visibilitychange', () => { if (document.hidden) save(); else { last = performance.now(); catchUp(); } }); addEventListener('pagehide', save); addEventListener('resize', () => { size(); if (wide() && !tab) { tab = 'story'; bars(); refresh(1); } });

/* ---------- start ---------- */
size(); let ok = false, raw = null; try { raw = localStorage.getItem(KEY); if (raw) { S = Sim.load(raw); if (!(S.people.length >= 0) || !S.tl.every(t => t && S.clans[t.clan]) || !(Sim.year() >= 1)) throw 0; ok = true; } } catch (e) { ok = false; }
if (raw && !ok) try { localStorage.setItem(KEY + '-broken', raw); } catch (e) {} // never overwrite the only copy of a world that would not open
try { const o = JSON.parse(localStorage.getItem(KEY + '-ui')); if (ok && o && typeof o === 'object') { Object.assign(ui, o); if (!SPEED.some(s => s[0] === ui.sp)) ui.sp = 'slow'; ui.at = +ui.at || 0; } } catch (e) {}
if (ok) home(); else { begin(Math.random() * 1e6 | 0); toast(`${S.found[0]} and ${S.found[1]} have just met. Everything else is up to them.`); }
if (wide()) tab = 'story'; idleMark = tally(); bars(); refresh(1); window.claude?.hot?.snapshot?.(() => { save(); return {}; }); if (ok) catchUp(); requestAnimationFrame(frame);
window.__t = { live, report, mark: tally, cam, zoom, go, open };
}
