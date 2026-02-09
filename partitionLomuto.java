public class partitionLomuto {

    // Lomuto partition method. Partitions array A between p and r
    public static int partitionLomuto(int[] A, int p, int r) {
        // case for empty or null array
        if (A == null || A.length == 0)
            return -1;
        // pivot value (last element)
        int x = A[r];
        // index of smaller element (tracks "<= pivot")
        int i = p - 1;

        for (int j = p; j <= r - 1; j++) {
            // if current element belongs on the left side
            if (A[j] <= x) {
                // then expand left side
                i++;
                // then swap it into left side
                swap(A, i, j);

            }
        }
        // put pivot right after the left side
        swap(A, i + 1, r);
        // return pivots final position
        return i + 1;

    }
    // method to swap two elements when needed
    public static void swap(int[] A, int i, int j) {

        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
}