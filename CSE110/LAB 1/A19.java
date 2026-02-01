public class A19 {
  public static void main(String arg []){
    int a=8;
    int  b=3;
    double c= Math.sqrt(Math.pow(a/2, 2)+Math.pow(b, 2));
    int tri=b*a/2*2;
    double rec= c*a;
    double area=tri+rec;
    double cir=6*c;
    System.out.printf("area is %f\ncircumference is %f\n",area,cir);
    }
    
}
