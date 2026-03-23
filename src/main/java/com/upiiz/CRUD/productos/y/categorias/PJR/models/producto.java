package com.upiiz.CRUD.productos.y.categorias.PJR.models;

public class producto {
    private Long id;
    private String nombre;
    private double precio;
    private String categoria; // Guardaremos el nombre de la categoría

    public producto() {}

    public producto(Long id, String nombre, double precio, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}