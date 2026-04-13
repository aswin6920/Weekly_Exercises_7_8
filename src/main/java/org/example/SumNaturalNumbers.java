package org.example;

import java.util.Scanner;

/**
 * Program to calculate sum of n natural numbers
 * using recursion and formula, and compare results.
 */
public class SumNaturalNumbers {

    // Recursive method
    public static int sumRecursive(int n) {
        if (n == 1) {
            return 1;
        }
        return n + sumRecursive(n - 1);
    }

    // Formula method
    public static int sumFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();

        // Validate input
        if (n <= 0) {
            System.out.println("Please enter a natural number greater than 0.");
        } else {

            int recursiveSum = sumRecursive(n);
            int formulaSum = sumFormula(n);

            // Output results
            System.out.println("Sum using recursion: " + recursiveSum);
            System.out.println("Sum using formula: " + formulaSum);

            // Compare results
            if (recursiveSum == formulaSum) {
                System.out.println("Both results are equal. Computation is correct.");
            } else {
                System.out.println("Results are NOT equal. There is an error.");
            }
        }

        sc.close();
    }
}