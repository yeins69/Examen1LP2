package com.example.streamingapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "pelicula_genero")
@Data
public class PeliculaGeneroEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "pelicula_id")
    private PeliculaGeneroEntity pelicula;

    @ManyToOne
    @JoinColumn(name = "genero_id")
    private GeneroEntity genero;
}
