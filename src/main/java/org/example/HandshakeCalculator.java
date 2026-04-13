package org.example;

import java.util.Scanner;

/**
 * Program to calculate maximum number of handshakes
 * among students using a method.
 */
public class HandshakeCalculator {

    // Method to calculate handshakes
    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();

        // Validate input
        if (numberOfStudents < 2) {
            System.out.println("At least 2 students are required for a handshake.");
        } else {
            int result = calculateHandshakes(numberOfStudents);
            System.out.println("The maximum number of handshakes is " + result);
        }

        sc.close();
    }
}