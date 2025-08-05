import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] words = {"JAVA", "PYTHON", "HANGMAN", "PROGRAMMING", "DEVELOPER"};
        String wordToGuess = words[(int) (Math.random() * words.length)];
        StringBuilder guessedWord = new StringBuilder("_".repeat(wordToGuess.length()));
        int attemptsLeft = 6;
        boolean isGuessed = false;

        System.out.println("Welcome to Hangman!");

        while (attemptsLeft > 0 && !isGuessed) {
            System.out.println("\nWord: " + guessedWord);
            System.out.println("Attempts left: " + attemptsLeft);
            System.out.print("Guess a letter: ");
            char guess = Character.toUpperCase(scanner.next().charAt(0));

            boolean correctGuess = false;
            for (int i = 0; i < wordToGuess.length(); i++) {
                if (wordToGuess.charAt(i) == guess && guessedWord.charAt(i) == '_') {
                    guessedWord.setCharAt(i, guess);
                    correctGuess = true;
                }
            }

            if (correctGuess) {
                System.out.println("Good job! Correct guess.");
            } else {
                attemptsLeft--;
                System.out.println("Wrong guess. Try again.");
            }

            if (guessedWord.toString().equals(wordToGuess)) {
                isGuessed = true;
            }
        }

        if (isGuessed) {
            System.out.println("\nCongratulations! You've guessed the word: " + wordToGuess);
        } else {
            System.out.println("\nGame Over! The word was: " + wordToGuess);
        }

        scanner.close();
    }
}
