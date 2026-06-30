#!/usr/bin/env bash
set -e

basedir=$(dirname "$0")
MAVEN_PROJECTBASEDIR=$(cd "$basedir" && pwd)
MVNW_JAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"

if [ ! -f "$MVNW_JAR" ]; then
  echo "Missing Maven wrapper jar: $MVNW_JAR"
  exit 1
fi

if [ -n "$JAVA_HOME" ] && [ -x "$JAVA_HOME/bin/java" ]; then
  JAVA_CMD="$JAVA_HOME/bin/java"
else
  JAVA_CMD=java
fi

exec "$JAVA_CMD" -Dmaven.multiModuleProjectDirectory="$MAVEN_PROJECTBASEDIR" -cp "$MVNW_JAR" \
  org.apache.maven.wrapper.MavenWrapperMain "$@"
