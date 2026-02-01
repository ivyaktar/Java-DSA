import java.io.*;
import java.util.*;

public class bgpt {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] u = new int[M];
        int[] v = new int[M];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) u[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) v[i] = Integer.parseInt(st.nextToken());

        // Build adjacency list
        ArrayList<Integer>[] adj = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < M; i++) {
            adj[u[i]].add(v[i]);
            adj[v[i]].add(u[i]); // undirected graph
        }

        // Sort adjacency list for consistent DFS order
        for (int i = 1; i <= N; i++) Collections.sort(adj[i]);

        // Iterative DFS
        boolean[] visited = new boolean[N + 1];
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited[node]) continue;

            visited[node] = true;
            sb.append(node).append(" ");

            // Push neighbors in reverse order for correct DFS order
            List<Integer> neighbors = adj[node];
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                int nxt = neighbors.get(i);
                if (!visited[nxt]) stack.push(nxt);
            }
        }

        System.out.println(sb.toString());
    }
}
