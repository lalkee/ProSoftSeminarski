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
public class CustomerType extends AbstractDomainObject{
    private int idCustomerType;
    private String name;
    private double discount;

    public CustomerType() {
    }

    public CustomerType(int id, String name, double discount) {
        this.idCustomerType = id;
        this.name = name;
        this.discount = discount;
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
        final CustomerType other = (CustomerType) obj;
        if (this.idCustomerType != other.idCustomerType) {
            return false;
        }
        if (Double.doubleToLongBits(this.discount) != Double.doubleToLongBits(other.discount)) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }
    
    

    public int getIdCustomerType() {
        return idCustomerType;
    }

    public void setIdCustomerType(int idCustomerType) {
        this.idCustomerType = idCustomerType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    @Override
    public List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException{
        List<AbstractDomainObject> list = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("idCustomerType");
            String name = rs.getString("name");
            double discount = rs.getDouble("discount");
            list.add(new CustomerType(id, name, discount));
        }
        return list;        
    }

    @Override
    public String getTableName() {
        return "customertype";
    }

    @Override
    public String getPrimaryKeyName() {
        return "idCustomerType";
    }

    @Override
    public String getColumnNames() {
        return "name, discount";            
    }

    @Override
    public String getInsertValues() {
        return String.format("'%s', %f", name, discount);
    }

    @Override
    public String getUpdateValues() {
        return String.format("name='%s', discount=%f", name, discount);
        
    }

    @Override
    public String getPrimaryKey() {
        return "idCustomerType = " + idCustomerType;        
    }

    @Override
    public String getAlias() {
        return "ct";
    }

    @Override
    public String getJoinClause() {
        return "";
    }

    @Override
    public String getCondition() {
        return String.format("WHERE idCustomerType = %d", idCustomerType);
    }

    @Override
    public String getSearchCondition() {
        String searchCondition = "WHERE 1=1";
        if (name != null && !name.isEmpty()) {
            searchCondition += String.format(" AND name LIKE '%%%s%%'", name);
        }
        if (discount > 0) {
            searchCondition += String.format(" AND discount = %f", discount);
        }
        return searchCondition;        
    }
    
    @Override
    public String toString() {
        return name + " (" + discount + "% off)";
    }    
}
