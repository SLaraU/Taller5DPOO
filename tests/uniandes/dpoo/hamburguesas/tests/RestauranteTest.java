package uniandes.dpoo.hamburguesas.tests;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.HamburguesaException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.*;

public class RestauranteTest
{
	private Restaurante restaurante;

    
    
    @BeforeEach
    void setUp( ) throws Exception
    {
    	restaurante = new Restaurante();
    	
    	File menuCombos = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/combos.txt");
    	File menuBase = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/menu.txt");
    	File ingredientes = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/ingredientes.txt");

    	try {
			restaurante.cargarInformacionRestaurante(ingredientes, menuBase, menuCombos);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HamburguesaException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	restaurante.iniciarPedido("Sebastian", "Calle 19 # 3-4");
    }

    @AfterEach
    void tearDown( ) throws Exception
    {  	
    }

    @Test
    void testIniciarPedido( )
    {
    	
		Pedido pedido = new Pedido("Sebastian", "Calle 19 # 3-4");
		Pedido curso = restaurante.getPedidoEnCurso();
		assertEquals(curso.getNombreCliente(),pedido.getNombreCliente(), "El pedido esperado no se convierte correctamente en el pedido en curso.");

        
    }
    
    @Test
    void testIniciarPedidoException( )
    {
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> {
        	restaurante.iniciarPedido("Mateo", "Calle 19 # 3-4");;
	    });
        
    }
    
    @Test
    void testGetPedidoEnCurso( )
    {
        assertEquals( "Sebastian", restaurante.getPedidoEnCurso().getNombreCliente(), "El nombre del cliente no es el esperado." );
    }
    
    @Test
    void testGetPedidos( )
    {
    	assertTrue(restaurante.getPedidos().isEmpty(), "La lista de pedidos se esperaba vacia.");
    	try {
			restaurante.cerrarYGuardarPedido();
		} catch (NoHayPedidoEnCursoException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	assertFalse(!restaurante.getPedidos().isEmpty(), "La lista de pedidos se esperaba con elementos.");

    }
    
    @Test
    void testGetPedidosException( )
    {
        assertThrows(NoHayPedidoEnCursoException.class, () -> {
        	restaurante.cerrarYGuardarPedido();
        	restaurante.cerrarYGuardarPedido();
        	});
        

    }
    
    @Test
    void testGetMenuBase( )
    {
    	ProductoMenu wrapP = new ProductoMenu("wrap de pollo", 15000);
    	assertEquals(restaurante.getMenuBase().get(12).getNombre(), wrapP.getNombre());
    	assertEquals(restaurante.getMenuBase().size(), 22);
    }
    
    @Test
    void testGetMenuCombos( )
    {
    	ProductoMenu h = new ProductoMenu("corral queso", 16000);
    	ProductoMenu p = new ProductoMenu("papas medianas", 5500);
    	ProductoMenu g = new ProductoMenu("gaseosa", 5000);

    	ArrayList<ProductoMenu> items = new ArrayList<ProductoMenu>();
    	items.add(h);
    	items.add(p);
    	items.add(g);

    	Combo corralQ = new Combo("combo corral queso",0.1,items);
    	assertEquals(restaurante.getMenuCombos().get(1).getNombre(), corralQ.getNombre());
    	assertEquals(restaurante.getMenuCombos().size(), 4);
    }
    
    @Test
    void testGetIngredientes( )
    {
    	Ingrediente pepinillos = new Ingrediente("pepinillos", 2500);
    	assertEquals(restaurante.getIngredientes().get(8).getNombre(), pepinillos.getNombre());
    	assertEquals(restaurante.getIngredientes().size(), 15);
    }
    
    @Test
    void testCargarInfoRestaurante( )
    {
    	assertFalse(restaurante.getIngredientes().isEmpty(), "Se esperaban ingredientes");
    	assertFalse(restaurante.getMenuBase().isEmpty(), "Se esperaban productos del menu");
    	assertFalse(restaurante.getMenuCombos().isEmpty(), "Se esperaban productos combo");
    }
    
    @Test
    void testCargarInfoRestauranteIOEException( )
    {
    	File prueba = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/prueba.txt");

        assertThrows(IOException.class, () -> {
            restaurante.cargarInformacionRestaurante(prueba, prueba, prueba);
	    });
    }
    
    @Test
    void testCargarInfoRestauranteHamburguesaException( )
    {
    	File menuCombos = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/combos.txt");
    	File menuBase = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/menuPrueba.txt");
    	File ingredientes = new File("/Users/sebastianlaraurquijo/eclipse-workspace/Taller 5 Hamburguesas/data/ingredientes.txt");

        assertThrows(HamburguesaException.class, () -> {
            restaurante.cargarInformacionRestaurante(ingredientes, menuBase, menuCombos);
	    });
    }
    
   
    @Test
    void testCerrarYGuardarPedido( )
    {
    	
    	String texto = new String();
    	try {
    		int id=restaurante.getPedidoEnCurso().getIdPedido( );
			restaurante.cerrarYGuardarPedido();
	        BufferedReader bf;
	        String nombreArchivo = Restaurante.CARPETA_FACTURAS+Restaurante.PREFIJO_FACTURAS + id + ".txt";
			bf = new BufferedReader(new FileReader(nombreArchivo));
			String linea;
	        while ((linea = bf.readLine()) != null) {
	          texto+=(linea);
	          }
	        bf.close();
		} catch (NoHayPedidoEnCursoException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        assertTrue(texto.contains("Sebastian"), "El texto de factura debe contener el nombre del cliente.");
        assertTrue(texto.contains("Calle 19 # 3-4"), "El texto de factura debe contener la direccion del cliente.");
    }
}