/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system_operations.Receipt;

import controller.Controller;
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
public class SOUpdateReceipt extends AbstractSystemOperation {

    @Override
    protected void validate(AbstractDomainObject domainObject) throws Exception {
        if (domainObject == null) {
            throw new Exception("Cannot update a null Receipt.");
        }

        if (!(domainObject instanceof Receipt)) {
            throw new Exception("Invalid object type. Expected Receipt.");
        }

        Receipt receipt = (Receipt) domainObject;

        if (receipt.getIdReceipt() <= 0) {
            throw new Exception("Invalid Receipt ID. Cannot update.");
        }

        if (receipt.getEmployee() == null || receipt.getEmployee().getIdEmployee() <= 0) {
            throw new Exception("Invalid Employee.");
        }

        if (receipt.getCustomer() == null || receipt.getCustomer().getIdCustomer() <= 0) {
            throw new Exception("Invalid Customer.");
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

    }


    @Override
    protected Void performSystemOperation(AbstractDomainObject domainObject) throws Exception {
        Receipt receipt = (Receipt) domainObject;

        List<ReceiptItem> items = receipt.getItems();

        ReceiptItem template = new ReceiptItem();
        template.setIdReceipt(receipt.getIdReceipt());
        List<ReceiptItem> oldItems = (List<ReceiptItem>) (List<?>) dbb.getAll(template);

        System.out.println(receipt);
        dbb.update(receipt);

        for (ReceiptItem item : items) {
            item.setIdReceipt(receipt.getIdReceipt());
            boolean exists = false;

            for (ReceiptItem oldItem : oldItems) {
                if (item.getItemNo() == oldItem.getItemNo()) {
                    exists = true;
                    if (!item.equals(oldItem)) {
                        dbb.update(item);
                    }
                    break;
                }
            }

            if (!exists) {
                dbb.insert(item);
            }
        }

        for (ReceiptItem oldItem : oldItems) {
            boolean stillExists = false;
            for (ReceiptItem item : items) {
                if (oldItem.getItemNo() == item.getItemNo()) {
                    stillExists = true;
                    break;
                }
            }

            if (!stillExists) {
                dbb.delete(oldItem);
            }
        }

        return null;
    }

    
}
