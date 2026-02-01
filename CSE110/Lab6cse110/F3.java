import java.util.Scanner;
public class F3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the length of the Array: ");
        int len=sc.nextInt();
        int arr1[]=new int[len];
        int arr2[]=new int [len];
        for (int i=0;i<len;i++){
            int num=sc.nextInt();
            System.out.print("Enter a number: ");
            arr1[i]=num;
        }
        System.out.println("Reversed using a new array:");
        for (int i=len-1;i>=0;i--){
            arr2[i]=arr1[i];
            System.out.print(arr2[i]+" ");
        }
        System.out.println();
        System.out.println("Reversed the original array:");
        for (int i=len-1;i>=0;i--){
            
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
    }
    
}
