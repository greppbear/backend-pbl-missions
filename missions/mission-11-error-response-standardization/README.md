# Mission 11 - Error Response Standardization

## 미션 소개

이 미션에서는 회원 API와 게시글 조회 API에서 발생하는 실패 응답을 하나의 공통 계약으로 정리합니다.
Validation 오류, 중복 데이터, 리소스 미존재를 일관된 JSON 구조로 반환하는 것이 핵심입니다.

## 학습 목표

- 공통 오류 응답 구조를 설계한다.
- `@ControllerAdvice` 기반으로 실패 응답을 일관되게 처리한다.
- validation 오류와 도메인 오류를 구분한다.

## 문서 안내

- `PROBLEM.md`
- `REQUIREMENTS.md`
- `API_SPEC.md`
- `TEST_SPEC.md`
- `starter/`
