class Node {
    char elem;
    Node next;

    public Node(char elem, Node next) {
        this.elem = elem;
        this.next = next;
    }
}

public class Spring2024_Q2_hash {
    public static int hash (Node head, String st){
        Node current=head;
        int sum=0;
        while(current!=null){
            boolean found=false;

         for (int j=st.length()-1;j>=0;j--){
            if (current.elem==(st.charAt(j))){
                sum+=j;
                found =true;
                break;


            }

         }
         if (!found){
         sum+=-1;}

         current=current.next;

         }
        
        return sum%10;

    }


    public static void main(String[] args) {
        // Sample linked list: D → A → T → A
        Node listHead = new Node('D', new Node('A', new Node('T', new Node('A', null))));

        // Sample string
        String st = "SADA";

        // Call the hash function
        int result = hash(listHead, st);

        // Print the result
        System.out.println(result);
    }
}

