#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"
exec env \
	JAVA_HOME=/usr/lib/jvm/jdk-14.0.2 \
	RUNELITE_CLIENT_HOME=/home/maxime/.var/app/com.adamcake.Bolt/data/bolt-launcher \
	/tmp/gradle-7.6.4/bin/gradle run --no-daemon
