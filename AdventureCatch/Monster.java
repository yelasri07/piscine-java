import java.lang.*;

public class Monster extends Character {
    public Monster(String name, int maxHealth, Weapon weapon) {
        super(name, maxHealth, weapon);
    }

    public String toString() {
        if (this.getCurrentHealth() == 0) return String.format("%s is a monster and is dead. He has the weapon %s.", this.getName(), this.getWeapon().toString());
        return String.format("%s is a monster with %d HP. He has the weapon %s.", this.getName(), this.getCurrentHealth(), this.getWeapon().toString());
    }

    public void takeDamage(int amount) throws DeadCharacterException {
        if (this.getCurrentHealth() == 0) throw new DeadCharacterException(this);

        int newCurrentHealth = (int) Math.round(this.getCurrentHealth() - (amount * 0.8));
        if (newCurrentHealth <= 0) {
            this.setCurrentHealth(0);
        } else {
            this.setCurrentHealth(newCurrentHealth);
        }
    }

    public void attack(Character character) throws DeadCharacterException {
        if (this.getCurrentHealth() == 0) throw new DeadCharacterException(this);
        int damage = this.getWeapon() != null ? this.getWeapon().getDamage() : 7;
        character.takeDamage(damage);
        if (character.getCurrentHealth() == 0) throw new DeadCharacterException(character);
    }
}