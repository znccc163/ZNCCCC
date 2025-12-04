package com.etc.pattern.adapter;

import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;

@Slf4j
public class WeChatPayAdapter implements UnifiedPaymentInterface {
    private final WeChatPaySDK weChatPaySDK;

    public WeChatPayAdapter() {
        this.weChatPaySDK = new WeChatPaySDK();
    }

    @Override
    public PaymentResponse charge(String orderId, BigDecimal amount, String userId) {
        log.info("适配微信支付接口");
        // 微信金额单位是分，需要转换
        int totalFee = amount.multiply(new BigDecimal("100")).intValue();

        WeChatPaySDK.WeChatPayResult result = weChatPaySDK.unifiedOrder(
                orderId,
                totalFee,
                userId
        );

        return new PaymentResponse(
                result.isSuccess(),
                result.getMsg(),
                result.getPrepayId()
        );
    }

    @Override
    public PaymentResponse refund(String orderId, BigDecimal amount) {
        log.info("适配微信退款接口");
        int refundFee = amount.multiply(new BigDecimal("100")).intValue();

        WeChatPaySDK.WeChatPayResult result = weChatPaySDK.refundOrder(
                orderId,
                refundFee
        );

        return new PaymentResponse(
                result.isSuccess(),
                result.getMsg()
        );
    }
}
