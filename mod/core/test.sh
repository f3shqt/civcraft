#!/bin/bash
# mod/core/test.sh [numbers] [history] [tiles] [world]   env: SEEDS="1 77" YEARS=480 : builds a private copy of the rules and the core, then compares it with Node. No Gradle, no Minecraft.
# Run it through tools/heavy.sh (it takes a minute or more).
set -e
here=$(cd "$(dirname "$0")/../.." && pwd); T=$(mktemp -d /tmp/coretest.XXXX); trap 'rm -rf $T' EXIT
want=${*:-numbers history tiles world}; SEEDS=${SEEDS:-1 77 4242}; YEARS=${YEARS:-240}
mkdir -p $T/mod $T/work $T/cls; cp -r $here/src $here/tools $T/; rsync -a --exclude build $here/mod/core $T/mod/ 2>/dev/null || cp -r $here/mod/core $T/mod/; ln -s $here/node_modules $T/node_modules
cd $T; mod/core/sync.sh | tail -1; J=mod/core/lib/rhino-1.9.3.jar
javac -J-Xmx1500m -Xlint:none -nowarn --release 21 -cp $J -d cls $(find mod/core/src -name '*.java') 2>&1 | grep -v "Picked" || true
run() { java $JO -cp $J:cls:mod/core/src/main/resources twostrangers.core.CoreTest "$@" 2>&1 | grep -v "^Picked"; return ${PIPESTATUS[0]}; }
for w in $want; do case $w in
  numbers) node mod/core/test/node_numbers.js work/n.txt; run numbers work/n.txt;;
  history) node mod/core/test/node_history.js work $YEARS $SEEDS; run history work $YEARS $SEEDS;;
  tiles) s=${SEEDS%% *}; [ -f work/node.$s.json ] || node mod/core/test/node_history.js work $YEARS $s; node mod/core/test/node_tiles.js work/node.$s.json ${EVERY:-23} work/tn.txt; run tiles work/node.$s.json ${EVERY:-23} work/tj.txt; if cmp work/tn.txt work/tj.txt; then echo "tiles: same blocks as Node"; else [ -n "$KEEP" ] && cp work/t?.txt $KEEP; exit 1; fi;;
  world) run world work/w;;
esac; done
