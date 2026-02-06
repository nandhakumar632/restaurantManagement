package restaurant.service;
import restaurant.exception.DuplicateIdException;
import restaurant.exception.ValidationException;
import restaurant.model.MenuItem;

public interface MenuService {

    void addMenuItem(MenuItem item)throws DuplicateIdException, ValidationException;
            
    void viewAllMenuItems();


    void updateMenuItem(int id, String newName)throws ValidationException;
            

    void deleteMenuItem(int id)throws ValidationException;
            
    MenuItem findMenuItemObject(int id);

   
}
