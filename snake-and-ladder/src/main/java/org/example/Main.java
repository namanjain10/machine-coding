package org.example;

import org.example.dao.impl.InMemoryGameRepository;
import org.example.dao.impl.InMemoryPlayerRepository;
import org.example.executor.GamePlayExecutor;
import org.example.service.impl.GameServiceImpl;
import org.example.service.impl.PlayerServiceImpl;

public class Main {

    public static void main(String[] args) {

        var playerService = new PlayerServiceImpl(new InMemoryPlayerRepository());
        var gameService = new GameServiceImpl(new InMemoryGameRepository(), playerService);
        var gamePlayExecutor = new GamePlayExecutor(gameService, playerService);

        var gamePlayState = gamePlayExecutor.playNewGame();
        System.out.println("Game play state: " + gamePlayState + '\n');


    }
}