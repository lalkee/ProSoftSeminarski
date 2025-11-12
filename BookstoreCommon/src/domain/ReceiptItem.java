/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Milan
 */
public class ReceiptItem extends AbstractDomainObject{
    private int idReceipt;
    private int itemNo;
    private int amount;
    private double price;
    private Book book;

    public ReceiptItem() {
    }

    
    
    public int getIdReceipt() {
        return idReceipt;
    }

    public void setIdReceipt(int idReceipt) {
        this.idReceipt = idReceipt;
    }

    public int getItemNo() {
        return itemNo;
    }

    public void setItemNo(int itemNo) {
        this.itemNo = itemNo;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
        if(book != null)
            this.price = book.getPrice();
    }


    @Override
    public List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException{
        List<AbstractDomainObject> list = new ArrayList<>();
        while (rs.next()) {
            ReceiptItem ri = new ReceiptItem();
            ri.setIdReceipt(rs.getInt("idReceipt"));
            ri.setItemNo(rs.getInt("itemNo"));
            ri.setAmount(rs.getInt("amount"));
            ri.setPrice(rs.getDouble("price"));

            Book b = new Book();
            b.setIdBook(rs.getInt("b.idBook"));
            b.setTitle(rs.getString("b.title"));
            b.setPrice(rs.getDouble("b.price"));

            ri.setBook(b);

            list.add(ri);
        }
        return list;        
    }

    @Override
    public String getTableName() {
        return "receiptitem";
    }

    @Override
    public String getPrimaryKeyName() {
        return "idReceipt, itemNo";
    }

    @Override
    public String getColumnNames() {
        return "idReceipt, itemNo, amount, price, idBook";
    }

    @Override
    public String getInsertValues() {
        return String.format("%d, %d, %d, %f, %d",
                idReceipt,
                itemNo,
                amount,
                price,
                book != null ? book.getIdBook() : null);        
    }

    @Override
    public String getUpdateValues() {
        return String.format("amount=%d, price=%f, idBook=%d",
                amount,
                price,
                book != null ? book.getIdBook() : null);        
    }

    @Override
    public String getPrimaryKey() {
        return String.format("idReceipt=%d AND itemNo=%d", idReceipt, itemNo);    
    }

    @Override
    public String getAlias() {
        return "ri";
    }

    @Override
    public String getJoinClause() {
        return " JOIN book b ON (ri.idBook = b.idBook) ";        
    }

    @Override
    public String getCondition() {
        return String.format("WHERE idReceipt=%d", idReceipt);        
    }

    @Override
    public String getSearchCondition() {
        String condition = "WHERE 1=1";
        if (idReceipt > 0) {
            condition += " AND ri.idReceipt=" + idReceipt;
        }
        return condition;        
    }

    @Override
    public String toString() {
        return "ReceiptItem{" + "idReceipt=" + idReceipt + ", itemNo=" + itemNo + ", amount=" + amount + ", price=" + price + ", book=" + book + '}';
    }
    
    
}
