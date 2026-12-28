package com.dumbanddumber.pdbackend.analysis.domain.metric;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * 지표 추출 구현의 테스트. (FE 교차 개발)
 *
 * <p>체크포인트 ①: 아래 테스트의 {@code @Disabled} 를 지우고 통과시킨다.
 * 이후 지표마다 정상·0·분모 0·결측 테스트를 추가한다 (요구사항 FR-A01).
 */
class StandardMatchMetricExtractorTest {

    private final MatchMetricExtractor extractor = new StandardMatchMetricExtractor();

    @Disabled("체크포인트 ①: 지표 구현 후 이 줄을 지운다")
    @Test
    void 데스가_0이면_데스_per_min은_정상_값_0이다() {
        ParticipantStats stats = new ParticipantStats(
                1800,           // 30분
                7, 0, 9,        // 킬, 데스, 어시스트
                24000, 82000,   // 내 피해량, 팀 피해량
                26,             // 팀 킬
                190, 26,        // 미니언, 정글 몬스터
                13500,          // 골드
                22, 3, 10       // 시야 점수, 와드 제거, 와드 설치
        );

        MetricValue deathsPerMin = extractor.extract(stats).get(MetricKey.DEATHS_PER_MIN);

        assertThat(deathsPerMin.status()).isEqualTo(MetricStatus.VALUE);
        assertThat(deathsPerMin.value()).isZero();
        assertThat(deathsPerMin.denominator()).isEqualTo(30.0);
    }
}
