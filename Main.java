public class Main {

    public static void main(String[] args) {

        VideoGameCharacter knight = new VideoGameCharacter("Knight", 100, 1);

        VideoGameCharacter wizard = new VideoGameCharacter("Wizard", 80, 2);

        VideoGameCharacter archer = new VideoGameCharacter("Archer", 90, 3);



        System.out.println("ORIGINAL CHARACTERS");
        knight.displayCharacter();
        wizard.displayCharacter();
        archer.displayCharacter();



        knight.updateCharacter("Knight", 20, 1);

        wizard.updateCharacter("Wizard", 10, 2);

        archer.updateCharacter("Archer", 15, 1);


 
        System.out.println("UPDATED CHARACTERS");
        knight.displayCharacter();
        wizard.displayCharacter();
        archer.displayCharacter();

    }
}