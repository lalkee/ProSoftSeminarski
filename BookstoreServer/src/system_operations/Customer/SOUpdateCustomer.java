/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Customer;

import system_operations.Receipt.*;
import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.Customer;
import domain.Receipt;
import java.util.List;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOUpdateCustomer extends AbstractSystemOperation {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot update a null Customer.");
        }

        if (!(domainObject instanceof Customer)) {
            throw new Exception("Invalid object type. Expected Customer.");
        }

        Customer customer = (Customer) domainObject;

        if (customer.getIdCustomer() <= 0) {
            throw new Exception("Invalid Customer ID. Cannot update.");
        }

        if (customer.getFirstName() == null || customer.getFirstName().trim().isEmpty()) {
            throw new Exception("Customer first name cannot be empty.");
        }

        if (customer.getLastName() == null || customer.getLastName().trim().isEmpty()) {
            throw new Exception("Customer last name cannot be empty.");
        }

        if (customer.getEmail() == null || customer.getEmail().trim().isEmpty()) {
            throw new Exception("Customer email cannot be empty.");
        }
        
        String emailPattern = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        if (!customer.getEmail().matches(emailPattern)) {
            throw new Exception("Invalid email format.");
        }        

        if (customer.getCustomerType() == null || customer.getCustomerType().getIdCustomerType() <= 0) {
            throw new Exception("Invalid Customer type.");
        }
    }

    @Override
    protected Void performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        dbb.update(domainObject);
        return null;
    }
    
}
