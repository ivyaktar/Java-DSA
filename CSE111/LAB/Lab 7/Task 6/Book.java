
class Book extends Product{
    private String isbn;
    private String pub;
    public Book(int id,String title,int price, String isbn, String pub){
        super(id,title,price);
        this.isbn=isbn;
        this.pub=pub;
    }
    public  String printDetail(){
        return super.getIdTitlePrice() + " ISBN: " + isbn + " Publisher: " + pub;

    }
}

class CD extends Product{
    private String ban;
    private int time;
    private String gen;

    public CD(int id,String title,int price,String band,int time,String genre){
        super(id,title,price);
        this.ban=band;
        this.time=time;
        this.gen=genre;
    }
    public String printDetail(){

        return super.getIdTitlePrice() + "\nBand: " + ban + " Duration: " + time + " minutes Genre: " + gen;


}
}