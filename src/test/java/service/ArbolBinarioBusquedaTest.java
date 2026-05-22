package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ArbolBinarioBusquedaTest {
    private ArbolBinarioBusqueda arbol;

    @Before
    public void before() throws Exception {

        arbol = new ArbolBinarioBusqueda();

    }


    @Test
    public void testInsercionYRecorrido () {

        arbol.insercion(5);
        arbol.insercion(3);
        arbol.insercion(7);
        arbol.insercion(1);
        arbol.insercion(4);

        String esperado = "1 3 4 5 7";
        String obtenido = arbol.recorrido();

        assertEquals(esperado, obtenido);
    }

    @Test
    public void testBusquedaExiste() {

        arbol.insercion(10);
        arbol.insercion(8);
        arbol.insercion(12);

        boolean esperado = true;
        boolean obtenido = arbol.busqueda(8);

        assertEquals(esperado, obtenido);
    }

    @Test
    public void testBusquedaNoExiste() {

        arbol.insercion(10);
        arbol.insercion(8);
        arbol.insercion(12);

        boolean esperado = false;
        boolean obtenido = arbol.busqueda(99);

        assertEquals(esperado, obtenido);
    }

    @Test
    public void testEliminacion() {

        arbol.insercion(5);
        arbol.insercion(3);
        arbol.insercion(7);
        arbol.insercion(1);
        arbol.insercion(4);

        arbol.eliminacion(3);

        String esperado = "1 4 5 7";
        String obtenido = arbol.recorrido();

        assertEquals(esperado, obtenido);
    }
}