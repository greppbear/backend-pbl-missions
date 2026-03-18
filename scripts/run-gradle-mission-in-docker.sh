#!/usr/bin/env bash
set -euo pipefail

if [[ $# -lt 1 ]]; then
  echo "usage: run-gradle-mission-in-docker.sh <mission-dir> [workspace-dir] [gradle-task ...]" >&2
  exit 1
fi

MISSION_DIR_INPUT="$1"
shift
MISSION_DIR="$(cd "$MISSION_DIR_INPUT" && pwd)"
MISSION_SLUG="$(basename "$MISSION_DIR")"
MISSION_LABEL="$(echo "$MISSION_SLUG" | sed 's/-/ /g')"
MISSION_SUMMARY_LABEL="${MISSION_SUMMARY_LABEL:-$MISSION_LABEL}"
DEFAULT_WORKSPACE="$MISSION_DIR/starter"
HOST_UID="${HOST_UID:-$(id -u)}"
HOST_GID="${HOST_GID:-$(id -g)}"
IMAGE_TAG="devcos-${MISSION_SLUG}:${RANDOM}${RANDOM}"
HELPER_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
HINTS_FILE="$MISSION_DIR/test-hints.json"

resolve_dir() {
  local input="$1"

  if [[ -d "$input" ]]; then
    (cd "$input" && pwd)
    return 0
  fi

  if [[ -d "$MISSION_DIR/$input" ]]; then
    (cd "$MISSION_DIR/$input" && pwd)
    return 0
  fi

  echo "[ERROR] workspace directory not found: $input" >&2
  exit 1
}

WORKSPACE_INPUT="$DEFAULT_WORKSPACE"
if [[ $# -gt 0 ]]; then
  if [[ -d "$1" || -d "$MISSION_DIR/$1" ]]; then
    WORKSPACE_INPUT="$1"
    shift
  fi
fi

WORKSPACE_DIR="$(resolve_dir "$WORKSPACE_INPUT")"

if [[ $# -gt 0 ]]; then
  GRADLE_ARGS=("$@")
else
  GRADLE_ARGS=(test)
fi

SHOW_TEST_SUMMARY=false
for arg in "${GRADLE_ARGS[@]}"; do
  if [[ "$arg" == "test" || "$arg" == "check" || "$arg" == "jacocoTestReport" ]]; then
    SHOW_TEST_SUMMARY=true
  fi
done

if ! command -v docker >/dev/null 2>&1; then
  echo "[ERROR] docker command not found. Docker를 먼저 설치하고 실행해 주세요." >&2
  exit 1
fi

printf -v GRADLE_ARGS_STRING '%q ' "${GRADLE_ARGS[@]}"

cleanup() {
  docker image rm -f "$IMAGE_TAG" >/dev/null 2>&1 || true
}

trap cleanup EXIT

docker build -t "$IMAGE_TAG" -f "$MISSION_DIR/Dockerfile" "$MISSION_DIR"

set +e
docker run --rm \
  --user root \
  -e HOST_UID="$HOST_UID" \
  -e HOST_GID="$HOST_GID" \
  -e HOME=/tmp \
  -e GRADLE_USER_HOME=/tmp/.gradle \
  -v "$WORKSPACE_DIR":/workspace \
  -w /workspace \
  "$IMAGE_TAG" \
  bash -lc "
    set -uo pipefail
    EXIT_CODE=0
    gradle --no-daemon --project-cache-dir /tmp/.gradle-project ${GRADLE_ARGS_STRING} || EXIT_CODE=\$?
    chown -R \"$HOST_UID:$HOST_GID\" /workspace/build 2>/dev/null || true
    chown -R \"$HOST_UID:$HOST_GID\" /workspace/.gradle 2>/dev/null || true
    exit \"\$EXIT_CODE\"
  "
EXIT_CODE=$?
set -e

if [[ "$SHOW_TEST_SUMMARY" == true ]]; then
  if [[ -f "$HINTS_FILE" ]]; then
    "$HELPER_DIR/print-junit-summary.py" "$WORKSPACE_DIR" "$MISSION_SUMMARY_LABEL" "$HINTS_FILE"
  else
    "$HELPER_DIR/print-junit-summary.py" "$WORKSPACE_DIR" "$MISSION_SUMMARY_LABEL"
  fi
fi

exit "$EXIT_CODE"
