package com.example.streamingapp.service.impl;

import com.example.streamingapp.dto.CategoriaDto;
import com.example.streamingapp.entity.CategoriaEntity;
import com.example.streamingapp.exception. NotfoundException;
import com.example.streamingapp.mapper.CategoriaMapper;
import com.example.streamingapp.repository.CategoriaInterface;
import com.example.streamingapp.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaInterface repository;

    @Autowired
    private CategoriaMapper mapper;

    @Override
    public CategoriaDto save(CategoriaDto dto) {
        CategoriaEntity entity = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entity));
    }

    @Override
    public List<CategoriaDto> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategoriaDto findById(UUID id) {
        CategoriaEntity entity = repository.findById(id)
                .orElseThrow(() -> new NotfoundException("Director no encontrado"));
        return mapper.toDto(entity);
    }

    @Override
    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NotfoundException("No se puede eliminar: Director no encontrado");
        }
        repository.deleteById(id);
    }
}
