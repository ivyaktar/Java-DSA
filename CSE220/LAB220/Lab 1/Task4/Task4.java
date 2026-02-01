// Task03: Assemble Conga Line
public class Task4 {

    public static Boolean assembleCongaLine(Node head){
        
        Node current=head;
        boolean flag=true;
        while(current.next!=null){
            flag=false;
            if (current.val>current.next.val){
                return false;

            }
            else{
                flag=true;
                current=current.next;
                
            }
        }
        return true;
    }
    static class LinkedList{
        public static Node createList(Integer [] arr){
            if (arr.length==0){
                return null;
            }
            Node head= new Node(arr[0]);
            Node tail=head;
            for(int i=1;i<arr.length;i++){
                tail.next= new Node(arr[i]);
                tail=tail.next;

            }
            return head;
        }

        public static void printLL(Node head){
            Node temp=head;

            while (temp!=null){
                System.out.print(temp.val+"-->");
                temp=temp.next;
            }
            System.out.println();


        }
    }
    static class Node{
        Integer val;
        Node next;
        public Node(Integer val){
            this.val=val;
            this.next=null;
        }

    }

    //NOTE: if you find any issue with the driver code please inform AIB
    //DO NOT TOUCH THE DRIVER CODE BELOW
    public static void main(String[] args){

        System.out.println("==============Test Case 1=============");
        Node congaLine = LinkedList.createList(new Integer[]{10,15,34,41,56,72});
        System.out.print("Original Conga Line: ");
        LinkedList.printLL(congaLine);
        System.out.println("Expected output: true");
        System.out.println( "Your output: "+assembleCongaLine(congaLine) ); //This should print True
        System.out.println();
        System.out.println("==============Test Case 2=============");
        congaLine = LinkedList.createList(new Integer[]{10,15,44,41,56,72});
        System.out.print("Original Conga Line: ");
        LinkedList.printLL(congaLine);
        System.out.println("Expected output: false");
        System.out.println( "Your output: "+assembleCongaLine(congaLine) ); //This should print False
        System.out.println();
    }
}
