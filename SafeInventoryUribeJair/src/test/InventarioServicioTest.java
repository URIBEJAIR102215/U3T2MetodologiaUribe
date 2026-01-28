package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.Producto;
import service.InventarioServicio;

public class InventarioServicioTest {
    private InventarioServicio servicio;

    @BeforeEach
    public void prepararEscenario() {
        servicio = new InventarioServicio();
        // Llenado automatico para generar volumen de pruebas (30 casos base)
        for (int i = 1; i <= 30; i++) {
            servicio.registrarProducto(new Producto(i, "Item " + i, 10.0 + i, 50));
        }
    }

    @Test
    public void testVerificarCargaInicial() {
        assertEquals(30, servicio.contarProductos());
    }

    @Test
    public void testRegistroProductoNuevo() {
        servicio.registrarProducto(new Producto(31, "Mouse", 25.0, 10));
        assertEquals(31, servicio.contarProductos());
    }

    @Test
    public void testErrorPrecioNegativo() {
        Producto p = new Producto(32, "Error", -10.0, 5);
        assertThrows(IllegalArgumentException.class, () -> servicio.registrarProducto(p));
    }

    @Test
    public void testBusquedaExitosa() {
        assertNotNull(servicio.obtenerPorId(15));
    }

    @Test
    public void testBusquedaFallida() {
        assertNull(servicio.obtenerPorId(999));
    }

    @Test
    public void testSalidaExitosa() {
        assertTrue(servicio.procesarSalida(1, 10));
        assertEquals(40, servicio.obtenerPorId(1).getStock());
    }

    @Test
    public void testSalidaInvalidaPorCantidad() {
        assertFalse(servicio.procesarSalida(2, 60)); // Mas del stock disponible
    }

    @Test
    public void testSalidaCantidadNegativa() {
        assertFalse(servicio.procesarSalida(3, -5));
    }
}