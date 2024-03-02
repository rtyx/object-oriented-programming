package saddlePoints;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SaddlePointsTest {
    private SaddlePoints sp;

    @Before
    public void setUp() throws Exception {
         sp = new SaddlePoints(); // create an instance variable
    }

    @Test
    public void createRandomArray() {
        int numberOfRows = 4;
        int numberOfColumns = 5;
        int minValue = 1;
        int maxValue = 10;

        int[][] generatedArray = sp.createRandomArray(numberOfRows, numberOfColumns, minValue, maxValue);

        // Check if the dimensions are correct
        assertEquals("Array does not have the correct number of rows", numberOfRows, generatedArray.length);
        for (int[] row : generatedArray) {
            assertEquals("Array does not have the correct number of columns", numberOfColumns, row.length);
        }

        // Check if every element is within the specified range
        for (int[] row : generatedArray) {
            for (int value : row) {
                assertTrue("Array contains values outside of the specified range", value >= minValue && value <= maxValue);
            }
        }
    }

    @Test
    public void largest() {
        assertEquals("Largest value in the array is incorrect", 9, sp.largest(new int[]{1, 2, 9, 4, 5}));
        assertEquals("Largest value in a single-element array is incorrect", -1, sp.largest(new int[]{-1}));
        assertEquals("Largest value in an array with negative numbers is incorrect", -2, sp.largest(new int[]{-10, -3, -2, -20}));
    }

    @Test
    public void smallest() {
        assertEquals("Smallest value in the array is incorrect", 1, sp.smallest(new int[]{1, 2, 9, 4, 5}));
        assertEquals("Smallest value in a single-element array is incorrect", -1, sp.smallest(new int[]{-1}));
        assertEquals("Smallest value in an array with negative numbers is incorrect", -20, sp.smallest(new int[]{-10, -3, -2, -20}));
    }

//    @Test
//    public void largestValues() {
//    }
//
//    @Test
//    public void smallestValues() {
//    }
//
//    @Test
//    public void hasSaddlePoint() {
//    }
//
//    @Test
//    public void saddlePointRow() {
//    }
//
//    @Test
//    public void saddlePointColumn() {
//    }

//    private int[] setupArray(int elements){
//
//    }
}