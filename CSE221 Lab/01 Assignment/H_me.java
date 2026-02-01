package done;
import java.util.Scanner;

public class H_me {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.nextLine(); // consume newline

        String trains[] = new String[N];
        String names[] = new String[N];
        int times[] = new int[N]; // store time in minutes for easy comparison

        for (int i = 0; i < N; i++) {
            trains[i] = sc.nextLine();

            // Extract train name and departure time
            String[] parts = trains[i].split(" ");
            names[i] = parts[0];

            // time is always at the end in format HH:MM
            String timeStr = parts[parts.length - 1];
            String[] t = timeStr.split(":");
            int hour = Integer.parseInt(t[0]);
            int min = Integer.parseInt(t[1]);
            times[i] = hour * 60 + min; // convert to minutes
        }

        // Simple selection sort
        for (int i = 0; i < N - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < N; j++) {
                // Compare names lexicographically
                if (comesBefore(names[j], names[minIdx])) {
                    minIdx = j;
                } else if (names[j].equals(names[minIdx])) {
                    // Same name → latest departure first
                    if (times[j] > times[minIdx]) {
                        minIdx = j;
                    }
                    // If time also same → keep input order (do nothing)
                }
            }

            // swap trains
            if (minIdx != i) {
                String tempTrain = trains[i];
                trains[i] = trains[minIdx];
                trains[minIdx] = tempTrain;

                String tempName = names[i];
                names[i] = names[minIdx];
                names[minIdx] = tempName;

                int tempTime = times[i];
                times[i] = times[minIdx];
                times[minIdx] = tempTime;
            }
        }

        // Print sorted trains
        for (int i = 0; i < N; i++) {
            System.out.println(trains[i]);
        }
    }

    public static boolean comesBefore(String s1, String s2) {
        int n = Math.min(s1.length(), s2.length());

        for (int i = 0; i < n; i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            if (c1 < c2) return true;   // s1 comes first
            if (c1 > c2) return false;  // s2 comes first
            // if equal, continue to next character
        }

        // All characters so far are equal → shorter string comes first
        return s1.length() < s2.length();
    }
}



/*Ah! Now I understand — you want a **beginner-level explanation** of this specific line:

```java
if (names[j].compareTo(names[minIdx]) < 0) {
```

Let’s break it down carefully.

---

### 1️⃣ `names[j]` and `names[minIdx]`

* `names` is a **String array** storing the train names.
* `names[j]` → the train name at index `j`
* `names[minIdx]` → the train name at the current “minimum” index we are tracking during selection sort

---

### 2️⃣ `.compareTo()` method

* `.compareTo()` is a **String method** in Java that compares two strings **lexicographically** (dictionary order).
* Syntax:

```java
string1.compareTo(string2)
```

* Returns:

  * `< 0` → `string1` comes **before** `string2` in dictionary order
  * `0` → `string1` is **exactly the same** as `string2`
  * `> 0` → `string1` comes **after** `string2` in dictionary order

---

### 3️⃣ What the line does

```java
if (names[j].compareTo(names[minIdx]) < 0)
```

* Checks if `names[j]` should come **before** `names[minIdx]` in alphabetical order.
* If true → update `minIdx = j` to remember the new “smallest” name in this selection pass.

---

### 4️⃣ Example

Suppose `names[] = {"Padma", "ABCD", "Dhumketu"}`

* First iteration (`i=0`):

  * `minIdx = 0` → `"Padma"`
  * `j=1` → `"ABCD"`
    `"ABCD".compareTo("Padma") < 0` ✅ true, because `"ABCD"` comes before `"Padma"`
    → `minIdx = 1`
  * `j=2` → `"Dhumketu"`
    `"Dhumketu".compareTo("ABCD") > 0` ❌ false, minIdx stays 1

Result after first pass → `"ABCD"` will be placed first.

---

### 5️⃣ Summary

* `.compareTo()` **compares strings alphabetically**
* `< 0` → `names[j]` comes **earlier**, so update minIdx
* This is how **selection sort** finds the “smallest” string in the remaining array

---

If you want, I can **draw a simple diagram showing how minIdx moves during sorting with compareTo** so it’s very visual.

Do you want me to do that?
 */