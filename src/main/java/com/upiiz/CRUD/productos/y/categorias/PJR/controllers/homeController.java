package com.upiiz.CRUD.productos.y.categorias.PJR.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class homeController {
    @GetMapping("/")
    public String mostrarHome() {
        return "index";
    }
}