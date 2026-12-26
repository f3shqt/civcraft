// Pages: what the Minecraft books say. A port of ref/ui.js without any HTML: plain objects in, plain objects out. Owner CLIENT.
/* Pages.page(kind, arg) -> { title, sub, b: [block] }.  Blocks:
     { k:'p', t, dim }                      a paragraph
     { k:'h', t }                           a heading
     { k:'dl', r:[[label, text]] }          facts
     { k:'ev', y, t, big, x, z, why }       something that happened; why = event id to ask about, x z = tile to fly to
     { k:'row', o, id, col, t, s, n }       a person, town, clan or belief to open
     { k:'mt', l, v, w }                    a meter, v 0..100, w = the words for it
     { k:'bar', b:[{ t, a, arg, on }] }     buttons: a 'open' (kind id), 'act' (verb arg), 'follow' (id), 'go' (x z)
     { k:'find', t }                        a box to type a name in
   Links inside text: {p:12|Edda Wren}. Pages.act(verb, arg) -> a sentence to show. Pages.hud() -> the few words on screen. Pages.map() -> towns, clans, roads and who owns what. */
{ const node = typeof module !== 'undefined' && typeof require === 'function', G = typeof window !== 'undefined' ? window : typeof globalThis !== 'undefined' ? globalThis : {};
  const Sim = node ? require('../../../src/rules/sim.js') : G.Sim, W = Sim.W;
  const City = () => { try { return node ? require('../../../src/city/city.js') : G.City; } catch (e) { return null; } };
  const MON = ['January', 'February', 'March', 'April', 'May', 'June', 'July', 'August', 'September', 'October', 'November', 'December'];
  const PLUGS = ['places', 'gods', 'families', 'society', 'stock', 'homes', 'works', 'walls', 'trails'];
  let S = null;
  const cap = s => String(s).replace(/^./, c => c.toUpperCase()), nS = (n, w) => n + ' ' + w + (n === 1 ? '' : 's');
  const mod = n => { try { return Sim.mod(n) || null; } catch (e) { return null; } };
  const nm = id => { try { const f = mod('families'), d = S.dead[id], p = Sim.idx().get(id) || (d && Object.assign({}, d, { id })), n = f && f.full && p && f.full(p); if (typeof n === 'string' && n) return n; } catch (e) { /* plain name will do */ } return Sim.name(id); };
  const lk = (k, id, n) => '{' + k + ':' + id + '|' + String(n).replace(/[{}|]/g, '') + '}';
  const P = id => id && (Sim.idx().has(id) || S.dead[id]) ? lk('p', id, nm(id)) : id ? 'someone forgotten' : '';
  const T = id => S.towns[id] ? lk('t', id, S.towns[id].n) : 'a lost town', C = id => S.clans[id] ? lk('c', id, S.clans[id].n) : 'a lost clan', F = id => S.faiths[id] ? lk('f', id, S.faiths[id].n) : 'nothing in particular';
  const TOKEN = /\{([ptcf]):(\d+)\}/g, rich = t => String(t).replace(TOKEN, (_, k, id) => (k === 'p' ? P : k === 't' ? T : k === 'c' ? C : F)(+id));
  const plain = t => rich(t).replace(/\{[ptcf]:\d+\|([^}]*)\}/g, '$1');
  const hasWhy = e => !!(e.id && (e.w || (e.by && e.by.length)));
  const ev = e => ({ k: 'ev', y: e.y, t: plain(e.t), big: e.i > 2 ? 1 : 0, x: e.x === undefined ? -1 : e.x, z: e.z === undefined ? -1 : e.z, why: hasWhy(e) ? e.id : 0 });
  const h = t => ({ k: 'h', t }), p = (t, dim) => ({ k: 'p', t: String(t), dim: dim ? 1 : 0 }), bar = (...b) => ({ k: 'bar', b: b.filter(Boolean) }), btn = (t, a, arg, on) => ({ t, a, arg: String(arg), on: on ? 1 : 0 });
  const mt = (l, v, w) => ({ k: 'mt', l, v: Math.max(0, Math.min(100, Math.round(v))), w });
  const dl = o => { const by = new Map(); for (const [a, b] of o) if (b) by.set(a, by.has(a) ? by.get(a) + '\n' + b : String(b)); return by.size ? [{ k: 'dl', r: Array.from(by) }] : []; };
  const SKIP = { town: /^(Prayer|Odd law)$/, clan: /^(Their story of|What the \{c:)/, world: /^Prayers$/ };
  function rows(kind, o) { const out = []; for (const n of PLUGS) try { const f = mod(n), g = f && f.info && f.info[kind], L = g && g(o); if (Array.isArray(L)) for (const r of L) if (Array.isArray(r) && r[0] && !(SKIP[kind] && SKIP[kind].test(r[0])) && r[1] !== undefined && r[1] !== null && r[1] !== '') out.push([plain(r[0]), rich(r[1])]); } catch (e) { /* that part has nothing to say */ } return out; }
  const happened = (f, title, n) => { const L = []; for (let i = S.log.length; i-- && L.length < n;) if (f(S.log[i])) L.push(ev(S.log[i])); return L.length ? [h(title), ...L] : []; };
  const feel = v => v > 75 ? 'well loved' : v > 58 ? 'liked' : v > 42 ? 'put up with' : v > 28 ? 'grumbled about' : 'close to being thrown out';
  const mood = v => v > 75 ? 'happy to belong' : v > 50 ? 'fine with it' : v > 30 ? 'restless' : 'thinking of leaving';
  const job = q => { const t = S.towns[q.town], a = Sim.age(q); if (t.ld === q.id) return cap(Sim.GOV[t.gov][2]) + ' of ' + t.n + ', ' + feel(t.ap); if (q.j) return cap(Sim.JOBS[q.j].n) + ', ' + (q.sk > .75 ? 'very good at it' : q.sk > .45 ? 'good at it' : q.sk > .3 ? 'getting there' : 'not very good yet') + (q.boss && Sim.name(q.boss) ? '. Hired by ' + P(q.boss) : ''); return a < 14 ? 'Being a child' : a > 68 ? 'Resting, mostly' : 'Farming'; };
  const prow = q => ({ k: 'row', o: 'p', id: q.id, col: S.clans[q.clan].col, t: nm(q.id), s: q.note ? cap(String(q.note).replace(/^who /, '')) : cap(Sim.GOALS[q.g]), n: String(Math.floor(Sim.age(q))) });
  const crow = c => { const L = S.tl.filter(t => t.clan === c.id); return { k: 'row', o: 'c', id: c.id, col: c.col, t: c.n, s: L.map(t => t.n).join(', '), n: String(L.reduce((a, t) => a + t.pop, 0)) }; };
  const frow = f => ({ k: 'row', o: 'f', id: f.id, col: f.col, t: f.n, s: cap(f.creed), n: f.c ? String(f.c) : 'gone' });

  /* life lists hold only a year and a sentence: find the event each came from, so it can answer "Why?" too */
  const words = t => { const o = {}; for (const w of plain(t).toLowerCase().split(/[^a-z\u00c0-\u024f]+/)) if (w.length > 3) o[w] = 1; return o; };
  function lifeOf(id, bio) {
    const by = {}, used = {}; for (const e of S.log) if (e.P && e.P.indexOf(id) >= 0 && hasWhy(e)) (by[e.y] = by[e.y] || []).push(e);
    return bio.map(b => { const o = { y: b[0], t: cap(b[1]), i: 1 }; let best = null, bs = 0; if (by[b[0]]) { const w = words(b[1]); for (const e of by[b[0]]) { if (used[e.id]) continue; let n = 0; for (const x in words(e.t)) if (w[x]) n++; if (n > bs) { bs = n; best = e; } } } if (best) { used[best.id] = 1; o.id = best.id; o.by = best.by; o.w = best.w; o.x = best.x; o.z = best.z; } return ev(o); }); }

  /* ---------- the five kinds of thing ---------- */
  function person(id) {
    const q = Sim.idx().get(id), d = S.dead[id]; if (!q && !d) return { title: 'Forgotten', sub: '', b: [p('Nobody remembers this person any more.')] };
    if (!q) { const kids = Array.from(Sim.idx().values()).filter(k => k.mo === id || k.fa === id).map(k => k.id).concat(Object.keys(S.dead).filter(i => S.dead[i].mo === id || S.dead[i].fa === id).map(Number));
      return { title: nm(id), sub: d.away ? 'Went out in year ' + (Math.floor(d.d / 12) + 1) + ' and has not come back yet' : 'Year ' + Math.max(1, Math.floor(d.b / 12) + 1) + ' to ' + (Math.floor(d.d / 12) + 1), b: [p('Of the ' + C(d.c) + '.' + (d.b < 0 ? ' Arrived grown up.' : '') + (d.note ? ' Remembered as ' + String(d.note).replace(/^who/, 'the one who') + '.' : '')), ...dl([['Parents', [d.mo, d.fa].filter(Boolean).map(P).join(' and ')], ['Children', kids.slice(0, 9).map(P).join(', ')], ...rows('person', Object.assign({}, d, { id, away: Array.isArray(d.away) ? d.away : undefined }))]), ...(d.bio && d.bio.length ? [h('Life'), ...lifeOf(id, d.bio).slice(0, 20)] : [])] }; }
    const tr = Object.keys(Sim.TRAITS).filter(k => q.tr[k] < .3 || q.tr[k] > .68).map(k => Sim.TRAITS[k][q.tr[k] > .5 ? 1 : 0]), o = []; for (let i = 0; i < q.op.length; i += 2) if (Sim.idx().has(q.op[i])) o.push([q.op[i], q.op[i + 1]]); o.sort((a, b) => b[1] - a[1]); const it = S.items.filter(i => i.h === id);
    return { title: nm(id), sub: Math.floor(Sim.age(q)) + ' years old, ' + S.towns[q.town].n, b: [p((tr.length ? cap(tr.join(', ')) + '. ' : 'Even-tempered. ') + cap(Sim.GOALS[q.g]) + (q.gd ? ', and managed it' : '') + '.'), bar(btn('Follow', 'follow', id)),
      ...dl([['Home', T(q.town)], ['Work', job(q)], ['Clan', C(q.clan)], ['Partner', P(q.sp)], ['Parents', [q.mo, q.fa].filter(Boolean).map(P).join(' and ')], ['Children', q.kids.map(P).join(', ')], ['Likes', o.filter(x => x[1] > 25 && x[0] !== q.sp).slice(0, 4).map(x => P(x[0])).join(', ')], ["Can't stand", o.filter(x => x[1] < -30).slice(-3).map(x => P(x[0])).join(', ')], ['Believes in', F(q.f)], ['Can make', q.k ? Sim.TOOLS[q.k] + ' tools' : 'very little'], ['Taste', q.ta && q.ta.m ? q.ta.m + ' houses' : ''], ['Carries', it.map(i => i.name + ' (made by ' + i.by + ', year ' + i.y + ')').join('; ')], ...rows('person', q)]),
      h('Life so far'), ...lifeOf(id, q.bio).reverse().slice(0, 14)] }; }
  function town(id) {
    const t = S.towns[id]; if (!t) return { title: 'Forgotten', sub: '', b: [p('There was a town here once, or perhaps there was not.')] }; const c = S.clans[t.clan], here = e => e.T && e.T.indexOf(id) >= 0;
    if (t.end) return { title: t.n, sub: 'Abandoned in year ' + t.end, b: [p(nS(t.peak, 'person').replace('persons', 'people') + ' lived there at its height.'), ...dl(rows('town', t)), ...happened(here, 'What happened here', 20)] };
    const R = S.people.filter(q => q.town === id).sort((a, b) => (b.note ? 1 : 0) - (a.note ? 1 : 0) || a.b - b.b), tr = deals(t), J = Object.keys(Sim.JOBS).map(k => [k, R.filter(q => q.j === k)]).filter(x => x[1].length), laws = (Array.isArray(t.laws2) ? t.laws2 : []).filter(l => l && (l.text || typeof l === 'string'));
    return { title: t.n, sub: nS(t.pop, 'person').replace('persons', 'people') + ', founded in year ' + t.y0, b: [...(t.hungry > 1 ? [p('They are going hungry.')] : []), bar(btn('Go there', 'go', t.x + ' ' + t.y)), ...prayerRows(t.id),
      ...dl([['Run by', t.gov ? Sim.GOV[t.gov][0] : ''], ['Leader', t.ld ? P(t.ld) : 'nobody'], ['Clan', C(c.id) + (c.seat === id ? ', who decide things here' : '')], ['Tools', Sim.TOOLS[t.tool]], ['Mostly believes', F(t.f)], ['Food', t.pop ? (t.food / t.pop / .85 * 12).toFixed(0) + ' months in store' : ''], ['Stores', ['wood', 'stone', 'iron', 'diamond'].map(g => Math.floor(t[g]) + ' ' + g).join(', ')], ['Trades with', tr.map(x => T(x[0].id) + (x[1].ban ? ' (stopped)' : '')).join(', ')], ...rows('town', t)]),
      ...(t.ld ? [mt('The leader is', t.ap, feel(t.ap))] : []), ...(c.seat !== id && t.loy !== undefined ? [mt('About the ' + c.n + ', they are', t.loy, mood(t.loy))] : []), ...(t.gini > .02 ? [mt('Wealth is', 100 - Math.min(100, t.gini * 150), t.gini > .46 ? 'mostly in a few hands' : t.gini > .33 ? 'uneven' : 'shared fairly evenly')] : []),
      ...(laws.length ? [h('Odd laws'), ...laws.slice(-6).reverse().map(l => p(rich(l.text || l)))] : []), ...happened(here, 'What happened here', 10), ...(J.length ? [h('Jobs'), ...dl(J.map(([k, L]) => [cap(Sim.JOBS[k].n), L.map(q => P(q.id)).join(', ')])), p('Everyone else farms.', 1)] : []), h('Who lives here'), ...R.slice(0, 30).map(prow)] }; }
  function clan(id) {
    const c = S.clans[id]; if (!c) return { title: 'Forgotten', sub: '', b: [] }; const L = S.tl.filter(t => t.clan === id), rl = Object.keys(S.rel).filter(k => k.split('|').map(Number).indexOf(id) >= 0).map(k => [S.clans[k.split('|').map(Number).find(x => x !== id)], S.rel[k]]).filter(x => x[0] && !x[0].end).sort((a, b) => b[1].v - a[1].v), w = r => r.ally ? 'sworn friends' : r.ban ? 'not speaking' : r.v > 25 ? 'friendly' : r.v < -18 ? 'tense' : 'polite';
    return { title: 'The ' + c.n, sub: 'Since year ' + c.y + (c.end ? ', gone since year ' + c.end : ''), b: [...(c.from && S.clans[c.from] ? [p('They split from the ' + C(c.from) + '.')] : []), ...dl([['Speaks for them', P(c.lead)], ['Decided in', !c.end && c.seat ? T(c.seat) : ''], ['Towns', L.map(t => T(t.id)).join(', ')], ...rows('clan', c)]),
      ...(L.length > 1 ? [h('Do the towns want to stay?'), ...L.filter(t => t.id !== c.seat).map(t => mt(T(t.id), t.loy === undefined ? 65 : t.loy, mood(t.loy === undefined ? 65 : t.loy)))] : []), ...taleList(id), ...(rl.length ? [h('Neighbours'), ...rl.map(([o, r]) => ({ k: 'row', o: 'c', id: o.id, col: o.col, t: o.n, s: '', n: w(r) }))] : []), ...happened(e => (e.C && e.C.indexOf(id) >= 0) || String(e.t).indexOf(c.n) >= 0, 'What happened to them', 25)] }; }
  function faith(id) { const f = S.faiths[id]; if (!f) return { title: 'Forgotten', sub: '', b: [] }; return { title: f.n, sub: f.c + ' believers' + (f.max > f.c ? ', once ' + f.max : ''), b: [p('They say ' + f.creed + '.'), ...dl([['Began', 'year ' + f.y + ', with ' + (P(f.bi) || f.by)], ['Because', rich(f.why || '')], ['Came from', f.from && S.faiths[f.from] ? F(f.from) : ''], ['Rules', f.te.map(t => cap(Sim.TENETS[t])).join('\n')]]), ...(f.at >= 0 ? [bar(btn('See where it began', 'go', f.at % W + ' ' + (f.at / W | 0)))] : [])] }; }

  /* ---------- why did that happen? ---------- */
  function why(id) {
    let e = Sim.event(id); const b = [], seen = {}; if (!e) return { title: 'Why did that happen?', sub: '', b: [p('The rest is lost to time.', 1)] };
    for (let n = 0; n <= 6; n++) {
      seen[e.id] = 1; const all = (e.by || []).filter(x => !seen[x]), L = all.map(x => Sim.event(x)).filter(Boolean), stop = n === 6 || !L.length, q = ev(e); q.why = 0; q.big = n ? 0 : 1; if (n) b.push({ k: 'arrow', t: 'because' }); b.push(q); if (e.w) b.push(p('What tipped it: ' + rich(e.w) + '.', 1));
      if (!stop && L.length > 1) { b.push(p('More than one thing led here. The first is next. Also:', 1)); for (const x of L.slice(1)) b.push(ev(x)); }
      if (stop) { if (all.length > L.length || (e.by && e.by.length && !all.length)) b.push(p('The rest is lost to time.', 1)); else if (L.length) b.push(bar(btn('It goes back further. Keep going', 'open', 'why ' + L[0].id))); else if (n || !e.w) b.push(p('Nothing earlier explains it.', 1)); break; }
      e = L[0]; }
    return { title: 'Why did that happen?', sub: 'Newest first', b }; }

  /* ---------- prayers, tales, trade ---------- */
  function deals(t) { const o = []; for (const k in S.rt) { const q = k.split('|').map(Number); if (q[0] === t.id || q[1] === t.id) { const u = S.towns[q[0] === t.id ? q[1] : q[0]]; if (u && !u.end) o.push([u, S.rt[k]]); } } return o.sort((x, y) => y[1].v - x[1].v); }
  const prayers = () => { const L = S.gods && S.gods.prayers; return Array.isArray(L) ? L.filter(q => q && q.text && q.state === 'open' && S.towns[q.t] && !S.towns[q.t].end && !(q.until < Sim.year())) : []; };
  const prayerRows = t => { const L = prayers().filter(q => !t || q.t === t); return L.length ? [h(L.length > 1 ? 'They are asking for things' : 'They are asking for something'), ...L.slice(t ? -4 : -12).reverse().map(q => ({ k: 'row', o: 'pray', id: q.id, col: S.clans[S.towns[q.t].clan].col, t: plain(q.text), s: S.towns[q.t].n + (q.until ? ', until the end of year ' + q.until : ''), n: '' }))] : []; };
  const tales = () => { const L = S.society && S.society.tales; return Array.isArray(L) ? L.filter(t => t && t.textA) : []; };
  const taleList = c => { const L = tales().filter(t => !c || t.a === c || t.b === c).slice(-8).reverse(), b = []; for (const t of L) { b.push(p((t.k === 'fight' ? 'The fight' : t.k === 'split' ? 'The parting' : 'The falling out') + ' of year ' + t.y + ', told twice.', 1)); for (const [k, x] of [[t.a, t.textA], [t.b, t.textB]]) if (x) b.push({ k: 'dl', r: [['The ' + (S.clans[k] ? S.clans[k].n : 'others') + ' say', rich(x)]] }); } return b.length ? [h('Two sides of the story'), ...b] : []; };
  function pray(id) { const q = prayers().find(x => x.id === id), t = q && S.towns[q.t]; if (!t) return { title: 'A prayer', sub: '', b: [p('They have stopped asking.')] }; const g = gods().find(x => x[0] === q.want);
    return { title: 'A prayer', sub: t.n, b: [p(rich(q.text)), ...(g ? [p(g[0] === 'settle' ? 'To answer, choose the nudge, then click empty land near ' + t.n + '.' : 'To answer, choose the nudge, then click ' + t.n + '.', 1), bar(btn(g[1], 'nudge', g[0] + ' ' + t.x + ' ' + t.y), btn('Go there', 'go', t.x + ' ' + t.y))] : [bar(btn('Go there', 'go', t.x + ' ' + t.y))]), p('Nobody will know if you do nothing. They may wonder.', 1)] }; }

  /* ---------- the chapters of the big book ---------- */
  const FIL = [['big', 'Big moments', e => e.i > 1], ['pol', 'Politics', e => ['vote', 'gov', 'job', 'clan'].indexOf(e.k) >= 0], ['faith', 'Beliefs', e => e.k === 'faith'], ['life', 'People', e => ['life', 'craft', 'job'].indexOf(e.k) >= 0], ['all', 'Everything', () => true]];
  function story(f) { const x = FIL.find(q => q[0] === f) || FIL[0], L = S.log.filter(x[2]).slice(-70).reverse(); return { title: 'The story so far', sub: 'Year ' + Sim.year(), b: [...prayerRows(0).slice(0, 4), { k: 'bar', b: [...FIL.map(q => btn(q[1], 'open', 'story ' + q[0], q === x)), btn('Tales', 'open', 'tales 0')] }, ...(L.length ? L.map(ev) : [p('Nothing yet.', 1)])] }; }
  function clans() { const seen = {}, l = []; for (const t of S.tl) if (!seen[t.clan]) { seen[t.clan] = 1; l.push(S.clans[t.clan]); } const R = l.map(crow).sort((a, b) => b.n - a.n), gone = Object.values(S.clans).filter(c => c.end).slice(-12).reverse(); return { title: 'Clans', sub: nS(R.length, 'clan'), b: [...R, h('Gone'), ...(gone.length ? gone.map(c => ({ k: 'row', o: 'c', id: c.id, col: c.col, t: c.n, s: '', n: c.y + ' to ' + c.end })) : [p('Every clan that ever lived is still here.', 1)])] }; }
  function towns() { return { title: 'Towns', sub: nS(S.tl.length, 'town'), b: S.tl.slice().sort((a, b) => b.pop - a.pop).map(t => ({ k: 'row', o: 't', id: t.id, col: S.clans[t.clan].col, t: t.n, s: 'The ' + S.clans[t.clan].n + ', since year ' + t.y0, n: String(t.pop) })) }; }
  function people(q) { q = String(q || '').toLowerCase(); const L = S.people.filter(x => !q || String(x.n).toLowerCase().indexOf(q) === 0 || nm(x.id).toLowerCase().indexOf(q) >= 0).sort((a, b) => (b.note ? 1 : 0) - (a.note ? 1 : 0) || a.b - b.b); return { title: 'People', sub: S.people.length + ' alive', b: [p(S.nid + ' have lived here. Start with the two who came first: ' + P(1) + ' and ' + P(2) + '.', 1), { k: 'find', t: q }, ...(L.length ? L.slice(0, 40).map(prow) : [p('Nobody alive has that name.', 1)])] }; }
  function faiths() { const L = Object.values(S.faiths), live = L.filter(f => f.c).sort((a, b) => b.c - a.c), gone = L.filter(f => !f.c); return { title: 'Beliefs', sub: '', b: [...(live.length ? live.map(frow) : [p('Nobody believes in anything yet. Something strange has to happen first, and you have lightning.', 1)]), ...(gone.length ? [h('Forgotten'), ...gone.slice(-12).reverse().map(frow)] : [])] }; }
  function world() { const g = mod('gods'); let l = null; try { l = g && g.without && g.last && g.last() || null; } catch (e) { l = null; }
    return { title: 'World', sub: 'World number ' + S.seed, b: [...(l ? [h('Without you'), p('See how things would have gone if you had left ' + (l.town || 'them') + ' alone in year ' + l.y + '.'), bar(btn('Now', 'open', 'without 0'), btn('20 years on', 'open', 'without 20'), btn('100 years on', 'open', 'without 100'))] : []),
      h('Time'), p('At 1 minute per year, 8 hours is about 480 years.'), bar(btn('Skip 10 years', 'act', 'skip 10'), btn('Skip 100 years', 'act', 'skip 100')), h('Fighting'), p(S.fight ? 'Clans may fight if it ever comes to that.' : 'Clans argue, and leave it there.'), bar(btn(S.fight ? 'Stop them fighting' : 'Let them fight', 'act', 'fight ' + (S.fight ? 0 : 1))), ...(w => w.length ? [h('What there is to know'), ...dl(w)] : [])(rows('world'))] }; }
  function without(r) { // r: the answer of Sim.mod('gods').without, worked out by the Java side
    const a = r.here || {}, b = r.there || {}, L = [['People', a.pop, b.pop], ['Towns', a.towns, b.towns], ['Clans', a.clans, b.clans], ['Beliefs', a.faiths, b.faiths]]; return { title: 'Without you', sub: 'Year ' + r.y, b: [p('The same world, run again from just before.', 1), { k: 'dl', r: L.filter(x => x[1] !== undefined).map(x => [x[0], x[1] + ' with you, ' + x[2] + ' without']) }, h('Without you'), ...(r.lines || []).map(x => p(plain(x)))] }; }

  /* ---------- the morning report ---------- */
  const tally = () => { let tool = 0; const c = {}; for (const t of S.tl) { tool = Math.max(tool, t.tool); c[t.clan] = 1; } return { y: Sim.year(), pop: S.people.length, nid: S.nid, nd: S.nd, tl: S.tl.length, cl: Object.keys(c).length, tool }; };
  function report(m) {
    const n = tally(), Y = n.y - m.y, E = S.log.filter(e => e.y >= m.y && e.i > 1), seen = {}, L = [], span = Math.max(1, Y) / 9;
    for (let k = 0; k < 9; k++) { let best = null, bs = 0; for (const e of E) { if (e.y < m.y + k * span || (k < 8 && e.y >= m.y + (k + 1) * span) || L.indexOf(e) >= 0) continue; const w = (e.i > 2 ? 3 : 1.4) * (/met for the first/.test(e.t) ? .25 : 1) / (1 + (seen[e.k] || 0) * .7); if (w > bs) { bs = w; best = e; } } if (best) { L.push(best); seen[best.k] = (seen[best.k] || 0) + 1; } }
    L.sort((a, b) => a.y - b.y); const df = n.pop - m.pop;
    return { title: Y >= 100 ? 'A great deal has happened' : 'While you were away', sub: 'Year ' + m.y + ' to year ' + n.y, b: [{ k: 'dl', r: [['People', n.pop + ', ' + (df >= 0 ? 'up ' : 'down ') + Math.abs(df)], ['Towns', n.tl + ', from ' + m.tl], ['Clans', n.cl + ', from ' + m.cl]] }, p((n.nid - m.nid) + ' people were born or arrived and ' + (n.nd - m.nd) + ' died.' + (n.tool > m.tool ? ' They went from ' + Sim.TOOLS[m.tool] + ' to ' + Sim.TOOLS[n.tool] + (n.tool ? ' tools' : '') + '.' : '')), ...(L.length ? L.map(ev) : [p('It was quiet. Nothing much happened.')]), bar(btn('Back to the world', 'close', ''))] }; }

  /* ---------- what stands where, and who made it so ---------- */
  function info(x, y, z) { const c = City(), q = c && c.info ? c.info(x, y, z) : null; if (!q) return { title: 'Somewhere', sub: '', b: [] }; const b = []; for (const w of q.why || []) b.push({ k: 'ev', y: w.y || 0, t: plain(w.t), big: 0, x: -1, z: -1, why: w.e || 0 });
    const who = (q.people || []).map(i => Sim.idx().get(+(i && i.id || i))).filter(Boolean); return { title: plain(q.title || 'Somewhere'), sub: q.t && S.towns[q.t] ? S.towns[q.t].n : '', kind: q.kind, b: [...b, ...(who.length ? [h('Who lives here'), ...who.map(prow)] : []), ...(q.t && S.towns[q.t] ? [bar(btn('About ' + S.towns[q.t].n, 'open', 't ' + q.t))] : [])] }; }

  /* ---------- doing things ---------- */
  const GOD = [['lightning', 'Lightning', 'Click somewhere to strike it.'], ['harvest', 'Good harvest', 'Click a town to bless its fields.'], ['people', 'Send people', 'Click a town for wanderers, or empty land for a new clan.'], ['settle', 'Settle here', 'Click empty land. The nearest town will send families.'], ['star', 'Falling star', 'Click where it should land.']];
  const gods = () => GOD.filter(g => Sim.power && Sim.power[g[0]]);
  function act(verb, arg) { S = Sim.S(); if (typeof arg === 'string' && arg[0] === '"') arg = JSON.parse(arg); if (verb === 'nudge') { const a = String(arg).split(' '), f = Sim.power[a[0]], m = f ? f(+a[1]) : 'Nobody knows how to do that.'; return typeof m === 'string' ? plain(m) : 'Done.'; } if (verb === 'fight') { S.fight = +arg ? 1 : 0; return S.fight ? 'They may fight now. They probably will not.' : 'No more fighting.'; } return 'Nothing happened.'; }

  /* ---------- the few words on screen, and the map ---------- */
  function hud() { S = Sim.S(); let n = null; for (let i = S.log.length; i-- && i > S.log.length - 60;) if (S.log[i].i > 1) { n = S.log[i]; break; } return { y: Sim.year(), mo: MON[S.m % 12], m: S.m, pop: S.people.length, pr: prayers().length, news: n ? ev(n) : null, eid: n ? n.id : 0, tally: tally(), gods: gods() }; }
  function map() { S = Sim.S(); const own = Sim.own(), o = [], v = []; for (let i = 0; i < own.length;) { let j = i; while (j < own.length && own[j] === own[i]) j++; o.push(own[i] || 0, j - i); i = j; }
    for (let i = 0; i < own.length;) { const a = (own[i] || S.bl[i] || S.rd[i]) ? 1 : 0; let j = i + 1; while (j < own.length && ((own[j] || S.bl[j] || S.rd[j]) ? 1 : 0) === a) j++; v.push(a, j - i); i = j; }
    const seen = {}, cl = []; for (const t of S.tl) if (!seen[t.clan]) { seen[t.clan] = 1; const c = S.clans[t.clan]; cl.push([c.id, c.n, c.col]); }
    return { own: o, vis: v, towns: S.tl.map(t => [t.id, t.n, t.x, t.y, t.pop, t.clan, S.clans[t.clan].seat === t.id ? 1 : 0, t.f || 0, t.loy === undefined ? 65 : Math.round(t.loy), t.hungry || 0]), clans: cl, faiths: Object.values(S.faiths).filter(f => f.c).map(f => [f.id, f.n, f.col]), routes: Object.keys(S.rt).map(k => { const q = k.split('|').map(Number); return [q[0], q[1], Math.round(S.rt[k].v || 0), S.rt[k].ban ? 1 : 0, S.rt[k].sea ? 1 : 0]; }).filter(r => S.towns[r[0]] && !S.towns[r[0]].end && S.towns[r[1]] && !S.towns[r[1]].end) }; }

  /** who works at what, for the figures in the world */
  function folk() { return { b: [], p: S.people.map(q => [q.id, q.clan, q.town && S.towns[q.town] && S.towns[q.town].ld === q.id ? 'leader' : q.j ? Sim.JOBS[q.j].n : Sim.age(q) < 14 ? 'child' : 'farmer']) }; }
  /** roughly where somebody is, for flying to them before their figure has arrived */
  function where(id) { const q = Sim.idx().get(+id), t = q && S.towns[q.town]; if (!t) return {}; let i = q.h >= 0 && S.bl[q.h] ? q.h : t.x + t.y * W; if (i === t.x + t.y * W) for (const k in S.bl) { const b = S.bl[k]; if (b && b.k === 'house' && b.t === t.id && (b.f === q.id || (q.sp && b.f === q.sp))) { i = +k; break; } } return { x: i % W * 16 + 8, z: (i / W | 0) * 16 + 8 }; }

  const KIND = { p: a => person(+a), t: a => town(+a), c: a => clan(+a), f: a => faith(+a), why: a => why(+a), pray: a => pray(+a), story, clans, towns, people, faith: faiths, world, tales: () => ({ title: 'Tales', sub: 'Both sides are sure', b: taleList(0).length ? taleList(0) : [p('Nobody has fallen out badly enough yet.', 1)] }), info: a => { const q = String(a).split(' ').map(Number); return info(q[0], q[1], q[2]); }, report: a => report(JSON.parse(a)), without: a => without(JSON.parse(a)), hud, map, folk, where };
  KIND.tally = () => tally();
  const page = (kind, arg) => { S = Sim.S(); if (!KIND[kind]) return { title: 'Blank page', sub: '', b: [p('Nobody has written this one yet.')] }; return KIND[kind](arg); };
  const Pages = { page, act, hud, map, tally: () => { S = Sim.S(); return tally(); }, plain: t => { S = Sim.S(); return plain(t); } };
  if (node) module.exports = Pages; else G.Pages = Pages; }
