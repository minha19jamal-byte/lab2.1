package src;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        // Create a scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Ask the user for input values
        System.out.print("Enter the starting number (l): ");
        int l = scanner.nextInt();

        System.out.print("Enter the ending number (N): ");
        int N = scanner.nextInt();

        // Initialize sum variable
        int sum = 0;

        // Loop to calculate the sum from l to N
        for (int i = l; i <= N; i++) {
            sum += i;  // Add the current number to sum
        }

        // Print the result
        System.out.println("The sum of numbers from " + l + " to " + N + " is: " + sum);

        // Close the scanner
        scanner.close();
    }
}

