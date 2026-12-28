package com.dumbanddumber.pdbackend.analysis.domain.metric;

/**
 * 지표 추출의 입력. 경기 하나에서 분석 대상 플레이어의 원본 숫자만 담는다.
 *
 * <p>Riot 응답 DTO 를 직접 넘기지 않는다. Riot 응답을 이 형태로 바꾸는 일은
 * {@code infrastructure/riot} 이 하고, 지표 모듈은 Riot API 를 몰라도 된다.
 *
 * <p>{@code null} 은 Riot 응답에 값이 없다는 뜻이다. 이 값에 의존하는 지표는 {@code MISSING} 이 된다.
 * 0 과 {@code null} 을 섞지 않는다.
 *
 * <p>괄호 안은 Riot match-v5 의 원본 필드다. 팀 합계는 같은 teamId 참가자의 값을 더한 것이며,
 * 한 명이라도 값이 없으면 {@code null} 이다.
 *
 * @param durationSec          경기 시간(초) ({@code info.gameDuration}). 선별 단계에서 5분 미만은 제외되므로 항상 양수다.
 * @param kills                킬 ({@code kills})
 * @param deaths               데스 ({@code deaths})
 * @param assists              어시스트 ({@code assists})
 * @param championDamage       챔피언에게 준 피해량 ({@code totalDamageDealtToChampions})
 * @param teamChampionDamage   팀 전체의 챔피언 피해량 합
 * @param teamKills            팀 전체의 킬 합
 * @param minionsKilled        미니언 처치 ({@code totalMinionsKilled})
 * @param neutralMinionsKilled 정글 몬스터 처치 ({@code neutralMinionsKilled})
 * @param goldEarned           획득 골드 ({@code goldEarned})
 * @param visionScore          시야 점수 ({@code visionScore})
 * @param wardsKilled          와드 제거 ({@code wardsKilled})
 * @param wardsPlaced          와드 설치 ({@code wardsPlaced}). 점수에는 쓰지 않는 표시용 값이다.
 */
public record ParticipantStats(
        int durationSec,
        Integer kills,
        Integer deaths,
        Integer assists,
        Integer championDamage,
        Integer teamChampionDamage,
        Integer teamKills,
        Integer minionsKilled,
        Integer neutralMinionsKilled,
        Integer goldEarned,
        Integer visionScore,
        Integer wardsKilled,
        Integer wardsPlaced
) {

    public ParticipantStats {
        if (durationSec <= 0) {
            throw new IllegalArgumentException("durationSec 는 양수여야 한다: " + durationSec);
        }
    }

    /** 분당 지표의 분모. */
    public double durationMin() {
        return durationSec / 60.0;
    }
}
