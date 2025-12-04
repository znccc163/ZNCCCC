package com.etc.pattern.decorator;

import com.etc.entity.Vehicle;
import com.etc.repository.TollRecordRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TollRecordDecorator extends VehicleQueryDecorator {
    private final TollRecordRepository tollRecordRepository;

    public TollRecordDecorator(VehicleQuery query, TollRecordRepository repository) {
        super(query);
        this.tollRecordRepository = repository;
    }

    @Override
    public Vehicle query(String plateNumber) {
        Vehicle vehicle = super.query(plateNumber);
        log.info("装饰器: 附加通行记录信息");
        vehicle.setTollRecords(tollRecordRepository.findByPlateNumber(plateNumber));
        return vehicle;
    }
}
