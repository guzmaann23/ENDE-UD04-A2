package figuras;

import java.awt.Color;

/**
 * Representa un cuadrado, que es un caso particular de rectángulo
 * con todos sus lados iguales.
 * 
 * @author guzmanss
 * @version 1.0
 */
public class Cuadrado extends Rectangulo {

    /**
     * Crea un nuevo cuadrado a partir de su centro, color y longitud del lado.
     * 
     * @param x     coordenada x del centro del cuadrado
     * @param y     coordenada y del centro del cuadrado
     * @param color color del cuadrado
     * @param lado  longitud del lado del cuadrado
     */
    public Cuadrado(double x, double y, Color color, double lado) {
        super(x, y, color, lado, lado);
    }
}
