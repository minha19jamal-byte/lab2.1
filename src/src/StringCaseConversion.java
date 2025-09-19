package src;

import java.util.Scanner;

public class StringCaseConversion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input string from user
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Convert to uppercase
        String upperCase = input.toUpperCase();

        // Convert to lowercase
        String lowerCase = input.toLowerCase();

        // Print the results
        System.out.println("Uppercase: " + upperCase);
        System.out.println("Lowercase: " + lowerCase);

        scanner.close();
    }
}
