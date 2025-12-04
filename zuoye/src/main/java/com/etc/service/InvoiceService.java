package com.etc.service;

import com.etc.dto.InvoiceRequest;
import com.etc.entity.Invoice;
import java.util.List;

public interface InvoiceService {
    Invoice createInvoice(InvoiceRequest request);
    Invoice getInvoiceById(Long id);
    List<Invoice> getInvoicesByUserId(Long userId);
    void issueInvoice(Long invoiceId);
}
