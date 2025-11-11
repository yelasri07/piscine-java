import java.util.*;

public abstract class Character {
    private final int maxHealth;
    private int currentHealth;
    private final String name;
    private Weapon weapon;

    private static List<Character> allCharacters = new ArrayList<>();

    public Character(String name, int maxHealth, Weapon weapon) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.weapon = weapon;
        allCharacters.add(this);
    }

    public int getMaxHealth() {
        return this.maxHealth;
    }

    public int getCurrentHealth() {
        return this.currentHealth;
    }

    public String getName() {
        return this.name;
    }

    public Weapon getWeapon() {
        return this.weapon;
    }

    protected void setCurrentHealth(int currentHealth) {
        this.currentHealth = currentHealth;
    }

    @Override
    public String toString() {
        String healthFromat = this.currentHealth == 0 ? "KO": this.currentHealth + "/" + this.maxHealth;
        return String.format("%s : %s", this.name, healthFromat);
    }

    public abstract void takeDamage(int amount) throws DeadCharacterException;
    public abstract void attack(Character character) throws DeadCharacterException;

    public static String printStatus() {
        String result = "------------------------------------------\n";

        if (allCharacters.isEmpty()) {
            result += "Nobody's fighting right now !\n";
        } else {
            result += "Characters currently fighting :\n";
            for (Character c:allCharacters) {
                result += " - " + c.toString() + "\n"; 
            }
        }

        result += "------------------------------------------\n";

        return result;
    }

    public static Character fight(Character c1, Character c2) {
        while (c1.currentHealth > 0 || c2.currentHealth > 0) {
            try {
                c1.attack(c2);
            } catch (DeadCharacterException e) {
                return c1;
            }

            try {
                c2.attack(c1);
            } catch (DeadCharacterException e) {
                return c2;
            }
        }

        return c1;
    }
}