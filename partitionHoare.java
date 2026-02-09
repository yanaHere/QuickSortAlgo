public class partitionHoare {

    //Hoare partition method. Partitions array A between p and r
    public static int partitionHoare(int[] A, int p, int r) {
        // case for empty or null array
        if (A == null || A.length == 0)
            return -1;
        // pivot value x, left pointer i, right pointer j
        int x = A[p];
        int i = p - 1;
        int j = r + 1;

        while (true) {
            // moves j left until element <= pivot
            do {j--;} while (A[j] > x);
            // moves i right until element >= pivot
            do {i++;} while (A[i] < x);
            // if pointers haven't crossed, swap
            if (i < j) {
                swap(A, i, j);
            // if crossed, return part. index
            } else {
                return j;
            }
        }

    }
    // method to swap two elements when needed
    public static void swap(int[] A, int i, int j) {
        // temporary variable for swap
        int temp = A[i];
        //moves A[j] into A[i]
        A[i] = A[j];
        // puts temp into A[j]
        A[j] = temp;
    }
}
