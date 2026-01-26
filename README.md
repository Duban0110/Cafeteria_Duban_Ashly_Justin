# Sistema de Gestión de Pedidos - Campus Café
Este proyecto es una aplicación de consola desarrollada en Java utilizando el framework Spring Boot. El objetivo principal es demostrar la implementación de Inyección de Dependencias (DI) y la gestión de Java Beans mediante el contenedor de Spring.

---

## Integrantes
 - Justin Moreno

 - Duban Marquez

 - Ashly Perez

---

## Video sustentación del taller
[Click aquí](https://drive.google.com/file/d/1tp509OOr9qeCyAw7tLIlktiP93Dy-yad/view?usp=drive_link)

---

 ## Requerimientos Técnicos Cumplidos
    El sistema fue diseñado bajo las siguientes premisas obligatorias:
    
    Inyección de Dependencias: Realizada exclusivamente por constructor.
    
    Gestión de Beans: Uso de anotaciones @Component y @Service para el registro en el ApplicationContext.
    
    Inversión de Control (IoC): No se utiliza la palabra clave new para instanciar servicios o componentes de negocio.
    
    Flujo de Ejecución: Implementación de la interfaz CommandLineRunner para iniciar la lógica de consola tras la carga del contexto.

## Arquitectura del Proyecto
    El código se organiza en una estructura de capas para garantizar la separación de responsabilidades:
    
    model: Contiene las clases de datos (Producto, ItemPedido).
    
    repository: Gestiona el catálogo de productos en memoria usando @Component.
    
    service: Contiene la lógica de negocio (cálculos de impuestos y totales) usando @Service.
    
    ui: Maneja la interacción con el usuario y el menú principal mediante CommandLineRunner.

## Funcionalidades
    Ver Menú: Visualización del catálogo con códigos y precios.
    
    Crear Pedido: Selección de múltiples productos por código y definición de cantidades.
    
    Cálculo Automático: El sistema procesa subtotales e incluye un impuesto del 10%.
    
    Facturación: Emisión de un detalle legible por consola tras finalizar la compra.
    
    Resumen de Ventas: Reporte acumulado de pedidos realizados y dinero recaudado durante la sesión.

## Requisitos e Instalación
    Java 17 o superior.
    
    Maven (incluido en el proyecto mediante mvnw).
    
    Lombok (instalado en el IDE para procesar anotaciones de datos).

## Ejecución
    Clona el repositorio.
    
    Abre el proyecto en tu IDE favorito (IntelliJ recomendado).
    
    Ejecuta la clase GestionPedidosApplication.java.
