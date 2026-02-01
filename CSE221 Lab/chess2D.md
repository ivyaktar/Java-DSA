Ahh **now I understand the confusion.**
You are thinking in **mathematical coordinates**, but chessboard/array coordinates do **NOT** work the same.

Let me explain clearly.

---

# ✅ **Important Rule**

### **On a chessboard or 2D array:**

* Increasing **row** (x) → moves **DOWN**
* Increasing **column** (y) → moves **RIGHT**

So:

```
x ↓ increases downward  
y → increases to the right
```

This is the opposite of the mathematical Cartesian plane where +y goes UP.

---

# 🟦 **Why does +2 go downward?**

Consider a grid:

```
(1,1) (1,2) (1,3)
(2,1) (2,2) (2,3)
(3,1) (3,2) (3,3)
```

Here:

* row 1 is top
* row 3 is bottom

If you do:

```
x + 2
```

you move from row 1 to row 3 → which is **DOWNWARD**.

**Because that’s how arrays work:**

```
array[0] = top
array[N-1] = bottom
```

---

# ✔ Example

Knight at (1,1)

Move: `(2,1)` means:

```
x = 1 + 2 = 3  (down)
y = 1 + 1 = 2  (right)
```

Board:

```
(1,1)  .     .
  .     .     .
  .   (3,2)   .
```

So **down + right**.

---

# ⚠️ Why we DO NOT flip the sign?

Because all competitive programming problems use **array-style coordinates**, NOT graph-paper coordinates.

The knight moves must match:

```
( row + dx, column + dy )
```

Meaning:

| dx | dy | Effect          |
| -- | -- | --------------- |
| +2 | +1 | 2 down, 1 right |
| +2 | -1 | 2 down, 1 left  |
| -2 | +1 | 2 up, 1 right   |
| -2 | -1 | 2 up, 1 left    |
| +1 | +2 | 1 down, 2 right |
| +1 | -2 | 1 down, 2 left  |
| -1 | +2 | 1 up, 2 right   |
| -1 | -2 | 1 up, 2 left    |

---

# 🧠 **If you want Cartesian +y upward**

We would need to invert the interpretation.

But in chess grid problems you NEVER do that.

You ALWAYS follow:

```
Row increases → down  
Column increases → right
```

Because that's how every 2D array, matrix, chessboard is indexed.

---

# 🎯 Summary

### ✔ +2 in x → moves down

### ✔ +2 in y → moves right

### ✔ This is correct for arrays, chessboards, matrices

### ✔ Not the same as axis on graph paper

---

If you want, I can also draw both systems side-by-side to make it even clearer.
