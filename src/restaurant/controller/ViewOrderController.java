package restaurant.controller;

import java.util.Scanner;

import restaurant.service.OrderService;

public class ViewOrderController {

	private Scanner sc;
	private OrderService orderService;
	public ViewOrderController(Scanner sc, OrderService orderService) {
		this.sc=sc;
		this.orderService=orderService;
	}
	
	
	public void viewOrderShow() {
		 while (true) {
	            System.out.println("View Orders");
	            System.out.println("1. View All Orders");
	            System.out.println("2. View Orders by Customer");
	            System.out.println("3. View Orders by Restaurant");
	            System.out.println("4. Back");
	            System.out.print("Enter choice");

	            int choice = sc.nextInt();

	            try {
	                switch (choice) {

	                    case 1:
	                        orderService.viewAllOrders();
	                        break;

	                    case 2:
	                        System.out.print("Enter Customer Id");
	                        orderService.viewOrdersByCustomer(sc.nextInt());
	                        break;

	                    case 3:
	                        System.out.print("Enter Restaurant Id");
	                        orderService.viewOrdersByRestaurant(sc.nextInt());
	                        break;

	                    case 4:
	                    	System.out.println("Return to Main class");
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
