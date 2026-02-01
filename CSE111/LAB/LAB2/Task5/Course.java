public class Course {
    public String coursename;
    public String coursecode;
    public int credit;
    public void updateDetails(String coursename,String coursecode, int credit ){
        this.coursename= coursename;
        this.coursecode=coursecode;
        this.credit=credit; //constructor e kisu pass kore na dile & default e kono variable e kisu na thakle "this." onno metohd e kora lagbe jekhane needed 

    }
    public void displayCourse(){
        System.out.println("Course Name: "+ this.coursename );
        System.out.println("Course Code: "+ this.coursecode );
        System.out.println("Course Credit: "+ this.credit);



    }

    
}
