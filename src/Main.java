import models.Effect;
import models.Hero;
import models.Item;
import models.Monster;
import utils.InventoryMenu;
import utils.LogReader;
import utils.Logger;
import utils.Menu;

import java.util.*;
import java.nio.file.Paths;

public class Main {
    static Logger logger = new Logger("src/assets/log.txt");
    private static final Random random = new Random();
    private static final Scanner scanner = new Scanner(System.in);

    // Loot table: list of possible items
    private static final List<Item> lootTable = new ArrayList<>();

    static {
        // Items for the loot system
        lootTable.add(new Item("Potion", "Heals 20 HP", null));
        lootTable.add(new Item("Super Potion", "Heals 50 HP", null));
        lootTable.add(new Item("Bomb", "Deals 15 damage", null));
        lootTable.add(new Item("Elixir", "Restores full HP", null));
    }

    public static void main(String[] args) {
        Hero hero = new Hero("Arthur", 100, 10);
        Monster monster = new Monster("Danielius", 50, 5);
        Menu menu = new Menu();
        InventoryMenu inventoryMenu = new InventoryMenu();

        // Pre-fill hero with some items
        hero.addItem(new Item("Potion", "Heals 20 HP", new Effect("heal", 20, hero)));
        hero.addItem(new Item("Bomb", "Deals 15 damage", new Effect("damage", 15, monster)));

        // Battle loop
        while (hero.isAlive() && monster.isAlive()) {
            int choice = menu.getChoice();

            switch (choice) {
                case 1 -> {
                    logger.combat(STR."\{hero.getName()} attacks \{monster.getName()} for \{hero.getAttack()} damage");
                    monster.takeDamage(hero.getAttack());
                }
                case 2 -> hero.heal(20);
                case 3 -> {
                    int itemIndex = inventoryMenu.show(hero.getInventory());
                    if (itemIndex >= 0 && itemIndex < hero.getInventory().size()) {
                        hero.useItem(hero.getInventory().get(itemIndex));
                    } else {
                        logger.info("No item used.");
                    }
                }
                case 4 -> logger.combat(hero.getName() + " waits...");
                default -> logger.error("Invalid choice, turn skipped!");
            }

            if (monster.isAlive()) {
                logger.combat(STR."\{monster.getName()} attacks \{hero.getName()} for \{monster.getAttack()} damage");
                hero.takeDamage(monster.getAttack());
            }

            logger.info(hero.status());
            logger.info(monster.status());
            logger.info("------");

            // 🎲 Loot chance (20%)
            if (random.nextDouble() < 0.2) {
                Item foundItem = getRandomLoot(hero, monster);
                logger.info(STR."You found an item: \{foundItem.getName()} (\{foundItem.getDescription()})");
                System.out.print("Do you want to pick it up? (y/n): ");
                String answer = scanner.nextLine();

                if (answer.equalsIgnoreCase("y")) {
                    hero.addItem(foundItem);
                } else {
                    logger.info(STR."\{hero.getName()} decided to leave the \{foundItem.getName()} behind.");
                }
            }
        }

        // End of battle
        if (hero.isAlive()) {
            logger.combat(STR."\{hero.getName()} won the battle!");
        } else {
            logger.combat(STR."\{monster.getName()} won the battle!");
        }

        // Display full combat log at the end
        LogReader reader = new LogReader("assets/log.txt");
        logger.info("=== Combat log ===");
        reader.readAll();
    }

    // Return a random loot item with proper effect depending on type
    private static Item getRandomLoot(Hero hero, Monster monster) {
        Item baseItem = lootTable.get(random.nextInt(lootTable.size()));

        return switch (baseItem.getName()) {
            case "Potion" -> new Item("Potion", baseItem.getDescription(), new Effect("heal", 20, hero));
            case "Super Potion" -> new Item("Super Potion", baseItem.getDescription(), new Effect("heal", 50, hero));
            case "Bomb" -> new Item("Bomb", baseItem.getDescription(), new Effect("damage", 15, monster));
            case "Elixir" -> new Item("Elixir", baseItem.getDescription(), new Effect("heal", hero.getMaxHp(), hero));
            default -> baseItem;
        };
    }
}
