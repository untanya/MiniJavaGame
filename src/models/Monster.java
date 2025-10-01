package models;

public class Monster extends Character {
    public Monster(String name, int hp, int attack) {
        super(name, hp, attack);
    }

    @Override
    public void takeDamage(int dmg) {
        super.takeDamage(dmg);
        logger.combat(getName() + " growls in pain after taking damage!");
    }
}
