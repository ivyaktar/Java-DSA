public class A20 {
    public static void main(String[] args) {
        double a=4.5;
        double b= 9.5;
        double c= (a*a)+(b*b);
        double crt= Math.sqrt(c);
        double sinA=a/crt;
        double cosA=b/crt;
        double sinB=b/crt;
        double cosB=a/crt;
        System.out.printf("SinA= %.4f\n",sinA);
        System.out.printf("sinB= %.4f\n",sinB);
        System.out.println(cosA);
        System.out.println(cosB);

        
    }
       
}
