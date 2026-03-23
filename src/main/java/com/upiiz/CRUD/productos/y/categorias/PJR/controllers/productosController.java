package com.upiiz.CRUD.productos.y.categorias.PJR.controllers;

import com.upiiz.CRUD.productos.y.categorias.PJR.dto.productoDto;
import com.upiiz.CRUD.productos.y.categorias.PJR.models.producto;
import com.upiiz.CRUD.productos.y.categorias.PJR.services.categoriaService;
import com.upiiz.CRUD.productos.y.categorias.PJR.services.productoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class productosController {
    private final productoService prodServicio;
    private final categoriaService catServicio; // Necesario para el dropdown

    public productosController(productoService prodServicio, categoriaService catServicio) {
        this.prodServicio = prodServicio;
        this.catServicio = catServicio;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", prodServicio.obtenerTodos());
        return "listado-productos";
    }

    @GetMapping("/agregar")
    public String agregar(Model model) {
        model.addAttribute("productoDto", new productoDto());
        model.addAttribute("listaCategorias", catServicio.obtenerTodas()); // Pasamos las categorías a la vista
        return "formulario-agregar-producto";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("productoDto") productoDto dto) {
        prodServicio.guardar(new producto(null, dto.getNombre(), dto.getPrecio(), dto.getCategoria()));
        return "redirect:/productos";
    }

    @GetMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, Model model) {
        producto p = prodServicio.obtenerPorId(id).orElseThrow();
        productoDto dto = new productoDto();
        dto.setId(p.getId()); dto.setNombre(p.getNombre()); dto.setPrecio(p.getPrecio()); dto.setCategoria(p.getCategoria());

        model.addAttribute("productoDto", dto);
        model.addAttribute("listaCategorias", catServicio.obtenerTodas());
        return "formulario-actualizar-producto";
    }

    @PostMapping("/actualizar/{id}")
    public String procesarActualizar(@PathVariable Long id, @ModelAttribute("productoDto") productoDto dto) {
        prodServicio.actualizar(new producto(id, dto.getNombre(), dto.getPrecio(), dto.getCategoria()));
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", prodServicio.obtenerPorId(id).orElseThrow());
        return "formulario-eliminar-producto";
    }

    @PostMapping("/eliminar/{id}")
    public String procesarEliminar(@PathVariable Long id) {
        prodServicio.eliminar(id);
        return "redirect:/productos";
    }
}