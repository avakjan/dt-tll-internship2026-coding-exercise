package com.dynatrace.pong.dto;

import com.dynatrace.pong.model.MatchStatus;

public class MatchScoreResponse {
    
    private long matchId;
    private long playerOneId;
    private long playerTwoId;
    private int playerOneScore;
    private int playerTwoScore;
    private MatchStatus status;
    private Long winnerId;

    public MatchScoreResponse() {

    }

    public MatchScoreResponse(
        long matchId,
        long playerOneId,
        long playerTwoId,
        int playerOneScore,
        int playerTwoScore,
        MatchStatus status,
        Long winnerId
    ) {
        this.matchId = matchId;
        this.playerOneId = playerOneId;
        this.playerTwoId = playerTwoId;
        this.playerOneScore = playerOneScore;
        this.playerTwoScore = playerTwoScore;
        this.status = status;
        this.winnerId = winnerId;
    }

    public Long getMatchId() {
        return matchId;
    }

    public Long getPlayerOneId() {
        return playerOneId;
    }

    public Long getPlayerTwoId() {
        return playerTwoId;
    }

    public Integer getPlayerOneScore() {
        return playerOneScore;
    }

    public Integer getPlayerTwoScore() {
        return playerTwoScore;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public Long getWinnerId() {
        return winnerId;
    }
}
