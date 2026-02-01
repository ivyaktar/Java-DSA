import java.util.*;

public class E {

    static int[] subtree;   // to store subtree sizes

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   // number of nodes
        int r = sc.nextInt();   // root

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        // read edges
        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }

        subtree = new int[n + 1];
        boolean[] visited = new boolean[n + 1];

        // DFS from root
        dfs(r, adj, visited);

        int q = sc.nextInt();  // number of queries
        while (q-- > 0) {
            int x = sc.nextInt();
            System.out.println(subtree[x]);
        }

        sc.close();
    }

    static void dfs(int u, ArrayList<Integer>[] adj, boolean[] visited) {
        visited[u] = true;
        subtree[u] = 1;  // count itself

        for (int v : adj[u]) {
            if (!visited[v]) {
                dfs(v, adj, visited);
                subtree[u] += subtree[v];  // add child subtree size
            }
        }
    }
}
