package com.hemant.repositories;

import com.hemant.models.Gate;

import java.util.*;

public class GateRepository {

    private final Map<Long, Gate> gateMap = new TreeMap<>();
    public Optional<Gate> findById(Long gateId) {
        return Optional.ofNullable(gateMap.get(gateId));
    }
}
