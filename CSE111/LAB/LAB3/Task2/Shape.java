public class Shape {
    String shp;
    double area;
    double pi=3.1415;

    public void setParameters(String shp, int a, int b) {
        this.shp = shp;
        this.area = 0.5 * a * b;
    }
    
    public void setParameters(String shp,double r){
        this.shp=shp;
        this.area=pi*r*r;

    }
   
    public void setParameters(String shp, double c, double d) {
        this.shp = shp;
        this.area = c * d; 
    }
    public String details() {
        return String.format("Shape Name: %s\nArea: %.2f", this.shp, this.area);
    }


}
