package com.etc.strategy;  // 确保包名正确

import com.etc.entity.Vehicle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Slf4j
@Component
public class HolidayFreeBillingStrategy implements BillingStrategy {
    @Override
    public BigDecimal calculateToll(Vehicle vehicle, int distance) {
        log.info("节假日免费通行: 车牌={}, 距离={}km",
                vehicle.getPlateNumber(), distance);
        return BigDecimal.ZERO;
    }

    @Override
    public String getStrategyName() {
        return "节假日免费";
    }
}
