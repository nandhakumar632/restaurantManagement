package restaurant.controller;

import java.util.Scanner;

import restaurant.model.MenuItem;
import restaurant.service.MenuService;

public class MenuItemController {

    private Scanner sc;
    private MenuService menuService;

    public MenuItemController(Scanner sc, MenuService menuService) {
        this.sc = sc;
        this.menuService = menuService;
    }

    public void menuShow() {

        while (true) {
            System.out.println("Menu Management ");
            System.out.println("1. Add Menu");
            System.out.println("2. View All Menus");
            System.out.println("3. Update Menu");
            System.out.println("4. Delete Menu");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        MenuItem m = new MenuItem();

                        System.out.print("Enter Menu Id ");
                        m.setId(sc.nextInt());

                        System.out.print("Enter Menu Name ");
                        sc.nextLine();
                        m.setName(sc.nextLine());

                        menuService.addMenuItem(m);
                        break;

                    case 2:
                        menuService.viewAllMenuItems();
                        break;

                    case 3:
                        System.out.print("Enter Menu Id ");
                        int mid = sc.nextInt();

                        System.out.print("Enter New Menu Name ");
                        sc.nextLine();
                        String newName = sc.nextLine();

                        menuService.updateMenuItem(mid, newName);
                        break;

                    case 4:
                        System.out.print("Enter Menu Id ");
                        menuService.deleteMenuItem(sc.nextInt());
                        break;

                    case 5:
                        System.out.println("Back to Main Menu");
                        return;

                    default:
                        System.out.println("Invalid input");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
