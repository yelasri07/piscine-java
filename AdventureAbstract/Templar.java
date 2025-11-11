// package AdventureAbstract;

public class Templar extends Character implements Healer, Tank {
    private final int healCapacity, shield;

    public Templar(String name, int maxHealth, int healCapacity, int shield) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    public int getHealCapacity() {
        return this.healCapacity;
    }

    public void heal(Character c) {
        int maxHealth = c.getMaxHealth();
        int currentHealth = c.getCurrentHealth();
        if (currentHealth + this.healCapacity > maxHealth) {
            c.setCurrentHealth(maxHealth);
        } else {
            c.setCurrentHealth(currentHealth + this.healCapacity);
        }
    }

    public int getShield() {
        return this.shield;
    }
    
    @Override
    public String toString() {
        if (this.getCurrentHealth() != 0) return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.", 
        this.getName(), this.getCurrentHealth(), this.healCapacity, this.shield);
        return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.", this.getName(), this.shield, this.healCapacity);
    }

    public void takeDamage(int amount) {
        int newCurrentHealth = this.getCurrentHealth() - (amount - this.shield < 0 ? 0 : amount - this.shield);
        if (newCurrentHealth < 0) {
            this.setCurrentHealth(0);
        } else {
            this.setCurrentHealth(newCurrentHealth);
        }
    }

    public void attack(Character character) {
        this.heal(this);
        character.takeDamage(6);
    }
}