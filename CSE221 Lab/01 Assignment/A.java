package done;

import java.util.*;
public class A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t= sc.nextInt();
        for (int i=0;i<=t;i++){
            int n=sc.nextInt();
            if (n%2==0){
                System.out.println(n +" is an even number");
               

            }
            else{
                System.out.println(n +" is an odd number");

                    
            }
        }


    }
}
