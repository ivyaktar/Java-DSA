
There is an intense football match going on between Robots and Humans. However, things aren't as simple as they seem — the Robots have disguised themselves to look exactly like Humans! From the outside, it's impossible to tell who is a Robot and who is a Human.

The audience know only one important information — the Robots tackles only the Humans, and the Humans tackles only the Robots.

Now, you are given a list of tackles, each involving two players. Based on this information, find the maximum possible number of Robots or Humans.

Input
The first line contains two integers 𝑁 and 𝑀 (1≤𝑁≤2×105,1≤𝑀≤3×105) — the number of players in the match and the number of tackles occurred during the match respectively.

The next 𝑀 lines will contain two integers 𝑢𝑖,𝑣𝑖(1≤𝑢𝑖,𝑣𝑖≤𝑁) — player 𝑢𝑖 tackled player 𝑣𝑖. Each tackle between two players will be reported at most once.

Output
Print the maximum possible number of Robots or Humans.

Examples
inputCopy
5 6
3 4
3 2
5 4
5 2
4 1
1 2
outputCopy
3
inputCopy
5 4
4 3
1 3
3 2
3 5
outputCopy
4
inputCopy
4 1
1 3
outputCopy
3
inputCopy
6 6
1 3
1 4
3 6
4 6
4 5
6 2
outputCopy
3



Alright, let’s lock this down cleanly and **solve it properly + efficiently**, no confusion left.

From your code and discussion, the problem is essentially:

> Given an **undirected graph**, split each connected component into two groups using **bipartite coloring**, and from each component take the **larger group**.
> Output the **sum** of those maximums.

This is the classic **“bipartite + disconnected graph”** problem.

---

## ✅ Correct Strategy (why this works)

1. The graph may be **disconnected**
2. Each connected component is **independent**
3. Inside one component:

   * Bipartite coloring gives two sides (0 and 1)
   * You are allowed to choose the larger side
4. Final answer =
   **sum of max(color0, color1) over ALL components**

---

## ✅ Efficient Approach (O(N + M))

We use:

* **Adjacency list**
* **BFS**
* **Color array** (`-1` = unvisited, `0/1` = colors)

This is optimal and passes large constraints.

---

## ✅ FINAL WORKING SOLUTION (Java)

Read this carefully — this is your contest-ready template 👇

```java
import java.io.*;
import java.util.*;

public class B {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            adj[u].add(v);
            adj[v].add(u);
        }

        int[] track = new int[n + 1];
        Arrays.fill(track, -1); // -1 = unvisited

        int answer = 0;
        ArrayDeque<Integer> que = new ArrayDeque<>();

        for (int start = 1; start <= n; start++) {

            if (track[start] != -1) continue; // already visited component

            // start new component
            que.add(start);
            track[start] = 1;

            int c1 = 1;
            int c0 = 0;

            while (!que.isEmpty()) {
                int u = que.poll();

                for (int v : adj[u]) {
                    if (track[v] == -1) {
                        track[v] = 1 - track[u];
                        if (track[v] == 1) c1++;
                        else c0++;
                        que.add(v);
                    }
                }
            }

            // take the best for THIS component
            answer += Math.max(c1, c0);
        }

        System.out.println(answer);
    }
}
```

---

## ✅ Why this passes Test 3 (and yours didn’t)

| Mistake before             | Fixed now                            |
| -------------------------- | ------------------------------------ |
| Only BFS from node 1       | BFS from **every unvisited node**    |
| Global counting            | **Per-component counting**           |
| Disconnected nodes ignored | Isolated nodes handled automatically |
| Single `Math.max`          | `Math.max` **per component**         |

---

## ✅ How isolated nodes are handled

Node with no edges:

* Becomes its **own component**
* `c1 = 1`, `c0 = 0`
* Contribution = `1` ✅

No special code needed. BFS does it naturally.

---

## 🧠 Remember this forever

> **In disconnected bipartite problems, selection happens per component, not globally.**

If you want next:

* Step-by-step dry run on a tricky test
* Convert this into DFS version
* Or simplify this mentally for exams

Just tell me 😄


/*One-line summary
Your idea was right (bipartite BFS), but you forgot to
protect visited nodes, handle disconnected components, and count per component.
 */

Short and straight. These were the **actual issues** in *your* code 👇

---

## 1️⃣ No “visited” check (BIGGEST bug)

Your BFS did this:

```java
for (int v : adj[u]) {
    track[v] = 0 or 1;
    que.add(v);
}
```

🔴 Problem
Even if `v` was already processed, you **reassigned its value** and **added it again to the queue**.

👉 Result

* Nodes get recolored again and again
* Wrong counts
* Infinite loop risk on cycles

✅ Fix needed

```java
if (track[v] == -1) {
    track[v] = 1 - track[u];
    que.add(v);
}
```

---

## 2️⃣ You assumed the graph is connected

You started BFS only once:

```java
que.add(1);
track[1] = 1;
```

🔴 Problem
If the graph has **multiple components**, nodes not connected to 1 are **never visited**.

👉 Result

* Their color stays 0 by default
* Your counting becomes wrong

✅ Fix
Run BFS from **every unvisited node**.

---

## 3️⃣ You counted colors globally

You did this at the end:

```java
for (int i=1;i<=n;i++){
    if(track[i]==1) c1++;
    if(track[i]==0) c0++;
}
System.out.println(Math.max(c1,c0));
```

🔴 Problem
Each connected component can independently flip sides.
You must take the **max per component**, not globally once.

✅ Fix
For **each component**:

```
answer += max(color0, color1)
```

---

## 4️⃣ Default value trap (`int[] track`)

```java
int[] track = new int[n+1];
```

🔴 Problem
Default value is `0`, so you treated **unvisited nodes as colored**.

✅ Fix

```java
Arrays.fill(track, -1);
```

---

## 🧠 One-line summary

> Your idea was right (bipartite BFS), but you forgot to
> **protect visited nodes, handle disconnected components, and count per component.**

That’s it. No magic. No trick.

If you want, I can point to **one exact test case** where your original code fails and walk through it line by line.


Ah, now I see exactly what’s happening with your code. Let’s break it down carefully.

Your problem is about **bipartitioning players into Robots and Humans** based on the tackles. Every tackle connects a Robot to a Human, so effectively, your graph is **undirected**, and you are trying to **2-color the graph**.

---

### **The issues in your code**

1. **You never check if a node was already visited.**

   ```java
   for (int v:adj[u]){
       if (track[u]==1){
           track[v]=0;
       }
       else{
           track[v]=1;
       }
       que.add(v);
   }
   ```

   * Here, you always assign `track[v]` and add it to the queue, even if `v` was already visited.
   * This **overwrites previously assigned values** and may lead to wrong counts.

2. **`track` is used for both visited status and color.**

   * `track[1] = 1` marks the first node as Robot. But later, when `track[v]` is 0, you assume it is color, but you never know if it was already set.
   * For BFS or DFS, you must **mark nodes as visited separately** to avoid revisiting them.

---

### **Correct approach**

* Treat the graph as **undirected**.
* Do a **BFS** or **DFS** to assign colors:

  * Color 1 → Robot
  * Color 0 → Human
* Only assign a color if the node was **not visited yet**.

Here’s the minimal fix **inside your current code**:

```java
while(!que.isEmpty()){
    int u = que.poll();

    for(int v : adj[u]){
        if(track[v] == -1){       // only if v is unvisited
            track[v] = 1 - track[u]; // opposite color
            que.add(v);
        }
    }
}
```

And initialize your `track` array like this:

```java
int[] track = new int[n+1];
Arrays.fill(track, -1); // -1 means unvisited
track[1] = 1;            // start node as Robot
```

* Now `track[v]` will **never get overwritten**.
* `c1` and `c0` will correctly count the maximum possible Robots or Humans.

---

✅ **Summary of the fix**

1. Initialize `track` with `-1` for unvisited nodes.
2. Only assign color if node is unvisited.
3. BFS will now correctly assign colors.

---

If you want, I can **rewrite your full code exactly as you wrote it but fixed**, so it will pass all the test cases.

Do you want me to do that?
