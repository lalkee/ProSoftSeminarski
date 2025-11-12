/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Milan
 */
public class EmployeeShift extends AbstractDomainObject {
    private Employee employee;
    private Shift shift;
    private int cashRegister;
    private Date date;

    public EmployeeShift() {
    }

    public EmployeeShift(Employee employee, Shift shift, int cashRegister, Date date) {
        this.employee = employee;
        this.shift = shift;
        this.cashRegister = cashRegister;
        this.date = date;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Shift getShift() {
        return shift;
    }

    public void setShift(Shift shift) {
        this.shift = shift;
    }

    public int getCashRegister() {
        return cashRegister;
    }

    public void setCashRegister(int cashRegister) {
        this.cashRegister = cashRegister;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> list = new ArrayList<>();
        while (rs.next()) {
            int idShift = rs.getInt("s.idShift");
            java.sql.Time timeFrom = rs.getTime("s.timeFrom");
            java.sql.Time timeTo = rs.getTime("s.timeTo");
            Shift shift = new Shift(idShift, timeFrom, timeTo);

            int idEmployee = rs.getInt("e.idEmployee");
            String firstName = rs.getString("e.firstName");
            String lastName = rs.getString("e.lastName");
            String dateOfBirth = rs.getString("e.dateOfBirth");            
            String username = rs.getString("username");
            String password =rs.getString("password");
            
            Employee employee = new Employee(idEmployee, firstName, lastName, dateOfBirth, username, password);

            int cashRegister = rs.getInt("es.cashRegister");
            Date date = rs.getDate("es.date");

            list.add(new EmployeeShift(employee, shift, cashRegister, date));
        }
        return list;
    }

    @Override
    public String getTableName() {
        return "employeeshift";
    }

    @Override
    public String getPrimaryKeyName() {
        return "idEmployee, idShift, date";
    }

    @Override
    public String getColumnNames() {
        return "idEmployee, idShift, cashRegister, date";
    }

    @Override
    public String getInsertValues() {
        return String.format("%d, %d, %d, '%s'",
                employee.getIdEmployee(),
                shift.getIdShift(),
                cashRegister,
                date.toString());
    }

    @Override
    public String getUpdateValues() {
        return String.format("cashRegister=%d, date='%s'", cashRegister, date.toString());
    }

    @Override
    public String getPrimaryKey() {
        return String.format("idEmployee=%d AND idShift=%d AND date='%s'",
                employee.getIdEmployee(),
                shift.getIdShift(),
                date.toString());
    }

    @Override
    public String getAlias() {
        return "es";
    }

    @Override
    public String getJoinClause() {
        return "JOIN shift s ON (es.idShift = s.idShift) " +
               "JOIN employee e ON (es.idEmployee = e.idEmployee)";
    }

    @Override
    public String getCondition() {
        return String.format("WHERE es.idEmployee=%d AND es.idShift=%d AND es.date='%s'",
                employee.getIdEmployee(),
                shift.getIdShift(),
                date.toString());
    }

    @Override
    public String getSearchCondition() {
        String condition = "WHERE 1=1";
        if (date != null) {
            condition += String.format(" AND es.date = '%s'", date.toString());
        }
        condition += " ORDER BY es.date, s.timeFrom";
        return condition;
    }

    @Override
    public String getSelectColumns() {
        return "es.idEmployee, es.idShift, es.cashRegister, es.date, " +
               "e.idEmployee, e.firstName, e.lastName, e.dateOfBirth, e.username, e.password, " +
               "s.idShift, s.timeFrom, s.timeTo";
    }

    @Override
    public String toString() {
        return employee + " | Shift: " + shift + " | Cash Register: " + cashRegister + " | Date: " + date;
    }
}
