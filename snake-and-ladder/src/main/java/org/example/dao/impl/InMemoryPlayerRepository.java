package org.example.dao.impl;

import org.example.dao.PlayerRepository;
import org.example.models.Player;
import org.example.utils.CollectionUtils;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPlayerRepository implements PlayerRepository {

    private final Map<String, List<Player>> playersMap = new ConcurrentHashMap<>();

    public void savePlayers(String gameId,
                            List<Player> players) {
        playersMap.computeIfAbsent(gameId, k -> new ArrayList<>())
                .addAll(players);
    }

    @Override
    public void addPlayer(String gameId,
                          Player player) {
        playersMap.computeIfAbsent(gameId, k -> new ArrayList<>())
                .add(player);
    }

    @Override
    public void updatePlayer(String gameId,
                             Player player) {
        CollectionUtils.nullSafeList(getPlayers(gameId))
                .replaceAll(originalPlayer -> originalPlayer.getId()
                        .equals(player.getId()) ? player : originalPlayer);
    }

    @Override
    public List<Player> getPlayers(String gameId) {
        return playersMap.get(gameId);
    }
}
