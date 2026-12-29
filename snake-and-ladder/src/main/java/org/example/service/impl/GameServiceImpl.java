package org.example.service.impl;

import org.example.dao.GameRepository;
import org.example.models.Game;
import org.example.service.GameService;
import org.example.service.PlayerService;
import org.example.strategy.PlayerTurnAssignmentStrategy;

public class GameServiceImpl implements GameService {

    private static final int NUM_PLAYERS = 2;

    private final GameRepository gameRepository;
    private final PlayerService playerService;
    private final PlayerTurnAssignmentStrategy playerTurnAssignmentStrategy;

    public GameServiceImpl(final GameRepository gameRepository,
                           final PlayerService playerService,
                           final PlayerTurnAssignmentStrategy playerTurnAssignmentStrategy) {
        this.gameRepository = gameRepository;
        this.playerService = playerService;
        this.playerTurnAssignmentStrategy = playerTurnAssignmentStrategy;
    }

    @Override
    public Game init() {
        var newGame = new Game();
        gameRepository.save(newGame);
        playerService.createPlayers(newGame.getId(), NUM_PLAYERS);

        setNextPlayerForGame(newGame.getId());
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
        var currentPlayer = game.getCurrentPlayerChance();

        if (currentPlayer == null && !players.isEmpty()) {
            game.setCurrentPlayerChance(players.getFirst()
                    .getId());
        } else {
            game.setCurrentPlayerChance(playerTurnAssignmentStrategy.getNextPlayer(currentPlayer, players));
        }
        update(game);
    }
}
