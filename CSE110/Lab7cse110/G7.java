import java.util.Scanner;
public class G7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("N= ");

        int n=sc.nextInt();
        oneToN(1,n);
        System.out.println();
        System.out.print("N= ");

        n=sc.nextInt();


        nToOne(1,n);
        System.out.println();
        System.out.print("N= ");

        n=sc.nextInt();
        int sum = recursiveSum(1, n);
        System.out.println("Sum: " + sum);
    }
    public static int oneToN(int a,int n){
        if (a>n){
            return n;
        }
        else{
            System.out.print(a + " ");
            return  oneToN(a + 1, n);
        }

    }
    public static int nToOne(int start,int end){
        if (end<start){
            return 0 ;
        }
        else{
            System.out.print(end + " ");
            return  nToOne( start, end-1);
        }

    }
    public static int recursiveSum(int start, int n) {
        if (start > n) {
            return 0; 
        }
        return start + recursiveSum(start + 1, n); 
    }

    
}
