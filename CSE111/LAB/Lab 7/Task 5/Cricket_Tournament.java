class Cricket_Tournament extends Tournament  {
    private int teams=0;
    private String type="No type";

    public Cricket_Tournament(String name,int teams,String type){
        super(name);
        this.teams=teams;
        this.type=type;

    }
    public Cricket_Tournament() {
        super();
    }
    public String detail() {
        return "Cricket Tournament Name: " + super.getName() + "\nNumber of Teams: " + teams + "\nType: " + type;
    }
    
}

class Tennis_Tournament extends Tournament{

    private int players;


    public Tennis_Tournament(String name,int players){
        super(name);
        this.players=players;

    }
    public String detail() {
        return "Tennis Tournament Name: " + super.getName() + "\nNumber of Players: " + players;
    }
}