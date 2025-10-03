package com.pluralsight;

import java.util.Random;

public class Dice {
    public static int rollDice() {
        Random rand = new Random();
        return rand.nextInt(6) + 1;


    }
}
//this is a class that has the rand variable which is a random number determined by