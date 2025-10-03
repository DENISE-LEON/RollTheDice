package com.pluralsight;

public class DiceGame {
    public static void main(String[] args) {

        //instantiating dice
        Dice dice = new Dice();


        //creating 2,4,6,7 counters
        int counter2 = 0;
        int counter4 = 0;
        int counter6 = 0;
        int counter7 = 0;

        //for loop that rolls the dice 100 times and displays the results
        for (int i = 0; i < 100; i++) {
            int dice1 = dice.rollDice();
            int dice2 = dice.rollDice();
            System.out.printf("You rolled %d and %d", dice1, dice2);
            System.out.println();

            if (dice1 + dice2 == 2) {
                counter2++;
            } else if (dice1 + dice2 == 4) {
                counter4++;
            } else if (dice1 + dice2 == 6) {
                counter6++;
            } else if (dice1 + dice2 == 7) {
                counter7++;
            }

        }
        System.out.println();
        System.out.printf("""
                The number 2 was rolled: %d times
                The number 4 was rolled: %d times
                The number 6 was rolled: %d times
                The number 7 was rolled: %d times
                """, counter2, counter4, counter6, counter7
        );
    }
}
