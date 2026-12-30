package org.example.service;

import org.example.models.Game;

public interface GameService {

    Game init();

    Game get(String gameId);

    void update(Game game);

    void setNextPlayerForGame(String gameId);
}
