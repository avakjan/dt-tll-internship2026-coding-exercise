package com.dynatrace.pong.dto;

import jakarta.validation.constraints.NotNull;

public class CreateMatchRequest {

    @NotNull(message = "playerOneId is required")
    private Long playerOneId;

    @NotNull(message = "playerTwoId is required")
    private Long playerTwoId;

    public CreateMatchRequest() {
    }

    public CreateMatchRequest(Long playerOneId, Long playerTwoId) {
        this.playerOneId = playerOneId;
        this.playerTwoId = playerTwoId;
    }

    public Long getPlayerOneId() {
        return playerOneId;
    }

    public void setPlayerOneId(Long playerOneId) {
        this.playerOneId = playerOneId;
    }

    public Long getPlayerTwoId() {
        return playerTwoId;
    }

    public void setPlayerTwoId(Long playerTwoId) {
        this.playerTwoId = playerTwoId;
    }
}
