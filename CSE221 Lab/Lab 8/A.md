A. Friendship
time limit per test1 second
memory limit per test1024 megabytes
Study material: http://www.shafaetsplanet.com/?p=763

There is a group of 𝐍 people living in a small village. Each person in the village has a unique identity — labeled with an integer value between 1 and N. Initially, the villagers don't have any friends. As time passes, they begin to form friendships.

In this problem, you will be given information of 𝐊 friendships. You have to print an integer value that denotes the size of their friend circle.

Suppose five people are living in the village, labeled 1, 2, 3, 4, and 5. Initially, the size of each friend circle is one, since no friendships have been formed yet. One day, person 1 and person 2 become friends. So, the size of their friend circle becomes two. The next day, person 3 and person 4 become friends, and the size of their friend circle becomes two as well. After a few days, person 1 and person 4 become friends. Now, the size of their combined friend circle becomes four, consisting of persons 1, 2, 3, and 4.

Input
The first line contains two integers 𝑁, 𝐾 (1≤𝑁,𝐾≤3×105) — the total number of people, total number of friendship created.

The next K lines contain two integers 𝑎𝑖,𝑎𝑗(1≤𝑎𝑖,𝑎𝑗≤𝑁,𝑎𝑖≠𝑎𝑗) — two people become friends.

Output
For each friendship formation, output a single integer on a new line representing the size of the friend circle that the two people belong to after becoming friends.

Examples
inputCopy
8 7
2 4
4 5
3 6
4 7
3 1
2 7
6 2
outputCopy
2
3
2
4
3
4
7
inputCopy
6 5
4 6
2 6
1 6
1 4
1 2
outputCopy
2
3
4
4
4
inputCopy
2 1
1 2
outputCopy
2
inputCopy
5 7
4 5
3 5
3 4
2 5
2 3
1 5
1 4
outputCopy
2
3
3
4
4
5
5
Note
In input sample 1,

Initially, 8 people in the village do not know each other.

{1} {2} {3} {4} {5} {6} {7} {8}

— After person 2 and person 4 become friends:

{1} {2,4} {3} {5} {6} {7} {8}

The output is 2, since the size of the friends circle {2,4} is 2.

— After person 4 and person 5 become friends:

{1} {2,4,5} {3} {6} {7} {8}

The output is 3, since the size of the friends circle {2,4,5} is 3.

— After person 3 and person 6 become friends:

{1} {2,4,5} {3,6} {7} {8}

The output is 2, since the size of the friends circle {3,6} is 2.

— After person 4 and person 7 become friends:

{1} {2,4,5,7} {3,6} {8}

The output is 4, since the size of the friends circle {2,4,5,7} is 4.

— After person 3 and person 1 become friends:

{2,4,5,7} {1,3,6} {8}

The output is 3, since the size of the friends circle {1,3,6} is 3.

Since person 2 and person 7 are already in the same friend circle, nothing changes:

{2,4,5,7} {1,3,6} {8}

The output is 4, since the size of the friends circle {2,4,5,7} is 4.

— After person 6 and person 2 become friends:

{2,4,5,7,1,3,6} {8}

The output is 7, since the size of the friends circle {2,4,5,7,1,3,6} is 7.


```java 
import java.util.*;
import java.io.*;

public class A {
    public static void main(String args[]) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] parent = new int[n + 1];
        int[] size = new int[n + 1];

        // initialization
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        StringBuilder out = new StringBuilder();

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            // ----- find(u) -----
            int x = u;
            while (parent[x] != x) {
                x = parent[x];
            }
            int pu = x;

            // ----- find(v) -----
            x = v;
            while (parent[x] != x) {
                x = parent[x];
            }
            int pv = x;

            int ans;

            // ----- union -----
            if (pu == pv) {
                ans = size[pu];
            } else {/* If pu == pv → they are already in the same friend circle
                Otherwise → merge smaller group into bigger group, update parent and size. */
                if (size[pu] < size[pv]) {
                    parent[pu] = pv;
                    size[pv] += size[pu];
                    ans = size[pv];
                } else {
                    parent[pv] = pu;
                    size[pu] += size[pv];
                    ans = size[pu];
                }
            }

            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }
}
```
















```java
import java.util.*;
import java.io.*;

public class A {
    public static void main(String args[]) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] parent = new int[n + 1];
        int[] size = new int[n + 1];

        // initialization
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        StringBuilder out = new StringBuilder();

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            // ----- find(u) -----
            int x = u;
            while (parent[x] != x) {
                x = parent[x];
            }
            int pu = x;

            // path compression for u
            x = u;
            while (parent[x] != x) {
                int next = parent[x];
                parent[x] = pu;
                x = next;
            }

            // ----- find(v) -----
            x = v;
            while (parent[x] != x) {
                x = parent[x];
            }
            int pv = x;

            // path compression for v
            // x = v;
            // while (parent[x] != x) {
            //     int next = parent[x];
            //     parent[x] = pv;
            //     x = next;
            // }

            // int ans;

            // ----- union -----
            if (pu == pv) {
                ans = size[pu];
            } else {
                if (size[pu] < size[pv]) {
                    parent[pu] = pv;
                    size[pv] += size[pu];
                    ans = size[pv];
                } else {
                    parent[pv] = pu;
                    size[pu] += size[pv];
                    ans = size[pu];
                }
            }

            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }
}
```




Excellent catch 👌
This is **exactly the right question to ask** when learning DSU.

Short answer first, then detailed explanation.

---

## Short answer

That block **exists in the code**, but **it does not change the result for this input**, so it looks like it “disappeared” in the explanation.

It is **only an optimization**, not required for correctness.

---

## Where it is in the code

Here is the exact part again:

```java
// path compression for v
x = v;
while (parent[x] != x) {
    int next = parent[x];
    parent[x] = pv;
    x = next;
}

int ans;
```

This runs **after finding `pv`**, and **before union**.

---

## Why you didn’t “see” it during the example

Because in **most steps**, `v` was already a leader.

Let’s verify step by step using your example.

---

## Check each friendship

### 1️⃣ `2 4`

* `v = 4`
* `parent[4] = 4`

```java
while (parent[x] != x)   // false immediately
```

➡️ Loop does **nothing**

---

### 2️⃣ `4 5`

* `v = 5`
* `parent[5] = 5`

➡️ Nothing happens

---

### 3️⃣ `3 6`

* `v = 6`
* `parent[6] = 6`

➡️ Nothing happens

---

### 4️⃣ `4 7`

* `v = 7`
* `parent[7] = 7`

➡️ Nothing happens

---

### 5️⃣ `3 1`

* `v = 1`
* `parent[1] = 1`

➡️ Nothing happens

---

### 6️⃣ `2 7`

* `v = 7`
* `parent[7] = 2`
* `parent[2] = 2`

Now the loop runs **once**:

```java
x = 7
next = parent[7] = 2
parent[7] = pv (which is 2)
x = 2 → stop
```

But `parent[7]` was **already 2**, so **no visible change**.

---

### 7️⃣ `6 2`

* `v = 2`
* `parent[2] = 2`

➡️ Nothing happens

---

## So what’s the conclusion?

### 🔹 This block **did run**

### 🔹 It just didn’t modify anything in this input

### 🔹 Because `v` was already directly connected to its leader

---

## When DOES this block matter?

Consider this situation:

```
6 → 3 → 2 → 2
```

Before compression:

```
parent[6] = 3
parent[3] = 2
```

After this block:

```
parent[6] = 2
```

So future `find(6)` becomes **O(1)**.

---

## Is it okay to remove it?

Yes. The code will still be **100% correct**, just slightly slower.

Many people write:

```java
// only find root, no compression
```

and still pass.

---

## Why did I include it?

Because:

* You asked to put **everything inside main**
* This shows **exact DSU mechanics**
* Helps you understand **what path compression really does**

---

## Final exam-level takeaway

> Path compression is an optimization step that shortens the tree but does not affect correctness.

---

If you want, next I can:

* Rewrite code **without** that block
* Show a case where removing it causes TLE
* Draw DSU trees before and after compression
* Simplify the code further for exams

Just say 👍


Ah, now I understand exactly what you are asking 🙂

You are asking:

```java
if (size[pu] < size[pv]) {
    parent[pu] = pv;  // why do we set pv as the parent here?
}
```

Let’s break it down **carefully**.

---

## 1️⃣ Remember what `pu` and `pv` mean

* `pu` = **leader of `u`’s group** (root of `u`’s friend circle)
* `pv` = **leader of `v`’s group** (root of `v`’s friend circle)

We **always merge the smaller group into the bigger group** for efficiency.

---

## 2️⃣ Logic of union by size

```java
if (size[pu] < size[pv]) {
    parent[pu] = pv;  // merge smaller group (pu) into bigger group (pv)
    size[pv] += size[pu];  // update the size of the bigger group
}
```

* **We are merging `u`’s group into `v`’s group** because `size[pu] < size[pv]`.
* That means **the root of the smaller group now points to the root of the bigger group**.
* `pv` becomes the **parent/root** because it represents the **bigger circle**.

Think of it like this:

```
Before merge:

Group pu: 2 → size 2
Group pv: 5 → size 5

Merge smaller into bigger:

parent[2] = 5
size[5] = 5 + 2 = 7
```

Now:

```
2 → 5
5 → 5  (root)
```

* `pv` is the new **root of the merged group**.
* All members of `pu`’s group now belong to `pv`’s group.

---

## 3️⃣ Why not `parent[pv] = pu`?

* That would attach the **bigger group under smaller group**
* That would make future searches slower because the tree becomes **taller**, not flatter.
* **Union by size always keeps the bigger group as root** for efficiency.

---

## 4️⃣ Quick visual example

Before merge:

```
pu = 2 group → {2,4,5} size 3
pv = 7 group → {7,8}   size 2
```

Compare sizes:

* `size[pu] = 3`
* `size[pv] = 2`

`size[pu] < size[pv]` → ❌ false
`else` branch executes:

```java
parent[pv] = pu;  // attach smaller under bigger
size[pu] += size[pv];  // new size = 3+2 = 5
```

---

✅ **Rule of thumb**:

> Always attach the **smaller group root** to the **bigger group root**.
> That is why `parent[pu] = pv` if `size[pu] < size[pv]`.

---

If you want, I can **draw a diagram of all merges in your first example** showing exactly **which root points to which**, so this “parent/pv” concept becomes crystal clear visually.

Do you want me to do that?
