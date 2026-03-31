package com.spms.ticketservice.controller;

import com.spms.ticketservice.entity.Ticket;
import com.spms.ticketservice.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/generate/{userId}/{slotId}")
    public ResponseEntity<Ticket> generateTicket(
            @PathVariable Long userId,
            @PathVariable String slotId) {
        return ResponseEntity.ok(ticketService.generateTicket(userId, slotId));
    }

    @PostMapping("/exit/{ticketId}")
    public ResponseEntity<Ticket> processExit(@PathVariable Long ticketId) {
        return ResponseEntity.ok(ticketService.processExit(ticketId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Ticket>> getUserTickets(@PathVariable Long userId) {
        return ResponseEntity.ok(ticketService.getUserTickets(userId));
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets());
    }
}
