package com.cafeteria.gestion_pedidos.service;

import com.cafeteria.gestion_pedidos.model.ItemPedido;
import com.cafeteria.gestion_pedidos.model.Producto;
import com.cafeteria.gestion_pedidos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Marcamos esta clase como un Bean de Servicio
public class PedidoService {

    // Dependencia: NO la inicializamos con new, Spring la inyectará
    private final ProductoRepository productoRepository;

    // Datos acumulados para el Resumen de Ventas (RF6)
    private double totalVentasGlobal = 0;
    private int cantidadPedidosTotal = 0;

    // INYECCIÓN POR CONSTRUCTOR (Requerimiento obligatorio del taller)
    public PedidoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // RF4. Cálculo de valores
    public double calcularSubtotal(List<ItemPedido> items) {
        return items.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    public double calcularImpuesto(double subtotal) {
        return subtotal * 0.10; // Impuesto del 10%
    }

    public void registrarPedidoFinalizado(double total) {
        this.totalVentasGlobal += total;
        this.cantidadPedidosTotal++;
    }

    // Getters para el resumen
    public double getTotalVentasGlobal() { return totalVentasGlobal; }
    public int getCantidadPedidosTotal() { return cantidadPedidosTotal; }

    // Método puente para obtener el catálogo desde el repo
    public List<Producto> obtenerCatalogo() {
        return productoRepository.obtenerTodos();
    }

    public Producto buscarProducto(String codigo) {
        return productoRepository.buscarPorCodigo(codigo);
    }
}