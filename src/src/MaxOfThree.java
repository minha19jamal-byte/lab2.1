package src;

import java.util.Scanner;



public class MaxOfThree {



    public static void main(String[] args) {
        // Create a scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Ask user for 3 numbers
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter third number: ");
        int num3 = scanner.nextInt();

        // Find the largest number using Math.max() function
        int largest = Math.max(num1, Math.max(num2, num3));

        // Print the largest number
        System.out.println("The largest number is: " + largest);

        // Close the scanner
        scanner.close();
    }



}
