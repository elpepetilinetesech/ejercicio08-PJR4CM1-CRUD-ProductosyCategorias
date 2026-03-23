package com.upiiz.CRUD.productos.y.categorias.PJR.services;

import com.upiiz.CRUD.productos.y.categorias.PJR.models.producto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class productoService {
    private final List<producto> listaProductos = new ArrayList<>();
    private final AtomicLong contadorId = new AtomicLong(1);

    public productoService() {
        guardar(new producto(null, "Raqueta", 450.00, "Deportes"));
        guardar(new producto(null, "Caminadora", 7500.00, "Deportes"));
        guardar(new producto(null, "Coca-Cola", 25.00, "Bebidas"));
        guardar(new producto(null, "Cien Años de Soledad", 250.00, "Cultura"));
    }

    public List<producto> obtenerTodos() { return listaProductos; }

    public Optional<producto> obtenerPorId(Long id) {
        return listaProductos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public void guardar(producto p) {
        p.setId(contadorId.getAndIncrement());
        listaProductos.add(p);
    }

    public void actualizar(producto pActualizado) {
        for (int i = 0; i < listaProductos.size(); i++) {
            if (listaProductos.get(i).getId().equals(pActualizado.getId())) {
                listaProductos.set(i, pActualizado);
                break;
            }
        }
    }

    public void eliminar(Long id) {
        listaProductos.removeIf(p -> p.getId().equals(id));
    }
}