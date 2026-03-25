# GitHub Setup Guide

이 문서는 `backend-pbl-missions`를 `pbl-grading-system`와 연결해 GitHub Actions 기반 자동 채점을 운영할 때 필요한 설정을 정리합니다.

## 목표 흐름

1. 학생이 본인 저장소에서 PR 생성
2. changed mission 감지
3. `pbl-grading-system`로 `repository_dispatch` 전송
4. public/hidden test 실행
5. PR comment와 check result 확인

## 학생 저장소에서 필요한 설정

### 1. Actions 활성화

- `Actions` 탭에서 workflow 사용을 허용합니다.

### 2. Repository Secret

- `GRADING_REPO_DISPATCH_TOKEN`

이 토큰은 grading 저장소에 `repository_dispatch`를 보내는 데 사용합니다.

### 3. Repository Variables

- `GRADING_REPO_FULL_NAME=<org>/pbl-grading-system`
- `SOURCE_REPO_FULL_NAME=<org>/backend-pbl-missions`
- `ALLOWED_STUDENT_OWNER_REGEX=^<org>$`

## grading 저장소에서 필요한 설정

`pbl-grading-system`에는 아래 secret이 필요합니다.

- `STUDENT_REPO_TOKEN`

이 토큰은 학생 저장소 checkout과 PR comment 작성에 사용합니다.

## 사용하는 workflow

학생 저장소 workflow:
- `.github/workflows/dispatch-changed-missions-grading.yml`

채점 저장소 workflow:
- `pbl-grading-system/.github/workflows/grade-mission-from-dispatch-generic.yml`
- `pbl-grading-system/.github/workflows/grade-mission-generic-reusable.yml`

## 운영 메모

- 이 workflow는 같은 저장소 내부 PR만 허용합니다.
- 변경된 mission 디렉토리만 골라서 dispatch합니다.
- 여러 미션이 동시에 바뀌면 미션별로 dispatch를 따로 보냅니다.
- V1 기본 트랙과는 grading 저장소를 분리해 운영하는 전제를 가집니다.
- 학생 PR comment에는 `Total tests / Passed / Failed / Errors / Skipped`만 표시됩니다.
- hidden 테스트의 개별 결과와 기준 설명은 학생 저장소에 공개하지 않고, 강사는 `pbl-grading-system` workflow run에서만 확인합니다.
