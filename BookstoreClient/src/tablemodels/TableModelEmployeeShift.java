/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import domain.EmployeeShift;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Milan
 */
public class TableModelEmployeeShift extends AbstractTableModel {

    private List<EmployeeShift> employeeShifts;
    private String[] columns = {"Date", "Employee", "Shift From", "Shift To", "Cash Register"};

    public TableModelEmployeeShift(List<EmployeeShift> employeeShifts) {
        this.employeeShifts = employeeShifts;        
    }

    public List<EmployeeShift> getEmployeeShifts() {
        return employeeShifts;
    }

    @Override
    public int getRowCount() {
        return employeeShifts == null ? 0 : employeeShifts.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        EmployeeShift es = employeeShifts.get(rowIndex);
        switch (columnIndex) {
            case 0:
                SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                return sdf.format(es.getDate());
            case 1:
                return es.getEmployee().getFirstName() + " " + es.getEmployee().getLastName();
            case 2:
                return es.getShift().getTimeFrom();
            case 3:
                return es.getShift().getTimeTo();
            case 4:
                return es.getCashRegister();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    public EmployeeShift getEmployeeShift(int index) {
        return employeeShifts.get(index);
    }

}