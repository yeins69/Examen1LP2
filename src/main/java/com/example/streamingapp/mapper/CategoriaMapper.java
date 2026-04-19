package com.example.streamingapp.mapper;

import com.example.streamingapp.dto.CategoriaDto;
import com.example.streamingapp.dto.PeliculaDto;
import com.example.streamingapp.entity.CategoriaEntity;
import com.example.streamingapp.entity.PeliculaGeneroEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {

    public CategoriaEntity toEntity(CategoriaDto dto) {
        if (dto == null) return null;
        CategoriaEntity entity = new CategoriaEntity();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setNacionalidad(dto.getNacionalidad());
        entity.setAnyoNacimiento(dto.getAnyoNacimiento());
        return entity;
    }

    public CategoriaDto toDto(CategoriaEntity entity) {
        if (entity == null) return null;
        CategoriaDto dto = new CategoriaDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setNacionalidad(entity.getNacionalidad());
        dto.setAnyoNacimiento(entity.getAnyoNacimiento());
        return dto;
    }

    public CategoriaDto toDto(PeliculaGeneroEntity savedPelicula) {
        return null;
    }

    public CategoriaEntity toEntity(PeliculaDto dto) {
        return null;
    }
}
