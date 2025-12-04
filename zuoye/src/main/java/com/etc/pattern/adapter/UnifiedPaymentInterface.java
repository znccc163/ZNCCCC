package com.etc.pattern.adapter;

import java.math.BigDecimal;

public interface UnifiedPaymentInterface {
    PaymentResponse charge(String orderId, BigDecimal amount, String userId);
    PaymentResponse refund(String orderId, BigDecimal amount);
}
