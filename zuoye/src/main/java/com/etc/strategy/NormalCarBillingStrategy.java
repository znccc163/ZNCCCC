package com.etc.strategy;

import com.etc.entity.Vehicle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Slf4j
@Component
public class NormalCarBillingStrategy implements BillingStrategy {

    private static final BigDecimal RATE = new BigDecimal("0.5");

    @Override
    public BigDecimal calculateToll(Vehicle vehicle, int distance) {
        BigDecimal toll = RATE.multiply(new BigDecimal(distance));

        log.info("普通车辆收费: 车牌={}, 距离={}km, 费用={}元",
                vehicle.getPlateNumber(), distance, toll);

        return toll;
    }

    @Override
    public String getStrategyName() {
        return "普通车辆收费（0.5元/公里）";
    }
}
