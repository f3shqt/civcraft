/* trails.js: where each family has lived. It only watches: no randomness, no effect on anyone.
   S.trails { y0: year the record began, f: { familyId: [[year, town, heads, town, heads, ...], ...] } }
   One line per family every 10 years. Forty families at most, 48 lines each: when a family's list is full every other old line goes,
   so an old family keeps its whole story, a bit more coarsely the further back you look. Under 50 KB.
   S.trails.r { townId: [town it was settled from, event id] }: kept here because the log forgets.
   info.person: one row saying how many of the family there are and in how many towns. No events. */
{ const Sim = typeof module !== 'undefined' ? require('./sim.js') : window.Sim;
const FAM = 40, LINES = 48, STEP = 10;
Sim.use('trails', k => {
  function note() {
    const S = k.S(), T = S.trails, Y = k.year(), n = {}, all = {};
    for (const p of S.people) { const f = p.fm; if (!f || p.gone) continue; (n[f] = n[f] || {})[p.town] = (n[f][p.town] || 0) + 1; all[f] = (all[f] || 0) + 1; }
    for (const f in n) { if (!T.f[f] && all[f] < 4) continue; const L = T.f[f] = T.f[f] || [], row = [Y]; for (const t of Object.keys(n[f]).sort((a, b) => n[f][b] - n[f][a] || a - b).slice(0, 8)) row.push(+t, n[f][t]);
      if (L.length && L[L.length - 1][0] === Y) L.pop(); L.push(row); if (L.length > LINES) T.f[f] = L.filter((r, i) => i === 0 || i > LINES - 12 || i % 2 === 0); }
    const gone = Object.keys(T.f); if (gone.length > FAM) { gone.sort((a, b) => (all[b] || 0) - (all[a] || 0) || a - b); for (const f of gone.slice(FAM)) delete T.f[f]; }
  }
  const root = e => { if ((e.ty === 'found' || e.ty === 'split') && e.T.length > 1) { const T = k.S().trails; if (T) T.r[e.T[0]] = [e.T[1], e.id]; } };
  return {
    load() { const S = k.S(); if (!S.trails) S.trails = { y0: k.year(), f: {} }; const T = S.trails; if (!T.r) { T.r = {}; for (const e of S.log) root(e); } },
    event: root,
    year() { if (k.year() % STEP === 0) note(); },
    info: { person(p) { const S = k.S(); if (!p.fm || !p.town) return []; const t = {}; let n = 0; for (const q of S.people) if (q.fm === p.fm) { n++; t[q.town] = 1; } const m = Object.keys(t).length; return n > 3 ? [['Relations', `${n} of the family, living in ${m} ${m === 1 ? 'town' : 'towns'}`]] : []; } } };
});
if (typeof module !== 'undefined') module.exports = Sim; else window.Sim = Sim;
}
