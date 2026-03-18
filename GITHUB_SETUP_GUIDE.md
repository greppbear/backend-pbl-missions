# GitHub 초기 설정 가이드

이 문서는 `devcos-pbl` 조직 안에서 `backend-pbl-missions`를 fork하여 과제를 진행하는 학생을 위한 GitHub 초기 설정 안내입니다.

이 가이드는 **본인 fork 저장소를 private으로 사용**하는 것을 기준으로 작성되었습니다.

중요:
- PR은 반드시 **학생 본인 저장소 안에서** 열어야 합니다.
- 즉, `feature 브랜치 -> 내 저장소 main` 형태여야 합니다.
- 원본 저장소(`devcos-pbl/backend-pbl-missions`)로 직접 PR을 보내는 방식이 아닙니다.

## 1) 먼저 fork를 만듭니다

1. `devcos-pbl/backend-pbl-missions` 저장소를 fork합니다.
2. fork한 저장소가 `devcos-pbl` 조직 안에 생성되었는지 확인합니다.
3. fork한 저장소를 `private`로 전환합니다.
4. 로컬에서 본인 fork 저장소를 clone합니다.

## 2) GitHub Actions를 허용합니다

private fork 저장소는 GitHub Actions가 바로 동작하지 않을 수 있습니다.

학생 저장소에서 아래 순서로 확인하세요.

1. `Actions` 탭으로 이동
2. `I understand my workflows, go ahead and enable them` 클릭

체크:
- 저장소의 `Actions` 탭이 보이는지 확인합니다.
- PR 생성 후 workflow가 실행되지 않는다면 가장 먼저 이 설정을 다시 확인합니다.

1. `Settings`
2. `Actions`
3. `General`
4. `Actions permissions`에서 GitHub Actions 사용이 가능하도록 설정합니다.
5. 필요한 경우 workflow 실행을 허용합니다.


## 3) Repository Secret를 추가합니다

학생 저장소에서 아래 경로로 이동합니다.

1. `Settings`
2. `Secrets and variables`
3. `Actions`
4. `Secrets` 탭
5. `New repository secret`

아래 값을 추가합니다.

- 이름: `GRADING_REPO_DISPATCH_TOKEN`
- 값: 강사 또는 운영 매니저가 제공한 채점 토큰

주의:
- 이 값은 직접 임의로 만들면 안 됩니다.
- 반드시 강사/운영 매니저가 안내한 값을 사용해야 합니다.
- 값 입력 후 `Add secret`을 눌러 저장합니다.

## 4) Repository Variable를 추가합니다

학생 저장소에서 아래 경로로 이동합니다.

1. `Settings`
2. `Secrets and variables`
3. `Actions`
4. `Variables` 탭
5. `New repository variable`

아래 값을 추가합니다.

- 이름: `GRADING_REPO_FULL_NAME`
- 값: `devcos-pbl/pbl-grading-system`
- 저장 후 `Add variable`을 누릅니다.

아래 값도 함께 추가합니다.

- 이름: `SOURCE_REPO_FULL_NAME`
- 값: `devcos-pbl/backend-pbl-missions`

- 이름: `ALLOWED_STUDENT_OWNER_REGEX`
- 값: `^devcos-pbl$`

최종적으로 아래 1개의 secret과 3개의 variable이 있어야 합니다.

- Secret
  - `GRADING_REPO_DISPATCH_TOKEN`
- Variables
  - `GRADING_REPO_FULL_NAME`
  - `SOURCE_REPO_FULL_NAME`
  - `ALLOWED_STUDENT_OWNER_REGEX`

## 5) 과제 진행 방법

학생 저장소에서 아래 순서로 진행합니다.

1. `main`에서 새 브랜치를 만듭니다.
2. 미션 코드를 수정합니다.
3. commit / push 합니다.
4. 본인 저장소에서 `feature 브랜치 -> main` PR을 생성합니다.

체크:
- PR 대상 브랜치가 `main`인지 확인합니다.
- PR이 본인 저장소 내부 PR인지 확인합니다.
- 미션 파일이 실제로 변경되었는지 확인합니다.

## 6) 채점 결과 확인

PR을 생성하거나, PR 브랜치에 새 commit을 push하면 채점이 다시 실행됩니다.

확인 위치:
- PR의 `Checks`
- PR comment

## 7) 자주 막히는 경우

## Actions 로그가 아예 안 뜨는 경우

- 학생 저장소에서 Actions가 비활성화된 경우가 많습니다.
- PR 대상 브랜치가 `main`인지 확인하세요.
- 같은 저장소 내부 PR인지 확인하세요.
- `Settings > Actions > General`에서 Actions 허용 설정을 다시 확인하세요.

## `Input required and not supplied: github-token`

- `GRADING_REPO_DISPATCH_TOKEN`이 없거나 잘못 설정된 경우입니다.

## dispatch workflow는 돌았는데 채점이 진행되지 않는 경우

- `GRADING_REPO_FULL_NAME` 값이 정확한지 확인하세요.
- `SOURCE_REPO_FULL_NAME` 값이 `devcos-pbl/backend-pbl-missions`인지 확인하세요.
- `ALLOWED_STUDENT_OWNER_REGEX` 값이 `^devcos-pbl$`인지 확인하세요.

## PR comment가 안 달리는 경우

- 강사/운영자에게 문의하세요.
- 채점 저장소 설정 문제일 수 있습니다.

## hidden test 결과가 안 보이는 경우

- hidden test 코드는 학생 저장소에 공개되지 않습니다.
- PR comment와 Actions summary만 확인할 수 있습니다.

## 8) mission-01 Docker 실행

`mission-01-java-string-utils`는 학생 로컬 실행과 채점 환경을 맞추기 위해 Docker 실행 스크립트를 제공합니다.

```bash
cd missions/mission-01-java-string-utils/starter
../run-in-docker.sh
```

자세한 Docker 설치/실행 방법은 다음 문서를 참고하세요.

- `DOCKER_GUIDE.md`
