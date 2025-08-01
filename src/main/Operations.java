package main;

/**
 * Class to perform operations on an array of integers.
 */
public class Operations {
    /** Stores the received numbers. */
    private int[] numbers;

    /**
     * Constructor to receive the numbers and save them to the attribute.
     * @param numbers Array of integers to operate on.
     */
    public Operations(int[] numbers) {
        this.numbers = numbers;
    }

    /**
     * Displays the first ten numbers of the array on the screen.
     */
    public void displayNumbers() {
        for (int i = 0; i < 10; i++) {
            System.out.println(numbers[i] + " ");
        }
        System.out.println(); // for aesthetics, to add a new line
    }

    /**
     * Calculates the average of the first ten numbers in the array.
     * @return The average as a double.
     */
    public double calculateAverage() {
        int totalSum = 0;
        for (int i = 0; i < 10; i++) {
            totalSum += numbers[i];
        }
        return (double) totalSum / 10;
    }

    /**
     * Finds the largest number among the first ten numbers in the array.
     * @return The largest number.
     */
    public int findLargest() {
        int largest = numbers[0];
        for (int i = 1; i < 10; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }
        return largest;
    }

    /**
     * Finds the smallest number among the first ten numbers in the array.
     * @return The smallest number.
     */
    public int findSmallest() {
        int smallest = numbers[0];
        for (int i = 1; i < 10; i++) {
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }
        return smallest;
    }
}
