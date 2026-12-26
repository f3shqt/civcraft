# The rig: the real game, without a screen
`tools/rig/setup.sh` once, then `tools/rig/run.sh [options] script.txt` (options are listed at the top of run.sh).
It starts the real 26.3 client under Xvfb with software graphics, no login, no EULA, plus our mod jar and a small
test-only helper mod (mod/, never shipped). Pictures and log land in out/shots/<name>/. Last line is RIG PASS or RIG FAIL.
It queues in tools/heavy.sh by itself (one game at a time); do not wrap it. The whole run must fit in 300 s, so about 6 pictures.
Look at the pictures: PASS only means every step ran and nothing crashed.

| Step | What it does |
| --- | --- |
| `world new <type> [seed]` | new creative world; type is part of an id, e.g. `twostrangers`, `minecraft:flat`, `-` for whatever is default |
| `world open <folder>` | reopen; the last world is `rig` (needs run.sh -k) |
| `cam x y z yaw pitch` | eye there as a spectator; yaw 0 south, 90 west, 180 north, -90 east; pitch 90 straight down |
| `look x y z tx ty tz` | eye there, looking at the second point |
| `above x z height yaw pitch` | same as cam, height counted from the real ground |
| `settle [max s]` | wait until chunks are built and drawn; `wait s`, `ticks n` |
| `shot name` | picture |
| `hud on/off`, `option distance/fov/guiscale n` | |
| `cmd ...` | command as the server; `chat /...` as the player |
| `key NAME [down/up/seconds]` | names as in InputConstants.KEY_*: `key ESCAPE`, `key W 1.5` |
| `move x y`, `click x y [right]`, `down`, `up`, `scroll n`, `type text` | mouse in GUI pixels (`widgets` prints them) |
| `press words` | click the button with those words |
| `widgets`, `screen [part of class name]`, `close` | what is open; `screen X` fails if it is not X |
| `block x y z [id]`, `column x z` | what the client has there; fails if the id differs |
| `status` | frames, memory, camera, server tick time |
| `find [name]` | picks the biggest (or named) town; after it any number may be written `tx+10`, `tz-4` |
| `view x z distance yaw pitch` | the strategy camera; `get class field` prints a static field of the mod |
