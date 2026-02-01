public class Assignment {
    public int tasks;
    public String difficulty;
    public boolean submission;

    public Assignment(){
        this.tasks=0;
        this.difficulty=null;
        this.submission=false;
// object constructor e kisu pass kore na dile & default e kono variable e kisu na thakle "this." onno metohd e kora lagbe jekahnae pass korese jekhane needed 

    }

    public void printDetails(){
    
        System.out.println("Number of tasks: "+this.tasks+ "\nDifficulty leve: "+ this.difficulty+"\nSubmission required: "+ this.submission);
    }
    public String makeOptional(){
        if (this.submission!=true){
            return "Submission is already not required";
        }
        else{
            return "Assignment will not require submission";

        }
    }
}
