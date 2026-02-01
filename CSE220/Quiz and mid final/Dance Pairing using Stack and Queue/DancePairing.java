// DNode class for Linked List-based DStack and Queue
class DNode {
    String data;
    DNode next;

    public DNode(String data) {
        this.data = data;
        this.next = null;
    }
}

// Linked List-based DStack
class DStack {
    private DNode top;

    public DStack() {
        this.top = null;
    }

    public void push(String data) {
        DNode newDNode = new DNode(data);
        newDNode.next = top;
        top = newDNode;
    }

    public String pop() {
        if (isEmpty()) return null;
        String data = top.data;
        top = top.next;
        return data;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        } else {
            return top.data;
        }
    }

    public boolean isEmpty() {
        return top == null;
    }
}

// Linked List-based Queue
class Queue {
    private DNode front, rear;

    public Queue() {
        this.front = this.rear = null;
    }

    public void enq(String data) {
        DNode newDNode = new DNode(data);
        if (rear == null) {
            front = rear = newDNode;
            return;
        }
        rear.next = newDNode;
        rear = newDNode;
    }

    public String deq() {
        if (isEmpty()) return null;
        String data = front.data;
        front = front.next;
        if (front == null) rear = null;
        return data;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        } else {
            return front.data;
        }
    }

    public boolean isEmpty() {
        return front == null;
    }
}

// Main class for Dance Pairing logic
public class DancePairing {

    public static void dancePair(DStack st, Queue femaleQueue) {
        DStack s1 = st; // Primary stack
        Queue fm = femaleQueue; // Female queue
        DStack s2 = new DStack(); // Temporary stack
    
        while (!s1.isEmpty()) {
            // Move the top dancer from s1 to s2
            s2.push(s1.pop());
    
            // If s1 is not empty, check the top dancers of s1 and s2
            if (!s1.isEmpty()) {
                String[] info1 = idGenderExtractor(s1.peek()); // Top of s1
                String[] info2 = idGenderExtractor(s2.peek()); // Top of s2
    
                // Case 1: One male and one female (from s1 and s2)
                if ((info1[0].equals("M") && info2[0].equals("F")) ||
                    (info1[0].equals("F") && info2[0].equals("M"))) {
                    System.out.println(info1[1] + " and " + info2[1] + " are paired together");
                    s1.pop(); // Remove the paired dancers
                    s2.pop();
                }
                // Case 2: Both dancers are female
                else if (info1[0].equals("F") && info2[0].equals("F")) {
                    fm.enq(s2.pop()); // Move one female to the female queue
                }
                // Case 3: Both dancers are male
                else if (info1[0].equals("M") && info2[0].equals("M")){
                    if ( fm.peek()=="F" && !fm.isEmpty()){
                        System.out.println(info1[2]+" dancing "+(idGenderExtractor(fm.deq()))[2]);
                        s1.pop();
                        } 
                    else{
                        s1.pop();

                    }
                }
                    
                else if(info1[0]=="M" ){
                        s1.pop();
                    }
                
            }
        }
            
    }

    // Helper function to extract gender and ID
    public static String[] idGenderExtractor(String s) {
        if (s != null) {
            return new String[]{s.substring(0, 1), s.substring(2)};
        }
        return new String[]{"", ""};
    }

    public static void main(String[] args) {
        DStack st = new DStack();
        Queue femaleQueue = new Queue();

        st.push("F_18");
        st.push("F_9");
        st.push("M_7");
        st.push("M_1");
        st.push("M_19");
        st.push("M_3");
        st.push("F_5");
        st.push("F_4");
        st.push("F_20");
        st.push("M_10");

        System.out.println("Pairing dancers:");
        dancePair(st, femaleQueue);
    }
}