/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Customer;

import system_operations.Receipt.*;
import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.*;
import java.util.List;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOGetAllCustomers extends AbstractSystemOperation<List<Customer>> {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot get all Customers from a null object.");
        }

        if (!(domainObject instanceof Customer)) {
            throw new Exception("Invalid object type. Expected Customer.");
        }
    }


    @Override
    protected List<Customer> performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        return dbb.getAll(domainObject);
    }
}
    

