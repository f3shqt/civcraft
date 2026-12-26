// node test/node_history.js DIR YEARS SEED... : the same worlds in Node, with the same nudges, for test.sh to compare byte for byte
const path = require('path'), fs = require('fs'), Sim = require(path.join(__dirname, '../../../src/rules/sim.js')), [, , dir, years, ...seeds] = process.argv;
for (const s of seeds) { Sim.create(+s); const t = process.cpuUsage().user, P = ['harvest', 'lightning', 'star', 'people', 'settle']; let said = '';
  for (let m = 0; m < years * 12; m++) { Sim.step(); if (m % 700 === 699) { const T = Sim.S().tl[0], k = P[(m / 700 | 0) % 5]; said += Sim.power[k](T ? T.x + T.y * 96 + (k === 'settle' ? 12 : 0) : 0) + '\n'; } if (m === years * 6) fs.writeFileSync(`${dir}/half.${s}.json`, Sim.save()); }
  console.log(`node seed ${s}: ${years} years, ${Sim.S().people.length} people, ${((process.cpuUsage().user - t) / 1e6).toFixed(1)} s`); fs.writeFileSync(`${dir}/node.${s}.json`, Sim.save()); fs.writeFileSync(`${dir}/node.${s}.txt`, said); }
