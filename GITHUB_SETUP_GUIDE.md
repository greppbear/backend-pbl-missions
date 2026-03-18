# GitHub 초기 설정 가이드

이 문서는 `devcos-pbl` 조직 안에서 `backend-pbl-missions`를 fork하여 과제를 진행하는 학생을 위한 GitHub 초기 설정 안내입니다.

중요:
- PR은 반드시 **학생 본인 저장소 안에서** 열어야 합니다.
- 즉, `feature 브랜치 -> 내 저장소 main` 형태여야 합니다.
- 원본 저장소(`devcos-pbl/backend-pbl-missions`)로 직접 PR을 보내는 방식이 아닙니다.

## 1) 먼저 fork를 만듭니다

1. `devcos-pbl/backend-pbl-missions` 저장소를 fork합니다.
2. fork한 저장소가 `devcos-pbl` 조직 안에 생성되었는지 확인합니다.
3. fork한 저장소를 `private`로 전환합니다.
4. 로컬에서 본인 fork 저장소를 clone합니다.

## 2) GitHub Actions를 활성화합니다

학생 저장소에서 아래를 확인합니다.

1. `Settings`
2. `Actions`
3. `General`
4. GitHub Actions 사용이 막혀 있다면 허용합니다.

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

아래 값도 함께 추가합니다.

- 이름: `SOURCE_REPO_FULL_NAME`
- 값: `devcos-pbl/backend-pbl-missions`

- 이름: `ALLOWED_STUDENT_OWNER_REGEX`
- 값: `^devcos-pbl$`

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

## `Input required and not supplied: github-token`

- `GRADING_REPO_DISPATCH_TOKEN`이 없거나 잘못 설정된 경우입니다.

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
