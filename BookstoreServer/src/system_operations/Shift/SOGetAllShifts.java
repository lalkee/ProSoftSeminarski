/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Shift;

import system_operations.CustomerType.*;
import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.Book;
import domain.CustomerType;
import domain.Shift;
import java.util.List;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOGetAllShifts extends AbstractSystemOperation<List<Shift>> {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot get all Shifts from a null object.");
        }

        if (!(domainObject instanceof Shift)) {
            throw new Exception("Invalid object type. Expected Shift.");
        }
    }


    @Override
    protected List<Shift> performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        return dbb.getAll(domainObject);
    }
}
    

