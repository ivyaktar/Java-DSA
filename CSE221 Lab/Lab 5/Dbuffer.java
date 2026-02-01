

import java.io.*;
import java.util.*;

public class Dbuffer {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < e; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            adj[u].add(v);
        }

        for (int i = 1; i <= n; i++) {
            Collections.sort(adj[i]);
        }

        if (s == d && s == k) {
            System.out.println(0);
            System.out.println(s);
            return;
        }

        // BFS from S to K
        ArrayList<Integer> path1 = bfs(adj, n, s, k);
        if (path1 == null) {
            System.out.println(-1);
            return;
        }

        // BFS from K to D
        ArrayList<Integer> path2 = bfs(adj, n, k, d);
        if (path2 == null) {
            System.out.println(-1);
            return;
        }

        // Remove duplicate K and merge paths
        path2.remove(0);
        path1.addAll(path2);

        System.out.println(path1.size() - 1); // number of edges
        for (int x : path1) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    static ArrayList<Integer> bfs(ArrayList<Integer>[] adj, int n, int s, int d) {
        int inf = 1000000000;
        int[] parent = new int[n + 1];
        int[] dist = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            parent[i] = -1;
            dist[i] = inf;
        }

        Queue<Integer> queue = new LinkedList<>();
        dist[s] = 0;
        queue.add(s);

        while (!queue.isEmpty()) {
            int cur = queue.poll();
            for (int next : adj[cur]) {
                if (dist[next] == inf) {
                    dist[next] = dist[cur] + 1;
                    parent[next] = cur;
                    queue.add(next);
                }
            }
        }

        if (dist[d] == inf) return null;

        ArrayList<Integer> path = new ArrayList<>();
        int cur = d;
        while (cur != -1) {
            path.add(cur);
            cur = parent[cur];
        }
        Collections.reverse(path);

        return path;
    }
}
