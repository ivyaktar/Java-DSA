public class Task9 {
    public static void main(String[] args) {
        int [ ] [ ] A = {{1,  0,  0,  1},{0,  1,  0,  0}, {1,  0,  1,  0}, {0,  1,  0,  1}};

       
        boolean id=true;

        int i=0;
        while (i<A.length){
            for (int j=0;j<A[0].length;j++){
                if (i==j && A[i][j]!=1 ){
                    id=false;
                    break;

                    }
                if (i!=j && A[i][j]!=0){
                    id=false;
                    break;
                }
                
            }
            if (id==false){
                break;
            }
            i++;

            }
            if (id==true){
                System.out.println("Identity Matrix");
            } 
            else {
                System.out.println("Not an Identity Matrix");            
            }
        }
        

 }

    

