package done;
/*[4, 2] → both are even → you can swap
[7, 1] → both are odd → you can swap
Example of not allowed swaps:
[2, 7] → one is even, one is odd → cannot swap */

import java.util.*;
public class F {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int size =sc.nextInt();
        int [] arr=new int[size];
        for (int i=0;i<size;i++){
            arr[i]=sc.nextInt();

        }
        boolean changed=true;
        for (;changed==true;){
            changed=false;
        for (int i=0;i+1<size;i++){
            if ((arr[i]%2==0 && arr[i+1]%2==0 )|| (arr[i]%2==1 && arr[i+1]%2==1) ){
                if (arr[i]>arr[i+1]){
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
               changed=true;
                if(i!=0 && ((arr[i-1]>arr[i]) && ((arr[i]%2==0 && arr[i-1]%2==0) || (arr[i]%2==1 && arr[i-1]%2==1))) ){
                    temp=arr[i-1];
                    arr[i-1]=arr[i];
                    arr[i]=temp;
                    changed=true;
                }
                }
            
            }
        
        }
    }
        for (int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
            System.out.println();

        }


    }
    
}
