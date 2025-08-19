package com.bar_code_invoice.services.impl;

import com.bar_code_invoice.entity.Invoice;
import com.bar_code_invoice.entity.InvoiceItem;
import com.bar_code_invoice.entity.Product;
import com.bar_code_invoice.model.Status;
import com.bar_code_invoice.repository.InvoiceItemRepository;
import com.bar_code_invoice.repository.InvoiceRepository;
import com.bar_code_invoice.services.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceItemRepository invoiceItemRepository;

    @Override
    public void addScannedInvoice(Product product) {
        InvoiceItem item= new InvoiceItem();
        item.setProduct(product);
        invoiceItemRepository.save(item);

    }

    @Override
    public List<InvoiceItem> getPendingItems() {
        return invoiceItemRepository.findByStatus(Status.PENDING);
    }

    @Override
    public Invoice createInvoice() {
        List<InvoiceItem> pending= getPendingItems();
        double totalAmount= pending.stream()
                .mapToDouble( i ->  i.getProduct().getPrice()).sum();

        Invoice invoice= new Invoice();
        invoice.setTotalAmount(totalAmount);
        invoice.setInvoiceNumber(UUID.randomUUID().toString());
        invoiceRepository.save(invoice);
        pending.forEach(i -> {
            i.setStatus(Status.COMPLETED);
            i.setInvoice(invoice);
        });
        invoiceItemRepository.saveAll(pending);
        return invoice;



    }
}
