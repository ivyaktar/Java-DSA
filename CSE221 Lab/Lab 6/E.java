/*
8 6 2=s 4=d
1 2
2 3
4 5
6 7
7 8
2 6
1 6=s
3 5 6 8=d


BFS e distance array automatically every node er shortest distance stor hoi. so oigula print.
 */



import java.io.*;
import java.util.*;


public class E {
    public static void main(String args[]) throws Exception{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        int n= Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        int sn=Integer.parseInt(st.nextToken());
        int dn=Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] adj=new ArrayList[n+1];
        for (int i=1;i<=n;i++) adj[i]=new ArrayList<>();

        for (int i=0;i<m;i++){
            st=new StringTokenizer(br.readLine());
            int u=Integer.parseInt(st.nextToken());
            int v= Integer.parseInt(st.nextToken());
            adj[u].add(v);
            adj[v].add(u);
            
        }

        int [] d=new int[n+1];

        Arrays.fill(d,-1);
        ArrayDeque<Integer> que= new ArrayDeque<>();
        st=new StringTokenizer(br.readLine());
        for (int i=0;i<sn;i++){
            int src=Integer.parseInt(st.nextToken());
            if(d[src]==-1){
                d[src]=0;
                que.add(src);
            }

        }
            

        boolean [] vis= new boolean[n+1];

        while(!que.isEmpty()){
            int u=que.poll();

            for (int v:adj[u]){
                if (d[v]==-1){
                    d[v]=d[u]+1;
                    que.add(v);
                }
            }



        }

        
        st=new StringTokenizer(br.readLine());
        StringBuilder sb=new StringBuilder();

        while(dn-->0){
            int des=Integer.parseInt(st.nextToken());
            sb.append(d[des]).append(" ");
        }



        System.out.println(sb.toString().trim());



    }
}


