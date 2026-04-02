# GitHub Setup Guide

이 문서는 GitHub Classroom에서 assignment repository를 받은 뒤, 본인의 저장소에서 채점이 정상적으로 동작하도록 처음 한 번만 해 두시면 되는 GitHub 설정을 정리합니다.

## 먼저 알아두기

이 트랙은 보통 아래 흐름으로 진행합니다.

1. 강사님께서 공유하신 GitHub Classroom 링크를 엽니다.
2. assignment를 수락합니다.
3. `devcos-pbl` 조직 안에 생성된 **본인의 assignment repository**로 이동합니다.
4. 해당 repository 안에서 브랜치를 만들고 작업합니다.
5. **본인의 assignment repository의 `main` 브랜치로 PR**을 엽니다.

주의:
- 이 가이드는 GitHub Classroom으로 받은 assignment repository를 기준으로 안내합니다.
- 원본 starter 저장소가 아니라 **본인의 assignment repository 안에서 작업하고 PR을 열어야** 채점이 동작합니다.

## 1. GitHub Actions 사용 허용

assignment repository의 `Actions` 탭으로 들어가서 workflow 사용을 허용합니다.

확인할 것:
- repository에서 Actions가 비활성화되어 있지 않은지
- workflow 실행이 차단되어 있지 않은지

## 2. Repository Secret 추가

`Settings -> Secrets and variables -> Actions -> New repository secret`에서 아래 값을 추가합니다.

### Secret

- `GRADING_REPO_DISPATCH_TOKEN`

설명:
- 채점 저장소로 `repository_dispatch`를 보내는 데 사용하는 토큰입니다.
- secret **이름**은 위와 같아야 하고, 실제 **값**은 운영자분이나 강사님께 안내받은 값을 넣으면 됩니다.

## 3. Repository Variables 추가

`Settings -> Secrets and variables -> Actions -> Variables`에서 아래 값을 추가합니다.

### Variables

- `GRADING_REPO_FULL_NAME`
- `SOURCE_REPO_FULL_NAME`
- `ALLOWED_STUDENT_OWNER_REGEX`

예시 형식:

```text
GRADING_REPO_FULL_NAME=devcos-pbl/pbl-grading-system
SOURCE_REPO_FULL_NAME=devcos-pbl/backend-pbl-missions
ALLOWED_STUDENT_OWNER_REGEX=^devcos-pbl$
```

설명:
- `GRADING_REPO_FULL_NAME`
  - 채점이 실행되는 저장소 이름입니다.
- `SOURCE_REPO_FULL_NAME`
  - starter source/template로 사용하는 원본 미션 저장소 이름입니다.
- `ALLOWED_STUDENT_OWNER_REGEX`
  - 채점 대상으로 허용할 repository owner 범위입니다.
  - GitHub Classroom으로 생성된 assignment repository를 `devcos-pbl` 안에서 운영한다면 보통 `^devcos-pbl$` 형태가 됩니다.

값은 운영자분께서 안내하신 값을 그대로 넣는 게 가장 안전합니다.

## 4. workflow 파일은 그대로 둡니다

이 저장소에는 채점 dispatch용 workflow 파일이 이미 들어 있습니다.

```text
.github/workflows/dispatch-changed-missions-grading.yml
```

이 파일은 직접 수정하지 않고 그대로 사용하면 됩니다.

## 5. 실제 사용 방법

설정이 끝났다면 아래 순서로 작업합니다.

1. assignment repository에서 새 브랜치를 만듭니다.
2. 해당 미션의 `starter/`에서 작업합니다.
3. 커밋 후 본인의 repository로 push합니다.
4. **본인의 assignment repository의 `main` 브랜치로 PR**을 엽니다.
5. PR이 열리면 changed mission 기준으로 채점이 실행됩니다.

## 6. 채점 결과는 어디서 확인하나요

채점이 시작되면 아래 위치에서 결과를 확인할 수 있습니다.

- PR의 Checks
- PR comment
- `Actions` 탭의 workflow run

일반적으로 PR comment에는 요약 결과가 보이고, workflow run에서는 실행 상태를 더 자세히 확인할 수 있습니다.

## 7. 자주 막히는 문제

### Actions가 아예 실행되지 않을 때

확인할 것:
- Actions 사용을 허용했는지
- PR을 **본인의 assignment repository 안에서** 열었는지

### 채점이 시작되지 않을 때

확인할 것:
- `GRADING_REPO_DISPATCH_TOKEN`이 들어 있는지
- variable 이름이 정확한지
- 값에 오타가 없는지

### PR은 열었는데 결과가 보이지 않을 때

확인할 것:
- 변경한 파일이 `missions/<mission-slug>/` 아래에 들어 있는지
- PR이 본인의 assignment repository의 `main`으로 열렸는지

## 마지막 체크

설정이 끝났다면 아래 항목만 확인해 두면 됩니다.

- [ ] Actions 사용 허용
- [ ] `GRADING_REPO_DISPATCH_TOKEN` 추가
- [ ] `GRADING_REPO_FULL_NAME` 추가
- [ ] `SOURCE_REPO_FULL_NAME` 추가
- [ ] `ALLOWED_STUDENT_OWNER_REGEX` 추가
- [ ] assignment repository 안에서 브랜치 PR 생성
