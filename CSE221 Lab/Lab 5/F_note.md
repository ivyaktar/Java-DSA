You are given a directed unweighted graph with 𝑁 nodes and 𝑀 edges. The nodes are numbered from 1 to 𝑁. The graph contains no self-loops or multiple edges. Write a code to find if there is any cycle in the graph. In graph theory, a cycle in a graph is a non-empty trail in which only the first and last vertices are equal. [Wikipedia] Input The first line contains four integers 𝑁 and 𝑀 (1≤𝑁≤2×105,1≤𝑀≤2×105) — the number of vertices and total number of edges. The next 𝑀 lines will contain two integers 𝑢𝑖,𝑣𝑖(1≤𝑢𝑖,𝑣𝑖≤𝑁) — denoting there is an edge from city 𝑢𝑖 to city 𝑣𝑖. Output Print YES if the graph contains any cycle, otherwise print NO. Examples inputCopy 4 7 1 3 1 2 2 4 3 1 2 3 4 3 4 1 outputCopy YES inputCopy 6 5 6 4 6 3 4 5 6 2 4 1 outputCopy NO

Got you 👍 let’s slow this **wayyy down** and do it like you’re learning graphs for the first time. No tricks, no fancy words. Just clean logic.

I’ll use **DFS**, because BFS is *not great* for detecting cycles in **directed** graphs in a beginner friendly way.

---

## First: what does “cycle” mean here?

In a **directed** graph:

```
1 → 2 → 3
↑       ↓
← ← ← ← ←
```

If you start at a node and **come back to it following arrow directions**, that’s a cycle.

---

## The beginner idea (important ✅)

When doing DFS, a node can be in **three simple situations**:

| Meaning | What it says                                      |
| ------- | ------------------------------------------------- |
| 0       | I haven’t touched this node                       |
| 1       | I started visiting this node but I'm not done yet |
| 2       | I’m done with this node forever                   |

Think of it like:

* `1` = node is **currently in the call stack**
* `2` = node is **safe and done**

---

## The golden rule (this detects cycles)

> ❗ If during DFS you go to a node that is **already being visited (`1`)**,
> ✅ **cycle found**

That’s it. No more magic.

---

## Step-by-step DFS logic

### DFS(node):

1. Mark node as **visiting (1)**
2. For every neighbor:

   * If neighbor is **unvisited (0)** → DFS(neighbor)
   * If neighbor is **visiting (1)** → ❗ cycle
3. After all neighbors → mark node as **finished (2)**

---

## Why we start DFS from every node

The graph may be **disconnected**, so we check every node just in case.

---

## Very beginner friendly Java code (clean & readable)

```java
import java.io.*;
import java.util.*;

public class Main {
    static ArrayList<Integer>[] graph;
    static int[] visited;
    static boolean cycleFound = false;

    static void dfs(int node) {
        visited[node] = 1; // currently visiting

        for (int next : graph[node]) {
            if (visited[next] == 0) {
                dfs(next);
            }
            else if (visited[next] == 1) {
                // back to a node still in DFS path
                cycleFound = true;
                return;
            }
        }

        visited[node] = 2; // completely done
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        graph = new ArrayList[N + 1];
        visited = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            graph[u].add(v);
        }

        for (int i = 1; i <= N; i++) {
            if (visited[i] == 0) {
                dfs(i);
                if (cycleFound) break;
            }
        }

        if (cycleFound)
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}
```

---

## Walking through Example 1 (super simple)

```
1 → 3
↑   ↓
← ←
```

### DFS(1)

* mark 1 = visiting
* go to 3

### DFS(3)

* mark 3 = visiting
* go to 1 ✅ already visiting → **CYCLE**

---

## Why BFS is harder here (don’t worry)

BFS needs **in-degree and topological sorting**, which feels confusing early on.
DFS matches recursion + “am I revisiting myself?” thinking → easier.

---

If you want next, I can:

* Draw this **line by line with stack visualization**
* Convert this logic into **plain English pseudocode**
* Show **why undirected graphs are different**

Just tell me what you want 👍
