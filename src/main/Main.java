package main;

import java.util.Scanner;

public class Main {
    /**
     * Main method: Reads 10 integer numbers from the user,
     * creates an Operations object, and displays results.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // create scanner to read user input
        int[] numbers = new int[10]; // create array of 10 integers

        System.out.println("Enter 10 integer numbers:");

        // read the 10 numbers typed by the user
        for (int i = 0; i < 10; i++) {
            System.out.println("Number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt(); // store the number in the array
        }

        // create object of Operations class passing the numbers array
        Operations operations = new Operations(numbers);

        // display the entered numbers
        System.out.println("\nNumbers entered:");
        operations.displayNumbers();

        // print average, largest and smallest numbers on screen
        System.out.println("Average: " + operations.calculateAverage());
        System.out.println("Largest: " + operations.findLargest());
        System.out.println("Smallest: " + operations.findSmallest());

        sc.close();
    }
}
