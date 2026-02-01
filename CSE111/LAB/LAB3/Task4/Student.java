public class Student {
    String name="Not Set";
    String dept="CSE";
    double cg;
    int credit=9;
    String schol=" Not Set";

    public void showDetails(){
        System.out.printf("Name: %s\n" + //
                        "Department: %s\n" + //
                        "CGPA: %.1f\n" + //
                        "Credits: %d\n" + //
                        "Scholarship Status: %s\n", this.name,this.dept,this.cg,this.credit,this.schol);                 

        }
    
    public void updateDetails(String name, double cg, int credit){
        this.name=name;
        this.cg=cg;
        this.credit=credit;

    }
    public void updateDetails(String name, double cg){
        this.name=name;
        this.cg=cg;
    }

    public void updateDetails(String name, double cg, int credit, String dept) {
        this.name = name;
        this.cg = cg;
        this.credit = credit;
        this.dept = dept;

    }


    public void checkScholarshipEligibility(){
        if (this.credit >=10 && this.cg>=3.5){
            if (this.cg<3.7){
                this.schol="Need based scholarship";
                System.out.println(this.name+" is eligible for Need-based scholarship");
            }
            else if (this.cg>=3.7){
                this.schol="Merit based scholarship";

                System.out.println(this.name+" is eligible for Merit based scholarship");

            }
        }
        else{
            this.schol="No scholarship";

            System.out.println(this.name+" is not eligible for scholarship");

        }
    }
}
