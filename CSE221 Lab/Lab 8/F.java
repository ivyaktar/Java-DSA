
import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws Exception {
        BufferedReader br= new BufferedReader (new InputStreamReader(System.in));
        int test=Integer.parseInt(br.readLine());
        while(test-->0){

        int n=Integer.parseInt(br.readLine());
        int[][] taskd=new int[n][2];
        StringTokenizer st;

        for (int i=0;i<n;i++){
            st=new StringTokenizer(br.readLine());
            taskd[i][0]=Integer.parseInt(st.nextToken());
            taskd[i][1]=Integer.parseInt(st.nextToken());

        }

        Arrays.sort(taskd,(a,b)-> Integer.compare(a[0],b[0]));

        long cumulative=0;
        long reward=0;
        for (int i=0;i<n;i++){
            cumulative+=taskd[i][0];
            reward+=taskd[i][1]-cumulative;


        }

        System.out.println(reward);

    }
    
    }
}
