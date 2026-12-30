package org.example.dao.impl;

import org.example.dao.GameRepository;
import org.example.models.Game;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryGameRepository implements GameRepository {

    private final Map<String, Game> games = new ConcurrentHashMap<>();

    @Override
    public void save(final Game game) {
        if (game == null || game.getId() == null) {
            return;
        }
        games.put(game.getId(), game);
    }

    @Override
    public Game get(String gameId) {
        return games.get(gameId);
    }

    @Override
    public void update(Game game) {
        var oldGame = get(game.getId());
        if (oldGame == null) {
            throw new IllegalArgumentException("Game with id " + game.getId() + " does not exist");
        }
        games.put(game.getId(), game);
    }
}
