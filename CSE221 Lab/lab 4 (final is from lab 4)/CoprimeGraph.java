import java.util.*;

public class CoprimeGraph {

    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        int Q = sc.nextInt();
        
        ArrayList<Integer>[] graph = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }
        
        // Build coprime graph
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (i != j && gcd(i, j) == 1) {
                    graph[i].add(j);
                }
            }
            Collections.sort(graph[i]); // sort neighbors for K-th smallest query
        }
        
        // Answer queries
        for (int q = 0; q < Q; q++) {
            int X = sc.nextInt();
            int K = sc.nextInt();
            
            if (K <= graph[X].size()) {
                System.out.println(graph[X].get(K - 1));
            } else {
                System.out.println(-1);
            }
        }
        
        sc.close();
    }
}
