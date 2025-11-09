import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void rules() {
        // Rules of the game
        System.out.println("Rules of the BulCow Game:");
        System.out.println("1. You and the computer will take turns guessing each other's 5-digit numbers.");
        System.out.println("   - A 'bull' indicates a correct digit in the correct position.");
        System.out.println("   - A 'cow' indicates a correct digit but in the wrong position.");
        System.out.println("2. The game continues until either you or the computer achieves more than 10 bulls or more than 15 cows.");
    }


    public static boolean whoWin(int[] userScore, int[] computerScore) {
        // Determining if someone has won
        int bullThreshold = 10;
        int cowThreshold = 15;

        boolean userHasMoreBulls = userScore[0] > computerScore[0] && userScore[0] > bullThreshold;
        boolean userHasMoreCows = userScore[1] > computerScore[1] && userScore[1] > cowThreshold;
        boolean userWon = userHasMoreBulls || userHasMoreCows;

        boolean computerHasMoreBulls = computerScore[0] > userScore[0] && computerScore[0] > bullThreshold;
        boolean computerHasMoreCows = computerScore[1] > userScore[1] && computerScore[1] > cowThreshold;
        boolean computerWon = computerHasMoreBulls || computerHasMoreCows;

        if (userWon) {
            System.out.println("Congratulations! You won!");
            return false;
        } else if (computerWon) {
            System.out.println("Sorry... Computer won");
            return false;
        }
        return true;
    }


    public static String computerNumberGenerator() {
        // Generating random 5-digit number
        Random random = new Random();
        int computerNumber = random.nextInt(99999 - 10000 + 1) + 10000;
        return String.valueOf(computerNumber);
    }


    public static String[] turn(String[] guessCorrect) {
        // Determining whose turn it is and getting the numbers
        String computerNumber = computerNumberGenerator();
        
        if (guessCorrect[2].equals("0")) {
            System.out.println("Your turn to guess! Computer will create a number for you");
            guessCorrect[0] = gameInput();
            guessCorrect[1] = computerNumber;
            guessCorrect[2] = "1";
        } else {
            System.out.println("Computer's turn to guess! Create a number for it to guess");
            guessCorrect[0]  = computerNumber;
            guessCorrect[1]  = gameInput();
            guessCorrect[2] = "0";
        }
        return guessCorrect;
    }


    public static String gameInput() {
        // Getting user input and validating it
        Scanner userInput = new Scanner(System.in);
        String userNumber;
        int userNumberInt = 0;
        while (true) {
            System.out.print("Write a 5-digit number: ");
            userNumber = userInput.nextLine();
            try {
                userNumberInt = Integer.parseInt(userNumber);
            } catch (NumberFormatException e) {
                System.out.printf("The error was: %s.%n", e.getMessage());
            } finally {
                if ((userNumberInt <= 10000) || (userNumberInt >= 99999)) {
                    System.out.println("You need to write a 5 digit number!");
                } else {
                    break;
                }
            }
        }
        userInput.close();
        return userNumber;
    }


    public static int[] game(String[] guessCorrect) {
        // Comparing 2 numbers and counting bulls and cows
        char gueesed, correct;
        StringBuilder guessedNumber = new StringBuilder(guessCorrect[0]);
        StringBuilder correctNumber = new StringBuilder(guessCorrect[1]);
        int guesserBull = 0;
        int guesserCow = 0;

        for (int i = 0; i < 5; i++) {
            correct = correctNumber.charAt(i);
            for (int j = 0; j < 5; j++) {
                gueesed = guessedNumber.charAt(j);
                // Checking if characters are equal and at which position
                if ((correct == gueesed) && (i == j)) {
                    // Avoiding double counting
                    correctNumber.setCharAt(i, 'A');
                    guessedNumber.setCharAt(j, 'B');
                    guesserBull++;
                    break;

                } else if ((correct == gueesed) && (i != j)) {
                    // Avoiding double counting
                    correctNumber.setCharAt(i, 'A');
                    guessedNumber.setCharAt(j, 'B');
                    guesserCow++;
                    break;
                }
            }
        }
        System.out.println("Guessed number was: " + guessCorrect[0] + "\nCorrect number was: " + guessCorrect[1]);
        System.out.println("Guesser got " + guesserBull + " bull(s) and " + guesserCow + "cow(s)");
        System.out.println("==========================================================");
        int[] score = {guesserBull, guesserCow};
        return score;
    }


    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        boolean menuRunning = true;
        String menuChoice;
        boolean gameRunning = true;
        int[] score;
        System.out.println("Welcome to the BulCow Game!");
        while (menuRunning) {
            String[] guessCorrect = { "0", "0", "0" }; // guessedNumber, correctNumber, turn(0-user, 1-computer)
            int[] userScore = { 0, 0 }; // Bull, cow
            int[] computerScore = { 0, 0 }; // Bull, cow

            System.out.println("==========================================================");
            System.out.println("What do you want to do:\n1.Start Game\n2.Rules\n3.Exit");
            System.out.print("Type your answer here: ");
            menuChoice = userInput.nextLine();

            if (menuChoice.equals("1")) { 
                while (gameRunning) {
                    System.out.println("==========================================================");
                    guessCorrect = turn(guessCorrect);
                    score = game(guessCorrect);

                    if (guessCorrect[2].equals("1")) { // Who was the guesser
                        for (int i = 0; i < score.length; i++) {
                            userScore[i] += score[i];  // Add bulls and cows
                        }
                    } else {
                        for (int i = 0; i < score.length; i++) {
                            computerScore[i] += score[i];  // Add bulls and cows
                        }
                    }

                    System.out.println("Your score: " + userScore[0] + " bull(s) and " + userScore[1] + " cow(s)");
                    System.out.println("Computer score: " + computerScore[0] + " bull(s) and " + computerScore[1] + " cow(s)");
                    gameRunning = whoWin(userScore, computerScore);
                }

            } else if (menuChoice.equals("2")) {
                rules();
            } else if (menuChoice.equals("3")) {
                menuRunning = false;
            } else {
                System.out.println("You need to type 1 or 2!");
            }
        }

        userInput.close();
        System.out.println("\nDone.");
    }
}
