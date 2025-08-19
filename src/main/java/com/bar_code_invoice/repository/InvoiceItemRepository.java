package com.bar_code_invoice.repository;

import com.bar_code_invoice.entity.InvoiceItem;
import com.bar_code_invoice.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceItemRepository extends JpaRepository<InvoiceItem,Long> {

    List<InvoiceItem> findByStatus(Status status);
}
