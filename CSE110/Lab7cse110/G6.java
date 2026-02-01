import java.util.Scanner;
public class G6 {
    public static void main(String[] args) {
        double t = calcTax(16,20000);
        System.out.println(t);
        calcYearlyTax();

        
    }
    public static double calcTax(int age,int tk){
        int tax=0;
        if (age<18 || tk<10000){
            return 0;
        }
        else if (10000<tk && tk<20000){
            tax=tk*7/100;
            return tax;


        }
        else{
            tax=tk*14/100;
            return tax;
        }

    }
    public static void calcYearlyTax(){
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        int sum=0;

        for (int i=1;i<=12;i++){
            int tk=sc.nextInt();
            double tax = calcTax(age,tk);
            sum+=tax;
            System.out.println("Month"+i+ " tax: "+tax);

        }
        
        System.out.println("Total Yearly Tax: "+sum);

    }
}
