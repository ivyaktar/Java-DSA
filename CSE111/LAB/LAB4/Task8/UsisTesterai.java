class Usis {
    Student[] advisees; // Array to store advisees
    int adv; // Counter for advisees

    public Usis() {
        this.advisees = new Student[5]; // Assuming a maximum of 100 advisees
        this.adv = 0;
        System.out.println("Usis is ready to use!");
    }

    public void login(Student name) {
        if (name.email == null || name.password == null) {
            System.out.println("Email and password need to be set.");
        } else {
            System.out.println("Login successful");
        }
    }

    public void advising(Student name) {
        if (name.email == null || name.password == null) {
            System.out.println("Please login to advise courses!");
        } else if (name.courses[0] == null) {
            System.out.println("You haven't selected any courses.");
        }
    }

    public void advising(Student name, String c1, String c2, String c3, String c4) {
        if (name.email == null || name.password == null) {
            System.out.println("Please login to advise courses!");
        } else {
            System.out.println("You need special approval to take more than 3 courses.");
        }
    }

    public void advising(Student rakib, String CSE110, String PHY111, String MAT110) {
        if (rakib.email == null || rakib.password == null) {
            System.out.println("Please login to advise courses!");
        } else {
            System.out.println("Advising successful!");
            rakib.courses[0] = CSE110;
            rakib.courses[1] = PHY111;
            rakib.courses[2] = MAT110;

            // Add student to advisees list
            this.advisees[this.adv] = rakib;
            this.adv++;
        }
    }

    public void allAdviseeInfo() {
        System.out.println("Total Advisee: " + this.adv);
        for (int i = 0; i < this.adv; i++) {
            Student s = this.advisees[i];
            System.out.println(s.name + "--" + s.id + "--" + s.dept);
            System.out.println("Advised Courses:");
            for (int j = 0; j < s.courses.length; j++) {
                if (s.courses[j] != null) {
                    System.out.println(s.courses[j]);
                }
            }
            System.out.println("==============");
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

    public Student(String name, int id, String dept) {
        this.name = name;
        this.id = id;
        this.dept = dept;
        this.email = null;
        this.password = null;
        this.courses = new String[3]; // Initialize courses array
        System.out.println("Student object is created");
    }
}

public class UsisTesterai {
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
        usisObj.advising(rakib, "CSE110", "PHY111", "MAT110");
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