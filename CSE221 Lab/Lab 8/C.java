


import java.io.*;
import java.util.*;

public class C {
    static int[] parent, rank;


    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());
            edges.add(new Edge(u, v, w));
        }

        edges.sort(Comparator.comparingLong(e -> e.w));

        long mstCost = kruskal(N, edges, null);
        if (mstCost == -1) {
            System.out.println(-1);
            return;
        }

        List<Edge> mstEdges = new ArrayList<>();
        makeSet(N);
        for (Edge e : edges) {
            if (union(e.u, e.v))
                mstEdges.add(e);
        }

        long second = Long.MAX_VALUE;
        for (Edge e : mstEdges) {
            long c = kruskal(N, edges, e);
            if (c > mstCost && c != -1)
                second = Math.min(second, c);
        }

        long[][] maxEdge = new long[N + 1][N + 1];
        bfsMaxEdge(N, mstEdges, maxEdge);

        for (Edge e : edges) {
            if (!mstEdges.contains(e)) {
                long maxW = maxEdge[e.u][e.v];
                long newCost = mstCost + e.w - maxW;
                if (newCost > mstCost)
                    second = Math.min(second, newCost);
            }
        }

        System.out.println(second == Long.MAX_VALUE ? -1 : second);
    }

    static class Edge {
        int u, v;
        long w;
        Edge(int u, int v, long w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }

    static void makeSet(int n) {
        parent = new int[n + 1];
        rank = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
    }

    static int find(int i) {
        if (parent[i] != i)
            parent[i] = find(parent[i]);
        return parent[i];
    }

    static boolean union(int x, int y) {
        int s1 = find(x);
        int s2 = find(y);
        if (s1 != s2) {
            if (rank[s1] < rank[s2]) {
                parent[s1] = s2;
            } else if (rank[s1] > rank[s2]) {
                parent[s2] = s1;
            } else {
                parent[s2] = s1;
                rank[s1]++;
            }
            return true;
        }
        return false;
    }

   

    static long kruskal(int n, List<Edge> edges, Edge exclude) {
        makeSet(n);
        long cost = 0;
        int count = 0;
        for (Edge e : edges) {
            if (exclude != null && 
               ((e.u == exclude.u && e.v == exclude.v && e.w == exclude.w) ||
                (e.u == exclude.v && e.v == exclude.u && e.w == exclude.w))) 
                continue;

            if (union(e.u, e.v)) {
                cost += e.w;
                count++;
            }
        }
        return (count == n - 1) ? cost : -1;
    }

    static void bfsMaxEdge(int n, List<Edge> mstEdges, long[][] maxEdge) {
        List<long[]>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (Edge e : mstEdges) {
            adj[e.u].add(new long[]{e.v, e.w});
            adj[e.v].add(new long[]{e.u, e.w});
        }

        for (int i = 1; i <= n; i++) {
            boolean[] vis = new boolean[n + 1];
            Queue<int[]> q = new LinkedList<>();
            q.add(new int[]{i, 0});
            vis[i] = true;
            long[] best = new long[n + 1];
            while (!q.isEmpty()) {
                int[] cur = q.poll();
                int u = cur[0];
                long maxW = cur[1];
                for (long[] nx : adj[u]) {
                    int v = (int) nx[0];
                    long w = nx[1];
                    if (!vis[v]) {
                        vis[v] = true;
                        best[v] = Math.max(maxW, w);
                        q.add(new int[]{v, (int) best[v]});
                    }
                }
            }
            for (int j = 1; j <= n; j++)
                maxEdge[i][j] = best[j];
        }
    }

   
}
