package org.example.strategy.impl;

import org.example.strategy.Dice;
import org.example.utils.BoardUtil;

public class TwoRandomDice implements Dice {

    @Override
    public int roll() {
        return BoardUtil.getRandomDiceValue(1, 6) + BoardUtil.getRandomDiceValue(1, 6);
    }
}
