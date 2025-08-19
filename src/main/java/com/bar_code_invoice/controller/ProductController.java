package com.bar_code_invoice.controller;

import com.bar_code_invoice.entity.Product;
import com.bar_code_invoice.services.service.InvoiceService;
import com.bar_code_invoice.services.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
@CrossOrigin("*")
public class ProductController {

    private  final ProductService productService;
    private final InvoiceService invoiceService;

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product){
        return ResponseEntity.ok( productService.save(product));
    }

    @GetMapping("/scan/{barcode}")
    public void scanProduct(@PathVariable String barcode ){
        Product byBarcode = productService.findByBarcode(barcode);

        if (byBarcode != null){
            invoiceService.addScannedInvoice(byBarcode);
        }

    }

}
