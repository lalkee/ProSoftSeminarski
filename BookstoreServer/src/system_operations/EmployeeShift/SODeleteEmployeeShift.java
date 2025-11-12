/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.EmployeeShift;

import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.EmployeeShift;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SODeleteEmployeeShift extends AbstractSystemOperation {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot delete a null EmployeeShift.");
        }

        if (!(domainObject instanceof EmployeeShift)) {
            throw new Exception("Invalid object type. Expected EmployeeShift.");
        }

        EmployeeShift employeeShift = (EmployeeShift) domainObject;

        if (employeeShift.getEmployee() == null || employeeShift.getEmployee().getIdEmployee() <= 0) {
            throw new Exception("Invalid Employee ID. Cannot delete shift.");
        }

        if (employeeShift.getShift() == null || employeeShift.getShift().getIdShift() <= 0) {
            throw new Exception("Invalid Shift ID. Cannot delete shift.");
        }

        if (employeeShift.getDate() == null) {
            throw new Exception("Shift date must be set to delete EmployeeShift.");
        }
    }


    @Override
    protected Void performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        dbb.delete(domainObject);
        return null;
    }
    
}
