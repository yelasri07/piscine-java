public class Sorcerer extends Character implements Healer {
    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
    }

    public int getHealCapacity() {
        return this.healCapacity;
    }

    public void heal(Character c) throws DeadCharacterException {
        if (this.getCurrentHealth() == 0) throw new DeadCharacterException(this);
        if (c.getCurrentHealth() == 0) throw new DeadCharacterException(c);

        int maxHealth = c.getMaxHealth();
        c.setCurrentHealth(c.getCurrentHealth() + this.healCapacity);
        if (c.getCurrentHealth() > maxHealth) c.setCurrentHealth(maxHealth);
    }

    @Override
    public String toString() {
        if (this.getCurrentHealth() != 0) return String.format("%s is a sorcerer with %d HP. It can heal %d HP. He has the weapon %s.", 
        this.getName(), this.getCurrentHealth(), this.healCapacity, this.getWeapon().toString());
        return String.format("%s is a dead sorcerer. So bad, it could heal %d HP. He has the weapon %s.", this.getName(), this.healCapacity, this.getWeapon().toString());
    }

    public void takeDamage(int amount) throws DeadCharacterException {
            System.out.println("=>>> hello");
            System.out.println(amount);
            System.out.println(this.getCurrentHealth());
        if (this.getCurrentHealth() == 0) throw new DeadCharacterException(this);

        int newCurrentHealth = this.getCurrentHealth() - amount;
        if (newCurrentHealth <= 0) {
            this.setCurrentHealth(0);
            throw new DeadCharacterException(this);
        } else {
            this.setCurrentHealth(newCurrentHealth);
        }
    }

    public void attack(Character character) throws DeadCharacterException {
        this.heal(this);
        int damage = this.getWeapon() != null ? this.getWeapon().getDamage() : 10;
        character.takeDamage(damage);
    }
}