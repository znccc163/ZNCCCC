package com.etc.strategy;

import com.etc.entity.Vehicle;
import java.math.BigDecimal;

public interface BillingStrategy {
    /**
     * 计算通行费用
     * @param vehicle 车辆信息
     * @param distance 行驶距离（公里）
     * @return 费用金额
     */
    BigDecimal calculateToll(Vehicle vehicle, int distance);

    /**
     * 获取策略名称
     * @return 策略名称
     */
    String getStrategyName();
}
