/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Milan
 */
public class Employee extends AbstractDomainObject{
    private int idEmployee;
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private String username;
    private String password;

    public Employee(int idEmployee, String firstName, String lastName, String dateOfBirth, String username, String password) {
        this.idEmployee = idEmployee;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.username = username;
        this.password = password;
    }

    public Employee() {
    }



    public int getIdEmployee() {
        return idEmployee;
    }

    public void setIdEmployee(int id) {
        this.idEmployee = id;
    }

    public String getFirstName() {
        return firstName;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Employee other = (Employee) obj;
        if (this.idEmployee != other.idEmployee) {
            return false;
        }
        if (!Objects.equals(this.firstName, other.firstName)) {
            return false;
        }
        if (!Objects.equals(this.lastName, other.lastName)) {
            return false;
        }
        if (!Objects.equals(this.dateOfBirth, other.dateOfBirth)) {
            return false;
        }
        if (!Objects.equals(this.username, other.username)) {
            return false;
        }
        return Objects.equals(this.password, other.password);
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException{
        List<AbstractDomainObject> list = new ArrayList<>();
        while(rs.next()){
            Employee e = new Employee();
            e.setIdEmployee(rs.getInt("idEmployee"));
            e.setFirstName(rs.getString("firstName"));
            e.setLastName(rs.getString("lastName"));
            e.setDateOfBirth(rs.getString("dateOfBirth"));
            e.setUsername(rs.getString("username"));
            e.setPassword(rs.getString("password"));
            list.add(e);
        }
        return list;
    }

    @Override
    public String getTableName() {
        return "employee";
    }

    @Override
    public String getPrimaryKeyName() {
        return "idEmployee";
    }

    @Override
    public String getColumnNames() {
        return "firstName, lastName, dateOfBirth, username, password";
    }

    @Override
    public String getInsertValues(){
        return String.format("'%s','%s','%s','%s','%s'",
                firstName, lastName, dateOfBirth, username, password);
    }

    @Override
    public String getUpdateValues() {
        return String.format("firstName = '%s', lastName = '%s', dateOfBirth = '%s', username = '%s', password = '%s'", 
                firstName, lastName, dateOfBirth, username, password);
    }

    @Override
    public String getPrimaryKey() {
        return "idEmployee = "+idEmployee;
    }

    @Override
    public String getAlias() {
        return "e";
    }

    @Override
    public String getJoinClause() {
    return "";
    }

    @Override
    public String getCondition() {
        return "WHERE username = '"+username+"'";
    }

    @Override
    public String getSearchCondition() {
        String searchCondition = "WHERE 1=1";
        if (firstName != null && !firstName.trim().isEmpty()) {
            searchCondition += " AND firstName LIKE '%" + firstName + "%'";
        }
        if (lastName != null && !lastName.trim().isEmpty()) {
            searchCondition += " AND lastName LIKE '%" + lastName + "%'";
        }
        return searchCondition;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
    
    
}
