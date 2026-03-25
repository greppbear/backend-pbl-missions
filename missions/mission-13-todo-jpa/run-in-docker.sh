#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
WORKSPACE_INPUT="$SCRIPT_DIR/starter"
if [[ $# -gt 0 && ( -d "$1" || -d "$SCRIPT_DIR/$1" ) ]]; then
  WORKSPACE_INPUT="$1"
  shift
fi

resolve_dir() {
  local input="$1"

  if [[ -d "$input" ]]; then
    (cd "$input" && pwd)
    return 0
  fi

  if [[ -d "$SCRIPT_DIR/$input" ]]; then
    (cd "$SCRIPT_DIR/$input" && pwd)
    return 0
  fi

  echo "[ERROR] workspace directory not found: $input" >&2
  exit 1
}

WORKSPACE_DIR="$(resolve_dir "$WORKSPACE_INPUT")"
ENV_FILE="$WORKSPACE_DIR/.env"
if [[ ! -f "$ENV_FILE" ]]; then
  ENV_FILE="$WORKSPACE_DIR/.env.example"
fi

if [[ ! -f "$ENV_FILE" ]]; then
  echo "[ERROR] env file not found. expected .env or .env.example in $WORKSPACE_DIR" >&2
  exit 1
fi

COMMAND="${1:-test}"
shift || true
EXTRA_GRADLE_ARGS=("$@")
HOST_UID="${HOST_UID:-$(id -u)}"
HOST_GID="${HOST_GID:-$(id -g)}"
COMPOSE_ARGS=(--env-file "$ENV_FILE")
APP_COMMAND=()
AUTO_DOWN=false
SUMMARY_AFTER=false
REQUESTED_DB_PORT="${DB_PORT:-$(awk -F= '$1=="DB_PORT" {print $2}' "$ENV_FILE" 2>/dev/null | tail -n 1)}"
REQUESTED_DB_PORT="${REQUESTED_DB_PORT:-3306}"
HOST_DB_PORT="$REQUESTED_DB_PORT"

case "$COMMAND" in
  test)
    if [[ ${#EXTRA_GRADLE_ARGS[@]} -gt 0 ]]; then
      APP_COMMAND=(gradle clean test --no-daemon "${EXTRA_GRADLE_ARGS[@]}")
    else
      APP_COMMAND=(gradle clean test jacocoTestReport --no-daemon)
    fi
    AUTO_DOWN=true
    SUMMARY_AFTER=true
    ;;
  test-mysql)
    COMPOSE_ARGS+=(-f docker-compose.yml -f docker-compose.mysql.yml)
    if [[ ${#EXTRA_GRADLE_ARGS[@]} -gt 0 ]]; then
      APP_COMMAND=(gradle clean test --no-daemon "${EXTRA_GRADLE_ARGS[@]}")
    else
      APP_COMMAND=(gradle clean test jacocoTestReport --no-daemon)
    fi
    AUTO_DOWN=true
    SUMMARY_AFTER=true
    ;;
  bootRun)
    APP_COMMAND=(gradle bootRun --no-daemon "${EXTRA_GRADLE_ARGS[@]}")
    AUTO_DOWN=true
    ;;
  bootRun-mysql)
    COMPOSE_ARGS+=(-f docker-compose.yml -f docker-compose.mysql.yml)
    APP_COMMAND=(gradle bootRun --no-daemon "${EXTRA_GRADLE_ARGS[@]}")
    AUTO_DOWN=true
    ;;
  up|up-mysql|down|ps|logs|shell|clean)
    ;;
  *)
    echo "[ERROR] unsupported command: $COMMAND" >&2
    echo "[INFO] supported commands: test, test-mysql, bootRun, bootRun-mysql, up, up-mysql, down, ps, logs, shell, clean" >&2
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

cleanup() {
  if [[ "$AUTO_DOWN" == true ]]; then
    (cd "$WORKSPACE_DIR" && DB_PORT="$HOST_DB_PORT" docker compose "${COMPOSE_ARGS[@]}" down >/dev/null 2>&1 || true)
  fi
}

trap cleanup EXIT

run_compose() {
  (cd "$WORKSPACE_DIR" && DB_PORT="$HOST_DB_PORT" docker compose "${COMPOSE_ARGS[@]}" "$@")
}

fix_workspace_permissions() {
  run_compose exec -T -u root app bash -lc "chown -R '$HOST_UID:$HOST_GID' /workspace/build /workspace/.gradle 2>/dev/null || true" >/dev/null 2>&1 || true
}

case "$COMMAND" in
  up)
    run_compose up -d db app
    exit 0
    ;;
  up-mysql)
    COMPOSE_ARGS+=( -f docker-compose.yml -f docker-compose.mysql.yml )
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
    run_compose up -d db app
    run_compose exec -T app bash -lc "gradle clean --no-daemon"
    fix_workspace_permissions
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

if [[ "$SUMMARY_AFTER" == true ]]; then
  "$SCRIPT_DIR/../../scripts/print-junit-summary.py" "$WORKSPACE_DIR" "mission 13 todo jpa"
fi

exit "$EXIT_CODE"
