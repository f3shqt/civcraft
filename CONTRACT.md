# One world, three faces
The owner's dream: a civilisation that starts with two strangers, runs itself overnight, and is watched like OpenTTD or Civ, in Minecraft, with Minecraft's textures.
People decide everything: nothing is a preset building. Dry, plain, slightly funny British voice; British spelling; no em dashes; never dark for its own sake.

    src/rules/*.js   the history (exists, works, balanced). One tile = one Minecraft chunk, map 96 x 96 tiles.
    src/city/*.js    turns that history into blocks. Pure JS, no browser, no Node-only calls.
    src/view/*       web page: whole world, city and street in 3D, menus. This is what the owner plays today.
    mod/             Fabric mod: runs src/rules + src/city unchanged inside Java (Rhino) and paints the blocks for real.
ref/ holds the two pages that work today (ui.js + world2d.html = 2D world; design.js + view.js + village3d.html = 3D village test). Lift whatever is useful from them.

## Scale and coordinates
- TILE = 16 blocks. Tile (tx,tz), index i = tx + tz*96. Block bx = tx*16 + 0..15, bz likewise, 0..1535. Up is y. North/south/east/west: turn r = 0 +x, 1 +z, 2 -x, 3 -z.
- Sim terrain: Sim.ter() gives type (0 deep, 1 shallow, 2 sand, 3 grass, 4 dry grass, 5 rock, 6 snow, 7 river), lvl 0..7, tree 0..3, ore 0/1 iron/2 diamond, fert.
- Sea surface is y = 62 (top water block), like Minecraft. Land is above it; one sim level is about 6 blocks.
- Sim buildings S.bl[i] occupy ONE tile = a 16 x 16 plot: {k: house|farm|well|forge|market|shrine|temple|wonder..., t: town, y, id, r4: facing, f: family head, m, r, z, lv, need, ruin}. S.rd[i] = 1 road, 2 bridge. So the sim's tiles are the town plan.

## A block
`{x, y, z, t, s, r, c, d}`: world coordinates, t material name, s shape ('' cube, 'st' stairs, 'so' outer corner stairs, 'si' inner corner stairs, 'sl' slab, 'fe' fence, 'pl' pane, 'la' lantern, 'x' plant, 'do' door, 'fl' flat like rail, 'lo' slightly low like water or farmland), r turn (slab: 0 bottom, 1 top; pane: 1 runs along z; door: facing), c optional '#rrggbb' for wool and cloth only, d door wood. Exactly as in ref/design.js.
Materials live in src/city/blocks.js (owner BLOCKS). Need a new one? Ask on the board, use it, BLOCKS adds texture and Minecraft mapping.

## The one interface everybody meets at
`src/city/city.js` (owner GLUE) exports global/`module.exports` City:

    City.attach(Sim)                       // call after Sim.create or Sim.load
    City.sig(i)        -> string           // changes exactly when tile i needs repainting. Cheap: called for all 9216 tiles a few times a minute.
    City.tile(i)       -> {ground: Int16Array(256) top y per column, top: string[256] surface material, under: string, water: bool[256] or null, blocks: Block[]}
                                           // everything standing in tile i right now. Pure function of the saved state: same state, same blocks. No Math.random, no Date.
    City.height(bx,bz) -> y                // ground level, continuous across tiles
    City.far(i)        -> {y, col, kind}   // one colour and height for the zoomed-out map
    City.people(tm)    -> [{id, x, y, z, a, act, say}]   // where everyone near a place is; see life.js. tm = {i list of tiles or null, clock: seconds}
    City.info(bx,by,bz)-> {kind, id, title, why: [{y, t, e}]}      // what did I click on, and why is it there (e = event id for Ask why)

Parts behind it, one owner each, each file exports one global object, each callable on its own for tests:

| File | Owner | Job |
| --- | --- | --- |
| src/city/land.js -> Land | LAND | Land.init(ter, seed); height, surface, under, water, cliffs, beaches, rivers, trees and wild plants per tile; roads and bridges (S.rd), paths inside towns; quarry and mine scars |
| src/rules/homes.js (sim plug-in, see ref/MODULES.md) + src/city/house.js -> House | HOUSE | homes.js: yearly, each household decides rooms, storeys, repairs, copying, towers; stored compactly in S.homes[building id]. house.js: House.build(plot, home, now) -> Block[] inside a 16 x 16 plot, with interiors |
| src/city/works.js -> Works | WORKS | Works.build(kind, plot, facts) for well, forge, market, shrine, temple, wonder, farm, dock, mill, hall, lighthouse, mine, storehouse, golem, oak, graves, statues. Also src/rules/works.js: when and why towns build docks, mills, halls, lighthouses, storehouses, by vote |
| src/rules/walls.js + src/city/walls.js -> Walls | WALLS | towns vote for walls, build over years with real stone, gates where roads cross, towers, decay |
| src/rules/stock.js | STOCK | real resources: ore veins that run out, quarrying, wood cut and regrown, storehouse contents, tools melted down, scarcity that changes towns |
| src/city/life.js -> Life | LIFE | where each person is by hour, job, home and weather; what they do; short conversations drawn from real opinions, events and gossip |
| src/city/blocks.js -> Blocks | BLOCKS | every material: 16 x 16 texture painter for the web, Minecraft block ids per shape, LOD colour |
| src/view/engine.js -> Engine | ENGINE | three.js r128 (global THREE): tile meshes, streaming, three distances, shadows, picking, camera, water, people, smoke, seasons |
| src/view/gui.js + index.html | GUI | all menus and words on screen, in the style of Minecraft books, maps, signs; replaces ref/ui.js, keeping every feature it has |
| src/view/ties.js -> Ties | TIES | the connections: trade carts and boats on real routes, lines between towns, talk bubbles, map views (clans, loyalty, beliefs, trade, needs) in 3D |
| src/view/sound.js -> Sound | SOUND | quiet generated ambience by place, season and event; off until tapped |
| mod/core | BRIDGE | Java 21 + Rhino: load the bundle, step on a worker thread, snapshots, saves, tile diffs. Fully tested here without Minecraft |
| mod/fabric (common/server) | PAINTER | Fabric project, world type, painting tiles into chunks, block mapping, commands |
| mod/fabric (client) | CLIENT | strategy camera, HUD, screens, packets, puppet people |

## House rules
- You own only your files. To change someone else's, post on the board and carry on with a stand-in. Change CONTRACT.md only by posting "CONTRACT:" on the board first.
- TALK: post when you start (what you will export, exact shapes), whenever a shape changes, when something works, and when you finish. Read the whole board at those moments. Answer questions addressed to you. Keep posts under 60 words.
- Everything optional: if another part is missing or throws, yours must still work (check `typeof X !== 'undefined'`, use a simple fallback).
- src/rules and src/city must run in Rhino after Babel: no Proxy, generators, async, regex lookbehind, BigInt, Intl, Date, Math.random, typed-array methods beyond set/fill/subarray; keep to what tools/poly.js covers (you may add to it). Wrap files in `{ }` or an IIFE like the existing ones, ending with: `if (typeof module !== 'undefined') module.exports = X; else window.X = X;`
- Rules plug-ins follow ref/MODULES.md exactly (seeded chance, caps, structured events with by and w, importance, balance, module info rows, S.<name> for storage). Total save under 2.2 MB at year 3000. Old saves must open: load() fills in defaults.
- One city tile should build in under 4 ms in Node; all tiles of one town under 400 ms. City.sig under 3 microseconds average.
- Anything over 5 s of CPU, and every browser, runs through tools/heavy.sh. Playwright python + chromium with ['--use-gl=swiftshader','--enable-webgl','--ignore-gpu-blocklist'] works; route three.min.js to src/view/three.min.js and abort font requests. Do not start more servers than you need; stop your own when done.
- Player first: mostly a phone (390 x 844, touch) and a gaming PC (1080p, 240 Hz, Radeon 9070 XT). Framerate matters to them.
- No Mojang textures, names of real brands, or copied artwork in the web version.
- Finish with a report under 180 words: what works, how you tested it, what is missing or doubtful. Be blunt about problems.

## The mod, now that downloads work here
- Maven, Fabric, Mojang and Modrinth are reachable: the mod must really compile, and be run and photographed here. One Gradle project at mod/ (owner PAINTER creates it first and posts when `gradlew build` works; core/ is plain Java 21-compatible code that also builds with javac alone).
- Target Minecraft 26.3 unless the current stable Voxy release supports a newer version; PAINTER checks and posts the choice. Voxy is optional, installed by the player, never bundled or copied. Bundle Rhino (MPL 2.0, keep its licence file).
- Do NOT accept the Minecraft EULA for the owner: never write eula=true. Test with the development client in single player and with Fabric game tests. No Microsoft login, no accounts.
- RIG owns tools/rig/*: a headless way to start the development client (xvfb + software GL), load the mod's world, move the camera, and save screenshots; everyone on the mod uses it through tools/heavy.sh.
- The city code's Java side sees exactly the City interface above. Rhino spike that already works, with identical history to Node: spike/ (Run.java, bundle.js, poly.js).
