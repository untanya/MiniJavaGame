package models;

public class Effect {
    private String type;
    private int value;
    private Character target;

    public Effect(String type, int value, Character target) {
        this.type = type;
        this.value = value;
        this.target = target;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getValue() { return value; }
    public void setValue(int value) { this.value = value; }

    public Character getTarget() { return target; }
    public void setTarget(Character target) { this.target = target; }

    public static Effect getEffect(String type, int value, Character target) {
        return new Effect(type, value, target);
    }

    public void applyEffect() {
        switch (type) {
            case "heal" -> {
                int newHp = Math.min(target.getHp() + value, target.getMaxHp());
                target.setHp(newHp);
                target.logger.combat(STR."\{target.getName()} is healed by \{value} HP (HP: \{target.getHp()}/\{target.getMaxHp()})");
            }
            case "damage" -> {
                target.takeDamage(value);
                target.logger.combat(STR."\{target.getName()} suffers \{value} damage from an effect!");
            }
            default -> target.logger.error(STR."Unknown effect type: \{type}");
        }
    }
}
