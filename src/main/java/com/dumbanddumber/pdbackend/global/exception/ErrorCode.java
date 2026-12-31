package com.dumbanddumber.pdbackend.global.exception;

import org.springframework.http.HttpStatus;

/**
 * API 가 돌려주는 오류 코드 전체. API 명세서 6.2 와 같아야 한다.
 *
 * <p>FE 는 코드 이름으로 분기하므로 이름을 바꾸면 계약이 깨진다.
 * {@code message} 는 사용자에게 그대로 보이는 문장이다.
 */
public enum ErrorCode {

    INVALID_RIOT_ID(HttpStatus.BAD_REQUEST, false, "Riot ID를 이름#태그 형식으로 입력해 주세요."),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, false, "접근 권한이 없어요."),
    PLAYER_NOT_FOUND(HttpStatus.NOT_FOUND, false, "플레이어를 찾을 수 없어요. Riot ID를 확인해 주세요."),
    PLAYER_NOT_IN_REGION(HttpStatus.NOT_FOUND, false, "한국 서버 플레이어만 분석할 수 있어요."),
    NO_ANALYZABLE_MATCHES(HttpStatus.UNPROCESSABLE_CONTENT, false, "분석할 수 있는 솔로 랭크 경기가 없어요."),
    INSUFFICIENT_MATCHES(HttpStatus.UNPROCESSABLE_CONTENT, false, "분석할 수 있는 경기가 부족해요. 최소 5경기가 필요해요."),
    RIOT_RATE_LIMITED(HttpStatus.TOO_MANY_REQUESTS, true, "요청이 많아 잠시 기다려야 해요."),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, true, "일시적인 오류가 발생했어요. 다시 시도해 주세요."),

    /** Riot 키 만료처럼 사용자가 다시 시도해도 해결되지 않는 서버 설정 문제. */
    SERVICE_MISCONFIGURED(HttpStatus.INTERNAL_SERVER_ERROR, false, "서비스 점검이 필요해요. 잠시 후 이용해 주세요."),

    RIOT_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, true, "Riot 서버에 문제가 있어요. 잠시 후 다시 시도해 주세요."),
    UPSTREAM_TIMEOUT(HttpStatus.GATEWAY_TIMEOUT, true, "응답이 늦어지고 있어요. 다시 시도해 주세요.");

    private final HttpStatus status;
    private final boolean retryable;
    private final String message;

    ErrorCode(HttpStatus status, boolean retryable, String message) {
        this.status = status;
        this.retryable = retryable;
        this.message = message;
    }

    public HttpStatus status() {
        return status;
    }

    public boolean retryable() {
        return retryable;
    }

    public String message() {
        return message;
    }
}
