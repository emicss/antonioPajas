package com.example.antonio_pajas.repository;

import com.example.antonio_pajas.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
