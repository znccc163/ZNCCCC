package com.etc.pattern.factory;

import java.math.BigDecimal;

public interface PaymentMethod {
    PaymentResult pay(BigDecimal amount, String accountId);
    PaymentResult refund(String transactionId, BigDecimal amount);
}
