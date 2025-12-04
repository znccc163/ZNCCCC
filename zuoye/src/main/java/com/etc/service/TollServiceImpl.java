package com.etc.service.impl;

import com.etc.dto.TollRequest;
import com.etc.entity.TollRecord;
import com.etc.pattern.observer.*;
import com.etc.pattern.template.HighwayTollProcess;
import com.etc.pattern.template.TollResult;
import com.etc.repository.TollRecordRepository;
import com.etc.service.TollService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TollServiceImpl implements TollService {

    private final TollRecordRepository tollRecordRepository;
    private final HighwayTollProcess highwayTollProcess;
    private final TollEventSubject tollEventSubject;

    @Override
    public TollResult processToll(TollRequest request) {
        log.info("处理通行请求: 车牌={}, 闸口={}", request.getPlateNumber(), request.getGateId());

        // 使用模板方法模式处理通行
        TollResult result = highwayTollProcess.processToll(
                request.getPlateNumber(),
                request.getGateId()
        );

        // 如果通行成功，触发观察者通知
        if (result.isSuccess()) {
            List<TollRecord> records = tollRecordRepository.findByPlateNumber(request.getPlateNumber());
            if (!records.isEmpty()) {
                TollRecord latestRecord = records.get(records.size() - 1);
                tollEventSubject.notifyObservers(latestRecord);
            }
        }

        return result;
    }

    @Override
    public List<TollRecord> getTollRecords(String plateNumber) {
        log.info("查询通行记录: 车牌={}", plateNumber);
        return tollRecordRepository.findByPlateNumber(plateNumber);
    }

    @Override
    public List<TollRecord> getTollRecordsByDateRange(String plateNumber, String startDate, String endDate) {
        log.info("查询通行记录: 车牌={}, 时间范围={} 至 {}", plateNumber, startDate, endDate);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime start = LocalDateTime.parse(startDate + " 00:00:00", formatter);
        LocalDateTime end = LocalDateTime.parse(endDate + " 23:59:59", formatter);

        return tollRecordRepository.findByPlateNumberAndTimeRange(plateNumber, start, end);
    }
}
