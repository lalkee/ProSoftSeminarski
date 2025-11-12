/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import constants.Constants;
import domain.AbstractDomainObject;
import java.io.FileInputStream;
import java.sql.*;
import java.util.List;
import java.util.Properties;

/**
 *
 * @author Milan
 */
public class DatabaseBroker {
    private Connection connection;
    
    public void connect() throws Exception{
        Properties properties = new Properties();
        try {
            properties.load(new FileInputStream(Constants.DB_PARAMS_LOCATION));
            String url = properties.getProperty(Constants.DB_URL_KEY);
            String username = properties.getProperty(Constants.DB_USERNAME_KEY);
            String password = properties.getProperty(Constants.DB_PASSWORD_KEY);
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to database: " + connection.getMetaData().getURL());
            System.out.println("User: " + connection.getMetaData().getUserName());
            
            connection.setAutoCommit(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    public void close() throws SQLException{
        connection.close();
    }
    
    public void commit() throws SQLException{
        connection.commit();
    }
    
    public void rollback() throws SQLException{
        connection.rollback();
    }
    
    public <T extends AbstractDomainObject> List<T> getAll(AbstractDomainObject domainObject) throws SQLException{
        String query = "SELECT "+domainObject.getSelectColumns()+" FROM "+domainObject.getTableName()+" "+domainObject.getAlias()
                +" "+domainObject.getJoinClause()+" "+domainObject.getSearchCondition();
        System.out.println(query);
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(query);
        return (List<T>) domainObject.getAll(rs);
    }
    
    public void update(AbstractDomainObject domainObject) throws SQLException{
        String query = "UPDATE " + domainObject.getTableName() + " SET "
         + domainObject.getUpdateValues() + " WHERE " + domainObject.getPrimaryKey();
        System.out.println(query);
        PreparedStatement ps = connection.prepareStatement(query);
        ps.executeUpdate();
        ps.close();
    }
    
    public Long insert(AbstractDomainObject domainObject) throws Exception {
        String query = "INSERT INTO " + domainObject.getTableName() + " (" + domainObject.getColumnNames() + ") VALUES (" + domainObject.getInsertValues() + ")";
        System.out.println(query);
        PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        ps.executeUpdate();
        ResultSet resultSet = ps.getGeneratedKeys();
        long id = -1;
        if (resultSet.next()) {
            id = resultSet.getInt(1);
        }
        resultSet.close();
        ps.close();
        return id;
    }

    public void delete(AbstractDomainObject domainObject) throws Exception {
        String query = "DELETE FROM " + domainObject.getTableName() + " WHERE " + domainObject.getPrimaryKey();
        System.out.println(query);
        PreparedStatement ps = connection.prepareStatement(query);
        ps.executeUpdate();
        ps.close();
    }    

}
