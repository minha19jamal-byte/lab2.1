package src;

import java.util.Scanner;

public class PrintNumber {
    public static void main(String[] args) {
        // Create a scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Ask the user for input
        System.out.print("Enter a number (N): ");
        int N = scanner.nextInt();

        // Print numbers from 1 to N
        for (int i = 1; i <= N; i++) {
            System.out.print(i + " ");
        }

        // Close the scanner
        scanner.close();
    }
}
