public class B11Bastob {
    public static void main(String[] args) {
        int need= 35;
        int gave= 53;
        if (need>gave){
            int pay=need-gave;
            
            System.out.printf("Please pay %d taka more.\n", pay);
        }
        else if(gave>=need){
            int r=gave-need;
            System.out.printf("The returned amount is %d taka.\n ", r);
            if (r!=0){
                int hundred= r/100;//{440/100=4. 
                int fifty= (r%100)/50;   // 40 {agher line e last e mod e change kore purata likhe then devide}
                int twenty= ((r%100)%50)/20;        // 60%50

                int ten=(((r%100)%50)%20)/10; // 18/10=1
                int five=((((r%100)%50)%20)%10)/5;// 8/5=1,
                int two = (((((r%100)%50)%20)%10)%5)/2;// 1,
                int one = ((((((r%100)%50)%20)%10)%5)/2)/1;//1 {porer line agher line er copy except one change je agher line e last e devide take mod kore sobh kisu mod banai pore purata ke devide korte hobe}
                System.out.printf("100 taka note: %d\n" + //
                                    "50 taka note: %d\n" + //
                                    "20 taka note: %d\n" + //
                                    "10 taka note: %d\n" + //
                                    "5 taka coin: %d\n" + //
                                    "2 taka coin: %d\n" + //
                                    "1 taka coin: %d\n" + //
                                    "",hundred,fifty,twenty,ten,five,two,one );
                
            }

        }
    
    }
    
}
