package restaurant.controller;

import java.util.Scanner;

import restaurant.model.Restaurant;
import restaurant.service.RestaurantService;

public class RestaurantController {

    private Scanner sc;
    private RestaurantService restaurantService;

    public RestaurantController(Scanner sc, RestaurantService restaurantService) {
        this.sc = sc;
        this.restaurantService = restaurantService;
    }

    public void restaurantShow() {

        while (true) {
            System.out.println(" Restaurant Management ");
            System.out.println("1. Add Restaurant");
            System.out.println("2. View All Restaurants");
            System.out.println("3. Update Restaurant");
            System.out.println("4. Delete Restaurant");
            System.out.println("5. Assigning Menu to Restaurant");
            System.out.println("6. View Menu by Restaurant");
            System.out.println("7. Back");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        Restaurant r = new Restaurant();
                        System.out.print("Enter Restaurant Id ");
                        r.setId(sc.nextInt());

                        System.out.print("Enter Restaurant Name ");
                        sc.nextLine(); 
                        r.setName(sc.nextLine());

                        restaurantService.addRestaurant(r);
                        break;

                    case 2:
                        restaurantService.viewAllRestaurants();
                        break;

                    case 3:
                        System.out.print("Enter Restaurant Id ");
                        int rid = sc.nextInt();

                        System.out.print("Enter New Name ");
                        sc.nextLine();
                        String newName = sc.nextLine();

                        restaurantService.updateRestaurant(rid, newName);
                        break;

                    case 4:
                        System.out.print("Enter Restaurant Id ");
                        restaurantService.deleteRestaurant(sc.nextInt());
                        break;

                    case 5:
                        System.out.print("Enter Restaurant Id ");
                        int restaurantId = sc.nextInt();

                        System.out.print("Enter Menu Id ");
                        int menuId = sc.nextInt();

                        System.out.print("Enter Price ");
                        double price = sc.nextDouble();

                        System.out.print("Is Available ");
                        boolean available = sc.nextBoolean();

                        restaurantService.assignMenuToRestaurant(restaurantId, menuId, price, available);           
                        break;

                    case 6:
                        System.out.print("Enter Restaurant Id: ");
                        restaurantService.viewMenuByRestaurant(sc.nextInt());
                        break;

                    case 7:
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
