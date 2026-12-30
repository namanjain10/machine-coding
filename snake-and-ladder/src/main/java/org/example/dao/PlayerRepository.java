package org.example.dao;

import org.example.models.Player;

import java.util.List;

public interface PlayerRepository {

    void savePlayers(String gameId, List<Player> players);
    void addPlayer(String gameId, Player player);
    void updatePlayer(String gameId, Player player);
    List<Player> getPlayers(String gameId);
}
