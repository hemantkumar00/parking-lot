package com.hemant.controllers;

import com.hemant.dtos.IssueTicketRequestDTO;
import com.hemant.dtos.IssueTicketResponseDTO;
import com.hemant.dtos.ResponseStatus;
import com.hemant.models.Ticket;
import com.hemant.services.TicketService;

public class TicketController {

    private final TicketService ticketService;
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public IssueTicketResponseDTO issueTicket(IssueTicketRequestDTO requestDTO) {
        IssueTicketResponseDTO responseDTO = new IssueTicketResponseDTO();
        try {
            Ticket ticket = ticketService.issueTicket(
                    requestDTO.getVehicleType(),
                    requestDTO.getVehicleNumber(),
                    requestDTO.getVehicleOwnerName(),
                    requestDTO.getGateId()
            );
            responseDTO.setTicket(ticket);
            responseDTO.setResponseStatus(ResponseStatus.SUCCESS);
            responseDTO.setMessage("Ticket issued successfully");
        }catch (Exception e){
            responseDTO.setMessage(e.getMessage());
            responseDTO.setResponseStatus(ResponseStatus.FAILURE);
            System.out.println("Bhai ya to gya:- \uD83D\uDE2D " +  e.getMessage());
        }
        return responseDTO;
    }
}
