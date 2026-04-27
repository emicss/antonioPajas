package com.example.antonio_pajas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "Ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String descripcion;
    @Column
    private String estado;
    @Column
    private String prioridad;

    @ManyToOne
    @JoinColumn(name = "usuarioId")
    private Usuario usuario;
}
