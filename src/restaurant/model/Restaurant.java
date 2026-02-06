package restaurant.model;


import java.util.HashMap;
import java.util.Map;

public class Restaurant {

    private int id;
    private String name;  
    private Map<Integer, Double> menuPriceMap = new HashMap<>();
    private Map<Integer, Boolean> menuAvailabilityMap = new HashMap<>();

  
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

   
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }


    public void addMenu(int menuId, double price, boolean available) {
        menuPriceMap.put(menuId, price);
        menuAvailabilityMap.put(menuId, available);
    }


    public Double getMenuPrice(int menuId) {
        return menuPriceMap.get(menuId);
    }


    public Boolean isMenuAvailable(int menuId) {
        return menuAvailabilityMap.get(menuId);
    }


    public Map<Integer, Double> getMenuPriceMap() {
        return menuPriceMap;
    }
}

