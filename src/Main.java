public class Main {

    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("     WORLD OF WARCRAFT");
        System.out.println("==============================");

        Warrior warrior = new Warrior("Duncan", "Human", 100);
        Mage mage = new Mage("Elajna", "Human", 80);

        showAttack(warrior);
        showAttack(mage);

        System.out.println("\nChecking characters:");

        Character[] characters = {warrior, mage};

        for (int i = 0; i < characters.length; i++) {
            System.out.println("Checking character: "
                    + characters[i].getName());
        }


        System.out.println("Duncan HP before: " + warrior.getHp());

        warrior.setHp(0);

        System.out.println("Duncan HP after: " + warrior.getHp());


        System.out.println("Total characters: "
                + Character.getTotalCharacters());

    }


    public static void showAttack(Character character) {
        character.attack();
    }
}