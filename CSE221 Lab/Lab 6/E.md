E. Nearest Tour Destination
time limit per test1 second
memory limit per test256 megabytes
Forbidden Keywords for the Quiz: open, file, creat(, fstream, thread, process, system(, exec(

You are given an undirected unweighted graph with 𝑁 nodes and 𝑀 edges. The nodes are numbered from 1 to 𝑁. The graph contains no self-loops and no multiple edges.

There are 𝑆 sources and 𝑄 destinations. For each destination node, find the length of the shortest path from any source node to that destination. If a destination is unreachable from all sources, output −1.

Input
The first line contains four integers 𝑁,𝑀,𝑆,𝑄 1≤𝑁≤2×105,0≤𝑀≤3×105,1≤𝑆≤𝑁,1≤𝑄≤𝑁 — the number of nodes, the number of edges, the number of source nodes, and the number of destination nodes.

The next 𝑀 lines will contain two integers 𝑢𝑖,𝑣𝑖(1≤𝑢𝑖,𝑣𝑖≤𝑁) — denoting there is an edge from node 𝑢𝑖 to node 𝑣𝑖.

The next line contains 𝑆 (1≤𝑆𝑖≤𝑁) integers representing the source nodes, and the final line contains 𝑄 (1≤𝑄𝑖≤𝑁) integers representing the destination nodes. A node may appear both as a source and as a destination.

Output
The output should consist of 𝑄 integers separated by spaces. The 𝑗-th integer denotes the length of the shortest path from any source node to the 𝑗-th destination node. If no such path exists for a destination node, print −1 for that destination. A node may be both a source and a destination, in which case the answer for that destination is 0.

Examples
inputCopy
8 6 2 4
1 2
2 3
4 5
6 7
7 8
2 6
1 6
3 5 6 8
outputCopy
2 -1 0 2 
inputCopy
18 17 4 10
1 2
2 3
3 4
4 1
3 5
5 6
6 7
8 9
9 10
10 8
10 11
11 12
9 13
13 14
15 16
16 17
17 15
15 1 6 8
14 3 10 7 1 12 11 5 18 16
outputCopy
3 2 1 1 0 3 2 1 -1 1 


Let’s **visualize the multi source BFS step by step** using the **first input example**, exactly how the code behaves.

---

## Input 1

```
N = 8, M = 6, S = 2, Q = 4

Edges:
1 - 2
2 - 3
4 - 5
6 - 7
7 - 8
2 - 6

Sources:      [1, 6]
Destinations: [3, 5, 6, 8]
```

---

## Graph picture (mental map)

```
1 -- 2 -- 3
      |
      6 -- 7 -- 8

4 -- 5
```

---

## Step 1: Initialize distance array

```
Node:  1  2  3  4  5  6  7  8
dist:  0 -1 -1 -1 -1  0 -1 -1
```

Why
Because **1 and 6 are sources**, so their distance = 0.

---

## Step 2: Initialize BFS queue

```
Queue = [1, 6]
```

---

## Step 3: BFS starts

### Level 0 → Level 1

#### Pop 1

Neighbors of 1 → `{2}`

```
dist[2] = dist[1] + 1 = 1
Queue = [6, 2]
```

#### Pop 6

Neighbors of 6 → `{7, 2}`

```
7 not visited → dist[7] = 1
2 already visited → ignore

Queue = [2, 7]
```

Distances now:

```
1:0  2:1  3:-1  4:-1  5:-1  6:0  7:1  8:-1
```

---

### Level 1 → Level 2

#### Pop 2

Neighbors → `{1, 3, 6}`

```
1 visited
6 visited
3 not visited → dist[3] = 2

Queue = [7, 3]
```

#### Pop 7

Neighbors → `{6, 8}`

```
6 visited
8 not visited → dist[8] = 2

Queue = [3, 8]
```

Distances now:

```
1:0  2:1  3:2  4:-1  5:-1  6:0  7:1  8:2
```

---

### Level 2 → Level 3

#### Pop 3

Neighbors → `{2}` → already visited

#### Pop 8

Neighbors → `{7}` → already visited

Queue becomes empty → BFS stops.

---

## Final distance array

```
Node:  1  2  3  4  5  6  7  8
dist:  0  1  2 -1 -1  0  1  2
```

---

## Step 4: Answer destination queries

Destinations: `[3, 5, 6, 8]`

| Destination | Distance | Reason        |
| ----------- | -------- | ------------- |
| 3           | 2        | 1 → 2 → 3     |
| 5           | -1       | unreachable   |
| 6           | 0        | source itself |
| 8           | 2        | 6 → 7 → 8     |

---

## Final Output

```
2 -1 0 2
```

---

## Why this visualization matters

* All sources start together
* BFS grows outward in waves
* First time a node is visited = shortest path from nearest source
* No need to check each source separately

If you want, I can also **draw this as BFS layers**, or **animate queue operations line by line with code mapping**.
