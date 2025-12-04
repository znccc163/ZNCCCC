package com.etc.pattern.template;

import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;

@Slf4j
public abstract class TollProcessTemplate {

    // 模板方法 - 定义算法骨架
    public final TollResult processToll(String plateNumber, String gateId) {
        log.info("开始处理通行: 车牌={}, 闸口={}", plateNumber, gateId);

        // 1. 验证车辆
        if (!validateVehicle(plateNumber)) {
            return TollResult.failure("车辆验证失败");
        }

        // 2. 计算费用
        BigDecimal amount = calculateAmount(plateNumber, gateId);
        if (amount == null) {
            return TollResult.failure("费用计算失败");
        }

        // 3. 检查余额
        if (!checkBalance(plateNumber, amount)) {
            return TollResult.failure("余额不足");
        }

        // 4. 扣费
        try {
            deductAmount(plateNumber, amount);
        } catch (Exception e) {
            log.error("扣费失败", e);
            return TollResult.failure("扣费失败: " + e.getMessage());
        }

        // 5. 记录通行
        recordToll(plateNumber, gateId, amount);

        // 6. 后续处理（钩子方法）
        afterProcess(plateNumber);

        log.info("通行处理完成: 车牌={}, 费用={}元", plateNumber, amount);
        return TollResult.success("通行成功", amount);
    }

    // 抽象方法 - 子类必须实现
    protected abstract boolean validateVehicle(String plateNumber);
    protected abstract BigDecimal calculateAmount(String plateNumber, String gateId);
    protected abstract boolean checkBalance(String plateNumber, BigDecimal amount);
    protected abstract void deductAmount(String plateNumber, BigDecimal amount);
    protected abstract void recordToll(String plateNumber, String gateId, BigDecimal amount);

    // 钩子方法 - 子类可选择性覆盖
    protected void afterProcess(String plateNumber) {
        log.debug("默认后续处理: {}", plateNumber);
    }
}
