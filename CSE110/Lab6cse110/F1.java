import java.util.Scanner;
public class F1{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print(" array size N =");
        int size= sc.nextInt();
        int []arr=new int[size];
        int [] arr2=new int[size+1];


        
        for (int i=0;i<size;i++){
            System.out.print("Enter a number: ");
            int num=sc.nextInt();
           
            arr[i]=num; 
            System.out.println(i +":"+ num);




        }
        
        System.out.print("Enter another number :");
        int num2=sc.nextInt();
        System.out.println("After resizing the array:");
        for (int i=0;i<arr2.length;i++){
            if (i<arr.length){
            arr2[i]=arr[i];}
            else if (i==arr2.length-1){
                arr2[i]=num2;}
                System.out.print(arr2[i] + " ");
            

            
            }
        //System.out.println("After resizing the array:");
        //for (int i = 0; i < arr2.length; i++) {
               // System.out.print(arr2[i] + " ");
            //}


       

    }
}