# PR Checklist

## 환경 확인

- [ ] 기본 설정 또는 `.env` 기준으로 DB 접속 정보가 올바르다.
- [ ] MariaDB 또는 MySQL 컨테이너가 정상적으로 올라온다.
- [ ] 테스트를 실제 DB 환경에서 한 번 이상 돌려 봤다.

## 실행 확인

- [ ] `../run-in-docker.sh test` 또는 `../run-in-docker.sh test-mysql`이 통과한다.
- [ ] `make test` 또는 `make test-mysql`도 같은 결과가 나온다.
- [ ] `../run-in-docker.sh bootRun` 또는 `../run-in-docker.sh bootRun-mysql`으로 애플리케이션이 정상 기동된다.
- [ ] TODO 생성/조회/완료 API를 직접 호출해 흐름을 확인했다.

## 구현 확인

- [ ] `REQUIREMENTS.md`의 JPA/DB 요구사항을 반영했다.
- [ ] `TodoService`의 생성/조회/목록/완료 로직을 직접 채워 넣었다.
- [ ] Entity와 DTO 책임을 분리했다.
- [ ] `TodoRepository`가 Spring Data JPA 기반으로 동작한다.
- [ ] `TEST_SPEC.md`의 public 시나리오를 직접 점검했다.

## 코드 품질

- [ ] 트랜잭션/예외 처리 흐름이 한 방향으로 읽힌다.
- [ ] 테스트만 통과시키기 위한 하드코딩 분기는 넣지 않았다.

## 마지막 점검

- [ ] 변경 파일이 현재 미션 범위를 벗어나지 않는다.
- [ ] 커밋 메시지가 변경 의도를 설명한다.
- [ ] PR 본문에 구현/검증 내용을 정리했다.
