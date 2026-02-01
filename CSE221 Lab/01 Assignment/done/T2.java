package done;
/*import java.util.*;

public class T2 {
    public void Q2(double a,double b,String op){
        if (op.equals("+")){
            System.out.printf("%.6f%n",a+b);
        }
        else if (op.equals("-")){
            System.out.printf("%.6f%n",a-b);
        }
        else if (op.equals("/")){
            System.out.printf("%.6f%n",a/b);
        }
        else if (op.equals("*")){
            System.out.printf("%.6f%n",a*b);
        }

    }
    

    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        T2 obj = new T2();
        for(int i=1;i<=N;i++){
            String k = sc.next();
            double a=sc.nextDouble();
            String op = sc.next();
            double b=sc.nextDouble();
            obj.Q2(a,b,op);


        }

        sc.close();



}
}*/
import java.util.*;

public class T2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            String word = sc.next();   // read and ignore "calculate"
            double a = sc.nextDouble();
            String op = sc.next();
            double b = sc.nextDouble();

            double result = 0;

            if (op.equals("+")) {
                result = a + b;
            } else if (op.equals("-")) {
                result = a - b;
            } else if (op.equals("*")) {
                result = a * b;
            } else if (op.equals("/")) {
                result = a / b;
            }

            System.out.printf("%.6f%n", result);
        }

        sc.close();
    }
}
