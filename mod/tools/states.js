// node mod/tools/states.js : lists every block spelling Blocks.mc can produce and every chest item, for the game test that checks them against the real registry.
const fs = require('fs'), path = require('path'), B = require('../../src/city/blocks.js'), out = path.join(__dirname, '../fabric/src/gametest/resources/strangers-test/'), seen = new Set();
const some = ['stone', 'oak', 'grass', 'water', 'glass', 'dirt'], shapes = B.shapes;
for (const t of B.names) for (const s of shapes) { if (B.check(t, s)) continue;
  for (let r = -1; r < 8; r++) for (let k = 0; k < 32; k++) {
    const b = { x: 0, y: 0, z: 0, t, s, d: s === 'do' ? B.doors[k % B.doors.length] : /^bed/.test(t) ? (k & 1 ? 'head' : 'foot') + (k >> 1 & 3) : undefined, c: Object.values(B.dyes)[k % 16] }; if (r >= 0) b.r = r;
    const near = (x, y, z) => (x === 1 && k & 1 || x === -1 && k & 2 || z === 1 && k & 4 || z === -1 && k & 8) ? { x, y, z, t: k & 16 ? 'stone' : t, s: k & 16 ? '' : s, r: b.r, d: b.d } : y === 1 && k & 16 ? { x, y, z, t: some[k % 6], s: '' } : y === -1 && k & 8 && s === 'do' ? { ...b, y } : null;
    for (const id of [B.mc(b), B.mc(b, near)]) seen.add(id); } }
fs.mkdirSync(out, { recursive: true }); fs.writeFileSync(out + 'states.txt', [...seen].sort().join('\n') + '\n');
// items: everything stock.js ever names, taken from many towns of many worlds
const Sim = require('../../src/rules/sim.js'), items = new Set(), src = fs.readFileSync(path.join(__dirname, '../../src/rules/stock.js'), 'utf8');
for (let s = 1; s <= 2; s++) { Sim.create(s * 91); for (let y = 0; y < 220; y++) { for (let m = 0; m < 12; m++) Sim.step(); if (y % 12 === 0) { const K = Sim.mod('stock'); for (const t of Sim.S().tl) for (const q of K.chests(t)) items.add(q.id); } } }
const F = /\[\s*'([a-z_]+)', '[A-Z][^']*', [\d.]+\]/g; for (let m; (m = F.exec(src)); ) items.add(m[1]);
fs.writeFileSync(out + 'items.txt', [...items].sort().join('\n') + '\n'); console.log(seen.size + ' block states, ' + items.size + ' items');
