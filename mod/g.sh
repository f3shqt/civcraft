#!/bin/bash
# g.sh <gradle args>: the one way to run Gradle here. Uses JDK 25, one build at a time.
# ./g.sh build | ./g.sh runGameTest | ./g.sh runClient
cd "$(dirname "$0")" && export JAVA_HOME=/usr/lib/jvm/java-25-openjdk-amd64
exec 8>/tmp/gradle-mod.lock; flock 8
exec ./gradlew --no-daemon --console=plain "$@"
