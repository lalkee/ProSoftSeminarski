/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Receipt;

import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.*;
import java.util.List;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOGetAllReceipts extends AbstractSystemOperation<List<Receipt>> {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot get all Receipts from a null object.");
        }

        if (!(domainObject instanceof Receipt)) {
            throw new Exception("Invalid object type. Expected Receipt.");
        }
    }
    @Override
    protected List<Receipt> performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        List<Receipt> receipts = (List<Receipt>) (List<?>) dbb.getAll(domainObject);

        for (Receipt receipt : receipts) {
            ReceiptItem template = new ReceiptItem();
            template.setIdReceipt(receipt.getIdReceipt());
            List<ReceiptItem> items = (List<ReceiptItem>) (List<?>) dbb.getAll(template);
            receipt.setItems(items);
        }

        return receipts;
    }
}
    

