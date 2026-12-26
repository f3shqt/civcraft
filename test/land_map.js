// node test/land_map.js save out.png : the whole map from above, one pixel per block, shaded
const fs=require('fs'),Sim=require('../src/rules/sim.js'),Land=require('../src/city/land.js');Sim.load(fs.readFileSync(process.argv[2],'utf8'));Land.attach(Sim);
const src=fs.readFileSync(__dirname+'/land_pic.js','utf8'),C=eval('('+src.match(/const C = (\{[^}]*\})/)[1]+')'),n=1536,b=Buffer.alloc(n*n*3);
for(let i=0;i<9216;i++){const g=Land.tile(i),hy=new Int16Array(256),nm=[];for(let k=0;k<256;k++){hy[k]=g.ground[k];nm[k]=g.top[k];if(g.wl&&g.wl[k]){hy[k]=g.wl[k];nm[k]='water'}}for(const o of g.blocks)if(o.s!=='x'){const k=(o.x&15)+(o.z&15)*16;if(o.y>hy[k]){hy[k]=o.y;nm[k]=o.t}}
for(let k=0;k<256;k++){const x=k&15,z=k>>4,p=((i%96)*16+x+((i/96|0)*16+z)*n)*3,h=C[nm[k]]||'ff00ff',d=(x?hy[k]-hy[k-1]:0)+(z?hy[k]-hy[k-16]:0),dep=nm[k]==='water'?Math.max(.55,1.1-(g.wl[k]-g.ground[k])*.03):1,s=dep*Math.max(.55,Math.min(1.35,1+d*.07));for(let q=0;q<3;q++)b[p+q]=Math.min(255,parseInt(h.slice(q*2,q*2+2),16)*s)}}
fs.writeFileSync(process.argv[3],Buffer.concat([Buffer.from(`P6 ${n} ${n} 255\n`),b]));
