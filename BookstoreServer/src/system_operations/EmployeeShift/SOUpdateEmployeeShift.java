/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.EmployeeShift;

import system_operations.Book.*;
import domain.AbstractDomainObject;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOUpdateEmployeeShift extends AbstractSystemOperation {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        
    }

    @Override
    protected Void performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        dbb.update(domainObject);
        return null;
    }
    
}
