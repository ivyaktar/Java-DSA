
public class find_SecondSmallest {

    public static int findSecondSmallest(Stack stack) {
        // Edge case: If the stack is empty or has only one element
        if (stack.isEmpty() || stack.size(stack ) < 2) {
            throw new IllegalArgumentException("Stack must contain at least two elements.");
        }
        Stack s1=stack;

        // Initialize variables to track the smallest and second smallest values
        int min = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        // Temporary stack to hold elements
        Stack s2 = new Stack();

        // Process the original stack

        while (!s1.isEmpty()) {
            // Use peek() to check the top element
            //int current = stack.peek();

            // Update smallest and secondSmallest
            if (s1.peek() < min) {
                min2 = min; // Previous smallest becomes second smallest
             
                min = s1.peek();}
             // Update second smallest
             else if (s1.peek() < min2 && s1.peek() != min) { // Ensure no duplicates
                min2 = s1.peek();}
             
            s2.push(s1.pop());
        }

        // Restore the original stack
        while (!s2.isEmpty()) { // Restore all elements
            s1.push(s2.pop());
        }

        // Return the second smallest value
        return min2;
    }
    
    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(20);
        stack.push(50);
        stack.push(-3);
        stack.push(5);
        stack.push(10);
        stack.push(45);
        stack.push(7);
        stack.push(13);


        int secondSmallest = findSecondSmallest(stack);
        System.out.println("Second Smallest Number: " + secondSmallest); // Output: 5

    }
}