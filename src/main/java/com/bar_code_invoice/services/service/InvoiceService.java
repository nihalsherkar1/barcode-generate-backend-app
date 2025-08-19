package com.bar_code_invoice.services.service;

import com.bar_code_invoice.entity.Invoice;
import com.bar_code_invoice.entity.InvoiceItem;
import com.bar_code_invoice.entity.Product;

import java.util.List;

public interface InvoiceService {

    void addScannedInvoice(Product product);

    List<InvoiceItem>  getPendingItems();

    Invoice createInvoice();

}
