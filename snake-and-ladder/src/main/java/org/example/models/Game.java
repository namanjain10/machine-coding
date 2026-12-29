package org.example.models;

import org.example.utils.BoardUtil;

import java.util.UUID;

public class Game {
    private final String id;
    private final Board board;
    private String nextPlayerChance;
    private GameState gameState = GameState.IN_PROGRESS;

    public Game() {
        this.id = UUID.randomUUID().toString();
        this.nextPlayerChance = null;
        this.board = BoardUtil.getDefaultBoard();
    }

    public String getId() {
        return id;
    }

    public String getNextPlayerChance() {
        return nextPlayerChance;
    }

    public Board getBoard() {
        return board;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public void setNextPlayerChance(String nextPlayerChance) {
        this.nextPlayerChance = nextPlayerChance;
    }

    @Override
    public String toString() {
        return "Game{" +
                "id='" + id + '\'' +
                ", board=" + board +
                ", nextPlayerChance='" + nextPlayerChance + '\'' +
                ", gameState=" + gameState +
                '}';
    }
}
