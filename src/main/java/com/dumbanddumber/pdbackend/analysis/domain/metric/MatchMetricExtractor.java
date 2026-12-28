package com.dumbanddumber.pdbackend.analysis.domain.metric;

/**
 * 경기 하나의 원본 숫자로 지표 9개를 계산한다. (FE 교차 개발)
 *
 * <p>지켜야 할 규칙
 * <ul>
 *   <li>9개 지표를 모두 반환한다.</li>
 *   <li>계산에 필요한 입력이 하나라도 {@code null} 이면 그 지표는 {@code MISSING} 이다.</li>
 *   <li>입력은 모두 있는데 분모가 0 이면 {@code NOT_APPLICABLE} 이다.</li>
 *   <li>0 은 정상 값이다. 데스 0 이면 데스/분은 {@code VALUE} 0 이다.</li>
 *   <li>경기를 분석에서 제외할지는 판단하지 않는다. 그 일은 {@code domain/selection} 이 한다.</li>
 *   <li>같은 입력에는 항상 같은 결과를 낸다. 외부 상태나 현재 시각에 의존하지 않는다.</li>
 * </ul>
 */
public interface MatchMetricExtractor {

    MatchMetrics extract(ParticipantStats stats);
}
