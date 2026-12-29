package org.example.dao;

import org.example.models.Game;

public interface GameRepository {

    void save(Game game);
    Game get(String gameId);
    void update(Game game);
}
