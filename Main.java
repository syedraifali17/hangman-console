import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        // ***** JAVA HANGMAN GAME *****

        Word thisword;
        int streakCounter = 0;


        // WORD DATABASE
        ArrayList<Word> words = new ArrayList<>();
        words.add(new Word("pizza", "Italian food", "Has cheese"));
        words.add(new Word("guitar", "Musical instrument", "Has strings"));
        words.add(new Word("elephant", "Large animal", "Has a trunk"));
        words.add(new Word("computer", "Electronic device", "Used for coding"));
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        //Tracks all the guesses the user has made
        ArrayList<Character> Guesses = new ArrayList<>();

        ArrayList<Character> wordState = new ArrayList<>();

        int wrongGuesses = 0;

        // Intro Message
        System.out.println("***********************");
        System.out.println("Welcome to Java Hangman");
        System.out.println("***********************");

        boolean playAgain = true;

        // Getting a random word and initializing the output string before entering the loop
        thisword = words.get(random.nextInt(words.size()));
        for (int i = 0; i < thisword.getWord().length(); i++) {
            wordState.add('_');
        }

        // Continue game until user guesses wrong or the user wishes to quit
        while (playAgain) {

            System.out.println(getHangmanArt(wrongGuesses));

            //User Progress
            System.out.print("Word:  ");

            for (char c : wordState) {
                System.out.print(c + " ");
            }

            // Show the guessed letters to the user
            System.out.print("Guessed letters: ");
            for (char g : Guesses) {
                System.out.print(g + ", ");
            }

            // The User Guesses a letter
            System.out.println("\nGuess a letter");
            char guess = scanner.next().toLowerCase().charAt(0);

            System.out.println();

            // Check if the Letter is already guesses
            if (alreadyGuessed(Guesses, guess)) {
                System.out.println("You have already guessed this letter");
            } else {
                // Check if the guess matches any letters in our word
                if (thisword.getWord().indexOf(guess) >= 0) {
                    System.out.println("Correct guess!\n");

                    for (int i = 0; i < thisword.getWord().length(); i++) {
                        if (thisword.getWord().charAt(i) == guess) {
                            wordState.set(i, guess);
                        }

                    } // Winning message
                    if (!wordState.contains('_')) {
                        System.out.print(getHangmanArt(wrongGuesses));
                        System.out.println("**************");
                        System.out.println("YOU WIN!!!!!");
                        System.out.println("**************");
                        System.out.println("The word was: " + thisword.getWord());
                        System.out.println();
                        streakCounter++;// Counts the winning streak
                        wrongGuesses = 0;// Reset wrong guesses
                        Guesses.clear();

                        // Re setting the word and the output string
                        thisword = words.get(random.nextInt(words.size()));
                        initializeWordState(wordState, thisword.getWord());
                        System.out.println("Your current Streak: " + streakCounter);

                    }
                } else { // Wrong guess message
                    wrongGuesses++;
                    System.out.println("Wrong Guess");
                    if (wrongGuesses == 3) {
                        System.out.println("HINT: " + thisword.getHint1());
                    } else if (wrongGuesses == 5) {
                        System.out.println("HINT: " + thisword.getHint2());
                    } else if (wrongGuesses == 6) {

                    }
                }
                // You lose
                if (wrongGuesses >= 6) {
                    System.out.println("GAME OVER !!");
                    System.out.println("Your Streak was: " + streakCounter);
                    System.out.println("The word was: " + thisword.getWord());
                    Guesses.clear();
                    playAgain = false;

                }


            }

        }


        scanner.close();

    }

    // METHOD TO RETURN ASCII ART TO SHOW THE NUMBER OF WRONG GUESSES (6)
    static String getHangmanArt(int wrongGuesses) {

        return switch (wrongGuesses) {
            case 0 -> """
                    
                    
                    
                    
                    """;
            case 1 -> """
                     o
                    
                    
                    
                    """;
            case 2 -> """
                     o
                     |
                    
                    
                    """;
            case 3 -> """
                      o
                     /|
                    
                    """;
            case 4 -> """
                      o
                     /|\\
                    
                    """;
            case 5 -> """
                      o
                     /|\\
                      /
                    """;
            case 6 -> """
                      o
                     /|\\
                      /\\
                    """;
            default -> "";


        };
    }

    // METHOD TO RESET WORD STATE
    static void initializeWordState(ArrayList<Character> wordState, String word) {
        wordState.clear();
        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }
    }

    // METHOD TO TRACK GUESSED LETTERS
    static boolean alreadyGuessed(ArrayList<Character> Guesses, char thisGuess) {
        if (Guesses.contains(thisGuess)) {
            return true;

        }
        else {
            Guesses.add(thisGuess);
            return false;
        }

    }



}
