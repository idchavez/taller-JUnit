import org.generation.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductoTest {

    @Test
    void verificarPrecio() {
        Producto producto = new Producto("p1", 5000,5);
        assertEquals(5000 , producto.getPrecio() );

    }
}
