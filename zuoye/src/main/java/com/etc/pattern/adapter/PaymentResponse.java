package com.etc.pattern.adapter;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentResponse {
    private boolean success;
    private String message;
    private String transactionId;

    public PaymentResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
