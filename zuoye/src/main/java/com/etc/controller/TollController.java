package com.etc.controller;

import com.etc.dto.TollRequest;
import com.etc.entity.TollRecord;
import com.etc.pattern.template.TollResult;
import com.etc.service.TollService;
import com.etc.util.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/toll")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TollController {

    private final TollService tollService;

    @PostMapping("/process")
    public ResponseEntity<?> processToll(@Valid @RequestBody TollRequest request) {
        try {
            TollResult result = tollService.processToll(request);
            if (result.isSuccess()) {
                return ResponseUtil.success(result.getMessage(), result.getAmount());
            } else {
                return ResponseUtil.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("处理通行失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @GetMapping("/records/{plateNumber}")
    public ResponseEntity<?> getTollRecords(@PathVariable String plateNumber) {
        try {
            List<TollRecord> records = tollService.getTollRecords(plateNumber);
            return ResponseUtil.success("查询成功", records);
        } catch (Exception e) {
            log.error("查询通行记录失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @GetMapping("/records/{plateNumber}/range")
    public ResponseEntity<?> getTollRecordsByDateRange(
            @PathVariable String plateNumber,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            List<TollRecord> records = tollService.getTollRecordsByDateRange(
                    plateNumber, startDate, endDate);
            return ResponseUtil.success("查询成功", records);
        } catch (Exception e) {
            log.error("查询通行记录失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }
}
