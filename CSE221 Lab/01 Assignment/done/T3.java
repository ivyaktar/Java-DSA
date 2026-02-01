package done;
import java.util.*;

public class T3 {
     public void sum(long N){
        System.out.println((N*(N+1))/2);

     }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int test = sc.nextInt();
        T3 obj=new T3();
        for (int i=0;i<test;i++){
            long N=sc.nextLong();
            obj.sum(N);

            


        }


        sc.close();
   

        }

    }

