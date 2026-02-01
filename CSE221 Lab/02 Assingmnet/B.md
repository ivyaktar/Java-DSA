B. Two Sum Revisited
time limit per test1 second
memory limit per test256 megabytes
Forbidden Keywords for the Quiz: open, file, creat(, fstream, thread, process, system(, exec(

You are given two integer arrays 𝐴 and 𝐵 of sizes 𝑁 and 𝑀, respectively, and an integer 𝐾. Both arrays are sorted in non-decreasing order. Your task is to find any pair of indices (𝑖,𝑗) such that:

𝑖 is a valid index in array 𝐴 (1≤𝑖≤𝑁)
𝑗 is a valid index in array 𝐵 (1≤𝑗≤𝑀)
the sum A[i] + B[j] is closest to K (i.e., it minimizes |A[i] + B[j] − K|).
Input
The first line contains Three integers 𝑁, 𝑀 and 𝐾 (1≤𝑁,𝑀≤2×105,−109≤𝐾≤109).

The second line contains 𝑁 integers — the elements of array 𝐴 (−109≤𝐴𝑖≤109).

The third line contains 𝑀 integers — the elements of array 𝐵 (−109≤𝐵𝑗≤109).

Output
Print two space-separated integers 𝑖 and 𝑗 the 1-based indices of the chosen pair.

If there are multiple answers, output any.

Examples
inputCopy
4 4 0
-5 -2 -1 5
-5 0 1 1
outputCopy
3 4
inputCopy
6 6 1
-5 -3 3 4 4 5
-2 0 2 2 3 5
outputCopy
3 1
inputCopy
1 1 8
-2
-8
outputCopy
1 1
inputCopy
2 2 -4
-7 4
-5 4
outputCopy
1 2Excellent question 👍 — let’s break down **why** we do

```java
if (sum > k) {
    jB--;
}
```

in this algorithm.

---

### 🔹 Background

We have:

* Two **sorted arrays** `A` and `B`
* We want `A[i] + B[j]` **as close as possible to `k`**

---

### 🔹 Idea (Two-pointer technique)

We start with:

```java
iA = 0;             // smallest in A
jB = sizeB - 1;     // largest in B
```

So, initially:

* `A[iA]` = smallest possible value from A
* `B[jB]` = largest possible value from B

This gives us a **large** starting sum.

---

### 🔹 Step logic

At each step:

```java
sum = A[iA] + B[jB];
```

Now there are 3 possibilities:

#### 🟢 1. `sum == k`

→ Perfect match → stop.

#### 🔵 2. `sum > k`

→ The sum is **too big**, because B’s elements are sorted in **ascending order**.
So to make the sum *smaller*, we must **decrease `B[jB]`**, i.e. move **left** in B:

```java
jB--;
```

#### 🔴 3. `sum < k`

→ The sum is **too small**.
So to make the sum *larger*, we must **increase `A[iA]`**, i.e. move **right** in A:

```java
iA++;
```

---

### 🔹 Why this works efficiently

Because both arrays are sorted:

* Increasing `iA` increases the sum.
* Decreasing `jB` decreases the sum.
  So we can adjust one pointer at a time to move toward the closest possible sum — **in O(N + M)** time instead of O(N × M).

---

### 🧠 Summary

| Condition  | Reason                      | Action |
| ---------- | --------------------------- | ------ |
| `sum > k`  | Sum too large → reduce it   | `jB--` |
| `sum < k`  | Sum too small → increase it | `iA++` |
| `sum == k` | Perfect match found         | Stop   |

---

Would you like me to draw a quick visual diagram (with arrows and example arrays) showing how the two pointers move step by step?


Excellent — let’s check that example **step by step** 👇

---

### 🔹 Input

```
2 2 -4
-7 4
-5 4
```

So:

* `A = [-7, 4]`
* `B = [-5, 4]`
* `K = -4`

---

### 🔹 Goal

Find `(i, j)` such that
[
|A[i] + B[j] - K|
]
is **minimum**.

---

### 🔹 All possible sums

| i | j | A[i] | B[j] | A[i] + B[j] | |A[i]+B[j]-K| |
|---|---|------|------|--------------|---------------|
| 1 | 1 | -7 | -5 | -12 | |-12 - (-4)| = 8 |
| 1 | 2 | -7 | 4  | -3 | |-3 - (-4)| = 1 ✅ |
| 2 | 1 | 4  | -5 | -1 | |-1 - (-4)| = 3 |
| 2 | 2 | 4  | 4  | 8  | |8 - (-4)| = 12 |

✅ The **smallest absolute difference** = **1**, for `(i=1, j=2)`.
So output should be:

```
1 2
```

---

### 🔹 Does `Math.abs(sum - k)` work here?

Let’s check one case manually:

```
sum = -3, k = -4
sum - k = -3 - (-4) = +1
Math.abs(1) = 1 ✅
```

Yes — it **perfectly works** for negative numbers too.

`Math.abs()` doesn’t care if `sum` or `k` are negative —
it always returns the **distance between them**, i.e., how far apart they are on the number line.

---

✅ **Conclusion:**
Yes, `Math.abs(sum - k)` works for all cases — including negatives like your example.
That’s why your code correctly outputs

```
1 2
```
