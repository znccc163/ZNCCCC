package com.etc.pattern.decorator;

import com.etc.entity.Vehicle;

public interface VehicleQuery {
    Vehicle query(String plateNumber);
}
