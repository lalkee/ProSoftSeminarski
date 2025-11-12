/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.*;
import java.util.List;

/**
 *
 * @author Milan
 */
public abstract class AbstractDomainObject implements Serializable {

    public AbstractDomainObject() {
    }
    public abstract String getTableName();
    public abstract String getPrimaryKeyName();
    public abstract String getColumnNames();
    public String getSelectColumns() {
        return "*";
    }
    public abstract String getInsertValues();
    public abstract String getUpdateValues();
    public abstract String getPrimaryKey();
    public abstract String getAlias();
    public abstract String getJoinClause();
    public abstract String getCondition();
    public abstract String getSearchCondition();
    public abstract List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException;  
}
