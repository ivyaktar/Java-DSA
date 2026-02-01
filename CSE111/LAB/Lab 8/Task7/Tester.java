 class MovieTicket {
    public static String [] seatTypes = {"Regular", "Premium", "IMAX 3D"};
    public static double [] seatPrices = {300.0, 450.0, 600.0};
    public static int nightShowCharge = 15;    
    private String movie;
    public String showtime;
    public String date;
    private double price;
    public String seat;

    public MovieTicket(String movie, String date, String showtime, double price) {
        this.movie = movie;
        this.showtime = showtime;
        this.date = date;
        this.price = price;
        this.seat = "Not Selected";
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public String getMovie() {
        return movie;
    }

    public String toString() {
        return "Movie: " + movie + "\nShowtime: " + showtime + "\nDate: " + date;
    }
}

//Driver Code
public class Tester {
 public static void main(String[] args) {
   CinemexTicket ticket1 = new CinemexTicket("Deadpool and Wolverine", "18:30", "Action-Comedy", "July 24, 2024");
   System.out.println("Total movie ticket(s): " + CinemexTicket.getTotalTickets());
   System.out.println("1============================");
   ticket1.calculateTicketPrice();
   System.out.println("2============================");
   System.out.println(ticket1);
   System.out.println("3============================");
   System.out.println(ticket1.confirmPayment());
   System.out.println("4============================");
   System.out.println(ticket1);
   System.out.println("5============================");
   CinemexTicket ticket2 = new CinemexTicket("Twisters", "10:00", "Sci-Fi", "August 10, 2024", "Premium");
  System.out.println("Total movie ticket(s): " + CinemexTicket.getTotalTickets());
  System.out.println("6============================");
  ticket2.calculateTicketPrice();
  System.out.println("7============================");        
  System.out.println(ticket2.confirmPayment());
  System.out.println("8============================");
  System.out.println(ticket2);
  System.out.println("9============================");
  System.out.println(ticket2.confirmPayment());
 }

 
 }
 class CinemexTicket extends MovieTicket{
    private static int count;
    public String genre;
    public String type;
    public double calprice;
    public String id;
    public String status;

    public CinemexTicket(String movie, String showtime, String genre, String date){
        super(movie,date,showtime,0.0);
        count++;
        this.genre=genre;
        this.type="Regular";
        
        this.id=movie+"-"+this.type.charAt(0)+"-"+count;
        this.status="Not Paid";
        
        
    }
    public void calculateTicketPrice(){
        for (int i=0;i<seatTypes.length;i++){
            if (this.type.equals(seatTypes[i])){
                this.calprice=getPrice()+seatPrices[i];
            }
            
        }
        String time=""+showtime.charAt(0)+showtime.charAt(0);
        int t= Integer.parseInt(time);
        if (t>=18){
            this.calprice+=MovieTicket.nightShowCharge/ 100;
        }
        
        System.out.println("Ticket price is calculated successfully");
        
    }
    public CinemexTicket(String movie, String showtime, String genre, String date, String type){
        this(movie,showtime,genre,date);
        this.type=type;
    }
    public String confirmPayment() {
        if (status=="paid") {
            return "Ticket price is already paid!";
        } else {
            status="paid";
            return "Payment Successful.";
        }
    }

    public String toString() {
        return "Ticket ID: " + id + "\n" +
               super.toString() + "\n" +
               "Genre: " + genre + "\n" +
               "Seat Type: " + type + "\n" +
               "Price(tk): " + calprice + "\n" +
               "Status: " + this.status;
    }
    public static int getTotalTickets() {
        return count;
    }
    
 }