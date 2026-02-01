import java.util.Scanner;
public class G8{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        reverseDigits(n);
    }
    public static int reverseDigits(int n){
        if (n==0){ // if ami n/10==0 kortam then 1/10 pelei break hoito then 1 ar print hoto na.
            return n;
        }
        else{
            System.out.println(n%10);
            return reverseDigits(n/10);
        }

    }




}