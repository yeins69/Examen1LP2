package com.example.streamingapp.service.impl;

import com.example.streamingapp.dto.CategoriaDto;
import com.example.streamingapp.dto.PeliculaDto;
import com.example.streamingapp.entity.CategoriaEntity;
import com.example.streamingapp.entity.GeneroEntity;
import com.example.streamingapp.entity.PeliculaGeneroEntity;
import com.example.streamingapp.mapper.CategoriaMapper;
import com.example.streamingapp.service.impl.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class PeliculaServiceImpl implements PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepo;
    @Autowired private GeneroRepository generoRepo;
    @Autowired private PeliculaGeneroRepository pgRepo; // Repositorio de la intermedia

    @Transactional // Vital para que sea una "sola operación"
    public CategoriaDto registrarConGeneros(PeliculaDto dto) throws ChangeSetPersister.NotFoundException {
        // 1. Convertir DTO a Entidad Pelicula y guardar
        CategoriaMapper mapper = null;
        CategoriaEntity pelicula = mapper.toEntity(dto);
        PeliculaGeneroEntity savedPelicula = peliculaRepo.save (pelicula);

        // 2. Por cada ID de género en el DTO, crear la relación
        for (UUID generoId : dto.getGeneroIds()) {
            GeneroEntity genero = (GeneroEntity) generoRepo.findById(generoId) . orElseThrow(() -> new ChangeSetPersister.NotFoundException());

            PeliculaGeneroEntity relacion = new PeliculaGeneroEntity();
            relacion.setPelicula(savedPelicula);
            relacion.setGenero(genero);
            pgRepo.save(relacion);
        }

        return mapper.toDto(savedPelicula);
    }
}