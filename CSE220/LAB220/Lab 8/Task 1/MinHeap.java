public class MinHeap {
    private int count;   

    private int[] arrh; 
    private int cap;

    public MinHeap(int cap) {
        this.cap = cap;
        this.arrh = new int[cap + 1];
        this.count = 0;
    }

   
    private void swim(int m) { 
        int parent=arrh[m / 2];
        while (m > 1 && arrh[m] < parent) {
            int t = arrh[m];
            arrh[m] = parent;
            parent = t;
            m= m/2;
        }
    }
    public void insert(int x) { 
        if (count >= cap) {
            System.out.println("Full");
            return;
        }
        count++;
        arrh[count]=x;
        swim (count);
    }
    private void sink(int i) {
        int child =i*2;
        while (child <= count ) {
            int ch = 2 * i;
            int leftch = 2 * i+1;

            if (ch < count && arrh[ch] > arrh[leftch]) ch++;
            if (arrh[i] <= arrh[ch]) break;
            int swp = arrh[i];
            arrh[i] = arrh[ch];
            arrh[ch] = swp;
            i = ch;
        }
    }


    public int extractMin() { 
        if (count == 0) {
            System.out.println("Empty");
            return 0;
        }
        int min = arrh[1];
        arrh[1] = arrh[count];
        count--;
        sink(1);
        return min;
    }

   
    public void sort() { // sort
        int cap = count;
        for (int i = count / 2; i >= 1; i--) {sink(i);}
        while (count > 1) {
            int swp = arrh[1];
            arrh[1] = arrh[count];
            arrh[count] = swp;
            count--;
            sink(1);
        }
        count = cap;
    }

    public static void main(String[] args) {
        MinHeap heap = new MinHeap(10);
        
        heap.insert(9);
        heap.insert(-1);
        heap.insert(8);
        heap.insert(5);
        heap.insert(7);
        heap.insert(2);
                
        System.out.println("Extracted min: " + heap.extractMin());
        
        heap.insert(2);
        
        heap.sort();
    }
}
