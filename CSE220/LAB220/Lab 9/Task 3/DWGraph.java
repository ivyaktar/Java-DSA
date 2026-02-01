
//matrix
public class DWGraph {
    private int[][] MAT;
    private int len;

    public DWGraph() {
        len = 7; 
        MAT = new int[len][len];
        initializeMatrix();
    }

    private void initializeMatrix() {
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                MAT[i][j] = 0;
            }
        }

        MAT[0][1] = 2;  
        MAT[0][2] = 4;
        MAT[0][3] = 5;
        MAT[0][5] = 3;  
        MAT[0][6] = 19; 

        MAT[1][2] = 6;  
        MAT[1][3] = 14; 
        MAT[1][4] = 7;

        MAT[2][3] = 8;
        MAT[2][4] = 11;
        MAT[2][5] = 13;
        MAT[2][6] = 16;
        
        MAT[3][4] = 10; 
        MAT[3][5] = 9;
        
        MAT[4][5] = 12; 
        
        MAT[5][6] = 15; 
    }

    public void printMatrix() {
        System.out.println("Directed Weighted Adjacency Matrix:");
        System.out.print("   ");
        for (int i = 0; i < len; i++) {
            System.out.print(" " + (char)('A' + i) + " ");
        }
        System.out.println();
        
        for (int i = 0; i < len; i++) {
            System.out.print((char)('A' + i) + ": ");
            for (int j = 0; j < len; j++) {
                System.out.print(String.format("%2d ", MAT[i][j]));
            }
            System.out.println();
        }
    }

    public void Degree() {
        int maxd = -1;
        char maxV= 'A';
        
        for (int i = 0; i < len; i++) {
            int curr = 0;
            for (int j = 0; j < len; j++) {
                if (MAT[i][j] != 0) {
                    curr++;
                }
            }
            if (curr > maxd) {
                maxd = curr;
                maxV = (char)('A' + i);
            }
        }
        System.out.println("Vertex with maximum out-degree: " + maxV + " (" + maxd + ")");
    }

    public void sum() {
        int wsum = -1;
        char maxV = 'A';
        
        for (int i = 0; i < len; i++) {
            int current= 0;
            for (int j = 0; j < len; j++) {
                current += MAT[i][j];
            }
            if (current > wsum) {
                wsum = current;
                maxV = (char)('A' + i);
            }
        }
        System.out.println("Vertex with maximum outgoing weight sum: " + maxV + " (" + wsum + ")");
    }

    public static void main(String[] args) {
        DWGraph graph = new DWGraph();
        graph.printMatrix();
        System.out.println();
        
        graph.Degree();
        graph.sum();
    }
}

//list

class DWGraphlist {
    static class Node {
        char ch;
        int weight;
        Node next;

        public Node(char v, int w) {
            this.ch = v;
            this.weight = w;
            this.next = null;
        }
    }

    private Node[] adjList;

    public DWGraphlist() {
        adjList = new Node[7]; // A-G (0-6)
        initialize();
    }

    private void initialize() {
        for (int i = 0; i < 7; i++) {
            adjList[i] = new Node((char)('A' + i), 0);
        }

        addEdge('A', 'B', 2);
        addEdge('A', 'C', 4);
        addEdge('A', 'D', 5);
        addEdge('A', 'F', 3);
        addEdge('A', 'G', 19);

        addEdge('B', 'C', 6);
        addEdge('B', 'D', 14);
        addEdge('B', 'E', 7);

        addEdge('C', 'D', 8);
        addEdge('C', 'E', 11);
        addEdge('C', 'F', 13);
        addEdge('C', 'G', 16);
        
        addEdge('D', 'E', 10);
        addEdge('D', 'F', 9);
        
        addEdge('E', 'F', 12);
        
        addEdge('F', 'G', 15);
    }

    private void addEdge(char s, char d, int w) {
        int idx = s - 'A';
        Node newNode = new Node(d, w);
        newNode.next = adjList[idx].next;
        adjList[idx].next = newNode;
    }

    public void maxD() {
        int maxD = -1;
        char maxV = 'A';
        for (int i = 0; i < adjList.length; i++) {
            int current = 0;
            Node head = adjList[i].next;
            while (head != null) {
                current++;
                head = head.next;
            }
            if (current > maxD) {
                maxD = current;  // Fixed this line - was previously maxD = maxD
                maxV = (char)('A' + i);
            }
        }
        System.out.println("Vertex with maximum out-degree: " + maxV + " " + maxD);
    }

    public void maxSum() {
        int maxsum = -1;
        char maxV = 'A';
        for (int i = 0; i < adjList.length; i++) {
            int currentSum = 0;
            Node temp = adjList[i].next;
            while (temp != null) {
                currentSum += temp.weight;
                temp = temp.next;
            }
            if (currentSum > maxsum) {
                maxsum = currentSum;
                maxV = (char)('A' + i);
            }
        }
        System.out.println("Vertex with maximum outgoing weight sum: " + maxsum + " " + maxV); 
    }

    public static void main(String[] args) {
        DWGraphlist graph = new DWGraphlist();
        
        graph.maxD();  
        graph.maxSum();
    }
}