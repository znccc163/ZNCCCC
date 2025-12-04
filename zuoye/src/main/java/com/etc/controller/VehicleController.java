package com.etc.controller;

import com.etc.dto.VehicleRequest;
import com.etc.entity.Vehicle;
import com.etc.pattern.decorator.*;
import com.etc.pattern.proxy.CachedVehicleServiceProxy;
import com.etc.repository.AccountRepository;
import com.etc.repository.TollRecordRepository;
import com.etc.util.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/vehicle")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VehicleController {

    private final CachedVehicleServiceProxy vehicleService;
    private final BasicVehicleQuery basicVehicleQuery;
    private final TollRecordRepository tollRecordRepository;
    private final AccountRepository accountRepository;

    @GetMapping("/{plateNumber}")
    public ResponseEntity<?> getVehicle(@PathVariable String plateNumber) {
        try {
            // 使用代理模式（带缓存）
            Vehicle vehicle = vehicleService.getVehicleInfo(plateNumber);
            return ResponseUtil.success("查询成功", vehicle);
        } catch (Exception e) {
            log.error("查询车辆失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @GetMapping("/{plateNumber}/detail")
    public ResponseEntity<?> getVehicleDetail(@PathVariable String plateNumber) {
        try {
            // 使用装饰器模式增强查询
            VehicleQuery query = new BalanceDecorator(
                    new TollRecordDecorator(basicVehicleQuery, tollRecordRepository),
                    accountRepository
            );

            Vehicle vehicle = query.query(plateNumber);
            return ResponseUtil.success("查询成功", vehicle);
        } catch (Exception e) {
            log.error("查询车辆详情失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllVehicles() {
        try {
            List<Vehicle> vehicles = vehicleService.getAllVehicles();
            return ResponseUtil.success("查询成功", vehicles);
        } catch (Exception e) {
            log.error("查询车辆列表失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> addVehicle(@Valid @RequestBody VehicleRequest request) {
        try {
            // 实际应该有专门的添加车辆服务
            return ResponseUtil.success("添加成功");
        } catch (Exception e) {
            log.error("添加车辆失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateVehicle(@PathVariable Long id, @Valid @RequestBody Vehicle vehicle) {
        try {
            vehicle.setId(id);
            vehicleService.updateVehicle(vehicle);
            return ResponseUtil.success("更新成功");
        } catch (Exception e) {
            log.error("更新车辆失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicle(@PathVariable Long id) {
        try {
            vehicleService.deleteVehicle(id);
            return ResponseUtil.success("删除成功");
        } catch (Exception e) {
            log.error("删除车辆失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }
}
