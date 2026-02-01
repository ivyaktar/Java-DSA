import java.io.*;
import java.util.*;

public class B {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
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

        int[] node_humanVS_robo = new int[n + 1];
        Arrays.fill(node_humanVS_robo, -1); // -1 = unvisited

        int answer = 0;
        ArrayDeque<Integer> que = new ArrayDeque<>();

        for (int start = 1; start <= n; start++) {

            if (node_humanVS_robo[start] != -1) continue; // already visited 1 component tree

            // start new component tree
            que.add(start);
            node_humanVS_robo[start] = 1;

            int count_human = 1;
            int count_robo= 0;

            // q seshe bahir hoile abar uporer for loop e jaiya dekhbe konta ekhono visited na means diconnected node check
            while (!que.isEmpty()) {
                int u = que.poll();

                for (int v : adj[u]) {
                    if (node_humanVS_robo[v] == -1) {
                        node_humanVS_robo[v] = 1 - node_humanVS_robo[u];//human hole 1 diye mark. robot hole 0
                        if (node_humanVS_robo[v] == 1) count_human++;
                        else count_robo++;
                        que.add(v);
                    }
                }
            }

            // take the best for THIS component tree
            answer += Math.max(count_human, count_robo);
        }

        System.out.println(answer);
    }
}
