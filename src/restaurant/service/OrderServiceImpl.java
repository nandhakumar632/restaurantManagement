package restaurant.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import restaurant.exception.ValidationException;
import restaurant.model.Customer;
import restaurant.model.MenuItem;
import restaurant.model.Order;
import restaurant.model.Restaurant;
import restaurant.utility.Validator;

public class OrderServiceImpl implements OrderService {

    private ArrayList<Order> orders = new ArrayList<>();

    private CustomerService customerService;
    private RestaurantService restaurantService;
    private MenuService menuService;

    private static int orderCounter = 1000;
    public OrderServiceImpl(CustomerService customerService,RestaurantService restaurantService, MenuService menuService) {                   
        this.customerService = customerService;
        this.restaurantService = restaurantService;
        this.menuService = menuService;
    }

    @Override
    public void placeOrder(Order order) throws ValidationException {

        orderCounter++;
        order.setOrderId(orderCounter);

        Validator.validateId(order.getCustomerId());
        Validator.validateId(order.getRestaurantId());

        Customer customer = customerService.findCustomerObject(order.getCustomerId());
              
        if (customer == null) {
            throw new ValidationException("Invalid customer ID");
        }

        Restaurant restaurant =restaurantService.findRestaurantObject(order.getRestaurantId());
                
        if (restaurant == null) {
            throw new ValidationException("Invalid restaurant ID");
        }

        double total = 0;

        for (int menuId : order.getMenuItemIds()) {

            MenuItem menu = menuService.findMenuItemObject(menuId);
            if (menu == null) {
                throw new ValidationException("Menu Id not found");
            }

            Double price = restaurant.getMenuPrice(menuId);
            if (price == null) {
                throw new ValidationException("Menu not served by this restaurant");
                    
            }

            Boolean available = restaurant.isMenuAvailable(menuId);
            if (available == null || !available) {
                throw new ValidationException("Menu is not available");
            }

            total = total + price;
        }

        double walletBalance = customer.getWalletAmount();

        if (walletBalance < total) {
            double r = total - walletBalance;
            throw new ValidationException( "Insufficient wallet amount "+ " Current wallet: " + walletBalance +" Order amount: " + total  +" Please top up wallet at this amount" + r);   

        }


        customer.setWalletAmount(walletBalance - total);

 
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        order.setOrderDateTime(now.format(formatter));

        order.setTotalAmount(total);
        order.setOrderStatus("ORDER PLACED");

        orders.add(order);

 
        System.out.println("Order placed successfully");
        System.out.println("Order Id        :" + order.getOrderId());
        System.out.println("Customer        :" + customer.getName());
        System.out.println("Restaurant      :" + restaurant.getName());
        System.out.println("Order Date-Time :" + order.getOrderDateTime());
        System.out.println("Total Bill      :" + total);
        System.out.println("Wallet Left     :" + customer.getWalletAmount());
    }

    @Override
    public void cancelOrder(int orderId) throws ValidationException {


        Order orderToCancel = null;

        for (Order o : orders) {
            if (o.getOrderId() == orderId) {
                orderToCancel = o;
                break;
            }
        }


        if (orderToCancel == null) {
            throw new ValidationException("Order not found");
        }


        if ("CANCELLED".equalsIgnoreCase(orderToCancel.getOrderStatus())) {
            throw new ValidationException("Order is already cancelled");
        }

        Customer customer = customerService.findCustomerObject(orderToCancel.getCustomerId());
               

        if (customer == null) {
            throw new ValidationException("Customer not found for this order");
        }


        double refundAmount = orderToCancel.getTotalAmount();
        customer.setWalletAmount(customer.getWalletAmount() + refundAmount);


        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

                
        orderToCancel.setCancelDateTime(now.format(formatter));
        orderToCancel.setOrderStatus("CANCELLED");

        
        System.out.println("Order cancelled successfully");
        System.out.println("Order Id        :" + orderId);
        System.out.println("Refund Amount   :" + refundAmount);
        System.out.println("Refunded Wallet :" + customer.getWalletAmount());
        System.out.println("Cancelled At    :" + orderToCancel.getCancelDateTime());
    }


    @Override
    public void viewAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found");
            return;
        }
        for (Order o : orders) {
            printOrder(o);
        }
    }

    @Override
    public void viewOrdersByCustomer(int customerId) throws ValidationException {
           

        Validator.validateId(customerId);

        boolean found = false;
        for (Order o : orders) {
            if (o.getCustomerId() == customerId) {
                printOrder(o);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No orders for this customer");
        }
    }

    @Override
    public void viewOrdersByRestaurant(int restaurantId)throws ValidationException {
       

        Validator.validateId(restaurantId);

        boolean found = false;
        for (Order o : orders) {
            if (o.getRestaurantId() == restaurantId) {
                printOrder(o);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No orders for this restaurant");
        }
    }

    private void printOrder(Order o) {
    	
    	
    	Customer customer = customerService.findCustomerObject(o.getCustomerId());
        Restaurant restaurant =restaurantService.findRestaurantObject(o.getRestaurantId());
                
        System.out.println("Order id        :" + o.getOrderId());
        System.out.println("Customer        :" + customer.getName());
        System.out.println("Restaurant      : "+restaurant.getName());                 
        System.out.println("Restaurant id   :" + o.getRestaurantId());
        System.out.println("Menu items      : " + getMenuNames(o));
        System.out.println("Total amount    :" + o.getTotalAmount());
        System.out.println("Status          :" + o.getOrderStatus());
        System.out.println("Order Date Time :" + o.getOrderDateTime());
        
        if ("CANCELLED".equalsIgnoreCase(o.getOrderStatus())) {
            System.out.println("Cancelled Date Time: " + o.getCancelDateTime());
        }


    }


    @Override
    public double calculateTotalAmount(Order order) throws ValidationException {

        Restaurant restaurant =restaurantService.findRestaurantObject(order.getRestaurantId());

                
        if (restaurant == null) {
            throw new ValidationException("Invalid restaurant ID");
        }

        double total = 0;

        for (int menuId : order.getMenuItemIds()) {

            MenuItem menu = menuService.findMenuItemObject(menuId);
            if (menu == null) {
                throw new ValidationException("Menu ID not found");
            }

            Double price = restaurant.getMenuPrice(menuId);
            if (price == null) {
                throw new ValidationException( "Menu is not served by this restaurant");
                       
            }

            Boolean available = restaurant.isMenuAvailable(menuId);
            if (available == null || !available) {
                throw new ValidationException("Menu is not available");
            }

            total=total + price;
        }

        return total;
    }
    
    
    
    private String getMenuNames(Order order) {

        StringBuilder sb = new StringBuilder("[");
        boolean first = true;

        for (int menuId : order.getMenuItemIds()) {

            MenuItem menu = menuService.findMenuItemObject(menuId);

            if (menu != null) {
                if (!first) {
                    sb.append(", ");
                }
                sb.append(menu.getName());
                first = false;
            }
        }

        sb.append("]");
        return sb.toString();
    }

}