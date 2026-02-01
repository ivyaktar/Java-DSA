import java.util.Scanner;
public class prevfinal1 {
    public static void main(String[] args) {
        String[] planets = {"Mercury", "Venus", "Earth", "Mars", "Jupiter"};
        double[] x = { 0.39, 0.72, 1.00, 1.52, -5.20};
        double[] y = {0.24, 0.00, 0.00, 0.99, 2.86};
        double[] z = {-0.10, 0.44, -0.02, 0.21, 0.42};
    
        Scanner sc=new Scanner(System.in);
        String p=sc.nextLine();
        int found=0;
        for (int i =0;i<planets.length;i++){
            int minindex=0;
            String temp=planets[i];
            if (temp.equals(p)){
                found=1;
                double x0=x[i];
                double y0=y[i];
                double z0=z[i];
                double mind=Integer.MAX_VALUE;
                
                for (int j=0;j<x.length;j++){
                    if(j!=i){
                    
                    double Distance = Math.pow((x0-x[j]),2) + Math.pow((y0-y[j]),2 )+ Math.pow((z0-z[j]),2);
                    
                    if (Distance<mind){ 
                        mind=Distance;
                        minindex=j;

                    }}
                }

            
                System.out.println(planets[minindex]);

            }
        }
        if (found==0) {
                System.out.println("Invalid input");

        }
           
        
    
    
    }

    
}
