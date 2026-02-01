public class Library {
    int capacity=3;
    String [] list;
    String bookname;
    int total;
    public void setBookCapacity(int capacity){
        this.capacity=capacity;
        this.list=new String[capacity];


    }
    public void addBook(String bookname){
        if (this.total>=this.capacity){
            System.out.printf("Exceeds maximum capacity. You can't add more than %d books \n",this.capacity);

            return;

        }
        this.bookname=bookname;
        this.list[this.total]=bookname;
        this.total++;
        System.out.printf("Book '%s' added to the library\n",this.bookname);
    }
    public void printDetail(){
        
        System.out.printf("Maximum Capacity: %d\n" + //
                        "Total Books: %d\n" + //
                        "Book list: \n",this.capacity,this.total);

        for (int i=0;i<this.total;i++){
            System.out.println(this.list[i]);
        }


    }
    
}
