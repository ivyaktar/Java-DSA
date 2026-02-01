public class Triangle {
    private int s1;
    private int s2;
    private int s3;
    public int peri;

    public Triangle(int a1, int a2, int a3) {
        this.s1 = a1;
        this.s2 = a2;
        this.s3 = a3;
    }
    public String printTriangleType() {
        if (s1 == s2 && s2 == s3) {
            return "This is an Equilateral Triangle.";
        } else if (s1 == s2 || s2 == s3 || s1 == s3) {
            return "This is an Isosceles Triangle.";
        } else {
            return "This is a Scalene Triangle.";
        }
    }

    public void triangleDetails() {
        this.peri=s1+s2+s3;

        System.out.println("Three sides of the triangle are: " + this.s1 + ", " + this.s1 + ", " + this.s3);
        System.out.println("Perimeter: " + this.peri);
    }

   

    
   
    public void compareTriangles(Triangle tri) {
        if (this == tri) {
            System.out.println("These two triangle objects have the same address.");
        } else if (this.s1 == tri.s2 && this.s2 == tri.s2 && this.s3 == tri.s3) {
            System.out.println("Addresses are different but the sides of the triangles are equal.");
        } else if (this.peri == tri.peri) {
            System.out.println("Only the perimeter of both triangles is equal.");
        } else {
            System.out.println("Addresses, length of the sides and perimeter all are different.");
        }
    }
}