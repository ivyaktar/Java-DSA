public class Task5 {
    public static int sumDist(Node head, Integer[] distArr) {
        int sum=0;
      
        for (int i=0;i<distArr.length;i++){
            Node current=head;
            if (distArr[i] < 0) {
                continue; 
            }

            for (int j=0;j<distArr[i];j++){
                if (current!=null){
                   
                current=current.next;
                }
                else{break;}
                
                    
            }
            if (current!=null){
            sum+=current.elem;}
        }
        return sum;
        

        

    }
    static class LinkedList{
        public static Node createList(Integer [] arrli){
            if (arrli.length==0){
                return null;
            }
            Node head= new Node(arrli[0]);
            Node current=head;
            for (int i=1;i<arrli.length;i++){
                current.next=new Node(arrli[i]);
                current=current.next;
            }
            return head;

        }
        public static void printLL(Node head){
            Node current=head;
            while(current!=null){
                System.out.print(current.elem+"-->");
                current=current.next;


            }
            System.out.println();



       
        }
    }
    static class Node{
        Integer elem;
        Node next;
        public Node (Integer elem){
            this.elem=elem;
            this.next=null;
        }

    }
    static class Arr {
        public static void print(Integer[] arr) {
            System.out.print("[ ");
            for (int i = 0; i < arr.length; i++){
                System.out.print(arr[i]+" ");
                
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        System.out.println("=========Test Case 1=============");
        Node head1 = LinkedList.createList(new Integer[]{10, 16, -5, 9, 3, 4});
        Integer[] dist = new Integer[] {2, 0, 5, 2, 8};
	System.out.print("Given LinkedList: ");
	LinkedList.printLL(head1);
	System.out.print("Distance Array: ");
	Arr.print(dist);
        System.out.println("\nExpected Output: 4");
	int returnedValue = Task5.sumDist(head1, dist);
	System.out.println("Your Output: "+returnedValue); // This should print: Sum of Nodes: 4
    }
}
