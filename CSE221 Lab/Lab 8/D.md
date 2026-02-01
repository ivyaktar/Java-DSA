D. Task Selection I
time limit per test1 second
memory limit per test256 megabytes
You are a busy person with lots of tasks to do. You have a schedule of tasks represented by intervals of time, where each interval represents a task that you need to complete. However, you can only work on one task at a time, and you want to complete as many tasks as possible.

Given a list of 𝑁 intervals of time, your task is to determine the maximum number of tasks you can complete and which tasks they are.

Input
The input consists of a single integer 𝑁 (1≤𝑁≤105) representing the number of available tasks, followed by 𝑁 lines for each of the task. The 𝑖th task is represented by two space-separated integers 𝑆𝑖 and 𝐸𝑖 (0≤𝑆𝑖≤𝐸𝑖≤109), the start and the end time of the task respectively.

Output
Output a single integer 𝑘, the maximum number of tasks you can complete, followed by 𝑘 lines describing the 𝑘 tasks you can complete.

If there are multiple solutions with the same maximum number of tasks, print any one of them.

Examples
inputCopy
6
1 3
2 5
3 7
4 6
6 8
7 9
outputCopy
3
1 3
4 6
7 9
inputCopy
5
1 4
2 5
6 7
4 8
3 6
outputCopy
2
1 4
6 7
inputCopy
7
0 4
3 4
1 5
9 10
6 9
2 3
1 2
outputCopy
3
1 2
3 4
6 9



```java 
import java.io.*;
import java.util.*;

public class D {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] data = br.readLine().trim().split(" ");
        int n = Integer.parseInt(data[0]);
        
        List<int[]> intervals = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            intervals.add(new int[]{s, e});
        }

        // Sort by end time
        intervals.sort((a, b) -> Integer.compare(a[1], b[1]));

        List<int[]> selected = new ArrayList<>();
        int currentEnd = -1;

        for (int[] in : intervals) {
            int start = in[0], end = in[1];
            if (start > currentEnd) { // strict inequality
                selected.add(new int[]{start, end});
                currentEnd = end;
            }
        }

        // Output
        System.out.println(selected.size());
        for (int[] s : selected) {
            System.out.println(s[0] + " " + s[1]);
        }
    }
}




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




Absolutely! Let’s go **line by line** through your Java code and relate it to the examples you provided. I’ll explain exactly how the code works with the input/output.

---

```java
import java.io.*;
import java.util.*;
```

* Imports classes needed for **input/output** (`BufferedReader`) and **data structures** (`List`, `ArrayList`, `StringTokenizer`).
* Needed to handle large inputs efficiently (`N` can be up to 10^5).

---

```java
public class D {
    public static void main(String[] args) throws Exception {
```

* Standard Java main class and method.
* `throws Exception` allows us to ignore checked exceptions from reading input.

---

```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
```

* Creates a **fast input reader** from standard input.
* Faster than `Scanner` for large inputs like `N = 10^5`.

---

```java
String[] data = br.readLine().trim().split(" ");
int n = Integer.parseInt(data[0]);
```

* Reads the first line (`N`) which tells how many tasks (intervals) there are.
* Example from first input:

  ```
  6
  ```

  → `n = 6`

---

```java
List<int[]> intervals = new ArrayList<>();
```

* Creates a **list of integer arrays**, where each `int[]` stores `[start, end]` for a task.
* Think of it as a dynamic array to store all tasks.

---

```java
for (int i = 0; i < n; i++) {
    StringTokenizer st = new StringTokenizer(br.readLine());
    int s = Integer.parseInt(st.nextToken());
    int e = Integer.parseInt(st.nextToken());
    intervals.add(new int[]{s, e});
}
```

* Loop over all `N` lines of input to read each task’s start and end time.
* `StringTokenizer` splits the line by space.
* Adds each task as an array `[s, e]` to the `intervals` list.

**Example for input 1:**

```
1 3
2 5
3 7
4 6
6 8
7 9
```

* `intervals` list after reading:

```
[ [1,3], [2,5], [3,7], [4,6], [6,8], [7,9] ]
```

---

```java
// Sort by end time
intervals.sort((a, b) -> Integer.compare(a[1], b[1]));
```

* Sorts all tasks by **end time** (`E_i`).
* This is **key for the greedy algorithm**: picking tasks that finish earliest maximizes the number of tasks.

**Example 1 after sort by end time:**

```
[1,3], [2,5], [4,6], [3,7], [6,8], [7,9]
```

* Now tasks are ordered so we always consider the earliest finishing task first.

---

```java
List<int[]> selected = new ArrayList<>();
int currentEnd = -1;
```

* `selected` will store the tasks we **actually choose**.
* `currentEnd` keeps track of the **end time of the last selected task**.
* Initial `-1` ensures the first task (with start ≥ 0) is always eligible.

---

```java
for (int[] in : intervals) {
    int start = in[0], end = in[1];
    if (start > currentEnd) { // strict inequality
        selected.add(new int[]{start, end});
        currentEnd = end;
    }
}
```

* **Greedy selection:**

  1. Loop through all tasks in **sorted order of end time**.
  2. If a task **starts after the last selected task ends** (`start > currentEnd`), pick it.
  3. Update `currentEnd` to the end time of this task.

**Example 1 step by step:**

* Sorted intervals: `[1,3], [2,5], [4,6], [3,7], [6,8], [7,9]`

* `currentEnd = -1`, select `[1,3]` → `currentEnd = 3`

* `[2,5]` → start 2 ≤ 3 → skip

* `[4,6]` → start 4 > 3 → select `[4,6]` → `currentEnd = 6`

* `[3,7]` → start 3 ≤ 6 → skip

* `[6,8]` → start 6 ≤ 6 → skip (strict inequality!)

* `[7,9]` → start 7 > 6 → select `[7,9]` → `currentEnd = 9`

* **Selected tasks:** `[1,3], [4,6], [7,9]`

* Matches the example output.

---

```java
// Output
System.out.println(selected.size());
for (int[] s : selected) {
    System.out.println(s[0] + " " + s[1]);
}
```

* Prints the **number of tasks selected** (`k`).
* Prints each selected task’s start and end time.

**Output for Example 1:**

```
3
1 3
4 6
7 9
```

---

### ✅ How it works for other examples:

**Example 2 Input:**

```
5
1 4
2 5
6 7
4 8
3 6
```

* After sorting by end: `[1,4], [2,5], [3,6], [4,8], [6,7]`
* Greedy selection:

  * `[1,4]` → select → `currentEnd=4`
  * `[2,5]` → skip
  * `[3,6]` → skip
  * `[4,8]` → skip (start = currentEnd → strict)
  * `[6,7]` → select → `currentEnd=7`
* Output:

```
2
1 4
6 7
```

**Example 3 Input:**

```
7
0 4
3 4
1 5
9 10
6 9
2 3
1 2
```

* After sorting by end: `[1,2], [2,3], [0,4], [3,4], [1,5], [6,9], [9,10]`
* Greedy selection:

  * `[1,2]` → select → `currentEnd=2`
  * `[2,3]` → skip (strict inequality)
  * `[0,4]` → skip
  * `[3,4]` → select → `currentEnd=4`
  * `[1,5]` → skip
  * `[6,9]` → select → `currentEnd=9`
  * `[9,10]` → skip
* Output:

```
3
1 2
3 4
6 9
```

---

### ✅ Key Points

* **Sort by end time** → greedy choice works optimally.
* **Strict inequality (`start > currentEnd`)** → no overlapping tasks allowed.
* Uses `List<int[]>` → flexible storage of `[start,end]` intervals.
* Works efficiently even for `N = 10^5` because `ArrayList` and sorting are fast.

---

If you want, I can **draw a timeline diagram for Example 1 showing which intervals are selected visually** — it makes the greedy algorithm very intuitive.

Do you want me to do that?
