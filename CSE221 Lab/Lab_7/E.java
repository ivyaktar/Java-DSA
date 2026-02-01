import java.util.*;
import java.io.*;

public class E {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tests = Integer.parseInt(br.readLine());

        while (tests-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int[] u = new int[m];
            int[] v = new int[m];
            int[] w = new int[m];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) u[i] = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) v[i] = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) w[i] = Integer.parseInt(st.nextToken());

            ArrayList<int[]>[] adj = new ArrayList[n + 1];
            for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();

            for (int i = 0; i < m; i++) {
                adj[u[i]].add(new int[]{v[i], w[i]});
            }

            long INF = Long.MAX_VALUE;
            long[][] d = new long[n + 1][2];
            for (int i = 1; i <= n; i++) Arrays.fill(d[i], INF);

            PriorityQueue<long[]> pq =
                    new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));

            // Set start distances and push both parity states
            d[1][0] = 0;
            d[1][1] = 0;
            pq.add(new long[]{1, 0, 0}); // node, distance, lastEdgeParity=0
            pq.add(new long[]{1, 0, 1}); // node, distance, lastEdgeParity=1

            while (!pq.isEmpty()) {
                long[] cur = pq.poll();
                int U = (int) cur[0];
                long du = cur[1];
                int parityU = (int) cur[2];

                if (du > d[U][parityU]) continue;

                for (int[] vw : adj[U]) {
                    int V = vw[0];
                    int W = vw[1];
                    int parityV = W % 2;

                    if (parityU == parityV) continue;

                    if (d[V][parityV] > d[U][parityU] + W) {
                        d[V][parityV] = d[U][parityU] + W;
                        pq.add(new long[]{V, d[V][parityV], parityV});
                    }
                }
            }

            long ans = Math.min(d[n][0], d[n][1]);
            System.out.println(ans == INF ? -1 : ans);
        }
    }
}
