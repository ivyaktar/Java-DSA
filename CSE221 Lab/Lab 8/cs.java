import java.io.*;
import java.util.*;

public class cs {
    static class DSU {
        int[] par, sz;
        DSU(int n) {
            par = new int[n + 1];
            sz = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                par[i] = i;
                sz[i] = 1;
            }
        }
        int find(int x) {
            while (par[x] != x) {
                par[x] = par[par[x]];
                x = par[x];
            }
            return x;
        }
        boolean union(int a, int b) {
            int pu = find(a);
            int pv = find(b);
            if (pu == pv) return false;
            if (sz[pu] < sz[pv]) {
                int t = pu; pu = pv; pv = t;
            }
            par[pu] = pv;
            sz[pu] += sz[pv];
            return true;
        }
    }

    static class Edge {
        long w;
        int u, v, idx;
        Edge(long w, int u, int v, int idx) {
            this.w = w;
            this.u = u;
            this.v = v;
            this.idx = idx;
        }
    }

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
            edges.add(new Edge(w, u, v, i));
        }

        edges.sort(Comparator.comparingLong(e -> e.w));

        DSU dsu = new DSU(N);
        long mstCost = 0;
        boolean[] inMST = new boolean[M];
        int cnt = 0;
        List<long[]>[] tree = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) tree[i] = new ArrayList<>();

        for (Edge e : edges) {
            if (dsu.union(e.u, e.v)) {
                mstCost += e.w;
                inMST[e.idx] = true;
                tree[e.u].add(new long[]{e.v, e.w});
                tree[e.v].add(new long[]{e.u, e.w});
                cnt++;
                if (cnt == N - 1) break;
            }
        }

        if (cnt != N - 1) {
            System.out.println(-1);
            return;
        }

        long INF = (long)1e18;
        long ans = INF;

        for (Edge e : edges) {
            if (!inMST[e.idx]) {
                long[] twoMax = getTwoMax(e.u, e.v, N, tree);
                long max1 = twoMax[0];
                long max2 = twoMax[1];

                long cand = mstCost + e.w - max1;
                if (cand > mstCost) {
                    ans = Math.min(ans, cand);
                } else if (cand == mstCost && max2 != -1) {
                    long cand2 = mstCost + e.w - max2;
                    if (cand2 > mstCost)
                        ans = Math.min(ans, cand2);
                }
            }
        }

        System.out.println(ans == INF ? -1 : ans);
    }

    static long[] getTwoMax(int u, int v, int N, List<long[]>[] tree) {
        boolean[] vis = new boolean[N + 1];
        long[] pw = new long[N + 1];
        int[] parent = new int[N + 1];
        Arrays.fill(parent, -1);

        Queue<Integer> q = new LinkedList<>();
        q.add(u);
        vis[u] = true;
        parent[u] = u;

        while (!q.isEmpty()) {
            int x = q.poll();
            if (x == v) break;
            for (long[] nx : tree[x]) {
                int node = (int)nx[0];
                long w = nx[1];
                if (!vis[node]) {
                    vis[node] = true;
                    pw[node] = w;
                    parent[node] = x;
                    q.add(node);
                }
            }
        }

        long max1 = -1, max2 = -1;
        int cur = v;
        while (cur != u) {
            long w = pw[cur];
            if (w > max1) {
                max2 = max1;
                max1 = w;
            } else if (w != max1 && w > max2) {
                max2 = w;
            }
            cur = parent[cur];
        }
        return new long[]{max1, max2};
    }
}
