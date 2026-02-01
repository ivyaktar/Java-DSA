public class Shape2D {
    private int side;
    private int wid;
    private int side3;
    private String shp;

    public Shape2D() {
        this.side = 5;
        this.shp = "Square";
        System.out.println("A Square has been created with lenth: " + side);
    }

    public Shape2D(int side, int wid) {
        this.side = side;
        this.wid = wid;
        this.shp = "Rectangle";
        System.out.println("A Rectangle has been created with length: " + side + " and breadth: " + wid);
    }

    public Shape2D(int side, int wid, String shp) {
        this.side = side;
        this.wid = wid;
        this.shp = "Triangle";
        System.out.println("A Triangle has been created with height: " + side + " and base: " + wid);
    }
    public void area() {
        if (shp.equals("Square")) {
            double area = side * side;
            System.out.println("The area of the Square is: " + area);
        }
        else if (shp.equals("Rectangle")) {
            double area = side * wid;
            System.out.println("The area of the Rectangle is: " + area);
        }
        else if (shp.equals("Triangle")) {
            if (side3 == 0) {
                double area = 0.5 * side * wid;
                System.out.println("The area of the Triangle is: " + area);
            } else {
                double s = (side  + wid + side3) / 2;
                double area = Math.sqrt(s * (s - side) * (s - wid) * (s - side3));
                System.out.printf("The area of the Triangle is: %.2f\n", area);
            }
        }
    }
    public Shape2D(int s1, int s2, int s3) {
        this.side = s1;
        this.wid = s2;
        this.side3 = s3;
        this.shp = "Triangle";
        System.out.println("A Triangle has been created with the following sides: " + s1 + ", " + s2 + ", " + s3);
    }

    
}