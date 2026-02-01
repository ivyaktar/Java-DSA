public class PokemonTester{
    public static void main(String[] args){
        Pokemon pikachu = new Pokemon("Pikachu");
        pikachu.attack();
        pikachu.attack("Thunderbolt");
        pikachu.attack("Iron Tail", 90); 
    }
}
class Pokemon{
    private String name;
    public Pokemon (String n){
        this.name=n;
    }
    public void attack() {
        System.out.print(name + " attacks with a basic move!\n");
    }
    
    public void attack(String move) {
        System.out.print(name + " uses " + move + "!\n");
    }
    
    public void attack(String move, int power) {
        System.out.print("Pokemon uses "+move +" with power " +power + "!\n");
    }
}