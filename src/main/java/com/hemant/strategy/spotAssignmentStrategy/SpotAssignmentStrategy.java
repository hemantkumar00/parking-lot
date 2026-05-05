package com.hemant.strategy.spotAssignmentStrategy;

import com.hemant.exceptions.ParkingLotNotFoundException;
import com.hemant.models.Gate;
import com.hemant.models.ParkingSpot;
import com.hemant.models.VehicleType;

import java.util.Optional;

public interface SpotAssignmentStrategy {
    Optional<ParkingSpot> getParkingSpot(Gate generateAt, VehicleType vehicleType) throws ParkingLotNotFoundException;
}
