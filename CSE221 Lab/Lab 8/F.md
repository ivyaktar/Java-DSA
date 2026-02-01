F. Tasks and Deadlines
time limit per test1 second
memory limit per test256 megabytes
You have to process 𝑛 (1≤𝑛≤2⋅105) tasks. Each task has a duration and a deadline, and you will process the tasks in some order one after another. Your reward for a task is 𝑑−𝑓 where 𝑑 is its deadline and 𝑓 is your finishing time. (The starting time is 0, and you have to process all tasks even if a task would yield negative reward.)

What is your maximum reward if you act optimally?

Input
The first input line has an integer 𝑛: the number of tasks.

After this, there are 𝑛 lines that describe the tasks. Each line has two integers 𝑎 and 𝑑 (1≤𝑎,𝑑≤106): the duration and deadline of the task.

Output
Print one integer: the maximum reward.

Examples
inputCopy
3
6 10
8 15
5 12
outputCopy
2
inputCopy
2
2 2
1 10
outputCopy
8


```java
import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[][] tasks = new int[n][2];

        for (int i = 0; i < n; i++) {
            String[] parts = br.readLine().split(" ");
            tasks[i][0] = Integer.parseInt(parts[0]); // duration
            tasks[i][1] = Integer.parseInt(parts[1]); // deadline
        }

        // Sort by duration ascending. a choto than d
        Arrays.sort(tasks, (x, y) -> Integer.compare(x[0], y[0]));

        long cumulativeTime = 0;
        long totalReward = 0;
        for (int i = 0; i < n; i++) {
            cumulativeTime += tasks[i][0];
            totalReward += tasks[i][1] - cumulativeTime;
        }

        System.out.println(totalReward);
    }
}

### Concept (Greedy Scheduling)

Reward for a task = **deadline − finishingTime**.
We must do all tasks, so the only freedom is **order**.

To maximize total reward, we want each task to finish **as early as possible** relative to its deadline.
A known greedy result: **process tasks in increasing order of duration (shortest job first)** gives maximum total reward.

Why?
If you do a long task early, it delays *all* remaining tasks → finishing times become bigger → rewards shrink.
Doing short tasks first minimizes cumulative delay.

---

### Walkthrough using Example 1

Input:

```
3
6 10
8 15
5 12
```

After sorting by duration ascending → tasks become:

```
5 12
6 10
8 15
```

Process:

| Task | duration | deadline | finish time (f) | reward = d − f |
| ---- | -------- | -------- | --------------- | -------------- |
| 1    | 5        | 12       | 5               | 12−5 = 7       |
| 2    | 6        | 10       | 11              | 10−11 = -1     |
| 3    | 8        | 15       | 19              | 15−19 = -4     |

Total reward = 7 −1 −4 = **2** ✔ (matches output)

---

### Code Explanation Line by Line

```java
import java.util.*;
import java.io.*;
```

* Imports utilities (sorting, arrays, IO, etc.)

```java
public class F {
```

* Class name `F` (must match file name if compiled locally)

```java
public static void main(String[] args) throws Exception {
```

* Main function, allows exceptions without try/catch

```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
```

* Fast input reader for large `n`

```java
int n = Integer.parseInt(br.readLine());
```

* Reads number of tasks. Example → `n = 3`

```java
int[][] tasks = new int[n][2];
```

* 2D array to store: `[duration, deadline]` for each task

---

#### Reading Input Loop

```java
for (int i = 0; i < n; i++) {
```

* Runs `n` times (3 times in example)

```java
String[] parts = br.readLine().split(" ");
```

* Reads a line like `"6 10"` and splits → `["6","10"]`

```java
tasks[i][0] = Integer.parseInt(parts[0]); // duration
tasks[i][1] = Integer.parseInt(parts[1]); // deadline
```

* Stores into array. After loop example array is:

  ```
  [ [6,10], [8,15], [5,12] ]
  ```

---

#### Sorting Step

```java
Arrays.sort(tasks, (x, y) -> Integer.compare(x[0], y[0]));
```

* Sorts by `tasks[][0]` = duration (ascending)
* After sort:

  ```
  [ [5,12], [6,10], [8,15] ]
  ```

---

#### Processing and Reward Calculation

```java
long currentTime = 0;
long totalReward = 0;
```

* `currentTime` tracks finish time cumulatively
* `totalReward` stores answer

```java
for (int i = 0; i < n; i++) {
```

* Iterates over sorted tasks

```java
currentTime += tasks[i][0];
```

* Adds duration to time

  * 1st → `0 + 5 = 5`
  * 2nd → `5 + 6 = 11`
  * 3rd → `11 + 8 = 19`

```java
totalReward += tasks[i][1] - currentTime;
```

* Adds reward `deadline - finishingTime`

  * 1st → `12 - 5 = 7`  → total = 7
  * 2nd → `10 - 11 = -1` → total = 6
  * 3rd → `15 - 19 = -4` → total = 2

---

#### Output

```java
System.out.println(totalReward);
```

* Prints `2`

---

### Example 2 Walkthrough

Input:

```
2
2 2
1 10
```

Sort by duration → becomes:

```
1 10
2 2
```

Process:

| duration | deadline | finish f | reward   |
| -------- | -------- | -------- | -------- |
| 1        | 10       | 1        | 10−1 = 9 |
| 2        | 2        | 3        | 2−3 = -1 |

Total = 9 −1 = **8** ✔

---

### Time Complexity Check

* Reading: O(n)
* Sorting: O(n log n)
* Processing: O(n)
* Works for n ≤ 2×10⁵ efficiently.

---

### Key Takeaway

✔ Sort tasks by **shortest duration first** to minimize delay and maximize reward.
✔ Reward is accumulated as `deadline - cumulativeFinishTime`.

---

If you want, I can also draw the timeline or recursive swap proof of why SJF works.
