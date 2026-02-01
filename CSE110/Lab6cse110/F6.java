import java.util.Scanner;
public class F6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int len=sc.nextInt();
        double max=Double.MIN_VALUE;
        double min=Double.MAX_VALUE;
        double []arr=new double[len];
        double sum=0;
        double avg=0;
        for (int i=0;i<len;i++){
            System.out.println("Enter a number: ");
            double num=sc.nextDouble();
            arr[i]=num;

        }
        for (int i=0;i<len;i++){
            sum+=arr[i];
            
            if (arr[i]>max){
                max=arr[i];
            }
            if (arr[i]<min){
                min=arr[i];

            }
        }
        avg=sum/(len-1);
        for (int i=0;i<len;i++){
            if (max==arr[i]){
                System.out.printf("Maximum element %.1f found at index %d",max,i); 
                System.out.println();           
            }
            if (min==arr[i]){
                System.out.printf("Minimum element %.1f found at index %d",min,i);
                System.out.println();                 
            }
        }
        System.out.println("Summation: "+sum);
        System.out.println("Average: "+avg);


        
    }
    
}
