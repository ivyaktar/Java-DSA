/* Input:
First line contains the number of tests. The description of each test follows.
Each test is described by (N+Q+1) lines. First line contains N, R. Each of the
next (N-1) lines contains U[i] and V[i] indicating that there is an edge
between U[i] to V[i]. Next line contains Q. Each of the next Q lines contains
X[i].

Output:
For each test in the given order, print Q lines in the same order as the query
nodes X[i], containing the sizes that you are asked to find in this task.

Example-1 (batch-1):
Input (stdin):
2
4 1
3 1
1 2
4 2
3
1
4
2
5 3
1 2
5 3
3 2
2 4
5
3
5
4
2
1
Output (stdout):
4
1
2
5
1
1
3
1

Example-2 (batch-2):
Input (stdin):
2
8 2
1 7
7 3
3 6
6 5
5 2
2 8
8 4
8
6
4
2
1
7
5
8
3
1 1
1
1
Output (stdout):
4
1
8
1
2
5
2
3
1

Scoring:
Batch   Score   Tests   Constraints
1       0.1     2       1<=R<=N<=10, 1<=Q<=10, 1<=U[i]<=N, 1<=V[i]<=N, 1<=X[i]<=N
2       0.1     2       1<=R<=N<=10, 1<=Q<=10, 1<=U[i]<=N, 1<=V[i]<=N, 1<=X[i]<=N
3       0.2     5000    1<=R<=N<=20, 1<=Q<=20, 1<=U[i]<=N, 1<=V[i]<=N, 1<=X[i]<=N
4       0.3     50      1<=R<=N<=5000, 1<=Q<=5000, 1<=U[i]<=N, 1<=V[i]<=N, 1<=X[i]<=N
5       0.3     5       1<=R<=N<=50000, 1<=Q<=50000, 1<=U[i]<=N, 1<=V[i]<=N, 1<=X[i]<=N
------------------------
5       1       Total

Time limit: 1s (cpp) or 1.5s (java) or 3s (py) per batch.

Hints:
- Use fast input/output methods.
- 0.2 score for passing only sample batches.
- O(N+Q) solution is expected.
ChatGPT said:
Alright, deep breath 🙂 this is a very standard tree + DFS problem, and once you “see” it, it becomes almost boring.
I’ll focus on the WHY, not just the WHAT.

What is actually being asked
You are given:
A tree with N nodes
A root node R
Q queries: each asks
👉 how many nodes are in the subtree of X
Important:
Tree = connected, no cycles
Edges are undirected
“Subtree of X” is defined with respect to root R
Key idea that unlocks the problem
🚨 The tree has ONE fixed root R.
That means:

Every node has:
a parent (except R)
children (maybe zero)
Once rooted, the tree becomes a hierarchy.
So the subtree size of a node never changes across queries.

👉 That’s the huge insight.

Why naive approach fails
If for each query you:
Run DFS from X
Count nodes
Worst case:
DFS = O(N)
Queries = Q
Total = O(N × Q) ❌
This will TLE hard for N = 50000, Q = 50000
The correct mindset
Instead of answering each query separately:
“Can I compute subtree sizes once, and then answer queries in O(1)?”
Yes. Absolutely yes.
The winning strategy (conceptually)
Step 1: Build adjacency list
Tree is undirected, so:
u ↔ v
Step 2: DFS from root R
During DFS:
Track parent to avoid going back
Compute subtree size
Definition:
subtreeSize[u] = 1 + sum of subtreeSize of all children of u
Meaning:
Count yourself (1)
Add sizes of children
Step 3: Store subtree size for every node
After DFS:
subtreeSize[x] is already known
Each query becomes:
print subtreeSize[x]
✅ Constant time per query
✅ Total complexity = O(N + Q)
Perfect.

Why DFS works here (the WHY behind the WHY)
Because:
Tree has no cycles
Root defines direction
Each node’s subtree is disjoint
Each node is visited exactly once
DFS naturally mirrors the subtree concept.
Small example walkthrough
Tree:
    1
   / \
  2   3
     / \
    4   5
Root = 1
Compute bottom-up:

subtree[2] = 1
subtree[4] = 1
subtree[5] = 1
subtree[3] = 1 + 1 + 1 = 3
subtree[1] = 1 + 1 + 3 = 5
Now any query is instant.
Pseudocode (logic only, no syntax stress)
DFS(u, parent):
    size = 1
    for each v in adj[u]:
        if v != parent:
            DFS(v, u)
            size += subtree[v]
    subtree[u] = size
Call:
DFS(R, 0)
Edge cases that confuse people
❓ Why parent is needed
Because edges are undirected.
Without parent check → infinite recursion.
❓ Root’s subtree size
Always = N
❓ Query order
Queries can be random.
Doesn’t matter because results are precomputed.
Memory thinking (important for Java)
Adjacency list: O(N)
Subtree array: O(N)
Stack depth:
DFS recursion might overflow for deep trees
For safety in Java, iterative DFS is better
But recursion often passes if stack limit is okay
(If you want, I’ll show iterative DFS version)
Final mental model (this is the “aha”)
A subtree size is a property of the tree, not of the query.
So:
Compute once
Reuse forever
That’s why this problem is easy after the insight.
If you want next:
I can simulate Example 1 step by step
Or write Java code with fast I/O
Or explain why BFS is not ideal here
Just tell me 👌
You said:
do the codign
ChatGPT said:
Alright, let’s code it up cleanly and efficiently 👍
This is the DFS + subtree size precomputation approach we just discussed.
I’ll use fast I/O, adjacency list, and recursion (safe enough here, but solid).

✅ Java Solution (O(N + Q)) */
import java.io.*;
import java.util.*;

public class labquiz4 {

    static ArrayList<Integer>[] adj;
    static int[] subtree;
    static boolean[] visited;

    static void dfs(int u) {
        visited[u] = true;
        subtree[u] = 1; // count itself

        for (int v : adj[u]) {
            if (!visited[v]) {
                dfs(v);
                subtree[u] += subtree[v];
            }
        }
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine().trim());

        while (T-- > 0) {

            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int R = Integer.parseInt(st.nextToken()) - 1;

            adj = new ArrayList[N];
            for (int i = 0; i < N; i++) adj[i] = new ArrayList<>();

            // read edges
            for (int i = 0; i < N - 1; i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken()) - 1;
                int v = Integer.parseInt(st.nextToken()) - 1;

                adj[u].add(v);
                adj[v].add(u);
            }

            subtree = new int[N];
            visited = new boolean[N];

            // preprocess subtree sizes
            dfs(R);

            int Q = Integer.parseInt(br.readLine().trim());
            while (Q-- > 0) {
                int x = Integer.parseInt(br.readLine().trim()) - 1;
                out.append(subtree[x]).append("\n");
            }
        }

        System.out.print(out.toString());
    }
}