package com.bar_code_invoice.entity;

import com.bar_code_invoice.model.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class InvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long invoiceItemId;

    @ManyToOne
    private Product product;

    @ManyToOne
    private Invoice invoice;

    private Status status = Status.PENDING;
    private Integer quantity =1;

}
