import java.util.Random;
import javax.swing.JOptionPane;

public class NumberGuessingGameUI {

    public static void main(String[] args) {

        Random randomNumberGenerator = new Random();
        int secretNumber = randomNumberGenerator.nextInt(100) + 1;
        int maxAttempts = 7;
        int attemptsUsed = 0;

        JOptionPane.showMessageDialog(
                null,
                "WELCOME TO NUMBER GUESSING GAME!\n"
                + "I have selected a number between 1 and 100.\n"
                + "You have only " + maxAttempts + " attempts.",
                "Number Guessing Game",
                JOptionPane.INFORMATION_MESSAGE
        );

        while (attemptsUsed < maxAttempts) {

            String userInput = JOptionPane.showInputDialog(
                    null,
                    "Attempt " + (attemptsUsed + 1) + ": Enter your guess:",
                    "Guess the Number",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (userInput == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "Game closed by the user.",
                        "Exit",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int userGuess = 0;

            try {
                userGuess = Integer.parseInt(userInput);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Invalid input! Please enter a valid number.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                continue;
            }

            attemptsUsed++;

            if (userGuess == secretNumber) {
                JOptionPane.showMessageDialog(
                        null,
                        "Congratulations! You guessed the correct number.\n"
                        + "Attempts used: " + attemptsUsed,
                        "Correct Guess",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            } else if (userGuess < secretNumber) {
                JOptionPane.showMessageDialog(
                        null,
                        "Your guess is too LOW.\n"
                        + "Attempts remaining: " + (maxAttempts - attemptsUsed),
                        "Hint",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Your guess is too HIGH.\n"
                        + "Attempts remaining: " + (maxAttempts - attemptsUsed),
                        "Hint",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        }

        JOptionPane.showMessageDialog(
                null,
                "You have used all your attempts.\n"
                + "The secret number was: " + secretNumber,
                "Game Over",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
