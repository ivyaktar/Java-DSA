public class Dwgraph {

    static class Node {
        char ch;
        int weight;
        Node next;

        public Node(char v, int weight) {
            this.ch = v;
            this.weight = weight;
            this.next = null;
        }
    }

    private Node[] adjList;

    public Dwgraph() {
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
//Adjacent Matrix
    public int[][] getdmat() {
        int[][] matrix = new int[7][7];
        
        for (int i = 0; i < adjList.length; i++) {
            Node current = adjList[i].next;
            while (current != null) {
                int j = current.ch - 'A';
                matrix[i][j] = current.weight;
                current = current.next;
            }
        }
        
        return matrix;
    }

    public int[][] converToundmat() {
        int[][] matrix = getdmat();
        
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (matrix[i][j] != 0) {
                    matrix[j][i] = matrix[i][j];
                }
            }
        }
        
        return matrix;
    }
// adjacent lisy
    public Dwgraph convert0adj() {
        Dwgraph unDgraph = new Dwgraph();
        
        for (int i = 0; i < 7; i++) {
            unDgraph.adjList[i].next = null;
        }
        
        for (int i = 0; i < adjList.length; i++) {
            Node current = adjList[i].next;
            while (current != null) {
                char source = (char)('A' + i);
                char dest = current.ch;
                int weight = current.weight;
                
                unDgraph.addEdge(source, dest, weight);
                unDgraph.addEdge(dest, source, weight);
                
                current = current.next;
            }
        }
        
        return unDgraph;
    }

   

    public void printMat(int[][] matrix) {
        System.out.println("  A  B  C  D  E  F  G");
        for (int i = 0; i < 7; i++) {
            System.out.print((char)('A' + i) + " ");
            for (int j = 0; j < 7; j++) {
                System.out.printf("%2d ", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public void printAdjList() {
        for (int i = 0; i < 7; i++) {
            System.out.print((char)('A' + i) + " -> ");
            Node current = adjList[i].next;
            while (current != null) {
                System.out.print(current.ch + "(" + current.weight + ") ");
                current = current.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Dwgraph directGraph = new Dwgraph();
        
        System.out.println("Original Directed Graph ):");
        directGraph.printAdjList();
        int[][] undirectedMatrix = directGraph.converToundmat();
        directGraph.printMat(undirectedMatrix);

        Dwgraph undirGraph = directGraph.convert0adj();
        undirGraph.printAdjList();
        
       
    }
}