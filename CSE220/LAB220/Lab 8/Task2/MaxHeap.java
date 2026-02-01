public class MaxHeap {
    private int[] heapArr;
    private int count;
    private final int cap;

    public MaxHeap(int cap) {
        this.cap = cap;
        this.heapArr = new int[cap + 1]; 
        this.count = 0;
    }

    // Add new value to the heap
    public void insert(int key) {
        if (cap <= count) {
            System.out.println("Heap is full");
            return;
        }
        
        count++;
        heapArr[count] = key;
        swim(count);
    }

    private void swim(int i) {
        int parent=i/2;
        while (i > 1 && heapArr[i] > heapArr[parent]) {  // Changed to >
            int temp = heapArr[parent];
            heapArr[parent] = heapArr[i];
            heapArr[i] = temp;
            i = i/2;
        }
    }

    public int extractMax() { 
        if (count == 0 || count >=cap) {
            System.out.println("Heap is empty");
            return -1; 
        }
        
        int max = heapArr[1];
        heapArr[1] = heapArr[count];
        count--;
        sink(1);
        return max;
    }

    private void sink(int i) {
        int ch=2*i;
        while (ch <= count) {
            int child = 2*i;
            int parent=heapArr[i];
            if (child < count ){

                if(heapArr[child] < heapArr[child+1]) { 
                child++;
            } 
            }
            if (parent >= heapArr[child]) {  
                break;
            }
            else{
                int temp=parent;
                parent=heapArr[child];
                heapArr[child]=temp;

            }
            i = child;
        }
    }

    // Sort the heap array using heapsort (in descending order)
    public void sort() {
        int savedc = count;
        
        for (int i = count/2; i >= 1; i--) {
            sink(i);
        }
        
        while (count > 1) {
            int tem=heapArr[1];
            heapArr[1]=heapArr[count];
            heapArr[count]=tem;
            
            count--;
            sink(1);
        }
        
        count = savedc;
    }

   
    public static void main(String[] args) {
        MaxHeap heap = new MaxHeap(10);
        
        heap.insert(15);
        heap.insert(33);
        heap.insert(28);
        heap.insert(11);
        heap.insert(19);
        heap.insert(14);

        System.out.println("Extracted max: " + heap.extractMax());
        heap.insert(40);
        heap.sort();

   
}
}