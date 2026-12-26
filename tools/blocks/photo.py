# photo.py out_prefix save.json [zoo] : pictures of a town and of every special block in the real web engine
import sys, os, json
from playwright.sync_api import sync_playwright
R='/home/claude/swarm/'; pre, save = sys.argv[1], sys.argv[2]
S=['view/three.min.js']+['rules/%s.js'%n for n in 'sim places gods families society stock homes works walls trails'.split()]+['city/%s.js'%n for n in 'blocks land house works walls life city'.split()]+['view/engine.js']
H='<!doctype html><body style="margin:0;background:#9cf"><canvas id=c style="width:1100px;height:750px;display:block"></canvas>'+''.join('<script src="/%s"></script>'%s for s in S if os.path.exists(R+'src/'+s))
def route(r):
    u=r.request.url.split('host.test/')[-1]
    if u=='': return r.fulfill(body=H, content_type='text/html')
    if u=='save': return r.fulfill(body=open(save).read())
    p=R+'src/'+u.split('?')[0]
    return r.fulfill(body=open(p).read(), content_type='text/javascript') if os.path.exists(p) else r.abort()
with sync_playwright() as p:
    b=p.chromium.launch(args=['--use-gl=swiftshader','--enable-webgl','--ignore-gpu-blocklist']); g=b.new_page(viewport={'width':1100,'height':750})
    g.on('pageerror', lambda e: print('ERR', str(e)[:300])); g.on('console', lambda m: print(m.type, m.text[:200]) if m.type in('error','warning') and 'GPU' not in m.text else None)
    g.route('**/*', route); g.goto('https://host.test/')
    print(g.evaluate('''async()=>{Sim.load(await (await fetch('/save')).text()); City.attach(Sim); Engine.start(document.getElementById('c'),{City,Sim,Blocks}); const t=Sim.S().tl.slice().sort((a,b)=>b.pop-a.pop)[0]; window.T=t; Engine.set({day:.45,clouds:false}); return [t.x,t.y,t.pop]}'''))
    def shot(n,js):
        g.evaluate(js); g.wait_for_timeout(9000); g.screenshot(path=pre+n+'.png'); print(n, g.evaluate('JSON.stringify(Engine.stats()).slice(0,300)'))
    if len(sys.argv)<4:
        shot('a','Engine.flyTo({x:T.x*16+8,z:T.y*16+8,d:130,yaw:.7,pit:.65,ms:1})'); shot('b','Engine.flyTo({x:T.x*16+20,z:T.y*16+14,d:34,yaw:2.2,pit:.4,ms:1})')
    else:
        g.evaluate('''()=>{const L=[];let i=0;const put=(t,s,r,o)=>{const x=(i%20)*2-20,z=(i/20|0)*2-14;i++;L.push({x,y:0,z,t,s:s||'',r:r||0,...(o||{})})};
          for(const n of Blocks.names){const m=Blocks.get(n); if(m.kind!=='cube'&&m.kind!=='x'&&m.kind!=='door') put(n,'',1);} for(const t of ['redtile','thatch','plaster','ochre','terra','slate','turf','wool','bluewood','redclay','copper2cut','quartz']) for(const s of ['st','so','si','sl','fe','pl']) put(t,s,s==='pl'?1:0,{c:t==='wool'?'#c8453b':undefined});
          for(const n of Blocks.names){if(Blocks.get(n).kind==='x') put(n,'x');} for(const d of ['oak','red','blue','iron']) {put('door','do',1,{d}); const q=L[L.length-1]; L.push({...q,y:1,up:1});}
          for(const b of L.slice()) L.push({x:b.x,y:-1,z:b.z,t:'smoothstone',s:'',r:0});
          const m=Engine.model(L); const ter=Sim.ter().type; let q=0; for(let i=300;i<9000;i++){let ok=1; for(const d of [0,1,-1,2,-2,96,-96,97,95,-97,-95,192]) if(ter[i+d]!==0) ok=0; if(ok&&i%96>3&&i%96<92){q=i;break;}} window.Q=[q%96*16+8,(q/96|0)*16+8]; m.position.set(Q[0],66,Q[1]); (Engine.add||(o=>Engine.scene.add(o)))(m); }''')
        shot('zoo','Engine.flyTo({x:Q[0],z:Q[1]+2,d:62,yaw:0,pit:.95,ms:1})')
    b.close()
