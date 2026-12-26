# Listens without ears: renders scenes with OfflineAudioContext, checks levels, clicks and clipping, saves spectrograms. Run: tools/heavy.sh python3 test/sound.py
import base64, io, sys, os, json, numpy as np
from playwright.sync_api import sync_playwright
import matplotlib; matplotlib.use('Agg'); import matplotlib.pyplot as plt
from scipy.signal import spectrogram, butter, sosfilt
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__))); OUT = os.path.join(ROOT, 'out', 'sound'); os.makedirs(OUT, exist_ok=True)
SC = { # name: (seconds, spot, script body returning extra input, volumes)
 'town_spring': (60, 'town', "{zoom:.95,season:0,hour:10}", {}), 'dawn_forest': (45, 'forest', "{zoom:.8,season:0,hour:5.5}", {}), 'summer_night': (45, 'forest', "{zoom:.9,season:1,hour:23}", {}),
 'market': (45, 'market', "{zoom:1,season:1,hour:12}", {'music': 0}), 'forge': (45, 'forge', "{zoom:1,season:2,hour:11}", {'music': 0}), 'beach': (45, 'beach', "{zoom:.8,season:1,hour:12}", {'music': 0}), 'river_rain': (45, 'river', "{zoom:.9,season:0,hour:12,rain:1}", {'music': 0}),
 'map': (45, 'town', "{zoom:0,season:1,hour:12}", {}), 'music_only': (90, 'town', "{zoom:.5,season:1,hour:12}", {'ambience': 0}),
 'bells': (50, 'town', "{zoom:.9,season:1,hour:12,events:t==4?[{ty:'leader',k:'vote',i:2}]:t==16?[{ty:'wedding',i:1}]:t==32?[{ty:'death',i:3}]:undefined}", {'music': 0}),
 'hush': (45, 'town', "{zoom:.9,season:1,hour:12,events:t==12?[{ty:'plague',i:3,k:'hard'}]:undefined}", {}),
 'loudest': (40, 'market', "{zoom:1,season:0,hour:9,rain:1,near:[...Array(12)].map((_,k)=>({k:['forge','build','mill','market'][k%4],x:C.x+k,z:C.z})),events:[{ty:'nudge',t:'Lightning',i:3},{ty:'wedding',i:3}]}", {'master': 1, 'ambience': 1, 'music': 1}) }
JS = """async ([name, sec, spot, body, vol, warm]) => { const S = Sim.S(), W = 96, ter = Sim.ter(), bl = k => +Object.keys(S.bl).find(i => S.bl[i].k === k && !S.bl[i].ruin), best = f => { let b = 0, v = -1; for (let i = 0; i < 9216; i++) { const x = i % W, y = i / W | 0; if (x < 4 || y < 4 || x > 91 || y > 91) continue; let n = 0; for (let q = -3; q <= 3; q++) for (let p = -3; p <= 3; p++) n += f(i + p + q * W) ? 1 : 0; if (n > v) { v = n; b = i; } } return b; };
 const i = { town: () => bl('well'), market: () => bl('market'), forge: () => bl('forge'), forest: () => best(i => ter.tree[i] && !S.bl[i]), river: () => best(i => ter.type[i] === 7), beach: () => best(i => ter.type[i] === 1) }[spot](), C = { x: (i % W + .5) * 16, z: ((i / W | 0) + .5) * 16 };
 const f = new Function('t', 'C', 'return ' + body), t0 = performance.now(), b = await Sound.offline(sec, t => ({ rain: 0, center: C, ...f(t, C) }), { vol, rate: 32000 }), L = b.getChannelData(0), R = b.getChannelData(1), o = new Float32Array(L.length * 2); o.set(L); o.set(R, L.length); const u = new Uint8Array(o.buffer); let s = ''; for (let k = 0; k < u.length; k += 32768) s += String.fromCharCode.apply(null, u.subarray(k, k + 32768)); return { a: btoa(s), took: b.took, shots: b.shots }; }"""
def main():
    only = sys.argv[1:]; bad = 0
    with sync_playwright() as p:
        br = p.chromium.launch(args=['--autoplay-policy=no-user-gesture-required']); pg = br.new_page(); errs = []; pg.on('pageerror', lambda e: errs.append(str(e))); pg.on('console', lambda m: errs.append(m.text) if m.type in ('error', 'warning') else None)
        pg.goto('file://' + ROOT + '/src/view/sound_test.html')
        for name, (sec, spot, body, vol) in SC.items():
            if only and name not in only: continue
            r = pg.evaluate(JS, [name, sec, spot, body, vol, 0]); x = np.frombuffer(base64.b64decode(r['a']), dtype='<f4').reshape(2, -1); fs = 32000; m = x.mean(0)
            pk = float(np.abs(x).max()); rm = lambda a: 20 * np.log10(np.sqrt((a ** 2).mean()) + 1e-9); win = [rm(m[k:k + fs]) for k in range(0, len(m) - fs, fs)]
            hp = np.abs(sosfilt(butter(4, 11000, 'hp', fs=fs, output='sos'), m)); med = np.array([np.median(hp[max(0, k - 400):k + 400]) for k in range(0, len(hp), 400)]).repeat(400)[:len(hp)]; clicks = int((np.diff(np.flatnonzero((hp > .02) & (hp > 40 * (med + 1e-5)))) > 800).sum()) # above every sound we make: only a jump in the wave gets here
            dc = float(abs(m.mean())); ok = pk < .99 and dc < .005 and clicks == 0; bad += not ok
            print(f"{name:13} peak {pk:.2f} level {rm(m):6.1f} dB (quietest second {min(win):6.1f}, loudest {max(win):6.1f}) clicks {clicks} dc {dc:.4f} shots {r['shots']} cpu {r['took'] / sec / 10:.2f}% {'ok' if ok else 'LOOK'}")
            f, t, s = spectrogram(m, fs, nperseg=1024, noverlap=512); fig, ax = plt.subplots(figsize=(12, 3.6)); ax.pcolormesh(t, f, 10 * np.log10(s + 1e-13), vmin=-115, vmax=-45, cmap='magma', shading='auto'); ax.set_yscale('symlog', linthresh=500); ax.set_ylim(60, 14000); ax.set_title(name); fig.tight_layout(); fig.savefig(f'{OUT}/{name}.png', dpi=70); plt.close(fig)
            import wave; w = wave.open(f'{OUT}/{name}.wav', 'wb'); w.setnchannels(2); w.setsampwidth(2); w.setframerate(fs); w.writeframes((np.clip(x.T, -1, 1) * 32767).astype('<i2').tobytes()); w.close()
        if not only: # the live path: tap, run, hide, volumes, off
            pg.reload(); pg.click('#go'); pg.wait_for_timeout(6000); a = pg.evaluate("({on:Sound.on(),info:Sound.info(),st:Sound.context().state,l:Sound.state().level,shots:Sound.state().shots})"); print('live', json.dumps(a)); bad += not (a['on'] and a['st'] == 'running' and a['l'])
            pg.evaluate("Object.defineProperty(document,'hidden',{get:()=>window.__h,configurable:true});window.__h=true;document.dispatchEvent(new Event('visibilitychange'))"); pg.wait_for_timeout(500); h = pg.evaluate("Sound.context().state"); pg.evaluate("window.__h=false;document.dispatchEvent(new Event('visibilitychange'))"); pg.wait_for_timeout(500); h2 = pg.evaluate("Sound.context().state"); print('hidden', h, 'back', h2); bad += h != 'suspended' or h2 != 'running'
            pg.click('#go'); pg.wait_for_timeout(1300); print('off', pg.evaluate("[Sound.on(),Sound.context().state,localStorage['twostrangers.sound']]")); pg.click('#go'); pg.reload(); w = pg.evaluate("[Sound.on(),Sound.wanted()]"); pg.click('h1'); pg.wait_for_timeout(300); print('after reload', w, 'after any tap', pg.evaluate("Sound.on()"))
        print('page errors', errs[:4]); br.close()
    print('PASS' if not bad and not errs else f'{bad} to look at'); sys.exit(bool(bad or errs))
main()
