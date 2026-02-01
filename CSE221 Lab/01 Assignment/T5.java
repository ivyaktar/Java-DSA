package done;

import java.util.Scanner;
public class T5 {
   
public static void main(String [] args){
    Scanner sc=new Scanner(System.in);
    int len=sc.nextInt();
    int []arr=new int[len+1];
    arr[0]=0;

    for (int i=1;i<=len;i++){
        arr[i]=sc.nextInt();
    }

    int []swap=new int[len*len];
    int cnt=0;
    boolean flag=true;
    boolean alternated=true;;


    for (;alternated==true;){
        alternated=false;
        for (int i=1;i+2<=len;i++){
            if (arr[i] > arr[i + 2]) {   
            int temp=arr[i];
            arr[i]=arr[i+2];
            arr[i+2]=temp;
            swap[cnt]=i;
            cnt++;
            alternated=true;
            }
        }
        flag = true; 
      for (int k=2;k<=len;k++){

        if(arr[k-1]>arr[k]){
            flag=false;            
            break;
        }
      }
       if(flag){
        System.out.println("YES\n" + cnt);
        for (int i=0;i<cnt;i++){
            System.out.print(swap[i] + " ");
            System.out.println(swap[i] + 2);



        }
        return;
       }

}
System.out.println("NO");


}
}







