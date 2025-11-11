// package AdventureAbstract;

public class Sorcerer extends Character implements Healer {
    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
    }

    public int getHealCapacity() {
        return this.healCapacity;
    }

    public void heal(Character c) {
        int maxHealth = c.getMaxHealth();
        c.setCurrentHealth(c.getCurrentHealth() + this.healCapacity);
        if (c.getCurrentHealth() > maxHealth) c.setCurrentHealth(maxHealth);
    }

    @Override
    public String toString() {
        if (this.getCurrentHealth() != 0) return String.format("%s is a sorcerer with %d HP. It can heal %d HP.", this.getName(), this.getCurrentHealth(), this.healCapacity);
        return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", this.getName(), this.healCapacity);
    }

    public void takeDamage(int amount) {
        int newCurrentHealth = this.getCurrentHealth() - amount;
        if (newCurrentHealth < 0) {
            this.setCurrentHealth(0);
        } else {
            this.setCurrentHealth(newCurrentHealth);
        }
    }

    public void attack(Character character) {
        this.heal(this);
        character.takeDamage(10);
    }
}