/*
There is an intense football match going on between Robots and Humans. However, things aren't as simple as they seem — the Robots have disguised themselves to look exactly like Humans! From the outside, it's impossible to tell who is a Robot and who is a Human.

The audience know only one important information — the Robots tackles only the Humans, and the Humans tackles only the Robots.

Now, you are given a list of tackles, each involving two players. Based on this information, find the maximum possible number of Robots or Humans.

Input
The first line contains two integers 𝑁 and 𝑀 (1≤𝑁≤2×105,1≤𝑀≤3×105) — the number of players in the match and the number of tackles occurred during the match respectively.

The next 𝑀 lines will contain two integers 𝑢𝑖,𝑣𝑖(1≤𝑢𝑖,𝑣𝑖≤𝑁) — player 𝑢𝑖 tackled player 𝑣𝑖. Each tackle between two players will be reported at most once.

Output
Print the maximum possible number of Robots or Humans.
5
5 6
3 4
3 2
5 4
5 2
4 1
1 2
5 4
4 3
1 3
3 2
3 5
4 1
1 3
6 6
1 3
1 4
3 6
4 6
4 5
6 2
1 0 
####### RIGHT INP
5
5 6
3 4
3 2
5 4
5 2
4 1
1 2
5 4
4 3
1 3
3 2
3 5
4 1
1 3
6 6
1 3
1 4
3 6
4 6
4 5
6 2
1 0

 */
import java.io.*;
import java.util.*;

public class b_tests {
    public static void main(String args[])throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        StringBuilder print= new StringBuilder();
        int t=Integer.parseInt(st.nextToken());
        while(t-->0){
            st=new StringTokenizer(br.readLine());
            int n=Integer.parseInt(st.nextToken());
            int m=Integer.parseInt(st.nextToken());

            ArrayList<Integer>[] adj=new ArrayList[n+1];

            for (int i=1;i<=n;i++){
                adj[i]=new ArrayList<>();
                
            }
            for (int i=0;i<m;i++){
                st=new StringTokenizer(br.readLine());

                int u=Integer.parseInt(st.nextToken());
                int v=Integer.parseInt(st.nextToken());
                adj[u].add(v);
                adj[v].add(u);



            }
            //human 1. robot 0
            int []track=new int [n+1];
            Arrays.fill(track,-1);
            ArrayDeque<Integer> que=new ArrayDeque<>();
            int ac=0;
            //StringBuilder res=new StringBuilder();

            for (int i=1;i<=n;i++ ){
                if (track[i]!=-1) continue;
                track[i]=1;
                que.add(i);
                int c1=1;
                int c0=0;

                while(!que.isEmpty()){
                    int u=que.poll();

                    for (int v:adj[u]){
                        if (track[v]==-1){
                            track[v]=1-track[u];
                            if (track[v]==0) c0++;
                            else c1++;
                            que.add(v);

                        }
                    }
                }

                ac+=Math.max(c1,c0);


            }

            print.append(ac).append("\n");
        }


        System.out.println(print.toString());

    }
    
}
