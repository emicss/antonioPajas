package com.example.antonio_pajas.controller;

import lombok.Data;

@Data

public class crearTicketDTO {
    private Long usuarioId;
    private String descripcion;
    private String prioridad;
    private String estado;
}
