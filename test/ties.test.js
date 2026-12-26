// Data half of ties.js and trails.js. node test/ties.test.js [years]
const Sim = require('../src/rules/sim.js'), A = require('assert'); for (const m of ['places', 'gods', 'families', 'society', 'stock', 'homes', 'works', 'walls', 'trails']) try { require('../src/rules/' + m + '.js'); } catch (e) { if (m === 'trails') throw e; }
const Ties = require('../src/view/ties.js'), Y = +process.argv[2] || 140; Sim.create(77);
let bans = 0; const seen = {}; const bad = x => /undefined|NaN|\[object|\u2014/.test(x);
for (let y = 0; y < Y; y++) { for (let m = 0; m < 12; m++) Sim.step(); if (y % 10) continue; const S = Sim.S(), before = Sim.save(), R = Ties.routes();
  for (const r of R) { bans += r.ban; if (r.p) { const T = Sim.ter().type; for (let i = 1; i < r.p.length; i++) { const a = r.p[i - 1], b = r.p[i]; A(Math.max(Math.abs(a % 96 - b % 96), Math.abs((a / 96 | 0) - (b / 96 | 0))) === 1, 'gap in way ' + r.key); if (r.kind === 'foot') A(T[b] > 1, 'walks on water'); } } }
  for (const t of S.tl) { for (const x of Ties.of(t.id)) { seen[x.k] = (seen[x.k] || 0) + 1; A(x.s > 0 && x.s <= 1 && x.word && x.say && !bad(x.word + x.say), JSON.stringify(x)); A(S.towns[x.t] && !S.towns[x.t].end && x.t !== t.id); if (x.e) A(Sim.event(x.e)); if (x.k === 'trade' || x.k === 'faith') A(Ties.of(x.t).some(q => q.k === x.k && q.t === t.id), x.k + ' is not mutual'); }
    for (const [k] of Ties.LOOK) { const r = Ties.reasons(t.id, k), l = Ties.lens(k)[t.id]; A(r[0] && r[1].length > 0 && r[1].length < 4 && !bad(JSON.stringify(r)), JSON.stringify(r)); A(/^#[0-9a-f]{6}$/i.test(l.col)); } }
  for (const f in S.trails.f) { const r = Ties.ribbon(+f); if (!r) continue; A(r.rows.every((q, i) => !i || q.y >= r.rows[i - 1].y)); const l = r.rows[r.rows.length - 1].h; if (r.n) A.strictEqual(Object.keys(l).reduce((a, t) => a + l[t], 0), r.n); }
  for (const r of Ties.rumours()) for (let i = 1; i < r.path.length; i++) A.strictEqual(Ties.changed(r.path[i - 1][2], r.path[i][2]).map(x => x[0]).join(' '), r.path[i][2]);
  A.strictEqual(Sim.save(), before, 'looking changed the world'); }
const S = Sim.S(), n = JSON.stringify(S.trails).length; console.log('ok year', Y, 'ties seen', seen, 'bans', bans, 'trails', n, 'bytes,', Object.keys(S.trails.f).length, 'families'); A(n < 50000); for (const k of ['trade', 'family', 'faith', 'roots']) A(seen[k], 'never saw ' + k);
