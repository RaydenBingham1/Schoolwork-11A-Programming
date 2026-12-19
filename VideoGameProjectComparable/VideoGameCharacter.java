package VideoGameProjectComparable;

public class VideoGameCharacter implements Comparable<VideoGameCharacter> {

    // Private attributes
    private String name;
    private int health;
    private int level;

    // Constructor
    public VideoGameCharacter(String name, int health, int level) {
        this.name = name;
        this.health = health;
        this.level = level;
    }

    // Changes the character's attributes
    public void updateCharacter(String newName, int healthChange, int levelChange) {
        this.name = newName;
        this.health += healthChange;
        this.level += levelChange;
    }

    // Returns the character's name
    public String getName() {
        return name;
    }

    // Returns the character's health
    public int getHealth() {
        return health;
    }

    // Returns the character's level
    public int getLevel() {
        return level;
    }

    // Displays the character's information
    public void displayCharacter() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Level: " + level);
        System.out.println("--------------------");
    }

    // Compares characters by level, then alphabetically by name
    @Override
    public int compareTo(VideoGameCharacter other) {

        if (this.level != other.level) {
            return Integer.compare(this.level, other.level);
        }

        return this.name.compareTo(other.name);
    }
}