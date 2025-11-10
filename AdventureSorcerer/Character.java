// package AdventureSorcerer;

import java.util.*;

public class Character {
    private final int maxHealth;
    private int currentHealth;
    private final String name;
    private static List<Character> allCharacters = new ArrayList<>();

    public Character(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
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

    public void setCurrentHealth(int currentHealth) {
        this.currentHealth = currentHealth;
    }

    @Override
    public String toString() {
        String healthFromat = this.currentHealth == 0 ? "KO": this.currentHealth + "/" + this.maxHealth;
        return String.format("%s : %s", this.name, healthFromat);
    }

    public void takeDamage(int amount) {
        this.currentHealth -= amount;
        if (this.currentHealth < 0) this.currentHealth = 0;
    }

    public void attack(Character character) {
        character.takeDamage(9);
    }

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
            c1.attack(c2);
            if (c2.currentHealth == 0) return c1;
            c2.attack(c1);
            if (c1.currentHealth == 0) return c2;
        }

        return c1;
    }
}