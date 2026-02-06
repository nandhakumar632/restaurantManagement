package restaurant.service;

import java.util.ArrayList;
import restaurant.exception.DuplicateIdException;
import restaurant.exception.ValidationException;
import restaurant.model.MenuItem;
import restaurant.utility.Validator;

public class MenuServiceImpl implements MenuService {

    private ArrayList<MenuItem> menuItems = new ArrayList<>();
   
    @Override
    public void addMenuItem(MenuItem item)throws DuplicateIdException, ValidationException {
            

        Validator.validateId(item.getId());
        Validator.validateName(item.getName());
    

        
        for (MenuItem m : menuItems) {
            if (m.getId() == item.getId()) {
                throw new DuplicateIdException("Menu item ID already exists!");
            }
        }

        menuItems.add(item);
        System.out.println("Menu item added successfully!");
    }

    @Override
    public void viewAllMenuItems() {

        if (menuItems.isEmpty()) {
            System.out.println("No menu items available.");
            return;
        }

        for (MenuItem m : menuItems) {
            System.out.println(m.getId() + "|" +  m.getName());
  
        }
    }


    @Override
    public void updateMenuItem(int id, String newName)
            throws ValidationException {

        Validator.validateId(id);
        Validator.validateName(newName);
 

        for (MenuItem m : menuItems) {
            if (m.getId() == id) {
                m.setName(newName);
                System.out.println("Menu updated successfully");
                return;
            }
        }

        System.out.println("Menu item not found.");
    }

    @Override
    public void deleteMenuItem(int id)
            throws ValidationException {

        Validator.validateId(id);

        for (MenuItem m : menuItems) {
            if (m.getId() == id) {
                menuItems.remove(m);
                System.out.println("Menu item deleted successfully!");
                return;
            }
        }

        System.out.println("Menu item not found.");
    }

   
    @Override
    public MenuItem findMenuItemObject(int id) {

        for (MenuItem m : menuItems) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    
}
