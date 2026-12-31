package com.dumbanddumber.pdbackend.global.exception;

/**
 * 정해진 오류 코드로 응답해야 할 때 던지는 예외.
 * 던지기만 하면 {@link GlobalExceptionHandler} 가 공통 오류 응답으로 바꾼다.
 */
public class BusinessException extends RuntimeException {

    private final ErrorCode errorCode;
    private final Integer retryAfterSec;
    private final Object details;

    private BusinessException(ErrorCode errorCode, Integer retryAfterSec, Object details, Throwable cause) {
        super(errorCode.name(), cause);
        // 대기 시간은 429 에만 있고, 429 에는 반드시 있어야 한다 (API 명세서 6.1).
        if ((errorCode == ErrorCode.RIOT_RATE_LIMITED) != (retryAfterSec != null)) {
            throw new IllegalArgumentException("retryAfterSec 는 RIOT_RATE_LIMITED 에만 쓰고, 생략할 수 없다: " + errorCode);
        }
        // Retry-After 헤더는 음수를 허용하지 않는다. 0 은 바로 재시도할 수 있다는 뜻이다.
        if (retryAfterSec != null && retryAfterSec < 0) {
            throw new IllegalArgumentException("retryAfterSec 는 0 이상이어야 한다: " + retryAfterSec);
        }
        this.errorCode = errorCode;
        this.retryAfterSec = retryAfterSec;
        this.details = details;
    }

    public BusinessException(ErrorCode errorCode) {
        this(errorCode, null, null, null);
    }

    /** @param cause 원인 예외. 로그에만 남고 응답에는 나가지 않는다. */
    public BusinessException(ErrorCode errorCode, Throwable cause) {
        this(errorCode, null, null, cause);
    }

    /** @param details 응답의 {@code details} 로 그대로 나간다. 내부 정보를 넣지 않는다. */
    public static BusinessException withDetails(ErrorCode errorCode, Object details) {
        return new BusinessException(errorCode, null, details, null);
    }

    /**
     * Riot 호출 제한.
     *
     * @param retryAfterSec 대기 시간(초). 0 이상
     */
    public static BusinessException rateLimited(int retryAfterSec) {
        return new BusinessException(ErrorCode.RIOT_RATE_LIMITED, retryAfterSec, null, null);
    }

    public ErrorCode errorCode() {
        return errorCode;
    }

    public Integer retryAfterSec() {
        return retryAfterSec;
    }

    public Object details() {
        return details;
    }
}
