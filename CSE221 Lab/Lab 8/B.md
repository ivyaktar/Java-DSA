B. Help the King!
time limit per test1 second
memory limit per test1024 megabytes
In the kingdom of Beluga, there are 𝐍 cities connected by 𝐌 bidirectional roads. Each road has a maintenance cost. There is at least one way to travel between any two cities.

The king is worried about the growing cost of maintaining all these roads. To fix this, he asks his advisors for help.

The council suggests keeping only the roads needed to connect all the cities with the least total maintenance cost. Instead of building new roads, the king decides to save money by removing some of the existing ones.

Since you're known for your programming skills, the king calls on you. He wants you to figure out the minimum total maintenance cost that can be achieved by removing some roads—while still making sure that all the cities remain connected.

Input
The first line contains two integers 𝑁,𝑀(2≤𝑁≤2×105,1≤𝑀≤3×105) — the number of vertices, total number of edges.

The next 𝑀 lines will contain three integers 𝑢𝑖,𝑣𝑖,𝑤𝑖(1≤𝑢𝑖,𝑣𝑖≤𝑁,1≤𝑤𝑖≤106) — there is an edge between the node 𝑢𝑖 and the node 𝑣𝑖 with a maintenance cost 𝑤𝑖.

Output
The output should contain a single integer, with the minimum total maintenance cost achievable.

Examples
inputCopy
4 3
3 4 5
3 1 5
2 1 2
outputCopy
12
inputCopy
6 5
2 6 3
2 3 3
2 1 4
6 5 1
5 4 2
outputCopy
13
inputCopy
2 1
1 2 9
outputCopy
9
inputCopy
5 7
1 2 8
1 4 3
1 5 4
2 4 8
2 3 5
4 3 4
3 5 5
outputCopy
16


###
sort all edges in ascending order
make-set for each vertex
MST = empty set

for each edge (u, v) in sorted order:
    if find(u) ≠ find(v):
        add (u, v) to MST
        union(u, v)

return MST



```java
class Edge {
    int u, v, w;
}

Arrays.sort(edges, (a, b) -> a.w - b.w); // Descending

DSU dsu = new DSU(V);
int mincost = 0;

for (Edge e : edges) {
    if (dsu.find(e.u) != dsu.find(e.v)) {
        dsu.union(e.u, e.v);
        maxCost += e.w;
    }
}


whole classes:
```java
import java.util.*;

// Edge class
class Edge {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}

// Disjoint Set Union (Union-Find)
class DSU {
    int[] parent, rank;

    DSU(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;
    }

    // Find with path compression
    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    // Union by rank
    void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }
    }
}

public class MinimumSpanningTree {

    public static void main(String[] args) {

        int V = 7; // A=0, B=1, ..., G=6

        // Edge list
        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 3, 7));   // A-D
        edges.add(new Edge(0, 1, 9));   // A-B
        edges.add(new Edge(1, 2, 10));  // B-C
        edges.add(new Edge(1, 4, 9));   // B-E
        edges.add(new Edge(1, 3, 11));  // B-D
        edges.add(new Edge(2, 4, 7));   // C-E
        edges.add(new Edge(3, 4, 13));  // D-E
        edges.add(new Edge(3, 5, 8));   // D-F
        edges.add(new Edge(4, 5, 4));   // E-F
        edges.add(new Edge(4, 6, 14));  // E-G
        edges.add(new Edge(5, 6, 15));  // F-G

        // 🔴 CHANGE HERE: sort in ASCENDING order (MIN cost)
        edges.sort((a, b) -> a.w - b.w);

        DSU dsu = new DSU(V);
        int minCost = 0;

        System.out.println("Edges in Minimum Spanning Tree:");

        for (Edge e : edges) {
            if (dsu.find(e.u) != dsu.find(e.v)) {
                dsu.union(e.u, e.v);
                minCost += e.w;
                System.out.println(e.u + " - " + e.v + " : " + e.w);
            }
        }

        System.out.println("Minimum Electricity Consumption = " + minCost);
    }
}



Perfect! Let’s go **step by step** and build the **minimum spanning tree (MST)** for your graph using **Kruskal’s algorithm**, showing **parents and rank updates** after each union.

---

### 1️⃣ Prepare

Vertices: `0=A, 1=B, 2=C, 3=D, 4=E, 5=F, 6=G`
Edges (weight ascending for min MST):

| Edge | Weight |
| ---- | ------ |
| 4-5  | 4      |
| 0-3  | 7      |
| 2-4  | 7      |
| 3-5  | 8      |
| 0-1  | 9      |
| 1-4  | 9      |
| 1-2  | 10     |
| 1-3  | 11     |
| 3-4  | 13     |
| 4-6  | 14     |
| 5-6  | 15     |

Initial DSU:

```
parent: [0, 1, 2, 3, 4, 5, 6]
rank:   [0, 0, 0, 0, 0, 0, 0]
```

---

### 2️⃣ Step-by-step MST construction

**Step 1: Edge 4-5 (weight 4)**

* `find(4)=4`, `find(5)=5` → different sets → union
* rank[4]=0, rank[5]=0 → make 4 root → rank[4]=1

```
parent: [0, 1, 2, 3, 4, 4, 6]
rank:   [0, 0, 0, 0, 1, 0, 0]
MST: [(4,5)]
```

---

**Step 2: Edge 0-3 (weight 7)**

* `find(0)=0`, `find(3)=3` → different sets → union
* rank[0]=0, rank[3]=0 → make 0 root → rank[0]=1

```
parent: [0, 1, 2, 0, 4, 4, 6]
rank:   [1, 0, 0, 0, 1, 0, 0]
MST: [(4,5), (0,3)]
```

---

**Step 3: Edge 2-4 (weight 7)**

* `find(2)=2`, `find(4)=4` → different sets → union
* rank[2]=0, rank[4]=1 → attach smaller under larger → parent[2]=4

```
parent: [0, 1, 4, 0, 4, 4, 6]
rank:   [1, 0, 0, 0, 1, 0, 0]
MST: [(4,5), (0,3), (2,4)]
```

---

**Step 4: Edge 3-5 (weight 8)**

* `find(3)=0`, `find(5)=4` → different sets → union
* rank[0]=1, rank[4]=1 → same → attach 4 under 0 → rank[0]=2

```
parent: [0, 1, 4, 0, 0, 4, 6]
rank:   [2, 0, 0, 0, 1, 0, 0]
MST: [(4,5), (0,3), (2,4), (3,5)]
```

*Check:* now 0 is root for {0,3,4,5,2}

---

**Step 5: Edge 0-1 (weight 9)**

* `find(0)=0`, `find(1)=1` → different sets → union
* rank[0]=2, rank[1]=0 → attach 1 under 0

```
parent: [0, 0, 4, 0, 0, 4, 6]
rank:   [2, 0, 0, 0, 1, 0, 0]
MST: [(4,5), (0,3), (2,4), (3,5), (0,1)]
```

---

**Step 6: Edge 1-4 (weight 9)**

* `find(1)=0`, `find(4)=0` → same set → skip

---

**Step 7: Edge 1-2 (weight 10)**

* `find(1)=0`, `find(2)=0` → same set → skip

---

**Step 8: Edge 1-3 (weight 11)**

* `find(1)=0`, `find(3)=0` → same set → skip

---

**Step 9: Edge 3-4 (weight 13)**

* `find(3)=0`, `find(4)=0` → same set → skip

---

**Step 10: Edge 4-6 (weight 14)**

* `find(4)=0`, `find(6)=6` → different sets → union
* rank[0]=2, rank[6]=0 → attach 6 under 0

```
parent: [0, 0, 4, 0, 0, 4, 0]
rank:   [2, 0, 0, 0, 1, 0, 0]
MST: [(4,5), (0,3), (2,4), (3,5), (0,1), (4,6)]
```

✅ All vertices connected, MST complete (6 edges for 7 nodes)

---

**Step 11: Edge 5-6 (weight 15)**

* `find(5)=0`, `find(6)=0` → same set → skip

---

### 4️⃣ Final MST

Edges in MST:

```
(4,5)=4
(0,3)=7
(2,4)=7
(3,5)=8
(0,1)=9
(4,6)=14
```

**Total weight:** 4 + 7 + 7 + 8 + 9 + 14 = **49**

---

### 5️⃣ Summary of Rank Usage

* Rank keeps trees shallow during unions.
* Only updated when **merging equal-rank roots**.
* `find()` becomes almost O(1) due to shallow tree.
* Example: after union(3,5), rank[0] increased because two trees of rank 1 were merged.

---

If you want, I can also **draw the MST tree diagram** showing **parent-child hierarchy and rank values** visually — it makes it super clear which node is root of each set.

Do you want me to make that diagram?


Ah! Perfect question — this is the **alternative to using `rank[]`** called **union by size**. Let’s carefully break it down.

---

### 1️⃣ Concept of `size[]`

* `size[x]` stores the **number of nodes in the set whose root is `x`**.
* When we union two sets, we **attach the smaller set under the bigger set** and update the size of the new root.
* The goal is the same as `rank[]`: **keep trees shallow**, so `find()` is fast.

---

### 2️⃣ How your code works

```java
if (pu != pv) {
    if (size[pu] > size[pv]) {
        size[pu] += size[pv];
        parent[pv] = pu;
    } else {
        size[pv] += size[pu];
        parent[pu] = pv;
    }
}
```

Got it! Let’s go **step by step** and explain how your `union` function works, especially with the **rank array**, and relate it to your edges.

---

### 1️⃣ What `union` does

The `union(int x, int y)` function is part of the **Disjoint Set Union (DSU)**, also called Union-Find.

Its goal: **combine two sets** if `x` and `y` belong to different sets.

Steps:

```java
int px = find(x);
int py = find(y);

if (px == py) return;
```

* `find(x)` returns the **representative (root)** of the set that `x` belongs to.
* If `px == py`, it means `x` and `y` are already in the **same set**, so we **do nothing**.

---

### 2️⃣ Using the `rank` array

```java
if (rank[px] < rank[py]) {
    parent[px] = py;
} else if (rank[px] > rank[py]) {
    parent[py] = px;
} else {
    parent[py] = px;
    rank[px]++;
}
```

* `rank[i]` is **an estimate of the tree height** for the set whose root is `i`.
* **Purpose:** Attach the **smaller tree** under the **larger tree** to keep the DSU trees **shallow**, which makes `find()` faster.

**Cases explained:**

1. `rank[px] < rank[py]` → attach `px` under `py`

   * Smaller tree under larger tree

2. `rank[px] > rank[py]` → attach `py` under `px`

   * Same idea, larger tree remains root

3. `rank[px] == rank[py]` → choose one as root (here `px`) and **increase its rank by 1**

   * Because the height of the tree **increases by 1** after merging two equal-height trees

---

### 3️⃣ Example with your edges

Let’s say we are building **Kruskal’s MST** using your edges:

```java
edges.add(new Edge(0, 3, 7));   // A-D
edges.add(new Edge(0, 1, 9));   // A-B
edges.add(new Edge(1, 2, 10));  // B-C
edges.add(new Edge(1, 4, 9));   // B-E
edges.add(new Edge(1, 3, 11));  // B-D
edges.add(new Edge(2, 4, 7));   // C-E
edges.add(new Edge(3, 4, 13));  // D-E
edges.add(new Edge(3, 5, 8));   // D-F
edges.add(new Edge(4, 5, 4));   // E-F
edges.add(new Edge(4, 6, 14));  // E-G
edges.add(new Edge(5, 6, 15));  // F-G
```

---

**Step by step union process (simplified):**

1. Pick **edge with smallest weight first** (for minimum MST).

   * E-F (4) → union(4, 5)

     * rank[4] = 0, rank[5] = 0 → make 4 the root → rank[4] = 1

2. Next smallest → A-D (7) → union(0, 3)

   * rank[0] = 0, rank[3] = 0 → 0 becomes root → rank[0] = 1

3. Next → C-E (7) → union(2, 4)

   * rank[2] = 0, rank[4] = 1 → attach 2 under 4 → rank[4] stays 1

4. Next → D-F (8) → union(3, 5)

   * find(3) = 0, find(5) = 4
   * rank[0] = 1, rank[4] = 1 → attach 4 under 0 → rank[0] = 2

…and so on.

Notice how **rank prevents tall trees** by keeping smaller trees under larger ones.

---

✅ **Key points about rank**:

* Rank ≠ number of nodes; it’s an **upper bound on height**.
* Rank is only updated when **two trees of equal height are merged**.
* Helps make `find()` almost O(1) (amortized) in large graphs.

---

If you want, I can **draw a full step-by-step MST tree for all your edges** showing **parents and rank updates** at each union — it makes it crystal clear.

Do you want me to do that?
          0 (rank=2)  [A]
        /  |   |   \
     1(0) 3(0) 4(1) 6(0)
              / \
           2(0) 5(0)




* `pu` = root of first set, `pv` = root of second set.
* Compare sizes: attach **smaller set under larger set**.
* Update the `size` of the **new root** by adding sizes of both sets.
* After union, `find()` stays efficient because the taller/smaller tree strategy is applied automatically via size.

---

### 3️⃣ Difference between `size[]` and `rank[]`

| Feature     | rank[]                                    | size[]                                                     |
| ----------- | ----------------------------------------- | ---------------------------------------------------------- |
| Stores      | Estimated height of tree                  | Number of nodes in the set                                 |
| Union logic | Attach smaller height under larger height | Attach smaller size under larger size                      |
| Rank update | Only increases when heights equal         | Always update size of new root                             |
| Advantage   | Keeps tree height small                   | Keeps tree height small and also tracks set size           |
| Use case    | MST or general DSU                        | When you need **size of components** (like friend circles) |

---

### 4️⃣ Why union by size works in MST too

* In Kruskal, `size[]` is **not needed for MST weight calculation**; you only need union to avoid cycles.
* Using `size[]` instead of `rank[]` still guarantees almost **O(α(N))** per operation.
* The only extra thing `size[]` gives you is the **size of the set**, which is exactly what you need for the **Friendship problem**.

---

### 5️⃣ Example

Suppose sets `{0,3}` (size=2) and `{2,4,5}` (size=3) are to be united:

* `size[pu]=2`, `size[pv]=3` → attach smaller under bigger:

```
parent[pu] = pv
size[pv] = 3 + 2 = 5
```

* Now the new root has `size=5`.
* Future `find()` calls remain efficient because the smaller tree is under the bigger tree.

---

### ✅ Key takeaway

* `rank[]` and `size[]` are **two alternative ways** to make DSU efficient.
* **Use `rank[]`** if you care only about tree height (MST, connectivity).
* **Use `size[]`** if you also want to **know the size of each connected component** (friend circles, clusters).

---

If you want, I can rewrite your **Help the King MST code using `size[]` instead of `rank[]`** — it’s basically the same but easy to understand.

Do you want me to do that?
 
Ah! You want to understand **how the `union` works step by step** in Kruskal’s algorithm for your specific graph. Let’s go slowly and clearly.

We have **vertices** 0–6 (`A–G`) and the edges you listed.

---

### Step 1: Prepare

* Sort edges in **ascending order** (for minimum MST):

| Edge      | Weight |
| --------- | ------ |
| E-F (4-5) | 4      |
| A-D (0-3) | 7      |
| C-E (2-4) | 7      |
| D-F (3-5) | 8      |
| A-B (0-1) | 9      |
| B-E (1-4) | 9      |
| B-C (1-2) | 10     |
| B-D (1-3) | 11     |
| D-E (3-4) | 13     |
| E-G (4-6) | 14     |
| F-G (5-6) | 15     |

* Make **DSU sets** for each vertex:

```
0: {0}, 1: {1}, 2: {2}, 3: {3}, 4: {4}, 5: {5}, 6: {6}
```

---

### Step 2: Process edges (Union-Find)

1. **Edge E-F (4-5, weight 4)**

   * `find(4) = 4`, `find(5) = 5` → different sets
   * **Add edge to MST**
   * **Union(4,5)** → combine sets `{4,5}`

```
Sets: {0}, {1}, {2}, {3}, {4,5}, {6}
MST weight = 4
```

2. **Edge A-D (0-3, weight 7)**

   * `find(0)=0`, `find(3)=3` → different sets
   * **Add edge**
   * **Union(0,3)** → `{0,3}`

```
Sets: {0,3}, {1}, {2}, {4,5}, {6}
MST weight = 11
```

3. **Edge C-E (2-4, weight 7)**

   * `find(2)=2`, `find(4)=4` → different sets
   * **Add edge**
   * **Union(2,4)** → `{2,4,5}`

```
Sets: {0,3}, {1}, {2,4,5}, {6}
MST weight = 18
```

4. **Edge D-F (3-5, weight 8)**

   * `find(3)=0` (from set {0,3}), `find(5)=2` (from set {2,4,5}) → different sets
   * **Add edge**
   * **Union(0,2)** → combine `{0,3}` and `{2,4,5}` → `{0,2,3,4,5}`

```
Sets: {0,2,3,4,5}, {1}, {6}
MST weight = 26
```

5. **Edge A-B (0-1, weight 9)**

   * `find(0)=0`, `find(1)=1` → different sets
   * **Add edge**
   * **Union(0,1)** → combine `{0,2,3,4,5}` and `{1}` → `{0,1,2,3,4,5}`

```
Sets: {0,1,2,3,4,5}, {6}
MST weight = 35
```

6. **Edge B-E (1-4, weight 9)**

   * `find(1)=0`, `find(4)=0` → same set
   * **Skip edge** (would form cycle)

7. **Edge B-C (1-2, weight 10)**

   * `find(1)=0`, `find(2)=0` → same set
   * **Skip edge**

8. **Edge B-D (1-3, weight 11)**

   * `find(1)=0`, `find(3)=0` → same set
   * **Skip edge**

9. **Edge D-E (3-4, weight 13)**

   * `find(3)=0`, `find(4)=0` → same set
   * **Skip edge**

10. **Edge E-G (4-6, weight 14)**

    * `find(4)=0`, `find(6)=6` → different sets
    * **Add edge**
    * **Union(0,6)** → combine all into one set `{0,1,2,3,4,5,6}`

```
Sets: {0,1,2,3,4,5,6}
MST weight = 49
```

11. **Edge F-G (5-6, weight 15)**

    * `find(5)=0`, `find(6)=0` → same set
    * **Skip edge**

---

### ✅ Step 3: Resulting MST

Edges in MST:

* E-F (4-5) → 4
* A-D (0-3) → 7
* C-E (2-4) → 7
* D-F (3-5) → 8
* A-B (0-1) → 9
* E-G (4-6) → 14

**Total weight = 4 + 7 + 7 + 8 + 9 + 14 = 49**

---

### How `union` works here

* The `union(u, v)` **merges two disjoint sets** (connected components) so that future edges can detect cycles.
* Example: `union(0,2)` merged `{0,3}` and `{2,4,5}` → all of them now have the same representative/root.
* After union, any edge connecting two vertices in the same set is skipped to **avoid cycles**.

---

If you want, I can **draw a clear diagram showing each union step and which edges are in MST** — it makes it **super easy to visualize**.

Do you want me to do that?


### max

```java
class Edge {
    int u, v, w;
}

Arrays.sort(edges, (a, b) -> b.w - a.w); // Descending

DSU dsu = new DSU(V);
int maxCost = 0;

for (Edge e : edges) {
    if (dsu.find(e.u) != dsu.find(e.v)) {
        dsu.union(e.u, e.v);
        maxCost += e.w;
    }
}
#########################
import java.util.*;

// Edge class
class Edge {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}

// Disjoint Set Union (Union-Find)
class DSU {
    int[] parent, rank;

    DSU(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;
    }

    // Find with path compression
    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    // Union by rank
    void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }
    }
}

public class MaximumSpanningTree {

    public static void main(String[] args) {

        int V = 7; // number of vertices (A=0, B=1, ..., G=6)

        // Edge list
        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 3, 7));   // A-D
        edges.add(new Edge(0, 1, 9));   // A-B
        edges.add(new Edge(1, 2, 10));  // B-C
        edges.add(new Edge(1, 4, 9));   // B-E
        edges.add(new Edge(1, 3, 11));  // B-D
        edges.add(new Edge(2, 4, 7));   // C-E
        edges.add(new Edge(3, 4, 13));  // D-E
        edges.add(new Edge(3, 5, 8));   // D-F
        edges.add(new Edge(4, 5, 4));   // E-F
        edges.add(new Edge(4, 6, 14));  // E-G
        edges.add(new Edge(5, 6, 15));  // F-G

        // Sort edges in descending order (MAX spanning tree)
        edges.sort((a, b) -> b.w - a.w);

        DSU dsu = new DSU(V);
        int maxCost = 0;

        System.out.println("Edges in Maximum Spanning Tree:");

        for (Edge e : edges) {
            if (dsu.find(e.u) != dsu.find(e.v)) {
                dsu.union(e.u, e.v);
                maxCost += e.w;
                System.out.println(e.u + " - " + e.v + " : " + e.w);
            }
        }

        System.out.println("Maximum Electricity Consumption = " + maxCost);
    }
}

Good question 👍
Let me explain this **visually + conceptually**, very slowly and clearly.

---

## 1️⃣ What does the `Edge` class represent?

```java
class Edge {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}
```

👉 One **Edge object = one road**

Example:

```java
new Edge(0, 3, 7)
```

Means:

* `u = 0` → A
* `v = 3` → D
* `w = 7` → electricity cost

So this represents the road **A — D (7)**.

---

## 2️⃣ What is `ArrayList<Edge>`?

```java
List<Edge> edges = new ArrayList<>();
```

This means:

* `edges` is a **list**
* Each element inside it is an **Edge object**

Think of it like a **box of roads**.

---

## 3️⃣ How are we adding edges to the ArrayList?

### Syntax:

```java
edges.add(new Edge(u, v, w));
```

This does **two things at once**:

1. Creates an `Edge` object
2. Stores it inside the `ArrayList`

---

## 4️⃣ Example: Adding ONE edge

```java
edges.add(new Edge(0, 3, 7));
```

### In memory, it looks like:

| Index | Edge object     |
| ----- | --------------- |
| 0     | (u=0, v=3, w=7) |

Which means:

```
A ----7---- D
```

---

## 5️⃣ Adding MULTIPLE edges

```java
edges.add(new Edge(0, 3, 7));   // A-D
edges.add(new Edge(0, 1, 9));   // A-B
edges.add(new Edge(1, 2, 10));  // B-C
```

### ArrayList now looks like:

| Index | u | v | w  |
| ----- | - | - | -- |
| 0     | 0 | 3 | 7  |
| 1     | 0 | 1 | 9  |
| 2     | 1 | 2 | 10 |

Visually:

```
A ---7--- D
A ---9--- B
B ---10-- C
```

---

## 6️⃣ Why do we use numbers instead of A, B, C?

Java works with **integers**, so we map:

| Node | Number |
| ---- | ------ |
| A    | 0      |
| B    | 1      |
| C    | 2      |
| D    | 3      |
| E    | 4      |
| F    | 5      |
| G    | 6      |

So:

```java
edges.add(new Edge(4, 6, 14)); // E-G
```

Means:

```
E ----14---- G
```

---

## 7️⃣ What happens after adding edges?

### Sorting:

```java
edges.sort((a, b) -> b.w - a.w);
```

Now the list becomes:

| Order | Edge     |
| ----- | -------- |
| 1     | F-G (15) |
| 2     | E-G (14) |
| 3     | D-E (13) |
| 4     | B-D (11) |
| 5     | B-C (10) |
| ...   | ...      |

---

## 8️⃣ How Kruskal uses this list

```java
for (Edge e : edges) {
    if (dsu.find(e.u) != dsu.find(e.v)) {
        dsu.union(e.u, e.v);
        maxCost += e.w;
    }
}
```

Step-by-step:

1. Take **highest weight edge**
2. Check if it forms a cycle
3. If not → add it to tree

---

## 🔑 Simple mental picture (VERY IMPORTANT)

Think like this:

> **ArrayList<Edge> = list of roads**
> **Each Edge = (from, to, cost)**
> **Kruskal picks roads one by one**

---

## 📝 Exam-style explanation (2 lines)

> The Edge class stores two vertices and their edge weight.
> All edges are stored in an ArrayList, sorted by weight, and processed one by one in Kruskal’s algorithm.

---

If you want next, I can:

* Draw this as a **handwritten-style table**
* Show **dry run using your exact graph**
* Convert it to **adjacency list version**
* Explain **why cycle is avoided**

Just tell me 😊
#####


mst minimum

```java

import java.io.*;
import java.util.*;

public class B {

    public static void main(String args[]) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] edges = new int[M][3];

        // Read edges
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            edges[i][0] = Integer.parseInt(st.nextToken());
            edges[i][1] = Integer.parseInt(st.nextToken());
            edges[i][2] = Integer.parseInt(st.nextToken());
        }

        // Sort edges by weight (ascending)
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        // DSU arrays
        int[] parent = new int[N + 1];
        int[] size = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        long totalCost = 0;
        int usedEdges = 0;

        // Kruskal's algorithm
        for (int i = 0; i < M && usedEdges < N - 1; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            // Find root of u
            int pu = u;
            while (parent[pu] != pu) {
                parent[pu] = parent[parent[pu]]; // path compression
                pu = parent[pu];
            }

            // Find root of v
            int pv = v;
            while (parent[pv] != pv) {
                parent[pv] = parent[parent[pv]]; // path compression
                pv = parent[pv];
            }

            // If roots are different, merge
            if (pu != pv) {
                if (size[pu] > size[pv]) {
                    size[pu] += size[pv];   // update size first
                    parent[pv] = pu;        // then attach
                } else {
                    size[pv] += size[pu];   // update size first
                    parent[pu] = pv;        // then attach
                }
                totalCost += w;
                usedEdges++;
            }
        }

        System.out.println(totalCost);
    }
}

Alright, let’s go **line by line** and **dry run the code** using your example.

### Input

```
5 7
1 2 8
1 4 3
1 5 4
2 4 8
2 3 5
4 3 4
3 5 5
```

This means

* **N = 5 cities**
* **M = 7 roads**

Our goal is to keep **5 − 1 = 4 roads** with **minimum total cost**.

---

## Step 1: Read input

```java
int N = Integer.parseInt(st.nextToken()); // 5
int M = Integer.parseInt(st.nextToken()); // 7
```

---

## Step 2: Store all edges

Each edge is stored as:

```
[u, v, weight]
```

After reading input, `edges` looks like:

```
[1, 2, 8]
[1, 4, 3]
[1, 5, 4]
[2, 4, 8]
[2, 3, 5]
[4, 3, 4]
[3, 5, 5]
```

---

## Step 3: Sort edges by weight

```java
Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));
```

After sorting:

| Order | Edge | Cost |
| ----- | ---- | ---- |
| 1     | 1–4  | 3    |
| 2     | 1–5  | 4    |
| 3     | 4–3  | 4    |
| 4     | 2–3  | 5    |
| 5     | 3–5  | 5    |
| 6     | 1–2  | 8    |
| 7     | 2–4  | 8    |

---

## Step 4: Initialize DSU

```java
parent[i] = i;
size[i] = 1;
```

Initially:

```
parent: [1, 2, 3, 4, 5]
size:   [1, 1, 1, 1, 1]
```

Each node is its own component.

---

## Step 5: Process edges one by one

We stop when `usedEdges == 4`.

---

### Edge 1: (1, 4) cost 3

Find parent of 1 → 1
Find parent of 4 → 4

Different components → **take edge**

```
parent[4] = 1
size[1] = 2
totalCost = 3
usedEdges = 1
```

Components:

```
{1,4}   {2}   {3}   {5}
```

---

### Edge 2: (1, 5) cost 4

Find parent of 1 → 1
Find parent of 5 → 5

Different → **take edge**

```
parent[5] = 1
size[1] = 3
totalCost = 7
usedEdges = 2
```

Components:

```
{1,4,5}   {2}   {3}
```

---

### Edge 3: (4, 3) cost 4

Find parent of 4 → 1
Find parent of 3 → 3

Different → **take edge**

```
parent[3] = 1
size[1] = 4
totalCost = 11
usedEdges = 3
```

Components:

```
{1,3,4,5}   {2}
```

---

### Edge 4: (2, 3) cost 5

Find parent of 2 → 2
Find parent of 3 → 1

Different → **take edge**

```
parent[2] = 1
size[1] = 5
totalCost = 16
usedEdges = 4
```

Now we already have **N − 1 = 4 edges**, so we stop.

Components:

```
{1,2,3,4,5}
```

---

## Step 6: Output

```java
System.out.println(totalCost);
```

### Final Answer

```
16
```

---

## Which edges were chosen?

✔ 1–4 (3)
✔ 1–5 (4)
✔ 4–3 (4)
✔ 2–3 (5)

Total = **3 + 4 + 4 + 5 = 16**

---

## Why edges like (3–5) were skipped

When we reached `(3,5)`:

* 3 and 5 already had the **same parent**
* Adding it would form a **cycle**
* MST never allows cycles

---

## Core idea in one sentence

We always pick the **cheapest road that connects two different groups** until all cities become one group.

If you want, I can now:

* Trace **path compression step by step**
* Explain **why sorting is mandatory**
* Convert this into **Prim in one main**
* Show a **visual diagram of components**




---

## Why do we need exactly **N − 1 roads**?

You have

* **N cities (nodes)**
* You want them **all connected**
* You are **not allowed to create cycles** (because extra roads increase cost and are unnecessary)

Such a structure is called a **tree**.

---

## Key facts about a tree (very important)

For **any tree**:

> **Number of edges = Number of nodes − 1**

So:

* 1 node → 0 edges
* 2 nodes → 1 edge
* 3 nodes → 2 edges
* 5 nodes → **4 edges**

This is **always true**, no exceptions.

---

## Intuition (no formulas)

Start with 5 isolated cities:

```
1   2   3   4   5
```

### Add roads one by one:

1. First road connects 2 cities
   Components reduce from 5 → 4

2. Second road connects another city
   Components reduce from 4 → 3

3. Third road
   Components reduce from 3 → 2

4. Fourth road
   Components reduce from 2 → 1 (everything connected)

Now all cities are connected.

👉 You used **4 roads**.

---

## What happens if you add one more road?

You already have:

```
All cities connected
```

Adding another road will:

* Connect two cities that already have a path
* Create a **cycle**
* Increase cost
* Give **no benefit**

So it must be avoided.

---

## Why MST stops at N − 1 edges

In the code:

```java
usedEdges < N - 1
```

Because:

* Less than N − 1 → graph is **disconnected**
* More than N − 1 → graph has **cycles**
* Exactly N − 1 → **connected + minimal**

This is the **only valid size** for minimum maintenance cost.

---

## Relating to your example

```
N = 5
```

Minimum roads needed:

```
5 − 1 = 4
```

That’s why we stop after selecting **4 edges** and ignore the rest.

---

## One-line rule to remember (very important for exams & contests)

> **To connect N nodes with minimum cost and no cycles, you must select exactly N − 1 edges.**

If you want, I can:

* Prove this mathematically
* Show a counterexample if you use N edges
* Explain how DSU detects cycles visually

```java 
import java.io.*;
import java.util.*;

public class B {

    public static void main(String args[]) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] edges = new int[M][3];

        // Read edges
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            edges[i][0] = Integer.parseInt(st.nextToken());
            edges[i][1] = Integer.parseInt(st.nextToken());
            edges[i][2] = Integer.parseInt(st.nextToken());
        }

        // Sort edges by weight (ascending)
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        // DSU arrays
        int[] parent = new int[N + 1];
        int[] size = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        long totalCost = 0;
        int usedEdges = 0;

        // Kruskal's algorithm
        for (int i = 0; i < M && usedEdges < N - 1; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            // Find root of u
            int pu = u;
            while (parent[pu] != pu) {
                pu = parent[parent[pu]]; // path compression
            }

            // Find root of v
            int pv = v;
            while (parent[pv] != pv) {
                pv = parent[parent[pv]]; // path compression
            }

            // If roots are different, merge
            if (pu != pv) {
                if (size[pu] > size[pv]) {
                    size[pu] += size[pv];   // update size first
                    parent[pv] = pu;        // then attach
                } else {
                    size[pv] += size[pu];   // update size first
                    parent[pu] = pv;        // then attach
                }
                totalCost += w;
                usedEdges++;
            }
        }

        System.out.println(totalCost);
    }
}
