public class CPUScheduler {

    /** Schedules the top k highest-priority tasks using a max heap. */
    public static void cpuScheduler(int[] tasks, int k) {
        // Create a MaxHeap with enough capacity
        MaxHeap maxHeap = new MaxHeap(tasks.length);

        // Insert all tasks into the max heap
        for (int i = 0; i < tasks.length; i++) {
            maxHeap.insert(tasks[i]);
        }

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
