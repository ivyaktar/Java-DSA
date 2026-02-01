public class CellPhone {
    public String model;
    public String[] contact;
    public int count;

    public CellPhone(){
        this.model="unknown";
        this.contact=new String[3];
        this.count=0;


    }
    public void storeContact(String contact){
        if(count>=3){
            System.out.println("Memory full. New contact can't be stored.");

        }
        else{
            this.contact[count]=contact;
            count++;
            System.out.println("Contact Stored");
        }
    }
    public void printDetails(){
        System.out.println("Phone Model "+ this.model+"\n Contacts Stored "+ this.count+"\n");
        if (count>0){
            System.out.println("Stored Contacts: ");
            for (int i=0;i<count;i++){
                System.out.println(contact[i]);

            }
        }
    }
}
