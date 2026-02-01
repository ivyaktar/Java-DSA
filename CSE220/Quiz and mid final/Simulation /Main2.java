public class Main2 {
    public static void main(String[] args) {
        // Create the doubly circular linked list
        int[] arr = {10, 20, 30, 40};
        Node dh = createDoublyCircularLL(arr);

        // Print the initial linked list
        System.out.println("Initial Linked List:");
        printLLForward(dh);
        System.out.println("-".repeat(50));

        // Perform the rearrangement logic
        for (int i = 0; i < 5; i++) {             // Loop from 0 to 4 (i = 0, 1, 2, 3, 4)
            for (int j = 0; j < i; j++) {         // Loop j from 0 to i-1
                Node n1 = dh.next;               // n1 is the node after the dummy head (starting with 10)
                Node n2 = n1.next;               // n2 is the node after n1 (starting with 20)
                Node n3 = dh.prev;               // n3 is the node before the dummy head (starting with 40)

                // Rearrange the links
                dh.next = n2;                   // Set the next of dummy head to n2 (removes n1 from the list)
                n2.prev = dh;                   // Set the prev of n2 to dummy head (connects n2 back to DH)
                n3.next = n1;                  // Set the next of n3 (40) to n1 (10), making it point to n1
                n1.next = dh;                  // Set the next of n1 to dummy head, making n1 point to DH
                n1.prev = n3;                  // Set the prev of n1 to n3 (40), connecting n1 back to n3
                dh.prev = n1;                  // Set the prev of dummy head to n1, making it point to the last element (n1 = 10)

                // Print the state of the linked list after each step
                System.out.println("-".repeat(50));
                System.out.println("j = " + j);
                printLLForward(dh);
            }
            System.out.println("X".repeat(50));
            System.out.println("i = " + i);
            printLLForward(dh);
        }
    }

    // Node class
    static class Node {
        int elem;
        Node next;
        Node prev;

        // Constructor
        public Node(int elem) {
            this.elem = elem;
            this.next = null;
            this.prev = null;
        }
    }

    // Function to create a doubly circular linked list
    public static Node createDoublyCircularLL(int[] arr) {
        Node head = new Node(-1); // Dummy head node
        Node current = head;

        // Create the linked list
        for (int i = 0; i < arr.length; i++) {
            Node newNode = new Node(arr[i]);
            current.next = newNode;
            newNode.prev = current;
            current = newNode;
        }

        // Make it circular
        current.next = head;
        head.prev = current;

        return head; // Return the dummy head
    }

    // Function to print the linked list in forward order
    public static void printLLForward(Node head) {
        System.out.print("Forward Printing: ");
        Node current = head.next;
        while (current != head) {
            System.out.print(current.elem + " -> ");
            current = current.next;
        }
        System.out.println("END");
    }
}