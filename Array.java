package Question5;
import java.util.Scanner;

public class Array{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String[] words = new String[5];

        System.out.println("Enter 5 words:");

        // Input 5 words
        for (int i = 0; i < 5; i++) {
            words[i] = input.next();
        }

        // Find longest word
        String longestWord = words[0];
        for (int i = 1; i < 5; i++) {
            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }

        // Calculate total characters
        int totalCharacters = 0;
        for (int i = 0; i < 5; i++) {
            totalCharacters = totalCharacters +  words[i].length();
        }

        // Display words with even number of characters
        System.out.println("Words with even number of characters:");
        for (int i = 0; i < 5; i++) {
            if (words[i].length() % 2 == 0) {
                System.out.println(words[i]);
            }
        }

        // Display results
        System.out.println("Longest word: " + longestWord);
        System.out.println("Total number of characters: " + totalCharacters);


    }
}


