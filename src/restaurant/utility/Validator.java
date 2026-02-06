package restaurant.utility;

import restaurant.exception.ValidationException;

public class Validator {


    public static void validateId(int id) throws ValidationException {
        if (id <= 0) {
            throw new ValidationException("ID must be positive number");
        }
    }

 
    public static void validateName(String name) throws ValidationException {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Name cannot be empty");
        }
        if (name.length() < 2) {
            throw new ValidationException("Name must have at least 2 characters");
        }
        if (name.matches("[0-9]+")) {
            throw new ValidationException("Name cannot contain only numbers");
        }
    }


    public static void validatePhone(String phone) throws ValidationException {
        if (phone == null || phone.trim().isEmpty()) {
            throw new ValidationException("Phone number cannot be empty");
        }
        if (!phone.matches("[0-9]+")) {
            throw new ValidationException("Phone number must contain only digits");
        }
        if (phone.length() != 10) {
            throw new ValidationException("Phone number must be exactly 10 digits");
        }
    }


    public static void validateEmail(String email) throws ValidationException {
        if (email == null || email.trim().isEmpty()) {
            throw new ValidationException("Email cannot be empty");
        }
        if (!email.contains("@") || !email.contains(".")) {
            throw new ValidationException("Invalid email format");
        }
    }


    public static void validateAge(int age) throws ValidationException {
        if (age <= 0 || age > 100) {
            throw new ValidationException("Age must be between 1 and 100");
        }
    }


    public static void validatePrice(double price) throws ValidationException {
        if (price <= 0) {
            throw new ValidationException("Price must be greater than zero");
        }
    }


   
}
