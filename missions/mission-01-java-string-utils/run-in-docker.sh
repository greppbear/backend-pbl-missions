#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
WORKSPACE_DIR="${1:-$SCRIPT_DIR/starter}"
IMAGE_TAG="devcos-mission-01-java-string-utils:${RANDOM}${RANDOM}"
HOST_UID="${HOST_UID:-$(id -u)}"
HOST_GID="${HOST_GID:-$(id -g)}"

cleanup() {
  docker image rm -f "$IMAGE_TAG" >/dev/null 2>&1 || true
}

trap cleanup EXIT

docker build -t "$IMAGE_TAG" -f "$SCRIPT_DIR/Dockerfile" "$SCRIPT_DIR"
docker run --rm \
  --user root \
  -e HOST_UID="$HOST_UID" \
  -e HOST_GID="$HOST_GID" \
  -e HOME=/tmp \
  -e GRADLE_USER_HOME=/tmp/.gradle \
  -v "$WORKSPACE_DIR":/workspace \
  -w /workspace \
  "$IMAGE_TAG" \
  bash -lc '
    set -euo pipefail
    gradle --no-daemon --project-cache-dir /tmp/.gradle-project test
    chown -R "$HOST_UID:$HOST_GID" /workspace/build 2>/dev/null || true
  '
