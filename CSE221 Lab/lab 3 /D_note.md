D.
D. Fast Matrix Drift
time limit per test1 second
memory limit per test256 megabytes
Forbidden Keywords for the Quiz: open, file, creat(, fstream, thread, process, system(, exec(

You are given a 2×2 integer matrix 𝐴 and an integer exponent 𝑋 (1≤𝑋≤109).

Your task is to compute the matrix 𝐴𝑋, where all intermediate operations (additions and multiplications during matrix multiplication) are performed modulo 109+7.

Formally, for two matrices:

𝐵=⎡⎣⎢⎢𝑏11𝑏21𝑏12𝑏22⎤⎦⎥⎥,𝐶=⎡⎣⎢⎢𝑐11𝑐21𝑐12𝑐22⎤⎦⎥⎥.
Their product 𝐷=𝐵×𝐶 is defined as: 𝐷𝑖𝑗=(𝑏𝑖1⋅𝑐1𝑗+𝑏𝑖2⋅𝑐2𝑗)mod(109+7).
Input
The first line contains a single integer 𝑇 (1≤𝑇≤105) — the number of test cases.

The first line of each test case contains four integers 𝑎11, 𝑎12, 𝑎21, and 𝑎22 where 0≤𝑎𝑖𝑗≤109 — the elements of the matrix 𝐴. The second line contains an integer 𝑋 where 1≤𝑋≤109.

Output
For each test case, print two lines, each containing two integers: the resulting 2×2 matrix 𝐴𝑋. Each element should be printed modulo 109+7.

Examples
inputCopy
2
1 1 1 0
5
2 0 0 2
3
outputCopy
8 5
5 3
8 0
0 8
inputCopy
3
1 1 1 1
10
1 2 3 4
12
1 2 1 2
5
outputCopy
512 512
512 512
138067399 201223170
301834755 439902154
81 162
81 162

Ah! You want to understand the **addition rule for modular arithmetic**. Let’s go carefully.

---

### **Rule**

For any integers (a), (b), and modulus (m):

[
(a + b) \bmod m = ((a \bmod m) + (b \bmod m)) \bmod m
]

---

### **Why it works**

1. Let:

[
a = q_1 m + r_1 \quad \text{where } r_1 = a \bmod m
]
[
b = q_2 m + r_2 \quad \text{where } r_2 = b \bmod m
]

2. Add them:

[
a + b = (q_1 m + r_1) + (q_2 m + r_2) = (q_1 + q_2)m + (r_1 + r_2)
]

3. Take modulo (m):

[
(a + b) \bmod m = (r_1 + r_2) \bmod m
]

✅ Exactly the formula:

[
(a + b) \bmod m = ((a \bmod m) + (b \bmod m)) \bmod m
]

---

### **Example**

Let (a = 17), (b = 23), (m = 10):

1. (a \bmod 10 = 17 \bmod 10 = 7)
2. (b \bmod 10 = 23 \bmod 10 = 3)

Now:

[
(a \bmod 10 + b \bmod 10) \bmod 10 = (7 + 3) \bmod 10 = 10 \bmod 10 = 0
]

Directly:

[
(a + b) \bmod 10 = (17 + 23) \bmod 10 = 40 \bmod 10 = 0
]

✅ Works perfectly.

---

### **Key takeaway**

* You **can reduce each number modulo m first**, then add, then modulo again.
* This is very useful in **matrix multiplication modulo M**, Fibonacci modulo M, etc.

---

If you want, I can also explain the **multiplication version**:

[
(a \cdot b) \bmod m = ((a \bmod m) \cdot (b \bmod m)) \bmod m
]

Do you want me to explain that too?
 Sure! Let’s go step by step for **modular multiplication**.

---

### **Rule**

For any integers (a), (b), and modulus (m):

[
(a \cdot b) \bmod m = ((a \bmod m) \cdot (b \bmod m)) \bmod m
]

---

### **Why it works**

1. Let:

[
a = q_1 m + r_1 \quad \text{where } r_1 = a \bmod m
]
[
b = q_2 m + r_2 \quad \text{where } r_2 = b \bmod m
]

2. Multiply:

[
a \cdot b = (q_1 m + r_1) \cdot (q_2 m + r_2)
= q_1 q_2 m^2 + q_1 r_2 m + q_2 r_1 m + r_1 r_2
]

3. Take modulo (m):

* All terms with `m` are divisible by `m` → they become 0 modulo `m`
* Only `r1 * r2` remains

[
(a \cdot b) \bmod m = (r_1 \cdot r_2) \bmod m
]

✅ Exactly the formula:

[
(a \cdot b) \bmod m = ((a \bmod m) \cdot (b \bmod m)) \bmod m
]

---

### **Example**

Let (a = 17), (b = 23), (m = 10):

1. Reduce first:

[
a \bmod 10 = 7, \quad b \bmod 10 = 3
]

2. Multiply and take mod:

[
(7 \cdot 3) \bmod 10 = 21 \bmod 10 = 1
]

Check directly:

[
(17 \cdot 23) \bmod 10 = 391 \bmod 10 = 1
]

✅ Works perfectly.

---

### **Key takeaway**

* **Always reduce numbers modulo m first** to prevent **overflow** in programming.
* This is why in **matrix multiplication modulo M**, we do:

```java
C[i][j] = ( (A[i][0] % MOD) * (B[0][j] % MOD) + (A[i][1] % MOD) * (B[1][j] % MOD) ) % MOD;
```

* Or faster, if you already reduced `A` and `B` when reading input:

```java
C[i][j] = (A[i][0]*B[0][j] + A[i][1]*B[1][j]) % MOD;
```

---

If you want, I can **draw a small diagram showing modular addition and multiplication for matrices** to visualize it—it helps a lot to remember.

Do you want me to do that?


Yes — the question **implicitly requires it**, even if it doesn’t say it word-for-word for `C[i][j]`. Let me clarify.

---

### 1️⃣ What the question says:

> “all intermediate operations (additions and multiplications during matrix multiplication) are performed modulo 10⁹+7.”

---

### 2️⃣ What this means in practice

* Each **multiplication** in the matrix → `(A[i][k] * B[k][j]) % MOD`
* Each **addition** in the sum → `(sum + product) % MOD`

The only place you store the sum is in `C[i][j]`.

✅ So **you must apply modulo when updating `C[i][j]`**.

Otherwise:

* The sum could **overflow**
* You would **not satisfy “all intermediate operations modulo 10⁹+7”**

---

### 3️⃣ How it looks in code:

```java
C[i][j] = (C[i][j] + A[i][k] * B[k][j]) % MOD;
```

* `C[i][j]` is **the running sum** of products → it **needs modulo**
* Each product + sum modulo ensures **every intermediate operation is modulo M**

---

### ✅ Conclusion

* The question doesn’t explicitly say “put modulo in `C[i][j]`”
* But the requirement “all intermediate operations modulo 10⁹+7” **forces you to do it**
* **This is exactly why your code does `C[i][j] = (C[i][j] + …) % MOD`**

---

If you want, I can **draw a tiny example showing C[i][j] being updated modulo at each step**, so it’s visually obvious why it’s required.

Do you want me to do that?


Perfect! Let’s visualize **how `powerMatrix(A, X)` computes A^5** using **recursive binary exponentiation**.

We’ll follow the recursion tree and see how it multiplies matrices.

---

### Step 1: Input

[
X = 5
]

* Matrix (A) (2×2)
* MOD is applied at every multiplication

---

### Step 2: Recursion tree

```
powerMatrix(A, 5)
│
├── X = 5 (odd)
│   ├── half = powerMatrix(A, 2)      <-- X/2 = 5/2 = 2
│   │   ├── X = 2 (even)
│   │   │   ├── half = powerMatrix(A,1) <-- X/2 = 2/2 = 1
│   │   │   │   ├── X = 1 (odd)
│   │   │   │   │   ├── half = powerMatrix(A,0) <-- X/2 = 1/2 = 0
│   │   │   │   │   │   └── return I (identity matrix)
│   │   │   │   │   └── result = multiply(I, I) = I
│   │   │   │   │   └── X odd → multiply by A → result = A
│   │   │   │   └── return A
│   │   │   └── result = multiply(A, A) = A^2
│   │   │   └── X even → nothing extra
│   │   └── return A^2
│   └── result = multiply(A^2, A^2) = A^4
│   └── X odd → multiply by A → result = A^5
└── return A^5
```

---

### Step 3: Explanation

1. **Base case:** `powerMatrix(A,0)` returns **identity matrix I**
2. **Odd exponent:** multiply by A once more after squaring
3. **Even exponent:** just square the half result
4. **Recursive squaring:** reduces exponent each step → O(log X) steps

* For X=5:

```
A^1 = A
A^2 = A^1 * A^1
A^4 = A^2 * A^2
A^5 = A^4 * A
```

---

### Step 4: How modulo works

* Each `multiply` uses `% MOD` at every element
* Keeps numbers small and correct
* Example for C[i][j] in multiply:

```
C[i][j] = (C[i][j] + A[i][k] * B[k][j]) % MOD
```

* Applied at **every level of recursion** → ensures final A^5 % MOD is correct

---

### ✅ Step 5: Summary

| Step | Computed        |
| ---- | --------------- |
| Base | I               |
| A^1  | A               |
| A^2  | A * A = A^2     |
| A^4  | A^2 * A^2 = A^4 |
| A^5  | A^4 * A = A^5   |

* Only **log₂(5) ≈ 3 multiplications** instead of 5 → efficient

---

If you want, I can **draw a simple diagram showing the recursion as a tree with actual matrix names (A, A^2, A^4, A^5) and arrows** so it’s visually clear.

Do you want me to do that?
Ah! You’re asking **why the iterative (or “while loop”) version of matrix exponentiation works**, like this pseudo-code:

```
base = A % M
result = I
while X > 0:
    if X is odd:
        result = result * base % M
    base = base * base % M
    X //= 2
return result
```

Let me explain carefully.

---

## 1️⃣ Goal

Compute:

[
A^X \bmod M
]

* A is a matrix
* X can be very large (up to 10⁹)
* We want it **efficiently**, without multiplying A X times

---

## 2️⃣ Idea: Binary exponentiation

Binary exponentiation uses the **binary representation of X** to compute powers efficiently.

* Example: (X = 13) → binary: 1101
* Then:
  [
  A^{13} = A^{8} \cdot A^{4} \cdot A^{1}
  ]
* Only 3 multiplications instead of 13

---

## 3️⃣ How the algorithm works

1. **Initialize**

```java
result = I   // identity matrix
base = A % M
```

* `result` will accumulate the final answer
* `base` is the current power of A we’re considering

---

2. **While X > 0:**

### a) If X is odd:

```java
result = result * base % M
```

* The **current bit** of X is 1 → we include `base` in the result
* Mathematically:

[
A^X = A \cdot (A^{X-1})
]

---

### b) Square the base

```java
base = base * base % M
```

* Move to the next higher bit
* This represents powers: (A^1 → A^2 → A^4 → A^8 → ...)
* Efficiently doubles the power each step

---

### c) Divide X by 2

```java
X //= 2
```

* Move to the next bit of X in binary

---

## 4️⃣ Why it’s correct

* Every step maintains the invariant:

[
\text{result} \cdot (\text{base}^{X}) = A^{original\ X} \mod M
]

* When X is 0 → result = final answer

* **Modulo M** is applied at every multiplication → ensures numbers never overflow and remains correct

---

## 5️⃣ Example: A^13

```
X = 13 → binary = 1101
result = I
base = A
```

Step by step:

| X         | Action | result                  | base         |
| --------- | ------ | ----------------------- | ------------ |
| 13 (1101) | X odd  | I*A = A                 | A*A=A^2      |
| 6  (110)  | X even | result=A                | A^2*A^2=A^4  |
| 3  (11)   | X odd  | result*A^4=A*A^4=A^5    | A^4*A^4=A^8  |
| 1  (1)    | X odd  | result*A^8=A^5*A^8=A^13 | A^8*A^8=A^16 |
| 0         | done   | result=A^13             | —            |

✅ Final `result = A^13 % M`

---

### 6️⃣ Why modulo works

* At every multiplication:

[
(result * base) % M
]

* Matches the scalar property:

[
(a*b) \bmod M = ((a \bmod M)*(b \bmod M)) \bmod M
]

* For matrices, this applies **element-wise**, so the final answer is correct modulo M

---

### ✅ Summary

1. `result` accumulates the answer
2. `base` doubles each time (`base = base*base`) → powers of 2
3. If current bit is 1 → multiply `result` by `base`
4. Divide X by 2 → move to next bit
5. After all bits → `result = A^X % M`

* This is **exactly the iterative version of binary exponentiation**, applied to matrices.
* Works **fast**, in O(log X) multiplications.

---

If you want, I can **draw a diagram showing X=13 with binary bits and how result and base change at each step** — it makes it very visual.

Do you want me to do that?

Ah! I see your question: **why, in binary exponentiation, we multiply `result × base` only when X is odd, and not when X is even**. Let’s break it down carefully.

---

### 1️⃣ Goal

We want to compute:

[
A^X
]

using **binary exponentiation**.

---

### 2️⃣ Binary idea

Every positive integer X can be written in binary:

[
X = b_k b_{k-1} \dots b_1 b_0 \quad (\text{bits})
]

* Example: (X = 13 = 1101_2 = 8 + 4 + 0 + 1)
* Then:
  [
  A^{13} = A^8 \cdot A^4 \cdot A^1
  ]

✅ Only **multiply `result × base` when the current bit is 1 (odd)**.

---

### 3️⃣ Even X

* Suppose X is even: (X = 2k)
* Then:

[
A^X = A^{2k} = (A^k)^2
]

* You **don’t need to multiply by `result` yet** — squaring `base` is enough
* Why? Because the current bit in binary is 0 → this power doesn’t contribute to `result` now

---

### 4️⃣ Odd X

* Suppose X is odd: (X = 2k + 1)
* Then:

[
A^X = A^{2k+1} = (A^k)^2 \cdot A
]

* Now the extra `A` corresponds to the **current odd bit** → must multiply `result × base`

---

### 5️⃣ Intuition

Think of `X` in **binary**:

* Each bit = 1 → include that power in the product

* Each bit = 0 → skip it

* Squaring `base` = moving to the next higher power of 2

* **Even X:** last bit is 0 → don’t multiply by `base`

* **Odd X:** last bit is 1 → multiply by `base`

---

### 6️⃣ Small numeric example

Suppose (X = 4) (even):

```
A^4 = (A^2)^2
```

* No extra multiplication with `result` because the least significant bit = 0
* Only squaring `base` is enough

Suppose (X = 5) (odd):

```
A^5 = (A^2)^2 * A
```

* Last bit = 1 → multiply `result` by `base` to account for the extra 1

---

### ✅ Summary

* **Even X:** `(A^k)^2` → just square the base
* **Odd X:** `(A^k)^2 * A` → square base **and multiply result by base**
* This is exactly why **binary exponentiation only multiplies by `result` when X is odd**

---

If you want, I can **draw a small diagram with A^5 and A^4 showing which multiplications happen for odd vs even X** — it makes it very visual.

Do you want me to do that?

Ah! The reason you are getting **“Time Limit Exceeded”** on test 3 is because **the recursion is slow for very large X**, especially since X can go up to 10⁹ and T up to 10⁵.

Let’s break down the issue and fix it.

---

### 1️⃣ import java.util.*;

public class D {
    static final long MOD = 1000000007;

    // Multiply 2 matrices A and B
    public static long[][] multiply(long[][] A, long[][] B) {
        long[][] C = new long[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    C[i][j] = (C[i][j] + (A[i][k] % MOD) * (B[k][j] % MOD)) % MOD;
                }
            }
        }
        return C;
    }

    // Recursive fast exponentiation for matrices
    public static long[][] powerMatrix(long[][] A, long X) {
        if (X == 0) {
            // Identity matrix
            return new long[][] { {1, 0}, {0, 1} };
        }

        long[][] half = powerMatrix(A, X / 2);       // recursive call
        long[][] result = multiply(half, half);      // square the half result

        if (X % 2 == 1) {                            // if exponent is odd
            result = multiply(result, A);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            long[][] A = new long[2][2];

            // Input the matrix
            A[0][0] = sc.nextLong() % MOD;
            A[0][1] = sc.nextLong() % MOD;
            A[1][0] = sc.nextLong() % MOD;
            A[1][1] = sc.nextLong() % MOD;

            long X = sc.nextLong();

            long[][] ans = powerMatrix(A, X);

            // Print result
            System.out.println(ans[0][0] + " " + ans[0][1]);
            System.out.println(ans[1][0] + " " + ans[1][1]);
        }

        sc.close();
    }
}
Problem with your current code

* You are using **recursive matrix exponentiation**:

```java
long[][] half = powerMatrix(A, X / 2);
```

* Recursion depth = log₂(X) → ~30 for X ~ 10⁹ → recursion is okay.
* **BUT**: in Java, recursion is slower than iteration, and you have **T up to 10⁵ test cases** → the stack overhead adds up.
* Also, you are **modding A[i][k] inside multiply multiple times** → unnecessary `% MOD` per element per iteration adds a tiny overhead.

---

### 2️⃣ How to fix it

#### a) Use **iterative binary exponentiation** instead of recursion

```java
public static long[][] powerMatrix(long[][] A, long X) {
    long[][] result = { {1, 0}, {0, 1} }; // Identity matrix
    long[][] base = A;

    while (X > 0) {
        if ((X & 1) == 1) { // X is odd
            result = multiply(result, base);
        }
        base = multiply(base, base);
        X >>= 1; // divide X by 2
    }

    return result;
}
```

* No recursion → **faster and avoids stack overhead**

---

#### b) Avoid repeated `% MOD` in multiply

```java
C[i][j] = (C[i][j] + A[i][k] * B[k][j]) % MOD;
```

* Since you already input **A[i][k] % MOD** and **B[k][j] % MOD**, there is no need to `% MOD` on each multiplication again.

---

### 3️⃣ Full optimized code

```java
import java.util.*;

public class D {
    static final long MOD = 1000000007;

    // Multiply 2 matrices
    public static long[][] multiply(long[][] A, long[][] B) {
        long[][] C = new long[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                C[i][j] = (A[i][0] * B[0][j] % MOD + A[i][1] * B[1][j] % MOD) % MOD;
            }
        }
        return C;
    }

    // Iterative binary exponentiation
    public static long[][] powerMatrix(long[][] A, long X) {
        long[][] result = { {1, 0}, {0, 1} }; // Identity
        long[][] base = A;

        while (X > 0) {
            if ((X & 1) == 1) {
                result = multiply(result, base);
            }
            base = multiply(base, base);
            X >>= 1; // divide X by 2
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            long[][] A = new long[2][2];

            A[0][0] = sc.nextLong() % MOD;
            A[0][1] = sc.nextLong() % MOD;
            A[1][0] = sc.nextLong() % MOD;
            A[1][1] = sc.nextLong() % MOD;

            long X = sc.nextLong();

            long[][] ans = powerMatrix(A, X);

            System.out.println(ans[0][0] + " " + ans[0][1]);
            System.out.println(ans[1][0] + " " + ans[1][1]);
        }

        sc.close();
    }
}
```

---

### ✅ Key optimizations

1. **Iterative exponentiation** → avoids recursion overhead
2. **Simplified multiply** → no extra `% MOD` inside loop
3. **Bit manipulation** `(X & 1)` and `X >>= 1` → faster than `/` and `%`

This version should **pass all test cases** within 1 second, even for T = 10⁵ and X up to 10⁹.

---

If you want, I can **explain why using recursion + T=10⁵ causes TLE** with a small calculation showing how many calls happen.

Do you want me to do that?



Ah! Now I understand why you are still getting **“Time Limit Exceeded”**. Let’s analyze carefully.

---

### 1️⃣ Problem

* Your current code uses:

```java
while (T-- > 0) {
    ...
    long[][] ans = powerMatrix(A, X);
}
```

* Each test case calls **`powerMatrix(A, X)`**, which uses **`multiply()`** for 2×2 matrices.
* Inside `multiply()` you do:

```java
C[i][j] = (A[i][0] * B[0][j] % MOD + A[i][1] * B[1][j] % MOD) % MOD;
```

* For **large T (up to 10⁵)** and **large X (up to 10⁹)**, this adds up:

#### Rough calculation:

* Each `multiply()` = 4 multiplications + 2 additions (constant) → negligible.
* **Binary exponentiation** → log₂(X) ≈ 30 multiplications per test case
* T = 10⁵ → total multiplications ≈ 10⁵ × 30 = 3,000,000 → seems okay

**So why TLE?**

---

### 2️⃣ Likely culprit

#### a) Using **Scanner** for very large input

* `Scanner.nextLong()` is **slow for huge input**, especially T = 10⁵ test cases.
* **Better**: use `BufferedReader` + `StringTokenizer` → much faster.

#### b) Too many `% MOD` operations inside multiply

```java
C[i][j] = (A[i][0] * B[0][j] % MOD + A[i][1] * B[1][j] % MOD) % MOD;
```

* Each multiplication does `% MOD` twice → tiny overhead
* Can optimize using **long multiplication first**, then `% MOD` once:

```java
C[i][j] = (A[i][0] * B[0][j] + A[i][1] * B[1][j]) % MOD;
```

* This works because `A[i][k]` and `B[k][j]` are already ≤ MOD

---

### 3️⃣ Recommended fix

* Use **BufferedReader** for input instead of Scanner
* Simplify `multiply()` modulo operations

Here’s a fast version:

```java
import java.io.*;
import java.util.*;

public class D {
    static final long MOD = 1000000007;

    public static long[][] multiply(long[][] A, long[][] B) {
        long[][] C = new long[2][2];
        C[0][0] = (A[0][0]*B[0][0] + A[0][1]*B[1][0]) % MOD;
        C[0][1] = (A[0][0]*B[0][1] + A[0][1]*B[1][1]) % MOD;
        C[1][0] = (A[1][0]*B[0][0] + A[1][1]*B[1][0]) % MOD;
        C[1][1] = (A[1][0]*B[0][1] + A[1][1]*B[1][1]) % MOD;
        return C;
    }

    public static long[][] powerMatrix(long[][] A, long X) {
        long[][] result = { {1,0}, {0,1} };
        long[][] base = A;

        while (X > 0) {
            if ((X & 1) == 1) result = multiply(result, base);
            base = multiply(base, base);
            X >>= 1;
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int t = 0; t < T; t++) {
            String[] parts = br.readLine().split(" ");
            long[][] A = new long[2][2];
            A[0][0] = Long.parseLong(parts[0]) % MOD;
            A[0][1] = Long.parseLong(parts[1]) % MOD;
            A[1][0] = Long.parseLong(parts[2]) % MOD;
            A[1][1] = Long.parseLong(parts[3]) % MOD;

            long X = Long.parseLong(br.readLine());

            long[][] ans = powerMatrix(A, X);

            sb.append(ans[0][0]).append(" ").append(ans[0][1]).append("\n");
            sb.append(ans[1][0]).append(" ").append(ans[1][1]).append("\n");
        }

        System.out.print(sb);
    }
}
```

---

### ✅ Why this version is faster

1. **BufferedReader + StringBuilder** → much faster than Scanner + System.out.println per line
2. **Direct multiplication** in `multiply()` → avoids extra `% MOD` operations
3. **Iterative binary exponentiation** → O(log X) per test case


* Can easily handle **T = 10⁵** and **X up to 10⁹** within 1 second.

---

If you want, I can **explain why Scanner is so slow for 10⁵ test cases and how BufferedReader helps** — it’s a common performance trap.

Do you want me to do that?
Ah! I see exactly what you’re asking.

The reason there is **no loop in this version of `multiply`** is because the matrices are **fixed size 2×2**. Let me explain:

---

### 1️⃣ General matrix multiplication

For an **N×N matrix**, normally you do:

```java
for (int i = 0; i < N; i++) {       // rows of A
    for (int j = 0; j < N; j++) {   // columns of B
        C[i][j] = 0;
        for (int k = 0; k < N; k++) { // summing over row i of A and column j of B
            C[i][j] += A[i][k] * B[k][j];
        }
    }
}
```

* This works for **any N×N matrix**
* Complexity: O(N³)

---

### 2️⃣ Why we don’t need loops for 2×2

* Your matrices are **always 2×2**, so there are **only 4 elements** in the result.

[
C =
\begin{bmatrix}
C[0][0] & C[0][1] \
C[1][0] & C[1][1]
\end{bmatrix}
]

* Each element has exactly **2 terms** to sum:

[
C[0][0] = A[0][0]*B[0][0] + A[0][1]*B[1][0]
]
[
C[0][1] = A[0][0]*B[0][1] + A[0][1]*B[1][1]
]
[
C[1][0] = A[1][0]*B[0][0] + A[1][1]*B[1][0]
]
[
C[1][1] = A[1][0]*B[0][1] + A[1][1]*B[1][1]
]

* There are **only 4 × 2 = 8 multiplications**, so writing them manually is **faster and simpler** than using loops.

---

### 3️⃣ Why it’s faster

* Loop version:

```java
for i, j, k → 3 nested loops
```

* Hardcoded version:

```java
C[0][0] = ... 
C[0][1] = ... 
C[1][0] = ... 
C[1][1] = ...
```

* Saves **loop overhead** → tiny but matters when T = 10⁵ test cases.
* For small fixed-size matrices (like 2×2), **hardcoding is optimal**.

---

### ✅ Summary

* Loops are not needed because the matrix size is **always 2×2**.
* Each `C[i][j]` element can be **calculated directly** with 2 multiplications and 1 addition.
* This version is **faster** than using 3 nested loops for T = 100,000 test cases.

---

If you want, I can **draw a small diagram showing how each element of C comes from A and B**, so it’s very visual and clear.

Do you want me to do that?
