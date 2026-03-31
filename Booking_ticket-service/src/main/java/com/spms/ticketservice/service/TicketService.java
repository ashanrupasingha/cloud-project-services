package com.spms.ticketservice.service;

import com.spms.ticketservice.entity.Ticket;
import com.spms.ticketservice.repository.TicketRepository;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private static final double HOURLY_RATE = 5.0;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket generateTicket(Long userId, String slotId) {
        Ticket ticket = new Ticket(null, userId, slotId, LocalDateTime.now(), null, null, "PENDING");
        return ticketRepository.save(ticket);
    }

    public Ticket processExit(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow();
        ticket.setExitTime(LocalDateTime.now());

        long hours = Math.max(1, Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toHours());
        ticket.setAmount(hours * HOURLY_RATE);
        ticket.setStatus("PAID");

        return ticketRepository.save(ticket);
    }

    public List<Ticket> getUserTickets(Long userId) {
        return ticketRepository.findByUserId(userId);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
}
