C. The Knight of Königsberg
time limit per test1 second
memory limit per test256 megabytes
You are given an 𝑁×𝑁 chessboard and the initial position (𝑥1,𝑦1) of a Knight piece. You need to find the minimum number of moves the Knight needs to reach the target position (𝑥2,𝑦2). If it is not possible to reach the target, print −1.

Moves of a Knight in Chess
The Knight can move one step in any of the 8 possible directions as shown in the picture.

Input
The first line contains an integer (1≤𝑁≤2×103) — the size of the chessboard.

The second line contains four integers (1≤𝑥1,𝑦1,𝑥2,𝑦2≤𝑁) — the initial position (𝑥1,𝑦1) and the target position (𝑥2,𝑦2) of the Knight on the chessboard.

Output
Print the minimum number of moves the Knight needs to reach the target position. If it's not possible, print −1.

Examples
inputCopy
3
1 2 1 3
outputCopy
3
inputCopy
3
1 1 2 2
outputCopy
-1
inputCopy
10
8 4 3 1
outputCopy
4


## how do you get the minimun moves from here


Great question. This is the **core idea of BFS**, so I’ll explain it **slowly**, **visually**, and **step by step**, starting exactly from **where you are confused**.

---

## 🔑 Key idea first (one sentence)

> **We get the minimum moves because BFS explores the board level by level.
> Each level = one knight move.**

---

## 🟦 Step 1: What are we starting with?

We start here:

```
Start position = (x1, y1)
Distance = 0
```

Queue initially:

```
[(x1, y1, 0)]
```

This means:

* We are at the start
* We have made **0 moves**

---

## 🟦 Step 2: First expansion (1 move)

From `(x1, y1)` we try all 8 knight moves.

All valid squares reached now are **exactly 1 move away**.

We push them into the queue with `distance = 1`.

Queue now looks like:

```
(pos1, 1)
(pos2, 1)
(pos3, 1)
...
```

💡 **Important:**
At this moment, **we have explored ALL positions reachable in 1 move**.

---

## 🟦 Step 3: Second expansion (2 moves)

Now BFS starts popping the queue **in order**.

Each position with distance `1` is expanded.

From each of those, we add new positions with:

```
distance = 2
```

Queue now contains:

```
(all positions at distance 2)
```

And only after ALL distance-1 positions are processed.

---

## 🟦 Step 4: When do we stop?

The moment we pop the target position from the queue:

```
(x2, y2, d)
```

We immediately return `d`.

Why?

Because:

* BFS guarantees no smaller distance could reach it
* All paths with fewer moves were already explored

---

## 🧠 Why this guarantees minimum moves

Imagine waves:

```
Wave 0 → start
Wave 1 → all squares 1 move away
Wave 2 → all squares 2 moves away
Wave 3 → all squares 3 moves away
```

You **cannot** reach a square in wave 3 before wave 2.

So the **first time** you reach the target, it is the shortest path.

---

## 🧩 Small concrete example

Board 5×5
Start: (1,1)
Target: (4,4)

### Distance 0:

```
(1,1)
```

### Distance 1:

```
(2,3), (3,2)
```

### Distance 2:

```
(4,4) ← FOUND HERE
```

We stop immediately and return **2**.

We do NOT check:

* distance 3
* distance 4
  because BFS already found the shortest.

---

## 🚫 Why DFS would fail

DFS might go like:

```
(1,1) → (2,3) → (4,2) → (3,4) → ...
```

This could reach the target in 6 moves
Even though a 2-move path exists.

DFS explores **deep**, BFS explores **wide**.

---

## 🟢 One line summary

> **Minimum moves come from BFS because it explores positions in increasing number of moves, and stops the moment the target is reached.**

---

If you want, I can:

* walk through your **exact test case** step by step
* show the **queue content after every pop**
* show why `visited` is mandatory
* explain why some positions are unreachable

Just tell me which one.
