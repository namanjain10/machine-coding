package org.example;

import org.example.dao.impl.InMemoryGameRepository;
import org.example.dao.impl.InMemoryPlayerRepository;
import org.example.executor.GamePlayExecutor;
import org.example.models.GameState;
import org.example.models.PlayerTurn;
import org.example.service.impl.GameServiceImpl;
import org.example.service.impl.PlayerServiceImpl;
import org.example.service.impl.StandardRandomDice;
import org.example.strategy.RoundRobinPlayerTurnAssignmentStrategy;

public class Main {

    public static void main(String[] args) {

        var dice = new StandardRandomDice();
        var playerService = new PlayerServiceImpl(new InMemoryPlayerRepository());
        var gameService = new GameServiceImpl(new InMemoryGameRepository(), playerService,
                new RoundRobinPlayerTurnAssignmentStrategy());
        var gamePlayExecutor = new GamePlayExecutor(gameService, playerService);

        var gamePlayState = gamePlayExecutor.playNewGame();
        System.out.println("Game play state: " + gamePlayState + '\n');

        var gameId = gamePlayState.getGame()
                .getId();

        int step = 0;
        while(step < 100) {
            var updatedGame = gameService.get(gameId);
            if (updatedGame.getGameState() == GameState.COMPLETED) {
                break;
            }
            var currentPlayerChance = gamePlayState.getGame()
                    .getCurrentPlayerChance();
            var diceResult = dice.roll();

            System.out.println("Turn: " + (step + 1) + " player: " + currentPlayerChance + " which got " + diceResult + '\n');

            var currentGamePlayState = gamePlayExecutor.executePlayerTurn(new PlayerTurn(gameId, currentPlayerChance,
                    diceResult));
            System.out.println("Current Game play state after player turn execution: " + currentGamePlayState + '\n');
            step++;
        }
    }
}