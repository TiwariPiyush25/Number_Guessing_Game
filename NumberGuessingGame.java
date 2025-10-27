package project;

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Random rand = new Random();
        int randNumber = rand.nextInt(100) + 1; // Generates number between 1 and 100
        int userGuess = 0;
        int guesses = 0;

        while (userGuess != randNumber) {
            System.out.print("Enter a number: ");
            userGuess = sc.nextInt();
            guesses++;

            if (userGuess > randNumber) {
                System.out.println("Too high! Try a smaller number.");
            }
            else if (userGuess < randNumber) {
                System.out.println("Too low! Try a larger number.");
            }
            else {
                System.out.println("You guessed it right!");
            }
        }

        System.out.println("You guessed the number in " + guesses + " guesses.");
    }
}

