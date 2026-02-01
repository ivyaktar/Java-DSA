import java.io.*;
import java.util.*;

public class b_buffer {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // Read n and e
        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        int[] u = new int[e];
        int[] v = new int[e];

        // Initialize adjacency list
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        // Read u array
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < e; i++) {
            u[i] = Integer.parseInt(st.nextToken());
        }

        // Read v array
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < e; i++) {
            v[i] = Integer.parseInt(st.nextToken());
        }

        // Build undirected graph
        for (int i = 0; i < e; i++) {
            adj[u[i]].add(v[i]);
            adj[v[i]].add(u[i]);
        }

        // Optional but good
        for (int i = 1; i <= n; i++) {
            Collections.sort(adj[i]);
        }

        boolean[] visited = new boolean[n + 1];

        // DFS from node 1
        dfs(1, adj, visited);
    }

    static void dfs(int u, ArrayList<Integer>[] adj, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");

        for (int v : adj[u]) {
            if (!visited[v]) {
                dfs(v, adj, visited);
            }
        }
    }
}
