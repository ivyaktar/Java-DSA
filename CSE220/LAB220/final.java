public class Final {

    static class Node {
        int elem;
        Node next;

        public Node(int elem) {
            this.elem = elem;
            this.next = null;
        }
    }

    static Node merge(Node h1, Node h2) {
        Node t1 = h1;
        Node t2 = h2;
        boolean intersected = false;

        while (t1.next != null) {
            intersected = true;
            while (t2.next != null) {
                if (t1.next.elem != t2.next.elem) {
                    intersected = false;
                } else {
                    intersected = true;
                    break;
                }
                t2 = t2.next;
            }
            if (intersected) {
                break;
            }
            t1 = t1.next;
            t2 = h2;
        }

        if (!intersected) {
            return null;
        }

        Node temp = t1.next;
        t1.next = h2;
        return h1;
    }

    public static void main(String[] args) {
        // Create intersecting linked lists
        // List 1: 1 -> 2 -> 3 -> 4 -> 5
        Node commonNode = new Node(3);
        commonNode.next = new Node(4);
        commonNode.next.next = new Node(5);

        Node h1 = new Node(1);
        h1.next = new Node(2);
        h1.next.next = commonNode;

        // List 2: 6 -> 7 -> 3 -> 4 -> 5 (intersects at node 3)
        Node h2 = new Node(6);
        h2.next = new Node(7);
        h2.next.next = commonNode;

        System.out.println("List 1 before merge:");
        printList(h1);
        System.out.println("List 2 before merge:");
        printList(h2);

        Node merged = merge(h1, h2);

        System.out.println("Merged list:");
        printList(merged);
    }

    static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.elem);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}



///#########################//
public class Final {  // Changed 'final' to 'Final' since 'final' is a keyword

    static class Node {
        int elem;
        Node next;
    }

    static Node merge(Node h1, Node h2) {
        Node t1 = h1;
        Node t2 = h2;
        boolean intersected = false;

        while (t1 != null && t1.next != null) {  // Added null check
            t2 = h2;  // Reset t2 inside outer loop
            while (t2 != null && t2.next != null) {  // Added null check
                if (t1.next.elem != t2.next.elem) {
                    intersected = false;
                }
                else {
                    intersected = true;
                    break;
                }
                t2 = t2.next;  // Changed from t1=t1.next to maintain original logic
            }
            if (intersected) {
                break;
            }
            t1 = t1.next;  // Moved here from inner loop
        }
        if (!intersected) {
            return null;
        }

        Node temp = t1.next;
        t1.next = h2;
        return h1;
    }
}