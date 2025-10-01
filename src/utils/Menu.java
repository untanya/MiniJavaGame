package utils;

import java.util.Scanner;

public class Menu {
    private final Scanner input = new Scanner(System.in);

    public int getChoice() {
        System.out.println("""
            What will be your action ?
            1. Attack !
            2. Heal !
            3. Check Inventory !
            4. Stay Still !
            """);

        try {
            int choice = Integer.parseInt(input.nextLine());
            return switch (choice) {
                case 1, 2, 3, 4 -> choice;
                default -> -1;
            };
        } catch (NumberFormatException e) {
            return -1;
        }
    }

}
