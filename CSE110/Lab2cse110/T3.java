public class NestedbranchingLec6{
    public static void main(String args[]){
      int num = 5;
      if (num%2 == 0 && num%5==0){
        System.out.println("Both");
      }
      else if(num%2 == 0 || num%5==0){
        System.out.println("Either");
      }
      else{
        System.out.println("Not");
      }
    }
  }
            

  public class T3{
    public static void main(String args[]){
      int num = 77;
      if (num%2 == 0 && num%5==0){
        System.out.println("Both");
      }
      else{
        if (num%2==0 || num%5==0){
          System.out.println("Either");
        }
        else{
          System.out.println("Not");
        }
      }
    }
  }
//public class T4{
//  public static void main(String args[]){
//    int num = 77;
//    if (num%2 == 0 && num%5==0){
//      if (.....){
//        if(.....){
//        }
//      }
//      else if(....){
//      }
//      else{
//      }
//    }
//    else{
//      if (num%2==0 || num%5==0){
//        System.out.println("Either");
//      }
//      else{
//        System.out.println("Not");
//      }
//    }
//  }
//}

public class GradeChecker{
  public static void main(String args[]){
    int marks = 50;
    if(marks>=0 && marks<=100){         //0-100
      
      if (marks>=97 && marks <=100){
        System.out.println("A+");
      }
      else if (marks>= 90 && marks<=96){
        System.out.println("A");
//      }
//      else if(.....){
//      }
//      else if(.....){
//      }
//      ....
//        ....
//      else{
//        System.out.println("F");
//      }
//      
    }
    else{
      System.out.println("Invalid number");
    }
  }
  }
}

public class TimerChecker{
  public static void main(String args[]){
    int hour = 12;
    if(hour>=0 && hour<=23){
      
      if(hour>=4 && hour<=6){
        System.out.println("Breakfast");
      }
      else if(hour>=12 && hour<=13){
        System.out.println("Lunch");
      }
//      ....
//      ....
      else{
        System.out.println("Patience is virtue");
      } 
    }
    else{
      System.out.println("Wrong time");
    }
  }
}
    
    
}
