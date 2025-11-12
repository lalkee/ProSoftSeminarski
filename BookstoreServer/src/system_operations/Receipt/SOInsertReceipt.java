/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Receipt;

import system_operations.Book.*;
import domain.AbstractDomainObject;
import domain.Receipt;
import domain.ReceiptItem;
import system_operations.AbstractSystemOperation;

/**
 *
 * @author Milan
 */
public class SOInsertReceipt extends AbstractSystemOperation {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot insert a null Receipt.");
        }

        if (!(domainObject instanceof Receipt)) {
            throw new Exception("Invalid object type. Expected Receipt.");
        }

        Receipt receipt = (Receipt) domainObject;

        if (receipt.getEmployee() == null) {
            throw new Exception("Employee must be assigned to the receipt.");
        }
        if (receipt.getEmployee().getIdEmployee() <= 0) {
            throw new Exception("Invalid employee ID.");
        }

        if (receipt.getCustomer() == null) {
            throw new Exception("Customer must be assigned to the receipt.");
        }
        if (receipt.getCustomer().getIdCustomer() <= 0) {
            throw new Exception("Invalid customer ID.");
        }

        if (receipt.getItems() == null || receipt.getItems().isEmpty()) {
            throw new Exception("Receipt must have at least one item.");
        }

        for (int i = 0; i < receipt.getItems().size(); i++) {
            ReceiptItem item = receipt.getItems().get(i);

            if (item.getBook() == null || item.getBook().getIdBook() <= 0) {
                throw new Exception(String.format("Item %d has invalid book.", i + 1));
            }

            if (item.getAmount() <= 0) {
                throw new Exception(String.format("Item %d has invalid amount.", i + 1));
            }

            if (item.getPrice() <= 0) {
                throw new Exception(String.format("Item %d has invalid price.", i + 1));
            }
        }

        receipt.setDiscount();
        receipt.setTotalAmount();
    }


    @Override
    protected Long performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        Long id = dbb.insert(domainObject);

        Receipt receipt = (Receipt) domainObject;

        int itemNo = 0;
        for (ReceiptItem item : receipt.getItems()) {
            item.setIdReceipt((int) (long) id);
            item.setItemNo(itemNo);
            dbb.insert(item);
            itemNo++;
        }

        return id;
    }
    
}
