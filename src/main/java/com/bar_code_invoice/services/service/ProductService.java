package com.bar_code_invoice.services.service;

import com.bar_code_invoice.entity.Product;

public interface ProductService {

    public Product save(Product product);

    public Product findByBarcode(String barcode);

}
