import java.io.*;
import java.util.*;

public class D {
    public static void main(String[] args) throws Exception {
       BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
       int n=Integer.parseInt(br.readLine());
       StringTokenizer st;
       
       ArrayList<int[]> timeline= new ArrayList<>();

       for (int i=1;i<=n;i++){
            st=new StringTokenizer(br.readLine());
            int srt=Integer.parseInt(st.nextToken());
            int e=Integer.parseInt(st.nextToken());

            timeline.add(new int[] {srt,e});

       }
       timeline.sort((a,b)-> Integer.compare(a[1],b[1]));

       ArrayList<int[]> output= new ArrayList<>();
       int newend =-1;

       for (int [] time: timeline){

        int s=time[0];
        int e=time[1];

        if ( s>newend){
            newend =e;
            output.add(new int[]{s,e});
        }

       }
       System.out.println(output.size());

       for (int []s:output){
        System.out.println(s[0]+" "+s[1]);
       }

       

    }
}
