package Task6;

class Employee {
    public String name;
    private double baseSalary;
    private int hoursWorked;



    public Employee(String name, double baseSalary, int hoursWorked){
        this.name = name;
        this.baseSalary = baseSalary;
        this.hoursWorked = hoursWorked;
    }
    public double getBaseSalary() {
        return baseSalary;
    }
    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    public int getHoursWorked() {
        return hoursWorked;
    }
    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Base Salary: $" + baseSalary);
        System.out.println("Work Hours: " + hoursWorked);
    }
}
public class EmployeeTester {
 public static void main(String[] args) {
  Manager neymar = new Manager("Neymar",1000, 45, 10);
  Developer messi = new Developer("Messi", 1000, 50, "Java");
  Developer chiesa = new Developer("Chiesa", 1000, 50, "Javascript");
  neymar.calculateSalary();
  System.out.println("1.==========");
  neymar.displayInfo();
  System.out.println("2.==========");
  neymar.requestIncrement(100);
  System.out.println("3.==========");
  neymar.setHoursWorked(85);
  neymar.requestIncrement(100);
  System.out.println("4.==========");
  neymar.calculateSalary();
  System.out.println("5.==========");
  neymar.displayInfo();
  System.out.println("6.==========");
  messi.calculateSalary();
  System.out.println("7.==========");
  messi.displayInfo();
  System.out.println("8.==========");
  chiesa.calculateSalary();
  System.out.println("9.==========");
  chiesa.displayInfo();
 }
}


class Manager extends Employee {
    private double lasts;
    private double percent;


    public Manager(String name, double baseSalary, int hoursWorked, double p) {
        super(name, baseSalary, hoursWorked);
        this.lasts = baseSalary;
        this.percent = p;

 }

    public void calculateSalary() {
        if (getHoursWorked() > 40) {
            this.lasts = (getBaseSalary() * this.percent / 100)+getBaseSalary()  ;
        } else {
            this.lasts = getBaseSalary();
        }
    }

    

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Bonus: " + this.percent + " %");
        System.out.println("Final Salary: $" + this.lasts);
    }
    public void requestIncrement(double inc) {
        if (getHoursWorked() > 100) {
            setBaseSalary(getBaseSalary() + inc);
            System.out.println("$" + inc + " Increment approved.");
        }
        
        
        else if (getHoursWorked() > 80) {
            setBaseSalary(getBaseSalary() + (inc / 2));
            System.out.println("$" + (inc / 2) + " Increment approved.");
        }
         else {
            System.out.println("Increment denied.");
        }
    }
}

class Developer extends Employee {
    private String lingo;
    private double lasts;

    public Developer(String name, double b, int hr, String lingo) {
        super(name, b, hr);
        this.lasts = b;
        this.lingo = lingo;

    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Language: " + lingo);
        System.out.println("Final Salary: $" + lasts);
    }

    public void calculateSalary() {
        if (!lingo.equals("Java")) {
            this.lasts = getBaseSalary();

        } else {
            this.lasts = getBaseSalary() + 700;
        }
    }

   
}