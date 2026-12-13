# pd-backend
Play style analysis API server (Spring Boot)

## 실행 방법

Java 17 이 필요하다.

1. `.env.example` 을 `.env` 로 복사하고 값을 채운다.
2. `./gradlew bootRun` (Windows 는 `.\gradlew.bat bootRun`)
3. http://localhost:8080/actuator/health 에서 `UP` 을 확인한다.

테스트: `./gradlew test`
