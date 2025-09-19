package src;

import java.util.Scanner;

public class AverageInArray {
    public static void main(String[] args) {
        // Create Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        // Ask the user for the size of the array
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Create an array of the specified size
        int[] numbers = new int[size];

        // Variable to store the sum
        int sum = 0;

        // Get array elements from the user
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            sum += numbers[i]; // Add each number to the sum
        }

        // Calculate the average
        double average = (double) sum / size;

        // Print the average
        System.out.println("The average is: " + average);

        // Close the scanner
        scanner.close();
    }
}

