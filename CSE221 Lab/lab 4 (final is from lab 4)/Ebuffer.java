import java.io.*;
import java.util.*;

public class Ebuffer {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        int[] indegree = new int[N + 1];
        int[] outdegree = new int[N + 1];
        
        int[] u = new int[M];
        int[] v = new int[M];
        
        // Read u array
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) {
            u[i] = Integer.parseInt(st.nextToken());
        }
        
        // Read v array
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) {
            v[i] = Integer.parseInt(st.nextToken());
        }
        
        // Count indegree and outdegree
        for (int i = 0; i < M; i++) {
            outdegree[u[i]]++;
            indegree[v[i]]++;
        }
        
        // Compute and print difference
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            sb.append(indegree[i] - outdegree[i]).append(" ");
        }
        
        System.out.println(sb.toString().trim());
    }
}
