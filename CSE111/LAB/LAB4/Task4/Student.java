public class Student {
    public int id;
    public int cap;
    public boolean can = false;
    public String[] course;
    public double cg;
    public int c = 0;

    public Student(int id) {
        this.id = id;
        System.out.println("A student with ID " + id + " has been created.");
    }

    public Student(int id, double cg) {
        this.id = id;
        this.cg = cg;
        this.can = true;
        if (cg < 3) {
            this.cap = 3;
        } else {
            this.cap = 4;
        }
        this.course = new String[cap];
        System.out.println("A student with ID " + id + " and cgpa " + cg + " has been created.");
    }

    public void addCourse(String cname) {
        if (!can) {
            System.out.println("Failed to add " + cname);
            System.out.println("Set CG first");
            return;
        }
        if (c >= cap) {
            System.out.println("Failed to add " + cname);
            System.out.println("CG is low. Can't add more than " + cap + " courses.");
            return;
        }
        course[c] = cname;
        c++;
    }

   
    public void storeID(int id) {
        this.id = id;
    }

    public void storeCG(double cg) {
        this.cg = cg;
        can = true;
        if (cg < 3) {
            cap = 3;
        } else {
            cap = 4;
        }
        course = new String[cap];
    }

   

    public void showAdvisee() {
        System.out.println("Student ID: " + id + ", CGPA: " + cg);
        if (!can || c == 0) {
            System.out.println("No courses added.");
        } else {
            System.out.println("Added courses are:");
            for (int i = 0; i < c; i++) {
                System.out.print(course[i] + " ");
            }
            System.out.println();
        }
    }
    public void addCourse(String[] courses) {
        if (!can) {
            System.out.println("Failed to add courses");
            System.out.println("Set CG first");
            return;
        }
        for (int i = 0; i < courses.length; i++) {
            if (c >= cap) {
                System.out.println("Failed to add " + courses[i]);
                System.out.println("Maximum " + cap + " courses allowed.");
                break;
            }
            course[c] = courses[i];

            c++;
        }
    }

    public void removeAllCourse() {
        can = false;
        c = 0;
    }
}