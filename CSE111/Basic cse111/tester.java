public class tester {
    public static void main(String[] args) {
        //Classname variable =new Classname(). evabe object create korte hobe. 
        Student s1= new Student(); //object or instace1 dhaka location 
        Student s2= new Student(); //object2 or instace2 ctg location
        s1.name="Bob";
        s1.id="11";
        s2.name="carol";
        s2.id="33";
        Student s3;
        s3= new Student();
        
        int x=5;
        System.out.println(x);
        System.out.println(s1.name);
        System.out.println(s1.id);
        s1=s2;// s1 e store ase s2 er location. s2 chilo ctg ekhon s1 eo ctg shared hobe location. s1 change hobe left er ta
        s1.name=" David"; // ctg er under e update hobe jar karone s1 ar s2 duijon er name change hobe
        System.out.println(s2.name);
        System.out.println(s2.id);
        s1.showDetail();// korle ar eto print lekha lagbena 
        
    }
    
}
