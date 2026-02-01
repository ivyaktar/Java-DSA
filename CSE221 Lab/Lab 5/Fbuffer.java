import java.io.*;
import java.util.*;

public class Fbuffer {

    static int[] visited;
    static boolean foundCycle = false;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] adj = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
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
    }

    static void dfs(ArrayList<Integer>[] adj, int u) {
        visited[u]=1;

        for(int v:adj[u]){
            if (visited[v]==0){
                dfs(adj,v);
            }
            if (visited[v]==1){
                foundCycle=true;
                return;

        }
        visited[u]=2;

}
