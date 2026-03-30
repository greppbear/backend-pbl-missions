# PR Checklist

## 환경 확인

- [ ] 기본 설정 또는 `.env` 파일 기준으로 DB 접속 정보가 올바르다.
- [ ] MariaDB 또는 MySQL 컨테이너가 정상 기동된다.
- [ ] 로컬 테스트를 실제 DB 환경에서 실행했다.

## 실행 확인

- [ ] 권장 방식인 `../run-in-docker.sh test` 또는 `../run-in-docker.sh test-mysql`이 통과한다.
- [ ] `make test` 또는 `make test-mysql`도 동일하게 통과한다.
- [ ] 권장 방식인 `../run-in-docker.sh bootRun` 또는 `../run-in-docker.sh bootRun-mysql`으로 애플리케이션이 기동된다.
- [ ] TODO 생성/조회/완료 API를 직접 호출해 동작을 확인했다.

## 구현 확인

- [ ] `REQUIREMENTS.md`의 JPA/DB 관련 요구사항을 반영했다.
- [ ] `TodoService`의 생성/조회/목록/완료 로직을 직접 구현했다.
- [ ] Entity/DTO를 분리했다.
- [ ] `TodoRepository`가 Spring Data JPA 기반으로 동작한다.
- [ ] `TEST_SPEC.md`의 public 시나리오를 직접 점검했다.

## 코드 품질

- [ ] 트랜잭션/예외 처리 흐름이 일관된다.
- [ ] 하드코딩된 테스트 통과용 분기 코드를 넣지 않았다.

## PR 전 최종 점검

- [ ] 변경 파일이 현재 미션 범위를 벗어나지 않는다.
- [ ] 커밋 메시지가 변경 의도를 설명한다.
- [ ] PR 본문에 구현/검증 내용을 작성했다.
