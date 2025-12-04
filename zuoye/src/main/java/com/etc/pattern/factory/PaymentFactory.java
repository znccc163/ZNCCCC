package com.etc.pattern.factory;

public class PaymentFactory {
    public static PaymentMethod createPayment(String type) {
        return switch (type.toUpperCase()) {
            case "WECHAT" -> new WeChatPayment();
            case "ALIPAY" -> new AlipayPayment();
            case "BANKCARD" -> new BankCardPayment();
            default -> throw new IllegalArgumentException("不支持的支付方式: " + type);
        };
    }
}
