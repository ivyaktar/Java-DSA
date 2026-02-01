public class BankAccount {
    int accnum;
    String Type="Not Set";
    public String printDetails(){
        return "Account NO: "+ this.accnum+"\nType : "+this.Type;


    }
    public void setInfo(int accnum,String Type){
        this.accnum=accnum;
        this.Type=Type;
        System.out.println("Account information updated!\n" + //
                        "");
    }
}
