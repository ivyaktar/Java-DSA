import java.util.*;

public class F {

    static int[] visited;
    static boolean foundCycle = false;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();

        ArrayList<Integer>[] adj = new ArrayList[N + 1]; // fixed from 'n + 1'

        for (int i = 1; i <= N; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj[u].add(v);
        }

        visited = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            if (visited[i] == 0) {
                dfs(adj, i);
                if (foundCycle) break;
            }
        }

        if (foundCycle)
            System.out.println("YES");
        else
            System.out.println("NO");

        sc.close();
    }

    static void dfs(ArrayList<Integer>[] adj, int u) {
        visited[u] = 1; // visiting

        for (int v : adj[u]) {
            if (visited[v] == 0) {
                dfs(adj, v);
            } else if (visited[v] == 1) {
                // back edge found
                foundCycle = true;
                return;
            }
        }

        visited[u] = 2; // done
    }
}
