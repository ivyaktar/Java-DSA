
import java.util.Scanner;


public class G4 {
    public static void main(String[] args) {
        boolean check = isPrime(7);
        System.out.println(check);
        check = isPerfect(6);
        System.out.println(check);

        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();

        int result = special_sum(n);
        System.out.println(result);



    }
    public static boolean isPrime(int num){
        int div=0;
        for (int i=1;i<=num;i++){
            if (num%i==0){
                div++;
            }    
        }
        if (div==2){
            return true;
        }
        else{return false;}
    }
    public static boolean isPerfect(int n){
        int sum=0;
        for (int i=1;i<n;i++){
            if (n%i==0){
                sum+=i;
            }

        }
        if (sum==n){
            return true;
        }
        else{return false;}
    }
    public static int special_sum(int num){
        int sum=0;
        for (int i=0;i<=num;i++){
            if (isPrime(i)||isPerfect(i)){
                sum+=i;

            }
        }
        return sum;

        
    }
}
    

