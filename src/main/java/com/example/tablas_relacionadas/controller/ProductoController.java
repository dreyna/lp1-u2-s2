package com.example.tablas_relacionadas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.tablas_relacionadas.model.Producto;
import com.example.tablas_relacionadas.service.CategoriaService;
import com.example.tablas_relacionadas.service.ProductoService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/productos")
public class ProductoController {
	
	private final ProductoService productoService;
	private final CategoriaService categoriaService;
	
	public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
		this.productoService = productoService;
		this.categoriaService = categoriaService;
	}
	
	@GetMapping
	public String listar(Model model) {
		model.addAttribute("productos", productoService.readAll());		
		return "producto/listar";
	}
	
	@GetMapping
	public String nuevo(Model model) {
		model.addAttribute("productos", productoService.read(null));
		model.addAttribute("categorias", categoriaService.readAll());
		return "productos/add";
	}
	
	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Producto producto, BindingResult result, Model model) {
		if(result.hasErrors()) {
			model.addAttribute("categorias", categoriaService.readAll());
		}
		
		productoService.create(producto);
		return "redirect:/productos";
	}

	
	@GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Producto producto = productoService.read(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categoriaService.readAll());
        return "productos/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        productoService.delete(id);
        return "redirect:/productos";
    }
}
