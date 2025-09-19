package src;

import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        // Create a scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Declare an array to store 5 numbers
        int[] numbers = new int[5];

        // Ask the user to input 5 numbers
        System.out.println("Enter 5 numbers:");

        // Store numbers in the array
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();  // Storing each input in the array
        }

        // Print the numbers stored in the array
        System.out.println("The numbers you entered are:");
        for (int i = 0; i < 5; i++) {
            System.out.println(numbers[i]);  // Printing each number
        }

        // Close the scanner
        scanner.close();
    }
}

