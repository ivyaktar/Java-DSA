// Task04: Word Decoder

public class Task2 {

    public static Node wordDecoder( Node head ){
        
        
        int count=0;
        Node tail=head;
        if (tail==null){
            return null;}


        while(tail!=null){
            tail=tail.next;
            count++;
        }
        int idx=13%count;
        Node newhead=new Node(null);
        tail=head;
        Node current=new Node(null);/* newNode will be the head of the new list that
         we create by selecting nodes at the calculated interval.
        current will be used to keep track of the last node in the new list as we build it. explaination
        https://chat.deepseek.com/a/chat/s/1848dcf5-ffeb-48d7-977d-056ba1b577a6*/


        for(int i=0;i<count;i++){
           
            if (i % idx==0 && i!=0) { 
                if (newhead.elem == null) {
                newhead = new Node(tail.elem);
                current=newhead;
                }
                else{
                current.next=new Node(tail.elem);
                current= current.next;
            }
            }
        tail=tail.next;

        }  

        Node revhead=new Node(newhead.elem);

        Node temp=newhead.next;

        while(temp!=null){
            Node NN= new Node (temp.elem);
            NN.next=revhead;
            revhead=NN;
            temp=temp.next;
            
        }
        Node dh=new Node(null);
        dh.next = revhead;
        return dh;

    
        
    }

    //NOTE: if you find any issue with the driver code please inform AIB
    //DO NOT TOUCH THE DRIVER CODE BELOW
    public static void main(String[] args){
        System.out.println("==============Test Case 1=============");
        Node head = LinkedList.createList(new Character[]{'B', 'M', 'D', 'T', 'N', 'O', 'A', 'P', 'S', 'C'});
        System.out.print("Encoded Word: ");
        LinkedList.printLL(head);
        System.out.println("\nExpected output: null -> C -> A -> T");
        Node result = wordDecoder(head);
        System.out.println( "Your output: ");
        LinkedList.printLL(result); //This should print null -> C -> A -> T
        System.out.println();
        System.out.println("==============Test Case 2=============");
        head = LinkedList.createList(new Character[]{'Z', 'O', 'T', 'N', 'X'});
        System.out.print("Encoded Word: ");
        LinkedList.printLL(head);
        System.out.println("\nExpected output: null -> N");
        result = wordDecoder(head);
        System.out.println( "Your output: ");
        LinkedList.printLL(result); //This should print null -> N
        System.out.println();
    }
}
