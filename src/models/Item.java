package models;

public class Item {
    private String name;
    private String description;
    private Effect effect;

    public Item(String name, String description, Effect effect) {
        this.name = name;
        this.description = description;
        this.effect = effect;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Effect getEffect() { return effect; }
    public void setEffect(Effect effect) { this.effect = effect; }

    // Method called when the object is "used"
    public void use() {
        if (effect != null) {
            effect.applyEffect();
        } else {
            System.out.println(STR."\{name} has no effect."); // fallback
        }
    }
}
