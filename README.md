# pd-backend
Play style analysis API server (Spring Boot)

## 실행 방법

Java 17 이 필요하다.

1. `.env.example` 을 `.env` 로 복사하고 값을 채운다.
2. `./gradlew bootRun` (Windows 는 `.\gradlew.bat bootRun`)
3. http://localhost:8080/actuator/health 에서 `UP` 을 확인한다.

테스트: `./gradlew test`

## 지표 추출 모듈 (FE 교차 개발)

위치: `src/main/java/.../analysis/domain/metric`

| 파일 | 역할 |
| --- | --- |
| `MatchMetricExtractor` | 구현할 인터페이스와 규칙 |
| `StandardMatchMetricExtractor` | 구현할 클래스 |
| `ParticipantStats` | 입력: 경기 하나의 원본 숫자 |
| `MatchMetrics`, `MetricValue`, `MetricStatus`, `MetricKey` | 출력: 지표 9개와 상태 |

지표 테스트만 실행: `./gradlew test --tests "*.domain.metric.*"`

체크포인트 ①은 `StandardMatchMetricExtractorTest` 의 `@Disabled` 를 지우고 통과시키는 것이다.
Riot API 키는 필요 없다.
