public class Task3 {
    public static int[] scheduleTasks(int[] tasks, int m) {
        if (m <= 0) return new int[0];
        
        MinHeap heap = new MinHeap(m);
        
        for (int i = 0; i < m; i++) {
            heap.insert(0);
        }
        
        for (int i=0;i< tasks.length;) {
            int small = heap.extractMin();
            small += tasks[i];
            heap.insert(small);
        }
        int[] result = new int[m];
        for (int i = 0; i < m; i++) {
            result[i] = heap.extractMin();
        }
        
        return result;
    }

    public static void main(String[] args) {
        int[] tasks = {2, 4, 7, 1, 6};
        int m = 4;
        int[] load = scheduleTasks(tasks, m);
        
        System.out.print(" [");
        for (int i = 0; i < load.length; i++) {
            System.out.print(load[i]);
            if (i < load.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
