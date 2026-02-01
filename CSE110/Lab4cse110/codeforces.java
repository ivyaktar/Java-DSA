import java.util.Scanner;

public class codeforces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();  // Number of test cases

        for (int test = 0; test < t; test++) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            // Calculate the minimum sum of k distinct odd numbers (1 + 3 + ... + (2k-1))
            int minSum = k * k;

            // Check if n is at least minSum and if n and k have the same parity
            if (n >= minSum ) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

        sc.close();
    }
}
