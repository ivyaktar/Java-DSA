public class Circle extends Shape {
    public double r;

    public void displayInfo() {
        super.displayInfo();
    }

    public void area() {
        double area = Math.PI * r * r;
        System.out.printf("Area of %s %s: %.2f\n", color, name, area);
    }
}