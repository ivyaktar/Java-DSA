import java.util.*;
import java.io.*;
public class A{
    public static void main(String args[]) throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        int N=Integer.parseInt(st.nextToken());
        int M=Integer.parseInt(st.nextToken());
        int S=Integer.parseInt(st.nextToken());
        int D=Integer.parseInt(st.nextToken());
        st=new StringTokenizer(br.readLine());

        int [] u=new int[M];
        int []v=new int[M];
        long [] w=new long[M];
        for (int i=0;i<M;i++){
                u[i]=Integer.parseInt(st.nextToken());
        }
        st=new StringTokenizer(br.readLine());
        for (int i=0;i<M;i++){
            v[i]=Integer.parseInt(st.nextToken());
        }
        st=new StringTokenizer(br.readLine());
        for (int i=0;i<M;i++){
            w[i]=Long.parseLong(st.nextToken());
        }
        ArrayList<long[]>[] adj=new ArrayList[ N+1];

        for (int i=1;i<=N;i++) adj[i]=new ArrayList<>();

        for (int i=0;i<M;i++){
            adj[u[i]].add(new long [] {v[i],w[i]});
        }

        PriorityQueue<long[]> pq  = new PriorityQueue<>(Comparator.comparingLong(a -> a[1])); 
        // PriorityQueue<Integer> pq = new PriorityQueue<>();  ArrayDeque<Integer> que=new ArrayDeque<>();
        long inf=Long.MAX_VALUE;
        long [] d=new long[N+1];
        int [] parent=new int[N+1];
        Arrays.fill(d,inf);
        Arrays.fill(parent,-1);
        d[S]=0;
        for (int node=1;node<=N;node++) pq.add(new long [] {node,d[node]});
        
        while(!pq.isEmpty()){
            long [] cur=pq.poll();
            int U=(int)cur[0];
            long du=cur[1];

            if (du>d[U]) continue;
            if (d[U]==inf) continue;

            for (long[] vw: adj[U]){
                int V= (int) vw[0];
                long W= vw[1];

                if (d[V]>d[U]+W){
                    d[V]=d[U]+W;
                    parent[V]=U;

                    pq.add(new long[]{V,d[V]});
                }
                

            }
        }

        if (d[D]==inf){
            System.out.println(-1);
            return;
        }
        System.out.println(d[D]);
        ArrayList<Integer>path= new ArrayList<>();

        int cur=D;
        while(cur!=-1){
            path.add(cur);
            cur=parent[cur];
        }
        Collections.reverse(path);
        // System.out.println(Arrays.toString(path)); path is an ArrayList Arrays.toString() works only with arrays, not ArrayList
        StringBuilder sb= new StringBuilder();
        for ( int x:path) sb.append(x).append(" ");
            System.out.println(sb.toString().trim());
    }
}