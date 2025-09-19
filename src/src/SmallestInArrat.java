package src;

import java.util.Scanner;

public class SmallestInArrat {
    public static void main(String[] args) {
        // Create a scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Ask the user for the size of the array
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Declare an array of the given size
        int[] numbers = new int[size];

        // Input array elements from the user
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Assume the first element is the smallest
        int smallest = numbers[0];

        // Loop to find the smallest number
        for (int i = 1; i < size; i++) {
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        // Print the smallest number
        System.out.println("The smallest number in the array is: " + smallest);

        // Close the scanner
        scanner.close();
    }
}

