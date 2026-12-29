package org.example.models;

import org.example.utils.BoardUtil;

import java.util.UUID;

public class Game {
    private final String id;
    private final Board board;
    private String currentPlayerChance;
    private GameState gameState = GameState.IN_PROGRESS;

    public Game() {
        this.id = UUID.randomUUID().toString();
        this.currentPlayerChance = null;
        this.board = BoardUtil.getDefaultBoard();
    }

    public String getId() {
        return id;
    }

    public String getCurrentPlayerChance() {
        return currentPlayerChance;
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

    public void setCurrentPlayerChance(String currentPlayerChance) {
        this.currentPlayerChance = currentPlayerChance;
    }

    @Override
    public String toString() {
        return "{" +
                "id='" + id + '\'' +
                ",\n currentPlayerChance='" + currentPlayerChance + '\'' +
                ", gameState=" + gameState +
                '}';
    }
}
