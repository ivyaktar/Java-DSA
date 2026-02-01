
E. Task Selection II
time limit per test1 second
memory limit per test256 megabytes
Given 𝑁 tasks and 𝑀 people, where each task has a start time and end time, implement a greedy algorithm to find the maximum number of tasks that can be completed by 𝑀 people.

Each task can only be completed by one person and a person can only be assigned one task at a time. Two tasks cannot be completed simultaneously by the same person.

Input
The first line of the input contains 𝑇 (1≤𝑇≤100), the number of test cases. For each test case, first line of the input consists of two integers 𝑁 and 𝑀 (1≤𝑁,𝑀≤103), the number of activities and the number people respectively. This is followed by 𝑁 lines representing the activities. Each line contains two integers 𝑆𝑖 and 𝐸𝑖 (0≤𝑆𝑖≤𝐸𝑖≤109) representing the start and end time of the activity respectively. Finally, note that the sum of 𝑁 over all test cases and the sum of 𝑀 over all test cases will both be at most 2000.

Output
For each test case, output a single integer representing the maximum number of activities that can be completed.

Examples
inputCopy
1
5 2
1 5
3 6
2 5
8 10
6 9
outputCopy
4
inputCopy
2
5 2
1 4
2 5
6 7
4 8
3 6
6 2
1 5
4 10
8 17
12 15
9 11
14 18
outputCopy
3
5
inputCopy
2
5 2
1 10
2 10
6 7
4 8
3 6
8 3
5 7
2 4
6 8
8 10
1 3
7 9
3 5
2 6
outputCopy
2
7
```java
import java.io.*;
import java.util.*;

public class E {

      public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int cases = Integer.parseInt(st.nextToken());
        StringBuilder sb = new StringBuilder();

        while (cases-- > 0) {
            st = new StringTokenizer(br.readLine());
            int total = Integer.parseInt(st.nextToken());
            int people = Integer.parseInt(st.nextToken());

            List<int[]> jobs = new ArrayList<>();
            for (int i = 0; i < total; i++) {
                st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());
                jobs.add(new int[]{x, y});
            }

            sb.append(schedule(jobs, people)).append("\n");
        }

        System.out.print(sb.toString());
    }

    static int schedule(List<int[]> jobs, int limit) {
        // Sort jobs by finishing time
        jobs.sort(Comparator.comparingInt(a -> a[1]));

        List<Integer> freeAt = new ArrayList<>();
        int count = 0;

        for (int[] job : jobs) {
            int s = job[0];
            int f = job[1];

            // bisect_left(freeAt, s)
            int pos = firstGreaterOrEqual(freeAt, s) - 1;

            if (pos >= 0) {
                freeAt.remove(pos);
                insertSorted(freeAt, f);
                count++;
            } else if (freeAt.size() < limit) {
                insertSorted(freeAt, f);
                count++;
            }
        }
        return count;
    }

    // Finds the first index where value >= target (like bisect_left)
    static int firstGreaterOrEqual(List<Integer> list, int target) {
        int low = 0, high = list.size();
        while (low < high) {
            int mid = (low + high) / 2;
            if (list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // Inserts a value into the list while keeping it sorted (like insort)
    static void insertSorted(List<Integer> list, int value) {
        int idx = firstGreaterOrEqual(list, value);
        list.add(idx, value);
    }

  
}















Absolutely, Ivy! Let’s go **line by line** and connect the **concepts** with the **examples** you gave. I’ll explain the **greedy approach** clearly and relate it to your sample inputs.

---

## **Problem Recap (Your Example)**

We are given:

* (N) tasks, each with a **start and end time**.
* (M) people.
* Goal: assign as many tasks as possible such that:

  1. A person can do only **one task at a time**.
  2. Each task is done by **exactly one person**.

We want the **maximum number of tasks completed**.

---

## **Greedy Approach**

1. **Sort tasks by their finishing times**.
   Why? Because finishing earlier allows a person to become available sooner for more tasks.

   * Example: `1 5, 2 5, 3 6, 6 9, 8 10` → sorted by end times:
     `(1,5), (2,5), (3,6), (6,9), (8,10)`

2. **Keep track of when each person becomes free**.

   * We use a list `freeAt` to store **end times of tasks assigned to people**.
   * Example: if person 1 finished at `5` and person 2 finished at `6`, `freeAt = [5,6]`.

3. **For each task, find a person who can do it**:

   * We find the **latest free person whose end time < task start time**.
   * If no one is free, we can assign to a **new person** if we haven’t used all `M`.

---

## **Java Code Walkthrough**

```java
static int schedule(List<int[]> jobs, int limit) {
    // Sort jobs by finishing time
    jobs.sort(Comparator.comparingInt(a -> a[1]));
```

✅ **Concept:** Sort tasks by end time → Greedy principle.
**Example:** Tasks `(1,5),(2,5),(3,6),(6,9),(8,10)` → sorted as `(1,5),(2,5),(3,6),(6,9),(8,10)`.

---

```java
    List<Integer> freeAt = new ArrayList<>();
    int count = 0;
```

* `freeAt` keeps track of **end times of tasks currently assigned to people**.
* `count` counts the **total tasks assigned**.

---

```java
    for (int[] job : jobs) {
        int s = job[0];
        int f = job[1];
```

* Iterating over each task `(start, finish)`.
* Example: first task `(1,5)`.

---

```java
        // bisect_left(freeAt, s)
        int pos = firstGreaterOrEqual(freeAt, s) - 1;
```

* `firstGreaterOrEqual(freeAt, s)` finds the **first person whose free time ≥ task start**.
* Subtract 1 → latest person who **finishes before the task starts**.

**Example:**

* `freeAt = []` initially → `pos = -1` → no one is free.
* `limit = 2` → we can assign a **new person**.

---

```java
        if (pos >= 0) {
            freeAt.remove(pos);
            insertSorted(freeAt, f);
            count++;
```

* If there’s a free person → assign task, remove old end time, insert new end time.
* **Greedy:** always pick the person who finishes latest but still before the task starts.

**Example:**

* Task `(6,9)`
* `freeAt = [5,6]` → `pos = 1` → assign to person finishing at `6` → update `freeAt = [5,9]`.

---

```java
        } else if (freeAt.size() < limit) {
            insertSorted(freeAt, f);
            count++;
        }
```

* If no one is free **but there’s still a free person** (total people < M), assign the task.
* **Example:** first task `(1,5)` → `freeAt = []` → assign to person 1 → `freeAt = [5]`.

---

```java
    return count;
```

* After looping through all tasks, `count` → **maximum tasks assigned**.
* Example Input 1:

```
1
5 2
1 5
3 6
2 5
8 10
6 9
```

* Output: **4 tasks** can be assigned.

---

### **Helper Functions**

```java
static int firstGreaterOrEqual(List<Integer> list, int target) { ... }
```

* **Binary search** → find the first person whose free time ≥ task start.
* Mimics Python `bisect_left`.

```java
static void insertSorted(List<Integer> list, int value) { ... }
```

* Insert end time into `freeAt` to **keep it sorted**.
* Needed because the binary search depends on the list being sorted.

---

### **Main Function**

```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
StringTokenizer st = new StringTokenizer(br.readLine());

int cases = Integer.parseInt(st.nextToken());
StringBuilder sb = new StringBuilder();
```

* Read number of test cases `T`.
* `StringBuilder` → fast output.

```java
while (cases-- > 0) {
    st = new StringTokenizer(br.readLine());
    int total = Integer.parseInt(st.nextToken());
    int people = Integer.parseInt(st.nextToken());

    List<int[]> jobs = new ArrayList<>();
    for (int i = 0; i < total; i++) {
        st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        jobs.add(new int[]{x, y});
    }

    sb.append(schedule(jobs, people)).append("\n");
}
```

* Read `N` tasks and `M` people.
* For each task, read `(start, end)` → add to list.
* Call `schedule()` → append output.

---

### **Time Complexity**

* Sorting: (O(N \log N))
* Assigning tasks: (O(N \cdot M)) worst case (since `insertSorted` may move all elements).
* With (N, M \le 2000) → fast enough.

---

### ✅ **Relating to Examples**

**Input:**

```
1
5 2
1 5
3 6
2 5
8 10
6 9
```

**Execution:**

| Task   | freeAt before | freeAt after | Count |
| ------ | ------------- | ------------ | ----- |
| (1,5)  | []            | [5]          | 1     |
| (2,5)  | [5]           | [5,5]        | 2     |
| (3,6)  | [5,5]         | [5,6]        | 3     |
| (6,9)  | [5,6]         | [5,9]        | 4     |
| (8,10) | [5,9]         | [9,10]       | 4     |

* **Output:** 4 tasks assigned → matches the sample.

---

Ivy, if you want, I can also **draw a diagram showing people vs tasks timeline** to visually show why 4 tasks are possible — it makes the greedy logic **super obvious**.

Do you want me to do that?
