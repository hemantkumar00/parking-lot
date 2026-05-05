package com.hemant.repositories;

import com.hemant.models.Vehicle;

import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

public class VehicleRepository {

    private Long previousId = 0L;
    Map<Long, Vehicle> vehiclesMap = new TreeMap<>();

    public Optional<Vehicle> findByVehicleNumber(String vehicleNumber) {
        return vehiclesMap
                .values()
                .stream()
                .filter(vehicle -> vehicle.getVehicleNumber().equals(vehicleNumber))
                .findFirst();
    }

    public Vehicle save(Vehicle vehicle) {
        vehicle.setId(++previousId);
        vehiclesMap.put(vehicle.getId(), vehicle);
        return vehicle;
    }

}
