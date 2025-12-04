package com.etc.pattern.observer;

import com.etc.entity.TollRecord;
import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;

@Slf4j
public class LowBalanceObserver implements TollEventObserver {
    private static final BigDecimal LOW_BALANCE_THRESHOLD = new BigDecimal("100");

    @Override
    public void update(TollRecord record) {
        BigDecimal balance = record.getAccount().getBalance();
        if (balance.compareTo(LOW_BALANCE_THRESHOLD) < 0) {
            log.warn("【余额预警】车牌: {}, 当前余额: {}元, 请及时充值！",
                    record.getPlateNumber(), balance);
            // 发送预警通知
        }
    }
}
