package com.etc.service;

import com.etc.entity.Vehicle;
import java.util.List;

public interface VehicleService {
    Vehicle getVehicleInfo(String plateNumber);
    List<Vehicle> getAllVehicles();
    void updateVehicle(Vehicle vehicle);
    void deleteVehicle(Long id);
}
