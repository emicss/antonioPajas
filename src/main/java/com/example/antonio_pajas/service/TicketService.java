package com.example.antonio_pajas.service;

import com.example.antonio_pajas.model.Ticket;
import com.example.antonio_pajas.model.Usuario;
import com.example.antonio_pajas.repository.TicketRepository;
import com.example.antonio_pajas.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;

    public TicketService(TicketRepository ticketRepository, UsuarioRepository usuarioRepository) {
        this.ticketRepository = ticketRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Ticket crearTicket (Long usuarioId, String descripcion, String prioridad, String estado){
        Usuario usuario = usuarioRepository.findById(usuarioId).orElse(null);

        if (!usuario.getActtivo()){
            throw new RuntimeException("Tonio pajas");
        }

        Ticket ticket = new Ticket();
        ticket.setDescripcion((descripcion == null || descripcion.isBlank())?"Sin descrpcion":descripcion.trim());
        ticket.setPrioridad("ALTA");
        ticket.setEstado("ABIERTO");
        ticket.setUsuario(usuario);

        return ticketRepository.save(ticket);
    }

    @Transactional
    public Usuario desactivarUsuario (Long usuarioId){
        Usuario usuario = usuarioRepository.findById(usuarioId).orElse(null);
        usuario.setActtivo(false);

        return usuarioRepository.save(usuario);
    }

    @Transactional
    public Ticket actualizarEstado (Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElse(null);
        if(ticket.getEstado().equals("ABIERTO")){
            ticket.setEstado("EN_PROCESO");
        }else if (ticket.getEstado().equals("EN_PROCESO")){
            ticket.setEstado("CERRADO");
        }else {
            throw new RuntimeException("Sexy ecepcion");
        }

        return ticketRepository.save(ticket);
    }



    @Transactional
    public Ticket asignarPrioridad(Long ticketId, String nuevaPrioridad){
        Ticket ticket = ticketRepository.findById(ticketId).orElse(null);
        if (ticket.getEstado().equals("CERRADO")){
            throw new RuntimeException("El ticket debe estar abierto");
        }
        ticket.setPrioridad(nuevaPrioridad);
        return ticketRepository.save(ticket);
    }

    @Transactional
    public List<Ticket> obtenerTickets(Long usuarioid){
        Usuario usuario =usuarioRepository.findById(usuarioid).orElse(null);
        return usuario.getTickets();

    }

}