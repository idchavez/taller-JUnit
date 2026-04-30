import org.generation.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void verificarPrecioParametro() {
        Producto producto = new Producto("p1", 5000,5);
        assertEquals(5000 , producto.getPrecio() );

    }

    @Test
    void stockMayorCeroDisponible() {
        Producto producto = new Producto("p1", 5000,5);
        assertTrue(producto.estaDisponible());
    }

    @Test
    void stockIgualCeroNoDisponible() {
        Producto producto = new Producto("p1", 5000,0);
        assertTrue(!producto.estaDisponible());
    }

    @Test
    void stockDisminuye() {
        Producto producto = new Producto("p1", 5000,5);
        producto.reducirStock(3);
        assertEquals(2, producto.getStock());
    }

    @Test
    void stockNoDisponible() {
        Producto producto = new Producto("p1", 5000,5);
        assertThrows(IllegalArgumentException.class, () -> {
            producto.reducirStock(6);
        });
    }

    @Test
    void productoPrecioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            Producto producto = new Producto("p1", -5000,5);
        });
    }
    
}
