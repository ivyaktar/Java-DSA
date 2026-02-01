class Node {
    int elem;
    Node next;

    public Node(int elem, Node next) {
        this.elem = elem;
        this.next = next;
    }

    public Node(int elem) {
        this.elem = elem;
        this.next = null;
    }
}

public class RecursionExamples03LinkedList {

    // Print linked list iteratively
    public static void printLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.elem + " -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Example 11: Convert array to linked list (iterative)
    public static Node arr2LL(int[] arr) {
        Node head = new Node(arr[0]);
        Node current = head;
        int i = 1;
        while (i < arr.length) {
            Node newNode = new Node(arr[i]);
            current.next = newNode;
            current = current.next;
            i++;
        }
        return head;
    }

    // Convert array to linked list (recursive)
    public static Node arr2LL_recursive(int[] arr, int index) {
        if (index == arr.length) {
            return null;
        }
        Node current = new Node(arr[index]);
        current.next = arr2LL_recursive(arr, index + 1);
        return current;
    }

    // Example 12: Print linked list forward using recursion
    public static void printForward(Node temp) {
        if (temp == null) {
            System.out.println();
            return;
        } else {
            System.out.print(temp.elem + " => ");
            printForward(temp.next);
        }
    }

    // Example 13: Print linked list backward using recursion
    public static void printBackward(Node temp) {
        if (temp == null) {
            return;
        } else {
            printBackward(temp.next);
            System.out.print(temp.elem + " <= ");
        }
    }

    // Example 14: Find maximum value iteratively
    // Iterative maximum function 
    public static Integer find_max(Node head) {
        if (head == null) {
            return null; // Handle empty list
        }
    
        // Initialize max_value with the data of the head node
        int max_value = head.elem; // i = 0
        Node current = head.next;  // Start from second node i = 1
    
        while (current != null) {
            if (current.elem > max_value) {
                max_value = current.elem;
            }
            current = current.next; // Move to next node (i = i + 1)
        }
    
        return max_value;
    }
    
    // Recursive maximum function 
    public static int find_max_recursive(Node temp) {
        // Base case: if there's only one node, return its value
        if (temp.next == null) {
            return temp.elem;
        }
    
        // Recursive case: find the max in the rest of the list
        int max_val = temp.elem; // Head's value
        int max_node_rest_val = find_max_recursive(temp.next);
    
        if (max_node_rest_val > temp.elem) {
            max_val = max_node_rest_val;
        }
    
        return max_val;
    }

    // Example 15: Find minimum value iteratively
    // Iterative minimum function 
    public static Integer find_minimum(Node head) {
        if (head == null) {
            return null; // Handle empty list
        }
    
        // Initialize min_value with the data of the head node
        int min_value = head.elem; // i = 0
        Node current = head.next;  // Start from second node i = 1
    
        while (current != null) {
            if (current.elem < min_value) {
                min_value = current.elem;
            }
            current = current.next; // Move to next node (i = i + 1)
        }
    
        return min_value;
    }
    
    // Recursive minimum function 
    public static int find_min_recursive(Node temp) {
        // Base case: if there's only one node, return its value
        if (temp.next == null) {
            return temp.elem;
        }
    
        // Recursive case: find the minimum in the rest of the list
        int min_val = temp.elem;
        int min_node_rest_val = find_min_recursive(temp.next);
    
        if (min_node_rest_val < temp.elem) {
            min_val = min_node_rest_val;
        }
    
        return min_val;
    }

    public static void main(String[] args) {
        // Example 11
        System.out.println("Example 11: Array to Linked List (iterative)");
        Node head = arr2LL(new int[]{10, 20, 30, 40, 50});
        printLL(head);

        System.out.println("Example 11: Array to Linked List (recursive)");
        Node headRec = arr2LL_recursive(new int[]{10, 20, 30, 40, 50}, 0);
        printLL(headRec);

        // Example 12
        System.out.println("Example 12: Print Forward (recursive)");
        printForward(headRec);

        // Example 13
        System.out.println("Example 13: Print Backward (recursive)");
        printBackward(headRec);
        System.out.println();

        // Example 14: Find max
        System.out.println("Example 14: Find Max (iterative)");
        Node headMax = arr2LL(new int[]{10, 20, 5, 15});
        printLL(headMax);
        int max = find_max(headMax);
        System.out.println("Maximum value: " + max);

        System.out.println("Example 14: Find Max (recursive)");
        Node headMaxRec = arr2LL(new int[]{10, 20, 5, 25, 3});
        printLL(headMaxRec);
        int maxRec = find_max_recursive(headMaxRec);
        System.out.println("Maximum value: " + maxRec);

        // Example 15: Find min
        System.out.println("Example 15: Find Min (iterative)");
        Node headMin = arr2LL(new int[]{10, 20, 5, 15});
        printLL(headMin);
        int min = find_minimum(headMin);
        System.out.println("Minimum value: " + min);

        System.out.println("Example 15: Find Min (recursive)");
        Node headMinRec = arr2LL(new int[]{10, 20, 5, 15});
        printLL(headMinRec);
        int minRec = find_min_recursive(headMinRec);
        System.out.println("Minimum value: " + minRec);
    }
}
