#!/usr/bin/env python3
import glob
import json
import os
import sys
import xml.etree.ElementTree as ET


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


def append_items(items, include_reason=False, include_hint=False):
    for item in items:
        print(f"- {item['name']}")
        if include_hint and item.get("hint"):
            print(f"  hint: {item['hint']}")
        if include_reason and item["reason"]:
            print(f"  reason: {item['reason']}")


workspace_dir = sys.argv[1]
mission_label = sys.argv[2] if len(sys.argv) > 2 else os.path.basename(os.path.dirname(workspace_dir))
hints_file = sys.argv[3] if len(sys.argv) > 3 else ""
report_files = sorted(glob.glob(os.path.join(workspace_dir, "build", "test-results", "test", "*.xml")))

hint_map = {}
if hints_file and os.path.isfile(hints_file):
    try:
        with open(hints_file, encoding="utf-8") as f:
            loaded = json.load(f)
        if isinstance(loaded, dict):
            hint_map = {
                str(key): str(value)
                for key, value in loaded.items()
                if isinstance(key, str) and isinstance(value, str)
            }
    except Exception:
        hint_map = {}

results = {
    "public": {"passed": [], "failed": [], "error": [], "skipped": []},
    "hidden": {"passed": 0, "failed": 0, "error": 0, "skipped": 0},
    "additional": {"passed": 0, "failed": 0, "error": 0, "skipped": 0},
}

print()
print("========================================")
print(f"{mission_label} Test Summary")
print("========================================")

if not report_files:
    print("- JUnit XML 결과를 찾지 못했습니다.")
    print("- expected path: build/test-results/test/*.xml")
    print("========================================")
    sys.exit(0)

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
                {"name": name, "reason": reason, "hint": hint_map.get(lookup_name, "")}
            )
        else:
            results[bucket][status] += 1

public = results["public"]
print(
    "Public Tests: passed={passed}, failed={failed}, errors={error}, skipped={skipped}".format(
        passed=len(public["passed"]),
        failed=len(public["failed"]),
        error=len(public["error"]),
        skipped=len(public["skipped"]),
    )
)

if public["passed"]:
    print()
    print("[PASS]")
    append_items(public["passed"])

if public["failed"] or public["error"]:
    print()
    print("[FAIL]")
    append_items(public["failed"], include_reason=True, include_hint=True)
    append_items(public["error"], include_reason=True, include_hint=True)

if public["skipped"]:
    print()
    print("[SKIPPED]")
    append_items(public["skipped"])

for bucket_name, label in (("hidden", "Hidden Tests"), ("additional", "Additional Tests")):
    bucket = results[bucket_name]
    if any(bucket.values()):
        print()
        print(
            label + ": passed={passed}, failed={failed}, errors={error}, skipped={skipped}".format(**bucket)
        )
        if bucket_name == "hidden":
            print("- hidden test의 세부 항목은 공개하지 않습니다.")

print("========================================")
