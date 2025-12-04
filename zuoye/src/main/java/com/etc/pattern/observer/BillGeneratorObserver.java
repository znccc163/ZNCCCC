package com.etc.pattern.observer;

import com.etc.entity.TollRecord;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BillGeneratorObserver implements TollEventObserver {
    @Override
    public void update(TollRecord record) {
        log.info("【账单生成】记录ID: {}, 车牌: {}, 金额: {}元",
                record.getId(),
                record.getPlateNumber(),
                record.getActualAmount());
        // 生成电子账单逻辑
    }
}
