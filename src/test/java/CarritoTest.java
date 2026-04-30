import com.generation.Carrito;
import com.generation.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CarritoTest {

    @Test
    void carritoVacio(){
        Carrito carrito = new Carrito();

        assertTrue(carrito.estaVacio());
    }

    @Test
    void carritoConUnProducto(){
        Carrito carrito2 = new Carrito();
        Producto producto = new Producto("Salchichon", 2000, 3);

        carrito2.agregar(producto);

        assertEquals(1, carrito2.cantidadDeProductos());
    }

    @Test
    void totalCarrito(){
        Carrito carrito3 = new Carrito();
        Producto producto = new Producto("Cubio", 500, 67);
        Producto producto2 = new Producto("Queso", 3500, 15);

        carrito3.agregar(producto);
        carrito3.agregar(producto2);

        assertEquals(4000, carrito3.calcularTotal());
    }

    @Test
    void carritoNoVacio(){
        Carrito carrito4 = new Carrito();
        Producto producto = new Producto("Pan", 2500, 40);

        carrito4.agregar(producto);

        assertEquals(false, carrito4.estaVacio());
    }

    @Test
    void totalCarritoVacio(){
        Carrito carrito5 = new Carrito();

        assertEquals(0, carrito5.cantidadDeProductos());
    }
    
}
