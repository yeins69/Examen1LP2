package com.example.streamingapp.dto;

import lombok.Data;
import java.util.List;
import java.util.UUID;

@Data
public class PeliculaDto {
    private UUID id;
    private String titulo;
    private String sinopsis;
    private Integer anyoEstreno;
    private Integer duracionMinutos;
    private String clasificacion;
    private UUID directorId; // Para asociar al Director
    private List<UUID> generoIds; // Para la "operación única" de géneros
}