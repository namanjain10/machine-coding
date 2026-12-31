package org.example.executor;

import org.example.models.*;
import org.example.service.GameService;
import org.example.service.PlayerService;
import org.example.utils.CollectionUtils;

import java.util.List;
import java.util.Objects;

public class GamePlayExecutor {

    private final GameService gameService;
    private final PlayerService playerService;

    public GamePlayExecutor(final GameService gameService,
                            final PlayerService playerService) {
        this.gameService = gameService;
        this.playerService = playerService;
    }

    public GamePlayState playNewGame() {
        var game = gameService.init();
        var players = playerService.getPlayersForGame(game.getId());
        return new GamePlayState(game, players);
    }

    public GamePlayState getCurrentPlayStateForGame(String gameId) {
        var game = gameService.get(gameId);
        if (Objects.isNull(game)) {
            throw new IllegalArgumentException("Game not found");
        }
        var players = playerService.getPlayersForGame(gameId);
        return new GamePlayState(game, players);
    }

    public GamePlayState executePlayerTurn(PlayerTurn playerTurn) {
        if (Objects.isNull(playerTurn)) {
            throw new IllegalArgumentException("Player turn should not be null");
        }
        var gameId = playerTurn.getGameId();
        var game = getGame(gameId);
        var players = playerService.getPlayersForGame(game.getId());
        var player = getPlayer(players, playerTurn.getPlayerId());

        updatePlayerFinalPosition(player, game, playerTurn);
        gameService.setNextPlayerForGame(gameId);

        return new GamePlayState(gameService.get(gameId), playerService.getPlayersForGame(gameId));
    }

    private Game getGame(String gameId) {
        var game = gameService.get(gameId);
        if (game == null) {
            throw new IllegalArgumentException("Game not found");
        }
        return game;
    }

    private Player getPlayer(List<Player> players,
                             String playerId) {
        var validPlayer = CollectionUtils.nullSafeList(players).stream()
                .filter(player -> player.getId().equals(playerId))
                .findAny();
        if (validPlayer.isEmpty()) {
            throw new IllegalArgumentException("Player " + playerId + " not found");
        }
        return validPlayer.get();
    }

    private void validateMove(Player player,
                              Game game) {
        if (!GameState.IN_PROGRESS.equals(game.getGameState())) {
            throw new IllegalArgumentException("Game is not in progress!!");
        }
        if (!Objects.equals(game.getCurrentPlayerChance(), player.getId())) {
            throw new IllegalArgumentException("Player " + player.getId() + " is not having his turn currently!!");
        }
    }

    private void updatePlayerFinalPosition(Player player,
                                           Game game,
                                           PlayerTurn playerTurn) {
        validateMove(player, game);
        var finalPosition = deduceFinalPosition(player, game, playerTurn);
        checkIfGameIsOver(player, game, finalPosition);
        updatePlayerPosition(player, game, finalPosition);
    }

    private int deduceFinalPosition(Player player,
                                    Game game,
                                    PlayerTurn playerTurn) {
        int finalPosition = player.getPosition() + playerTurn.getDiceCount();
        var board = game.getBoard();
        if (board == null) {
            return finalPosition;
        }
        return board.getUpdatedPosition(finalPosition);
    }

    private void checkIfGameIsOver(Player player,
                                   Game game,
                                   int finalPosition) {
        if (finalPosition == game.getBoard()
                .getMaxNumber()) {
            System.out.println("Game is over!! player " + player.getId() + " won!!");
            game.setGameState(GameState.COMPLETED);
            gameService.update(game);
        }
    }

    private void updatePlayerPosition(Player player,
                                      Game game,
                                      int finalPosition) {
        var lastBoardNumber = game.getBoard()
                .getMaxNumber();
        if (finalPosition > lastBoardNumber) {
            System.out.println("Player " + player.getId() + " can't move last block of the board!!");
            return;
        }
        player.setPosition(finalPosition);
        playerService.updatePlayer(game.getId(), player);
    }
}
