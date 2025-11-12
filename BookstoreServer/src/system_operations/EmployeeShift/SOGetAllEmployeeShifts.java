/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.EmployeeShift;

import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.*;
import domain.EmployeeShift;
import domain.Shift;
import java.util.List;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOGetAllEmployeeShifts extends AbstractSystemOperation<List<EmployeeShift>> {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot get all EmployeeShifts from a null object.");
        }

        if (!(domainObject instanceof EmployeeShift)) {
            throw new Exception("Invalid object type. Expected EmployeeShift.");
        }
    }

     @Override
    protected List<EmployeeShift> performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        List<EmployeeShift> employeeShifts = (List<EmployeeShift>) (List<?>) dbb.getAll(domainObject);

        for (int i = 0; i < employeeShifts.size(); i++) {
            EmployeeShift es = employeeShifts.get(i);

            Shift originalShift = es.getShift();
            Shift uniqueShift = new Shift(originalShift.getIdShift(), originalShift.getTimeFrom(), originalShift.getTimeTo());
            es.setShift(uniqueShift);

            Employee originalEmployee = es.getEmployee();
            Employee uniqueEmployee = new Employee(
                    originalEmployee.getIdEmployee(),
                    originalEmployee.getFirstName(),
                    originalEmployee.getLastName(),
                    originalEmployee.getDateOfBirth(),
                    originalEmployee.getUsername(),
                    originalEmployee.getPassword()
            );
            es.setEmployee(uniqueEmployee);
        }

        return employeeShifts;
    }
    
}
    

