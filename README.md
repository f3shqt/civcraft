# CivCraft (Two Strangers)

An autonomous civilisation and living town simulation built as a **Minecraft 26.3 Fabric mod**, backed by a deterministic JavaScript simulation & procedural city engine compiled ahead-of-time to Java bytecode (plus a shared browser 3D prototype).

Start with two settlers on a `1536 × 1536`-block island (`96 × 96` chunks), watch towns grow, vote on walls and public works, trade, split into clans, mine finite ore veins, and build real furnished Minecraft architecture—all viewable from a smooth Civ-style overhead strategy camera or down at street level.

---

## Features

- **Deterministic Civilisation Simulation (`src/rules/`)**
  - Seeded, reproducible history covering families & opinions (`families.js`), clans, trade, diplomacy, and beliefs (`society.js`, `sim.js`), household expansion (`homes.js`), voted public works (`works.js`), stone town walls & gates (`walls.js`), finite resources & storehouses (`stock.js`), roads & trails (`trails.js`), landmarks (`places.js`), and player nudges / counterfactual "what if?" simulations (`gods.js`).
  - Compact saves stay under `2.2 MB` even at Year 3000, with atomic backup recovery (`.bak`).
- **Procedural Block City & Daily Life (`src/city/`)**
  - Pure deterministic block generation (`city.js`, `land.js`, `house.js`, `works.js`, `walls.js`, `blocks.js`): smooth graded terrain, widening rivers, paved lanes, multi-room furnished houses, markets, docks, mills, temples, fortresses, and ruins.
  - Per-resident schedules, poses, jobs, and context-aware speech bubbles (`life.js`).
- **AOT Java + Rhino Core (`mod/core/`)**
  - Compiles the JS simulation and city rules ahead-of-time into Java classes (`mod/core/tools/aot.js`) with Rhino 1.9.3 fallback—matching Node byte-for-byte while skipping 100 years in under 5 seconds on a background worker thread.
- **Minecraft 26.3 Fabric Mod (`mod/fabric/`)**
  - **Custom World Type (`Two Strangers`)**: Paints real Minecraft chunks directly from the simulation (`0.1–0.2 ms` avg painter tick), stocks town chests, and assigns accurate biomes (`LandBiomes`).
  - **Civ-Style Full-Island 1×1 Streaming LoD (`FarMap` + `Surface`)**: Streams compressed 1×1 block surface snapshots for every town and valley across the island so zoomed-out views stay crisp without flying over every town first, seamlessly handing off to real Minecraft chunks (and yielding automatically if Voxy is installed).
  - **Drifting 3D Fog-of-War Clouds (`Clouds`)**: Multi-tier Minecraft-style cumulus clouds veil unexplored territory and part smoothly as towns expand or new villages settle.
  - **Strategy Camera, Map Lenses & Books (`StrategyScreen`, `Book`, `Drape`, `Folk`)**: Free-cursor pan/orbit/zoom, animated villagers, clickable lore/history books, and 6 map modes including a clean nametags-only `Off` mode.
- **Shared Browser 3D Prototype (`src/view/`)**
  - Early Three.js viewer (`engine.js`, `gui.js`, `ties.js`, `sound.js`) powered by the same `src/rules` and `src/city` engine.

---

## Controls (In-Game)

| Key | Action |
| --- | --- |
| `V` | Toggle Strategy View (overhead) ↔ Walking (first-person) |
| `WASD` / Left-drag / Scroll | Pan & zoom camera |
| Right-drag / `Q` `E` `R` `F` | Orbit & tilt camera |
| `Space` / `0`–`3` | Pause / set simulation speed |
| `M` / `Shift+M` | Cycle Map Modes (`Off`, `Clans`, `Loyalty`, `Beliefs`, `Trade`, `Needs`) / jump straight to `Off` |
| `K` | Toggle Fog-of-War clouds |
| `J` `T` `P` `C` `B` `O` `G` | Open Chronicle, Towns, People, Clans, Beliefs, World, or Nudges |
| `H` / `N` / `F1` | Fly home / face north / hide HUD |

---

## Project Layout

```text
src/
  rules/      # Deterministic civ simulation modules (pure JS)
  city/       # Procedural terrain, architecture, walls, blocks, daily life (pure JS)
  view/       # Browser Three.js prototype sharing src/rules + src/city
mod/
  core/       # Standalone Java AOT + Rhino engine, save recovery, CoreTest
  fabric/     # Minecraft 26.3 Fabric mod (server painter, networking, strategy client, gametest)
test/         # Node unit, balance, prose, terrain, house, and daily-life test suites
tools/        # Bundler (build.js), AOT transpiler, and headless visual test rig
```

---

## Building & Testing

**Requirements:** Node.js 22+, Java 25 (for Minecraft 26.3 / Fabric Loom).

1. **Sync JS rules & city into the Java AOT core** (required after editing `src/rules/`, `src/city/`, or `mod/core/js/`):
   ```bash
   node tools/build.js mod
   node mod/core/tools/aot.js
   cp out/mod/bundle.js mod/core/src/main/resources/twostrangers/bundle.es5.js
   ```

2. **Build the Fabric mod `.jar` and run Fabric GameTests**:
   ```bash
   cd mod
   ./gradlew build runGameTest
   ```
   Output jar: `mod/build/libs/two-strangers-0.1.0.jar` (drop into a Minecraft **26.3** Fabric instance with Fabric Loader `>= 0.20.1` and Fabric API `0.170.0+26.3`, then select World Type **Two Strangers** under *More World Options*).

3. **Run JS simulation & city tests**:
   ```bash
   node test/prose.js
   node test/life.js 17 200
   ```

---

## Roadmap (WIP)

Planned next milestones:
- Player-driven **town/city-builder loop** alongside autonomous AI neighbour towns for trade and diplomacy
- Deeper **farming, forestry, quarrying, stockpiles, and resource chains**
- **Slow-burn Era progression** (Stone Age through Modern, gated by real infrastructure and supply chains)
- **Weather and seasons** (visual and mechanical)
