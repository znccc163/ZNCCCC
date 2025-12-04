package com.etc.pattern.strategy;

import com.etc.entity.Vehicle;
import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;

@Slf4j
public class TollContext {
    private TollStrategy strategy;

    public void setStrategy(TollStrategy strategy) {
        this.strategy = strategy;
        log.info("切换收费策略: {}", strategy.getStrategyName());
    }

    public BigDecimal calculateToll(Vehicle vehicle, int distance) {
        if (strategy == null) {
            throw new IllegalStateException("收费策略未设置");
        }
        return strategy.calculateToll(vehicle, distance);
    }
}
