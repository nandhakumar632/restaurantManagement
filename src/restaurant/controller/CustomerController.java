package restaurant.controller;

import java.util.Scanner;

import restaurant.model.Customer;
import restaurant.service.CustomerService;
import restaurant.service.OrderService;

public class CustomerController {

    private Scanner sc;
    private CustomerService customerService;
    private OrderService  orderService;

    public CustomerController(Scanner sc, CustomerService customerService ,OrderService  orderService ) {
        this.sc = sc;
        this.customerService = customerService;
        this.orderService=orderService;
       
    }

    public void customerShow() {

        while (true) {
            System.out.println("Customer Management");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Top up Wallet");
            System.out.println("6. Cancel Order");
            System.out.println("7. Back");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        Customer c = new Customer();

                        System.out.print("Enter Id ");
                        c.setId(sc.nextInt());

                        System.out.print("Enter Name ");
                        sc.nextLine();
                        c.setName(sc.nextLine());

                        System.out.print("Enter Phone ");
                        c.setPhone(sc.next());

                        System.out.print("Enter Age ");
                        c.setAge(sc.nextInt());

                        System.out.print("Enter Email ");
                        c.setEmail(sc.next());

                        System.out.print("Enter Gender ");
                        c.setGender(sc.next());

                        System.out.print("Enter Address ");
                        sc.nextLine();
                        c.setAddress(sc.nextLine());

                        System.out.print("Enter wallet amount ");
                        c.setWalletAmount(sc.nextDouble());

                        customerService.addCustomer(c);
                        break;

                    case 2:
                        customerService.viewAllCustomers();
                        break;

                    case 3:
                        System.out.print("Enter Customer Id ");
                        int cid = sc.nextInt();

                        System.out.print("Enter New Name ");
                        sc.nextLine();
                        String n = sc.nextLine();

                        System.out.print("Enter New Phone ");
                        String p = sc.next();

                        System.out.print("Enter New Age ");
                        int a = sc.nextInt();

                        System.out.print("Enter New Email ");
                        String e = sc.next();

                        System.out.print("Enter New Gender ");
                        String g = sc.next();

                        System.out.print("Enter New Address ");
                        sc.nextLine();
                        String ad = sc.nextLine();

                        customerService.updateCustomer(cid, n, p, a, e, g, ad);
                        break;

                    case 4:
                        System.out.print("Enter customer Id ");
                        customerService.deleteCustomer(sc.nextInt());
                        break;

                    case 5:
                        System.out.print("Enter customer Id ");
                        int id = sc.nextInt();

                        System.out.print("Enter top up  amount ");
                        double amount = sc.nextDouble();

                        customerService.topUpWallet(id, amount);
                        break;
                        
                    case 6:
                        System.out.print("Enter Order Id to cancel: ");
                        int orderId = sc.nextInt();

                        orderService.cancelOrder(orderId);
                        break;

                    case 7:
                        return;

                    default:
                        System.out.println("Invalid input");
                }

            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}
