public class TaxiLagbe {
    String name;
    String plate;
    String [] list;
    int totaltk;
    int count;
    int capacity=4;
    public void storeInfo(String plate,String name){
        this.plate=plate;
        this.name=name;
        this.list=new String[capacity];
    }
    public void printDetails(){
        System.out.printf("Taxi number: %s\n" + //
                        "This taxi can cover %s area\n" + //
                        "Total Passenger: %d\n",this.plate,this.name,this.count);
        System.out.print("Passenger Lists: ");
        if (this.count==0){
            System.out.println();

        }
        else{
            for (int i=0;i<this.count;i++){
                System.out.println();
                System.out.print(list[i]+" ");


            }
            System.out.println();

        }
        System.out.printf("Total collected fare: %d Taka\n",this.totaltk);
        
    }
    public void addPassenger(String name,int tk){
        if(this.count>=this.capacity){
            System.out.println("Taxi Full! No more passengers can be added");
            return;
        }
    
        list[count]=name;
        this.totaltk+=tk;
        count++;
        System.out.printf("Dear %s! Welcome to TaxiLagbe\n",name);

    }
    public void addPassenger(String name1,int tk1,String name2,int tk2){
        addPassenger(name1,tk1);
        addPassenger(name2,tk2);

        

    }
    
}
