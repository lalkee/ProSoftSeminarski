/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Employee;

import system_operations.Customer.*;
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
public class SOGetAllEmployees extends AbstractSystemOperation<List<Employee>> {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot get all Employees from a null object.");
        }

        if (!(domainObject instanceof Employee)) {
            throw new Exception("Invalid object type. Expected Employee.");
        }
    }


    @Override
    protected List<Employee> performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        return dbb.getAll(domainObject);
    }
}
    

