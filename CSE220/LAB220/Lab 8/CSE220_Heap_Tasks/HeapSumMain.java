public class HeapSumMain {

    /** Removes the first occurrence of a value from the array. */
    public static int[] removeElement(int[] A, int val) {
        int n = A.length;
        int[] temp = new int[n - 1];
        int idx = 0;
        boolean removed = false;

        // Loop through the array and copy all elements except the first match of val
        for (int i = 0; i < n; i++) {
            if (!removed && A[i] == val) {
                removed = true;
                continue;
            }
            temp[idx++] = A[i];
        }

        return temp;
    }

    /** Performs k rounds of max/min extraction from heaps and inserts the difference into the array. */
    public static void heapSum(int[] A, int k) {
        for (int iter = 0; iter < k; iter++) {
            // Step 1: Build a max-heap from array A
            MaxHeap maxHeap = new MaxHeap(A.length);
            for (int i = 0; i < A.length; i++) {
                maxHeap.insert(A[i]);
            }

            // Step 2: Extract max value and remove it from array
            int maxVal = maxHeap.extractMax();
            System.out.println("Extracted max value: " + maxVal);
            A = removeElement(A, maxVal);

            // Step 3: Build a min-heap from the updated array
            MinHeap minHeap = new MinHeap(A.length);
            for (int i = 0; i < A.length; i++) {
                minHeap.insert(A[i]);
            }

            // Step 4: Extract min value and remove it from array
            int minVal = minHeap.extractMin();
            System.out.println("Extracted min value: " + minVal);
            A = removeElement(A, minVal);

            // Step 5: Insert the difference (max - min) into the array
            int diff = maxVal - minVal;
            int[] newA = new int[A.length + 1];
            for (int i = 0; i < A.length; i++) {
                newA[i] = A[i];
            }
            newA[A.length] = diff;  // Append the difference
            A = newA;

            // Step 6: Print updated array state
            System.out.println("Inserted difference: " + diff);
            System.out.print("Updated array: ");
            for (int i = 0; i < A.length; i++) {
                System.out.print(A[i] + " ");
            }
            System.out.println("\n------------------------");
        }

        // Step 7: Compute and print the final sum
        int sum = 0;
        for (int i = 0; i < A.length; i++) {
            sum += A[i];
        }

        System.out.println("Final sum: " + sum);
    }

    /** Main method to run the heapSum logic on a sample array. */
    public static void main(String[] args) {
        int[] A = {3, 2, 1, 5, 4};  // Initial input array
        heapSum(A, 2);              // Run heapSum process for k = 2 iterations
    }
}
