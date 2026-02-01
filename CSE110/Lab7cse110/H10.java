public class H10 {
    public static void main(String[] args) {
        double t = convertToCm(16);
        System.out.println(t + " cm");
        double [] cheetos_inches = new double[]{10.0, 12.0, 14.0, 16.0, 18.0};

        double averageLength = findAvgCm(cheetos_inches);

        System.out.println("The average Cheeto length is "+ averageLength  +" cm");




        
    }
    public static double convertToCm( double n){
        double cen=n*2.54;
        return cen;

    }
    public static double findAvgCm(double [] h){
        double sum=0;
        for (int i=0;i<h.length;i++){
            sum+=h[i];
        }
        double avg=sum/h.length;
        //double cen=convertToCm(avg);
        return convertToCm(avg); //cen;
    }
    
}
