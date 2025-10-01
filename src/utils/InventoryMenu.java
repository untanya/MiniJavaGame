package utils;

import models.Item;
import java.util.List;
import java.util.Scanner;

public class InventoryMenu {
    private final Scanner input = new Scanner(System.in);

    public int show(List<Item> inventory) {
        System.out.println("=== Inventory Menu ===");

        if (inventory.isEmpty()) {
            System.out.println("Your inventory is empty!");
            return -1;
        }

        for (int i = 0; i < inventory.size(); i++) {
            System.out.println(STR."\{i + 1}. \{inventory.get(i).getName()}");
        }
        System.out.println("0. Cancel");

        String choice = input.nextLine();

        try {
            int index = Integer.parseInt(choice);

            if (index == 0) return 0;
            if (index > 0 && index <= inventory.size()) {
                return index - 1;
            }
            return -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
