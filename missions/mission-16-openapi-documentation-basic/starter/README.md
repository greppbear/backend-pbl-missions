# Mission 16 Starter

OpenAPI 문서화 기초 미션 시작 템플릿입니다.

실행 환경:
- (컨테이너 내부) Java 25 / Gradle 9.4.x
- Spring Boot 4.x

현재 starter는 `/v3/api-docs`가 노출되는 최소 골격만 제공합니다.
아래 항목은 직접 채워 넣어야 합니다.

- 전역 bearer security scheme 선언
- 보호 API 문서의 security requirement 반영
- 요구사항에 맞는 OpenAPI 문서 품질 보강

이번 starter는 문서화 미션이라 실제 JWT 검증을 구현하지는 않습니다. 다만 나중에 인증을 붙일 때를 대비해 secret 예시는 `.env.example`에 넣어 두었습니다.

## 권장 실행

```bash
../run-in-docker.sh test
../run-in-docker.sh bootRun
```
