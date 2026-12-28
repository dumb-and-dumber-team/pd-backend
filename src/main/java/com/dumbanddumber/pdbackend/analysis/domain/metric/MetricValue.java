package com.dumbanddumber.pdbackend.analysis.domain.metric;

/**
 * 경기 하나에서 계산한 지표 하나.
 *
 * <p>값과 함께 분자·분모를 보관한다. 기간 표시용 지표는 경기별 값의 평균이 아니라
 * Σ분자 ÷ Σ분모 로 계산하기 때문이다 (요구사항 4.3).
 *
 * <p>상태와 필드의 관계는 생성 시 검사한다. 직접 생성자를 부르지 말고 정적 메서드를 쓴다.
 *
 * @param status      계산 상태
 * @param value       분자 ÷ 분모. {@code VALUE} 일 때만 값이 있다.
 * @param numerator   분자. {@code MISSING} 이면 null
 * @param denominator 분모. {@code MISSING} 이면 null. 분당 지표는 경기 시간(분)이다.
 */
public record MetricValue(MetricStatus status, Double value, Double numerator, Double denominator) {

    public MetricValue {
        if (status == null) {
            throw new IllegalArgumentException("status 는 null 일 수 없다.");
        }
        switch (status) {
            case VALUE -> {
                if (value == null || numerator == null || denominator == null || denominator == 0) {
                    throw new IllegalArgumentException("VALUE 는 값·분자·분모가 모두 있고 분모가 0 이 아니어야 한다.");
                }
            }
            case NOT_APPLICABLE -> {
                if (value != null || numerator == null || denominator == null || denominator != 0) {
                    throw new IllegalArgumentException("NOT_APPLICABLE 은 값이 없고 분모가 0 이어야 한다.");
                }
            }
            case MISSING -> {
                if (value != null || numerator != null || denominator != null) {
                    throw new IllegalArgumentException("MISSING 은 값·분자·분모가 모두 null 이어야 한다.");
                }
            }
        }
    }

    /**
     * 분자와 분모로 지표를 만든다. 분모가 0 이면 {@code NOT_APPLICABLE} 이 된다.
     * 둘 중 하나라도 없으면 {@link #missing()} 을 쓴다.
     */
    public static MetricValue of(double numerator, double denominator) {
        if (denominator == 0) {
            return new MetricValue(MetricStatus.NOT_APPLICABLE, null, numerator, denominator);
        }
        return new MetricValue(MetricStatus.VALUE, numerator / denominator, numerator, denominator);
    }

    /** 원본 값이 없어 계산할 수 없는 지표. */
    public static MetricValue missing() {
        return new MetricValue(MetricStatus.MISSING, null, null, null);
    }

    public boolean hasValue() {
        return status == MetricStatus.VALUE;
    }
}
