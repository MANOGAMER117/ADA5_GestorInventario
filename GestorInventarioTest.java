/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.gestorinventarioada;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Gomez Chan Jose Manuel
 */
public class GestorInventarioTest {
    
    /**
    * Pruebas unitarias de la clase GestorInventario
    *
    */
    public GestorInventarioTest() {
    }

    /**
     * Test of calcularPrecioFinal method, of class GestorInventario. Caso Normal
     * 
     * calcular un 30%
     * 
     */
    @Test
    public void testCalcularPrecioFinal() {
        //preparar
        GestorInventario gestor = new GestorInventario();
        //actuar
        double resultado = gestor.calcularPrecioFinal(100, 30, false);
        //resultado
        assertEquals(70.0, resultado, 0.001);
        
    }

    /**
     * Test of hayStockSuficiente method, of class GestorInventario. Limite
     */
    @Test
    public void testHayStockSuficiente() {
        //preparar
        GestorInventario gestor = new GestorInventario();
        //actuar
        boolean resultado = gestor.hayStockSuficiente(100, 100);
        //resultado
        assertTrue(resultado);
    }

    /**
     * Test of calcularPrecioFinal method, of class GestorInventario. Caso Normal/Invalido
     */
    @Test
    void testRechazaPrecioNegativo() {
        //preparar
        GestorInventario gestor = new GestorInventario();

        //actuar y resultado
        assertThrows(IllegalArgumentException.class,() -> gestor.calcularPrecioFinal(-100, 10, false));
    }

    /**
     * Test of calcularPrecioFinal method, of class GestorInventario. Caso Normal/Invalido
     */
    @Test
    void testRechazaDescuentoNegativo() {
        // preparar
        GestorInventario gestor = new GestorInventario();

        //actuar y resultado
        assertThrows(IllegalArgumentException.class,() -> gestor.calcularPrecioFinal(100, -10, false));
    }
    
    /**
     * Test of generarCodigoLote method, of class GestorInventario. Caso Normal/Invalido
     */
    @Test
    void testRechazaCategoriaNula() {
        //preparar
        GestorInventario gestor = new GestorInventario();
        //actuar
        String resultado = gestor.generarCodigoLote(null, 15);
        //resultado
        assertNull(resultado);
    }
    
    /**
     * Test of generarCodigoLote method, of class GestorInventario. Caso Normal/Invalido
     */
    @Test
    void testRechazaNumeroDeLoteNegativo() {
        //preparar
        GestorInventario gestor = new GestorInventario();
        //actuar
        String resultado = gestor.generarCodigoLote("alimentos", -5);
        //resultado
        assertNull(resultado);
    }
}
