package org.example.service.impl;

import org.example.service.Dice;

import java.util.Random;
import java.util.random.RandomGenerator;

public class StandardRandomDice implements Dice {

    @Override
    public int roll() {
        return Random.from(RandomGenerator.getDefault())
                .nextInt(6) + 1;
    }
}
