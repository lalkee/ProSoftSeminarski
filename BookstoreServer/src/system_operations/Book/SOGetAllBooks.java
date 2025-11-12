/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Book;

import domain.AbstractDomainObject;
import domain.Book;
import java.util.List;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOGetAllBooks extends AbstractSystemOperation<List<Book>> {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot get all Books from a null object.");
        }

        if (!(domainObject instanceof Book)) {
            throw new Exception("Invalid object type. Expected Book.");
        }
    }


    @Override
    protected List<Book> performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        return dbb.getAll(domainObject);
    }
}
    

