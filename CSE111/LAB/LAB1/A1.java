import java.util.Scanner;

public class A1 {
    public static void main(String args[]){
        int sum=0;
        int min=Integer.MAX_VALUE;
        int max= Integer.MIN_VALUE;
        double avg=0;
        double c=0;
        boolean oddp=false;
        Scanner sc=new Scanner (System.in);

        for(int i=0;i<10;i++){
            int num=sc.nextInt();
            if (num%2!=0 && num>0){
                oddp=true;
                c++;
                sum+=num;
                if (num<min){
                    min=num;
                }
                if (num>max){
                    max=num;
                }

            }
           
            


        }
        if (c>0){avg=sum/c;}
        if (oddp==false){
            System.out.println("No odd poditive numbers found");
        }
        else{System.out.printf("sum = %d \nMinimum= %d \nMaximum= %d \nAverage= %.2f",sum,min,max,avg);}
    }

        
}