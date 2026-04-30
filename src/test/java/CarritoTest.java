import org.generation.Carrito;
import org.generation.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CarritoTest {
    @Test
    void carritoCreadoVacio() {
        Carrito carrito = new Carrito();
        assertTrue(carrito.estaVacio());
    }

    @Test
    void aumetarCantidadAlAgregar() {
        Carrito carrito = new Carrito();
        Producto producto1 = new Producto("audifonos", 60000, 2);
        carrito.agregar(producto1);
        assertEquals(1, carrito.cantidadDeProductos());
    }

    @Test
    void totalCarritoPorProductos() {
        Carrito carrito = new Carrito();
        Producto producto1 = new Producto("pc", 3000000, 2);
        Producto producto2 = new Producto("smartphone", 800000, 2);
        carrito.agregar(producto1);
        carrito.agregar(producto2);
        assertEquals(3800000, carrito.calcularTotal());
    }

    @Test
    void carritoConProductoNoEstaVacio() {
        Carrito carrito = new Carrito();
        carrito.agregar(new Producto("smartwatch", 200000, 1));
        assertTrue(!carrito.estaVacio());
    }

    @Test
    void totalCarritoVacio() {
        Carrito carrito = new Carrito();
        assertEquals(0, carrito.calcularTotal());
    }
}
