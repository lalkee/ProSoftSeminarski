/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import domain.Book;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Milan
 */
public class TableModelBook extends AbstractTableModel {
    
    private List<Book> books;
    private String[] columns = {"Title","Author","Genre","Page Count","Price"};

    public TableModelBook(List<Book> books) {
        this.books = books;
    }

    public List<Book> getBooks() {
        return books;
    }
    
    
    
    @Override
    public int getRowCount() {
        return books.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Book book = books.get(rowIndex);
        switch (columnIndex) {
            case 0: return book.getTitle();
            case 1: return book.getAuthor();
            case 2: return book.getGenre();
            case 3: return book.getPageCount();
            case 4: return book.getPrice();
            default: return null;
        }
    }
    
    public Object getValueAt(int rowIndex) {
        Book book = books.get(rowIndex);
        return book;
    }
    

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
    
    public Book getBook(int index){
        return books.get(index);
    }
    
}
