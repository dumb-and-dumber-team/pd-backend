package com.dumbanddumber.pdbackend.analysis.domain.metric;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/**
 * 지표 추출의 출력. 경기 하나의 지표 9개를 담는다.
 *
 * <p>9개가 모두 있어야 만들 수 있다. 계산하지 못한 지표도 빠뜨리지 않고
 * {@code NOT_APPLICABLE} 이나 {@code MISSING} 으로 넣는다. 그래야 사용하는 쪽이
 * "값이 없음"과 "깜빡 빠뜨림"을 구분할 수 있다.
 */
public record MatchMetrics(Map<MetricKey, MetricValue> values) {

    public MatchMetrics {
        if (values == null) {
            throw new IllegalArgumentException("values 는 null 일 수 없다.");
        }
        for (MetricKey key : MetricKey.values()) {
            if (values.get(key) == null) {
                throw new IllegalArgumentException("지표가 빠졌다: " + key);
            }
        }
        // 밖에서 넘긴 Map 을 나중에 바꿔도 이 객체는 바뀌지 않게 복사한다.
        values = Collections.unmodifiableMap(new EnumMap<>(values));
    }

    public MetricValue get(MetricKey key) {
        return values.get(key);
    }
}
