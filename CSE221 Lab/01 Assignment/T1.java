package done;
import java.util.*;

 public class T1{
    public  void Q1(int n){
        if (n%2==0){
            System.out.println(n+" is an Even number.");
        }
        else{
            System.out.println(n+ " is an Odd number.");


        }

    }



    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        T1 obj = new T1();
        for(int i=1;i<=n;i++){
            int N=sc.nextInt();
            obj.Q1(N);


        }

        sc.close();

}
}
