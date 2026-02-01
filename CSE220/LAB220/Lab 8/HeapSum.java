public class HeapSum {
    public static int heapSum(int[] A, int k) {
        
        
        // Create a copy of the original array
        int[] newArr = new int[A.length];
        for (int i = 0; i < A.length; i++) {
            newArr[i] = A[i];
        }

        for (int op = 0; op < k; op++) {
            MaxHeap maxh = new MaxHeap();
            MinHeap minh = new MinHeap();            
            
            // Reset min heap
        for (int i = 0; i < newArr.length; i++) {
            maxh.maxHeapInsert(newArr[i]);

            minh.minHeapInsert(newArr[i]);
                }
            
            int max=maxh.deleteMax();
            int min = minh.deleteMin();

            // Create temp array to store remaining elements
            int[] temp = new int[newArr.length - 2]; // -2 for max/min, +1 for diff
            int index = 0;
            boolean maxRemoved = false;
            boolean minRemoved = false;

            // Remove first occurrences of max and min
            for (int i = 0; i < newArr.length; i++) {
                if (!maxRemoved && newArr[i] == max) {
                    maxRemoved = true;
                } else if (!minRemoved && newArr[i] == min) {
                    minRemoved = true;
                } else {
                    temp[index++] = newArr[i];
                }
            }

            // Create final array with the difference added
            newArr = new int[temp.length + 1];
            System.arraycopy(temp, 0, newArr, 0, temp.length);
            newArr[newArr.length - 1] = max - min;
        }

        // Calculate final sum
        int sum = 0;
        for (int i = 0; i < newArr.length; i++) {
            sum += newArr[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] A = {3, 2, 1, 5, 4};
        System.out.println("Final sum = " + heapSum(A, 3));
    }
}

class MaxHeap {
    public void maxHeapInsert(int val) { /* implementation not shown */ }
    public int deleteMax() { /* implementation not shown */ return 0; }
}

class MinHeap {
    public void minHeapInsert(int val) { /* implementation not shown */ }
    public int deleteMin() { /* implementation not shown */ return 0; }
}


// You are given an array A of size N. You can perform an operation in which you will remove the
// largest and the smallest elements from the array and add their difference back into the array.
// You are given an integer k that will define the number of times you have to perform the
// operation. Write a method heapSum() that takes an array, an integer k as parameters, performs
// k operations on the array, and returns the sum of the array elements after the operations.
// You are given MaxHeap and MinHeap classes. The methods in the MaxHeap class are -
// MaxInsert(), MaxDelete() and the methods in the MinHeap class are - MinInsert(), MinDelete().
// The constructor of both classes does not take any parameters. The method works according to
// their names and no need to implement any of the methods.
// YOU MUST USE THE GIVEN HEAP DATA STRUCTURES TO SOLVE THIS PROBLEM.
// Hint: No need to modify the given array. Remember that the underlying data structure of
// a heap is an array.
// Python Notation:
// def heapSum(A, k):
// # To Do
// Sample Input Sample Output Explanation
// heapSum(A, k)
// A=[3, 2, 1, 5, 4,]
// k = 2

// 9 After 1st operation, the array will become, A =

// [3,2,4,4].
// After the 2nd operation, the array will become, A =
// [3,2,4].
// sum of elements = 9.
// Here the shown value of A is just to explain the
// output and does not mean the state of the given
// array after each operation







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
