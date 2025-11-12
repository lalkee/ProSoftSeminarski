/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Milan
 */
public class Receipt extends AbstractDomainObject{
    private int idReceipt;
    private double totalAmount;
    private LocalDateTime timestamp;
    private double discount;
    private Employee employee;
    private Customer customer;
    private List<ReceiptItem> items = new ArrayList<>();

    public Receipt() {
    }

    public Receipt(int idReceipt,double totalAmount, LocalDateTime timestamp, double discount, Employee employee, Customer customer) {
        this.idReceipt = idReceipt;
        this.totalAmount = totalAmount;
        this.timestamp = timestamp;
        this.discount = discount;
        this.employee = employee;
        this.customer = customer;
    }

    public int getIdReceipt() {
        return idReceipt;
    }

    public void setIdReceipt(int idReceipt) {
        this.idReceipt = idReceipt;
    }

    @Override
    public String getSelectColumns() {
    return "idReceipt, totalAmount, timestamp, r.discount, " +
           "e.idEmployee, e.firstName, e.lastName, " +
           "c.idCustomer, c.firstName, c.lastName, c.email, "+
           "ct.idCustomerType, ct.name AS ctName, ct.discount AS ctDiscount";       
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount() {
        double sum = 0;
        for (ReceiptItem item : items) {
            sum += item.getPrice()*item.getAmount();
        }
        totalAmount = sum*((100-discount)/100);
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount() {
        this.discount = customer.getCustomerType().getDiscount();
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<ReceiptItem> getItems() {
        return items;
    }

    public void setItems(List<ReceiptItem> items) {
        this.items = items;
    }
    
    
    @Override
    public List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException{
        List<AbstractDomainObject> list = new ArrayList<>();
        while (rs.next()) {
            int idReceipt = rs.getInt("idReceipt");
            double totalAmount = rs.getDouble("totalAmount");
            LocalDateTime timestamp = rs.getTimestamp("timestamp").toLocalDateTime();
            double discount = rs.getDouble("discount");

        // Employee
        Employee e = new Employee();
        e.setIdEmployee(rs.getInt("e.idEmployee"));
        e.setFirstName(rs.getString("e.firstName"));
        e.setLastName(rs.getString("e.lastName"));

        // Customer
        Customer c = new Customer();
        c.setIdCustomer(rs.getInt("c.idCustomer"));
        c.setFirstName(rs.getString("c.firstName"));
        c.setLastName(rs.getString("c.lastName"));
        c.setEmail(rs.getString("c.email"));

        // CustomerType
        CustomerType ct = new CustomerType();
        ct.setIdCustomerType(rs.getInt("ct.idCustomerType"));
        ct.setName(rs.getString("ctName"));
        ct.setDiscount(rs.getDouble("ctDiscount"));

        c.setCustomerType(ct);

        list.add(new Receipt(idReceipt, totalAmount, timestamp, discount, e, c));
        }
        return list;        
    }

    @Override
    public String getTableName() {
        return "receipt";
    }

    @Override
    public String getPrimaryKeyName() {
        return "idReceipt";
    }

    @Override
    public String getColumnNames() {
        return "totalAmount, timestamp, discount, idEmployee, idCustomer"; 
    }

    @Override
    public String getInsertValues() {
    return String.format("%f, '%s', %f, %d, %d",
        getTotalAmount(),
        java.sql.Timestamp.valueOf(getTimestamp()), // safe string for SQL
        getDiscount(),
        getEmployee().getIdEmployee(),
        getCustomer().getIdCustomer());
    }

    @Override
    public String getUpdateValues() {
        return String.format("totalAmount=%f, timestamp='%s', discount=%f, idEmployee=%d, idCustomer=%d",
                totalAmount,
                timestamp,
                discount,
                employee != null ? employee.getIdEmployee() : null,
                customer != null ? customer.getIdCustomer() : null);        
    }

    @Override
    public String getPrimaryKey() {
        return "idReceipt=" + idReceipt;
    }

    @Override
    public String getAlias() {
        return "r";
    }

    @Override
    public String getJoinClause() {
        return " JOIN employee e ON (r.idEmployee = e.idEmployee) " +
               " JOIN customer c ON (r.idCustomer = c.idCustomer) " +
               " JOIN customerType ct ON (c.idCustomerType = ct.idCustomerType) ";
    }

    @Override
    public String getCondition() {
        return "WHERE idReceipt=" + idReceipt;
    }

    @Override
    public String getSearchCondition() {
        String condition = "WHERE 1=1";

        if (employee != null) {
            condition += " AND r.idEmployee = " + employee.getIdEmployee();
        }

        if (customer != null) {
            condition += " AND r.idCustomer = " + customer.getIdCustomer();
        }

        if (timestamp != null) {
            condition += String.format(" AND DATE(r.timestamp) = '%s'", timestamp.toLocalDate());
        }

        return condition;
    }

    @Override
    public String toString() {
        return "Receipt{" + "idReceipt=" + idReceipt + ", totalAmount=" + totalAmount + ", timestamp=" + timestamp + ",  discount=" + discount + ", employee=" + employee + ", customer=" + customer + ", items=" + items + '}';
    }
            
            
}
