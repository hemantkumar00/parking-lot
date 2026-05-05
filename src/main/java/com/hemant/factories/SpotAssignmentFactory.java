package com.hemant.factories;

import com.hemant.models.SpotAssignmentStrategyType;
import com.hemant.repositories.ParkingLotRepository;
import com.hemant.strategy.spotAssignmentStrategy.BasedOnVehicleSpotAssignmentStrategy;
import com.hemant.strategy.spotAssignmentStrategy.NearestFirstSpotAssignmentStrategy;
import com.hemant.strategy.spotAssignmentStrategy.RandomSpotAssignmentStrategy;
import com.hemant.strategy.spotAssignmentStrategy.SpotAssignmentStrategy;

public class SpotAssignmentFactory {
    public static SpotAssignmentStrategy getSpotAssignmentStrategy(SpotAssignmentStrategyType type, ParkingLotRepository parkingLotRepository) {
        return switch (type) {
            case NEAREST_FIRST -> new NearestFirstSpotAssignmentStrategy();
            case BASED_ON_VEHICLE -> new BasedOnVehicleSpotAssignmentStrategy();
            case RANDOM -> new RandomSpotAssignmentStrategy(parkingLotRepository);
        };
    }
}
