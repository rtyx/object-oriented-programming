package saddlePoints;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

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

    @Test
    public void largestValues() {
        int[][] array = {
                {1, 2, 3, 10},
                {4, 5, 6, 11},
                {7, 8, 9, 12}
        };
        int[] expectedLargestValues = {7, 8, 9, 12};
        assertArrayEquals("Largest values in each column are incorrect", expectedLargestValues, sp.largestValues(array));

        int[][] array2 = {
                {10, -2, 3},
                {4, 15, -6},
                {7, 8, 9},
                {1, 12, 5}
        };
        int[] expectedLargestValues2 = {10, 15, 9};
        assertArrayEquals("Largest values in each column of a rectangular array are incorrect", expectedLargestValues2, sp.largestValues(array2));
    }

    @Test
    public void smallestValues() {
        int[][] array = {
                {1, 2, 3, 10},
                {4, 5, 6, 11},
                {7, 8, 9, 12}
        };
        int[] expectedSmallestValues = {1, 4, 7};
        assertArrayEquals("Smallest values in each row are incorrect", expectedSmallestValues, sp.smallestValues(array));

        int[][] array2 = {
                {10, -2, 3},
                {4, 15, -6},
                {7, 8, 9},
                {1, 12, 5}
        };
        int[] expectedSmallestValues2 = {-2, -6, 7, 1};
        assertArrayEquals("Smallest values in each row of a rectangular array are incorrect", expectedSmallestValues2, sp.smallestValues(array2));
    }

    @Test
    public void hasSaddlePoint() {
        // Test case 1: Matrix with a saddle point
        int[][] matrixWithSaddlePoint = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 5, 9}
        };
        assertTrue("Expected to find a saddle point", sp.hasSaddlePoint(matrixWithSaddlePoint));

        // Test case 2: Matrix without a saddle point
        int[][] matrixWithoutSaddlePoint = {
                {1, -2, 3},
                {-6, 5, -4},
                {7, -8, 9}
        };
        assertFalse("Expected not to find a saddle point", sp.hasSaddlePoint(matrixWithoutSaddlePoint));

        // Test case 3: Matrix where every element is the same
        int[][] uniformMatrix = {
                {2, 2, 2},
                {2, 2, 2},
                {2, 2, 2}
        };
        assertTrue("Expected to find a saddle point in a uniform matrix", sp.hasSaddlePoint(uniformMatrix));
    }

    @Test
    public void saddlePointRow() {
        // Test case 1: Matrix with a saddle point
        int[][] matrixWithSaddlePoint = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 5, 9}
        };
        assertEquals("Saddle point row index is incorrect", 2, sp.saddlePointRow(matrixWithSaddlePoint));

        // Test case 2: Matrix without a saddle point
        int[][] matrixWithoutSaddlePoint = {
                {1, -2, 3},
                {-6, 5, -4},
                {7, -8, 9}
        };
        assertEquals("Saddle point row index is incorrect", -1, sp.saddlePointRow(matrixWithoutSaddlePoint));

        // Test case 3: Matrix where every element is the same
        int[][] uniformMatrix = {
                {2, 2, 2},
                {2, 2, 2},
                {2, 2, 2}
        };
        assertEquals("Saddle point row index is incorrect", 0, sp.saddlePointRow(uniformMatrix));
    }

    @Test
    public void saddlePointColumn() {
        // Test case 1: Matrix with a saddle point
        int[][] matrixWithSaddlePoint = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 5, 9}
        };
        assertEquals("Saddle point column index is incorrect", 1, sp.saddlePointColumn(matrixWithSaddlePoint));

        // Test case 2: Matrix without a saddle point
        int[][] matrixWithoutSaddlePoint = {
                {1, -2, 3},
                {-6, 5, -4},
                {7, -8, 9}
        };
        assertEquals("Saddle point column index is incorrect", -1, sp.saddlePointColumn(matrixWithoutSaddlePoint));

        // Test case 3: Matrix where every element is the same
        int[][] uniformMatrix = {
                {2, 2, 2},
                {2, 2, 2},
                {2, 2, 2}
        };
        assertEquals("Saddle point column index is incorrect", 0, sp.saddlePointColumn(uniformMatrix));
    }

    @Test(expected = IllegalArgumentException.class)
    public void createRandomArrayWithZeroRows() {
        sp.createRandomArray(0, 5, 1, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void createRandomArrayWithZeroColumns() {
        sp.createRandomArray(3, 0, 1, 10);
    }

    @Test
    public void largestValuesWithSingleRowArray() {
        int[][] array = {{1, 2, 3}};
        int[] expected = {1, 2, 3};
        assertArrayEquals("Largest values in a single-row array are incorrect", expected, sp.largestValues(array));
    }

    @Test
    public void smallestValuesWithSingleColumnArray() {
        int[][] array = {{1}, {2}, {3}};
        int[] expected = {1, 2, 3};
        assertArrayEquals("Smallest values in a single-column array are incorrect", expected, sp.smallestValues(array));
    }

    @Test
    public void largestWithDuplicates() {
        assertEquals(5, sp.largest(new int[]{1, 5, 3, 5, 2}));
    }

    @Test
    public void smallestWithDuplicates() {
        assertEquals(1, sp.smallest(new int[]{5, 1, 3, 1, 2}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void createRandomArrayWithInvalidRange() {
        sp.createRandomArray(3, 4, 10, 1);
    }

}