package com.etc.repository;

import com.etc.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Optional<Vehicle> findByPlateNumber(String plateNumber);
    List<Vehicle> findByUserId(Long userId);
    Optional<Vehicle> findByEtcCardNo(String etcCardNo);
    boolean existsByPlateNumber(String plateNumber);
}
