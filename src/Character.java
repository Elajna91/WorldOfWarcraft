public abstract class Character {

    private String name;
    private String race;
    private int hp;

    private final int characterId;
    private static int totalCharacters = 0;

    public Character(String name, String race, int hp) {
        this.name = name;
        this.race = race;
        this.hp = hp;

        totalCharacters++;
        this.characterId = totalCharacters;
    }

    public String getName() {
        return name;
    }

    public String getRace() {
        return race;
    }

    public int getHp() {
        return hp;
    }

    public int getCharacterId() {
        return characterId;
    }

    public static int getTotalCharacters() {
        return totalCharacters;
    }

    public void setHp(int newHp) {
        if (newHp > 0) {
            hp = newHp;
        } else {
            System.out.println("Cannot set HP to 0 or less!");
        }
    }

    public abstract void attack();
}