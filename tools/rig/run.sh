#!/bin/bash
# run.sh [options] script.txt : start the real Minecraft development client with no screen and no graphics card,
# drive it with the script, save pictures to out/shots/<name>/ and the log beside them. Exit 0 pass, 1 fail.
#   -n name       folder under out/shots (default: name of the script)
#   -j jar        the mod to test (default: newest mod/build/libs/two-strangers-*.jar; -j none = plain game)
#   -g gl|vulkan  graphics path (default gl)         -s 960x540  window size
#   -m 1700       Java heap in MB                    -t 280      seconds before it is stopped
#   -k            keep the world of the last run (then use: world open rig)
#   -x jar        one more mod (Voxy, for example), may be repeated
# Queues by itself: one game at a time, and one of the two slots of tools/heavy.sh. Do not wrap it in heavy.sh.
set -u
RIG=$(cd "$(dirname "$0")" && pwd); ROOT=$(cd "$RIG/../.." && pwd)
NAME= JAR= GFX=gl SIZE=960x540 MEM=1700 LIMIT=280 KEEP=0 EXTRA=
while getopts n:j:g:s:m:t:kx: o; do case $o in
 n) NAME=$OPTARG;; j) JAR=$OPTARG;; g) GFX=$OPTARG;; s) SIZE=$OPTARG;; m) MEM=$OPTARG;; t) LIMIT=$OPTARG;; k) KEEP=1;; x) EXTRA="$EXTRA:$(realpath "$OPTARG")";; *) exit 2;;
esac; done; shift $((OPTIND-1))
SCRIPT=$(realpath "${1:?give a script, see tools/rig/scripts}")
NAME=${NAME:-$(basename "$SCRIPT" .txt)}
[ -z "$JAR" ] && JAR=$(ls -t "$ROOT"/mod/build/libs/two-strangers-*.jar 2>/dev/null | grep -v sources | head -1)
[ -z "$JAR" ] && { echo "RIG FAIL: no mod jar in mod/build/libs, build first (mod/g.sh build) or use -j none"; exit 1; }
[ -f "$RIG/mod/build/classpath.txt" ] || { echo "RIG FAIL: run tools/rig/setup.sh once"; exit 1; }
exec 7>/tmp/rig.lock; flock 7
export RIG ROOT NAME JAR GFX SIZE MEM LIMIT KEEP EXTRA SCRIPT
export RAN=/tmp/rig.ran; rm -f $RAN; R=1
for try in 1 2 3; do                      # heavy.sh gives up quietly (exit 0) after ten minutes in the queue
  "$ROOT/tools/heavy.sh" "$RIG/inner.sh" 7>&-; R=$?
  [ -f $RAN ] && break
  echo "RIG: no free slot in tools/heavy.sh yet (try $try)"; R=1
done
[ -f $RAN ] || echo "RIG FAIL: never got a slot, nothing was tested"
[ $R = 124 ] && echo "RIG FAIL: stopped by the 300 s limit of tools/heavy.sh"
exit $R
