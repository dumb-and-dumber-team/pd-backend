package com.dumbanddumber.pdbackend.analysis.domain.metric;

/**
 * 지표 하나를 계산한 결과의 상태.
 * 값이 없는 이유를 구분해야 점수 계산과 화면 표시에서 0 으로 잘못 처리하지 않는다.
 */
public enum MetricStatus {

    /** 정상 계산된 값. 0 도 정상 값이다 (예: 데스 0). */
    VALUE,

    /** 분모가 0 이라 계산할 수 없다 (예: 팀 킬이 0 인 경기의 킬 관여율). */
    NOT_APPLICABLE,

    /** 계산에 필요한 원본 값이 없다 (예: Riot 응답에 필드가 없음). */
    MISSING
}
