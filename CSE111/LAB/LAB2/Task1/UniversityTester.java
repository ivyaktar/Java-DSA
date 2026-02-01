public class UniversityTester{
    public static void main(String[] args){
        University u1= new University ();
        University u2=new University ();
        System.out.println("Location of obj u1: "+ u1);
        System.out.println("Location of obj u2: "+ u2);
        System.out.println("u1 is "+ u1.name +" & country "+ u1.country);
        System.out.println("u2 is "+ u2.name +" and country "+ u2.country);



        if (u1==u2){
            System.out.println("location of objects is same");

        }
        else{ 
            System.out.println("location of objects is not same");

        }
        if (u1.name ==(u2.name) && u1.country==(u2.country)){
            System.out.println("both object has same value");

        }

        u1.name="Imperial College London";
        u1.country="England";

        u2.name="BRAC University";
        u2.country="Bangladesh";
        if (u1.name.equals(u2.name)&& u1.country.equals(u2.country)){
            System.out.println(" both object has same value");

        }
        else{
            System.out.println(u1.name+" is not equal to " + u2.name+" or");
            System.out.println(u1.country+" is not equal to " + u2.country);
        }


    }

}