package com.upiiz.CRUD.productos.y.categorias.PJR.controllers;

import com.upiiz.CRUD.productos.y.categorias.PJR.dto.categoriaDto;
import com.upiiz.CRUD.productos.y.categorias.PJR.models.categoria;
import com.upiiz.CRUD.productos.y.categorias.PJR.services.categoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class categoriaController {
    private final categoriaService servicio;

    public categoriaController(categoriaService servicio) { this.servicio = servicio; }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", servicio.obtenerTodas());
        return "listado-categorias";
    }

    @GetMapping("/agregar")
    public String agregar(Model model) {
        model.addAttribute("categoriaDto", new categoriaDto());
        return "formulario-agregar-categoria";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("categoriaDto") categoriaDto dto) {
        servicio.guardar(new categoria(null, dto.getNombre(), dto.getDescripcion()));
        return "redirect:/categorias";
    }

    @GetMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, Model model) {
        categoria c = servicio.obtenerPorId(id).orElseThrow();
        categoriaDto dto = new categoriaDto();
        dto.setId(c.getId()); dto.setNombre(c.getNombre()); dto.setDescripcion(c.getDescripcion());
        model.addAttribute("categoriaDto", dto);
        return "formulario-actualizar-categoria";
    }

    @PostMapping("/actualizar/{id}")
    public String procesarActualizar(@PathVariable Long id, @ModelAttribute("categoriaDto") categoriaDto dto) {
        servicio.actualizar(new categoria(id, dto.getNombre(), dto.getDescripcion()));
        return "redirect:/categorias";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, Model model) {
        model.addAttribute("categoria", servicio.obtenerPorId(id).orElseThrow());
        return "formulario-eliminar-categoria";
    }

    @PostMapping("/eliminar/{id}")
    public String procesarEliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return "redirect:/categorias";
    }
}