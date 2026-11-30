package com.mycompany.gestorinventarioada;
/**
 * Gestor de Inventario
 *
 * @author Jose Manuel Gomez Chan
 * @version 1.0
 */
public class GestorInventario {

    /**
     * Calculo del precio final
     *
     * @param precioBase precio base original
     * @param porcentajeDescuento porcentaje de descuento del articulo
     * @param esClienteFrecuente en caso de ser, tiene un descuento del 5%
     * @return precio final del producto
     * @throws IllegalArgumentException asegurarse que el precio y el descuento sea coherente y posible
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento no puede ser negativo o mayor a 100%");
        }

        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }

        return total;
    }

    /**
     * Determina si el inventario dispone del stock sufiente
     *
     * @param stockActual cantidad de unidades disponibles
     * @param cantidadSolicitada cantidad de unidades solicitadas
     * @return true si hay, false en caso de no
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }
}

