package com.etc.pattern.decorator;

import com.etc.entity.Vehicle;

public abstract class VehicleQueryDecorator implements VehicleQuery {
    protected VehicleQuery wrappedQuery;

    public VehicleQueryDecorator(VehicleQuery query) {
        this.wrappedQuery = query;
    }

    @Override
    public Vehicle query(String plateNumber) {
        return wrappedQuery.query(plateNumber);
    }
}
