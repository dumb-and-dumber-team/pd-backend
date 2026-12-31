package com.dumbanddumber.pdbackend.global.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * 컨트롤러에서 처리하지 못한 예외를 공통 오류 응답으로 바꾼다.
 *
 * <p>{@link ResponseEntityExceptionHandler} 를 상속해 없는 경로(404)나 잘못된 메서드(405) 같은
 * Spring 의 기본 예외는 원래 상태 코드를 유지한다. 상속하지 않으면 아래의
 * {@code Exception} 처리에 걸려 모두 500 이 된다.
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusiness(BusinessException e) {
        ErrorCode code = e.errorCode();
        if (code.status().is5xxServerError()) {
            log.error("요청 처리 실패: {}", code, e);
        } else {
            log.info("요청 거부: {}", code);
        }

        ResponseEntity.BodyBuilder response = ResponseEntity.status(code.status());
        if (e.retryAfterSec() != null) {
            response.header(HttpHeaders.RETRY_AFTER, e.retryAfterSec().toString());
        }
        return response.body(ErrorResponse.from(e));
    }

    /** 예상하지 못한 예외. 원인은 로그에만 남기고 응답에는 넣지 않는다. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception e) {
        log.error("예상하지 못한 오류", e);
        return ResponseEntity.status(ErrorCode.INTERNAL_ERROR.status())
                .body(ErrorResponse.from(ErrorCode.INTERNAL_ERROR));
    }

    /** Spring 기본 예외 중 서버 잘못(5xx)은 명세의 {@code INTERNAL_ERROR} 로 맞춘다. */
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(
            Exception e, Object body, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        if (status.is5xxServerError()) {
            log.error("요청 처리 실패", e);
            return super.handleExceptionInternal(e, ErrorResponse.from(ErrorCode.INTERNAL_ERROR), headers,
                    ErrorCode.INTERNAL_ERROR.status(), request);
        }
        return super.handleExceptionInternal(e, body, headers, status, request);
    }
}
