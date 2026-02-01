public class CPUScheduler2 {

    /** Schedules the top k highest-priority tasks using a max heap. */
    public static void cpuScheduler(int[] tasks, int k) {
        // Create MaxHeap with enough capacity
        MaxHeap maxHeap = new MaxHeap(tasks.length);

        // Copy tasks into maxHeap.heap starting from index 1 (1-based indexing)
        for (int i = 0; i < tasks.length; i++) {
            maxHeap.heap[i + 1] = tasks[i];
        }

        // Set the size of the heap
        maxHeap.size = tasks.length;

        // Build the max heap from the array
        maxHeap.buildMaxHeap();

        // Extract and print the top k tasks
        for (int i = 1; i <= k; i++) {
            int topPriority = maxHeap.extractMax();
            System.out.println("Task " + i + " - Priority " + topPriority);
        }
    }

    /** Example usage. */
    public static void main(String[] args) {
        int[] tasks = {45, 70, 85, 60, 90, 75};
        int k = 3;
        cpuScheduler(tasks, k);
    }
}
