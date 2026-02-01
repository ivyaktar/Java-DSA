package Task6;

public class CargoTester {
    public static void main(String[] args) {
      System.out.println("Cargo Capacity: "+ Cargo.capacity());
      System.out.println("1====================");
      Cargo a = new Cargo("Industrial Machinery", 4.5);
      a.details();
      System.out.println("2====================");
      a.load();
      System.out.println("3====================");
      Cargo b = new Cargo("Steel Ingot", 2.7);
      b.details();
      System.out.println("4====================");
      System.out.println("Cargo Capacity: "+ Cargo.capacity());
      System.out.println("5====================");
      b.load();
      System.out.println("Cargo Capacity: "+ Cargo.capacity());
      System.out.println("6====================");
      Cargo c = new Cargo("Tree Trunks", 3.6);
      c.load();
      System.out.println("7====================");
      c.details();
      b.details();
      System.out.println("8====================");
      Cargo d = new Cargo("Processed Goods", 1.8);
      d.load();
      System.out.println("Cargo Capacity: "+ Cargo.capacity());
      System.out.println("9====================");
      b.unload();
      System.out.println("Cargo Capacity: "+ Cargo.capacity());
      System.out.println("10====================");
      c.load();
      System.out.println("11====================");
      b.details();
      System.out.println("Cargo Capacity: "+ Cargo.capacity());
    }
  }

  class Cargo {
    public static double cap = 10.0;
    public static int id = 0;
    public String name;
    public double w;
    public boolean load = false;
    public int id2;

    public Cargo(String name, double w) {
        this.name = name;
        this.w = w;
        this.id2 = ++id;
    }

    public static double capacity() {
        return Cargo.cap;
    }

    public void details() {
        System.out.println("Cargo ID: " + this.id2 + ", Contents: " + this.name + 
                         ", Weight: " + this.w + ", Loaded: " + this.load);
    }

    public void load() {
        if (this.load) {
            return;
        }
        if (this.w <= Cargo.cap) {
            Cargo.cap -= this.w;  
            this.load = true;
            System.out.println("Cargo " + this.id2 + " loaded for transport.");
        } else {
            System.out.println("Cannot load cargo, exceeds weight capacity.");
        }
    }

    public void unload() {
        if (load) {
            Cargo.cap += this.w;  
            this.load = false;
            System.out.println("Cargo " + this.id2 + " unloaded.");
        }
    }
}
