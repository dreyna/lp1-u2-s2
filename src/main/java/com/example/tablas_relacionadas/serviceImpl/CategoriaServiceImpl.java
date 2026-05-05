package com.example.tablas_relacionadas.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tablas_relacionadas.model.Categoria;
import com.example.tablas_relacionadas.repository.CategoriaRepository;
import com.example.tablas_relacionadas.service.CategoriaService;
@Service
public class CategoriaServiceImpl implements CategoriaService{
@Autowired
private CategoriaRepository categoriaRepository;
	
	@Override
	public Categoria create(Categoria t) {
		// TODO Auto-generated method stub
		return categoriaRepository.save(t);
	}

	@Override
	public Categoria update(Categoria t) {
		// TODO Auto-generated method stub
		return categoriaRepository.save(t);
	}

	@Override
	public Optional<Categoria> read(Long id) {
		// TODO Auto-generated method stub
		
		return categoriaRepository.findById(id);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		categoriaRepository.deleteById(id);
	}

	@Override
	public List<Categoria> readAll() {
		// TODO Auto-generated method stub
		return categoriaRepository.findAll();
	}

}
