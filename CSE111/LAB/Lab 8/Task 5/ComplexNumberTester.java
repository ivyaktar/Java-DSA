 class RealNumber {
    public double realValue;
    public RealNumber() {
        this(0.0);
    }
    public RealNumber(double realValue) {
        this.realValue = realValue;
    }
    public String toString(){
        return "RealPart: " + realValue;
    }
}

public class ComplexNumberTester {
    public static void main(String[] args) {
        ComplexNumber cn1 = new ComplexNumber();
        System.out.println(cn1);
        System.out.println("----------------");
        ComplexNumber cn2 = new ComplexNumber(5.0, 7.0);
        System.out.println(cn2);
    }
}
class ComplexNumber extends RealNumber{

    public double im;


    public ComplexNumber() {
        super(1.0);
        this.im=1.0;

    }
    public String toString(){
        return         super.toString()+"\nImaginary: " + im;
    }
    public ComplexNumber(double r,double im){
        super(r);
        this.im=im;

    }

}