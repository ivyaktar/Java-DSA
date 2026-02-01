
import java.util.*;
import java.io.*;
public class g_me {
    public static void main(String args[]) throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        String [] wordlist=new String[n];
        for (int i=0;i<n;i++){
            wordlist[i]=br.readLine();


        }

        ArrayList<Integer>[] adj=new ArrayList[26];
        for (int i=0;i<26;i++) adj[i]=new ArrayList<>();

        
       

        int [] indegree= new int[26];
        Arrays.fill(indegree,-1);
        for (String w:wordlist){
            char [] charc=w.toCharArray();
            

            for (char c:charc ){
                indegree[c-'a']=0;

            }
        }

        for (int i=0;i<n-1;i++){
            if (wordlist[i].length()>wordlist[i+1].length() && wordlist[i].startsWith(wordlist[i+1])) 
                {   System.out.println(-1);
                    return;
                }

            int len=Math.min(wordlist[i].length(),wordlist[i+1].length());
            for (int j=0;j<len;j++){
                char c1=wordlist[i].charAt(j);
                char c2=wordlist[i+1].charAt(j);

                if (c1!=c2){
                    if (!adj[c1-'a'].contains(c2-'a')){
                        adj[c1-'a'].add(c2-'a');
                        indegree[c2-'a']++;
                   
                    }
                    break;
                }

            }


        }
        PriorityQueue<Integer>pq=new PriorityQueue<>();

        for (int i=0;i<26;i++){
            if (indegree[i]==0) pq.add(i);
        }
        StringBuilder sb=new StringBuilder();

        while(!pq.isEmpty()){
            int u=pq.poll();
            sb.append((char)(u+'a'));

            for (int v:adj[u]){
                indegree[v]--;
                if (indegree[v]==0){
                    pq.add(v);
                }
            }
        }

        for (int i=0;i<26;i++){
            if (indegree[i]>0){
                System.out.println(-1);
                return;
            }
        }
        System.out.println(sb.toString());


    }
    
}
