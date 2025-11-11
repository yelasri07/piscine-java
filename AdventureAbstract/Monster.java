// package AdventureAbstract;

import java.lang.*;

public class Monster extends Character {
    public Monster(String name, int maxHealth) {
        super(name, maxHealth);
    }

    public String toString() {
        if (this.getCurrentHealth() == 0) return String.format("%s is a monster and is dead", this.getName());
        return String.format("%s is a monster with %d HP", this.getName(), this.getCurrentHealth());
    }

    public void takeDamage(int amount) {
        int newCurrentHealth = (int) Math.round(this.getCurrentHealth() - (amount * 0.8));
        if (newCurrentHealth < 0) {
            this.setCurrentHealth(0);
        } else {
            this.setCurrentHealth(newCurrentHealth);
        }
    }

    public void attack(Character character) {
        character.takeDamage(7);
    }
}