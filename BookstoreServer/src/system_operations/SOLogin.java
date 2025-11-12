/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations;

import domain.AbstractDomainObject;
import domain.Employee;
import java.util.List;

/**
 *
 * @author Milan
 */
public class SOLogin extends AbstractSystemOperation{
    
    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception{
        if(domainObject instanceof Employee employee){
            if(employee.getUsername() == null || employee.getPassword() == null){
                throw new Exception("Login credentials cant be empty");
            }
        } else {
            throw new Exception("Wrong argument type");
        }
    }

    @Override
    protected Employee performSystemOperation(AbstractDomainObject domainObject) throws Exception{
        Employee loginCredentials = (Employee) domainObject;
        List<Employee> employees = dbb.getAll(domainObject);
        for (Employee employee : employees) {
            if(employee.getUsername().equals(loginCredentials.getUsername()) &&
                employee.getPassword().equals(loginCredentials.getPassword())){
                return employee;
            }
        }
        return null;
    }

    
}
