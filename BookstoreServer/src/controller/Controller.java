/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import system_operations.Book.SOGetAllBooks;
import domain.*;
import java.io.IOException;
import java.util.List;
import system_operations.*;
import system_operations.Book.*;
import system_operations.Receipt.*;
import system_operations.Customer.*;
import system_operations.CustomerType.*;
import system_operations.Employee.*;
import system_operations.Shift.*;
import system_operations.EmployeeShift.*;

/**
 *
 * @author Milan
 */
public class Controller {
    private static Controller instance;

    public Controller() throws IOException{
        
    }

    public static Controller getInstance() throws IOException {
        if(instance==null)
            instance = new Controller();
        return instance;
    }
    
    public Employee login(Employee employee) throws Exception{
        SOLogin so = new SOLogin();
        return (Employee) so.executeSystemOperation(employee);
    }

    public List<Book> getAllBooks() throws Exception {
        SOGetAllBooks so = new SOGetAllBooks();
        return so.executeSystemOperation(new Book());
    }
    
    public List<Book> getAllBooks(Book searchCriterium) throws Exception {
        SOGetAllBooks so = new SOGetAllBooks();
        return so.executeSystemOperation(searchCriterium);
    }

    public List<Receipt> getAllReceipts() throws Exception {
        SOGetAllReceipts so = new SOGetAllReceipts();
        return so.executeSystemOperation(new Receipt());
    }
    
    public List<Receipt> getAllReceipts(Receipt searchCriterium) throws Exception {
        SOGetAllReceipts so = new SOGetAllReceipts();
        return so.executeSystemOperation(searchCriterium);
    }

    public Object updateReceipt(Receipt receipt) throws Exception{
        SOUpdateReceipt so = new SOUpdateReceipt();
        return so.executeSystemOperation(receipt);
    }
    
    public Long insertReceipt(Receipt receipt) throws Exception{
        SOInsertReceipt so = new SOInsertReceipt();
        return (Long) so.executeSystemOperation(receipt);
    }
    
    public Void deleteReceipt(Receipt receipt) throws Exception{
        SODeleteReceipt so = new SODeleteReceipt();
        return (Void) so.executeSystemOperation(receipt);
    }
    
public List<Employee> getAllEmployees() throws Exception {
        SOGetAllEmployees so = new SOGetAllEmployees();
        return so.executeSystemOperation(new Employee());
    }

    public List<Employee> getAllEmployees(Employee searchCriterium) throws Exception {
        SOGetAllEmployees so = new SOGetAllEmployees();
        return so.executeSystemOperation(searchCriterium);
    }

    public List<Customer> getAllCustomers() throws Exception {
        SOGetAllCustomers so = new SOGetAllCustomers();
        return so.executeSystemOperation(new Customer());
    }

    public List<Customer> getAllCustomers(Customer searchCriterium) throws Exception {
        SOGetAllCustomers so = new SOGetAllCustomers();
        return so.executeSystemOperation(searchCriterium);
    }

    public Object updateCustomer(Customer customer) throws Exception {
        SOUpdateCustomer so = new SOUpdateCustomer();
        return so.executeSystemOperation(customer);
    }

    public Long insertCustomer(Customer customer) throws Exception {
        SOInsertCustomer so = new SOInsertCustomer();
        return (Long) so.executeSystemOperation(customer);
    }

    public Void deleteCustomer(Customer customer) throws Exception {
        SODeleteCustomer so = new SODeleteCustomer();
        return (Void) so.executeSystemOperation(customer);
    }

    public List<CustomerType> getAllCustomerTypes() throws Exception {
        SOGetAllCustomerTypes so = new SOGetAllCustomerTypes();
        return so.executeSystemOperation(new CustomerType());
    }

    public List<CustomerType> getAllCustomerTypes(CustomerType searchCriterium) throws Exception {
        SOGetAllCustomerTypes so = new SOGetAllCustomerTypes();
        return so.executeSystemOperation(searchCriterium);
    }

    public List<Shift> getAllShifts() throws Exception {
        SOGetAllShifts so = new SOGetAllShifts();
        return so.executeSystemOperation(new Shift());
    }

    public List<Shift> getAllShifts(Shift searchCriterium) throws Exception {
        SOGetAllShifts so = new SOGetAllShifts();
        return so.executeSystemOperation(searchCriterium);
    }

    public List<EmployeeShift> getAllEmployeeShifts() throws Exception {
        SOGetAllEmployeeShifts so = new SOGetAllEmployeeShifts();
        return so.executeSystemOperation(new EmployeeShift());
    }

    public List<EmployeeShift> getAllEmployeeShifts(EmployeeShift searchCriterium) throws Exception {
        SOGetAllEmployeeShifts so = new SOGetAllEmployeeShifts();
        return so.executeSystemOperation(searchCriterium);
    }

    public Object updateEmployeeShift(EmployeeShift employeeShift) throws Exception {
        SOUpdateEmployeeShift so = new SOUpdateEmployeeShift();
        return so.executeSystemOperation(employeeShift);
    }

    public Long insertEmployeeShift(EmployeeShift employeeShift) throws Exception {
        SOInsertEmployeeShift so = new SOInsertEmployeeShift();
        return (Long) so.executeSystemOperation(employeeShift);
    }

    public Void deleteEmployeeShift(EmployeeShift employeeShift) throws Exception {
        SODeleteEmployeeShift so = new SODeleteEmployeeShift();
        return (Void) so.executeSystemOperation(employeeShift);
    }    
}
