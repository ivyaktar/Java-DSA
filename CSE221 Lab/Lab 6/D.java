/*
You are given an undirected connected graph with 𝑁 nodes and 𝑁−1 edges. Your task is to find two nodes such that the path between those two nodes is the longest possible in the graph.

Input
The first line contains one integer 𝑁 (2≤𝑁≤200000) — the number of nodes.

The next 𝑁−1 lines will contain two integers 𝑢𝑖, 𝑣𝑖 (1≤𝑢𝑖,𝑣𝑖≤𝑁) — denoting there is a bidirectional road between 𝑢𝑖 and 𝑣𝑖.

Output
On the first line, print a single integer — the length of the longest path.

On the second line, print two integers A and B — the nodes that form this longest path. If multiple pairs exist, you may print any one.

Examples
inputCopy
5
5 1
1 4
4 2
3 2
outputCopy
4
3 5
inputCopy
5
1 2
5 3
3 2
2 4
outputCopy
3
5 1
inputCopy
8
1 7
7 3
3 6
6 5
5 2
2 8
8 4
outputCopy
7
4 1
inputCopy
7
7 5
5 6
6 1
1 3
3 4
4 2
outputCopy
6
7 2
 */


import java.io.*;
import java.util.*;

public class D {
    static int maxd=0;
    static int farnode=0;
    public static void main(String args[]) throws Exception{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in) );
        int n= Integer.parseInt(br.readLine());


        ArrayList<Integer>[] adj=new ArrayList[n+1];
        for (int i=1;i<=n;i++){
            adj[i]=new ArrayList<>();

        }
        for (int i=1;i<n;i++){
            StringTokenizer st=new StringTokenizer(br.readLine());
            int u=Integer.parseInt(st.nextToken());
            int v=Integer.parseInt(st.nextToken());
            adj[u].add(v);
            adj[v].add(u);


        }
        int []path=new int[2];
        boolean[] vis= new boolean [n+1];


        dfs(1,adj,vis,0);
        Arrays.fill(vis, false);
        maxd=0;

        int start=farnode;
        farnode=0;
        dfs(start,adj,vis,0);
        System.out.println(maxd);
        System.out.println(start+" "+farnode);


    }
    static void dfs(int u, ArrayList<Integer>[]adj,boolean[]vis,int d){
        vis[u]=true;

        if (d>maxd){
            maxd=d;
            farnode=u;
        }
         
        for(int v:adj[u]){
            if(!vis[v]){
                
                dfs(v,adj,vis,d+1);
            }
        }

    }
    
}
