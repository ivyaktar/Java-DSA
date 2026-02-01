import java.io.*;
import java.util.*;


public class D {
    public static void main(String args[]) throws Exception{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        int s=Integer.parseInt(st.nextToken());
        int des=Integer.parseInt(st.nextToken());

        int []w=new int[n+1];
        st=new StringTokenizer(br.readLine());
        
        for (int i=1;i<=n;i++){
            w[i]=Integer.parseInt(st.nextToken());// w er alada array

        }
        ArrayList<Integer>[] adj= new ArrayList[n+1];
        for (int i=1;i<=n;i++){
            adj[i]=new ArrayList<>();
        }
        for (int i=1;i<= m;i++){
            st=new StringTokenizer(br.readLine());
            int u=Integer.parseInt(st.nextToken());
            int v=Integer.parseInt(st.nextToken());
            adj[u].add(v);//w add korbona adj list e
            
        }

        long inf=Long.MAX_VALUE;
        long []d=new long [n+1];
        Arrays.fill(d,inf);

        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[1],b[1]));
        d[s]=w[s];
        pq.add(new long[] {s,w[s]});// {v,d[v]} add hobe pq e

        while(!pq.isEmpty()){
            long [] cur=pq.poll(); //same as before
            int u=(int) cur[0];
            long du=cur[1];
            
            if (du>d[u]) continue;

            for (int v:adj[u]){
                if (d[v]>d[u]+w[v]){ //w[v] ta hobe ekhane.  not w[u] or w ager moto
                    d[v]=d[u]+w[v];

                    pq.add(new long[]{v,d[v]});
                }
            }
        }

        if (d[des]==inf) System.out.println(-1);
        else{
            System.out.println(d[des]);
        }


    }
}
