package org.example.service.impl;

import org.example.dao.PlayerRepository;
import org.example.models.Player;
import org.example.models.PlayerColor;
import org.example.service.PlayerService;
import org.example.utils.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerServiceImpl(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public List<Player> createPlayers(String gameId,
                                      int numPlayers) {
        if (gameId == null ||  numPlayers <= 0) {
            throw new IllegalArgumentException("gameId cannot be null");
        }
        List<Player> players = initPlayers(numPlayers, gameId);
        playerRepository.savePlayers(gameId, players);
        return players;
    }

    @Override
    public void addPlayer(String gameId,
                          Player player) {
        validate(gameId, player);
        playerRepository.addPlayer(gameId, player);
    }

    @Override
    public void updatePlayer(String gameId,
                             Player player) {
        validate(gameId, player);
        var existingPlayer = CollectionUtils.nullSafeList(playerRepository.getPlayers(gameId)).stream()
                .filter(player1 ->  player1.getId().equals(player.getId()))
                .findAny();
        if (existingPlayer.isEmpty()) {
            throw new IllegalArgumentException("Player with id " + player.getId() + " does not exist");
        }
        playerRepository.updatePlayer(gameId, player);
    }

    @Override
    public List<Player> getPlayersForGame(String gameId) {
        return playerRepository.getPlayers(gameId);
    }

    private void validate(String gameId,
                          Player player) {
        if (gameId == null ||  player == null) {
            throw new IllegalArgumentException("gameId or player cannot be null");
        }
    }

    private List<Player> initPlayers(int numPlayers,
                                      String gameId) {
        List<Player> players = new ArrayList<>();
        for (PlayerColor color : PlayerColor.values()) {
            if (numPlayers == 0) {
                break;
            }
            players.add(new Player(gameId, color));
            numPlayers--;
        }
        return players;
    }
}
