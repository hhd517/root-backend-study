# Root Backend Study

Root 백엔드 스터디 1기에서 스프린트 과제를 진행하며 멘토 PR 리뷰를 받은 저장소입니다.

`Java` `Spring Boot` `JPA` `MySQL` `MyBatis`

## 구현 내용

**Sprint 1 · 회원**
- 회원가입, 프로필 조회·수정, 탈퇴 API
- 탈퇴한 회원이 조회되던 버그 수정
- 회원 조회를 List 순회에서 Map 기반 조회로 개선

**Sprint 2 · 메모**
- 메모리 기반 저장소를 MySQL + JPA로 전환
- 메모 작성·삭제·목록 조회 API, 24시간 지난 메모 자동 만료
- ErrorCode + CustomException + GlobalExceptionHandler로 예외 처리 통합
- 공통 응답 포맷(ApiResponse), Bean Validation, JPA Auditing 적용

**Sprint 3·4 · 인증, 목록 조회 고도화** (`feature/sprint3-4` 브랜치)
- Servlet Filter 기반 세션 인증 도입, 기존 API를 세션 기반으로 리팩터링
- 메모 목록 조회를 Raw SQL로 검증한 뒤 MyBatis(V1)와 JPQL(V2)로 각각 구현

## 코드 리뷰 반영
- 24시간 경과 체크를 애플리케이션 필터링에서 DB 쿼리 조건으로 이동
- 메모 삭제 시 memoId·memberId를 쿼리 조건에 함께 넣어 별도 검증 로직 제거
- 메모 삭제를 물리 삭제에서 논리 삭제로 변경
- 메모 API를 회원 하위 URL에서 리소스 중심 URL로 변경
- 본인 메모가 목록 맨 앞에 오도록 정렬하고 isMine 플래그 추가
- boolean 필드 네이밍을 컨벤션에 맞게 수정 (`deleted` → `isDeleted`)
