Here’s the clear and correct comparison:

### **Minimum number of swaps needed**

If your goal is **minimum swaps to sort an array**, the answer is:

## ✅ **Selection Sort gives the minimum number of swaps.**

### **Why?**

* **Bubble sort** and **Insertion sort** may do *many* swaps — every adjacent exchange counts as a swap.
* **Selection sort** performs **exactly (n − 1) swaps in the worst case**, because:

  * Each iteration, it finds the minimum element and swaps it into position **once**.
* And more importantly:

  * The theoretical **minimum number of swaps to sort any array** is found by counting cycles in the permutation.
  * **Selection sort naturally achieves this (or very close to it)** because it only swaps when needed.

### 🔥 Final Answer:

```
Minimum swaps → Selection Sort
```

If you want, I can also show a Java code that computes the absolute minimum swaps for any array.


If you compare **Bubble**, **Insertion**, and **Selection** sort by **number of swaps**, the one that takes the **maximum** swaps is:

# ✅ **Bubble Sort** (worst case)

### **Reason**

* **Bubble sort swaps every time it finds an inversion.**
* Worst case (reverse sorted array):
  **Number of swaps = number of inversions = O(n²)**
  Example: Reverse array of size `n` → swaps =

  ```
  n(n−1)/2
  ```

---

### **Insertion Sort**

* Similar to bubble sort, it swaps (or shifts) a lot — also up to **O(n²)** swaps in worst case.
* But usually still **less than bubble sort**, because insertion sort *shifts* instead of swapping each inversion.

---

### **Selection Sort**

* Always does **at most n − 1 swaps**, regardless of input.
* So it is **much smaller** in swap count.

---

## 🔥 Final Ranking (maximum to minimum swaps)

1. **Bubble Sort** → maximum swaps
2. **Insertion Sort** → high but less than bubble
3. **Selection Sort** → minimum swaps (≤ n − 1)

If you want, I can also provide example arrays showing swap counts for each.




For safety and flexibility, **use the weighted approach** with `ArrayList<int[]>[]`. Here’s why:

1. **Weighted approach can handle unweighted too**:

   * For unweighted graphs, you can just store the neighbor with a dummy weight (e.g., `1` or `0`).
   * Example: `adj[u].add(new int[]{v, 1});`

2. **More future-proof**:

   * Later, if the problem adds weights, you won’t need to change the adjacency list structure.

3. **Consistent access**:

   * You always access edges as `int[] edge = adj[u].get(i); int v = edge[0]; int w = edge[1];`
   * Works for both weighted and unweighted without rewriting the graph code.

✅ So the safe declaration:

```java
ArrayList<int[]>[] adj = new ArrayList[n+1];
for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
```

Adding edges (weighted or unweighted):

```java
// unweighted
adj[u].add(new int[]{v, 1});

// weighted
adj[u].add(new int[]{v, w});
```

This gives you **one structure that works in all cases**.

If you want, I can rewrite your previous snippet fully using this safe method. Do you want me to do that?


   ##     ArrayList<int[]>[] adj =new ArrayList[n+1];   --->     adj[u].add(new int[]{v, w});

   ## ArrayList<Integer>[] adj = new ArrayList[n+1]; --->     adj[u].add(v); // ✅ fixed



