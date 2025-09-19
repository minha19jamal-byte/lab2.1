package src;

import java.util.Scanner;

public class SearchInArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for the size of the array
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Create an array
        int[] numbers = new int[size];

        // Input elements of the array
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Ask user for the element to search
        System.out.print("Enter the number to search: ");
        int searchElement = scanner.nextInt();

        // Flag to check if element is found
        boolean found = false;

        // Search for the element using linear search
        for (int i = 0; i < size; i++) {
            if (numbers[i] == searchElement) {
                System.out.println("Element found at index " + i);
                found = true;
                break;  // Stop at the first match
            }
        }

        // If not found
        if (!found) {
            System.out.println("Element not found in the array.");
        }

        // Close scanner
        scanner.close();
    }
}

