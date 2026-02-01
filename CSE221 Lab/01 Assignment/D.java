package done;
import java.util.*;
public class D {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for (int i=0;i<t;i++){
            int size=sc.nextInt();
            int []arr=new int[size];
            for (int j=0;j<size;j++){
                arr[j]=sc.nextInt();
                
            }
            boolean flag=true;
            for (int k=0;k<size-1;k++){
                flag=false;
                if (arr[k]<=arr[k+1]) flag=true;
                else {System.out.println("NO"); break;}
            } 
            if (flag) System.out.println("YES");


        }

    }
    
}
