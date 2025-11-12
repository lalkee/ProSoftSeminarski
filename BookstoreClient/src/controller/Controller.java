/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import communication.*;
import domain.Book;
import domain.Customer;
import domain.CustomerType;
import domain.Employee;
import domain.EmployeeShift;
import domain.Receipt;
import domain.Shift;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/**
 *
 * @author Milan
 */
public class Controller {
    private static Controller instance;
    private Socket socket;
    private Sender sender;
    private Receiver receiver;
    private boolean connected = false;

    public Controller() {
        try {
            socket = new Socket("localhost", 8889);
            sender = new Sender(socket);
            receiver = new Receiver(socket);
            connected = true;
        } catch (IOException ex) {
            System.out.println("Cannot connect to server.");
            connected = false;
        }
    }

    public static Controller getInstance() throws IOException {
        if (instance == null)
            instance = new Controller();
        return instance;
    }
 
    public boolean isConnected() {
        return connected;
    }
    
    private void checkConnection() throws IOException {
        if (!connected || sender == null || receiver == null) {
            throw new IOException("Cannot connect to server. Operation aborted.");
        }
    }

    public Employee login(String username, String password) throws Exception {
        checkConnection();
        Employee employee = new Employee();
        employee.setUsername(username);
        employee.setPassword(password);

        Request request = new Request(Operation.LOGIN, employee);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (Employee) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<Book> getAllBooks() throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_BOOKS, null);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Book>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<Book> getAllBooks(Book searchCondition) throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_BOOKS, searchCondition);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Book>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<Receipt> getAllReceipts() throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_RECEIPTS, null);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Receipt>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<Receipt> getAllReceipts(Receipt searchCondition) throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_RECEIPTS, searchCondition);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Receipt>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public void updateReceipt(Receipt receipt) throws Exception {
        checkConnection();
        Request request = new Request(Operation.UPDATE_RECEIPT, receipt);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public Long insertReceipt(Receipt receipt) throws Exception {
        checkConnection();
        Request request = new Request(Operation.INSERT_RECEIPT, receipt);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (Long) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public void deleteReceipt(Receipt receipt) throws Exception {
        checkConnection();
        Request request = new Request(Operation.DELETE_RECEIPT, receipt);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public List<Employee> getAllEmployees() throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_EMPLOYEES, null);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Employee>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<Employee> getAllEmployees(Employee searchCondition) throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_EMPLOYEES, searchCondition);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Employee>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<Customer> getAllCustomers() throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_CUSTOMERS, null);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Customer>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<Customer> getAllCustomers(Customer searchCondition) throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_CUSTOMERS, searchCondition);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Customer>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public void insertCustomer(Customer customer) throws Exception {
        checkConnection();
        Request request = new Request(Operation.INSERT_CUSTOMER, customer);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public void updateCustomer(Customer customer) throws Exception {
        checkConnection();
        Request request = new Request(Operation.UPDATE_CUSTOMER, customer);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public void deleteCustomer(Customer customer) throws Exception {
        checkConnection();
        Request request = new Request(Operation.DELETE_CUSTOMER, customer);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public List<CustomerType> getAllCustomerTypes() throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_CUSTOMER_TYPES, null);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<CustomerType>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<CustomerType> getAllCustomerTypes(CustomerType searchCondition) throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_CUSTOMER_TYPES, searchCondition);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<CustomerType>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<EmployeeShift> getAllEmployeeShifts() throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_EMPLOYEE_SHIFTS, null);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<EmployeeShift>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<EmployeeShift> getAllEmployeeShifts(EmployeeShift searchCondition) throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_EMPLOYEE_SHIFTS, searchCondition);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<EmployeeShift>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public void insertEmployeeShift(EmployeeShift employeeShift) throws Exception {
        checkConnection();
        Request request = new Request(Operation.INSERT_EMPLOYEE_SHIFT, employeeShift);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public void updateEmployeeShift(EmployeeShift employeeShift) throws Exception {
        checkConnection();
        Request request = new Request(Operation.UPDATE_EMPLOYEE_SHIFT, employeeShift);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public void deleteEmployeeShift(EmployeeShift employeeShift) throws Exception {
        checkConnection();
        Request request = new Request(Operation.DELETE_EMPLOYEE_SHIFT, employeeShift);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public List<Shift> getAllShifts() throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_SHIFTS, null);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Shift>) response.getResult();
        } else {
            throw response.getException();
        }
    }

    public List<Shift> getAllShifts(Shift searchCondition) throws Exception {
        checkConnection();
        Request request = new Request(Operation.GET_ALL_SHIFTS, searchCondition);
        sender.send(request);

        Response response = (Response) receiver.receive();
        if (response.getException() == null) {
            return (List<Shift>) response.getResult();
        } else {
            throw response.getException();
        }
    }
}
