public class Templar extends Character implements Healer, Tank {
    private final int healCapacity, shield;

    public Templar(String name, int maxHealth, int healCapacity, int shield, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    public int getHealCapacity() {
        return this.healCapacity;
    }

    public void heal(Character c) throws DeadCharacterException {
        if (this.getCurrentHealth() == 0) throw new DeadCharacterException(this);
        if (c.getCurrentHealth() == 0) throw new DeadCharacterException(c);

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
        if (this.getCurrentHealth() != 0) return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d. He has the weapon %s.", 
        this.getName(), this.getCurrentHealth(), this.healCapacity, this.shield, this.getWeapon().toString());
        return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP. He has the weapon %s.", 
        this.getName(), this.shield, this.healCapacity, this.getWeapon().toString());
    }

    public void takeDamage(int amount) throws DeadCharacterException {
        if (this.getCurrentHealth() == 0) throw new DeadCharacterException(this);

        int newCurrentHealth = this.getCurrentHealth() - (amount - this.shield < 0 ? 0 : amount - this.shield);
        if (newCurrentHealth <= 0) {
            this.setCurrentHealth(0);
            throw new DeadCharacterException(this);
        } else {
            this.setCurrentHealth(newCurrentHealth);
        }

        if (this.getCurrentHealth() == 0) throw new DeadCharacterException(this);
    }

    public void attack(Character character) throws DeadCharacterException {
        this.heal(this);
        int damage = this.getWeapon() != null ? this.getWeapon().getDamage() : 6;
        character.takeDamage(damage);
    }
}