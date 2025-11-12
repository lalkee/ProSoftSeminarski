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
public class SOInsertEmployeeShift extends AbstractSystemOperation {

@Override
protected void validate(AbstractDomainObject domainObject) throws Exception {
    if (domainObject == null) {
        throw new Exception("Cannot insert a null EmployeeShift.");
    }

    if (!(domainObject instanceof EmployeeShift)) {
        throw new Exception("Invalid object type. Expected EmployeeShift.");
    }

    EmployeeShift employeeShift = (EmployeeShift) domainObject;

    // Validate Employee
    if (employeeShift.getEmployee() == null) {
        throw new Exception("Employee must be selected.");
    }
    if (employeeShift.getEmployee().getIdEmployee() <= 0) {
        throw new Exception("Invalid employee ID.");
    }

    // Validate Shift
    if (employeeShift.getShift() == null) {
        throw new Exception("Shift must be selected.");
    }
    if (employeeShift.getShift().getIdShift() <= 0) {
        throw new Exception("Invalid shift ID.");
    }

    // Validate cash register
    if (employeeShift.getCashRegister() <= 0) {
        throw new Exception("Cash register number must be greater than zero.");
    }

    // Validate date
    if (employeeShift.getDate() == null) {
        throw new Exception("Shift date must be set.");
    }
}


    @Override
    protected Long performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        return dbb.insert(domainObject);
    }
    
}
