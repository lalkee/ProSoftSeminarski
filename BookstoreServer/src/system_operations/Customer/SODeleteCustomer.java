/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Customer;

import system_operations.Receipt.*;
import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.Customer;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SODeleteCustomer extends AbstractSystemOperation {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot delete a null Customer.");
        }

        if (!(domainObject instanceof Customer)) {
            throw new Exception("Invalid object type. Expected Customer.");
        }

        Customer customer = (Customer) domainObject;

        if (customer.getIdCustomer() <= 0) {
            throw new Exception("Invalid Customer ID. Cannot delete customer.");
        }
    }


    @Override
    protected Void performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        dbb.delete(domainObject);
        return null;
    }
    
}
