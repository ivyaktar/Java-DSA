public class HeapAverageSolver {

    /** Performs k operations: remove max and min, insert their average (int division). */
    public static int heapAvg(int[] A, int k) {
        for (int op = 1; op <= k; op++) {
            // Initialize max and min heaps with current array size
            MaxHeap maxHeap = new MaxHeap(A.length);
            MinHeap minHeap = new MinHeap(A.length);

            // Insert all array elements into both heaps
            for (int i = 0; i < A.length; i++) {
                maxHeap.insert(A[i]);
                minHeap.insert(A[i]);
            }

            // Remove max and min
            int maxVal = maxHeap.extractMax();
            int minVal = minHeap.extractMin();

            // Compute average (integer division)
            int avg = (maxVal + minVal) / 2;

            // Create a new array excluding one instance of max and min
            int[] temp = new int[A.length - 2];
            int idx = 0;
            boolean removedMax = false, removedMin = false;

            for (int i = 0; i < A.length; i++) {
                if (!removedMax && A[i] == maxVal) {
                    removedMax = true;
                    continue;
                }
                if (!removedMin && A[i] == minVal) {
                    removedMin = true;
                    continue;
                }
                temp[idx++] = A[i];
            }

            // Create new array with average added
            A = new int[temp.length + 1];
            for (int i = 0; i < temp.length; i++) {
                A[i] = temp[i];
            }
            A[temp.length] = avg;

            // Print operation state
            System.out.println(op + "th: Remove " + maxVal + " and " + minVal +
                    " → Average = " + avg + " → Array becomes " + java.util.Arrays.toString(A));
        }

        // Calculate final sum
        int sum = 0;
        for (int i = 0; i < A.length; i++) {   
            sum += A[i];
        }

        return sum;
    }

    /** Test the heapAvg method. */
    public static void main(String[] args) {
        int[] A1 = {5, 3, 8, 1};
        System.out.println("Final sum: " + heapAvg(A1, 1)); // Output: 12

        System.out.println();

        int[] A2 = {10, 6, 14, 2};
        System.out.println("Final sum: " + heapAvg(A2, 2)); // Output: 16
    }
}
