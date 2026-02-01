public class RecursionExamples01 {

    // Example 01: Printing 1 to 4
    public static void show1to4(int i) {
        if (i > 4) {
            return;
        } else {
            System.out.println(i);
            show1to4(i + 1);
        }
    }

    // Example 02: Printing 4 to 1
    public static void show4to1(int i) {
        if (i == 0) {
            return;
        } else {
            System.out.println(i);
            show4to1(i - 1);
        }
    }

    public static void show4to1ReverseOrder(int i) {
        if (i > 4) {
            return;
        } else {
            show4to1ReverseOrder(i + 1);
            System.out.println(i);
        }
    }

    // Example 03: Summation from 1 to N using Recursion
    public static int sum1toN(int i, int n) {
        if (i == n) {
            return n;
        } else {
            return i + sum1toN(i + 1, n);
        }
    }

    // Example 04: Factorial using loop
    public static int factLoop(int n) {
        int result = 1;
        while (n > 0) {
            result *= n;
            n -= 1;
        }
        return result;
    }

    // Example 04: Factorial using recursion
    public static int factRec(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * factRec(n - 1);
        }
    }

    // Example 05: Fibonacci using loop
    public static int getNthFibonacci(int n) {
        if (n == 0) return 0;
        else if (n == 1) return 1;
        else if (n > 1) {
            int n1 = 0, n2 = 1, fib_sum = 0;
            for (int i = 2; i <= n; i++) {
                fib_sum = n1 + n2;
                n1 = n2;
                n2 = fib_sum;
            }
            return n2;
        } else return -1;
    }

    // Example 05: Fibonacci using recursion
    public static int getNthFibonacciRecursive(int n) {
        if (n == 0) return 0;
        else if (n == 1) return 1;
        else return getNthFibonacciRecursive(n - 1) + getNthFibonacciRecursive(n - 2);
    }

    public static void main(String[] args) {

        // Example 01
        System.out.println("Using Loop");
        int i = 1;
        while (i <= 4) {
            System.out.println(i);
            i++;
        }

        System.out.println("Using Recursion");
        show1to4(1);

        // Example 02
        System.out.println("Using Loop");
        i = 4;
        while (i > 0) {
            System.out.println(i);
            i--;
        }

        System.out.println("Using Recursion");
        show4to1(4);

        System.out.println("Using Recursion (Reverse Order)");
        show4to1ReverseOrder(1);

        // Example 03
        System.out.println("Using Loop");
        int N = 5;
        int sum = 0;
        i = 1;
        while (i <= N) {
            sum += i;
            i++;
        }
        System.out.println(sum);

        System.out.println("Using Recursion");
        int x = sum1toN(1, 5);
        System.out.println(x);

        // Example 04
        System.out.println("Factorial using Loop");
        System.out.println(factLoop(4));

        System.out.println("Factorial using Recursion");
        System.out.println(factRec(4));

        // Example 05
        int[] fibInputs = {4, 6, 8};
        
        for (int i1 = 0; i1 < fibInputs.length; i1++) {
            int n = fibInputs[i1];
            System.out.println(n + "th Fibonacci number is: " + getNthFibonacci(n));
        }
        
        for (int i2 = 0; i2 < fibInputs.length; i2++) {
            int n = fibInputs[i2];
            System.out.println(n + "th Fibonacci number is: " + getNthFibonacciRecursive(n));
        }
    }
}
