/*A. Advising
time limit per test1 second
memory limit per test1024 megabytes
In this problem, there are N courses in the curriculum and M requirements of the form "Course A has to be completed before course B".

Your task is to find an order in which you can complete the courses. If there are multiple valid order, you may print any of them. If no such sequence exists, then print −1.

Input
The first line contains two integers 𝑁,𝑀 (1≤𝑁≤2×105,1≤𝑀≤3×105) — the number of courses and total requirements.

The next 𝑀 lines will contain two integers 𝐴𝑖,𝐵𝑖(1≤𝐴𝑖,𝐵𝑖≤𝑁) — Course A has to be completed before course B.

Output
Print an order in which you can complete the courses. Please note, that there could be multiple correct sequences. You can print any valid order that includes all the courses.

If there is no valid sequence, print −1.

Examples
inputCopy
5 4
2 4
2 5
4 3
1 5
outputCopy
2 4 3 1 5
inputCopy
8 8
6 4
6 2
4 2
2 1
1 7
7 5
5 8
8 3
outputCopy
6 4 2 1 7 5 8 3
inputCopy
2 1
1 2
outputCopy
1 2
inputCopy
4 6
1 2
1 3
4 1
2 3
2 4
4 3
outputCopy
-1 */



Alright, this is a **classic course-prerequisite problem**, and the right mental model is **graph + topological sorting**. Let’s walk through it slowly and then *simulate* the examples so it really clicks.

---

## 1️⃣ How to think about the problem

* Each **course = a node**
* Each requirement **A → B** means
  👉 *you must take A before B*
  👉 directed edge **A → B**

So we get a **directed graph**.

### What do we want?

An ordering of all nodes such that **for every edge A → B, A appears before B**.

This is exactly what a **topological order** does.

---

## 2️⃣ When is it impossible?

If the graph contains a **cycle**, then:

* A depends on B
* B depends on C
* C depends on A

💥 impossible to start

➡️ In that case, print `-1`.

---

## 3️⃣ Algorithm (Kahn’s Algorithm – BFS Toposort)

### Step-by-step idea

1. **Compute indegree**

   * `indegree[x]` = how many prerequisites course `x` has

2. **Put all courses with indegree = 0 into a queue**

   * These have **no prerequisites**, so we can take them now

3. **Process the queue**

   * Remove course `u`, add it to the answer
   * For every course `v` that depends on `u`:

     * `indegree[v]--`
     * If it becomes `0`, add `v` to the queue

4. **Final check**

   * If we took **all N courses** ✅ valid order
   * Otherwise ❌ cycle → print `-1`

⏱️ This works fast enough for large constraints.

---

## 4️⃣ Let’s simulate the examples

---

### ✅ Example 1

```
N = 5, M = 4
Edges:
2 → 4
2 → 5
4 → 3
1 → 5
```

#### Step 1: Compute indegrees

| Course | Indegree     |
| ------ | ------------ |
| 1      | 0            |
| 2      | 0            |
| 3      | 1 (from 4)   |
| 4      | 1 (from 2)   |
| 5      | 2 (from 2,1) |

Initial queue → `[1, 2]`

---

#### Step 2: Process queue

* Take **2**

  * result: `[2]`
  * 4 indegree → 0 ✅
  * 5 indegree → 1

Queue → `[1, 4]`

* Take **4**

  * result: `[2, 4]`
  * 3 indegree → 0 ✅

Queue → `[1, 3]`

* Take **3**

  * result: `[2, 4, 3]`
  * no outgoing edges

Queue → `[1]`

* Take **1**

  * result: `[2, 4, 3, 1]`
  * 5 indegree → 0 ✅

Queue → `[5]`

* Take **5**

  * result: `[2, 4, 3, 1, 5]`

✅ All courses done

**Output:**
`2 4 3 1 5`

---

### ✅ Example 2 (long chain)

```
6 → 4 → 2 → 1 → 7 → 5 → 8 → 3
```

This graph is basically one long dependency chain, so:

* only **6** starts with indegree 0
* everything else unlocks one by one

✅ Output:

```
6 4 2 1 7 5 8 3
```

---

### ✅ Example 3

```
1 → 2
```

Indegrees:

* 1 → 0
* 2 → 1

Queue → `[1]`

Process:

* 1 unlocks 2

✅ Output:

```
1 2
```

---

### ❌ Example 4 (cycle!)

```
1 → 2
1 → 3
4 → 1
2 → 3
2 → 4
4 → 3
```

Let’s inspect the cycle:

```
4 → 1 → 2 → 4
```

That’s a loop 🔁

Now check indegrees:

| Node | Indegree       |
| ---- | -------------- |
| 1    | 1 (from 4)     |
| 2    | 1 (from 1)     |
| 3    | 3 (from 1,2,4) |
| 4    | 1 (from 2)     |

🚨 No node has indegree = 0
Queue is **empty from the start**

✅ We detect a cycle immediately

**Output:** `-1`

---

## 5️⃣ Why multiple answers are allowed

If at any point the queue has **more than one course**, you can choose **any** of them first.

That’s why:

* multiple valid sequences exist
* problem accepts **any correct topological order**

---

## 6️⃣ Final takeaway

* Model courses & prerequisites as a **directed graph**
* Use **topological sorting**
* If all nodes are processed → print order
* If not → cycle exists → print `-1`

If you want, next I can:

* 🧠 dry-run this with *your own custom input*
* 💻 code it in Java using `Scanner` or `BufferedReader`
* 🎨 visualize the graph step by step

Just say the word 👌



Ahhh, perfect catch — this confusion is **very normal**, and the answer is subtle but simple once you see it.

Short answer first 👇
**There is NO rule that says it must be 2 and not 1.**
Either is valid. The algorithm does *not* care which one you poll first.

Now let’s break it cleanly.

---

## 1️⃣ What the queue actually represents

The queue contains:

> **All nodes whose indegree is 0 (i.e., all prerequisites already satisfied)**

At the start of Example 1:

```
indegree:
1 → 0
2 → 0
```

So BOTH are equally valid.

Queue becomes:

```
[1, 2]
```

or

```
[2, 1]
```

Both are correct.

---

## 2️⃣ So why did we poll 2 first in the explanation?

Because of **insertion order**, not correctness.

Look at this code:

```java
for (int i = 1; i <= N; i++) {
    if (indegree[i] == 0) {
        q.add(i);
    }
}
```

This loop goes:

```
i = 1 → add 1
i = 2 → add 2
```

So the queue becomes:

```
[1, 2]
```

👉 **If we poll now, 1 will come first**, not 2.

In the explanation, I chose **2 first just for demonstration** — not because the algorithm enforces it.

---

## 3️⃣ What if we poll 1 first instead?

Let’s simulate polling **1** first and see if anything breaks.

### Original edges:

```
2 → 4
2 → 5
4 → 3
1 → 5
```

### Step 1: poll 1

Result:

```
[1]
```

Update indegrees:

```
5: 2 → 1
```

Queue:

```
[2]
```

### Step 2: poll 2

Result:

```
[1, 2]
```

Update:

```
4: 1 → 0  (add)
5: 1 → 0  (add)
```

Queue:

```
[4, 5]
```

Continue:

```
1 2 4 3 5
```

✅ Still a **valid topological order**.

---

## 4️⃣ Key rule you MUST remember

🔑 **Topological ordering is NOT unique**

As long as:

* Every edge `A → B`
* A appears **before** B

The order is valid.

So both of these are correct:

```
2 4 3 1 5
1 2 4 3 5
```

---

## 5️⃣ Why the algorithm allows this (important intuition)

Kahn’s Algorithm guarantees only ONE thing:

> “Never take a node before its prerequisites.”

It does **not** guarantee:

* smallest first
* biggest first
* leftmost or rightmost

Unless *you explicitly force it* (e.g., priority queue).

---

## 6️⃣ One-line exam answer ✅

> When multiple nodes have indegree 0, any one of them can be chosen; the resulting topological order is not unique.

---

## 7️⃣ If you want deterministic order

If you *want* always `1` before `2`, you could use:

```java
PriorityQueue<Integer> q = new PriorityQueue<>();
```

But the problem **does NOT require that**.

---

### Bottom line 🧠

It wasn’t “why 2 and not 1”
It was **“either is fine”** — I just picked 2 to show the flow.

If you want, next we can:

* change the code to force smallest-first
* compare outputs BFS vs DFS on same graph
* prove correctness formally

Just say it 👍





####
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim()); // number of test cases

        while (T-- > 0) {

            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            // Adjacency list
            ArrayList<Integer>[] adj = new ArrayList[N + 1];
            for (int i = 1; i <= N; i++) {
                adj[i] = new ArrayList<>();
            }

            int[] indegree = new int[N + 1];

            // Read edges
            for (int i = 0; i < M; i++) {
                st = new StringTokenizer(br.readLine());
                int A = Integer.parseInt(st.nextToken());
                int B = Integer.parseInt(st.nextToken());

                adj[A].add(B);
                indegree[B]++;
            }

            // Queue for nodes with indegree 0
            ArrayDeque<Integer> q = new ArrayDeque<>();
            for (int i = 1; i <= N; i++) {
                if (indegree[i] == 0) {
                    q.add(i);
                }
            }

            StringBuilder res = new StringBuilder();
            int count = 0;

            // Kahn's Algorithm
            while (!q.isEmpty()) {
                int u = q.poll();
                res.append(u).append(" ");
                count++;

                for (int v : adj[u]) {
                    indegree[v]--;
                    if (indegree[v] == 0) {
                        q.add(v);
                    }
                }
            }

            // Output for this test case
            if (count != N) {
                out.append("-1\n");
            } else {
                out.append(res.toString().trim()).append('\n');
            }
        }

        System.out.print(out.toString());
    }
}
