
/* You are given a directed weighted graph with N nodes and M edges. The nodes are numbered from 1 to N. Each edge represents a direct connection between two nodes. There is no self loop or multi edge.

Input
The first line contains two integers N and M (1≤𝑁≤100,0≤𝑀≤𝑁(𝑁−1)2) — the number of vertices and the total number of edges.

The second line contains M integers 𝑢1,𝑢2,𝑢3…𝑢𝑚 (1≤𝑢𝑖≤𝑁) — where the i-th integer represents the node that is one endpoint of the i-th edge.

The third line contains M integers 𝑣1,𝑣2,𝑣3…𝑣𝑚 (1≤𝑣𝑖≤𝑁) — where the i-th integer represents the node that is other endpoint of the i-th edge.

Thr fourth line contains M integers 𝑤1,𝑤2,𝑤3…𝑤𝑚 (1≤𝑤𝑖≤1000) — where the i-th integer represents the weight of the i-th edge.

The i'th edge of this graph is from the i'th node in the second line to the i'th node in the third line, their weight is the i'th value in the fourth line.

Output
For the given input, the output should be the Adjacency List representation of the graph as shown in the sample output. */
import java.util.*;

public class B {
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int [] u= new int[m];
        int [] v= new int [m];
        int [] w= new int[m];

        for (int i=0;i<m;i++){
            u[i]=sc.nextInt();

        }
        for (int i=0;i<m;i++){
            v[i]=sc.nextInt();
            
        }
        for (int i=0;i<m;i++){
            w[i]=sc.nextInt();
            
        }
        
        ArrayList<int[]>[] adj= new ArrayList[n+1];

        for (int i=1;i<=n;i++){
            adj[i]=new ArrayList<>();
        }

        for (int i=0; i<m; i++){
            adj[u[i]].add(new int[]{v[i],w[i]});

        }
        for (int i=1;i<=n;i++){
            System.out.print(i+":");
            for (int[] edge : adj[i]){
                System.out.print(" (" + edge[0]+ ","+ edge[1]+")");
                
            }
            System.out.println();

        }



    }
    
}
