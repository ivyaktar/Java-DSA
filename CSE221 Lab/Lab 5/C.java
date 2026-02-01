/*
You are given an undirected unweighted graph with 𝑁 nodes and 𝑀 edges. The nodes are numbered from 1 to 𝑁. The graph contains no self-loops or multiple edges.

There is a source and a destination. Your task is to find the shortest distance from the source node to destination node and print the path taken. If multiple shortest paths exist, print the one that is lexicographically smallest.

A path 𝑃1=[𝑎1,𝑎2,…𝑎𝑛] is lexicographically smaller than a path 𝑃2=[𝑏1,𝑏2,…𝑏𝑚] if at the first position where they differ, 𝑎𝑖<𝑏𝑖. For example, [1,4,3] is smaller than [1,5,7,1].

If no path exists, print −1.

Input
The first line contains four integers 𝑁,𝑀,𝑆,𝐷 (1≤𝑁≤2×105,0≤𝑀≤3×105,1≤𝑆,𝐷≤𝑁) — the number of vertices, total number of edges, source and destination.

The second line contains 𝑀 integers 𝑢1,𝑢2,𝑢3…𝑢𝑚 (1≤𝑢𝑖≤𝑁) — where the i-th integer represents the node that is one endpoint of the i-th edge.

The third line contains 𝑀 integers 𝑣1,𝑣2,𝑣3…𝑣𝑚 (1≤𝑣𝑖≤𝑁) — where the i-th integer represents the node that is other endpoint of the i-th edge.

The i-th edge of this graph is between the i-th node in the second line and the i-th node in the third line.

Output
If a path exists, print the length of the shortest path (number of edges) on the first line.
On the second line, print the lexicographically smallest shortest path from source to destination.
If no path exists, print -1.
Examples
inputCopy
5 10 5 3
2 1 5 3 1 4 2 4 1 4
5 5 4 5 2 2 3 1 3 3
outputCopy
1
5 3
inputCopy
5 4 2 5
5 1 2 4
1 3 3 2
outputCopy
3
2 3 1 5
inputCopy
8 7 3 2
7 7 3 2 2 8 5
2 6 7 4 1 4 1
outputCopy
2
3 7 2
inputCopy
6 6 6 5
1 2 1 5 5 3
5 1 4 2 4 2
outputCopy
-1
inputCopy
1 0 1 1


outputCopy
0
1 */

import java.io.*;
import java.util.*;

public class C {
    public static void main(String [] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();
        int src = sc.nextInt();
        int dst = sc.nextInt();

        int [] us = new int[e];
        int [] vs = new int[e];

        for (int i = 0; i < e; i++) us[i] = sc.nextInt();
        for (int i = 0; i < e; i++) vs[i] = sc.nextInt();

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < e; i++) {
            adj[us[i]].add(vs[i]);
            adj[vs[i]].add(us[i]);
        }

        // IMPORTANT for lexicographically smallest path
        for (int i = 1; i <= n; i++) {
            Collections.sort(adj[i]);
        }

        int INF = (int)1e9;
        int [] dist = new int[n + 1];
        int [] parent = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            dist[i] = INF;
            parent[i] = -1;
        }

        Queue<Integer> queue = new LinkedList<>();

        dist[src] = 0;
        queue.add(src);

        // BFS
        while (!queue.isEmpty()) {
            int u = queue.poll();

            for (int v : adj[u]) {
                if (dist[v] == INF) {
                    dist[v] = dist[u] + 1;
                    parent[v] = u;
                    queue.add(v);
                }
            }
        }

        // no path
        if (dist[dst] == INF) {
            System.out.println(-1);
            return;
        }

        // reconstruct path
        ArrayList<Integer> path = new ArrayList<>();
        int u = dst;
        while (u != -1) {
            path.add(u);
            u = parent[u];
        }
        Collections.reverse(path);

        System.out.println(dist[dst]);
        for (int x : path) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
