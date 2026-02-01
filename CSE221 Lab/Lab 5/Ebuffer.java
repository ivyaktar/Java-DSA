import java.io.*;
import java.util.*;

public class Ebuffer {

    static int[] subtree;   // to store subtree sizes

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        // read n-1 edges
        for (int i = 0; i < n - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            adj[u].add(v);
            adj[v].add(u);
        }

        subtree = new int[n + 1];
        boolean[] visited = new boolean[n + 1];

        // DFS from root
        dfs(r, adj, visited);

        // read queries
        int q = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int x = Integer.parseInt(br.readLine().trim());
            sb.append(subtree[x]).append('\n');
        }

        System.out.print(sb.toString());
        br.close();
    }

    static void dfs(int u, ArrayList<Integer>[] adj, boolean[] visited) {
        visited[u] = true;
        subtree[u] = 1;  // count itself

        for (int v : adj[u]) {
            if (!visited[v]) {
                dfs(v, adj, visited);
                subtree[u] += subtree[v];
            }
        }
    }
}
