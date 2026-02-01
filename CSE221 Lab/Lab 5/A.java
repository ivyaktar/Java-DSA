import java.util.*;
/*
A useful tool for constructing graphs: https://csacademy.com/app/graph_editor/

You are given an undirected unweighted graph with N cities and M roads. The cities are numbered from 1 to 𝑁. You may assume, the graph is connected, meaning there is a path between any pair of cities. There are no self-loops (no road connects a city to itself) and no multiple edges between the same pair of cities.

Your task is to perform a Breadth-First Search (BFS) starting from node 1 and print the order in which the nodes are visited. */
public class A {
    public static void main (String [] args){
        Scanner sc= new Scanner (System.in);
         int N = sc.nextInt();
         int M=sc.nextInt();
        
         ArrayList<Integer> [] adj=new ArrayList[N+1];

         for (int i=1; i<=N;i++){
            adj[i]= new ArrayList<>();
         }

         for (int i=1;i<=M;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            adj[u].add(v);
            adj[v].add(u);

         }

         bfs(adj, N, 1);         

    }

    static void bfs(ArrayList<Integer> []adj, int N, int s){
      int [] color= new int [N+1];

     
      Queue<Integer> queue= new LinkedList<>();


      color[s]=1;
      queue.add(color[s]);

      
     while(!queue.isEmpty()){
      int u=queue.poll();
      System.out.println(u +" ");

      for (int v:adj[u]){
         if (color[v]==0){
            color [v]=1;
            queue.add(v);
         }

      }



      }
     

    }

    


}