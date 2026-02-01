public class WGraph {
    private int[][] adjM;

    public WGraph() {
        adjM = new int[7][7];
        initializeMatrix();
    }

    private void initializeMatrix() {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                adjM[i][j] = 0;
            }
        }

        adjM[0][1] = 2;
        adjM[0][2] = 4;
        adjM[0][3] = 5;
        adjM[0][5] = 3;
        adjM[0][6] = 19;

        adjM[1][2] = 6;
        adjM[1][3] = 14;
        adjM[1][0] = 2;
        adjM[1][4] = 7;


        adjM[2][0] = 4;
        adjM[2][1] = 6;
        adjM[2][3] = 8;
        adjM[2][4] = 11;
        adjM[2][5] = 13;
        adjM[2][6] = 16;

        
        adjM[3][2] = 8;
        adjM[3][1] = 14;
        adjM[3][0] = 5;
        adjM[3][4] = 10;
        adjM[3][5] = 9;
        
        adjM[4][5] = 12;
        adjM[4][1] = 7;
        adjM[4][3] = 10;
        adjM[4][2] = 11;
        
        adjM[5][0] = 3;
        adjM[5][2] = 13;
        adjM[5][4] = 12;
        adjM[5][3] = 9;
        adjM[5][6] = 15;
        
        adjM[6][0] = 19;
        adjM[6][2] = 16;
        adjM[6][5] = 15;
    }

    public void printMatrix() {
        System.out.println("Weighted Adjacency Matrix:\n");
        
        System.out.print("    ");
        for (int i = 0; i < 7; i++) {
            char HEAD = (char)('A' + i);
            System.out.print(HEAD);
            System.out.print("   ");
        }
        System.out.println();
        
        for (int i = 0; i < 7; i++) {
            char rowLabel = (char)('A' + i);
            System.out.print(rowLabel + " | ");
            
            for (int j = 0; j < 7; j++) {
                if (adjM[i][j] < 10) {
                    System.out.print(adjM[i][j] + "   ");
                } else {
                    System.out.print(adjM[i][j] + "  ");
                }
            }
            System.out.println();
        }
    }

    public void sumEdges() {
        int max = Integer.MIN_VALUE;
        int maxch = 0;
        
        System.out.println("\nEdge Sums per Vertex:");
        for (int i = 0; i < 7; i++) {
            int current = 0;
            for (int j = 0; j < 7; j++) {
                current += adjM[i][j];
            }
            
            char ch = (char)('A' + i);
            System.out.println("Vertex " + ch + ": " + current);
            
            if (current > max) {
                max = current;
                maxch = i;
            }
        }
        
        System.out.println("\nVertex with maximum sum of edges: " + 
                         (char)('A' + maxch) + " (" + max + ")");
    }

    public static void main(String[] args) {
        WGraph graph = new WGraph();
        graph.printMatrix();
        graph.sumEdges();
    }
}

//b. list
class WeightedGraph {
    static class Node {
        char ch;
        int w;
        Node next;

        public Node(char v, int w) {
            this.ch = v;
            this.w = w;
            this.next = null;
        }
    }

    private Node[] adjList;

    public WeightedGraph() {
        adjList = new Node[7]; // A-G (0-6)
        initialize();
    }

    private void initialize() {
        for (int i = 0; i < 7; i++) {
            adjList[i] = new Node((char)('A' + i), 0); // Head node has weight 0
        }

        // Add edges with weights from the adjacency matrix
        addEdge('A', 'B', 2);
        addEdge('A', 'C', 4);
        addEdge('A', 'D', 5);
        addEdge('A', 'F', 3);
        addEdge('A', 'G', 19);

        addEdge('B', 'A', 2);
        addEdge('B', 'C', 6);
        addEdge('B', 'D', 14);
        addEdge('B', 'E', 7);

        addEdge('C', 'A', 4);
        addEdge('C', 'B', 6);
        addEdge('C', 'D', 8);
        addEdge('C', 'E', 11);
        addEdge('C', 'F', 13);
        addEdge('C', 'G', 16);
        
        addEdge('D', 'A', 5);
        addEdge('D', 'B', 14);
        addEdge('D', 'C', 8);
        addEdge('D', 'E', 10);
        addEdge('D', 'F', 9);
        
        addEdge('E', 'B', 7);
        addEdge('E', 'C', 11);
        addEdge('E', 'D', 10);
        addEdge('E', 'F', 12);
        
        addEdge('F', 'A', 3);
        addEdge('F', 'C', 13);
        addEdge('F', 'D', 9);
        addEdge('F', 'E', 12);
        addEdge('F', 'G', 15);
        
        addEdge('G', 'A', 19);
        addEdge('G', 'C', 16);
        addEdge('G', 'F', 15);
    }

    private void addEdge(char i, char n, int w) {
        int idx = i - 'A';
        
        // Add n to i's adjacency list with weight
        Node newNode = new Node(n, w);
        newNode.next = adjList[idx].next;
        adjList[idx].next = newNode;
    }

    public void print() {
        System.out.println("Weighted Adjacency List:");
        for (int i = 0; i < 7; i++) {
            System.out.print(adjList[i].ch + " -> ");
            Node head = adjList[i].next;
            while (head != null) {
                System.out.print(head.ch + "(" + head.w + ")");
                if (head.next != null) {
                    System.out.print(" -> ");
                }
                head = head.next;
            }
            System.out.println();
        }
    }

    

    public void sumEdges() {
        int maxSum = Integer.MIN_VALUE;
        
        char maxChar = 'A';
        
        System.out.println("\nEdge Sums per Vertex:");
        for (int i = 0; i < 7; i++) {
            int current = 0;
            Node head = adjList[i].next;
            while (head != null) {
                current += head.w;
                head = head.next;
            }
            
            char vertex = (char)('A' + i);
            System.out.println("Vertex " + vertex + ": " + current);
            
            if (current > maxSum) {
                maxSum = current;
                maxChar = vertex;
            }
        }
        
        System.out.println("\nVertex with maximum sum of edges: " + 
                         maxChar + " (" + maxSum + ")");
    }

    public static void main(String[] args) {
        WeightedGraph graph = new WeightedGraph();
        graph.print();
        graph.sumEdges();
    }
}