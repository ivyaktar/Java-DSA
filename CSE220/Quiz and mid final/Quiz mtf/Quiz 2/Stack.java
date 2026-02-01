//DO NOT CHANGE THIS CLASS
public class Stack {
    private Node top;

    //DO NOT CHANGE THIS CONSTRUCTOR
    public Stack() {
        this.top = null;
    }

    // Push method
    //DO NOT CHANGE THIS METHOD
    public void push(int elem) {
        Node nn = new Node(elem, top);
        top = nn;
    }

    // Pop method
    //DO NOT CHANGE THIS METHOD
    public Integer pop() {
        if (top == null) {
            // Stack underflow
            return null; // Method returns Integer instead of int to ensure this line works. If you know exception, modify this using Stack Underflow exception.
        }
        int e = top.elem;
        top = top.next;
        return e;
    }

    // Peek method
    //DO NOT CHANGE THIS METHOD
    public Integer peek() {
        if (top == null) {
            // Stack underflow
            return null; // Method returns Integer instead of int to ensure this line works. If you know exception, modify this using Stack Underflow exception.
        }
        return top.elem;
    }

    // isEmpty method
    //DO NOT CHANGE THIS METHOD
    public boolean isEmpty() {
        return top == null;
    }
    public int size(Stack stack) {
        // Temporary stack to hold elements
        Stack tempStack = new Stack();

        // Counter to track the size
        int size = 0;

        // Pop elements from the original stack and push them to the temporary stack
        while (!stack.isEmpty()) {
            tempStack.push(stack.pop());
            size++; // Increment the counter
        }

        // Restore the original stack
        while (!tempStack.isEmpty()) {
            stack.push(tempStack.pop());
        }

        // Return the size
        return size;
    }
}
