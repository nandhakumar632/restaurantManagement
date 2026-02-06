package restaurant.service;

import restaurant.exception.DuplicateIdException;

import restaurant.exception.ValidationException;

import restaurant.model.Restaurant;

public interface RestaurantService {

    void addRestaurant(Restaurant r) throws DuplicateIdException, ValidationException;
          
    
    void viewAllRestaurants();
    
    void viewMenuByRestaurant(int restaurantId)throws ValidationException;


    void getRestaurantById(int id) throws ValidationException;
           

    void updateRestaurant(int id, String newName) throws ValidationException;
           

    void deleteRestaurant(int id) throws ValidationException;
           

    Restaurant findRestaurantObject(int id);
    
    
    void assignMenuToRestaurant(int restaurantId, int menuId, double price,boolean available)throws ValidationException;
           
           
            
}
