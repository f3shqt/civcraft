# How modules work (read this and sim.js before writing)
sim.js is the core. Each idea lives in one of four plug-in files: places.js, gods.js, families.js, society.js. ui.js + index.html draw it.
A module file is plain JS, works in browser (after sim.js as a script tag) and Node:

    { const Sim = typeof module !== 'undefined' ? require('./sim.js') : window.Sim;   // block scope, so names do not clash
      Sim.use('places', k => { const { rnd, has, pick, log, at, because, life } = k;   // k = kit(): see function kit() in sim.js for everything
        return { load() { const S = k.S(); S.places = S.places || {...}; },            // runs after create AND load: set defaults for new worlds and old saves
                 year() {}, month() {}, born(b, m, fa) {}, died(p, t, why) {}, married(a, b) {}, moved(p, from, to) {}, townStart(t, i) {}, townEnd(t) {},
                 built(b, i) {}, event(e) {}, nudge({ k, i, t, m, ev }) {}, fight({ A, B, win, lose, dead }) {}, split({ from, to, t }) {},
                 f: { birth(v, { p, t }) {}, death(v, { p, t, a }) {}, opinion(v, { p, o }) {}, marry(v, { p, c }) {}, discover(v, { p, t }) {}, crop(v, { t }) {}, wood(v, { t }) {}, stone(v, { t }) {},
                      vote(v, { p, c, t }) {}, approval(v, { t, l }) {}, hire(v, { p, k, t, l }) {}, loyalty(why, { t, s }) {}, relation(v, { A, B, r }) {}, disaster(v, { kind, t }) {} } }; }); }

Rules
- S, idx, own, ter change when a world loads: always call k.S(), k.idx() ... inside functions, never keep them.
- Module instances must share nothing at file level that changes: Sim.make() runs a second world beside the first.
- Save only plain JSON in S (S.<module>.*, p.*, t.*). Several towns times 480 years: cap every list. Whole save must stay under 1.8 MB after 3000 years; your module's share under 120 KB.
- Randomness: use k.rnd/has/pick/ri only, never Math.random. When looping over people or towns first call k.seedAt(p.u or t.u, S.m, <a number of your own>), so a nudge in one place does not reshuffle another. Filters (f:) must not use randomness.
- Everything that happens is log(importance 1..3, kind, sentence, at(town, { ty: 'exacttype', P: [people ids], T: [other town ids], C: [clan ids], by: [event ids that led to it], w: 'the number that tipped it, in words' })).
  kinds: life craft town clan faith tool lost build hard wild trade vote gov job god. ALWAYS give ty, and by + w whenever there is a cause: because(t or clan, 'type', ...) finds recent ones; log() returns the event, keep e.id to link later.
- Importance: 3 rare and world-changing, 2 worth a morning report, 1 detail. Use k.cool('name', years) so one kind of line does not repeat. Dry, plain, slightly funny British voice; British spelling; no em dashes; nothing gory or sad for its own sake. Vary with k.say(key, [..]).
- hook 'died' runs while the person is still in idx and about to be removed. Do not kill, move or marry people inside person hooks; do it in month() or year().
- Speed: your month() under 0.1 ms and year() under 3 ms on average at 650 people. Avoid S.people.filter inside loops over people.
- Player-facing data: put what the screens should show in k-independent functions on the module's returned object: `info: { person(p) -> [[label, text]], town(t) -> [[label, text]], clan(c) -> [[label, text]], world() -> [[label, text]] }`. Return only rows that have something to say, short text, plain words, no HTML; use {p:id} {t:id} {c:id} {f:id} inside text where a clickable name should go. The screens call Sim.mod('places').info.
- Map sprites: tell the UI owner what new building kinds or tile marks exist by documenting them at the top of your file (kind, where stored, what it should look like).
- You own only your file. If you need a new hook in sim.js, add a single small line with the Edit tool (others are editing it at the same moment: re-read first, never rewrite or reformat the file) and list it in your report. Never edit another module.
- Test alone: node -e with your file only, and `node batch.js 12 480` for balance. Write test_<module>.js asserting your rules actually fire (count them over 10+ seeds), save/load gives an identical continuation, and S has no NaN. Two CPU cores are shared by five agents: short runs, timeouts, no parallel jobs.
- Keep the world's balance: about 500-750 people at year 480, 4-9 clans, biggest clan under 40% of towns, 0-5 fights. Each new effect should be a lean, not a shove.
