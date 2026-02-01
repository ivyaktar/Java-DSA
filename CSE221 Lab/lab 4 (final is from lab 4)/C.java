/*C. Graph Metamorphosis
time limit per test1 second
memory limit per test256 megabytes
Forbidden Keywords for the Quiz: open, file, creat(, fstream, thread, process, system(, exec(

You are given a directed unweighted graph with N nodes in an adjacency list format. The nodes are numbered from 0 to N-1. Your task is to convert it into an adjacency matrix representation.

Input
The first line contains a integer N (1≤𝑁≤100) — the number of vertices.

The next N lines describe the adjacency list:

The 𝑖-th line starts with an integer 𝑘, indicating the number of nodes adjacent to node 𝑖.
The next 𝑘 space-separated integers represent the nodes adjacent to node 𝑖.
Nodes are numbered from 0 to N-1.
Output
Print an N×N adjacency matrix, where the cell at row i and column j

1 if there is an edge between nodes i and j
0 otherwise.
Examples
inputCopy
5
2 1 2
1 0
1 0
1 4
1 3
outputCopy
0 1 1 0 0 
1 0 0 0 0 
1 0 0 0 0 
0 0 0 0 1 
0 0 0 1 0  */

import java.util.*;

public class C {
    public static void main(String args[]){
        Scanner sc= new Scanner (System.in);
        int n= sc.nextInt();

        int [][]adj= new int[n][n];
        for (int i=0;i<n;i++){
            int k=sc.nextInt();
            for (int j=0;j<k;j++){
                int v=sc.nextInt();
                adj[i][v]= 1;


            }

        }
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                System.out.print(adj[i][j]+" ");

            }
            System.out.println();

        }

    
    }
}
