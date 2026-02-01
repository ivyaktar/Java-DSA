import java.util.*;
import java.io.*;

public class A {
    public static void main(String args[]) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder out = new StringBuilder();

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int parent []=new int[n+1];
        int size[]=new int[n+1];
        for (int i=1;i<=n;i++){
            parent[i]=i;
            size[i]=1;
        }



        for (int i=0;i<m;i++){
            st=new StringTokenizer (br.readLine());
            int u=Integer.parseInt(st.nextToken());
            int v=Integer.parseInt(st.nextToken());


            int pu=u;
            while(parent[pu]!=pu){
                pu=parent[parent[pu]];
            }

            int pv=v;
            while(parent[pv]!=pv){
                pv=parent[parent[pv]];
            }
            int ans=0;
            if (pu==pv) ans=size[pu];
            else if (size[pu]>size[pv])
                {size[pu]+=size[pv];
                    parent[pv]=pu;
                    ans=size[pu];

            }
            else{
                size[pv]+=size[pu];
                parent[pu]=pv;
                ans=size[pv];

                

            }

            out.append(ans).append("\n");


        }
        System.out.print(out.toString());

    }
}
