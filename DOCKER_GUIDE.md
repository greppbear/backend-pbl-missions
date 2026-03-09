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
2. 해당 미션 실행 명령(`gradle test`, `make up`, `make test` 등)을 그대로 사용합니다.
3. 미션별 `CHECKLIST.md`로 PR 전 점검을 수행합니다.

특히 mission-10은 DB 컨테이너를 쓰므로 `starter/README.md`의 Docker 절차를 반드시 따라야 합니다.

