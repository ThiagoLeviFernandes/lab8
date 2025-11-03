import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * CS325 Data Structures - Lab 8: Guessing Game (Binary Search)
 * Author: Thiago Fernandes
 * Date: November 3, 2025
 **/
public class Lab8 {

    public static void main(String[] args) {
        // Use try-with-resources to ensure the Scanner is closed
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("--- CS325 AI Bot Guessing Game ---");

            // 1. Get the largest number (upper limit)
            int maxLimit = getPositiveIntegerInput(scanner, "Enter the largest number (N): ");

            // Initialize search boundaries and counters
            int low = 1;
            int high = maxLimit;
            int guessCount = 0;
            boolean found = false;

            // 2. Predict and display the maximum number of guesses (log2 N)
            int maxGuesses = (int) Math.ceil(Math.log(maxLimit) / Math.log(2));

            System.out.println("\nPick a number between 1 and " + maxLimit + " but don’t tell me.");
            System.out.println("I can guess your number in " + maxGuesses + " guesses.");

            // 3. Start the binary search guessing loop
            while (!found && low <= high) {
                // Binary Search: Calculate the midpoint of the current range
                // Using low + (high - low) / 2 avoids potential integer overflow
                int guess = low + (high - low) / 2;
                guessCount++;

                // 4. Display the current guess number
                System.out.printf("\nGuess #%d: Is your number %d? (y/n): ", guessCount, guess);
                String confirmation = scanner.nextLine().trim().toLowerCase();

                if (confirmation.equals("y")) {
                    // Success: Number found
                    found = true;
                    break;
                } else if (confirmation.equals("n")) {
                    // Ask if the number is higher or lower
                    System.out.printf(" Is your number higher or lower than %d? (h/l): ", guess);
                    String hint = scanner.nextLine().trim().toLowerCase();

                    if (hint.equals("h")) {
                        // User's number is Higher -> move the low bound up
                        low = guess + 1;
                    } else if (hint.equals("l")) {
                        // User's number is Lower -> move the high bound down
                        high = guess - 1;
                    } else {
                        // Invalid input for 'h' or 'l'
                        System.out.println("\nInvalid response. Please use 'h' or 'l'. Ending game.");
                        // Exit loop and proceed to error message check
                        break;
                    }

                } else {
                    // Invalid input for 'y' or 'n'
                    System.out.println("\nInvalid response. Please use 'y' or 'n'. Ending game.");
                    // Exit loop and proceed to error message check
                    break;
                }

                // 5. Detect and stop if contradiction (inconsistent responses)
                if (low > high) {
                    System.out.println("\n--- ERROR ---");
                    System.out.println("Contradiction Detected! Your previous responses were inconsistent.");
                    System.out.printf("The search range has become invalid (Low: %d, High: %d). Game over.\n", low, high);
                    break; // End the game due to bad user input
                }
            }

            // Display final result
            if (found) {
                System.out.println("\nI was able to guess your number in " + guessCount + " guesses!");
            } else if (low <= high) {
                // This means the loop broke due to invalid 'h'/'l' or 'y'/'n' input
                System.out.println("The game ended prematurely due to an unhandled response.");
            }
            
            System.out.println("--- Game Ended ---");

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * Helper method to handle user input and ensure it's a positive integer.
     */
    private static int getPositiveIntegerInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = scanner.nextInt();
                scanner.nextLine(); // Consume the newline
                if (input >= 2) {
                    return input;
                } else {
                    System.out.println("Please enter a number that is 2 or greater.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine(); // Consume the incorrect input
            }
        }
    }
}