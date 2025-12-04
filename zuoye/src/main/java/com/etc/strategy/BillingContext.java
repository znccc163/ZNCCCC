package com.etc.strategy;

import com.etc.entity.Vehicle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Slf4j
@Component
public class BillingContext {

    private BillingStrategy strategy;

    public void setStrategy(BillingStrategy strategy) {
        this.strategy = strategy;
        log.info("切换收费策略: {}", strategy.getStrategyName());
    }

    public BigDecimal calculateToll(Vehicle vehicle, int distance) {
        if (strategy == null) {
            throw new IllegalStateException("收费策略未设置");
        }
        return strategy.calculateToll(vehicle, distance);
    }

    public String getCurrentStrategyName() {
        return strategy != null ? strategy.getStrategyName() : "未设置";
    }
}
