import java.util.Scanner;
public class F5 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("N= ");
        int len=sc.nextInt();
        int[] arr1=new int[len];
        boolean found=false;
        for (int i=0;i<len;i++){
            System.out.print("Enter a number: ");
            int num1=sc.nextInt();
            arr1[i]=num1;
        }
        int num2=sc.nextInt();
        for (int i=0;i<len;i++){
            if (arr1[i]==num2){
                found=true;
                System.out.println(num2+ "is at index "+i);
                break;
            }
            
            
        }
        if (!found){
            System.out.println("Element not found");
        }


    }
    
}
