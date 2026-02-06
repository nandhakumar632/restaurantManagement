package restaurant.service;

import java.util.ArrayList;
import java.util.Map;

import restaurant.exception.DuplicateIdException;
import restaurant.exception.ValidationException;
import restaurant.model.MenuItem;
import restaurant.model.Restaurant;
import restaurant.utility.Validator;


public class RestaurantServiceImpl implements RestaurantService {

	private MenuService menuService; 

 
    public RestaurantServiceImpl(MenuService menuService) {
        this.menuService = menuService;
    }
    private ArrayList<Restaurant> restaurants = new ArrayList<>();

    @Override
    public void addRestaurant(Restaurant r) throws DuplicateIdException, ValidationException {

        Validator.validateId(r.getId());
        Validator.validateName(r.getName());

     
        for (Restaurant res : restaurants) {
            if (res.getId() == r.getId()) {
                throw new DuplicateIdException("Restaurant Id already exist");
            }
        }

        restaurants.add(r);
        System.out.println("Restaurant added successfully");
    }

    @Override
    public void viewAllRestaurants() {

        if (restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }

        for (Restaurant r : restaurants) {
            System.out.println(r.getId() + "|" + r.getName());
        }
    }

    @Override
    public void viewMenuByRestaurant(int restaurantId)throws ValidationException {

        Restaurant restaurant = findRestaurantObject(restaurantId);
        
        if (restaurant == null) {
            System.out.println("Restaurant not found");
            return;
        }

        Map<Integer, Double> priceMap = restaurant.getMenuPriceMap();

        if (priceMap.isEmpty()) {
        	
            System.out.println("no menu are assigned to the restaurant");
            return;
        }
       
        System.out.println("Id | Menuname | Price | Availability or not");

        for (Integer menuId : priceMap.keySet()) {

            MenuItem menu = menuService.findMenuItemObject(menuId);
            if (menu == null) {
                throw new ValidationException("Invalid menu Id");
            }
            
            double price = restaurant.getMenuPrice(menuId);
            boolean available = restaurant.isMenuAvailable(menuId);

            System.out.println(menuId + "|" +menu.getName() + "|" + price + "|" + (available ? "available" : "not available") );
                 
        }
    }

    
    
    @Override
    public void getRestaurantById(int id)throws ValidationException {
            

        Validator.validateId(id);

        for (Restaurant r : restaurants) {
            if (r.getId() == id) {
                System.out.println("Restaurant id" + r.getId());
                System.out.println("Restaurant Name: " + r.getName());
                return;
            }
        }

        System.out.println("Restaurant not found");
    }

    @Override
    public void updateRestaurant(int id, String newName) throws ValidationException {
           
        Validator.validateId(id);
        Validator.validateName(newName);

        for (Restaurant r : restaurants) {
            if (r.getId() == id) {
                r.setName(newName);
                System.out.println("Restaurant updated successfully");
                return;
            }
        }

        System.out.println("Restaurant not found.");
    }

    @Override
    public void deleteRestaurant(int id)throws ValidationException {

        Validator.validateId(id);

        for (Restaurant r : restaurants) {
            if (r.getId() == id) {
                restaurants.remove(r);
                System.out.println("Restaurant deleted successfully");
                return;
            }
        }

        System.out.println("Restaurant not found.");
    }


    public Restaurant findRestaurantObject(int id) {

        for (Restaurant r : restaurants) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    @Override
    public void assignMenuToRestaurant(int restaurantId,int menuId,double price, boolean available)throws ValidationException {
                            
        Restaurant restaurant = findRestaurantObject(restaurantId);      
        if (restaurant == null) {
            throw new ValidationException("Restaurant not found");
        }

        
        MenuItem menu = menuService.findMenuItemObject(menuId);
        if (menu == null) {
            throw new ValidationException("Menu not found");
        }

        
        restaurant.addMenu(menuId, price, available);
        System.out.println("Menu " + menu.getName() +"assigned to restaurant " + restaurant.getName());
            
            
      
    }
    
   
}