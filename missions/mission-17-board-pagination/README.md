# Mission 17 - Board API Pagination

## 미션 소개

이 미션에서는 게시판 목록 API에 페이지네이션과 정렬 기능을 추가합니다.
데이터가 많아졌을 때도 안정적으로 응답할 수 있는 목록 조회 설계를 학습합니다.

## 학습 목표

* `Pageable` 기반 목록 조회 구현
* 정렬 파라미터 처리와 검증
* 페이지 메타데이터 설계
* 잘못된 파라미터에 대한 일관된 에러 처리

## 문서 안내

* PROBLEM.md -> 대용량 목록 조회 문제 배경
* REQUIREMENTS.md -> 페이징/정렬 규칙
* API_SPEC.md -> 요청/응답 스펙
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`을 사용하며, 이 미션은 MariaDB 컨테이너를 함께 기동합니다. 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Spring Data JPA
* 게시판 CRUD API
* 페이지네이션 기본 개념
