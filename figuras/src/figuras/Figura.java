package figuras;

import java.awt.Color;

/**
 * Clase abstracta que representa una figura geométrica genérica.
 * Contiene un centro y un color, y define los métodos para calcular
 * el perímetro y el área.
 * 
 * @author guzmanss
 * @version 1.0
 */
public abstract class Figura {
    private Punto centro;
    private Color color;

    /**
     * Crea una figura con un centro y un color determinados.
     * 
     * @param x     coordenada x del centro
     * @param y     coordenada y del centro
     * @param color color de la figura
     */
    public Figura(double x, double y, Color color) {
        centro = new Punto(x, y);
        this.color = color;
    }

    /**
     * Devuelve la coordenada x del centro de la figura.
     * 
     * @return coordenada x del centro
     */
    public double getXCentro() {
        return centro.getX();
    }

    /**
     * Devuelve la coordenada y del centro de la figura.
     * 
     * @return coordenada y del centro
     */
    public double getYCentro() {
        return centro.getY();
    }

    /**
     * Devuelve el color de la figura.
     * 
     * @return color de la figura
     */
    public Color getColor() {
        return color;
    }

    /**
     * Modifica la coordenada x del centro de la figura.
     * 
     * @param x nueva coordenada x del centro
     */
    public void setXCentro(double x) {
        centro.setX(x);
    }

    /**
     * Modifica la coordenada y del centro de la figura.
     * 
     * @param y nueva coordenada y del centro
     */
    public void setYCentro(double y) {
        centro.setY(y);
    }

    /**
     * Modifica el color de la figura.
     * 
     * @param color nuevo color de la figura
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Calcula el perímetro de la figura.
     * 
     * @return perímetro de la figura
     */
    public abstract double perimetro();

    /**
     * Calcula el área de la figura.
     * 
     * @return área de la figura
     */
    public abstract double area();

    /**
     * Compara el área de esta figura con la de otra figura.
     * 
     * @param otraFigura figura con la que se compara
     * @return 1 si esta figura tiene mayor área, -1 si menor, 0 si son iguales
     */
    public int esMayorQue(Figura otraFigura) {
        int codigo;
        if (this.area() > otraFigura.area())
            codigo = 1;
        else if (this.area() < otraFigura.area())
            codigo = -1;
        else
            codigo = 0;
        return codigo;
    }
}
