#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
WORKSPACE_INPUT="${1:-$SCRIPT_DIR/starter}"
IMAGE_TAG="devcos-mission-01-java-string-utils:${RANDOM}${RANDOM}"
HOST_UID="${HOST_UID:-$(id -u)}"
HOST_GID="${HOST_GID:-$(id -g)}"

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

cleanup() {
  docker image rm -f "$IMAGE_TAG" >/dev/null 2>&1 || true
}

print_test_summary() {
  python3 - "$WORKSPACE_DIR" <<'PY'
import glob
import os
import sys
import xml.etree.ElementTree as ET

workspace_dir = sys.argv[1]
report_files = sorted(
    glob.glob(os.path.join(workspace_dir, "build", "test-results", "test", "*.xml"))
)

hint_map = {
    "normalizeSpaces_basicCase": "앞뒤 공백 제거만으로는 부족합니다. 내부의 연속 공백(space/tab/newline)을 하나의 공백으로 정규화해야 합니다.",
    "normalizeSpaces_nullShouldThrowIllegalArgumentException": "null 입력은 IllegalArgumentException을 던져야 합니다.",
    "reverse_basicCase": "문자열을 정확히 뒤집어야 합니다.",
    "reverse_nullShouldThrowIllegalArgumentException": "null 입력은 IllegalArgumentException을 던져야 합니다.",
    "isPalindrome_ignoreCaseAndWhitespace": "회문 판별 시 대소문자와 공백을 무시해야 합니다.",
    "isPalindrome_nullShouldThrowIllegalArgumentException": "null 입력은 IllegalArgumentException을 던져야 합니다.",
    "countWords_basicCase": "단어 수 계산 시 여러 개의 space/tab/newline 구분자를 정확히 처리해야 합니다.",
    "countWords_blankStringShouldBeZero": "공백만 있는 문자열은 단어 수 0으로 처리해야 합니다.",
    "countWords_nullShouldThrowIllegalArgumentException": "null 입력은 IllegalArgumentException을 던져야 합니다.",
}


def normalize(text):
    if not text:
        return ""
    return text.strip().replace("\r", " ").replace("\n", " ").replace("\t", " ")


def classify(class_name):
    if "PublicTest" in class_name:
        return "public"
    if "Hidden" in class_name:
        return "hidden"
    return "additional"


def status_and_reason(testcase):
    for tag, status in (("failure", "failed"), ("error", "error"), ("skipped", "skipped")):
        node = testcase.find(tag)
        if node is not None:
            reason = normalize(node.attrib.get("message") or node.text or "")
            return status, reason
    return "passed", ""


results = {
    "public": {"passed": [], "failed": [], "error": [], "skipped": []},
    "hidden": {"passed": 0, "failed": 0, "error": 0, "skipped": 0},
    "additional": {"passed": 0, "failed": 0, "error": 0, "skipped": 0},
}

for report_file in report_files:
    try:
        root = ET.parse(report_file).getroot()
    except Exception:
        continue

    for testcase in root.findall("testcase"):
        name = testcase.attrib.get("name", "(unknown)")
        class_name = testcase.attrib.get("classname", "")
        bucket = classify(class_name)
        status, reason = status_and_reason(testcase)

        if bucket == "public":
            lookup_name = name[:-2] if name.endswith("()") else name
            results["public"][status].append(
                {
                    "name": name,
                    "reason": reason,
                    "hint": hint_map.get(lookup_name, ""),
                }
            )
        else:
            results[bucket][status] += 1

print()
print("========================================")
print("Mission 01 Test Summary")
print("========================================")

if not report_files:
    print("- JUnit XML 결과를 찾지 못했습니다.")
    print("- expected path: build/test-results/test/*.xml")
    print("========================================")
    sys.exit(0)

public_passed = len(results["public"]["passed"])
public_failed = len(results["public"]["failed"])
public_errors = len(results["public"]["error"])
public_skipped = len(results["public"]["skipped"])

print(f"Public Tests: passed={public_passed}, failed={public_failed}, errors={public_errors}, skipped={public_skipped}")

if results["public"]["passed"]:
    print()
    print("[PASS]")
    for item in results["public"]["passed"]:
        print(f"- {item['name']}")

if results["public"]["failed"] or results["public"]["error"]:
    print()
    print("[FAIL]")
    for key in ("failed", "error"):
        for item in results["public"][key]:
            print(f"- {item['name']}")
            if item["hint"]:
                print(f"  hint: {item['hint']}")
            if item["reason"]:
                print(f"  reason: {item['reason']}")

if results["public"]["skipped"]:
    print()
    print("[SKIPPED]")
    for item in results["public"]["skipped"]:
        print(f"- {item['name']}")

hidden = results["hidden"]
if any(hidden.values()):
    print()
    print("Hidden Tests: passed={passed}, failed={failed}, errors={error}, skipped={skipped}".format(**hidden))
    print("- hidden test의 세부 항목은 공개하지 않습니다.")

additional = results["additional"]
if any(additional.values()):
    print()
    print("Additional Tests: passed={passed}, failed={failed}, errors={error}, skipped={skipped}".format(**additional))

print("========================================")
PY
}

trap cleanup EXIT

docker build -t "$IMAGE_TAG" -f "$SCRIPT_DIR/Dockerfile" "$SCRIPT_DIR"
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
  bash -lc '
    set -uo pipefail
    EXIT_CODE=0
    gradle --no-daemon --project-cache-dir /tmp/.gradle-project test || EXIT_CODE=$?
    chown -R "$HOST_UID:$HOST_GID" /workspace/build 2>/dev/null || true
    exit "$EXIT_CODE"
  '
EXIT_CODE=$?
set -e

print_test_summary
exit "$EXIT_CODE"
