public class GraphM {
    private int[][] adjM;

    public GraphM() {
        adjM = new int[7][7];
        
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                adjM[i][j] = 0;
            }
        }

        adjM[0][1] = 1;
        adjM[0][2] = 1;
        adjM[0][3] = 1;
        adjM[0][5] = 1;
        adjM[0][6] = 1;

        adjM[1][2] = 1;
        adjM[1][3] = 1;
        adjM[1][0] = 1;
        adjM[1][4] = 1;

        adjM[2][0] = 1;
        adjM[2][1] = 1;
        adjM[2][3] = 1;
        adjM[2][4] = 1;
        adjM[2][5] = 1;
        adjM[2][6] = 1;
        
        adjM[3][2] = 1;
        adjM[3][1] = 1;
        adjM[3][0] = 1;
        adjM[3][4] = 1;
        adjM[3][5] = 1;
        
        adjM[4][5] = 1;
        adjM[4][1] = 1;
        adjM[4][3] = 1;
        adjM[4][2] = 1;
        
        adjM[5][0] = 1;
        adjM[5][2] = 1;
        adjM[5][4] = 1;
        adjM[5][3] = 1;
        adjM[5][6] = 1;
        
        adjM[6][0] = 1;
        adjM[6][2] = 1;
        adjM[6][5] = 1;
    }

    public void printMatrix() {
        System.out.println("Adjacency Matrix:");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print(adjM[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void maxDegree() {
        int max = Integer.MIN_VALUE;
        int v = 0;

        for (int i = 0; i < 7; i++) {
            int count = 0;
            for (int j = 0; j < 7; j++) {
                if (adjM[i][j] == 1) {
                    count++;
                }
            }
            if (count > max) {
                max = count;
                v = i;
            }
        }
        System.out.println("Maximum degree: " + max + " of vertex: " + (char)(v + 'A'));
    }

    public static void main(String[] args) {
        GraphM graph = new GraphM();
        graph.printMatrix();
        graph.maxDegree();
    }
}

//list
class Graph {
    static class Node {
        char ch;
        Node next;

        public Node(char v) {
            this.ch = v;
            this.next = null;
        }
    }

    private Node[] adjList;

    public Graph() {
        adjList = new Node[7]; // A-G (0-6)
        initialize();
    }

    private void initialize() {
        for (int i = 0; i < 7; i++) {
            adjList[i] = new Node((char)('A' + i));
        }

        addEdge('A', 'B');
        addEdge('A', 'C');
        addEdge('A', 'D');
        addEdge('A', 'F');
        addEdge('A', 'G');

        addEdge('B', 'A');
        addEdge('B', 'C');
        addEdge('B', 'D');
        addEdge('B', 'E');

        addEdge('C', 'A');
        addEdge('C', 'B');
        addEdge('C', 'D');
        addEdge('C', 'E');
        addEdge('C', 'F');
        addEdge('C', 'G');
        
        addEdge('D', 'A');
        addEdge('D', 'B');
        addEdge('D', 'C');
        addEdge('D', 'E');
        addEdge('D', 'F');
        
        addEdge('E', 'B');
        addEdge('E', 'C');
        addEdge('E', 'D');
        addEdge('E', 'F');
        
        addEdge('F', 'A');
        addEdge('F', 'C');
        addEdge('F', 'D');
        addEdge('F', 'E');
        addEdge('F', 'G');
        
        addEdge('G', 'A');
        addEdge('G', 'C');
        addEdge('G', 'F');
    }

    private void addEdge(char i, char n) {
        int idx = i - 'A';
        Node newNode = new Node(n);
        newNode.next = adjList[idx].next;
        adjList[idx].next = newNode;
    }

    public void print() {
        System.out.println("Adjacency List:");
        for (int i = 0; i < 7; i++) {
            System.out.print(adjList[i].ch + " -> ");
            Node temp = adjList[i].next;
            while (temp != null) {
                System.out.print(temp.ch);
                if (temp.next != null) {
                    System.out.print(" -> ");
                }
                temp = temp.next;
            }
            System.out.println();
        }
    }




    ///########
    public void maxDegree() {
        int max = 0;
        char maxchar = 'A';

        for (int i = 0; i < 7; i++) {
            int count = 0;
            Node temp = adjList[i].next;
            while (temp != null) {
                count++;
                temp = temp.next;
            }
            if (count > max) {
                max = count;
                maxchar = (char)('A' + i);
            }
        }
        System.out.println("Vertex " + maxchar + ", maximum degree: " + max);
    }

    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.print();
        graph.maxDegree();
    }
}