import java.io.*;
import java.util.*;

public class E {
    public static void main(String [] args)throws IOException { 
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        int T=Integer.parseInt(br.readLine());
        for (int i=0;i<T;i++){
            StringTokenizer st= new StringTokenizer(br.readLine());
            long a= Long.parseLong(st.nextToken());
            long n= Long.parseLong(st.nextToken());
            long mod= Long.parseLong(st.nextToken());

            long r = addmod(a,n,mod);
            System.out.println(r);
        }
    }

    public static long addmod(long a,long n,long mod){

        if (n==0){
            return 0;
        }

        long half= addmod(a,n/2,mod);

        // Use modular exponentiation instead of Math.pow
        long powHalf = modPow(a, n/2, mod);
        long result= (half % mod * ((1 + powHalf) % mod)) % mod; // even n

        if (n%2!=0) {
            long powN = modPow(a, n, mod);
            result = (result + powN) % mod; // odd n
        }

        return result;
    }

    // Fast modular exponentiation
    public static long modPow(long base, long exp, long mod){
        long result = 1;
        base = base % mod;
        while (exp > 0) {
    
            if (exp % 2 == 1) {  // odd
                result = (result * base) % mod;
            } 
            // now exp is treated as even or already decremented if it was odd
            base = (base * base) % mod;
            exp = exp / 2;
        }
        return result;
    }
}
