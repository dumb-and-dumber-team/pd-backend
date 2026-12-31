package com.dumbanddumber.pdbackend.global.exception;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class ErrorCodeTest {

    @Test
    void 코드와_상태와_재시도_여부가_API_명세와_같다() {
        assertThat(Arrays.stream(ErrorCode.values())
                .map(c -> c.status().value() + " " + c.name() + " " + c.retryable()))
                .containsExactlyInAnyOrder(
                        "400 INVALID_RIOT_ID false",
                        "401 UNAUTHORIZED false",
                        "404 PLAYER_NOT_FOUND false",
                        "404 PLAYER_NOT_IN_REGION false",
                        "422 NO_ANALYZABLE_MATCHES false",
                        "422 INSUFFICIENT_MATCHES false",
                        "429 RIOT_RATE_LIMITED true",
                        "500 INTERNAL_ERROR true",
                        "500 SERVICE_MISCONFIGURED false",
                        "503 RIOT_UNAVAILABLE true",
                        "504 UPSTREAM_TIMEOUT true");
    }

    @Test
    void 호출_제한_오류는_대기_시간_없이_만들_수_없다() {
        assertThatThrownBy(() -> new BusinessException(ErrorCode.RIOT_RATE_LIMITED))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 대기_시간은_음수일_수_없다() {
        assertThatThrownBy(() -> BusinessException.rateLimited(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
