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
        if (isEmpty()){
            return null;
        }
        else{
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
        if (isEmpty()){
            return null;
        }
        else{
            return front.data;
        }
    }

    public boolean isEmpty() {
        return front == null;
    }
}

// Main class for Dance Pairing logic
public class mmDancePairing {
    
    public static void dancePair(DStack st, Queue femaleQueue) {


        DStack s1=st;
        Queue fm=femaleQueue;
        DStack s2=new DStack();
        while(!s1.isEmpty()){
            
            s2.push(s1.pop());
            String [] info1=idGenderExtractor(s1.peek());

            String [] info2=idGenderExtractor(s2.peek());
            if(info1[0]=="F" && info2[0]=="F"){
                fm.enq(s2.pop());
            }
            else if (info1[0].equals("M") && info2[0].equals("M")
                && fm.peek()=="F"){
                System.out.println(info1[2]+" dancing "+info2[2]);
                s1.pop();
                fm.deq();
            }
            else if((info1[0]!=(info2[0]))){
                System.out.println(info1[2]+" dancing "+info2[2]);
                s2.pop();
                s1.pop();
            }
           
            else if(info1[0]=="M" ){
                s1.pop();
            }


        }
        while (!s2.isEmpty()) {
            String[] info = idGenderExtractor(s2.peek());
            if (info[0].equals("F")) {
                fm.enq(s2.pop()); // Move remaining females to the female queue
            } else {
                // Try to pair the male with a spare female from the queue
                if (!fm.isEmpty()) {
                    String spareFemale = fm.deq();
                    System.out.println(info[1] + " dancing with " + spareFemale.split("_")[1]);
                }
                s2.pop(); // Discard the male (no spare female available)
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
