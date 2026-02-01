public class Shelf {
    int capacity;
    int count;
    

    public void addBooks(int num) {
        if (this.capacity==0){
            System.out.println("Zero capacity. Cannot add books.");
            return;
        }
        
        else if (this.count+num>this.capacity){
            System.out.println("Exceeds capacity");

        }
        else {
            this.count+=num;

            System.out.println(num + " books added to shelf");

        }
    }


    public void showDetails(){
        System.out.println("Shelf capacity: " + this.capacity);
        System.out.println("Number of books: " + this.count);
    }
}
