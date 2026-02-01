public class Reader {
    int capacity;
    int count;
    String[] bookname;
    String name;


    public String createReader(String name,int capacity){
        this.capacity=capacity;
        this.name=name;
        this.bookname=new String[capacity];

        return "A new reader is created!";
    }
    public void readerInfo(){

        System.out.printf("Name: %s\n" + //
                        "Capacity: %d\n", this.name,this.capacity);

        System.out.println("Books: ");
        if (this.count==0){
            System.out.println("No books added yet");
        }
        else{ 
            int i=0;
            while(i<this.bookname.length){
                System.out.println("Book " + (i + 1) + ": " + this.bookname[i]);
                i++;
            }


        }
    }
    public void addBook(String book){

        if(this. count>=this.capacity){
            System.out.println("No more capacity");
            return;
        }
            
        this.bookname[this.count]=book;
        
        this.count++;


    }
}
