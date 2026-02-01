package Task8;

public class PlayerTester{
    public static void main(String[] args) {
      System.out.println("Total number of players: " + Player.total);
      System.out.println("1------------------");
      Player p1 = new Player("Neymar", "Brazil",5);
      System.out.println(p1.player_detail());
      System.out.println("===================");
      Player.info();
      System.out.println("2------------------");
      Player p2 = new Player("Ronaldo", "Portugal", 7);
      System.out.println(p2.player_detail());
      System.out.println("===================");
      Player.info();
      System.out.println("3------------------");
      Player p3 = new Player("Messi", "Argentina", 6);
      System.out.println(p3.player_detail());
      System.out.println("===================");
      Player.info();
      System.out.println("4------------------");
      Player p4 = new Player("Mbappe", "France", 10);
      System.out.println(p4.player_detail());
      System.out.println("===================");
      Player.info();
    }
  }
  
class Player {
    private String name;
    public static int total = 0;
    private String team;
    private int jersy;
    public static String[] players = new String[11]; 


    public Player(String name, String team, int jersy) {
        this.name = name;
        this.team = team;
        this.jersy = jersy;
        players[total] = name;
        total++;
    }

   

    public static void info() {
        System.out.println("Total number of players: " + Player.total);
        System.out.print("Players enlisted so far: ");
        for (int i = 0; i < total; i++) {
            System.out.print(players[i]);
            if (i < total - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
    public String player_detail() {
        return "Player Name: " + this.name + "\nJersey Number: " + this.jersy + "\nCountry: " + this.team;
    }
}