package com.hemant.repositories;

import com.hemant.models.Gate;
import com.hemant.models.ParkingLot;

import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

public class ParkingLotRepository {

    private Map<Long, ParkingLot> parkingLotsMap =  new TreeMap<>();

    public Optional<ParkingLot> getParkingLotByGate(Gate gate) {
        return parkingLotsMap
                .values()
                .stream()
                .filter(parkingLot -> parkingLot.getGates().contains(gate))
                .findFirst();
    }
}
