/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Receipt;

import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.Receipt;
import domain.ReceiptItem;
import java.util.List;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SODeleteReceipt extends AbstractSystemOperation {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot delete a null Receipt.");
        }

        if (!(domainObject instanceof Receipt)) {
            throw new Exception("Invalid object type. Expected Receipt.");
        }

        Receipt receipt = (Receipt) domainObject;

        if (receipt.getIdReceipt() <= 0) {
            throw new Exception("Invalid Receipt ID. Cannot delete receipt.");
        }
    }


    @Override
    protected Void performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        Receipt receipt = (Receipt) domainObject;

        ReceiptItem template = new ReceiptItem();
        template.setIdReceipt(receipt.getIdReceipt());
        List<ReceiptItem> items = (List<ReceiptItem>) (List<?>) dbb.getAll(template);

        for (ReceiptItem item : items) {
            dbb.delete(item);
        }

        dbb.delete(receipt);

        return null;
    }
    
}
