package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.*;

public class ProductoAjustadoTest
{
    private ProductoMenu productoBase;
    private ProductoAjustado productoAjustado;

    @BeforeEach
    void setUp( ) throws Exception
    {
        productoBase = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
    	productoAjustado = new ProductoAjustado(productoBase);
    	productoAjustado.agregarIngrediente(new Ingrediente("Papas", 2000));
    	productoAjustado.eliminarIngrediente(new Ingrediente("Tomate", 1000));
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "Hamburguesa Sencilla", productoAjustado.getNombre( ), "El nombre del producto ajustado no es el esperado." );
    }
    
    @Test
    void testGetPrecio( )
    {
        assertEquals( 14000, productoAjustado.getPrecio(), "El precio del producto no es el esperado." );
    }

    @Test
    void testGetAgregados( )
    {
        assertEquals( 1, productoAjustado.getAgregados().size(), "El precio del producto no es el esperado." );
    }
    
    @Test
    void testGetEliminados( )
    {
        assertEquals( 1, productoAjustado.getEliminados().size(), "El precio del producto no es el esperado." );
    }
    
    @Test
    void testGenerarTextoFactura()
    {
        String factura = productoAjustado.generarTextoFactura();
        assertTrue(factura.contains("Hamburguesa Sencilla"), "El texto de factura debe contener el nombre del producto");
        assertTrue(factura.contains("Papas"), "El texto de factura debe contener el nombre del ingrediente agregado");
        assertTrue(factura.contains("Tomate"), "El texto de factura debe contener el nombre del ingrediente eliminado");
        assertTrue(factura.contains("14000"), "El texto de factura debe contener el precio del producto");    
    }

}