package restaurant.app;

import java.util.Scanner;
import restaurant.controller.CustomerController;
import restaurant.controller.MenuItemController;
import restaurant.controller.PlaceOrderController;
import restaurant.controller.RestaurantController;
import restaurant.controller.ViewOrderController;
import restaurant.service.CustomerService;
import restaurant.service.CustomerServiceImpl;
import restaurant.service.MenuService;
import restaurant.service.MenuServiceImpl;
import restaurant.service.OrderService;
import restaurant.service.OrderServiceImpl;
import restaurant.service.RestaurantService;
import restaurant.service.RestaurantServiceImpl;

public class RestaurantApp {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
      
        MenuService menuService = new MenuServiceImpl();
        RestaurantService restaurantService = new RestaurantServiceImpl(menuService);
        CustomerService customerService = new CustomerServiceImpl();
        OrderService orderService = new OrderServiceImpl(customerService, restaurantService, menuService);
        
        
        RestaurantController restaurantController=new RestaurantController(sc,restaurantService);
        
        MenuItemController menuItemController = new MenuItemController(sc,menuService);
        
        CustomerController customerController=new CustomerController(sc,customerService,orderService);
        
        PlaceOrderController placeOrderController=new PlaceOrderController(sc,orderService,restaurantService);
        
        ViewOrderController viewOrderController = new ViewOrderController(sc,orderService);


        while (true) {

            System.out.println("RESTAURANT MANAGEMENTSYSTEM");
            System.out.println("1. Restaurant Management");
            System.out.println("2. Menu Management");
            System.out.println("3. Customer Management");
            System.out.println("4. Place Order");
            System.out.println("5. View Orders");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                	restaurantController.restaurantShow();
                    break;

                case 2:
                	menuItemController.menuShow();
                    break;

                case 3:
                	customerController.customerShow();
                    break;

                case 4:
                	placeOrderController.placeOrderShow();
                    break;

                case 5:
                	viewOrderController.viewOrderShow();
                    break;

                case 6:
                    System.out.println("you are exiting");
                    System.exit(0);

                default:
                    System.out.println("Invalid input");
            }
        }
    }
		
		
	}
	
