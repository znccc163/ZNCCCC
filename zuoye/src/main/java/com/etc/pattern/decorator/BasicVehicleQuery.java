package com.etc.pattern.decorator;

import com.etc.entity.Vehicle;
import com.etc.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class BasicVehicleQuery implements VehicleQuery {
    private final VehicleRepository vehicleRepository;

    @Override
    public Vehicle query(String plateNumber) {
        log.info("基础查询车辆信息: {}", plateNumber);
        return vehicleRepository.findByPlateNumber(plateNumber)
                .orElseThrow(() -> new RuntimeException("车辆不存在: " + plateNumber));
    }
}
