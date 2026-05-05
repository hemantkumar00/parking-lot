package com.hemant.services;

import com.hemant.exceptions.GateNotFoundException;
import com.hemant.exceptions.NoEmptyParkingLotFoundException;
import com.hemant.exceptions.ParkingLotNotFoundException;
import com.hemant.factories.SpotAssignmentFactory;
import com.hemant.models.*;
import com.hemant.repositories.GateRepository;
import com.hemant.repositories.ParkingLotRepository;
import com.hemant.repositories.TicketRepository;
import com.hemant.repositories.VehicleRepository;
import com.hemant.strategy.spotAssignmentStrategy.SpotAssignmentStrategy;

public class TicketService {

    private final GateRepository gateRepository;
    private final VehicleRepository vehicleRepository;
    private final TicketRepository ticketRepository;
    private final ParkingLotRepository parkingLotRepository;

    public TicketService(
            GateRepository gateRepository,
            VehicleRepository vehicleRepository,
            TicketRepository ticketRepository,
            ParkingLotRepository parkingLotRepository
    ) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.ticketRepository = ticketRepository;
        this.parkingLotRepository = parkingLotRepository;
    }

    /*
     * 1. validate the parameters
     *      Check if the vehicle has an existing entry in the system
     * 2. Create an object of Ticket
     * 3. Assigning the parking slot
     * 4. Return the ticket
     */

    public Ticket issueTicket(
            VehicleType vehicleType,
            String vehicleNumber,
            String vehicleOwnerName,
            Long gateId
    ) throws GateNotFoundException, ParkingLotNotFoundException, NoEmptyParkingLotFoundException {
        Gate generateAt = gateRepository.findById(gateId).orElseThrow(GateNotFoundException::new);

        Vehicle savedVehicle = vehicleRepository
                .findByVehicleNumber(vehicleNumber)
                .orElseGet(() -> createNewVehicle(vehicleType, vehicleNumber, vehicleOwnerName));

        Ticket ticket = new Ticket();
        ticket.setGate(generateAt);
        ticket.setOperator(generateAt.getCurrentOperator());
        ticket.setVehicle(savedVehicle);
        ParkingLot parkingLot = parkingLotRepository
                .getParkingLotByGate(generateAt)
                .orElseThrow(ParkingLotNotFoundException::new);
        SpotAssignmentStrategy spotAssignmentStrategy = SpotAssignmentFactory
                .getSpotAssignmentStrategy(parkingLot.getSpotAssignmentStrategyType(), parkingLotRepository);
        ParkingSpot parkingSpot = spotAssignmentStrategy
                .getParkingSpot(generateAt, vehicleType)
                .orElseThrow(NoEmptyParkingLotFoundException::new);
        ticket.setSpot(parkingSpot);
        return ticketRepository.save(ticket);
    }

    private Vehicle createNewVehicle(VehicleType vehicleType, String vehicleNumber, String vehicleOwnerName) {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleType(vehicleType);
        vehicle.setVehicleNumber(vehicleNumber);
        vehicle.setVehicleOwnerName(vehicleOwnerName);
        return vehicleRepository.save(vehicle);
    }

}
