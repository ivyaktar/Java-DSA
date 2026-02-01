/*F. 
In this problem, you are given an integer number 𝑠. You can transform any integer number 𝐴 to another integer number 𝐵 by adding 𝑥 to 𝐴. This 𝑥 is an integer number which is a prime factor of 𝐴 (please note that 1 and 𝐴 are not being considered as a factor of 𝐴). Now, your task is to find the minimum number of transformations required to transform 𝑠 to another integer number 𝑡.

Input
Input starts with an integer 𝑇 (1≤𝑇≤500), denoting the number of test cases.

Each case contains two integers: 𝑠 (1≤𝑠≤100) and 𝑡 (1≤𝑡≤5000).

Output
For each case, print the minimum number of transformations needed. If it's impossible, then print −1.

Example
inputCopy
2
6 12
6 13
outputCopy
2
-1 */

import java.io.*;
import java.util.*;

public class F_tcases {
    static ArrayList<Integer>[] prime=new ArrayList[5001];
    public static void main(String args[]) throws Exception{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        int T= Integer.parseInt(br.readLine());
        StringTokenizer st;

        for (int i=1;i<=5000;i++) prime[i]=new ArrayList<>();
        for (int i=2;i<5000;i++) {
            if (prime[i].isEmpty()){
                for(int j=i+i;j<=5000;j+=i){
                    prime[j].add(i);

                }
            }


        }
        
       
        

        while(T-->0){
            st=new StringTokenizer(br.readLine());
            int s=Integer.parseInt(st.nextToken());
            int t=Integer.parseInt(st.nextToken());
            if (s==t) {System.out.println(0);
                continue;} 

            if(s>t) {System.out.println(-1);
                continue;}

           ArrayDeque<Integer> que =new ArrayDeque<>();
           que.add(s);
                int ans=-1;
           boolean []vis=new boolean[5000];
           int move[]=new int[5000];
           vis[s]=true;


           while(!que.isEmpty()){
             int u=que.poll();

             for(int v:prime[u]){
                int p=u+v;
                if (p<t && !vis[p]){
                    vis[p]=true;
                    move[p]=move[u]+1;
                    que.add(p);
                }
                else if(p==t &&!vis[p]){
                    ans=move[u]+1;
                    vis[p]=true;

                    que.clear();
                    break;

                }
             }


           }


                        

                }
            }
        
        }
        System.out.println(ans);


    }
    
}}
