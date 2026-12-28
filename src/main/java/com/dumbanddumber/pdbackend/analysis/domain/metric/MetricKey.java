package com.dumbanddumber.pdbackend.analysis.domain.metric;

/**
 * 경기별로 추출하는 지표 9개. 모두 점수 계산에 쓰인다 (요구사항 4.2).
 * {@link #apiName()} 은 API 응답 {@code matches[].metrics} 의 키 이름이다.
 */
public enum MetricKey {

    DAMAGE_PER_MIN("damagePerMin"),          // 전투: 챔피언 피해량 ÷ 분
    DAMAGE_SHARE("damageShare"),             // 전투: 내 챔피언 피해량 ÷ 팀 챔피언 피해량
    CS_PER_MIN("csPerMin"),                  // 성장: (미니언 + 정글 몬스터) ÷ 분
    GOLD_PER_MIN("goldPerMin"),              // 성장: 획득 골드 ÷ 분
    DEATHS_PER_MIN("deathsPerMin"),          // 생존: 데스 ÷ 분 (낮을수록 좋음)
    VISION_SCORE_PER_MIN("visionScorePerMin"), // 시야: 시야 점수 ÷ 분
    WARDS_KILLED_PER_MIN("wardsKilledPerMin"), // 시야: 와드 제거 ÷ 분
    KILL_PARTICIPATION("killParticipation"), // 팀 기여: (킬 + 어시스트) ÷ 팀 킬
    ASSIST_SHARE("assistShare");             // 팀 기여: 어시스트 ÷ (킬 + 어시스트)

    private final String apiName;

    MetricKey(String apiName) {
        this.apiName = apiName;
    }

    public String apiName() {
        return apiName;
    }
}
