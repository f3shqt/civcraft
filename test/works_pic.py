# tools/heavy.sh python3 test/works_pic.py [name ...] : pictures of works.js into out/works/. Sheets are listed in test/works_sheets.js
import sys, json, subprocess, os
from playwright.sync_api import sync_playwright
root=os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
sheets=json.loads(subprocess.check_output(['node',root+'/test/works_sheets.js']));want=sys.argv[1:]
with sync_playwright() as p:
    b=p.chromium.launch(args=['--use-gl=swiftshader','--enable-webgl','--ignore-gpu-blocklist']);g=b.new_page(viewport={'width':1600,'height':1100});g.on('pageerror',lambda e:print('ERR',e))
    def serve(r):
        f=root+r.request.url.split('http://w.test')[1]
        r.fulfill(path=f) if os.path.exists(f) else r.abort()
    g.route('http://w.test/**',serve);g.goto('http://w.test/test/works_pic.html')
    for n,s in sheets.items():
        if want and n not in want: continue
        print(n,g.evaluate('([a,b])=>show(a,b)',[s['items'],s.get('o',{})]));g.locator('canvas').screenshot(path=f'{root}/out/works/{n}.png')
    b.close()
