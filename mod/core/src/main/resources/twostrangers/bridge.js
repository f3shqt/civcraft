/* The JavaScript end of the bridge. Runs after the bundle, in Rhino, by hand in ES5. Java calls these; nothing else should. */
var Bridge = (function (G) {
  var timers = [];
  if (typeof G.setTimeout === 'undefined') { G.setTimeout = function (f) { timers.push(f); return timers.length; }; G.clearTimeout = function () {}; }
  function has(n) { return typeof G[n] !== 'undefined' && G[n]; }
  function path(p) { // 'Sim.mod.gods.x' or 'Pages.page'
    var a = String(p).split('.'), o = G, self = G;
    for (var i = 0; i < a.length; i++) {
      self = o;
      if (o === G.Sim && a[i] === 'mod' && a.length > i + 1) { o = G.Sim.mod(a[++i]); self = o; continue; }
      o = o === null || o === undefined ? undefined : o[a[i]];
    }
    if (typeof o !== 'function') throw new Error('There is no ' + p + ' to ask.');
    return [o, self];
  }
  var out = function (v) { var s = JSON.stringify(v === undefined ? null : v); return s === undefined ? 'null' : s; };
  var B = {
    begin: function () { if (has('City')) G.City.attach(G.Sim); },
    call: function (p, args) { var f = path(p), a = args ? JSON.parse(args) : []; if (!Array.isArray(a)) a = [a]; return out(f[0].apply(f[1], a)); },
    page: function (kind, arg) { var v = arg === null || arg === '' ? undefined : JSON.parse(arg); return out(G.Pages.page(kind, v)); },
    act: function (verb, arg) { var v = arg === null || arg === '' ? undefined : JSON.parse(arg); return out(G.Pages.act(verb, v)); },
    info: function (x, y, z) { return out(G.City.info(x, y, z)); },
    nudge: function (kind, i) { var f = G.Sim.power[kind]; return typeof f === 'function' ? String(f(i)) : 'Nobody knows how to do that.'; },
    people: function (tiles, clock) { return has('City') ? G.City.people({ i: tiles, clock: clock, tiles: 16, plans: 12 }) || [] : []; },
    mc: function (b, at) { var s = has('Blocks') && G.Blocks.mc ? G.Blocks.mc(b, at) : null; return s || 'minecraft:stone'; },
    pump: function () { var n = timers.length; if (!n) return false; var t = timers.splice(0, n); for (var i = 0; i < n; i++) t[i](); return true; },
    faults: function () { var o = [], f = has('City') && G.City.faults || {}; for (var k in f) o.push(k + ' (' + f[k].n + ' times, ' + f[k].where + ')'); return o.join('\n'); },
    /* without you, in a world of its own: this scope already holds a copy of now. */
    last: function () { var g = G.Sim.mod('gods'), l = g && g.last && g.last(); return l ? out(l) : null; },
    without: function (last, years, done, tell) {
      var l = last ? JSON.parse(last) : null, g = G.Sim.mod('gods'); if (!l || !l.json) throw new Error('Nothing has been nudged yet.');
      g.without(l.json, years, function (r, e) { if (r) { r.from = { k: l.k, y: l.y, m: l.m, town: l.town, text: l.text }; done(out(r), null); } else done(null, String(e && e.message || e)); }, { onProgress: tell, slice: 40 });
    }
  };
  return B;
})(this);
