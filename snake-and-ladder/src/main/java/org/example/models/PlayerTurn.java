package org.example.models;

public class PlayerTurn {
    private String gameId;
    private String playerId;
    private int diceCount;

    public PlayerTurn(String gameId, String playerId, int diceCount) {
        this.gameId = gameId;
        this.playerId = playerId;
        this.diceCount = diceCount;
    }

    public String getGameId() {
        return gameId;
    }

    public String getPlayerId() {
        return playerId;
    }

    public int getDiceCount() {
        return diceCount;
    }
}
