package com.hemant.strategy.spotAssignmentStrategy;

import com.hemant.exceptions.ParkingLotNotFoundException;
import com.hemant.models.*;
import com.hemant.repositories.ParkingLotRepository;

import java.util.Optional;

public class RandomSpotAssignmentStrategy implements SpotAssignmentStrategy {

    private final ParkingLotRepository parkingLotRepository;

    public RandomSpotAssignmentStrategy(ParkingLotRepository parkingLotRepository) {
        this.parkingLotRepository = parkingLotRepository;
    }

    @Override
    public Optional<ParkingSpot> getParkingSpot(Gate generateAt, VehicleType vehicleType) throws ParkingLotNotFoundException {
        return parkingLotRepository
                .getParkingLotByGate(generateAt)
                .orElseThrow(ParkingLotNotFoundException::new)
                .getParkingFloors()
                .stream()
                .flatMap(parkingFloor -> parkingFloor.getParkingSpots().stream())
                .filter(parkingSpot ->  parkingSpot.getSupportedVehicleType().contains(vehicleType))
                .findFirst();
    }
}
