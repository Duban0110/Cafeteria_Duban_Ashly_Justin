package com.cafeteria.gestion_pedidos.ui;

import com.cafeteria.gestion_pedidos.model.ItemPedido;
import com.cafeteria.gestion_pedidos.model.Producto;
import com.cafeteria.gestion_pedidos.service.PedidoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component // Hacemos que Spring maneje esta clase
public class InterfazConsola implements CommandLineRunner {

    private final PedidoService pedidoService;
    private final Scanner leer = new Scanner(System.in);

    // Inyección por constructor del servicio
    public InterfazConsola(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @Override
    public void run(String... args) {
        int opcion = 0;
        do {
            try {
                System.out.println("\n--- BIENVENIDO A CAMPUS CAFÉ ---");
                System.out.println("1. Ver menú de productos");
                System.out.println("2. Crear pedido");
                System.out.println("3. Ver resumen de ventas");
                System.out.println("4. Salir");
                System.out.print("Seleccione una opción: ");

                if (!leer.hasNextInt()) {
                    System.out.println("Error: Por favor ingresa un número válido.");
                    leer.next();
                    continue;
                }

                opcion = leer.nextInt();

                switch (opcion) {
                    case 1 -> mostrarMenu();
                    case 2 -> crearPedido();
                    case 3 -> mostrarResumen();
                    case 4 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opcion no válida.");
                }
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado. Intenta de nuevo.");
                leer.nextLine();
            }
        } while (opcion != 4);
    }

    private void mostrarMenu() {
        System.out.println("\n--- MENÚ DE PRODUCTOS ---");
        pedidoService.obtenerCatalogo().forEach(p ->
                System.out.println(p.getCodigo() + " - " + p.getNombre() + " ($" + p.getPrecio() + ")")
        );
    }

    private void crearPedido() {
        List<ItemPedido> items = new ArrayList<>();
        String codigo;

        System.out.println("\n--- NUEVO PEDIDO ---");
        while (true) {
            System.out.print("Ingrese código del producto (o 'fin' para terminar): ");
            codigo = leer.next();
            if (codigo.equalsIgnoreCase("fin")) break;

            Producto p = pedidoService.buscarProducto(codigo);
            if (p != null) {
                System.out.print("Cantidad: ");
                int cant = leer.nextInt();
                items.add(new ItemPedido(p, cant));
            } else {
                System.out.println("Producto no encontrado.");
            }
        }

        if (!items.isEmpty()) {
            imprimirFactura(items);
        }
    }

    private void imprimirFactura(List<ItemPedido> items) {
        double subtotal = pedidoService.calcularSubtotal(items);
        double impuesto = pedidoService.calcularImpuesto(subtotal);
        double total = subtotal + impuesto;

        System.out.println("\n======= FACTURA DE VENTA =======");
        System.out.println("Detalle:");
        for (ItemPedido item : items) {
            System.out.println("- " + item.getProducto().getNombre() + " x" + item.getCantidad() + ": $" + item.getSubtotal());
        }
        System.out.println("--------------------------------");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Impuesto (10%): $" + impuesto);
        System.out.println("TOTAL A PAGAR: $" + total);
        System.out.println("================================");

        pedidoService.registrarPedidoFinalizado(total);
    }

    private void mostrarResumen() {
        System.out.println("\n--- RESUMEN GENERAL DE VENTAS ---");
        System.out.println("Cantidad total de pedidos: " + pedidoService.getCantidadPedidosTotal());
        System.out.println("Total vendido acumulado: $" + pedidoService.getTotalVentasGlobal());
    }
}