import java.util.Scanner;
public class F8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please enter the length of array 1: ");
        int len1=sc.nextInt();
        int []arr1=new int[len1];
        for (int i=0;i<len1;i++){
            System.out.println("Please enter the elements of the arr1: ");
            int num1=sc.nextInt();
            arr1[i]=num1;


        }//arr1[j]={5,3,2,72,8}
        System.out.print("Please enter the length of array 2: ");
        int len2 = sc.nextInt();
        int[] arr2 = new int[len2];
        System.out.println("Please enter the elements of array 2:");
        for (int i = 0; i < len2; i++) {
            arr2[i] = sc.nextInt();
        }
        
     

        int found=0;
        for (int i=0;i<len2;i++){//arr2[i]=5,3,72
            found=0;
            for (int j=0;j<len1;j++){//arr1[j]={5,3,2,72,8}
                if(arr2[i]==arr1[j]){
                    found=1;
                    break;
                    
                }
            }
            if (found==0){
                break;
            }





            
        }
        if(found==1){
            System.out.println("Array 2 is a subset of Array 1. ");
        }
        else{
            System.out.println("Array 2 is not a subset of Array 1. ");


        }




        
    
}
}
    

