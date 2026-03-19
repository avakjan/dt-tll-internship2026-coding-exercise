package com.dynatrace.pong.dto;

public class MatchScoreResponse {
    
    private long matchId;
    private long playerOneId;
    private long playerTwoId;
    private int playerOneScore;
    private int playerTwoScore;
    
    public MatchScoreResponse() {

    }

    public MatchScoreResponse(
        long matchId,
        long playerOneId,
        long playerTwoId,
        int playerOneScore,
        int playerTwoScore
    ) {
        this.matchId = matchId;
        this.playerOneId = playerOneId;
        this.playerTwoId = playerTwoId;
        this.playerOneScore = playerOneScore;
        this.playerTwoScore = playerTwoScore;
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
}
