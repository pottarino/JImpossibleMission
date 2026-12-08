#!/bin/sh
cd "$(dirname "$0")" || exit 1
JDK="${JAVA_HOME:-$HOME/.jdks/openjdk-26.0.1}"
rm -rf out && mkdir -p out
"$JDK/bin/javac" -d out $(find src -name "*.java") && "$JDK/bin/java" -cp out controller.JImpossibleMission
