import java.io.*;
import java.util.*;

public class bl {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim()); // number of test cases

        while (T-- > 0) {

            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            ArrayList<Integer>[] adj = new ArrayList[n + 1];
            for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();

            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                adj[u].add(v);
                adj[v].add(u);
            }

            int[] track = new int[n + 1];
            Arrays.fill(track, -1); // -1 = unvisited

            int answer = 0;
            ArrayDeque<Integer> que = new ArrayDeque<>();

            for (int start = 1; start <= n; start++) {

                if (track[start] != -1) continue; // already visited component

                // start new component
                que.add(start);
                track[start] = 1;

                int c1 = 1;
                int c0 = 0;

                while (!que.isEmpty()) {
                    int u = que.poll();

                    for (int v : adj[u]) {
                        if (track[v] == -1) {
                            track[v] = 1 - track[u];
                            if (track[v] == 1) c1++;
                            else c0++;
                            que.add(v);
                        }
                    }
                }

                // take max from this component
                answer += Math.max(c1, c0);
            }

            out.append(answer).append('\n');
        }

        System.out.print(out.toString());
    }
}
