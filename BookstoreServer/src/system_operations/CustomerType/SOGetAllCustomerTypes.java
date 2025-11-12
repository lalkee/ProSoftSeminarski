/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.CustomerType;

import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.Book;
import domain.CustomerType;
import java.util.List;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOGetAllCustomerTypes extends AbstractSystemOperation<List<CustomerType>> {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot get all CustomerTypes from a null object.");
        }

        if (!(domainObject instanceof CustomerType)) {
            throw new Exception("Invalid object type. Expected CustomerType.");
        }
    }


    @Override
    protected List<CustomerType> performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        return dbb.getAll(domainObject);
    }
}
    

