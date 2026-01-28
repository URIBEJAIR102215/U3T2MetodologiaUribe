package service;

import java.util.ArrayList;
import java.util.List;

import model.Producto;

public class InventarioServicio {
    private List<Producto> listaProductos = new ArrayList<>();

    public void registrarProducto(Producto p) {
        if (p.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio debe ser positivo");
        }
        listaProductos.add(p);
    }

    public Producto obtenerPorId(int id) {
        for (Producto p : listaProductos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean procesarSalida(int id, int cantidad) {
        Producto p = obtenerPorId(id);
        if (p != null && p.getStock() >= cantidad && cantidad > 0) {
            p.setStock(p.getStock() - cantidad);
            return true;
        }
        return false;
    }

    public int contarProductos() {
        return listaProductos.size();
    }
}