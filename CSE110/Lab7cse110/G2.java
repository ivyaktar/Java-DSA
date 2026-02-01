public class G2 {
    public static void main(String[] args) {
        double area = circleArea(5);
        System.out.println(area);
        double volume = sphereVolume(5);
        System.out.println(volume);
        findSpace(10,"circle");  





    }
    public static double circleArea(int r){
        double area=(double)Math.PI*r*r;
        return area;

    }
    public static double sphereVolume(int vr){
        double v=(4.0/3)*Math.PI*Math.pow(vr,3);//((double) 4 / 3)
        return v;

    }
    public static void findSpace(int n, String s){
        if (s.equals("circle")){
            double area=circleArea(n/2);
            System.out.println(area);
        }
        else if (s.equals("sphere")){
            double v=sphereVolume(n/2);
            System.out.println(v);
        }
        else{System.out.println("Wrong parameter");}

    }


}