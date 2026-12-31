package com.dumbanddumber.pdbackend.global.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * 공통 오류 응답 본문 (API 명세서 6.1).
 * 값이 없는 {@code retryAfterSec} 와 {@code details} 는 JSON 에서 뺀다.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        String code,
        String message,
        boolean retryable,
        Integer retryAfterSec,
        Object details
) {

    static ErrorResponse from(BusinessException e) {
        ErrorCode code = e.errorCode();
        return new ErrorResponse(code.name(), code.message(), code.retryable(), e.retryAfterSec(), e.details());
    }

    static ErrorResponse from(ErrorCode code) {
        return new ErrorResponse(code.name(), code.message(), code.retryable(), null, null);
    }
}
