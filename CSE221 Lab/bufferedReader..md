https://usaco.guide/general/fast-io?lang=java


If the first line contains **one integer**, reading it with `BufferedReader` is very simple.

Here is the clean, standard way:

### ✅ **Case 1: First line is a single integer**

```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

int t = Integer.parseInt(br.readLine());
```

That’s it.

---

### ✅ **Case 2: First line has multiple integers**

If the line had more than one number, then you'd split it:

```java
StringTokenizer st = new StringTokenizer(br.readLine());
int n = Integer.parseInt(st.nextToken());
int m = Integer.parseInt(st.nextToken());
```

---

### ⚡ Why sometimes we use `StringTokenizer`?

* When multiple numbers appear in **one line**.
* `br.readLine()` reads the whole line as a string.
* `StringTokenizer` breaks it into tokens.

---

### 🔥 Full Example (first line = one integer)

```
Input:
5
10 20
30 40
```

Code:

```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

int t = Integer.parseInt(br.readLine());  // reads: 5

for (int i = 0; i < t; i++) {
    StringTokenizer st = new StringTokenizer(br.readLine());
    int a = Integer.parseInt(st.nextToken());
    int b = Integer.parseInt(st.nextToken());
    System.out.println(a + " " + b);
}
```

---

If you want, tell me the exact input format of your problem and I’ll write the full template for you.

#####
Let’s break down what each of these new parts means — they all replace `Scanner` and `System.out.println` with **faster input/output** tools.

---

### 🧩 1. `BufferedReader`

```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
```

#### ➤ What it does:

* Reads **raw text** from the input stream (keyboard or online judge input).
* It reads a **whole line at once**, not number by number like `Scanner`.
* This makes it **much faster**, especially when there are **hundreds of thousands of numbers**.

#### ➤ Example:

If your input is:

```
4 10
1 3 5 7
```

Then:

* `br.readLine()` → `"4 10"`
* `br.readLine()` again → `"1 3 5 7"`

You then split these lines into numbers using `StringTokenizer`.

---

### 🧩 2. `StringTokenizer`

```java
StringTokenizer st = new StringTokenizer(br.readLine());
int size = Integer.parseInt(st.nextToken());
int sum = Integer.parseInt(st.nextToken());
```

#### ➤ What it does:

* Splits a string by spaces (default behavior).
* Gives you each token (word/number) one at a time.

#### ➤ Example:

If the line is `"1 3 5 7"`,
then:

* `st.nextToken()` → `"1"`
* `st.nextToken()` → `"3"`
* `st.nextToken()` → `"5"`
* `st.nextToken()` → `"7"`

It’s much faster than repeatedly calling `Scanner.nextInt()`.

---

### 🧩 3. `PrintWriter`

```java
PrintWriter out = new PrintWriter(System.out);
```

#### ➤ What it does:

* Works like `System.out.println`, but **stores** output temporarily in a buffer.
* When you call `out.flush()` (or when the program ends), it prints all at once.
* This avoids the overhead of printing line by line during execution.

#### ➤ Example:

```java
out.println("2 4"); // stores the text
out.flush();         // finally prints it all out
```

---

### 🧩 4. `out.flush();`

At the end, we flush the output buffer:

```java
out.flush();
```

This tells Java:

> “Okay, now actually send everything I printed to the screen.”

---

### 🧠 Why All This Helps

| Tool              | Purpose                | Benefit                            |
| ----------------- | ---------------------- | ---------------------------------- |
| `BufferedReader`  | Reads input fast       | Avoids slow `Scanner`              |
| `StringTokenizer` | Splits numbers quickly | Avoids regex overhead in `Scanner` |
| `PrintWriter`     | Writes output fast     | Avoids slow println() calls        |

Together, they make your program fast enough for **1,000,000+ numbers** — where `Scanner` would be too slow.

---

Would you like me to show a simple example comparing the **speed difference** between `Scanner` and `BufferedReader`?

Excellent question 👏 — and this is one of the **most common beginner confusions** when switching from `Scanner` to `BufferedReader + StringTokenizer`.

Let’s look closely at this line you’re asking about:

```java
st = new StringTokenizer(br.readLine());
```

and explain **why it’s necessary**, **what happens if you remove it**, and **how it fits into the input flow**.

---

## 🧠 Step-by-step explanation

### 1️⃣ What your input looks like

Let’s say your program input is:

```
4 10
1 3 5 7
```

This means:

* First line → has `size` and `sum`
* Second line → has the array elements

---

### 2️⃣ What happens before that line

You already did this:

```java
StringTokenizer st = new StringTokenizer(br.readLine());
int size = Integer.parseInt(st.nextToken());
int sum = Integer.parseInt(st.nextToken());
```

✅ That `br.readLine()` reads **the first line only** —
so `st` now holds the tokens from `"4 10"`.

👉 After this, `st` has **no more tokens left**, and that line’s data is done.

---

### 3️⃣ Now you need to read the **next line** (the array)

That’s why this line is needed:

```java
st = new StringTokenizer(br.readLine());
```

* `br.readLine()` → reads the **next full line**, `"1 3 5 7"`.
* You create a **new StringTokenizer** for this new line, so you can split it by spaces again.

Then this loop works:

```java
for (int i = 0; i < size; i++) {
    arr[i] = Integer.parseInt(st.nextToken());
}
```

Now `st.nextToken()` returns `"1"`, `"3"`, `"5"`, `"7"` — perfect!

---

### 4️⃣ ❌ What happens if you remove that line

If you **delete** this line:

```java
st = new StringTokenizer(br.readLine());
```

then the `for` loop still tries to call:

```java
arr[i] = Integer.parseInt(st.nextToken());
```

But your old `st` (from the `"4 10"` line) has **no tokens left** anymore.
So it will cause a **`NoSuchElementException`** — because it’s trying to read from an empty tokenizer.

---

### ✅ In simple words

| Step | Purpose                         | Example line read |
| ---- | ------------------------------- | ----------------- |
| 1    | Read first line → `size`, `sum` | `"4 10"`          |
| 2    | Read second line → array values | `"1 3 5 7"`       |

Each call to `br.readLine()` reads **one full line**,
so every time you move to a new line of input, you **must create a new `StringTokenizer`** for it.

---

### 💡 Bonus tip

If your array is **very large and spans multiple lines**, you’d do this inside a loop — like this:

```java
int count = 0;
while (count < size) {
    if (!st.hasMoreTokens()) {
        st = new StringTokenizer(br.readLine());
    }
    arr[count++] = Integer.parseInt(st.nextToken());
}
```

That ensures it keeps reading new lines as needed.

---

✅ **So summary:**

```java
st = new StringTokenizer(br.readLine());
```

is necessary because:

> It reads the **next line** of input and prepares a **new tokenizer** to split that line into tokens (numbers) for your array.

---

Would you like me to show how to handle the case when the array spans **multiple lines** (like `1 2 3` on line 1, `4 5 6` on line 2)?




















Nice — here’s a compact, runnable Java comparison plus a **line-by-line** explanation of every new part. The program times two versions that do the same job (read `N` integers and compute their sum): one uses `Scanner`, the other uses `BufferedReader + StringTokenizer + PrintWriter`. Copy → paste → run with a big input (e.g., `N = 1_000_000`) to see the difference.

# Java code (comparison)

```java
import java.io.*;
import java.util.*;

public class FastIoCompare {
    public static void main(String[] args) throws Exception {
        // Build a sample input (N followed by N ones) if you want to test quickly without external files.
        // Comment out the block below if you prefer to pipe input from a file.
        int N = 1_000_000;
        StringBuilder sbIn = new StringBuilder();
        sbIn.append(N).append('\n');
        for (int i = 0; i < N; i++) sbIn.append("1 ").append(i % 100 == 0 ? '\n' : ' ');
        byte[] fakeInput = sbIn.toString().getBytes();
        System.setIn(new ByteArrayInputStream(fakeInput));
        // ------------------------
        // 1) Scanner version
        long t1 = System.nanoTime();
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();                // read N
        long sum1 = 0;
        for (int i = 0; i < n1; i++) {
            sum1 += sc.nextInt();             // read each integer via Scanner
        }
        sc.close();
        long t2 = System.nanoTime();
        System.out.println("Scanner sum = " + sum1 + ", time ms = " + ((t2 - t1) / 1_000_000));
        // ------------------------
        // Rewire System.in for the second test using the same input content:
        System.setIn(new ByteArrayInputStream(fakeInput));
        // 2) BufferedReader + StringTokenizer + PrintWriter version
        long t3 = System.nanoTime();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()); // read first line (contains N)
        int n2 = Integer.parseInt(st.nextToken());
        long sum2 = 0;
        // We'll read remaining tokens line-by-line and consume tokens via StringTokenizer
        while (sum2 == 0 && false) {} // no-op placeholder to keep layout similar (not required)
        // Read remaining lines until we've read n2 numbers
        int read = 0;
        while (read < n2) {
            String line = br.readLine();
            if (line == null) break;
            st = new StringTokenizer(line);
            while (st.hasMoreTokens() && read < n2) {
                sum2 += Integer.parseInt(st.nextToken());
                read++;
            }
        }
        PrintWriter out = new PrintWriter(System.out);
        out.println("BufferedReader sum = " + sum2 + ", time ms = " + ((System.nanoTime() - t3) / 1_000_000));
        out.flush(); // ensure the buffered output is actually written
        // cleanup
        br.close();
    }
}
```

---

# Line-by-line explanation (important lines only)

### Top imports

```java
import java.io.*;
import java.util.*;
```

* `java.io.*` brings in `BufferedReader`, `InputStreamReader`, `PrintWriter`, etc.
* `java.util.*` brings in `Scanner` and `StringTokenizer`.

### Building a fake input block (for convenient local testing)

```java
int N = 1_000_000;
StringBuilder sbIn = new StringBuilder();
sbIn.append(N).append('\n');
for (int i = 0; i < N; i++) sbIn.append("1 ").append(i % 100 == 0 ? '\n' : ' ');
byte[] fakeInput = sbIn.toString().getBytes();
System.setIn(new ByteArrayInputStream(fakeInput));
```

* Creates a big test input (`N` then `N` numbers) so you can run the program without external files.
* `System.setIn(...)` replaces standard input with our byte stream — convenient for demos. (Remove/comment this when reading from stdin in contests.)

---

## Scanner version

```java
long t1 = System.nanoTime();
Scanner sc = new Scanner(System.in);
int n1 = sc.nextInt();
long sum1 = 0;
for (int i = 0; i < n1; i++) {
    sum1 += sc.nextInt();
}
sc.close();
long t2 = System.nanoTime();
System.out.println("Scanner sum = " + sum1 + ", time ms = " + ((t2 - t1) / 1_000_000));
```

* `System.nanoTime()` — high-resolution time to measure elapsed time (we convert to ms for human reading).
* `new Scanner(System.in)` — creates a `Scanner` that tokenizes input; easy API but **slower** because of lots of overhead (regex, checks).
* `sc.nextInt()` — reads one integer token at a time.
* `sc.close()` — closes scanner (good practice).
* `System.out.println(...)` — prints result and elapsed time.

---

## Rewiring input for the second test

```java
System.setIn(new ByteArrayInputStream(fakeInput));
```

* Reuse same fake input for the BufferedReader test. If you read input from console/file in real use, do not reset `System.in` — this is just for local comparison.

---

## BufferedReader + StringTokenizer + PrintWriter version

```java
long t3 = System.nanoTime();
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
StringTokenizer st = new StringTokenizer(br.readLine()); // first line contains N
int n2 = Integer.parseInt(st.nextToken());
long sum2 = 0;
```

* `BufferedReader br = new BufferedReader(new InputStreamReader(System.in));`

  * `InputStreamReader(System.in)` converts bytes to characters.
  * `BufferedReader` wraps that and **reads entire lines** (or internal buffers) at once — far fewer system calls.
* `br.readLine()` reads a whole line (string). Cheaper than many `nextInt()` calls.
* `StringTokenizer` splits a line by whitespace into tokens quickly.
* `Integer.parseInt(...)` converts token string → int.

Reading the rest of the numbers:

```java
int read = 0;
while (read < n2) {
    String line = br.readLine();
    if (line == null) break;
    st = new StringTokenizer(line);
    while (st.hasMoreTokens() && read < n2) {
        sum2 += Integer.parseInt(st.nextToken());
        read++;
    }
}
```

* Loop line-by-line. For each line, create a `StringTokenizer` and extract tokens quickly.
* This method reduces method calls and object creation relative to calling `Scanner.nextInt()` millions of times.

Printing the result:

```java
PrintWriter out = new PrintWriter(System.out);
out.println("BufferedReader sum = " + sum2 + ", time ms = " + ((System.nanoTime() - t3) / 1_000_000));
out.flush();
```

* `PrintWriter` buffers output; calling `out.println(...)` writes into that buffer.
* `out.flush()` forces the buffer to be written to the underlying stream (stdout).
* Using `PrintWriter` avoids many small `System.out` writes, which can also be slow.

---

# Notes & practical tips

* **Why it’s faster:** `BufferedReader` minimizes I/O calls by reading big chunks at once. `StringTokenizer` is a lightweight splitter (no regex). `PrintWriter` buffers output. Combined, they reduce per-token overhead enormously.
* **Memory tradeoff:** `BufferedReader` reads chunks into memory — but for typical contest sizes this is fine and expected.
* **When to use:** Use this trio in competitive programming / heavy input tasks. For small input / prototyping, `Scanner` is fine and more convenient.
* **Alternative:** Many people use a custom fast input class that reads bytes and parses ints manually (even faster), but `BufferedReader + StringTokenizer` strikes a great balance between speed and simplicity.
* **Timing variability:** Actual speedup depends on machine, JVM, OS, and the input size. For very large inputs (100k–1M tokens) you’ll generally see `BufferedReader` being several× faster than `Scanner`.

---

Want me to:

* produce a **tiny custom FastScanner** (manual byte parsing) with line-by-line comments, or
* show a single-file version cleaned of the fake-input block (ready for online judges)?

Which next?
