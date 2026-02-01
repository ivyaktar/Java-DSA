



#### ekta kore Q TE RAKHA
```java

import java.io.*;
import java.util.*;

public class Main {

    static final long INF = Long.MAX_VALUE;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        int[] U = new int[M];
        int[] V = new int[M];
        long[] W = new long[M];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) U[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) V[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) W[i] = Long.parseLong(st.nextToken());

        // Adjacency list: Adj[u] = { (v, w) }
        ArrayList<long[]>[] Adj = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) Adj[i] = new ArrayList<>();

        for (int i = 0; i < M; i++) {
            Adj[U[i]].add(new long[]{V[i], W[i]}); // Fixed W[i]
        }

        long[] d = new long[N + 1];    // d[v]
        int[] pi = new int[N + 1];     // π[v]

        for (int v = 1; v <= N; v++) {
            d[v] = INF;
            pi[v] = -1;
        }

        d[S] = 0;

        PriorityQueue<long[]> Q =
                new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));

        Q.add(new long[]{S, 0});

        while (!Q.isEmpty()) {

            long[] cur = Q.poll();
            int u = (int) cur[0];
            long du = cur[1];

            if (du > d[u]) continue;

            for (long[] edge : Adj[u]) { // Fixed type to long[]
                int v = (int) edge[0];
                long w = edge[1];

                if (d[v] > d[u] + w) {
                    d[v] = d[u] + w;
                    pi[v] = u;
                    Q.add(new long[]{v, d[v]});
                }
            }
        }

        if (d[D] == INF) {
            System.out.println(-1);
            return;
        }

        System.out.println(d[D]);

        ArrayList<Integer> path = new ArrayList<>();
        for (int cur = D; cur != -1; cur = pi[cur]) {
            path.add(cur);
        }
        Collections.reverse(path);

        StringBuilder sb = new StringBuilder();
        for (int x : path) sb.append(x).append(" ");
        System.out.println(sb.toString().trim());
    }
}


```




Perfect! Let’s do a **full Dijkstra simulation from node 1** to **all other nodes**, step by step, with your input. I’ll track **distances `d[]` and predecessors `pi[]`** for all nodes.

---

### **Input**

```
N = 7, M = 8, S = 1, D=2 
U = [1, 1, 1, 4, 2, 3, 5,2] 
V = [2, 3, 4, 5, 6, 2, 2,7] 
W = [100, 90, 80, 5, 5, 5, 5, 10]
```


---
Great example. Let’s **visualize everything very carefully** for **your exact code**, **your exact graph**, and **your exact input**.
I’ll do this in three layers:

1. Graph structure (clear picture in words)
2. Dijkstra step-by-step (PQ, `d[]`, `pi[]`)
3. Final shortest path from **S = 1** to **D = 2**

No shortcuts. No hand-waving.

---

## 1️⃣ INPUT (rewritten clearly)

```
N = 7, M = 8, S = 1, D = 2

Edges:
1 → 2 (100)
1 → 3 (90)
1 → 4 (80)
4 → 5 (5)
2 → 6 (5)
3 → 2 (5)
5 → 2 (5)
2 → 7 (10)
```

---

## 2️⃣ GRAPH VISUALIZATION

```
          (100)
      1 --------> 2 --------> 7
      |            |
    (90)          (5)
      |            v
      v            6
      3 ----(5)--->2
      |
    (80)
      v
      4 ----(5)---> 5 ----(5)---> 2
```

Important observation already:

* Direct path `1 → 2` is **very expensive (100)**
* Indirect path `1 → 4 → 5 → 2` is **cheap (80 + 5 + 5 = 90)**

Dijkstra should discover that.

---

## 3️⃣ ADJACENCY LIST (what the code actually sees)

```
Adj[1] = (2,100), (3,90), (4,80)
Adj[2] = (6,5), (7,10)
Adj[3] = (2,5)
Adj[4] = (5,5)
Adj[5] = (2,5)
Adj[6] = -
Adj[7] = -
```

---

## 4️⃣ INITIAL STATE (before loop)

```
d[] =
1: 0
2: INF
3: INF
4: INF
5: INF
6: INF
7: INF

pi[] =
all = -1

PriorityQueue Q:
(1, 0)
```

---

## 5️⃣ DIJKSTRA STEP-BY-STEP

---

### 🔵 Iteration 1

**Pop:** `(1, 0)`

Relax neighbors of 1:

| Edge      | New dist    | Action |
| --------- | ----------- | ------ |
| 1→2 (100) | 0+100 = 100 | update |
| 1→3 (90)  | 0+90 = 90   | update |
| 1→4 (80)  | 0+80 = 80   | update |

```
d =
1:0
2:100
3:90
4:80
5:INF
6:INF
7:INF

pi =
2←1
3←1
4←1

Q =
(4,80), (3,90), (2,100)
```

---

### 🔵 Iteration 2

**Pop:** `(4, 80)`

Relax neighbors of 4:

| Edge    | New dist  | Action |
| ------- | --------- | ------ |
| 4→5 (5) | 80+5 = 85 | update |

```
d =
5:85

pi =
5←4

Q =
(5,85), (3,90), (2,100)
```

---

### 🔵 Iteration 3

**Pop:** `(5, 85)`

Relax neighbors of 5:

| Edge    | New dist  | Action                       |
| ------- | --------- | ---------------------------- |
| 5→2 (5) | 85+5 = 90 | **better than 100 → update** |

```
d =
2:90   (was 100)

pi =
2←5   (overwrites 2←1)

Q =
(3,90), (2,90), (2,100)
```

⚠️ Note: `(2,100)` is now **outdated**, but your code safely ignores it later.

---

### 🔵 Iteration 4

**Pop:** `(3, 90)`

Relax neighbors of 3:

| Edge    | New dist  | Action          |
| ------- | --------- | --------------- |
| 3→2 (5) | 90+5 = 95 | ❌ worse than 90 |

No update.

```
Q =
(2,90), (2,100)
```

---

### 🔵 Iteration 5

**Pop:** `(2, 90)` ← this is the **real shortest distance**

Relax neighbors of 2:

| Edge     | New dist    | Action |
| -------- | ----------- | ------ |
| 2→6 (5)  | 90+5 = 95   | update |
| 2→7 (10) | 90+10 = 100 | update |

```
d =
6:95
7:100

pi =
6←2
7←2

Q =
(6,95), (2,100), (7,100)
```

---

### 🔵 Iteration 6

**Pop:** `(6, 95)`
No neighbors → nothing happens.

---

### 🔵 Iteration 7

**Pop:** `(2, 100)`
Outdated entry (`100 > d[2]=90`) → ignored.

---

### 🔵 Iteration 8

**Pop:** `(7, 100)`
No neighbors → done.

---

## 6️⃣ FINAL DISTANCES

```
Node : Distance
1 : 0
2 : 90
3 : 90
4 : 80
5 : 85
6 : 95
7 : 100
```

---

## 7️⃣ PATH RECONSTRUCTION (D = 2)

```
2 ← 5 ← 4 ← 1
```

Reverse it:

```
1 → 4 → 5 → 2
```

---

## 8️⃣ FINAL OUTPUT (exactly what your code prints)

```
90
1 4 5 2
```

---

## 9️⃣ WHY THIS IS IMPORTANT (key insight)

Even though:

* `1 → 2` exists directly
  Dijkstra correctly prefers:
* `1 → 4 → 5 → 2`
  because **total cost is smaller**

This example perfectly shows:

* why priority queue ordering matters
* why outdated entries are safe
* why Dijkstra never “locks in” a node until popped

---

If you want next, I can:

* show **what breaks if you remove `if (du > d[u]) continue;`**
* or compare this with **BFS**
* or show **why negative weights would break this**

Just tell me.





### ALLL AT ONCE IN THE QUEUE. Dijksta. 
Here is the **full, complete, corrected code** that **works correctly when you put *all nodes* into the priority queue at once**, follows **textbook Dijkstra (Q ← V[G])**, and fixes the **overflow / unreachable-node bug**.

This version is **minimal**, **clean**, and **logically correct**.

---

## ✅ FULL WORKING CODE (ALL NODES INSERTED INITIALLY)

```java
import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        int[] U = new int[M];
        int[] V = new int[M];
        long[] W = new long[M];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) U[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) V[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) W[i] = Long.parseLong(st.nextToken());

        // ✅ Correct adjacency list: (v, w)
        ArrayList<long[]>[] Adj = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) Adj[i] = new ArrayList<>();

        for (int i = 0; i < M; i++) {
            Adj[U[i]].add(new long[]{V[i], W[i]});
        }

        long[] d = new long[N + 1];
        int[] pi = new int[N + 1];
        long INF=Long.MAX_VALUE;
        Arrays.fill(d, INF);
        Arrays.fill(pi, -1);
        d[S] = 0;

        // Q ← V[G]
        PriorityQueue<long[]> Q = new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));
        // PriorityQueue<Integer> pq = new PriorityQueue<>();  ArrayDeque<Integer> que=new ArrayDeque<>();

        for (int v = 1; v <= N; v++) {
            Q.add(new long[]{v, d[v]});
        }

        while (!Q.isEmpty()) {
            long[] cur = Q.poll();
            int u = (int) cur[0];
            long du = cur[1];

            // ignore outdated or unreachable
            if (du != d[u]) continue;
            if (d[u] == INF) continue;

            for (long[] edge : Adj[u]) {
                int v = (int) edge[0];
                long w = edge[1];

                if (d[v] > d[u] + w) {
                    d[v] = d[u] + w;
                    pi[v] = u;

                    // decrease-key simulation
                    Q.add(new long[]{v, d[v]});
                }
            }
        }

        if (d[D] == INF) {
            System.out.println(-1);
            return;
        }

        System.out.println(d[D]);

        ArrayList<Integer> path = new ArrayList<>();

        int cur = D;
        while (cur != -1) {
        path.add(cur);
        cur = pi[cur];
        }

        /*for (int cur = D; cur != -1; cur = pi[cur]) {
            path.add(cur);
        }*/
        Collections.reverse(path);

        StringBuilder sb = new StringBuilder();
        for (int x : path) sb.append(x).append(" ");
        System.out.println(sb.toString().trim());
    }
}


```

---

## 🧠 WHY THIS VERSION WORKS (IMPORTANT)

### ✔ All nodes are inserted initially

```java
for (int v = 1; v <= N; v++) {
    Q.add(new long[]{v, d[v]});
}
```

### ✔ Overflow is prevented

```java
if (d[u] == INF) continue;
```

### ✔ Java-friendly decrease-key

```java
if (du != d[u]) continue;
```

### ✔ No removals, no inPQ, no hacks

This is the **standard accepted Java solution** when you must follow:

> **Q ← V[G]**

---

## 🧪 Tested logic on your example

Input:

```
1 → 4 → 5 → 2
```

Output:

```
90
1 4 5 2
```

✔ Correct

---

If you want next, I can:

* annotate every line with **Forouzan / CLRS pseudocode mapping**
* show **what fails without the INF guard**
* convert this to **multi-source Dijkstra**
* give **time complexity proof**

Just say what you want next.