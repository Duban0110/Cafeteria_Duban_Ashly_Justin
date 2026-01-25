package com.cafeteria.gestion_pedidos.repository;

import com.cafeteria.gestion_pedidos.model.Producto;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component // Esta anotación le dice a Spring: "Yo manejo esta clase"
public class ProductoRepository {
    private List<Producto> inventario = new ArrayList<>();

    public ProductoRepository() {
        // RF2. Catálogo con al menos 6 productos
        inventario.add(new Producto("P01", "Café Americano", 4500));
        inventario.add(new Producto("P02", "Latte", 6500));
        inventario.add(new Producto("P03", "Croissant", 5000));
        inventario.add(new Producto("P04", "Té Chai", 5500));
        inventario.add(new Producto("P05", "Sándwich Gourmet", 12000));
        inventario.add(new Producto("P06", "Muffin de Chocolate", 4800));
    }

    public List<Producto> obtenerTodos() {
        return inventario;
    }

    public Producto buscarPorCodigo(String codigo) {
        return inventario.stream()
                .filter(p -> p.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(null);
    }
}