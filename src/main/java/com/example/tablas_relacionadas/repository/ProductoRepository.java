package com.example.tablas_relacionadas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tablas_relacionadas.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{

}
