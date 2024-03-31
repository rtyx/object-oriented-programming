package saddlePoints;

import java.util.Random;

/**
 * Creates a number of random arrays, and checks each array to see
 * if it contains a saddle point. Prints the arrays and the results.
 *
 * @author Rafael Toledano Illán
 */
public class SaddlePoints {

    private final Random RANDOM = new Random();

    /**
     * Creates arrays various sizes (including some 2x2 arrays and some larger),
     * fills them with random values, and prints each array and information about
     * it. Keeps generating arrays until it has printed at least one with and
     * one without a saddle point.
     */
    void run() {
        boolean foundWithSaddlePoint = false;
        boolean foundWithoutSaddlePoint = false;

        while (!foundWithSaddlePoint || !foundWithoutSaddlePoint) {
            int rows = 2 + RANDOM.nextInt(4);
            int cols = 2 + RANDOM.nextInt(4);
            int[][] array = createRandomArray(rows, cols, -10, 10);

            boolean hasSaddlePoint = hasSaddlePoint(array);

            if (hasSaddlePoint) {
                foundWithSaddlePoint = true;
            } else {
                foundWithoutSaddlePoint = true;
            }

            printArray(array);
            printArrayInfo(array);
            System.out.println();
        }
    }

    /**
     * Prints the array.
     *
     * @param array The array to be printed.
     */
    void printArray(int[][] array) {
        for (int[] row : array) {
            for (int value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println();
        }
    }

    /**
     * Prints whether the given array has a saddle point, and if so, where it is (row and column)
     * and what its value is. (If there are multiple saddle points, just prints the first.)
     *
     * @param array The array to be checked.
     */
    void printArrayInfo(int[][] array) {
        if (hasSaddlePoint(array)) {
            int row = saddlePointRow(array);
            int col = saddlePointColumn(array);
            System.out.println("Saddle point found at row " + row + ", column " + col + " with value " + array[row][col]);
        } else {
            System.out.println("No saddle point found in the array.");
        }
    }

    /**
     * Creates and returns an array of the given size and fills it with random
     * values in the specified range.
     *
     * @param numberOfRows    The number of rows desired.
     * @param numberOfColumns The number of columns desired.
     * @param minValue        The smallest number allowable in the array.
     * @param maxValue        The largest number allowable in the array.
     * @return An array of the desired size filled with random values in the specified range.
     */
    int[][] createRandomArray(int numberOfRows, int numberOfColumns, int minValue, int maxValue) {
        if (numberOfRows <= 0 || numberOfColumns <= 0) {
            throw new IllegalArgumentException("Number of rows and columns must be positive.");
        }

        if (minValue > maxValue) {
            throw new IllegalArgumentException("Minimum value cannot be greater than maximum value.");
        }

        int[][] array = new int[numberOfRows][numberOfColumns];

        for (int i = 0; i < numberOfRows; i++) {
            for (int j = 0; j < numberOfColumns; j++) {
                array[i][j] = minValue + RANDOM.nextInt(maxValue - minValue + 1);
            }
        }

        return array;
    }

    /**
     * Finds the largest value in an array of integers.
     *
     * @param array The array to be searched.
     * @return The largest value in the array.
     */
    int largest(int[] array) {
        int max = Integer.MIN_VALUE;

        for (int value : array) {
            if (value > max) {
                max = value;
            }
        }

        return max;
    }

    /**
     * Finds the smallest value in an array of integers.
     *
     * @param array The array to be searched.
     * @return The smallest value in the array.
     */
    int smallest(int[] array) {
        int min = Integer.MAX_VALUE;

        for (int value : array) {
            if (value < min) {
                min = value;
            }
        }

        return min;
    }

    /**
     * Returns an array containing the largest values in each column of the given array.
     *
     * @param array The array to be searched.
     * @return An array of the largest values in each column.
     */
    int[] largestValues(int[][] array) {
        int[] largestValues = new int[array[0].length];
        for (int col = 0; col < array[0].length; col++) {
            int[] columnArray = new int[array.length];
            for (int row = 0; row < array.length; row++) {
                columnArray[row] = array[row][col];
            }
            largestValues[col] = largest(columnArray);
        }
        return largestValues;
    }

    /**
     * Returns an array containing the smallest values in each row of the given array.
     *
     * @param array The array to be searched.
     * @return An array of the smallest values in each row.
     */
    int[] smallestValues(int[][] array) {
        int[] smallestValues = new int[array.length];
        for (int row = 0; row < array.length; row++) {
            smallestValues[row] = smallest(array[row]);
        }
        return smallestValues;
    }


    /**
     * Returns true if the given array has a saddle point, and false if it does not.
     *
     * @param array The array to be checked.
     * @return True if the array has a saddle point, else false.
     */
    boolean hasSaddlePoint(int[][] array) {
        int[] smallestInRows = smallestValues(array);
        int[] largestInColumns = largestValues(array);

        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[0].length; col++) {
                int value = array[row][col];
                // Check if the current element is the smallest in its row and largest in its column
                if (value == smallestInRows[row] && value == largestInColumns[col]) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Given an array that is known to have a saddle point, returns the number of a
     * row containing a saddle point. If more than one row contains a saddle point,
     * the first such row will be returned.
     *
     * @param array An array containing one or more saddle points.
     * @return The lowest-numbered row containing a saddle point.
     */
    int saddlePointRow(int[][] array) {
        int[] smallestInRows = smallestValues(array);
        int[] largestInColumns = largestValues(array);

        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[0].length; col++) {
                int value = array[row][col];
                // Check if the current element is the smallest in its row and largest in its column
                if (value == smallestInRows[row] && value == largestInColumns[col]) {
                    return row;
                }
            }
        }

        return -1;
    }

    /**
     * Given an array that is known to have a saddle point, returns the number of a
     * column containing a saddle point. If more than one column contains a saddle point,
     * the first such column will be returned.
     *
     * @param array An array containing one or more saddle points.
     * @return The lowest-numbered column containing a saddle point.
     */
    int saddlePointColumn(int[][] array) {
        int[] smallestInRows = smallestValues(array);
        int[] largestInColumns = largestValues(array);

        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[0].length; col++) {
                int value = array[row][col];
                // Check if the current element is the smallest in its row and largest in its column
                if (value == smallestInRows[row] && value == largestInColumns[col]) {
                    return col;
                }
            }
        }

        return -1;
    }
}