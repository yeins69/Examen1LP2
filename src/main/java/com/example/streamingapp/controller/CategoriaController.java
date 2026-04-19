package com.example.streamingapp.controller;

import com.example.streamingapp.dto.CategoriaDto;
import com.example.streamingapp.service.CategoriaService;
//import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/directores")
public class CategoriaController {

    @Autowired
    private CategoriaService service;

    //@PostMapping
    //public ResponseEntity<CategoriaDto> create(@Valid @RequestBody CategoriaDto dto) {
     //   return ResponseEntity.ok(service.save(dto));
    //}

    @GetMapping
    public ResponseEntity<List<CategoriaDto>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
