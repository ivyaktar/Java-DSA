G. An Ancient Ordering
time limit per test1 second
memory limit per test256 megabytes
You have found an old dictionary containing N words. The words are stored in an order that is different from the regular Latin lexicographic order.

Your task is to determine the order of the alphabet that satisfies the lexicographic order of this dictionary. If there are multiple valid orders, print the lexicographically smallest one. For example, the sequence 𝑆1=″d x i k″ is lexicographically smaller than the sequence 𝑆2=″d x p a k″.

If no such valid sequence exists, print −1. A valid ordering is not possible if the characters create cyclic dependencies or if a longer word appears before a shorter word that is a prefix of it.

Input
The first line contains an integer 𝑁 (1≤𝑁≤1000) — the number of words in the dictionary.

The next 𝑁 line contains a string 𝑆 (1≤|𝑆|≤100). Each word consists of only lowercase Latin letters 𝑎−𝑧.

Output
Find out the order of the alphabets that satisfy the sorting order of the words in the given dictionary. If there are multiple valid orders, print the lexicographically smallest one. If no such valid sequence exists, print −1.

Examples
inputCopy
3
eat
tea
ate
outputCopy
eta
inputCopy
9
error
tooth
tot
teeth
their
there
thi
tie
hit
outputCopy
oethir
inputCopy
6
gef
gie
hf
hd
hc
ha
outputCopy
efdcaghi
inputCopy
5
cmwaqe
yent
jtdgx
wlp
xufjpf
outputCopy
acdefglmnpqtuyjwx
inputCopy
6
abc
ab
p
pq
pqr
pqrs
outputCopy
-1
inputCopy
2
pigeon
pigeons
outputCopy
eginops
inputCopy
4
ab
bc
ca
ac
outputCopy
-1


This is a **very important conceptual question**, and you’re thinking in the right direction 👍
Let’s clear the confusion carefully.

---

## Short answer first

We write:

```java
ArrayList<Integer>[] graph = new ArrayList[26];
```

because the **nodes of the graph are letters (a–z)**, **not words**.

The number of words does **NOT** determine the graph size.

---

## 1️⃣ What are the graph nodes in this problem?

In this problem:

* Nodes = **characters** (`a` to `z`)
* Edges = **ordering rules between characters**

Example rule:

```
o → e
```

This is a **character graph**, not a word graph.

So we need **one adjacency list per letter**.

---

## 2️⃣ Why exactly 26?

Because:

* Input words use only lowercase letters
* Alphabet = `a` to `z`
* Total letters = **26**

So:

```java
graph[0] → 'a'
graph[1] → 'b'
...
graph[25] → 'z'
```

---

## 3️⃣ Why number of words does NOT matter here

Let’s say input has:

```
6 words
```

That does NOT mean:

* 6 nodes
* 6 adjacency lists

Because rules are like:

```
f → d
c → a
e → i
```

These are **between letters**, not between words.

---

## 4️⃣ Example to make this crystal clear

Input:

```
3
eat
tea
ate
```

Rules:

```
e → t
t → a
```

Graph nodes:

```
e, t, a
```

But the graph still needs **space for all letters** because:

* future words may introduce new letters
* PriorityQueue checks all 26

So we always allocate 26.

---

## 5️⃣ What if we used `n` instead of 26? (WRONG)

```java
ArrayList<Integer>[] graph = new ArrayList[n]; // ❌ WRONG
```

Why wrong?

* `n` = number of words
* Words ≠ letters
* Letters can repeat across words
* Letters can be more than words

Example:

```
2 words
abcdefghijklmnopqrstuvwxyz
abcdefghijklmnopqrstuvwxyz
```

You need **26 nodes**, not 2.

---

## 6️⃣ Why adjacency list and not matrix?

* Adjacency list:

  * Efficient
  * Sparse graph
  * Simple topological sort

* Matrix:

  * Wasteful
  * Slower

---

## 7️⃣ Mental model (remember this)

> Words are just **evidence**.
> Letters are the **real actors**.
> The graph is built on letters.

---

## 8️⃣ Final one-line takeaway

> We use `ArrayList[26]` because the graph represents dependencies between **alphabet letters**, not between words.

---

If you want next, I can:

* draw a **letter-based graph vs word-based graph**
* show **what breaks if we use number of words**
* connect this to **indegree array**

Just tell me 👍
##### QQ
In Java, the **int value of `'a'` depends on how you ask for it**. Let’s be very clear.

---

## 1️⃣ ASCII / Unicode value of `'a'`

```java
int x = 'a';
System.out.println(x);
```

Output:

```
97
```

So:

> **`'a'` → 97**

This is because Java uses **Unicode**, and for lowercase English letters:

```
'a' = 97
'b' = 98
...
'z' = 122
```

---

## 2️⃣ Why we write `c - 'a'` in your code

Example:

```java
char c = 'a';
int index = c - 'a';
```

Calculation:

```
'a' - 'a' = 97 - 97 = 0
```

So:

```
'a' → index 0
'b' → index 1
'c' → index 2
...
'z' → index 25
```

This is **exactly why** we do this in the graph and indegree array.

---

## 3️⃣ Example from your code

```java
indegree[c - 'a'] = 0;
```

If:

```java
c = 'd'
```

Then:

```
'd' - 'a' = 100 - 97 = 3
```

So we are doing:

```java
indegree[3] = 0;
```

Meaning:

```
index 3 represents letter 'd'
```

---

## 4️⃣ Why NOT store letters directly?

Arrays need **integer indexes**, not characters.

So this mapping:

```
'a' → 0
'b' → 1
...
```

is the **cleanest and fastest** way.

---

## 5️⃣ One-line takeaway (remember this forever)

> In Java, `'a'` has int value **97**, and `c - 'a'` converts letters into array indexes `0–25`.

---

If you want, I can also explain:

* difference between ASCII and Unicode
* what happens if you use uppercase letters
* why `'A' - 'a'` breaks

Just tell me 👍

###### QQ
Ah, now I understand exactly what you’re asking. Let’s clarify carefully.

---

When we do:

```java
w1.startsWith(w2)
```

* `w1` = **the first word in the pair** (`"abc"`)
* `w2` = **the second word in the pair** (`"ab"`)

The method `startsWith` checks **whether the entire `w2` matches the beginning of `w1`**, not just the first letter.

---

### Example

```java
String w1 = "abc";
String w2 = "ab";

System.out.println(w1.startsWith(w2)); // true
```

* `"abc"` begins with `"ab"` → ✅ true
* This is **more than just the first letter**; it checks **all letters of `w2`**.

---

### Key points

1. `startsWith` **always uses the full length of the string you give it**.
2. It’s equivalent to:

```java
w1.substring(0, w2.length()).equals(w2)
```

* Takes the first `w2.length()` characters of `w1`
* Compares them to `w2`
* Returns `true` if they match exactly

---

### Visual:

```
w1 = "abc"
w2 = "ab"
Compare:
w1[0..1] = "ab"
w2       = "ab"
Match? → yes
```

* Not just `"a"`
* Not just `"b"`
* It checks the **whole `w2`** at the beginning of `w1`.

---

✅ **Answer to your question**

> It checks the **entire second word** (`w2`, here `"ab"`), not just the first letter.

---

If you want, I can **draw a small diagram showing a valid and invalid prefix example with 2 words** so you can **see exactly how it works visually**.

Do you want me to do that?



#####  
Great question. This is **the key concept** of why the answer becomes
`efdcaghi` even though there are **prerequisites (chains)**.

We’ll explain **how PriorityQueue works together with prerequisites**, step by step, using **exactly this example**.

---

## Example 6

### Input

```
6
gef
gie
hf
hd
hc
ha
```

### Output

```
efdcaghi
```

---

## 1️⃣ First, extract the ordering rules (edges)

Compare **adjacent words only**.

### `gef → gie`

```
g = g
e ≠ i   →  e → i
```

### `gie → hf`

```
g ≠ h   →  g → h
```

### `hf → hd`

```
h = h
f ≠ d   →  f → d
```

### `hd → hc`

```
h = h
d ≠ c   →  d → c
```

### `hc → ha`

```
h = h
c ≠ a   →  c → a
```

---

## 2️⃣ Build the dependency chain

Edges:

```
e → i
g → h
f → d → c → a
```

So visually:

```
f → d → c → a
g → h
e → i
```

---

## 3️⃣ Compute indegree (number of prerequisites)

| Letter | Indegree | Reason           |
| ------ | -------- | ---------------- |
| e      | 0        | no one before it |
| f      | 0        | no one before it |
| g      | 0        | no one before it |
| i      | 1        | e before i       |
| h      | 1        | g before h       |
| d      | 1        | f before d       |
| c      | 1        | d before c       |
| a      | 1        | c before a       |

---

## 4️⃣ PriorityQueue initialization

We insert **only indegree = 0 letters**:

```
pq = { e, f, g }
```

👉 **PriorityQueue always picks the smallest letter first**

So the order is:

```
e < f < g
```

---

## 5️⃣ Topological sort — step by step

### Step 1

Poll:

```
e
```

Output:

```
e
```

Remove edge:

```
e → i
```

Now:

```
i indegree becomes 0 → add to pq
```

pq now:

```
{ f, g, i }
```

---

### Step 2

Poll:

```
f
```

Output:

```
ef
```

Remove edge:

```
f → d
```

Now:

```
d indegree becomes 0 → add
```

pq:

```
{ d, g, i }
```

---

### Step 3

Poll:

```
d
```

Output:

```
efd
```

Remove:

```
d → c
```

Now:

```
c indegree becomes 0 → add
```

pq:

```
{ c, g, i }
```

---

### Step 4

Poll:

```
c
```

Output:

```
efdc
```

Remove:

```
c → a
```

Now:

```
a indegree becomes 0 → add
```

pq:

```
{ a, g, i }
```

---

### Step 5

Poll:

```
a
```

Output:

```
efdca
```

(no outgoing edges)

pq:

```
{ g, i }
```

---

### Step 6

Poll:

```
g
```

Output:

```
efdcag
```

Remove:

```
g → h
```

Now:

```
h indegree becomes 0 → add
```

pq:

```
{ h, i }
```

---

### Step 7

Poll:

```
h
```

Output:

```
efdcagh
```

pq:

```
{ i }
```

---

### Step 8

Poll:

```
i
```

Output:

```
efdcaghi
```

Done.

---

## 6️⃣ WHY priority queue still respects prerequisites

This is the **most important insight**:

> A letter is added to the PriorityQueue **only when all its prerequisites are done**
> (indegree becomes 0)

So:

* `a` **cannot appear early** because `c → a`
* `c` **cannot appear early** because `d → c`
* `d` **cannot appear early** because `f → d`

The PQ **never violates rules** — it only chooses the **smallest available valid letter**.

---

## 7️⃣ One-sentence rule (memorize this)

> **PriorityQueue chooses the smallest letter among those whose prerequisites are already satisfied.**

---

## 8️⃣ Why output is NOT alphabetical

Alphabetical order would be:

```
a c d e f g h i
```

But that **breaks prerequisites**:

```
f must come before d
d before c
c before a
```

So PQ gives:

```
efdcaghi
```

---

If you want next, I can:

* show what happens if we use a **normal queue instead**
* show a case where PQ changes the answer
* explain this visually as a timeline

Just tell me 👍
######





```java
import java.util.*;
import java.io.*;

public class g_me {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        String[] wordlist = new String[n];
        for (int i = 0; i < n; i++) {
            wordlist[i] = br.readLine();
        }

        // FIX 1: initialize all 26
        ArrayList<Integer>[] adj = new ArrayList[26];
        for (int i = 0; i < 26; i++) adj[i] = new ArrayList<>();

        int[] indegree = new int[26];
        Arrays.fill(indegree, -1);

        // mark present characters
        for (String w : wordlist) {
            char[] charc = w.toCharArray(); // FIX 2
            for (char c : charc) {
                indegree[c - 'a'] = 0;
            }
        }

        // build graph
        for (int i = 0; i < n - 1; i++) {
            if (wordlist[i].length() > wordlist[i + 1].length()
                    && wordlist[i].startsWith(wordlist[i + 1])) {
                System.out.println(-1);
                return;
            }

            int len = Math.min(wordlist[i].length(), wordlist[i + 1].length());
            for (int j = 0; j < len; j++) {
                char c1 = wordlist[i].charAt(j);
                char c2 = wordlist[i + 1].charAt(j);

                if (c1 != c2) {
                    if (!adj[c1 - 'a'].contains(c2 - 'a')) {
                        adj[c1 - 'a'].add(c2 - 'a');
                        indegree[c2 - 'a']++;
                    }
                    break;
                }
            }
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < 26; i++) {
            if (indegree[i] == 0) pq.add(i);
        }

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            int u = pq.poll();
            sb.append((char) (u + 'a'));

            for (int v : adj[u]) {
                indegree[v]--;
                if (indegree[v] == 0) pq.add(v);
            }
        }

        // cycle check
        for (int i = 0; i < 26; i++) {
            if (indegree[i] > 0) {
                System.out.println(-1);
                return;
            }
        }

        // FIX 3: print answer
        System.out.println(sb.toString());
    }
}

