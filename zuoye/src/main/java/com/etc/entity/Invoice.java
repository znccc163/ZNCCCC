package com.etc.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "invoice")
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "invoice_no", unique = true, nullable = false, length = 50)
    private String invoiceNo;

    @Column(name = "invoice_type", length = 20)
    private String invoiceType;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(name = "tax_no", length = 50)
    private String taxNo;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "status", nullable = false, columnDefinition = "TINYINT")
    private Byte status = 0;

    @Column(name = "toll_record_ids", columnDefinition = "TEXT")
    private String tollRecordIds;

    @Column(name = "create_time")
    private LocalDateTime createTime;

    @Column(name = "issue_time")
    private LocalDateTime issueTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }
}
