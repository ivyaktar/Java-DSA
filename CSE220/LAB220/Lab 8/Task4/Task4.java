public class Task4 {
    public static int[] Tasks(int[] Arr, int k) {
        MaxHeap heap= new MaxHeap(Arr.length);

        int [] newarr=new int[k];
        for (int i = 0; i < Arr.length; i++) {
            heap.insert(Arr[i]);
        }
        
        for (int i=0;i<k;i++){
            newarr[i]=heap.extractMax();
        }
        return newarr;

    }
    public static void main(String[] args) {
        int[] tasks = {4,10,2,8,6,7};
        int k = 3;
        int[] result = Tasks(tasks, k);
        
        System.out.print(" [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i < result.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}