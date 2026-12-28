package com.dumbanddumber.pdbackend.analysis.domain.metric;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MatchMetricsTest {

    @Test
    void 지표_9개가_모두_있어야_한다() {
        Map<MetricKey, MetricValue> values = allMissing();
        values.remove(MetricKey.ASSIST_SHARE);

        assertThatThrownBy(() -> new MatchMetrics(values))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("ASSIST_SHARE");
    }

    @Test
    void 만든_뒤에는_원본_Map을_바꿔도_영향이_없다() {
        Map<MetricKey, MetricValue> values = allMissing();
        MatchMetrics metrics = new MatchMetrics(values);

        values.put(MetricKey.CS_PER_MIN, MetricValue.of(200, 25));

        assertThat(metrics.get(MetricKey.CS_PER_MIN).status()).isEqualTo(MetricStatus.MISSING);
    }

    private static Map<MetricKey, MetricValue> allMissing() {
        Map<MetricKey, MetricValue> values = new EnumMap<>(MetricKey.class);
        for (MetricKey key : MetricKey.values()) {
            values.put(key, MetricValue.missing());
        }
        return values;
    }
}
