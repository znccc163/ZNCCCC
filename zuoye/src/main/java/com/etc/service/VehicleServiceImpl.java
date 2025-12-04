package com.etc.service.impl;

import com.etc.entity.Vehicle;
import com.etc.repository.VehicleRepository;
import com.etc.service.VehicleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service("realVehicleService")
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    public Vehicle getVehicleInfo(String plateNumber) {
        log.info("从数据库查询车辆信息: {}", plateNumber);
        return vehicleRepository.findByPlateNumber(plateNumber)
                .orElseThrow(() -> new RuntimeException("车辆不存在: " + plateNumber));
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        log.info("从数据库查询所有车辆");
        return vehicleRepository.findAll();
    }

    @Override
    @Transactional
    public void updateVehicle(Vehicle vehicle) {
        log.info("更新车辆信息: {}", vehicle.getPlateNumber());
        vehicleRepository.save(vehicle);
    }

    @Override
    @Transactional
    public void deleteVehicle(Long id) {
        log.info("删除车辆: ID={}", id);
        vehicleRepository.deleteById(id);
    }
}
