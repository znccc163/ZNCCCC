package com.etc.pattern.adapter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AlipaySDK {

    @Data
    @AllArgsConstructor
    public static class AlipayResult {
        private String code;
        private String message;
        private String tradeNo;
    }

    public AlipayResult doPay(String outTradeNo, double money, String buyerId) {
        log.info("支付宝SDK支付: outTradeNo={}, money={}, buyerId={}",
                outTradeNo, money, buyerId);
        return new AlipayResult("SUCCESS", "支付成功", "ALI" + System.currentTimeMillis());
    }

    public AlipayResult doRefund(String outTradeNo, double money) {
        log.info("支付宝SDK退款: outTradeNo={}, money={}", outTradeNo, money);
        return new AlipayResult("SUCCESS", "退款成功", null);
    }
}
