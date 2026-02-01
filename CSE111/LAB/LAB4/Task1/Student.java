public class Student {
    String name;
    String prog;
    public Student (String name,String dept){
        this.name=name;
        this.prog=dept;
    }
    public void updateName(String name){
        this.name=name;
    }
    public void updateProgram(String dept){
        this.prog=dept;
    }
    public String accessProgram(){
        return this.prog;

    }
    
}
