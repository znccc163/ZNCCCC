package com.etc.pattern.observer;

import com.etc.entity.TollRecord;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SmsNotificationObserver implements TollEventObserver {
    @Override
    public void update(TollRecord record) {
        log.info("【短信通知】车辆: {}, 通行费用: {}元, 余额: {}元",
                record.getPlateNumber(),
                record.getActualAmount(),
                record.getAccount().getBalance());
        // 实际应该调用短信服务接口
    }
}
