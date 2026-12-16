public class VideoGameCharacter {

    private String name;
    private int health;
    private int level;

    public VideoGameCharacter(String name, int health, int level) {
        this.name = name;
        this.health = health;
        this.level = level;
    }

    public void updateCharacter(String newName, int healthChange, int levelChange) {
    this.name = newName;
    this.health += healthChange;
    this.level += levelChange;
}

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getLevel() {
        return level;
    }

    public void displayCharacter() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Level: " + level);
        System.out.println("--------------------");
    }
}