package com.example.streamingapp.service;

import com.example.streamingapp.dto.CategoriaDto; // Ajusta a mayúscula/minúscula según tu archivo
import java.util.List;
import java.util.UUID;

public interface CategoriaService {
    CategoriaDto save(CategoriaDto dto);
    List<CategoriaDto> findAll();
    CategoriaDto findById(UUID id);
    void delete(UUID id);
}
