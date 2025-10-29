package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.*;

public class ComboTest
{
    private Combo combo;
    private ProductoMenu item1;
    private ProductoMenu item2;

    @BeforeEach
    void setUp( ) throws Exception
    {
        item1 = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
        item2 = new ProductoMenu( "Papas Medianas", 5000 );
        ArrayList<ProductoMenu> items = new ArrayList<ProductoMenu>();
        items.add(item1);
        items.add(item2);
        combo = new Combo( "Especial", 0.07, items );
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "Especial", combo.getNombre( ), "El nombre del combo no es el esperado." );
    }

    @Test
    void testGetPrecio( )
    {
        assertEquals( 15809, combo.getPrecio( ), "El precio total del combo no es el esperado." );
    }
    
    @Test
    void testGenerarTextoFactura()
    {
        String factura = combo.generarTextoFactura();
        assertTrue(factura.contains("Especial"), "El texto de factura debe contener el nombre del combo");
        assertTrue(factura.contains("0.07"), "El texto de factura debe contener el descuento asociado al combo");
        assertTrue(factura.contains("15809"), "El texto de factura debe contener el precio del combo");    
    }
}