/*
In this problem, there are N courses in the curriculum and M requirements of the form "Course A has to be completed before course B".

Your task is to find an order in which you can complete the courses. If there are multiple valid order, you may print any of them. If no such sequence exists, then print −1.

Input
The first line contains two integers 𝑁,𝑀 (1≤𝑁≤2×105,1≤𝑀≤3×105) — the number of courses and total requirements.

The next 𝑀 lines will contain two integers 𝐴𝑖,𝐵𝑖(1≤𝐴𝑖,𝐵𝑖≤𝑁) — Course A has to be completed before course B.

Output
Print an order in which you can complete the courses. Please note, that there could be multiple correct sequences. You can print any valid order that includes all the courses.

If there is no valid sequence, print −1.

Examples
inputCopy
5 4
2 4
2 5
4 3
1 5
outputCopy
2 4 3 1 5
inputCopy
8 8
6 4
6 2
4 2
2 1
1 7
7 5
5 8
8 3
outputCopy
6 4 2 1 7 5 8 3
inputCopy
2 1
1 2
outputCopy
1 2
inputCopy
4 6
1 2
1 3
4 1
2 3
2 4
4 3
outputCopy
-1 

test cases:
4
5 4
2 4
2 5
4 3
1 5
8 8
6 4
6 2
4 2
2 1
1 7
7 5
5 8
8 3
2 1
1 2
4 6
1 2
1 3
4 1
2 3
2 4
4 3


 ## ArrayList<int[]>[] adj =new ArrayList[n+1];   --->     adj[u].add(new int[]{v, w});//{v,dummy weight}

   ## ArrayList<Integer>[] adj = new ArrayList[n+1]; --->     adj[u].add(v); // ✅ fixed

*/

import java.io.*;
import java.util.*;

public class A_t{
public static void main(String args[]) throws Exception{
    BufferedReader br= new BufferedReader (new InputStreamReader(System.in)); //scanner class er replacement
    StringBuilder out=new StringBuilder();

    int T=Integer.parseInt(br.readLine().trim());//jokhon one single digit ekta line e read korbe tokens lagbena

    while(T-->0){
        StringTokenizer st= new StringTokenizer(br.readLine());// takes a whole line cut every digit into string tokens
        int n=Integer.parseInt(st.nextToken());//convert those string tokens into integer
        int m=Integer.parseInt(st.nextToken());
        ArrayList<Integer>[] adj =new ArrayList[n+1];
        for (int i=1;i<=n;i++){
            adj[i]=new ArrayList<>();
        }
        int [] in=new int[n+1];
        for (int i=1;i<=m;i++){
            st= new StringTokenizer(br.readLine());// takes a whole new single line cut every digit into string tokens

            int u=Integer.parseInt(st.nextToken());
            int v=Integer.parseInt(st.nextToken());
            adj[u].add(v);
            in[v]++;
        }

        ArrayDeque<Integer> que= new ArrayDeque<>();

        for (int i=1;i<=n;i++){
            if (in[i]==0){
                que.add(i);
            }
                
        }


        StringBuilder res=new StringBuilder();
        int count=0;

        while(!que.isEmpty()){
            int u=que.poll();
            res.append(u).append(" ");
            count++;

            for (int v:adj[u]){
                in[v]--;
                if (in[v]==0){
                    que.add(v);
                }

            }

        }
        if (count!=n){
            out.append("-1\n");

        }
        else{
            out.append(res.toString().trim()).append('\n');
        }

    }
    System.out.print(out.toString());



}
}









