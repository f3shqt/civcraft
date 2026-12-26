// node tools/build.js [web] [mod] [--check]: makes out/web (index.html and its files, nothing bundled) and out/mod/bundle.js (rules + city as one ES5 file for Rhino).
const fs = require('fs'), path = require('path'), root = path.join(__dirname, '..'), at = (...a) => path.join(root, ...a), has = f => fs.existsSync(at(f));
const args = process.argv.slice(2), all = !args.some(a => a === 'web' || a === 'mod');
const RULES = ['sim', 'places', 'gods', 'families', 'society', 'stock', 'homes', 'works', 'walls', 'trails'].map(n => `src/rules/${n}.js`);
const CITY = ['blocks', 'land', 'house', 'works', 'walls', 'life', 'city'].map(n => `src/city/${n}.js`), VIEW = ['engine', 'ties', 'sound', 'gui'].map(n => `src/view/${n}.js`);
const write = (f, s) => { fs.mkdirSync(path.dirname(at(f)), { recursive: true }); const t = at(f + '.tmp' + process.pid); fs.writeFileSync(t, s); fs.renameSync(t, at(f)); };
let bad = 0; const warn = m => { bad++; console.log('  ! ' + m); };
for (const d of ['src/rules', 'src/city']) for (const f of fs.readdirSync(at(d))) if (/\.js$/.test(f) && !RULES.concat(CITY).includes(d + '/' + f)) warn(`${d}/${f} is not in any load list, so nobody will load it`);

function web() {
  const files = [...RULES, ...CITY, ...VIEW].filter(has); let html;
  if (has('src/view/index.html')) {
    html = fs.readFileSync(at('src/view/index.html'), 'utf8'); const listed = [];
    html = html.replace(/(<script\b[^>]*\bsrc=")([^"]+)(")|(<link\b[^>]*\bhref=")([^"]+)(")/g, (m, a, src, c, d, href, f) => {
      let u = src || href; if (/^https:.*\/three\.min\.js$/.test(u) && has('src/view/three.min.js')) u = 'three.min.js'; /* our own copy, so the page also works offline */ if (/^(https?:)?\/\//.test(u) || /^data:/.test(u)) return m; let p = path.relative(root, path.resolve(at('src/view'), u.replace(/[?#].*/, '')));
      if (!has(p)) { const alt = [p, 'src/' + u, 'src/view/' + u].map(q => q.replace(/[?#].*/, '')).find(has); if (alt) p = alt; else { warn(`index.html wants ${u}, which does not exist (left out)`); return src ? '<script data-missing="' + u + '"' : 'data-missing="' + u + '"'; } }
      listed.push(p); return (a || d) + p.replace(/^src\//, '') + (c || f); });
    for (const f of files) if (!listed.includes(f)) warn(`index.html does not load ${f}`); const pos = f => listed.indexOf(f), order = [...RULES, ...CITY].filter(f => pos(f) >= 0); for (let i = 1; i < order.length; i++) if (pos(order[i]) < pos(order[i - 1])) warn(`index.html loads ${order[i]} before ${order[i - 1]}`);
    for (const f of listed) write('out/web/' + f.replace(/^src\//, ''), fs.readFileSync(at(f)));
  } else { html = `<!doctype html><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Two Strangers</title><style>html,body,canvas{margin:0;width:100%;height:100%;display:block;overflow:hidden}</style><canvas id="c"></canvas>\n${['src/view/three.min.js', ...files].map(f => `<script src="${f.replace(/^src\//, '')}"></script>`).join('\n')}\n<script>Sim.create(77);City.attach(Sim)</script>`; for (const f of ['src/view/three.min.js', ...files]) write('out/web/' + f.replace(/^src\//, ''), fs.readFileSync(at(f))); }
  if (has('src/view/three.min.js')) write('out/web/view/three.min.js', fs.readFileSync(at('src/view/three.min.js')));
  write('out/web/index.html', html); console.log('web: out/web/index.html');
}

function mod() {
  const babel = require('@babel/core'), files = ['tools/poly.js', ...RULES, ...CITY].filter(has); for (const f of ['mod/core/js/pages.js', 'mod/core/js/chests.js']) if (has(f)) files.push(f);
  // each file is turned on its own, so a mistake names the right file. Helpers are repeated, which Rhino does not mind.
  let out = 'var window=this;\n'; const list = ['00-window.js']; write('out/mod/files/00-window.js', out); for (const f of files) { let s = fs.readFileSync(at(f), 'utf8'); try { s = babel.transformSync(s, { filename: at(f), babelrc: false, configFile: false, comments: false, presets: [[require.resolve('@babel/preset-env'), { targets: { ie: 11 }, modules: false }]], sourceType: 'script', compact: false }).code; } catch (e) { warn(`${f} does not go through Babel: ${e.message.split('\n')[0]}`); continue; } const one = `/* ${f} */\n;(function(){${s}\n}).call(this);\n`, nm = String(list.length).padStart(2, '0') + '-' + f.replace(/\.js$/, '').replace(/^src\//, '').replace(/\W+/g, '-') + '.js'; out += one; list.push(nm); write('out/mod/files/' + nm, one); for (const [re, w] of [[/\bnew Proxy\b/, 'Proxy'], [/\bMath\.random\b/, 'Math.random'], [/\bnew Date\b|\bDate\.now\b/, 'Date'], [/\bBigInt\b/, 'BigInt'], [/\bIntl\b/, 'Intl'], [/\(\?<[=!]/, 'regex lookbehind']]) if (re.test(s) && f !== 'tools/poly.js') warn(`${f} may use ${w}`); }
  for (const f of fs.readdirSync(at('out/mod/files'))) if (f !== 'list.txt' && !list.includes(f)) fs.unlinkSync(at('out/mod/files/' + f)); write('out/mod/files/list.txt', list.join('\n') + '\n'); // the same code as separate scripts in load order: Rhino turns to slow interpreting when one script is too big
  write('out/mod/bundle.js', out); console.log(`mod: out/mod/bundle.js ${(out.length / 1024 | 0)} KB, ${files.length} files`);
  if (args.includes('--check')) { // the ES5 file must give the same history and the same blocks as the plain sources
    const vm = require('vm'), ctx = vm.createContext({ console }); vm.runInContext(out, ctx, { filename: 'bundle.js' }); const job = `(function(Sim,City){Sim.create(4242);for(var m=0;m<720;m++)Sim.step();City.attach(Sim);var o=[Sim.save()],h=0;for(var i=0;i<9216;i+=5){var t=City.tile(i),s=City.sig(i)+JSON.stringify(t.blocks)+Array.prototype.join.call(t.ground);for(var k=0;k<s.length;k++)h=(Math.imul(h,31)+s.charCodeAt(k))|0}o.push(h);return o})`;
    const A = vm.runInContext(job, ctx)(vm.runInContext('Sim', ctx), vm.runInContext('City', ctx)), B = vm.runInThisContext(job)(require('../src/rules/sim.js'), require('../src/city/city.js')); if (A[0] !== B[0]) warn('the bundle writes a different history'); if (A[1] !== B[1]) warn('the bundle builds different blocks'); if (A[0] === B[0] && A[1] === B[1]) console.log('mod: same history and same blocks as the sources after 60 years'); }
}
if (all || args.includes('web')) web(); if (all || args.includes('mod')) mod();
if (bad) { console.log(bad + (bad === 1 ? ' warning' : ' warnings')); if (args.includes('--check')) process.exit(1); }
