package com.etc.pattern.strategy;

import com.etc.entity.Vehicle;
import java.math.BigDecimal;

public interface TollStrategy {
    BigDecimal calculateToll(Vehicle vehicle, int distance);
    String getStrategyName();
}
