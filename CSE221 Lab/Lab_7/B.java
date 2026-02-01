import java.util.*;
import java.io.*;

public class B {       
    static long inf = Long.MAX_VALUE;

    public static void main(String args[]) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
         
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int T = Integer.parseInt(st.nextToken());

        ArrayList<int[]>[] adj = new ArrayList[N+1];
        for (int i = 1; i <= N; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            adj[u].add(new int []{v, w});
        }
       
        long[] d1 = shortest(adj, N, S);
        long[] d2 = shortest(adj, N, T);

        long bestTime=inf;
        long bestnode=-1;
        for (int i=1;i<=N;i++){
            if (d1[i]!=inf && d2[i]!=inf){
                long meetTime=Math.max(d1[i],d2[i]);

                if (bestTime>meetTime || bestTime==meetTime && i<bestnode){
                    bestTime=meetTime;
                    bestnode=i;
                }

            }
        }
        if (bestnode==-1){
            System.out.println(-1);
        }
        else{
            System.out.println(bestTime+" "+ bestnode);
        }
       

    }        

    static long[] shortest(ArrayList<int[]>[] adj, int N, int S){

        long[] d = new long[N+1];
        Arrays.fill(d, inf);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>((a,b)-> Long.compare(a[1], b[1]));

        d[S] = 0;
        pq.add(new long[]{S, 0});

        while(!pq.isEmpty()){
            long[] cur = pq.poll();
            int u = (int) cur[0];
            long du = cur[1];

            if (du > d[u]) continue;

            for (int[] vw : adj[u]){
                int v = vw[0];
                int w_of_uv = vw[1];
                if (d[v] > d[u] + w_of_uv){
                    d[v] = d[u] + w_of_uv;
                    pq.add(new long[]{v, d[v]});
                }
            }
        }
        return d;
    }
}
