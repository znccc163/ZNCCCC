package com.etc.controller;

import com.etc.dto.InvoiceRequest;
import com.etc.entity.Invoice;
import com.etc.service.InvoiceService;
import com.etc.util.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/invoice")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping
    public ResponseEntity<?> createInvoice(@Valid @RequestBody InvoiceRequest request) {
        try {
            Invoice invoice = invoiceService.createInvoice(request);
            return ResponseUtil.success("创建成功", invoice);
        } catch (Exception e) {
            log.error("创建发票失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getInvoice(@PathVariable Long id) {
        try {
            Invoice invoice = invoiceService.getInvoiceById(id);
            return ResponseUtil.success("查询成功", invoice);
        } catch (Exception e) {
            log.error("查询发票失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getInvoicesByUserId(@PathVariable Long userId) {
        try {
            List<Invoice> invoices = invoiceService.getInvoicesByUserId(userId);
            return ResponseUtil.success("查询成功", invoices);
        } catch (Exception e) {
            log.error("查询发票列表失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/issue")
    public ResponseEntity<?> issueInvoice(@PathVariable Long id) {
        try {
            invoiceService.issueInvoice(id);
            return ResponseUtil.success("开具成功");
        } catch (Exception e) {
            log.error("开具发票失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }
}
