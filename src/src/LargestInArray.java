package src;

import java.util.Scanner;

public class LargestInArray {
    public static void main(String[] args) {
        // Create a scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Ask the user for the size of the array
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Create an array of the specified size
        int[] numbers = new int[size];

        // Ask the user to input the elements of the array
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt(); // Store input in array
        }

        // Find the largest number in the array
        int largest = numbers[0];  // Assume the first element is the largest
        for (int i = 1; i < size; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];  // Update largest if current element is greater
            }
        }

        // Print the largest number
        System.out.println("The largest number in the array is: " + largest);

        // Close the scanner
        scanner.close();
    }
}
