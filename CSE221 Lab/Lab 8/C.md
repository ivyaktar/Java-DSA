C. Again MST
time limit per test1 second
memory limit per test256 megabytes
You are given a bidirectional weighted graph with 𝑁 nodes and 𝑀 edges. The nodes are numbered from 1 to 𝑁. The graph contains no self-loops or multiple edges.

Your task is to find the total cost of the second-best Minimum Spanning Tree. If no such tree exists, print −1.

Note: The second-best MST must have a total weight strictly greater than that of the best (minimum) MST.

Input
The first line contains four integers 𝑁,𝑀(2≤𝑁≤103,1≤𝑀≤2×103) — the number of vertices, total number of edges.

The next 𝑀 lines will contain three integers 𝑢𝑖,𝑣𝑖,𝑤𝑖(1≤𝑢𝑖,𝑣𝑖≤𝑁,1≤𝑤𝑖≤106) — there is an edge between the node 𝑢𝑖 and the node 𝑣𝑖 with a weight 𝑤𝑖.

Output
Output the total cost of the second-best Minimum Spanning Tree. If no such tree exists, print −1.

Examples
inputCopy
6 7
1 2 1
2 3 2
3 1 3
1 4 5
4 5 4
5 6 5
6 4 5
outputCopy
18
inputCopy
5 5
1 2 3
2 3 4
3 4 5
4 5 1
5 1 2
outputCopy
11



Not exactly — there is a misunderstanding in the flow.

### Important clarification

**BFS never removes or inserts edges.**
BFS is only used to **inspect/traverse the already-built MST** to find the **largest 1 or 2 edge weights on the path between two nodes**.

The removing/inserting of edges happens **inside Kruskal’s algorithm using DSU**, not in BFS.

---

### Where edge remove/insert actually happens

| Algorithm Part                | Removes edge?                                        | Inserts edge?             | Purpose                         |
| ----------------------------- | ---------------------------------------------------- | ------------------------- | ------------------------------- |
| **Kruskal (DSU + sorting)**   | Yes (exclude 1 edge at a time when testing 2nd best) | Yes (adds edges greedily) | Builds MST & tries alternatives |
| **BFS**                       | ❌ No                                                 | ❌ No                      | Just finds max edges on a path  |
| **MST adjacency list `tree`** | ❌ Not modified                                       | ❌ Not modified            | Static structure for BFS        |

---

### What second-best MST logic really does

For every edge that is **in the MST**, we try:

1. **Exclude (remove) that 1 edge** temporarily inside Kruskal:

   ```java
   if (exclude != null && e matches exclude) continue;
   ```
2. Kruskal will then try to **insert other smallest edges** (including non-MST ones) to reconnect the tree.
3. If the new tree again becomes a valid MST with `N-1` edges, we compare cost.

But the **original MST stored in `tree` is never changed**.

---

### So when BFS runs

It sees something like this (example `N = 5` MST):

```
1 - 2 (3)
2 - 3 (4)
3 - 4 (5)
4 - 5 (1)
```

BFS walks through this tree to answer queries like:

> What are the top 2 largest edge weights on path from 1 to 4?

It will return `(5, 4)` but **will not delete 5 or insert anything**.

---

### If we trace your belief:

> “In BFS one edge should be removed and another inserted”

That is incorrect because:

* BFS does not rebuild the tree
* It only reads the tree
* It never changes the DSU or adjacency list

---

### Correct mental model

```
Kruskal builds MST (N-1 edges) → stored in adjacency list
For each MST edge:
    Kruskal(excluding that edge) tries to build another MST
    BFS later checks max edges in original MST path for optimization
Print 2nd best cost
```

---

### Final answer

**Edge remove/insert = Kruskal + DSU**
**BFS = only traversal, no modification**

---

If you want, I can also show a dry run of:

* how Kruskal rebuilds MST when one edge is excluded
* and how BFS finds max edges on path afterward

But remember: **BFS never modifies the MST.**



















This is an **important step up from normal MST**, so I’ll be very systematic and **stick to your exact coding style** (single `main`, DSU, Kruskal-style logic).

---

# Core idea (before code)

* **Best MST** → normal Kruskal
* **Second-best MST** →
  take the MST, then **force exactly one different edge** and rebuild MST

More precisely:

1. Build the **best MST**, store:

   * total cost `mstCost`
   * which edges are **used in MST**
2. For **each edge used in MST**:

   * temporarily **remove that edge**
   * rebuild MST using all other edges
   * if it connects all nodes and cost > `mstCost`
     → candidate second MST
3. Pick the **minimum** among those candidates

Constraints are small (`N ≤ 1000`, `M ≤ 2000`), so this works.

---

#
