package Task5;

public class Tester{
    public static void main(String args[]){
      Borrower.bookStatus();
      System.out.println("*********1*********");
      Borrower b1 = new Borrower("Nabila");
      b1.borrowBook("Pather Panchali");
      b1.borrowBook("Anandmath");
      b1.borrowerDetails();
      System.out.println("*********2*********");
      Borrower b2 = new Borrower("Sadia");
      b2.borrowBook("Anandmath");
      b2.borrowBook("Durgesh Nandini");
      b2.borrowBook("Pather Panchali");
      b2.borrowerDetails();
      System.out.println("*********3*********");
    System.out.println(Borrower.remainingBooks("Anandmath")+" copies of Anandmath is remaining.");
      System.out.println("*********4*********");
      Borrower b3 = new Borrower("Anika");
      b3.borrowBook("Anandmath");
      Borrower.bookStatus();
      System.out.println("*********5*********");
      Borrower b4 = new Borrower("Oishi");
      b4.borrowBook("Anandmath");
      b4.borrowBook("Durgesh Nandini");
      b4.borrowerDetails();
    }
  }  
  
class Borrower {
    public static int book_count[] = {3, 3, 3};
    public static String book_name[] = {"Pather Panchali", "Durgesh Nandini", "Anandmath"};
    
    private String name;
    private int c;
    private String[] books;

    
    public Borrower(String name) {
        this.name = name;
        this.books = new String[3];
        this.c = 0;
    }
    
    public static void bookStatus() {
        System.out.println("Available Books: ");
        for (int i = 0; i < Borrower.book_name.length; i++) {
            System.out.println(Borrower.book_name[i] + ": " + Borrower.book_count[i]);
        }
    }
    
    public static int remainingBooks(String b) {
        for (int i = 0; i < Borrower.book_name.length; i++) {
            if (Borrower.book_name[i].equals(b)) {
                return Borrower.book_count[i];
            }
        }
        return 0;
    }
    public void borrowerDetails() {
        System.out.println("Name: " + this.name);
        System.out.println("Books Borrowed: ");
        for (int i = 0; i < c; i++) {
            System.out.println(this.books[i]);
        }
    }
    
    public void borrowBook(String b) {
        for (int i = 0; i < Borrower.book_name.length; i++) {
            if (Borrower.book_name[i].equals(b)) {
                if (book_count[i] > 0) {
                    if (c < 3) {
                      this.books[c] = b;
                      c++;
                      Borrower.book_count[i]--;
                    } else {
                        System.out.println("Cannot borrow more than 3 books.");
                    }
                    return;
                } else {
                    System.out.println("This book is not available.");
                    return;
                }
            }
        }
    }
    
    
}
  
