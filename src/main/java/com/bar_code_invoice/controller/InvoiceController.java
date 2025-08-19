package com.bar_code_invoice.controller;

import com.bar_code_invoice.entity.Invoice;
import com.bar_code_invoice.entity.InvoiceItem;
import com.bar_code_invoice.services.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/invoice")
@CrossOrigin("*")
public class InvoiceController {

    private final InvoiceService invoiceService;

    @GetMapping("cart")
    public ResponseEntity<List<InvoiceItem>> cart(){
        return ResponseEntity.ok(invoiceService.getPendingItems());
    }

    @PostMapping
    public ResponseEntity<Invoice> generate(){
        return ResponseEntity.ok( invoiceService.createInvoice());
    }



}
