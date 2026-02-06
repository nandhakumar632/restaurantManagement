package restaurant.controller;

import java.util.Scanner;

import restaurant.model.Order;
import restaurant.service.OrderService;
import restaurant.service.RestaurantService;

public class PlaceOrderController {

    private Scanner sc;
    private OrderService orderService;
    private RestaurantService restaurantService;

    public PlaceOrderController(Scanner sc,OrderService orderService,RestaurantService restaurantService) {
                        
        this.sc = sc;
        this.orderService = orderService;
        this.restaurantService = restaurantService;
    }

    public void placeOrderShow() {

        try {
            Order o = new Order();

            System.out.print("Enter Customer ID: ");
            o.setCustomerId(sc.nextInt());

            System.out.print("Enter Restaurant ID: ");
            int restaurantId = sc.nextInt();
            o.setRestaurantId(restaurantId);

            System.out.println("Available menu for this restaurant");
            restaurantService.viewMenuByRestaurant(restaurantId);

            System.out.print("How many items order ");
            int count = sc.nextInt();

            for (int i = 1; i <= count; i++) {
                System.out.print("Enter Menu ID " + i );
                o.addMenuItem(sc.nextInt());
            }


            while (true) {
                System.out.print("Please YES to payment");
                String choice = sc.next();

                if (choice.equalsIgnoreCase("yes")) {
                    orderService.placeOrder(o);
                    break;
                } else {
                    System.out.println("Payment failed wallet payment is importamnt to place the order");
                        
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
