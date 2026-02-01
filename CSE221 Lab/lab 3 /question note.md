/*Forbidden Keywords for the Quiz: sort, open, file, creat(, fstream, thread, process, system(, exec(
A. Count the Inversion

Here is a Pseudocode of the Merge Sort Algorithm.

def merge(a, b):
    # write your code here
    # a and b are two sorted list
    # merge function will return a sorted list after merging a and b

def mergeSort(arr):
    if len(arr) <= 1:
        return arr
    else:
        mid = len(arr)//2
        a1 = mergeSort(............)  # write the parameter 
        a2 = mergeSort(............)  # write the parameter
        return merge(a1, a2)          # complete the merge function above 

Now, you are given an array A of size N of N distinct integers. It is guaranteed that the array A contains a permutation of integers from 1 to N (i.e., every integer from 1 to N appears exactly once).

Count the number of inversions in the given array.
Sort the array in non-decreasing order.
An inversion is a pair (𝑖,𝑗) where 𝑖<𝑗 and 𝐴[𝑖]>𝐴[𝑗].

Input
The first line contains an integer N (1≤𝑁≤105) — denoting the length of the list.

In the next line, there will be N integers 𝑎1,𝑎2,𝑎3…𝑎𝑛 (1≤𝑎𝑖≤𝑁) separated by spaces.

Output
In the first line, print the total number of inversions in the given array. In the next line, print the array in non-decreasing order.

Examples
inputCopy
5
1 2 5 4 3
outputCopy
3
1 2 3 4 5 
inputCopy
5
1 2 3 4 5
outputCopy
0
1 2 3 4 5 
inputCopy
5
5 4 3 2 1
outputCopy
10
1 2 3 4 5 
inputCopy
7
6 4 2 5 7 3 1
outputCopy
14
1 2 3 4 5 6 7 
Note
In the first example (1-based indexing), the inversions are the pairs of indices (3, 4),(3, 5) and (4, 5).

In the second example, there are no inversions.

In the third example, every pair of 𝑖,𝑗 where 𝑖<𝑗, we have 𝐴[𝑖]>𝐴[𝑗]. Hence, All 10 such pairs are inversions. */
Nice — let’s walk the **exact recursion flow** of your program for the input:

```
N = 5
A = [5, 4, 3, 2, 1]
```

I’ll show the recursion tree, every `mergeSort` call, the arrays returned from each call, each `merge` step (with indices), how many inversions (`inc`) are added at each merge, and the cumulative `inc` value. I’ll avoid the forbidden tokens you listed.

---

# 1) High-level recursion tree (calls and returns)

Call: `mergeSort([5,4,3,2,1])`

* split → left `mergeSort([5,4])`, right `mergeSort([3,2,1])`

Left subtree:

* `mergeSort([5,4])`

  * split → `mergeSort([5])` and `mergeSort([4])`
  * both are length 1 → return `[5]` and `[4]`
  * merge `[5]` and `[4]` → returns `[4,5]` and adds inversions

Right subtree:

* `mergeSort([3,2,1])`

  * split → left `mergeSort([3])`, right `mergeSort([2,1])`
  * `mergeSort([3])` → `[3]`
  * `mergeSort([2,1])` splits to `[2]` and `[1]` → merge → returns `[1,2]` with inversions
  * merge `[3]` and `[1,2]` → returns `[1,2,3]` and adds inversions

Finally merge left result `[4,5]` and right result `[1,2,3]` → final `[1,2,3,4,5]` and add cross inversions.

---

# 2) Detailed step-by-step with merge internals and `inc` updates

Start: `inc = 0`

## Left half: `mergeSort([5,4])`

* `mergeSort([5])` → returns `[5]` (base)
* `mergeSort([4])` → returns `[4]` (base)

### Merge `l = [5]`, `r = [4]`

Indices start `i=0, j=0, k=0`.

* compare `l[i]=5` and `r[j]=4`. Since `5 > 4`, we place `4` into result and add `(len(l) - i) = (1 - 0) = 1` to `inc`.

  * `inc` becomes `0 + 1 = 1`.
* Remaining: copy leftover from `l`: place `5`.
* Merge returns `n = [4,5]`.

So after left half finished: return `[4,5]`, cumulative `inc = 1`.

---

## Right half: `mergeSort([3,2,1])`

* `mergeSort([3])` → `[3]`.
* `mergeSort([2,1])`:

  * `mergeSort([2])` → `[2]`
  * `mergeSort([1])` → `[1]`

### Merge `l=[2]`, `r=[1]`

* compare `2 > 1` → place `1` and add `(1 - 0) = 1` to `inc`.

  * `inc` becomes `1 + 1 = 2`.
* copy leftover `2`. Merge returns `[1,2]`.

So `mergeSort([2,1])` → `[1,2]`, `inc = 2` now.

### Merge `l=[3]` and `r=[1,2]`

Start `i=0 (pointing at 3)`, `j=0 (pointing at 1)`.

* compare `3 > 1` → place `1` into result, add `(len(l) - i) = 1 - 0 = 1` to `inc`.

  * `inc`: `2 + 1 = 3`.
* Now `j=1`, compare `3 > 2` → place `2`, add `(1 - 0) = 1` to `inc`.

  * `inc`: `3 + 1 = 4`.
* Now `j` exhausted, copy leftover `3`. Merge returns `[1,2,3]`.

So after right half finished: return `[1,2,3]`, cumulative `inc = 4`.

---

## Final merge: `l = [4,5]`, `r = [1,2,3]`

Start `i=0 (4)`, `j=0 (1)`, `k=0`.

Step-by-step:

1. compare `4 > 1` → place `1`, add `(len(l) - i) = (2 - 0) = 2` to `inc`.
   `inc`: `4 + 2 = 6`.  (pairs: `(4,1)` and `(5,1)` conceptually)
2. `j=1` (now `r[j]=2`). compare `4 > 2` → place `2`, add `(2 - 0) = 2`.
   `inc`: `6 + 2 = 8`.  (pairs: `(4,2)` and `(5,2)`)
3. `j=2` (now `r[j]=3`). compare `4 > 3` → place `3`, add `(2 - 0) = 2`.
   `inc`: `8 + 2 = 10`. (pairs: `(4,3)` and `(5,3)`)
4. `r` exhausted. copy leftovers from `l`: place `4`, then `5`.

* Merge returns `[1,2,3,4,5]`.

Final `inc = 10`.

---

# 3) Final outputs printed by your `main`

* `System.out.println(inc);` → prints:

```
10
```

* The loop printing elements of `arr2` prints:

```
1 2 3 4 5 
```

So overall correct output:

```
10
1 2 3 4 5 
```

---

# 4) Quick intuition why the completely reversed array gives 10

For an array of 5 elements in strictly decreasing order, every pair `(i,j)` with `i<j` is an inversion. Number of such pairs = `5 * 4 / 2 = 10`. Your merging counted exactly those pairs during the merges.

---

# 5) Small note about your code

* You used `inc += l.length - i;` inside `else` branch of `merge` — that's exactly the right place to add the number of cross inversions when you pick an element from the right half.
* `inc` is `int` in your code. For N up to 10^5 the max inversions is `N*(N-1)/2 ≈ 5e9`, which needs a 64-bit integer (`long` in Java). For the sample N=5 `int` is fine, but for full constraints consider changing `public static long inc = 0;` and update prints accordingly.

---

If you want, I can:

* show the *exact* values of variables (`i,j,k`, arrays) at every single iteration in the merges as a little table, or
* produce a visual recursion tree diagram. Which would you prefer?



##C


Forbidden Keywords for the Quiz: pow, open, file, creat(, fstream, thread, process, system(, exec(

You are given two integers a and b. Calculate 𝑎𝑏𝑚𝑜𝑑107.

Input
The input file contains two integers a (1≤𝑎≤104) and b (1≤𝑏≤1012).

Output
Print one integer — the result of 𝑎𝑏𝑚𝑜𝑑107.

Examples
inputCopy
100 3
outputCopy
85
inputCopy
100 5
outputCopy
99
inputCopy
10000 1000000000000
outputCopy
27




