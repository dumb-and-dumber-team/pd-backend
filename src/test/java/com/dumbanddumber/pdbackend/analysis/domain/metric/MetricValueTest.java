package com.dumbanddumber.pdbackend.analysis.domain.metric;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class MetricValueTest {

    @Test
    void 분자와_분모로_값을_계산한다() {
        MetricValue value = MetricValue.of(12, 30);

        assertThat(value.status()).isEqualTo(MetricStatus.VALUE);
        assertThat(value.value()).isEqualTo(0.4);
        assertThat(value.numerator()).isEqualTo(12);
        assertThat(value.denominator()).isEqualTo(30);
    }

    @Test
    void 분자가_0이어도_정상_값이다() {
        MetricValue value = MetricValue.of(0, 30);

        assertThat(value.status()).isEqualTo(MetricStatus.VALUE);
        assertThat(value.value()).isZero();
    }

    @Test
    void 분모가_0이면_계산할_수_없다() {
        MetricValue value = MetricValue.of(5, 0);

        assertThat(value.status()).isEqualTo(MetricStatus.NOT_APPLICABLE);
        assertThat(value.value()).isNull();
        assertThat(value.hasValue()).isFalse();
    }

    @Test
    void 원본_값이_없으면_MISSING이다() {
        MetricValue value = MetricValue.missing();

        assertThat(value.status()).isEqualTo(MetricStatus.MISSING);
        assertThat(value.numerator()).isNull();
        assertThat(value.denominator()).isNull();
    }

    @Test
    void 상태와_맞지_않는_값은_만들_수_없다() {
        assertThatThrownBy(() -> new MetricValue(MetricStatus.VALUE, null, 1.0, 2.0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MetricValue(MetricStatus.MISSING, 0.0, null, null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MetricValue(MetricStatus.NOT_APPLICABLE, null, 1.0, 3.0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
