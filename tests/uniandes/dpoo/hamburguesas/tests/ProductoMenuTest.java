package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest
{
    private ProductoMenu productoMenu;

    @BeforeEach
    void setUp( ) throws Exception
    {
        productoMenu = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "Hamburguesa Sencilla", productoMenu.getNombre(), "El nombre del producto no es el esperado." );
    }
    
    @Test
    void testGetPrecio( )
    {
        assertEquals( 12000, productoMenu.getPrecio(), "El precio del producto no es el esperado." );
    }

    @Test
    void testGenerarTextoFactura()
    {
        String factura = productoMenu.generarTextoFactura();
        assertTrue(factura.contains("Hamburguesa Sencilla"), "El texto de factura debe contener el nombre del producto");
        assertTrue(factura.contains("12000"), "El texto de factura debe contener el precio del producto");    
    }

}