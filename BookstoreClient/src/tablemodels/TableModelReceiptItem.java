/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import domain.ReceiptItem;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Milan
 */
public class TableModelReceiptItem extends AbstractTableModel {

    private List<ReceiptItem> items;
    private String[] columns = {"Book", "Price", "Amount"};
    
    public TableModelReceiptItem(List<ReceiptItem> items) {
        this.items = items;
    }

    public List<ReceiptItem> getItems() {
        return items;
    }

    @Override
    public int getRowCount() {
        return items == null ? 0 : items.size();
    }
    
    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ReceiptItem item = items.get(rowIndex);
        switch (columnIndex) {
            case 0: return item.getBook() != null ? item.getBook().getTitle() : "No Title";
            case 1: return item.getPrice();
            case 2: return item.getAmount();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    public ReceiptItem getReceiptItem(int index) {
        return items.get(index);
    }

    // if you want editing directly in table:
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == 2; // allow editing Price and Quantity
    }

@Override
public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        ReceiptItem item = items.get(rowIndex);

        switch (columnIndex) {
            case 2: // Amount column
                try {
                    int newAmount = Integer.parseInt(aValue.toString());
                    item.setAmount(newAmount);
                } catch (NumberFormatException e) {
                    return; // ignore invalid input
                }
                break;

        }

        // ✅ notify that data changed
        fireTableRowsUpdated(rowIndex, rowIndex);

        // ✅ perform any custom logic (like updating total)
        if (onTableEditedListener != null) {
            onTableEditedListener.run();
        }
    }

    private Runnable onTableEditedListener;

    public void setOnTableEditedListener(Runnable listener) {
        this.onTableEditedListener = listener;
    }

}
    

