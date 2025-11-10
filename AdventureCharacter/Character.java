// package AdventureCharacter;

public class Character {
    private final int maxHealth;
    private int currentHealth;
    private final String name;

    public Character(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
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
}