package VideoGameProjectComparable;

import java.util.ArrayList;
import java.util.Collections;

public class Main1 {

    public static void main(String[] args) {

        // Create an ArrayList to store characters
        ArrayList<VideoGameCharacter> characters = new ArrayList<>();

        // Create 10 character objects
        characters.add(new VideoGameCharacter("Knight", 100, 5));
        characters.add(new VideoGameCharacter("Wizard", 80, 2));
        characters.add(new VideoGameCharacter("Archer", 90, 4));
        characters.add(new VideoGameCharacter("Dragon", 200, 10));
        characters.add(new VideoGameCharacter("Rogue", 75, 3));
        characters.add(new VideoGameCharacter("Paladin", 120, 7));
        characters.add(new VideoGameCharacter("Warrior", 150, 6));
        characters.add(new VideoGameCharacter("Mage", 85, 2));
        characters.add(new VideoGameCharacter("Hunter", 95, 4));
        characters.add(new VideoGameCharacter("Berserker", 180, 8));

        // Print characters before sorting
        System.out.println("CHARACTERS BEFORE SORTING");
        System.out.println("========================");

        for (VideoGameCharacter character : characters) {
            character.displayCharacter();
        }

        // Sort characters using their Comparable interface
        Collections.sort(characters);

        // Print characters after sorting
        System.out.println("\nCHARACTERS AFTER SORTING");
        System.out.println("=======================");

        for (VideoGameCharacter character : characters) {
            character.displayCharacter();
        }
    }
}