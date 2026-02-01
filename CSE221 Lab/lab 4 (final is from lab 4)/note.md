I think using Scanner and Int is more than enough. For example, use bufferedreader when input is extremely large or the question asks you to do so.
And use long when u r dealing with a huge number like 2^31-1



Coming to your second question, imagine something. How often do you need to store 2 billion items in an array? Or iterate a loop 2 billion times? Int uses 32 bit numbers, which is equal to roughly 2 billion. We use long when we need to store a number which is more than 2 billion. But realistically, we do not often encounter an array or a loop that we need to iterate 2 billion times. If we implemented long, that would just take extra timw. So, most of the libraray functions are defined to use int as it saves time.




Short answer: **No**, List and ArrayList are *not* the same — but they are *connected*.
Let me explain clearly in the simplest way.

---

# ✅ **1. `List` is an INTERFACE**

Think of **List** as a *contract* or *rulebook*.

It says:

> “Any class that implements me must provide methods like add(), get(), remove(), size(), etc.”

So `List` is **not an object**.
You **cannot** write:

```java
List<int[]> L = new List<>();   // ❌ not allowed
```

Because List has no real implementation.

---

# ✅ **2. `ArrayList` is a CLASS**

ArrayList is one of the classes that **implements** the List interface.

Meaning:

* ArrayList *is a List*
* But List is *not* an ArrayList

Just like:

* A dog is an animal
* But an animal is not necessarily a dog

---

# ⭐ **3. Why do we write this?**

```java
List<int[]> moves = new ArrayList<>();
```

Because this means:

> “Use List rules, but store the data using an ArrayList internally.”

This is good practice because:

* You can later change to another List type (e.g., LinkedList) easily
* Your code becomes more flexible and professional
* You depend on the interface, not the implementation

---

# ⭐ **4. Relationship (In Simple English)**

| Term          | What it is            |
| ------------- | --------------------- |
| **List**      | Interface (blueprint) |
| **ArrayList** | Class (actual object) |

Or:

* `List` = rule
* `ArrayList` = object that follows the rule

---

# 🌟 **5. Why use `List` instead of `ArrayList` directly?**

Because this allows:

```java
List<int[]> moves = new LinkedList<>();
List<int[]> moves = new ArrayList<>();
List<int[]> moves = new Vector<>();
```

You can switch the underlying implementation anytime without rewriting the rest of your program.

---

# ⭐ FINAL SUMMARY

### ❌ List and ArrayList are not the same

### ✔ ArrayList implements List

### ✔ List = interface

### ✔ ArrayList = class that follows the List interface

### ✔ We declare using List for flexibility, but create with ArrayList for actual storage

---

If you want, I can make a diagram showing their hierarchy or compare ArrayList vs LinkedList visually.
