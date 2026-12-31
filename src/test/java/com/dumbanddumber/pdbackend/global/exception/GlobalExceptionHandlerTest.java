package com.dumbanddumber.pdbackend.global.exception;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@WebMvcTest(GlobalExceptionHandlerTest.FailingController.class)
@Import(GlobalExceptionHandlerTest.FailingController.class)
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void 값이_없는_선택_필드는_응답에서_뺀다() throws Exception {
        mockMvc.perform(get("/test/not-found"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("PLAYER_NOT_FOUND"))
                .andExpect(jsonPath("$.message").isNotEmpty())
                .andExpect(jsonPath("$.retryable").value(false))
                .andExpect(jsonPath("$.retryAfterSec").doesNotHaveJsonPath())
                .andExpect(jsonPath("$.details").doesNotHaveJsonPath());
    }

    @Test
    void details를_그대로_전달한다() throws Exception {
        mockMvc.perform(get("/test/details"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.field").value("tagLine"))
                .andExpect(jsonPath("$.details.reason").value("REQUIRED"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 37})
    void 호출_제한이면_헤더와_본문에_같은_대기_시간을_담는다(int seconds) throws Exception {
        mockMvc.perform(get("/test/rate-limited/" + seconds))
                .andExpect(status().isTooManyRequests())
                .andExpect(header().string("Retry-After", String.valueOf(seconds)))
                .andExpect(jsonPath("$.retryAfterSec").value(seconds));
    }

    @Test
    void 예상하지_못한_예외의_내용은_응답에_나가지_않는다() throws Exception {
        mockMvc.perform(get("/test/unexpected"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.code").value("INTERNAL_ERROR"))
                .andExpect(content().string(not(containsString("secret"))));
    }

    @Test
    void Spring의_5xx_예외도_공통_형식으로_나간다() throws Exception {
        mockMvc.perform(get("/test/not-writable"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.code").value("INTERNAL_ERROR"));
    }

    @Test
    void 없는_경로와_잘못된_메서드는_500이_되지_않는다() throws Exception {
        mockMvc.perform(get("/no-such-path")).andExpect(status().isNotFound());
        mockMvc.perform(post("/test/not-found")).andExpect(status().isMethodNotAllowed());
    }

    /** 예외를 일부러 던지는 테스트 전용 컨트롤러. */
    @RestController
    static class FailingController {

        @GetMapping("/test/not-found")
        void notFound() {
            throw new BusinessException(ErrorCode.PLAYER_NOT_FOUND);
        }

        @GetMapping("/test/details")
        void details() {
            throw BusinessException.withDetails(
                    ErrorCode.INVALID_RIOT_ID, Map.of("field", "tagLine", "reason", "REQUIRED"));
        }

        @GetMapping("/test/rate-limited/{seconds}")
        void rateLimited(@PathVariable int seconds) {
            throw BusinessException.rateLimited(seconds);
        }

        @GetMapping("/test/unexpected")
        void unexpected() {
            throw new IllegalStateException("secret");
        }

        @GetMapping("/test/not-writable")
        void notWritable() {
            throw new HttpMessageNotWritableException("secret");
        }
    }
}
