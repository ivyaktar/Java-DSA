/*A. Adjacency Matrix Representation
time limit per test1 second
memory limit per test256 megabytes
Forbidden Keywords for the Quiz: open, file, creat(, fstream, thread, process, system(, exec(

You are given a directed weighted graph with N nodes and M edges. The nodes are numbered from 1 to N. Each edge represents a direct connection between two nodes. There is no self loop or multi edge.

Input
The first line contains two integers N and M (1≤𝑁≤100,0≤𝑀≤𝑁(𝑁−1)2) — the number of vertices and the total number of edges.

The next M lines will contain three integers 𝑢𝑖,𝑣𝑖,𝑤𝑖(1≤𝑢𝑖,𝑣𝑖≤𝑁,1≤𝑤𝑖≤1000) — denoting there is an edge from node 𝑢𝑖 to 𝑣𝑖 with cost 𝑤𝑖.

Output
The output consists of an 𝑁×𝑁 adjacency matrix representing the directed weighted graph. Each row corresponds to a node, and each column represents its directed edges to other nodes. The value at position (𝑖,𝑗) denotes the weight of the edge from node 𝑖 to node 𝑗. If there is no edge, the value is 0.

Examples
inputCopy
6 7
1 5 6
6 3 5
1 3 9
3 4 7
4 6 1
5 6 8
6 1 6
outputCopy
0 0 9 0 6 0 
0 0 0 0 0 0 
0 0 0 7 0 0 
0 0 0 0 0 1 
0 0 0 0 0 8 
6 0 5 0 0 0 
 */

import java.util.*;

public class A {
    public static void main(String args[]){
        Scanner sc=new Scanner (System.in);
        int N= sc.nextInt();
        int e=sc.nextInt();
        int [][] adj= new int[N+1][N+1];
        for (int i=0;i<e;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            adj[u][v]=sc.nextInt();

        }
            for (int i = 1; i < adj.length; i++) {
                for (int j = 1; j < adj[i].length; j++) {
                    System.out.print(adj[i][j] + " ");
                }
                System.out.println();
            }
        
        
        sc.close();

    }
}