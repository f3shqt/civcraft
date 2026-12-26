/* GUI: every word, sign, book and button on the page. Rules in src/rules make the history, City the blocks, Engine (or Flat) the picture.
   window.Gui = { open(kind, id), toast(text), lens(), mode(), level(), openPanel(name), refresh() }   kinds: p t c f why wo b about */
{
const { W, H, N, TOOLS } = Sim, KEY = 'two-strangers-1', $ = id => document.getElementById(id);
const esc = s => String(s).replace(/[&<>"']/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
const up1 = s => String(s).replace(/^./, c => c.toUpperCase()), nS = (n, w) => `${n} ${w}${n === 1 ? '' : 's'}`, midS = n => n.replace(/^The /, 'the '), clampN = (v, a, b) => Math.max(a, Math.min(b, v));
const MON = ['January', 'February', 'March', 'April', 'May', 'June', 'July', 'August', 'September', 'October', 'November', 'December'];
const SPEED = [['pause', 'Pause', 0], ['slow', '1 min', 60], ['mid', '10 s', 10], ['fast', '1 s', 1]];
const got = n => { const x = window[n]; return x && typeof x === 'object' || typeof x === 'function' ? x : null; }, Ci = () => typeof City !== 'undefined' ? City : null;
let S, ui = { sp: 'slow', away: 1, bord: 1, big: 1, at: 0, mark: null, talk: 1, qual: 'auto', look: 'clans' }, tab = '', sel = null, follow = 0, god = '', view = null, acc = 0, busy = false, dirty = true, level = 'mid', ask = 0, q = '';
const trail = [], wide = () => innerWidth >= 900;

/* ---------- little pictures, drawn here: 'colour x y w h,x y w h|...' on a 16 by 16 grid, then an outline all round ---------- */
const ART = {
  book: '2a7886 3 2 10 12|1b5561 3 2 2 12|f3ecd9 5 12 8 1|e8b93a 7 5 4 1,7 7 4 1|4596a4 5 2 8 1',
  map: 'eadfbd 2 3 12 10|d0c191 5 3 1 10,10 3 1 10|79ab4c 3 5 4 3,8 7 4 4|4a90b8 10 4 3 2,3 10 3 2|c0392b 5 6 1 1,7 7 1 1,9 9 1 1,11 8 1 1',
  people: '5b3b22 2 2 5 2|e0ad7c 2 4 5 4|241607 3 5 1 1,5 5 1 1|2a7886 1 8 7 5|1f5e6b 1 11 7 2|2b1d14 9 4 5 2|a86f45 9 6 5 4|241607 10 7 1 1,12 7 1 1|c0392b 8 10 7 4|94271e 8 12 7 2',
  clans: '7a5735 3 1 1 14,3 1 11 1|2f62b5 5 2 8 9,5 11 3 2,10 11 3 2|234c91 11 2 2 11|f3ecd9 7 4 3 3,8 3 1 5',
  faith: 'efe6d5 6 7 4 6|cfc3a8 9 7 1 6|f2902c 7 2 2 4|f7e08a 7 4 1 2|8f9294 4 13 8 1|241607 8 6 1 1',
  nudge: 'f2c632 8 1 4 2,7 3 4 2,6 5 4 2,5 7 6 1,7 8 4 1,8 9 2 2,7 11 2 1,6 12 2 2|fff0a8 8 1 1 2,7 3 1 2,6 5 1 2',
  menu: 'e8b93a 5 1 6 1,3 2 10 2,2 4 12 8,3 12 10 2,5 14 6 1|f8f1de 5 3 6 1,4 4 8 8,5 12 6 1|241607 7 4 1 5,8 8 3 1',
  harvest: '7a9a3a 8 7 1 7|e2c25a 7 1 3 7,4 3 2 5,11 3 2 5,5 7 7 2|b99a3a 8 2 1 5,5 5 1 3,12 5 1 3',
  settle: 'a8433a 7 2 2 1,5 3 6 1,4 4 8 1,3 5 10 2|c99f63 4 7 8 7|5b3b22 7 9 3 5|bfe0e8 5 9 1 2,11 9 1 2',
  star: 'fff0a8 3 9 4 4,4 8 4 4|f2902c 7 6 3 3,8 5 3 3|c0392b 10 3 2 3,12 2 2 2,9 8 1 1,6 5 1 1',
  wood: '6e5434 2 5 12 6|8a6b45 2 5 12 1,3 7 8 1|d6c48f 10 5 4 6|b18a55 11 6 2 4|7a5735 11 7 1 2', stone: '8f9294 3 4 10 9|adb0b2 3 4 10 2,3 4 2 7|6f7274 6 8 4 1,9 11 4 2,8 6 1 2',
  iron: 'd8dadb 4 6 9 3,3 9 10 3|f6f7f7 4 6 8 1,3 9 1 2|a3a6a8 3 11 10 1', diamond: '5fd6d6 5 3 6 2,3 5 10 3,4 8 8 2,6 10 4 2,7 12 2 1|bdf5f2 5 3 3 1,4 5 3 2|2f9a9e 9 8 3 2,8 10 2 2',
  food: 'b9803a 2 7 12 5,3 6 10 1|d9a552 3 6 9 2,2 7 3 2|8f5d24 5 7 1 3,8 7 1 3,11 7 1 3', leader: 'f2c632 3 5 2 7,7 3 2 9,11 5 2 7,3 9 10 4|fff0a8 3 5 1 7|c0392b 7 10 2 2|2f62b5 4 10 1 2,11 10 1 2',
  back: 'fff8ec 2 7 12 2,4 6 1 4,5 5 1 6,6 4 1 8', close: 'fff8ec 3 3 2 2,5 5 2 2,7 7 2 2,9 9 2 2,11 11 2 2,11 3 2 2,9 5 2 2,5 9 2 2,3 11 2 2', tall: 'fff8ec 7 3 2 10,6 4 4 1,5 5 6 1,4 6 8 1', board: '7a5735 2 2 12 10,4 12 2 2,10 12 2 2|c99f63 3 3 10 8|f8f1de 4 4 3 4,8 5 4 5|c23a2e 5 4 1 1,10 5 1 1',
  sound: 'c99f63 3 3 9 11|7a5735 3 7 9 1|241607 5 9 5 4|c0392b 9 4 2 2|f8f1de 4 4 3 2', well: '8f9294 3 9 10 5|adb0b2 3 9 10 1|7a5735 4 5 1 4,11 5 1 4|a8433a 3 2 10 3|4aa5bd 5 10 6 1', needs: 'f8f1de 3 2 10 12|c0392b 7 4 2 5,7 11 2 2|d0c191 3 13 10 1'
};
{ let css = ''; for (const k in ART) { const c = document.createElement('canvas'); c.width = c.height = 16; const g = c.getContext('2d'), on = new Uint8Array(256); for (const part of ART[k].split('|')) { const [col] = part.split(' '); g.fillStyle = '#' + col; for (const r of part.slice(col.length + 1).split(',')) { const [x, y, w, h] = r.split(' ').map(Number); g.fillRect(x, y, w, h); for (let a = x; a < x + w; a++) for (let b = y; b < y + h; b++) on[a + b * 16] = 1; } }
  g.fillStyle = '#1a110a'; for (let y = 0; y < 16; y++) for (let x = 0; x < 16; x++) if (!on[x + y * 16] && (x && on[x - 1 + y * 16] || x < 15 && on[x + 1 + y * 16] || y && on[x + y * 16 - 16] || y < 15 && on[x + y * 16 + 16])) g.fillRect(x, y, 1, 1); css += `.ic.i-${k}{background-image:url(${c.toDataURL()})}`; }
  const c = document.createElement('canvas'); c.width = c.height = 32; const g = c.getContext('2d'); let r = 7; const rn = () => (r = r * 16807 % 2147483647) / 2147483647; for (let y = 0; y < 32; y++) for (let x = 0; x < 32; x += 2) { const v = (y % 16 === 15 ? -.13 : y % 16 === 0 ? .05 : 0) + (rn() - .5) * .045; g.fillStyle = v < 0 ? `rgba(20,10,0,${-v})` : `rgba(255,240,210,${v})`; g.fillRect(x, y, 2 + (rn() * 6 | 0), 1); } g.fillStyle = 'rgba(20,10,0,.13)'; g.fillRect(9, 0, 1, 15); g.fillRect(25, 16, 1, 15);
  const st = document.createElement('style'); st.textContent = css + `:root{--plank:url(${c.toDataURL()})}.wood,.board #ptop,#panel.table{image-rendering:pixelated}`; document.head.append(st); }
const ic = (k, s = '') => `<span class="ic ${s} i-${k}" aria-hidden="true"></span>`;
const SKIN = ['#f0c8a0', '#d9a06f', '#a86f45', '#7a4a2c', '#eab68a'], HAIR = ['#3b2a1c', '#1e1a18', '#8a5a2c', '#5b3b22', '#b98a45', '#6b6b6b'], faces = {};
function face(p, big) { // an 8 by 8 likeness, always the same for the same person
  const clan = S.clans[p.clan || p.c], old = p.b !== undefined && Sim.idx().has(p.id) && Sim.age(p) > 60, k = p.id + (old ? 'o' : ''); if (!faces[k]) { const c = document.createElement('canvas'); c.width = c.height = 8; const g = c.getContext('2d'), n = p.id, R = (f, ...a) => { g.fillStyle = f; g.fillRect(...a); }, sk = SKIN[n % 5], hr = old ? '#d9d7d0' : HAIR[(n * 7 + 3) % 5]; R(sk, 0, 0, 8, 8); R(hr, 0, 0, 8, 2); const st = n * 5 % 4; if (st === 1) { R(hr, 0, 2, 1, 4); R(hr, 7, 2, 1, 4); } if (st === 2) { R(hr, 0, 2, 2, 1); R(hr, 0, 2, 1, 6); R(hr, 7, 2, 1, 6); } if (st === 3) R(hr, 1, 6, 6, 2); R('#fff', 1, 4, 2, 1); R('#fff', 5, 4, 2, 1); R(['#2f62b5', '#3b2a1c', '#3f7f36'][n % 3], 2, 4, 1, 1); R(['#2f62b5', '#3b2a1c', '#3f7f36'][n % 3], 5, 4, 1, 1); R('#0002', 3, 5, 2, 1); R('#8a4a3a', 3, st === 3 ? 7 : 6, 2, 1); faces[k] = c.toDataURL(); }
  return `<img class="fc ${big ? 'l' : ''}" src="${faces[k]}" alt="" style="--c:${clan ? clan.col : '#888'}">`;
}

/* ---------- saving ---------- */
function tally() { const S = Sim.S(); return { y: Sim.year(), pop: S.people.length, nid: S.nid, nd: S.nd, tl: S.tl.length, cl: new Set(S.tl.map(t => t.clan)).size, tool: Math.max(0, ...S.tl.map(t => t.tool)) }; }
let saveBad = false, saveHush = false;
function save() {
  if (busy || !S) return; ui.at = Date.now(); const was = saveBad;
  try { localStorage.setItem(KEY, Sim.save()); localStorage.setItem(KEY + '-ui', JSON.stringify(ui)); saveBad = false; } catch (e) { saveBad = true; }
  if (saveBad !== was) { saveHush = false; warn(); }
}
function warn() { const w = $('warn'); w.hidden = !saveBad || saveHush; if (!w.hidden) w.innerHTML = '<span>This browser will not save the world, so it will be lost when you leave the page.</span><button data-hush="1">Hide</button>'; }
function begin(seed, legacy) { S = legacy ? Sim.create(seed, legacy) : Sim.create(seed); S.tl[0].pop = 2; ui.mark = tally(); ui.at = Date.now(); trail.length = 0; if (undone && undone.h) undone.h.cancel(); undone = null; $('after').hidden = true; $('tray').hidden = true; ask = 0; view = null; sel = null; follow = 0; acc = 0; god = ''; idle = Date.now(); idleMark = tally(); dirty = true; world(); home(1); }
function world() { for (const k in dist) delete dist[k]; for (const k in faces) delete faces[k]; mapSig = ''; try { if (Ci() && City.attach) City.attach(Sim); } catch (e) { oops('City', e); } E('reset'); E('refresh'); look(); }

/* ---------- the picture: Engine if it works, Flat if not ---------- */
let eng = null, engBad = 0; const said = {};
const oops = (n, e) => { if (!said[n]) { said[n] = 1; console.warn('gui: ' + n, e); } };
const ALSO = { at: 'personAt', toScreen: 'project', cam: 'view' }; // the same thing under the other name we once agreed
function E(m, ...a) { if (eng && typeof eng[m] !== 'function' && ALSO[m]) m = ALSO[m]; if (eng && typeof eng[m] === 'function') try { return eng[m](...a); } catch (e) { oops('Engine.' + m, e); } }
const TDATA = new Set(['lens', 'key', 'reasons', 'rumours']); // these need no 3D scene
const T = (m, ...a) => { const t = got('Ties'); if (t && !(eng && eng.flat && !TDATA.has(m)) && typeof t[m] === 'function') try { return t[m](...a); } catch (e) { oops('Ties.' + m, e); } };
const Snd = (m, ...a) => { const t = got('Sound'); if (t && typeof t[m] === 'function') try { return t[m](...a); } catch (e) { oops('Sound.' + m, e); } };
function engine(useFlat) {
  const E0 = got('Engine'), F0 = got('Flat'); eng = null;
  if (!useFlat && E0 && (E0.start || E0.init)) try { if ((E0.start || E0.init).call(E0, $('map'), { City: Ci(), Sim, Blocks: got('Blocks'), loop: false }) !== false) eng = E0; } catch (e) { oops('Engine.start', e); }
  if (!eng && F0) { const c = $('map'), n = c.cloneNode(); c.replaceWith(n); eng = F0; F0.start(n, {}); }
  if (!eng) return;
  E('on', 'tap', tap); E('on', 'level', l => { level = typeof l === 'string' ? l : l && l.level || level; signT = 0; ctxT = 0; }); E('on', 'follow', id => { if (!id && follow) { follow = 0; signT = 0; refresh(1); } }); E('set', { quality: ui.qual });
  if (!eng.flat) T('init', eng, { Sim, City: Ci(), Engine: eng, THREE: window.THREE, scene: eng.scene, camera: eng.camera, canvas: $('map'), overlay: $('over'), open }); E('on', 'frame', () => { if (!eng.frame) after(performance.now(), .016); });
}
const proj = (x, y, z) => { const q = E('toScreen', x, y, z); return Array.isArray(q) ? { x: q[0], y: q[1], vis: q[2] } : q; };
const cam = () => { const c = E('cam'); return c && Number.isFinite(c.x) ? c : { x: 768, z: 768, d: 300, yaw: 0 }; };
const DIST = { far: 1500, mid: 330, street: 80 };
const hgt = (x, z) => { try { return City.height(x | 0, z | 0); } catch (e) { return 66; } };
function go(tx, tz, lv, ms) { const o = { x: tx * 16 + 8, z: tz * 16 + 8 }, d = cam().d; if (typeof lv === 'number') o.d = lv; else if (lv === 'near') o.d = Math.min(d, DIST.mid); else if (lv) o.d = DIST[lv]; if (ms !== undefined) o.ms = ms; E('flyTo', o); }
function home(now) { const t = S.tl[0] || { x: 48, y: 48 }; go(t.x, t.y, t.pop < 30 ? 170 : 'mid', now ? 0 : undefined); }
function unfollow() { follow = 0; E('follow', null); }
const where = p => { const a = E('at', p.id); if (a && Number.isFinite(a.x)) return [a.x / 16 - .5, a.z / 16 - .5]; if (p.h >= 0) return [p.h % W, p.h / W | 0]; const t = S.towns[p.town]; return [t.x, t.y]; };
function inset() { const o = $('panel').hidden, r = $('panel').getBoundingClientRect(), w = wide(); document.body.classList.toggle('side', !o && w); document.body.classList.toggle('sheet', !o && !w); if (!o && w) document.body.style.setProperty('--side', innerWidth - r.left + 'px'); const v = { right: !o && w ? innerWidth - r.left : 0, bottom: !o && !w ? innerHeight - r.top : 78, top: 66, left: 0 }; E('inset', v); T('inset', v); }

/* ---------- names and links ---------- */
const mod = n => { try { return Sim.mod(n) || null; } catch (e) { return null; } };
const PLUGS = ['places', 'gods', 'families', 'society', 'homes', 'works', 'walls', 'stock', 'trails'];
const nm = id => { try { const f = mod('families'), p = Sim.idx().get(id) || (S.dead[id] && { ...S.dead[id], id }), n = f && f.full && p && f.full(p); if (typeof n === 'string' && n) return n; } catch (e) {} return Sim.name(id); };
const lk = (k, id, t) => `<button class="lk" data-o="${k}" data-id="${id}">${esc(t)}</button>`;
const P = id => id && (Sim.idx().has(id) || S.dead[id]) ? lk('p', id, nm(id)) : id ? 'someone forgotten' : '';
const TW = id => S.towns[id] ? lk('t', id, S.towns[id].n) : '';
const FA = id => S.faiths[id] ? lk('f', id, S.faiths[id].n) : 'nothing in particular';
const CL = id => S.clans[id] ? lk('c', id, S.clans[id].n) : 'a lost clan';
const TOKEN = /\{([ptcf]):(\d+)\}/g;
const plain = t => String(t).replace(TOKEN, (_, k, id) => k === 'p' ? nm(+id) : k === 't' ? S.towns[id] ? S.towns[id].n : 'a lost town' : k === 'c' ? S.clans[id] ? S.clans[id].n : 'a lost clan' : S.faiths[id] ? S.faiths[id].n : 'a lost belief');
const rich = t => esc(t).replace(TOKEN, (_, k, id) => k === 'p' ? P(+id) : k === 't' ? TW(+id) || 'a lost town' : k === 'c' ? CL(+id) : FA(+id));
const SKIP = { town: /^(Prayer|Odd law)$/, clan: /^(Their story of|What the \{c:)/, world: /^Prayers$/ };
function rows(kind, o) { const out = []; for (const n of PLUGS) try { const f = mod(n), g = f && f.info && f.info[kind], L = g && g(o); if (Array.isArray(L)) for (const r of L) if (Array.isArray(r) && r[0] && !(SKIP[kind] && SKIP[kind].test(r[0])) && r[1] !== undefined && r[1] !== null && r[1] !== '') out.push([esc(r[0]), rich(r[1])]); } catch (e) { oops(n + '.info', e); } return out; }
const hasWhy = e => !!(e.id && (e.w || (e.by && e.by.length)));
const flyA = e => e.x !== undefined ? `data-x="${e.x}" data-z="${e.z}"` : '';
const evs = (L, max) => `<ul>${L.slice(0, max).map(e => `<li class="evl"><button class="ev ${e.i > 2 ? 'b' : ''}" ${flyA(e)}><i>${e.y}</i><span>${esc(plain(e.t))}</span></button>${hasWhy(e) ? `<button class="why" data-why="${e.id}" aria-label="Why? ${esc(plain(e.t)).slice(0, 80)}">Why?</button>` : ''}</li>`).join('')}</ul>`;
const dlist = o => { const by = new Map(); for (const [a, b] of o) if (b) by.set(a, by.has(a) ? by.get(a) + '<br>' + b : b); return by.size ? `<dl>${[...by].map(([a, b]) => `<dt>${a}</dt><dd>${b}</dd>`).join('')}</dl>` : ''; };
const clanRow = c => { const T = S.tl.filter(t => t.clan === c.id); return `<button class="row" data-o="c" data-id="${c.id}"><span class="sw" style="background:${c.col}"></span><span><b>${esc(c.n)}</b><small>${T.map(t => esc(t.n)).join(', ')}</small></span><em>${T.reduce((a, t) => a + t.pop, 0)}</em></button>`; };
const note = (html, cls = '', pin = '') => html ? `<section class="nt ${cls}"${pin ? ` style="--pin:${pin}"` : ''}>${html}</section>` : '';
const happened = (f, title, n) => { const L = []; for (let i = S.log.length; i-- && L.length < n;) if (f(S.log[i])) L.push(S.log[i]); return L.length ? `<h3>${title}</h3>${evs(L, n)}` : ''; };
const job = p => { const t = S.towns[p.town], a = Sim.age(p); if (t.ld === p.id) return `${up1(Sim.GOV[t.gov][2])} of ${esc(t.n)}, ${feel(t.ap)}`; if (p.j && Sim.JOBS[p.j]) return `${up1(Sim.JOBS[p.j].n)}, ${p.sk > .75 ? 'very good at it' : p.sk > .45 ? 'good at it' : p.sk > .3 ? 'getting there' : 'not very good yet'}${p.boss && Sim.name(p.boss) ? `. Hired by ${P(p.boss)}` : ''}`; return a < 14 ? 'Being a child' : a > 68 ? 'Resting, mostly' : 'Farming'; };
const feel = v => v > 75 ? 'well loved' : v > 58 ? 'liked' : v > 42 ? 'put up with' : v > 28 ? 'grumbled about' : 'close to being thrown out';
const mood = v => v > 75 ? 'happy to belong' : v > 50 ? 'fine with it' : v > 30 ? 'restless' : 'thinking of leaving';
const meter = (n, v, w) => `<div class="mt"><span>${n}</span><span>${w}</span><i><b class="${v < 30 ? 'lo' : ''}" style="width:${Math.round(v)}%"></b></i></div>`;
const pr = (p, s) => `<button class="row" data-o="p" data-id="${p.id}">${face(p)}<span><b>${esc(nm(p.id))}</b><small>${s ? esc(s) : p.note ? esc(up1(p.note.replace(/^who /, ''))) : esc(up1(Sim.GOALS[p.g]))}</small></span><em>${Math.floor(Sim.age(p))}</em></button>`;
const jl = R => { const J = Object.keys(Sim.JOBS).map(k => [k, R.filter(p => p.j === k)]).filter(x => x[1].length); return J.length ? `<h3>Jobs</h3>${dlist(J.map(([k, L]) => [up1(Sim.JOBS[k].n), L.slice(0, 8).map(p => P(p.id)).join(', ') + (L.length > 8 ? ` and ${L.length - 8} more` : '')]))}<p class="dim">Everyone else farms.</p>` : ''; };

/* life lists hold only a year and a sentence: find the event it came from, so that it can answer "Why?" too */
const words = t => new Set(plain(t).toLowerCase().match(/[\p{L}]{4,}/gu) || []);
function lifeOf(id, bio) {
  const by = {}; for (const e of S.log) if (e.P && e.P.includes(id) && hasWhy(e)) (by[e.y] = by[e.y] || []).push(e); const used = new Set();
  return bio.map(b => { const o = { y: b[0], t: up1(b[1]), i: 1 }; let best = null, bs = 0; if (by[b[0]]) { const w = words(b[1]); for (const e of by[b[0]]) { if (used.has(e)) continue; let n = 0; for (const x of words(e.t)) if (w.has(x)) n++; if (n > bs) { bs = n; best = e; } } } if (best) { used.add(best); Object.assign(o, { id: best.id, by: best.by, w: best.w, x: best.x, z: best.z }); } return o; });
}

/* ---------- why did that happen? ---------- */
function chain(id) {
  let e = Sim.event(id), h = ''; const seen = new Set(), end = t => `<li class="end"><p style="padding-top:8px">${t}</p></li>`, step = e => `<button class="st" ${flyA(e)}><small>Year ${e.y}</small>${esc(plain(e.t))}</button>`;
  if (!e) return `<ul class="chain">${end('The rest is lost to time.')}</ul>`;
  for (let n = 0; n <= 6; n++) {
    seen.add(e.id); const all = (e.by || []).filter(x => !seen.has(x)), L = all.map(x => Sim.event(x)).filter(Boolean), stop = n === 6 || !L.length;
    h += `<li>${step(e)}${e.w ? `<p>What tipped it: ${esc(plain(e.w))}.</p>` : ''}${!stop && L.length > 1 ? '<p>More than one thing led here. The first is next. Also:</p>' + L.slice(1).map(x => `<div class="also">${step(x)}${hasWhy(x) ? `<button class="why" style="text-align:left" data-why="${x.id}">Why?</button>` : ''}</div>`).join('') : ''}</li>`;
    if (stop) { h += all.length > L.length || (e.by && e.by.length && !all.length) ? end('The rest is lost to time.') : L.length ? end(`It goes back further than this. <button class="lk" data-why="${L[0].id}">Keep going</button>`) : n || !e.w ? end('Nothing earlier explains it.') : ''; break; }
    e = L[0];
  }
  return `<ul class="chain">${h}</ul>`;
}
const whyTip = '<p class="dim">Newest first. Tap a line to go there.</p>';
let repHtml = '';
function repWhy(id) { const r = $('rep').firstElementChild; if (!id) { r.innerHTML = repHtml; repHtml = ''; r.className = 'spread'; } else { if (!repHtml) repHtml = r.innerHTML; r.className = ''; r.innerHTML = `<h2>Why did that happen?</h2>${whyTip}${chain(id)}<div class="barr"><button class="btn x" data-repback="1">Back to the report</button></div>`; } r.scrollTop = 0; r.focus(); }

/* ---------- map views: one colour, one word and a few reasons for every town. Ties has the same sums; its answers win when it is there ---------- */
let K = null; try { Sim.use('screen', k => { K = K || k; return {}; }); } catch (e) {} // the first kit belongs to the world on screen; used only for the read-only number filters
const GOOD = '#18a598', OK = '#4a90d9', WARN = '#f2b632', BAD = '#e0483e', NOBODY = { col: '#8b9499', word: '' };
const LOOK0 = [['clans', 'Clans', 'Colours show which clan holds the land.'], ['loyal', 'Loyalty', 'Teal towns are happy in their clan. Red ones may leave it. Tap a town to see why.'], ['faith', 'Beliefs', 'Each colour is a belief. Grey towns have not made up their minds.'], ['trade', 'Trade', 'Lines are trade: thicker is busier, red dots mean it has stopped. Tap a town to see why.'], ['needs', 'Needs', 'Teal towns have what they need. Red ones are hungry. Tap a town to see why.']];
const LOOK = () => { const t = got('Ties'), L = t && Array.isArray(t.LOOK) && t.LOOK.length ? t.LOOK : LOOK0; return L.map(l => [l[0], l[1], l[2] || '']); };
const mode = () => view || !LOOK().some(l => l[0] === ui.look) ? 'clans' : ui.look;
const KEYS = { loyal: [[GOOD, 'happy'], [OK, 'fine'], [WARN, 'restless'], [BAD, 'may leave']], trade: [[GOOD, '6 or more partners'], [OK, '3 to 5'], [WARN, '1 or 2'], [BAD, 'none']], needs: [[GOOD, 'fine'], [WARN, 'short of something'], ['#f07f2e', 'food or space'], [BAD, 'hungry']] };
const keyOf = k => { const t = T('key', k); return Array.isArray(t) ? t : KEYS[k] || []; };
const months = t => t.pop ? t.food / t.pop / .85 * 12 : 0, wait = () => (20 - S.m % 12) % 12 || 12;
function deals(t) { const o = []; for (const k in S.rt) { const [a, b] = k.split('|').map(Number); if (a === t.id || b === t.id) { const u = S.towns[a === t.id ? b : a]; if (u && !u.end) o.push([u, S.rt[k]]); } } return o.sort((x, y) => y[1].v - x[1].v); }
function needs(t) { // [how bad out of 100, word for the label, sentence, picture]
  const L = [], m = months(t), w = wait(), full = t.cap ? t.pop / t.cap : 0;
  if (t.hungry > 1) L.push([100, 'hungry', `The stores have been empty for ${nS(t.hungry, 'month')}.`, 'food']);
  else L.push([m < w ? 55 + (w - m) * 4 : m < w + 3 ? 25 : 0, m < w ? 'short of food' : 'fine', `There is food for ${nS(Math.floor(m), 'month')}, and the next harvest is ${nS(w, 'month')} away.`, 'food']);
  if (t.cap) L.push([full > 1 ? 50 + Math.min(40, (full - 1) * 90) : full > .85 ? 28 : 0, full > 1 ? 'crowded' : 'fine', `The land feeds about ${Math.round(t.cap)} people, and ${t.pop} live here.`, 'people']);
  for (const [g, n, ok] of [['wood', 14, 1], ['stone', 12, t.tool > 0], ['iron', 5, t.tool > 1]]) if (ok) L.push([t[g] < n ? 30 + (1 - t[g] / n) * 15 : 0, t[g] < n ? 'needs ' + g : 'fine', t[g] < n ? `They have ${Math.floor(t[g])} ${g} and want ${n}.` : `They have plenty of ${g} (${Math.floor(t[g])}).`, g]);
  if (t.gov && t.gov !== 'none' && !t.ld) L.push([40, 'needs a leader', 'Nobody is in charge.', 'leader']); return L.sort((a, b) => b[0] - a[0]);
}
let clanBig = [0, 0];
const TIE = { 'the distance': (t, s) => `${s.n} decides things, and it is ${Math.round(Math.hypot(t.x - s.x, t.y - s.y))} tiles away.`, 'a different faith': (t, s, v) => v > 0 ? `They believe the same things as ${s.n}.` : `They believe in ${S.faiths[t.f] ? midS(S.faiths[t.f].n) : 'something else'}, and ${s.n} does not.`, 'the clan being too big': () => `The clan has grown to ${nS(clanBig[1], 'town')} and ${clanBig[0]} people. They feel lost in it.`, 'the leader': (t, s) => { const l = Sim.idx().get(s.ld); return l ? `${nm(l.id)}, who leads the clan, is ${feel(s.ap)}.` : `Nobody leads the clan from ${s.n}.`; }, 'going hungry without help': (t, s) => `They are hungry while ${s.n} has food to spare.` };
function pulls(t) { // the same sum the simulation does every January, read again for the screen
  const c = S.clans[t.clan], s = S.towns[c.seat]; if (!s || s === t || s.end) return null; const T = S.tl.filter(u => u.clan === c.id), n = T.reduce((a, u) => a + u.pop, 0), l = Sim.idx().get(s.ld); clanBig = [n, T.length];
  let why = { 'the distance': -Math.hypot(t.x - s.x, t.y - s.y) / 11, 'a different faith': t.f && s.f ? t.f === s.f ? 1.6 : -2.2 : 0, 'the clan being too big': -Math.max(0, n - 110) / 55 - Math.max(0, T.length - 3) * .7, 'the leader': l ? (s.ap - 50) / 11 : -1, 'going hungry without help': t.hungry > 1 && s.food > s.pop ? -5 : 0 };
  if (K && K.S() === S) try { why = K.flt('loyalty', why, { t, s }) || why; } catch (e) {}
  const r = S.rt[Math.min(t.id, s.id) + '|' + Math.max(t.id, s.id)]; if (r && r.rd && !r.ban) why.road = 1.3;
  return Object.entries(why).filter(x => Math.abs(x[1]) > .05).sort((a, b) => Math.abs(b[1]) - Math.abs(a[1])).map(([k, v]) => [v, k === 'road' ? `${r.p ? 'A road joins' : 'Boats join'} them to ${s.n}.` : TIE[k] ? TIE[k](t, s, v) : `${v > 0 ? 'Holding them close' : 'Pushing them away'}: ${k}.`]);
}
function faithIn(t) { const n = {}; let all = 0; for (const p of S.people) if (p.town === t.id) { all++; n[p.f || 0] = (n[p.f || 0] || 0) + 1; } return { all, none: n[0] || 0, L: Object.keys(n).filter(k => +k && S.faiths[k]).map(k => [S.faiths[k], n[k]]).sort((a, b) => b[1] - a[1]) }; }
function reasons(t) { // [heading, [[good or bad, sentence]]]: three at most
  const k = mode(), mine = T('reasons', t.id, k); if (Array.isArray(mine) && mine[0] && Array.isArray(mine[1])) return mine; const R = []; let h = '';
  if (k === 'loyal') { const c = S.clans[t.clan], L = pulls(t); if (!L) return [`The ${c.n} are run from here`, [[1, 'This is where the clan decides things, so there is nobody to leave.']]]; h = `Why ${t.n} is ${mood(t.loy ?? 65)}`; L.push([2.6, 'They have always belonged, and leaving is a lot of work.']); const up = (t.loy ?? 65) > 50 ? -1 : 1; R.push(...L.sort((a, b) => up * (a[0] - b[0]))); }
  if (k === 'faith') {
    const { all, none, L } = faithIn(t), f = S.faiths[t.f]; h = f ? `Why ${t.n} believes in ${midS(f.n)}` : `Why ${t.n} believes nothing in particular`;
    if (f) { const n = (L.find(x => x[0] === f) || [0, 0])[1], b = Object.values(S.bl).find(b => b.t === t.id && b.f2 === f.id && !b.ruin), pr = S.people.find(p => p.town === t.id && p.j === 'priest'), near = deals(t).filter(x => !x[1].ban && x[0].f === f.id); R.push([1, `${n} of ${all} people believe it.`]); if (S.towns[Sim.own()[f.at]] === t) R.push([1, `It began here in year ${f.y}. ${f.why}`]); if (pr) R.push([1, `${nm(pr.id)} is priest here and talks about it a good deal.`]); if (b) R.push([1, `They built ${b.k === 'temple' ? 'a temple' : 'a shrine'} to it.`]); if (near.length) R.push([1, `They trade with ${near.slice(0, 2).map(x => x[0].n).join(' and ')}, who believe the same.`]); if (L[1]) R.push([-1, `${L[1][1]} would rather have ${midS(L[1][0].n)}.`]); }
    else { if (L[0]) R.push([-1, `The biggest belief is ${midS(L[0][0].n)}, with ${L[0][1]} of ${all}. It takes about a third of the town.`]); R.push([-1, `${none} of ${all} believe in nothing.`]); if (L.length > 1) R.push([-1, `The rest are split between ${L.length} beliefs.`]); if (!L.length) R.push([-1, 'Nothing strange enough has happened here yet.']); }
  }
  if (k === 'trade') {
    const D = deals(t), on = D.filter(x => !x[1].ban), off = D.filter(x => x[1].ban), G = ['wood', 'stone', 'iron', 'diamond'], need = { wood: 14, stone: 12, iron: 5, diamond: 1.2 }, spare = G.filter(g => t[g] > need[g] * 1.5), many = g => g === 'diamond' ? 'diamonds' : g, low = G.filter(g => t[g] < need[g] && (g !== 'iron' || t.tool > 1) && (g !== 'diamond' || t.tool > 2)).map(many); h = on.length ? `Why ${t.n} trades with ${on.length === 1 ? on[0][0].n : on.length + ' towns'}` : `Why nobody trades with ${t.n}`;
    if (on[0]) R.push([1, `The busiest route is ${on[0][1].rd ? on[0][1].p ? 'the road' : 'the boat' : 'the footpath'} to ${on[0][0].n}${on[0][1].g ? `, mostly for ${many(on[0][1].g)}` : ''}.`]); if (off.length) R.push([-1, `Nothing moves to or from ${off.slice(0, 2).map(x => x[0].n).join(' and ')}. The clans are not speaking.`]); if (t.pop < 6) R.push([-1, 'It takes 6 people before anyone bothers to come.']);
    if (spare.length || low.length) R.push([low.length ? -1 : 1, `${spare.length ? `They have ${spare.map(many).join(' and ')} to spare` : 'They have nothing to spare'}${low.length ? ` and are short of ${low.join(' and ')}` : ''}.`]); const w = S.people.filter(p => p.town === t.id && p.j === 'trade'); if (w.length) R.push([1, `${w.map(p => nm(p.id)).join(' and ')} ${w.length > 1 ? 'work as traders' : 'works as a trader'}.`]); else if (on.length) R.push([-1, 'Nobody here does it for a living, so friendships grow slowly.']); if (!D.length) R.push([-1, 'No other town is close enough, or wants what they have.']);
  }
  if (k === 'needs') { const L = needs(t); h = L[0][0] < 20 ? `${t.n} is doing fine` : `What ${t.n} needs`; R.push(...L.map(x => [x[0] < 20 ? 1 : -1, x[2]])); }
  return h ? [h, R.slice(0, 3)] : null;
}
const reasonBox = t => { if (mode() === 'clans') return ''; let r; try { r = reasons(t); } catch (e) { oops('reasons', e); } return r ? `<h3>${esc(r[0])}</h3><ol class="rs">${r[1].map(([v, s]) => `<li><i class="${v > 0 ? '' : 'no'}" aria-label="${v > 0 ? 'For' : 'Against'}">${v > 0 ? '+' : '\u2212'}</i><span>${esc(plain(s))}</span></li>`).join('')}</ol>` : ''; };
const lc = { k: '', S: null, t: -1e9, o: {} };
function lens() {
  const k = mode(), now = performance.now(); if (k === 'clans') return null; if (lc.k === k && lc.S === S && now - lc.t < 600) return lc.o; let o = T('lens', k);
  if (!o || typeof o !== 'object') { o = {}; for (const t of S.tl) {
    if (k === 'loyal') { const v = t.loy ?? 65; o[t.id] = S.clans[t.clan].seat === t.id ? { col: GOOD, word: 'in charge' } : v > 75 ? { col: GOOD, word: 'happy' } : v > 50 ? { col: OK, word: 'fine' } : v > 30 ? { col: WARN, word: 'restless' } : { col: BAD, word: 'may leave' }; }
    if (k === 'faith') { const f = S.faiths[t.f]; o[t.id] = f ? { col: f.col, word: f.n.replace(/^The /, '') } : { col: NOBODY.col, word: 'undecided' }; }
    if (k === 'trade') { const n = deals(t).filter(x => !x[1].ban).length; o[t.id] = { col: n > 5 ? GOOD : n > 2 ? OK : n ? WARN : BAD, word: n ? nS(n, 'partner') : 'alone' }; }
    if (k === 'needs') { const n = needs(t)[0]; o[t.id] = { col: n[0] >= 90 ? BAD : n[0] >= 50 ? '#f07f2e' : n[0] >= 30 ? WARN : GOOD, word: n[1] }; }
  } }
  Object.assign(lc, { k, S, t: now, o }); return o;
}
let calm = null; function settle() { const c = ui.sp === 'fast'; if (c !== calm && Ci() && City.calm) try { City.calm(calm = c); } catch (e) { oops('City.calm', e); } } // at a year a second, fields stop changing colour
function look() { lc.t = -1e9; T('look', mode(), lens()); T('show', { routes: true, talk: !!ui.talk, borders: !!ui.bord }); E('set', { borders: !!ui.bord }); mapSig = ''; signT = 0; }
function setLook(k) { ui.look = k; if (view) past(null); look(); const l = LOOK().find(l => l[0] === k); if (l && l[2] && tab !== 'map') toast(l[2]); refresh(1); save(); }

/* ---------- prayers, laws, tales ---------- */
const GOD = [['lightning', 'Lightning', 'Tap somewhere to strike it.', 'nudge'], ['harvest', 'Good harvest', 'Tap a town to bless its fields.', 'harvest'], ['people', 'Send people', 'Tap a town for wanderers, or empty land for a new clan.', 'people'], ['settle', 'Settle here', 'Tap empty land. The nearest town will send families.', 'settle'], ['star', 'Falling star', 'Tap where it should land.', 'star']];
const MORE = {}; // extra nudges the rules may add: power name -> [button, instruction, picture]
const gods = () => GOD.concat(Object.keys(MORE).filter(k => Sim.power[k]).map(k => [k, ...MORE[k]]));
const prayers = () => { const L = S.gods && S.gods.prayers; return Array.isArray(L) ? L.filter(p => p && p.text && p.state === 'open' && S.towns[p.t] && !S.towns[p.t].end && !(p.until < Sim.year())) : []; };
const prayRow = p => `<button class="row" data-pray="${p.id}">${ic((gods().find(g => g[0] === p.want) || [, , , 'faith'])[3])}<span>${esc(plain(p.text))}<small>${esc(S.towns[p.t].n)}${p.until ? `, until the end of year ${p.until}` : ''}. Tap to answer.</small></span></button>`;
const prayerBox = L => L.length ? `<h3>${L.length > 1 ? 'They are asking for things' : 'They are asking for something'}</h3>${L.slice(-4).reverse().map(prayRow).join('')}` : '';
const lawBox = t => { const L = Array.isArray(t.laws2) ? t.laws2.filter(l => l && (l.text || typeof l === 'string')) : []; return L.length ? `<h3>Odd laws</h3><ul>${L.slice(-6).reverse().map(l => `<li class="evl"><span class="ev"><i>${l.y || ''}</i><span>${rich(l.text || l)}</span></span></li>`).join('')}</ul>` : ''; };
const tales = () => { const L = S.society && S.society.tales; return Array.isArray(L) ? L.filter(t => t && t.textA) : []; };
const taleList = c => tales().filter(t => !c || t.a === c || t.b === c).slice(-12).reverse().map(t => `<p class="dim">${t.k === 'fight' ? 'The fight' : t.k === 'split' ? 'The parting' : 'The falling out'} of year ${t.y}, told twice</p><div class="two">${[[t.a, t.textA], [t.b, t.textB]].filter(x => x[1]).map(([k, x]) => `<div class="card"><b>The ${S.clans[k] ? CL(k) : 'others'} say</b><p>${rich(x)}</p></div>`).join('')}</div>`).join('');
const rumours = () => { const L = T('rumours'); return Array.isArray(L) ? L : []; }; // a story that changed as it went from town to town
const rumList = () => rumours().slice(-12).reverse().map(r => { const a = r.path[0], z = r.path[r.path.length - 1], say = h => `<p><b>Year ${h[0]}, ${TW(h[1]) || 'a lost town'}</b><br>${rich(h[2])}</p>`; return `<div class="card">${say(a)}${r.path.length > 1 ? `<p class="dim">${r.path.length > 2 ? `By way of ${nS(r.path.length - 2, 'other town')}, it became:` : 'Then it became:'}</p>${say(z)}${eng.flat ? '' : `<button class="btn" data-rumour="${esc(r.id)}">Watch it travel</button>`}` : '<p class="dim">It has not left town yet.</p>'}</div>`; }).join('');
function answerPrayer(id) { const p = prayers().find(p => p.id === id), t = p && S.towns[p.t], g = p && gods().find(g => g[0] === p.want); if (!t) return; if (view) past(null); $('tray').hidden = true; if (!wide()) shut(); go(t.x, t.y, 'mid'); if (g) aim(g[0], g[0] === 'settle' ? `Tap empty land near ${t.n}.` : `Tap ${t.n} to answer.`); }

/* ---------- nudges ---------- */
let nudgeAt = 0, praying = 0;
function tray(on = $('tray').hidden) { if (on) { aim(''); if (!wide()) shut(); $('after').hidden = true; } $('tray').hidden = !on; if (on) $('tray').innerHTML = `<h2>Nudge the world</h2><div class="slots">${gods().map(g => `<button data-god="${g[0]}">${ic(g[3] || 'nudge')}${g[1]}</button>`).join('')}</div>${prayers().slice(-3).reverse().map(prayRow).join('')}`; bars(); }
function aim(k, how) { god = k; document.body.classList.toggle('aim', !!k); const a = $('aim'); a.hidden = !k; if (k) { const g = gods().find(g => g[0] === k); $('tray').hidden = true; $('after').hidden = true; if (view) { past(null); refresh(1); } a.innerHTML = `${ic(g[3] || 'nudge')}<span>${esc(how || g[2])}</span><button class="btn" data-unaim="1">Cancel</button>`; } bars(); }
function nudge(i) {
  if (!(i >= 0)) return toast('That is past the edge of the world.'); if (Date.now() < nudgeAt) return toast('Give it a moment. They are still talking about the last one.');
  nudgeAt = Date.now() + 4000; const g = god, before = S.eid; let m; try { m = Sim.power[g](i); } catch (e) { oops('nudge', e); m = 'Nothing happened.'; } if (typeof m !== 'string') m = 'Done.';
  E('fx', g, i); aim(''); toast(plain(m)); if (lastNudge() && S.eid !== before) { if (undone && undone.h) undone.h.cancel(); undone = null; $('after').innerHTML = '<button data-without="20">What if you had not?</button>'; $('after').hidden = false; clearTimeout(afterT); afterT = setTimeout(() => $('after').hidden = true, 12000); } E('refresh'); refresh(1); save();
}

/* ---------- without you ---------- */
let undone = null, afterT = 0; // undone: the comparison being worked out, or the last one finished
const lastNudge = () => { const g = mod('gods'); try { return g && g.without && g.last && g.last() || null; } catch (e) { return null; } };
const godName = k => { const g = gods().find(g => g[0] === k); return g ? g[1] : 'A nudge'; };
function runWithout(years) {
  const g = mod('gods'); if (undone && undone.h) undone.h.cancel(); const u = undone = { years, prog: 0, res: null, bad: '', h: null }; $('after').hidden = true;
  const done = (r, e) => { if (undone !== u) return; if (r) u.res = r; else u.bad = e && e.message || 'It did not work.'; u.prog = 1; refresh(1); };
  try { u.h = g.without(null, years, done, { onProgress: p => { u.prog = p; const b = $('wop'); if (b) b.value = p; }, slice: 24 }); } catch (e) { done(null, e); }
}
const woBar = () => `<div class="barr">${[[0, 'Now'], [20, '20 years on'], [100, '100 years on']].map(([y, t]) => `<button class="btn" data-without="${y}" aria-pressed="${!!undone && undone.years === y}">${t}</button>`).join('')}</div>`;
const withoutBox = () => { const l = lastNudge(); return l ? `<div class="card"><h3>Without you</h3><p>See how things would have gone if you had left ${esc(l.town || 'them')} alone in year ${l.y}.</p>${woBar()}</div>` : ''; };
function withoutView() {
  const l = lastNudge(), u = undone, r = u && u.res, f = r && r.from || l || {}, head = `<p class="dim">${f.k ? `${esc(godName(f.k))}${f.town ? ' near ' + esc(f.town) : ''}, year ${f.y}. ` : ''}The same world, run again from just before.</p>`;
  if (!u) return head + (l ? woBar() : '<p>The copy from before your last nudge is gone. Nudge something and it will be kept.</p>');
  if (u.bad) return `${head}<p>${esc(u.bad)}</p>`; if (!r) return `${head}<p>Living through it a second time.</p><progress id="wop" max="1" value="0"></progress>`;
  const a = r.here || {}, b = r.there || {}, L = [['People', a.pop, b.pop], ['Towns', a.towns, b.towns], ['Clans', a.clans, b.clans], ['Beliefs', a.faiths, b.faiths]], names = (t, o) => { if (o && ((o.onlyHere || []).length || (o.onlyThere || []).length)) L.push([t, (o.onlyHere || []).slice(0, 5).join(', ') || 'none', (o.onlyThere || []).slice(0, 5).join(', ') || 'none']); };
  names('Towns only here', r.towns); names('Clans only here', r.clans); names('Beliefs only here', r.faiths); for (const q of (r.leaders || []).slice(0, 3)) L.push(['Leads ' + q.town, q.here || 'nobody', q.there || 'nobody']);
  return `${head}${l ? woBar() : ''}<table class="cmp"><thead><tr><th>Year ${r.y}</th><th>With you</th><th>Without you</th></tr></thead><tbody>${L.filter(x => x[1] !== undefined).map(x => `<tr><th scope="row">${esc(x[0])}</th><td>${esc(x[1])}</td><td${x[1] !== x[2] ? ' class="df"' : ''}>${esc(x[2])}</td></tr>`).join('')}</tbody></table><h3>Without you</h3><ul class="dots">${(r.lines || []).map(x => `<li>${esc(plain(x))}</li>`).join('')}</ul>`;
}
const canBury = () => { const g = mod('gods'); return !!(g && g.legacy); };
const buryBox = () => !canBury() ? '' : ask === 3 ? '<p>This world ends here. A few of its ruins and belongings will turn up under the next one.</p><div class="barr"><button class="btn x" data-bury="1">Yes, bury it</button><button class="btn" data-new="0">Keep it</button></div>' : Sim.year() < 100 ? '<p class="dim">After year 100 you can also start a new world with this one buried under it.</p>' : ask ? '' : '<div class="barr"><button class="btn" data-new="3">Start a new world with this one buried under it</button></div>';
function met(end) { shut(); bars(); refresh(1); save(); toast(`${S.found[0]} and ${S.found[1]} have just met. ${end}`); }
function bury() { let L = null; try { L = mod('gods').legacy(); } catch (e) { oops('legacy', e); } if (!L) { ask = 0; toast('There is not enough here to bury yet.'); refresh(1); return; } begin(Math.random() * 1e6 | 0, L); met('They do not know what is under them.'); }

/* ---------- a town and its districts ---------- */
const CIVIC = { well: ['Well', 1], market: ['Market', 9], temple: ['Temple', 8], wonder: ['The great work', 10], hall: ['Town hall', 9], dock: ['Harbour', 8], forge: ['Forge', 6], mill: ['Mill', 5], watermill: ['Watermill', 5], light: ['Lighthouse', 7], store: ['Storehouse', 6], school: ['School', 6], tavern: ['Tavern', 6], mine: ['Mine', 7], shrine: ['Shrine', 4], lighthouse: ['Lighthouse', 7], storehouse: ['Storehouse', 6] };
const dist = {};
function districts(t) { // [{n, s, x, z, r}] from what they have really built: each public place, the fields, and each side of town where people live
  const c = dist[t.id], v = S.v + '|' + Sim.year(); if (c && c.v === v) return c.L; const one = {}, home = {}, field = [0, 0, 0], L = [];
  for (const i in S.bl) { const b = S.bl[i]; if (b.t !== t.id || b.ruin) continue; const x = i % W, z = i / W | 0; if (b.k === 'farm') { field[0] += x; field[1] += z; field[2]++; } else if (b.k === 'house') { const dx = x - t.x, dz = z - t.y, k = Math.hypot(dx, dz) < 2.6 ? 'Middle' : Math.abs(dx) > Math.abs(dz) ? dx > 0 ? 'East side' : 'West side' : dz > 0 ? 'South side' : 'North side', h = home[k] = home[k] || { x: 0, z: 0, n: 0 }; h.x += x; h.z += z; h.n++; } else if (CIVIC[b.k] && !(one[b.k] && Math.hypot(one[b.k].x - t.x, one[b.k].z - t.y) <= Math.hypot(x - t.x, z - t.y))) one[b.k] = { n: CIVIC[b.k][0] + (b.f2 && S.faiths[b.f2] ? ` of ${midS(S.faiths[b.f2].n)}` : ''), s: b.y ? `since year ${b.y}` : '', x, z, r: CIVIC[b.k][1] }; }
  L.push(...Object.values(one)); for (const k in home) if (home[k].n > 1) L.push({ n: k, s: nS(home[k].n, 'home'), x: home[k].x / home[k].n, z: home[k].z / home[k].n, r: 3 + Math.min(3, home[k].n / 6) }); if (field[2]) L.push({ n: 'Fields', s: nS(field[2], 'plot'), x: field[0] / field[2], z: field[1] / field[2], r: 2 });
  L.sort((a, b) => b.r - a.r); dist[t.id] = { v, L }; return L;
}
function nearTown() { const c = cam(), x = c.x / 16, z = c.z / 16, o = Sim.own()[clampN(x | 0, 0, W - 1) + clampN(z | 0, 0, H - 1) * W]; let best = null, bd = 13; for (const t of S.tl) { const d = Math.hypot(t.x - x, t.y - z) - (t.id === o ? 4 : 0); if (d < bd) { bd = d; best = t; } } return best; }
function folk() { const L = E('folk'); if (Array.isArray(L) && L.length) return L; if (!Ci() || !City.people || level !== 'street') return []; const c = cam(), x = c.x / 16 | 0, z = c.z / 16 | 0, i = []; for (let a = -2; a <= 2; a++) for (let b = -2; b <= 2; b++) if (x + a >= 0 && z + b >= 0 && x + a < W && z + b < H) i.push(x + a + (z + b) * W); try { return City.people({ i, clock: performance.now() / 1000 }) || []; } catch (e) { oops('City.people', e); return []; } }
const sayT = s => !s ? '' : typeof s === 'string' ? s : s.t || '';
let ctxT = 0, ctxH = '';
function context() { // far: nothing. middle: the city, its leader and what it needs. street: who is about
  const b = $('ctx'), t = level === 'far' || view ? null : nearTown(); let h = ''; if (t) { const l = t.ld && Sim.idx().get(t.ld), n = needs(t).find(n => n[3] !== 'leader');
    if (level === 'street') { const F = folk().filter(p => Sim.idx().has(p.id)); h = `${ic('people')}<span><b>${esc(t.n)}</b><span>${F.length ? nS(F.length, 'person').replace('persons', 'people') + ' about' : 'Nobody about'}</span></span>`; b.dataset.o = 'about'; b.dataset.id = t.id; }
    else { h = `${ic('board')}<span><b>${esc(t.n)}, ${t.pop} people</b><span>${l ? `${up1(Sim.GOV[t.gov][2])} ${esc(l.n)}, ${feel(t.ap)}` : 'Nobody in charge'}</span><span class="${n[0] >= 50 ? 'bad' : ''}">${n[0] < 20 ? 'Needs nothing much' : up1(n[1])}</span></span>`; b.dataset.o = 't'; b.dataset.id = t.id; } }
  b.hidden = !h; if (h !== ctxH) b.innerHTML = ctxH = h;
}

/* ---------- signs in the world ---------- */
let signT = 0; const pool = [], sizes = new Map(); let signs = [];
function plant() { // choose which signs to show and drop any that would overlap; runs a few times a second
  const L = [], ln = lens(), now = level, theirs = T('labels'), taken = theirs instanceof Set ? theirs : new Set(), theirBusy = T('busy');
  if (view) { for (const t of view.t) L.push({ x: t[0], z: t[1], y: 14, r: t[3] + 100, col: (S.clans[t[2]] || {}).col, n: t[4], s: t[3] }); }
  else {
    const near = now === 'far' ? null : nearTown();
    for (const t of S.tl) { if (now === 'street' && t !== near || taken.has(t.id)) continue; const w = ln && (ln[t.id] || NOBODY); if (now !== 'street') L.push({ x: t.x, z: t.y, y: now === 'far' ? 10 : 24, r: t.pop + 100, col: w ? w.col : S.clans[t.clan].col, n: t.n, s: w ? w.word : t.pop, o: ['t', t.id] }); }
    if (near && !theirBusy) for (const d of districts(near)) L.push({ x: d.x, z: d.z, y: 9, r: d.r, n: d.n, s: now === 'street' ? '' : d.s, d: 1, go: 1 });
    for (const p of S.people) if (p.id === follow || sel && sel.k === 'p' && sel.id === p.id) { const a = E('at', p.id); if (a && Number.isFinite(a.x)) L.push({ who: p.id, r: 1e4, n: nm(p.id), me: 1 }); }
  }
  L.sort((a, b) => b.r - a.r); const used = [...document.querySelectorAll('#top>:not([hidden])')].map(e => { const r = e.getBoundingClientRect(); return [(r.left + r.right) / 2, (r.top + r.bottom) / 2 + 20, r.width, r.height]; }).concat((T('boxes') || []).map(b => [b[0] + b[2] / 2, b[1] + b[3] / 2 + 20, b[2], b[3]])), keep = []; const W0 = innerWidth, H0 = innerHeight;
  for (const s of L) { if (!s.who) s.gy = hgt(s.x * 16 + 8, s.z * 16 + 8) + s.y; const q = spot(s); if (!q || !q.vis || q.x < -90 || q.y < -30 || q.x > W0 + 90 || q.y > H0 + 30) continue; const key = s.n + s.s + (s.d || 0), w = sizes.get(key) || (String(s.n + ' ' + (s.s || '')).length * 8.4 + 30); if (used.some(u => Math.abs(u[0] - q.x) < (u[2] + w) / 2 + 4 && Math.abs(u[1] - q.y) < (u[3] ? u[3] / 2 + 16 : 32))) continue; used.push([q.x, q.y, w]); keep.push(s); if (keep.length > 45) break; }
  keep.forEach((s, k) => { let e = pool[k]; if (!e) { e = document.createElement('div'); $('signs').append(e); pool.push(e); } const h = s.me ? esc(s.n) : `${s.col ? `<i style="background:${s.col}"></i>` : ''}${esc(s.n)}${s.s !== '' && s.s !== undefined ? ` <em>${esc(s.s)}</em>` : ''}`; e.className = 'sg ' + (s.me ? 'me' : 'wood') + (s.d ? ' d' : ''); if (e.h !== h) { e.innerHTML = e.h = h; } s.e = e; e.hidden = false; }); for (let k = keep.length; k < pool.length; k++) pool[k].hidden = true;
  signs = keep; for (const s of signs) { const key = s.n + s.s + (s.d || 0); if (!sizes.has(key)) { if (sizes.size > 900) sizes.clear(); sizes.set(key, s.e.offsetWidth); } s.w = sizes.get(key); }
}
function spot(s) { let x, y, z; if (s.who) { const a = E('at', s.who); if (!a) return null; x = a.x; y = a.y + 2.6; z = a.z; } else { x = s.x * 16 + 8; z = s.z * 16 + 8; y = s.gy; } return proj(x, y, z); }
function place() { for (const s of signs) { const q = spot(s); if (!q) { s.e.hidden = true; continue; } s.q = q; s.e.style.transform = `translate(${Math.round(q.x - (s.w || 80) / 2)}px,${Math.round(q.y - 34)}px)`; s.e.style.visibility = q.vis === false ? 'hidden' : ''; } }
const signAt = (x, y) => signs.find(s => s.q && !s.me && Math.abs(s.q.x - x) < Math.max(44, s.w || 0) / 2 && Math.abs(s.q.y - 22 - y) < 20);

/* ---------- tapping the world ---------- */
function tap(o) {
  if (busy || !o || performance.now() - woke < 500) return; touchTime(); const { x, y, z, sx, sy } = o, i = Number.isInteger(o.tile) ? o.tile : x >= 0 && z >= 0 && x < W * 16 && z < H * 16 ? (x >> 4) + (z >> 4) * W : -1;
  if (god) return nudge(i); if (!$('tray').hidden) { $('tray').hidden = true; bars(); return; } if (view) return;
  if (sx !== undefined) { const s = signAt(sx, sy); if (s) { if (s.o) return open(...s.o); if (s.go) return go(s.x, s.z, 'street'); } if (T('tap', sx, sy)) return; }
  if (o.type === 'person' && (Sim.idx().has(o.id) || S.dead[o.id])) return open('p', o.id); if (i < 0) return shutSheet();
  const own = Sim.own()[i]; if (level === 'far' || mode() !== 'clans') { if (own) return open('t', own); const w = notes(i); return w ? toast(w) : shutSheet(); }
  const f = info(x, y, z), b = S.bl[i]; if (f && f.kind && !/^(ground|land|sea|water|grass|nothing)$/.test(f.kind)) return open('b', [Math.floor(x), Math.floor(y), Math.floor(z)].join(','));
  if (b && !b.ruin) return open('b', [Math.floor(x), Math.floor(y), Math.floor(z)].join(',')); const w = notes(i); if (w) toast(w); if (own) return open('t', own); if (!w) shutSheet();
}
function shutSheet() { if (sel || (!wide() && tab)) shut(); }
const info = (x, y, z) => { try { return Ci() && City.info ? City.info(x, y, z) : null; } catch (e) { oops('City.info', e); return null; } };
function notes(i) { // a word about whatever was tapped
  const x = i % W, y = i / W | 0, q = S.places, near = (o, d) => Math.max(Math.abs(o.x - x), Math.abs((o.y ?? o.z) - y)) <= d; if (S.gods && S.gods.old) { const o = (S.gods.old.towns || []).find(o => o.found && Math.max(Math.abs(o.x - x), Math.abs(o.z - y)) < 2); if (o) return `The ruins of ${o.n}, from the world before this one.`; } if (!q) return '';
  const g = (q.golems || []).find(o => near(o, 1)); if (g) return g.alone ? `${g.n}, a golem. It has been looking after an empty town since year ${g.alone}.` : `${g.n}, a golem${g.by ? `, built by ${g.by} in year ${g.y0}` : ''}.`; const o = (q.oaks || []).find(o => near(o, 1)); if (o) return `The oak of ${(o.n || []).join(' and ')}, planted in year ${o.y}. ${nS(o.c, 'living descendant')}.`; const s = (q.strata || []).find(o => near(o, 2)); return s && !S.bl[i] ? `${s.n} is under here. People lived in it from year ${s.y0} to ${s.y1}.` : '';
}

/* ---------- what a page says. Each returns {k: book|board|table, t: title, s: line under it, h: html} ---------- */
function buildingPage(id) {
  const [x, y, z] = String(id).split(',').map(Number), i = (x >> 4) + (z >> 4) * W, b = S.bl[i], f = info(x, y, z) || {}, own = Sim.own()[i], fam = b && b.k === 'house' ? S.people.filter(p => p.h === i) : [], own1 = b && b.f && Sim.idx().get(b.f), n = notes(i);
  const t = f.title || (b ? b.ruin ? 'A ruin' : b.k === 'house' ? own1 ? `${own1.n}'s house` : 'An empty house' : (CIVIC[b.k] || [up1(b.k)])[0] : 'Open land'), L = Array.isArray(f.why) ? f.why : [];
  const why = L.map(w => { const e = w.e && Sim.event(w.e); return { y: w.y ?? (e ? e.y : ''), t: w.t || (e ? e.t : ''), id: e ? e.id : 0, w: e && e.w, by: e && (e.by && e.by.length ? e.by : [0]), i: 1, x: e && e.x, z: e && e.z }; }).filter(w => w.t);
  return { k: 'book', t: esc(plain(t)), s: own && S.towns[own] ? `In ${esc(S.towns[own].n)}${b && b.y ? `, begun in year ${b.y}` : ''}` : b && b.y ? `Begun in year ${b.y}` : '', h: `${n ? `<p>${esc(n)}</p>` : ''}${why.length ? `<h3>Why it is like this</h3>${evs(why, 30)}` : b || f.kind ? '<p class="dim">Nobody wrote down why it was built this way.</p>' : '<p class="dim">Nothing has been built here.</p>'}${b && b.f2 ? dlist([['For', FA(b.f2)]]) : ''}${fam.length ? '<h3>Who lives here</h3>' + fam.map(p => pr(p)).join('') : ''}${own ? `<div class="barr"><button class="btn" data-o="t" data-id="${own}">Notice board of ${esc(S.towns[own].n)}</button></div>` : ''}` };
}
function personPage(id) {
  const p = Sim.idx().get(id), d = S.dead[id]; if (!p && !d) return { k: 'book', t: 'Forgotten', h: '<p>Nobody remembers this person any more.</p>' }; const fm = (p || d).fm, rib = got('Ties') && Ties.family && fm && !eng.flat ? `<button class="btn" data-fam="${esc(fm)}">Where they lived</button>` : '';
  if (!p) { const kids = [...Sim.idx().values()].filter(q => q.mo === id || q.fa === id).map(q => q.id).concat(Object.keys(S.dead).filter(i => S.dead[i].mo === id || S.dead[i].fa === id).map(Number)); return { k: 'book', t: esc(nm(id)), s: `${esc(S.clans[d.c].n)} clan`, h: `<div class="row" style="border:0">${face({ ...d, id }, 1)}<span>${d.away ? `Went out in year ${Math.floor(d.d / 12) + 1} and has not come back yet. Born in year ${Math.max(1, Math.floor(d.b / 12) + 1)}` : `Lived from year ${Math.max(1, Math.floor(d.b / 12) + 1)} to ${Math.floor(d.d / 12) + 1}`}${d.b < 0 ? ', and arrived grown up' : ''}.${d.note ? ' Remembered as ' + esc(d.note.replace(/^who/, 'the one who')) + '.' : ''}</span></div>${rib ? `<div class="barr">${rib}</div>` : ''}${dlist([['Clan', CL(d.c)], ['Parents', [d.mo, d.fa].filter(Boolean).map(P).join(' and ')], ['Children', kids.slice(0, 9).map(P).join(', ')], ...rows('person', { ...d, id, away: Array.isArray(d.away) ? d.away : undefined })])}${d.bio ? `<h3>Life</h3>${evs(lifeOf(id, d.bio), 20)}` : ''}` }; }
  const tr = Object.keys(Sim.TRAITS).filter(k => p.tr[k] < .3 || p.tr[k] > .68).map(k => Sim.TRAITS[k][p.tr[k] > .5 ? 1 : 0]), o = []; for (let i = 0; i < p.op.length; i += 2) if (Sim.idx().has(p.op[i])) o.push([p.op[i], p.op[i + 1]]); o.sort((a, b) => b[1] - a[1]); const it = S.items.filter(i => i.h === id), now = level === 'street' && folk().find(f => f.id === id);
  return { k: 'book', t: esc(nm(id)), s: `${nS(Math.floor(Sim.age(p)), 'year')} old, ${esc(S.towns[p.town].n)}`, h: `<div class="row" style="border:0">${face(p, 1)}<span>${tr.length ? up1(tr.join(', ')) + '.' : 'Even-tempered.'} ${esc(up1(Sim.GOALS[p.g]))}${p.gd ? ', and managed it' : ''}.${now && now.act ? `<br><b>${esc(up1(now.act))}.</b>` : ''}${now && sayT(now.say) ? ` "${esc(plain(sayT(now.say)))}"` : ''}</span></div><div class="barr"><button class="btn ${follow === id ? 'x' : ''}" data-fol="${id}">${follow === id ? 'Stop following' : 'Follow'}</button><button class="btn" data-find="${id}">Go to them</button>${rib}</div>${dlist([['Home', TW(p.town)], ['Work', job(p)], ['Clan', CL(p.clan)], ['Partner', P(p.sp)], ['Parents', [p.mo, p.fa].filter(Boolean).map(P).join(' and ')], ['Children', p.kids.map(P).join(', ')], ['Likes', o.filter(x => x[1] > 25 && x[0] !== p.sp).slice(0, 4).map(x => P(x[0])).join(', ')], ["Can't stand", o.filter(x => x[1] < -30).slice(-3).map(x => P(x[0])).join(', ')], ['Believes in', FA(p.f)], ['Can make', p.k ? TOOLS[p.k] + ' tools' : 'very little'], ['Taste', p.ta && p.ta.m ? p.ta.m + ' houses' : ''], ['Carries', it.map(i => `${esc(i.name)} (made by ${esc(i.by)}, year ${i.y})`).join('; ')], ...rows('person', p)])}<h3>Life so far</h3>${evs(lifeOf(id, p.bio).reverse(), 14)}` };
}
function townPage(id) {
  const t = S.towns[id]; if (!t) return { k: 'board', t: 'Forgotten', h: '' }; const c = S.clans[t.clan];
  if (t.end) return { k: 'board', t: esc(t.n), s: `Abandoned in year ${t.end}`, h: note(`<p>${t.peak} people lived there at its height.</p>${dlist(rows('town', t))}`) + note(happened(e => e.T && e.T.includes(id), 'What happened here', 20)) };
  const R = S.people.filter(p => p.town === id).sort((a, b) => (b.note ? 1 : 0) - (a.note ? 1 : 0) || a.b - b.b), D = deals(t), l = Sim.idx().get(t.ld), nd = needs(t).filter(n => n[0] >= 20).slice(0, 3), pray = prayers().filter(p => p.t === id), ds = districts(t), chests = mod('stock') && mod('stock').chests, ch = chests ? (() => { try { return chests(t).filter(c => c.c >= 1); } catch (e) { return []; } })() : [];
  return { k: 'board', t: esc(t.n), s: `${nS(t.pop, 'person').replace('persons', 'people')} since year ${t.y0}`, h:
    note(prayerBox(pray), 'imp', '#f2b632') + note(reasonBox(t), '', '#2f62b5') +
    `<div class="pair">${note(`<h3>In charge</h3>${l ? `<div style="margin:4px 0 8px">${face(l, 1)}</div>${P(l.id)}<p>${up1(Sim.GOV[t.gov][2])}, ${feel(t.ap)}</p>` : '<p>Nobody.</p>'}`, '', '#e8b93a')}${note(`<h3>Needs</h3>${nd.length ? nd.map(n => `<p>${ic(n[3], 's')} ${up1(n[1] === 'fine' ? 'watching the ' + (n[3] === 'people' ? 'space' : n[3]) : n[1])}</p>`).join('') : '<p>Nothing much.</p>'}<p class="dim">${esc(needs(t)[0][2])}</p>`, '', '#18a598')}</div>` +
    note(`<h3>In the stores</h3><div class="inv">${[['food', t.pop ? months(t).toFixed(0) + ' mo' : '0', 'food'], ...['wood', 'stone', 'iron', 'diamond'].map(g => [g, Math.floor(t[g]), g])].map(x => `<span>${ic(x[0])}${x[1]}<small>${x[2]}</small></span>`).join('')}</div>${ch.length ? `<p class="dim">In the chests: ${ch.sort((a, b) => b.c - a.c).slice(0, 8).map(c => `${Math.floor(c.c)} ${esc(c.n.toLowerCase())}`).join(', ')}.</p>` : ''}`) +
    note(`${dlist([['Run by', t.gov ? Sim.GOV[t.gov][0] : ''], ['Clan', `${CL(c.id)}${c.seat === id ? ', who decide things here' : ''}`], ['Tools', TOOLS[t.tool]], ['Mostly believes', FA(t.f)], ['Trades with', D.map(x => TW(x[0].id) + (x[1].ban ? ' (stopped)' : '')).join(', ')], ...rows('town', t)])}${t.ld ? meter('The leader is', t.ap, feel(t.ap)) : ''}${c.seat !== id && t.loy !== undefined ? meter(`About the ${esc(c.n)}, they are`, t.loy, mood(t.loy)) : ''}${t.gini > .02 ? meter('Wealth is', 100 - Math.min(100, t.gini * 150), t.gini > .46 ? 'mostly in a few hands' : t.gini > .33 ? 'uneven' : 'shared fairly evenly') : ''}`, '', c.col) +
    note(ds.length ? `<h3>Parts of town</h3><div class="barr">${ds.slice(0, 12).map(d => `<button class="btn" data-x="${d.x}" data-z="${d.z}" data-near="1">${esc(d.n)}</button>`).join('')}</div>` : '') + note(lawBox(t)) + note(happened(e => e.T && e.T.includes(id), 'What happened here', 10)) + note(jl(R)) + note(`<h3>Who lives here</h3>${R.slice(0, 30).map(p => pr(p)).join('')}${R.length > 30 ? `<p class="dim">And ${R.length - 30} more. Search for a name under People.</p>` : ''}`) };
}
function clanPage(id) {
  const c = S.clans[id]; if (!c) return { k: 'book', t: 'Forgotten', h: '' }; const T = S.tl.filter(t => t.clan === id), rl = Object.keys(S.rel).filter(k => k.split('|').map(Number).includes(id)).map(k => [S.clans[k.split('|').map(Number).find(x => x !== id)], S.rel[k]]).filter(x => x[0] && !x[0].end).sort((a, b) => b[1].v - a[1].v), w = r => r.ally ? 'sworn friends' : r.ban ? 'not speaking' : r.v > 25 ? 'friendly' : r.v < -18 ? 'tense' : 'polite';
  return { k: 'book', t: `The ${esc(c.n)}`, s: c.end ? `Years ${c.y} to ${c.end}` : `Since year ${c.y}`, h: `<div class="row" style="border:0"><span class="sw" style="background:${c.col};width:40px;height:54px"></span><span>${c.end ? `Gone since year ${c.end}.` : `${nS(T.reduce((a, t) => a + t.pop, 0), 'person').replace('persons', 'people')} in ${nS(T.length, 'town')}.`}${c.from && S.clans[c.from] ? ` They split from the ${CL(c.from)}.` : ''}</span></div>${dlist([['Speaks for them', P(c.lead)], ['Decided in', !c.end && c.seat ? TW(c.seat) : ''], ['Towns', T.map(t => TW(t.id)).join(', ')], ...rows('clan', c)])}${T.length > 1 ? '<h3>Do the towns want to stay?</h3>' + T.filter(t => t.id !== c.seat).map(t => meter(TW(t.id), t.loy ?? 65, mood(t.loy ?? 65))).join('') : ''}${tales().some(q => q.a === id || q.b === id) ? '<h3>Two sides of the story</h3>' + taleList(id) : ''}${rl.length ? '<h3>Neighbours</h3>' + rl.map(([o, r]) => `<button class="row" data-o="c" data-id="${o.id}"><span class="sw" style="background:${o.col}"></span><span><b>${esc(o.n)}</b></span><em>${w(r)}</em></button>`).join('') : ''}${happened(e => e.C && e.C.includes(id) || e.t.includes(c.n), 'What happened to them', 25)}` };
}
function faithPage(id) {
  const f = S.faiths[id]; if (!f) return { k: 'book', t: 'Forgotten', h: '' }; const T = S.tl.filter(t => t.f === id);
  return { k: 'book', t: esc(f.n), s: f.c ? nS(f.c, 'believer') : 'Nobody believes it now', h: `<p>They say ${esc(f.creed)}.</p>${dlist([['Began', `year ${f.y}, with ${P(f.bi) || esc(f.by)}`], ['Because', esc(f.why)], ['Came from', f.from && S.faiths[f.from] ? FA(f.from) : ''], ['Believers', f.c + (f.max > f.c ? `, once ${f.max}` : '')], ['Towns', T.map(t => TW(t.id)).join(', ')], ['Rules', f.te.map(t => esc(up1(Sim.TENETS[t]))).join('<br>')]])}<div class="barr"><button class="btn" data-x="${f.at % W}" data-z="${f.at / W | 0}">See where it began</button></div>` };
}
function aboutPage(id) { const t = S.towns[id], F = folk().map(f => [f, Sim.idx().get(f.id)]).filter(x => x[1]); return { k: 'book', t: 'Who is about', s: t ? esc(t.n) : '', h: `${F.length ? F.slice(0, 40).map(([f, p]) => pr(p, [f.act ? up1(f.act) : '', sayT(f.say) ? `"${plain(sayT(f.say))}"` : ''].filter(Boolean).join('. ') || undefined)).join('') : '<p>Nobody is in sight. Move along the street, or wait for morning.</p>'}${t ? `<div class="barr"><button class="btn" data-o="t" data-id="${id}">Notice board of ${esc(t.n)}</button></div>` : ''}` }; }
function found() { const s = q.toLowerCase(), hit = p => !s || p.n.toLowerCase().startsWith(s) || nm(p.id).toLowerCase().split(' ').some(w => w.startsWith(s)), L = S.people.filter(hit).sort((a, b) => (b.note ? 1 : 0) - (a.note ? 1 : 0) || a.b - b.b); let h = L.slice(0, 40).map(p => pr(p)).join('') + (L.length > 40 ? `<p class="dim">And ${L.length - 40} more.</p>` : ''); if (s) { const D = Object.keys(S.dead).filter(i => S.dead[i].n.toLowerCase().startsWith(s)).slice(-12).reverse(); if (D.length) h += `<h3>Remembered</h3>${D.map(i => { const d = S.dead[i]; return `<button class="row" data-o="p" data-id="${i}">${face({ ...d, id: +i })}<span><b>${esc(nm(+i))}</b><small>${d.note ? esc(up1(d.note.replace(/^who /, ''))) : ''}</small></span><em>${Math.max(1, Math.floor(d.b / 12) + 1)} to ${Math.floor(d.d / 12) + 1}</em></button>`; }).join('')}`; } return h || '<p class="dim">Nobody has that name.</p>'; }
const FIL = [['big', 'Big moments', e => e.i > 1], ['pol', 'Politics', e => ['vote', 'gov', 'job', 'clan'].includes(e.k)], ['faith', 'Beliefs', e => e.k === 'faith'], ['life', 'People', e => ['life', 'craft', 'job'].includes(e.k)], ['build', 'Building', e => ['build', 'town', 'tool'].includes(e.k)], ['all', 'Everything', () => 1]];
const TABS = {
  story() { const F = FIL.concat(tales().length ? [['tales', 'Tales', () => 0]] : [], rumours().length ? [['rum', 'Rumours', () => 0]] : []), f = F.find(x => x[0] === ui.fil) || F[0], L = S.log.filter(f[2]).slice(-70).reverse(), p = prayers(); return { k: 'book', t: 'The story so far', s: `${S.found[0]} and ${S.found[1]}'s world, year ${Sim.year()}`, h: `${p.length ? `<div class="card">${prayerBox(p)}</div>` : ''}<div class="barr chips" style="margin-top:0">${F.map(x => `<button class="btn" data-fil="${x[0]}" aria-pressed="${x === f}">${x[1]}</button>`).join('')}</div>${f[0] === 'tales' ? taleList() : f[0] === 'rum' ? rumList() : ''}${L.length ? evs(L, 70) : f[0] === 'tales' || f[0] === 'rum' ? '' : '<p class="dim">Nothing yet.</p>'}` }; },
  clans() { const n = c => S.tl.filter(t => t.clan === c.id).reduce((a, t) => a + t.pop, 0), l = [...new Set(S.tl.map(t => t.clan))].map(i => S.clans[i]).sort((a, b) => n(b) - n(a)); return { k: 'book', t: 'Clans', s: `${nS(l.length, 'clan')}, ${nS(S.tl.length, 'town')}`, h: `${l.map(clanRow).join('')}<h3>Gone</h3>${Object.values(S.clans).filter(c => c.end).slice(-12).reverse().map(c => `<button class="row" data-o="c" data-id="${c.id}"><span class="sw" style="background:${c.col};opacity:.45"></span><span>${esc(c.n)}</span><em>${c.y} to ${c.end}</em></button>`).join('') || '<p class="dim">Every clan that ever lived is still here.</p>'}` }; },
  people() { return { k: 'book', t: 'People', s: `${S.people.length} alive, ${S.nid} ever`, h: `<p class="dim" style="margin-top:0">Start with the two who came first: ${P(1)} and ${P(2)}.</p><input id="who" type="text" placeholder="Find someone by name" aria-label="Find someone by name" autocomplete="off" value="${esc(q)}"><div id="found">${found()}</div>` }; },
  faith() { const L = Object.values(S.faiths), row = f => `<button class="row" data-o="f" data-id="${f.id}"><span class="sw" style="background:${f.col}"></span><span><b>${esc(f.n)}</b><small>${esc(up1(f.creed))}</small></span><em>${f.c || 'gone'}</em></button>`; return { k: 'book', t: 'Beliefs', h: `${L.filter(f => f.c).sort((a, b) => b.c - a.c).map(row).join('') || '<p class="dim">Nobody believes in anything yet. Something strange has to happen first, and you have lightning.</p>'}${L.some(f => !f.c) ? '<h3>Forgotten</h3>' + L.filter(f => !f.c).slice(-12).reverse().map(row).join('') : ''}` }; },
  map() { const n = S.sn.length, k = mode(), l = LOOK().find(l => l[0] === k) || LOOK0[0], ks = keyOf(k); return { k: 'table', t: 'The map', h: `<canvas id="chart" aria-label="Map of the whole world. Tap to go there."></canvas><div class="barr">${LOOK().map(l => `<button class="btn" data-look="${l[0]}" aria-pressed="${l[0] === k}">${esc(l[1])}</button>`).join('')}</div><p>${esc(l[2])}</p>${ks.length ? `<div class="key">${ks.map(x => `<span><i style="background:${x[0]}"></i>${esc(x[1])}</span>`).join('')}</div>` : ''}<h3>Look back</h3>${n ? `<div style="display:flex;gap:10px"><button class="btn" data-roll="1" id="roll">Play</button><input id="past" type="range" min="0" max="${n}" value="${view ? view.k : n}" aria-label="Year shown on the map"></div><p id="pastl">${pastL()}</p>` : '<p>The first map is kept in year 10.</p>'}` }; },
  menu() { const w = rows('world'), sn = got('Sound'); return { k: 'book', t: 'This world', s: `World number ${S.seed}`, h: `<h3 style="margin-top:0">Skip ahead</h3><div class="barr"><button class="btn" data-skip="10">Skip 10 years</button><button class="btn" data-skip="100">Skip 100 years</button></div><p class="dim">At 1 minute per year, 8 hours is about 480 years.</p>${withoutBox()}
    ${sn ? `<label class="t"><input id="snd" type="checkbox" ${soundOn() ? 'checked' : ''}><span>Sound</span></label>${soundOn() ? `<label class="t"><span>Volume</span><input id="vol" type="range" min="0" max="1" step=".05" value="${Snd('get', 'master') ?? .6}" style="width:auto;flex:1;height:44px"></label>` : ''}` : ''}<label class="t"><input id="away" type="checkbox" ${ui.away ? 'checked' : ''}><span>Keep living while this is closed (up to 1,000 years at a time)</span></label><label class="t"><input id="fight" type="checkbox" ${S.fight ? 'checked' : ''}><span>Let clans fight if it ever comes to that</span></label><label class="t"><input id="bord" type="checkbox" ${ui.bord ? 'checked' : ''}><span>Show borders</span></label><label class="t"><input id="talk" type="checkbox" ${ui.talk ? 'checked' : ''}><span>Show what people say</span></label>
    ${eng && !eng.flat ? `<h3>Picture</h3><div class="barr">${[['auto', 'Automatic'], ['low', 'Smooth'], ['mid', 'Middle'], ['high', 'Fine']].map(x => `<button class="btn" data-qual="${x[0]}" aria-pressed="${ui.qual === x[0]}">${x[1]}</button>`).join('')}</div>` : '<p class="dim">This device cannot draw the world in 3D, so you are looking at it from straight above.</p>'}${w.length ? '<h3>What there is to know</h3>' + dlist(w) : ''}
    <div class="wide-only"><h3>Keys</h3><dl class="keys">${KEYH.map(k => `<dt>${k[0].split(' ').map(x => `<kbd>${x}</kbd>`).join(' ')}</dt><dd>${k[1]}</dd>`).join('')}</dl></div><h3>Start again</h3><p class="dim">${saveBad ? 'This browser is refusing to save this world, so it will be lost when you leave.' : 'This world is saved in this browser only.'}</p><div class="barr">${ask === 1 ? '<button class="btn x" data-new="2">Yes, end this world</button><button class="btn" data-new="0">Keep it</button>' : ask ? '' : '<button class="btn" data-new="1">New world</button>'}</div>${buryBox()}` }; }
};
const soundOn = () => { const s = got('Sound'); try { return !!(s && (typeof s.on === 'function' ? s.on() : s.on)); } catch (e) { return false; } };
const PAGES = { p: personPage, t: townPage, c: clanPage, f: faithPage, b: buildingPage, about: aboutPage, why: id => ({ k: 'book', t: 'Why did that happen?', h: whyTip + chain(id) }), wo: () => ({ k: 'book', t: 'Without you', h: withoutView() }) };

/* ---------- the map on the table, and looking back ---------- */
let mapSig = '', mapBase = null, mapBaseV = '', rolling = 0;
const pastL = () => view ? `Showing year ${view.y}: ${nS(view.p, 'person').replace('persons', 'people')} in ${nS(view.t.length, 'town')}. Time is stopped while you look.` : 'Showing now. Drag left to go back.';
function past(k) { const s = k !== null && k < S.sn.length ? S.sn[k] : null; view = s ? { k, y: s.y, p: s.p, t: s.t, o: Sim.unrle(s.o) } : null; if (!view) clearInterval(rolling), rolling = 0; { const o = view && { ...view, col: c => (S.clans[c] || NOBODY).col }; if (got('Ties') && Ties.past && !eng.flat) T('past', o); else E('past', o); } mapSig = ''; signT = 0; date(); const p = $('past'); if (p) { if (!view) p.value = p.max; $('pastl').textContent = pastL(); $('roll').textContent = rolling ? 'Stop' : 'Play'; } }
function roll() { if (rolling) { clearInterval(rolling); rolling = 0; $('roll').textContent = 'Play'; return; } let k = view ? view.k : 0; if (k >= S.sn.length - 1) k = 0; rolling = setInterval(() => { const p = $('past'); if (!p || k >= S.sn.length) return past(null); p.value = k; past(k++); }, 260); past(k++); $('past').value = k - 1; }
function chart() {
  const c = $('chart'); if (!c) return; const R = Math.max(1, Math.round(c.clientWidth * Math.min(2, devicePixelRatio || 1))), ln = lens(), k = mode(), cm = cam(), now = performance.now(), sg = [R, S.v, S.v2, k, view && view.y, Sim.year(), ui.bord, S.seed, cm.x >> 3, cm.z >> 3, cm.d >> 4].join(); if (sg === mapSig) return; mapSig = sg;
  const bv = S.seed + '|' + (view ? 'past' : S.v + '|' + S.v2 + '|' + (now / 5000 | 0)); if (!mapBase) mapBase = Object.assign(document.createElement('canvas'), { width: W, height: H }); const T0 = Sim.ter();
  if (bv !== mapBaseV) { mapBaseV = bv; const g = mapBase.getContext('2d'), im = g.createImageData(W, H), C = [[133, 176, 184], [164, 200, 199], [235, 217, 164], [177, 193, 126], [205, 194, 126], [176, 169, 155], [244, 241, 230], [142, 184, 190]]; for (let i = 0; i < N; i++) { const t = T0.type[i], l = T0.lvl[i], n = i >= W && i % W ? T0.lvl[i - W - 1] : l, d = (l - n) * 11 - (T0.tree[i] ? 20 : 0), rd = !view && S.rd[i] && t > 1; const a = rd ? [150, 104, 60] : C[t]; im.data.set([a[0] + d, a[1] + d * .8, a[2] + d, 255], i * 4); } g.putImageData(im, 0, 0); }
  c.width = c.height = R; const g = c.getContext('2d'), u = R / W, own = Sim.own(), at = i => view ? view.o[i] : ln ? own[i] : own[i] ? S.towns[own[i]].clan : 0, colOf = o => ln ? (ln[o] || NOBODY).col : (S.clans[o] || NOBODY).col; g.imageSmoothingEnabled = false; g.drawImage(mapBase, 0, 0, R, R);
  if (ui.bord || view || ln) for (let i = 0; i < N; i++) { const o = at(i); if (!o || T0.type[i] < 2) continue; const x = i % W, y = i / W | 0; g.fillStyle = colOf(o); g.globalAlpha = ln ? .62 : .42; g.fillRect(x * u, y * u, u + .5, u + .5); g.globalAlpha = 1; const b = Math.max(1.5, u * .3); if (x && at(i - 1) !== o) g.fillRect(x * u, y * u, b, u); if (x < W - 1 && at(i + 1) !== o) g.fillRect((x + 1) * u - b, y * u, b, u); if (y && at(i - W) !== o) g.fillRect(x * u, y * u, u, b); if (y < H - 1 && at(i + W) !== o) g.fillRect(x * u, (y + 1) * u - b, u, b); }
  if (k === 'trade' && !view) for (const q in S.rt) { const r = S.rt[q], [a, b] = q.split('|').map(i => S.towns[i]); if (!a || !b || a.end || b.end) continue; g.beginPath(); g.moveTo((a.x + .5) * u, (a.y + .5) * u); g.lineTo((b.x + .5) * u, (b.y + .5) * u); g.setLineDash(r.ban ? [u, u] : []); g.strokeStyle = '#2b1a0c'; g.lineWidth = u * (.6 + Math.min(1.2, (r.v || 0) / 40)) + 2; g.stroke(); g.strokeStyle = r.ban ? '#ff6a5e' : r.sea ? '#8fe0f0' : '#ffe9a6'; g.lineWidth -= 2; g.stroke(); } g.setLineDash([]);
  const L = (view ? view.t.map(t => ({ x: t[0], y: t[1], c: (S.clans[t[2]] || NOBODY).col, p: t[3], n: t[4] })) : S.tl.map(t => ({ x: t.x, y: t.y, c: ln ? (ln[t.id] || NOBODY).col : S.clans[t.clan].col, p: t.pop, n: t.n }))).sort((a, b) => b.p - a.p), used = [], fs = 14 * R / c.clientWidth;
  for (const t of L) { const s = u * (1.6 + Math.min(1.6, t.p / 60)), x = (t.x + .5) * u, y = (t.y + .5) * u; g.fillStyle = '#1a110a'; g.fillRect(x - s / 2 - 2, y - s / 2 - 2, s + 4, s + 4); g.fillStyle = t.c; g.fillRect(x - s / 2, y - s / 2, s, s); }
  g.textAlign = 'center'; g.textBaseline = 'middle'; g.font = `700 ${fs}px "Alegreya Sans",sans-serif`; for (const t of L) { const w = g.measureText(t.n).width + 6, x = clampN((t.x + .5) * u, w / 2, R - w / 2), y = (t.y + .5) * u + u * 1.4 + fs * .7; if (used.some(o => Math.abs(o[0] - x) < (o[2] + w) / 2 && Math.abs(o[1] - y) < fs * 1.05)) continue; used.push([x, y, w]); g.lineWidth = fs * .28; g.lineJoin = 'round'; g.strokeStyle = '#fbf6e8'; g.strokeText(t.n, x, y); g.fillStyle = '#241607'; g.fillText(t.n, x, y); }
  { const x = cm.x / 16 * u, y = cm.z / 16 * u, r = clampN(cm.d / 16 * u * .4, 8, R * .4); g.strokeStyle = '#a3261c'; g.lineWidth = Math.max(2, u * .35); g.strokeRect(x - r, y - r, r * 2, r * 2); }
}

/* ---------- opening, closing, drawing pages ---------- */
function open(k, id) { if (!PAGES[k]) return; peek = false; if (!sel || sel.k !== k || sel.id !== id) { if (sel) { trail.push(sel); if (trail.length > 30) trail.shift(); } else trail.length = 0; } sel = { k, id: k === 'b' ? id : +id || 0 }; if (view) past(null); $('tray').hidden = true; if (!wide()) aim('');
  if (k !== 'p') { if (follow) unfollow(); } T('town', k === 't' ? +id : 0); bars(); refresh(1); $('body').scrollTop = 0; signT = 0;
  if (k === 'p' && follow !== +id) { unfollow(); const p = Sim.idx().get(+id); if (p) go(...where(p), 'near'); } if (k === 't') { const t = S.towns[id]; if (t && !t.end) go(t.x, t.y, level === 'far' ? undefined : 'mid'); } }
function openTab(n) { peek = false; trail.length = 0; $('tray').hidden = true; if (sel) { sel = null; tab = n; } else tab = tab === n ? '' : n; if (tab !== 'map' && view) past(null); T('town', 0); if (tab && !wide()) aim(''); ask = 0; bars(); refresh(1); $('body').scrollTop = 0; }
function shut() { peek = false; tab = ''; sel = null; trail.length = 0; ask = 0; if (view) past(null); T('town', 0); T('family', null); bars(); refresh(1); }
function back() { peek = false; if (sel) { sel = trail.pop() || null; if (follow && !(sel && sel.k === 'p' && sel.id === follow)) unfollow(); T('town', sel && sel.k === 't' ? sel.id : 0); if (!sel && !tab) shut(); else refresh(1); $('body').scrollTop = 0; bars(); } else shut(); }
let peek = false; const peekAway = () => { if (!wide()) { peek = true; refresh(1); signT = 0; } }; // out of the way, but nothing forgotten: opening anything brings pages back
let toastT = 0; function toast(t) { $('toast').textContent = t; $('toast').hidden = false; clearTimeout(toastT); toastT = setTimeout(() => $('toast').hidden = true, 2600 + t.length * 32); }
const BAR = [['story', 'Story', 'book', 'B'], ['map', 'Map', 'map', 'M'], ['people', 'People', 'people', 'P'], ['clans', 'Clans', 'clans', 'C'], ['faith', 'Beliefs', 'faith', 'F'], ['nudge', 'Nudge', 'nudge', 'N'], ['menu', 'World', 'menu', 'O']];
let speedH = '', barH = '';
function bars() {
  praying = S ? prayers().length : 0; let h = SPEED.map(s => `<button data-sp="${s[0]}" aria-pressed="${ui.sp === s[0]}" aria-label="${s[2] ? s[1] + ' per year' : 'Pause'}" title="${s[2] ? s[1] + ' per year' : 'Pause (space)'}">${s[2] ? s[1] : '<span class="pz"></span>'}</button>`).join(''); if (h !== speedH) $('speed').innerHTML = speedH = h;
  h = BAR.map(b => `<button data-tab="${b[0]}" title="${b[1]} (${b[3]})" aria-pressed="${b[0] === 'nudge' ? !!god || !$('tray').hidden : tab === b[0] && !sel}">${ic(b[2])}${b[1]}${b[0] === 'nudge' && praying ? `<span class="badge" aria-label="${praying} asking for something">${praying}</span>` : ''}</button>`).join(''); if (h !== barH) keepFocus($('bar'), () => $('bar').innerHTML = barH = h);
}
const mark = b => b && b.matches && b.matches('button') ? JSON.stringify(b.dataset) : ''; // put keyboard focus back on the same button after a redraw
function keepFocus(el, f) { const a = el.contains(document.activeElement) ? mark(document.activeElement) : ''; f(); if (a) for (const b of el.querySelectorAll('button')) if (mark(b) === a) { b.focus({ preventScroll: true }); break; } }
let down = false, scrollT = -1e4, headWas = '', htmlWas = ''; $('body').addEventListener('scroll', () => { scrollT = performance.now(); }, { passive: true }); // redrawing mid-scroll would stop a flick
let dateH = ''; const date = () => { const h = view ? `<b>Year ${view.y}</b><span>looking back</span>` : `<b>Year ${Sim.year()}</b><span>${innerWidth < 480 ? MON[S.m % 12].slice(0, 3) : MON[S.m % 12]}, ${S.people.length} people</span>`; if (h !== dateH) $('date').innerHTML = dateH = h; };
function refresh(force) {
  if (!S) return; date(); news(); if (prayers().length !== praying) bars(); const el = $('panel'), show = !!(tab || sel) && !peek; if (el.hidden === show) { el.hidden = !show; inset(); } if (!show) { htmlWas = headWas = ''; return; } const b = $('body');
  if (!force && (down || performance.now() - scrollT < 250 || b.contains(document.activeElement) && document.activeElement.tagName === 'INPUT')) return;
  let g; try { g = sel ? PAGES[sel.k](sel.id) : TABS[tab](); } catch (e) { oops('page ' + (sel ? sel.k : tab), e); g = { k: 'book', t: 'A torn page', h: '<p>This page could not be read. The world is fine. Go back and try another.</p>' }; }
  if (!el.classList.contains(g.k)) { el.classList.remove('book', 'board', 'table'); el.classList.add(g.k); inset(); }
  const head = `${sel ? `<button data-back="1" aria-label="Back" style="margin-left:-10px">${ic('back')}</button>` : ''}<h2>${g.t}${g.s ? `<small>${g.s}</small>` : ''}</h2><button id="grow" data-grow="1" aria-label="${el.classList.contains('tall') ? 'Smaller' : 'Taller'}" ${g.k === 'table' ? 'hidden' : ''}><span class="ic i-tall" style="${el.classList.contains('tall') ? 'transform:scaleY(-1)' : ''}"></span></button><button data-shut="1" aria-label="Close">${ic('close')}</button>`;
  if (head !== headWas) keepFocus($('ptop'), () => $('ptop').innerHTML = headWas = head); if (g.h !== htmlWas || force) { const s = b.scrollTop; keepFocus(b, () => b.innerHTML = g.h); b.scrollTop = s; htmlWas = g.h; mapSig = ''; } chart();
}
let newsId = -1; function news() { // one line: the newest thing worth saying
  let e = null; for (let i = S.log.length, n = 0; i-- && n < 60; n++) { const x = S.log[i]; if (!e) e = x; if (Sim.year() - x.y > 3) break; if (x.i > 1) { e = x; break; } } const b = $('news'); b.hidden = !e || !!view; if (!e || e.id === newsId) return; if (newsId !== -1) Snd('event', e); newsId = e.id; b.dataset.news = e.id; b.innerHTML = `<b>${e.y}</b><span>${esc(plain(e.t))}</span>`; }

/* ---------- keys ---------- */
const KEYH = [['Space', 'Pause or go on'], ['1 2 3 4', 'Pause, 1 min, 10 s, 1 s a year'], ['W A S D', 'Move (or the arrow keys)'], ['Q E', 'Turn'], ['+ -', 'Closer, further'], ['Z X V', 'Street, city, whole world'], ['[ ]', 'Previous and next town'], ['H', 'First town'], ['B M P C F', 'Story, map, people, clans, beliefs'], ['N O', 'Nudge, this world'], ['/', 'Find a person'], ['L', 'Next map view'], ['U', 'Sound'], ['Esc', 'Back, then close']];
const held = new Set(); let lastSp = 'slow', townAt = 0;
const setSpeed = k => { if (k !== 'pause') lastSp = k; else if (ui.sp !== 'pause') lastSp = ui.sp; ui.sp = k; if (view) { past(null); refresh(1); } bars(); toast(k === 'pause' ? 'Paused' : `One year every ${{ slow: 'minute', mid: '10 seconds', fast: 'second' }[k]}`); save(); };
const zoomBy = k => { const c = cam(); E('flyTo', { x: c.x, z: c.z, d: clampN(c.d * k, 20, 2400) }); };
const MOVE = { ArrowLeft: [-1, 0], a: [-1, 0], ArrowRight: [1, 0], d: [1, 0], ArrowUp: [0, -1], w: [0, -1], ArrowDown: [0, 1], s: [0, 1], q: 1, e: 1 };
addEventListener('keydown', e => {
  touchTime(); if (e.ctrlKey || e.metaKey || e.altKey) return; const k = e.key.length === 1 ? e.key.toLowerCase() : e.key, inp = /INPUT/.test(e.target.tagName); if (!$('rep').hidden) { if (k === 'Escape' && !busy) { if (repHtml) repWhy(0); else closeRep(); } return; } if (busy) return;
  if (k === 'Escape') { if (inp) return e.target.blur(); if (god) return aim(''); if (!$('tray').hidden) return tray(false); if (sel) return back(); return shut(); } if (inp && !(e.target.type === 'checkbox' && k !== ' ')) return;
  if (MOVE[k]) { if (k.startsWith('Arrow') && $('body').contains(document.activeElement)) return; held.add(k); e.preventDefault(); return; }
  if (k === ' ' || k === 'Enter') { if (/BUTTON/.test(e.target.tagName) || k === 'Enter') return; e.preventDefault(); return setSpeed(ui.sp === 'pause' ? lastSp : 'pause'); } if (e.repeat && !'+-=_'.includes(k)) return;
  if (k >= '1' && k <= '4') return setSpeed(SPEED[k - 1][0]); if (k === '+' || k === '=') return zoomBy(.75); if (k === '-' || k === '_') return zoomBy(1.33);
  if ('zxv'.includes(k)) { const c = cam(); return void E('flyTo', { x: c.x, z: c.z, d: DIST[{ z: 'street', x: 'mid', v: 'far' }[k]] }); } if (k === 'h') return home(); if (k === '[' || k === ']') { const L = S.tl.slice().sort((a, b) => b.pop - a.pop); townAt = (townAt + (k === ']' ? 1 : -1) + L.length) % L.length; const t = L[townAt]; toast(`${t.n}, ${t.pop} people`); return go(t.x, t.y, 'mid'); }
  if (k === '/') { e.preventDefault(); if (tab !== 'people' || sel) { sel = null; tab = ''; openTab('people'); } return $('who') && $('who').focus(); } if (k === 'l') { const L = LOOK(); return setLook(L[(L.findIndex(l => l[0] === ui.look) + 1) % L.length][0]); } if (k === 'u') return sound();
  if (k === 'n') return tray(); const b = BAR.find(b => b[3].toLowerCase() === k); if (b) openTab(b[0]);
});
addEventListener('keyup', e => held.delete(e.key.length === 1 ? e.key.toLowerCase() : e.key)); addEventListener('blur', () => held.clear());
function steer(dt) { if (!held.size) return; const c = cam(), y = c.yaw || 0; let x = 0, z = 0, r = 0; for (const k of held) { if (k === 'q') r++; else if (k === 'e') r--; else if (MOVE[k]) { x += MOVE[k][0]; z += MOVE[k][1]; } } const v = c.d * 1.1 * dt; if (follow && (x || z)) unfollow(); E('flyTo', { x: clampN(c.x + (x * Math.cos(y) + z * Math.sin(y)) * v, 0, W * 16 - 1), z: clampN(c.z + (z * Math.cos(y) - x * Math.sin(y)) * v, 0, H * 16 - 1), yaw: y + r * dt * 1.8, ms: 0 }); }
function sound() { if (!got('Sound')) return; Snd('toggle'); if (tab === 'menu') setTimeout(() => refresh(1), 60); toast(soundOn() ? 'Sound on' : 'Sound off'); }

/* ---------- clicks ---------- */
// the first touch after a quiet spell only brings the buttons back
let woke = -1e4; addEventListener('pointerdown', () => { down = true; if (document.body.classList.contains('quiet')) woke = performance.now(); touchTime(); }, true); for (const e of ['pointerup', 'pointercancel']) addEventListener(e, () => setTimeout(() => down = false, 60), true); addEventListener('pointermove', () => wake(), { passive: true });
function closeRep() { seenAt = performance.now(); $('rep').hidden = true; repFrom = null; repHtml = ''; ui.mark = tally(); save(); refresh(1); }
document.addEventListener('click', e => {
  if (e.target.id === 'chart' && !busy) { const r = e.target.getBoundingClientRect(), x = clampN((e.clientX - r.left) / r.width * W, 0, W - 1), z = clampN((e.clientY - r.top) / r.height * H, 0, H - 1); if (view) past(null); const t = S.tl.find(t => Math.hypot(t.x - x, t.y - z) < 3.4); go(t ? t.x : x, t ? t.y : z, 'mid'); if (t && wide()) return; if (!wide()) shut(); else refresh(1); return; }
  const b = e.target.closest('button'); if (!b || busy || !b.isConnected || performance.now() - woke < 500 && !b.closest('#top,#rep,#warn')) return; const d = b.dataset;
  if (b.closest('#rep')) { if (d.why) repWhy(+d.why); else if (d.repback) repWhy(0); else if (d.close || d.x) { closeRep(); if (d.x) go(+d.x, +d.z, 'mid'); } return; }
  if (b.closest('#over')) return; if (d.hush) { saveHush = true; warn(); return; }
  if (d.news) { const v = Sim.event(+d.news); if (!v) return; if (v.x !== undefined) go(v.x, v.z, level === 'far' ? undefined : 'mid'); return hasWhy(v) ? open('why', v.id) : openTab('story'); }
  if (d.sp) setSpeed(d.sp); else if (d.tab === 'nudge') { if (god) aim(''); else tray(); } else if (d.tab) openTab(d.tab); else if (d.god) aim(d.god); else if (d.unaim) aim('');
  else if (d.shut) shut(); else if (d.back) back(); else if (d.grow) { $('panel').classList.toggle('tall'); inset(); refresh(1); } else if (d.why) open('why', +d.why); else if (d.pray) answerPrayer(+d.pray); else if (d.bury) bury();
  else if (d.without !== undefined) { runWithout(+d.without); open('wo', 0); } else if (d.look) setLook(d.look); else if (d.o) open(d.o, d.id);
  else if (d.fol) { if (follow === +d.fol) unfollow(); else { const id = +d.fol, p = Sim.idx().get(id); if (p) go(...where(p), 'street'); E('follow', id); follow = id; } refresh(1); signT = 0; } else if (d.find) { const p = Sim.idx().get(+d.find); if (p) go(...where(p), 'street'); } else if (d.fam) T('family', Number.isFinite(+d.fam) ? +d.fam : d.fam);
  else if (d.x) { if (follow) unfollow(); go(+d.x, +d.z, d.near ? 'street' : 'near'); } else if (d.fil) { ui.fil = d.fil; refresh(1); $('body').scrollTop = 0; } else if (d.roll) roll(); else if (d.rumour) { if (!wide()) shut(); if (T('rumour', d.rumour) === false) toast('That story is too old to follow.'); } else if (d.qual) { ui.qual = d.qual; E('set', { quality: d.qual }); refresh(1); save(); }
  else if (d.skip) { const m = tally(); live(+d.skip, () => report(m, `${d.skip} years later`)); } else if (d.new !== undefined) { if (d.new === '2') { begin(Math.random() * 1e6 | 0); met('Everything else is up to them.'); } else { ask = +d.new; refresh(1); } }
});
document.addEventListener('input', e => { const t = e.target; touchTime(); if (t.id === 'who') { q = t.value.trim(); $('found').innerHTML = found(); } if (t.id === 'past') { if (rolling) { clearInterval(rolling); rolling = 0; } past(+t.value < +t.max ? +t.value : null); if (view && level !== 'far') { E('flyTo', { x: 768, z: 768, d: DIST.far }); } chart(); } if (t.id === 'vol') Snd('volume', +t.value);
  if (t.id === 'snd') sound(); if (t.id === 'away' || t.id === 'bord' || t.id === 'talk') { ui[t.id] = +t.checked; if (t.id !== 'away') look(); save(); } if (t.id === 'fight') { S.fight = +t.checked; save(); } });
document.addEventListener('change', e => { if (e.target.type === 'checkbox' || e.target.type === 'range') e.target.blur(); });

/* ---------- living through a long stretch, then telling you about it ---------- */
function live(years, done) {
  busy = true; const total = Math.round(years * 12); let n = 0; if (view) past(null); aim(''); $('tray').hidden = true; $('after').hidden = true; const r = $('rep'), box = r.firstElementChild; r.hidden = false; box.className = ''; box.innerHTML = '<h2></h2><p>Living through the years you missed.</p><progress max="1" value="0" aria-label="How far along"></progress>';
  const fin = () => { busy = false; acc = 0; r.hidden = true; if (sel) sel = null; trail.length = 0; unfollow(); ui.at = idle = Date.now(); idleMark = tally(); E('refresh'); look(); save(); done(); refresh(1); };
  const run = () => { const t = performance.now(); try { while (n < total && performance.now() - t < 45) { Sim.step(); n++; } } catch (e) { oops('Sim.step', e); n = total; } r.querySelector('h2').textContent = `Year ${Sim.year()}`; r.querySelector('progress').value = n / total; if (n < total) setTimeout(run, 0); else fin(); }; run();
}
let repFrom = null; // an unread report grows instead of being replaced
function report(m, title) {
  repFrom = m; repHtml = '';
  const n = tally(), Y = n.y - m.y, Ev = S.log.filter(e => e.y >= m.y && e.i > 1), seen = {}, L = []; // the best moment from each stretch of time, leaning away from repeats
  const span = Math.max(1, Y) / 9; for (let k = 0; k < 9; k++) { let best = null, bs = 0; for (const e of Ev) { if (e.y < m.y + k * span || (k < 8 && e.y >= m.y + (k + 1) * span) || L.includes(e)) continue; const w = (e.i > 2 ? 3 : 1.4) * (/met for the first/.test(e.t) ? .25 : 1) / (1 + (seen[e.k] || 0) * .7); if (w > bs) { bs = w; best = e; } } if (best) { L.push(best); seen[best.k] = (seen[best.k] || 0) + 1; } } L.sort((a, b) => a.y - b.y);
  const df = n.pop - m.pop, r = $('rep'), box = r.firstElementChild; box.className = 'spread'; box.innerHTML = `<div><h2>${esc(title)}</h2><p class="dim">Year ${m.y} to year ${n.y}</p><div class="nums"><div><b>${n.pop}</b><span>people, ${df >= 0 ? 'up' : 'down'} ${Math.abs(df)}</span></div><div><b>${n.tl}</b><span>towns, from ${m.tl}</span></div><div><b>${n.cl}</b><span>clans, from ${m.cl}</span></div></div><p>${n.nid - m.nid} people were born or arrived and ${n.nd - m.nd} died.${n.tool > m.tool ? ` They went from ${TOOLS[m.tool]} to ${TOOLS[n.tool]}${n.tool ? ' tools' : ''}.` : ''}</p>${wide() ? '<div class="barr"><button class="btn x" data-close="1">Back to the world</button></div>' : ''}</div><div>${L.length ? evs(L, 9) : '<p>It was quiet. Nothing much happened.</p>'}${wide() ? '' : '<div class="barr"><button class="btn x" data-close="1">Back to the world</button></div>'}</div>`; r.hidden = false; box.scrollTop = 0; box.focus();
}
function catchUp() { const sp = SPEED.find(s => s[0] === ui.sp)[2], gap = (Date.now() - ui.at) / 1000; if (!ui.away || !sp || busy || !ui.at || gap < 4) return; const y = Math.min(1000, gap / sp); if (y < .1) return; const m = !$('rep').hidden && repFrom || tally(); if (y < 3) { for (let k = 0; k < y * 12; k++) Sim.step(); E('refresh'); return; } live(y, () => { if (Sim.year() - m.y >= 5) report(m, 'While you were away'); else repFrom = null; }); }
let idle = Date.now(), idleMark = null, seenAt = performance.now();
function wake() { seenAt = performance.now(); if (document.body.classList.contains('quiet')) document.body.classList.remove('quiet'); }
function touchTime() { wake(); const n = Date.now(); if (n - idle > 12e5 && idleMark && !busy && Sim.year() - idleMark.y >= 5) report(idleMark, 'While you were gone'); idle = n; idleMark = tally(); }

/* ---------- each frame ---------- */
let last = 0, uiT = 0, saveT = 0, sndT = 0, stepped = 0;
function after(now, dt) { if (!eng.flat) T('frame', now, dt); if (now - signT > 180) { signT = now; try { plant(); } catch (e) { oops('signs', e); } } place(); }
function frame(now) {
  requestAnimationFrame(frame); const real = Math.min(2, (now - last) / 1000 || 0), dt = Math.min(.1, real); last = now; if (busy) return;
  const sp = SPEED.find(s => s[0] === ui.sp)[2]; if (sp && !view && $('rep').hidden) { acc = Math.min(acc + real * 12 / sp, 26); const t0 = performance.now(), a = acc; while (acc >= 1) { try { Sim.step(); } catch (e) { oops('Sim.step', e); } acc--; if (performance.now() - t0 > 9) break; } if (a !== acc && a >= 1) stepped = 1; }
  if (stepped && now - uiT > 120) { stepped = 0; E('refresh'); } steer(dt);
  if (eng && eng.frame) { try { eng.frame(now, dt); engBad = 0; } catch (e) { oops('Engine.frame', e); if (++engBad > 60 && !eng.flat) { engBad = 0; engine(1); world(); home(1); } } after(now, dt); }
  if (now - ctxT > 500) { ctxT = now; const c = cam(); if (typeof c.level === 'string') level = c.level; settle(); context(); if (ui.look !== 'clans') T('look', mode(), lens()); } if (now - uiT > 700) { uiT = now; refresh(); } if (now - saveT > 25000) { saveT = now; save(); }
  if (now - seenAt > 9000 && !document.body.classList.contains('quiet') && !tab && !sel && !god && $('tray').hidden && $('rep').hidden && $('after').hidden) document.body.classList.add('quiet');
  if (now - sndT > 250) { sndT = now; const c = cam(); let hr = 12; const st = E('time'); if (st && Number.isFinite(st.hour)) hr = st.hour; else if (Number.isFinite(c.hour)) hr = c.hour; const nt = nearTown(); Snd('scene', { level, x: c.x, z: c.z, town: nt ? nt.id : 0, speed: sp, zoom: clampN(1 - Math.log(c.d / 40) / Math.log(40), 0, 1), center: { x: c.x, z: c.z }, season: (S.m % 12) / 3, hour: hr, paused: !sp }); }
}
document.addEventListener('visibilitychange', () => { if (document.hidden) save(); else { last = performance.now(); catchUp(); } }); addEventListener('pagehide', save); addEventListener('resize', () => { inset(); mapSig = ''; signT = 0; });

/* ---------- start ---------- */
let ok = false, raw = null; try { raw = localStorage.getItem(KEY); if (raw) { S = Sim.load(raw); if (!(S.people.length >= 0) || !S.tl.every(t => t && S.clans[t.clan]) || !(Sim.year() >= 1)) throw 0; ok = true; } } catch (e) { ok = false; oops('load', e); }
if (raw && !ok) try { localStorage.setItem(KEY + '-broken', raw); } catch (e) {} // never overwrite the only copy of a world that would not open
try { const o = JSON.parse(localStorage.getItem(KEY + '-ui')); if (ok && o && typeof o === 'object') { Object.assign(ui, o); if (!SPEED.some(s => s[0] === ui.sp)) ui.sp = 'slow'; ui.at = +ui.at || 0; if (ui.sp !== 'pause') lastSp = ui.sp; } } catch (e) {}
if (!ok) S = Sim.create(Math.random() * 1e6 | 0); try { if (Ci() && City.attach) City.attach(Sim); } catch (e) { oops('City', e); } engine();
if (ok) { world(); home(1); } else { begin(S.seed); toast(raw ? 'The old world would not open, so this is a new one. A copy of the old one is kept.' : `${S.found[0]} and ${S.found[1]} have just met. Everything else is up to them.`); }
window.Gui = { open, peek: peekAway, toast, lens, mode, level: () => level, openPanel: openTab, close: shut, refresh: () => refresh(1), follow: id => { follow = id; E('follow', id || null); }, __t: { live, report, tally, go, tap, save, catchUp, past, ui, E: () => eng, said } };
idleMark = tally(); bars(); refresh(1); inset(); try { window.claude?.hot?.snapshot?.(() => { save(); return {}; }); } catch (e) {} if (ok) catchUp(); requestAnimationFrame(frame);
}
