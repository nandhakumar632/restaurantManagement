package restaurant.service;

import restaurant.exception.ValidationException;
import restaurant.model.Order;

public interface OrderService {

    void placeOrder(Order order) throws ValidationException;

    void viewAllOrders();
            
    void viewOrdersByCustomer(int customerId)throws ValidationException;
            

    void viewOrdersByRestaurant(int restaurantId)throws ValidationException;
    
    
    double calculateTotalAmount(Order order) throws ValidationException;
    
    void cancelOrder(int orderId) throws ValidationException;


         
}
