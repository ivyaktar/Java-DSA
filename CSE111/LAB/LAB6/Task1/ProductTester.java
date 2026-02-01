public class ProductTester{
    public static void main(String[] args) {
      System.out.println("< —--—----1—-------->");
      Product product1 = new Product();
      product1.displayInfo();
      System.out.println("< —--—----2—-------->");
      Product product2 = new Product("Laptop", 1200.00);
      product2.setQuantity(10);
      product2.displayInfo(true); 
      System.out.println("< —--—----3—-------->");
      System.out.println("Retrieved Price: $" + product2.getPrice());
      System.out.println("Retrieved Quantity: " + product2.getQuantity());
     }
  }
  
  class Product{
    private String name;
    private double price=0.0;
    private boolean f=false;
    private int quan;

    public Product(){
      this.name="Unknown";
      this.price=0;
    }

    public Product(String name, double price){
      this.name=name;
      this.price=price;
    }
    
    public void displayInfo(){
      System.out.println("Product Name: " + name);
      System.out.println("Price: $" + price);
    }
    
    
    
    public void setQuantity(int q){
      this.quan=q;
      this.f=true;
    }
    public void displayInfo(boolean f){
      this.f = f;
      System.out.println("Product Name: " + name);
      System.out.println("Price: $" + price);
      if(this.f) {
          System.out.println("Quantity: " + quan);
      }
    }
    public double getPrice() {
        return price;
    }
    
    public int getQuantity() {
        return quan;
    }
}