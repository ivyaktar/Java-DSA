// import java.util.Arrays;

public class Edge {
//     int source;
//     int destination;
//     Edge next;

//     // Constructor for Edge
//     public Edge(int source, int destination, Edge next) {
//         this.source = source;
//         this.destination = destination;
//         this.next = next;
//     }
// }

// class AdjacencyListGraph {
//     private Edge[] adjList; // Array to hold adjacency list for each vertex
//     private int numVertices;

//     // Constructor for graph
//     public AdjacencyListGraph(int numVertices) {
//         this.numVertices = numVertices;
//         this.adjList = new Edge[numVertices]; // Initialize with null edges
//     }

//     // Add an edge between two vertices (undirected)
//     public void addEdge(int u, int v) {
//         // Add edge from u to v
//         Edge newEdge = new Edge(u, v, adjList[u]);
//         adjList[u] = newEdge;

//         // Add edge from v to u (for undirected graph)
//         newEdge = new Edge(v, u, adjList[v]);
//         adjList[v] = newEdge;
//     }

//     // Display the graph structure
//     public void displayGraph() {
//         for (int i = 0; i < numVertices; i++) {
//             System.out.print("Vertex " + i + ": ");
//             Edge current = adjList[i];
//             while (current != null) {
//                 System.out.print("(" + current.source + ", " + current.destination + ") → ");
//                 current = current.next;
//             }
//             System.out.println("None");
//         }
//     }

//     /**
//      * Checks if the graph is complete (every vertex is connected to every other vertex)
//      * @return true if the graph is complete, false otherwise
//      */
public boolean isComplete() {
    // Iterate through each vertex in the graph
    for (int i = 0; i < adjList.length; i++) {
        // Create a boolean array to track connections for the current vertex
        boolean[] connected = new boolean[adjList.length];
        
        // Traverse the adjacency list of the current vertex
        Node currentEdge = adjList[i];
        while (currentEdge != null) {
            connected[currentEdge.destination] = true;//0
            currentEdge = currentEdge.next;
        }
        
        // Check connections to all other vertices (except itself)
        for (int j = 0; j < connected.length; j++) {
            if (i != j && !connected[j]) {
                return false; // Missing a required connection
            }
        }
    }
    
    // If we checked all vertices and all connections exist
    return true;
}
}
 class Main {
    public static void main(String[] args) {
        int numVertices = 4;
        AdjacencyListGraph graph = new AdjacencyListGraph(numVertices);

        // Add edges to create a complete graph
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(0, 3);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        // Display the graph
        graph.displayGraph();

        // Check if the graph is complete
        System.out.println("Is the graph complete? " + graph.isComplete()); // Output: true
    }
}