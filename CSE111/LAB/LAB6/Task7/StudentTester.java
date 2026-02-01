package Task7;

public class StudentTester {
    public static void main(String[] args) {
      Student.printDetails();
      System.out.println("--------------------");
      Student mikasa = new Student("Mikasa", 3.75);
      mikasa.individualDetail();
      System.out.println("--------------------");
      Student.printDetails();
      System.out.println("--------------------");
      Student harry = new Student("Harry", 2.5, "Charms");
      harry.individualDetail();
      System.out.println("--------------------");
      Student.printDetails();
      System.out.println("--------------------");
      Student levi = new Student("Levi", 3.33);
      levi.individualDetail();
      System.out.println("--------------------");
      Student.printDetails();
    }
  }
  
  class Student {
    public String name;
    public String dept;
    public double cg;
    public int id;
    public static int total = 0;
    public static int cse = 0;
    public static int other = 0;
    private static int id2 = 1;

    public Student(String name, double cg) {
        this.name = name;
        this.cg = cg;
        this.dept = "CSE";
        this.id = id2++;
        total++;
        cse++;
    }

    public Student(String name, double cg, String dept) {
        this.name =name;
        this.cg =cg;
        this.dept =dept;
        this.id =id2++;
        total++;
        other++;
    }

    public static void printDetails() {
        System.out.println("Total Student(s): " +Student.total);
        System.out.println("CSE Student(s): " +Student.cse);
        System.out.println("Other Department Student(s): " + Student.other);
    }

    public void individualDetail() {
        System.out.println("ID: " +this.id);
        System.out.println("Name: " + this.name);
        System.out.println("CGPA: " + this.cg);
        System.out.println("Department: " + this.dept);
    }
}