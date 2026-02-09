import org.junit.Test;
import static org.junit.Assert.*;
// class that tests Lumoto and Hoare partition
public class partitionTest {

    // Hoare test on already sorted array

    @Test
    public void testHoareSorted() {
        // sorted array
        int[] A = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
        // run Hoare partition and split index
        int q = partitionHoare.partitionHoare(A, 0, A.length - 1);
        // check if everything on left <= everything on right side
        for (int i = 0; i <= q; i++) {
            for (int j = q + 1; j < A.length; j++) {
                assertTrue(A[i] <= A[j]);
            }
        }
    }

    // Hoare test on empty array
    @Test
    public void testHoareEmpty() {
        // empty array
        int[] A = {};
        // to return -1 for invalid or empty case
        assertEquals(-1, partitionHoare.partitionHoare(A, 0, -1));
    }

    // Hoare test on random array
    @Test
    public void testHoareRandom() {
        // random array
        int[] A = {84, 3, 7, 1, 9, 6, 2, 5};
        // run Hoare partition and split index
        int q = partitionHoare.partitionHoare(A, 0, A.length - 1);
        // check if everything on left <= everything on right side
        for (int i = 0; i <= q; i++) {
            for (int j = q + 1; j < A.length; j++) {
                assertTrue(A[i] <= A[j]);
            }
        }
    }

    // Lomuto test on already sorted array
    @Test
    public void testLomutoSorted() {
        // sorted array
        int[] A = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
        // run Lomut partition and get pivot index
        int q = partitionLomuto.partitionLomuto(A, 0, A.length - 1);
        // the pivot value after partition
        int pivot = A[q];
        // everything on the left of pivot should be <= pivot
        for (int i = 0; i < q; i++) {
            assertTrue(A[i] <= pivot);
        }
        // everything on the right of pivot should be > pivot
        for (int i = q + 1; i < A.length; i++) {
            assertTrue(A[i] > pivot);
        }
    }

    // Lomuto test on empty array
    @Test
    public void testLomutoEmpty() {
        // empty array
        int[] A = {};
        // to return -1 for invalid or empty case
        assertEquals(-1, partitionLomuto.partitionLomuto(A, 0, -1));
    }

    // Lomuto test on random array
    @Test
    public void testLomutoRandom() {
        // random input
        int[] A = {84, 3, 7, 1, 9, 6, 2, 5};
        // run Lomut partition and get pivot index
        int q = partitionLomuto.partitionLomuto(A, 0, A.length - 1);
        // pivot val after partition
        int pivot = A[q];
        // everything on the left of pivot should be <= pivot
        for (int i = 0; i < q; i++) {
            assertTrue(A[i] <= pivot);
        }
        // everything on the right of pivot should be > pivot
        for (int i = q + 1; i < A.length; i++) {
            assertTrue(A[i] > pivot);
        }
    }


}