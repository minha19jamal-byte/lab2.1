package src;

import java.util.Scanner;

public class Factorial{

    // Iterative method to calculate factorial
    public static long factorialIterative(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Recursive method to calculate factorial
    public static long factorialRecursive(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int num = scanner.nextInt();

        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long resultIterative = factorialIterative(num);
            long resultRecursive = factorialRecursive(num);

            System.out.println("Factorial of " + num + " (iterative): " + resultIterative);
            System.out.println("Factorial of " + num + " (recursive): " + resultRecursive);
        }

        scanner.close();
    }
}