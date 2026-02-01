

In this problem, you are given an integer number 𝑠. You can transform any integer number 𝐴 to another integer number 𝐵 by adding 𝑥 to 𝐴. This 𝑥 is an integer number which is a prime factor of 𝐴 (please note that 1 and 𝐴 are not being considered as a factor of 𝐴). Now, your task is to find the minimum number of transformations required to transform 𝑠 to another integer number 𝑡.

Input
Input starts with an integer 𝑇 (1≤𝑇≤500), denoting the number of test cases.

Each case contains two integers: 𝑠 (1≤𝑠≤100) and 𝑡 (1≤𝑡≤5000).

Output
For each case, print the minimum number of transformations needed. If it's impossible, then print −1.

Example
inputCopy
2
6 12
6 13
outputCopy
2
-1

Let’s break the problem down slowly and then I’ll give you a clear **hint direction**, not full code.

---

## Understanding the transformation

You are given two integers:

* **s** = starting number
* **t** = target number

You can transform a number **A → B** by:

[
B = A + x
]

Where **x** must be a **prime factor of A**, and
**1 and A itself are NOT allowed** as factors.

So for a number **A**, the allowed moves depend on its **prime factors**.

---

## Key observations

### 1. When is a move possible?

* If **A is prime**, it has **no prime factors other than itself**
* Since `A` itself is not allowed, **no move is possible**
* So if you ever reach a prime number (except t), you are stuck

Example

* A = 7 → prime → no valid x → dead end

---

### 2. Movement is always forward

You can **only add**, never subtract.

So:

* If **s > t**, answer is immediately **−1**
* If **s == t**, answer is **0**

---

### 3. Graph interpretation (very important idea)

Think of this as a **graph problem**:

* Each number is a **node**
* There is an edge from **A → A + p** for every **prime factor p of A**
* You need the **shortest path from s to t**

This immediately suggests **BFS (Breadth First Search)**.

Why BFS?

* All moves have equal cost (1 transformation)
* BFS finds the minimum number of steps

---

## Example 1 walkthrough

### Input

```
s = 6, t = 12
```

Prime factors of **6** = {2, 3}

Possible moves:

* 6 → 8  (6 + 2)
* 6 → 9  (6 + 3)

From **8**:

* prime factors of 8 = {2}
* 8 → 10

From **9**:

* prime factors of 9 = {3}
* 9 → 12

Path:

```
6 → 9 → 12
```

Steps = **2**

---

## Example 2 walkthrough

### Input

```
s = 6, t = 13
```

Possible reachable numbers:

```
6 → 8 → 10 → 12
6 → 9 → 12
```

From **12**:

* prime factors = {2,3}
* moves lead to numbers > 13 or loop elsewhere

You can **never reach 13**, so answer = **−1**

---

## Important constraints insight

* s ≤ 100
* t ≤ 5000
* T ≤ 500

So:

* BFS per test case is fine
* Precomputing prime factors for numbers up to 5000 is smart

---

## Hint for solving (step-by-step thinking)

1. If `s > t` → print −1
2. Precompute **prime factors for every number up to 5000**
3. Use **BFS**:

   * Start from `s`
   * For current number `u`:

     * For each prime factor `p` of `u`
     * Go to `u + p` if `u + p ≤ t`
4. Use a `visited[]` array to avoid loops
5. The first time you reach `t`, that distance is the answer
6. If BFS ends without reaching `t`, print −1

---

## Mental model to keep

> This is a **shortest path problem on numbers**, not math-heavy.
> Once you see it as BFS on a number line with restricted jumps, the solution becomes clear.

If you want, next I can:

* Draw a **BFS level diagram**
* Or help you write the **Java BFS skeleton without changing your style**
* Or explain **how to generate prime factors efficiently**





Sure! Let’s **visualize how this precomputation works** with a small example instead of 5000 to make it clear.

We'll use numbers **1 to 10**.

---

### Step 1: Initialize

```java
for (int i = 1; i <= 10; i++)
    primeFactors[i] = new ArrayList<>();
```

Now, we have empty lists:

| i  | primeFactors[i] |
| -- | --------------- |
| 1  | []              |
| 2  | []              |
| 3  | []              |
| 4  | []              |
| 5  | []              |
| 6  | []              |
| 7  | []              |
| 8  | []              |
| 9  | []              |
| 10 | []              |

---

### Step 2: Loop `i` from 2 to 10

#### i = 2

* `primeFactors[2]` is empty → 2 is prime
* Add 2 to all multiples of 2 (>2): 4, 6, 8, 10

| i  | primeFactors[i] |
| -- | --------------- |
| 4  | [2]             |
| 6  | [2]             |
| 8  | [2]             |
| 10 | [2]             |

---

#### i = 3

* `primeFactors[3]` is empty → 3 is prime
* Add 3 to multiples >3: 6, 9

| i | primeFactors[i] |
| - | --------------- |
| 6 | [2, 3]          |
| 9 | [3]             |

---

#### i = 4

* `primeFactors[4]` = [2] → not empty → 4 is **not prime**
* Skip adding

---

#### i = 5

* `primeFactors[5]` is empty → prime
* Add 5 to multiples >5: 10

| i  | primeFactors[i] |
| -- | --------------- |
| 10 | [2, 5]          |

---

#### i = 6

* `primeFactors[6]` = [2, 3] → not empty → skip

#### i = 7

* `primeFactors[7]` = [] → prime → multiples >7: 14 (out of range, ignore)

#### i = 8

* `primeFactors[8]` = [2] → skip

#### i = 9

* `primeFactors[9]` = [3] → skip

#### i = 10

* `primeFactors[10]` = [2,5] → skip

---

### Step 3: Final prime factors for 1–10

| Number | Prime factors (excluding 1 & itself) |
| ------ | ------------------------------------ |
| 1      | []                                   |
| 2      | []                                   |
| 3      | []                                   |
| 4      | [2]                                  |
| 5      | []                                   |
| 6      | [2, 3]                               |
| 7      | []                                   |
| 8      | [2]                                  |
| 9      | [3]                                  |
| 10     | [2, 5]                               |

✅ Perfect! Now you can see exactly which numbers can “jump” to another number in the BFS transformation.

---

If you want, I can **draw a little diagram showing BFS jumps starting from 6** so you can *see the path to 12 or why 13 is impossible*. This really helps visualize the whole problem.

Do you want me to do that?


### Good question — this confusion is very common, and your intuition is actually **right** 👍
Let’s clear it up carefully.

---

## Short answer

There is **no explicit adjacency list** because **the graph is implicit**.

You are **generating neighbors on the fly**, instead of storing them beforehand.

---

## What an adjacency list normally means

In a usual graph problem, you have something like:

```java
ArrayList<Integer>[] adj;
```

and edges are stored like:

```
adj[u] = [v1, v2, v3]
```

That means:

> “From node `u`, I can go to `v1`, `v2`, `v3`.”

---

## What the “nodes” and “edges” are in *this* problem

### Nodes

Each **integer value** is a node:

```
1, 2, 3, 4, ..., t
```

### Edge rule (very important)

From a number `u`, you can go to:

```
u + x
```

where `x` is a **prime factor of `u`**.

So the edges depend on **the value of the node itself**.

---

## Why an adjacency list is unnecessary

Look at this line:

```java
for (int v : prime[u]) {
    int p = u + v;
}
```

This is effectively doing:

```
adj[u] = { u + v | v ∈ primeFactors(u) }
```

But instead of **storing** this in memory, you **compute it when needed**.

That means:

* The graph is **deterministic**
* Edges can be generated in **O(number of prime factors)**
* No need to build a massive `adj[]` for 5000 nodes

This is called an **implicit graph**.

---

## What `prime[]` actually is

```java
static ArrayList<Integer>[] prime = new ArrayList[5001];
```

This is **NOT** an adjacency list.

It is a **helper structure**:

```
prime[u] = list of prime factors of u
```

Example:

```
prime[6] = [2, 3]
prime[8] = [2]
prime[9] = [3]
prime[7] = []
```

Then neighbors are generated as:

```
6 → 6+2, 6+3
8 → 8+2
9 → 9+3
```

---

## If you *did* build an adjacency list (conceptually)

It would look like this:

```
adj[6] = [8, 9]
adj[8] = [10]
adj[9] = [12]
adj[10] = [12, 15]
...
```

But:

* This depends on `t`
* Costs extra memory
* Gives no benefit over computing neighbors on the fly

So competitive programming solutions **never build it explicitly**.

---

## BFS still works perfectly without adj list

BFS needs only:

1. A way to get neighbors
2. A visited array

You already have both:

```java
for (int v : prime[u]) {
    int p = u + v;
}
```

That is your **neighbor generator**.

---

## Final intuition to remember

> If edges can be computed from the node itself,
> **you do not need an adjacency list**.

This problem is a classic **BFS on an implicit graph**.

---

If you want, I can:

* Rewrite this mentally as a graph drawing
* Show how this would look with a real adj list
* Explain why DFS would fail here

Just tell me.
