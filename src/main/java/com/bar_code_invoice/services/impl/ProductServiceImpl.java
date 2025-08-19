package com.bar_code_invoice.services.impl;

import com.bar_code_invoice.entity.Product;
import com.bar_code_invoice.repository.ProductRepository;
import com.bar_code_invoice.services.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product save(Product product) {

        // Save first to get generated ID
        Product save = productRepository.save(product);

        String countryCode = "890";
        String manufacturerCode = "12345"; // Example manufacturer code
        String productCode= String.format("%05d", save.getProductId()); // Zero-padded product ID

        String base =countryCode + manufacturerCode + productCode;
//        calculate the 13th digit  (EAN check digit)

        String gtin= base + calculateCheckDigit(base);
        save.setBarcodeValue(gtin);

        generateBarcodeImage(gtin); // encode the GTIN

        return productRepository.save(save);



    }

    private String calculateCheckDigit(String base12) {
        int sum = 0;
        for(int i=0; i<base12.length(); i++){
            int digit = Character.getNumericValue(base12.charAt(i));
            sum += (i % 2 == 0 ? digit : 3 * digit);
        }
        int mod = sum % 10;
        return (mod == 0) ? "0" : String.valueOf(10 - mod);
    }


    private void generateBarcodeImage (String barcodeValue ){
        try {
            BitMatrix matrix = new MultiFormatWriter().encode(barcodeValue, BarcodeFormat.CODE_128,300, 100);


            Path folder = Paths.get("barcodes");

            if (!Files.exists(folder)){
                Files.createDirectories(folder);
            }


            Path filePath = folder.resolve(barcodeValue + ".png");

            MatrixToImageWriter.writeToPath(matrix,"PNG", filePath);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Product findByBarcode(String barcode) {
        return productRepository.findByBarcodeValue(barcode).orElse(null) ;
    }
}
