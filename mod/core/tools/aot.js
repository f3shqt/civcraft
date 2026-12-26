// node mod/core/tools/aot.js OUTDIR : turns every rule and city file named in out/mod/bundle.js into Java, straight from its source.
// The Java stands on twostrangers.core.rt. It covers the JavaScript our sources use (no this, classes, generators or labels) and stops with a clear message at anything else;
// a file it cannot do is left to Rhino. Each class carries the hash of its part of the bundle, and is only used with exactly that text.
'use strict';
const fs = require('fs'), path = require('path'), root = path.join(__dirname, '../../..'), parser = require(path.join(root, 'node_modules/@babel/parser'));
const OUT = process.argv[2] || path.join(root, 'mod/core/src/main/java/twostrangers/core/gen'), BUNDLE = path.join(root, 'out/mod/bundle.js');
const LIMIT = +process.env.AOT_LIMIT || 620; // syntax nodes in one Java method: HotSpot never compiles a method over 8000 bytes of bytecode, so long functions are cut into pieces
const SKIP = { loc: 1, start: 1, end: 1, type: 1, extra: 1, leadingComments: 1, trailingComments: 1, innerComments: 1, comments: 1, errors: 1, tokens: 1 };
const isFn = n => n.type === 'ArrowFunctionExpression' || n.type === 'FunctionExpression' || n.type === 'FunctionDeclaration' || (n.type === 'ObjectMethod');
const kids = (n, f) => { for (const k in n) { if (SKIP[k] || k[0] === '_') continue; const v = n[k]; if (Array.isArray(v)) { for (const x of v) if (x && x.type) f(x, k); } else if (v && v.type) f(v, k); } };
const fail = (n, m) => { throw new Error(`line ${n && n.loc ? n.loc.start.line : '?'}: ${m}`); };
const join = (a, b) => a === null ? b : b === null ? a : a === b ? a : (a === 'I' || a === 'D') && (b === 'I' || b === 'D') ? 'D' : 'O';
const JT = { I: 'int', D: 'double', B: 'boolean' }, jt = t => JT[t] || 'Object', zero = t => t === 'I' ? '0' : t === 'D' ? '0' : t === 'B' ? 'false' : 'Rt.U';
const lit = s => '"' + s.replace(/[\\"]/g, c => '\\' + c).replace(/\n/g, '\\n').replace(/\r/g, '\\r').replace(/\t/g, '\\t').replace(/[\x00-\x1f]/g, c => '\\' + ('00' + c.charCodeAt(0).toString(8)).slice(-3)).replace(/[^\x20-\x7e]/g, c => '\\u' + ('000' + c.charCodeAt(0).toString(16)).slice(-4)) + '"';
const isIndex = s => /^(0|[1-9]\d{0,8})$/.test(s);
// methods with a quick version in Rt: name -> [argument counts, or 'v' for any], what it gives
const M = { __proto__: null, push: ['v', 'O'], pop: [[0], 'O'], shift: [[0], 'O'], unshift: ['v', 'O'], filter: [[1], 'O'], map: [[1], 'O'], forEach: [[1], 'O'], some: [[1], 'B'], every: [[1], 'B'], find: [[1], 'O'], findIndex: [[1], 'D'], reduce: [[2], 'O'], flatMap: [[1], 'O'], indexOf: [[1, 2], 'D'], lastIndexOf: [[1], 'D'], includes: [[1], 'B'], slice: [[0, 1, 2], 'O'], splice: ['v', 'O'], concat: ['v', 'O'], reverse: [[0], 'O'], join: [[0, 1], 'O'], fill: [[1, 2, 3], 'O'], at: [[1, 2, 3], 'O'], sort: [[0, 1], 'O'], get: [[1, 2], 'O'], has: [[1, 2], 'O'], add: [[1], 'O'], set: [[1, 2], 'O'], delete: [[1], 'O'], clear: [[0], 'O'], keys: [[0], 'O'], values: [[0], 'O'], entries: [[0], 'O'], charCodeAt: [[1], 'D'], charAt: [[1], 'O'], split: [[1], 'O'], replace: [[2], 'O'], trim: [[0], 'O'], toLowerCase: [[0], 'O'], toUpperCase: [[0], 'O'], startsWith: [[1], 'O'], endsWith: [[1], 'O'], repeat: [[1], 'O'] };
const MATH = { __proto__: null, floor: 'Math.floor', ceil: 'Math.ceil', abs: 'Math.abs', sqrt: 'Math.sqrt', sin: 'StrictMath.sin', cos: 'StrictMath.cos', tan: 'StrictMath.tan', exp: 'StrictMath.exp', log: 'StrictMath.log', atan2: 'StrictMath.atan2', atan: 'StrictMath.atan', asin: 'StrictMath.asin', acos: 'StrictMath.acos', round: 'Num.round', sign: 'Num.sign', pow: 'Num.pow', hypot: 'Num.hypot', cbrt: 'StrictMath.cbrt' };

function compile(file, source, hash) {
  const cls = 'G_' + file.replace(/\.js$/, '').replace(/^src\//, '').replace(/^mod\/core\/js\//, 'mod_').replace(/\W/g, '_');
  const ast = parser.parse(source, { sourceType: 'script' }).program;
  let uid = 0; const funcs = [], scopes = [], bindings = [], statics = [], out = [];

  // ---------- 1. cut long functions into pieces ----------
  const size = n => { if (n._n !== undefined) return n._n; let s = 1; kids(n, c => { s += isFn(c) ? 3 : size(c); }); return n._n = s; };
  const resize = n => { n._n = undefined; let s = n.type === 'Piece' ? 4 : 1; if (n.type !== 'Piece') kids(n, c => { s += isFn(c) ? 3 : resize(c); }); return n._n = s; };
  const pieces = list => { // list of statements -> the same list with runs of them wrapped up
    let total = 0; for (const s of list) total += size(s); if (total <= LIMIT) return list; const o = []; let run = [], n = 0; const flush = () => { if (run.length && n > 60) o.push({ type: 'Piece', body: run, loc: run[0].loc }); else o.push(...run); run = []; n = 0; };
    for (const s of list) { if (s.type === 'FunctionDeclaration') { o.push(s); continue; } if (n && n + size(s) > LIMIT * .8) flush(); run.push(s); n += size(s); } flush(); return o.length > 60 && o.every(x => x.type === 'Piece') ? pieces(o) : o; };
  function cut(n) { // inner lists first
    kids(n, c => { if (!isFn(c)) cut(c); }); if (n.type === 'BlockStatement' || n.type === 'Program') { n.body = pieces(n.body); resize(n); } else if (n.type === 'SwitchCase') { n.consequent = pieces(n.consequent); resize(n); } else resize(n);
  }
  (function each(n) { kids(n, each); if (isFn(n) && n.body.type === 'BlockStatement' && size(n.body) > LIMIT) cut(n.body); if (n.type === 'Program' && size(n) > LIMIT) cut(n); })(ast);

  // ---------- 2. who declares what, and who looks at it ----------
  const newScope = (parent, func, unit, fnTop) => { const s = { id: ++uid, parent, func, unit, vars: new Map(), framed: false, fns: [], fnTop: !!fnTop, loop: false }; scopes.push(s); return s; };
  const declare = (s, name, kind, unit, node) => { let b = s.vars.get(name); if (b) { if (kind === 'var') return b; fail(node, name + ' is declared twice'); } b = { name, kind, scope: s, unit, func: s.func, writes: [], framed: false, closed: false, t: null, fn: null, refs: 0, id: ++uid }; b.j = name.replace(/[^\w]/g, '_') + '_' + b.id; s.vars.set(name, b); bindings.push(b); return b; };
  const names = (p, f) => { if (!p) return; if (p.type === 'Identifier') f(p); else if (p.type === 'ObjectPattern') p.properties.forEach(q => names(q.type === 'RestElement' ? q.argument : q.value, f)); else if (p.type === 'ArrayPattern') p.elements.forEach(q => names(q, f)); else if (p.type === 'AssignmentPattern') names(p.left, f); else if (p.type === 'RestElement') names(p.argument, f); };
  const newUnit = (parent, func, kind) => ({ id: ++uid, parent, func, kind });
  const main = { id: 0, node: ast, parent: null, name: 'main', params: [], ret: 'O', used: true, sites: [] }; main.unit = newUnit(null, main, 'fn'); main.scope = newScope(null, main, main.unit, true); main.scope.framed = true; main.scope.root = true; funcs.push(main);
  function hoist(list, s, unit) { for (const n of list) { if (n.type === 'Piece') { n._u = n._u || newUnit(unit, s.func, 'piece'); hoist(n.body, s, n._u); } else if (n.type === 'VariableDeclaration') for (const d of n.declarations) names(d.id, p => declare(s, p.name, n.kind, unit, p)); else if (n.type === 'FunctionDeclaration') { const b = declare(s, n.id.name, 'function', s.unit, n); s.fns.push([b, n]); n._bind = b; } } }
  const use = (name, s, unit, func, node, write) => { let q = s; while (q && !q.vars.has(name)) q = q.parent; if (!q) return null; const b = q.vars.get(name); b.refs++; if (b.unit !== unit) b.framed = true; if (b.func !== func) b.closed = true; if (write) b.writes.push(write); return b; };
  function pattern(p, s, u, f, src) { // assignment to a pattern: src = 'O' or an expression for a plain name
    if (!p) return; if (p.type === 'Identifier') { p._b = use(p.name, s, u, f, p, src || 'O'); return; }
    if (p.type === 'MemberExpression') { walk(p, s, u, f); return; }
    if (p.type === 'ObjectPattern') { for (const q of p.properties) { if (q.type === 'RestElement') fail(q, 'rest in an object pattern'); if (q.computed) walk(q.key, s, u, f); pattern(q.value, s, u, f); } return; }
    if (p.type === 'ArrayPattern') { p.elements.forEach(q => pattern(q, s, u, f)); return; }
    if (p.type === 'AssignmentPattern') { walk(p.right, s, u, f); pattern(p.left, s, u, f, src && src !== 'O' ? { both: [src, p.right] } : 'O'); return; }
    if (p.type === 'RestElement') { pattern(p.argument, s, u, f); return; } fail(p, 'pattern ' + p.type);
  }
  function func(n, s, u, f, name, bind) {
    if (n.async || n.generator) fail(n, 'async or generator'); const g = { id: ++uid, node: n, parent: f, outer: s, name: name || 'anonymous', params: [], ret: null, used: !bind, sites: [], bind: bind || null }; g.unit = newUnit(u, g, 'fn'); g.scope = newScope(s, g, g.unit, true); funcs.push(g); n._f = g; if (bind) bind.fn = g;
    if (n.type === 'FunctionExpression' && n.id) declare(g.scope, n.id.name, 'self', g.unit, n).self = g;
    n.params.forEach((p, k) => { const rest = p.type === 'RestElement'; const q = { rest, node: rest ? p.argument : p, j: 'p' + k, t: 'O' }; g.params.push(q); names(q.node, x => declare(g.scope, x.name, 'param', g.unit, x)); });
    if (n.body.type === 'BlockStatement') hoist(n.body.body, g.scope, g.unit);
    g.params.forEach(q => { if (q.node.type === 'Identifier') { q.b = q.node._b = g.scope.vars.get(q.node.name); q.b.param = q; } else { q.t = 'O'; pattern(q.node, g.scope, g.unit, g, q.node.type === 'AssignmentPattern' && q.node.left.type === 'Identifier' ? { param: q } : 'O'); } });
    g.returns = []; if (n.body.type === 'BlockStatement') list(n.body.body, g.scope, g.unit, g); else { walk(n.body, g.scope, g.unit, g); g.returns.push(n.body); } return g;
  }
  function list(L, s, u, f) { for (const n of L) { if (n.type === 'Piece') list(n.body, s, n._u, f); else walk(n, s, u, f); } }
  const block = (n, s, u, f) => { const q = n._s = newScope(s, f, u); hoist(n.body, q, u); list(n.body, q, u, f); };
  function walk(n, s, u, f) {
    n._at = s;
    switch (n.type) {
      case 'Identifier': if (n.name === 'arguments') fail(n, 'arguments'); n._b = use(n.name, s, u, f, n); if (n._b && n._b.self) fail(n, 'a function expression that uses its own name'); if (n._b) (n._b.values = n._b.values || []).push(n); return;
      case 'ThisExpression': case 'ClassDeclaration': case 'ClassExpression': case 'YieldExpression': case 'AwaitExpression': case 'LabeledStatement': case 'OptionalMemberExpression': case 'OptionalCallExpression': case 'BigIntLiteral': case 'TaggedTemplateExpression': case 'WithStatement': case 'Super': case 'MetaProperty': return fail(n, n.type + ' is not covered');
      case 'FunctionDeclaration': func(n, s, u, f, n.id.name, n._bind); return;
      case 'ArrowFunctionExpression': case 'FunctionExpression': func(n, s, u, f, n._name); return;
      case 'BlockStatement': block(n, s, u, f); return;
      case 'VariableDeclaration': for (const d of n.declarations) {
        if (d.id.type === 'Identifier') { const b = d.id._b = use(d.id.name, s, u, f, d.id); b.refs--; if (!d.init) { b.writes.push('O'); continue; } b.decl = d; if (isFn(d.init)) { d.init._name = d.id.name; func(d.init, s, u, f, d.id.name, b); b.writes.push(d.init); } else { walk(d.init, s, u, f); b.writes.push(d.init); } }
        else { walk(d.init, s, u, f); pattern(d.id, s, u, f); } } return;
      case 'ForStatement': { const q = n._s = newScope(s, f, u); q.loop = true; if (n.init) { if (n.init.type === 'VariableDeclaration') { hoist([n.init], q, u); } walk(n.init, q, u, f); } if (n.test) walk(n.test, q, u, f); if (n.update) walk(n.update, q, u, f); body(n, q, u, f); return; }
      case 'ForOfStatement': case 'ForInStatement': { walk(n.right, s, u, f); const q = n._s = newScope(s, f, u); if (n.left.type === 'VariableDeclaration') { hoist([n.left], q, u); pattern(n.left.declarations[0].id, q, u, f, n.type === 'ForInStatement' ? 'S' : 'O'); } else pattern(n.left, q, u, f, n.type === 'ForInStatement' ? 'S' : 'O'); body(n, q, u, f); return; }
      case 'CatchClause': { const q = n._s = newScope(s, f, u); if (n.param) { names(n.param, p => declare(q, p.name, 'let', u, p)); pattern(n.param, q, u, f); } walk(n.body, q, u, f); return; }
      case 'SwitchStatement': { walk(n.discriminant, s, u, f); const q = n._s = newScope(s, f, u); n.cases.forEach(c => hoist(c.consequent, q, u)); n.cases.forEach(c => { if (c.test) walk(c.test, q, u, f); list(c.consequent, q, u, f); }); return; }
      case 'AssignmentExpression': walk(n.right, s, u, f); if (n.left.type === 'Identifier') { if (isFn(n.right)) n.right._f.name = n.left.name; n.left._b = use(n.left.name, s, u, f, n.left, n.operator === '=' ? n.right : { compound: n }); if (n._b0 = n.left._b) { } } else if (n.operator === '=') pattern(n.left, s, u, f); else walk(n.left, s, u, f); return;
      case 'UpdateExpression': if (n.argument.type === 'Identifier') n.argument._b = use(n.argument.name, s, u, f, n.argument, { step: 1 }); else walk(n.argument, s, u, f); return;
      case 'MemberExpression': walk(n.object, s, u, f); if (n.computed) walk(n.property, s, u, f); else if (n.property.type !== 'Identifier') fail(n, 'private name'); return;
      case 'ObjectExpression': for (const p of n.properties) { if (p.type === 'SpreadElement') walk(p.argument, s, u, f); else { if (p.computed) walk(p.key, s, u, f); const nm = p.computed ? 'computed' : p.key.name || String(p.key.value); if (p.type === 'ObjectMethod') func(p, s, u, f, nm); else { if (isFn(p.value)) p.value._name = nm; walk(p.value, s, u, f); } } } return;
      case 'CallExpression': case 'NewExpression': { const c = n.callee; if (c.type === 'Identifier' && n.type === 'CallExpression') { if (c.name === 'arguments') fail(c, 'arguments'); c._b = use(c.name, s, u, f, c); if (c._b) (c._b.calls = c._b.calls || []).push(n); } else walk(c, s, u, f); n.arguments.forEach(a => walk(a.type === 'SpreadElement' ? a.argument : a, s, u, f)); return; }
      case 'ReturnStatement': if (n.argument) walk(n.argument, s, u, f); (f.returns = f.returns || []).push(n.argument || 'O'); return;
      default: kids(n, c => walk(c, s, u, f));
    }
  }
  const body = (n, s, u, f) => walk(n.body, s, u, f);
  hoist(ast.body, main.scope, main.unit); list(ast.body, main.scope, main.unit, main);
  for (const b of bindings) if (b.framed) b.scope.framed = true;

  // which names always mean one known function, called on the spot
  const ends = n => { if (!n) return false; switch (n.type) { case 'ReturnStatement': case 'ThrowStatement': return true; case 'BlockStatement': case 'Piece': return n.body.some(ends); case 'IfStatement': return ends(n.consequent) && ends(n.alternate); case 'TryStatement': return n.finalizer && ends(n.finalizer) || ends(n.block) && (!n.handler || ends(n.handler.body)); default: return false; } };
  const direct = n => { const b = n.type === 'CallExpression' && n.callee.type === 'Identifier' && n.callee._b, g = b && b.fn; if (!g || g.fixed === false) return null; if (n.arguments.some(a => a.type === 'SpreadElement')) return null; const last = g.params[g.params.length - 1]; return n.arguments.length <= g.params.length || last && last.rest ? g : null; };
  for (const b of bindings) if (b.fn) { const g = b.fn; if (b.writes.length > (b.kind === 'function' ? 0 : 1)) { g.fixed = false; g.used = true; } if (b.values) g.used = true; for (const c of b.calls || []) { const d = direct(c); if (d) g.sites.push(c); else g.used = true; } }

  // ---------- 3. which variables only ever hold numbers ----------
  const bt = b => b.fn && b.fn.fixed !== false ? 'O' : b.t;
  const wide = t => t === null ? null : t;
  function ty(n) {
    switch (n.type) {
      case 'NumericLiteral': return Number.isInteger(n.value) && Math.abs(n.value) < 2 ** 31 ? 'I' : 'D';
      case 'StringLiteral': case 'TemplateLiteral': return 'S'; case 'BooleanLiteral': return 'B';
      case 'Identifier': return n._b ? bt(n._b) : n.name === 'NaN' || n.name === 'Infinity' ? 'D' : 'O';
      case 'ParenthesizedExpression': return ty(n.expression);
      case 'UnaryExpression': switch (n.operator) { case '-': return n.argument.type === 'NumericLiteral' && n.argument.value !== 0 && ty(n.argument) === 'I' ? 'I' : 'D'; case '+': return 'D'; case '!': case 'delete': return 'B'; case '~': return 'I'; case 'typeof': return 'S'; default: return 'O'; }
      case 'BinaryExpression': { const o = n.operator; if (o === '+') { const a = ty(n.left), b = ty(n.right); if (a === 'S' || b === 'S') return 'S'; if (a === null || b === null) return null; return (a === 'I' || a === 'D') && (b === 'I' || b === 'D') ? 'D' : 'O'; } if (o === '-' || o === '*' || o === '/' || o === '%' || o === '**' || o === '>>>') return 'D'; if (o === '|' || o === '&' || o === '^' || o === '<<' || o === '>>') return 'I'; return 'B'; }
      case 'LogicalExpression': return join(ty(n.left), ty(n.right)); case 'ConditionalExpression': return join(ty(n.consequent), ty(n.alternate));
      case 'SequenceExpression': return ty(n.expressions[n.expressions.length - 1]);
      case 'AssignmentExpression': if (n.left.type === 'Identifier' && n.left._b) return bt(n.left._b); return n.left.type === 'MemberExpression' ? assignTy(n) : 'O';
      case 'UpdateExpression': return n.argument.type === 'Identifier' && n.argument._b && bt(n.argument._b) === 'I' ? 'I' : 'D';
      case 'CallExpression': return callTy(n); default: return 'O';
    }
  }
  const binTy = n => ty({ type: 'BinaryExpression', operator: n.operator.slice(0, -1), left: n.left, right: n.right });
  const number = t => t === 'I' || t === 'D';
  const assignTy = n => { if (!n.left.computed) return 'O'; const t = n.operator === '=' ? ty(n.right) : binTy(n); return t === null ? null : number(t) ? 'D' : 'O'; };
  const globalName = c => c.type === 'MemberExpression' && !c.computed && c.object.type === 'Identifier' && !c.object._b ? c.object.name : null;
  function callTy(n) {
    const c = n.callee, g = direct(n), spread = n.arguments.some(a => a.type === 'SpreadElement'); if (g) return g.ret;
    if (c.type === 'Identifier' && !c._b) return c.name === 'String' && n.arguments.length === 1 ? 'S' : c.name === 'Number' && n.arguments.length === 1 ? 'D' : c.name === 'Boolean' && n.arguments.length === 1 || c.name === 'isNaN' ? 'B' : 'O';
    if (c.type === 'MemberExpression' && !c.computed) { const G = globalName(c), m = c.property.name; if (G === 'Math') { if (m === 'imul' || m === 'clz32') return 'I'; if (MATH[m] || m === 'min' || m === 'max') return 'D'; return 'O'; } if (G === 'Array' && m === 'isArray' || G === 'Number' && (m === 'isInteger' || m === 'isFinite') && !spread) return 'B'; if (!G || !/^(Object|JSON|Date|Number|String|Array)$/.test(G)) { const q = M[m]; if (q && !spread && (q[0] === 'v' || q[0].includes(n.arguments.length))) return q[1]; } }
    return 'O';
  }
  for (let again = true, k = 0; again && k < 60; k++) { again = false;
    const up = (o, k, t) => { const j = join(o[k], t); if (j !== o[k]) { o[k] = j; again = true; } };
    const wt = w => w === 'O' || w === 'S' ? w : w.step ? undefined : w.param ? 'O' : w.both ? 'O' : w.compound ? binTy(w.compound) : ty(w);
    for (const g of funcs) if (!g.used) g.params.forEach((p, i) => { if (!p.b || p.rest) { p.t = 'O'; return; } if (p.t === 'O' && !p.on) { p.t = null; p.on = 1; } for (const c of g.sites) up(p, 't', c.arguments[i] ? ty(c.arguments[i]) : 'O'); });
    for (const b of bindings) { if (b.fn && b.fn.fixed !== false) continue; if (b.param) up(b, 't', b.param.t); else if (b.kind === 'param' && !b.writes.length) up(b, 't', 'O'); for (const w of b.writes) { const t = wt(w); if (t === undefined) { if (b.t !== null && b.t !== 'I') up(b, 't', b.t === 'D' ? 'D' : 'O'); } else up(b, 't', t); } if (b.t === 'B' && b.writes.some(w => w.step)) up(b, 't', 'O'); if (b.t === 'S' && b.writes.some(w => w.step)) up(b, 't', 'O'); }
    for (const g of funcs) if (g !== main) { for (const r of g.returns || []) up(g, 'ret', r === 'O' ? 'O' : ty(r)); if (g.node.body.type === 'BlockStatement' && !ends(g.node.body)) up(g, 'ret', 'O'); }
  }
  for (const b of bindings) if (b.t === null) b.t = 'O'; for (const g of funcs) { if (g.ret === null) g.ret = 'O'; for (const p of g.params) if (p.t === null) p.t = 'O'; }

  // ---------- 4. Java ----------
  const frameOf = s => { while (!s.framed) s = s.parent; return s; }, frameClass = s => 'S' + s.id, upFrame = s => s.root ? null : frameOf(s.parent);
  let X = null; // the method being written: { unit, func, env, pro: Map, temps: [], lines, loops, switches }
  const reach = s => { // Java for the frame of scope s, from here
    if (s.unit === X.unit) return 's' + s.id; if (X.env === s) return 'e'; const have = X.pro.get(s.id); if (have) return 'u' + s.id; let p = 'e', q = X.env; while (q && q !== s) { p += '.up'; q = upFrame(q); } if (!q) throw new Error('no way to scope ' + s.id); X.pro.set(s.id, `final ${frameClass(s)} u${s.id} = ${p};`); return 'u' + s.id; };
  const ref = b => b.framed ? reach(b.scope) + '.' + b.j : b.j;
  const temp = t => { const v = 't' + (++uid); X.temps.push(`${jt(t)} ${v} = ${zero(t)};`); return v; };
  const conv = (r, t) => { const [c, f] = r; if (t === f) return c; if (t === 'O') return number(f) || f === 'B' ? `Rt.box(${c})` : c; if (t === 'S') return c; if (t === 'D') return f === 'I' ? `(double) (${c})` : f === 'B' ? `(${c} ? 1.0 : 0.0)` : `Rt.n(${c})`; if (t === 'B') return f === 'I' ? `((${c}) != 0)` : `Rt.truthy(${c})`; if (t === 'I' && f === 'O') return `Rt.i32(${c})`; throw new Error('cannot turn ' + f + ' into ' + t); };
  const O = n => conv(gen(n), 'O'), as = (n, t) => t === 'D' ? num(n) : t === 'B' ? (ty(n) === 'B' ? gen(n)[0] : cond(n)) : t === 'I' ? gen(n)[0] : O(n);
  function num(n) {
    const t = ty(n); if (n.type === 'NumericLiteral') return dbl(n.value); if (n.type === 'ParenthesizedExpression') return num(n.expression);
    if (t === 'O') { if (n.type === 'MemberExpression') { if (!n.computed && n.property.name === 'length') return `rt.nlen(${O(n.object)})`; if (n.computed && ty(n.property) !== 'S') return `rt.nat(${O(n.object)}, ${gen(n.property)[0]})`; }
      if (n.type === 'LogicalExpression' && n.operator === '||' && number(ty(n.right)) && plain(n.right)) return `Rt.nOr(${O(n.left)}, ${num(n.right)})`; if (n.type === 'ConditionalExpression') return `(${cond(n.test)} ? ${num(n.consequent)} : ${num(n.alternate)})`; }
    return conv(gen(n), 'D');
  }
  const dbl = v => Number.isInteger(v) && Math.abs(v) < 2 ** 53 ? v + '.0' : String(v).replace(/e\+?/, 'E'), plain = n => n.type === 'NumericLiteral' || n.type === 'Identifier' && n._b;
  function int(n) { const t = ty(n); if (n.type === 'ParenthesizedExpression') return int(n.expression); if (t === 'I') return gen(n)[0]; if (n.type === 'BinaryExpression' && n.operator === '>>>') return `(${int(n.left)} >>> ${int(n.right)})`; return `Rt.i32(${num(n)})`; }
  function cond(n) {
    const t = ty(n); switch (n.type) { case 'ParenthesizedExpression': return cond(n.expression); case 'UnaryExpression': if (n.operator === '!') return `!(${cond(n.argument)})`; break; case 'LogicalExpression': if (n.operator !== '??') return `(${cond(n.left)} ${n.operator} ${cond(n.right)})`; break; case 'ConditionalExpression': return `(${cond(n.test)} ? ${cond(n.consequent)} : ${cond(n.alternate)})`; case 'NumericLiteral': return n.value ? 'Rt.yes' : '!Rt.yes'; case 'BooleanLiteral': return n.value ? 'Rt.yes' : '!Rt.yes'; }
    return conv(gen(n), 'B');
  }
  const seq = L => L.reduce((a, b) => [`Rt.last(${conv(a, 'O')}, ${b[0]})`, b[1]]);
  const store = (b, r) => { if (!b) throw new Error('assignment to an unknown name'); return [`(${ref(b)} = ${conv(r, bt(b))})`, bt(b)]; };
  function write(p, r, node) { // expression that puts r into a target
    if (p.type === 'Identifier') { if (!p._b) return [`rt.set(rt.scope, ${lit(p.name)}, ${conv(r, 'O')})`, 'O']; return store(p._b, r); } if (p.type === 'MemberExpression') return setMember(p, r);
    if (p.type === 'AssignmentPattern') { const t = temp('O'); return write(p.left, [`((${t} = ${conv(r, 'O')}) == Rt.U ? ${O(p.right)} : ${t})`, 'O']); }
    const t = temp('O'), L = [[`(${t} = ${conv(r, 'O')})`, 'O']];
    if (p.type === 'ArrayPattern') { const v = temp('O'); L[0] = [`(${t} = rt.row(${conv(r, 'O')}))`, 'O']; p.elements.forEach((q, i) => { if (!q) return; if (q.type === 'RestElement') L.push(write(q.argument, [`rt.m_slice(${t}, Rt.box(${i}))`, 'O'])); else L.push(write(q, [`rt.at(${t}, ${i})`, 'O'])); }); }
    else if (p.type === 'ObjectPattern') p.properties.forEach(q => { const k = q.key; L.push(write(q.value, q.computed ? [`rt.at(${t}, ${gen(k)[0]})`, 'O'] : getName(t, k.name || String(k.value)))); }); else fail(p, 'pattern ' + p.type);
    L.push([t, 'O']); return seq(L);
  }
  const getName = (o, k) => isIndex(k) ? [`rt.at(${o}, ${k})`, 'O'] : k === 'length' ? [`rt.len(${o})`, 'O'] : [`rt.get(${o}, ${lit(k)})`, 'O'];
  const key = p => p.computed ? p.property.type === 'StringLiteral' && !isIndex(p.property.value) ? p.property.value : null : p.property.name;
  function setMember(p, r) { const k = key(p), o = O(p.object); if (k !== null) return [`rt.set(${o}, ${lit(k)}, ${conv(r, 'O')})`, 'O']; const i = gen(p.property)[0]; return number(r[1]) ? [`rt.nput(${o}, ${i}, ${conv(r, 'D')})`, 'D'] : [`rt.put(${o}, ${i}, ${conv(r, 'O')})`, 'O']; }
  const args = L => L.map(a => O(a)).join(', '), hasSpread = L => L.some(a => a.type === 'SpreadElement');
  const array = L => { if (!hasSpread(L)) return `Rt.arr(${L.map(a => a ? O(a) : 'org.mozilla.javascript.Scriptable.NOT_FOUND').join(', ')})`; let c = 'Rt.arr()', at = 0; const f = L.findIndex(a => a.type === 'SpreadElement'); if (f > 0) c = `new Arr(Rt.many(${args(L.slice(0, f))}), ${f})`; for (at = Math.max(0, f); at < L.length; at++) c = L[at].type === 'SpreadElement' ? `rt.more(${c}, ${O(L[at].argument)})` : `rt.plus(${c}, ${O(L[at])})`; return c; };
  function binary(o, a, b, na, nb) { // a, b: [java, type] ; na, nb: nodes when there are any
    const N = (r, n) => n ? num(n) : conv(r, 'D'), I = (r, n) => n ? int(n) : `Rt.i32(${conv(r, 'D')})`;
    switch (o) {
      case '+': if (a[1] === 'S' || b[1] === 'S') return [`Rt.cat(${text(a)}, ${text(b)})`, 'S']; if (number(a[1]) && number(b[1])) return [`(${conv(a, 'D')} + ${conv(b, 'D')})`, 'D']; return [`Rt.add(${conv(a, 'O')}, ${conv(b, 'O')})`, 'O'];
      case '-': case '*': case '/': case '%': return [`(${N(a, na)} ${o} ${N(b, nb)})`, 'D']; case '**': return [`Num.pow(${N(a, na)}, ${N(b, nb)})`, 'D'];
      case '|': case '&': case '^': case '<<': case '>>': return [`(${I(a, na)} ${o} ${I(b, nb)})`, 'I']; case '>>>': return [`Rt.u32(${I(a, na)} >>> ${I(b, nb)})`, 'D'];
      case '<': case '>': case '<=': case '>=': if (number(a[1]) || number(b[1]) || a[1] === 'B' || b[1] === 'B') return [`(${N(a, na)} ${o} ${N(b, nb)})`, 'B']; return [`Rt.${{ '<': 'lt', '>': 'gt', '<=': 'le', '>=': 'ge' }[o]}(${a[0]}, ${b[0]})`, 'B'];
      case 'in': return [`rt.in(${conv(a, 'O')}, ${conv(b, 'O')})`, 'B'];
      case '===': case '!==': case '==': case '!=': { const no = o[0] === '!' ? '!' : '', loose = o.length === 2; if (na && nb) { const nul = n => n.type === 'NullLiteral', und = n => n.type === 'Identifier' && !n._b && n.name === 'undefined' || n.type === 'UnaryExpression' && n.operator === 'void'; let s = nul(nb) || und(nb) ? nb : nul(na) || und(na) ? na : null; if (s) { const other = conv(s === nb ? a : b, 'O'); return [loose ? `${no}Rt.none(${other})` : `(${other} ${no ? '!=' : '=='} ${nul(s) ? 'null' : 'Rt.U'})`, 'B']; } if (nb.type === 'StringLiteral' && !loose) return [`${no}Rt.is(${conv(a, 'O')}, ${b[0]})`, 'B']; if (na.type === 'StringLiteral' && !loose) return [`${no}Rt.is(${conv(b, 'O')}, ${a[0]})`, 'B']; }
        if (number(a[1]) && number(b[1]) || a[1] === 'B' && b[1] === 'B') return [`(${a[0]} ${no ? '!=' : '=='} ${b[0]})`, 'B']; if (loose) return [`${no}Rt.loose(${conv(a, 'O')}, ${conv(b, 'O')})`, 'B']; if ((number(a[1]) || a[1] === 'B') && (number(b[1]) || b[1] === 'B')) return [`${no}Rt.same(${conv(a, 'O')}, ${conv(b, 'O')})`, 'B']; return [`${no}Rt.same(${a[0]}, ${b[0]})`, 'B']; }
    } throw new Error('operator ' + o);
  }
  const text = r => r[1] === 'I' ? `Rt.str((double) (${r[0]}))` : r[1] === 'D' || r[1] === 'B' ? `Rt.str(${r[0]})` : r[0];
  function fnValue(g) { // the function itself, as a thing to hand round
    const env = frameOf(g.outer), a = ['a', 'b', 'c'], P = g.params.map((p, k) => p.rest ? `Rt.rest(${k}, n, a, b, c, r)` : k < 3 ? a[k] : `Rt.arg(r, ${k})`), call = `${g.jname}(${['(' + frameClass(env) + ') f', ...P].join(', ')})`;
    return `new Fn(${reach(env)}, ${lit(g.name)}, ${g.params.findIndex(p => p.rest || p.node.type === 'AssignmentPattern') < 0 ? g.params.length : g.params.findIndex(p => p.rest || p.node.type === 'AssignmentPattern')}, (f, n, a, b, c, r) -> ${number(g.ret) || g.ret === 'B' ? `Rt.box(${call})` : call})`;
  }
  const RX = new Map();
  function gen(n) { // -> [Java expression, type]
    const t = ty(n);
    switch (n.type) {
      case 'NumericLiteral': return t === 'I' ? [String(n.value), 'I'] : [dbl(n.value), 'D']; case 'StringLiteral': return [lit(n.value), 'S']; case 'BooleanLiteral': return [String(n.value), 'B']; case 'NullLiteral': return ['(Object) null', 'O']; case 'ParenthesizedExpression': return gen(n.expression);
      case 'RegExpLiteral': { if (/[gy]/.test(n.flags)) return [`rt.regex(${lit(n.pattern)}, ${lit(n.flags)})`, 'O']; const k = n.flags + '/' + n.pattern; if (!RX.has(k)) { RX.set(k, 'R' + RX.size); statics.push(`static final int R${RX.size - 1} = Rt.slot();`); } return [`rt.pattern(${RX.get(k)}, ${lit(n.pattern)}, ${lit(n.flags)})`, 'O']; }
      case 'TemplateLiteral': { const L = []; n.quasis.forEach((q, i) => { if (q.value.cooked) L.push(lit(q.value.cooked)); if (n.expressions[i]) L.push(text(gen(n.expressions[i]))); }); return [L.length === 0 ? '""' : L.length === 1 ? `Rt.str(${L[0]})` : `Rt.cat(${L.join(', ')})`, 'S']; }
      case 'Identifier': { const b = n._b; if (!b) return n.name === 'undefined' ? ['Rt.U', 'O'] : n.name === 'NaN' ? ['Double.NaN', 'D'] : n.name === 'Infinity' ? ['Double.POSITIVE_INFINITY', 'D'] : [`rt.glob(${lit(n.name)})`, 'O']; return [ref(b), bt(b)]; }
      case 'ArrowFunctionExpression': case 'FunctionExpression': return [fnValue(n._f), 'O'];
      case 'UnaryExpression': switch (n.operator) { case '-': return n.argument.type === 'NumericLiteral' ? t === 'I' ? [`(-${n.argument.value})`, 'I'] : [`(-${dbl(n.argument.value)})`, 'D'] : [`(-${num(n.argument)})`, 'D']; case '+': return [num(n.argument), 'D']; case '!': return [`!(${cond(n.argument)})`, 'B']; case '~': return [`(~${int(n.argument)})`, 'I']; case 'void': return [`Rt.last(${O(n.argument)}, Rt.U)`, 'O'];
        case 'typeof': return n.argument.type === 'Identifier' && !n.argument._b && n.argument.name !== 'undefined' ? [`rt.typeofGlob(${lit(n.argument.name)})`, 'S'] : [`Rt.typeof(${O(n.argument)})`, 'S']; case 'delete': { const m = n.argument; if (m.type !== 'MemberExpression') fail(n, 'delete of a name'); return [`rt.del(${O(m.object)}, ${m.computed ? O(m.property) : lit(m.property.name)})`, 'B']; } } fail(n, n.operator); break;
      case 'BinaryExpression': { if (n.operator === '+' && t === 'S') { const L = []; let q = n; for (; q.type === 'BinaryExpression' && q.operator === '+' && ty(q) === 'S' && (ty(q.left) === 'S'); q = q.left) L.unshift(text(gen(q.right))); if (q.type === 'BinaryExpression' && q.operator === '+' && ty(q) === 'S') L.unshift(text(gen(q.left)), text(gen(q.right))); else L.unshift(text(gen(q))); return [`Rt.cat(${L.join(', ')})`, 'S']; }
        if (/^([-*/%|&^]|\*\*|<<|>>>?)$/.test(n.operator)) return binary(n.operator, [null, 'O'], [null, 'O'], n.left, n.right); const a = ty(n.left), b = ty(n.right); if (/^[<>]=?$/.test(n.operator) && (number(a) || number(b) || a === 'B' || b === 'B')) return binary(n.operator, [null, a], [null, b], n.left, n.right); return binary(n.operator, gen(n.left), gen(n.right), n.left, n.right); }
      case 'LogicalExpression': { const o = n.operator; if (t === 'B' && o !== '??') return [`(${cond(n.left)} ${o} ${cond(n.right)})`, 'B']; const a = gen(n.left), v = temp(a[1]), put = `(${v} = ${a[0]})`, test = o === '??' ? `!Rt.none(${conv([put, a[1]], 'O')})` : conv([put, a[1]], 'B'), L = conv([v, a[1]], t), R = as(n.right, t); return o === '&&' ? [`(${test} ? ${R} : ${L})`, t] : [`(${test} ? ${L} : ${R})`, t]; }
      case 'ConditionalExpression': return [`(${cond(n.test)} ? ${as(n.consequent, t)} : ${as(n.alternate, t)})`, t];
      case 'SequenceExpression': return seq(n.expressions.map(gen));
      case 'ArrayExpression': return [array(n.elements), 'O']; case 'ObjectExpression': return [object(n), 'O'];
      case 'MemberExpression': { const G = globalName(n); if (G === 'Math' && n.property.name === 'PI') return ['Rt.box(Math.PI)', 'O']; const k = key(n); if (k !== null) return getName(O(n.object), k); return [`rt.at(${O(n.object)}, ${gen(n.property)[0]})`, 'O']; }
      case 'AssignmentExpression': {
        const L = n.left, o = n.operator; if (o === '=') { if (L.type === 'Identifier' && L._b) return [`(${ref(L._b)} = ${as(n.right, bt(L._b))})`, bt(L._b)]; const r = gen(n.right); return write(L, r); } if (/^(\|\||&&|\?\?)=$/.test(o)) fail(n, o); const op = o.slice(0, -1);
        if (L.type === 'Identifier') { if (!L._b) fail(n, 'assignment to a global'); return store(L._b, binary(op, gen(L), gen(n.right), L, n.right)); }
        const u = temp('O'), k = key(L), num1 = /^([-*/%|&^]|\*\*|<<|>>>?)$/.test(op); if (k !== null) { const obj = `(${u} = ${O(L.object)})`; return [`rt.set(${obj}, ${lit(k)}, ${conv(binary(op, getName(u, k), gen(n.right), null, null), 'O')})`, 'O']; }
        const kt = ty(L.property), i = temp(kt === 'S' ? 'O' : kt), obj = `(${u} = ${O(L.object)})`, ix = `(${i} = ${gen(L.property)[0]})`, v = binary(op, num1 ? [`rt.nat(${u}, ${i})`, 'D'] : [`rt.at(${u}, ${i})`, 'O'], gen(n.right), null, null); return number(v[1]) ? [`rt.nput(${obj}, ${ix}, ${conv(v, 'D')})`, 'D'] : [`rt.put(${obj}, ${ix}, ${conv(v, 'O')})`, 'O']; }
      case 'UpdateExpression': { const a = n.argument, d = n.operator === '++' ? '+' : '-'; if (a.type === 'Identifier') { if (!a._b) fail(n, 'a global'); const b = a._b, q = bt(b), v = ref(b); if (number(q)) return [n.prefix ? `(${n.operator}${v})` : `(${v}${n.operator})`, q]; const w = temp('D'); return n.prefix ? [`Rt.n(${v} = Rt.box(Rt.n(${v}) ${d} 1))`, 'D'] : [`Rt.last(${v} = Rt.box((${w} = Rt.n(${v})) ${d} 1), ${w})`, 'D']; }
        const u = temp('O'), w = temp('D'), k = key(a); let c; if (k !== null) c = `rt.set(${u} = ${O(a.object)}, ${lit(k)}, Rt.box((${w} = Rt.n(${getName(u, k)[0]})) ${d} 1))`; else { const kt = ty(a.property), i = temp(kt === 'S' ? 'O' : kt); c = `Rt.box(rt.nput(${u} = ${O(a.object)}, ${i} = ${gen(a.property)[0]}, (${w} = rt.nat(${u}, ${i})) ${d} 1))`; } return [n.prefix ? `(Rt.last(${c}, ${w}) ${d} 1)` : `Rt.last(${c}, ${w})`, 'D']; }
      case 'NewExpression': { if (n.callee.type !== 'Identifier' || n.callee._b) fail(n, 'new of something that is not built in'); return [`rt.make(${lit(n.callee.name)}${n.arguments.length ? hasSpread(n.arguments) ? `, Rt.args(${array(n.arguments)})` : ', ' + args(n.arguments) : ''})`, 'O']; }
      case 'CallExpression': return call(n);
    } fail(n, n.type + ' is not covered');
  }
  function object(n) {
    const P = n.properties, nm = p => p.key.type === 'Identifier' ? p.key.name : String(p.key.value), val = p => p.type === 'ObjectMethod' ? fnValue(p._f) : O(p.value); if (!P.length) return 'Rt.ob()';
    let k = 0; const seen = new Set(); while (k < P.length && k < 60 && P[k].type !== 'SpreadElement' && !P[k].computed && P[k].kind !== 'get' && P[k].kind !== 'set' && !isIndex(nm(P[k])) && !seen.has(nm(P[k]))) seen.add(nm(P[k++]));
    let c = 'Rt.ob()'; if (k) { const names = P.slice(0, k).map(nm), id = 'H' + (++uid), same = object.shapes.get(names.join()); if (!same) { object.shapes.set(names.join(), id); statics.push(`static final Shape ${id} = Rt.shape(${names.map(lit).join(', ')});`); } c = `Rt.ob(${same || id}, ${P.slice(0, k).map(val).join(', ')})`; }
    for (; k < P.length; k++) { const p = P[k]; if (p.type === 'SpreadElement') c = `rt.spread(${c}, ${O(p.argument)})`; else if (p.kind === 'get' || p.kind === 'set') c = `rt.trap(${c}, ${lit(nm(p))}, ${p.kind === 'get' ? fnValue(p._f) + ', null' : 'null, ' + fnValue(p._f)})`; else c = `rt.plus(${c}, ${p.computed ? O(p.key) : lit(nm(p))}, ${val(p)})`; } return c;
  } object.shapes = new Map();
  function call(n) {
    const c = n.callee, A = n.arguments, sp = hasSpread(A), g = direct(n);
    if (g) { const env = frameOf(g.outer), P = [reach(env)]; g.params.forEach((p, k) => { if (p.rest) P.push(`Rt.arr(${args(A.slice(k))})`); else P.push(A[k] ? as(A[k], p.t) : 'Rt.U'); }); return [`${g.jname}(${P.join(', ')})`, g.ret]; }
    const few = L => L.length ? ', ' + args(L) : '';
    if (c.type === 'Identifier') {
      if (!c._b && !sp) { if (c.name === 'String' && A.length === 1) return [text([O(A[0]), 'O']).replace(/^/, 'Rt.str(') + ')', 'S']; if (c.name === 'Number' && A.length === 1) return [num(A[0]), 'D']; if (c.name === 'Boolean' && A.length === 1) return [cond(A[0]), 'B']; if (c.name === 'isNaN') return [`Double.isNaN(${num(A[0])})`, 'B']; }
      const f = O(c); return [sp ? `rt.callN(${f}, Rt.args(${array(A)}))` : A.length > 3 ? `rt.callN(${f}, Rt.many(${args(A)}))` : `rt.call(${f}${few(A)})`, 'O']; }
    if (c.type === 'MemberExpression') {
      const G = globalName(c), m = key(c);
      if (G === 'Math') { if (m === 'imul') return [`(${int(A[0])} * ${int(A[1])})`, 'I']; if (m === 'clz32') return [`Integer.numberOfLeadingZeros(${int(A[0])})`, 'I']; if (m === 'min' || m === 'max') return [sp ? `Num.${m}(rt.numbers(${array(A)}))` : A.length === 2 ? `Math.${m}(${num(A[0])}, ${num(A[1])})` : `Num.${m}(${A.map(num).join(', ')})`, 'D']; if (MATH[m]) { if (sp) { if (m !== 'hypot') fail(n, 'spread in Math.' + m); return [`Num.hypot(rt.numbers(${array(A)}))`, 'D']; } if (A.length < 1) fail(n, 'Math.' + m + ' of nothing'); return [`${MATH[m]}(${A.map(num).join(', ')})`, 'D']; } fail(n, 'Math.' + m); }
      if (!sp && G === 'Object' && /^(keys|values|entries|assign|fromEntries)$/.test(m)) return [`rt.${m}(${args(A)})`, 'O']; if (G === 'Array' && m === 'isArray') return [`Rt.isArray(${O(A[0])})`, 'B']; if (!sp && G === 'Array' && m === 'from') return [`rt.from(${args(A)})`, 'O']; if (G === 'JSON' && A.length === 1 && !sp) return [`rt.${m}(${args(A)})`, 'O']; if (!sp && G === 'Number' && (m === 'isInteger' || m === 'isFinite')) return [`Rt.${m}(${O(A[0])})`, 'B'];
      const o = O(c.object), q = m !== null && M[m]; if (m === null) return [`rt.callE(${o}, ${O(c.property)}, ${sp ? `Rt.args(${array(A)})` : A.length ? `Rt.many(${args(A)})` : 'new Object[0]'})`, 'O'];
      if (q && q[0] === 'v' && !(G && /^(Object|JSON|Date|Number|String|Array)$/.test(G))) return [`rt.m_${m}(${o}${sp ? `, Rt.args(${array(A)})` : few(A)})`, q[1]]; if (q && !sp && q[0].includes(A.length) && !(G && /^(Object|JSON|Date|Number|String|Array)$/.test(G))) return [`rt.m_${m}(${o}${few(A)})`, q[1]];
      return [sp ? `rt.callMN(${o}, ${lit(m)}, Rt.args(${array(A)}))` : A.length > 3 ? `rt.callMN(${o}, ${lit(m)}, Rt.many(${args(A)}))` : `rt.callM(${o}, ${lit(m)}${few(A)})`, 'O'];
    }
    const f = O(c); return [sp ? `rt.callN(${f}, Rt.args(${array(A)}))` : A.length > 3 ? `rt.callN(${f}, Rt.many(${args(A)}))` : `rt.call(${f}${few(A)})`, 'O'];
  }

  // statements
  let ind = 2; const put = s => X.lines.push('\t'.repeat(ind) + s);
  const jends = n => { if (!n) return false; switch (n.type) { case 'ReturnStatement': case 'ThrowStatement': case 'BreakStatement': case 'ContinueStatement': return true; case 'BlockStatement': return n.body.some(jends); case 'IfStatement': return jends(n.consequent) && jends(n.alternate); case 'TryStatement': return n.finalizer && jends(n.finalizer) || jends(n.block) && (!n.handler || jends(n.handler.body)); default: return false; } };
  function openScope(s) { if (s.framed && !s.root) put(`${frameClass(s)} s${s.id} = new ${frameClass(s)}(${reach(upFrame(s))});`); for (const [b, n] of s.fns) if (b.fn.used && (b.refs || b.values)) { if (b.framed) put(`${ref(b)} = ${fnValue(b.fn)};`); else put(`Object ${b.j} = ${fnValue(b.fn)};`); } }
  const declLocal = p => names(p, q => { const b = q._b; if (!b.framed) put(`${jt(bt(b))} ${b.j} = ${zero(bt(b))};`); });
  function stmts(L) { for (const n of L) { stmt(n); if (jends(n)) return; } }
  const inBlock = f => { ind++; f(); ind--; };
  function expr(e) { // a statement that is an expression
    if (e.type === 'SequenceExpression') { e.expressions.forEach(expr); return; } if (e.type === 'LogicalExpression' && e.operator !== '??') { put(`if (${e.operator === '&&' ? cond(e.left) : `!(${cond(e.left)})`}) {`); inBlock(() => expr(e.right)); put('}'); return; } if (e.type === 'ConditionalExpression') { put(`if (${cond(e.test)}) {`); inBlock(() => expr(e.consequent)); put('} else {'); inBlock(() => expr(e.alternate)); put('}'); return; }
    if (e.type === 'AssignmentExpression' && e.operator === '=' && e.left.type === 'Identifier' && e.left._b) { put(`${ref(e.left._b)} = ${as(e.right, bt(e.left._b))};`); return; } put(`Rt.drop(${gen(e)[0]});`); }
  const leave = kind => { if (kind === 'NEXT') { if (X.loops > 0) return 'continue;'; } else if (X.loops + X.switches > 0) return 'break;'; return `return Rt.${kind};`; };
  function stmt(n) {
    switch (n.type) {
      case 'EmptyStatement': case 'FunctionDeclaration': return; case 'ExpressionStatement': expr(n.expression); return;
      case 'Piece': { const u = n._u, env = frameOf(n._scope || X.scope), has = { ret: false, brk: false, nxt: false }; (function look(q, loop, sw) { if (isFn(q)) return; if (q.type === 'ReturnStatement') has.ret = true; if (q.type === 'BreakStatement' && !loop && !sw) has.brk = true; if (q.type === 'ContinueStatement' && !loop) has.nxt = true; const l = /^(For|While|DoWhile)/.test(q.type); kids(q, c => look(c, loop || l, sw || q.type === 'SwitchStatement')); })({ type: 'Piece', body: n.body }, false, false);
        const name = `${X.func.jbase}${u.id}_${n.loc.start.line}`, c = `${name}(${reach(env)})`; if (has.ret || has.brk || has.nxt) { const q = 'q' + u.id; put(`Object ${q} = ${c};`); if (has.nxt) put(`if (${q} == Rt.NEXT) ${leave('NEXT')}`); if (has.brk) put(`if (${q} == Rt.OUT) ${leave('OUT')}`); if (has.ret) put(`if (${q} != Rt.GO) return ${X.piece ? q : conv([q, 'O'], X.func.ret)};`); } else put(c + ';');
        const S = X.scope; method({ name, unit: u, func: X.func, env, scope: S, piece: true, ret: 'O', params: [], write: () => { stmts(n.body); if (!n.body.some(jends)) put('return Rt.GO;'); } }); return; }
      case 'VariableDeclaration': for (const d of n.declarations) { if (d.id.type === 'Identifier') { const b = d.id._b; if (b.fn && b.fn.fixed !== false && !b.fn.used) continue; const v = d.init ? b.fn ? fnValue(b.fn) : as(d.init, bt(b)) : 'Rt.U'; put(b.framed ? `${ref(b)} = ${v};` : `${jt(bt(b))} ${b.j} = ${v};`); } else { declLocal(d.id); put(`Rt.drop(${write(d.id, gen(d.init))[0]});`); } } return;
      case 'BlockStatement': put('{'); inBlock(() => scoped(n._s, () => { openScope(n._s); stmts(n.body); })); put('}'); return;
      case 'IfStatement': put(`if (${cond(n.test)}) {`); inBlock(() => stmt(n.consequent)); if (n.alternate) { put('} else {'); inBlock(() => stmt(n.alternate)); } put('}'); return;
      case 'ReturnStatement': if (X.func === main) fail(n, 'return outside a function'); put(`return ${X.piece ? n.argument ? O(n.argument) : 'Rt.U' : n.argument ? as(n.argument, X.func.ret) : 'Rt.U'};`); return;
      case 'ThrowStatement': put(`throw rt.raise(${O(n.argument)});`); return; case 'BreakStatement': if (n.label) fail(n, 'label'); put(leave('OUT')); return; case 'ContinueStatement': if (n.label) fail(n, 'label'); put(leave('NEXT')); return;
      case 'WhileStatement': put(`while (${cond(n.test)}) {`); loop(() => stmt(n.body)); put('}'); return; case 'DoWhileStatement': put('do {'); loop(() => stmt(n.body)); put(`} while (${cond(n.test)});`); return;
      case 'ForStatement': { const s = n._s, step = () => { const u = n.update; return !u ? [] : u.type === 'SequenceExpression' ? u.expressions : [u]; }; put('{'); inBlock(() => scoped(s, () => { openScope(s); if (n.init) { if (n.init.type === 'VariableDeclaration') stmt(n.init); else expr(n.init); }
        const fresh = s.framed && [...s.vars.values()].some(b => b.closed); if (fresh) { const g = 'g' + s.id; put(`boolean ${g} = false;`); put('for (; Rt.yes; ) {'); loop(() => { put(`if (${g}) {`); inBlock(() => { put(`${frameClass(s)} k${s.id} = new ${frameClass(s)}(s${s.id}.up);`); for (const b of s.vars.values()) if (b.framed) put(`k${s.id}.${b.j} = s${s.id}.${b.j};`); put(`s${s.id} = k${s.id};`); step().forEach(expr); }); put('}'); put(`${g} = true;`); if (n.test) put(`if (!(${cond(n.test)})) break;`); stmt(n.body); }); put('}'); }
        else { const st = step().map(e => `Rt.drop(${gen(e)[0]})`).join(', '); put(`for (; ${n.test ? cond(n.test) : 'Rt.yes'}; ${st}) {`); loop(() => stmt(n.body)); put('}'); } })); put('}'); return; }
      case 'ForOfStatement': { const s = n._s; put(`for (It i${s.id} = rt.iter(${O(n.right)}); i${s.id}.next(); ) {`); loop(() => scoped(s, () => { openScope(s); target(n.left, [`i${s.id}.v`, 'O']); stmt(n.body); })); put('}'); return; }
      case 'ForInStatement': { const s = n._s; put('{'); inBlock(() => { put(`final Object o${s.id} = ${O(n.right)};`); put(`for (String i${s.id} : rt.keysIn(o${s.id})) {`); loop(() => scoped(s, () => { put(`if (!rt.still(o${s.id}, i${s.id})) continue;`); openScope(s); target(n.left, [`i${s.id}`, 'S']); stmt(n.body); })); put('}'); }); put('}'); return; }
      case 'TryStatement': put('try {'); inBlock(() => stmt(n.block)); if (n.handler) { const h = n.handler, s = h._s; put(`} catch (RuntimeException | StackOverflowError x${s.id}) {`); inBlock(() => scoped(s, () => { openScope(s); if (h.param) { declLocal(h.param); put(`Rt.drop(${write(h.param, [`rt.caught(x${s.id})`, 'O'])[0]});`); } stmt(h.body); })); } if (n.finalizer) { put('} finally {'); inBlock(() => stmt(n.finalizer)); } put('}'); return;
      case 'SwitchStatement': { const s = n._s, d = gen(n.discriminant), v = 'd' + s.id; put('{'); inBlock(() => scoped(s, () => { put(`final ${jt(d[1])} ${v} = ${d[0]};`); openScope(s); let c = String(n.cases.findIndex(q => !q.test)); n.cases.map((q, k) => [q, k]).filter(q => q[0].test).reverse().forEach(([q, k]) => { c = `${binary('===', [v, d[1]], gen(q.test), n.discriminant, q.test)[0]} ? ${k} : ${c}`; }); put(`if (Rt.yes) switch (${c}) {`); X.switches++; inBlock(() => n.cases.forEach((q, k) => { put(`case ${k}:`); inBlock(() => stmts(q.consequent)); })); X.switches--; put('}'); })); put('}'); return; }
    } fail(n, n.type + ' is not covered');
  }
  function target(left, r) { if (left.type === 'VariableDeclaration') { const id = left.declarations[0].id; if (id.type === 'Identifier' && !id._b.framed) { put(`${jt(bt(id._b))} ${id._b.j} = ${conv(r, bt(id._b))};`); return; } declLocal(id); put(`Rt.drop(${write(id, r)[0]});`); } else put(`Rt.drop(${write(left, r)[0]});`); }
  const loop = f => { X.loops++; const w = X.switches; X.switches = 0; inBlock(f); X.switches = w; X.loops--; }; // a break inside belongs to the loop
  const scoped = (s, f) => { const was = X.scope; X.scope = s; f(); X.scope = was; };
  function method(m) {
    const was = X, wi = ind; ind = 2; X = { unit: m.unit, func: m.func, env: m.env, pro: new Map(), temps: [], lines: [], loops: 0, switches: 0, scope: m.scope, piece: !!m.piece }; m.write(); const x = X; X = was; ind = wi;
    out.push(`\tstatic ${jt(m.ret)} ${m.name}(${[m.env ? `${frameClass(m.env)} e` : 'Rt rt', ...m.params].join(', ')}) {`, ...(m.env ? ['\t\tfinal Rt rt = e.rt;'] : []), ...[...x.pro.values()].map(l => '\t\t' + l), ...(x.temps.length ? ['\t\t' + x.temps.join(' ')] : []), ...x.lines, '\t}');
  }
  for (const g of funcs) { g.jbase = g.name.replace(/[^\w]/g, '_').replace(/^(?=\d|main$)/, 'x') + (g.id || ''); g.jname = g === main ? 'main' : `${g.jbase}_${g.node.loc.start.line}`; }
  for (const g of funcs) {
    if (g === main) { method({ name: 'main', unit: g.unit, func: g, env: null, scope: g.scope, ret: 'O', params: [], write: () => { put(`${frameClass(g.scope)} s${g.scope.id} = new ${frameClass(g.scope)}(rt);`); openScope(g.scope); stmts(ast.body); put('return Rt.U;'); } }); continue; }
    if (!g.used && !g.sites.length) continue; // nobody ever calls it
    method({ name: g.jname, unit: g.unit, func: g, env: frameOf(g.outer), scope: g.scope, ret: g.ret, params: g.params.map(p => `${jt(p.t)} ${p.j}`), write: () => { const s = g.scope; if (s.framed) put(`${frameClass(s)} s${s.id} = new ${frameClass(s)}(${reach(upFrame(s))});`); g.params.forEach(p => { if (p.b) { const v = conv([p.j, p.t], bt(p.b)); put(p.b.framed ? `${ref(p.b)} = ${v};` : `${jt(bt(p.b))} ${p.b.j} = ${v};`); } else { declLocal(p.node); put(`Rt.drop(${write(p.node, [p.j, 'O'])[0]});`); } }); const f = s.framed; s.framed = false; if (f) { s.framed = true; } openFns(s); if (g.node.body.type === 'BlockStatement') { stmts(g.node.body.body); if (!g.node.body.body.some(jends)) put(`return ${conv(['Rt.U', 'O'], g.ret)};`); } else put(`return ${as(g.node.body, g.ret)};`); } });
  }
  function openFns(s) { for (const [b] of s.fns) if (b.fn.used && (b.refs || b.values)) { if (b.framed) put(`${ref(b)} = ${fnValue(b.fn)};`); else put(`Object ${b.j} = ${fnValue(b.fn)};`); } }
  const frames = scopes.filter(s => s.framed).map(s => { const p = upFrame(s), f = [...s.vars.values()].filter(b => b.framed && !(b.fn && b.fn.fixed !== false && !b.fn.used)).map(b => `${jt(bt(b))} ${b.j}${jt(bt(b)) === 'Object' ? ' = Rt.U' : ''};`).join(' '); return `\tstatic final class ${frameClass(s)} extends Frame { ${p ? `final ${frameClass(p)} up; ${f} ${frameClass(s)}(${frameClass(p)} up) { super(up.rt); this.up = up; }` : `${f} ${frameClass(s)}(Rt rt) { super(rt); }`} }`; });
  return { cls, java: `// Made by mod/core/tools/aot.js from ${file}. Do not edit: change the JavaScript and run mod/core/sync.sh.\npackage twostrangers.core.gen;\n\nimport twostrangers.core.rt.*;\n\npublic final class ${cls} {\n\tpublic static final String FROM = ${lit(file)}, HASH = ${lit(hash)};\n${statics.map(s => '\t' + s).join('\n')}\n${frames.join('\n')}\n${out.join('\n').replace(/\bstatic Object main\(/, 'public static Object main(')}\n}\n` };
}

const h = s => { let a = 0n; for (let i = 0; i < s.length; i++) a = (a * 1000003n + BigInt(s.charCodeAt(i))) & 0xffffffffffffffffn; return a.toString(16); };
const bundle = fs.readFileSync(BUNDLE, 'utf8'), marks = [...bundle.matchAll(/^\/\* ([\w./-]+\.js) \*\/$/gm)], done = []; let bad = 0;
fs.mkdirSync(OUT, { recursive: true });
marks.forEach((m, k) => { const file = m[1], part = bundle.slice(m.index + m[0].length, k + 1 < marks.length ? marks[k + 1].index : undefined); if (file === 'tools/poly.js') return; try { const r = compile(file, fs.readFileSync(path.join(root, file), 'utf8'), h(part)); const f = path.join(OUT, r.cls + '.java'); if (!fs.existsSync(f) || fs.readFileSync(f, 'utf8') !== r.java) fs.writeFileSync(f, r.java); done.push([file, r.cls]); } catch (e) { bad++; console.log(`  ! ${file} stays with Rhino: ${e.message}`); if (process.env.AOT_TRACE) console.log(e.stack); } });
for (const f of fs.readdirSync(OUT)) if (/^G_.*\.java$/.test(f) && !done.some(d => d[1] + '.java' === f)) fs.unlinkSync(path.join(OUT, f));
fs.writeFileSync(path.join(OUT, 'Index.java'), `// Made by mod/core/tools/aot.js.\npackage twostrangers.core.gen;\n\nimport twostrangers.core.rt.Rt;\n\n/** Which source files have been turned into Java, and the text of the bundle they belong to. */\npublic final class Index {\n\tpublic static String hash(String file) {\n\t\treturn switch (file) {\n${done.map(d => `\t\t\tcase ${lit(d[0])} -> ${d[1]}.HASH;`).join('\n')}\n\t\t\tdefault -> null; };\n\t}\n\tpublic static void run(String file, Rt rt) {\n\t\tswitch (file) {\n${done.map(d => `\t\t\tcase ${lit(d[0])} -> ${d[1]}.main(rt);`).join('\n')}\n\t\t\tdefault -> throw new IllegalArgumentException(file); }\n\t}\n}\n`);
console.log(`aot: ${done.length} files to Java${bad ? ', ' + bad + ' left to Rhino' : ''}`);
