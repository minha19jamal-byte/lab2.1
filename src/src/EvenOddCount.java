package src;

import java.util.Scanner;

public class EvenOddCount {
    public static void main(String[] args) {
        // Create Scanner object for input
        Scanner scanner = new Scanner(System.in);

        // Ask the user for the array size
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Create an array of given size
        int[] numbers = new int[size];

        // Input array elements
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Counters for even and odd numbers
        int evenCount = 0;
        int oddCount = 0;

        // Loop through array and count even/odd numbers
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        // Print results
        System.out.println("Number of even numbers: " + evenCount);
        System.out.println("Number of odd numbers: " + oddCount);

        // Close the scanner
        scanner.close();
    }
}
