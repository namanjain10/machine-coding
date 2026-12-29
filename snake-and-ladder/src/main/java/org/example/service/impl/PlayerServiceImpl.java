package org.example.service.impl;

import org.example.dao.PlayerRepository;
import org.example.models.Game;
import org.example.models.Player;
import org.example.models.PlayerColor;
import org.example.service.PlayerService;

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
        List<Player> players = initPlayers(numPlayers, gameId);
        playerRepository.savePlayers(gameId, players);
        return players;
    }

    @Override
    public void addPlayer(String gameId,
                          Player player) {
        playerRepository.addPlayer(gameId, player);
    }

    @Override
    public void updatePlayer(String gameId,
                             Player player) {
        // todo: add validation here
        playerRepository.addPlayer(gameId, player);
    }

    @Override
    public List<Player> getPlayersForGame(String gameId) {
        return playerRepository.getPlayers(gameId);
    }

    private  List<Player> initPlayers(int numPlayers,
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
