public class Character {
    public String name;
    public int level;
    
    public Character(String name, int level) {
        this.name = name;
        this.level = level;
    }
    
    public void specialMove() {
        System.out.println("Character uses a generic move.");
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {return false};
        else if (this == obj){ return true};

        Character other = (Character) obj;
        return level == other.level && name.equals(other.name);
    }
}

public class Warrior extends Character {
    public Warrior(String n, int lvl) {
        super(n, lvl);
    }
    
    @Override
    public void specialMove() {
        System.out.println(n + " performs a heavy sword slash!");
    }
}
public class Mage extends Character {
    public Mage(String n, int l) {
        super(n, l);
    }
    
    @Override
    public void specialMove() {
        System.out.println(n + " casts a powerful fireball!");
    }
}
public class Paladin extends Warrior {
    public Paladin(String n, int lvl) {
        super(n, lvl);
    }
    
    @Override
    public void specialMove() {
        System.out.println(n + " unleashes a holy strike!");
    }
}

