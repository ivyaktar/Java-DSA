
public class PassengerTester{ 
    public static void main(String args[]){
      System.out.println("Total Passenger: "+ Passenger.no_of_passenger);
      System.out.println("Total Fare: "+ Passenger.total_fare + " TK");
      System.out.println("==========1==========");
      Passenger p1 = new Passenger("Lara", 5.6);
      p1.passengerDetails();
      System.out.println("==========2==========");
      Passenger p2 = new Passenger("Kevin", 10.0);
      p2.storeBaggageWeight(6.8);
      p2.passengerDetails();
      System.out.println("==========3==========");
      Passenger p3 = new Passenger("Robin", 2.3);
      p3.storeBaggageWeight(5.0);
      p3.passengerDetails();
      System.out.println("==========4==========");
      System.out.println("Total Passenger: "+ Passenger.no_of_passenger);
      System.out.println("Total Fare: "+ Passenger.total_fare + " TK");
    }
  }
  

  class Passenger {
    
    private String name;
    private double W;

    private double path;
    public static int no_of_passenger = 0;
    public static double total_fare = 0.0;

    public Passenger(String n, double d) {
        this.name = n;
        this.path = d;
        this.W = 0.0;
        no_of_passenger++;
        total_fare += (path * 20);
    }
    public void passengerDetails() {
      double fare = (this.path * 20) + (this.W * 10);
      System.out.println("Name: " + name);
      System.out.println("Fare: " + fare + " TK");
  }


    public void storeBaggageWeight(double weight) {
        this.W = weight;
        total_fare += (this.W * 10);
    }

}