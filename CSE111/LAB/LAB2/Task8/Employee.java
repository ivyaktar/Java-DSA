public class Employee {
    public String name;
    public double salary;
    public String des;
    //public double tax;
    //public String promo;

    public void newEmployee(String name){
        this.name=name;
        this.salary=30000.0;
        this.des="junior";

    }
    public void displayInfo(){
        System.out.println("Employee Name: "+this.name+" \nEmployee Salary: "+ this.salary+ " Tk\nEmployee Designation: "+ this.des+"\n");

    }
    public void calculateTax(){
        if (this.salary>50000){
            double tax=(this.salary)* 0.30;
            System.out.println(this.name+" Tax Amount: "+ tax );

        }
        else if (this.salary>30000){
            double tax=this.salary*0.10;
            System.out.println(this.name+" Tax Amount: "+ tax );

        }
        else {
            System.out.println("No need to pay tax " );

        }
    }
    public void promoteEmployee(String promo){
        this.des=promo;
        if (promo.equals("senior")){
            this.salary+=25000;
        }
        else if (promo.equals("lead")){
            this.salary+=50000;
        }
        else if (promo.equals("manager")){
            this.salary+=75000;
        }
        System.out.println("Harry Potter has been promoted to "+this.des+"\nNew Salary: "+ this.salary+" Tk\n");
    }
}
