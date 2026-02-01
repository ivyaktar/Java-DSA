public class Toy {
    public String name;
    public int tk;

    public Toy(String name,int price){
        this.name=name;
        this.tk=price;
        System.out.println("A new toy has been made!");
    }
    public void updatePrice(int tk){
        this.tk=tk;
    }
    public void showPrice(){
        System.out.println("price: "+this.tk+" Taka");
    }
    public void updateName(String name){
        this.name=name;
    }



    
}
