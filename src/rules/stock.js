/* Two Strangers: module 'stock'. Where wood, stone, iron and diamonds really come from, and what is in the chests. See MODULES.md for how modules work.

   The numbers t.wood, t.stone, t.iron and t.diamond stay in sim.js. This file decides which tiles they came out of, and gets in the way when a tile is empty.
   ter.tree never changes. ter.ore only ever gains tiles, when somebody finds a new vein (put back after loading), so always ask here how things look now.

   FOR OTHERS: const K = Sim.mod('stock')
   K.dug(i)    0..1   how much of a rock or ore tile has been dug away
   K.cut(i)    0..1   how much of a wood tile has been felled (goes down again as it regrows)
   K.mark(i)   small whole number, changes only when tile i should be painted again
   K.vein(i)   null, or { k: 1 iron | 2 diamond, dug, left, y: year first dug, end: year it ran out or 0, found: year somebody found it or 0, shaft: 0 | 1 }
   K.sites(t)  { wood: i, stone: i, ore: [i] } the tiles a town is working this year (-1 for none)
   K.chests(t) [{ id: 'oak_log', n: 'Oak logs', c: 412, g: 'wood' | 'stone' | 'ore' | 'food' | 'goods' | 'tools' }] what is in the storehouse, as Minecraft items
   K.mine(t)   '' or what the town uses its empty mine for: 'mushrooms' | 'cellar' | 'choir' | 'school' | 'baths'

   SAVED: S.stock.w { tile: percent felled }  S.stock.q { tile: stone taken }  S.stock.v { tile: [taken, y, end, found, shaft, event, kind if found] }  S.stock.t { town: working notes } */
{ const Sim = typeof module !== 'undefined' ? require('./sim.js') : window.Sim;
  Sim.use('stock', k => {
    const { pick, has, log, at, because, life, cool, say, year, age, yrs, dist, seedAt, mix, work, clamp, W, H, N } = k;
    const TREE = 8, ROCK = 150, MAXFOUND = 220;                 // what one wood tile and one rock tile hold, in the units of t.wood and t.stone
    const REACH = [0, .12, .35, .7, 1, 1], IRON = [0, 0, .4, .75, 1, 1], GEM = [0, 0, 0, .6, 1, 1]; // how deep each kind of tool goes
    const D = () => { const S = k.S(); return S.stock || (S.stock = { w: {}, q: {}, v: {}, t: {}, nf: 0 }); };
    const R = t => { const d = D(); return d.t[t.id] || (d.t[t.id] = { c: 1, s: 0, wi: -1, si: -1, o: [], f: 1 }); }; // c how good the tools are, s scrap, f share of the woods still standing
    const T = id => k.S().towns[id];
    const still = ids => { const S = k.S(); return ids.filter(id => id && S.evy[id] !== undefined); };
    const GEMK = kind => kind === 2 ? 'diamond' : 'iron';

    /* ---------- what is in the ground ---------- */
    function size(i, kind, found) { const q = (mix(i, 611, found || 0) >>> 0) % 1000 / 1000; return kind === 2 ? (found ? 5 + q * 9 : 9 + q * 22) : found ? 22 + q * 55 : 45 + q * q * 190; } // a few natural veins are enormous
    const left = i => { const v = D().v[i], kind = k.ter().ore[i]; return size(i, kind, v && v[3]) - (v ? v[0] : 0); };
    function open(i, lv) { const v = D().v[i], kind = k.ter().ore[i]; if (v && v[2]) return 0; const s = size(i, kind, v && v[3]), r = (kind === 2 ? GEM : IRON)[lv]; return r ? Math.max(0, s * Math.min(1, r + (v && v[4] ? .3 : 0)) - (v ? v[0] : 0)) : 0; } // what these tools can still get at

    /* ---------- who has what: one look at the map a year ---------- */
    let ck = null, cm = -1, C = null; // only a cache: rebuilt from the saved world whenever the month or the world changes
    function land() {
      const S = k.S(); if (ck === S && cm === S.m && C) return C; ck = S; cm = S.m; C = {}; const own = k.own(), ter = k.ter(), P = S.places && S.places.trees || {}; for (const t of S.tl) C[t.id] = { tree: [], rock: [], ore: [], spare: [] };
      for (let i = 0; i < N; i++) { const c = own[i] && C[own[i]]; if (!c) continue; if (ter.ore[i]) c.ore.push(i); else if (ter.type[i] === 5) c.rock.push(i); if (ter.type[i] === 6 && !ter.ore[i]) c.spare.push(i); if ((ter.tree[i] || P[i]) && !S.bl[i] && !S.rd[i]) c.tree.push(i); }
      return C;
    }
    const mine = t => land()[t.id] || { tree: [], rock: [], ore: [], spare: [] };
    const near = (t, a) => a.sort((i, j) => far(t, i) - far(t, j) || i - j), far = (t, i) => Math.hypot(i % W - t.x, (i / W | 0) - t.y);
    const edge = t => .75 + .25 * R(t).c; // blunt tools do less
    const veins = (t, kind) => mine(t).ore.filter(i => k.ter().ore[i] === kind && open(i, t.tool) > 0);
    const amount = (t, kind) => { const lv = kind === 2 ? 3 : 2; if (t.tool < lv) return 0; const n = veins(t, kind).length, all = mine(t).ore.filter(i => k.ter().ore[i] === kind).length - n; return (kind === 2 ? n * .07 + all * .002 : Math.min(2, n * .3 + all * .01)) * edge(t); };

    /* ---------- a year's digging and felling ---------- */
    function gather(t, had) {
      const S = k.S(), d = D(), r = R(t), m = mine(t), Y = year(), ter = k.ter(), tree = t.f && S.faiths[t.f] && S.faiths[t.f].te.includes('tree');
      // wood: what went into the stores, and what went on the fire
      let need = Math.max(0, t.wood - had.wood) + t.pop * (tree ? .065 : .09) * (r.pl ? .7 : 1), n = 0; r.wi = -1; const L = near(t, m.tree.slice());
      if (L.length) { const go = (i, a) => { const c = d.w[i] || 0, got = Math.min(need, TREE * (1 - c / 100)); if (got <= 0) return; need -= got; d.w[i] = Math.min(100, Math.ceil(c + got / TREE * 100)); if (r.wi < 0) r.wi = i; r.wl = i; };
        if (r.wl !== undefined && r.wl >= 0 && L.includes(r.wl) && (d.w[r.wl] || 0) < 100) go(r.wl); // finish the one they started
        for (const i of L) { if (need <= .05) break; if ((d.w[i] || 0) <= 12) go(i); } for (const i of L) { if (need <= .05 || n > 3) break; if (d.w[i] < 45) { go(i); n++; } }
        let s = 0; for (const i of L) s += 100 - (d.w[i] || 0); r.f = Math.round(s / L.length) / 100; } else r.f = 0; r.wt = L.length;
      // stone: one quarry at a time, widened before a new one is started
      let st = Math.max(0, t.stone - had.stone) + (t.tool > 0 && m.rock.length ? t.pop * .02 : 0); r.si = -1; if (st > 0 && m.rock.length) {
        const lim = REACH[t.tool] * ROCK, ok = i => (d.q[i] || 0) < lim - .01 && !S.bl[i] && !S.rd[i]; let i = r.sl !== undefined && m.rock.includes(r.sl) && ok(r.sl) ? r.sl : -1;
        for (let g = 0; g < 4 && st > .01; g++) { if (i < 0) { let bs = 1e9; for (const j of m.rock) if (ok(j)) { let s = far(t, j) + (d.q[j] ? -1 : 0); for (const [a, b] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) { const q = d.q[j + a + b * W]; if (q) s -= 1.5; } if (s < bs) { bs = s; i = j; } } } if (i < 0) break;
          const got = Math.min(st, lim - (d.q[i] || 0)), was = d.q[i] || 0; d.q[i] = Math.round((was + got) * 10) / 10; st -= got; if (r.si < 0) r.si = i; r.sl = i; if (d.q[i] >= ROCK - .2 && was < ROCK - .2) { r.qd = (r.qd || 0) + 1; r.qn = i; } if (d.q[i] >= lim - .11) { d.q[i] = Math.max(d.q[i], Math.round(lim * 10) / 10); i = -1; } }
        r.sx = r.si < 0 ? 1 : 0; } // every quarry is as deep as it goes: they dig galleries underneath, which is slower
      // ore
      r.o = []; for (const kind of [1, 2]) { const V = veins(t, kind), g = GEMK(kind), want = amount(t, kind); if (!V.length || !want) continue; const got = Math.max(0, t[g] - had[g]), take = (got + Math.max(0, want - got) * .3) / V.length; // when the chests are full they dig a little anyway, out of habit
        for (const i of V) { const v = d.v[i] || (d.v[i] = [0, 0, 0, 0, 0, 0]), first = !v[1]; if (first) v[1] = Y; const lim = v[0] + open(i, t.tool); v[0] = Math.min(lim, Math.round((v[0] + take) * 1000) / 1000 + .001); r.o.push(i); } }
    }
    function regrow() { const S = k.S(), d = D(), own = k.own(), skip = {}; for (const t of S.tl) { const r = d.t[t.id]; if (r && r.wl >= 0) skip[r.wl] = 1; } for (const i in d.w) { if (skip[i]) continue; const t = own[i] && T(own[i]), r = t && d.t[t.id], c = d.w[i] - 3 - (r && r.pl ? 4 : 0); if (c <= 0) delete d.w[i]; else d.w[i] = c; } }

    /* ---------- what people do about it ---------- */
    const adult = (t, f) => { const A = k.residents(t).filter(p => age(p) >= 17 && age(p) < 68 && (!f || f(p))); return A.length ? pick(A) : null; };
    const miner = t => adult(t, p => p.j === 'mine') || adult(t);
    const spotOf = i => ({ x: i % W, z: i / W | 0 });
    const routes = t => { const S = k.S(), o = []; for (const u of S.tl) { if (u === t) continue; const q = S.rt[k.relKey(t.id, u.id)]; if (q && !q.ban) o.push([u, q]); } return o; };
    function tools(t, r) { // iron wears out, and what is left of it goes back in the fire
      if (t.tool < 3) { r.c = 1; return; } const smith = work(t, 'smith') > 0, need = t.pop * (t.tool > 3 ? .007 : .009), paid = Math.min(need, t.iron); t.iron -= paid; if (smith) t.iron = Math.min(60, t.iron + paid * .45); else r.s = Math.min(14, r.s + paid * .5);
      const was = r.c; r.c = Math.round(clamp(r.c + (paid / Math.max(.001, need) - r.c) * .13, 0, 1) * 1000) / 1000;
      if (was >= .5 && r.c < .5 && !(r.by && year() - r.by < 70)) { r.by = year(); r.be = log(cool('blunt', 45) ? 2 : 1, 'hard', say('blunt', [`The tools in ${t.n} are mostly handles now. There is no iron to mend them with.`, `${t.n} has one good pickaxe left, and a list of whose turn it is.`, `People in ${t.n} have started cutting bread with the good axe, because it is the only sharp thing left.`]), at(t, { ty: 'blunt', by: because(t, 80, 'veinend', 'ironstop', 'veinlimit'), w: `${Math.round(t.iron * 10) / 10} iron left for ${t.pop} people` })).id; r.b = 1; }
      else if (r.b && r.c > .8) { r.b = 0; log(1, 'tool', say('sharp', [`${t.n} has proper tools again. Several fences are in danger.`, `There is iron in ${t.n} again, and the smith has stopped sighing.`]), at(t, { ty: 'sharp', by: still([r.be]).concat(because(t, 30, 'vein', 'irontrade', 'melt')), w: `${Math.round(t.iron)} iron in the stores` })); }
      if (r.s > 3 && t.iron < 2) { const g = Math.min(r.s, 6); r.s -= g; t.iron += g * .8; seedAt(t.u, k.S().m, 402); if (!r.my || year() - r.my > 25) { r.my = year(); const p = adult(t); log(cool('melt', 22) ? 2 : 1, 'tool', say('melt', [`${t.n} melted down every broken tool it could find, and one that was not broken. ${p ? p.n : 'Somebody'} is still looking for it.`, `${t.n} has melted the old gate to make shovels. The goats have noticed.`, `The smith's scrap heap in ${t.n} turned out to be the best mine for miles. It is now eleven pickaxes and a spoon.`, `${t.n} collected old iron from every house. There were a surprising number of buckets.`]), at(t, { ty: 'melt', P: p ? [p.id] : [], by: because(t, 80, 'blunt', 'veinend', 'ironstop'), w: `under 2 iron left in the stores` })); } }
    }
    function ore(t, r) {
      const S = k.S(), d = D(), ter = k.ter(), Y = year(), m = mine(t); if (t.tool < 2) return; seedAt(t.u, S.m, 403);
      for (const i of r.o) { // did anything finish this year?
        const v = d.v[i], kind = ter.ore[i], g = GEMK(kind); if (v[2]) continue;
        if (left(i) <= .05) {
          v[2] = Y; const rest = veins(t, kind).length, last = !rest, p = miner(t), was = v[0], ys = Y - v[1]; if (kind === 1 && last) { r.dry = Y; r.old = r.old || ''; }
          const e = log(last && cool('veinend' + kind, kind === 1 ? 20 : 60) ? 2 : 1, last ? 'hard' : 'craft', last ? say('veinend' + kind, kind === 1 ? [`The iron under ${t.n} has run out. ${p ? p.n : 'Somebody'} dug for another week to be sure.`, `The last cart of iron came up out of the ground at ${t.n}. It was mostly gravel.`, `${t.n} has finished its iron. All of it. There was a short silence, and then everyone looked at the smith.`] : [`The diamonds under ${t.n} are gone. ${p ? p.n : 'Somebody'} has checked behind all the other rocks.`, `${t.n} has dug up its last diamond. It was a small one, and three people have claimed it.`])
            : say('veinend0', [`One of the ${g} veins at ${t.n} is finished. There ${rest === 1 ? 'is 1 more' : `are ${rest} more`}.`, `${t.n} has emptied one of its ${g} mines, and moved the ladders to the next.`]), { ...at(t, { ty: last ? 'veinend' : 'veinout', P: p ? [p.id] : [], by: still([v[5]]), w: `${Math.max(1, Math.round(was * (kind === 2 ? 3 : 9)))} ${kind === 2 ? 'diamonds' : 'bars of iron'} came out of it in ${yrs(Math.max(1, ys))}` }), ...spotOf(i) }); v[5] = e.id; if (last) { S.v++; r['e' + kind] = e.id; }
        } else if (open(i, t.tool) <= .01 && !v[4]) { // the tools are too short, not the vein
          const none = !veins(t, kind).length; if (none && r.lm !== i) { r.lm = i; r.le = log(cool('veinlimit', 30) ? 2 : 1, 'craft', say('veinlimit', [`${t.n} can see more ${g} at the bottom of its mine, and cannot get it out with ${k.TOOLS[t.tool]} tools. People have tried shouting at it.`, `The ${g} at ${t.n} goes on down into rock that ${k.TOOLS[t.tool]} tools only annoy.`]), { ...at(t, { ty: 'veinlimit', by: still([v[5]]), w: `about ${Math.round(left(i) / size(i, kind, v[3]) * 100)}% of the vein is still down there` }), ...spotOf(i) }).id; }
        }
      }
      for (const kind of [1, 2]) {
        const g = GEMK(kind); if (kind === 2 && t.tool < 3) continue; const V = veins(t, kind); if (kind === 1 && V.length) { if (r.dry) r.dry = 0; }
        if (V.length) continue;
        // dig deeper: props, ladders and a good deal of nerve
        const deep = m.ore.filter(i => ter.ore[i] === kind && d.v[i] && !d.v[i][2] && !d.v[i][4] && left(i) > 1)[0];
        if (deep !== undefined && t.wood > 14 && t.stone > 6 && t.pop > 9 && has(.16)) { const v = d.v[deep], p = miner(t); t.wood -= 9; t.stone -= 4; v[4] = 1; if (p) life(p, `sank a shaft at ${t.n}`); v[5] = log(cool('shaft', 26) ? 2 : 1, 'craft', say('shaft', [`${t.n} has sunk a proper shaft, with ladders, to reach the rest of its ${g}. ${p ? p.n : 'Somebody'} went first and came back quieter.`, `${t.n} is digging deeper for ${g}. It is dark, wet and full of noises, and there is a rota.`, `The mine at ${t.n} goes down a good deal further now. ${p ? p.n : 'Somebody'} dropped a hat in and is still listening.`]), { ...at(t, { ty: 'shaft', P: p ? [p.id] : [], by: still([r.le, v[5]]), w: '9 loads of timber and 4 of stone to prop it up' }), ...spotOf(deep) }).id; continue; }
        // or look somewhere else
        if (d.nf >= MAXFOUND) continue; const rock = m.rock.concat(m.spare).filter(i => !S.bl[i] && !S.rd[i] && !(d.q[i] > ROCK * .5)); if (!rock.length) continue; const keen = Math.min(2, work(t, 'mine'));
        if (has(kind === 1 ? .008 + keen * .01 : .0022 + keen * .0022)) {
          const i = pick(rock), p = miner(t); ter.ore[i] = kind; d.nf++; const e = log(cool('vein' + kind, kind === 1 ? 40 : 70) ? 2 : 1, 'wild', say('vein' + kind, kind === 1 ? [`${p ? p.n : 'Somebody'} of ${t.n} sat down on a hill, noticed it was orange, and has found the town some iron.`, `${t.n} has iron. ${p ? p.n : 'Somebody'} found it while looking for a goat.`, `${p ? p.n : 'Somebody'} followed a stream uphill from ${t.n} and came home with iron and wet feet.`] : [`${p ? p.n : 'Somebody'} of ${t.n} broke a pickaxe on something blue. There is more of it.`, `${t.n} has found diamonds, right under the place where ${p ? p.n : 'somebody'} usually has lunch.`]), { ...at(t, { ty: 'vein', P: p ? [p.id] : [], by: still([r['e' + kind], r.be]), w: r['e' + kind] ? `they had been looking since the last vein ended` : `${Math.max(1, Math.round(keen))} at work in the hills` }), ...spotOf(i) }); d.v[i] = [0, 0, 0, Y, 0, e.id, kind]; if (p) { life(p, `found ${kind === 2 ? 'diamonds' : 'iron'} near ${t.n}`); p.note = p.note || `who found ${kind === 2 ? 'the diamonds' : 'iron'} at ${t.n}`; } cm = -1; S.v2++; }
      }
    }
    const USES = { mushrooms: [`have started growing mushrooms in the old mine. They like the dark, and never complain`, `mushrooms grown in it`], cellar: [`keep their turnips in the old mine. It is the best cellar anyone has ever had, and the furthest from the kitchen`, `a very deep cellar`], choir: [`hold singing practice in the old mine. It sounds twice as good down there, and nobody above can hear it, which suits both sides`, `singing practice`], school: [`send the children to lessons in the old mine. Nobody can look out of the window`, `lessons`], baths: [`have let the old mine fill with warm water, and call it the baths`, `the baths`] };
    function after(t, r) { // life once the iron is gone
      const S = k.S(), Y = year(), none = t.tool > 2 && !r.o.some(i => k.ter().ore[i] === 1); seedAt(t.u, S.m, 404); // none: no iron of their own, whether it ran out or was never there
      if (r.buy) { const u = T(r.buy), q = u && S.rt[k.relKey(t.id, u.id)]; if (!none) r.buy = 0; else if (!u || u.end || !q || q.ban) { const ban = u && !u.end && q && q.ban; const nm = u ? u.n : 'its old seller'; r.buy = 0; r.xe = log(cool('ironstop', 18) ? 2 : 1, 'trade', ban ? say('ironstop', [`No more iron is coming to ${t.n} from ${nm}. The two clans are not speaking, and neither are the carts.`, `${t.n} used to buy its iron from ${nm}. It now buys its iron from nobody, on principle.`]) : `The iron carts from ${nm} have stopped coming to ${t.n}.`, at(t, { ty: 'ironstop', T: u ? [u.id] : [], by: still([r.te]).concat(ban ? because(k.rel(t.clan, u.clan), 'ban') : u ? because(u, 'abandon') : []), w: `${Math.round(t.iron)} iron left in the stores` })).id; t.ap = clamp((t.ap || 55) - 6, 0, 100); } }
      if (r.buy) { const u = T(r.buy); if (u.iron > 6 && t.iron < 10) { const q = Math.min(1.2, (u.iron - 5) * .3), pay = Math.min(q * .6, t.food * .04), rt = S.rt[k.relKey(t.id, u.id)]; u.iron -= q; t.iron += q; t.food -= pay; u.food += pay; rt.g = 'iron'; rt.v = Math.min(60, rt.v + .3); } } // a standing order
      if (none && !r.buy) { let b = null, bi = 7.5; for (const [u] of routes(t)) if (u.iron > bi && u.tool >= 2) { b = u; bi = u.iron; } if (b && t.pop >= 6 && t.iron < 12) { r.buy = b.id; r.te = log(cool('irontrade', 40) ? 2 : 1, 'trade', say('irontrade' + (r.dry ? 1 : 0), [`${t.n} buys its iron from ${b.n} now. ${b.n} has put the price up twice, to see what happens.`, `Iron for ${t.n} comes by cart from ${b.n} these days. Bread goes back the other way.`, `${r.dry ? 'With its own mine empty' : 'Having no iron in its own hills'}, ${t.n} has become very polite to ${b.n}, which has iron.`]), at(t, { ty: 'irontrade', T: [b.id], C: b.clan === t.clan ? [t.clan] : [t.clan, b.clan], by: still([r.e1, r.be]).concat(still([(S.rt[k.relKey(t.id, b.id)] || {}).e])), w: `${b.n} has ${Math.round(b.iron)} iron and ${t.n} has ${Math.round(t.iron)}` })).id; } }
      if (!r.dry) return; const age0 = Y - r.dry;
      if (!r.old && age0 > 3 && t.pop > 9 && has(.07)) { const u = pick(Object.keys(USES)); r.old = u; log(cool('oldmine', 45) ? 2 : 1, 'town', `People in ${t.n} ${USES[u][0]}.`, at(t, { ty: 'oldmine', by: still([r.e1]), w: `the mine had been empty for ${yrs(age0)}` })); }
      if (age0 > 1 && age0 < 25 && !r.gone && t.pop > 20 && !r.buy && has(.05)) { // some follow the work
        let to = null, bs = 1e9; for (const u of S.tl) if (u !== t && u.pop > 5 && u.pop < (u.cap || 20) * 1.05 && u.tool >= 2 && R(u).o.length) { const s = dist(u, t) + (u.clan === t.clan ? 0 : 12); if (s < bs && !(k.rel(t.clan, u.clan) || {}).ban) { bs = s; to = u; } }
        if (to) { r.gone = 1; const p = k.residents(t).filter(q => q.j === 'mine' && age(q) < 50)[0], g = p ? [p] : k.emigrants(t, 2); if (p) { const s = k.idx().get(p.sp); if (s && s.town === t.id) g.push(s); } const kids = []; for (const q of g) for (const c of q.kids) { const x = k.idx().get(c); if (x && x.town === t.id && age(x) < 16 && !kids.includes(x)) kids.push(x); }
          if (g.length && g.length + kids.length < t.pop / 2) { for (const q of g) { k.moveTo(q, to); life(q, `left ${t.n} for the mines at ${to.n}`); } const n = new Set(g.concat(kids)).size; log(cool('minersleft', 20) ? 2 : 1, 'life', `${n === 1 ? g[0].n + ' has' : `${g[0].n} and ${k.others(n - 1)} have`} left ${t.n} for ${to.n}, where there is still something to dig. ${say('minersleft', ['They took their own shovels.', 'They have promised to write, and cannot write.', 'The mine at home has been left tidy.'])}`, at(t, { ty: 'minersleft', T: [to.id], P: g.map(q => q.id).slice(0, 8), by: still([r.e1]), w: `the iron had been gone for ${yrs(age0)}` })); } } }
    }
    function woods(t, r) {
      const S = k.S(), Y = year(); if (r.wt < 6) { r.pl = 0; return; } seedAt(t.u, S.m, 405);
      if (!r.pl && r.f < .3 && (!r.cy || Y - r.cy > 40)) { r.cy = Y; const p = adult(t); r.ce = log(cool('cutover', 35) ? 2 : 1, 'hard', say('cutover', [`You can see a long way from ${t.n} now. There used to be a wood in the way.`, `${t.n} has run out of trees worth cutting. The squirrels have lodged a complaint.`, `The woods round ${t.n} are mostly stumps. ${p ? p.n : 'Somebody'} walked for a day to find something to lean on.`]), at(t, { ty: 'cutover', by: because(t, 30, 'fire', 'wall', 'bighouse', 'cutover'), w: `${Math.round(r.f * 100)}% of the trees are still standing` })).id; }
      else if (r.cy && !r.pl && r.f < .5 && t.pop > 7 && has(.22)) { r.pl = Y; const p = k.lead(t) || adult(t), v = t.gov === 'vote'; r.pe = log(cool('replant', 45) ? 2 : 1, v ? 'vote' : 'town', v ? `${t.n} voted to plant two trees for every one it cuts. The vote was close, because planting is dull.` : say('replant', [`${p ? p.n : 'Somebody'} has told everyone in ${t.n} to plant a tree for every one they cut. The children have been told to stop pulling them up to check.`, `${t.n} is planting trees again. They are ankle high, and people are already arguing about who will sit under them.`]), at(t, { ty: 'replant', P: p ? [p.id] : [], by: still([r.ce]), w: `${Math.round(r.f * 100)}% of the woods left` })).id; }
      else if (r.pl && r.f > .72) { const n = Y - r.pl; r.pl = 0; r.cy = 0; if (n > 4) log(cool('regrown', 60) ? 2 : 1, 'town', say('regrown', [`The woods round ${t.n} have grown back. Most people think they were always there.`, `${t.n} has its trees back, and has put a bench under one. It is already taken.`]), at(t, { ty: 'regrown', by: still([r.pe]), w: `${yrs(n)} of planting` })); }
    }
    function quarry(t, r) {
      if (!r.qn && r.qn !== 0) return; const i = r.qn; delete r.qn; if (r.qd > 1 && r.qy && year() - r.qy < 90) return; r.qy = year(); seedAt(t.u, k.S().m, 406); const e = log(cool('quarry', 60) ? 2 : 1, 'build', r.qd === 1 ? say('quarry', [`${t.n} has finished digging a hill. There is a hole there now, about the same size, the other way up.`, `The quarry at ${t.n} has hit the bottom. It has filled with rain, and the ducks have moved in without asking.`, `There used to be a hill at ${t.n}. Most of it is houses now.`]) : say('quarry2', [`${t.n} has worked out another quarry, its ${r.qd === 2 ? 'second' : r.qd === 3 ? 'third' : 'latest'}, and started looking at the next hill in a thoughtful way.`, `Another quarry at ${t.n} is finished. The echo is very good.`]), { ...at(t, { ty: 'quarry', by: because(t, 60, 'wall', 'wonder', 'temple'), w: `${ROCK} loads of stone` }), ...spotOf(i) }); r.qe = e.id;
    }

    /* ---------- the storehouse ---------- */
    const LOG = [['oak', 'Oak'], ['oak', 'Oak'], ['birch', 'Birch'], ['spruce', 'Spruce'], ['cherry', 'Cherry'], ['acacia', 'Acacia'], ['dark_oak', 'Dark oak']];
    const FOOD = [['wheat', 'Wheat', 3], ['carrot', 'Carrots', 2], ['potato', 'Potatoes', 2], ['beetroot', 'Beetroot', 2], ['apple', 'Apples', 1.2], ['pumpkin', 'Pumpkins', .8], ['melon_slice', 'Melon slices', .7], ['cooked_mutton', 'Mutton', 1], ['cooked_chicken', 'Chicken', 1], ['egg', 'Eggs', 1], ['sweet_berries', 'Sweet berries', .6], ['honey_bottle', 'Honey', .3]];
    function chests(t) {
      if (typeof t === 'number') t = T(t); const S = k.S(), o = [], r = D().t[t.id] || { c: 1, s: 0, o: [] }, h = n => (mix(t.u, n) >>> 0) % 1000 / 1000; if (!t || t.end) return o;
      const add = (id, n, c, g) => { c = Math.floor(c); if (c < 1) return; const x = o.filter(q => q.id === id)[0]; if (x) x.c += c; else o.push({ id, n, c, g }); };
      // wood: the local tree, whatever the clan plants, and planks sawn from both
      const c = S.clans[t.clan], a = LOG[1 + (h(1) < .7 ? 0 : h(1) < .9 ? 1 : 2)], b = LOG[c && c.planted && c.tree || 1], lg = t.wood * 24, sawn = t.tool > 0 ? .35 : 0, br = c && c.planted ? .45 : 0;
      add(a[0] + '_log', a[1] + ' logs', lg * (1 - sawn) * (1 - br), 'wood'); add(b[0] + '_log', b[1] + ' logs', lg * (1 - sawn) * br, 'wood'); add(b[0] + '_planks', b[1] + ' planks', lg * sawn * 4, 'wood'); if (t.tool > 0) add('stick', 'Sticks', 6 + t.pop * h(2), 'wood'); add('charcoal', 'Charcoal', t.tool > 1 ? t.pop * .4 * (.5 + h(3)) : 0, 'wood'); if (r.pl) add(b[0] + '_sapling', b[1] + ' saplings', 12 + h(4) * 30, 'wood');
      // stone
      const sn = t.stone * 48, deep = t.tool >= 4 ? .3 : 0, o2 = h(5) < .33 ? ['andesite', 'Andesite'] : h(5) < .66 ? ['diorite', 'Diorite'] : ['granite', 'Granite']; add('cobblestone', 'Cobblestone', sn * (.6 - deep / 2), 'stone'); add('cobbled_deepslate', 'Deepslate', sn * deep, 'stone'); add(o2[0], o2[1], sn * .12, 'stone'); if (t.tool >= 2) add('stone_bricks', 'Stone bricks', sn * (.28 - deep / 2), 'stone'); if (t.tool > 0 && t.st) add('coal', 'Coal', t.pop * .5 * (.5 + h(6)), 'stone'); if (S.mile.glass) add('glass', 'Glass', 8 + t.pop * h(7), 'stone');
      // ore: nine bars to a unit, some of it still waiting for the furnace
      const ir = t.iron * 9, raw = r.o && r.o.length ? .3 : 0; add('raw_iron', 'Raw iron', ir * raw, 'ore'); add('iron_ingot', 'Iron ingots', ir * (1 - raw), 'ore'); add('iron_nugget', 'Scrap iron', (r.s || 0) * 40, 'ore'); add('diamond', 'Diamonds', t.diamond * 3, 'ore'); if (S.mile.redstone && t.tool >= 3) add('redstone', 'Redstone', 10 + h(8) * 50, 'ore'); if (S.mile.enchant && t.tool >= 4) add('lapis_lazuli', 'Lapis', 6 + h(9) * 30, 'ore'); if (t.tool >= 5) add('netherite_scrap', 'Netherite scrap', 1 + h(10) * 5, 'ore');
      // food: every town grows its own few things
      const F = FOOD.map(([id, n, w], j) => [id, n, w * Math.pow(h(20 + j), 1.6)]).sort((x, y) => y[2] - x[2]).slice(0, 5), fish = t.f && S.faiths[t.f] && S.faiths[t.f].te.includes('fish'), ter = k.ter(); let wet = 0, salt = 0; for (let y = -4; y <= 4; y++) for (let x = -4; x <= 4; x++) { const X = t.x + x, Y = t.y + y; if (X < 0 || Y < 0 || X >= W || Y >= H) continue; const q = ter.type[X + Y * W]; if (q < 2) salt++; if (q === 7) wet++; }
      if (salt > 3 && !fish) F.push(['cooked_cod', 'Cod', 1.6]); if (wet > 2 && !fish) F.push(['cooked_salmon', 'Salmon', 1]); if (r.old === 'mushrooms') F.push(['brown_mushroom', 'Mushrooms', 1.5]); if (S.mile.bread) F.push(['bread', 'Bread', 2.4]); const sum = F.reduce((s, f) => s + f[2], 0) || 1; for (const f of F) add(f[0], f[1], t.food * 12 * f[2] / sum, 'food');
      // tools, as good as the iron allows
      const lv = t.tool === 3 && r.c < .4 ? 2 : t.tool, M = ['', 'wooden', 'stone', 'iron', 'diamond', 'netherite'][lv], MN = ['', 'Wooden', 'Stone', 'Iron', 'Diamond', 'Netherite'][lv]; if (lv > 3) { add(M + '_pickaxe', MN + ' pickaxes', 1 + t.diamond / 3, 'tools'); } const lo = lv > 3 ? 3 : lv, ln = ['', 'wooden', 'stone', 'iron'][lo], LN = ['', 'Wooden', 'Stone', 'Iron'][lo]; if (lv) { const n = t.pop * .12 * (.4 + .6 * r.c); add(ln + '_pickaxe', LN + ' pickaxes', 1 + n * .7, 'tools'); add(ln + '_axe', LN + ' axes', 1 + n * .8, 'tools'); add(ln + '_shovel', LN + ' shovels', 1 + n * .6, 'tools'); add(ln + '_hoe', LN + ' hoes', 1 + n, 'tools'); } if (t.tool > 1) add('torch', 'Torches', t.pop * 1.5, 'tools'); if (t.tool > 2) add('bucket', 'Buckets', 1 + t.pop * .08, 'tools');
      // and whatever they are proud of
      if (S.mile.bed) add('white_wool', 'Wool', t.pop * h(11), 'goods'); if (S.mile.write) { add('paper', 'Paper', t.pop * h(12) * .6, 'goods'); if (t.bk) add('book', 'Books', 2 + h(13) * 12, 'goods'); } if (S.mile.rail && t.tool > 2) add('rail', 'Rails', 8 + h(14) * 40, 'goods'); if (S.mile.potion && work(t, 'heal')) add('potion', 'Pink potions', 1 + h(15) * 5, 'goods');
      const G = { bells: ['bell', 'Bells', 6], beds: ['red_bed', 'Beds', 12], cheese: ['milk_bucket', 'Milk, on its way to being cheese', 9], boats: ['oak_boat', 'Boats', 7], song: ['note_block', 'Note blocks', 5], iron: ['iron_block', 'Iron blocks', 5], diamond: ['diamond_block', 'Diamond blocks', 1], wood: ['barrel', 'Barrels', 14], stone: ['chiseled_stone_bricks', 'Carved stone', 48], food: ['hay_block', 'Hay bales', 40] }[t.known && t.known.good]; if (G) add(G[0], G[1], G[2] + (t.known.n || 0) * G[2] / 10, 'goods');
      return o;
    }

    const dug = i => { const d = D(), q = d.q[i], v = d.v[i]; return Math.min(1, Math.max(q ? q / ROCK : 0, v ? v[2] ? 1 : v[0] / size(i, k.ter().ore[i], v[3]) : 0)); }, cut = i => (D().w[i] || 0) / 100;
    function vein(i) { const o = k.ter().ore[i]; if (!o) return null; const v = D().v[i] || [0, 0, 0, 0, 0], s = size(i, o, v[3]); return { k: o, dug: v[2] ? 1 : Math.min(1, v[0] / s), left: Math.max(0, Math.round((s - v[0]) * 10) / 10), y: v[1], end: v[2], found: v[3], shaft: v[4] }; }
    const soon = (t, r) => { let s = 0; for (const i of r.o || []) if (k.ter().ore[i] === 1) s += Math.max(0, open(i, t.tool)); return s; };
    return {
      dug, cut, vein, chests, mine: t => (D().t[t.id] || {}).old || '',
      mark: i => { const d = D(), w = d.w[i]; let n = w ? 1 + Math.floor(w / 25.1) : 0; if (d.q[i] || d.v[i]) n += 5 * Math.ceil(dug(i) * 10) + (d.v[i] ? 100 + (d.v[i][2] ? 100 : 0) + (d.v[i][4] ? 200 : 0) : 0); return n; },
      sites: t => { const r = D().t[t.id]; return r ? { wood: r.wi, stone: r.si, ore: r.o.slice() } : { wood: -1, stone: -1, ore: [] }; },
      load() { ck = null; C = null; const d = D(), o = k.ter().ore; for (const i in d.v) if (d.v[i][3] && !o[i]) o[i] = d.v[i][6] || 1; },
      gather, townEnd(t) { delete D().t[t.id]; },
      year() { const S = k.S(); for (const t of S.tl.slice()) { if (!t.pop) continue; const r = R(t); tools(t, r); ore(t, r); after(t, r); woods(t, r); quarry(t, r); } regrow(); },
      f: {
        wood(v, { t }) { const r = R(t); return v * edge(t) * (r.wt === undefined ? 1 : .5 + .5 * Math.min(1, r.f * 1.5)); },
        stone(v, { t }) { return v * edge(t) * (R(t).sx ? .6 : 1); },
        iron(v, { t }) { return amount(t, 1); }, diamond(v, { t }) { return amount(t, 2); },
        birth(v, { t }) { const r = D().t[t.id]; return r && r.dry && !r.buy && year() - r.dry < 40 ? v * .95 : v; },
        approval(v, { t }) { const r = D().t[t.id]; return r && r.c < .5 ? v - .8 : v; },
        relation(v, { A, B }) { const S = k.S(), d = D(); for (const t of S.tl) { const r = d.t[t.id]; if (!r || !r.buy) continue; const u = T(r.buy); if (u && ((t.clan === A.id && u.clan === B.id) || (t.clan === B.id && u.clan === A.id))) return v + .35; } return v; },
        free(v, { i }) { const d = D(); return v && !(d.q[i] > 8) && !(d.v[i] && d.v[i][1]); }, // nobody builds in a hole
        site(v, { x, y }) { const d = D(); for (const i in d.v) if (d.v[i][2] && Math.abs(i % W - x) < 5 && Math.abs((i / W | 0) - y) < 5) v -= 5; return v; } // an empty mine is no reason to settle
      },
      info: {
        town(t) { if (t.end) return []; const S = k.S(), r = D().t[t.id], o = []; if (!r) return o; const pc = v => `${Math.round(v * 100)}%`;
          if (r.wt) o.push(['Woods', `${pc(r.f)} standing${r.pl ? `, replanting since year ${r.pl}` : ''}`]); if (r.si >= 0) o.push(['Quarry', `${pc(dug(r.si))} dug${r.qd ? `, ${r.qd} finished` : ''}`]); else if (r.qd) o.push(['Quarries', `${r.qd} finished`]);
          const n = r.o.filter(i => k.ter().ore[i] === 1).length, g = r.o.length - n; if (n) { const y = soon(t, r) / Math.max(.1, n * .2); o.push(['Iron', `${n} ${n === 1 ? 'mine' : 'mines'}, good for about ${y > 150 ? 'as long as anyone can plan' : yrs(Math.max(1, Math.round(y / 5) * 5))}`]); } else if (r.dry || r.buy) o.push(['Iron', `${r.dry ? `ran out in year ${r.dry}` : 'none of its own'}${r.buy ? `, bought from {t:${r.buy}}` : ''}`]); if (g) o.push(['Diamonds', `${g} ${g === 1 ? 'mine' : 'mines'}`]);
          if (t.tool > 2) o.push(['Tools', r.c > .85 ? 'in good order' : r.c > .6 ? 'getting worn' : r.c > .35 ? 'mostly blunt' : 'mostly handles']); if (r.old && r.dry) o.push(['The old mine', USES[r.old][1]]); return o; },
        world() { const d = D(), o = []; let e = 0, w = 0, q = 0; for (const i in d.v) if (d.v[i][2]) e++; else if (d.v[i][1]) w++; for (const i in d.q) if (d.q[i] >= ROCK - .2) q++; const c = Object.keys(d.w).length; if (w || e) o.push(['Mines', `${w} working${e ? `, ${e} empty` : ''}${d.nf ? `, ${d.nf} found by accident` : ''}`]); if (q) o.push(['Hills turned into holes', `${q}`]); if (c) o.push(['Woods growing back', `${c} ${c === 1 ? 'patch' : 'patches'}`]); return o; }
      }
    }; }); }
