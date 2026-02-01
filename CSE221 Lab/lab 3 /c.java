import java.util.*;

public class c{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        
        System.out.println(modPowRecursive(a, b, 107));
    }

    static long modPowRecursive(long base, long pow, long mod) {
        if (pow == 0) return 1; // base case: anything^0 = 1

        long half = modPowRecursive(base, pow / 2, mod); // recursive call for half exponent
        long result = (half * half) % mod;              // square the half result

        if (pow % 2 != 0) {                             // if exponent is odd, multiply by base once more
            result = (result * (base % mod)) % mod;//(a⋅b)mod m=[(a mod m)⋅(b mod m)] mod m
        }

        return result;
    }
}
/*Ah, I see! You’re asking **why we multiply by the base when the exponent is odd** in the recursive modular exponentiation. Let me explain carefully.

---

### **1. What the recursion does**

In `modPowRecursive(base, exp, mod)`, we basically do **exponentiation by squaring**.

* For **any exponent `exp`**, we can write:

[
base^{exp} = base^{exp/2} \cdot base^{exp/2} \quad \text{if `exp` is even}
]

[
base^{exp} = base^{exp/2} \cdot base^{exp/2} \cdot base \quad \text{if `exp` is odd}
]

Why the extra `* base` for odd? Because `exp/2` in integer division **loses the remainder**.

---

### **2. Example with exp = 5**

* 5 in binary: `101`
* Integer division: 5 / 2 = 2

Now check:

[
3^5 = 3^{2 + 2 + 1} = (3^2) \cdot (3^2) \cdot 3
]

* The recursive call for `exp / 2 = 2` computes `3^2`.
* Squaring it gives `3^4`
* But we need `3^5` → **one more multiplication by 3**

That’s why **for odd exponents, we multiply by base one extra time** after squaring.

---

### **3. Step in the code**

```java
if (exp % 2 == 1) {   // if exponent is odd
    result = (result * (base % mod)) % mod;
}
```

* `result` = `(half * half) % mod` → this is `base^(exp - 1)` if `exp` is odd
* Multiply by `base` → now it becomes `base^exp`

---

✅ **Quick rule of thumb:**

* Even exponent → just square the half result
* Odd exponent → square the half result **and multiply by the base once more**

---

If you want, I can **illustrate this with the binary representation method**, showing how each 1-bit triggers multiplication by the base. It makes the “why multiply by base” super intuitive.

Do you want me to do that?
 */


 import java.util.*;
 
public class D{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        
        System.out.println(modPowRecursive(a, b, 107));
    }
 
    static long modPowRecursive(long base, long pow, long mod) {
        if (pow == 0) return 1; // base case: anything^0 = 1
 
        long half = modPowRecursive(base, pow / 2, mod); // recursive call for half exponent
        long result = ((half%mod) * (half%mod)) % mod;              // square the half result
 
        if (pow % 2 != 0) {                             // if exponent is odd, multiply by base once more
            result = ((result%mod) * (base % mod)) % mod;//(a⋅b)mod m=[(a mod m)⋅(b mod m)] mod m
        }
 
        return result;
    }
}