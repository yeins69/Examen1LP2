package com.example.streamingapp.repository;

import com.example.streamingapp.entity.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface CategoriaInterface extends JpaRepository<CategoriaEntity, UUID> {
}