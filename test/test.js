// node test.js [SEEDS] [YEARS]: checks that the world stays consistent, that a loaded save carries on exactly
// as if it had never stopped, and that no god power throws anywhere.
const Sim = require('../src/rules/sim.js'), assert = require('assert'), seeds = +process.argv[2] || 20, years = +process.argv[3] || 480;
let quick = 7; const r = n => { quick = (quick * 48271) % 2147483647; return quick % n; };
function finite(o, path, seen = 0) { if (typeof o === 'number') assert(Number.isFinite(o), 'not a number at ' + path); else if (o && typeof o === 'object' && seen < 9) for (const k in o) finite(o[k], path + '.' + k, seen + 1); }
function check(S, deep) {
  const idx = Sim.idx(), own = Sim.own(), live = new Set(S.tl.map(t => t.id)), y = Sim.year(), at = `seed ${S.seed} year ${y}: `;
  assert.equal(idx.size, S.people.length, at + 'index size'); assert.equal(live.size, S.tl.length, at + 'town listed twice');
  const best = {};
  for (const p of S.people) {
    assert(!p.gone && idx.get(p.id) === p && !S.dead[p.id], at + `${p.n} is dead but still listed`); const t = S.towns[p.town];
    assert(live.has(p.town) && !t.end, at + `${p.n} lives in an abandoned town`); assert.equal(p.clan, t.clan, at + `${p.n} has the wrong clan`); assert(!S.clans[p.clan].end, at + 'member of a finished clan');
    assert(Sim.age(p) >= 0 && Sim.age(p) < 130, at + 'age'); best[p.town] = Math.max(best[p.town] || 0, p.k); if (p.f) assert(S.faiths[p.f], at + 'unknown belief');
    if (p.sp) { const s = idx.get(p.sp); assert(s && s.sp === p.id, at + `${p.n} has a stale partner`); assert.equal(s.town, p.town, at + `${p.n} and ${s.n} were split up`); assert.notEqual(s.s, p.s);
      const A = [p.id, p.mo, p.fa, ...p.gp].filter(Boolean), B = [s.id, s.mo, s.fa, ...s.gp].filter(Boolean); assert(!A.some(x => B.includes(x)), at + 'partners are close kin'); }
    if (p.mo) assert(idx.has(p.mo) || S.dead[p.mo] || p.mo <= S.nid, at + 'mother'); for (const k of p.kids) { const c = idx.get(k); if (c) assert(c.mo === p.id || c.fa === p.id, at + 'child does not know parent'); }
  }
  assert.equal(S.nid, S.people.length + S.nd, at + 'births, deaths and living do not add up');
  for (const t of S.tl) { assert(!t.end && S.towns[t.id] === t && !S.clans[t.clan].end, at + 'town'); assert.equal(own[t.x + t.y * Sim.W], t.id, at + `${t.n} does not own its own middle`); for (const g of ['wood', 'stone', 'iron', 'diamond', 'food']) assert(t[g] >= -1e-9, at + g + ' below zero'); }
  for (const c of Object.values(S.clans)) assert.equal(!c.end, S.tl.some(t => t.clan === c.id), at + `the ${c.n} clan`);
  for (let i = 0; i < Sim.N; i++) if (own[i]) assert(live.has(own[i]), at + 'land owned by nobody');
  for (const k in S.rt) for (const z of k.split('|')) assert(live.has(+z), at + 'route to nowhere'); for (const i of S.items) assert(!i.h || idx.has(i.h), at + `${i.name} is held by the dead`);
  for (const i in S.bl) { const b = S.bl[i]; assert(S.towns[b.t] && (b.ruin || live.has(b.t)), at + 'building without a town'); }
  if (deep) { finite(S, 'S'); for (const f of Object.values(S.faiths)) assert(/^The [A-Z]/.test(f.n) && !/ the /i.test(f.n), at + f.n); for (const e of S.log) { assert(!/undefined|NaN|null|\[object|\u2014|\b1 (years|people|others)\b|  /.test(e.t), at + e.t); assert(/^[A-Z0-9]/.test(e.t) && /[.]$/.test(e.t), at + e.t); } }
}
const run = m => { for (; m > 0; m--) Sim.step(); };
const t0 = Date.now(); let saves = 0, pow = 0;
for (let n = 0; n < seeds; n++) { // plain consistency
  const S = Sim.create(n * 7717 + 3); check(S, 1); for (let y = 0; y < years; y++) { run(y < 20 ? 12 : 11); if (y >= 20) { check(S); run(1); } check(S, y % 40 === 0); }
}
console.log('consistency ok', seeds, 'seeds', years, 'years', Date.now() - t0, 'ms');
for (let n = 0; n < Math.max(6, seeds / 2); n++) { // save and load, at any month, even with another world in between
  const seed = n * 991 + 17, cut = 1 + r(years * 6), more = 12 * 60; Sim.create(seed); run(cut); const mid = Sim.save(); run(more); const a = Sim.save();
  if (n % 2) { Sim.create(seed + 1); run(r(200)); } Sim.load(mid); assert.equal(Sim.save(), mid, 'save changes when loaded'); run(more); assert(Sim.save() === a, `seed ${seed}: loading at month ${cut} changed history`); check(Sim.S(), 1); saves++;
}
console.log('save and load ok', saves);
for (let n = 0; n < seeds * 2; n++) { // every power, on any tile, from the first month
  let S = Sim.create(n * 313 + 5); for (let k = 0; k < 150; k++) { for (const f of Object.keys(Sim.power)) { const i = k % 3 ? r(Sim.N) : (t => t ? t.x + t.y * Sim.W : 0)(S.tl[r(S.tl.length || 1)]); const m = Sim.power[f](i); assert(typeof m === 'string' && m.length && !/undefined|NaN/.test(m), f + ' said ' + m); pow++; check(S); if (r(3) === 0) run(r(9)); } } check(S, 1); if (n % 5 === 0) { const s = Sim.save(); Sim.load(s); S = Sim.S(); run(24); check(S, 1); } }
for (let n = 0; n < 12; n++) { // an emptied world must not throw either, and should fill up again
  const S = Sim.create(n + 900); run(n * 40); for (const p of S.people.slice(n % 3)) { if (p.sp && Sim.idx().get(p.sp)) Sim.idx().get(p.sp).sp = 0; p.sp = 0; S.dead[p.id] = { n: p.n, b: p.b, d: S.m, mo: p.mo, fa: p.fa, c: p.clan, s: p.s }; Sim.idx().delete(p.id); S.nd++; } S.people = S.people.slice(0, n % 3); for (const p of S.people) p.sp = 0; S.items = S.items.filter(i => !i.h || Sim.idx().has(i.h));
  for (let k = 0; k < 20; k++) for (const f of Object.keys(Sim.power)) if (f !== 'people' || k > 18) { assert.equal(typeof Sim.power[f](r(Sim.N)), 'string'); run(1); } run(600); check(S, 1); assert(S.people.length > 10, 'the world stayed empty'); }
for (const f of Object.keys(Sim.power)) for (const i of [-1, Sim.N, Sim.N + 500, NaN, undefined, 2.5]) assert.equal(typeof Sim.power[f](i), 'string');
console.log('powers ok', pow, 'calls. All passed in', Date.now() - t0, 'ms');
