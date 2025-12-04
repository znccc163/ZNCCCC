package com.etc.service.impl;

import com.etc.dto.InvoiceRequest;
import com.etc.entity.Invoice;
import com.etc.entity.User;
import com.etc.repository.InvoiceRepository;
import com.etc.repository.UserRepository;
import com.etc.service.InvoiceService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public Invoice createInvoice(InvoiceRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        Invoice invoice = new Invoice();
        invoice.setUser(user);
        invoice.setInvoiceNo("INV" + System.currentTimeMillis());
        invoice.setInvoiceType(request.getInvoiceType());
        invoice.setTitle(request.getTitle());
        invoice.setTaxNo(request.getTaxNo());
        invoice.setAmount(request.getAmount());
        invoice.setStatus((byte) 0); // 待开具

        try {
            invoice.setTollRecordIds(objectMapper.writeValueAsString(request.getTollRecordIds()));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("序列化通行记录ID失败", e);
        }

        invoice = invoiceRepository.save(invoice);
        log.info("创建发票: {}", invoice.getInvoiceNo());

        return invoice;
    }

    @Override
    public Invoice getInvoiceById(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("发票不存在"));
    }

    @Override
    public List<Invoice> getInvoicesByUserId(Long userId) {
        return invoiceRepository.findByUserId(userId);
    }

    @Override
    @Transactional
    public void issueInvoice(Long invoiceId) {
        Invoice invoice = getInvoiceById(invoiceId);
        invoice.setStatus((byte) 1); // 已开具
        invoice.setIssueTime(LocalDateTime.now());
        invoiceRepository.save(invoice);

        log.info("开具发票: {}", invoice.getInvoiceNo());
    }
}
