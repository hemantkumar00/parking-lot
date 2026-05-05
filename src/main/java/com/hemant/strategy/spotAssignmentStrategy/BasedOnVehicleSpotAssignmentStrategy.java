package com.hemant.strategy.spotAssignmentStrategy;

import com.hemant.models.Gate;
import com.hemant.models.ParkingSpot;
import com.hemant.models.VehicleType;

import java.util.Optional;

public class BasedOnVehicleSpotAssignmentStrategy implements SpotAssignmentStrategy {

    @Override
    public Optional<ParkingSpot> getParkingSpot(Gate generateAt, VehicleType vehicleType) {
        return Optional.empty();
    }
}
