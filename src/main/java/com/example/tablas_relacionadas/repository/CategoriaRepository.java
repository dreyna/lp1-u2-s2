package com.example.tablas_relacionadas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tablas_relacionadas.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

}
