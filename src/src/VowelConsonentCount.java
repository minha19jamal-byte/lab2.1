package src;

import java.util.Scanner;

public class VowelConsonentCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input string from user
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Convert to lowercase to simplify comparison
        input = input.toLowerCase();

        // Initialize counters
        int vowels = 0;
        int consonants = 0;

        // Loop through each character
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // Check if the character is a letter
            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        // Output the result
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

        scanner.close();
    }
}

