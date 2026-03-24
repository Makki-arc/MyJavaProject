import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();
    private String playerName;
    private int secretNumber;
    private int attemptsUsed;
    private final int MAX_ATTEMPTS = 10;

    public void startGame() {
        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");
        System.out.print("Enter your name: ");
        playerName = scanner.nextLine();
        
        boolean playAgain = true;
        while (playAgain) {
            runGameLoop();
            displayStats();
            
            System.out.printf("Would you like to play again, %s? (Y/N): ", playerName);
            String response = scanner.nextLine();
            playAgain = response.equalsIgnoreCase("y");
        }
        
        System.out.println("========================================");
        System.out.printf("Thanks for playing, %s!\nSee you next time!\n", playerName);
        System.out.println("========================================");
    }

    private void runGameLoop() {
        secretNumber = random.nextInt(100) + 1;
        attemptsUsed = 0;
        boolean hasGuessedCorrectly = false;

        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");
        System.out.printf("Hello, %s!\n", playerName);
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.printf("You have %d attempts to guess it.\n", MAX_ATTEMPTS);
        System.out.println("I'll give you a hint after each guess.\nLet's begin!");
        System.out.println("========================================");

        while (attemptsUsed < MAX_ATTEMPTS && !hasGuessedCorrectly) {
            attemptsUsed++;
            System.out.printf("--- Attempt #%d ---\n", attemptsUsed);
            int guess = getValidGuess();

            if (guess == secretNumber) {
                System.out.printf("Congratulations %s!\n", playerName);
                System.out.printf("You guessed the number %d in %d attempts!\n", secretNumber, attemptsUsed);
                hasGuessedCorrectly = true;
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try a higher number.");
            } else {
                System.out.println("Too high! Try a lower number.");
            }
        }

        if (!hasGuessedCorrectly) {
            System.out.println("GAME OVER!");
            System.out.printf("You've used all %d attempts.\n", MAX_ATTEMPTS);
            System.out.printf("The secret number was %d.\n", secretNumber);
            System.out.printf("Better luck next time, %s!\n", playerName);
            attemptsUsed++; 
        }
    }

    private int getValidGuess() {
        int guess;
        while (true) {
            System.out.print("Enter your guess (1-100): ");
            try {
                guess = Integer.parseInt(scanner.nextLine());
                if (guess >= 1 && guess <= 100) {
                    return guess;
                }
            } catch (NumberFormatException e) {
             
            }
            System.out.println("Invalid!");
            System.out.println("Please enter a number between 1 and 100.");
        }
    }

    public void displayStats() {
        String rating;
        if (attemptsUsed == 1) rating = "Perfect!";
        else if (attemptsUsed <= 3) rating = "Excellent!";
        else if (attemptsUsed <= 6) rating = "Good job!";
        else if (attemptsUsed <= 10) rating = "Nice try!";
        else rating = "Better luck next time!";

        System.out.println("========================================");
        System.out.println("            GAME STATISTICS");
        System.out.println("========================================");
        System.out.printf("Player: %s\n", playerName);
        System.out.printf("Secret Number: %d\n", secretNumber);
        System.out.printf("Attempts Used: %d\n", Math.min(attemptsUsed, MAX_ATTEMPTS));
        System.out.printf("Rating: %s\n", rating);
        System.out.println("========================================");
    }

    public static void main(String[] args) {
       new GuessingGame().startGame();
    }
}
