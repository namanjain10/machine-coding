package org.example.strategy;

import org.example.models.Player;

import java.util.List;

public interface PlayerTurnAssignmentStrategy {

    String getNextPlayer(String currentPlayer,
                         List<Player> players);
}
