package org.example.strategy.impl;

import org.example.models.Player;
import org.example.strategy.PlayerTurnAssignmentStrategy;

import java.util.List;

public class RoundRobinPlayerTurnAssignmentStrategy implements PlayerTurnAssignmentStrategy {

    @Override
    public String getNextPlayer(String currentPlayer,
                                List<Player> players) {
        if (players == null || players.isEmpty()) {
            return null;
        }
        if (currentPlayer == null) {
            return players.getFirst()
                    .getId();
        }
        var currentPlayerIndex = 0;
        for (int i=0; i<players.size(); i++) {
            if (players.get(i)
                    .getId().equals(currentPlayer)) {
                currentPlayerIndex = i;
                break;
            }
        }
        if (currentPlayerIndex == players.size()-1) {
            return players.getFirst()
                    .getId();
        }
        return players.get(currentPlayerIndex + 1)
                .getId();
    }
}
