// node test/stock.js [SEEDS] [YEARS]: do the mines, quarries and woods behave, does a loaded save carry on exactly, and are the chests sane?
const Sim = require('../src/rules/sim.js'), assert = require('assert'), seeds = +process.argv[2] || 4, years = +process.argv[3] || 260, seen = {}, t0 = Date.now();
Sim.on((ty, e) => { if (ty === 'event') { seen[e.ty] = (seen[e.ty] || 0) + 1; } });
const run = m => { while (m-- > 0) Sim.step(); };
const ids = /^[a-z][a-z_]*$/;
for (let n = 0; n < seeds; n++) {
  const S = Sim.create(n * 4801 + 77), K = Sim.mod('stock'), ter = Sim.ter(), first = ter.ore.slice(), tree = ter.tree.slice(); let worst = 0;
  for (let y = 0; y < years; y++) {
    run(12); if (y % 10) continue; const d = S.stock; for (let i = 0; i < Sim.N; i++) { const a = K.dug(i), c = K.cut(i), m = K.mark(i); assert(a >= 0 && a <= 1 && c >= 0 && c <= 1 && Number.isInteger(m), 'tile ' + i); if (ter.type[i] < 2) assert(a === 0 && c === 0, 'dug the sea'); if (first[i]) assert(ter.ore[i] === first[i]); assert(ter.tree[i] === tree[i]); if (d.v[i]) { const v = K.vein(i); assert(v && v.left >= 0 && (!v.end || v.dug === 1)); } }
    for (const t of S.tl) { for (const q of K.chests(t)) assert(ids.test(q.id) && Number.isInteger(q.c) && q.c > 0 && q.n && /^(wood|stone|ore|food|goods|tools)$/.test(q.g), JSON.stringify(q)); const s = K.sites(t); for (const i of s.ore) assert(ter.ore[i]); if (s.stone >= 0) assert(ter.type[s.stone] === 5); for (const r of K.info.town(t)) assert(!/undefined|NaN|\b1 years\b/.test(r[1]), r[1]); }
    for (const id in d.t) assert(!S.towns[id].end, 'notes on a dead town'); worst = Math.max(worst, JSON.stringify(d).length);
  }
  assert(worst < 60000, 'too big ' + worst); assert(S.tl.length > 3 && S.people.length > 120, 'the world shrank');
  const mid = Sim.save(); run(12 * 30); const a = Sim.save(), ore = Sim.ter().ore.slice(); Sim.create(5); run(40); Sim.load(mid); assert.equal(Sim.save(), mid); run(12 * 30); assert(Sim.save() === a, 'loading changed history'); assert.deepEqual(Sim.ter().ore, ore);
  const o = JSON.parse(mid); delete o.stock; Sim.load(o); run(36); assert(Sim.S().stock.t, 'old save'); // a world from before this module
}
for (const k of ['vein', 'quarry', 'cutover', 'replant', 'veinend', 'irontrade', 'blunt']) assert(seen[k] > 0, 'never happened: ' + k);
console.log('stock ok', seeds, 'seeds', Date.now() - t0, 'ms', ['vein', 'veinout', 'veinlimit', 'shaft', 'veinend', 'quarry', 'cutover', 'replant', 'regrown', 'blunt', 'sharp', 'melt', 'irontrade', 'ironstop', 'oldmine', 'minersleft'].map(k => k + ' ' + (seen[k] || 0)).join(', '));
