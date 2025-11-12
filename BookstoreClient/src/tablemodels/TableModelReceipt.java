/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import domain.Receipt;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Milan
 */
public class TableModelReceipt extends AbstractTableModel {
    
    private List<Receipt> receipts;
    private String[] columns = {"Total Amount","Time","Discount","Employee","Customer"};

    public TableModelReceipt(List<Receipt> receipts) {
        this.receipts = receipts;
    }

    public List<Receipt> getReceipts() {
        return receipts;
    }
    
    
    
    @Override
    public int getRowCount() {
        return receipts.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Receipt receipt = receipts.get(rowIndex);
        switch (columnIndex) {
            case 0: return receipt.getTotalAmount();
            case 1: 
                return receipt.getTimestamp()
        .format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm"));
            case 2: return receipt.getDiscount();
            case 3: return receipt.getEmployee();
            case 4: return receipt.getCustomer();
            default: return null;
        }
    }
    
    public Object getValueAt(int rowIndex) {
        Receipt receipt = receipts.get(rowIndex);
        return receipt;
    }
    

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
    
    public Receipt getReceipt(int index){
        return receipts.get(index);
    }
    
}
