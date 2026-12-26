# engine_shot.py out_dir W H query shots.json : opens test/engine.html and takes pictures. Run through tools/heavy.sh
import sys, json, http.server, threading, functools, os, time
from playwright.sync_api import sync_playwright
out, w, h, q, shots = sys.argv[1], int(sys.argv[2]), int(sys.argv[3]), sys.argv[4], json.load(open(sys.argv[5]))
root = os.path.dirname(os.path.dirname(os.path.abspath(__file__))); os.makedirs(out, exist_ok=True)
class H(http.server.SimpleHTTPRequestHandler):
    def log_message(self, *a): pass
srv = http.server.ThreadingHTTPServer(('127.0.0.1', 0), functools.partial(H, directory=root)); threading.Thread(target=srv.serve_forever, daemon=True).start()
with sync_playwright() as p:
    b = p.chromium.launch(args=['--use-gl=angle', '--use-angle=swiftshader', '--enable-webgl', '--ignore-gpu-blocklist', '--enable-unsafe-swiftshader'])
    pg = b.new_page(viewport={'width': w, 'height': h}, device_scale_factor=float(os.environ.get('DPR', '1')), has_touch=w < 700)
    pg.on('console', lambda m: print('[' + m.type + ']', m.text[:1500])); pg.on('pageerror', lambda e: print('[pageerror]', str(e)[:800]))
    pg.goto(f'http://127.0.0.1:{srv.server_address[1]}/test/engine.html?{q}'); print('started', pg.evaluate('window.boot'))
    for s in shots:
        t = time.time(); r = pg.evaluate('async s => { if (s.js) await eval("(async () => {" + s.js + "})()"); if (s.fly) Engine.flyTo({ ...s.fly, ms: 0 }); const n = await settle(s.max || 400); return [n, Engine.stats()]; }', s)
        if not s.get('noshot'): pg.screenshot(path=f"{out}/{s['name']}.png")
        print(s['name'], round(time.time() - t, 1), 's', json.dumps(r))
    b.close()
