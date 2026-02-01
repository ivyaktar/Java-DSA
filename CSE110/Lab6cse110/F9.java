import java.util.Scanner;
public class F9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println(" N= ");
        int len=sc.nextInt();
        int [] arr1=new int[len];
        System.out.println("Original Array: ");
        for (int i=0;i<len;i++){
            System.out.print("Enter number: ");
            int num=sc.nextInt();
            arr1[i]=num;
            System.out.print(arr1[i]);


        }//arr1 = {3 6 1 2 8 5};
        for (int i=0;i<len-1;i++){
            int maxindex=i;
            for (int j=i+1;j<len;j++){
                if (arr1[j]>arr1[i]){
                    if(arr1[j]>arr1[maxindex]){
                    maxindex=j;}


                }
            }
            int temp=arr1[i];
            arr1[i]=arr1[maxindex];
            arr1[maxindex]=temp;

        }
        System.out.println ("Sorted Array : ");
        for (int i=0;i<len;i++){
        
            System.out.print(arr1[i]+" ");


        }



    
    }
}