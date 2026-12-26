/* What is in the chests of one tile, for the mod. Chests.at(i) -> [[item id, how many], ...]. Storehouses hold what the town really owns; other places hold their share. */
{ const Sim = window.Sim;
  const SHARE = { store: 1, hall: .1, market: .2, forge: .3, dock: .1, tavern: .08, mill: .15, watermill: .15, school: .03 }, ONLY = { market: ['food', 'goods'], forge: ['ore', 'tools'], tavern: ['food'], mill: ['food'], watermill: ['food'], school: ['goods'], dock: ['food', 'goods', 'wood'] };
  const Chests = { at(i) {
    const S = Sim.S(), b = S.bl[i], K = Sim.mod('stock'); if (!b || !K || !K.chests || b.ruin) return []; const t = S.towns[b.t], L = K.chests(t) || []; if (!t) return [];
    if (b.k === 'house') { let n = 0; for (const p of S.people) if (p.h === i) n++; if (!n) return []; const f = n / Math.max(1, t.pop); return L.filter(q => q.g === 'food' || q.g === 'tools' || q.g === 'goods').map((q, j) => [q.id, q.g === 'food' ? Math.floor(q.c * f * .4) : (b.id * 7 + j * 5) % 4 === 0 && q.c > 2 ? 1 : 0]).filter(q => q[1] > 0); }
    const s = SHARE[b.k] === undefined ? .05 : SHARE[b.k], only = ONLY[b.k]; return L.filter(q => !only || only.indexOf(q.g) >= 0).map(q => [q.id, Math.floor(q.c * s)]).filter(q => q[1] > 0); } };
  window.Chests = Chests; }
