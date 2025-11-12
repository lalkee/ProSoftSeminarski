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
public class Book extends AbstractDomainObject{
    private int idBook;
    private String title;
    private String author;
    private BookGenre genre;
    private int pageCount;
    private double price;

    public Book() {
    }

    public Book(int idBook, String title, String author, BookGenre genre, int pageCount, double price) {
        this.idBook = idBook;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.pageCount = pageCount;
        this.price = price;
    }

    public void setIdBook(int idBook) {
        this.idBook = idBook;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(BookGenre genre) {
        this.genre = genre;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    

    public int getIdBook() {
        return idBook;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public BookGenre getGenre() {
        return genre;
    }

    public int getPageCount() {
        return pageCount;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("Book{id=%s, title=%s, author=%s, genre=%s, pageCount=%d, price=%f}", idBook, title, author, genre, pageCount, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Book other = (Book) obj;
        if(this.idBook != other.idBook)
            return false;
        if(!this.title.equals(other.title))
            return false;
        if(!this.author.equals(other.author))
            return false;
        if(!this.genre.equals(other.genre))
            return false;
        if(this.pageCount!=other.pageCount)
            return false;
        return this.price==other.price;
    }
    
    @Override
    public List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException{
        List<AbstractDomainObject> list = new ArrayList<>();
        while (rs.next()) {            
            int idBook = rs.getInt("idBook");
            String title = rs.getString("title");
            String author = rs.getString("author");
            BookGenre genre = BookGenre.valueOf(rs.getString("genre"));
            int pageCount = rs.getInt("pageCount");
            double price = rs.getDouble("price");
            
            list.add(new Book(idBook, title, author, genre, pageCount, price));
        }
        return list;
    }

    @Override
    public String getTableName() {
        return "book";
    }

    @Override
    public String getPrimaryKeyName() {
        return "idBook";
    }

    @Override
    public String getColumnNames() {
        return "title,author,genre,pageCount,price";
    }

    @Override
    public String getInsertValues() {
        return String.format("'%s','%s','%s',%d,%f", title, author, genre, pageCount, price);
    }

    @Override
    public String getUpdateValues() {
        return String.format(
        "title='%s', author='%s', genre='%s', pageCount=%d, price=%f",title, author, genre, pageCount, price);
    }

    @Override
    public String getPrimaryKey() {
        return "idBook = "+idBook;
    }

    @Override
    public String getAlias() {
        return "b";
    }

    @Override
    public String getJoinClause() {
        return "";
    }

    @Override
    public String getCondition() {
        return String.format("WHERE bookId LIKE %d", idBook);
    }

    @Override
    public String getSearchCondition() {
        String searchCondition = "WHERE 1=1";
        if(title != null && title != "")
            searchCondition += (String.format(" AND title LIKE '%s'", title));
        if(author != null && author != "")
            searchCondition += (String.format(" AND author LIKE '%s'", author));
        if(genre != null)
            searchCondition += (String.format(" AND genre LIKE '%s'", genre));
        System.out.println("Book.java: "+searchCondition);
        return searchCondition;
    }
    
    
}
