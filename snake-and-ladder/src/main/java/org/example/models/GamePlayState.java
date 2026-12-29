package org.example.models;

import java.util.List;

public class GamePlayState {
    private Game game;
    private List<Player> players;
    private String winnerPlayer;

    public GamePlayState(Game game,
                         List<Player> players) {
        this.game = game;
        this.players = players;
    }

    public GamePlayState() {
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public String getWinnerPlayer() {
        return winnerPlayer;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public void setWinnerPlayer(String winnerPlayer) {
        this.winnerPlayer = winnerPlayer;
    }

    @Override
    public String toString() {
        return "GamePlayState{" +
                "game=" + game +
                ",\n players=" + players +
                ",\n winnerPlayer='" + winnerPlayer + '\'' +
                '}';
    }
}
