
class SignatureCard extends CreditCard {
    public SignatureCard(String holder, String acc) {
        super(holder, acc, 200); 
    }
    
    public void spendCash(int tk) {
        System.out.println("Previous Reward Points: " + rewardPoints);
        rewardPoints += 4*(tk / 100); 
        System.out.println("Reward points after spending " + tk + " taka: " + rewardPoints);
    }
    
    @Override
    public void cardDetails() {
        super.cardDetails();
        System.out.println("Possible Number of Companions for Lounge: 5");
    }
}

class PlatinumCard extends CreditCard {
    public PlatinumCard(String holder, String acc) {
        super(holder, acc, 100);
    }
    
    public void spendCash(int tk) {
        System.out.println("Previous Reward Points: " + rewardPoints);
        rewardPoints += 2* (tk / 100) ; 
        System.out.println("Reward points after spending " + tk + " taka: " + rewardPoints);
    }
}

