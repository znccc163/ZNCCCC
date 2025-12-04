package com.etc.pattern.factory;

import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
public class BankCardPayment implements PaymentMethod {
    @Override
    public PaymentResult pay(BigDecimal amount, String accountId) {
        log.info("银行卡支付: 账户={}, 金额={}", accountId, amount);
        String transactionId = "BANK" + UUID.randomUUID().toString();
        return new PaymentResult(true, "银行卡支付成功", transactionId);
    }

    @Override
    public PaymentResult refund(String transactionId, BigDecimal amount) {
        log.info("银行卡退款: 交易号={}, 金额={}", transactionId, amount);
        return new PaymentResult(true, "银行卡退款成功");
    }
}
