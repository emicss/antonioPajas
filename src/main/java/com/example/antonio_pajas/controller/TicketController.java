package com.example.antonio_pajas.controller;

import com.example.antonio_pajas.model.Ticket;
import com.example.antonio_pajas.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/tonio")
@RestController
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/crearTicket")
    public ResponseEntity<Ticket>crearTicket(@RequestBody crearTicketDTO dto){
        Ticket ticket = ticketService.crearTicket(dto.getUsuarioId(), dto.getDescripcion(), dto.getPrioridad(), dto.getEstado());
        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

}
