package uniandes.dpoo.hamburguesas.tests;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;


import uniandes.dpoo.hamburguesas.mundo.*;

public class PedidoTest
{
    private Pedido pedido;
    private ProductoMenu productoMenu;
    private Combo combo;
    private ProductoAjustado productoAjustado;
    
    
    @BeforeEach
    void setUp( ) throws Exception
    {
        pedido = new Pedido("Sebastian", "Calle 19 # 3-4");
      	productoMenu = new ProductoMenu("Hamburguesa Sencilla", 12000);
    	pedido.agregarProducto(productoMenu);
    	
    	ProductoMenu item1 = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
    	ProductoMenu item2 = new ProductoMenu( "Papas Medianas", 5000 );
        ArrayList<ProductoMenu> items = new ArrayList<ProductoMenu>();
        items.add(item1);
        items.add(item2);
        combo = new Combo( "Especial", 0.07, items );
    	pedido.agregarProducto(combo);
    	
    	ProductoMenu productoBase = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
    	productoAjustado = new ProductoAjustado(productoBase);
    	productoAjustado.agregarIngrediente(new Ingrediente("Papas", 2000));
    	productoAjustado.eliminarIngrediente(new Ingrediente("Tomate", 1000));
    	pedido.agregarProducto(productoAjustado);
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    	Pedido.setNumPedidos(0);
    	
        File facturas = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/facturas.txt");
        PrintWriter out;
        out = new PrintWriter( facturas );
        out.flush();
        out.close( );    	
        
    }

    @Test
    @Order(1) 
    void testGetIdPedido( )
    {
        assertEquals( 0, pedido.getIdPedido( ), "El id del pedido no es el esperado." );
    }
    
    @Test
    void testGetNombre( )
    {
        assertEquals( "Sebastian", pedido.getNombreCliente( ), "El nombre del cliente no es el esperado." );
    }
    
    @Test
    void testAgregarProducto( )
    {	
        assertTrue( pedido.getProductos().contains(productoMenu), "El producto menu esperado en el pedido no se agrega correctamente." );
        assertTrue( pedido.getProductos().contains(combo), "El combo esperado en el pedido no se agrega correctamente." );
        assertTrue( pedido.getProductos().contains(productoAjustado), "El producto ajustado esperado en el pedido no se agrega correctamente." );

    }
    
    @Test
    void testGetPrecioNetoPedido( )
    {
        assertEquals( 41809, pedido.getPrecioNetoPedido( ), "El precio neto del pedido no es el esperado." );
    }
    
    @Test
    void testGetPrecioTotalPedido( )
    {
        assertEquals( 49752, pedido.getPrecioTotalPedido( ), "El precio total del pedido no es el esperado." );
    }
    
    @Test
    void testGetPrecioIVAPedido( )
    {
        assertEquals( 7943, pedido.getPrecioIVAPedido( ), "El precio IVA del pedido no es el esperado." );
    }

    @Test
    void testGenerarTextoFactura()
    {
        String factura = pedido.generarTextoFactura();
        assertTrue(factura.contains("Sebastian"), "El texto de factura debe contener el nombre del cliente.");
        assertTrue(factura.contains("Calle 19 # 3-4"), "El texto de factura debe contener la direccion del cliente.");
        assertTrue(factura.contains("41809"), "El texto de factura debe contener el precio neto del pedido.");
        assertTrue(factura.contains("49752"), "El texto de factura debe contener el precio total del pedido.");
        assertTrue(factura.contains("7943"), "El texto de factura debe contener el precio IVA del pedido.");  
    }
    
    @Test
    void testGuardarFactura()
    {
        File facturas = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/facturas.txt");
        String texto = new String();
        try {
			pedido.guardarFactura(facturas);
	        BufferedReader bf;
			try {
				bf = new BufferedReader(new FileReader(facturas));
				String linea;
	            while ((linea = bf.readLine()) != null) {
	                texto+=(linea);
	            }
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
        assertTrue(texto.contains("Sebastian"), "El texto de factura debe contener el nombre del cliente.");
        assertTrue(texto.contains("Calle 19 # 3-4"), "El texto de factura debe contener la direccion del cliente.");
        assertTrue(texto.contains("41809"), "El texto de factura debe contener el precio neto del pedido.");
        assertTrue(texto.contains("49752"), "El texto de factura debe contener el precio total del pedido.");
        assertTrue(texto.contains("7943"), "El texto de factura debe contener el precio IVA del pedido."); 
    }
    
    @Test
    void testGuardarFacturaException()
    {
        File facturas = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/facturas.txt");
        facturas.delete();
        assertThrows(FileNotFoundException.class, () -> {
            pedido.guardarFactura(facturas);
	    });
    }

}