import com.generation.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void precioConstructor(){

        Producto producto1 = new Producto("Galletas", 2500, 20);

        assertEquals(2500, producto1.getPrecio());
    }

    @Test
    void disponibilidadProductoConStock(){

        Producto producto2 = new Producto("Papas", 3000, 25);

        assertTrue(producto2.estaDisponible());
    }

    @Test
    void disponibilidadProductoSinStock(){

        Producto producto3 = new Producto("Chocolate", 1800, 0);

        assertEquals(false, producto3.estaDisponible());
    }

    @Test
    void disminuirStock(){

        Producto producto4 = new Producto("Leche", 35000, 30);
        producto4.reducirStock(15);

        assertEquals(15, producto4.getStock());
    }

    @Test
    void disminuirStockMasDeLoPosible(){

        Producto producto5 = new Producto("Huevos", 12500, 25);

        assertThrows(IllegalArgumentException.class, () ->{
            producto5.reducirStock(26);
        });

    }

    @Test
    void crearProductoPrecioNegativo(){
        String nombre = "Jamon";
        double precio = -5500;
        int stock = 20;

        assertThrows(IllegalArgumentException.class, () ->{
            Producto producto6 = new Producto(nombre, precio, stock);
        });
    }

    //------------------------------------------------------------------------------
    //Prueba libre

    @Test
    void nombreConstructor(){
        Producto producto = new Producto("Gaseosa", 1800, 50);

        assertEquals("Gaseosa", producto.getNombre());
    }
}
