package com.example.tablas_relacionadas.serviceImpl;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tablas_relacionadas.model.Producto;
import com.example.tablas_relacionadas.repository.ProductoRepository;
import com.example.tablas_relacionadas.service.ProductoService;
@Service
public class ProductoServiceImpl implements ProductoService{

	@Autowired
	private ProductoRepository productoRepository;

	@Override
	public Producto create(Producto t) {
		// TODO Auto-generated method stub
		return productoRepository.save(t);
	}

	@Override
	public Producto update(Producto t) {
		// TODO Auto-generated method stub
		return productoRepository.save(t);
	}

	@Override
	public Optional<Producto> read(Long id) {
		// TODO Auto-generated method stub
		return productoRepository.findById(id);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		productoRepository.deleteById(id);
	}

	@Override
	public List<Producto> readAll() {
		// TODO Auto-generated method stub
		return productoRepository.findAll();
	}

}
