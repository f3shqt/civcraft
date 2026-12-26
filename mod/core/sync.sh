#!/bin/bash
# sync.sh: after any change in src/rules, src/city or mod/core/js. Builds the ES5 bundle (kept in the jar for Rhino) and the same sources as Java classes (core/gen), which is what normally runs.
# A Java class is only used when its bundle text is exactly the one it was made from, so forgetting this costs speed, never correctness.
set -e
cd "$(dirname "$0")/../.."
( flock 7
node tools/build.js mod
node mod/core/tools/aot.js
cmp -s out/mod/bundle.js mod/core/src/main/resources/twostrangers/bundle.es5.js || cp out/mod/bundle.js mod/core/src/main/resources/twostrangers/bundle.es5.js
) 7>/tmp/core-sync.lock
