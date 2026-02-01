class Usis {
  Student[] adv;
  int counter;

  public Usis() {
      this.adv = new Student[10];
      this.counter = 0;
      System.out.println("Usis is ready to use!");
  }

  

  public void advising(Student n) {
      if (n.email == null || n.password == null) {
          System.out.println("Please login to advise courses!");
      } else {
          System.out.println("You haven't selected any courses.");
      }
  }
  public void login(Student name) {
    if (name.email == null || name.password == null) {
        System.out.println("Email and password need to be set.");
    } else {
        System.out.println("Login successful");
    }
}

  public void advising(Student name, String c1, String c2, String c3, String c4) {
      System.out.println("You need special approval to take more than 3 courses.");
  }

  public void advising(Student rakib, String CSE110, String PHY111, String MAT110) {
      if (rakib.email == null || rakib.password == null) {
          System.out.println("Please login to advise courses!");
      } else {
          System.out.println("Advising successful!");
          rakib.courses[0] = CSE110;
          rakib.courses[1] = PHY111;
          rakib.courses[2] = MAT110;

          this.adv[this.counter] = rakib;
          this.counter++;
      }
  }

  public void allAdviseeInfo() {
      System.out.println("Total Advisee: " + this.counter);
      for (int i = 0; i < counter; i++) {
          Student s = adv[i];
          System.out.println("Name: " + s.name + " ID: " + s.id);
          System.out.println("Department: " + s.dept);
          System.out.print("Advised Courses: \n");
          for (int j = 0; j < s.courses.length; j++) {
              if (s.courses[j] != null) {
                  System.out.print(s.courses[j] + " ");
              }
          }
          System.out.println("\n==============");
      }
  }
}

class Student {
  String name;
  String dept;
  String[] courses;
  int id;
  String email;
  String password;
  Student[] advisees;
  int adviseeCount;

  public Student(String name, int id, String dept) {
      this.name = name;
      this.id = id;
      this.dept = dept;
      this.email = null;
      this.password = null;
      this.courses = new String[3];
      System.out.println("Student object is created");
  }
}
public class UsisTester {
  public static void main(String[] args) {
    Student rakib = new Student("Rakib", 12301455, "CSE");
    Student roy = new Student("Roy", 12501345, "CS");
    System.out.println("1*************");
    Usis usisObj = new Usis();
    System.out.println("2*************");
    usisObj.login(rakib);
    System.out.println("3*************");
    usisObj.advising(rakib);
    System.out.println("4*************");
    rakib.email = "rakib@hotmail.com";
    rakib.password = "1234";
    System.out.println("5*************");
    usisObj.login(rakib);
    System.out.println("6*************");
    usisObj.advising(rakib);
    System.out.println("7*************");
    usisObj.advising(rakib, "CSE110", "PHY111", "MAT110", "CSE260");
    System.out.println("8*************");
    usisObj.advising(rakib, "CSE110", "PHY111","MAT110");
    System.out.println("9*************");
    usisObj.allAdviseeInfo();
    System.out.println("10*************");
    roy.email = "roy@hotmail.com";
    roy.password = "abcd";
    usisObj.login(roy);
    System.out.println("11*************");
    usisObj.advising(roy, "CSE110", "ENG101", "PHY112");
    System.out.println("12*************");
    usisObj.allAdviseeInfo();
  }
}
