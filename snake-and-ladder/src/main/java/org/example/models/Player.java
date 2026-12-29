package org.example.models;

import java.util.UUID;

public class Player {

    private final String id;
    private final String name;
    private final String gameId;
    private final PlayerColor color;
    private int position;

    public Player(String id,
                  String name,
                  String gameId,
                  PlayerColor color) {
        this.id = id;
        this.name = name;
        this.gameId = gameId;
        this.color = color;
    }

    public Player(String gameId,
                  PlayerColor color) {
        this.id = UUID.randomUUID().toString();
        this.name = "player-" + gameId + "-" + color;
        this.gameId = gameId;
        this.color = color;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGameId() {
        return gameId;
    }

    public PlayerColor getColor() {
        return color;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Player{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", gameId='" + gameId + '\'' +
                ", color=" + color +
                ", position=" + position +
                '}' + '\n';
    }
}
