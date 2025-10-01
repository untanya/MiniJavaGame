package models;

import utils.Logger;

public abstract class Character {
    private final String name;
    private int hp;
    private final int attack;
    protected Logger logger = new Logger("assets/log.txt");

    public Character(String name, int hp, int attack) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
    }

    public void takeDamage(int dmg) {
        this.hp -= dmg;
        logger.combat(STR."\{this.name} takes \{dmg} damage (HP: \{this.hp}/\{getMaxHp()})");
    }

    public boolean isAlive() {
        return this.hp > 0;
    }

    public String status() {
        return STR."\{this.name} has now \{this.hp} HP";
    }

    // Getters / setters
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getAttack() { return attack; }
    public void setHp(int hp) { this.hp = hp; }

    public int getMaxHp() {
        return 100;
    }
}
