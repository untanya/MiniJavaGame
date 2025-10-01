package models;

import utils.InventoryMenu;
import java.util.ArrayList;
import java.util.List;

public class Hero extends Character {
    private List<Item> inventory = new ArrayList<>();
    private Item equipedItem = null;
    private final int maxInventorySize = 5;

    public Hero(String name, int hp, int attack) {
        super(name, hp, attack);
    }

    public void heal(int amount) {
        int currentHp = this.getHp();
        this.setHp(Math.min(currentHp + amount, getMaxHp()));
        logger.combat(this.getName() + " heals for " + amount +
                " HP (HP: " + getHp() + "/" + getMaxHp() + ")");
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public boolean addItem(Item newItem) {
        if (inventory.size() >= maxInventorySize) {
            logger.info("Inventory full! Do you want to drop an item to take " + newItem.getName() + "?");

            InventoryMenu invMenu = new InventoryMenu();
            int indexToDrop = invMenu.show(inventory);

            if (indexToDrop > -1) {
                Item removed = inventory.remove(indexToDrop);
                logger.info("You dropped " + removed.getName() +
                        " and picked up " + newItem.getName());
                inventory.add(newItem);
                return true;
            } else {
                logger.info("You decided not to take " + newItem.getName());
                return false;
            }
        }

        inventory.add(newItem);
        logger.info(newItem.getName() + " added to inventory.");
        return true;
    }

    public void removeItem(Item item) {
        this.inventory.remove(item);
        logger.info(item.getName() + " removed from inventory.");
    }

    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }

    public void useItem(Item item) {
        if (inventory.contains(item)) {
            logger.combat(getName() + " uses " + item.getName());
            item.use();
            inventory.remove(item);
        } else {
            logger.error("This item is not in your inventory!");
        }
    }
}
