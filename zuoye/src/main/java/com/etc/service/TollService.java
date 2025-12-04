package com.etc.service;

import com.etc.dto.TollRequest;
import com.etc.entity.TollRecord;
import com.etc.pattern.template.TollResult;
import java.util.List;

public interface TollService {
    TollResult processToll(TollRequest request);
    List<TollRecord> getTollRecords(String plateNumber);
    List<TollRecord> getTollRecordsByDateRange(String plateNumber, String startDate, String endDate);
}
