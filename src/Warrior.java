public class Warrior extends Character {

    public Warrior(String name, String race, int hp) {
        super(name, race, hp);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " (" + getRace()
                + " Warrior) uses Charge!");
    }
}