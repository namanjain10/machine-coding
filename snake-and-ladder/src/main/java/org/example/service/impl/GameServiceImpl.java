package org.example.service.impl;

import org.example.dao.GameRepository;
import org.example.models.Game;
import org.example.service.GameService;
import org.example.service.PlayerService;

public class GameServiceImpl implements GameService {

    private static final int NUM_PLAYERS = 2;

    private final GameRepository gameRepository;
    private final PlayerService playerService;

    public GameServiceImpl(final GameRepository gameRepository,
                           final PlayerService playerService) {
        this.gameRepository = gameRepository;
        this.playerService = playerService;
    }

    @Override
    public Game init() {
        var newGame = new Game();
        gameRepository.save(newGame);

        var players = playerService.createPlayers(newGame.getId(), NUM_PLAYERS);

        return newGame;
    }

    @Override
    public Game get(String gameId) {
        return gameRepository.get(gameId);
    }

    @Override
    public void update(Game game) {
        var oldGame = gameRepository.get(game.getId());
        if (oldGame == null) {
            throw new IllegalArgumentException("Game does not exist");
        }
        gameRepository.update(game);
    }

    @Override
    public void setNextPlayerForGame(String gameId) {
        var game = get(gameId);
        var players = playerService.getPlayersForGame(gameId);

    }
}
