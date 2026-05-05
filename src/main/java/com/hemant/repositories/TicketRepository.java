package com.hemant.repositories;

import com.hemant.models.Ticket;

import java.util.HashMap;
import java.util.Map;

public class TicketRepository {

    private Long previousId = 0L;

    Map<Long, Ticket> ticketsMap = new HashMap<Long, Ticket>();

    public Ticket save(Ticket ticket) {
        ticket.setId(++previousId);
        ticket.setNumber("Ticket# "+ ticket.getId());
        ticketsMap.put(ticket.getId(), ticket);
        return ticket;
    }
}
