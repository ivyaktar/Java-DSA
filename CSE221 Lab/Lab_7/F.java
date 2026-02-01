/*
You are given a bidirectional weighted graph with 𝑁 nodes and 𝑀 edges. The nodes are numbered from 1 to 𝑁. The graph contains no self-loops or multiple edges.

There is a source and a destination. Your task is to find the cost of the second shortest path from the source node to the destination node. If no such path exists, print −1.

Note: Second shortest path will be strictly greater than the shortest path

Input
The first line contains four integers 𝑁,𝑀,𝑆,𝐷(2≤𝑁≤2×105,1≤𝑀≤3×105,1≤𝑆,𝐷≤𝑁) — the number of vertices, total number of edges, source, and destination.

The next 𝑀 lines will contain three integers 𝑢𝑖,𝑣𝑖,𝑤𝑖(1≤𝑢𝑖,𝑣𝑖≤𝑁,1≤𝑤𝑖≤106) — there is an edge between the node 𝑢𝑖 and the node 𝑣𝑖 with a weight 𝑤𝑖.

Output
If a valid path exists from 𝑆 to 𝐷, print the cost of the second shortest path from 𝑆 to 𝐷.
If no such path exists, print −1.
Examples
inputCopy
4 3 2 3
2 1 3
2 3 5
3 4 3
outputCopy
11
inputCopy
6 5 3 4
1 2 3
1 4 5
1 6 2
2 6 3
4 6 1
outputCopy
-1
inputCopy
2 1 2 2
2 1 5
outputCopy
10
inputCopy
5 7 2 5
1 5 3
1 4 2
5 3 1
5 4 6
5 2 5
3 4 4
3 2 8
outputCopy
7
 */

import java.io.*;
import java.util.*;

public class F {
    public static void main(String args[])throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer (br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        int s=Integer.parseInt(st.nextToken());
        int des=Integer.parseInt(st.nextToken());

        ArrayList<int[]>[] adj=new ArrayList[n+1];
        for (int i=1;i<=n;i++) adj[i]=new ArrayList<>();

        for (int i=0;i<m;i++){
            st=new StringTokenizer(br.readLine());
            int u=Integer.parseInt(st.nextToken());
            int v= Integer.parseInt(st.nextToken());
            int w=Integer.parseInt(st.nextToken());
            adj[u].add(new int[]{v,w});
            adj[v].add(new int[] {u,w});
        }

        long inf=Long.MAX_VALUE;
        long []d1=new long[n+1];
        long []d2=new long[n+1];
        Arrays.fill(d1,inf);
        Arrays.fill(d2,inf);
        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[1],b[1]));
        d1[s]=0;
        pq.add(new long[] {s,d1[s]});

        while(!pq.isEmpty()){
            long cur[]=pq.poll();
            int u=(int) cur[0];
            long du=cur[1];

            if(du>d2[u]) continue;

            for (int[]vw:adj[u]){
                int v=vw[0];
                int w=vw[1];

                long newd=d1[u]+w;
                if (d1[v]> newd){
                    d2[v]=d1[v];
                    d1[v]=newd;
                    pq.add(new long [] {v,d1[v]});
                }
                else if( d1[v]<newd && d2[v]>newd){
                    d2[v]=newd;
                    pq.add(new long[]{v,d2[v]});
                }
                


            }


        }
        System.out.println(d2[des]==inf ? -1: d2[des]);



    }
    
}
