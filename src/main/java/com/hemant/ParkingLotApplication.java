package com.hemant;

import com.hemant.controllers.TicketController;
import com.hemant.dtos.IssueTicketRequestDTO;
import com.hemant.dtos.IssueTicketResponseDTO;
import com.hemant.models.VehicleType;
import com.hemant.repositories.GateRepository;
import com.hemant.repositories.ParkingLotRepository;
import com.hemant.repositories.TicketRepository;
import com.hemant.repositories.VehicleRepository;
import com.hemant.services.TicketService;

public class ParkingLotApplication {
    static void main() {
        GateRepository gateRepository = new GateRepository();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        TicketRepository ticketRepository = new TicketRepository();

        TicketService ticketService = new TicketService(gateRepository, vehicleRepository, ticketRepository, parkingLotRepository);

        TicketController ticketController = new TicketController(ticketService);

        IssueTicketResponseDTO issueTicketResponseDTO = getIssueTicketResponseDTO(ticketController);
        System.out.println(issueTicketResponseDTO);
    }

    private static IssueTicketResponseDTO getIssueTicketResponseDTO(TicketController ticketController) {
        IssueTicketRequestDTO issueTicketRequestDTO = new IssueTicketRequestDTO();
        issueTicketRequestDTO.setGateId(1L);
        issueTicketRequestDTO.setVehicleNumber("123");
        issueTicketRequestDTO.setVehicleOwnerName("Vishal");
        issueTicketRequestDTO.setVehicleType(VehicleType.THREE_WHEELER);
        return ticketController.issueTicket(issueTicketRequestDTO);
    }
}
