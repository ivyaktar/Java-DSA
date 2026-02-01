import java.io.*;
import java.util.*;

public class C_buffer {
    public static void main(String [] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        int src = Integer.parseInt(st.nextToken());
        int dst = Integer.parseInt(st.nextToken());

        int [] u = new int[e];
        int [] v = new int[e];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < e; i++) u[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < e; i++) v[i] = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < e; i++) {
            adj[u[i]].add(v[i]);
            adj[v[i]].add(u[i]);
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
            int cur = queue.poll();

            for (int next : adj[cur]) {
                if (dist[next] == INF) {
                    dist[next] = dist[cur] + 1;
                    parent[next] = cur;
                    queue.add(next);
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
        int cur = dst;
        while (cur != -1) {
            path.add(cur);
            cur = parent[cur];
        }
        Collections.reverse(path);

        System.out.println(dist[dst]);
        for (int x : path) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
