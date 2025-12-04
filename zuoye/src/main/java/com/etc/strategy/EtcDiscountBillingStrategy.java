package com.etc.strategy;

import com.etc.entity.Vehicle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Slf4j
@Component
public class EtcDiscountBillingStrategy implements BillingStrategy {

    private static final BigDecimal BASE_RATE = new BigDecimal("0.5");
    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.95"); // 95折

    @Override
    public BigDecimal calculateToll(Vehicle vehicle, int distance) {
        BigDecimal baseToll = BASE_RATE.multiply(new BigDecimal(distance));
        BigDecimal discountedToll = baseToll.multiply(DISCOUNT_RATE);

        log.info("ETC优惠收费: 车牌={}, 距离={}km, 原价={}元, 优惠后={}元",
                vehicle.getPlateNumber(), distance, baseToll, discountedToll);

        return discountedToll;
    }

    @Override
    public String getStrategyName() {
        return "ETC优惠收费（95折）";
    }
}
