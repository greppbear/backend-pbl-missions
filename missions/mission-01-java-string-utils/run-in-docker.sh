#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
MISSION_SUMMARY_LABEL="Mission 01" exec "$SCRIPT_DIR/../../scripts/run-gradle-mission-in-docker.sh" "$SCRIPT_DIR" "$@"
