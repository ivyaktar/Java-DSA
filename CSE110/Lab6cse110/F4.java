import java.util.Scanner;
public class F4 {
    public static void main(String args[]){
        Scanner sc=new Scanner (System.in);
        System.out.print("N = ");
        int len=sc.nextInt();
        int [] arr1=new int[len];
        
        for (int i=0;i<len;i++){
            int num=sc.nextInt();
            arr1[i]=num;}
        System.out.print("Original array: ");
        for (int i=0;i<len;i++){
            System.out.print(arr1[i]+" ");}
        System.out.println();   
        for (int i=0;i<len;i++){
            if (arr1[i]>0){
                arr1[i]=1;
            }
            else if(arr1[i]<0){
                arr1[i]=0;
            }
            else{
                arr1[i]=0;
            }


        }
        System.out.println("After modifying:");
        for (int i=0;i<len;i++){
            System.out.print(arr1[i]+" ");


        }
        System.out.println();   
    }

    
}
 