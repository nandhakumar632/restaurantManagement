package restaurant.service;

import restaurant.exception.DuplicateIdException;
import restaurant.exception.ValidationException;
import restaurant.model.Customer;

public interface CustomerService {

    void addCustomer(Customer c)throws DuplicateIdException, ValidationException;
            
    void viewAllCustomers();

    void getCustomerById(int id) throws ValidationException;
           

    void updateCustomer(int id,String newName, String newPhone, int newAge,String newEmail,String newGender,String newAddress) throws ValidationException;
                        

    void deleteCustomer(int id)throws ValidationException;
            

    Customer findCustomerObject(int id);
    
    void topUpWallet(int customerId, double amount) throws ValidationException;

}
