package main;

import model.Producto;
import service.InventarioServicio;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Sistema SafeInventory ---");
        
        InventarioServicio servicio = new InventarioServicio();
        
        // Registro inicial
        Producto p1 = new Producto(1, "Monitor 24", 150.0, 20);
        Producto p2 = new Producto(2, "Teclado Mecanico", 45.0, 15);
        
        servicio.registrarProducto(p1);
        servicio.registrarProducto(p2);
        
        System.out.println("Productos en inventario: " + servicio.contarProductos());
        
        // Simular una operacion
        boolean venta = servicio.procesarSalida(1, 5);
        if(venta) {
            System.out.println("Salida procesada -> Stock actual de " + p1.getNombre() + ": " + p1.getStock());
        }
        
        System.out.println("--- Ejecucion terminada ---");
    }
}