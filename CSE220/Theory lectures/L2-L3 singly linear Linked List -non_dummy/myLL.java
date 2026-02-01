public class Node{
    int value;
    Node next;
    public char[] elem;
    public Node(String b1){
        this.value=b1;
        this.next=null;

    }
   
    //printing the linkedlist
    public void printLL(Node head){
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.value+"--->");
            temp=temp.next;
        }

    // Creating a linked list from an array

    public void createList(int [] arr){
        if (arr.length==0){
            return null;
        }
        


        }
    

}







    public static void main(String [] args){
        LinkedList list = new LinkedList();





        public Node reverseInPlace(Node head) {
            Node prev=null;
            Node current=head;
            while(current!=null){
                Node nextN=current.next;
                current.next=prev;
                prev=current;
                current=nextN;
            }
            return prev;
        }























        // does npt need it.

        Node n1= new Node(10);
        Node n2= new Node(20);
        Node n3= new Node (30);
        Node n4= new Node (40);

        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        n4.next=null;

        Node head=n1;
        

    }
    
}