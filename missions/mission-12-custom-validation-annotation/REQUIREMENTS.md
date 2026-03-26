# Requirements

1. `POST /promotions`는 프로모션 생성 요청을 처리한다.
2. `discountPercent`와 `discountAmount`는 동시에 들어올 수 없다.
3. 둘 중 하나는 반드시 존재해야 한다.
4. `startDate`는 `endDate`보다 이전이어야 한다.
5. 검증 실패 시 `400 Bad Request`를 반환한다.
6. 단순 Controller if문만으로 우회하지 않는다.
