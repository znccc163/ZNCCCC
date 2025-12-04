package com.etc.pattern.adapter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class WeChatPaySDK {

    @Data
    @AllArgsConstructor
    public static class WeChatPayResult {
        private boolean success;
        private String msg;
        private String prepayId;
    }

    public WeChatPayResult unifiedOrder(String outTradeNo, int totalFee, String openId) {
        log.info("微信SDK统一下单: outTradeNo={}, totalFee={}, openId={}",
                outTradeNo, totalFee, openId);
        return new WeChatPayResult(true, "下单成功", "WX" + System.currentTimeMillis());
    }

    public WeChatPayResult refundOrder(String outTradeNo, int refundFee) {
        log.info("微信SDK退款: outTradeNo={}, refundFee={}", outTradeNo, refundFee);
        return new WeChatPayResult(true, "退款成功", null);
    }
}
