package com.upiiz.CRUD.productos.y.categorias.PJR.services;

import com.upiiz.CRUD.productos.y.categorias.PJR.models.categoria;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class categoriaService {
    private final List<categoria> listaCategorias = new ArrayList<>();
    private final AtomicLong contadorId = new AtomicLong(1);

    public categoriaService() {
        guardar(new categoria(null, "Bebidas", "Aquí se agrupan todas las bebidas"));
        guardar(new categoria(null, "Deportes", "Artículos deportivos"));
        guardar(new categoria(null, "Cultura", "Libros, arte y más"));
        guardar(new categoria(null, "Videojuegos", "Consolas y juegos"));
    }

    public List<categoria> obtenerTodas() { return listaCategorias; }

    public Optional<categoria> obtenerPorId(Long id) {
        return listaCategorias.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public void guardar(categoria c) {
        c.setId(contadorId.getAndIncrement());
        listaCategorias.add(c);
    }

    public void actualizar(categoria cActualizada) {
        for (int i = 0; i < listaCategorias.size(); i++) {
            if (listaCategorias.get(i).getId().equals(cActualizada.getId())) {
                listaCategorias.set(i, cActualizada);
                break;
            }
        }
    }

    public void eliminar(Long id) {
        listaCategorias.removeIf(c -> c.getId().equals(id));
    }
}