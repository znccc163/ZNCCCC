package com.etc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class InvoiceRequest {
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotBlank(message = "发票类型不能为空")
    private String invoiceType;

    @NotBlank(message = "发票抬头不能为空")
    private String title;

    private String taxNo;

    @NotNull(message = "发票金额不能为空")
    @Positive(message = "发票金额必须大于0")
    private BigDecimal amount;

    private List<Long> tollRecordIds;
}
