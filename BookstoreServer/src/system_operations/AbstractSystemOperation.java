/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations;

import domain.*;
import database.DatabaseBroker;
import java.sql.SQLException;

/**
 *
 * @author Milan
 */
public abstract class AbstractSystemOperation<T> {
    protected DatabaseBroker dbb;

    public AbstractSystemOperation() {
        this.dbb = new DatabaseBroker();
    }

    public final T executeSystemOperation(AbstractDomainObject domainObject) throws Exception {
        T result = null;
        try {
            dbb.connect();
            validate(domainObject);
            result = performSystemOperation(domainObject);
            dbb.commit();
            System.out.println("ASO.java: Commit");
        } catch (Exception e) {
            dbb.rollback();
            System.out.println("ASO.java: Rollback");
            throw e;
        } finally {
            dbb.close();
            System.out.println("ASO.java: Close");

        }
        return result;
    }

    protected abstract void validate(AbstractDomainObject domainObject) throws Exception;

    protected abstract T performSystemOperation(AbstractDomainObject domainObject) throws Exception;
}