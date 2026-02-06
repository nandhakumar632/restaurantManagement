package restaurant.service;

import java.util.ArrayList;

import restaurant.exception.DuplicateIdException;
import restaurant.exception.ValidationException;
import restaurant.model.Customer;
import restaurant.utility.Validator;

public class CustomerServiceImpl implements CustomerService {

    private ArrayList<Customer> customers = new ArrayList<>();

    @Override
    public void addCustomer(Customer c) throws DuplicateIdException, ValidationException {
           
        Validator.validateId(c.getId());
        Validator.validateName(c.getName());
        Validator.validatePhone(c.getPhone());
        Validator.validateEmail(c.getEmail());

 
        for (Customer cust : customers) {
            if (cust.getId() == c.getId()) {
                throw new DuplicateIdException("Customer Id already exist");
            }
        }

        customers.add(c);
        System.out.println("Customer added successfully!");
    }

    @Override
    public void viewAllCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers are there");
            return;
        }
        
        
        for (Customer c : customers) {
            System.out.println(
                c.getId() + "|" +c.getName() + "|" + c.getWalletAmount() + "|" + c.getEmail());

        }
    }

    @Override
    public void getCustomerById(int id) throws ValidationException {
           
        Validator.validateId(id);

        for (Customer c : customers) {
            if (c.getId() == id) {
                System.out.println( "Id: " + c.getId() +  ", Name: " + c.getName() + ", Phone: " + c.getPhone() +", Email: " + c.getEmail() +  ", Age: " + c.getAge() +", Gender: " + c.getGender() + ", Address: " + c.getAddress() );
                return;
            }
        }

        System.out.println("Customer not found");
    }

    @Override
    public void updateCustomer(int id,String newName,String newPhone, int newAge, String newEmail,  String newGender, String newAddress) throws ValidationException {
                               
        Validator.validateId(id);
        Validator.validateName(newName);
        Validator.validatePhone(newPhone);
        Validator.validateEmail(newEmail);

        for (Customer c : customers) {
            if (c.getId() == id) {
                c.setName(newName);
                c.setPhone(newPhone);
                c.setAge(newAge);
                c.setEmail(newEmail);
                c.setGender(newGender);
                c.setAddress(newAddress);
                System.out.println("Customer updated successfulyyy");
                return;
            }
        }

        System.out.println("Customer not found");
    }

    @Override
    public void deleteCustomer(int id)
            throws ValidationException {

        Validator.validateId(id);

        for (Customer c : customers) {
            if (c.getId() == id) {
                customers.remove(c);
                System.out.println("Customer deleted successfully!");
                return;
            }
        }

        System.out.println("Customer not found.");
    }

    
    @Override
    public void topUpWallet(int customerId, double amount) throws ValidationException {
           

        Validator.validateId(customerId);

        if (amount <= 0) {
            throw new ValidationException("Top up amount must be positive");
        }

        Customer customer = findCustomerObject(customerId);
        if (customer == null) {
            throw new ValidationException("Customer not found");
        }

        double oldBalance = customer.getWalletAmount();
        customer.setWalletAmount(oldBalance + amount);

        System.out.println("Wallet top up successfully");
        System.out.println("Old Balance wallet: " + oldBalance);
        System.out.println("Added wallet now: " + amount);
        System.out.println("New Balance wallet now: " + customer.getWalletAmount());
    }


    @Override
    public Customer findCustomerObject(int id) {

        for (Customer c : customers) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
}
