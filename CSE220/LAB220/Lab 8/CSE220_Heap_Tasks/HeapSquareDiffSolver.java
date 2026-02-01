public class HeapSquareDiffSolver {

    /** 
     * Performs k operations:
     * 1. Remove the largest and smallest element using MaxHeap and MinHeap.
     * 2. Insert the difference of their squares.
     * 3. Return the final sum of the array.
     */
    public static int heapSquareDiff(int[] A, int k) {
        for (int op = 1; op <= k; op++) {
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

            // Compute the square difference
            int squareDiff = (maxVal * maxVal) - (minVal * minVal);

            // Remove one instance of max and min from the array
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

            // Add the square difference back to the array
            A = new int[temp.length + 1];
            for (int i = 0; i < temp.length; i++) {
                A[i] = temp[i];
            }
            A[temp.length] = squareDiff;

            // Print step result
            System.out.println(op + "th: Remove " + maxVal + " and " + minVal +
                    " → (" + maxVal + "^2 - " + minVal + "^2) = " + squareDiff +
                    " → Array becomes " + java.util.Arrays.toString(A));
        }

        // Calculate final sum
        int sum = 0;
        for (int i = 0; i < A.length; i++) {   
            sum += A[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] A1 = {4, 2, 5};
        System.out.println("Final Sum: " + heapSquareDiff(A1, 1));  // Expected: 25

        System.out.println();

        int[] A2 = {7, 1, 6, 3};
        System.out.println("Final Sum: " + heapSquareDiff(A2, 2));  // Expected: 2301

        System.out.println();

        int[] A3 = {8, 5, 2, 9};
        System.out.println("Final Sum: " + heapSquareDiff(A3, 2));  // Expected: 5912
    }
}
