public class B15 {
    public static void main(String[] args) {
        int sum=0;
        double n=0;
        

        
        for (int i=1; i<=200; i+=1){ //i<200 dile i er value 201 hobe then loop end kintu amr i er value 201 e thakbe which will give a wrong avg
            sum+=i;
            n+=1;
            
            
        }
        double avg=sum/n; //loop er baire i er kaj korte hole loop er baire upore initialize korte hobe
        System.out.println(sum+" and "+avg);
        
    }
    
}
