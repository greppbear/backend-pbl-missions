# Docker 설치/사용 가이드 (학생용)

이 문서는 `backend-pbl-missions` 실습을 위해 Docker를 처음 사용하는 학생을 위한 안내입니다.

핵심 원칙:
- 설치 명령은 자주 바뀔 수 있으므로 **항상 공식 Docker 설치 문서**를 기준으로 진행합니다.
- 수업/과제 실행은 미션별 `starter/README.md`를 우선 따릅니다.

## 1) 어떤 환경이 필요한가요?

- Docker Engine 또는 Docker Desktop
- Docker Compose (`docker compose` 명령)

실습에서는 컨테이너 기반 실행(특히 mission-10 DB 환경)에 Docker가 필요합니다.

## 2) 공식 설치 가이드 (최신 기준)

아래 링크에서 본인 OS에 맞는 설치 문서를 사용하세요.

- Docker 시작 페이지: https://docs.docker.com/get-started/get-docker/
- Windows (Docker Desktop): https://docs.docker.com/desktop/setup/install/windows-install/
- macOS (Docker Desktop): https://docs.docker.com/desktop/setup/install/mac-install/
- Linux Docker Engine 설치 개요: https://docs.docker.com/engine/install/
- Ubuntu: https://docs.docker.com/engine/install/ubuntu/
- Debian: https://docs.docker.com/engine/install/debian/
- Linux post-install(권한/자동 시작): https://docs.docker.com/engine/install/linux-postinstall/
- Docker Compose 설치 안내: https://docs.docker.com/compose/install/

참고:
- Linux Desktop을 쓰는 경우: https://docs.docker.com/desktop/setup/install/linux/

## 3) 설치 확인

터미널에서 아래를 확인하세요.

```bash
docker --version
docker compose version
```

둘 다 버전이 출력되면 기본 설치가 완료된 상태입니다.

## 4) 처음 실행할 때 자주 발생하는 문제

## Docker daemon 연결 오류

예: `Cannot connect to the Docker daemon`

- Docker Desktop이 실행 중인지 확인
- Linux는 Docker 서비스 상태 확인
- Linux는 post-install 문서의 사용자 권한 설정(`docker` 그룹) 확인

## 포트 충돌

예: `Bind for 0.0.0.0:3306 failed: port is already allocated`

- 이미 로컬 DB가 사용 중일 수 있습니다.
- 미션 README에 안내된 대체 포트(예: `DB_PORT=3307`)로 실행하세요.

## 5) 이 저장소에서의 사용 방법

1. 먼저 각 미션의 `starter/README.md`를 읽습니다.
2. 대부분의 미션은 `starter/` 디렉토리에서 `../run-in-docker.sh`를 먼저 실행합니다.
3. Spring 미션은 필요하면 `../run-in-docker.sh test`, `../run-in-docker.sh bootRun`을 사용합니다.
4. mission-10은 DB 컨테이너가 함께 필요하므로 `starter/README.md`의 Docker Compose 절차를 따릅니다.
5. 미션별 `CHECKLIST.md`로 PR 전 점검을 수행합니다.

## 6) 공통 실행 예시

대부분의 미션은 `starter/` 폴더에서 아래처럼 실행합니다.

```bash
../run-in-docker.sh
```

Spring 미션은 테스트와 애플리케이션 실행을 각각 확인할 수 있습니다.

```bash
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

## 7) Mission 10 실행 예시

`mission-10-todo-jpa`는 DB 컨테이너까지 함께 실행합니다.

```bash
cd missions/mission-10-todo-jpa/starter
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

MySQL 옵션이 필요하면 아래처럼 실행합니다.

```bash
../run-in-docker.sh test-mysql
../run-in-docker.sh bootRun-mysql
```

기본 호스트 DB 포트(`3306`)가 이미 사용 중이면 스크립트가 자동으로 다른 포트를 선택합니다.
고정 포트를 쓰고 싶다면 `starter/.env.example`을 복사해 `.env`를 만든 뒤 `DB_PORT`를 지정하세요.

## 8) Mission 01 실행 예시

`mission-01-java-string-utils`는 학생 로컬 실행과 채점 환경을 맞추기 위해 Docker 실행 스크립트를 제공합니다.

`starter/` 폴더로 이동한 뒤 아래처럼 실행합니다.

```bash
cd missions/mission-01-java-string-utils/starter
../run-in-docker.sh
```

이 명령은 다음을 자동으로 수행합니다.

- 미션 폴더의 `Dockerfile`로 테스트용 이미지를 생성
- 현재 `starter/` 폴더를 컨테이너에 마운트
- 컨테이너 내부에서 `gradle test` 실행

즉, 학생이 로컬에서 보는 테스트 실행 환경과 자동 채점 환경을 최대한 동일하게 맞추는 방식입니다.
