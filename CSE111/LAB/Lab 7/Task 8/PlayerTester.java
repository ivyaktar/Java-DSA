class PlayerTester {
    public static void main(String[] args) {
      Player playerOne = new Player("Al-Nassr", "Ronaldo", "Striker", 25, 32);
      playerOne.calculateRatio();
      playerOne.printDetails();
      System.out.println("----------------");
      Manager managerOne = new Manager("Real Madrid", "Zidane", "Manager", 25);
      managerOne.printDetails();
    }
  }
  
  class SportsPerson {
    private String team;
    private String name;
    public String role;
    public double earningPerMatch;
    
    public SportsPerson(String teamName, String name, String role){
      this.team = teamName;
      this.name = name;
      this.role = role;
      this.earningPerMatch = 0;
    }
    
    public String getNameTeam() {
      return "Name: " + name + ", Team Name: " + team;
    }
  }

  class Player extends SportsPerson{
    private int goal;
    private int total;
    private double ratio;


    public Player(String teamName,String name, String role,int goal,int total  ){
        super(teamName,name,role);
        this.goal=goal;
        this.total=total;
    }
    public void calculateRatio(){
        this.ratio=  (double) goal/total;

    }
    public void printDetails(){
            System.out.println(getNameTeam());
            System.out.println("Team Role: " + role);
            System.out.println("Total Goal: " + goal + ", Total Played: " + total);
            System.out.printf("Goal Ratio: %.2f\n", ratio);
            this.earningPerMatch = (goal * 1000) + (total * 10);
            System.out.println("Match Earning: " + (int) this.earningPerMatch + "K");
        }
    }
    


    class Manager extends SportsPerson{
        private int win;
        
    
    
        public Manager(String teamName,String name, String role,int win ){
            super(teamName,name,role);
            this.win=win;
        }
        public void printDetails() {
            System.out.println(getNameTeam());
            System.out.println("Team Role: " +role);
            System.out.println("Total Win: " +win);
            this.earningPerMatch = win * 1000;
            System.out.println("Match Earning: " +(int)this.earningPerMatch + "K");
        }

    }