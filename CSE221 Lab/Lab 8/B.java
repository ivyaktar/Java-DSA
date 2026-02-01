










/*  import java.io.*;
import java.util.*;

public class B {

    public static void main(String args[]) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int edges[][]=new int[M][3];

        for (int i=0;i<M;i++){
            st= new StringTokenizer(br.readLine());
            edges[i][0]=Integer.parseInt(st.nextToken());
            edges[i][1]=Integer.parseInt(st.nextToken());
            edges[i][2]=Integer.parseInt(st.nextToken());

        }

        Arrays.sort(edges,(a,b)-> Integer.compare(a[2],a[2]));

        int parent[] =new int[N+1];
        int size[]=new int[N+1];
        for (int i=1;i<=N;i++){
            parent[i]=i;
            size[i]=1;
        }

        int totalcost=0;
        int usedEdges=0;
        for (int i=0;i<M && usedEdges<N-1 ;i++){
            int u=edges[i] [0];
            int v=edges[i][1];
            int w= edges[i][2];

            int pu=0;
            while(parent[u]!=u){
                pu=parent[parent[u]];

              
            }
            int pv=v;
            while(parent[pv]!=pv){
                pv=parent[parent[pv]];

            }

            if (pu!=pv){
                if (size[pu]>size[pv]){
                    size[pu]+=size[pv];
                    parent [pv]=pu;
                }
                else{
                    size[pv]+=size[pu];
                    parent [pu]=pv;
                }

                totalcost+=w;
                usedEdges++;

            }

        }
        System.out.println(totalcost);


    }
}

*/