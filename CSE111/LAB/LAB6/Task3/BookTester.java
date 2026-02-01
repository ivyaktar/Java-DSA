public class BookTester {
    public static void main(String[] args) {
       System.out.println("Total Books Sold: " + Book.total_books_sold);
       System.out.println("Total Revenue: "+Book.total_revenue + " TK");
       System.out.println("==========1==========");
   
       Book b1 = new Book("Java Programming", 10); // 10% discount
       b1.bookDetails();
   
       System.out.println("==========2==========");
   
       Book b2 = new Book("Python Programming", 15); // 15% discount
       b2.bookDetails();
   
       System.out.println("==========3==========");
       
       Book b3 = new Book("Data Structures", 5); // 5% discount
       b3.bookDetails();
   
       System.out.println("==========4==========");
       System.out.println("Total Books Sold: " + Book.total_books_sold);
       System.out.println("Total Revenue: "+Book.total_revenue + " TK");
       }
   }
   class Book {
    
    private String title;
    private double pricenet;
    private int discount;

    public static int total_books_sold = 0;
    public static double total_revenue = 0.0;
    
    public Book(String n, int d) {
        this.title = n;
        this.discount = d;
        this.pricenet = 150 * (100 - discount) / 100.0;
        total_books_sold++;
        total_revenue += this.pricenet;
    }
    
    public void bookDetails() {
        System.out.println("Title: " + title);
        System.out.println("Price after Discount: " + pricenet + " TK");
    }
}