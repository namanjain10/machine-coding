package org.example.dao.impl;

import org.example.dao.PlayerRepository;
import org.example.models.Player;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPlayerRepository implements PlayerRepository {

    private final Map<String, List<Player>> playersMap = new ConcurrentHashMap<>();

    public void savePlayers(String gameId, List<Player> players) {
        playersMap.put(gameId, players);
    }

    @Override
    public void addPlayer(String gameId, Player player) {

    }

    @Override
    public void updatePlayer(String gameId, Player player) {

    }

    @Override
    public List<Player> getPlayers(String gameId) {
        return playersMap.get(gameId);
    }
}
