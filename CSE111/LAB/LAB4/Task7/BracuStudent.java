public class BracuStudent {
    int cap=2;
    boolean buspass=false;
    String home;
    String name;




    public BracuStudent(String name, String home){
        this.name=name;
        this.home=home;

    }

    public void showDetails(){
        System.out.println("Student Name: "+ this.name+"\nLives in "+this.home+"\n Have Bus Pass? "+this.buspass);
    }

    public void getPass(){
        this.buspass=true;
    }

    public void updateHome(String home){
        this.home=home;

    }
}
