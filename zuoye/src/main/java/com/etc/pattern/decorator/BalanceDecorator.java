package com.etc.pattern.decorator;

import com.etc.entity.Account;
import com.etc.entity.Vehicle;
import com.etc.repository.AccountRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BalanceDecorator extends VehicleQueryDecorator {
    private final AccountRepository accountRepository;

    public BalanceDecorator(VehicleQuery query, AccountRepository repository) {
        super(query);
        this.accountRepository = repository;
    }

    @Override
    public Vehicle query(String plateNumber) {
        Vehicle vehicle = super.query(plateNumber);
        log.info("装饰器: 附加账户余额信息");
        Account account = accountRepository.findByUserId(vehicle.getUser().getId())
                .orElse(null);
        // 这里可以设置一个扩展字段
        log.info("车辆 {} 关联账户余额: {}", plateNumber,
                account != null ? account.getBalance() : "无");
        return vehicle;
    }
}
