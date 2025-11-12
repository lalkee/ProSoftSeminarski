/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import domain.Customer;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Milan
 */
public class TableModelCustomer extends AbstractTableModel {

    private List<Customer> customers;
    private String[] columns = {"First Name", "Last Name", "Email", "Customer Type", "Discount"};

    public TableModelCustomer(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    @Override
    public int getRowCount() {
        return customers.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Customer c = customers.get(rowIndex);
        switch (columnIndex) {
            case 0: return c.getFirstName();
            case 1: return c.getLastName();
            case 2: return c.getEmail();
            case 3: return c.getCustomerType().getName();
            case 4: return c.getCustomerType().getDiscount();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    public Customer getCustomer(int index) {
        return customers.get(index);
    }
}
