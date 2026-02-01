## ArrayList<int[]>[] adj =new ArrayList[n+1];   --->                adj[u].add(new int[]{v, w});// 1-[{2,w} {3,w}]// 1 er sathe ekekta elem array akare add hobe. pore boro array er bhitor choto gula thakbe . node er sathe multiple v,w  array addd hobe.
adj is an array, and each element of that array is an ArrayList, and each ArrayList stores int[] pairs.
adj (array)
index
 0 → null
 1 → ArrayList → [ [2,3], [3,5] ]
 2 → ArrayList → [ [1,3], [4,7] ]
 3 → ArrayList → [ [1,5] ]
 4 → ArrayList → [ [2,7] ]



## ArrayList<Integer>[] adj = new ArrayList[n+1]; --->             adj[u].add(v); // 1-[2,3,..]// 1 er sathe ekekta elem add hoye array hoye jabe. node er sathe sudhu multiple integer add hobe adj is an array,
each element of that array is an ArrayList,
and each ArrayList stores Integers only.
adj[1] → [2, 4, 6]
adj[2] → [1, 6]

## ArrayList<Integer> path = new ArrayList<>(); appending Integer porpor

## 2. here just appending arrays porpor,  Collect nodes and distances
ArrayList<int[]> nodes = new ArrayList<>();
for (int i = 1; i <= N; i++) {
    if (dist[i] != Long.MAX_VALUE) { // reachable nodes only
        nodes.add(new int[]{i, (int)dist[i]});
    }
}
int[][] nodes = {
    {1, 0},
    {2, 3},
    {4, 2},
    {6, 2}
};

 
why we dont create a simple array for this ArrayList<Integer> path = new ArrayList<>();
######
ArrayList<int[]> nodes = new ArrayList<>();
 for (int i = 1; i <= N; i++) { 
    if (dist[i] != Long.MAX_VALUE) { // reachable nodes only 
nodes.add(new int[]{i, (int)dist[i]}); } }
 HOW it is adding to nodes. and how it is different from 
 ArrayList<int[]>[] adj=new ArrayList[N+1]; 
 for (int i=1;i<=N;i++) 
 adj[i]= new ArrayList<>(); 
 adj[u].add(new int []{v,w}); Good question. This is exactly the kind of **“why”** examiners like.

This is an **excellent question**. You are mixing up **two very different uses of `ArrayList`**, so let’s separate them cleanly and slowly.

---

# PART 1:

### How this adds to `nodes`

```java
ArrayList<int[]> nodes = new ArrayList<>();

for (int i = 1; i <= N; i++) {
    if (dist[i] != Long.MAX_VALUE) {
        nodes.add(new int[]{i, (int)dist[i]});
    }
}
```

## What `nodes` actually is

```java
ArrayList<int[]> nodes
```

This means:

* `nodes` is **one list**
* Each element of the list is an `int[]`
* Each `int[]` has **two values**:

  ```
  { nodeNumber, distanceFromSource }
  ```

### Example

If:

```java
dist[1] = 0
dist[2] = 5
dist[3] = 2
```

Then the loop does:

```java
nodes.add(new int[]{1, 0});
nodes.add(new int[]{2, 5});
nodes.add(new int[]{3, 2});
```

So `nodes` becomes:

```
[
  {1, 0},
  {2, 5},
  {3, 2}
]
```

📌 **Important**

* `nodes.add(...)` always adds **to the same list**
* It grows like:

  ```
  size = 0 → 1 → 2 → 3
  ```

---

# PART 2:

### How this is DIFFERENT from adjacency list

```java
ArrayList<int[]>[] adj = new ArrayList[N+1];
for (int i = 1; i <= N; i++) {
    adj[i] = new ArrayList<>();
}

adj[u].add(new int[]{v, w});
```

## What `adj` actually is

```java
ArrayList<int[]>[] adj
```

This means:

* `adj` is an **array**
* Each index `adj[i]` is a **separate ArrayList**
* Each list stores edges from node `i`

### Visualization

```
adj[1] → [{2, 4}, {3, 1}]
adj[2] → [{4, 7}]
adj[3] → [{2, 2}]
adj[4] → []
```

Each `int[]` here means:

```
{destinationNode, weight}
```

---

# KEY DIFFERENCE (VERY IMPORTANT)

| Feature            | `nodes`                        | `adj`                 |
| ------------------ | ------------------------------ | --------------------- |
| Type               | Single `ArrayList`             | Array of `ArrayList`s |
| Purpose            | Store `(node, distance)` pairs | Store graph edges     |
| Size               | Grows dynamically              | Fixed size array      |
| Access             | `nodes.get(i)`                 | `adj[u].get(i)`       |
| Meaning of `int[]` | `{node, dist}`                 | `{neighbor, weight}`  |

---

# Why both use `int[]` but mean different things

This is the **main confusion**.

```java
new int[]{i, dist[i]}   // node info
new int[]{v, w}         // edge info
```

They look similar, but:

* In `nodes`: the array represents **a node and its shortest distance**
* In `adj`: the array represents **an edge**

The meaning comes from **how you use it**, not the syntax.

---

# Mental Model (very important)

### `nodes`

> A **list of records**:
> “Node X has distance Y”

### `adj`

> A **graph structure**:
> “From node U, you can go to V with weight W”

---

# One-line exam answer

> `nodes` is a single list storing `(node, distance)` pairs, whereas `adj` is an array of lists storing graph edges for each node.

If you want, I can draw an **ASCII diagram** showing both side by side — that usually makes this click instantly.

Perfect! Let’s visualize it clearly. Suppose we have these intervals we want to store:

```
[1, 5], [2, 6], [8, 10]
```

---

### Step 1: Each interval is an `int[]`

* `[1,5]` → `int[] arr = {1, 5}`
* `[2,6]` → `int[] arr = {2, 6}`
* `[8,10]` → `int[] arr = {8, 10}`

---

### Step 2: Store them in `List<int[]> intervals`

`intervals` is a **list of these arrays**. Think of it like this:

```
intervals
┌─────────────┐
│  [1, 5]     │  → intervals.get(0)
├─────────────┤
│  [2, 6]     │  → intervals.get(1)
├─────────────┤
│  [8, 10]    │  → intervals.get(2)
└─────────────┘
```

* `intervals.get(0)` gives you `{1, 5}` → `intervals.get(0)[0] = 1`, `intervals.get(0)[1] = 5`
* `intervals.get(1)` gives you `{2, 6}` → `intervals.get(1)[0] = 2`, `intervals.get(1)[1] = 6`
* `intervals.get(2)` gives you `{8, 10}` → `intervals.get(2)[0] = 8`, `intervals.get(2)[1] = 10`

---

### Step 3: Memory analogy

```
intervals → [ pointer to arr1 ] → {1,5}
            [ pointer to arr2 ] → {2,6}
            [ pointer to arr3 ] → {8,10}
```

* `ArrayList` stores **pointers to the arrays**, not the arrays themselves.
* Each array `{start, end}` is separate in memory.

---

### Step 4: Accessing

```java
for (int[] interval : intervals) {
    int start = interval[0];
    int end = interval[1];
    System.out.println(start + " " + end);
}
```

Output:

```
1 5
2 6
8 10
```

---

If you want, I can **draw it like a real diagram with boxes** showing the list and each array inside, so it looks like a memory diagram. It helps a lot for understanding how Java stores `List<int[]>`.

Do you want me to do that?


### Short answer

Because **we do not know the path length in advance**, and a normal array in Java has a **fixed size**.

---

## Why `ArrayList` is used here

### 1️⃣ Path length is unknown

In shortest path or BFS:

* The path may have **2 nodes**
* Or **100 nodes**
* Or even **N nodes**

Before reconstructing the path, we **do not know** how many nodes it will contain.

```java
int[] path = new int[?];   // ❌ what size?
```

That is the main problem.

---

### 2️⃣ `ArrayList` grows dynamically

```java
ArrayList<Integer> path = new ArrayList<>();
path.add(cur);
```

* Automatically increases size
* No need to guess length
* Safe and clean

---

### 3️⃣ Reversing is easier

```java
Collections.reverse(path);
```

* Works directly on `List`
* With an array, you must write manual swap code

---

## Can we use an array? Yes, but it’s awkward

### Option 1: Count first, then create array

```java
int len = 0;
for (int cur = D; cur != -1; cur = pi[cur]) len++;

int[] path = new int[len];

int i = 0;
for (int cur = D; cur != -1; cur = pi[cur]) {
    path[i++] = cur;
}
```

Now the array is **still reversed**, so you must reverse it manually.

---

### Option 2: Fill array from the end

```java
int[] path = new int[len];
int idx = len - 1;

for (int cur = D; cur != -1; cur = pi[cur]) {
    path[idx--] = cur;
}
```

This works, but notice:

* More code
* More chances of mistake
* Harder in exams

---

## Why exam / CP solutions prefer `ArrayList`

* Unknown path length
* Cleaner logic
* Built-in `reverse`
* Faster to write under time pressure

---

## One-line exam answer

> We use `ArrayList` instead of an array because the path length is not known in advance, and `ArrayList` dynamically resizes while allowing easy reversal.

If you want, I can also explain **when arrays are better than ArrayList** so you know both sides.

*/
break exits all test cases, not just the current one.
Should be continue.

Let’s break it down clearly.

---

## 1️⃣ Definition

An **ArrayList** in Java is:

> A **resizable array** that can store objects (or boxed primitives like Integer, Double, etc.),
> and allows **dynamic addition, removal, and access** of elements.

Think of it as:

```
A normal array that can grow or shrink automatically
```

---

## 2️⃣ How it differs from a regular array

| Feature           | Array                            | ArrayList                                    |
| ----------------- | -------------------------------- | -------------------------------------------- |
| Size              | Fixed                            | Dynamic                                      |
| Adding elements   | Must know index                  | `add()` method                               |
| Removing elements | Not easy                         | `remove()` method                            |
| Type              | Primitives allowed (int, double) | Objects only (Integer, Double, String, etc.) |
| Access            | `arr[i]`                         | `list.get(i)`                                |
| Storage           | Contiguous memory                | Array under the hood, resizable              |

---

## 3️⃣ Example: Array vs ArrayList

### Array

```java
int[] arr = new int[3];
arr[0] = 10;
arr[1] = 20;
arr[2] = 30;
```

### ArrayList

```java
ArrayList<Integer> list = new ArrayList<>();
list.add(10);
list.add(20);
list.add(30);
```

---

## 4️⃣ Key methods in ArrayList

| Method                | What it does               |
| --------------------- | -------------------------- |
| `add(E e)`            | Adds element at the end    |
| `get(int index)`      | Gets element at index      |
| `set(int index, E e)` | Changes element at index   |
| `remove(int index)`   | Removes element at index   |
| `size()`              | Returns number of elements |
| `isEmpty()`           | Checks if list is empty    |

---

## 5️⃣ Example with graph

```java
int N = 3;
ArrayList<Integer>[] adj = new ArrayList[N+1];

// Initialize lists
for (int i = 1; i <= N; i++) adj[i] = new ArrayList<>();

// Add edges
adj[1].add(2);
adj[1].add(3);
adj[2].add(1);
adj[3].add(1);
```

* `adj[1]` stores `[2, 3]` → neighbors of node 1
* `adj[2]` stores `[1]` → neighbors of node 2

---

✅ **Summary**

* **ArrayList = dynamic array**
* Can grow and shrink
* Stores **objects** (like Integer, String, or `int[]` for weighted graphs)
* Very common in **graph algorithms** for adjacency lists

---

If you want, I can also **draw a picture showing how an ArrayList grows in memory**, which makes it really easy to visualize. Do you want me to do that?

####
Good question — this line confuses many people.
Let’s break it **slowly and visually**.

---

## The line

```java
ArrayList<int[]>[] adj = new ArrayList[n+1];
```

---

## What it means (in one sentence)

> `adj` is **an array**, and **each element of that array is an ArrayList**, and **each ArrayList stores `int[]` pairs**.

---

## Split it into parts

### 1️⃣ `int[]`

An array of integers
Example:

```
[ node , weight ]
```

---

### 2️⃣ `ArrayList<int[]>`

A list that stores `int[]` arrays

Example:

```
ArrayList<int[]> = [
    [2, 3],
    [5, 7]
]
```

---

### 3️⃣ `ArrayList<int[]>[]`

An **array of ArrayLists**

So now we have:

```
adj[1] → ArrayList<int[]>
adj[2] → ArrayList<int[]>
adj[3] → ArrayList<int[]>
...
```

---

### 4️⃣ `new ArrayList[n+1]`

Creates the **array itself** of size `n+1`

⚠️ Important:
This does **NOT** create the ArrayLists inside it yet.

---

## After this line only

```java
ArrayList<int[]>[] adj = new ArrayList[n+1];
```

Memory looks like:

```
index:   0     1     2     3     ...    n
adj →  [null, null, null, null, ..., null]
```

---

## That’s why you MUST do this next

```java
for (int i = 1; i <= n; i++) {
    adj[i] = new ArrayList<>();
}
```

Now memory becomes:

```
adj[1] → []
adj[2] → []
adj[3] → []
...
```

---

## Then you add edges

```java
adj[u].add(new int[]{v, w});
```

Now it looks like:

```
adj[1] → [ [2,3], [6,2] ]
adj[2] → [ [1,3], [6,3] ]
adj[6] → [ [1,2], [2,3] ]
```

---

## Full picture (graph)

```
adj
 ├─ adj[1] → [ [2,3], [6,2] ]
 ├─ adj[2] → [ [1,3], [6,3] ]
 ├─ adj[3] → [ ]
 ├─ adj[4] → [ [1,5], [6,1] ]
 ├─ adj[5] → [ ]
 └─ adj[6] → [ [1,2], [2,3], [4,1] ]
```

---

## Common comparisons

| Declaration                     | What it is     |
| ------------------------------- | -------------- |
| `int[] a`                       | array          |
| `ArrayList<int[]> b`            | list of arrays |
| `ArrayList<int[]>[] c`          | array of lists |
| `ArrayList<ArrayList<int[]>> d` | list of lists  |

---

## Why this is used in graphs

* Fast access: `adj[u]`
* Dynamic neighbors
* Memory efficient for large graphs

---

### One-line takeaway

> **`adj` is an array where each cell is a list of `(neighbor, weight)` pairs.**

If you want, I can:

* Compare this with `ArrayList<ArrayList<int[]>>`
* Show how Java stores references
* Explain why we use `n+1` size

####


Ah, I see exactly what you mean. You’re asking why, in many competitive programming solutions using **BufferedReader** and **BufferedWriter** (or `StringBuilder`), people often do:

```java
System.out.print(out.toString());
```

instead of just printing directly while processing. Let me break it down:

---

### 1. Efficiency

* Using `System.out.print` inside loops repeatedly can be **slow** for large outputs, because each print may flush the output stream.
* Instead, you **accumulate the result in a `StringBuilder` (or similar)** and print once at the end:

```java
StringBuilder out = new StringBuilder();
out.append(u).append(" ");
...
System.out.print(out.toString());
```

This avoids repeated flushing and speeds up execution for large inputs, which is crucial in competitive programming.

---

### 2. Control Over Output

* Sometimes you need to **format the output** (spaces, newlines) carefully.
* By building it in a `StringBuilder`, you can easily add spaces, newlines, or other formatting **before printing everything at once**.

---

### 3. Consistency With BufferedWriter

* Many solutions use `BufferedWriter` instead of `System.out`:

```java
BufferedWriter out = new BufferedWriter(new OutputStreamWriter(System.out));
out.write(result);
out.flush();
```

* Using `StringBuilder` first allows a **single write** to `BufferedWriter`, which is faster.

---

✅ **In short:** `System.out.print(out.toString())` is a performance and formatting optimization. Printing inside a loop could work but may be slower and harder to format cleanly for large inputs.

---

If you want, I can write a **full Java solution for your “Advising” problem** using **DFS on adjacency list** with `BufferedReader`/`StringTokenizer` and `StringBuilder` output. It will be fully ready for pasting and testing.

Do you want me to do that?


Ah! Now I understand exactly what you’re asking. Let’s break down this line:

```java
out.append(res.toString().trim()).append('\n');
```

---

### 1. `trim()`

* `trim()` removes **leading and trailing whitespace** from a string.
* In topological sort problems, while building the result with a `StringBuilder`, you usually append numbers separated by spaces:

```java
res.append(u).append(" ");
```

* After the loop, you end up with a trailing space at the end, e.g., `"1 2 3 "`
* If you print this as-is, the output might have an **extra space at the end**, which some online judges **consider wrong**.
* `trim()` removes that extra trailing space:

```java
"1 2 3 ".trim()  -> "1 2 3"
```

---

### 2. `\n`

* After trimming, you append `\n` to move to the **next line** in the output.
* This is useful when you have **multiple test cases** or want each result on a separate line.

---

### 3. Combined effect

* `res.toString().trim()` → gives `"1 2 3"` without trailing spaces
* `.append('\n')` → moves to the next line for the next output

**Example for multiple test cases:**

```java
StringBuilder out = new StringBuilder();

for (int t = 0; t < T; t++) {
    StringBuilder res = new StringBuilder();
    // build topological order in res
    res.append("1 ").append("2 ").append("3 "); // trailing space
    out.append(res.toString().trim()).append('\n');
}

System.out.print(out.toString());
```

**Output:**

```
1 2 3
4 5 6
```

Notice no trailing spaces at the end of each line.

---

✅ **Summary:**

* `trim()` → removes extra spaces at start/end
* `\n` → separates output lines efficiently

---

If you want, I can **write a complete DFS-based Java solution** for multiple test cases that uses this exact pattern correctly. Do you want me to do that?


int T = Integer.parseInt(br.readLine().trim()); ???????

Ah! Now I get exactly what you’re asking. Let’s break down this line:

```java
int T = Integer.parseInt(br.readLine().trim());
```

---

### 1. `br.readLine()`

* `br` is a **BufferedReader**.
* `readLine()` reads **one full line** from the input as a **String**.
* Example input:

```
4
```

`br.readLine()` will return `"4"` as a string.

---

### 2. `trim()`

* `trim()` removes **leading and trailing whitespace** (spaces, tabs, newlines).
* This is important because sometimes input may have extra spaces accidentally:

```
   4   
```

Without `trim()`, the string would be `"   4   "` and `Integer.parseInt()` would throw an error.
With `trim()`, it becomes `"4"`.

---

### 3. `Integer.parseInt(...)`

* Converts a **string of digits** into an **integer**.
* Example:

```java
Integer.parseInt("4") → 4
```

---

### ✅ Combined effect

* `br.readLine()` → reads a line
* `.trim()` → removes unwanted spaces
* `Integer.parseInt()` → converts to an integer

This ensures that even if the input has extra spaces, your program won’t crash.

---

**Example:**

Input:

```
   7   
```

Code:

```java
int T = Integer.parseInt(br.readLine().trim());
System.out.println(T + 1);
```

Output:

```
8
```

No errors, because `trim()` cleaned the spaces.

---

If you want, I can now **explain the full pattern for reading multiple test cases with N, M and edges** safely using `BufferedReader` and `StringTokenizer`. This is exactly how competitive programmers handle large inputs.

Do you want me to do that?

## do i need to add trim for every one digit in in one line like this 

Ah! I see what you mean. Let’s clarify this carefully.

Suppose you have a line like this:

```
1 2 3 4 5
```

and you want to read each number.

---

### 1. Using `StringTokenizer`

```java
StringTokenizer st = new StringTokenizer(br.readLine());
while(st.hasMoreTokens()) {
    int num = Integer.parseInt(st.nextToken());
    // use num
}
```

* **No need to call `trim()` on each token**.
* Why? Because `StringTokenizer` **automatically splits by spaces (and ignores extra spaces)**.
* Example: `" 1  2 3 "` → `st.nextToken()` will give `"1"`, `"2"`, `"3"` sequentially.

---

### 2. When you DO need `trim()`

* If you read a **full line as a string** and don’t use `StringTokenizer`, and you want to convert the whole line to one integer, then yes you might use `trim()`:

```java
int n = Integer.parseInt(br.readLine().trim());
```

* But **individual numbers in a line separated by spaces** → `trim()` on each number is unnecessary.

---

### ✅ Summary

* Reading multiple numbers in **one line** → just use `StringTokenizer`
* Reading **one number per line** → use `trim()` to avoid extra spaces

---

If you want, I can write a **full example for your Advising problem** that handles multiple test cases and large input efficiently using `BufferedReader` + `StringTokenizer` **without unnecessary trims**.

Do you want me to do that?


Ah! I see exactly what you’re asking. No, there is **no `parseString` method** in Java like `Integer.parseInt()` for converting an integer to a string.

Java handles it differently:

---

### 1. `Integer.parseInt()` → String to int

```java
int x = Integer.parseInt("42"); // "42" → 42
```

* Converts a **string** to an **integer**.

---

### 2. int → String (no `parseString`)

To convert an integer to a string, you **use methods like these**:

#### a) `String.valueOf(int)`

```java
int x = 42;
String s = String.valueOf(x); // 42 → "42"
```

#### b) `Integer.toString(int)`

```java
int x = 42;
String s = Integer.toString(x); // 42 → "42"
```

#### c) Concatenation trick

```java
int x = 42;
String s = x + ""; // 42 → "42"
```

---

### ✅ Key difference

| Direction    | Method                                     |
| ------------ | ------------------------------------------ |
| String → int | `Integer.parseInt()`                       |
| int → String | `String.valueOf()` or `Integer.toString()` |

There is **no symmetric `parseString`** because converting to string is trivial in Java and doesn’t need parsing—Java just converts the number to characters.

---

If you want, I can show a **clean example** where you read integers and then convert them to a space-separated string for output in your Advising problem. This will clarify the “parse vs convert” concept.

Do you want me to do that?


Ah! I see exactly what you’re asking. Let’s clarify carefully.

---

### 1. `st.nextToken()` vs `br.readLine()`

* `StringTokenizer st = new StringTokenizer(br.readLine());`
* `st.nextToken()` **does not care about leftover `\n`**.

Example:

```java
String line = "1 2 3";
StringTokenizer st = new StringTokenizer(line);

int n = Integer.parseInt(st.nextToken()); // reads "1" → 1
int m = Integer.parseInt(st.nextToken()); // reads "2" → 2
```

* Each call to `st.nextToken()` **returns the next token separated by spaces**.
* It does **not return an empty string due to `\n`**, because the `StringTokenizer` already read a **whole line** from `br.readLine()` and split it into tokens.

---

### 2. When you can get an empty string

You only get an empty string if:

```java
String s = br.readLine(); // reads an empty line
int n = Integer.parseInt(s); // ❌ will fail
```

* That happens if the input actually contains a **blank line**.
* Using `StringTokenizer` after `br.readLine()` avoids this, because it skips spaces automatically.

---

### 3. Important points

* `st.nextToken()` → gets **next non-empty token**, ignores spaces.
* `Integer.parseInt(st.nextToken())` → converts that token to int.
* **No leftover `\n` problem**, because `readLine()` already consumed the line ending.

---

### ✅ Summary

* `n = Integer.parseInt(st.nextToken())` is safe and will **not read leftover `\n`**.
* You only need to worry about leftover newlines if you mix `nextInt()` from `Scanner` with `nextLine()`—then you might get an empty string.

---

If you want, I can draw a **diagram showing exactly how BufferedReader + StringTokenizer processes lines and tokens** so you can visualize it step by step. This helps avoid confusion with `\n`.

Do you want me to do that?
