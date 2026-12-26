// tools/heavy.sh node test/all.js [tiny|quick|full] [--post]: the whole city, checked. Prints what is wrong and whose it is. Exit 1 if anything is.
// Histories are kept in /tmp/swarm-hist by a hash of src/rules, so only a change to the rules makes them slow again.
const fs = require('fs'), path = require('path'), crypto = require('crypto'), { execFileSync } = require('child_process'), root = path.join(__dirname, '..');
const full = process.argv.includes('full'), post = process.argv.includes('--post'), ms = () => Number(process.hrtime.bigint()) / 1e6, cpu = () => { const u = process.cpuUsage(); return (u.user + u.system) / 1e3; }; // cpu: our own time, whatever else the machine is doing
const tiny = process.argv.includes('tiny'); const SEEDS = tiny ? [77] : full ? [77, 5, 901, 4242, 31337] : [77, 901], YEARS = tiny ? [110] : full ? [6, 60, 150, 300, 480] : [12, 90, 240], MONTHS = full ? 30 : 14, TOWNS = full ? 5 : 3;
const bad = {}, notes = []; const fail = (who, what, ex) => { const o = bad[who] = bad[who] || {}, q = o[what] = o[what] || { n: 0, ex: [] }; q.n++; if (q.ex.length < 3 && ex !== undefined && q.ex.indexOf(ex) < 0) q.ex.push(ex); };
let warned = console.warn; console.warn = () => {};
let Sim, City, Blocks; try { Sim = require('../src/rules/sim.js'); } catch (e) { fail('RULES', 'sim.js or a plug-in does not load: ' + e.message, String(e.stack).split('\n')[1]); done(); } City = require('../src/city/city.js'); try { Blocks = require('../src/city/blocks.js'); } catch (e) { if (e.code !== 'MODULE_NOT_FOUND') fail('BLOCKS', 'does not load: ' + e.message); }
const rules = crypto.createHash('md5').update(fs.readdirSync(path.join(root, 'src/rules')).sort().map(f => fs.readFileSync(path.join(root, 'src/rules', f))).join('')).digest('hex').slice(0, 10), dir = '/tmp/swarm-hist/' + rules; fs.mkdirSync(dir, { recursive: true });
const h32 = s => { let h = 7; for (let k = 0; k < s.length; k++) h = Math.imul(h, 31) + s.charCodeAt(k) | 0; return h; };
const list = a => (a || []).map(b => `${b.x},${b.y},${b.z},${b.t},${b.s || ''},${b.r || 0},${b.c || ''},${b.d || ''}`).join(';');
const partHash = i => { const l = City.tile(i), o = { all: h32(list(l.blocks) + JSON.stringify(l.parts || [])), LAND: h32(Array.prototype.join.call(l.ground) + (l.top || []).join() + l.under + (l.water || []).join()) }; for (const p of City.parts(i)) o[p[0].toUpperCase() + ' ' + p[2]] = h32(list(p[1]) + JSON.stringify(p[1].parts || [])); return o; };
const owner = k => ({ house: 'HOUSE', wall: 'WALLS' })[k] || 'WORKS', SHAPES = ['', 'st', 'so', 'si', 'sl', 'fe', 'pl', 'la', 'x', 'do', 'fl', 'lo'];
const stats = { sig: [], tile: [], town: [], people: [], part: {}, save: [] };

function history(seed, year) { // the world at that year, from the cache or stepped from the last cached year
  const f = y => `${dir}/${seed}-${y}.json`; if (!fs.existsSync(f(year))) { let from = 0; for (const y of YEARS) if (y < year && fs.existsSync(f(y))) from = y; if (from) Sim.load(fs.readFileSync(f(from), 'utf8')); else Sim.create(seed); const t = ms(); let step = 0; try { for (let m = from * 12; m < year * 12; m++) { Sim.step(); step = m; } } catch (e) { fail('RULES', 'step() threw: ' + e.message, `seed ${seed} month ${step} ${String(e.stack).split('\n').slice(1, 3).join(' ')}`); return false; } notes.push(`history ${seed} to year ${year}: ${((ms() - t) / (year - from)).toFixed(0)} ms a year`); fs.writeFileSync(f(year), Sim.save()); }
  const s = fs.readFileSync(f(year), 'utf8'); Sim.load(s); if (Sim.save() !== s) fail('RULES', 'loading a save changes it', `seed ${seed} year ${year}`); stats.save.push(s.length); return true; }
function townTiles(t) { const o = [], own = Sim.own(), S = Sim.S(); for (let i = 0; i < Sim.N; i++) if (own[i] === t.id && (S.bl[i] || S.rd[i] || Math.hypot(i % 96 - t.x, (i / 96 | 0) - t.y) < 4)) o.push(i); return o; }

function tileCheck(i, where) {
  const t0 = cpu(); let q; try { q = City.tile(i); } catch (e) { fail('GLUE', 'City.tile threw: ' + e.message, where); return 0; } const dt = cpu() - t0; stats.tile.push(dt);
  if (!q.ground || q.ground.length !== 256) fail('LAND', 'ground is not 256 numbers', where); if (!q.top || q.top.length !== 256) fail('LAND', 'top is not 256 names', where); if (q.water && q.water.length !== 256) fail('LAND', 'water is not 256 flags', where);
  const x0 = i % 96 * 16, z0 = (i / 96 | 0) * 16; if (q.ground) for (let c = 0; c < 256; c += 17) { const g = q.ground[c], y = City.height(x0 + c % 16, z0 + (c >> 4)); if (g !== y) fail('LAND', 'Land.height and Land.tile().ground disagree', `${where}: ${y} and ${g}`); if (!(g > -60 && g < 300)) fail('LAND', 'ground out of range', where); }
  if (Blocks && Blocks.check && q.top) for (const n of new Set([...q.top, q.under])) { const e = Blocks.check(n, ''); if (e) fail('BLOCKS', 'ground material: ' + e, where); }
  const P = City.parts(i); const l = { blocks: q.blocks.filter(() => false) }; void l;
  for (const [who, B, kind] of P) {
    const w = owner(kind), t = ms(); void t; if (B.stand) { fail(w, `no ${kind} yet, using a box`, where); continue; } let cut = 0, dup = 0; const seen = new Set();
    for (const b of B) { const dx = b.x - x0, dz = b.z - z0; if (!(dx >= 0 && dz >= 0 && dx < 16 && dz < 16)) cut++; if (!Number.isInteger(b.x) || !Number.isInteger(b.y) || !Number.isInteger(b.z)) fail(w, `${kind}: a block at a broken number`, `${where} ${b.x},${b.y},${b.z}`); const k = b.x + ',' + b.y + ',' + b.z; if (seen.has(k)) dup++; seen.add(k); material(w, kind, b, where); }
    if (cut) fail(w, `${kind}: blocks outside their tile, cut off`, `${where} (${cut})`); if (dup) fail(w, `${kind}: two blocks in one place`, `${where} (${dup})`); void who; }
  if (P.length === 0) for (const b of q.blocks) material('LAND', 'plants and roads', b, where);
  return dt; }
function material(w, kind, b, where) { const s = b.s || ''; if (SHAPES.indexOf(s) < 0) fail(w, `${kind}: unknown shape "${s}"`, where); if (b.c && !/^#[0-9a-f]{6}$/i.test(b.c)) fail(w, `${kind}: bad colour ${b.c}`, where); if (Blocks && Blocks.check) { const e = Blocks.check(b.t, s); if (e) fail('BLOCKS', `${w} uses ${b.t}${s ? ' as ' + s : ''}: ${e}`, where); } }

const T0 = ms();
for (const seed of SEEDS) for (const year of YEARS) {
  if (ms() - T0 > 270e3) { notes.push('stopped early at 270 s, run again: histories are kept'); break; }
  if (!history(seed, year)) continue; const S = Sim.S(), tag = `seed ${seed} year ${year}`; try { City.attach(Sim); } catch (e) { fail('GLUE', 'attach threw: ' + e.message, tag); continue; }
  for (let i = 0; i < 9216; i++) City.sig(i); let t = cpu(); for (let i = 0; i < 9216; i++) City.sig(i); stats.sig.push((cpu() - t) / 9.216);
  const towns = S.tl.slice().sort((a, b) => b.pop - a.pop).filter((_, n, a) => n < TOWNS - 1 || n === a.length - 1);
  const watch = []; for (const u of towns) { const L = townTiles(u); let sum = 0; for (const i of L) { sum += tileCheck(i, `${tag} tile ${i}`); watch.push(i); } stats.town.push(sum); }
  for (let k = 0; k < 160; k++) { const i = (k * 577 + seed) % 9216; tileCheck(i, `${tag} tile ${i}`); if (k < 60) watch.push(i); }
  for (const i of watch.filter((_, n) => n % 3 === 0)) { const x = i % 96 * 16 + 7, z = (i / 96 | 0) * 16 + 7; try { const q = City.info(x, City.height(x, z), z); if (!q || !q.title || /undefined|NaN|null|\u2014/.test(q.title + (q.why || []).map(w => w.t).join())) fail(q && q.kind === 'house' ? 'HOUSE' : 'GLUE', 'City.info has a gap in its words', `tile ${i} ${q && q.title} ${JSON.stringify(q && q.why).slice(0, 120)}`); City.far(i); } catch (e) { fail('GLUE', 'City.info or far threw: ' + e.message, `tile ${i}`); } }
  t = cpu(); try { const p = City.people({ i: null, clock: 100 }); stats.people.push(cpu() - t); if (p.some(q => !Number.isFinite(q.x + q.y + q.z + q.a))) fail('LIFE', 'someone is standing at NaN', tag); if (new Set(p.map(q => q.id)).size !== p.length) fail('LIFE', 'someone is in two places', tag); if (JSON.stringify(City.people({ i: null, clock: 100 })) !== JSON.stringify(p)) fail('LIFE', 'asking twice gives two answers', tag); } catch (e) { fail('LIFE', 'people() threw: ' + e.message, tag); }
  // same state, same blocks: built again in another order, then again from the save
  const first = {}; for (const i of watch) first[i] = [City.sig(i), partHash(i)]; const save = Sim.save();
  for (const round of ['built again in another order', 'after save and load']) { if (round[0] === 'a') Sim.load(save); City.attach(Sim); for (const i of watch.slice().reverse()) { const p = partHash(i); if (City.sig(i) !== first[i][0]) fail('GLUE', `signature differs when ${round}`, `${tag} tile ${i}: ${first[i][0]} and ${City.sig(i)}`); for (const k in p) if (k !== 'all' && p[k] !== first[i][1][k]) fail(k.split(' ')[0], `${k}: different blocks when ${round}`, `${tag} tile ${i}`); } }
  if (Sim.save() !== save) fail('GLUE', 'looking at the city changes the world', tag);
  // signature against content, month by month
  let wasted = 0, moved = 0; const last = {}; for (const i of watch) last[i] = [City.sig(i), partHash(i)];
  for (let m = 0; m < MONTHS; m++) { try { Sim.step(); } catch (e) { fail('RULES', 'step() threw: ' + e.message, tag); break; } for (const i of watch) { const s = City.sig(i), old = last[i]; let p; if (s === old[0]) { if ((i + m) % 3) continue; /* a third of the quiet tiles each month */ City.forget && City.forget(i); p = partHash(i); for (const k of new Set([...Object.keys(p), ...Object.keys(old[1])])) if (k !== 'all' && p[k] !== old[1][k]) fail(k.split(' ')[0], `${k}: blocks changed but the signature did not`, `${tag} +${m + 1} months tile ${i} sig ${s}`); } else { p = partHash(i); moved++; if (p.all === old[1].all && p.LAND === old[1].LAND) wasted++; last[i] = [s, p]; } } }
  if (wasted > 20 && wasted > moved * .5) notes.push(`${tag}: ${wasted} of ${moved} signature changes repainted nothing`);
}
for (const k in City.faults) { const f = City.faults[k]; fail(f.part.toUpperCase(), `threw in ${f.where.replace(/ \d+$/, '')}: ${f.msg}`, f.stack.split('\n')[1]); }
const q = (a, p) => a.length ? a.slice().sort((x, y) => x - y)[Math.floor((a.length - 1) * p)] : 0, av = a => a.reduce((x, y) => x + y, 0) / Math.max(1, a.length);
if (av(stats.sig) > 3) fail('GLUE', `City.sig takes ${av(stats.sig).toFixed(1)} microseconds, limit 3`); if (av(stats.tile) > 4) fail('GLUE', `City.tile takes ${av(stats.tile).toFixed(1)} ms, limit 4`); if (q(stats.town, 1) > 400) fail('GLUE', `the largest town takes ${q(stats.town, 1).toFixed(0)} ms, limit 400`); if (q(stats.save, 1) > 2.2e6) fail('RULES', `a save is ${(q(stats.save, 1) / 1e6).toFixed(2)} MB`);
done();
function done() {
  const lines = [], real = console.log; console.log = (...a) => { lines.push(a.join(' ')); real(...a); };
  console.warn = warned; for (const n of notes) console.log('note: ' + n);
  if (City) console.log(`using ${City.using().join(' ') || 'only stand-ins'} | sig ${av(stats.sig).toFixed(2)} us | tile avg ${av(stats.tile).toFixed(2)} ms, 99% ${q(stats.tile, .99).toFixed(1)}, worst ${q(stats.tile, 1).toFixed(1)} | town worst ${q(stats.town, 1).toFixed(0)} ms | people ${av(stats.people).toFixed(1)} ms | save ${(q(stats.save, 1) / 1e6).toFixed(2)} MB`);
  let n = 0; for (const w in bad) { console.log(`\n${w}`); const L = Object.entries(bad[w]).sort((a, b) => b[1].n - a[1].n); for (const [what, o] of L) { n++; console.log(`  ${o.n} x ${what}${o.ex.length ? '\n        ' + o.ex.join('\n        ') : ''}`); }
    if (post) execFileSync(path.join(root, 'tools/say.sh'), ['GLUE', w, ('test/all.js: ' + L.slice(0, 3).map(([what, o]) => `${o.n}x ${what} (${(o.ex[0] || '').slice(0, 90)})`).join('; ')).slice(0, 420)]); }
  console.log(n ? `\n${n} kinds of fault` : '\nAll good.'); try { fs.writeFileSync(path.join(root, 'out/all.txt'), new Date().toISOString() + ' ' + process.argv.slice(2).join(' ') + '\n' + lines.join('\n') + '\n'); } catch (e) { /* no matter */ } process.exit(n ? 1 : 0); }
