package com.etc.repository;

import com.etc.entity.TollRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TollRecordRepository extends JpaRepository<TollRecord, Long> {
    List<TollRecord> findByPlateNumber(String plateNumber);

    List<TollRecord> findByVehicleId(Long vehicleId);

    @Query("SELECT t FROM TollRecord t WHERE t.plateNumber = :plateNumber " +
            "AND t.createTime >= :startTime AND t.createTime <= :endTime")
    List<TollRecord> findByPlateNumberAndTimeRange(
            @Param("plateNumber") String plateNumber,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );
}
