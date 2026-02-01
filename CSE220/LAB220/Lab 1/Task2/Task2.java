//Task 02: Container with Most Water
class Task2{
    static class Arr {
        public static void print(Integer[] arr){
            System.out.print("[");
            for (int i=0; i<arr.length;i++){
                System.out.print(arr[i]+" ");

            }
            System.out.println("]");

        }
    }

    //Complete this method so that it gives the Expected Output
    public static void mostWater( Integer[] height ){
        int area=0;
        int max= Integer.MIN_VALUE;

        for (int i=0;i<height.length;i++){
            for (int j=i+1; j<height.length;j++){
                
                if (height[i]<height[j]){
                area=(j-i)*height[i];}
                
                if (height[i]>height[j]){
                    area=(j-i)*height[j];}


                


                
                // area=(j-i)*height[j];

                //System.out.println(height[i]+" "+height[j]);  //1 8 
                                                                    // 1 6
                                                                    // 1 5
                                                                    // 1 8
                                                                    // 1 7
                if (max<area){
                max=area;                                           // answer would be 56


                }

            }

        }
        System.out.println(max);


    }

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[] array = {1,8 ,6,2,5,4,8,3,7};
        System.out.println("Given Array: ");
        Arr.print(array);
        System.out.println("\nExpected Output:");
        System.out.print("49");
	    System.out.print("\nYour Output:\n");
        mostWater( array );

    }
}
