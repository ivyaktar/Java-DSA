import java.util.*;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        int M = sc.nextInt();
        
        int[] indegree = new int[N + 1];
        int[] outdegree = new int[N + 1];
        
        int[] u = new int[M];
        int[] v = new int[M];
        
        // Read u array
        for (int i = 0; i < M; i++) {
            u[i] = sc.nextInt();
        }
        
        // Read v array
        for (int i = 0; i < M; i++) {
            v[i] = sc.nextInt();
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
