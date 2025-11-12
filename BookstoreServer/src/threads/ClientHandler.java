/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;


import communication.*;
import static communication.Operation.DELETE_CUSTOMER;
import static communication.Operation.DELETE_RECEIPT;
import static communication.Operation.GET_ALL_BOOKS;
import static communication.Operation.GET_ALL_CUSTOMERS;
import static communication.Operation.GET_ALL_RECEIPTS;
import static communication.Operation.INSERT_CUSTOMER;
import static communication.Operation.INSERT_RECEIPT;
import static communication.Operation.UPDATE_CUSTOMER;
import static communication.Operation.UPDATE_RECEIPT;
import controller.Controller;
import domain.*;
import domain.Employee;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.List;

/**
 *
 * @author Milan
 */
public class ClientHandler extends Thread{
    private Socket socket;
    private List<ClientHandler> clients;
    private Sender sender;
    private Receiver receiver;

    public ClientHandler(Socket socket, List<ClientHandler> clients) {
        this.socket = socket;
        this.clients = clients;
    }

    public Socket getSocket() {
        return socket;
    }

    @Override
    public void run() {
        try {
            sender = new Sender(socket);
            receiver = new Receiver(socket);

            while(true){
                try {
                    Request request = (Request) receiver.receive();
                    Response response = new Response();

                    try{
                        switch (request.getOperation()) {
                            case LOGIN:
                                Employee employee = (Employee) request.getArgument();
                                response.setResult(Controller.getInstance().login(employee));
                                break;
                            case GET_ALL_BOOKS:
                                Book book = (Book) request.getArgument();
                                if(book == null){
                                    System.out.println("ClientHandler.java: Book je null");
                                    response.setResult(Controller.getInstance().getAllBooks());}
                                else{
                                    System.out.println("ClientHandler.java: Book ima atribute");
                                    response.setResult(Controller.getInstance().getAllBooks(book));
                                    }
                                break;
                            case GET_ALL_RECEIPTS:
                                Receipt receipt = (Receipt) request.getArgument();
                                if(receipt == null){
                                    System.out.println("ClientHandler.java: Receipt je null");
                                    response.setResult(Controller.getInstance().getAllReceipts());}
                                else{
                                    System.out.println("ClientHandler.java: Receipt ima atribute");
                                    response.setResult(Controller.getInstance().getAllReceipts(receipt));
                                    }
                                break;
                            case UPDATE_RECEIPT:
                                response.setResult(Controller.getInstance().updateReceipt((Receipt)request.getArgument()));
                                break;
                            case INSERT_RECEIPT:
                                response.setResult(Controller.getInstance().insertReceipt((Receipt)request.getArgument()));
                                break;
                            case DELETE_RECEIPT:
                                response.setResult(Controller.getInstance().deleteReceipt((Receipt)request.getArgument()));
                                break;
                            case GET_ALL_EMPLOYEES:
                            Employee emp = (Employee) request.getArgument();
                            if (emp == null) {
                                System.out.println("ClientHandler.java: Employee je null");
                                response.setResult(Controller.getInstance().getAllEmployees());
                            } else {
                                System.out.println("ClientHandler.java: Employee ima atribute");
                                response.setResult(Controller.getInstance().getAllEmployees(emp));
                            }
                            break;
                        case GET_ALL_CUSTOMERS:
                            Customer cust = (Customer) request.getArgument();
                            if (cust == null) {
                                System.out.println("ClientHandler.java: Customer je null");
                                response.setResult(Controller.getInstance().getAllCustomers());
                            } else {
                                System.out.println("ClientHandler.java: Customer ima atribute");
                                response.setResult(Controller.getInstance().getAllCustomers(cust));
                            }
                            break;
                        case INSERT_CUSTOMER:
                            response.setResult(Controller.getInstance().insertCustomer((Customer) request.getArgument()));
                            break;
                        case UPDATE_CUSTOMER:
                            response.setResult(Controller.getInstance().updateCustomer((Customer) request.getArgument()));
                            break;
                        case DELETE_CUSTOMER:
                            response.setResult(Controller.getInstance().deleteCustomer((Customer) request.getArgument()));
                            break;
                        case GET_ALL_CUSTOMER_TYPES:
                            CustomerType ct = (CustomerType) request.getArgument();
                            if (ct == null) {
                                System.out.println("ClientHandler.java: Customer je null");
                                response.setResult(Controller.getInstance().getAllCustomerTypes());
                            } else {
                                System.out.println("ClientHandler.java: Customer ima atribute");
                                response.setResult(Controller.getInstance().getAllCustomerTypes(ct));
                            }
                            break;
                        case GET_ALL_SHIFTS:
                            Shift shift = (Shift) request.getArgument();
                            if (shift == null) {
                                System.out.println("ClientHandler.java: Shift je null");
                                response.setResult(Controller.getInstance().getAllShifts());
                            } else {
                                System.out.println("ClientHandler.java: Shift ima atribute");
                                response.setResult(Controller.getInstance().getAllShifts(shift));
                            }
                            break;
                        case GET_ALL_EMPLOYEE_SHIFTS:
                            EmployeeShift empShift = (EmployeeShift) request.getArgument();
                            if (empShift == null) {
                                System.out.println("ClientHandler.java: EmployeeShift je null");
                                response.setResult(Controller.getInstance().getAllEmployeeShifts());
                            } else {
                                System.out.println("ClientHandler.java: EmployeeShift ima atribute");
                                response.setResult(Controller.getInstance().getAllEmployeeShifts(empShift));
                            }
                            break;
                        case INSERT_EMPLOYEE_SHIFT:
                            response.setResult(Controller.getInstance().insertEmployeeShift((EmployeeShift) request.getArgument()));
                            break;
                        case UPDATE_EMPLOYEE_SHIFT:
                            response.setResult(Controller.getInstance().updateEmployeeShift((EmployeeShift) request.getArgument()));
                            break;
                        case DELETE_EMPLOYEE_SHIFT:
                            response.setResult(Controller.getInstance().deleteEmployeeShift((EmployeeShift) request.getArgument()));
                            break;                        
                        default:
                            throw new AssertionError();
                        }
                    }catch(Exception e){
                        response.setException(e);
                    }
                    sender.send(response);
                } catch (SocketException e) {
                    System.out.println("Client disconnected: " + socket.getInetAddress());
                    break;
                } catch (EOFException e) {
                    System.out.println("Client closed connection: " + socket.getInetAddress());
                } catch (IOException | ClassNotFoundException e) {
                    e.printStackTrace();
                } catch (Exception ex) {
                    System.getLogger(ClientHandler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }   
        } catch (IOException ex) {
        ex.printStackTrace();
        } finally {
            try {
                socket.close();
                System.out.println("Socket closed for: " + socket.getInetAddress());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    
}
