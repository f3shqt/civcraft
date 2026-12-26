// node tools/blocks/sheet.js out.png : contact sheet of every tile, 4x
const B = require('../../src/city/blocks.js'), z = require('zlib'), fs = require('fs');
const { n, data } = B.tiles(), C = +process.argv[4] || 28, Z = +process.argv[3] || 3, G = 2, W = C * (16 * Z + G), H = Math.ceil(n / C) * (16 * Z + G), o = Buffer.alloc(H * (W * 3 + 1), 60);
for (let y = 0; y < H; y++) o[y * (W * 3 + 1)] = 0;
for (let i = 0; i < n; i++) for (let y = 0; y < 16 * Z; y++) for (let x = 0; x < 16 * Z; x++) { const a = (i * 256 + (y / Z | 0) * 16 + (x / Z | 0)) * 4, p = ((i / C | 0) * (16 * Z + G) + y) * (W * 3 + 1) + 1 + (i % C * (16 * Z + G) + x) * 3; if (data[a + 3]) for (let c = 0; c < 3; c++) o[p + c] = data[a + c]; }
const crc = b => { let c = ~0; for (const v of b) { c ^= v; for (let k = 0; k < 8; k++) c = c & 1 ? c >>> 1 ^ 0xEDB88320 : c >>> 1; } return ~c >>> 0; }, ch = (t, d) => { const l = Buffer.alloc(4), b = Buffer.concat([Buffer.from(t), d]), e = Buffer.alloc(4); l.writeUInt32BE(d.length); e.writeUInt32BE(crc(b)); return Buffer.concat([l, b, e]); }, hd = Buffer.alloc(13); hd.writeUInt32BE(W, 0); hd.writeUInt32BE(H, 4); hd[8] = 8; hd[9] = 2;
fs.writeFileSync(process.argv[2], Buffer.concat([Buffer.from([137, 80, 78, 71, 13, 10, 26, 10]), ch('IHDR', hd), ch('IDAT', z.deflateSync(o)), ch('IEND', Buffer.alloc(0))])); console.log(n, 'tiles', W, H);
