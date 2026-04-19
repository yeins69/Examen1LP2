package com.example.streamingapp.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class CategoriaDto {
    private UUID id;
    private String nombre;
    private String nacionalidad;
    private Integer anyoNacimiento;
}