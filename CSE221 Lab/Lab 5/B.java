//didnt work
import java.util.*;
public class B {
    public static void main (String [] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int e=sc.nextInt();
        int []u=new int[e];
        int []v=new int[e];
        ArrayList<Integer>[] adj= new ArrayList[n+1];

        for (int i=0;i<=n;i++){
            adj[i] = new ArrayList<>();   // FIX 1: initialize for 0..n
        }

        for (int i=0;i<e;i++){
            u[i]=sc.nextInt();
        }
        for (int i=0;i<e;i++){
            v[i]=sc.nextInt();
        }

        // FIX 2: add both sides (undirected graph)
        for (int i=0;i<e;i++){
            adj[u[i]].add(v[i]);
            adj[v[i]].add(u[i]);
        }
         // Optional: sort adjacency to get stable DFS order
         for (int i = 1; i <= n; i++) Collections.sort(adj[i]);

        boolean [] visited = new boolean [n+1];

        // FIX 3: pass visited[], not false
        dfs(1,adj,visited);
    }

    static void dfs(int u, ArrayList<Integer>[] adj, boolean[] visited){
        visited[u]=true;
        System.out.print(u+" ");     // FIX 4: print, not println

        for (int v: adj[u]){
            if (!visited[v]){
                dfs(v,adj,visited);
            }
        }
    }
}
