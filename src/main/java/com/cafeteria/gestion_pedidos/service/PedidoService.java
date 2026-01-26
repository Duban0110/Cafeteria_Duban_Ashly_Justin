package com.cafeteria.gestion_pedidos.service;

import com.cafeteria.gestion_pedidos.model.ItemPedido;
import com.cafeteria.gestion_pedidos.model.Producto;
import com.cafeteria.gestion_pedidos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Bean de Servicio
public class PedidoService {

    // Inyeccion automatica de Springboot
    private final ProductoRepository productoRepository;

    // Resumen de Ventas
    private double totalVentasGlobal = 0;
    private int cantidadPedidosTotal = 0;

    // INYECCION POR CONSTRUCTOR
    public PedidoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // Calculo de valores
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

    // Metodo puente para obtener el catálogo desde el repo
    public List<Producto> obtenerCatalogo() {
        return productoRepository.obtenerTodos();
    }

    public Producto buscarProducto(String codigo) {
        return productoRepository.buscarPorCodigo(codigo);
    }
}