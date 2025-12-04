package com.etc.pattern.template;

import com.etc.entity.Account;
import com.etc.entity.TollRecord;
import com.etc.entity.Vehicle;
import com.etc.repository.AccountRepository;
import com.etc.repository.TollRecordRepository;
import com.etc.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class HighwayTollProcess extends TollProcessTemplate {

    private final VehicleRepository vehicleRepository;
    private final AccountRepository accountRepository;
    private final TollRecordRepository tollRecordRepository;

    @Override
    protected boolean validateVehicle(String plateNumber) {
        return vehicleRepository.findByPlateNumber(plateNumber)
                .map(v -> v.getStatus() == 1)
                .orElse(false);
    }

    @Override
    protected BigDecimal calculateAmount(String plateNumber, String gateId) {
        // 模拟距离计算（实际应该根据入口和出口计算）
        int distance = 150; // 假设150公里
        return new BigDecimal(distance).multiply(new BigDecimal("0.5"));
    }

    @Override
    protected boolean checkBalance(String plateNumber, BigDecimal amount) {
        Vehicle vehicle = vehicleRepository.findByPlateNumber(plateNumber).orElse(null);
        if (vehicle == null) return false;

        Account account = accountRepository.findByUserId(vehicle.getUser().getId())
                .orElse(null);
        return account != null && account.getBalance().compareTo(amount) >= 0;
    }

    @Override
    protected void deductAmount(String plateNumber, BigDecimal amount) {
        Vehicle vehicle = vehicleRepository.findByPlateNumber(plateNumber)
                .orElseThrow(() -> new RuntimeException("车辆不存在"));

        Account account = accountRepository.findByUserId(vehicle.getUser().getId())
                .orElseThrow(() -> new RuntimeException("账户不存在"));

        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);
        log.info("扣费成功: 车牌={}, 金额={}元, 余额={}元",
                plateNumber, amount, account.getBalance());
    }

    @Override
    protected void recordToll(String plateNumber, String gateId, BigDecimal amount) {
        Vehicle vehicle = vehicleRepository.findByPlateNumber(plateNumber)
                .orElseThrow(() -> new RuntimeException("车辆不存在"));

        Account account = accountRepository.findByUserId(vehicle.getUser().getId())
                .orElseThrow(() -> new RuntimeException("账户不存在"));

        TollRecord record = new TollRecord();
        record.setPlateNumber(plateNumber);
        record.setVehicle(vehicle);
        record.setExitGate(gateId);
        record.setExitTime(LocalDateTime.now());
        record.setDistance(150);
        record.setAmount(amount);
        record.setActualAmount(amount);
        record.setAccount(account);
        record.setTransactionId("TOLL" + UUID.randomUUID().toString());

        tollRecordRepository.save(record);
        log.info("通行记录已保存: {}", record.getTransactionId());
    }

    @Override
    protected void afterProcess(String plateNumber) {
        log.info("发送高速通行通知: {}", plateNumber);
        // 可以在这里调用通知服务
    }
}
