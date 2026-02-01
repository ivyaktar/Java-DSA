

public class notdummyHashTable_Fall2023 {
    
    // Hash function to calculate the index
    public static int check(String key) {
        int v = 0;
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (Character.isDigit(c)) {
                v += Character.getNumericValue(c);
            } else {
                v += (int) c;
            }
        }
        return v % 3;
    }

    // Insert a key-value pair into the hash table
    public static void insert(HNode[] hashTable, String key, String value) {
        int index = check(key);
        
        // Prepend to the linked list
        HNode newNode = new HNode(key, value, hashTable[index]);
        hashTable[index] = newNode; /* Update the head of the linked list// nsert ("13D", "ZMD"):
Index = check("13D") = 0.
New node: HNode("13D", "ZMD", null).
Linked list at index 0: ("13D", "ZMD") → null.
Insert ("10A", "ABW"):
Index = check("10A") = 0.
New node: HNode("10A", "ABW", hashTable[0]) (points to ("13D", "ZMD")).
Linked list at index 0: ("10A", "ABW") → ("13D", "ZMD") → null.
Insert ("C7B", "FAF"):
Index = check("C7B") = 2.
New node: HNode("C7B", "FAF", null).
Linked list at index 2: ("C7B", "FAF") → null.*/
    }

    // Print the hash table
    public static void printHashTable(HNode[] hashTable) {
        int i = 0;  // Manual index tracking
        for (HNode node : hashTable) {
            System.out.print(i + ": ");
            HNode current = node;
            while (current != null) {
                System.out.print("(" + current.key + ", " + current.value + ") → ");
                current = current.next;
            }
            System.out.println("None");  // End of the linked list
            i++;  // Increment the index
        }
        System.out.println();
    }

    // Remove a key from the hash table
    public static void remove(HNode[] hashTable, String remKey) {
        int index = check(remKey); // Get the index for the key
        HNode head = hashTable[index]; // Get the head of the linked list at the index

        // If the head is null, the key is not in the hash table
        if (head == null) {
            System.out.println("Key not found");
            return;
        }

        // If the head node itself contains the key to be removed
        if (head.key.equals(remKey)) {
            hashTable[index] = head.next; // Update the head of the linked list
            System.out.println("removed");
            return;
        }

        // Traverse the linked list to find the node to remove
        HNode pred = head; // Predecessor node
        HNode current = head.next; // Current node

        while (current != null) {
            if (current.key.equals(remKey)) {
                HNode suc = current.next; // Successor node
                pred.next = suc; // Bypass the current node
                System.out.println("removed");
                return;
            } else {
                pred = pred.next; // Move predecessor forward
                current = current.next; // Move current forward
            }
        }

        // If the key is not found
        System.out.println("Key not found");
    }

    public static void main(String[] args) {
        // Initialize the hash table
        int size = 3;
        HNode[] hashTable = new HNode[size];

        // Insert data using a regular loop
        String[][] keyValPairs = {
            {"13D", "ZMD"}, {"10A", "ABW"},
            {"31B", "NZF"},
            {"2A4", "RAK"}, {"C7B", "FAF"}, {"1A2", "MNY"}
        };

        for (int i = 0; i < keyValPairs.length; i++) {
            insert(hashTable, keyValPairs[i][0], keyValPairs[i][1]);
        }

        // Print the original hash table
        System.out.println("Original table before remove:");
        printHashTable(hashTable);

        // Remove a key
        String keyToRemove = "C7B";
        remove(hashTable, keyToRemove);

        // Print the modified hash table
        System.out.println("Modified table after remove:");
        printHashTable(hashTable);
    }
}
class HNode {
    String key;
    String value;
    HNode next;

    public HNode(String key, String value, HNode next) {
        this.key = key;
        this.value = value;
        this.next = next;
    }
}