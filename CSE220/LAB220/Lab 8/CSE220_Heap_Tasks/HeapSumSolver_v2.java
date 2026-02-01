public class HeapSumSolver_v2 {
    public static int heapSum(int[] A, int k) {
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

            int diff = maxVal - minVal;

            // Remove one instance of max and min from A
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

            // Add diff back to array
            A = new int[temp.length + 1];
            for (int i = 0; i < temp.length; i++) {
                A[i] = temp[i];
            }
            A[temp.length] = diff;

            // Print for explanation (optional)
            System.out.println(op + "th operation → Remove " + maxVal + ", " + minVal + 
                " → Insert diff = " + diff + " → Array becomes " + java.util.Arrays.toString(A));
        }

        // Calculate final sum
        int sum = 0;
        for (int i = 0; i < A.length; i++) {   
            sum += A[i];
        }
        return sum;
    }


        /** Main method to run the heapSum logic on a sample array. */
    public static void main(String[] args) {
        int[] A = {3, 2, 1, 5, 4};  // Initial input array
        int finalSum =heapSum(A, 3);              // Run heapSum process for k = 2 iterations
        System.out.println("Final sum = " + finalSum);  // Expected: 9
    }
}
