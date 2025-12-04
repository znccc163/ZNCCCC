package com.etc.pattern.factory;

import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
public class WeChatPayment implements PaymentMethod {
    @Override
    public PaymentResult pay(BigDecimal amount, String accountId) {
        log.info("微信支付: 账户={}, 金额={}", accountId, amount);
        // 模拟微信支付逻辑
        String transactionId = "WX" + UUID.randomUUID().toString();
        return new PaymentResult(true, "微信支付成功", transactionId);
    }

    @Override
    public PaymentResult refund(String transactionId, BigDecimal amount) {
        log.info("微信退款: 交易号={}, 金额={}", transactionId, amount);
        return new PaymentResult(true, "微信退款成功");
    }
}
