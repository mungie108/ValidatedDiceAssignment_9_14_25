//Validated Dice Assignment including method outputs.

import java.util.Scanner;
import java.util.Random;

//why ints and arrays? Because: when pulling the average and median, there can fractions. Forced int loses precision. So...
//Whole number calculations → int
//Potential fraction calculations → double

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        //conditional reroll while loop
        boolean playAgain = true;
        while (playAgain) {

            // number of sides while loop
            int sides;
            while (true) {
                System.out.print("Gamble? How many sides on the die ya want?");

                //validates input
                if (!scanner.hasNextInt()) {
                    System.out.println("Is that even a number? Pick again.");

                    // tried it, didn't like, moving on
                    scanner.next();
                    // but keep it in this discrete loop
                    continue;
                }
                sides = scanner.nextInt();
                if (sides < 2) {
                    System.out.println("Bruh, need at least 2 sides! Pick again.");
                    continue;
                }
                // exit this loop
                break;
            }

            //number of dice while loop
            int numDice;
            while (true) {
                System.out.print("How many rolls ya want? ");

                //validates input
                if (!scanner.hasNextInt()) {
                    System.out.println("Not like acting roles! Try again.");

                    // tried it, didn't like, moving on
                    scanner.next();

                    // but keep it in the loop
                    continue;
                }
                numDice = scanner.nextInt();
                if (numDice < 1) {
                    System.out.println("Bruh, ya gotta roll at least once! Try again.");
                    continue;
                }
                break;
            }

            // for loop and array condition check to output die roll result
            int[] rolls = new int[numDice];
            for (int i = 0; i < numDice; i++) {
                rolls[i] = random.nextInt(sides) + 1;
            }

            System.out.println("Roll Result " + numDice + " dice:");
            for (int r : rolls) System.out.println(r);

            //calculations
            System.out.println("Total: " + sum(rolls));
            System.out.println("Average: " + average(rolls));
            System.out.println("Highest roll: " + maxRoll(rolls));
            System.out.println("Lowest roll: " + minRoll(rolls));
            System.out.println("Median roll: " + median(rolls));

            // reroll?
            System.out.print("Roll again? (y/n): ");
            //validates if y or something else, and IFOF y it continues
            String response = scanner.next().trim().toLowerCase();
            if (!response.equals("y")) {
                //exits out
                playAgain = false;
            }
        }

        scanner.close();
        System.out.println("Sorry, you lose! Pay the man his money!");
    }

    //calculation methods go outside of main apparently
    public static int sum(int[] rolls) {
        int total = 0;
        for (int r : rolls) total += r;
        return total;
    }

    public static double average(int[] rolls) {
        return (double) sum(rolls) / rolls.length;
    }

    public static int maxRoll(int[] rolls) {
        int max = rolls[0];
        for (int r : rolls) if (r > max) max = r;
        return max;
    }

    public static int minRoll(int[] rolls) {
        int min = rolls[0];
        for (int r : rolls) if (r < min) min = r;
        return min;
    }

    public static double median(int[] rolls) {
        // borrowed snippet from interwebs on how to do median... new idea of using util.Arrays.sort. Come back to this section to learn more.
        int[] sorted = rolls.clone();
        java.util.Arrays.sort(sorted);

        int mid = sorted.length / 2;

        if (sorted.length % 2 == 0) {
            return (sorted[mid - 1] + sorted[mid]) / 2.0;
        } else {
            return sorted[mid];
        }
    }
}
