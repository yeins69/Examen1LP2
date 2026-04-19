package com.example.streamingapp.service.impl;

import com.example.streamingapp.entity.CategoriaEntity;
import com.example.streamingapp.entity.PeliculaGeneroEntity;

public class PeliculaRepository {
    public PeliculaEntity save(PeliculaEntity pelicula) {
        return pelicula;
    }

    public PeliculaGeneroEntity save(CategoriaEntity pelicula) {
        return null;
    }
}
