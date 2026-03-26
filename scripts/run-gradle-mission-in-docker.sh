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
PRIMARY_COMPOSE_FILE="$WORKSPACE_DIR/docker-compose.yml"
MYSQL_COMPOSE_FILE="$WORKSPACE_DIR/docker-compose.mysql.yml"
USE_COMPOSE=false
if [[ -f "$PRIMARY_COMPOSE_FILE" ]]; then
  USE_COMPOSE=true
fi

if [[ $# -gt 0 ]]; then
  COMMAND="$1"
  shift
else
  COMMAND="test"
fi
EXTRA_ARGS=("$@")

SHOW_TEST_SUMMARY=false
for arg in "$COMMAND" "${EXTRA_ARGS[@]}"; do
  if [[ "$arg" == "test" || "$arg" == "check" || "$arg" == "jacocoTestReport" || "$arg" == test-* ]]; then
    SHOW_TEST_SUMMARY=true
  fi
done

if ! command -v docker >/dev/null 2>&1; then
  echo "[ERROR] docker command not found. Docker를 먼저 설치하고 실행해 주세요." >&2
  exit 1
fi

if [[ "$USE_COMPOSE" == false ]]; then
  GRADLE_ARGS=("$COMMAND" "${EXTRA_ARGS[@]}")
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
fi

ENV_FILE="$WORKSPACE_DIR/.env"
if [[ ! -f "$ENV_FILE" ]]; then
  ENV_FILE="$WORKSPACE_DIR/.env.example"
fi

if [[ ! -f "$ENV_FILE" ]]; then
  echo "[ERROR] env file not found. expected .env or .env.example in $WORKSPACE_DIR" >&2
  exit 1
fi

WORKSPACE_HASH_HEX="$(printf '%s' "$WORKSPACE_DIR" | sha1sum | cut -c1-8)"
WORKSPACE_HASH_DEC=$((16#$WORKSPACE_HASH_HEX))
COMPOSE_PROJECT_NAME_VALUE="${COMPOSE_PROJECT_NAME:-${MISSION_SLUG//-/_}_${WORKSPACE_HASH_HEX}}"
COMPOSE_ARGS=(--env-file "$ENV_FILE" -f docker-compose.yml)
APP_COMMAND=()
AUTO_DOWN=false
if [[ -v DB_PORT && -n "${DB_PORT:-}" ]]; then
  REQUESTED_DB_PORT="$DB_PORT"
else
  REQUESTED_DB_PORT="$((20000 + (WORKSPACE_HASH_DEC % 20000)))"
fi
HOST_DB_PORT="$REQUESTED_DB_PORT"

case "$COMMAND" in
  test)
    if [[ ${#EXTRA_ARGS[@]} -gt 0 ]]; then
      APP_COMMAND=(gradle clean test --no-daemon "${EXTRA_ARGS[@]}")
    else
      APP_COMMAND=(gradle clean test jacocoTestReport --no-daemon)
    fi
    AUTO_DOWN=true
    ;;
  test-mysql)
    if [[ ! -f "$MYSQL_COMPOSE_FILE" ]]; then
      echo "[ERROR] mysql compose file not found: $MYSQL_COMPOSE_FILE" >&2
      exit 1
    fi
    COMPOSE_ARGS+=(-f docker-compose.mysql.yml)
    if [[ ${#EXTRA_ARGS[@]} -gt 0 ]]; then
      APP_COMMAND=(gradle clean test --no-daemon "${EXTRA_ARGS[@]}")
    else
      APP_COMMAND=(gradle clean test jacocoTestReport --no-daemon)
    fi
    AUTO_DOWN=true
    ;;
  bootRun)
    APP_COMMAND=(gradle bootRun --no-daemon "${EXTRA_ARGS[@]}")
    AUTO_DOWN=true
    ;;
  bootRun-mysql)
    if [[ ! -f "$MYSQL_COMPOSE_FILE" ]]; then
      echo "[ERROR] mysql compose file not found: $MYSQL_COMPOSE_FILE" >&2
      exit 1
    fi
    COMPOSE_ARGS+=(-f docker-compose.mysql.yml)
    APP_COMMAND=(gradle bootRun --no-daemon "${EXTRA_ARGS[@]}")
    AUTO_DOWN=true
    ;;
  up)
    ;;
  up-mysql)
    if [[ ! -f "$MYSQL_COMPOSE_FILE" ]]; then
      echo "[ERROR] mysql compose file not found: $MYSQL_COMPOSE_FILE" >&2
      exit 1
    fi
    COMPOSE_ARGS+=(-f docker-compose.mysql.yml)
    ;;
  down|ps|logs|shell|clean)
    ;;
  *)
    echo "[ERROR] unsupported command: $COMMAND" >&2
    echo "[INFO] supported commands: test, bootRun, up, down, ps, logs, shell, clean" >&2
    if [[ -f "$MYSQL_COMPOSE_FILE" ]]; then
      echo "[INFO] mysql profile commands: test-mysql, bootRun-mysql, up-mysql" >&2
    fi
    exit 1
    ;;
esac

port_in_use() {
  local port="$1"
  ss -ltn "( sport = :$port )" 2>/dev/null | tail -n +2 | grep -q .
}

pick_available_db_port() {
  local candidate="$1"

  while port_in_use "$candidate"; do
    candidate=$((candidate + 1))
  done

  echo "$candidate"
}

if [[ "$COMMAND" =~ ^(test|test-mysql|bootRun|bootRun-mysql|up|up-mysql|shell|clean)$ ]]; then
  HOST_DB_PORT="$(pick_available_db_port "$REQUESTED_DB_PORT")"
  if [[ "$HOST_DB_PORT" != "$REQUESTED_DB_PORT" ]]; then
    echo "[INFO] host DB port $REQUESTED_DB_PORT is already in use. Using $HOST_DB_PORT instead."
  fi
fi

run_compose() {
  (cd "$WORKSPACE_DIR" && COMPOSE_PROJECT_NAME="$COMPOSE_PROJECT_NAME_VALUE" DB_PORT="$HOST_DB_PORT" docker compose "${COMPOSE_ARGS[@]}" "$@")
}

fix_workspace_permissions() {
  run_compose exec -T -u root app bash -lc "chown -R '$HOST_UID:$HOST_GID' /workspace/build /workspace/.gradle 2>/dev/null || true" >/dev/null 2>&1 || true
}

cleanup() {
  if [[ "$AUTO_DOWN" == true ]]; then
    (cd "$WORKSPACE_DIR" && COMPOSE_PROJECT_NAME="$COMPOSE_PROJECT_NAME_VALUE" DB_PORT="$HOST_DB_PORT" docker compose "${COMPOSE_ARGS[@]}" down -v >/dev/null 2>&1 || true)
  fi
}
trap cleanup EXIT

case "$COMMAND" in
  up|up-mysql)
    run_compose up -d db app
    exit 0
    ;;
  down)
    run_compose down
    exit 0
    ;;
  ps)
    run_compose ps
    exit 0
    ;;
  logs)
    run_compose logs -f
    exit 0
    ;;
  shell)
    run_compose up -d db app
    run_compose exec app bash
    fix_workspace_permissions
    exit 0
    ;;
  clean)
    run_compose down -v --remove-orphans
    rm -rf "$WORKSPACE_DIR/build" "$WORKSPACE_DIR/.gradle"
    exit 0
    ;;
esac

run_compose up -d db app
printf -v APP_COMMAND_STRING '%q ' "${APP_COMMAND[@]}"
set +e
run_compose exec -T app bash -lc "${APP_COMMAND_STRING}"
EXIT_CODE=$?
set -e
fix_workspace_permissions

if [[ "$SHOW_TEST_SUMMARY" == true ]]; then
  if [[ -f "$HINTS_FILE" ]]; then
    "$HELPER_DIR/print-junit-summary.py" "$WORKSPACE_DIR" "$MISSION_SUMMARY_LABEL" "$HINTS_FILE"
  else
    "$HELPER_DIR/print-junit-summary.py" "$WORKSPACE_DIR" "$MISSION_SUMMARY_LABEL"
  fi
fi

exit "$EXIT_CODE"
