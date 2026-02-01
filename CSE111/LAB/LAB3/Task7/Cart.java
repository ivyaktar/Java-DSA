public class Cart {
    int count;
    int capacity=3;
    String [] items=new String[capacity];
    double [] price=new double[capacity];
    int tax;
    double total;
    int sl;
    double ds;
    public void create_cart(int sl){
        this.sl=sl;

    }
    public void addItem(String name,double tk){
        if(this.count>=this.capacity){
            System.out.println("You already have 3 items on your cart\n");
            return;
        }

        this.total+=tk;

        this.items[this.count]=name;
        this.price[this.count]=tk;
        this.count++;

        System.out.println(name+" added to cart "+this.sl+"\nYou have "+this.count+" item(s) in your cart now");

        


    }
    public void addItem(double tk,String name){
        addItem(name, tk);

        

    } 
    public void giveDiscount(int ds){
        this.ds=ds;
        this.total=this.total-this.total*ds/100;
    }

    public void cartDetails(){
        System.out.printf("Your cart(c%d) : \n",this.sl);
        for(int i=0;i<this.count;i++){
            System.out.println(items[i]+" - "+price[i]);
        }
                        
        System.out.printf("Discount Applied: %.1f%%\n" + //
                        "Total price: %f\n",this.ds,this.total);

    }
}
