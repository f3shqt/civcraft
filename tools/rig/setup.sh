#!/bin/bash
# once: builds the test-only helper mod, fetches the game's sounds and pictures, writes the list of jars
cd "$(dirname "$0")/mod" && export JAVA_HOME=/usr/lib/jvm/java-25-openjdk-amd64 && ./gradlew rigFiles --console=plain
I=$(python3 -c "import json,glob,os;print(json.load(open(os.path.expanduser('~/.gradle/caches/fabric-loom/26.3/mojang_minecraft_info.json')))['assetIndex']['id'])")
ls ~/.gradle/caches/fabric-loom/assets/indexes
F=$(ls ~/.gradle/caches/fabric-loom/assets/indexes | grep -- "$I" | head -1)
echo "--assetsDir $HOME/.gradle/caches/fabric-loom/assets --assetIndex ${F%.json}" | tee build/assets.txt
