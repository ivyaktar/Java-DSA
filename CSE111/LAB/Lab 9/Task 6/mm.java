class Vehicle {
    private String brand;
    private int year, wheels;

    public Vehicle(String b, int y) {
        this.brand = b;
        this.year = y;
    }

    public String getBrand() {
        return this.brand;
    }

    public int getYear() {
        return this.year;
    }

    public void setWheels(int w) {
        this.wheels = w;
    }

    public int getWheels() {
        return this.wheels;
    }

    public String toString() {
        return "Brand: " + this.brand + ", Year: " + this.year + ", Wheels: " + this.wheels;
    }
}

class Car extends Vehicle {
    private String m;
    private boolean ai;

    private int drs;

    public Car(String brand, String m, int yr, int doors, int whl, boolean ai) {
        super(brand, yr);
        this.m = m;
        this.drs = doors;
        this.ai = ai;
        setWheels(whl);
    }
    public boolean isCar() {
        return true;
    }
    
    public boolean isBike() {
        return false;
    }

    public void startAutoPilot() {
        if (!ai) {
            System.out.println(getBrand() + ":" + m + " has NO AutoPilot");

        } else {
            System.out.println(getBrand() + ":" +m+ " AutoPilot Started");

        }
    }

    @Override
    public String toString() {
        return "Car " + super.toString() + ", Model: " + model + ", Doors: " + drs + ", AI: " + ai;
    }
}

class Bike extends Vehicle {
    private String model;
    private boolean side;

    public Bike(String b, String m, int yr, int whl, boolean side) {
        super(b, yr);
        this.model = m;
        this.side = side;
        setWheels(whl);
    }
    public boolean isCar() {
        return false;
    }
    
    public boolean isBike() {
        return true;
    }
    @Override
    public String toString() {
        return "Bike " + super.toString() + ", Model: " + model + ", SideCar: " + side;
    }
    public void doAWheelie() {
        if (!side) {
            System.out.println(getBrand() + ":" + model + " is doing Wheelie!!");

        } else {
            System.out.println("Wheelie Failed. " + getBrand() + ":" + model + " has SideCar");

        }
    }


}

class Garage {
    public Car[] carlist;
    public Bike[] bikelist;
    private int carc = 0;
    private int bikec = 0;

    public Garage(int ccap, int bcap) {
        System.out.println("Welcome to the Garage!");
        System.out.println("Car Capacity: " + ccap);
        System.out.println("Bike Capacity: " + bcap);
        this.carlist = new Car[ccap];
        this.bikelist = new Bike[bcap];
    }

    public void addVehicle(Vehicle vehicle) {
        
        if (vehicle.isBike()) {
            if (bikec < bikelist.length) {
                bikelist[bikec++] = (Bike) vehicle;
                System.out.println("A " + vehicle.getBrand() + " BIKE has been added to the Garage");
            } else {
                System.out.println("Can't add more bikes! Capacity: " + bikelist.length);
            }
        }
        
        else if (vehicle.isCar() ) {
            if (carc < carlist.length) {
                carlist[carc++] = (Car) vehicle;
                System.out.println("A " + vehicle.getBrand() + " CAR has been added to the Garage");
            } else {
                System.out.println("Can't add more Cars! Capacity: " + carlist.length);
            }
        } 
    }
}