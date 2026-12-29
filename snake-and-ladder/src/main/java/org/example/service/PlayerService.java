package org.example.service;

import org.example.models.Player;

import java.util.List;

public interface PlayerService {

    List<Player> createPlayers(String gameId,
                               int numPlayers);

    void addPlayer(String gameId,
                   Player player);

    void updatePlayer(String gameId,
                      Player player);

    List<Player> getPlayersForGame(String gameId);
}
