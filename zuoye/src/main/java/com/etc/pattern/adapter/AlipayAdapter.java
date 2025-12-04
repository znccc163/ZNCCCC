package com.etc.pattern.adapter;

import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;

@Slf4j
public class AlipayAdapter implements UnifiedPaymentInterface {
    private final AlipaySDK alipaySDK;

    public AlipayAdapter() {
        this.alipaySDK = new AlipaySDK();
    }

    @Override
    public PaymentResponse charge(String orderId, BigDecimal amount, String userId) {
        log.info("适配支付宝支付接口");
        AlipaySDK.AlipayResult result = alipaySDK.doPay(
                orderId,
                amount.doubleValue(),
                userId
        );

        return new PaymentResponse(
                result.getCode().equals("SUCCESS"),
                result.getMessage(),
                result.getTradeNo()
        );
    }

    @Override
    public PaymentResponse refund(String orderId, BigDecimal amount) {
        log.info("适配支付宝退款接口");
        AlipaySDK.AlipayResult result = alipaySDK.doRefund(
                orderId,
                amount.doubleValue()
        );

        return new PaymentResponse(
                result.getCode().equals("SUCCESS"),
                result.getMessage()
        );
    }
}
