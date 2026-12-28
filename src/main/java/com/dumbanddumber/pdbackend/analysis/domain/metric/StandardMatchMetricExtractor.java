package com.dumbanddumber.pdbackend.analysis.domain.metric;

/**
 * {@link MatchMetricExtractor} 의 기본 구현. (FE 교차 개발)
 *
 * <p>체크포인트 ① 지표 1개 + 테스트, ② 지표 9개 전체.
 * 지표별 계산식은 {@link MetricKey} 의 주석과 요구사항 4.2·4.4 를 따른다.
 */
public class StandardMatchMetricExtractor implements MatchMetricExtractor {

    @Override
    public MatchMetrics extract(ParticipantStats stats) {
        throw new UnsupportedOperationException("아직 구현하지 않았다.");
    }
}
