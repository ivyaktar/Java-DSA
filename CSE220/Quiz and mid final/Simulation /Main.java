public class Main {
    public static void main(String[] args) {
        // Create a queue with capacity 4
        Queue queue = new Queue(4);

        // Test array
        int[] arr = {10, 20, 31, 40, 53};

        // Call the test function
        test(arr, queue);
    }

    // Test function
    public static void test(int[] arr, Queue queue) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                queue.enqueue(arr[i]); // Enqueue even numbers
            } else {
                queue.dequeue(); // Dequeue for odd numbers
            }

            // Print the state of the circular queue, front, and back after each iteration
            System.out.println("Circular Array: " + java.util.Arrays.toString(queue.circArr));
            System.out.println("Front: " + queue.front);
            System.out.println("Back: " + queue.back);
            System.out.println();
        }
    }
}

// Queue class
class Queue {
    int[] circArr; // Circular array to store queue elements
    int front;     // Front index
    int back;      // Back index
    int capacity;  // Capacity of the queue

    // Constructor
    public Queue(int capacity) {
        this.capacity = capacity;
        this.circArr = new int[capacity];
        this.front = capacity - 1;
        this.back = capacity - 1;

        // Initialize the array with -1 (to represent empty slots)
        for (int i = 0; i < capacity; i++) {
            circArr[i] = -1;
        }
    }

    // Enqueue method
    public void enqueue(int elem) {
        if ((back + 1) % capacity == front) {
            System.out.println("Queue is full. Cannot enqueue.");
            return;
        }
        back = (back + 1) % capacity; // Move back index
        circArr[back] = elem;         // Add element to the back
    }

    // Dequeue method
    public void dequeue() {
        if (front == back) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return;
        }
        front = (front + 1) % capacity; // Move front index
        circArr[front] = -1;            // Mark the slot as empty
    }
}