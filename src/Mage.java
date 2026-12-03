public class Mage extends Character {

    public Mage(String name, String race, int hp) {
        super(name, race, hp);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " (" + getRace()
                + " Mage) uses Frostbolt!");
    }
}