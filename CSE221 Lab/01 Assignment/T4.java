package done;
//test case
//length of arr
//arr elem
import java.util.Scanner;
public class T4 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int test=sc.nextInt();//3
        for (int i=0;i<test;i++){//1,4,1
            int len = sc.nextInt();//4
            int []arr=new int[len];
            boolean flag=true;

            for (int j=0;j<len;j++){//till 4
              arr[j]=sc.nextInt();// 4 ta integer array te dilam
            }

            //arr done
            for (int k=1;k<len;k++){

                if(arr[k-1]<=arr[k]){
                    flag=true;
                }
                
                else{
                    flag=false;
                    System.out.println("NO");
                    break;
                }
              }
               if(flag){
                System.out.println("YES");
               }
          

        }

    sc.close();
    
}
}
