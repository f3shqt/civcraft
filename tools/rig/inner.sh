#!/bin/bash
# called by run.sh, inside a heavy slot
touch "$RAN"
OUT=$ROOT/out/shots/$NAME; RUN=/tmp/ts-rig; mkdir -p "$OUT" "$RUN"; rm -f "$OUT"/*.png "$OUT"/log.txt
[ "$KEEP" = 1 ] || rm -rf "$RUN/saves"
rm -rf "$RUN/crash-reports" "$RUN/logs"
XP= JP= TP=
clean() { trap - EXIT; [ -n "$TP" ] && kill $TP 2>/dev/null; if [ -n "$JP" ] && kill -0 $JP 2>/dev/null; then kill $JP; for i in 1 2 3 4 5 6; do kill -0 $JP 2>/dev/null || break; sleep 0.5; done; kill -9 $JP 2>/dev/null; fi; [ -n "$XP" ] && kill $XP 2>/dev/null; wait 2>/dev/null; }
trap clean EXIT; trap 'echo "RIG FAIL: stopped from outside"; clean; exit 1' TERM INT HUP
W=${SIZE%x*} H=${SIZE#*x}
exec 6<><(:); Xvfb -displayfd 6 -screen 0 ${W}x${H}x24 -nolisten tcp >/dev/null 2>&1 & XP=$!
read -t 15 -u 6 D || { echo "RIG FAIL: Xvfb did not start"; exit 1; }
export DISPLAY=:$D LIBGL_ALWAYS_SOFTWARE=1 GALLIUM_DRIVER=llvmpipe LP_NUM_THREADS=2 VK_DRIVER_FILES=/usr/share/vulkan/icd.d/lvp_icd.json ALSOFT_DRIVERS=null SDL_VIDEODRIVER=x11 SDL_VIDEO_FORCE_EGL=1
API=opengl; [ "$GFX" = vulkan ] && API=vulkan
cat > "$RUN/options.txt" <<O
pauseOnLostFocus:false
renderDistance:${DIST:-6}
simulationDistance:5
maxFps:30
enableVsync:false
guiScale:2
onboardAccessibility:false
tutorialStep:none
skipMultiplayerWarning:true
joinedFirstServer:true
narrator:0
soundCategory_master:0.0
ao:true
renderClouds:"fast"
mipmapLevels:2
chunkSectionFadeInTime:0.0
telemetryOptInExtra:false
menuBackgroundBlurriness:0
O
MODS=$RIG/mod/build/libs/ts-rig-1.0.jar; [ "$JAR" = none ] || MODS=$MODS:$JAR; MODS=$MODS$EXTRA
unset JAVA_TOOL_OPTIONS _JAVA_OPTIONS
A=$(cat "$RIG/mod/build/assets.txt")
echo "[rig] mod $JAR ($( [ -f "$JAR" ] && date -r "$JAR" +%H:%M:%S)), $API, $SIZE, heap $MEM MB"
cd "$RUN"
/usr/lib/jvm/java-25-openjdk-amd64/bin/java -Xmx${MEM}m -Xms256m -Xss2m -XX:+UseSerialGC -XX:TieredStopAtLevel=${TIER:-1} -XX:MaxMetaspaceSize=400m -XX:MaxDirectMemorySize=400m \
  --enable-native-access=ALL-UNNAMED --sun-misc-unsafe-memory-access=allow \
  -Dfabric.development=true -Dfabric.addMods="$MODS" -Dfabric.log.level=info \
  -Dts.rig.script="$SCRIPT" -Dts.rig.shots="$OUT" ${JOPT:-} \
  -cp "$(cat "$RIG/mod/build/classpath.txt")" net.fabricmc.loader.impl.launch.knot.KnotClient \
  --accessToken 0 --version 26.3 --username Watcher --offlineDeveloperMode --gameDir "$RUN" $A --width $W --height $H --graphicsBackend $API >"$OUT/log.txt" 2>&1 & JP=$!
tail -n +1 --pid=$JP -f "$OUT/log.txt" 2>/dev/null | grep --line-buffered -E '\[rig\] ' & TP=$!
PEAK=0; T0=$SECONDS
while kill -0 $JP 2>/dev/null; do
  M=$(awk '/VmRSS/{print int($2/1024)}' /proc/$JP/status 2>/dev/null); [ "${M:-0}" -gt $PEAK ] && PEAK=$M
  [ $((SECONDS-T0)) -gt $LIMIT ] && { echo "RIG FAIL: over $LIMIT s"; LATE=1; /usr/lib/jvm/java-25-openjdk-amd64/bin/jstack $JP > "$OUT/threads.txt" 2>&1; clean; break; }
  sleep 1
done
wait $JP 2>/dev/null; C=$?; JP=; sleep 0.5
CR=$(ls "$RUN"/crash-reports/*.txt 2>/dev/null | head -1); [ -n "$CR" ] && cp "$CR" "$OUT/crash.txt" && echo "RIG: CRASH, see $OUT/crash.txt" && head -30 "$OUT/crash.txt" || rm -f "$OUT/crash.txt"
echo "--- warnings and errors that mention the mod"; grep -iE 'WARN|ERROR|exception|Caused' "$OUT/log.txt" | grep -iE 'twostrangers|two-strangers|mixin' | sort | uniq -c | sort -rn | head -15
echo "--- $(ls "$OUT"/*.png 2>/dev/null | wc -l) pictures in $OUT, $((SECONDS-T0)) s, peak memory $PEAK MB, exit $C"
if [ -z "${LATE:-}" ] && [ -z "$CR" ] && grep -q '\[rig\] PASS' "$OUT/log.txt"; then echo "RIG PASS"; exit 0; fi
grep '\[rig\] FAIL' "$OUT/log.txt" | head; echo "RIG FAIL (log: $OUT/log.txt)"; exit 1
