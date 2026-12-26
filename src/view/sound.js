/* Sound: quiet generated ambience and a sparse tune per clan. Web Audio only, no files. Off until tapped.

   Sound.toggle()            call from a real tap. Returns true if now on. Sound.on() tells the state.
   Sound.update({ zoom, center, season, hour, near, events, right, rain, clan, sim })   about 4 times a second; everything is optional.
     zoom    0 whole map .. 1 standing in the street
     center  {x, z} in blocks, what the camera looks at
     season  0 spring, 1 summer, 2 autumn, 3 winter (fractions fine). Default: the month in the sim
     hour    0..24. Default 11
     right   {x, z} unit vector on the ground towards the right of the screen, for left and right ears. Default: from Engine.cam().yaw
     rain    0..1 if the picture shows rain. Default: Engine.weather(), or else showers of its own in wet years (Sound.rain tells how hard)
     near    [{k, x, z, n}] extra things to hear, in blocks. k = forge market mill mine build farm shrine temple hall dock house
     events  events as the sim logs them. Default: read from Sim.S().log
     clan    clan id for the tune. Default: whoever owns the ground in view
   Sound.scene({ level: 'far' | 'mid' | 'street', x, z, town, season, hour, speed, paused }) and Sound.event(e): the same thing the way GUI says it.
     Both go into one picture; whatever was said last counts. Events are read from the log anyway and never rung twice.
   Sound.volume(0..1) is Sound.set('master', v).
   Sound.set('master' | 'ambience' | 'music', 0..1), Sound.get(name), Sound.wanted() (was it on last time), Sound.info() (one plain line)
   Sound.theme(id) -> what a clan sounds like. Sound.play(name) -> try one sound. Sound.offline(seconds, script) -> AudioBuffer, for tests.

   How it stays cheap: every sound is worked out once, in a worker, into a small buffer. After that the browser only plays buffers
   at different volumes and speeds: no oscillators, no reverb, at most 8 loops and 14 short sounds at a time. */
(function (root) {
'use strict';

/* ================================================================ the sounds themselves: pure sums, runs in a worker */
function Baker() {
  const R = 24000, TAU = Math.PI * 2;
  let s = 1; const rnd = () => { s = (s + 0x6D2B79F5) | 0; let t = Math.imul(s ^ s >>> 15, 1 | s); t = t + Math.imul(t ^ t >>> 7, 61 | t) ^ t; return ((t ^ t >>> 14) >>> 0) / 4294967296; };
  const rr = (a, b) => a + (b - a) * rnd(), make = sec => new Float32Array(Math.round(sec * R));
  const rms = (a, v) => { let q = 0; for (const x of a) q += x * x; q = v / Math.sqrt(q / a.length || 1); for (let i = 0; i < a.length; i++) a[i] *= q; return a; };
  const peak = (a, v) => { let q = 1e-9; for (const x of a) q = Math.max(q, Math.abs(x)); q = v / q; for (let i = 0; i < a.length; i++) a[i] *= q; return a; };
  // two-pole filter; around = 1 runs twice so that a loop joins up with itself. f may be a function of i.
  function filt(a, kind, f, q, around) {
    const o = new Float32Array(a.length), n = a.length, fn = typeof f === 'function'; let lo = 0, ba = 0, g = 0, k = 1 / (q || .7), d = 0;
    for (let p = around ? 0 : 1; p < 2; p++) for (let i = 0; i < n; i++) {
      if (fn ? i % 32 === 0 : !i) { g = Math.tan(Math.PI * Math.min(.45, (fn ? f(i) : f) / R)); d = 1 / (1 + g * (g + k)); }
      const v3 = a[i] - lo, v1 = d * (ba + g * v3), v2 = lo + g * v1; ba = 2 * v1 - ba; lo = 2 * v2 - lo;
      o[i] = kind === 'lp' ? v2 : kind === 'bp' ? v1 * k : a[i] - k * v1 - v2;
    } return o;
  }
  const noise = n => { const a = new Float32Array(n); for (let i = 0; i < n; i++) a[i] = rnd() * 2 - 1; return a; };
  const waves = (n, list) => { const p = list.map(() => rnd() * TAU); return i => { let v = 0; for (let k = 0; k < list.length; k++) v += Math.sin(i / n * TAU * list[k] + p[k]); return v / list.length; }; }; // whole turns per loop, so it joins
  const ends = (a, i, o) => { const n = a.length, A = Math.max(1, i * R | 0), B = Math.max(1, o * R | 0); for (let k = 0; k < A && k < n; k++) a[k] *= .5 - .5 * Math.cos(Math.PI * k / A); for (let k = 0; k < B && k < n; k++) a[n - 1 - k] *= .5 - .5 * Math.cos(Math.PI * k / B); return a; };
  const mix = (a, b, g, at) => { const o = (at || 0) * R | 0; for (let i = 0; i < b.length && i + o < a.length; i++) a[i + o] += b[i] * g; return a; };
  // a little room round a sound: four combs and a low pass, worked out once instead of all the time
  function room(a, sec, wet) {
    const n = a.length + (sec * R | 0), o = new Float32Array(n), w = new Float32Array(n);
    for (const d of [.0297, .0371, .0411, .0437]) { const L = d * R | 0, b = new Float32Array(L), g = Math.pow(.001, d / sec); let j = 0, z = 0; for (let i = 0; i < n; i++) { const y = b[j]; z += (y - z) * .45; b[j] = (i < a.length ? a[i] : 0) + z * g; w[i] += y * .25; if (++j === L) j = 0; } }
    for (const d of [.005, .0017]) { const L = d * R | 0, b = new Float32Array(L); let j = 0; for (let i = 0; i < n; i++) { const y = b[j], x = w[i]; b[j] = x + y * .6; w[i] = y - x * .6; if (++j === L) j = 0; } }
    for (let i = 0; i < n; i++) o[i] = (i < a.length ? a[i] : 0) + w[i] * wet; return ends(o, 0, Math.min(.3, sec * .5));
  }
  // a whistle whose pitch and loudness follow points [time, hertz, loudness]
  function whistle(sec, pts, h2, breath) {
    const a = make(sec), n = a.length; let ph = 0, j = 0;
    for (let i = 0; i < n; i++) { const t = i / R; while (j < pts.length - 2 && t > pts[j + 1][0]) j++; const p = pts[j], q = pts[j + 1] || p, u = Math.min(1, Math.max(0, (t - p[0]) / (q[0] - p[0] || 1))), e = u * u * (3 - 2 * u), f = p[1] * Math.pow(q[1] / p[1], e), g = p[2] + (q[2] - p[2]) * e; ph += TAU * f / R; a[i] = g * (Math.sin(ph) + (h2 || 0) * Math.sin(2 * ph) + (breath || 0) * (rnd() * 2 - 1)); }
    return ends(a, .004, .01);
  }
  // struck things: partials [ratio, loudness, seconds]
  function struck(f, parts, sec, click, bright) {
    const a = make(sec), n = a.length;
    for (const [r, g, d] of parts) { const w = TAU * f * r / R; if (f * r > R * .45) continue; const p = rnd() * .4, k = Math.exp(-6.9 / (d * R)); let e = g; for (let i = 0; i < n && e > 1e-5; i++) { a[i] += e * Math.sin(w * i + p); e *= k; } }
    if (click) mix(a, filt(ends(noise(.02 * R | 0), 0, .018), 'bp', bright || 1800, .8), click);
    return ends(a, .0015, Math.min(.08, sec * .3));
  }
  // a throat: buzz through two or three formants
  function throat(sec, f, form, rough, env) {
    const a = make(sec), n = a.length, b = new Float32Array(n); let ph = 0;
    for (let i = 0; i < n; i++) { const t = i / n; ph += f(t) * (1 + (rnd() - .5) * rough) / R; ph -= Math.floor(ph); b[i] = (1 - 2 * ph) * env(t) + (rnd() - .5) * rough * env(t); }
    for (const [F, q, g] of form) mix(a, filt(b, 'bp', F, q), g); return ends(filt(a, 'lp', 2600, .6), .02, .05);
  }
  const bump = (a, b) => t => t < a ? t / a : t > b ? Math.max(0, (1 - t) / (1 - b)) : 1;

  const LOOP = {
    wind() { const n = 10.4 * R | 0, g = waves(n, [1, 2, 3, 5]), h = waves(n, [2, 3, 7]); let a = filt(noise(n), 'lp', i => 330 + 190 * g(i) + 60 * h(i), .9, 1); a = filt(a, 'hp', 70, .7, 1); for (let i = 0; i < n; i++) a[i] *= .7 + .5 * g(i); return rms(a, .1); },
    leaves() { const n = 7.7 * R | 0, g = waves(n, [1, 3, 4]), h = waves(n, [5, 9, 13]), w = noise(n), a = filt(w, 'bp', 2300, .5, 1), b = filt(w, 'lp', 900, .7, 1); for (let i = 0; i < n; i++) a[i] = (a[i] + b[i] * .5) * Math.max(.08, .5 + .55 * g(i) + .18 * h(i)); return rms(a, .1); },
    sea() { const n = 15 * R | 0, w = noise(n), env = new Float32Array(n); for (const [c, up, dn, g] of [[2.6, 1.9, 2.6, 1], [7.4, 2.3, 3, .75], [12, 1.7, 2.7, .9]]) for (let i = -up * R | 0; i < dn * R; i++) { const t = i / R, j = ((c * R | 0) + i + n) % n; env[j] += g * (t < 0 ? Math.pow(1 + t / up, 2) : Math.pow(1 - t / dn, 2)); }
      let a = filt(w, 'lp', i => 260 + 1500 * env[i], .6, 1); a = filt(a, 'hp', 90, .7, 1); for (let i = 0; i < n; i++) a[i] *= .22 + env[i]; return rms(a, .1); },
    river() { const n = 6.3 * R | 0, a = filt(noise(n), 'bp', 700, .5, 1); for (let i = 0; i < n; i++) a[i] *= .35; for (let k = 0; k < 420; k++) { const f = 320 * Math.pow(2, rnd() * 2.3), L = rr(.02, .07) * R | 0, o = rnd() * n | 0, g = rr(.03, .2) * Math.pow(600 / (f + 300), .5); let p = 0; for (let i = 0; i < L; i++) { p += TAU * f * (1 + .35 * i / L) / R; a[(o + i) % n] += g * Math.sin(p) * Math.sin(Math.PI * i / L); } } return rms(filt(a, 'lp', 3200, .6, 1), .1); },
    rain() { const n = 5.9 * R | 0, a = filt(filt(noise(n), 'hp', 700, .6, 1), 'lp', 5200, .6, 1), g = waves(n, [1, 2]); for (let i = 0; i < n; i++) a[i] *= .5 + .08 * g(i); for (let k = 0; k < 700; k++) { const f = rr(900, 4200), L = rr(.004, .013) * R | 0, o = rnd() * n | 0, v = Math.pow(rnd(), 3) * .8 + .05; for (let i = 0; i < L; i++) a[(o + i) % n] += v * Math.sin(TAU * f * i / R) * Math.sin(Math.PI * i / L) * (1 - i / L); } return rms(a, .1); },
    crickets() { const n = 4.8 * R | 0, a = new Float32Array(n); for (const [f, per, v, off] of [[4150, .8, 1, 0], [4480, .6, .5, .23], [3900, 1.2, .6, .5]]) for (let b = 0; b * per < 4.79; b++) for (let c = 0; c < 3; c++) { const o = (b * per + off + c * .034) * R | 0, L = .024 * R | 0; for (let i = 0; i < L; i++) a[(o + i) % n] += v * Math.sin(TAU * f * i / R) * Math.pow(Math.sin(Math.PI * i / L), 2); } return rms(a, .1); },
    murmur() { // eight people talking in no language at all
      const n = 11 * R | 0, a = new Float32Array(n); for (let v = 0; v < 8; v++) { const base = [105, 120, 96, 180, 205, 132, 225, 168][v], b = new Float32Array(n), amp = new Float32Array(n), pit = new Float32Array(n); let t = rnd() * 1.5; const F = [];
        while (t < 10.6) { const words = 2 + rnd() * 7 | 0, top = rr(1.02, 1.25); for (let k = 0; k < words && t < 10.6; k++) { const L = rr(.09, .24), o = t * R | 0, m = L * R | 0, g = rr(.4, 1); for (let i = 0; i < m && o + i < n; i++) { amp[o + i] = g * Math.pow(Math.sin(Math.PI * i / m), .7); pit[o + i] = base * top * (1 - .22 * (k + i / m) / words); } F.push([o, rr(330, 720), rr(900, 1900)]); t += L + rr(.01, .07); } t += rr(.4, 2.2); }
        let ph = 0; for (let i = 0; i < n; i++) { ph += (pit[i] || base) / R; ph -= Math.floor(ph); b[i] = amp[i] * (1 - 2 * ph + (rnd() - .5) * .3); } let j = 0; const fo = w => i => { if (!i) j = 0; while (j < F.length - 1 && F[j + 1][0] <= i) j++; return F[j][w]; };
        mix(a, filt(b, 'bp', fo(1), 3.5), 1); mix(a, filt(b, 'bp', fo(2), 4), .4); }
      return rms(filt(filt(a, 'lp', 1500, .6, 1), 'hp', 160, .7, 1), .1); },
    mill() { // a wheel turning in water: paddles, a creak, a rumble
      const n = 8 * R | 0, w = noise(n), a = filt(w, 'lp', 130, .8, 1), sp = filt(w, 'bp', 900, .6, 1); for (let i = 0; i < n; i++) { const p = (i / R) % 1, e = p < .12 ? p / .12 : Math.pow(1 - (p - .12) / .88, 2.4); a[i] = a[i] * 2.2 + sp[i] * (.1 + .75 * e); }
      for (const [at, f] of [[.55, 310], [4.5, 285]]) { const c = whistle(.42, [[0, f, 0], [.1, f * 1.1, .05], [.3, f * .93, .06], [.42, f * 1.02, 0]], .7, .25); mix(a, c, .8, at); } for (let k = 0; k < 8; k++) mix(a, struck(92, [[1, .13, .16], [2.3, .05, .07]], .2), 1, k + .03); return rms(a, .1); }
  };
  const BELL = [[.5, .35, 1], [1, 1, .85], [1.19, .5, .6], [1.5, .3, .5], [2, .75, .42], [2.52, .22, .28], [2.98, .2, .2], [4.1, .1, .12]];
  const bell = (f, sec, sc) => peak(room(struck(f, BELL.map(([r, g, d]) => [r, g, d * sec]), sec * .75, .12, f * 3), .9, .18), .5 * (sc || 1));
  const SHOT = {
    // birds
    robin: v => { const a = make(2.1); let t = 0; while (t < 1.75) { const f = rr(2600, 4700), L = rr(.05, .2); mix(a, whistle(L, [[0, f, 0], [L * .3, f * rr(.8, 1.25), .8], [L * .7, f * rr(.8, 1.2), .6], [L, f * rr(.85, 1.1), 0]], .06), rr(.4, 1), t); t += L + rr(.02, .16); } return peak(room(a, .7, .3), .4); },
    blackbird: v => { const a = make(1.9); let t = 0; const f = [1750, 2000, 2350, 1580, 2650]; for (let k = 0; k < 5; k++) { const F = f[rnd() * 5 | 0], L = rr(.12, .3); mix(a, whistle(L, [[0, F * .97, 0], [L * .25, F, .9], [L * .75, F * rr(.88, 1.12), .8], [L, F * rr(.9, 1.1), 0]], .12), rr(.6, 1), t); t += L + rr(.03, .09); } mix(a, whistle(.22, [[0, 4300, 0], [.05, 5100, .25], [.11, 4000, .2], [.17, 5200, .2], [.22, 4500, 0]], 0), .6, Math.min(t, 1.65)); return peak(room(a, .9, .35), .42); },
    sparrow: () => { const a = make(1.2); for (let k = 0, t = 0; k < 4; k++) { const f = rr(3100, 3900); mix(a, whistle(.07, [[0, f, 0], [.02, f * 1.25, 1], [.07, f * .85, 0]], .25), rr(.5, 1), t); t += rr(.12, .36); } return peak(room(a, .4, .22), .36); },
    cuckoo: () => { const a = make(.9); mix(a, whistle(.17, [[0, 690, 0], [.04, 700, 1], [.12, 695, .9], [.17, 680, 0]], .08, .02), 1, 0); mix(a, whistle(.28, [[0, 545, 0], [.05, 552, .9], [.2, 548, .8], [.28, 535, 0]], .08, .02), 1, .32); return peak(room(a, 1.3, .6), .34); },
    pigeon: () => { const a = make(2.4); for (const [t, L, f, g] of [[0, .22, 415, .6], [.3, .5, 470, 1], [.86, .42, 440, .9], [1.42, .2, 430, .6], [1.7, .24, 425, .6]]) mix(a, whistle(L, [[0, f * .94, 0], [L * .3, f, 1], [L * .7, f * .99, .8], [L, f * .93, 0]], .12, .05), g, t); return peak(room(filt(a, 'lp', 1300), .7, .35), .34); },
    owl: () => { const a = make(2.6); mix(a, whistle(.5, [[0, 340, 0], [.12, 372, 1], [.35, 365, .8], [.5, 345, 0]], .06, .03), .8, 0); for (const [t, L] of [[1, .16], [1.24, .14]]) mix(a, whistle(L, [[0, 350, 0], [.05, 362, .7], [L, 350, 0]], .06, .03), .6, t); const L = .95, p = [[0, 355, 0]]; for (let k = 1; k < 18; k++) p.push([k / 18 * L, 368 + (k % 2) * 9, (k % 2 ? .55 : 1) * Math.sin(Math.PI * k / 18)]); p.push([L, 345, 0]); mix(a, whistle(L, p, .06, .03), 1, 1.48); return peak(room(a, 1.5, .55), .34); },
    gull: () => { const a = make(1.6); let t = 0; for (let k = 0; k < 3; k++) { const L = rr(.24, .42), f = rr(900, 1080); mix(a, whistle(L, [[0, f, 0], [L * .25, f * 1.4, 1], [L * .7, f * 1.12, .7], [L, f * .85, 0]], .5, .06), 1 - k * .22, t); t += L + .08; } return peak(room(filt(a, 'lp', 3000), 1, .4), .3); },
    crow: () => { const a = make(1.5), n = 2 + rnd() * 2 | 0; for (let k = 0; k < n; k++) mix(a, throat(.27, t => 470 - 110 * t, [[1150, 3, 1], [1750, 4, .6], [720, 2, .4]], .5, bump(.12, .5)), 1, k * .43); return peak(room(a, 1.1, .45), .3); },
    // beasts
    cockerel: () => peak(room(throat(1.65, t => t < .1 ? 520 : t < .2 ? 660 : t < .32 ? 610 : t < .75 ? 860 + 50 * Math.sin(t * 9) : 860 - 1000 * (t - .75), [[1050, 2.5, 1], [2100, 3, .5]], .1, t => (t > .09 && t < .115) || (t > .2 && t < .225) ? .1 : bump(.03, .7)(t)), 1, .4), .26),
    hen: () => { const a = make(1.8); let t = 0; for (let k = 0; k < 5; k++) { const L = k === 4 ? .28 : .08; mix(a, throat(L, u => (k === 4 ? 520 : 400) * (1 + .25 * Math.sin(Math.PI * u)), [[950, 3, 1], [1700, 3, .4]], .15, bump(.2, .4)), rr(.5, 1), t); t += L + rr(.1, .3); } return peak(room(a, .3, .2), .24); },
    sheep: v => { const f = [235, 300, 200][v % 3], L = rr(.75, 1.05); return peak(room(throat(L, t => f * (1 + .05 * Math.sin(t * L * TAU * 8.5) - .1 * t), [[620, 4, 1], [1500, 5, .55], [2400, 5, .2]], .14, t => bump(.1, .6)(t) * (.72 + .28 * Math.sin(t * L * TAU * 8.5))), .6, .25), .28); },
    cow: v => { const f = [98, 112][v % 2]; return peak(room(throat(1.9, t => f * (.85 + .5 * Math.sin(Math.PI * Math.min(1, t * 1.15))), [[290, 3, 1], [680, 4, .45], [1250, 4, .1]], .06, bump(.18, .55)), 1, .3), .3); },
    dog: () => { const a = make(1); for (const t of rnd() < .5 ? [0, .32] : [0, .28, .62]) mix(a, throat(.15, u => 330 - 150 * u, [[700, 2, 1], [1400, 3, .5]], .3, bump(.1, .3)), rr(.7, 1), t); return peak(room(a, 1.2, .5), .26); },
    wolf: () => peak(room(whistle(3.4, [[0, 290, 0], [.7, 470, .6], [1.6, 505, 1], [2.6, 480, .8], [3.4, 360, 0]], .16, .02), 1.8, .8), .26),
    // work
    knock: v => { const f = [240, 285, 210][v % 3]; return peak(room(struck(f, [[1, 1, .07], [2.4, .5, .04], [3.9, .3, .025]], .16, .6, 1500), .35, .3), .4); },
    anvil: v => { const f = [1320, 1405][v % 2]; return peak(room(struck(f, [[1, .7, .8], [1.51, .35, .5], [2.03, .6, .55], [2.79, .3, .3], [3.6, .18, .16]], 1, .25, 3600), .9, .3), .34); },
    pick: v => peak(room(struck([1900, 2250][v % 2], [[1, .4, .09], [1.7, .35, .06], [2.6, .2, .04], [.21, .6, .05]], .16, .8, 2600), .8, .45), .32),
    chop: () => peak(room(struck(165, [[1, 1, .09], [2.1, .4, .05], [4.7, .25, .02]], .2, .8, 950), .7, .4), .4),
    saw: () => { const a = make(2.2), w = filt(noise(a.length), 'bp', 1500, 1.1); for (let k = 0; k < 4; k++) for (let i = 0; i < .48 * R; i++) { const o = (k * .54 * R | 0) + i; if (o < a.length) a[o] = w[o] * Math.pow(Math.sin(Math.PI * i / (.48 * R)), 1.2) * (k % 2 ? .6 : 1) * (1 + .4 * Math.sin(i * TAU * 95 / R)); } return peak(room(a, .4, .25), .2); },
    // bells: a vote is a handbell, a wedding is a peal, a death is one slow low bell
    hand: () => bell(1244, 1, .8), toll: () => bell(208, 4.4), peal0: () => bell(784, 2.4, .8), peal1: () => bell(698, 2.5, .8), peal2: () => bell(587, 2.7, .8), peal3: () => bell(523, 2.9, .85), peal4: () => bell(392, 3.4, .95),
    thunder: () => { const n = 6 * R | 0, a = filt(noise(n), 'lp', i => 90 + 420 * Math.exp(-i / R * 1.6), .6), g = waves(n, [5, 11, 17, 29]); for (let i = 0; i < n; i++) { const t = i / R; a[i] *= Math.min(1, t / .12) * Math.exp(-t * .75) * (.75 + .6 * g(i)); } return peak(ends(filt(a, 'hp', 40), .01, .8), .5); }
  };
  // one note of a clan's instrument. c = {body, bright, long, soft}
  function note(c, midi) {
    const f = 440 * Math.pow(2, (midi - 69) / 12), L = c.long * Math.pow(220 / f, .35); let a;
    const B = c.bright;
    if (c.body === 'pluck') { // a plucked string
      const n = L * 1.1 * R | 0, P = R / f - .5, L0 = Math.floor(P), fr = P - L0; a = new Float32Array(n); const ex = filt(noise(L0 + 2), 'lp', 500 + 2600 * B, .6), b = new Float32Array(L0 + 2); let m = 0; for (const x of ex) m += x / ex.length; for (let i = 0; i < b.length; i++) b[i] = ex[i] - m;
      const g = Math.pow(.001, 1 / (f * L)), N = L0 + 1; let j = 0, z = 0; for (let i = 0; i < n; i++) { const x = b[j], y = b[(j + 1) % N], v = y * (1 - fr) + x * fr; const q = (v + z) * .5; z = v; b[j] = q * g; a[i] = v; j = (j + 1) % N; } a = ends(a, .003, .2);
    } else if (c.body === 'mallet') a = struck(f, [[1, 1, L * .8], [2.01, .16 * B, L * .4], [3.93, .4 * B, L * .2], [9.2, .12 * B, .06]], L, .05 + .1 * B, 1200);
    else if (c.body === 'glass') a = struck(f, [[1, 1, L], [1.003, .5, L], [2.76, .28 * B, L * .5], [5.4, .13 * B, L * .22]], L * 1.05, 0);
    else { // blown or bowed: harmonics that arrive one after another, with a slow waver
      const n = L * 1.05 * R | 0, H = c.body === 'pipe' ? [1, .1 + .3 * B, .16 * B, .05 * B] : c.body === 'reed' ? [1, .12, .4 * B + .1, .06, .2 * B, .02, .08 * B] : [1, .6, .35 * B + .1, .24 * B, .14 * B, .08 * B], at = c.body === 'bow' ? .38 : .13; a = new Float32Array(n);
      H.forEach((h, k) => { const w = f * (k + 1); if (w > R * .42) return; let ph = rnd() * TAU; for (let i = 0; i < n; i++) { const t = i / R, vib = 1 + .0032 * Math.sin(TAU * 4.6 * t) * Math.min(1, t / .8), e = Math.min(1, t / (at * (1 + k * .35))); ph += TAU * w * vib / R; a[i] += h * e * e * (3 - 2 * e) * Math.pow(1 - i / n, 1.4) * Math.sin(ph); } });
      if (c.body === 'pipe') { const w = filt(noise(n), 'bp', f * 2, 2); for (let i = 0; i < n; i++) a[i] += w[i] * .22 * Math.min(1, i / R / .05) * Math.pow(1 - i / n, 2); }
      ends(a, .02, .1);
    }
    a = filt(a, 'lp', Math.min(9000, 1500 + 3800 * B + f), .6); a = room(a, 1.7, .42); // even out by loudness, not by peak
    let q = 0; const m = Math.min(a.length, .6 * R | 0); for (let i = 0; i < m; i++) q += a[i] * a[i]; q = .11 / Math.sqrt(q / m || 1); let pk = 0; for (const x of a) pk = Math.max(pk, Math.abs(x)); q = Math.min(q, .55 / pk); for (let i = 0; i < a.length; i++) a[i] *= q; return a;
  }
  const seedOf = n => { let h = 11; for (let i = 0; i < n.length; i++) h = Math.imul(h, 31) + n.charCodeAt(i) | 0; return h; };
  return { R, loops: Object.keys(LOOP), shots: Object.keys(SHOT), bake(n, v, c) { s = seedOf(n + ':' + (v || 0)); return LOOP[n] ? LOOP[n]() : n === 'note' ? note(c, v) : SHOT[n] ? SHOT[n](v || 0) : new Float32Array(1); } };
}
const Bake = Baker(), R = Bake.R;
const VARIANTS = { robin: 4, blackbird: 4, sparrow: 3, crow: 2, gull: 2, sheep: 3, cow: 2, hen: 2, dog: 2, knock: 3, anvil: 2, pick: 2 };

/* ================================================================ who sounds like what */
const SCALES = [ // steps from the root; all of them hard to play a wrong note in. Neighbours differ by a note, so a breakaway clan can slide to the next one
  ['a bright five-note scale', [0, 2, 4, 7, 9]], ['an open scale', [0, 2, 5, 7, 9]], ['a hill scale', [0, 2, 5, 7, 10]], ['a low five-note scale', [0, 3, 5, 7, 10]],
  ['a walking scale', [0, 2, 3, 7, 9]], ['a thoughtful scale', [0, 2, 3, 7, 10]], ['a sideways scale', [0, 2, 4, 7, 11]], ['a floating scale', [0, 4, 6, 7, 11]]];
const BODY = [['pluck', 'plucked strings'], ['mallet', 'wooden bars'], ['pipe', 'a pipe'], ['bow', 'a bowed string'], ['glass', 'small bells'], ['reed', 'a reed pipe']];
const hash = (...a) => { let h = 0x2F6B1D; for (const v of a) { h = Math.imul(h ^ (v | 0), 0x9E3779B1); h ^= h >>> 15; h = Math.imul(h, 0x85EBCA6B); h ^= h >>> 13; } return h >>> 0; };
const roll = (...a) => { let n = hash(...a); return () => { n = (n + 0x6D2B79F5) | 0; let t = Math.imul(n ^ n >>> 15, 1 | n); t = t + Math.imul(t ^ t >>> 7, 61 | t) ^ t; return ((t ^ t >>> 14) >>> 0) / 4294967296; }; };
const clamp = (v, a, b) => v < a ? a : v > b ? b : v, ramp = (v, a, b) => { v = clamp((v - a) / (b - a), 0, 1); return v * v * (3 - 2 * v); };
let themes = {}, themeSeed = null;
function theme(id, S) {
  const seed = S && S.seed || 0; if (seed !== themeSeed) { themes = {}; themeSeed = seed; } if (themes[id]) return themes[id];
  const line = [id]; if (S && S.clans) for (let c = S.clans[id]; c && c.from && !line.includes(c.from) && line.length < 40; c = S.clans[c.from]) line.push(c.from);
  let T = null; for (let k = line.length - 1; k >= 0; k--) { // from the oldest ancestor down, each child changing a little
    const me = line[k]; if (themes[me]) { T = themes[me]; continue; } const r = roll(seed, me, 5);
    if (!T) { const n = 4 + (r() * 3 | 0), m = [r() * 3 | 0], d = []; for (let i = 1; i < n; i++) { let s = (1 + (r() * r() * 3 | 0)) * (r() < .5 ? -1 : 1); if (m[i - 1] + s < -1 || m[i - 1] + s > 7) s = -s; m.push(m[i - 1] + s); } for (let i = 0; i < n; i++) d.push([1, 1, 1.5, .5, 2][r() * 5 | 0]); d[n - 1] = 3;
      T = { id: me, scale: r() * SCALES.length | 0, root: 48 + (r() * 10 | 0), body: r() * BODY.length | 0, bright: .25 + r() * .6, long: 2 + r() * 1.6, beat: .5 + r() * .24, motif: m, len: d }; }
    else { const q = { ...T, id: me, motif: T.motif.slice(), len: T.len.slice() }, n = q.motif.length, i = 1 + (r() * (n - 1) | 0); // same tune, one note argued about
      q.motif[i] = clamp(q.motif[i] + (r() < .5 ? -1 : 1), -1, 7); const w = r() * 4 | 0;
      if (w === 0 && n < 7) { q.motif.push(q.motif[0]); q.len[n - 1] = 1; q.len.push(3); } else if (w === 1) { const j = r() * (n - 1) | 0; q.len[j] = q.len[j] > 1 ? .5 : 1.5; } else if (w === 2) q.motif.reverse(); else q.scale = (q.scale + (r() < .5 ? 1 : SCALES.length - 1)) % SCALES.length;
      q.root = 48 + (q.root - 48 + (r() < .5 ? 5 : 7)) % 12; q.bright = clamp(q.bright + (r() - .5) * .3, .2, .9); q.long = clamp(q.long + (r() - .5), 1.8, 3.8); if (r() < .2) q.body = (q.body + 1) % BODY.length; T = q; }
    T.words = `${BODY[T.body][1]}, ${SCALES[T.scale][0]}, ${T.motif.length} notes`; themes[me] = T;
  } return T;
}
const pitch = (T, deg, other) => { const s = SCALES[(other || T).scale][1], o = Math.floor(deg / s.length); return (other || T).root + s[deg - o * s.length] + 12 * o; };

/* ================================================================ what is there to hear */
const B = 16, KIND = { forge: 'forge', smith: 'forge', market: 'market', mill: 'mill', watermill: 'mill', windmill: 'mill', mine: 'mine', quarry: 'mine', farm: 'farm', shrine: 'holy', temple: 'holy', hall: 'hall', house: 'house', dock: 'dock', tavern: 'tavern' };
const BAD = { plague: 1, fight: 1, abandon: 1, sacked: 1, clanend: 1, exodus: 1, hungry: .5, vanished: .6, oakfall: .6, drought: .5, fire: .8 }, VOTE = { leader: 1, secede: 1, ousted: 1, rule: 1, repeal: 1, stayed: 1, gov: 1, merge: 1 };
function scan(sim, bx, bz, zoom, near) {
  const o = { deep: 0, coast: 0, river: 0, tree: 0, snow: 0, rock: 0, house: 0, busy: 0, places: [], clan: 0, other: 0, town: 0, dry: 0 }, W = 96, cx = bx / B, cz = bz / B, rad = Math.round(8 - 4 * zoom);
  let S = null, ter = null, own = null; try { S = sim && sim.S(); ter = sim && sim.ter(); own = sim && sim.own(); } catch (e) { S = null; }
  if (S && ter && ter.type) { let tot = 0; const y = Math.floor(S.m / 12) + 1, x0 = Math.floor(cx), z0 = Math.floor(cz);
    for (let b = -rad; b <= rad; b++) for (let a = -rad; a <= rad; a++) { const x = x0 + a, z = z0 + b, d = Math.hypot(a, b); if (d > rad + .5) continue; const w = 1 / (1 + d * d * .25); tot += w; if (x < 0 || z < 0 || x >= W || z >= W) { o.deep += w; continue; } const i = x + z * W, t = ter.type[i];
      if (t === 0) o.deep += w; else if (t === 1) o.coast += w; else if (t === 7) o.river += w; else if (t === 6) o.snow += w; else if (t === 5) o.rock += w; if (ter.tree[i] && !S.bl[i]) o.tree += w;
      const q = S.bl[i]; if (q && !q.ruin) { if (q.k === 'house') o.house += w; const k = (q.done > y || q.y === y) && q.k !== 'farm' && q.k !== 'well' && q.k !== 'graves' ? 'build' : KIND[q.k]; if (k && k !== 'house') o.places.push({ k, x: x + .5, z: z + .5 }); } }
    for (const k of ['deep', 'coast', 'river', 'tree', 'snow', 'rock']) o[k] /= tot;
    const i = clamp(x0, 0, 95) + clamp(z0, 0, 95) * W; let T = own && S.towns[own[i]], bd = T ? 0 : 26; if (!T || T.end) { T = null; for (const t of S.tl || []) { const d = Math.hypot(t.x - cx, t.y - cz); if (d < bd) { bd = d; T = t; } } }
    if (T) { o.clan = T.clan; o.town = T.id; let b2 = 24; for (const t of S.tl || []) if (t.clan !== T.clan) { const d = Math.hypot(t.x - cx, t.y - cz); if (d < b2) { b2 = d; o.other = t.clan; } } } if (S.dry && Math.hypot(S.dry.x - cx, S.dry.y - cz) < S.dry.r) o.dry = 1; }
  if (near) for (const n of near) if (n && n.k) { const k = n.k === 'build' ? 'build' : KIND[n.k]; if (k === 'house') o.house += .2; else if (k) o.places.push({ k, x: n.x / B, z: n.z / B }); }
  return o;
}

/* ================================================================ the player: works on a live or an offline context */
const LOOPS = { wind: 0, leaves: 0, sea: 0, river: 0, rain: 0, crickets: 0, murmur: 0, mill: 0 };
function player(ctx, vol, get, fixed) {
  const G = (v, to) => { const g = ctx.createGain(); g.gain.value = v; g.connect(to); return g; };
  const lim = ctx.createDynamicsCompressor(); lim.threshold.value = -14; lim.knee.value = 10; lim.ratio.value = 8; lim.attack.value = .004; lim.release.value = .3; lim.connect(ctx.destination);
  const master = G(0, lim), amb = G(vol.ambience, master), mus = G(vol.music, master), hushG = G(1, amb), bells = G(1, amb), far = ctx.createBiquadFilter(); far.type = 'lowpass'; far.frequency.value = 1300; far.Q.value = .3; far.connect(hushG);
  const rnd = fixed ? roll(fixed, 99) : Math.random, loops = {}, live = []; let last = null, view = null, viewAt = -9, hushUntil = -9, hushDeep = 0, bellFree = 0, shower = 0, showerEnd = 0, seen = null, heard = [], rainNow = 0;
  const M = { clan: 0, want: 0, since: 0, next: 0, phrase: 0, k: 0 }, st = { rain: 0, playing: '', level: {}, clan: 0, shots: 0 };
  const near = (g, v, t, tau) => { const p = g.gain; if (Math.abs((g.goal === undefined ? 9 : g.goal) - v) < .0015 && v !== 0 || g.goal === v) return; g.goal = v; p.setTargetAtTime(v, t, tau); };
  function shot(name, v, t, gain, pan, rate, farish, bus) { // one short sound
    for (let k = live.length; k--;) if (live[k] < t) live.splice(k, 1); if (gain < .004 || live.length >= 14 && !bus) return 0; const buf = get(name, v); if (!buf) return 0;
    const s = ctx.createBufferSource(); s.buffer = buf; s.playbackRate.value = rate || 1; const g = ctx.createGain(); g.gain.value = gain; s.connect(g); let o = g; if (pan && ctx.createStereoPanner) { o = ctx.createStereoPanner(); o.pan.value = clamp(pan, -.8, .8); g.connect(o); } o.connect(bus || (farish ? far : hushG));
    s.start(t); live.push(t + buf.duration / (rate || 1)); st.shots++; s.onended = () => { s.disconnect(); g.disconnect(); if (o !== g) o.disconnect(); }; return buf.duration / (rate || 1);
  }
  const any = n => rnd() * (VARIANTS[n] || 1) | 0;
  function loop(n, v, t) { // start it when wanted, stop it when it has been silent for a while
    let l = loops[n]; st.level[n] = +v.toFixed(3); if (!l) { if (v < .004) return; const b = get(n); if (!b) return; l = loops[n] = { g: G(0, n === 'murmur' || n === 'mill' ? hushG : amb), s: ctx.createBufferSource(), q: 0 }; l.s.buffer = b; l.s.loop = true; l.s.playbackRate.value = .96 + rnd() * .08; l.s.connect(l.g); l.s.start(t, rnd() * b.duration * .9); }
    near(l.g, v, t, n === 'rain' ? 2 : 1.1); if (v < .004) { if (!l.q) l.q = t; else if (t - l.q > 9) { l.s.stop(t + .05); const { s, g } = l; s.onended = () => { s.disconnect(); g.disconnect(); }; delete loops[n]; } } else l.q = 0;
  }
  function ring(e, t, gain, pan) { // votes, weddings, deaths: told apart by pattern as well as by pitch
    const h = () => .985 + rnd() * .03; let d = 0;
    if (e === 'vote') for (let k = 0; k < 6; k++) { shot('hand', 0, t + k * .34 + (k > 2 ? .7 : 0), gain * (.34 + .1 * (k % 3 === 0)), pan, h(), 0, bells); d = 4; }
    else if (e === 'wedding') { const rows = [[0, 1, 2, 3, 4], [1, 0, 3, 2, 4], [1, 3, 0, 2, 4]]; rows.forEach((r, a) => r.forEach((b, k) => shot('peal' + b, 0, t + a * 1.9 + k * .34 + rnd() * .012, gain * .3, pan, 1, 0, bells))); d = 8; }
    else if (e === 'death') { for (let k = 0; k < 3; k++) shot('toll', 0, t + k * 3.1, gain * (.5 - k * .1), pan, 1, 0, bells); d = 11; }
    else if (e === 'thunder') { shot('thunder', 0, t, gain * .8, pan, h(), 0, bells); d = 4; }
    bellFree = t + d + 5; st.playing = e; st.bell = t; return d;
  }
  function events(list, I, t) {
    const S = I.S; let ev = list ? list.filter(e => e && !(e.id && (e.id <= seen || heard.includes(e.id)))) : []; if (ev.length) { for (const e of ev) if (e.id) heard.push(e.id); heard = heard.slice(-60); } if (S && S.log) { const eid = S.eid || 0; if (seen === null || eid < seen || eid - seen > 80) seen = eid; for (let k = S.log.length - 1; k >= 0 && S.log[k].id > seen; k--) if (!heard.includes(S.log[k].id)) ev.push(S.log[k]); seen = eid; }
    if (!ev.length) return; let best = null, bs = 0; const cx = I.x / B, cz = I.z / B;
    for (const e of ev) { if (!e) continue; const x = e.x === undefined ? cx : e.x, z = e.z === undefined ? cz : e.z, d = Math.hypot(x - cx, z - cz), reach = 7 + 26 * (1 - I.zoom); if (d > reach) continue; const g = Math.pow(1 - d / reach, .7) * (.45 + .55 * I.zoom), bad = BAD[e.ty] || (e.k === 'hard' ? .4 : 0);
      if (bad) { hushDeep = Math.max(t < hushUntil ? hushDeep : 0, bad * g); hushUntil = Math.max(hushUntil, t + 9 + 9 * bad); }
      const kind = e.ty === 'nudge' && /ightning/.test(e.t || '') ? 'thunder' : e.ty === 'death' ? 'death' : e.ty === 'wedding' ? 'wedding' : e.k === 'vote' || VOTE[e.ty] ? 'vote' : ''; const s = kind ? g * (kind === 'thunder' ? 9 : e.i || 1) : 0; if (s > bs) { bs = s; best = [kind, g, (x - cx) * I.right.x + (z - cz) * I.right.z]; } }
    if (best && (t > bellFree || best[0] === 'thunder')) ring(best[0], t + .1, clamp(best[1], .1, 1), best[2] / 12);
  }
  function work(V, I, t, dt) { // people, their beasts and their tools, by day
    const h = I.hour, day = ramp(h, 6, 8) * (1 - ramp(h, 18, 20)), awake = ramp(h, 5.5, 7.5) * (1 - ramp(h, 21, 23)), near = ramp(I.zoom, .3, .95), win = I.win, cx = I.x / B, cz = I.z / B, reach = 5; if (near < .02) return;
    for (const p of V.places) { const dx = p.x - cx, dz = p.z - cz, d = Math.hypot(dx, dz); if (d > reach * 1.8) continue; const g = near / (1 + d * d * .22), pan = (dx * I.right.x + dz * I.right.z) / 6, away = d > 2.2, once = r => rnd() < r * dt;
      if (p.k === 'forge' && once(.085 * day)) { const n = 3 + rnd() * 4 | 0; let q = t + rnd() * .4; for (let k = 0; k < n; k++) { shot('anvil', any('anvil'), q, g * (.13 + rnd() * .07), pan, .97 + rnd() * .05, away); if (rnd() < .35) shot('anvil', 1, q + .19, g * .06, pan, 1.02, away); q += .56 + rnd() * .07; } }
      else if (p.k === 'build' && once(.12 * day)) { if (rnd() < .25) shot('saw', 0, t, g * .22, pan, .95 + rnd() * .1, away); else { const n = 3 + rnd() * 4 | 0, v = any('knock'), sp = .3 + rnd() * .14; for (let k = 0; k < n; k++) shot('knock', v, t + k * sp + rnd() * .02, g * (.2 + .05 * k / n), pan, .95 + rnd() * .08, away); } }
      else if (p.k === 'mine' && once(.09 * day)) { const n = 3 + rnd() * 3 | 0; for (let k = 0; k < n; k++) shot('pick', any('pick'), t + k * .74 + rnd() * .05, g * .2, pan, .95 + rnd() * .1, 1); }
      else if (p.k === 'farm') { if (once(.009 * awake * (1 - .5 * win))) { const r = rnd(), n = r < .5 ? 'sheep' : r < .75 ? 'cow' : 'hen'; shot(n, any(n), t, g * .24, pan, .92 + rnd() * .16, away); } if (h > 4.8 && h < 7.2 && once(.012)) shot('cockerel', 0, t, g * .3, pan, .95 + rnd() * .1, 1); } }
    if (V.house > .3 && rnd() < .012 * dt * near) shot('dog', any('dog'), t, .1 * near, rnd() * 1.4 - .7, .85 + rnd() * .3, 1); if (V.tree > .25 && V.house > .1 && rnd() < .02 * dt * day) { const p = rnd() * 1.4 - .7, n = 3 + rnd() * 4 | 0; for (let k = 0; k < n; k++) shot('chop', 0, t + k * .95 + rnd() * .06, .13 * near, p, .95 + rnd() * .1, 1); }
  }
  function wild(V, I, t, dt, wet) { const h = I.hour, z = .25 + .75 * ramp(I.zoom, .15, .8), sp = I.spr, su = I.sum, wi = I.win, land = 1 - clamp((V.deep + V.coast) * 1.1, 0, 1), dawn = ramp(h, 3.8, 5) * (1 - ramp(h, 7.5, 10)), dusk = ramp(h, 17.5, 19) * (1 - ramp(h, 20.5, 21.8)), light = ramp(h, 5, 7) * (1 - ramp(h, 18.5, 20.5)), dark = 1 - ramp(h, 4, 5) * (1 - ramp(h, 20.5, 22)), p = () => rnd() * 1.5 - .75, once = r => rnd() < r * dt, calm = 1 - .85 * wet, green = land * (.35 + Math.min(1, V.tree * 2.2)) * (1 - V.snow) * calm;
    if (once((.11 * sp + .05 * su + .015 * (1 - wi)) * green * (dawn * 1.6 + dusk + light * .35))) shot('blackbird', any('blackbird'), t, z * (.06 + rnd() * .09), p(), .93 + rnd() * .12, rnd() < .5);
    if (once((.07 + .06 * sp - .01 * wi) * green * (dawn + light * .8))) shot('robin', any('robin'), t, z * (.04 + rnd() * .06), p(), .92 + rnd() * .14, rnd() < .6);
    if (once(.07 * (1 - .4 * wi) * light * calm * clamp(V.house, 0, 1))) shot('sparrow', any('sparrow'), t, z * (.05 + rnd() * .05), p(), .95 + rnd() * .1, 0);
    if (sp > .5 && once(.02 * green * light)) { const q = p(), n = 2 + rnd() * 3 | 0; for (let k = 0; k < n; k++) shot('cuckoo', 0, t + k * 1.5, z * .09, q, 1, 1); }
    if (once(.022 * (su + sp * .5) * green * light)) shot('pigeon', 0, t, z * .11, p(), .96 + rnd() * .08, 0);
    if (once(.022 * dark * green * (1 - .4 * su))) shot('owl', 0, t, z * .12, p(), .94 + rnd() * .12, 1);
    if (once(.028 * light * calm * clamp(V.coast * 4, 0, 1))) shot('gull', any('gull'), t, z * .1, p(), .92 + rnd() * .16, rnd() < .6);
    if (once(.018 * (I.aut + wi) * light * land)) shot('crow', any('crow'), t, z * .09, p(), .94 + rnd() * .1, 1);
    if (once(.005 * wi * dark * land * (V.house > .8 ? .3 : 1))) shot('wolf', 0, t, z * .1, p(), .92 + rnd() * .12, 1); }
  function sing(T, by, t, gain, how, slow, low) { // one phrase. by = whose instrument; the notes always fit the scale of the clan in view
    const beat = by.beat * slow, m = by.motif, c = { body: BODY[by.body][0], bright: by.bright, long: by.long }; let q = t, up = how === 1 ? 1 : how === 2 ? 2 : how === 3 ? -2 : 0; const cut = how === 4 ? Math.ceil(m.length / 2) : m.length;
    for (let k = 0; k < cut; k++) { let p = pitch(by, m[k] + up, T); while (p < (low ? 36 : 50)) p += 12; while (p > 80) p -= 12; const base = clamp(Math.round((p - 53) / 7) * 7 + 53, 53, 81), b = get('note', base, c, by.id); if (b) { const s = ctx.createBufferSource(), g = ctx.createGain(); s.buffer = b; s.playbackRate.value = Math.pow(2, (p - base) / 12); g.gain.value = gain * (.8 + rnd() * .25) * (k ? 1 : 1.1); s.connect(g); g.connect(mus); s.start(q + rnd() * .018); s.onended = () => { s.disconnect(); g.disconnect(); }; } q += (k === cut - 1 ? 3 : by.len[k]) * beat; } return q - t;
  }
  function music(V, I, t, hush) { const id = I.clan || V.clan; if (id !== M.want) { M.want = id; M.since = t; } if (M.want !== M.clan && t - M.since > 3) { M.clan = M.want; M.next = Math.max(t + 1, Math.min(M.next, t + 2.5)); M.k = 0; } st.clan = M.clan; if (!M.clan || t < M.next || vol.music < .01) return; if (!last) return;
    const S = I.S, T = theme(M.clan, S), c = { body: BODY[T.body][0], bright: T.bright, long: T.long }; let ok = 1; for (const b of [53, 60, 67, 74, 81]) if (!get('note', b, c, T.id)) ok = 0; if (!ok) { M.next = t + 1; return; } // wait until the instrument is ready
    const slow = 1.25 + .35 * I.win + .4 * hush + .15 * (I.hour > 20 || I.hour < 5), gain = .42 * (1 - .5 * hush), k = M.k++; let len = 0;
    if (hush > .3) len = sing(T, { ...T, motif: [0], len: [3] }, t, gain, 0, slow); // after bad news, one low note
    else { const how = k % 4 === 0 ? 0 : [0, 1, 4, 2, 3][rnd() * 5 | 0], ans = k % 3 === 2 && V.other && V.other !== M.clan && I.zoom < .8; if (ans) { const O = theme(V.other, S), oc = { body: BODY[O.body][0], bright: O.bright, long: O.long }; let r = 1; for (const b of [53, 60, 67, 74, 81]) if (!get('note', b, oc, O.id)) r = 0; len = sing(T, r ? O : T, t, gain * (r ? .7 : 1), 4, slow); } else len = sing(T, T, t, gain, how, slow);
      if (k % 2 === 0) sing(T, { ...T, motif: [rnd() < .6 ? -5 : -2], len: [3] }, t + .02, gain * .5, 0, slow, 1); } // now and then a low note underneath
    M.next = t + len + (k % 4 === 3 ? 24 + rnd() * 22 : 5 + rnd() * 8) + hush * 6; }
  return { st, ring, shot, out: lim, volumes(v, t) { vol = v; near(amb, v.ambience, t, .08); near(mus, v.music, t, .08); near(master, v.master, t, .12); }, fade(v, t, tau) { near(master, v, t, tau); },
    tick(I, t) { const dt = last === null ? .25 : clamp(t - last, 0, 1); if (last === null) near(master, vol.master, t, .6); last = t; if (t - viewAt > .9 || !view || Math.hypot(I.x - view.x, I.z - view.z) > 24) { view = scan(I.sim, I.x, I.z, I.zoom, I.near); view.x = I.x; view.z = I.z; viewAt = t; } const V = view, z = I.zoom, h = I.hour;
      const s = ((I.season % 4) + 4) % 4, bell4 = c => { let d = Math.abs(s - c); d = Math.min(d, 4 - d); return clamp(1 - d, 0, 1); }; const sm = st.sm || (st.sm = [bell4(0), bell4(1), bell4(2), bell4(3)]), ks = 1 - Math.exp(-dt / 5); for (let k = 0; k < 4; k++) sm[k] += (bell4(k) - sm[k]) * ks; [I.spr, I.sum, I.aut, I.win] = sm; // when years fly past, the seasons blur into one instead of flickering
      if (I.rain !== undefined) rainNow = clamp(+I.rain || 0, 0, 1); else { const y = I.S ? Math.floor(I.S.m / 12) : 0, wetYear = hash(I.S ? I.S.seed : 1, y, 3) % 100 < 28 && !V.dry; if (t > showerEnd) { shower = rnd() < (wetYear ? .6 : V.dry ? 0 : .07) ? .4 + rnd() * .6 : 0; showerEnd = t + 25 + rnd() * 45; } if (V.dry) shower = 0; rainNow = shower; } const wet = rainNow * (1 - V.snow) * (1 - .6 * I.win); st.rain = rainNow;
      events(I.events, I, t); const hush = t < hushUntil ? hushDeep : hushDeep * Math.max(0, 1 - (t - hushUntil) / 8); near(hushG, 1 - .82 * clamp(hush, 0, 1), t, hush > .05 ? 1 : 3);
      const gust = (1 + .8 * I.windy) * (.82 + .18 * Math.sin(t * .11) + .1 * Math.sin(t * .27 + 1)), low = ramp(z, .1, .85), water = V.coast * 1.3 + V.deep * .6, day = ramp(h, 6.5, 9) * (1 - ramp(h, 17.5, 20)), quiet = 1 - .35 * clamp(hush, 0, 1); let market = 0, mill = 0; const cx = I.x / B, cz = I.z / B; for (const p of V.places) { const d = Math.hypot(p.x - cx, p.z - cz), g = 1 / (1 + d * d * .35); if (p.k === 'market') market += g; else if (p.k === 'tavern') market += g * .5; else if (p.k === 'mill') mill += g; }
      loop('wind', (.2 - .1 * low + .1 * V.snow + .05 * V.rock + .05 * I.win) * gust * quiet, t); loop('leaves', .16 * Math.min(1, V.tree * 1.8) * (.35 + .65 * low) * gust * (1 - .75 * I.win) * (1 - V.snow), t); loop('sea', .3 * Math.min(1, water * 1.4) * (.45 + .55 * low), t); loop('river', .22 * Math.min(1, V.river * 3.2) * low * (1 - .4 * I.win), t); loop('rain', .24 * wet * (.4 + .6 * low), t);
      loop('crickets', .035 * I.sum * low * (1 - ramp(h, 4, 5) * (1 - ramp(h, 20, 21.5))) * (1 - wet) * (1 - V.snow) * (1 - Math.min(1, water)), t); loop('murmur', .2 * Math.min(1, market) * day * ramp(z, .35, .9) * (1 - .4 * wet), t); loop('mill', .16 * Math.min(1, mill) * (.4 + .6 * day) * ramp(z, .35, .9), t);
      work(V, I, t, dt); wild(V, I, t, dt, wet); music(V, I, t, clamp(hush, 0, 1)); }
  };
}

/* ================================================================ on, off, volumes, memory, and getting out of the way */
const KEY = 'twostrangers.sound', VOL = { master: .8, ambience: .8, music: .6 }; let saved = {}; try { saved = JSON.parse(root.localStorage.getItem(KEY) || '{}') || {}; } catch (e) { saved = {}; }
const vol = { ...VOL }; for (const k in vol) if (typeof saved[k] === 'number' && saved[k] >= 0 && saved[k] <= 1) vol[k] = saved[k]; let wanted = !!saved.on;
const keep = () => { try { root.localStorage.setItem(KEY, JSON.stringify({ ...vol, on: wanted })); } catch (e) { /* private window: forget it */ } }, curve = () => ({ master: vol.master * vol.master * 1.55, ambience: vol.ambience * vol.ambience * 1.5, music: vol.music * vol.music * 2.2 }); // ears hear in squares
let on = false, ctx = null, P = null, timer = 0, input = {}, worker = null, broken = false, bufs = {}, notes = [], asked = {}, queue = [], sleepT = 0, zoomed = 0;
function toBuffer(c, a, wide) { const b = c.createBuffer(wide ? 2 : 1, a.length, R); b.getChannelData(0).set(a); if (wide) { const h = a.length >> 1, r = b.getChannelData(1); r.set(a.subarray(h), 0); r.set(a.subarray(0, h), a.length - h); } return b; } // the right ear hears the same loop half a turn later
const keyOf = (n, v, c, id) => n === 'note' ? `note:${id}:${c.body}:${c.bright.toFixed(2)}:${v}` : n + ':' + (v || 0);
function store(k, a, n) { if (!ctx) return; bufs[k] = toBuffer(ctx, a, n in LOOPS); delete asked[k]; if (n === 'note') { notes.push(k); while (notes.length > 40) delete bufs[notes.shift()]; } } // eight clans' worth of notes, about 15 MB at most
function pump() { const j = queue.shift(); if (!j) return; try { store(j.k, Bake.bake(j.n, j.v, j.c), j.n); } catch (e) { /* that sound stays silent */ } if (queue.length) idle(pump); }
const idle = f => root.requestIdleCallback ? root.requestIdleCallback(f, { timeout: 400 }) : setTimeout(f, 30);
function want(n, v, c, id) { const k = keyOf(n, v, c, id); if (bufs[k]) return bufs[k]; if (asked[k]) return null; asked[k] = 1;
  if (worker === null) try { const u = URL.createObjectURL(new Blob(['const B=(' + Baker + ')();onmessage=e=>{const j=e.data;const a=B.bake(j.n,j.v,j.c);postMessage({k:j.k,n:j.n,a},[a.buffer]);};'], { type: 'text/javascript' })); worker = new Worker(u); const sent = worker.sent = {}; worker.onmessage = e => { delete sent[e.data.k]; store(e.data.k, e.data.a, e.data.n); }; worker.onerror = () => { worker = false; for (const q in sent) queue.push(sent[q]); idle(pump); }; } catch (e) { worker = false; }
  const j = { k, n, v, c }; if (worker) { worker.sent[k] = j; worker.postMessage(j); } else { queue.push(j); if (queue.length === 1) idle(pump); } return null; }
function tidy(i) { // whatever came in, make something sensible of it
  const sim = i.sim || root.Sim || null; let S = null; try { S = sim && sim.S(); } catch (e) { S = null; } const num = (v, d) => typeof v === 'number' && isFinite(v) ? v : d, c = i.center || {}, home = S && S.tl && S.tl[0];
  let right = i.right, rain = i.rain, windy = num(i.windy, 0); const En = root.Engine; if (En) try { // the engine knows which way we face and what the sky is doing
    if (!right && En.cam) { const q = En.cam(); if (q && isFinite(q.yaw)) right = { x: Math.cos(q.yaw), z: -Math.sin(q.yaw) }; } if (rain === undefined && En.weather) { const w = En.weather(); if (w && w.k) { rain = w.k === 'rain' ? .3 + .7 * num(w.n, 1) : 0; if (w.k === 'wind') windy = num(w.n, 1); } } } catch (e) { right = i.right; }
  return { sim, S, windy, zoom: clamp(num(i.zoom, .5), 0, 1), x: num(c.x, home ? home.x * B : 768), z: num(c.z, home ? home.y * B : 768), season: num(i.season, S ? S.m % 12 / 3 : 1), hour: ((num(i.hour, 11) % 24) + 24) % 24, right: right || { x: 1, z: 0 }, rain, near: i.near, events: i.events, clan: i.clan };
}
function beat() { if (!ctx || !P || ctx.state !== 'running') return; try { P.tick(tidy(input), ctx.currentTime + .05); input.events = undefined; } catch (e) { if (!broken) { broken = true; if (root.console) console.warn('Sound:', e); } } }
const hidden = () => typeof document !== 'undefined' && document.hidden;
function run() { clearInterval(timer); timer = 0; clearTimeout(sleepT); if (!ctx) return; if (on && !hidden()) { const p = ctx.resume(); if (p && p.catch) p.catch(() => {}); P.fade(curve().master, ctx.currentTime, .25); timer = setInterval(beat, 250); } else if (hidden()) { ctx.suspend(); } else { P.fade(0, ctx.currentTime, .12); sleepT = setTimeout(() => { if (!on && ctx) ctx.suspend(); }, 900); } }
function start() { const AC = root.AudioContext || root.webkitAudioContext; if (!AC) return false; if (!ctx) { try { ctx = new AC({ latencyHint: 'playback' }); } catch (e) { return false; } P = player(ctx, curve(), want); for (const n of ['wind', 'leaves', 'sea', 'hand', 'toll', 'peal0', 'peal1', 'peal2', 'peal3', 'peal4']) want(n); } return true; }

const Sound = {
  on: () => on, themes: SCALES.length * BODY.length, get rain() { return P ? P.st.rain : 0; },
  toggle(v) { const w = v === undefined ? !on : !!v; if (w && !start()) return false; on = wanted = w; keep(); run(); return on; },
  update(i) { if (!i) return; if (i.zoom !== undefined) zoomed = Date.now(); const ev = input.events; input = { ...input, ...i }; input.events = ev || i.events ? (ev || []).concat(i.events || []).slice(-40) : undefined; },
  scene(i) { if (!i) return; const o = { season: i.season, hour: i.hour }; if (i.x !== undefined) o.center = { x: i.x, z: i.z }; if (i.center) o.center = i.center; for (const k of ['rain', 'windy', 'right', 'near']) o[k] = i[k]; if (Date.now() - zoomed > 2000) o.zoom = typeof i.zoom === 'number' ? i.zoom : { far: .12, mid: .55, street: .95 }[i.level]; try { if (root.Engine && root.Engine.clock && root.Life && root.Life.hour) { const h = root.Life.hour({ clock: root.Engine.clock(), day: 1200 }); if (isFinite(h)) o.hour = h; } } catch (e) { /* noon will do */ } for (const k in o) if (o[k] === undefined) delete o[k]; input = { ...input, ...o }; }, event(e) { if (e && on) Sound.update({ events: [e] }); }, volume(v) { if (v === undefined) return vol.master; Sound.set('master', v); return vol.master; },
  set(k, v) { if (!(k in vol)) return; v = +v; if (!isFinite(v)) return; vol[k] = clamp(v, 0, 1); keep(); if (P && on) P.volumes(curve(), ctx.currentTime); }, get: k => vol[k], wanted: () => wanted,
  theme(id, S) { try { return theme(id, S || root.Sim && root.Sim.S()); } catch (e) { return null; } },
  play(n) { if (!ctx || !P) return; if (['vote', 'wedding', 'death', 'thunder'].includes(n)) { P.ring(n, ctx.currentTime + .1, .8, 0); return; } const v = Math.random() * (VARIANTS[n] || 1) | 0; if (want(n, v)) P.shot(n, v, ctx.currentTime + .05, .4, 0, 1); else setTimeout(() => want(n, v) && P.shot(n, v, ctx.currentTime + .05, .4, 0, 1), 700); },
  info() { if (!on) return 'Sound is off.'; if (!P) return ''; const L = P.st.level, w = { wind: 'wind', leaves: 'leaves', sea: 'the sea', river: 'a river', rain: 'rain', crickets: 'crickets', murmur: 'a market', mill: 'a mill' }, a = Object.keys(L).filter(k => L[k] > .02).sort((x, y) => L[y] - L[x]).slice(0, 3).map(k => w[k]); let c = ''; try { const S = root.Sim && root.Sim.S(), q = S && S.clans[P.st.clan]; if (q && vol.music > 0) c = ` The ${q.n} tune is on ${BODY[theme(P.st.clan, S).body][1]}.`; } catch (e) { c = ''; } return (a.length ? 'You can hear ' + a.join(', ').replace(/, ([^,]*)$/, ' and $1') + '.' : 'It is quiet.') + c; },
  loops: Bake.loops, shots: Bake.shots, state: () => P && P.st, context: () => ctx, listen() { if (!P) return null; const a = ctx.createAnalyser(); a.fftSize = 2048; P.out.connect(a); return a; },
  async offline(sec, script, o) { // the same player, into a buffer. script(t) -> what update() would have been given
    o = o || {}; const c = new (root.OfflineAudioContext || root.webkitOfflineAudioContext)(2, Math.round(sec * (o.rate || 48000)), o.rate || 48000), got = {}, get = (n, v, q, id) => { const k = keyOf(n, v, q, id); return got[k] || (got[k] = toBuffer(c, Bake.bake(n, v, q), n in LOOPS)); }, V = { ...VOL, ...(o.vol || {}) };
    const p = player(c, { master: V.master ** 2 * 1.55, ambience: V.ambience ** 2 * 1.5, music: V.music ** 2 * 2.2 }, get, o.seed || 7); for (let t = 0; t < sec; t += .25) p.tick(tidy(script(t)), t); const a = Date.now(), b = await c.startRendering(); b.took = Date.now() - a; b.shots = p.st.shots; return b; }
};
Sound.bake = Bake;
if (typeof document !== 'undefined') { document.addEventListener('visibilitychange', run); root.addEventListener && root.addEventListener('pagehide', () => { clearInterval(timer); if (ctx) ctx.suspend(); });
  if (wanted) { const go = () => { for (const e of ['pointerup', 'touchend', 'keydown']) root.removeEventListener(e, go, true); setTimeout(() => { if (wanted && !on) Sound.toggle(true); }, 0); }; for (const e of ['pointerup', 'touchend', 'keydown']) root.addEventListener(e, go, true); } } // on last time: the first tap anywhere brings it back
if (typeof module !== 'undefined' && module.exports) module.exports = Sound; else root.Sound = Sound;
})(typeof window !== 'undefined' ? window : globalThis);
