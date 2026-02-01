public class Tea {
    public String name;
    public int price;
    public boolean status;

    public Tea(String name, int price) {
        this.name = name;
        this.price = price;
        this.status = false;
    }

    public void productDetail() {
        System.out.println("Name: " + name + ", Price: " + price);
        System.out.println("Status: " + status);
    }
}
//Driver Code
 class TeaTester{
 public static void main(String[] args) {
   KKTea t1 = new KKTea(250, 50);
   System.out.println("--------1---------");
   t1.productDetail();
   System.out.println("--------2---------");
   KKTea.totalSales();
   System.out.println("--------3---------");
   KKTea t2 = new KKTea(470, 100);
   KKTea t3 = new KKTea(360, 75);
   KKTea.updateSoldStatusRegular(t1);
   KKTea.updateSoldStatusRegular(t2);
   System.out.println("--------4---------");
   t2.productDetail();
   System.out.println("--------5---------");
   KKTea.totalSales();
   System.out.println("--------6---------");
   KKFlavouredTea t4 = new KKFlavouredTea("Jasmine", 260, 50);
   KKFlavouredTea t5 = new KKFlavouredTea("Honey Lemon", 270, 45);
   KKFlavouredTea t6 = new KKFlavouredTea("Honey Lemon", 270, 45);
   System.out.println("--------7---------");
   t4.productDetail();
   System.out.println("--------8---------");
   t6.productDetail();
   System.out.println("--------9---------");
   KKFlavouredTea.updateSoldStatusFlavoured(t4);
   KKFlavouredTea.updateSoldStatusFlavoured(t5);
   KKFlavouredTea.updateSoldStatusFlavoured(t6);
   System.out.println("--------10---------");
   KKTea.totalSales();
 }
}
class KKTea extends Tea{
    public int price;
    public int w;
    public int tbag;
    public static int retotal;
    public static int fltotal;
    public static int total;


    public KKTea(int price,int tbag){
        super("KK Regular Tea",price);
        this.tbag=tbag; 
        this.w=tbag*2;

    }
    public void productDetail(){
        super.productDetail();
        System.out.println("Weight: "+ this.w+", Tea Bags: "+this.tbag);
    }
    public static void updateSoldStatusRegular(KKTea t){
        t.status=true; //KKTea.updateSoldStatusRegular(t1) means the method doesn't know which instance's status to modify unless we explicitly pass it (t.status).
        KKTea.retotal++;
        KKTea.total++;

    }
    public static void  totalSales(){


         System.out.println("Total sale : "+ total);
            System.out.println( "KK Regular Tea: "+ retotal);
         if (fltotal>0){
            System.out.println( "KK Flavoured Tea: "+ fltotal);
            
         }
         

    }
}




class KKFlavouredTea extends KKTea{


    public KKFlavouredTea(String flavour,int price,int tbag){
        super(price,tbag);
        this.name="KK "+flavour+" Tea";
        this.w=tbag*2;


    }
    public static void updateSoldStatusFlavoured(KKFlavouredTea t4){
        t4.status=true;//static method e object er kisu modify korte gele object ta pass kore then obj.-- diye modify
        KKTea.fltotal++;
        KKTea.total++;

    }
}