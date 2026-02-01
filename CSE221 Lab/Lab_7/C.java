import java.util.*;
import java.io.*;
public class C {
    public static void main(String args[]) throws Exception{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        ArrayList<int[]>[] adj=new ArrayList[n+1];

        for (int i=1;i<=n;i++) adj[i]=new ArrayList<>();

        for (int i=0;i<m;i++){
            st=new StringTokenizer (br.readLine());
            int u=Integer.parseInt(st.nextToken());
            int v=Integer.parseInt(st.nextToken());
            int w=Integer.parseInt(st.nextToken());
            adj[u].add(new int[]{v,w});
            adj[v].add(new int[]{u,w});

        }
        long [] d= new long[n+1];
        long inf=Long.MAX_VALUE;
        Arrays.fill(d,inf);
        d[1]=0;
        PriorityQueue<long[]> pq= new PriorityQueue<>((a,b)-> Long.compare(a[1],b[1]));
        pq.add(new long[]{1,0});

        while(!pq.isEmpty()){
            long [] cur= pq.poll();
            int u=(int)cur[0];
            long du=cur[1];
            if (du>d[u]) continue;
            for (int [] vw: adj[u]){
                int v=vw[0];
                int w=vw[1];

                long newDanger = Math.max(d[u], w);
                if (newDanger < d[v]) {
                    d[v] = newDanger;
                    pq.add(new long[]{v, d[v]});
                }
                }/*if (d[v]>d[u] && d[v]>w){ 
                    d[v]=Math.max(d[u],w);
                     pq.add(new long[] {v,d[v]}); } } */

            }


        
        StringBuilder sb=new StringBuilder();

        for (int i=1;i<=n;i++){
            if (d[i]==inf){

                sb.append(-1).append(" ");
        }
        else{
        sb.append(d[i]).append(" ");}

        }
        System.out.print(sb.toString().trim());

}
}
