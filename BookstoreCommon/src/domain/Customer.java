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
public class Customer extends AbstractDomainObject{
    private int idCustomer;
    private String firstName;
    private String lastName;
    private String email;
    private CustomerType customerType;

    public Customer() {
    }

    public Customer(int id, String firstName, String lastName, String email, CustomerType customerType) {
        this.idCustomer = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.customerType = customerType;
    }

    @Override
    public String getSelectColumns() {
        return "idCustomer, firstName, lastName, email, ct.idCustomerType, ct.name, ct.discount";
    }

    public int getIdCustomer() {
        return idCustomer;
    }

    public void setIdCustomer(int idCustomer) {
        this.idCustomer = idCustomer;
    }

    public String getFirstName() {
        return firstName;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Customer other = (Customer) obj;
        if (this.idCustomer != other.idCustomer) {
            return false;
        }
        if (!Objects.equals(this.firstName, other.firstName)) {
            return false;
        }
        if (!Objects.equals(this.lastName, other.lastName)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        return Objects.equals(this.customerType, other.customerType);
    }

    @Override
    public List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException{
        List<AbstractDomainObject> list = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("c.idCustomer");
            String firstName = rs.getString("c.firstName");
            String lastName = rs.getString("c.lastName");
            String email = rs.getString("c.email");

            int typeId = rs.getInt("ct.idCustomerType");
            String typeName = rs.getString("ct.name");
            double discount = rs.getDouble("ct.discount");
            CustomerType type = new CustomerType(typeId, typeName, discount);

            list.add(new Customer(id, firstName, lastName, email, type));
        }
        return list;        
    }

    @Override
    public String getTableName() {
        return "customer";
    }

    @Override
    public String getPrimaryKeyName() {
        return "idCustomer";
    }

    @Override
    public String getColumnNames() {
        return "firstName, lastName, email, idCustomerType";        
    }

    @Override
    public String getInsertValues() {
        return String.format("'%s','%s','%s',%d",
                firstName, lastName, email, customerType.getIdCustomerType());        
    }

    @Override
    public String getUpdateValues() {
        return String.format("firstName='%s', lastName='%s', email='%s', idCustomerType=%d",
                firstName, lastName, email, customerType.getIdCustomerType());        
    }

    @Override
    public String getPrimaryKey() {
        return "idCustomer = " + idCustomer;        
    }

    @Override
    public String getAlias() {
        return "c";
    }

    @Override
    public String getJoinClause() {
      return "JOIN customerType ct ON (c.idCustomerType = ct.idCustomerType)";        
    }

    @Override
    public String getCondition() {
        return String.format("WHERE c.idCustomer = %d", idCustomer);        
    }

    @Override
    public String getSearchCondition() {
        String searchCondition = "WHERE 1=1";
        if (firstName != null && !firstName.isEmpty()) {
            searchCondition += String.format(" AND c.firstName LIKE '%%%s%%'", firstName);
        }
        if (lastName != null && !lastName.isEmpty()) {
            searchCondition += String.format(" AND c.lastName LIKE '%%%s%%'", lastName);
        }
        if (email != null && !email.isEmpty()) {
            searchCondition += String.format(" AND c.email LIKE '%%%s%%'", email);
        }
        if (customerType != null) {
            searchCondition += String.format(" AND c.idCustomerType = %d", customerType.getIdCustomerType());
        }
        return searchCondition;        
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
    
    
}
